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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class gk3 extends e implements hq7, fm4, d94, nl6 {
    public static boolean E4;
    public static final boolean[] F4 = new boolean[4];
    public static final kg3 G4 = new kg3((byte) 1);
    public static float H4;
    public tj3 A0;
    public ha2 A1;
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
    public mj3 D0;
    public ni3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public qma E0;
    public pi3 E1;
    public ak3 E2;
    public Drawable E3;
    public boolean F;
    public ui3 F0;
    public r7 F1;
    public ArrayList F2;
    public ul F3;
    public boolean G;
    public hk3 G0;
    public final TextPaint G1;
    public String G2;
    public zm G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public li3 H1;
    public CharSequence H2;
    public xi3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public lia I2;
    public final mi3 I3;
    public ValueAnimator J;
    public float J0;
    public li3 J1;
    public ie3 J2;
    public final mi3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public h44 K3;
    public boolean L;
    public tb L0;
    public jk3 L1;
    public boolean L2;
    public nca L3;
    public boolean M;
    public jw5 M0;
    public ik3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public zi3 N0;
    public l9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public fl3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public vcc P1;
    public int P2;
    public final nca P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final oh3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public uo2 S1;
    public int S2;
    public boolean S3;
    public w21 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final oh3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public id V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public vx7 X0;
    public boolean X1;
    public boolean X2;
    public p93 X3;
    public sj3 Y;
    public ag3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public j0a Z;
    public ag3 Z0;
    public TLObject Z1;
    public gk3 Z2;
    public ArrayList Z3;
    public final byte a;
    public vz9 a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final fm0 b;
    public tmc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final fm0 c;
    public vi4 c0;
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
    public fk3[] f0;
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
    public cq5 h4;
    public br3 i0;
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
    public r09 o0;
    public r7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public a8 p0;
    public a8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public ni5 q0;
    public a8 q1;
    public String q2;
    public w21 q3;
    public final gr3 q4;
    public final fm0 r;
    public ni5 r0;
    public a8 r1;
    public final th7 r2;
    public final pn r3;
    public final j15 r4;
    public final fm0 s;
    public boolean s0;
    public a8 s1;
    public boolean s2;
    public boolean s3;
    public final j15 s4;
    public boolean t0;
    public a8 t1;
    public boolean t2;
    public boolean t3;
    public final g15 t4;
    public br4 u0;
    public a8 u1;
    public boolean u2;
    public boolean u3;
    public final ll0 u4;
    public br4 v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final ll0 v4;
    public final k7d w;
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
    public wh3 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final ArrayList z4;

    public gk3(Bundle bundle) {
        super(bundle);
        ll0 ll0Var;
        ll0 ll0Var2;
        ll0 ll0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        v43 v43Var = v43.h;
        this.b = new fm0(1, this, v43Var, 350L, false);
        this.c = new fm0(2, this, v43Var, 350L, false);
        this.d = new fm0(3, this, v43Var, 350L, false);
        this.e = new fm0(4, this, v43Var, 350L, false);
        this.f = new fm0(5, this, v43Var, 350L, false);
        this.h = new fm0(6, this, v43Var, 350L, false);
        this.n = new fm0(7, this, v43Var, 350L, false);
        this.r = new fm0(8, this, v43Var, 350L, false);
        this.s = new fm0(9, this, v43Var, 350L, false);
        this.w = new k7d(new oh3(this, (byte) 7));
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
        this.r2 = new th7();
        this.K2 = new ArrayList();
        this.L2 = true;
        this.r3 = new pn((int[]) null);
        this.I3 = new mi3(this, (byte) 0);
        this.J3 = new mi3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = gb4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        js3 js3Var = new js3((byte) 23);
        HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(i2));
        yd ydVar = new yd(i2, (byte) 5);
        nca ncaVar = new nca();
        ncaVar.d = new LinkedHashMap();
        ncaVar.a = js3Var;
        ncaVar.b = hashSet;
        ncaVar.c = ydVar;
        this.P3 = ncaVar;
        this.Q3 = new oh3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new oh3(this, (byte) 9);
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
        g15 d = this.glassEngine.d(new jh3(this, (byte) 10));
        this.t4 = d;
        if (i >= 31) {
            gr3 gr3Var = new gr3(false);
            this.q4 = gr3Var;
            j15 j15Var = new j15(d);
            this.s4 = j15Var;
            j15Var.f = d;
            j15Var.d = gr3Var;
            j15Var.e = -2;
            j15 j15Var2 = new j15(null);
            this.r4 = j15Var2;
            j15Var2.f = d;
            j15Var2.d = gr3Var;
            j15Var2.e = -3;
            ll0Var2 = new ll0(j15Var, j15Var, j15Var);
            this.w4 = ll0Var2;
            ll0Var2.k = true;
            int M = oa6.e(262144) ? hl.M(8.0f) : hl.M(48.0f);
            ll0Var2.d = M;
            ll0Var2.e = M;
            ll0Var = new ll0(j15Var2, j15Var2, j15Var2);
            this.u4 = ll0Var;
            ll0Var.k = true;
            int M2 = hl.M(48.0f);
            ll0Var.d = M2;
            ll0Var.e = M2;
            ll0Var3 = new ll0(j15Var2, j15Var2, j15Var2);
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
        n05 n05Var = this.glassEngine;
        ll0Var2.j = n05Var;
        ll0Var.j = n05Var;
        ll0Var3.j = n05Var;
        ll0Var4.j = n05Var;
    }

    public static void B3(cv1 cv1Var, a77 a77Var) {
        if (a77Var == null || !a77Var.r2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(a77Var.z) ? a77Var.z : a77Var.v;
            CharSequence w1 = hl.w1(charSequence, a77Var.a2, null);
            if (w1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) w1;
                kp4[] kp4VarArr = (kp4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), kp4.class);
                if (kp4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(kp4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(kp4VarArr[0]);
                    for (int i = 1; i < kp4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(kp4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(kp4VarArr[i]);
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
                    cv1Var.Kb(a77Var.L1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public static ag3 m3(fk3 fk3Var) {
        ck3 ck3Var = fk3Var.a;
        for (int i = 0; i < ck3Var.getChildCount(); i++) {
            View childAt = ck3Var.getChildAt(i);
            if (childAt instanceof ag3) {
                ag3 ag3Var = (ag3) childAt;
                if (ag3Var.Y()) {
                    return ag3Var;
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
        ef7 s1 = ef7.s1(i);
        byte b = 1;
        if (s1.k2 == 0 && !s1.getUserConfig().T) {
            SharedPreferences sharedPreferences = ef7.s1(s1.currentAccount).X3;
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
                s1.getConnectionsManager().sendRequest(getnotifysettings, new ka7(s1, i2, b));
            }
            s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new q97(s1, (byte) 7));
        }
        if (!s1.getUserConfig().U && !s1.l2) {
            s1.l2 = true;
            s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new q97(s1, (byte) 13));
        }
        s1.d3(0, 0, 100, true, null);
        if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.u3)) {
            TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
            tL_help_getRecentMeUrls.referer = s1.u3;
            s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new q97(s1, (byte) 5));
        }
        s1.o3(0, wec.h(i).f(), false);
        wv2.r(i).f();
        qu6.d0(i).w(false);
        hl.e3(new lh3(k5Var, b), 200L);
        Iterator it = s1.z3.iterator();
        while (it.hasNext()) {
            qu6.d0(i).e1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    public final void A2(ti4 ti4Var) {
        mj3 mj3Var;
        if (!this.s3 || (mj3Var = this.D0) == null) {
            return;
        }
        ArrayList arrayList = mj3Var.D0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (ti4Var.b((ti4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(ti4Var);
        sj3 sj3Var = this.Y;
        sj3Var.H.add(ti4Var);
        sj3Var.K = r1.size() - 1;
        sj3Var.f();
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
            ni5 ni5Var = this.q0;
            if (ni5Var != null) {
                ni5Var.f(true);
            }
            ni5 ni5Var2 = this.r0;
            if (ni5Var2 != null) {
                ni5Var2.f(true);
            }
        }
    }

    public final void A4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        nx0 i = tn8.i(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().M != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, qia.m1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? xd6.M0(2131748428, null) : null, xd6.M0(qia.m1 ? 2131746965 : 2131749070, null)};
        r20 r20Var = new r20(this, b);
        i.M = charSequenceArr;
        i.N = iArr;
        i.L = r20Var;
        showDialog(i);
    }

    public final void A5(TLRPC.User user, boolean z) {
        ul ulVar;
        ui3 ui3Var = this.F0;
        ul ulVar2 = null;
        if (ui3Var != null && (ulVar = ui3Var.b0) != null && ui3Var.r0 != null) {
            Long i = jfc.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                ulVar.j(i.longValue(), z);
                ulVar.m(z2, z);
            } else {
                if (user != null) {
                    ef7.s1(ui3Var.f);
                    if (ef7.F2(user)) {
                        if (ui3Var.O0 == null) {
                            ui3Var.O0 = ui3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            ui3Var.O0 = new ug3(hl.M(18.0f), hl.M(18.0f), ui3Var.O0);
                        }
                        Drawable drawable = ui3Var.O0;
                        int i2 = xrb.qi;
                        gk3 gk3Var = ui3Var.f0;
                        vsb.x(ui3Var, drawable, i2, gk3Var != null ? gk3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        ulVar.g(ui3Var.O0, z);
                        ulVar.m(false, z);
                    }
                }
                ulVar.g(null, z);
                ulVar.m(false, z);
            }
            ulVar.k(Integer.valueOf(ui3Var.f(xrb.qi)));
            ui3Var.a0.invalidate();
        }
        if (this.F3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = jfc.i(user);
        this.D3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.F3.j(i3.longValue(), z);
            this.F3.m(z3, z);
            if (z3) {
                this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new ih3(this, (byte) 1));
            f5a.s(this.currentAccount);
        } else {
            if (user != null) {
                ef7.s1(this.currentAccount);
                if (ef7.F2(user)) {
                    if (this.M3 == null) {
                        this.M3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.M3 = new kj3(hl.M(18.0f), hl.M(18.0f), this.M3);
                    }
                    Drawable drawable2 = this.M3;
                    int themedColor = getThemedColor(xrb.qi);
                    this.D4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.F3.g(this.M3, z);
                    this.F3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new ih3(this, (byte) 2));
                    f5a.s(this.currentAccount);
                }
            }
            this.F3.g(null, z);
            this.F3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        ul ulVar3 = this.F3;
        int i4 = xrb.qi;
        ulVar3.k(Integer.valueOf(getThemedColor(i4)));
        zm zmVar = this.G3;
        if (zmVar != null) {
            zmVar.setColor(getThemedColor(i4));
        }
        zi3 zi3Var = this.N0;
        if (zi3Var == null || !(zi3Var.getContentView() instanceof f5a)) {
            return;
        }
        xpa titleTextView = this.actionBar.getTitleTextView();
        f5a f5aVar = (f5a) this.N0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            ul ulVar4 = this.F3;
            if (rightDrawable == ulVar4) {
                ulVar2 = ulVar4;
            }
        }
        f5aVar.y(ulVar2, titleTextView);
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 1) {
            X2();
            Z2();
            c3();
            P2();
            a3();
            sj3 sj3Var = this.Y;
            fm0 fm0Var = this.b;
            sj3Var.setBlurredBackgroundVisibility(fm0Var.e);
            float a = ope.a(fm0Var.e);
            de0 de0Var = this.d3;
            if (de0Var != null) {
                de0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                this.d3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.w0 != null) {
                float S1 = hl.S1(0.9f, 1.0f, a);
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

    public final void B2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && ur7.F0(parentActivity)) {
                if (z) {
                    showDialog(new ur7(parentActivity, !e0f.a(), new ph3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    id idVar = jj.v(parentActivity, new ch3(this, b)).a;
                    this.V1 = idVar;
                    showDialog(idVar);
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
    public final void B4(View view, int i, qa9 qa9Var) {
        qa9 qa9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        a77 a77Var;
        long j2;
        long j3;
        z0a z0aVar;
        xi3 xi3Var;
        long j4;
        long j5;
        int i5;
        a77 a77Var2;
        long E;
        long j6;
        long j7;
        TLRPC.Chat M0;
        boolean z2;
        int i6;
        boolean z3;
        mj3 mj3Var;
        int i7;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i8;
        if (getParentActivity() != null) {
            boolean z4 = qa9Var instanceof rk3;
            if (z4) {
                rk3 rk3Var = (rk3) qa9Var;
                int i9 = rk3Var.h;
                if (i9 == 7 || i9 == 8) {
                    ke7 ke7Var = getMessagesController().N[i9 == 7 ? (char) 0 : (char) 1];
                    if (ke7Var != null) {
                        i7 = ke7Var.a;
                        J = rk3Var.J(i);
                        if (this.E2 == null && rk3Var.n && qa9Var.d(i) == 21) {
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
                                    if (this.actionBar.z(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new gk3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.z(null)) {
                                    g5(j8, view);
                                    return;
                                }
                                qa9Var2 = qa9Var;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                a77Var = null;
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
                                        showDialog(new p8b(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                qa9Var2 = qa9Var;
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
                                    showDialog(new ny5(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (gd2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new ny5(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i8 = 0;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                a77Var = null;
                                i4 = i7;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        qa9Var2 = qa9Var;
                        i8 = 0;
                        i2 = i8;
                        z = false;
                        i3 = 0;
                        a77Var = null;
                        i4 = i7;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i7 = 0;
                J = rk3Var.J(i);
                if (this.E2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                qa9Var2 = qa9Var;
                i8 = 0;
                i2 = i8;
                z = false;
                i3 = 0;
                a77Var = null;
                i4 = i7;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                qa9Var2 = qa9Var;
                mj3 mj3Var2 = this.D0;
                if (mj3Var2 == null || qa9Var2 != (z0aVar = mj3Var2.e0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    a77Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = z0aVar.I(i);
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
                        E = ig3.E(encryptedChat.id);
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = encryptedChat;
                        }
                    } else {
                        if (I instanceof a77) {
                            a77Var2 = (a77) I;
                            long B0 = a77.B0(a77Var2.k);
                            int e1 = a77Var2.e1();
                            j = 0;
                            j5 = gd2.c0(getMessagesController().M0(Long.valueOf(-B0))) ? a77.b2(a77Var2.K1, a77Var2.k, true, false) : 0L;
                            mj3 mj3Var3 = this.D0;
                            if (mj3Var3 != null) {
                                z0a z0aVar2 = mj3Var3.e0;
                                z0aVar2.k0.a(z0aVar2.a0);
                            }
                            i5 = e1;
                            j4 = B0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                mj3 mj3Var4 = this.D0;
                                if (mj3Var4 != null && !mj3Var4.e0.K.isEmpty()) {
                                    this.Y.r.setText(str3);
                                    this.Y.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    eo7 eo7Var = new eo7(this, getParentActivity());
                                    eo7Var.I0(str3, true);
                                    eo7Var.show();
                                }
                            } else if (I instanceof tv2) {
                                tv2 tv2Var = (tv2) I;
                                jj.u(this, tv2Var.i, tv2Var.j, (String) tv2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (xi3Var = this.H3) != null && (xi3Var.getFragment() instanceof r3c)) {
                                j4 = -((r3c) this.H3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                a77Var2 = null;
                            }
                            i5 = 0;
                            a77Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.y()) {
                            if (this.actionBar.z("search_dialogs_action_mode") && i5 == 0 && !z) {
                                g5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        a77Var = a77Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    a77Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    a77Var = a77Var2;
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
                                    mj3 mj3Var5 = this.D0;
                                    if (mj3Var5 != null && qa9Var2 == mj3Var5.e0) {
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
                            gk3 gk3Var = new gk3(bundle2);
                            gk3Var.Z2 = this;
                            gk3Var.E2 = this.E2;
                            presentFragment(gk3Var);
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
                        r3c r3cVar = new r3c(bundle3);
                        r3cVar.M0 = this;
                        presentFragment(r3cVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (ig3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (ig3.D(j3)) {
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
                        mj3 mj3Var6 = this.D0;
                        if (mj3Var6 != null) {
                            mj3Var6.e0.Q(this.Y1, tLObject);
                        }
                        this.Z1 = null;
                    }
                } else {
                    e3();
                }
                boolean z5 = (xd6.a0 || this.l2 || (hl.P1() && i2 != 0) || !oa6.e(64) || this.a3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (hl.P1() && ((!getMessagesController().v2(j3) || !z5) && this.r2.a == j3 && ((mj3Var = this.D0) == null || qa9Var2 != mj3Var.e0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.r0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (dp1.m(1, fragmentStack) instanceof cv1)) {
                            ((cv1) dp1.m(1, fragmentStack)).ia();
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
                mj3 mj3Var7 = this.D0;
                if (mj3Var7 != null && mj3Var7.B0) {
                    mj3Var7.S(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().Q3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", wec.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    qma qmaVar = this.E0;
                    if (qmaVar == null) {
                        qmaVar = new qma(this);
                        this.E0 = qmaVar;
                    }
                    presentFragment(new lo6(bundle5, qmaVar));
                    return;
                }
                if (this.p2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(lq7.s, new Object[0]);
                        cv1 cv1Var = new cv1(bundle4);
                        B3(cv1Var, a77Var);
                        presentFragment(cv1Var);
                        return;
                    }
                    return;
                }
                this.B3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-j3));
                    TLRPC.Dialog S0 = getMessagesController().S0(j3);
                    boolean V = gd2.V(M02);
                    boolean z6 = S0 != null && S0.view_forum_as_messages;
                    if (this.a3 == j || M02 == null) {
                        z2 = z6;
                        i6 = 0;
                    } else {
                        z2 = z6;
                        i6 = qp2.b(this.currentAccount, -M02.id);
                    }
                    if (i6 == 3) {
                        showDialog(new ny5(getParentActivity(), M02, null, this, this.resourceProvider));
                        return;
                    }
                    if (i6 == 4) {
                        ls2.u(null, V ? 2131751887 : 2131751884, e31.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (M02 == null || !(((z3 = M02.monoforum) || M02.forum) && j6 == j)) {
                        if (gd2.Y(M02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", M02.id);
                            presentFragment(new gk3(bundle6));
                            return;
                        }
                        cv1 cv1Var2 = new cv1(bundle4);
                        if (j6 != j) {
                            up4.a(cv1Var2, th7.a(j3, j6));
                        }
                        if (z4 && ig3.D(j3) && getMessagesController().R.f(j3) == null) {
                            qu6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.z0;
                            mediaDataController.p1();
                            if (document != null) {
                                cv1Var2.aa = document;
                                cv1Var2.ba = true;
                            }
                        }
                        if (hl.P1()) {
                            xi3 xi3Var2 = this.H3;
                            if (xi3Var2.a != null) {
                                xi3Var2.a();
                            }
                        }
                        B3(cv1Var2, a77Var);
                        presentFragment(cv1Var2);
                        return;
                    }
                    if (z3) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !gd2.A(this.currentAccount, M02, 24));
                        cv1 cv1Var3 = new cv1(bundle4);
                        B3(cv1Var3, a77Var);
                        presentFragment(cv1Var3);
                        return;
                    }
                    if (gd2.a(M02)) {
                        cv1 cv1Var4 = new cv1(bundle4);
                        up4.a(cv1Var4, th7.a(-M02.id, getMessagesController().Y3.getLong(uv6.n(M02.id, "forumlasttopic"), 1L)));
                        presentFragment(cv1Var4);
                        return;
                    }
                    if (!oa6.e(64) || this.a3 != j) {
                        if (!z2) {
                            presentFragment(new r3c(bundle4));
                            return;
                        }
                        cv1 cv1Var5 = new cv1(bundle4);
                        B3(cv1Var5, a77Var);
                        presentFragment(cv1Var5);
                        return;
                    }
                    if (!z5) {
                        if (!z2) {
                            presentFragment(new r3c(bundle4));
                            return;
                        }
                        cv1 cv1Var6 = new cv1(bundle4);
                        B3(cv1Var6, a77Var);
                        presentFragment(cv1Var6);
                        return;
                    }
                    if (this.l2) {
                        return;
                    }
                    if (z2) {
                        cv1 cv1Var7 = new cv1(bundle4);
                        B3(cv1Var7, a77Var);
                        presentFragment(cv1Var7);
                        return;
                    }
                    xi3 xi3Var3 = this.H3;
                    ej3 ej3Var = xi3Var3.a;
                    if (ej3Var == null || (-ej3Var.a) != j3) {
                        ck3 ck3Var = this.f0[0].a;
                        ck3Var.w3 = 0.0f;
                        ck3Var.x3 = ck3Var.v3;
                        ck3Var.y3 = ck3Var.p3 != 0.0f;
                        ej3 ej3Var2 = new ej3(bundle4);
                        ej3Var2.N0 = this;
                        final xi3 xi3Var4 = this.H3;
                        zm5 parentLayout = getParentLayout();
                        pn pnVar = xi3Var4.n;
                        if (!xi3Var4.r) {
                            xi3Var4.x = parentLayout;
                            ej3Var2.onFragmentCreate();
                            ej3Var2.setInPreviewMode(true);
                            ej3Var2.setParentLayout(parentLayout);
                            View performCreateView = ej3Var2.performCreateView(xi3Var4.getContext());
                            ej3Var2.onResume();
                            xi3Var4.b = performCreateView;
                            xi3Var4.addView(performCreateView);
                            final ej3 ej3Var3 = xi3Var4.a;
                            ecb ecbVar = ej3Var2.e;
                            xi3Var4.c = ecbVar;
                            xi3Var4.addView(ecbVar);
                            xi3Var4.a = ej3Var2;
                            hq9.R = j;
                            hq9.R = -ej3Var2.a;
                            if (ej3Var2.getActionBar() != null) {
                                a actionBar = ej3Var2.getActionBar();
                                xi3Var4.d = actionBar;
                                xi3Var4.addView(actionBar);
                                xi3Var4.d.f1 = new j99(xi3Var4, (byte) 16);
                            }
                            if (ej3Var3 != null) {
                                final ej3 ej3Var4 = xi3Var4.a;
                                if (qia.c()) {
                                    pta ptaVar = xi3Var4.y;
                                    if (ptaVar != null) {
                                        ptaVar.d();
                                    }
                                    ej3Var4.onTransitionAnimationStart(true, false);
                                    xi3Var4.F = ej3Var3;
                                    xi3Var4.w = true;
                                    pnVar.d();
                                    pta ptaVar2 = new pta(new yl4(0.0f));
                                    xi3Var4.y = ptaVar2;
                                    ptaVar2.m = dp1.j(1000.0f, 400.0f, 1.0f);
                                    hq9.f(ej3Var3, ej3Var4, 0.0f);
                                    xi3Var4.y.b(new h10(xi3Var4, (byte) 14));
                                    xi3Var4.y.a(new dt3() { // from class: fq9
                                        @Override // dt3
                                        public final void a(pta ptaVar3, boolean z7, float f, float f2) {
                                            xi3 xi3Var5 = xi3.this;
                                            if (xi3Var5.y == null) {
                                                return;
                                            }
                                            xi3Var5.y = null;
                                            ej3 ej3Var5 = ej3Var4;
                                            ej3Var5.onTransitionAnimationEnd(true, false);
                                            ej3 ej3Var6 = ej3Var3;
                                            hq9.f(ej3Var6, ej3Var5, 1.0f);
                                            xi3Var5.w = false;
                                            xi3Var5.F = null;
                                            ej3Var6.onPause();
                                            ej3Var6.onFragmentDestroy();
                                            xi3Var5.removeView(ej3Var6.getFragmentView());
                                            xi3Var5.removeView(ej3Var6.getActionBar());
                                            xi3Var5.n.e();
                                        }
                                    });
                                    xi3Var4.y.h();
                                } else {
                                    ej3Var4.onTransitionAnimationStart(true, false);
                                    ej3Var4.onTransitionAnimationEnd(true, false);
                                    hq9.f(ej3Var3, ej3Var4, 1.0f);
                                    xi3Var4.w = false;
                                    xi3Var4.F = null;
                                    ej3Var3.onPause();
                                    ej3Var3.onFragmentDestroy();
                                    xi3Var4.removeView(ej3Var3.getFragmentView());
                                    xi3Var4.removeView(ej3Var3.getActionBar());
                                    pnVar.e();
                                }
                            } else if (!xi3Var4.f) {
                                xi3Var4.f = true;
                                if (qia.c()) {
                                    pnVar.d();
                                    xi3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    xi3Var4.e = 0.0f;
                                    xi3Var4.e(true);
                                    xi3Var4.g();
                                    ej3Var2.onTransitionAnimationStart(true, false);
                                    xi3Var4.h.addUpdateListener(new q79(xi3Var4, (byte) 5));
                                    xi3Var4.h.addListener(new fh8((Object) xi3Var4, (Object) ej3Var2, (byte) 11));
                                    xi3Var4.h.setDuration(250L);
                                    xi3Var4.h.setInterpolator(v43.f);
                                    xi3Var4.h.setStartDelay(qia.o() >= 2 ? 50L : 150L);
                                    xi3Var4.h.start();
                                } else {
                                    xi3Var4.e(true);
                                    ej3Var2.onTransitionAnimationStart(true, false);
                                    ej3Var2.onTransitionAnimationEnd(true, false);
                                    xi3Var4.e = 1.0f;
                                    xi3Var4.g();
                                    xi3Var4.d(false);
                                }
                            }
                            ej3Var2.setPreviewDelegate(new pi9(xi3Var4, (byte) 10));
                            WeakHashMap weakHashMap = hlc.a;
                            xkc.c(xi3Var4);
                        }
                    } else {
                        xi3Var3.a();
                    }
                    mj3 mj3Var8 = this.D0;
                    if (mj3Var8 != null) {
                        mj3Var8.T();
                    }
                }
            }
        }
    }

    public final void B5() {
        ni5 ni5Var;
        boolean k5 = getMessagesController().k5();
        if (this.R3 != k5) {
            t5();
            if (!this.R3 && k5 && (ni5Var = this.q0) != null) {
                ni5Var.w();
            }
            this.R3 = k5;
        }
        br4 br4Var = this.u0;
        if (br4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            br4Var.setImageResource(R.drawable.floating_check);
            this.u0.setContentDescription(xd6.M0(2131751311, null));
        } else {
            br4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.u0.setContentDescription(xd6.M0(2131748016, null));
        }
    }

    public final void C2(CharSequence charSequence) {
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                lia liaVar = new lia(getParentActivity(), getResourceProvider());
                this.I2 = liaVar;
                byte b = 11;
                liaVar.setLayoutClickListener(new ih3(this, b));
                this.I2.setOnModeChangeListener(new jh3(this, b));
                ni3 ni3Var = this.D1;
                lia liaVar2 = this.I2;
                if (liaVar2 == null) {
                    ni3Var.getClass();
                } else {
                    ni3Var.v2 = liaVar2;
                    ni3Var.addView(liaVar2, 0, rwe.e(-1, 48, 51));
                    ni3Var.V3 = false;
                    ni3Var.S();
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
                    lia liaVar3 = this.I2;
                    liaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        liaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        lia liaVar4 = this.I2;
                        liaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            liaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            this.D1.setOverrideHint(xd6.M0(y3() ? 2131754447 : 2131745182, null));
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
        gr3 gr3Var;
        if (Build.VERSION.SDK_INT < 31 || (gr3Var = this.q4) == null) {
            return;
        }
        if (uxd.a(i, 4)) {
            int M = hl.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.m4) - hl.M(8.0f);
            int M2 = measuredHeight - hl.M(56.0f);
            int M3 = hl.M(this.L ? 81.0f : 0.0f) + hl.M(48.0f) + this.actionBar.getMeasuredHeight();
            tj3 tj3Var = this.A0;
            boolean z = false;
            int measuredHeight2 = M3 + ((tj3Var == null || tj3Var.getVisibility() != 0) ? 0 : this.A0.getMeasuredHeight());
            jk3 jk3Var = this.L1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((jk3Var == null || jk3Var.getVisibility() != 0) ? 0 : this.L1.getSumHeightOfAllVisibleChild()) + ((int) this.O);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.A4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), hl.V1(this.b.e, sumHeightOfAllVisibleChild, hl.M(30.0f) + measuredHeight3 + (this.a0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.X;
            RectF rectF = this.B4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, oa6.e(262144) ? 0.0f : -hl.M(48.0f));
            } else {
                if (this.D1 != null && this.A1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - E2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, oa6.e(262144) ? 0.0f : -hl.M(48.0f));
                }
                gr3Var.g(z ? 2 : 1, this.z4);
            }
            z = true;
            gr3Var.g(z ? 2 : 1, this.z4);
        }
        gr3Var.e(this.y4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    public final boolean C4(View view, int i, float f, qa9 qa9Var) {
        z0a z0aVar;
        z0a z0aVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof fl3) && qa9Var.d(i) != 21) {
            if (!this.actionBar.y() && !hl.P1() && !this.n2 && (view instanceof ag3)) {
                ag3 ag3Var = (ag3) view;
                if (!getMessagesController().v2(ag3Var.getDialogId()) && !this.H3.c() && ag3Var.b0(f)) {
                    return b5(ag3Var);
                }
            }
            xi3 xi3Var = this.H3;
            if (xi3Var == null || !xi3Var.c()) {
                mj3 mj3Var = this.D0;
                char c = 1;
                if (mj3Var != null && qa9Var == (z0aVar2 = mj3Var.e0)) {
                    Object I = z0aVar2.I(i);
                    mj3 mj3Var2 = this.D0;
                    if (!mj3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = xd6.M0(2131752011, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                idVar.U = xd6.a0("ClearSearchSingleChatAlertText", null, 2131752010, up4.j(this.currentAccount, chat, false));
                            } else {
                                idVar.U = xd6.a0("ClearSearchSingleChatAlertText", null, 2131752010, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                idVar.U = xd6.a0("ClearSearchSingleChatAlertText", null, 2131752010, xd6.M0(2131745621, null));
                            } else {
                                idVar.U = xd6.a0("ClearSearchSingleUserAlertText", null, 2131752008, wv2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            idVar.U = xd6.a0("ClearSearchSingleUserAlertText", null, 2131752008, wv2.m(0, X1.first_name, X1.last_name));
                            E = ig3.E(r14.id);
                        }
                        alertDialog$Builder.j(xd6.M0(2131752012, null), new l02((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        showDialog(idVar);
                        TextView textView = (TextView) idVar.c(-1);
                        if (textView != null) {
                            vsb.X(textView, xrb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    mj3Var = mj3Var2;
                }
                if (mj3Var == null || qa9Var != (z0aVar = mj3Var.e0)) {
                    Object J = ((rk3) qa9Var).J(i);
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
                                r3c r3cVar = new r3c(bundle);
                                r3cVar.M0 = this;
                                presentFragment(r3cVar);
                                return false;
                            }
                        } else {
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                A4(view);
                                return false;
                            }
                            if (!this.actionBar.y() || !G3(dialog)) {
                                g5(dialog.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.n2) {
                        B4(view, i, qa9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof qy8) || z0aVar.N(i)) ? 0L : ((qy8) view).getDialogId();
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
        ui3 ui3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i;
        ui3Var.setAlpha(f4 * f5);
        if (this.L || this.N) {
            float i2 = Utilities.i((-this.O) / hl.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (this.L || !this.N) {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -q3()) + this.y3)) - hl.M(8.0f));
                this.F0.l(!this.H3.c(), i2);
                if (this.N) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.I0;
                }
            } else {
                this.F0.setTranslationY((-hl.M(81.0f)) - hl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -q3()) + (-hl.M(81.0f))) - hl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                ui3 ui3Var2 = this.F0;
                ui3Var2.setClipTop((int) (hl.m - ui3Var2.getY()));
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
        aVar.getTitlesContainer().setPivotY(hl.m);
        this.actionBar.getTitlesContainer().setPivotX(hl.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-hl.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.w3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    @Override // fm4
    public final List D() {
        return Arrays.asList(new em4(xd6.M0(2131751605, null)), new em4(xd6.M0(2131752033, null), new dh3(this, (byte) 28)), new em4(xd6.M0(2131751606, null), new dh3(this, (byte) 29)));
    }

    public final String D2() {
        ArrayList arrayList = this.K2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return xd6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(xd6.M0(2131745621, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? ig3.k(i2, longValue) : ig3.r(i2, longValue));
            }
        }
        return xd6.a0(null, null, 2131745159, sb.toString());
    }

    public final boolean D3() {
        return this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2();
    }

    public final void D4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (wec.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new p03((byte) 12));
        jw5 K = jw5.K(this, view);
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
                int i3 = xrb.i6;
                Drawable Y = xrb.Y(getThemedColor(i3), 0, 0);
                rsb M = vsb.M(i3);
                trb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                vsb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = wec.h(intValue).f();
                rb0 rb0Var = new rb0((trb) null);
                rb0Var.q(f);
                rj3 rj3Var = new rj3(this, getParentActivity(), z);
                linearLayout.addView(rj3Var, rwe.t(34, 34, 16, 12, 0, 0, 0));
                de0 de0Var = new de0(getParentActivity());
                if (z) {
                    de0Var.setScaleX(0.833f);
                    de0Var.setScaleY(0.833f);
                }
                de0Var.setRoundRadius(hl.M(16.0f));
                de0Var.getImageReceiver().d = intValue;
                de0Var.g(f, rb0Var);
                rj3Var.addView(de0Var, rwe.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                vsb.X(textView, xrb.j5, getResourceProvider());
                textView.setText(jfc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, rwe.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ae((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, rwe.o(lq7.F3, 48));
            }
        }
        ShapeDrawable b0 = xrb.b0(hl.M(24.0f), getThemedColor(xrb.d6));
        b0.getPaint().setShadowLayer(hl.M(6.0f), 0.0f, hl.M(1.0f), xrb.p1(0.15f, -16777216));
        K.E.set(-hl.M(4.0f), -hl.M(4.0f), -hl.M(4.0f), -hl.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -hl.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void D5(boolean z) {
        a aVar;
        boolean z2;
        z9b u3;
        ArrayList arrayList;
        if (this.F0 == null || this.J != null) {
            return;
        }
        xi3 xi3Var = this.H3;
        if ((xi3Var != null && xi3Var.c()) || this.s3 || (aVar = this.actionBar) == null || aVar.y() || this.n2) {
            return;
        }
        qfb qfbVar = qfb.H2;
        int i = 0;
        if ((qfbVar != null && qfbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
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
                this.K.addListener(new mn2(this, b2));
                this.K.setDuration(200L);
                this.K.setInterpolator(v43.f);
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
                ofFloat2.addUpdateListener(new lj3(this, f, z2, p3));
                this.J.addListener(new dj3(this, z2, b));
                this.J.setDuration(200L);
                this.J.setInterpolator(v43.f);
                this.J.start();
                return;
            }
            this.L = z2;
            ui3 ui3Var = this.F0;
            if ((z2 || this.M) && !isInPreviewMode()) {
                b2 = 0;
            }
            ui3Var.setVisibility(b2);
            if (z2) {
                this.A3 = -hl.M(81.0f);
                V4(-p3());
            } else {
                V4(0.0f);
            }
            while (true) {
                fk3[] fk3VarArr = this.f0;
                if (i >= fk3VarArr.length) {
                    break;
                }
                fk3 fk3Var = fk3VarArr[i];
                if (fk3Var != null) {
                    fk3Var.a.requestLayout();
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
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + hl.M(9.0f) + hl.M(7.0f) + hl.M(2.0f));
        }
        long j = this.a3;
        int i = this.m4;
        return j != 0 ? hl.M(72.0f) + i : i + this.o4;
    }

    public final boolean E3() {
        return this.Y2 == 1;
    }

    public final void E4() {
        try {
            ((p59) ((rb0) this.O1.h.getImageReceiver().n0).K).C(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.h4 == null) {
            cq5 cq5Var = new cq5(0, true, true);
            this.h4 = cq5Var;
            cq5Var.I = true;
            cq5Var.a = this;
            cq5Var.b = new qj3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = ef7.s1(this.currentAccount).X1(Long.valueOf(wec.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = wec.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        s12 s12Var = this.h4.c;
        if (s12Var != null) {
            s12Var.I0();
        }
        cq5 cq5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        cq5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new dh3(this, (byte) 5), new fh3(this, b), 0);
    }

    public final void E5(int i, boolean z) {
        if (this.A0 == null || this.T0 != 0 || this.n2) {
            return;
        }
        this.U3 = i;
        ke7 w3 = w3();
        this.U3 = -1;
        boolean z2 = false;
        boolean z3 = w3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(w3);
        tj3 tj3Var = this.A0;
        if (z && tj3Var.getVisibility() == 0) {
            z2 = true;
        }
        tj3Var.m(z3, z2);
    }

    public final boolean F2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i >= arrayList.size()) {
                return true;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (M0 != null && !gd2.l(M0)) {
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
        if (!jfc.w(X1)) {
            return false;
        }
        ArrayList l = ef7.s1(this.currentAccount).h4.l(-X1.id);
        return (l == null || l.isEmpty()) && ef7.s1(this.currentAccount).h4.e(-X1.id);
    }

    public final void F4() {
        if (this.R3) {
            ni5 ni5Var = this.q0;
            if (ni5Var != null) {
                ni5Var.f(true);
            }
            wx n = ef7.s1(this.currentAccount).O1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new s66(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                qfb D = qfb.D(getParentActivity(), this.currentAccount);
                D.y = new oi3(this);
                D.R(null);
                return;
            }
        }
        ni5 ni5Var2 = this.r0;
        if (ni5Var2 != null) {
            if (ni5Var2.W) {
                return;
            } else {
                hl.C2(ni5Var2);
            }
        }
        SpannableStringBuilder O2 = hl.O2(xd6.N0("StoriesPremiumHint2").replace('\n', ' '), xrb.xj, 0, new oh3(this, (byte) 16), null);
        ni5 ni5Var3 = new ni5(getParentActivity(), 2);
        ni5Var3.r(8.0f);
        ni5Var3.d = 8000L;
        ni5Var3.j(true);
        ni5Var3.q(true);
        ni5Var3.h = hl.q.x - hl.M(148.0f);
        ni5Var3.u(O2);
        ni5Var3.o(1.0f, -40.0f);
        ni5Var3.i(getThemedColor(xrb.wj));
        this.r0 = ni5Var3;
        ni5Var3.setTranslationY((-this.m4) - this.o4);
        ((ViewGroup) this.fragmentView).addView(this.r0, rwe.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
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
            int i5 = ef7.s5;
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
                mj3 mj3Var = this.D0;
                recyclerView = mj3Var != null ? mj3Var.b0 : null;
            } else {
                fk3[] fk3VarArr = this.f0;
                if (fk3VarArr != null) {
                    ck3 ck3Var = i6 < fk3VarArr.length ? fk3VarArr[i6].a : null;
                    if (ck3Var != null) {
                        r6 = fk3VarArr[i6].getVisibility() == 0 ? this.f0[i6] : null;
                    }
                    recyclerView = ck3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = ef7.s5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof ag3;
                        ArrayList arrayList = this.K2;
                        if (z2 && (this.D0 == null || recyclerView.getAdapter() != this.D0.e0)) {
                            ag3 ag3Var = (ag3) childAt;
                            int i9 = ef7.s5;
                            if ((i & i4) != 0) {
                                ag3Var.c0(this.actionBar.y(), true);
                                if (this.U1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                ag3Var.e0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (ag3Var.k0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.f0[i6].a() && hl.P1()) {
                                    i2 = i6;
                                    ag3Var.setDialogSelected(ag3Var.getDialogId() == this.r2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    ag3Var.e0(arrayList.contains(Long.valueOf(ag3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof tec)) {
                                    ((tec) childAt).i(i);
                                } else if (childAt instanceof qy8) {
                                    qy8 qy8Var = (qy8) childAt;
                                    qy8Var.C(i);
                                    if (arrayList != null) {
                                        qy8Var.y(arrayList.contains(Long.valueOf(qy8Var.getDialogId())), false);
                                    }
                                }
                                if (!this.U1 && (childAt instanceof ra9)) {
                                    ra9 ra9Var = (ra9) childAt;
                                    childCount = ra9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = ra9Var.getChildAt(i3);
                                        if (childAt2 instanceof hi5) {
                                            ((hi5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof tec)) {
                        }
                        if (!this.U1) {
                            ra9 ra9Var2 = (ra9) childAt;
                            childCount = ra9Var2.getChildCount();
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
        xm8 xm8Var;
        ji3 ji3Var;
        z0a z0aVar;
        nsb nsbVar;
        mj3 mj3Var = this.D0;
        if (mj3Var != null && (z0aVar = mj3Var.e0) != null && (nsbVar = z0aVar.l0) != null) {
            int childCount = nsbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = nsbVar.getChildAt(i);
                if (childAt instanceof hi5) {
                    hi5 hi5Var = (hi5) childAt;
                    rb0 rb0Var = hi5Var.c;
                    boolean D = ig3.D(hi5Var.f);
                    int i2 = hi5Var.h;
                    if (D) {
                        TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(hi5Var.f));
                        hi5Var.e = X1;
                        rb0Var.q(X1);
                    } else {
                        rb0Var.p(ef7.s1(i2).M0(Long.valueOf(-hi5Var.f)));
                        hi5Var.e = null;
                    }
                    hi5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                fk3[] fk3VarArr = this.f0;
                if (i3 >= fk3VarArr.length) {
                    break;
                }
                fk3 fk3Var = fk3VarArr[i3];
                if (fk3Var != null && (ji3Var = fk3Var.n) != null) {
                    ji3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.I(getThemedColor(xrb.G8), true);
            this.actionBar.J(getThemedColor(xrb.E8), false, true);
            this.actionBar.J(getThemedColor(xrb.F8), true, true);
            this.actionBar.K(getThemedColor(xrb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(xrb.qi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.D4) {
                this.D4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            ul ulVar = this.F3;
            if (ulVar != null) {
                ulVar.k(Integer.valueOf(themedColor2));
            }
            zm zmVar = this.G3;
            if (zmVar != null) {
                zmVar.setColor(themedColor2);
            }
        }
        fl3 fl3Var = this.O1;
        if (fl3Var != null) {
            xrb.F1(fl3Var.getBackground(), xrb.w0(null, xrb.i6, false), true);
        }
        r7 r7Var = this.n0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(xrb.v8));
        }
        ni3 ni3Var = this.D1;
        if (ni3Var != null) {
            ni3Var.updateColors();
        }
        tj3 tj3Var = this.A0;
        if (tj3Var != null) {
            jl0 jl0Var = tj3Var.G0;
            if (jl0Var != null) {
                jl0Var.updateColors();
            }
            jo0 jo0Var = tj3Var.A0;
            if (jo0Var != null) {
                jo0Var.e();
            }
            tj3Var.invalidate();
        }
        vi4 vi4Var = this.c0;
        if (vi4Var != null) {
            vi4Var.updateColors();
        }
        mj3 mj3Var2 = this.D0;
        if (mj3Var2 != null && (xm8Var = mj3Var2.s0) != null) {
            xm8Var.c();
        }
        tmc tmcVar = this.b0;
        if (tmcVar != null) {
            tmcVar.updateColors();
        }
        vz9 vz9Var = this.a0;
        if (vz9Var != null) {
            vz9Var.updateColors();
        }
        if (this.L0 != null) {
            int o = fn2.o(getThemedColor(xrb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            tb tbVar = this.L0;
            if (!z) {
                tbVar.setForeground(new ColorDrawable(o));
            } else if (((ColorDrawable) tbVar.getForeground()).getColor() != o) {
                ((ColorDrawable) this.L0.getForeground()).setColor(o);
            }
        }
        br4 br4Var = this.u0;
        if (br4Var != null) {
            br4Var.updateColors();
        }
        br4 br4Var2 = this.v0;
        if (br4Var2 != null) {
            br4Var2.updateColors();
        }
        int i4 = xrb.d6;
        this.t4.a(getThemedColor(i4));
        jk3 jk3Var = this.L1;
        if (jk3Var != null) {
            jk3Var.updateColors();
        }
        ik3 ik3Var = this.M1;
        if (ik3Var != null) {
            ik3Var.setColor(xrb.w0(null, i4, false));
        }
        li3 li3Var = this.J1;
        if (li3Var != null) {
            li3Var.updateColors();
        }
        li3 li3Var2 = this.H1;
        if (li3Var2 != null) {
            li3Var2.updateColors();
        }
        w5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        ui3 ui3Var = this.F0;
        if (ui3Var != null) {
            ui3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(xrb.Xl)) != this.C4) {
            this.C4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        sj3 sj3Var = this.Y;
        if (sj3Var != null) {
            sj3Var.updateColors();
        }
    }

    public final boolean G3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.f0[0].s;
            ke7 ke7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.y() || this.actionBar.z(null))) {
                ke7Var = getMessagesController().N[this.f0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (ke7Var == null) {
                return dialog.pinned;
            }
            if (ke7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean G4(fk3 fk3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (fk3Var != null && dialog != null) {
            if (!getMessagesController().p4.containsKey(Long.valueOf(dialog.id))) {
                if (J3(fk3Var)) {
                    return true;
                }
                ke7 r3 = r3(fk3Var);
                if (r3 != null) {
                    int i = r3.g;
                    int i2 = ef7.s5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (ig3.B(j) && (a1 = ef7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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
        ni3 ni3Var;
        if ((this.U0 <= 1 && ((ni3Var = this.D1) == null || ni3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !ig3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || gd2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        jj.r0(this, xd6.M0(2131745030, null), xd6.M0(2131745022, null), null);
        return false;
    }

    public final void H2() {
        hl.e3(new dh3(this, (byte) 7), 300L);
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

    public final boolean H4(fk3 fk3Var) {
        if (fk3Var == null) {
            return false;
        }
        if (J3(fk3Var)) {
            return true;
        }
        ke7 r3 = r3(fk3Var);
        if (r3 != null) {
            int i = r3.g;
            int i2 = ef7.s5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean I2(fk3 fk3Var) {
        if (this.H3.c()) {
            return false;
        }
        int i = (int) (-this.O);
        int p3 = p3();
        int q3 = q3();
        if (i == 0 || i == p3 || i == q3 || !fk3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (q3 >= i || i >= p3) {
            float i2 = this.w3 != 1.0f ? Utilities.i((-this.O) / hl.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.F0.C0;
            kp kpVar = fk3Var.b;
            if (i2 < f) {
                kpVar.z(-i);
                return true;
            }
            kpVar.z(q3 - i);
            return true;
        }
        int M = hl.M(48.0f);
        int i3 = i - q3;
        int i4 = M / 2;
        kp kpVar2 = fk3Var.b;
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
        } else if (gd2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().e0(-j, getMessagesController().X1(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (hl.P1()) {
            getNotificationCenter().k(lq7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final boolean J2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 == 15 || i2 == 16 || this.j2 != null || !this.u2) {
            return true;
        }
        if (!ig3.y(j)) {
            if (!ig3.B(j)) {
                return true;
            }
            if (this.V0 == 0 && !this.W0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xd6.M0(2131745316, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            int i3 = this.V0;
            if (i3 == 3) {
                idVar.U = xd6.M0(2131743735, null);
            } else if (i3 != 0) {
                idVar.U = xd6.M0(2131746895, null);
            } else {
                idVar.U = xd6.M0(2131748850, null);
            }
            alertDialog$Builder.g(xd6.M0(2131747550, null), null);
            showDialog(idVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
        if (!gd2.T(M02) || M02.megagroup) {
            return true;
        }
        if (!this.s2) {
            TLRPC.Chat M03 = ef7.s1(this.currentAccount).M0(Long.valueOf(j2));
            if ((gd2.n(M03) || M03.megagroup) && (i = this.V0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M04 = xd6.M0(2131745316, null);
        id idVar2 = alertDialog$Builder2.a;
        idVar2.S = M04;
        int i4 = this.V0;
        if (i4 == 3) {
            idVar2.U = xd6.M0(2131743736, null);
        } else if (i4 == 2) {
            idVar2.U = xd6.M0(2131746306, null);
        } else {
            idVar2.U = xd6.M0(2131752406, null);
        }
        alertDialog$Builder2.g(xd6.M0(2131747550, null), null);
        showDialog(idVar2);
        return false;
    }

    public final boolean J3(fk3 fk3Var) {
        return fk3Var != null && H3(fk3Var.s);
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
        throw new UnsupportedOperationException("Method not decompiled: gk3.J4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void K2(boolean z) {
        uo2 uo2Var;
        TLRPC.ChatFull chatFull;
        jk3 jk3Var = this.L1;
        if (jk3Var == null || (uo2Var = this.S1) == null || (chatFull = this.c3) == null) {
            return;
        }
        jk3Var.j(uo2Var, (this.a3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.S1.setTitle(xd6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final void K3() {
        d21 d21Var = new d21(getParentActivity(), this.resourceProvider);
        d21Var.h(R.raw.email_check_inbox, new String[0]);
        d21Var.b.setText(xd6.M0(2131742361, null));
        w21.g(this, d21Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void K4(long j, boolean z, ke7 ke7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean K3;
        int i3 = 0;
        int i4 = (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) ? 1 : 0;
        int K0 = this.f0[0].c.K0();
        if (ke7Var != null) {
            int i5 = ke7Var.j.get(j, TLObject.FLAG_31);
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
        if (ke7Var != null) {
            LongSparseIntArray longSparseIntArray = ke7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().F3(ke7Var);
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
                fk3 fk3Var = this.f0[0];
                gi3 gi3Var = fk3Var.c;
                if (fk3Var.s == 0 && x3() && this.f0[0].w == 2) {
                    i3 = 1;
                }
                gi3Var.g1(i3, (int) this.O);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                hl.e3(new dh3(this, (byte) 26), 200L);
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
    public final void L2(fk3 fk3Var) {
        final boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int K0 = fk3Var.c.K0();
        int M0 = fk3Var.c.M0();
        if (this.j3 || this.o3) {
            return;
        }
        tj3 tj3Var = this.A0;
        if (tj3Var != null && tj3Var.getVisibility() == 0 && this.A0.Q) {
            return;
        }
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            ub9 L = fk3Var.a.L(M0);
            boolean z5 = L != null && L.f == 11;
            this.d2 = z5;
            if (z5) {
                A3(false);
            }
        } else {
            this.d2 = false;
        }
        int i2 = fk3Var.s;
        if (i2 == 7 || i2 == 8) {
            ArrayList T0 = getMessagesController().T0();
            int i3 = fk3Var.h;
            if (i3 >= 0 && i3 < T0.size()) {
                int i4 = ((ke7) T0.get(fk3Var.h)).g;
                int i5 = ef7.s5;
                if ((i4 & 128) == 0 && ((abs > 0 && M0 >= n3(this.currentAccount, fk3Var.s, 1, this.U1).size() - 10) || (abs == 0 && !getMessagesController().U1.get(1)))) {
                    boolean z6 = getMessagesController().U1.get(1);
                    boolean z7 = !z6;
                    z = (z6 && getMessagesController().V1.get(1)) ? false : true;
                    z2 = z7;
                    if (abs > 0 || M0 < n3(this.currentAccount, fk3Var.s, this.Y2, this.U1).size() - 10) {
                        if (abs == 0 && ((i = fk3Var.s) == 7 || i == 8 || J3(fk3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z) {
                            hl.d3(new Runnable() { // from class: th3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    gk3 gk3Var = gk3.this;
                                    if (z3) {
                                        gk3Var.getMessagesController().d3(gk3Var.Y2, -1, 100, z4, null);
                                    }
                                    if (z) {
                                        gk3Var.getMessagesController().d3(1, -1, 100, z2, null);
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
                            hl.d3(new Runnable() { // from class: th3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    gk3 gk3Var = gk3.this;
                                    if (z3) {
                                        gk3Var.getMessagesController().d3(gk3Var.Y2, -1, 100, z4, null);
                                    }
                                    if (z) {
                                        gk3Var.getMessagesController().d3(1, -1, 100, z2, null);
                                    }
                                }
                            });
                        }
                    }
                    z4 = z9;
                    z3 = true;
                    if (z3) {
                    }
                    hl.d3(new Runnable() { // from class: th3
                        @Override // java.lang.Runnable
                        public final void run() {
                            gk3 gk3Var = gk3.this;
                            if (z3) {
                                gk3Var.getMessagesController().d3(gk3Var.Y2, -1, 100, z4, null);
                            }
                            if (z) {
                                gk3Var.getMessagesController().d3(1, -1, 100, z2, null);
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
        hl.d3(new Runnable() { // from class: th3
            @Override // java.lang.Runnable
            public final void run() {
                gk3 gk3Var = gk3.this;
                if (z3) {
                    gk3Var.getMessagesController().d3(gk3Var.Y2, -1, 100, z4, null);
                }
                if (z) {
                    gk3Var.getMessagesController().d3(1, -1, 100, z2, null);
                }
            }
        });
    }

    public final void L3(int i) {
        acc G = this.D0.r0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e e0 = rr0.e0(i2, j);
            if (e0 == null) {
                e0 = ProfileActivity.P2(j);
            }
            presentFragment(e0);
            return;
        }
        if (obj instanceof a77) {
            a77 a77Var = (a77) obj;
            Bundle bundle = new Bundle();
            long B0 = a77.B0(a77Var.k);
            TLRPC.Message message = a77Var.k;
            if (B0 >= 0) {
                bundle.putLong("user_id", a77.B0(message));
            } else {
                bundle.putLong("chat_id", -a77.B0(message));
            }
            bundle.putInt("message_id", a77Var.e1());
            cv1 cv1Var = new cv1(bundle);
            B3(cv1Var, a77Var);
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
        createBitmap.eraseColor(getThemedColor(xrb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / lq7.J2));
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
        u0a u0aVar = this.D0.r0;
        if (i < u0aVar.a0 || i >= u0aVar.b0) {
            obj = Boolean.FALSE;
        } else {
            acc G = u0aVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = xd6.M0(2131754165, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.a0(null, null, 2131754164, "\"" + jfc.r(user) + "\"");
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            alertDialog$Builder.j(xd6.M0(2131746040, null), new x72((Object) this, (Object) user, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void M4(boolean z) {
        fk3[] fk3VarArr = this.f0;
        if (fk3VarArr != null && !this.U1) {
            for (fk3 fk3Var : fk3VarArr) {
                if (fk3Var.getVisibility() == 0) {
                    if (z) {
                        ei3 ei3Var = fk3Var.y;
                        ei3Var.D();
                        ei3Var.A = true;
                    }
                    fk3Var.b(z);
                    L2(fk3Var);
                }
            }
        }
        tj3 tj3Var = this.A0;
        if (tj3Var == null || tj3Var.getVisibility() != 0) {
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
            fk3[] fk3VarArr = this.f0;
            if (i >= fk3VarArr.length) {
                return;
            }
            fk3 fk3Var = fk3VarArr[i];
            if (fk3Var != null) {
                ck3 ck3Var = fk3Var.a;
                ck3Var.setPadding(0, ck3Var.g3, 0, E2);
            }
            i++;
        }
    }

    public final void N3(fk3 fk3Var, View view, int i) {
        int i2;
        if (view instanceof p75) {
            return;
        }
        boolean z = view instanceof ag3;
        if (z) {
            ag3 ag3Var = (ag3) view;
            if (ag3Var.o2) {
                h5(ag3Var.getDialogId(), view);
                return;
            }
        }
        if (d3()) {
            C4(view, i, 0.0f, fk3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof pob)) {
            fk3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle l = ls2.l("forImport", true);
            l.putLongArray("result", new long[]{getUserConfig().e()});
            l.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                l.putString("title", string);
            }
            ze5 ze5Var = new ze5(l);
            ze5Var.Z = new hi3(this);
            presentFragment(ze5Var);
            return;
        }
        if ((view instanceof fl3) && ((i2 = fk3Var.s) == 7 || i2 == 8)) {
            pk3 pk3Var = (pk3) fk3Var.d.N.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (pk3Var == null || pk3Var.a != 17) ? null : pk3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                ke7 ke7Var = getMessagesController().N[fk3Var.s - 7];
                if (ke7Var != null) {
                    int i5 = ke7Var.a;
                    so4 so4Var = new so4(this, false);
                    so4Var.T1 = -1;
                    so4Var.X1 = "";
                    so4Var.Y1 = new ArrayList();
                    so4Var.a2 = "";
                    so4Var.c2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    so4Var.d2 = arrayList;
                    so4Var.u2 = -1;
                    so4Var.x2 = -5;
                    so4Var.T1 = i5;
                    so4Var.V1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    so4Var.b2 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().G0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((ke7) arrayList2.get(i4)).a == i5) {
                                so4Var.X1 = ((ke7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    so4Var.b1();
                    showDialog(so4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.y() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((ag3) view).Z1;
            hl.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        B4(view, i, fk3Var.d);
    }

    public final void N4(fk3 fk3Var) {
        int i;
        if (fk3Var.getVisibility() != 0) {
            return;
        }
        int i2 = fk3Var.d.w;
        if (fk3Var.s == 0 && x3() && fk3Var.a.getChildCount() == 0 && fk3Var.w == 2) {
            ((e76) fk3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        fk3Var.d.getClass();
        fk3Var.d.Q();
        int b = fk3Var.d.b();
        if (b == 1 && i2 == 1 && fk3Var.d.d(0) == 5) {
            fk3Var.b(true);
        } else {
            fk3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                fk3Var.E.b(i2);
            }
        }
        try {
            fk3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? fk3Var.x : null);
        } catch (Exception e) {
            ed4.g(e, true);
        }
        L2(fk3Var);
    }

    public final void O2() {
        ha2 ha2Var = this.A1;
        if (ha2Var != null) {
            ha2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + hl.M(9.0f) + hl.M(7.0f));
        }
    }

    public final void O3() {
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.T0 != 10) {
            if (ef7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(ls2.l("destroyAfterSelect", true)));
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
                arrayList2.add(th7.a(((Long) arrayList.get(i)).longValue(), 0L));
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
        animatorSet.setInterpolator(v43.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void P2() {
        fk3 fk3Var;
        float o3 = o3(true);
        tj3 tj3Var = this.A0;
        if (tj3Var != null) {
            boolean z = tj3Var.getAlpha() != o3;
            float S1 = hl.S1(0.98f, 1.0f, o3);
            this.A0.setAlpha(o3);
            this.A0.setScaleX(S1);
            this.A0.setScaleY(S1);
            this.A0.setVisibility(o3 > 0.0f ? 0 : 8);
            if (z && (fk3Var = this.f0[0]) != null) {
                fk3Var.a.requestLayout();
            }
        }
        n5();
    }

    public final void P3() {
        ef7.s1(this.currentAccount).Y3.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P4(int i) {
        eh4 eh4Var;
        tj3 tj3Var = this.A0;
        if (tj3Var == null) {
            r5(true, true);
            tj3Var = this.A0;
            if (tj3Var == null) {
                return;
            }
        }
        int tabsCount = tj3Var.getTabsCount() - 1;
        ArrayList T0 = getMessagesController().T0();
        int i2 = 0;
        while (true) {
            if (i2 >= T0.size()) {
                break;
            }
            if (((ke7) T0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        tj3 tj3Var2 = this.A0;
        if (tabsCount < 0) {
            tj3Var2.getClass();
        } else if (tabsCount < tj3Var2.getTabsCount()) {
            eh4Var = (eh4) tj3Var2.h.get(tabsCount);
            if (eh4Var != null) {
                tj3 tj3Var3 = this.A0;
                ArrayList arrayList = tj3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                tj3Var3.i((eh4) b00.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            fk3[] fk3VarArr = this.f0;
            if (fk3VarArr == null || fk3VarArr.length <= 0 || fk3VarArr[0].h != eh4Var.a) {
                this.A0.i(eh4Var, tabsCount);
                return;
            }
            return;
        }
        eh4Var = null;
        if (eh4Var != null) {
        }
    }

    public final void Q2() {
        float f = this.n.e;
        float S1 = hl.S1(0.2f, 1.0f, f);
        pi3 pi3Var = this.E1;
        if (pi3Var != null) {
            pi3Var.setScaleX(S1);
            this.E1.setScaleY(S1);
            this.E1.setAlpha(f);
            this.E1.setVisibility(f > 0.0f ? 0 : 8);
        }
        ha2 ha2Var = this.A1;
        if (ha2Var != null) {
            ha2Var.setAlpha(f);
            this.A1.setVisibility(f > 0.0f ? 0 : 8);
            this.A1.getFadeView().setAlpha(f);
            this.A1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void Q3(id[] idVarArr) {
        qp2.e(idVarArr, this, this.currentAccount, this.b3);
    }

    public final void Q4(boolean z, boolean z2) {
        xi3 xi3Var = this.H3;
        if (xi3Var == null || !xi3Var.c()) {
            int i = (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) ? 1 : 0;
            int i2 = (!this.L || z2 || this.F0.g()) ? 0 : -hl.M(81.0f);
            fk3[] fk3VarArr = this.f0;
            if (!z) {
                fk3VarArr[0].c.g1(i, i2);
                O4();
            } else {
                my6 my6Var = fk3VarArr[0].r;
                my6Var.b = 1;
                my6Var.k(i, i2, false, false);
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
        br4.d(this.actionBar.getBackButton(), Math.max(this.w3, f * s3 * (1.0f - this.c.e)));
    }

    public final void R3(id idVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        try {
            idVar.dismiss();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        if (tLObject == null) {
            jj.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(lq7.v1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
        jt jtVar = new jt((Object) this, j, (byte) 14);
        Pattern pattern = jj.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = wec.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            vsb.X(textView, xrb.j5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((xd6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            rb0 rb0Var = new rb0((trb) null);
            rb0Var.s(hl.M(12.0f));
            de0 de0Var = new de0(parentActivity);
            de0Var.setRoundRadius(hl.M(20.0f));
            frameLayout.addView(de0Var, rwe.d(40, 40.0f, (xd6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            se4.x(textView2, xrb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((xd6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(xd6.M0(2131748991, null));
            boolean z = xd6.a0;
            frameLayout.addView(textView2, rwe.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, rwe.d(-2, -2.0f, (xd6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                rb0Var.p(chat);
                de0Var.g(chat, rb0Var);
            } else if (jfc.B(user)) {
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
            textView.setText(hl.T2(str));
            alertDialog$Builder.j(xd6.M0(2131749011, null), new m0(jtVar, (byte) 10));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void R4(String str, boolean z) {
        j5(true, false, true, false);
        j0a j0aVar = this.Z;
        if (j0aVar != null) {
            j0aVar.b(true);
        }
        sj3 sj3Var = this.Y;
        if (sj3Var != null) {
            sj3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void S2() {
        br4.d(this.h0, irb.C(this.j0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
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
        for (fk3 fk3Var : this.f0) {
            ck3 ck3Var = fk3Var.a;
            for (int i = 0; i < ck3Var.getChildCount(); i++) {
                View childAt = ck3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= fk3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void T2() {
        br4.d(this.g0, irb.C(qia.r.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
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
        fk3 fk3Var = this.f0[0];
        fk3Var.d.H = z;
        if (z || !z2) {
            return;
        }
        boolean e0 = fk3Var.a.e0();
        fk3[] fk3VarArr = this.f0;
        if (e0) {
            fk3VarArr[0].a.post(new dh3(this, b));
        } else {
            fk3VarArr[0].d.f();
        }
    }

    public final void U2() {
        br4.d(this.k0, irb.C(this.T0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - s3(), 1.0f - this.c.e));
        ui3 ui3Var = this.F0;
        if (ui3Var != null) {
            ui3Var.invalidate();
        }
    }

    public final void U3(int i, jw5 jw5Var) {
        if (this.currentAccount != i) {
            jw5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            ak3 ak3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence = this.H2;
            ni3 ni3Var = this.D1;
            CharSequence fieldText = ni3Var != null ? ni3Var.getFieldText() : null;
            launchActivity.N0(i);
            gk3 gk3Var = new gk3(this.arguments);
            gk3Var.E2 = ak3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    gk3Var.X4(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        gk3Var.H2 = null;
                    } else {
                        gk3Var.H2 = charSequence;
                        gk3Var.G2 = null;
                        gk3Var.F2 = null;
                        if (gk3Var.D1 != null) {
                            gk3Var.C2(fieldText);
                        } else {
                            gk3Var.b4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                gk3Var.F2 = null;
            } else {
                gk3Var.F2 = arrayList;
                gk3Var.G2 = null;
                gk3Var.O2 = false;
                if (gk3Var.D1 != null) {
                    gk3Var.C2(fieldText);
                } else {
                    gk3Var.b4 = fieldText;
                }
            }
            launchActivity.u0(gk3Var, false, true);
        }
    }

    public final void U4(boolean z) {
        fk3 fk3Var;
        if (qia.o() <= 1 || !oa6.e(32768)) {
            return;
        }
        fk3[] fk3VarArr = this.f0;
        if (z) {
            if (fk3VarArr != null && (fk3Var = fk3VarArr[0]) != null) {
                fk3Var.setLayerType(2, null);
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
        if (fk3VarArr != null) {
            int i = 0;
            while (true) {
                fk3[] fk3VarArr2 = this.f0;
                if (i >= fk3VarArr2.length) {
                    break;
                }
                fk3 fk3Var2 = fk3VarArr2[i];
                if (fk3Var2 != null) {
                    fk3Var2.setLayerType(0, null);
                    fk3Var2.setClipChildren(true);
                    fk3Var2.setClipToPadding(true);
                    fk3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        ui3 ui3Var = this.F0;
        if (ui3Var != null) {
            ui3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    @Override // org.telegram.ui.ActionBar.e, nl6
    public final boolean V(MotionEvent motionEvent, boolean z) {
        xi3 xi3Var;
        tb tbVar;
        tj3 tj3Var;
        if (!this.s3 && (((xi3Var = this.H3) == null || !xi3Var.c()) && (((tbVar = this.L0) == null || tbVar.getVisibility() != 0) && ((tj3Var = this.A0) == null || !tj3Var.n)))) {
            if (motionEvent.getY() < this.actionBar.getMeasuredHeight() || (this.X && getMessagesController().E3())) {
                return true;
            }
            tj3 tj3Var2 = this.A0;
            boolean z2 = tj3Var2 == null || tj3Var2.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getFirstTabId();
            tj3 tj3Var3 = this.A0;
            boolean z3 = tj3Var3 == null || tj3Var3.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getLastTabId();
            qia.m(this.currentAccount);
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
        br4.d(this.m0, irb.C(this.b.e, 1.0f - s3(), 1.0f - this.c.e, this.d.e));
    }

    public final /* synthetic */ void V3() {
        ef7.s1(this.currentAccount).j0(null);
    }

    public final void V4(float f) {
        fk3[] fk3VarArr = this.f0;
        if (fk3VarArr != null) {
            int paddingTop = fk3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                fk3[] fk3VarArr2 = this.f0;
                if (i >= fk3VarArr2.length) {
                    break;
                }
                fk3VarArr2[i].a.setTopGlowOffset(paddingTop);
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
            zm zmVar = this.G3;
            float f2 = (int) f;
            float f3 = zmVar.f;
            zmVar.h = f2;
            zmVar.setTranslationY(f3 + f2);
            this.G3.setAlpha(xxe.a(currentActionBarHeight, 0.0f, 1.0f));
            this.G3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        Z2();
        this.fragmentView.invalidate();
    }

    public final void W2() {
        tb tbVar;
        boolean z = !this.l2 && ((tbVar = this.L0) == null || tbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8);
        h44 h44Var = this.K3;
        if (h44Var != null) {
            ((ol6) h44Var.b).F.a(z, true);
        }
    }

    public final /* synthetic */ void W3() {
        if (this.h4.g()) {
            ef7.s1(this.currentAccount).v4(0L, "USERPIC_SETUP");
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
        if (qia.o() != 0) {
            oa6.e(32768);
        }
        n5();
    }

    @Override // d94
    public final void X(float f, int i) {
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
        if (qia.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = qu6.d0(this.currentAccount).E;
            String o0 = PremiumPreviewFragment.o0(2);
            if (tL_help_premiumPromo != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_help_premiumPromo.video_sections.size()) {
                        i2 = -1;
                        break;
                    } else if (tL_help_premiumPromo.video_sections.get(i2).equals(o0)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    zc4.H(this.currentAccount).Y(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final void X2() {
        R2();
        br4.d(this.l0, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e));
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
        ef7 messagesController = getMessagesController();
        messagesController.j0 = false;
        messagesController.getNotificationCenter().k(lq7.r, Boolean.TRUE);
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
        String M0 = xd6.M0(s3() > 0.5f ? 2131745426 : 2131745533, null);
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
        if (i == 103 && gd2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || gd2.t0(chat2)) {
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
            v3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new Runnable() { // from class: rh3
                @Override // java.lang.Runnable
                public final void run() {
                    gk3.this.I4(i, j, chat2, z, z2);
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
        if (qia.o() <= 0) {
            boolean z = g11.a;
            return;
        }
        if (this.d4 != f) {
            boolean z2 = true;
            if (qia.o() > 1 && oa6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-hl.M(40.0f));
                ui3 ui3Var = this.F0;
                if (ui3Var != null) {
                    ui3Var.setTranslationX(f2);
                }
                sj3 sj3Var = this.Y;
                if (sj3Var != null) {
                    sj3Var.setTranslationX(f2);
                }
                xi3 xi3Var = this.H3;
                if (xi3Var == null || xi3Var.getFragmentView() == null || this.E) {
                    return;
                }
                this.H3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -hl.M(4.0f);
            float f4 = 1.0f - this.d4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            ui3 ui3Var2 = this.F0;
            if (ui3Var2 != null) {
                ui3Var2.setScaleX(f6);
                this.F0.setScaleY(f6);
                this.F0.setTranslationX(f5);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            sj3 sj3Var2 = this.Y;
            if (sj3Var2 != null) {
                sj3Var2.setTranslationX(f5);
                this.Y.setScaleX(f6);
                this.Y.setScaleY(f6);
            }
            xi3 xi3Var2 = this.H3;
            if (xi3Var2 == null || xi3Var2.getFragmentView() == null) {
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
        float a = 1.0f - xxe.a(((-this.O) - q3()) / hl.M(48.0f), 0.0f, 1.0f);
        float max = (this.T0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.w3, this.h.e)) * Math.max(this.b.e, (1.0f - s3()) * a);
        this.Y.setAlpha(max);
        this.Y.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final /* synthetic */ void Z3() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", wec.h(this.currentAccount).e());
        presentFragment(new cv1(bundle));
    }

    public final void Z4(fk3 fk3Var, float f) {
        if (this.U != f) {
            this.U = f;
            byte b = 0;
            if (f == 0.0f) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            fk3Var.a.setViewsOffset(f);
            fk3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= hl.M(90.0f) || this.V) {
                return;
            }
            ui3 ui3Var = this.F0;
            ValueAnimator valueAnimator = ui3Var.I0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                ui3Var.i(ui3Var.q0, true);
                this.V = true;
                getOrCreateStoryViewer().u(new oh3(this, b));
            }
        }
    }

    public final void a3() {
        if (this.a0 != null) {
            float f = (this.b0 != null ? 1.0f : 0.0f) * this.b.e;
            float S1 = hl.S1(0.98f, 1.0f, f);
            this.a0.setScaleX(S1);
            this.a0.setScaleY(S1);
            this.a0.setAlpha(f);
            this.a0.setVisibility(f > 0.0f ? 0 : 8);
        }
        tmc tmcVar = this.b0;
        fm0 fm0Var = this.s;
        if (tmcVar != null) {
            float f2 = 1.0f - fm0Var.e;
            tmcVar.setAlpha(f2);
            this.b0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        vi4 vi4Var = this.c0;
        if (vi4Var != null) {
            float f3 = fm0Var.e;
            vi4Var.setAlpha(f3);
            this.c0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final void a4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        qu6 d0 = qu6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new aa7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void a5() {
        getContactsController().B();
        yr yrVar = new yr(getParentActivity(), this.currentAccount, getResourceProvider(), new ie3(this, r1, (byte) 2), new lh3(r1, (byte) 0));
        nx0 i = tn8.i(getParentActivity(), false, 1, getResourceProvider());
        i.O = yrVar;
        i.U0 = (byte) 49;
        i.show();
        nx0[] nx0VarArr = {i};
        i.L(xrb.h5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.Zk));
        hashSet.add(Integer.valueOf(xrb.Yk));
        hashSet.add(Integer.valueOf(xrb.dl));
        hashSet.add(Integer.valueOf(xrb.cl));
        hashSet.add(Integer.valueOf(xrb.bl));
        hashSet.add(Integer.valueOf(xrb.al));
        hashSet.add(Integer.valueOf(xrb.Ti));
        hashSet.add(Integer.valueOf(xrb.g8));
        hashSet.add(Integer.valueOf(xrb.Ne));
        hashSet.add(Integer.valueOf(xrb.Jj));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.Me));
        hashSet.add(Integer.valueOf(xrb.Le));
        hashSet.add(Integer.valueOf(xrb.Ke));
        hashSet.add(Integer.valueOf(xrb.Je));
        hashSet.add(Integer.valueOf(xrb.yj));
        hashSet.add(Integer.valueOf(xrb.wj));
        hashSet.add(Integer.valueOf(xrb.xj));
        hashSet.add(Integer.valueOf(xrb.T8));
        hashSet.add(Integer.valueOf(xrb.f9));
        hashSet.add(Integer.valueOf(xrb.W8));
        hashSet.add(Integer.valueOf(xrb.V8));
        hashSet.add(Integer.valueOf(xrb.U8));
        hashSet.add(Integer.valueOf(xrb.S9));
        hashSet.add(Integer.valueOf(xrb.R9));
        hashSet.add(Integer.valueOf(xrb.g9));
        hashSet.add(Integer.valueOf(xrb.m9));
        hashSet.add(Integer.valueOf(xrb.Zl));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.e9));
        hashSet.add(Integer.valueOf(xrb.d9));
        hashSet.add(Integer.valueOf(xrb.c9));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.M7));
        hashSet.add(Integer.valueOf(xrb.N7));
        hashSet.add(Integer.valueOf(xrb.h9));
        hashSet.add(Integer.valueOf(xrb.n9));
        hashSet.add(Integer.valueOf(xrb.l9));
        hashSet.add(Integer.valueOf(xrb.Y8));
        hashSet.add(Integer.valueOf(xrb.o9));
        hashSet.add(Integer.valueOf(xrb.j9));
        hashSet.add(Integer.valueOf(xrb.k9));
        hashSet.add(Integer.valueOf(xrb.L7));
        hashSet.add(Integer.valueOf(xrb.b8));
        hashSet.add(Integer.valueOf(xrb.a8));
        hashSet.add(Integer.valueOf(xrb.Z7));
        hashSet.add(Integer.valueOf(xrb.Y7));
        hashSet.add(Integer.valueOf(xrb.X7));
        hashSet.add(Integer.valueOf(xrb.W7));
        hashSet.add(Integer.valueOf(xrb.V7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.K7));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.p6));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.k7));
        hashSet.add(Integer.valueOf(xrb.qk));
        hashSet.add(Integer.valueOf(xrb.Z5));
        hashSet.add(Integer.valueOf(xrb.B9));
        hashSet.add(Integer.valueOf(xrb.z9));
        hashSet.add(Integer.valueOf(xrb.A9));
        hashSet.add(Integer.valueOf(xrb.y9));
        hashSet.add(Integer.valueOf(xrb.x9));
        hashSet.add(Integer.valueOf(xrb.w9));
        hashSet.add(Integer.valueOf(xrb.v9));
        hashSet.add(Integer.valueOf(xrb.u9));
        hashSet.add(Integer.valueOf(xrb.t9));
        hashSet.add(Integer.valueOf(xrb.s9));
        hashSet.add(Integer.valueOf(xrb.r9));
        hashSet.add(Integer.valueOf(xrb.q9));
        hashSet.add(Integer.valueOf(xrb.p9));
        hashSet.add(Integer.valueOf(xrb.i9));
        hashSet.add(Integer.valueOf(xrb.Z8));
        hashSet.add(Integer.valueOf(xrb.X8));
        hashSet.add(Integer.valueOf(xrb.b9));
        hashSet.add(Integer.valueOf(xrb.a9));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.U9));
        hashSet.add(Integer.valueOf(xrb.T9));
        hashSet.add(Integer.valueOf(xrb.yi));
        hashSet.add(Integer.valueOf(xrb.I5));
        hashSet.add(Integer.valueOf(xrb.E8));
        hashSet.add(Integer.valueOf(xrb.G8));
    }

    public final void b3(boolean z) {
        if (this.D0 == null || this.actionBar == null) {
            return;
        }
        int i = hl.n;
        int measuredHeight = this.actionBar.getMeasuredHeight() + hl.M(this.a) + (this.b0 != null ? hl.M(50.0f) : 0);
        jk3 jk3Var = this.L1;
        int c = measuredHeight + (jk3Var != null ? (int) jk3Var.c(hl.M(7.0f)) : 0);
        mj3 mj3Var = this.D0;
        SparseArray sparseArray = mj3Var.h;
        mj3Var.X0 = c;
        mj3Var.Y0 = i;
        yz9 yz9Var = mj3Var.b0;
        if (z) {
            yz9Var.t1(0, c, 0, i);
        } else {
            yz9Var.setPadding(0, c, 0, i);
        }
        mj3Var.P0.j(mj3Var.X0, mj3Var.Y0, z);
        t0a t0aVar = mj3Var.c0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t0aVar.getLayoutParams();
        int i2 = marginLayoutParams.topMargin;
        int i3 = mj3Var.X0;
        if (i2 != i3 || marginLayoutParams.bottomMargin != mj3Var.Y0) {
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = mj3Var.Y0;
            t0aVar.requestLayout();
        }
        g1a.R(mj3Var.i0, mj3Var.l0, mj3Var.X0, mj3Var.Y0, z);
        g1a.R(mj3Var.n0, mj3Var.q0, mj3Var.X0, mj3Var.Y0, z);
        g1a.R(mj3Var.u0, mj3Var.x0, mj3Var.X0, mj3Var.Y0, z);
        xm8 xm8Var = mj3Var.s0;
        int i4 = mj3Var.X0;
        int i5 = mj3Var.Y0;
        xm8Var.setClipToPadding(false);
        odc odcVar = xm8Var.c;
        xm8Var.K = z;
        xm8Var.setPadding(0, i4, 0, i5);
        if (z) {
            odcVar.t1(0, i4, 0, i5);
        } else {
            odcVar.setPadding(0, i4, 0, i5);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) odcVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i4;
        marginLayoutParams2.bottomMargin = -i5;
        xm8Var.K = false;
        rz9 rz9Var = mj3Var.J0;
        if (rz9Var != null) {
            rz9Var.b(mj3Var.X0, mj3Var.Y0, z);
        }
        int size = sparseArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) sparseArray.valueAt(i6);
            if (view instanceof ci4) {
                ((ci4) view).j(mj3Var.X0, mj3Var.Y0, z);
            }
        }
        for (int i7 = 0; i7 < mj3Var.getChildCount(); i7++) {
            if (mj3Var.getChildAt(i7) instanceof ci4) {
                ((ci4) mj3Var.getChildAt(i7)).j(mj3Var.X0, mj3Var.Y0, z);
            }
        }
    }

    public final /* synthetic */ void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ef7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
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
    public final boolean b5(ag3 ag3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        int i;
        LinearLayout linearLayout;
        gk3 gk3Var;
        char c;
        long j3;
        ke7 ke7Var;
        boolean[] zArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        Object[] objArr;
        ?? r5;
        gk3 gk3Var2;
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
        fj3 fj3Var;
        a8 a8Var;
        boolean z6;
        final gk3 gk3Var3 = this;
        int i9 = lq7.s;
        boolean Y = gd2.Y(ag3Var.h2);
        byte b2 = 0;
        if (!ag3Var.W()) {
            long dialogId = ag3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = ag3Var.getMessageId();
            if (!ig3.B(dialogId)) {
                if (ig3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (gk3Var3.a3 == 0 || ((b = qp2.b(gk3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat M0 = gk3Var3.getMessagesController().M0(Long.valueOf(-dialogId));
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
                boolean z7 = gk3Var3.a3 == j && gk3Var3.getMessagesController().l4.Q0.f && gk3Var3.getMessagesController().L0 && gk3Var3.getMessagesController().G0 != null && gk3Var3.getMessagesController().G0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(gk3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    fj3 fj3Var2 = new fj3(gk3Var3.getParentActivity(), b2);
                    LinearLayout linearLayout3 = new LinearLayout(gk3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    fj3Var2.addView(linearLayout3);
                    int size = gk3Var3.getMessagesController().G0.size();
                    int i10 = 0;
                    a8 a8Var2 = null;
                    while (i10 < size) {
                        final ke7 ke7Var2 = (ke7) gk3Var3.getMessagesController().G0.get(i10);
                        if (ke7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                            final boolean a = ke7Var2.a(k5.a(gk3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList E0 = ei4.E0(gk3Var3, ke7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            a8 a8Var3 = new a8(2, null, gk3Var3.getParentActivity(), false, false);
                            a8Var3.setChecked(a);
                            String str = ke7Var2.b;
                            TextPaint paint = a8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            i7 = size;
                            Spannable A5 = a77.A5(bw3.m(str, paint.getFontMetricsInt(), false, null, 0), ke7Var2.c, a8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            a8Var3.setEmojiCacheType(ke7Var2.n ? 26 : 0);
                            a8Var3.j(A5, 0, new to4(gk3Var3.getParentActivity(), R.drawable.msg_folders, ke7Var2.m));
                            a8Var3.getTextView().setEmojiColor(gk3Var3.getThemedColor(xrb.Fi));
                            a8Var3.setMinimumWidth(lq7.p2);
                            z5 = Y;
                            i8 = i10;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            arrayList2 = arrayList4;
                            fj3Var = fj3Var2;
                            a8Var = a8Var3;
                            z6 = z7;
                            dialogId = j5;
                            a8Var.setOnClickListener(new View.OnClickListener() { // from class: xh3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    ke7 ke7Var3 = ke7Var2;
                                    LongSparseIntArray longSparseIntArray = ke7Var3.j;
                                    gk3 gk3Var4 = gk3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = E0;
                                    long j7 = j5;
                                    if (z8) {
                                        ke7Var3.h.remove(Long.valueOf(j7));
                                        ke7Var3.i.add(Long.valueOf(j7));
                                        qg4.y0(ke7Var3, ke7Var3.g, ke7Var3.b, ke7Var3.c, ke7Var3.n, ke7Var3.m, ke7Var3.h, ke7Var3.i, longSparseIntArray, false, false, true, true, false, gk3Var4, null);
                                        gk3Var4.v3().k(j7, 21, Integer.valueOf(arrayList6.size()), ke7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                ke7Var3.i.remove(arrayList6.get(i11));
                                            }
                                            ke7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            qg4.y0(ke7Var3, ke7Var3.g, ke7Var3.b, ke7Var3.c, ke7Var3.n, ke7Var3.m, ke7Var3.h, ke7Var3.i, longSparseIntArray, false, false, true, true, false, gk3Var4, null);
                                            ke7Var3 = ke7Var3;
                                        }
                                        gk3Var4.v3().k(j6, 20, Integer.valueOf(arrayList5.size()), ke7Var3, null, null);
                                    }
                                    gk3Var4.z3(true);
                                    gk3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(a8Var);
                            gk3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            fj3Var2 = fj3Var;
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
                        fj3Var = fj3Var2;
                        z6 = z7;
                        dialogId = j5;
                        gk3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        fj3Var2 = fj3Var;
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
                    fj3 fj3Var3 = fj3Var2;
                    if (a8Var4 != null) {
                        a8Var4.n(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    } else {
                        j8 j8Var = new j8(xrb.H8, getResourceProvider(), getParentActivity());
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        a8 a8Var5 = new a8(getParentActivity(), true, false);
                        a8Var5.j(xd6.M0(2131753741, null), R.drawable.ic_ab_back, null);
                        a8Var5.setMinimumWidth(lq7.p2);
                        a8Var5.setOnClickListener(new yh3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr6, (byte) 0));
                        linearLayout2.addView(a8Var5);
                        linearLayout2.addView(j8Var, rwe.o(-1, 8));
                        linearLayout2.addView(fj3Var3);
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
                    a8Var6.j(xd6.M0(2131750769, null), R.drawable.msg_addfolder, null);
                    a8Var6.setMinimumWidth(lq7.p2);
                    a8Var6.setOnClickListener(new ve3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new hu2(objArr3, (byte) 24));
                }
                if (z) {
                    gk3Var = this;
                    c = 0;
                } else {
                    a8 a8Var7 = new a8(getParentActivity(), !z2, false);
                    if (ag3Var.getHasUnread()) {
                        a8Var7.j(xd6.M0(2131748427, null), R.drawable.msg_markread, null);
                    } else {
                        a8Var7.j(xd6.M0(2131748426, null), R.drawable.msg_markunread, null);
                    }
                    a8Var7.setMinimumWidth(lq7.p2);
                    gk3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    a8Var7.setOnClickListener(new dg(gk3Var, ag3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) gk3Var.getMessagesController().R.f(dialogId);
                int i11 = gk3Var.f0[c].s;
                boolean z8 = (i11 == 7 || i11 == i) && (!gk3Var.actionBar.y() || gk3Var.actionBar.z(null));
                if (z8) {
                    j3 = dialogId;
                    ke7Var = gk3Var.getMessagesController().N[gk3Var.f0[0].s == i ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    ke7Var = null;
                }
                if (gk3Var.G3(dialog)) {
                    zArr = zArr2;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    objArr = objArr3;
                    r5 = 0;
                } else {
                    ArrayList W0 = gk3Var.getMessagesController().W0(gk3Var.Y2);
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
                            if (!gk3Var.G3(dialog2)) {
                                i6 = size2;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                                objArr2 = objArr3;
                                if (!gk3Var.getMessagesController().G2(dialog2.id, false)) {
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
                                if (ig3.B(dialog2.id)) {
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
                    if (dialog == null || gk3Var.G3(dialog)) {
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                    } else {
                        boolean B = ig3.B(j3);
                        int i15 = !B ? 1 : 0;
                        if (ke7Var == null || !ke7Var.h.contains(Long.valueOf(j3))) {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 0;
                        } else {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 1;
                        }
                    }
                    int f = (!z4 || ke7Var == null) ? (gk3Var.Y2 == 0 && ke7Var == null) ? gk3Var.getUserConfig().p() ? gk3Var.getMessagesController().l4.h1.f() : gk3Var.getMessagesController().l4.g1.f() : gk3Var.getUserConfig().p() ? gk3Var.getMessagesController().e3 : gk3Var.getMessagesController().d3 : 100 - ke7Var.h.size();
                    boolean z9 = i4 + i14 <= f && (i5 + i13) - i3 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                    objArr = objArr2;
                }
                if (zArr[r5]) {
                    a8 a8Var8 = new a8(gk3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (gk3Var.G3(dialog)) {
                        a8Var8.j(xd6.M0(2131743491, null), R.drawable.msg_unpin, null);
                    } else {
                        a8Var8.j(xd6.M0(2131746964, null), R.drawable.msg_pin, null);
                    }
                    a8Var8.setMinimumWidth(lq7.p2);
                    long j7 = j3;
                    yn0 yn0Var = new yn0(gk3Var, ke7Var, dialog, j7, (byte) 2);
                    gk3Var2 = gk3Var;
                    j4 = j7;
                    a8Var8.setOnClickListener(yn0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var8);
                } else {
                    gk3Var2 = gk3Var;
                    j4 = j3;
                }
                if (ig3.D(j4) && jfc.D(gk3Var2.getMessagesController().X1(Long.valueOf(j4)))) {
                    z3 = true;
                    i2 = 0;
                } else {
                    a8 a8Var9 = new a8(gk3Var2.getParentActivity(), false, false);
                    if (gk3Var2.getMessagesController().p2(j4, 0L, null)) {
                        a8Var9.j(xd6.M0(2131743496, null), R.drawable.msg_unmute, null);
                    } else {
                        a8Var9.j(xd6.M0(2131748060, null), R.drawable.msg_mute, null);
                    }
                    a8Var9.setMinimumWidth(lq7.p2);
                    z3 = true;
                    a8Var9.setOnClickListener(new ly(gk3Var2, j4, true ? 1 : 0));
                    i2 = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var9);
                }
                if (z) {
                    if (gk3Var2.p2 != null) {
                        gk3Var2.getNotificationCenter().k(i9, new Object[i2]);
                    }
                    gk3Var2.L4();
                    gk3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    gk3 gk3Var4 = new gk3(bundle2);
                    Point point = hl.q;
                    if (point.x > point.y) {
                        objArr[0] = gk3Var4;
                        gk3Var2.presentFragmentAsPreview(gk3Var4);
                        return false;
                    }
                    objArr[0] = gk3Var4;
                    gk3Var2.presentFragmentAsPreviewWithMenu(gk3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                    return false;
                }
                a8 a8Var10 = new a8(gk3Var2.getParentActivity(), i2, z3);
                a8Var10.setIconColor(gk3Var2.getThemedColor(xrb.p7));
                int i16 = xrb.q7;
                a8Var10.setTextColor(gk3Var2.getThemedColor(i16));
                a8Var10.h(0.12f, i16);
                a8Var10.j(xd6.M0(2131751555, null), R.drawable.msg_delete, null);
                a8Var10.setMinimumWidth(lq7.p2);
                a8Var10.setOnClickListener(new ve3(gk3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var10);
                if (!gk3Var2.getMessagesController().C(bundle, gk3Var2, null, null)) {
                    return false;
                }
                if (gk3Var2.p2 != null) {
                    gk3Var2.getNotificationCenter().k(i9, new Object[0]);
                }
                gk3Var2.L4();
                gk3Var2.parentLayout.setHighlightActionButtons(true);
                cv1 cv1Var = new cv1(bundle);
                Point point2 = hl.q;
                if (point2.x > point2.y) {
                    objArr[0] = cv1Var;
                    gk3Var2.presentFragmentAsPreview(cv1Var);
                    return true;
                }
                objArr[0] = cv1Var;
                gk3Var2.presentFragmentAsPreviewWithMenu(cv1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                cv1Var.ia = true;
                try {
                    cv1Var.p1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (ag3Var.getCurrentDialogFolderId() == 1) {
            A4(ag3Var);
            return false;
        }
        return false;
    }

    public final void c3() {
        if (this.L1 != null) {
            float S1 = hl.S1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(S1);
            this.L1.setScaleY(S1);
            this.L1.setVisibility(0);
        }
    }

    public final void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            t1d.a(getParentActivity(), new ft(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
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
        this.V3.addListener(new dj3(this, z, b));
        this.V3.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        tj3 tj3Var;
        if (this.H3.c()) {
            return false;
        }
        return this.T0 != 3 || (tj3Var = this.A0) == null || tj3Var.getVisibility() != 0 || this.A0.L <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.H3.c()) {
            return super.closeLastFragment();
        }
        this.H3.a();
        mj3 mj3Var = this.D0;
        if (mj3Var == null) {
            return true;
        }
        mj3Var.T();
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
        vsb.l(x10Var, 3, xrb.t8, getResourceProvider());
        vsb.a(x10Var, xrb.z8, getResourceProvider(), true);
        vsb.l(x10Var, 1, xrb.v8, getResourceProvider());
        vsb.b(x10Var, xrb.y8, getResourceProvider(), true);
        if (x10Var.z1 == null) {
            c6 c6Var = new c6(x10Var, x10Var.getContext(), x10Var.K0, x10Var.P0);
            x10Var.z1 = c6Var;
            c6Var.setClipChildren(false);
            x10Var.addView(x10Var.z1);
        }
        x10Var.getAdditionalSubTitleOverlayContainer().setTranslationX(hl.M(4.0f));
        x10Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-hl.M(3.0f));
        if (!this.inPreviewMode && (!hl.P1() || this.Y2 == 0 || E3())) {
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
    /* JADX WARN: Type inference failed for: r0v178, types: [ck3, ra9] */
    /* JADX WARN: Type inference failed for: r0v27, types: [ha2] */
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
    /* JADX WARN: Type inference failed for: r5v40, types: [ck3, ra9] */
    /* JADX WARN: Type inference failed for: r5v41, types: [ck3, ra9] */
    /* JADX WARN: Type inference failed for: r5v42, types: [androidx.recyclerview.widget.RecyclerView, ck3] */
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
        tj3 tj3Var;
        sj3 sj3Var;
        sj3 sj3Var2;
        jk3 jk3Var;
        ak3 ak3Var;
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
        hl.d3(new zf1(context2, b2));
        this.P1 = null;
        this.N1 = null;
        this.O1 = null;
        this.S1 = null;
        this.L1 = null;
        r6 t = this.actionBar.t();
        t.setTranslationX(-hl.M(5.0f));
        r7 a = t.a(0, R.drawable.outline_header_search);
        a.N();
        this.k0 = a;
        a.setOnClickListener(new ih3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.T0 == 2 || (E3() && n3(this.currentAccount, this.T0, this.Y2, false).isEmpty())) {
            this.k0.setVisibility(8);
        }
        this.k0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.n2 && this.p2 == null && this.Y2 == 0 && this.a3 == 0) {
            int i2 = xrb.t8;
            int themedColor = getThemedColor(i2);
            int i3 = xrb.v8;
            r7 r7Var = new r7(context2, themedColor, getThemedColor(i3));
            this.n0 = r7Var;
            r7Var.setText(xd6.L0(2131751311).toUpperCase());
            if (this.n0.getTextView() != null) {
                vsb.X(this.n0.getTextView(), i3, getResourceProvider());
            }
            r7 r7Var2 = this.n0;
            vsb.R(r7Var2, r7Var2.getBackground(), null, vsb.M(i2), getResourceProvider());
            this.actionBar.addView(this.n0, rwe.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.n0.setOnClickListener(new ih3(this, b4));
            this.n0.setAlpha(0.0f);
            this.n0.setVisibility(8);
            this.o0 = new r09(context2);
            a8 a8Var = new a8(this.resourceProvider, context2, false, true);
            this.p0 = a8Var;
            a8Var.setItemHeight(56);
            this.p0.j(xd6.L0(2131748351), 0, this.o0);
            this.p0.setContentDescription(xd6.L0(2131746320));
            r7 a2 = t.a(1, R.drawable.outline_header_lock_24);
            this.g0 = a2;
            a2.setContentDescription(xd6.L0(2131754808));
            ?? d = t.d(3, new ColorDrawable(0));
            this.h0 = d;
            br3 br3Var = new br3(context2, this.currentAccount);
            this.i0 = br3Var;
            d.addView(br3Var);
            this.h0.setContentDescription(xd6.L0(2131751300));
            this.h0.setVisibility(8);
            v5(false, false);
        }
        sj3 sj3Var3 = new sj3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.Y = sj3Var3;
        sj3Var3.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        if (this.T0 == 0) {
            r7 a3 = t.a(-47, R.drawable.avd_speed);
            this.m0 = a3;
            hl.C2(a3);
            this.m0.setOnClickListener(new ih3(this, b3));
            this.Y.a(this.m0);
            this.Y.updateColors();
        }
        byte b6 = 5;
        this.Y.setCloseButtonOnClickListener(new oh3(this, b6));
        this.Y.r.setOnFocusChangeListener(new ts0(this, b6));
        ?? r3 = this.Y.r;
        byte b7 = 10;
        j0a j0aVar = new j0a(r3, new q10(this, b7));
        this.Z = j0aVar;
        r3.addTextChangedListener(j0aVar);
        this.Y.setSearchFiltersListener(new jj3(this));
        this.Z.a();
        if (this.T0 == 0) {
            r7 a4 = t.a(4, R.drawable.ic_ab_other);
            this.l0 = a4;
            a4.setContentDescription(xd6.L0(2131754834));
            this.l0.setOnClickListener(new ih3(this, (byte) 9));
            this.l0.setOnLongClickListener(new nh3(this, b5));
        }
        this.k0.setSearchFieldHint(xd6.L0(2131745556));
        this.k0.setContentDescription(xd6.L0(2131745556));
        if (this.n2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.T0;
            if (i4 == 16) {
                this.actionBar.setTitle(xd6.L0(2131753085));
            } else if (this.O0) {
                this.actionBar.setTitle(xd6.L0(2131745971));
            } else if (this.P0) {
                this.actionBar.setTitle(xd6.L0(2131746148));
            } else if (i4 == 3 && this.h2 == null) {
                this.actionBar.setTitle(xd6.L0(2131750527));
            } else if (i4 == 10) {
                this.actionBar.setTitle(xd6.L0(2131745388));
            } else if (i4 == 14) {
                boolean z = this.C2;
                if (!z || this.B2 || this.x2 || this.A2) {
                    boolean z2 = this.B2;
                    if (!z2 || z || this.x2 || this.A2) {
                        boolean z3 = this.x2;
                        if (z3 && !z2 && !z && !this.A2) {
                            this.actionBar.setTitle(xd6.L0(2131752082));
                        } else if (!this.A2 || z2 || z || z3) {
                            this.actionBar.setTitle(xd6.L0(2131745389));
                        } else {
                            this.actionBar.setTitle(xd6.L0(2131752092));
                        }
                    } else {
                        this.actionBar.setTitle(xd6.L0(2131752067));
                    }
                } else {
                    this.actionBar.setTitle(xd6.L0(2131752094));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.H;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(xd6.L0(2131752094));
                        } else {
                            aVar.setTitle(xd6.L0(2131752067));
                        }
                    } else {
                        this.actionBar.setTitle(xd6.L0(2131752067));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(xd6.L0(2131752092));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(xd6.L0(2131752082));
                    } else {
                        aVar2.setTitle(xd6.L0(2131745389));
                    }
                }
            }
            vsb.h(xrb.d6, getResourceProvider(), this.actionBar);
        } else {
            if (this.p2 != null || this.Y2 != 0 || this.a3 != 0) {
                ?? r4 = this.actionBar;
                gd0 gd0Var = new gd0(false);
                this.g1 = gd0Var;
                r4.setBackButtonDrawable(gd0Var);
            }
            if (this.Y2 != 0) {
                this.actionBar.setTitle(xd6.L0(2131754121));
            } else if (this.a3 != 0) {
                this.actionBar.setTitle(ig3.l(this.b3));
                this.actionBar.setAdditionalTextLeft(hl.M(28.0f));
                this.e3 = new rb0(this.b3);
                de0 de0Var = new de0(getContext());
                this.d3 = de0Var;
                de0Var.setRoundRadius(hl.M(11.0f));
                this.d3.g(this.b3, this.e3);
                this.actionBar.addView(this.d3, rwe.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                ul ulVar = new ul(hl.M(26.0f), null);
                this.F3 = ulVar;
                ulVar.a = true;
                Drawable e = b00.e(context2, R.drawable.telegram_logo_2);
                this.E3 = e;
                e.setBounds(0, hl.M(2.0f), this.E3.getIntrinsicWidth(), this.E3.getIntrinsicHeight() + hl.M(2.0f));
                Drawable drawable = this.E3;
                int themedColor2 = getThemedColor(xrb.Xl);
                this.C4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.E3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.M(spannableStringBuilder, this.F3);
                A5(wec.h(this.currentAccount).f(), false);
            }
            if (this.Y2 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new oh3(this, (byte) 6));
        int i5 = this.T0;
        if (((i5 == 0 && !this.n2) || i5 == 3) && this.Y2 == 0 && this.a3 == 0 && TextUtils.isEmpty(this.p2)) {
            tj3 tj3Var2 = new tj3(this, context2, this.resourceProvider);
            this.A0 = tj3Var2;
            tj3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.A0.setDelegate(new wj3(this, context2));
        }
        int i6 = 17;
        if (this.t2 && wec.c() > 1) {
            this.F1 = t.g(11, 0, hl.M(56.0f));
            rb0 rb0Var = new rb0();
            rb0Var.s(hl.M(12.0f));
            de0 de0Var2 = new de0(context2);
            de0Var2.setRoundRadius(hl.M(18.0f));
            this.F1.addView(de0Var2, rwe.e(36, 36, 17));
            this.F1.setOnClickListener(new ih3(this, b7));
            this.F1.setOnLongClickListener(new nh3(this, (byte) 2));
            TLRPC.User f4 = getUserConfig().f();
            rb0Var.q(f4);
            ImageReceiver imageReceiver = de0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            de0Var2.k(mp5.m(i7, 1, f4), "50_50", mp5.n(f4), "50_50", (f4 == null || (userProfilePhoto = f4.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? rb0Var : r9, f4);
        }
        this.actionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 13));
        zj3 zj3Var = new zj3(this, context2);
        this.fragmentView = zj3Var;
        this.y4 = new wh3(this, zj3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.Y2 == 0 && this.a3 == 0 && (((i = this.T0) == 0 && !this.n2) || i == 3)) ? 2 : 1;
        this.f0 = new fk3[i8];
        int i9 = 0;
        while (true) {
            byte b8 = 12;
            if (i9 >= i8) {
                break;
            }
            fk3 fk3Var = new fk3(this, context2);
            zj3Var.addView(fk3Var, rwe.c(-1.0f, -1));
            fk3Var.s = this.T0;
            this.f0[i9] = fk3Var;
            ul4 ul4Var = new ul4(context2);
            fk3Var.x = ul4Var;
            ul4Var.setViewType(7);
            fk3Var.x.setVisibility(8);
            fk3Var.addView(fk3Var.x, rwe.e(-2, -2, i6));
            ck3 ck3Var = new ck3(this, context2, fk3Var);
            fk3Var.a = ck3Var;
            this.glassEngine.b(ck3Var);
            ck3 ck3Var2 = fk3Var.a;
            fk3Var.b = new kp(ck3Var2);
            ck3Var2.setAllowStopHeaveOperations(true);
            fk3Var.a.setAccessibilityEnabled(r11);
            fk3Var.a.s1(r11, true);
            fk3Var.a.setClipToPadding(r11);
            fk3Var.a.setPivotY(0.0f);
            if (this.T0 == 15) {
                vsb.h(xrb.a7, getResourceProvider(), fk3Var.a);
            }
            fk3Var.y = new ei3(fk3Var.a, fk3Var);
            fk3Var.a.setVerticalScrollBarEnabled(true);
            fk3Var.a.setInstantClick(true);
            gi3 gi3Var = new gi3(this, fk3Var);
            fk3Var.c = gi3Var;
            gi3Var.i1(1);
            fk3Var.a.setLayoutManager(fk3Var.c);
            fk3Var.a.setVerticalScrollbarPosition(xd6.a0 ? 1 : 2);
            fk3Var.addView(fk3Var.a, rwe.c(-1.0f, -1));
            fk3Var.a.setOnItemClickListener(new x72((Object) this, (Object) fk3Var, (byte) 25));
            fk3Var.a.setOnItemLongClickListener(new vz6((Object) this, (Object) fk3Var, (byte) 22));
            fk3Var.f = new ek3(this, fk3Var);
            fk3Var.E = new w99(fk3Var.a, r11);
            pw5 pw5Var = new pw5(fk3Var.f);
            fk3Var.e = pw5Var;
            pw5Var.h(fk3Var.a);
            fk3Var.a.setOnScrollListener(new ii3(this, fk3Var, zj3Var));
            fk3Var.w = qia.m1 ? (byte) 2 : r11;
            if (fk3Var.n == null && this.Y2 == 0 && this.a3 == 0) {
                fk3Var.n = new ji3(xd6.L0(2131754715), xd6.L0(2131754717), fk3Var);
                boolean x3 = x3();
                ji3 ji3Var = fk3Var.n;
                if (x3) {
                    ji3Var.g();
                } else {
                    ji3Var.b();
                }
                fk3Var.n.X = fk3Var.w != 0 ? true : r11;
            }
            zj3 zj3Var2 = zj3Var;
            int i10 = i9;
            int i11 = i8;
            ki3 ki3Var = new ki3(this, this, context, fk3Var.s, this.Y2, this.n2, arrayList, this.currentAccount, this.H, fk3Var);
            context2 = context;
            fk3Var.d = ki3Var;
            ki3Var.L = fk3Var.a;
            ki3Var.R = this.v2;
            if (fk3Var.s == 3) {
                ki3Var.n = getMessagesController().k5() && (ak3Var = this.E2) != null && ak3Var.E();
            }
            if (hl.P1()) {
                long j = this.r2.a;
                if (j != 0) {
                    fk3Var.d.s = j;
                }
            }
            ki3 ki3Var2 = fk3Var.d;
            ki3Var2.M = fk3Var.n;
            fk3Var.a.setAdapter(ki3Var2);
            fk3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? fk3Var.x : null);
            my6 my6Var = new my6(fk3Var.a, fk3Var.c);
            fk3Var.r = my6Var;
            my6Var.c = true;
            my6Var.d = true;
            my6Var.n = new jh3(this, b8);
            if (i10 != 0) {
                this.f0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            zj3Var = zj3Var2;
            i8 = i11;
            i6 = 17;
            r11 = 0;
        }
        zj3 zj3Var3 = zj3Var;
        byte b9 = 3;
        ik3 ik3Var = new ik3(context2);
        this.M1 = ik3Var;
        int i12 = xrb.d6;
        ik3Var.setColor(xrb.u0(i12));
        zj3Var3.addView(this.M1, rwe.e(-1, 100, 48));
        this.C0 = zj3Var3.getChildCount();
        vz9 vz9Var = new vz9((Activity) getContext());
        this.a0 = vz9Var;
        zj3Var3.addView(vz9Var, rwe.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        vz9 vz9Var2 = this.a0;
        ol0 n = cyd.n(this.resourceProvider);
        ?? r5 = this.w4;
        jl0 b10 = r5.b(vz9Var2, n);
        tn8.r(b10, hl.M(18.0f), 6.666f);
        this.a0.setPadding(0, hl.M(7.0f), 0, hl.M(7.0f));
        this.a0.setBlurredBackground(b10);
        vi4 vi4Var = new vi4(getParentActivity(), null);
        this.c0 = vi4Var;
        vi4Var.setPadding(0, hl.M(3.0f), 0, hl.M(3.0f));
        vi4 vi4Var2 = this.c0;
        vi4Var2.i3 = false;
        vi4Var2.setOnItemClickListener(new kh3(this, b2));
        this.a0.addView(this.c0, rwe.e(-1, -1, 48));
        br4 br4Var = new br4(this.resourceProvider, context2, true);
        this.v0 = br4Var;
        br4Var.setContentDescription(xd6.L0(2131744204));
        this.v0.setImageResource(R.drawable.outline_fab_story_24);
        this.v0.setOnClickListener(new ih3(this, (byte) 20));
        zj3Var3.addView(this.v0, br4.c());
        br4 br4Var2 = new br4(context2, this.resourceProvider);
        this.u0 = br4Var2;
        zj3Var3.addView(br4Var2, br4.b());
        this.u0.setOnClickListener(new ih3(this, (byte) 28));
        if (!E3() && this.T0 == 0 && ef7.s1(this.currentAccount).Y3.getBoolean("storyhint", true)) {
            ni5 ni5Var = new ni5(context2, 2);
            ni5Var.r(8.0f);
            ni5Var.d = 8000L;
            ni5Var.j(true);
            ni5Var.h = hl.M(165.0f);
            ni5Var.q(true);
            f = 8.0f;
            ni5Var.u(hl.H2(xd6.L0(2131744361), qfb.l(context2), "%s"));
            ni5Var.o(1.0f, -40.0f);
            ni5Var.i(getThemedColor(xrb.wj));
            ni5Var.r0 = new oh3(this, (byte) 13);
            this.q0 = ni5Var;
            zj3Var3.addView(ni5Var, rwe.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        } else {
            f = 8.0f;
        }
        B5();
        this.b0 = null;
        if (this.n2 || this.T0 != 0) {
            b = 4;
            f2 = 72.0f;
            if (this.T0 == 3 || d3()) {
                ha2 ha2Var = new ha2(context2);
                this.A1 = ha2Var;
                ha2Var.setClipChildren(false);
                ?? r0 = this.A1;
                k7d k7dVar = this.w;
                r0.setWindowInsetsProvider(k7dVar);
                ha2 ha2Var2 = this.A1;
                ha2Var2.setInputIslandBubbleDrawable(r5.b(ha2Var2, cyd.n(this.resourceProvider)));
                ha2 ha2Var3 = this.A1;
                ha2Var3.setUnderKeyboardBackgroundDrawable(this.u4.b(ha2Var3, cyd.n(this.resourceProvider)));
                rl0 rl0Var = new rl0(this.x4.b(this.A1, null));
                if (!qia.f() || oa6.e(262144)) {
                    rl0Var.b(hl.M(72.0f), true);
                }
                this.A1.setBackgroundWithFadeDrawable(rl0Var);
                FrameLayout inputIslandBubbleContainer = this.A1.getInputIslandBubbleContainer();
                this.B1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.C1 = this.A1.getInAppKeyboardBubbleContainer();
                ni3 ni3Var = this.D1;
                if (ni3Var != null) {
                    ni3Var.g1();
                }
                ni3 ni3Var2 = new ni3(this, getParentActivity(), zj3Var3);
                this.D1 = ni3Var2;
                ni3Var2.setInAppInsetsController(k7dVar);
                this.D1.i6 = false;
                zj3Var3.setClipChildren(false);
                zj3Var3.setClipToPadding(false);
                ni3 ni3Var3 = this.D1;
                ni3Var3.h6 = false;
                ni3Var3.X2 = !hl.E && ((cv1Var = ni3Var3.E3) == null || !cv1Var.isInBubbleMode());
                this.D1.G1(false, false, false);
                this.D1.R1(true, false);
                this.D1.o2.setPadding(0, hl.M(1.0f), hl.M(20.0f), 0);
                f3 = 0.0f;
                this.D1.getSendButton().setAlpha(0.0f);
                this.D1.setViewParentForEmoji(this.C1);
                this.B1.addView(this.D1, rwe.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                zj3Var3.addView(this.A1.getFadeView(), rwe.c(-1.0f, -1));
                zj3Var3.addView(this.A1, rwe.c(-1.0f, -1));
                if (y3() || this.G2 != null || this.H2 != null) {
                    C2(this.b4);
                    this.b4 = null;
                }
                this.D1.setDelegate(new oi3(this));
                pi3 pi3Var = new pi3(this, context2, this.resourceProvider);
                this.E1 = pi3Var;
                int M = hl.M(52.0f);
                int M2 = hl.M(38.0f);
                pi3Var.L = M;
                pi3Var.M = M2;
                pi3 pi3Var2 = this.E1;
                float M3 = hl.M(7.0f);
                float M4 = hl.M(f);
                pi3Var2.P = M3;
                pi3Var2.Q = M4;
                pi3 pi3Var3 = this.E1;
                pi3Var3.t0 = true;
                zj3Var3.addView(pi3Var3, rwe.e(lq7.u1, 50, 85));
                this.E1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.E1.setOnClickListener(new ih3(this, b));
                this.E1.setOnLongClickListener(new nh3(this, (byte) 0));
                this.E1.setVisibility(8);
                this.E1.setScaleX(0.2f);
                this.E1.setScaleY(0.2f);
                this.E1.setAlpha(0.0f);
                jl9.o(this.G1, hl.M(12.0f));
                tj3Var = this.A0;
                if (tj3Var != null) {
                    jl0 b11 = r5.b(tj3Var, cyd.r(this.resourceProvider));
                    tn8.r(b11, hl.M(18.0f), 6.666f);
                    this.A0.setPadding(0, hl.M(7.0f), 0, hl.M(7.0f));
                    this.A0.setBlurredBackground(b11);
                    this.A0.l(new oh3(this, (byte) 2), new oh3(this, b));
                    zj3Var3.addView(this.A0, rwe.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                sj3Var = this.Y;
                if (sj3Var != null) {
                    sj3Var.setupBlurredBackground(r5.b(sj3Var, cyd.n(this.resourceProvider)));
                }
                ui3 ui3Var = new ui3(this, context2, this, this.currentAccount, E3() ? 1 : 0);
                this.F0 = ui3Var;
                ui3Var.setActionBar(this.actionBar);
                this.F0.setMenuItemsOffset(!E3() ? hl.M(68.0f) : hl.O(16.66f));
                ui3 ui3Var2 = this.F0;
                ui3Var2.m0 = false;
                ui3Var2.setVisibility(8);
                this.N = false;
                this.M = false;
                this.L = false;
                if (this.n2 && this.T0 == 3) {
                    ef7.s1(this.currentAccount).I1();
                }
                zj3Var3.addView(this.actionBar, rwe.c(-2.0f, -1));
                if (!this.n2) {
                    zm zmVar = new zm(context2);
                    this.G3 = zmVar;
                    zj3Var3.addView(zmVar, rwe.e(20, 20, 51));
                }
                sj3Var2 = this.Y;
                if (sj3Var2 != null) {
                    zj3Var3.addView(sj3Var2, rwe.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.y0 = zj3Var3.getChildCount();
                UndoView[] undoViewArr = this.z0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.X) {
                    this.actionBar.getTitlesContainer().setTranslationX(hl.M(4.0f));
                    vsb.d(this.actionBar, xrb.Xl, getResourceProvider());
                }
                if (this.Y2 == 0 || this.a3 != 0) {
                    this.f0[0].a.setGlowColor(getThemedColor(i12));
                    vsb.b(this.actionBar, xrb.O8, getResourceProvider(), false);
                    vsb.a(this.actionBar, xrb.N8, getResourceProvider(), false);
                    this.actionBar.L(getThemedColor(xrb.Q8), false);
                    this.actionBar.L(getThemedColor(xrb.R8), true);
                }
                if (!this.n2 && this.T0 == 0) {
                    tb tbVar = new tb((byte) 12, context2, this);
                    this.L0 = tbVar;
                    tbVar.setForeground(new ColorDrawable(fn2.o(getThemedColor(i12), 100)));
                    this.L0.setFocusable(false);
                    this.L0.setImportantForAccessibility(2);
                    this.L0.setOnClickListener(new ih3(this, (byte) 6));
                    this.L0.setVisibility(8);
                    zj3Var3.addView(this.L0, rwe.c(-1.0f, -1));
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
                    sj3 sj3Var4 = this.Y;
                    if (sj3Var4 != null) {
                        sj3Var4.setTranslationY(t3() + (-hl.M(36.0f)));
                    }
                } else {
                    j5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                this.actionBar.setDrawBlurBackground(zj3Var3);
                this.H3 = new xi3(this, context2, zj3Var3, context2);
                r5(true, false);
                this.H3.setOpenProgress(f3);
                zj3Var3.addView(this.F0, rwe.c(81.0f, -1));
                zj3Var3.addView(this.H3, rwe.c(-1.0f, -1));
                this.G0 = new hk3(context2);
                jk3Var = this.L1;
                if (jk3Var != null) {
                    zj3Var3.addView(jk3Var, rwe.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.a3 != 0 && this.T0 != 3 && gd2.c(this.b3)) {
                    gn2 gn2Var = new gn2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) xd6.L0(2131751946));
                    spannableStringBuilder2.setSpan(gn2Var, 0, 1, 33);
                    d51 d51Var = new d51(context2, this.resourceProvider);
                    this.w0 = d51Var;
                    d51Var.f();
                    this.w0.setText(spannableStringBuilder2);
                    this.w0.setOnClickListener(new ve3(this, new id[1], b9));
                    mz1 mz1Var = new mz1(getContext());
                    this.x0 = mz1Var;
                    mz1Var.setupColorKey(xrb.a7);
                    this.x0.setFadeZoneBottom(hl.M(f2) + hl.n);
                    this.x0.setFadeHeightBottom(hl.M(24.0f));
                    zj3Var3.addView(this.x0, rwe.g());
                    zj3Var3.addView(this.w0, rwe.f(48.0f, -1, 80, hl.M(12.0f), 0, hl.M(12.0f), hl.M(12.0f) + hl.n));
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
                n05 n05Var = this.glassEngine;
                n05Var.a = new jh3(this, (byte) 6);
                n05Var.d = new y05(hl.M(48.0f));
                View view = this.fragmentView;
                jh3 jh3Var = new jh3(this, (byte) 7);
                WeakHashMap weakHashMap = hlc.a;
                zkc.i(view, jh3Var);
                return this.fragmentView;
            }
        } else {
            jk3 jk3Var2 = new jk3(context2);
            this.L1 = jk3Var2;
            byte b12 = 17;
            jk3Var2.setOnAnimatedHeightChangedListener(new oh3(this, b12));
            jl0 a5 = r5.a(this.L1);
            a5.q(cyd.n(this.resourceProvider));
            a5.r(hl.M(7.0f));
            f2 = 72.0f;
            this.L1.setPadding(hl.M(11.0f), hl.M(21.0f), hl.M(11.0f), hl.M(21.0f));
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
            li3 li3Var = new li3(this, context2, this, (byte) 0);
            this.H1 = li3Var;
            this.I1.addView(li3Var);
            li3 li3Var2 = new li3(this, context2, this, (byte) 1);
            this.J1 = li3Var2;
            this.K1.addView(li3Var2);
            this.L1.setCallFragmentContextView(this.J1);
            fl3 fl3Var = new fl3(context2);
            this.O1 = fl3Var;
            fl3Var.setBackground(xrb.L0(false));
            p5();
            a71.c0(new eh3(this, (byte) 0));
            a71.l0(new u82(this, b12));
            this.L1.addView(this.O1);
            if (this.a3 != 0) {
                uo2 uo2Var = new uo2(this.resourceProvider, context2, true);
                this.S1 = uo2Var;
                uo2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, xd6.L0(2131751852), null, false);
                this.S1.setUnreadMode(true);
                this.S1.setBackground(xrb.L0(false));
                this.S1.setOnClickListener(new ih3(this, b9));
                this.L1.addView(this.S1);
                K2(false);
            }
        }
        f3 = 0.0f;
        tj3Var = this.A0;
        if (tj3Var != null) {
        }
        sj3Var = this.Y;
        if (sj3Var != null) {
        }
        ui3 ui3Var3 = new ui3(this, context2, this, this.currentAccount, E3() ? 1 : 0);
        this.F0 = ui3Var3;
        ui3Var3.setActionBar(this.actionBar);
        this.F0.setMenuItemsOffset(!E3() ? hl.M(68.0f) : hl.O(16.66f));
        ui3 ui3Var22 = this.F0;
        ui3Var22.m0 = false;
        ui3Var22.setVisibility(8);
        this.N = false;
        this.M = false;
        this.L = false;
        if (this.n2) {
            ef7.s1(this.currentAccount).I1();
        }
        zj3Var3.addView(this.actionBar, rwe.c(-2.0f, -1));
        if (!this.n2) {
        }
        sj3Var2 = this.Y;
        if (sj3Var2 != null) {
        }
        this.y0 = zj3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.z0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.X) {
        }
        if (this.Y2 == 0) {
        }
        this.f0[0].a.setGlowColor(getThemedColor(i12));
        vsb.b(this.actionBar, xrb.O8, getResourceProvider(), false);
        vsb.a(this.actionBar, xrb.N8, getResourceProvider(), false);
        this.actionBar.L(getThemedColor(xrb.Q8), false);
        this.actionBar.L(getThemedColor(xrb.R8), true);
        if (!this.n2) {
            tb tbVar2 = new tb((byte) 12, context2, this);
            this.L0 = tbVar2;
            tbVar2.setForeground(new ColorDrawable(fn2.o(getThemedColor(i12), 100)));
            this.L0.setFocusable(false);
            this.L0.setImportantForAccessibility(2);
            this.L0.setOnClickListener(new ih3(this, (byte) 6));
            this.L0.setVisibility(8);
            zj3Var3.addView(this.L0, rwe.c(-1.0f, -1));
        }
        this.h1.setColor(getThemedColor(i12));
        this.s3 = false;
        if (this.p2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        this.actionBar.setDrawBlurBackground(zj3Var3);
        this.H3 = new xi3(this, context2, zj3Var3, context2);
        r5(true, false);
        this.H3.setOpenProgress(f3);
        zj3Var3.addView(this.F0, rwe.c(81.0f, -1));
        zj3Var3.addView(this.H3, rwe.c(-1.0f, -1));
        this.G0 = new hk3(context2);
        jk3Var = this.L1;
        if (jk3Var != null) {
        }
        if (this.a3 != 0) {
            gn2 gn2Var2 = new gn2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) xd6.L0(2131751946));
            spannableStringBuilder22.setSpan(gn2Var2, 0, 1, 33);
            d51 d51Var2 = new d51(context2, this.resourceProvider);
            this.w0 = d51Var2;
            d51Var2.f();
            this.w0.setText(spannableStringBuilder22);
            this.w0.setOnClickListener(new ve3(this, new id[1], b9));
            mz1 mz1Var2 = new mz1(getContext());
            this.x0 = mz1Var2;
            mz1Var2.setupColorKey(xrb.a7);
            this.x0.setFadeZoneBottom(hl.M(f2) + hl.n);
            this.x0.setFadeHeightBottom(hl.M(24.0f));
            zj3Var3.addView(this.x0, rwe.g());
            zj3Var3.addView(this.w0, rwe.f(48.0f, -1, 80, hl.M(12.0f), 0, hl.M(12.0f), hl.M(12.0f) + hl.n));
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
        n05 n05Var2 = this.glassEngine;
        n05Var2.a = new jh3(this, (byte) 6);
        n05Var2.d = new y05(hl.M(48.0f));
        View view2 = this.fragmentView;
        jh3 jh3Var2 = new jh3(this, (byte) 7);
        WeakHashMap weakHashMap2 = hlc.a;
        zkc.i(view2, jh3Var2);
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
        SharedPreferences e1 = ef7.e1();
        if (e1.getBoolean("filterhint", false)) {
            return;
        }
        e1.edit().putBoolean("filterhint", true).apply();
        hl.e3(new dh3(this, (byte) 2), 1000L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x058c, code lost:
    
        if (gd2.S(r1.K0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // hq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        ke7 ke7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        z0a z0aVar;
        z0a z0aVar2;
        int i5;
        boolean z2;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == lq7.r) {
            if (this.f0 == null || this.U1) {
                return;
            }
            int i9 = 0;
            while (true) {
                fk3[] fk3VarArr = this.f0;
                if (i9 >= fk3VarArr.length) {
                    break;
                }
                fk3 fk3Var = fk3VarArr[i9];
                boolean H42 = H4(fk3Var);
                if (this.B3 && H42) {
                    hl.e3(new nv2(this, fk3Var, objArr, (byte) 5), 160L);
                } else {
                    int length = objArr.length;
                    N4(fk3Var);
                }
                i9++;
            }
            tj3 tj3Var = this.A0;
            if (tj3Var != null && tj3Var.getVisibility() == 0) {
                this.A0.d();
            }
            E5(-1, true);
            this.B3 = false;
            return;
        }
        if (i == lq7.t5) {
            F5(0, true);
            fk3[] fk3VarArr2 = this.f0;
            if (fk3VarArr2 != null) {
                for (fk3 fk3Var2 : fk3VarArr2) {
                    if (fk3Var2.getVisibility() == 0 && H4(fk3Var2)) {
                        oh3 oh3Var = this.T3;
                        hl.r(oh3Var);
                        hl.e3(oh3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == lq7.T) {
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
                fk3[] fk3VarArr3 = this.f0;
                if (i6 >= fk3VarArr3.length) {
                    return;
                }
                N4(fk3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == lq7.d2) {
                tj3 tj3Var2 = this.A0;
                if (tj3Var2 == null || tj3Var2.getVisibility() != 0) {
                    return;
                }
                tj3 tj3Var3 = this.A0;
                int defaultTabId = tj3Var3.getDefaultTabId();
                fu fuVar = tj3Var3.G;
                ArrayList arrayList2 = tj3Var3.h;
                int i10 = tj3Var3.n0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                eh4 eh4Var = (eh4) arrayList2.get(i10);
                if (eh4Var.d == tj3Var3.K.p(eh4Var.a) || tj3Var3.K.p(eh4Var.a) < 0) {
                    return;
                }
                fuVar.k1();
                if (tj3Var3.o0.get(i10) != eh4Var.a(true) || tj3Var3.j0) {
                    tj3Var3.j0 = true;
                    tj3Var3.requestLayout();
                    fuVar.setItemAnimator(tj3Var3.u0);
                    s20 s20Var = tj3Var3.J;
                    if (s20Var != null) {
                        s20Var.f();
                    }
                    tj3Var3.N = 0;
                    eh4 e = tj3Var3.e();
                    if (e != null) {
                        e.b(xd6.M0(2131750764, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        tj3Var3.N = jl9.v(24.0f, ((eh4) arrayList2.get(i11)).a(true), tj3Var3.N);
                    }
                    return;
                }
                return;
            }
            if (i == lq7.c5) {
                F5(0, true);
                return;
            }
            if (i == lq7.b5) {
                F5(0, true);
                return;
            }
            if (i == lq7.l4) {
                if (this.f0 != null) {
                    int i12 = 0;
                    while (true) {
                        fk3[] fk3VarArr4 = this.f0;
                        if (i12 >= fk3VarArr4.length) {
                            break;
                        }
                        ck3 ck3Var = fk3VarArr4[i12].a;
                        if (ck3Var != null) {
                            for (int i13 = 0; i13 < ck3Var.getChildCount(); i13++) {
                                View childAt = ck3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                tj3 tj3Var4 = this.A0;
                if (tj3Var4 != null) {
                    tj3Var4.getTabsContainer().k1();
                    return;
                }
                return;
            }
            if (i == lq7.L4) {
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.o(true);
                    return;
                }
                return;
            }
            if (i == lq7.D4) {
                v5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                F5(num.intValue(), true);
                tj3 tj3Var5 = this.A0;
                if (tj3Var5 != null && tj3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = ef7.s5;
                    if ((intValue & 256) != 0) {
                        this.A0.d();
                    }
                }
                if (this.a3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = ef7.s5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.a3));
                        this.b3 = M0;
                        this.actionBar.setTitle(ig3.l(M0));
                        this.d3.g(this.b3, this.e3);
                    }
                }
                if (this.f0 != null) {
                    for (int i16 = 0; i16 < this.f0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = ef7.s5;
                        if ((intValue3 & 4) != 0) {
                            this.f0[i16].d.P(true);
                        }
                    }
                }
                A5(wec.h(i2).f(), true);
                return;
            }
            int i18 = lq7.H2;
            boolean[] zArr = F4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == lq7.Y) {
                F5(0, true);
                return;
            }
            if (i == lq7.N) {
                if (this.f0 == null || this.U1) {
                    return;
                }
                br4 br4Var = this.u0;
                if (br4Var != null) {
                    z2 = br4Var.getProgressVisible();
                    this.u0.f(false, true);
                } else {
                    z2 = false;
                }
                for (fk3 fk3Var3 : this.f0) {
                    fk3Var3.d.e = false;
                }
                if (z2) {
                    S4(0.0f);
                    ValueAnimator valueAnimator = this.e0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.d0, 1.0f).setDuration(250L);
                    this.e0 = duration;
                    duration.setInterpolator(v43.f);
                    this.e0.addUpdateListener(new gh3(this, (byte) 0));
                    this.e0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    fk3[] fk3VarArr5 = this.f0;
                    if (i19 >= fk3VarArr5.length) {
                        break;
                    }
                    if (!fk3VarArr5[i19].a() || getMessagesController().D0() > 10) {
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
            if (i != lq7.h0) {
                if (i == lq7.f0) {
                    F5(0, true);
                    return;
                }
                if (i == lq7.I || i == lq7.J || i == lq7.L) {
                    int i20 = ef7.s5;
                    F5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == lq7.n0) {
                    T2();
                    return;
                }
                byte b = 15;
                if (i == lq7.P0) {
                    mj3 mj3Var = this.D0;
                    if (mj3Var == null || (z0aVar2 = mj3Var.e0) == null || (i5 = z0aVar2.i0) == 15) {
                        return;
                    }
                    int i21 = z0aVar2.t0;
                    uh7.a0(i21).a.c(new at(i21, i5, (Object) new xl3(z0aVar2), (byte) 6));
                    return;
                }
                if (i == lq7.s0) {
                    int i22 = ef7.s5;
                    F5(32768, true);
                    return;
                }
                if (i == lq7.S0) {
                    mj3 mj3Var2 = this.D0;
                    if (mj3Var2 == null || (z0aVar = mj3Var2.e0) == null) {
                        return;
                    }
                    z0aVar.f();
                    return;
                }
                if (i == lq7.T1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.f2 != connectionState) {
                        this.f2 = connectionState;
                        v5(true, false);
                        return;
                    }
                    return;
                }
                if (i == lq7.e5) {
                    v5(true, false);
                    mj3 mj3Var3 = this.D0;
                    if (mj3Var3 != null) {
                        int currentPosition = mj3Var3.getCurrentPosition();
                        bn0 bn0Var = mj3Var3.W;
                        z5(bn0Var != null && bn0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == lq7.J2) {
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
                        Runnable zh3Var = new zh3(this, chat, longValue, booleanValue, user, z);
                        i3();
                        if (this.z0[0] == null) {
                            zh3Var.run();
                            return;
                        }
                        if (gd2.c0(chat)) {
                            zh3Var.run();
                            return;
                        }
                        UndoView v3 = v3();
                        if (v3 != null) {
                            v3.j(booleanValue ? 1 : 95, longValue, zh3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == lq7.d0) {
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
                if (i == lq7.N2) {
                    r5(true, true);
                    E5(-1, true);
                    return;
                }
                if (i == lq7.O2) {
                    z3 = true;
                } else if (i != lq7.P2) {
                    if (i == lq7.Q2) {
                        d5();
                        return;
                    }
                    if (i == lq7.s1) {
                        f5();
                        p5();
                        ef7 messagesController = getMessagesController();
                        if (!messagesController.k5 && messagesController.B4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.v3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.v3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                ak6 ak6Var = new ak6();
                                oh3 oh3Var2 = new oh3(this, (byte) 14);
                                oh3 oh3Var3 = new oh3(this, b);
                                boolean z5 = c == 2;
                                ak6Var.G = (byte) 3;
                                ak6Var.a = 12;
                                ak6Var.e0 = oh3Var2;
                                ak6Var.f0 = oh3Var3;
                                ak6Var.h0 = z5;
                                ak6Var.i0 = true;
                                presentFragment(ak6Var);
                                getMessagesController().k5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == lq7.M) {
                            br4 br4Var2 = this.u0;
                            if (br4Var2 != null) {
                                br4Var2.f(true, true);
                            }
                            fk3[] fk3VarArr6 = this.f0;
                            if (fk3VarArr6 != null) {
                                for (fk3 fk3Var4 : fk3VarArr6) {
                                    ki3 ki3Var = fk3Var4.d;
                                    ki3Var.R = false;
                                    ki3Var.e = true;
                                    ki3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == lq7.v) {
                            if (!this.s3 || this.D0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            mj3 mj3Var4 = this.D0;
                            HashMap hashMap = mj3Var4.C0;
                            SparseArray sparseArray = mj3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof ci4) {
                                    ((ci4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < mj3Var4.getChildCount(); i25++) {
                                if (mj3Var4.getChildAt(i25) instanceof ci4) {
                                    ((ci4) mj3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            mj3Var4.P0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                th4 th4Var = (th4) arrayList4.get(i26);
                                a77 a77Var = (a77) hashMap.get(th4Var);
                                if (a77Var != null) {
                                    long B0 = a77.B0(a77Var.k);
                                    if (B0 < 0) {
                                        i4 = (int) (-B0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (a77Var.e1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(th4Var);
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
                                mj3Var4.A0.a(hashMap.size(), true);
                                r7 r7Var = mj3Var4.F0;
                                if (r7Var != null) {
                                    r7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == lq7.O4) {
                            if (this.f0 != null) {
                                while (true) {
                                    fk3[] fk3VarArr7 = this.f0;
                                    if (i7 >= fk3VarArr7.length) {
                                        break;
                                    }
                                    ok3 ok3Var = fk3VarArr7[i7].d.Q;
                                    if (ok3Var != null) {
                                        ok3Var.a.clear();
                                        ok3Var.b.clear();
                                        ok3Var.c.clear();
                                        ok3Var.d.clear();
                                        hl.r(ok3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = tz4.l1;
                            return;
                        }
                        if (i == lq7.W5) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.a3 != longValue3 || booleanValue2) {
                                return;
                            }
                            zm5 zm5Var = this.parentLayout;
                            if (zm5Var == null || zm5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == lq7.V5) {
                            if (this.a3 == ((Long) objArr[0]).longValue()) {
                                K2(true);
                                return;
                            }
                            return;
                        }
                        if (i == lq7.V4) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                p93 p93Var = this.X3;
                                if (!booleanValue3) {
                                    if (p93Var == null || p93Var.getTag() == null) {
                                        return;
                                    }
                                    p93 p93Var2 = this.X3;
                                    p93Var2.animate().setListener(null).cancel();
                                    p93Var2.animate().setListener(new v5(this, p93Var2, (byte) 18)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.X3.setTag(null);
                                    return;
                                }
                                if (p93Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    p93 p93Var3 = new p93(context);
                                    LinearLayout i30 = jl9.i(context, 1);
                                    s59 s59Var = new s59(context);
                                    s59Var.f(R.raw.db_migration_placeholder, lq7.f2, lq7.f2, null);
                                    s59Var.getAnimatedDrawable().F(1);
                                    s59Var.d();
                                    i30.addView(s59Var, rwe.r(lq7.f2, lq7.f2, 1));
                                    TextView textView = new TextView(context);
                                    ls2.q(24.0f, 1, 2131747497, textView, null);
                                    int i31 = xrb.G6;
                                    vsb.X(textView, i31, null);
                                    textView.setGravity(1);
                                    TextView m = tn8.m(i30, textView, rwe.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    m.setLineSpacing(hl.M(2.0f), 1.0f);
                                    ls2.q(14.0f, 1, 2131747496, m, null);
                                    vsb.X(m, i31, null);
                                    m.setGravity(1);
                                    TextView m2 = tn8.m(i30, m, rwe.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    ls2.q(14.0f, 1, 2131747495, m2, null);
                                    vsb.X(m2, i31, null);
                                    m2.setGravity(1);
                                    i30.addView(m2, rwe.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    p93Var3.addView(i30, rwe.e(-1, -2, 16));
                                    vsb.h(xrb.d6, null, p93Var3);
                                    p93Var3.setOnTouchListener(new o93());
                                    this.X3 = p93Var3;
                                    p93Var3.setAlpha(0.0f);
                                    ((zj3) this.fragmentView).addView(this.X3);
                                    this.X3.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.X3.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == lq7.d5) {
                            M2();
                            return;
                        }
                        if (i == lq7.p5) {
                            A5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == lq7.i5) {
                            A5(wec.h(i2).f(), true);
                            B5();
                            return;
                        }
                        if (i == lq7.w5) {
                            zArr[this.currentAccount] = false;
                            w4(getAccountInstance());
                            getMessagesController().j3(this.Y2);
                            return;
                        }
                        if (i == lq7.C5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                fk3[] fk3VarArr8 = this.f0;
                                if (i8 >= fk3VarArr8.length) {
                                    return;
                                }
                                fk3 fk3Var5 = fk3VarArr8[i8];
                                if (fk3Var5 != null && (((i3 = fk3Var5.s) == 7 || i3 == 8) && (ke7Var = getMessagesController().N[fk3Var5.s - 7]) != null && intValue5 == ke7Var.a)) {
                                    fk3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != lq7.P1) {
                                if (i == lq7.y5) {
                                    D5(this.W);
                                    F5(0, true);
                                    return;
                                }
                                if (i == lq7.a3) {
                                    B5();
                                    return;
                                }
                                if (i == lq7.e3) {
                                    p5();
                                    return;
                                }
                                if (i == lq7.j5) {
                                    p5();
                                    return;
                                }
                                if (i == lq7.z3 || i == lq7.B3) {
                                    p5();
                                    return;
                                } else if (i == lq7.R3) {
                                    p5();
                                    return;
                                } else {
                                    if (i == lq7.S3) {
                                        p5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i32 = 0;
                            while (true) {
                                fk3[] fk3VarArr9 = this.f0;
                                if (i32 >= fk3VarArr9.length) {
                                    return;
                                }
                                fk3 fk3Var6 = fk3VarArr9[i32];
                                if (fk3Var6.a != null) {
                                    int i33 = 0;
                                    while (true) {
                                        if (i33 < fk3Var6.a.getChildCount()) {
                                            View childAt2 = fk3Var6.a.getChildAt(i33);
                                            if (childAt2 instanceof ag3) {
                                                ag3 ag3Var = (ag3) childAt2;
                                                if (longValue4 == ag3Var.getDialogId()) {
                                                    ag3Var.z();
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
                M4(z3);
                E5(-1, true);
                return;
            }
            if (this.f0 == null) {
                return;
            }
            int i34 = 0;
            while (true) {
                fk3[] fk3VarArr10 = this.f0;
                if (i34 >= fk3VarArr10.length) {
                    int i35 = ef7.s5;
                    F5(512, true);
                    return;
                }
                if (fk3VarArr10[i34].a() && hl.P1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    th7 th7Var = this.r2;
                    if (booleanValue4) {
                        long j = th7Var.a;
                        if (longValue5 == j && longValue6 == th7Var.b) {
                            th7Var.a = 0L;
                            th7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j;
                        }
                    } else {
                        th7Var.a = longValue5;
                        th7Var.b = longValue6;
                    }
                    this.f0[i34].d.s = longValue5;
                }
                i34++;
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
        if (!hl.P1()) {
            this.X1 = true;
            return;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.o(true);
        }
        TLObject tLObject = this.Z1;
        if (tLObject != null) {
            mj3 mj3Var = this.D0;
            if (mj3Var != null) {
                mj3Var.e0.Q(this.Y1, tLObject);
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
        hh3 hh3Var;
        ie3 ie3Var;
        a8 a8Var;
        trb trbVar;
        int intValue;
        Integer num;
        int i3;
        jw5 K = jw5.K(this, this.l0);
        int i4 = xrb.A8;
        K.V(getThemedColor(i4), getThemedColor(i4));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 1;
        byte b4 = 0;
        if (this.a3 != 0) {
            if (gd2.N(this.b3)) {
                K.b(R.drawable.msg_customize, xd6.M0(2131751870, null), new dh3(this, b2), false);
                K.k();
            }
            K.h(new dh3(this, (byte) 11), xd6.M0(2131751869, null), this.b3.collapsed_in_dialogs);
            K.h(new dh3(this, (byte) 12), xd6.M0(2131751868, null), !this.b3.collapsed_in_dialogs);
            K.c0();
            K.a0(-hl.M(64.0f));
            return;
        }
        if (E3()) {
            K.b(R.drawable.msg_customize, xd6.M0(2131754128, null), new dh3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, xd6.M0(2131749022, null), new dh3(this, (byte) 14), false);
            K.c0();
            K.a0(-hl.M(64.0f));
            return;
        }
        trb trbVar2 = this.resourceProvider;
        if (trbVar2 != null ? trbVar2.a() : xrb.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743945;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743944;
        }
        K.b(i, xd6.M0(i2, null), new dh3(this, (byte) 15), false);
        K.k();
        byte b5 = 16;
        K.b(R.drawable.msg_contacts, xd6.M0(2131751737, null), new dh3(this, b5), false);
        K.b(R.drawable.msg_calls, xd6.M0(2131752569, null), new dh3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, xd6.M0(2131748019, null), new dh3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, xd6.M0(2131745621, null), new dh3(this, (byte) 19), false);
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        if (getMessagesController().l4.v0.f) {
            K.b(R.drawable.ic_gram, xd6.M0(2131742837, null), new dh3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = qu6.d0(wec.t0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i5 = 0;
                while (i5 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i5);
                    i5++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        hh3 hh3Var2 = new hh3(this, tL_attachMenuBot2, launchActivity2, b4);
                        ie3 ie3Var2 = new ie3(this, tL_attachMenuBot2, b3);
                        trb trbVar3 = K.d;
                        b = b5;
                        if (K.e == null) {
                            arrayList2 = arrayList3;
                            launchActivity = launchActivity2;
                        } else {
                            int i6 = xrb.F8;
                            f = f2;
                            int i7 = xrb.E8;
                            a8 a8Var2 = new a8(0, K.d, K.e, false, false);
                            a8Var2.setPadding(hl.M(18.0f), b4, hl.M(18.0f), b4);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = pob.b(str);
                            }
                            Pattern pattern = qu6.U1;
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
                                dkb f3 = yp3.f(tL_attachMenuBotIcon.icon, xrb.c7, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.v0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : xrb.v0(i6, trbVar3), PorterDuff.Mode.SRC_IN);
                                }
                                mp5 b6 = mp5.b(tL_attachMenuBotIcon.icon);
                                hh3Var = hh3Var2;
                                a8Var = a8Var2;
                                trbVar = trbVar3;
                                ie3Var = ie3Var2;
                                a8Var.k(charSequence, b6, "24_24", f3, tL_attachMenuBot2);
                                de0 de0Var = a8Var.h;
                                if (de0Var != null) {
                                    de0Var.setLayoutParams(rwe.e(24, 24, (xd6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                hh3Var = hh3Var2;
                                ie3Var = ie3Var2;
                                a8Var = a8Var2;
                                trbVar = trbVar3;
                                a8Var.j(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.u0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.v0 == null) {
                                a8Var.c(i7, i6);
                                Integer num4 = K.v0;
                                a8Var.setIconColorImage(num4 == null ? num4.intValue() : xrb.v0(i6, trbVar));
                                num = K.w0;
                                if (num == null) {
                                    a8Var.setSelectorColor(num.intValue());
                                } else {
                                    a8Var.h(0.12f, i7);
                                }
                                a8Var.setOnClickListener(new ve3(K, hh3Var, (byte) 28));
                                a8Var.setOnLongClickListener(new v0(K, ie3Var, (byte) 2));
                                i3 = K.d0;
                                if (i3 <= 0) {
                                    a8Var.setMinimumWidth(hl.M(i3));
                                    K.r(a8Var, rwe.o(K.d0, -2));
                                } else {
                                    K.r(a8Var, rwe.o(-1, -2));
                                }
                                b5 = b;
                                f2 = f;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                b3 = 1;
                                b4 = 0;
                            } else {
                                intValue = xrb.v0(i7, trbVar);
                            }
                            Integer num5 = K.v0;
                            a8Var.d(intValue, num5 != null ? num5.intValue() : xrb.v0(i6, trbVar));
                            Integer num42 = K.v0;
                            a8Var.setIconColorImage(num42 == null ? num42.intValue() : xrb.v0(i6, trbVar));
                            num = K.w0;
                            if (num == null) {
                            }
                            a8Var.setOnClickListener(new ve3(K, hh3Var, (byte) 28));
                            a8Var.setOnLongClickListener(new v0(K, ie3Var, (byte) 2));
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
            K.b(R.drawable.msg_settings_old, xd6.M0(2131745215, null), new dh3(this, (byte) 10), false);
        }
        a8 a8Var3 = this.p0;
        if (a8Var3 != null) {
            vsb.X(a8Var3.b, xrb.Ri, getResourceProvider());
            this.p0.setOnClickListener(new ve3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().l3 && !qia.v1.isEmpty())) {
                K.k();
                K.c(this.p0);
            }
        }
        K.c0();
        K.a0(-hl.M(f4));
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
        hl.g3(this.parentLayout, "newChatsRow");
    }

    public final void f5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().v3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = xd6.M0(2131749065, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    idVar.U = hl.T2(xd6.M0(2131749066, null));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    alertDialog$Builder.j(xd6.M0(2131749296, null), new jh3(this, (byte) 5));
                    showDialog(idVar, new fh3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        jw5 jw5Var = this.M0;
        if (jw5Var != null) {
            jw5Var.v();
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
            vsb.s(this.i1, xrb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = xrb.z8;
            vsb.R(imageView2, xrb.f0(getThemedColor(i), 1, -1), null, vsb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new ih3(this, b));
            q.addView(this.i1, rwe.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(q.getContext());
        this.j1 = numberTextView;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(hl.o());
        this.j1.setTextColor(getThemedColor(xrb.y8));
        q.addView(this.j1, rwe.m(1.0f, 0, -1, this.X ? 18 : 72, 0, 0));
        this.j1.setOnTouchListener(new e02((byte) 5));
        this.m1 = q.g(100, R.drawable.msg_pin, hl.M(48.0f));
        this.n1 = q.g(lq7.o1, R.drawable.msg_mute, hl.M(48.0f));
        this.o1 = q.g(lq7.r1, R.drawable.msg_archive, hl.M(48.0f));
        this.l1 = q.h(lq7.m1, R.drawable.msg_delete, hl.M(48.0f), xd6.M0(2131751555, null));
        r7 h = q.h(0, R.drawable.ic_ab_other, hl.M(48.0f), xd6.M0(2131754834, null));
        q.addView(new View(getParentActivity()), rwe.o(5, -1));
        this.s1 = h.e(lq7.p1, R.drawable.msg_archive, xd6.M0(2131754157, null));
        this.p1 = h.e(lq7.s1, R.drawable.msg_pin, xd6.M0(2131751410, null));
        this.q1 = h.e(lq7.t1, R.drawable.msg_addfolder, xd6.M0(2131750769, null));
        this.r1 = h.e(lq7.u1, R.drawable.msg_removefolder, xd6.M0(2131750667, null));
        this.u1 = h.e(101, R.drawable.msg_markread, xd6.M0(2131748427, null));
        this.t1 = h.e(lq7.n1, R.drawable.msg_clear, xd6.M0(2131752046, null));
        this.v1 = h.e(lq7.q1, R.drawable.msg_block, xd6.M0(2131753677, null));
        this.n1.setOnLongClickListener(new nh3(this, b2));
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
        fk3[] fk3VarArr;
        float max;
        tj3 tj3Var;
        gd0 gd0Var;
        z2(j, view);
        boolean y = this.actionBar.y();
        ArrayList arrayList = this.K2;
        boolean z = true;
        char c = 1;
        if (!y) {
            if (this.s3) {
                g3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof n47)) {
                    this.actionBar.setBackButtonDrawable(new gd0(false));
                }
            } else {
                g3(null);
            }
            hl.u1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(xrb.d6));
            this.actionBar.R(null, null);
            int i3 = this.f0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.y() && !this.actionBar.z(null))) {
                n3 = getMessagesController().W0(this.Y2);
            } else if (J3(this.f0[0])) {
                ke7 r3 = r3(this.f0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && r3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (ig3.B(j2) && (a1 = getMessagesController().a1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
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
                            fk3[] fk3VarArr2 = this.f0;
                            if (i5 >= fk3VarArr2.length) {
                                break;
                            }
                            fk3VarArr2[i5].d.I = true;
                            i5++;
                        }
                    }
                    int i6 = ef7.s5;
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
                        hl.y(view2);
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
                    fk3VarArr = this.f0;
                    if (i2 < fk3VarArr.length) {
                        break;
                    }
                    fk3 fk3Var = fk3VarArr[i2];
                    if (fk3Var != null) {
                        fk3Var.a.L0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, hl.M((!this.L ? 81 : 0) + 48) + this.O);
                if (max != 0.0f) {
                    this.Q = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.x3.addUpdateListener(new sh3(this, max, (byte) 0));
                this.x3.addListener(new gj3(this, max, c == true ? 1 : 0));
                this.x3.setInterpolator(v43.f);
                this.x3.setDuration(200L);
                this.x3.start();
                tj3Var = this.A0;
                if (tj3Var != null) {
                    tj3Var.c(xrb.xi, xrb.wi, xrb.vi, xrb.yi, xrb.w8);
                }
                gd0Var = this.g1;
                if (gd0Var != null) {
                    gd0Var.c(true, 1.0f);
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
                fk3VarArr = this.f0;
                if (i2 < fk3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, hl.M((!this.L ? 81 : 0) + 48) + this.O);
            if (max != 0.0f) {
            }
            this.x3.addUpdateListener(new sh3(this, max, (byte) 0));
            this.x3.addListener(new gj3(this, max, c == true ? 1 : 0));
            this.x3.setInterpolator(v43.f);
            this.x3.setDuration(200L);
            this.x3.start();
            tj3Var = this.A0;
            if (tj3Var != null) {
            }
            gd0Var = this.g1;
            if (gd0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            z3(true);
            return;
        }
        o5(false);
        this.j1.a(arrayList.size(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final um5 getBackButtonState() {
        return (E3() || this.H3.f) ? um5.a : um5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d4, 1.0f);
            this.g4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? lq7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.d4, 1.0f);
        this.g4 = ofFloat2;
        ofFloat2.addUpdateListener(new gh3(this, (byte) 1));
        this.g4.setInterpolator(v43.g);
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
            arrayList.add(new xsb(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.t8));
        }
        int i2 = this.Y2;
        mj3 mj3Var = this.D0;
        if (i2 == 0) {
            if (mj3Var != null) {
                arrayList.add(new xsb(mj3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
            }
            arrayList.add(new xsb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{xrb.s1}, (wsb) null, !this.X ? xrb.A8 : xrb.Xl));
            arrayList.add(new xsb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.C8));
            arrayList.add(new xsb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.D8));
        } else {
            if (mj3Var != null) {
                arrayList.add(new xsb(mj3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
            }
            arrayList.add(new xsb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{xrb.s1}, (wsb) null, !this.X ? xrb.P8 : xrb.Xl));
            arrayList.add(new xsb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Q8));
            arrayList.add(new xsb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.R8));
        }
        arrayList.add(new xsb(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.x8));
        NumberTextView numberTextView = this.j1;
        int i3 = xrb.y8;
        arrayList.add(new xsb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i3));
        if (this.A0 != null) {
            a aVar = this.actionBar;
            if (aVar == null || !aVar.y()) {
                arrayList.add(new xsb(this.A0, 0, new Class[]{ih4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (wsb) null, xrb.K8));
                arrayList.add(new xsb(this.A0.getTabsContainer(), 262148, new Class[]{gh4.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.I8));
                arrayList.add(new xsb(this.A0.getTabsContainer(), 262148, new Class[]{gh4.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.J8));
                arrayList.add(new xsb(this.A0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.L8));
            } else {
                arrayList.add(new xsb(this.A0, 0, new Class[]{ih4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (wsb) null, xrb.xi));
                arrayList.add(new xsb(this.A0.getTabsContainer(), 262148, new Class[]{gh4.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.wi));
                arrayList.add(new xsb(this.A0.getTabsContainer(), 262148, new Class[]{gh4.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.vi));
            }
        }
        arrayList.addAll(s3f.a(new t00(this, (byte) 6), xrb.w8, i3));
        int i4 = 0;
        while (true) {
            b = 2;
            b2 = 3;
            if (i4 >= 3) {
                break;
            }
            if (i4 == 2) {
                mj3 mj3Var2 = this.D0;
                if (mj3Var2 != null) {
                    view = mj3Var2.b0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new xsb(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.i6));
                        arrayList.add(new xsb(view2, 0, new Class[]{cd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wsb) null, xrb.h6));
                        int i5 = p75.h;
                        arrayList.add(new xsb(view2, 4, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.o6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                fk3[] fk3VarArr = this.f0;
                if (fk3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < fk3VarArr.length ? fk3VarArr[i4].a : null;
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
                fk3[] fk3VarArr2 = this.f0;
                if (i6 >= fk3VarArr2.length) {
                    break;
                }
                if (this.Y2 == 0) {
                    ck3 ck3Var = fk3VarArr2[i6].a;
                    int i7 = xrb.d6;
                    arrayList.add(new xsb(ck3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i7));
                    i = i7;
                } else {
                    ck3 ck3Var2 = fk3VarArr2[i6].a;
                    int i8 = xrb.d6;
                    arrayList.add(new xsb(ck3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i8));
                    i = i8;
                }
                boolean z = qia.a;
                int i9 = xrb.q6;
                arrayList.add(new xsb(this.f0[i6].a, 0, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, i9));
                arrayList.add(new xsb(this.f0[i6].a, 0, new Class[]{pob.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, i9));
                arrayList.add(new xsb(this.f0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h6));
                this.f0[i6].d.getClass();
                arrayList.add(new xsb((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.z0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new xsb(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.wj));
            i10++;
        }
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.i5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.j5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.k5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.m5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.n5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.o5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.q7));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.p5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.q5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.r5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.s5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.J5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.p7));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.t5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.u5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.v5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.w5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.x5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.y5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.z5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.D5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.E5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.H5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.I5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.A5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.B5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.C5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.F5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.K5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.M5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.N5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.O5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.P5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Q5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.R5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.S5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.U5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.V5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.zj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Aj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ej));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Fj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Gj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Hj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ij));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Jj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Kj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Lj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Mj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Nj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Oj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Kh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Lh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Mh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Nh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Oh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ph));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Qh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Rh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Sh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Th));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Uh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Vh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Wh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Zh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.ai));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.bi));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Xh));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Yh));
        vi4 vi4Var = this.c0;
        if (vi4Var != null) {
            arrayList.addAll(vi4Var.getThemeDescriptions());
            this.c0.updateColors();
        }
        br3 br3Var = this.i0;
        if (br3Var != null) {
            br3Var.updateColors();
            this.i0.invalidate();
        }
        mj3 mj3Var3 = this.D0;
        if (mj3Var3 != null) {
            t0a t0aVar = mj3Var3.c0;
            SparseArray sparseArray = mj3Var3.h;
            yz9 yz9Var = mj3Var3.b0;
            for (int i11 = 0; i11 < yz9Var.getChildCount(); i11++) {
                View childAt = yz9Var.getChildAt(i11);
                if ((childAt instanceof qy8) || (childAt instanceof ag3) || (childAt instanceof zg5)) {
                    arrayList.add(new xsb(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
                }
            }
            for (int i12 = 0; i12 < mj3Var3.getChildCount(); i12++) {
                if (mj3Var3.getChildAt(i12) instanceof ci4) {
                    arrayList.addAll(((ci4) mj3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof ci4) {
                    arrayList.addAll(((ci4) view3).getThemeDescriptions());
                }
            }
            ci4 ci4Var = mj3Var3.P0;
            if (ci4Var != null) {
                arrayList.addAll(ci4Var.getThemeDescriptions());
            }
            arrayList.add(new xsb(t0aVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G6));
            arrayList.add(new xsb(t0aVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.y6));
            arrayList.addAll(s3f.a(new t00(mj3Var3, (byte) 17), xrb.y8));
        }
        fl3 fl3Var = this.O1;
        byte b3 = 18;
        if (fl3Var != null) {
            arrayList.addAll(s3f.a(new t00(new lh3(fl3Var, b), b3), xrb.d6, xrb.G6, xrb.y6));
        }
        vcc vccVar = this.P1;
        if (vccVar != null) {
            arrayList.addAll(s3f.a(new t00(new lh3(vccVar, b2), b3), xrb.d6, xrb.G6, xrb.y6, xrb.I6, xrb.q7));
        }
        l9 l9Var = this.N1;
        if (l9Var != null) {
            arrayList.addAll(s3f.a(new t00(new lh3(l9Var, (byte) 4), b3), xrb.d6, xrb.G6, xrb.y6, xrb.I6, xrb.q7));
        }
        return arrayList;
    }

    public final void h3() {
        mj3 mj3Var = this.D0;
        if ((mj3Var != null && mj3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        mj3 mj3Var2 = new mj3(this, getParentActivity(), this, this.p2 != null ? 2 : !this.n2 ? 1 : 0, this.T0, this.Y2, this.a3, new pdd((Object) this, (byte) 29));
        this.D0 = mj3Var2;
        this.glassEngine.c(mj3Var2);
        ((zj3) this.fragmentView).addView(this.D0, this.C0);
        mj3 mj3Var3 = this.D0;
        mj3Var3.e0.V = new oj3(this);
        mj3Var3.l0.setOnItemClickListener(new jh3(this, b3));
        this.D0.q0.setOnItemClickListener(new jh3(this, b));
        this.D0.x0.setOnItemClickListener(new kh3(this, b3));
        this.D0.q0.setOnItemLongClickListener(new jh3(this, b2));
        this.D0.b0.setOnItemClickListener(new jh3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new hi3(this));
        this.D0.setFilteredSearchViewDelegate(new jh3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.v4);
    }

    public final void h4() {
        PasskeysActivity.e0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void h5(long j, View view) {
        int i = -this.N3;
        this.N3 = i;
        hl.B3(i, view, null);
        yw0.E.a();
        String r = j >= 0 ? jfc.r(ef7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
        (getMessagesController().M3() ? e31.b0(this).Q(R.raw.star_premium_2, 36, hl.T2(xd6.a0(null, null, 2131743407, r))) : e31.b0(this).K(R.raw.star_premium_2, hl.T2(xd6.a0(null, null, 2131743407, r)), xd6.M0(2131743406, null), new oh3(this, (byte) 3))).j();
    }

    public final void i3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new hj3(this, parentActivity);
            FrameLayout.LayoutParams d = rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
            zj3 zj3Var = (zj3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.y0 + 1;
            this.y0 = i2;
            zj3Var.addView(undoView, i2, d);
        }
    }

    public final /* synthetic */ void i4() {
        ef7.s1(this.currentAccount).v4(0L, "SETUP_PASSKEY");
        p5();
    }

    public final void i5(boolean z) {
        if (this.f0 == null || this.O3 == z) {
            return;
        }
        this.O3 = z;
        int i = 0;
        while (true) {
            fk3[] fk3VarArr = this.f0;
            if (i >= fk3VarArr.length) {
                return;
            }
            if (z) {
                fk3VarArr[i].a.setScrollbarFadingEnabled(false);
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
        xi3 xi3Var;
        return (this.l2 || (xi3Var = this.H3) == null || xi3Var.getFragment() == null) ? fn2.h(getThemedColor(xrb.d6)) > 0.699999988079071d : this.H3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // nl6
    public final j15 j() {
        return this.r4;
    }

    public final void j3(final long j, final long j2, boolean z, final r3c r3cVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (J2(j)) {
            int i = this.T0;
            if (i == 11 || i == 12 || i == 13) {
                if (ig3.D(j)) {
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
                    if (!gd2.N(M03) || !gd2.w(1, M03)) {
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
                id idVar = new id(3, null, getParentActivity());
                TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
                tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new ci3(this, idVar, user, chat, j, tL_messages_checkHistoryImportPeer));
                try {
                    idVar.q(300L);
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
                    arrayList.add(th7.a(j, j2));
                    if (this.E2.q(this, arrayList, null, false, this.L2, this.M2, this.N2, r3cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                }
                Runnable ef2Var = new ef2((Object) this, j, (Object) new n30((Object) this, j, j2, (Object) r3cVar, (byte) 2), (byte) 21);
                if (j < 0) {
                    l5(getMessagesController().M0(Long.valueOf(-j)), ef2Var, null);
                    return;
                }
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.I));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = xd6.a0(null, null, 2131754059, jfc.k(X12, true), jfc.k(X13, true));
                id idVar2 = alertDialog$Builder.a;
                idVar2.S = a0;
                idVar2.U = TextUtils.concat(hl.T2(xd6.a0(null, null, 2131754060, jfc.k(X12, true), jfc.k(X13, true))));
                alertDialog$Builder.j(xd6.a0("Send", null, 2131745360, new Object[0]), new hu2(ef2Var, (byte) 22));
                alertDialog$Builder.g(xd6.a0("Cancel", null, 2131752562, new Object[0]), new bv9((byte) 27));
                showDialog(idVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (ig3.B(j)) {
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (X14 == null) {
                        return;
                    }
                    M0 = xd6.M0(2131745316, null);
                    b0 = xd6.b0(this.h2, jfc.r(X14));
                    M02 = xd6.M0(2131745360, null);
                } else if (!ig3.D(j)) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                    if (M04 == null) {
                        return;
                    }
                    String str = M04.title;
                    if (j2 != 0 && (f = getMessagesController().h4.f(M04.id, j2)) != null) {
                        str = ((Object) str) + " " + f.title;
                    }
                    if (this.j2 != null) {
                        M0 = xd6.M0(2131754359, null);
                        b0 = xd6.b0(this.j2, str);
                        M02 = xd6.M0(2131754479, null);
                    } else {
                        M0 = xd6.M0(2131745316, null);
                        b0 = xd6.b0(this.i2, str);
                        M02 = xd6.M0(2131745360, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = xd6.M0(2131745316, null);
                    b0 = xd6.b0(this.i2, xd6.M0(2131745621, null));
                    M02 = xd6.M0(2131745360, null);
                } else {
                    TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                    if (X15 == null || this.h2 == null) {
                        return;
                    }
                    M0 = xd6.M0(2131745316, null);
                    b0 = xd6.b0(this.h2, jfc.r(X15));
                    M02 = xd6.M0(2131745360, null);
                }
                id idVar3 = alertDialog$Builder2.a;
                idVar3.S = M0;
                idVar3.U = hl.T2(b0);
                alertDialog$Builder2.j(M02, new fd() { // from class: di3
                    @Override // fd
                    public final void u(id idVar4, int i2) {
                        gk3.this.j3(j, j2, false, r3cVar);
                    }
                });
                alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                if (showDialog(idVar3) == null) {
                    idVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void j4() {
        ef7.s1(this.currentAccount).v4(0L, "PREMIUM_GRACE");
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
        mj3 mj3Var;
        boolean z6;
        tmc tmcVar;
        TLRPC.Chat chat;
        xi3 xi3Var;
        mj3 mj3Var2;
        mj3 mj3Var3;
        float f;
        ui3 ui3Var;
        mj3 mj3Var4;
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
                    mj3Var = this.D0;
                    if (mj3Var != null) {
                        mj3Var.R0 = z5;
                    }
                    z6 = z5 || this.L;
                    this.u3 = z6;
                    if (z6) {
                        this.v3 = true;
                    }
                    tmcVar = this.b0;
                    if (tmcVar != null && mj3Var != null && !z5 && this.a3 == 0) {
                        tmc l = mj3Var.l(-2, false);
                        this.b0 = l;
                        this.a0.addView(l, 0, rwe.e(-1, -1, lq7.D1));
                    } else if (this.a0 != null && z5 && this.a3 == 0) {
                        hl.C2(tmcVar);
                        this.b0 = null;
                    }
                    if (this.D0 != null) {
                        b3(false);
                        this.D0.setKeyboardHeight(((zj3) this.fragmentView).getKeyboardHeight());
                        mj3 mj3Var5 = this.D0;
                        mj3Var5.D0.clear();
                        mj3Var5.M();
                    }
                    chat = this.b3;
                    if (chat == null) {
                        ti4 ti4Var = new ti4(R.drawable.search_users_filled, 4, ig3.t(chat));
                        ti4Var.f = this.b3;
                        A2(ti4Var);
                    } else if (this.Y2 != 0 && ((xi3Var = this.H3) == null || !xi3Var.c())) {
                        A2(new ti4(R.drawable.chats_archive, 2131754135, null, 7));
                    }
                }
            }
            z5 = false;
            mj3Var = this.D0;
            if (mj3Var != null) {
            }
            if (z5) {
            }
            this.u3 = z6;
            if (z6) {
            }
            tmcVar = this.b0;
            if (tmcVar != null) {
            }
            if (this.a0 != null) {
                hl.C2(tmcVar);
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
        if (z7 && (mj3Var4 = this.D0) != null && mj3Var4.e0.M()) {
            hl.h3(getParentActivity(), this.classGuid);
        } else {
            hl.W2(getParentActivity(), this.classGuid);
        }
        if (!z && (ui3Var = this.F0) != null && this.H0) {
            ui3Var.setVisibility(0);
        }
        Object[] objArr = qia.o() == 0 || !oa6.e(32768);
        if (z7) {
            if (z) {
                mj3 mj3Var6 = this.D0;
                if (mj3Var6 != null) {
                    mj3Var6.setVisibility(0);
                    mj3 mj3Var7 = this.D0;
                    mj3Var7.setPosition(0);
                    if (mj3Var7.e0.b() > 0) {
                        mj3Var7.f0.g1(0, 0);
                    }
                    e76 e76Var = mj3Var7.k0;
                    if (e76Var != null) {
                        e76Var.g1(0, 0);
                    }
                    e76 e76Var2 = mj3Var7.p0;
                    if (e76Var2 != null) {
                        e76Var2.g1(0, 0);
                    }
                    e76 e76Var3 = mj3Var7.w0;
                    if (e76Var3 != null) {
                        e76Var3.g1(0, 0);
                    }
                    mj3Var7.h.clear();
                }
                s5(true, null, null, false, false);
                tmc tmcVar2 = this.b0;
                if (tmcVar2 != null) {
                    tmcVar2.b(false, false);
                }
            } else {
                this.f0[0].a.setVisibility(0);
                this.f0[0].setVisibility(0);
            }
            T4(true, true);
            this.f0[0].a.setVerticalScrollBarEnabled(false);
            mj3 mj3Var8 = this.D0;
            if (mj3Var8 != null) {
                vsb.h(xrb.d6, getResourceProvider(), mj3Var8);
            }
            this.y1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            fk3 fk3Var = this.f0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(fk3Var, (Property<fk3, Float>) property, z ? 0.0f : 1.0f));
            fk3[] fk3VarArr = this.f0;
            if (objArr == true) {
                fk3VarArr[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(fk3VarArr[0], (Property<fk3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.f0[0], (Property<fk3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            xi3 xi3Var2 = this.H3;
            if (xi3Var2 != null) {
                xi3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.H3, (Property<xi3, Float>) property, z ? 0.0f : 1.0f));
            }
            mj3 mj3Var9 = this.D0;
            if (mj3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(mj3Var9, (Property<mj3, Float>) property, z ? 1.0f : 0.0f));
                if (this.L) {
                    float M = hl.M(81.0f) + this.O + hl.M(48.0f);
                    mj3 mj3Var10 = this.D0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(mj3Var10, this.J3, f, M));
                }
                mj3 mj3Var11 = this.D0;
                if (objArr == true) {
                    mj3Var11.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(mj3Var11, (Property<mj3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.D0, (Property<mj3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.h0 != null) {
                v5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new gh3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.y1.playTogether(arrayList2);
            this.y1.setDuration(z ? 200L : 180L);
            this.y1.setInterpolator(v43.g);
            if (!z) {
                this.y1.setStartDelay(20L);
            }
            this.y1.addListener(new dj3(this, z, b));
            this.r3.d();
            this.y1.start();
        } else {
            T4(false, true);
            fk3[] fk3VarArr2 = this.f0;
            if (z) {
                fk3VarArr2[0].a.g1();
            } else {
                ck3 ck3Var = fk3VarArr2[0].a;
                if (ck3Var.h1) {
                    ck3Var.h1 = false;
                    ck3Var.N0(false);
                }
            }
            this.f0[0].setAlpha(z ? 0.0f : 1.0f);
            fk3[] fk3VarArr3 = this.f0;
            if (objArr == true) {
                fk3VarArr3[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                fk3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.f0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            mj3 mj3Var12 = this.D0;
            if (mj3Var12 != null) {
                mj3Var12.setAlpha(z ? 1.0f : 0.0f);
                mj3 mj3Var13 = this.D0;
                if (objArr == true) {
                    mj3Var13.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    mj3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.D0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.D0.setVisibility(z ? 0 : 8);
            }
            sj3 sj3Var = this.Y;
            if (sj3Var != null) {
                sj3Var.setTranslationY(t3() + (z ? -hl.M(36.0f) : 0));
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
        if (i2 >= 0 && (mj3Var3 = this.D0) != null) {
            mj3Var3.setPosition(mj3Var3.O(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (mj3Var2 = this.D0) != null) {
            mj3Var2.setPosition((mj3Var2.t0 ? 1 : 0) + 5);
            z5(true);
        }
        a3();
        p5();
    }

    public final void k3(Canvas canvas, int i) {
        zm5 zm5Var;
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
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (zm5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) zm5Var).n(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void k4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        ef7.s1(this.currentAccount).v4(0L, tL_pendingSuggestion.suggestion);
        p5();
    }

    public final void k5() {
        int i;
        int i2;
        if (this.N0 != null || qia.w) {
            return;
        }
        if (!this.L || this.F0.g()) {
            v4a[] v4aVarArr = new v4a[1];
            TLRPC.User f = wec.h(wec.t0).f();
            xpa titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.F3.f();
                Drawable drawable = this.F3.f[0];
                Rect rect = hl.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - hl.M(16.0f);
                i = hl.M(4.0f) + (rect.centerX() - hl.M(16.0f));
                zm zmVar = this.G3;
                if (zmVar != null) {
                    zmVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            yi3 yi3Var = new yi3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), v4aVarArr);
            if (f != null && ig3.g(f.emoji_status) > 0) {
                yi3Var.setExpireDateHint(ig3.g(f.emoji_status));
            }
            Long l = this.D3;
            if (l != null) {
                yi3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.F3.f[0];
                yi3Var.setSelected(drawable2 instanceof wl ? Long.valueOf(((wl) drawable2).h()) : null);
            }
            yi3Var.setSaveState(1);
            yi3Var.y(this.F3, titleTextView);
            zi3 zi3Var = new zi3(this, yi3Var);
            this.N0 = zi3Var;
            v4aVarArr[0] = zi3Var;
            zi3Var.showAsDropDown(this.actionBar, hl.M(16.0f), i2, 48);
            v4aVarArr[0].a();
        }
    }

    public final void l3(long j, boolean z) {
        if (this.f0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            fk3[] fk3VarArr = this.f0;
            if (i >= fk3VarArr.length) {
                return;
            }
            int childCount = fk3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.f0[i].a.getChildAt(i2);
                    if (childAt instanceof ag3) {
                        ag3 ag3Var = (ag3) childAt;
                        if (ag3Var.getDialogId() == j) {
                            ag3Var.e0(z, true);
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
        ef7.s1(this.currentAccount).v4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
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
    /* JADX WARN: Type inference failed for: r13v0, types: [gk3, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        boolean V = gd2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = xd6.a0(null, null, 2131754059, chat.title, jfc.k(X1, true));
        id idVar = alertDialog$Builder.a;
        idVar.S = a02;
        SpannableStringBuilder T2 = hl.T2(xd6.a0(null, null, 2131754060, chat.title, jfc.k(X1, true)));
        Boolean bool = this.H.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().z2(chat, X1)) {
            charSequence = r10;
        }
        if (this.H.bot_admin_rights == null) {
            a0 = xd6.a0(null, null, 2131754062, jfc.k(X1, true), chat.title);
        } else {
            String k = jfc.k(X1, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.H.bot_admin_rights;
            int i = of9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                uv6.r(1, V ? xd6.M0(2131751281, null) : xd6.M0(2131751280, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                uv6.r(1, xd6.M0(2131751269, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                uv6.r(1, xd6.M0(2131751276, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                uv6.r(1, xd6.M0(V ? 2131751278 : 2131751273, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                uv6.r(1, xd6.M0(2131751285, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                uv6.r(1, xd6.M0(2131751287, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                uv6.r(1, xd6.M0(2131751270, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                uv6.r(1, xd6.M0(2131751288, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                uv6.r(1, xd6.M0(2131751260, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                uv6.r(1, xd6.M0(2131744550, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                uv6.r(1, xd6.M0(2131748438, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((pf9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((pf9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = xd6.a0(null, null, 2131754061, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", hl.T2(a0));
        idVar.U = TextUtils.concat(T2, charSequence);
        alertDialog$Builder.j(xd6.a0("Send", null, 2131745360, new Object[0]), new td(runnable, (byte) 7));
        alertDialog$Builder.g(xd6.a0("Cancel", null, 2131752562, new Object[0]), new td(runnable2, (byte) 8));
        showDialog(idVar);
    }

    public final void m4(nj0 nj0Var) {
        ArrayList arrayList = nj0Var.c;
        if (arrayList.size() != 1) {
            ty4.g1(false, nj0Var);
            return;
        }
        qz4 qz4Var = new qz4(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        qz4Var.b1(true);
        showDialog(qz4Var);
    }

    public final void m5(boolean z) {
        fk3[] fk3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            fk3VarArr = this.f0;
            if (i2 >= fk3VarArr.length) {
                break;
            }
            fk3VarArr[i2].a.F0();
            i2++;
        }
        char c = (!z || fk3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = fk3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().T0().size()) {
            return;
        }
        ke7 ke7Var = (ke7) getMessagesController().T0().get(this.f0[c].h);
        boolean d = ke7Var.d();
        fk3[] fk3VarArr2 = this.f0;
        if (d) {
            fk3 fk3Var = fk3VarArr2[c];
            fk3Var.s = this.T0;
            ck3 ck3Var = fk3Var.a;
            int i4 = ck3.C3;
            ck3Var.G1();
        } else {
            if (fk3VarArr2[c ^ 1].s == 7) {
                fk3VarArr2[c].s = 8;
            } else {
                fk3VarArr2[c].s = 7;
            }
            fk3VarArr2[c].a.setScrollEnabled(true);
            ef7 messagesController = getMessagesController();
            char c2 = this.f0[c].s == 8 ? (char) 1 : (char) 0;
            ke7[] ke7VarArr = messagesController.N;
            ke7 ke7Var2 = ke7VarArr[c2];
            if (ke7Var2 != ke7Var) {
                ke7VarArr[c2] = ke7Var;
                int i5 = c2 ^ 1;
                if (ke7VarArr[i5] == ke7Var) {
                    ke7VarArr[i5] = null;
                }
                if (ke7VarArr[c2] != null) {
                    messagesController.h5(null);
                } else if (ke7Var2 != null) {
                    ke7Var2.k.clear();
                    ke7Var2.l.clear();
                }
            }
        }
        fk3[] fk3VarArr3 = this.f0;
        if (fk3VarArr3.length > 1) {
            fk3VarArr3[1].F = ke7Var.p;
        }
        fk3 fk3Var2 = fk3VarArr3[c];
        ki3 ki3Var = fk3Var2.d;
        ki3Var.h = fk3Var2.s;
        ki3Var.f();
        fk3 fk3Var3 = this.f0[c];
        gi3 gi3Var = fk3Var3.c;
        if (fk3Var3.s == 0 && x3() && this.f0[c].w == 2) {
            i = 1;
        }
        gi3Var.g1(i, (int) this.O);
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
        ef7 s1 = ef7.s1(k5.a(i).a);
        ik6 ik6Var = s1.R;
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
                arrayList8.add(new bk3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.x2) {
                arrayList8.add(new bk3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.A2 && gd2.U(i, -dialog.id)) || (this.x2 && (gd2.m0(i, -dialog.id) || !gd2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new bk3(2));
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
            ke7 ke7Var = s1.N[i2 != 7 ? 1 : 0];
            return ke7Var == null ? s1.W0(i3) : this.T0 == 3 ? ke7Var.l : ke7Var.k;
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
                    if (user != null && !ik6Var.d(user.id) && z4(user)) {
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
                        if (chat != null && !ik6Var.d(-chat.id) && y4(chat, X1)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (gd2.T(chat)) {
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
                if (X12 != null && !jfc.z(X12)) {
                    if (!r9) {
                        if (X12.bot) {
                            if (this.C2) {
                                if (jfc.D(X12)) {
                                }
                            }
                        } else if (this.B2) {
                            if (jfc.D(X12)) {
                            }
                        }
                        this.Z3.add(dialog4);
                    } else if (!jfc.C(X12.id) && !ef7.K2(X12)) {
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
                if (M0 != null && !gd2.V(M0)) {
                    if (r9) {
                        if (gd2.n0(M0)) {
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
                if (M02 != null && !gd2.V(M02)) {
                    if (r9) {
                        if (gd2.n0(M02)) {
                            this.Z3.add(dialog6);
                        }
                    } else if (s1.x(dialog6)) {
                        if (this.z2) {
                            if (!gd2.n0(M02)) {
                                this.Z3.add(dialog6);
                            }
                        }
                        if (this.y2 && gd2.n0(M02)) {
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
        ef7 messagesController = getMessagesController();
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
            SharedPreferences.Editor edit = ef7.s1(i).Y3.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            lq7.f(i).k(lq7.j5, new Object[0]);
        }
        ef7.s1(this.currentAccount).v4(0L, "BIRTHDAY_CONTACTS_TODAY");
        p5();
        w21 G = e31.b0(this).G(R.raw.gift, 4, xd6.M0(2131753315, null));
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
        vz9 vz9Var = this.a0;
        float measuredHeight = (vz9Var == null || vz9Var.getVisibility() == 8) ? 0.0f : this.a0.getMeasuredHeight();
        float M = this.L ? hl.M(81.0f) : 0.0f;
        boolean z = this.L;
        float f8 = this.O;
        float f9 = this.z1;
        if (z) {
            f = (measuredHeight * f9) + se4.A(1.0f, f9, M, f8);
            f2 = this.z3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.z3;
        }
        float f10 = f + f2 + this.U;
        sj3 sj3Var = this.Y;
        float M2 = hl.M(4.0f) * ((sj3Var == null || sj3Var.getVisibility() != 0) ? 0.0f : this.Y.getAlpha());
        tj3 tj3Var = this.A0;
        if (tj3Var != null) {
            tj3Var.setTranslationY(f10 - M2);
            f4 = this.A0.getAlpha();
            f5 = (this.A0.getUnreadOnlyBannerHeight() + hl.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        jk3 jk3Var = this.L1;
        if (jk3Var != null) {
            jk3Var.setTranslationY(hl.S1(f3 - M2, (-hl.M(3.0f)) - (this.b0 == null ? hl.M(44.0f) : 0), this.b.e));
            f6 = this.L1.getMetadata().c.a;
            f7 = this.L1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        ik3 ik3Var = this.M1;
        if (ik3Var != null) {
            ik3Var.setTranslationY(f10 - M2);
            float V1 = hl.V1(Math.min(f6, f4), hl.M(7.0f), hl.M(50.0f));
            ik3 ik3Var2 = this.M1;
            float min = Math.min(hl.M(40.0f), (f7 + f5) - V1);
            Matrix matrix = ik3Var2.b;
            if (ik3Var2.e != V1 || ik3Var2.f != min) {
                ik3Var2.e = V1;
                ik3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, V1);
                LinearGradient linearGradient = ik3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                ik3Var2.invalidate();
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
            w21 I = e31.b0(this).I(R.raw.gift, xd6.M0(2131746577, null), xd6.M0(2131746576, null));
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
            ls2.u(null, 2131743526, e31.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = xd6.M0(2131746573, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131746574, null);
            alertDialog$Builder.j(xd6.M0(2131747550, null), null);
            showDialog(idVar);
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
        tj3 tj3Var;
        eh4 e;
        tj3 tj3Var2;
        eh4 e2;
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
                if (!ig3.D(j2) || j2 == j || j2 == 489000 || ef7.K2(getMessagesController().X1(Long.valueOf(j2)))) {
                    i7++;
                } else if (uv6.w("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.U2++;
                }
                if (ig3.x(dialog)) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (getMessagesController().G2(dialog.id, true)) {
                        this.T2++;
                        int i8 = getMessagesController().t2;
                        int i9 = ef7.s5;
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
                        } else if (gd2.t0(M0)) {
                            this.T2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = ig3.y(dialog.id);
                    if (y) {
                        getMessagesController().M0(Long.valueOf(-dialog.id));
                    }
                    if (ig3.B(dialog.id)) {
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        X1 = (y || !ig3.D(dialog.id)) ? null : getMessagesController().X1(Long.valueOf(dialog.id));
                    }
                    if (X1 != null && X1.bot) {
                        int i10 = ef7.s5;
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
                    a8Var3.setText(xd6.M0(2131752045, null));
                } else {
                    a8Var3.setText(xd6.M0(2131752046, null));
                }
            } else {
                a8Var2.setVisibility(8);
            }
        }
        a8 a8Var4 = this.s1;
        if (a8Var4 != null && this.o1 != null) {
            if (this.V2 != 0 && i3 == 0 && this.a3 == 0) {
                String M02 = xd6.M0(2131743562, null);
                this.s1.j(M02, R.drawable.msg_unarchive, null);
                this.o1.setIcon(R.drawable.msg_unarchive);
                this.o1.setContentDescription(M02);
                tj3 tj3Var3 = this.A0;
                if (tj3Var3 == null || tj3Var3.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.a3 == 0) {
                String M03 = xd6.M0(2131754157, null);
                this.s1.j(M03, R.drawable.msg_archive, null);
                this.o1.setIcon(R.drawable.msg_archive);
                this.o1.setContentDescription(M03);
                tj3 tj3Var4 = this.A0;
                if (tj3Var4 == null || tj3Var4.getVisibility() != 0) {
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
                tj3 tj3Var5 = this.A0;
                if (tj3Var5 == null || tj3Var5.getVisibility() != 0) {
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
            tj3 tj3Var6 = this.A0;
            boolean z4 = tj3Var6 == null || tj3Var6.getVisibility() != 0 || ((e2 = (tj3Var2 = this.A0).e()) != null && e2.a == tj3Var2.M);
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
                        if (this.A0 != null && o3(z2) > 0.5f && (e = (tj3Var = this.A0).e()) != null && e.a == tj3Var.M) {
                            int i13 = ei4.w1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().G0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                ke7 ke7Var = (ke7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!ei4.E0(this, ke7Var, arrayList6, true, true).isEmpty() && !ke7Var.d()) {
                                    arrayList4.add(ke7Var);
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
                    this.n1.setContentDescription(xd6.M0(2131752122, null));
                } else {
                    r5 = 0;
                    r7Var.setIcon(R.drawable.msg_mute);
                    this.n1.setContentDescription(xd6.M0(2131752132, null));
                }
                a8Var = this.u1;
                if (a8Var != 0) {
                    if (this.P2 != 0) {
                        a8Var.j(xd6.M0(2131748427, r5), R.drawable.msg_markread, r5);
                        this.u1.setVisibility(0);
                    } else if (this.W2 == 0 && i3 == 0) {
                        a8Var.j(xd6.M0(2131748426, r5), R.drawable.msg_markunread, r5);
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
                    this.m1.setContentDescription(xd6.M0(2131746956, null));
                    this.p1.setText(xd6.M0(2131751410, null));
                    return;
                } else {
                    r7Var2.setIcon(R.drawable.msg_unpin);
                    this.m1.setContentDescription(xd6.M0(2131743492, null));
                    this.p1.setText(xd6.M0(2131751409, null));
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
            jw5 jw5Var = this.M0;
            if (jw5Var == null) {
                tj3 tj3Var = this.A0;
                if (tj3Var == null || !tj3Var.n) {
                    a aVar = this.actionBar;
                    if (aVar == null || !aVar.y()) {
                        if (!this.b.f) {
                            tj3 tj3Var2 = this.A0;
                            if (tj3Var2 != null && tj3Var2.getVisibility() == 0 && !this.j3) {
                                tj3 tj3Var3 = this.A0;
                                if (!tj3Var3.Q && !this.o3) {
                                    ArrayList arrayList = tj3Var3.h;
                                    if (!arrayList.isEmpty() && tj3Var3.M != ((eh4) arrayList.get(0)).a) {
                                        if (z) {
                                            tj3 tj3Var4 = this.A0;
                                            ArrayList arrayList2 = tj3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                tj3Var4.i((eh4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            ni3 ni3Var = this.D1;
                            if (ni3Var == null || !ni3Var.U0()) {
                                ui3 ui3Var = this.F0;
                                if (ui3Var.P != 0 || ui3Var.T.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                ui3Var.h.B0(0);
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
                        mj3 mj3Var = this.D0;
                        if (mj3Var != null && mj3Var.getVisibility() == 0) {
                            this.D0.S(false);
                        }
                        z3(true);
                        return false;
                    }
                } else if (z) {
                    tj3Var.setIsEditing(false);
                    c5(false);
                    return false;
                }
            } else if (z) {
                jw5Var.v();
                this.M0 = null;
                return false;
            }
        } else if (z) {
            this.H3.a();
            mj3 mj3Var2 = this.D0;
            if (mj3Var2 != null) {
                mj3Var2.T();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        tb tbVar;
        tj3 tj3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.o(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                mj3 mj3Var = this.D0;
                if (mj3Var != null) {
                    mj3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (tj3Var = this.A0) != null && tj3Var.getVisibility() == 0 && this.r.f) {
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
        W2();
        this.s0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        ni5 ni5Var;
        super.onBecomeFullyVisible();
        if (E3()) {
            SharedPreferences e1 = ef7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = n3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                ef7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                a5();
            }
        }
        if (this.s0 && !this.t0 && (ni5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            ni5Var.w();
        }
        hl.e3(new oh3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        jw5 jw5Var = this.M0;
        if (jw5Var != null) {
            jw5Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        id idVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (idVar = this.V1) != null && dialog == idVar && getParentActivity() != null) {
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
            this.W1 = ef7.f1().getBoolean("askAboutContacts", true);
            qia.t();
        }
        lq7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new nca(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.g(lq7.l4);
            if (!this.n2) {
                this.L3.g(lq7.L4);
                this.L3.g(lq7.D4);
                this.L3.b(lq7.Q2);
                this.L3.b(lq7.d2);
            }
            nca ncaVar = this.L3;
            ncaVar.b(lq7.r);
            ncaVar.b(lq7.N2);
            ncaVar.b(lq7.O2);
            ncaVar.b(lq7.P2);
            ncaVar.b(2);
            ncaVar.b(lq7.Y);
            ncaVar.b(lq7.N);
            ncaVar.b(lq7.H2);
            ncaVar.b(lq7.h0);
            ncaVar.b(lq7.f0);
            ncaVar.b(lq7.I);
            ncaVar.b(lq7.J);
            ncaVar.b(lq7.L);
            ncaVar.b(lq7.P0);
            ncaVar.b(lq7.s0);
            ncaVar.b(lq7.t5);
            ncaVar.b(lq7.S0);
            ncaVar.b(lq7.T1);
            ncaVar.b(lq7.e5);
            ncaVar.b(lq7.J2);
            ncaVar.b(lq7.d0);
            ncaVar.b(lq7.s1);
            ncaVar.b(lq7.b5);
            ncaVar.b(lq7.c5);
            ncaVar.b(lq7.M);
            ncaVar.b(lq7.p5);
            ncaVar.b(lq7.i5);
            this.L3.g(lq7.n0);
        }
        nca ncaVar2 = this.L3;
        ncaVar2.b(lq7.v);
        ncaVar2.b(lq7.V4);
        ncaVar2.b(lq7.d5);
        ncaVar2.b(lq7.T);
        ncaVar2.b(lq7.O4);
        ncaVar2.b(lq7.w5);
        ncaVar2.b(lq7.y5);
        ncaVar2.b(lq7.a3);
        ncaVar2.b(lq7.e3);
        ncaVar2.b(lq7.j5);
        ncaVar2.b(lq7.z3);
        ncaVar2.b(lq7.B3);
        ncaVar2.b(lq7.V5);
        ncaVar2.b(lq7.W5);
        ncaVar2.b(lq7.R3);
        ncaVar2.b(lq7.S3);
        if (this.T0 == 0) {
            this.L3.b(lq7.C5);
            this.L3.b(lq7.P1);
        }
        w4(getAccountInstance());
        z9b O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new d9b(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            p93 p93Var = this.X3;
            if (p93Var.getParent() != null) {
                ((ViewGroup) p93Var.getParent()).removeView(p93Var);
            }
            this.X3 = null;
        }
        if (E3()) {
            z9b O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().Q3) {
            ex9 F1 = getMessagesController().F1();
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new ye(a, (byte) 3));
            }
        }
        this.o4 = this.X ? hl.M(72.0f) : 0;
        this.p4 = this.X ? hl.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        hl.r(this.T3);
        hl.r(this.Q3);
        this.P3.A();
        super.onFragmentDestroy();
        nca ncaVar = this.L3;
        if (ncaVar != null) {
            ncaVar.a();
            this.L3 = null;
        }
        ni3 ni3Var = this.D1;
        if (ni3Var != null) {
            ni3Var.g1();
        }
        lia liaVar = this.I2;
        if (liaVar != null) {
            liaVar.j();
        }
        ie3 ie3Var = this.J2;
        if (ie3Var != null) {
            hl.r(ie3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = tz4.l1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            ni3 ni3Var = this.D1;
            int i = 0;
            if (ni3Var == null || !ni3Var.U0()) {
                while (true) {
                    fk3[] fk3VarArr = this.f0;
                    if (i >= fk3VarArr.length) {
                        break;
                    }
                    fk3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(f);
                    w21 w21Var = this.q3;
                    if (w21Var != null) {
                        w21Var.l();
                    }
                }
                mj3 mj3Var = this.D0;
                if (mj3Var != null) {
                    mj3Var.setTranslationY(this.K0 + this.J0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                fk3[] fk3VarArr2 = this.f0;
                if (i >= fk3VarArr2.length) {
                    break;
                }
                fk3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(0.0f);
                w21 w21Var2 = this.q3;
                if (w21Var2 != null) {
                    w21Var2.l();
                }
            }
            mj3 mj3Var2 = this.D0;
            if (mj3Var2 != null) {
                mj3Var2.setTranslationY(this.J0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hl.r(this.Q3);
        this.P3.A();
        w21 w21Var = this.T;
        if (w21Var != null) {
            w21Var.b();
            this.T = null;
        }
        xi3 xi3Var = this.H3;
        if (xi3Var != null) {
            xi3Var.r = true;
            ej3 ej3Var = xi3Var.a;
            if (ej3Var != null) {
                ej3Var.onPause();
            }
        }
        jw5 jw5Var = this.M0;
        if (jw5Var != null) {
            jw5Var.v();
        }
        ni3 ni3Var = this.D1;
        if (ni3Var != null) {
            ni3Var.i1();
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
            fk3[] fk3VarArr = this.f0;
            if (i >= fk3VarArr.length) {
                return;
            }
            fk3VarArr[i].d.getClass();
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
                            ls7.n(this.currentAccount).Y();
                            break;
                        } else {
                            ur7.E0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            lp5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            hl.d3(new oh3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = ef7.f1().edit();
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
        gk3 gk3Var;
        fk3 fk3Var;
        ki3 ki3Var;
        z0a z0aVar;
        tb tbVar;
        super.onResume();
        v4();
        ui3 ui3Var = this.F0;
        if (ui3Var != null) {
            ArrayList arrayList = ui3Var.y;
            z9b z9bVar = ui3Var.s;
            z9bVar.k(z9bVar.g);
            z9bVar.k(z9bVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = z9bVar.x(((yg3) arrayList.get(i)).c);
                if (x != null) {
                    z9bVar.Z(x);
                }
            }
        }
        xi3 xi3Var = this.H3;
        if (xi3Var != null) {
            xi3Var.r = false;
            ej3 ej3Var = xi3Var.a;
            if (ej3Var != null) {
                ej3Var.onResume();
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
                fk3[] fk3VarArr = this.f0;
                if (i2 >= fk3VarArr.length) {
                    break;
                }
                fk3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().h5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    fk3[] fk3VarArr2 = this.f0;
                    if (i3 >= fk3VarArr2.length) {
                        break;
                    }
                    fk3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        E5(-1, false);
        ni3 ni3Var = this.D1;
        if (ni3Var != null) {
            ni3Var.j1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        mj3 mj3Var = this.D0;
        if (mj3Var != null && (z0aVar = mj3Var.e0) != null) {
            z0aVar.f();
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
                gk3Var = this;
                gv2 gv2Var = new gv2(gk3Var, z4, z2, z3, parentActivity);
                if (gk3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                hl.e3(gv2Var, j);
            } else {
                gk3Var = this;
            }
        } else {
            gk3Var = this;
            if (!gk3Var.n2 && gk3Var.Y2 == 0 && gk3Var.a3 == 0 && x7f.b() && !x7f.a()) {
                if (gk3Var.getParentActivity() == null) {
                    return;
                }
                if (!ef7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gk3Var.getParentActivity());
                    int i5 = xrb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, gk3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, gk3Var.getResourceProvider());
                    String M0 = xd6.M0(2131747017, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.U = M0;
                    alertDialog$Builder.j(xd6.M0(2131747019, null), new jh3(gk3Var, b));
                    alertDialog$Builder.g(xd6.M0(2131751729, null), new pa3((byte) 17));
                    gk3Var.showDialog(idVar);
                }
            } else if (gk3Var.Y2 == 0 && gk3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (gk3Var.getParentActivity() == null) {
                    return;
                }
                if (!ef7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gk3Var.getParentActivity());
                    int i6 = xrb.L5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, gk3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, gk3Var.getResourceProvider());
                    String M02 = xd6.M0(2131747033, null);
                    id idVar2 = alertDialog$Builder2.a;
                    idVar2.U = M02;
                    alertDialog$Builder2.j(xd6.M0(2131747019, null), new jh3(gk3Var, b2));
                    alertDialog$Builder2.g(xd6.M0(2131751729, null), new pa3((byte) 18));
                    gk3Var.showDialog(idVar2);
                }
            }
        }
        gk3Var.d5();
        if (gk3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                fk3[] fk3VarArr3 = gk3Var.f0;
                if (i7 >= fk3VarArr3.length) {
                    break;
                }
                fk3 fk3Var2 = fk3VarArr3[i7];
                if (fk3Var2.s == 0 && fk3Var2.w == 2 && fk3Var2.c.K0() == 0 && gk3Var.x3()) {
                    gk3Var.f0[i7].c.g1(1, (int) gk3Var.O);
                }
                fk3[] fk3VarArr4 = gk3Var.f0;
                if (i7 == 0) {
                    fk3VarArr4[i7].d.getClass();
                } else {
                    fk3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        gk3Var.f5();
        gk3Var.setBulletinDelegate(new s10(gk3Var, b2));
        if (gk3Var.s3) {
            hl.W2(gk3Var.getParentActivity(), gk3Var.classGuid);
        }
        gk3Var.F5(0, false);
        gk3Var.v5(false, true);
        gk3Var.D5(false);
        gk3Var.M2();
        gk3Var.W2();
        if (gk3Var.A0 == null || (fk3Var = gk3Var.f0[0]) == null || (ki3Var = fk3Var.d) == null) {
            return;
        }
        int i8 = ki3Var.h;
        if (i8 == 7 || i8 == 8) {
            ke7 ke7Var = gk3Var.getMessagesController().N[i8 != 7 ? (char) 1 : (char) 0];
            if (ke7Var != null) {
                gk3Var.A0.k(ke7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (qia.o() <= 0) {
            boolean z2 = g11.a;
        } else if (this.f4 && this.g4 == null) {
            Y4(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(xrb.d6));
            G2();
            q5();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        tb tbVar;
        gk3 gk3Var;
        xi3 xi3Var = this.H3;
        if (xi3Var == null || !xi3Var.c()) {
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
        if (!z && (gk3Var = this.Z2) != null) {
            gk3Var.removeSelfFromStack();
        }
        W2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        xi3 xi3Var = this.H3;
        if (xi3Var == null || !xi3Var.c()) {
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
        W2();
    }

    public final int p3() {
        if (!this.L) {
            return hl.M(48.0f);
        }
        return hl.M(48.0f) + hl.M(81.0f);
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
        ef7.s1(this.currentAccount).v4(0L, "BIRTHDAY_SETUP");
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
        xi3 xi3Var;
        fm0 fm0Var;
        boolean z2;
        boolean z3;
        l9 l9Var;
        xi3 xi3Var2;
        cx4 cx4Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z4;
        vcc vccVar;
        boolean z5;
        xi3 xi3Var3;
        long j;
        nj0 b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.L1 == null || this.O1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        fl3 fl3Var = this.O1;
        final byte b2 = 0;
        String str = null;
        if (fl3Var != null) {
            try {
                ((p59) ((rb0) fl3Var.h.getImageReceiver().n0).K).M(null);
            } catch (Exception unused) {
            }
            fl3 fl3Var2 = this.O1;
            fl3Var2.setCompact(false);
            fl3Var2.a(wec.t0, null);
            de0 de0Var = fl3Var2.h;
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
                this.O1.setOnClickListener(new ih3(this, b6));
                this.O1.c(xd6.M0(2131754696, null), xd6.M0(2131754697, null), false, true);
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().v3.contains("SETUP_PASSKEY")) {
                this.O1.setOnClickListener(new ih3(this, b3));
                this.O1.b(bw3.p(xd6.M0(2131747349, null), this.O1.c, new oh3(this, b6)), xd6.M0(2131747350, null));
                this.O1.setOnCloseListener(new ih3(this, (byte) 25));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().v3.contains("PREMIUM_GRACE")) {
                this.O1.setOnClickListener(new ih3(this, (byte) 26));
                this.O1.b(bw3.p(xd6.M0(2131749288, null), this.O1.c, new oh3(this, b6)), xd6.M0(2131749292, null));
                this.O1.setOnCloseListener(new ih3(this, (byte) 27));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().x3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                a77.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable A5 = a77.A5(bw3.m(spannableStringBuilder, this.O1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.O1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                a77.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.O1.b(A5, a77.A5(bw3.m(spannableStringBuilder2, this.O1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.O1.d.getPaint().getFontMetricsInt(), false));
                this.O1.setOnClickListener(new View.OnClickListener(this) { // from class: ai3
                    public final /* synthetic */ gk3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        gk3 gk3Var = this.b;
                        switch (b7) {
                            case 0:
                                n01.u(gk3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                gk3Var.k4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
                this.O1.setOnCloseListener(new View.OnClickListener(this) { // from class: ai3
                    public final /* synthetic */ gk3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        gk3 gk3Var = this.b;
                        switch (b7) {
                            case 0:
                                n01.u(gk3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                gk3Var.k4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.Y2 == 0 && this.a3 == 0 && ef7.s1(this.currentAccount).v3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    e1b v = e1b.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = ig3.n(starsSubscription.peer);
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
                            e1b v2 = e1b.v(this.currentAccount, false);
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
                                    long n2 = ig3.n(starsSubscription2.peer);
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
                                            sb2.append(jfc.r(X1));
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
                            this.O1.setOnClickListener(new View.OnClickListener() { // from class: bi3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    gk3 gk3Var = gk3.this;
                                    new x2b(gk3Var.getParentActivity(), gk3Var.getResourceProvider(), j2, 2, sb3, new dh3(gk3Var, (byte) 21), j3).show();
                                }
                            });
                            fl3 fl3Var3 = this.O1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            fl3Var3.b(h3b.a1(false, xd6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), xd6.M0(2131744638, null));
                            this.O1.setOnCloseListener(new ih3(this, (byte) 13));
                        }
                        if (this.Y2 != 0 && this.a3 == j && !getMessagesController().N3() && (b = pj0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().w3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            nj0 b7 = pj0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b7.c;
                            this.O1.setOnClickListener(new ve3(this, b7, (byte) 6));
                            this.O1.a(this.currentAccount, arrayList3);
                            this.O1.b(bw3.p(hl.O2(arrayList3.size() == 1 ? xd6.a0(null, null, 2131753691, jfc.l((TLRPC.User) arrayList3.get(0))) : xd6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), xrb.I6, 2, null, null), this.O1.c, new oh3(this, b6)), xd6.a0(null, null, arrayList3.size() == 1 ? 2131753692 : 2131753695, new Object[0]));
                            this.O1.setOnCloseListener(new ih3(this, (byte) 14));
                            e1b.v(this.currentAccount, false).U();
                        } else if (this.Y2 != 0 && this.a3 == j && ef7.s1(this.currentAccount).v3.contains("BIRTHDAY_SETUP") && getMessagesController().Y1(getUserConfig().e()) != null && getMessagesController().Y1(getUserConfig().e()).birthday == null) {
                            wv2.r(this.currentAccount).D(false);
                            this.O1.setOnClickListener(new ih3(this, (byte) 15));
                            this.O1.b(bw3.p(xd6.M0(2131753697, null), this.O1.c, new oh3(this, b6)), xd6.a0(null, null, 2131753698, new Object[0]));
                            this.O1.setOnCloseListener(new ih3(this, (byte) 16));
                        } else if (!((ef7.s1(this.currentAccount).M3() && this.Y2 == 0 && this.a3 == j) ? ef7.s1(this.currentAccount).v3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.O1.setOnClickListener(new x00((byte) 3));
                            this.O1.b(bw3.m(hl.O2(xd6.M0(2131749454, null), xrb.I6, 2, null, null), null, false, null, 0), xd6.a0(null, null, 2131753316, new Object[0]));
                            this.O1.setOnCloseListener(new ih3(this, (byte) 17));
                        } else if (!ef7.s1(this.currentAccount).M3() && this.Y2 == 0 && this.a3 == j && ef7.s1(this.currentAccount).v3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && qu6.d0(this.currentAccount).i0(false) != null) {
                            this.O1.setOnClickListener(new ih3(this, (byte) 18));
                            this.O1.b(hl.O2(xd6.a0(null, null, 2131745783, qu6.d0(this.currentAccount).i0(false)), xrb.I6, 2, null, null), xd6.M0(2131745784, null));
                        } else if (ef7.s1(this.currentAccount).M3() || this.Y2 != 0 || this.a3 != j || ((!(ef7.s1(this.currentAccount).v3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!ef7.s1(this.currentAccount).v3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!wec.h(this.currentAccount).p() ? qu6.d0(this.currentAccount).i0(false) == null : g11.b() || qu6.d0(this.currentAccount).i0(true) == null))) {
                            if (this.Q1 != null && this.R1 != null) {
                                if (r0.longValue() / this.R1.longValue() < 0.3f) {
                                    ef7.e1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > ef7.e1().getLong("cache_hint_showafter", j)) {
                                    this.O1.setOnClickListener(new ih3(this, (byte) 22));
                                    this.O1.b(hl.O2(xd6.a0(null, null, 2131752005, hl.j0(this.Q1.longValue(), false, false)), xrb.I6, 2, null, null), xd6.M0(2131752006, null));
                                }
                            }
                            if (this.Y2 == 0 && this.a3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && ef7.s1(this.currentAccount).v3.contains("USERPIC_SETUP"))) {
                                this.O1.setOnClickListener(new ih3(this, (byte) 23));
                                this.O1.h.setVisibility(0);
                                rb0 rb0Var = new rb0((trb) null);
                                rb0Var.setBounds(0, 0, hl.M(36.0f), hl.M(36.0f));
                                long e = getUserConfig().e();
                                rb0Var.A = true;
                                rb0Var.b = true;
                                rb0Var.c = false;
                                int i5 = xrb.p8[rb0.d(e)];
                                trb trbVar = rb0Var.z;
                                rb0Var.d = xrb.v0(i5, trbVar);
                                rb0Var.e = xrb.v0(xrb.q8[rb0.d(e)], trbVar);
                                rb0Var.n = (byte) 0;
                                rb0Var.m = false;
                                rb0.a("", "", "", rb0Var.q);
                                rb0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.O1.h.setImageDrawable(rb0Var);
                                this.O1.b(bw3.p(xd6.M0(2131749047, null), this.O1.c, new oh3(this, b6)), xd6.M0(2131749046, null));
                                this.O1.setOnCloseListener(new ih3(this, (byte) 24));
                            } else if (this.Y2 == 0 && this.a3 == 0 && org.telegram.messenger.a.a != null) {
                                for (String str2 : ef7.s1(this.currentAccount).v3) {
                                    org.telegram.messenger.a.a.getClass();
                                }
                            }
                        } else {
                            this.C3 = ef7.s1(this.currentAccount).v3.contains("PREMIUM_UPGRADE");
                            this.O1.setOnClickListener(new ih3(this, (byte) 21));
                            this.O1.b(hl.O2(xd6.a0(null, null, this.C3 ? 2131745654 : 2131743453, qu6.d0(this.currentAccount).i0(false)), xrb.I6, 2, null, null), xd6.M0(this.C3 ? 2131743456 : 2131745655, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
                        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tL_getStarsSubscriptions.missing_balance = true;
                        tL_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tL_getStarsSubscriptions, new g0b(v, b4));
                    }
                }
                j = 0;
                if (this.Y2 != 0) {
                }
                if (this.Y2 != 0) {
                }
                if (!((ef7.s1(this.currentAccount).M3() && this.Y2 == 0 && this.a3 == j) ? ef7.s1(this.currentAccount).v3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            xi3Var = this.H3;
            fm0Var = this.b;
            if ((xi3Var != null && xi3Var.c()) || fm0Var.f) {
                z = false;
            }
            this.L1.j(this.O1, z, true);
            K2(true);
            if (this.fragmentView != null && this.L1 != null) {
                z4 = isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0 && !getMessagesController().R1().b.isEmpty() && ((xi3Var3 = this.H3) == null || !xi3Var3.c()) && !fm0Var.f;
                if (z4) {
                    if (this.P1 == null) {
                        vcc vccVar2 = new vcc(getParentActivity());
                        this.P1 = vccVar2;
                        this.L1.addView(vccVar2);
                    }
                    vcc vccVar3 = this.P1;
                    int i6 = this.currentAccount;
                    TextView textView = vccVar3.c;
                    TextView textView2 = vccVar3.b;
                    ArrayList arrayList4 = ef7.s1(i6).R1().b;
                    ucc uccVar = vccVar3.d;
                    uccVar.setText(xd6.M0(2131743557, null));
                    uccVar.a(false, false);
                    ucc uccVar2 = vccVar3.e;
                    uccVar2.setText(xd6.M0(2131743547, null));
                    uccVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            scc sccVar = (scc) arrayList4.get(0);
                            boolean z6 = sccVar.a;
                            String str3 = sccVar.f;
                            textView2.setText(xd6.M0(z6 ? 2131743537 : 2131743538, null));
                            String valueOf = String.valueOf(sccVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = b00.i(valueOf, str3);
                            if (sccVar.a) {
                                textView.setText(xd6.a0(null, null, 2131743539, "@" + ig3.s(sccVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(xd6.a0(null, null, 2131743540, i7));
                                z5 = false;
                            }
                            uccVar.setOnClickListener(new xl1(this, z5, i6, arrayList4));
                            uccVar2.setOnClickListener(new ae((Object) vccVar3, i6, (Object) arrayList4, (byte) 19));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(xd6.M0(2131743538, null));
                            String str4 = ((scc) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((scc) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(xd6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(xd6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    uccVar.setOnClickListener(new xl1(this, z5, i6, arrayList4));
                    uccVar2.setOnClickListener(new ae((Object) vccVar3, i6, (Object) arrayList4, (byte) 19));
                }
                vccVar = this.P1;
                if (vccVar != null) {
                    this.L1.j(vccVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.L1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0) {
                gx4 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().Y3;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        TL_payments.TL_getStarGiftActiveAuctions tL_getStarGiftActiveAuctions = new TL_payments.TL_getStarGiftActiveAuctions();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            dx4 dx4Var = (dx4) longSparseArray.valueAt(i9);
                            cx4 cx4Var2 = dx4Var.b;
                            if (cx4Var2 != null && !cx4Var2.f() && (tL_starGiftAuctionState = (cx4Var = dx4Var.b).f) != null && (i = cx4Var.e.bid_date) > 0) {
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
                            j9 = qu6.r(qu6.r(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        tL_getStarGiftActiveAuctions.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(tL_getStarGiftActiveAuctions, new ic(0 == true ? 1 : 0), new iv4((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((xi3Var2 = this.H3) == null || !xi3Var2.c()) && !fm0Var.f)) {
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
        xi3Var = this.H3;
        fm0Var = this.b;
        if (xi3Var != null) {
            z = false;
            this.L1.j(this.O1, z, true);
            K2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                vccVar = this.P1;
                if (vccVar != null) {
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
                fk3[] fk3VarArr = this.f0;
                if (i >= fk3VarArr.length) {
                    break;
                }
                fk3VarArr[i].d.getClass();
                i++;
            }
        }
        ni5 ni5Var = this.q0;
        if (ni5Var != null) {
            ni5Var.f(true);
        }
        ni5 ni5Var2 = this.r0;
        if (ni5Var2 != null) {
            ni5Var2.f(true);
        }
        w21.e();
        return presentFragment;
    }

    public final int q3() {
        if (this.L) {
            return hl.M(81.0f);
        }
        return 0;
    }

    public final void q4() {
        ef7.s1(this.currentAccount).v4(0L, "BIRTHDAY_SETUP");
        p5();
        w21 K = e31.b0(this).K(R.raw.chats_infotip, xd6.M0(2131753699, null), xd6.M0(2131745215, null), new dh3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void q5() {
        yz9 yz9Var;
        ck3 ck3Var;
        try {
            ni3 ni3Var = this.D1;
            if (ni3Var != null && ni3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(xrb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(xrb.y8));
            }
            tj3 tj3Var = this.A0;
            int i = 0;
            if (tj3Var != null && (tj3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                ((GradientDrawable) this.A0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.y() ? xrb.xi : xrb.K8));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.L(getThemedColor(xrb.Q8), false);
                    this.actionBar.L(getThemedColor(xrb.R8), true);
                }
                if (this.actionBar.y()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(xrb.d6));
                }
                w5();
            }
            if (this.f0 != null) {
                while (true) {
                    fk3[] fk3VarArr = this.f0;
                    if (i >= fk3VarArr.length) {
                        break;
                    }
                    fk3 fk3Var = fk3VarArr[i];
                    if (fk3Var != null && (ck3Var = fk3Var.a) != null) {
                        ck3Var.setGlowColor(getThemedColor(xrb.d6));
                    }
                    i++;
                }
            }
            mj3 mj3Var = this.D0;
            if (mj3Var != null && (yz9Var = mj3Var.b0) != null) {
                yz9Var.setGlowColor(getThemedColor(xrb.d6));
            }
            pi3 pi3Var = this.E1;
            if (pi3Var != null) {
                pi3Var.setScrimViewBackgroundColor(getThemedColor(xrb.d6));
            }
            ni5 ni5Var = this.q0;
            if (ni5Var != null) {
                ni5Var.i(getThemedColor(xrb.wj));
            }
            ni5 ni5Var2 = this.r0;
            if (ni5Var2 != null) {
                ni5Var2.i(getThemedColor(xrb.wj));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final ke7 r3(fk3 fk3Var) {
        if (fk3Var == null) {
            return null;
        }
        int i = fk3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().N[fk3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void r4() {
        ef7.s1(this.currentAccount).v4(0L, "PREMIUM_CHRISTMAS");
        p5();
        w21 G = e31.b0(this).G(R.raw.gift, 4, xd6.M0(2131753315, null));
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
        ke7 ke7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.A0 == null || this.inPreviewMode || this.s3) {
            return;
        }
        xi3 xi3Var = this.H3;
        if (xi3Var == null || !xi3Var.c()) {
            jw5 jw5Var = this.M0;
            String str = null;
            if (jw5Var != null) {
                jw5Var.v();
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
                        ki3 ki3Var = this.f0[0].d;
                        ki3Var.h = 0;
                        ki3Var.f();
                        fk3 fk3Var = this.f0[0];
                        fk3Var.s = this.T0;
                        fk3Var.d.f();
                    }
                    this.f0[1].setVisibility(8);
                    fk3 fk3Var2 = this.f0[1];
                    fk3Var2.h = 0;
                    ki3 ki3Var2 = fk3Var2.d;
                    ki3Var2.h = 0;
                    ki3Var2.f();
                    fk3 fk3Var3 = this.f0[1];
                    fk3Var3.s = this.T0;
                    fk3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.X3 != null) ? false : z2;
                        if (!this.s3) {
                            fm0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        fk3[] fk3VarArr = this.f0;
                        if (i >= fk3VarArr.length) {
                            break;
                        }
                        fk3 fk3Var4 = fk3VarArr[i];
                        if (fk3Var4.s == 0 && fk3Var4.w == 2 && x3() && ((K0 = this.f0[i].c.K0()) == 0 || K0 == 1)) {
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
                tj3 tj3Var = this.A0;
                tj3Var.h.clear();
                tj3Var.l0.clear();
                tj3Var.n0.clear();
                tj3Var.o0.clear();
                tj3Var.p0.clear();
                tj3Var.q0.clear();
                tj3Var.N = 0;
                int size2 = T0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((ke7) T0.get(i2)).d()) {
                        this.A0.b(i2, 0, xd6.M0(2131750764, str), null, false, true, ((ke7) T0.get(i2)).p);
                        z5 = z6;
                    } else {
                        ke7 ke7Var2 = (ke7) T0.get(i2);
                        z5 = z6;
                        this.A0.b(i2, ke7Var2.o, ke7Var2.b, ke7Var2.c, ke7Var2.n, false, ((ke7) T0.get(i2)).p);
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
                            tj3 tj3Var2 = this.A0;
                            if (tj3Var2.k(tj3Var2.m0.get(currentTabId, -1))) {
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
                    fk3[] fk3VarArr2 = this.f0;
                    if (i3 >= fk3VarArr2.length) {
                        break;
                    }
                    if (fk3VarArr2[i3].h >= T0.size()) {
                        this.f0[i3].h = T0.size() - 1;
                    }
                    this.f0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                tj3 tj3Var3 = this.A0;
                tj3Var3.G.setItemAnimator(z8 ? tj3Var3.u0 : null);
                tj3Var3.J.f();
                if (isEmpty) {
                    m5(z10);
                }
                tj3 tj3Var4 = this.A0;
                int currentTabId2 = tj3Var4.getCurrentTabId();
                ArrayList arrayList = tj3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((eh4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((eh4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    tj3 tj3Var5 = this.A0;
                    ArrayList arrayList2 = tj3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        tj3Var5.i((eh4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            o5(r5);
            int i5 = this.f0[r5].s;
            if ((i5 == 7 || i5 == 8) && (ke7Var = getMessagesController().N[i5 - 7]) != null) {
                for (int i6 = 0; i6 < T0.size(); i6++) {
                    ke7 ke7Var3 = (ke7) T0.get(i6);
                    if (ke7Var3 == null || ke7Var3.a != ke7Var.a) {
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
        xi3 xi3Var = this.H3;
        if (xi3Var == null || !xi3Var.c()) {
            return 0.0f;
        }
        return this.H3.e;
    }

    public final /* synthetic */ void s4() {
        ef7.s1(this.currentAccount).v4(0L, "PREMIUM_RESTORE");
        p5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        mj3 mj3Var;
        boolean z4;
        tmc tmcVar;
        if (!this.s3 || this.n2 || (mj3Var = this.D0) == null) {
            return;
        }
        ArrayList<ti4> currentSearchFilters = mj3Var.getCurrentSearchFilters();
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
                tmcVar = this.b0;
                if (tmcVar != null) {
                    tmcVar.b(z4, true);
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
        tmcVar = this.b0;
        if (tmcVar != null) {
        }
        this.c0.setEnabled(z4);
        this.s.a(z4, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        ui3 ui3Var = this.F0;
        if (ui3Var != null) {
            if (!this.H0 || z) {
                ui3Var.setVisibility(8);
            } else {
                ui3Var.setVisibility(0);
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
        zi3 zi3Var;
        ul ulVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (zi3Var = this.N0) != null && (zi3Var.getContentView() instanceof f5a)) {
            xpa titleTextView = this.actionBar.getTitleTextView();
            f5a f5aVar = (f5a) this.N0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                ulVar = this.F3;
            }
            ulVar = null;
            f5aVar.y(ulVar, titleTextView);
        }
        ui3 ui3Var = this.F0;
        if (ui3Var != null) {
            in inVar = ui3Var.U;
            ui3Var.V.a(i == 2131751762 ? hl.F2(xd6.M0(2131743758, null), true, hl.M(2.6666667f), hl.M(2.0f)) : null, true);
            if (str != null) {
                ui3Var.h0 = true;
                if (ui3Var.i0 != i) {
                    ui3Var.i0 = i;
                    inVar.c(xd6.M0(i, str), !xd6.a0, true);
                }
            } else {
                ui3Var.h0 = false;
                ui3Var.i0 = 0;
                inVar.c(ui3Var.g0, !xd6.a0, true);
            }
            ui3Var.a.a(ui3Var.h0, true);
            ui3Var.M0.F(inVar);
        }
    }

    public final float t3() {
        return -hl.V1(this.b.e, hl.M(4.0f), hl.M(48.0f));
    }

    public final /* synthetic */ void t4() {
        ef7.s1(this.currentAccount).v4(0L, this.C3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        p5();
    }

    public final void t5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        br4 br4Var = this.u0;
        if (br4Var != null) {
            br4Var.setTranslationY(f);
        }
        br4 br4Var2 = this.v0;
        if (br4Var2 != null) {
            br4Var2.setTranslationY(f - hl.M(52.0f));
            ni5 ni5Var = this.q0;
            if (ni5Var != null) {
                ni5Var.setTranslationY(f - hl.M(52.0f));
            }
        }
    }

    @Override // nl6
    public final void u() {
        Q4(true, true);
    }

    public final z9b u3() {
        return getMessagesController().O1();
    }

    public final /* synthetic */ void u4() {
        ef7.s1(this.currentAccount).v4(0L, "USERPIC_SETUP");
        p5();
    }

    public final void u5(boolean z) {
        boolean z2 = this.n2;
        boolean z3 = (!z2 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && (!this.l2 || z2) && !this.a4;
        br4 br4Var = this.u0;
        if (br4Var != null) {
            br4Var.e(z3, z);
        }
        br4 br4Var2 = this.v0;
        if (br4Var2 != null) {
            br4Var2.e(z3, z);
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
            zj3 zj3Var = (zj3) this.fragmentView;
            zj3Var.removeView(undoViewArr[0]);
            zj3Var.addView(undoViewArr[0]);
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
        fk3 fk3Var;
        if (this.T0 != 0) {
            return;
        }
        oh3 oh3Var = this.Q3;
        hl.r(oh3Var);
        hl.e3(oh3Var, 500L);
        fk3[] fk3VarArr = this.f0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        ck3 ck3Var = (fk3VarArr == null || (fk3Var = fk3VarArr[0]) == null) ? null : fk3Var.a;
        if (hl.P1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).r0;
        }
        nca ncaVar = this.P3;
        if (ck3Var != null && !this.s3 && ck3Var.getScrollState() == 0) {
            o15 o15Var = gb4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof ol6) && ((ol6) eVar).b0() == this) {
                        e = gb4.e(eVar) && !gb4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = ck3Var.getPaddingTop() + this.O;
                            float height = ck3Var.getHeight() - ck3Var.getPaddingBottom();
                            i = 0;
                            while (i < ck3Var.getChildCount()) {
                                View childAt = ck3Var.getChildAt(i);
                                if ((childAt instanceof ag3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((ag3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (gd2.V(getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().S.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    a77 a77Var = (a77) obj;
                                                    if (a77Var.e1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, a77Var.e1());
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
                            Object obj2 = ncaVar.a;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) ncaVar.d).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    ncaVar.n(jArr3, uptimeMillis);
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
                            ncaVar.A();
                            ncaVar.d = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = gb4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = ck3Var.getPaddingTop() + this.O;
                float height2 = ck3Var.getHeight() - ck3Var.getPaddingBottom();
                i = 0;
                while (i < ck3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = ncaVar.a;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                ncaVar.A();
                ncaVar.d = linkedHashMap2;
                return;
            }
        }
        ncaVar.A();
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
                        if (getFileLoader().T(((a77) getDownloadController().H.get(i)).S0())) {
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
                this.p0.setSubtext(xd6.M0(z4 ? z5 ? 2131748354 : 2131748353 : 2131748352, null));
                this.o0.b(z4, z5, z);
            }
        }
    }

    public final ke7 w3() {
        fk3[] fk3VarArr = this.f0;
        if (fk3VarArr != null && fk3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (ke7) T0.get(i);
            }
        }
        return null;
    }

    public final void w5() {
        if (!this.u3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.Y2 == 0 && this.a3 == 0) ? xrb.v8 : xrb.O8);
        a aVar = this.actionBar;
        int i = xrb.y8;
        aVar.H(fn2.f(this.z1, themedColor, getThemedColor(i)), false);
        this.actionBar.H(fn2.f(this.z1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.G(fn2.f(this.z1, getThemedColor((this.Y2 == 0 && this.a3 == 0) ? xrb.t8 : xrb.N8), getThemedColor(xrb.z8)), false);
    }

    public final boolean x3() {
        if (this.n2 || this.T0 != 0 || this.a3 != 0 || this.Y2 != 0) {
            return false;
        }
        ef7 messagesController = getMessagesController();
        messagesController.getClass();
        return qia.m1 && messagesController.R.f(2305843009213693953L) != null;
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
        if ((!this.actionBar.y() || this.actionBar.z(null)) && G4(this.f0[0], dialog)) {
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
            ef7 messagesController = getMessagesController();
            uh7 messagesStorage = messagesController.getMessagesStorage();
            hc7 hc7Var = new hc7(messagesController, j2);
            gp3 gp3Var = messagesStorage.a;
            ef2 ef2Var = new ef2((Object) messagesStorage, j2, (Object) hc7Var, (byte) 5);
            j2 = j2;
            gp3Var.c(ef2Var);
        }
        getMessagesController().w3(j2, 0L);
        ef7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void x5() {
        lia liaVar;
        ni3 ni3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (ni3Var == null) {
            if (this.T0 == 10) {
                A3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        y5();
        if (arrayList.isEmpty()) {
            String M0 = xd6.M0((this.T0 == 3 && this.h2 == null) ? 2131750527 : 2131745389, null);
            boolean z = this.W3;
            boolean isEmpty = arrayList.isEmpty();
            a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.N(M0, true, 350L, v43.h);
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
                if (!this.c4 && (liaVar = this.I2) != null) {
                    this.c4 = true;
                    String M02 = xd6.M0(2131745149, null);
                    liaVar.j();
                    liaVar.G = M02;
                    ((xpa) liaVar.a[0].f).l(M02, false);
                    q0a q0aVar = new q0a(liaVar, (byte) 21);
                    liaVar.H = q0aVar;
                    hl.e3(q0aVar, 1000L);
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
                    M1 = ig3.j(getMessagesController().P2(longValue));
                }
                j += M1;
            }
            this.E1.i(i, j, true);
            this.D1.K2();
            boolean z2 = this.W3;
            boolean isEmpty2 = arrayList.isEmpty();
            a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(xd6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.N(xd6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, v43.h);
            }
        }
        this.W3 = arrayList.isEmpty();
    }

    public final boolean y3() {
        ArrayList arrayList = this.F2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (gd2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = gd2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.H.bot_participant) == null || !bool2.booleanValue() || getMessagesController().z2(chat, user) || gd2.b(chat)))) {
                Boolean bool3 = this.H.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.H.forum;
                if ((bool4 == null || bool4.booleanValue() == gd2.c0(chat)) && ((this.H.user_admin_rights == null || getMessagesController().C3(chat, getUserConfig().f(), this.H.user_admin_rights)) && (this.H.bot_admin_rights == null || getMessagesController().C3(chat, user, this.H.bot_admin_rights) || gd2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void y5() {
        lia liaVar = this.I2;
        if (liaVar != null) {
            int i = this.currentAccount;
            liaVar.h(i);
            liaVar.d = wec.h(k5.a(i).a).e();
            ArrayList arrayList = liaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            kw3 kw3Var = liaVar.a[0];
            if (liaVar.b == 1) {
                ((xpa) kw3Var.e).l(liaVar.c(kw3Var), false);
            }
        }
    }

    @Override // nl6
    public final j15 z() {
        return this.s4;
    }

    public final boolean z2(long j, View view) {
        if (this.n2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof ag3) {
                ((ag3) view).e0(false, true);
            } else if (view instanceof qy8) {
                ((qy8) view).y(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof ag3) {
            ((ag3) view).e0(true, true);
        } else if (view instanceof qy8) {
            ((qy8) view).y(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z3(boolean z) {
        boolean z2;
        this.actionBar.x();
        this.K2.clear();
        gd0 gd0Var = this.g1;
        if (gd0Var != null) {
            gd0Var.c(true, 0.0f);
        }
        tj3 tj3Var = this.A0;
        if (tj3Var != null) {
            tj3Var.c(xrb.K8, xrb.I8, xrb.J8, xrb.L8, xrb.d6);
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
            fk3[] fk3VarArr = this.f0;
            if (i >= fk3VarArr.length) {
                break;
            }
            fk3 fk3Var = fk3VarArr[i];
            if (fk3Var != null) {
                fk3Var.a.L0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, hl.M((this.L ? 81 : 0) + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new sh3(this, max, (byte) 1));
        this.x3.addListener(new gj3(this, max, b));
        this.x3.setInterpolator(v43.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                ke7 ke7Var = (ke7) arrayList.get(i2);
                qg4.y0(ke7Var, ke7Var.g, ke7Var.b, ke7Var.c, ke7Var.n, ke7Var.m, ke7Var.h, ke7Var.i, ke7Var.j, false, false, true, true, false, this, null);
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
                fk3[] fk3VarArr2 = this.f0;
                if (i3 >= fk3VarArr2.length) {
                    break;
                }
                fk3VarArr2[i3].d.I = z2;
                i3++;
            }
        }
        int i4 = ef7.s5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        F5(196608 | i5, true);
    }

    public final boolean z4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user == null || jfc.B(user) || jfc.z(user)) {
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
            a77 a77Var = (a77) obj;
            if (a77Var.F0() != null && a77Var.F0().size >= 157286400) {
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
            a77 a77Var2 = (a77) obj2;
            if (a77Var2.F0() != null && a77Var2.F0().size >= 157286400) {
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
