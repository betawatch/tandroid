// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Pair;
import android.util.Property;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class t0b extends FrameLayout implements ypd, m28, ql3, jn9 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final em3 j2 = new em3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = an.M(7.0f);
    public static final int m2 = an.M(7.0f) + an.M(14.0f);
    public final oya A0;
    public final r3b A1;
    public final yn1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final ywa D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final bq3 G0;
    public long G1;
    public final kza H;
    public final FrameLayout H0;
    public boolean H1;
    public final iza I;
    public final nya I0;
    public int I1;
    public final gza J;
    public final int J0;
    public final yya J1;
    public final e0b K;
    public final Paint K0;
    public gob K1;
    public final f0b L;
    public boolean L0;
    public float L1;
    public final bza M;
    public boolean M0;
    public boolean M1;
    public final uxa N;
    public kl9 N0;
    public SpannableStringBuilder N1;
    public final vxa O;
    public final int[] O0;
    public int O1;
    public final yxa P;
    public int P0;
    public go0 P1;
    public final hza Q;
    public int Q0;
    public jo0 Q1;
    public final c76 R;
    public boolean R0;
    public boolean R1;
    public final dza S;
    public final SparseArray[] S0;
    public int S1;
    public final fza T;
    public int T0;
    public int T1;
    public final qza U;
    public boolean U0;
    public int U1;
    public final qza V;
    public long V0;
    public int V1;
    public final qza W;
    public TLRPC.ChatFull W0;
    public da5 W1;
    public TLRPC.UserFull X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final nza a0;
    public boolean a1;
    public int a2;
    public final ht4 b;
    public final pza[] b0;
    public boolean b1;
    public final HashMap b2;
    public final boolean c;
    public final t7 c0;
    public final long c1;
    public final HashMap c2;
    public final long d;
    public final t7 d0;
    public boolean d1;
    public int d2;
    public final a e;
    public final t7 e0;
    public boolean e1;
    public int e2;
    public final o3b f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final fya g1;
    public int g2;
    public final v3b h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final i0b[] i1;
    public final ti9 j0;
    public final l0b j1;
    public final t7 k0;
    public final e k1;
    public final t7 l0;
    public int l1;
    public final t7 m0;
    public boolean m1;
    public final n0b n;
    public final t7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final h0b r;
    public final NumberTextView r0;
    public boolean r1;
    public final g0b s;
    public final LinearLayout s0;
    public final jza s1;
    public final ImageView t0;
    public ls5 t1;
    public final yf0 u0;
    public final bqd u1;
    public final ArrayList v0;
    public final ab5 v1;
    public final g0b w;
    public final ArrayList w0;
    public final e4f w1;
    public final g0b x;
    public final ArrayList x0;
    public boolean x1;
    public final c0b y;
    public final ArrayList y0;
    public ArrayList y1;
    public final qya z0;
    public q79 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0863  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0aa9  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0ab2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0b9a A[EDGE_INSN: B:189:0x0b9a->B:190:0x0b9a BREAK  A[LOOP:3: B:159:0x08b9->B:185:0x0ab2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0b9e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0c09  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0c2c  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0dbe  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0dae  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02ef A[EDGE_INSN: B:49:0x02ef->B:50:0x02ef BREAK  A[LOOP:0: B:31:0x0296->B:44:0x02ec], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03f5 A[LOOP:2: B:79:0x03f3->B:80:0x03f5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0417  */
    /* JADX WARN: Type inference failed for: r14v16, types: [int] */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v54 */
    /* JADX WARN: Type inference failed for: r14v55 */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, android.view.ViewGroup, java.lang.Object, m28, t0b] */
    /* JADX WARN: Type inference failed for: r1v1, types: [t0b] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewGroup, t0b] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, android.view.ViewGroup, bq3, jo] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.view.View, nda, oya] */
    /* JADX WARN: Type inference failed for: r4v23, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r55v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v37, types: [wm9] */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [go0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t0b(Context context, long j, l0b l0bVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i3, int i4, e eVar, jza jzaVar, int i5, bqd bqdVar, go0 go0Var) {
        super(context);
        int[] iArr;
        w5c w5cVar;
        int i6;
        i0b[] i0bVarArr;
        int i7;
        oya oyaVar;
        int i8;
        e0b e0bVar;
        float f;
        float f2;
        v3b v3bVar;
        t7 t7Var;
        boolean o0;
        o3b o3bVar;
        boolean z;
        ?? r8;
        int i9;
        int i10;
        ?? r14;
        pza[] pzaVarArr;
        yxa yxaVar;
        ?? r142;
        ?? r1;
        yxa yxaVar2;
        boolean z2;
        int i11;
        int i12;
        pza pzaVar;
        aya ayaVar;
        t7 a;
        int i13;
        char c;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        TL_bots.BotInfo botInfo;
        ?? r12 = this;
        Context context2 = context;
        long j3 = j;
        TLRPC.ChatFull chatFull2 = chatFull;
        bqd bqdVar2 = bqdVar;
        r12.b0 = new pza[2];
        r12.v0 = new ArrayList(10);
        r12.w0 = new ArrayList(10);
        r12.x0 = new ArrayList(10);
        r12.y0 = new ArrayList(10);
        r12.D0 = new ywa(r12, (byte) 15);
        r12.E0 = new ArrayList();
        r12.K0 = new Paint();
        r12.Q0 = -1;
        r12.S0 = new SparseArray[]{new SparseArray(), new SparseArray()};
        r12.d1 = false;
        r12.e1 = false;
        r12.f1 = new int[]{3, 3};
        r12.g1 = new fya(r12);
        r12.h1 = -5.0f;
        r12.i1 = new i0b[9];
        r12.F1 = new SparseArray();
        r12.I1 = -1;
        r12.J1 = new yya(r12);
        r12.L1 = 0.0f;
        r12.V1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        r12.Y1 = new RectF();
        r12.a2 = -1;
        r12.b2 = new HashMap();
        r12.c2 = new HashMap();
        r12.f2 = true;
        ab5 ab5Var = new ab5();
        r12.v1 = ab5Var;
        ab5Var.a(r12.d0(fqd.X5));
        go0 go0Var2 = go0Var == null ? new go0(ab5Var, ab5Var, ab5Var) : go0Var;
        r12.c = i5;
        r12.u1 = bqdVar2;
        ht4 ht4Var = new ht4(context2, bqdVar2);
        r12.b = ht4Var;
        ht4Var.setIsSingleCell(true);
        TLRPC.User b2 = eVar.getMessagesController().b2(Long.valueOf(j3));
        r12.j1 = l0bVar;
        r12.s1 = jzaVar;
        int[] iArr2 = l0bVar.c;
        long j4 = l0bVar.s;
        r12.d = j4;
        int[] iArr3 = {iArr2[0], iArr2[1], iArr2[2], iArr2[3], iArr2[4], iArr2[5], j4 == 0 ? i : 0, iArr2[7], iArr2[8]};
        r12.O0 = iArr3;
        if (userFull != null) {
            w5cVar = userFull.main_tab;
        } else {
            if (chatFull2 == null) {
                iArr = iArr3;
                w5cVar = null;
                go0 go0Var3 = go0Var2;
                if (i3 != 14 || i3 == 10 || i3 == 11 || i3 == 6) {
                    r12.P0 = i3;
                } else if (b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit) {
                    r12.P0 = 13;
                } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                    r12.P0 = 8;
                } else if (w5cVar == w5c.h && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || r12.y0()))) {
                    r12.P0 = 8;
                } else if (w5cVar != w5c.c || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
                    if (w5cVar == w5c.a) {
                        int i19 = iArr[1];
                        i13 = -1;
                        if (i19 == -1 || i19 > 0) {
                            r12.P0 = 1;
                        }
                    } else {
                        i13 = -1;
                    }
                    if (w5cVar == w5c.b && ((i18 = iArr[5]) == i13 || i18 > 0)) {
                        r12.P0 = 5;
                    } else if (w5cVar == w5c.d && ((i17 = iArr[3]) == i13 || i17 > 0)) {
                        r12.P0 = 3;
                    } else if (w5cVar == w5c.f && ((i16 = iArr[4]) == i13 || i16 > 0)) {
                        r12.P0 = 4;
                    } else if (w5cVar == w5c.n && ((i15 = iArr[2]) == i13 || i15 > 0)) {
                        r12.P0 = 2;
                    } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || r12.y0())) {
                        r12.P0 = r12.getInitialTab();
                    } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                        int i20 = -1;
                        if (i3 == -1 || j4 != 0) {
                            int i21 = 0;
                            while (true) {
                                int[] iArr4 = r12.O0;
                                if (i21 >= iArr4.length) {
                                    break;
                                }
                                int i22 = iArr4[i21];
                                if (i22 == i20 || i22 > 0) {
                                    break;
                                }
                                i21++;
                                i20 = -1;
                            }
                            r12.P0 = i21;
                        } else {
                            r12.P0 = i3;
                        }
                    } else {
                        if (xg2.V(eVar.getMessagesController().O0(Long.valueOf(-j3)))) {
                            int[] iArr5 = r12.O0;
                            if (iArr5[0] != 0) {
                                i14 = 0;
                            } else if (r12.j1.f) {
                                i14 = 12;
                            } else {
                                c = 1;
                                if (iArr5[1] != 0) {
                                    i14 = 1;
                                    r12.P0 = i14;
                                    int[] iArr6 = l0bVar.a;
                                    r12.Q0 = (iArr6[0] >= 0 || iArr6[c] < 0) ? r12.P0 : -1;
                                }
                            }
                            c = 1;
                            r12.P0 = i14;
                            int[] iArr62 = l0bVar.a;
                            r12.Q0 = (iArr62[0] >= 0 || iArr62[c] < 0) ? r12.P0 : -1;
                        } else {
                            c = 1;
                        }
                        i14 = 14;
                        r12.P0 = i14;
                        int[] iArr622 = l0bVar.a;
                        r12.Q0 = (iArr622[0] >= 0 || iArr622[c] < 0) ? r12.P0 : -1;
                    }
                } else {
                    r12.P0 = 14;
                }
                r12.Z0(i3);
                r12.W0 = chatFull2;
                r12.X0 = userFull;
                if (chatFull2 != null) {
                    r12.V0 = -chatFull2.migrated_from_chat_id;
                }
                r12.c1 = j3;
                i6 = 0;
                while (true) {
                    i0bVarArr = r12.i1;
                    if (i6 < i0bVarArr.length) {
                        break;
                    }
                    i0bVarArr[i6] = new i0b();
                    r12.i1[i6].j[0] = cm3.B(r12.c1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
                    r12.i1[i6].j[1] = Integer.MAX_VALUE;
                    r12.L(i6);
                    if (r12.V0 != 0 && r12.W0 != null && r12.i1[i6].b[1].size() == 0) {
                        i0b i0bVar = r12.i1[i6];
                        i0bVar.j[1] = r12.W0.migrated_from_max_id;
                        i0bVar.i[1] = false;
                    }
                    i6++;
                }
                r12.k1 = eVar;
                r12.e = eVar.getActionBar();
                r12.f = eVar.getSimpleActionBar();
                int[] iArr7 = r12.f1;
                int f1 = r12.f1() > 0 ? pwa.p1 : r12.f1();
                iArr7[0] = f1 > 6 ? Math.max(1, f1) : f1 == 7 ? 6 : 9;
                int[] iArr8 = r12.f1;
                int f12 = r12.f1() > 0 ? pwa.q1 : r12.f1();
                iArr8[1] = f12 > 6 ? Math.max(1, f12) : f12 == 7 ? 6 : 9;
                q28 notificationCenter = eVar.getNotificationCenter();
                notificationCenter.getClass();
                e4f e4fVar = new e4f(notificationCenter, (m28) r12);
                e4fVar.b(q28.X);
                e4fVar.b(q28.v);
                e4fVar.b(1);
                e4fVar.b(q28.J);
                e4fVar.b(q28.h2);
                e4fVar.b(q28.i2);
                e4fVar.b(q28.j2);
                e4fVar.b(q28.G5);
                e4fVar.b(q28.E5);
                e4fVar.b(q28.l3);
                e4fVar.b(q28.m3);
                e4fVar.b(q28.r);
                e4fVar.b(q28.M3);
                e4fVar.b(q28.d4);
                e4fVar.b(q28.h1);
                r12.w1 = e4fVar;
                for (i7 = 0; i7 < 10; i7++) {
                    if (i3 == 4) {
                        pya pyaVar = new pya(r12, context2, bqdVar2);
                        pyaVar.a0.b();
                        r12.x0.add(pyaVar);
                    }
                }
                r12.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
                r12.M0 = false;
                r12.N0 = null;
                oyaVar = r12.A0;
                if (oyaVar != null) {
                    oyaVar.g(false);
                }
                r12.L0 = false;
                Drawable drawable = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
                r12.p0 = drawable;
                hrd.x(r12, drawable, fqd.V6, bqdVar2, PorterDuff.Mode.MULTIPLY);
                qya qyaVar = r12.z0;
                int currentTabId = qyaVar == null ? qyaVar.getCurrentTabId() : i3;
                r12.z0 = H(context);
                for (i8 = 1; i8 >= 0; i8--) {
                    r12.S0[i8].clear();
                }
                r12.T0 = 0;
                r12.E0.clear();
                e0bVar = r12.K;
                if (e0bVar != null) {
                    e0bVar.x.clear();
                }
                if (r12 instanceof rq5) {
                    o3b o3bVar2 = r12.f;
                    if (o3bVar2 != null) {
                        u3b E = o3bVar2.E();
                        a = E.a(0, R.drawable.outline_header_search);
                        if (!r12.n0() && !r12.w0()) {
                            v3b a2 = E.a(0, R.drawable.ic_ab_other);
                            r12.h = a2;
                            a2.setContentDescription(oo6.L0(2131754834));
                            a2.Y(false, false);
                        }
                        f = 10.0f;
                    } else {
                        s6 y = r12.e.y();
                        y.addOnLayoutChangeListener(new xya(r12));
                        f = 10.0f;
                        if (r12.c1 == r12.k1.getUserConfig().e() && (r12.k1 instanceof jz6) && r12.q()) {
                            r12.d0 = y.a(11, R.drawable.outline_header_search);
                        }
                        a = y.a(0, 0);
                    }
                    t7 K = a.M().K(new aza(r12));
                    r12.e0 = K;
                    oya oyaVar2 = r12.A0;
                    K.setSearchFieldHint(oo6.L0((oyaVar2 != null && oyaVar2.a() && r12.getSelectedTab() == 11) ? 2131745430 : 2131745398));
                    K.setContentDescription(oo6.M0(2131745398, "Search"));
                    if (r12.f != null) {
                        ((v3b) K).Y(false, false);
                    } else {
                        K.setTranslationY(an.M(f));
                        r12.setSearchItemVisibility(r12.y0() ? 8 : 4);
                    }
                } else {
                    f = 10.0f;
                }
                ImageView imageView = new ImageView(context2);
                r12.i0 = imageView;
                imageView.setContentDescription(oo6.M0(2131754834, "AccDescrMoreOptions"));
                imageView.setTranslationY(an.M(f));
                imageView.setVisibility(4);
                if (r12.f == null || r12.n0() || r12.w0()) {
                    f2 = 2.0f;
                } else {
                    f2 = 2.0f;
                    r12.e.addView(imageView, hyg.e(48, 56, 85));
                    ti9 ti9Var = new ti9(context2);
                    r12.j0 = ti9Var;
                    ti9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ti9Var.e(R.raw.options_to_search, 24, 24);
                    ti9Var.getAnimatedDrawable().J *= 2.0f;
                    ti9Var.getAnimatedDrawable().h = true;
                    hrd.s(ti9Var, fqd.s8, bqdVar2, PorterDuff.Mode.SRC_IN);
                    ti9Var.setVisibility(8);
                    r12.e.addView(ti9Var, hyg.e(48, 56, 85));
                }
                imageView.setOnClickListener(new xwa(r12, (byte) 0));
                v3bVar = r12.h;
                if (v3bVar != null) {
                    v3bVar.setOnClickListener(new xwa(r12, (byte) 1));
                }
                t7Var = r12.e0;
                if (t7Var != null && r12.f == null) {
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    int i23 = fqd.A6;
                    hrd.X(searchField, i23, bqdVar2);
                    hrd.D(searchField, fqd.Bj, bqdVar2);
                    hrd.v(searchField, i23, bqdVar2);
                }
                r12.o0 = (byte) 0;
                ?? linearLayout = new LinearLayout(context2);
                r12.s0 = linearLayout;
                linearLayout.setAlpha(0.0f);
                linearLayout.setClickable(true);
                linearLayout.setVisibility(4);
                ImageView imageView2 = new ImageView(context2);
                r12.t0 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                yf0 yf0Var = new yf0(true);
                r12.u0 = yf0Var;
                imageView2.setImageDrawable(yf0Var);
                int i24 = fqd.s8;
                yf0Var.a(r12.d0(i24));
                int i25 = fqd.t8;
                hrd.R(imageView2, fqd.c0(r12.d0(i25), 1), null, hrd.M(i25), bqdVar2);
                imageView2.setContentDescription(oo6.M0(2131751964, "Close"));
                linearLayout.addView(imageView2, new LinearLayout.LayoutParams(an.M(54.0f), -1));
                r12.E0.add(imageView2);
                imageView2.setOnClickListener(new xwa(r12, (byte) 2));
                NumberTextView numberTextView = new NumberTextView(context2);
                r12.r0 = numberTextView;
                numberTextView.setTextSize(18);
                numberTextView.setTypeface(an.o());
                numberTextView.setTextColor(r12.d0(i24));
                linearLayout.addView(numberTextView, hyg.m(1.0f, 0, -1, 18, 0, 0));
                r12.E0.add(numberTextView);
                if (!cm3.B(r12.c1)) {
                    if (!r12.y0()) {
                        r12.l0 = r12.F(context2, q28.m1, R.drawable.msg_message, oo6.L0(2131754873));
                        r12.k0 = r12.F(context2, 100, R.drawable.msg_forward, oo6.L0(2131750505));
                    }
                    t7 F = r12.F(context2, q28.n1, R.drawable.msg_pin, oo6.L0(2131746809));
                    r12.m0 = F;
                    F.setVisibility(8);
                    t7 F2 = r12.F(context2, q28.o1, R.drawable.msg_unpin, oo6.L0(2131743293));
                    r12.n0 = F2;
                    F2.setVisibility(8);
                    r12.I1();
                }
                r12.c0 = r12.F(context2, 101, R.drawable.msg_delete, oo6.M0(2131751521, "Delete"));
                r12.n = new n0b(r12, context2);
                r12.s = new g0b(r12, context2, 1);
                r12.w = new g0b(r12, context2, 2);
                r12.x = new g0b(r12, context2, 4);
                r12.y = new c0b(r12, context2, r12.k1.getCurrentAccount(), r12.k1.getResourceProvider());
                r12.H = new kza(r12, context2);
                r12.U = new qza(r12, context2, 1);
                r12.V = new qza(r12, context2, 4);
                r12.W = new qza(r12, context2, 3);
                r12.a0 = new nza(r12, context2);
                r12.I = new iza(r12, context2);
                r12.J = new gza(r12, context2);
                r12.K = new e0b(r12, context2);
                r12.L = new f0b(r12, context2);
                if (!r12.y0() && !r12.k0() && r12.d == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", r12.k1.getUserConfig().e());
                    bundle.putInt("chatMode", 3);
                    bza bzaVar = new bza(r12, context2, r12.k1.getParentLayout(), bundle);
                    r12.M = bzaVar;
                    long j5 = r12.c1;
                    yx1 yx1Var = bzaVar.a;
                    yx1Var.w4 = j5;
                    yx1Var.zb = true;
                    bzaVar.setClipToOutline(true);
                    bzaVar.setOutlineProvider(new cza());
                }
                hza hzaVar = new hza(r12, context2);
                r12.Q = hzaVar;
                if (r12.d == 0) {
                    hzaVar.e = arrayList;
                    hzaVar.d = currentTabId != 7 ? null : chatFull2;
                }
                r12.S = new dza(r12, context2);
                r12.R = new c76(new eza(r12));
                r12.T = new fza(r12, context2);
                r12.r = new h0b(r12, context2);
                o0 = r12.o0();
                e eVar2 = r12.k1;
                if (!o0) {
                    r12.N = new uxa(r12, context2, eVar2, r12.c1);
                } else if ((eVar2 instanceof ProfileActivity) && (o3bVar = r12.f) != null) {
                    r3b D = o3bVar.D(1592593678, oo6.L0(2131745508), null, null);
                    r12.A1 = D;
                    D.a(true, false);
                    D.c(false, false);
                }
                if ((r12.k1 instanceof ProfileActivity) || r12.h0 != null || r12.A1 != null || r12.e == null) {
                    z = true;
                } else {
                    TextView textView = new TextView(context2);
                    r12.h0 = textView;
                    textView.setText(oo6.L0(2131745508).toUpperCase());
                    textView.setTypeface(an.o());
                    int i26 = fqd.xi;
                    hrd.X(textView, i26, bqdVar2);
                    z = true;
                    textView.setTextSize(1, 15.0f);
                    textView.setGravity(17);
                    hrd.R(textView, fqd.c0(fqd.q1(0.15f, r12.d0(i26)), 3), null, hrd.K(0.15f, i26), bqdVar2);
                    textView.setPadding(an.M(19.0f), 0, an.M(19.0f), 0);
                    r12.e.addView(textView, hyg.e(-2, 56, 85));
                    textView.setOnClickListener(new xwa(r12, (byte) 3));
                    textView.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setScaleX(0.4f);
                    textView.setScaleY(0.4f);
                }
                if (r12.k1 instanceof ProfileActivity) {
                    r8 = go0Var3;
                } else {
                    e eVar3 = r12.k1;
                    go0 go0Var4 = go0Var3;
                    vxa vxaVar = new vxa(r12, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) r12.k1).a(), bqdVar2, go0Var4);
                    bqdVar2 = bqdVar2;
                    r12.O = vxaVar;
                    go0 go0Var5 = r12.P1;
                    if (go0Var5 != null) {
                        vxaVar.k(go0Var5, r12.Q1);
                    }
                    r12.J1();
                    r12.P = new yxa(r12, context2, r12.getStoriesController().A(r12.c1, z), new xxa(r12, context2, eVar, bqdVar2), bqdVar2);
                    r8 = go0Var4;
                }
                r12.setWillNotDraw(false);
                int i27 = 0;
                i9 = -1;
                i10 = 0;
                r14 = z;
                while (true) {
                    pzaVarArr = r12.b0;
                    if (i10 < pzaVarArr.length) {
                        break;
                    }
                    if (i10 == 0 && (pzaVar = pzaVarArr[i10]) != null && (ayaVar = pzaVar.s) != null) {
                        i9 = ayaVar.K0();
                        if (i9 != r12.b0[i10].s.A() - r14) {
                            zm9 zm9Var = (zm9) r12.b0[i10].h.N(i9);
                            if (zm9Var != null) {
                                i27 = zm9Var.a.getTop();
                            } else {
                                i9 = -1;
                            }
                        } else {
                            i11 = i27;
                            i9 = -1;
                            zxa zxaVar = new zxa(r12, context2);
                            r12.addView(zxaVar, hyg.d(-1, -1.0f, 51, 0.0f, r12.O0(), 0.0f, 0.0f));
                            if (i10 == r14) {
                                zxaVar.setTranslationX(an.q.x);
                            }
                            r12.b0[i10] = zxaVar;
                            zxaVar.R = bqdVar2;
                            aya ayaVar2 = new aya(r12, zxaVar);
                            zxaVar.s = ayaVar2;
                            ayaVar2.O = new bya(r12, zxaVar);
                            r12.b0[i10].d = new kh3();
                            i12 = i11;
                            r12.b0[i10].d.n(280L);
                            r12.b0[i10].d.o(c93.h);
                            pza pzaVar2 = r12.b0[i10];
                            pzaVar2.d.m = false;
                            cya cyaVar = new cya(r12, context2, bqdVar2, zxaVar, ayaVar2);
                            int i28 = i9;
                            pzaVar2.h = cyaVar;
                            r12.b0[i10].h.setFastScrollEnabled(1);
                            r12.b0[i10].h.setScrollingTouchSlop(1);
                            r12.b0[i10].h.setPinnedSectionOffsetY(-an.M(f2));
                            r12.b0[i10].h.setPadding(0, an.M(54.0f), 0, 0);
                            r12.b0[i10].h.setItemAnimator(null);
                            r12.b0[i10].h.setClipToPadding(false);
                            r12.b0[i10].h.setSectionsType(2);
                            r12.b0[i10].h.setLayoutManager(ayaVar2);
                            pza pzaVar3 = r12.b0[i10];
                            pzaVar3.addView(pzaVar3.h, hyg.c(-1.0f, -1));
                            r12.b0[i10].h.i(new dya(r12, zxaVar));
                            sg8 sg8Var = new sg8((t0b) r12, zxaVar);
                            vh5 vh5Var = new vh5(zxaVar.h, sg8Var, k2);
                            zxaVar.O = vh5Var;
                            cya cyaVar2 = zxaVar.h;
                            zh5 zh5Var = new zh5(cyaVar2, vh5Var, sg8Var);
                            cyaVar2.s3 = vh5Var;
                            cyaVar2.t3 = zh5Var;
                            zxaVar.h.k(zxaVar.O.d);
                            bqdVar2 = bqdVar;
                            context2 = context;
                            r12.b0[i10].h.setOnItemClickListener(new kr1(r12, zxaVar, context2, j3, bqdVar2, (byte) 1));
                            r12.b0[i10].h.setOnScrollListener(new hya(r12, zxaVar, ayaVar2));
                            r12.b0[i10].h.setOnItemLongClickListener(new iya(r12, zxaVar));
                            if (i10 == 0 || i28 == -1) {
                                i27 = i12;
                            } else {
                                i27 = i12;
                                ayaVar2.g1(i28, i27);
                            }
                            pza pzaVar4 = r12.b0[i10];
                            pzaVar4.w = new jya(context2, pzaVar4.h);
                            r12.b0[i10].w.setVisibility(8);
                            pza pzaVar5 = r12.b0[i10];
                            pzaVar5.h.K0(pzaVar5.w, hyg.c(-1.0f, -1));
                            r12.b0[i10].n = new kya(r12, context2, bqdVar2, zxaVar);
                            pza[] pzaVarArr2 = r12.b0;
                            pzaVarArr2[i10].n.x = false;
                            pzaVarArr2[i10].n.setClipToOutline(true);
                            r12.b0[i10].n.setOutlineProvider(new lya());
                            if (i10 == 0) {
                                r12.b0[i10].setVisibility(8);
                            }
                            pza pzaVar6 = r12.b0[i10];
                            pzaVar6.r = new mya(r12, context2, pzaVar6.n, bqdVar2);
                            r12.b0[i10].r.d(8, false);
                            r12.b0[i10].r.setAnimateLayoutChange(true);
                            r12.b0[i10].r.a.addOnLayoutChangeListener(new on1(r12, (byte) 11));
                            pza pzaVar7 = r12.b0[i10];
                            pzaVar7.addView(pzaVar7.r, hyg.c(-1.0f, -1));
                            r12.b0[i10].r.setOnTouchListener(new p72((byte) 21));
                            r12.b0[i10].r.e(true, false);
                            r12.b0[i10].r.d.setText(oo6.M0(2131747736, "NoResult"));
                            r12.b0[i10].r.f.setVisibility(8);
                            r12.b0[i10].r.e.setText(oo6.L0(2131745369));
                            r12.b0[i10].r.f.setVisibility(8);
                            pza pzaVar8 = r12.b0[i10];
                            pzaVar8.r.addView(pzaVar8.n, hyg.d(-1, -1.0f, q28.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                            pza pzaVar9 = r12.b0[i10];
                            pzaVar9.h.setEmptyView(pzaVar9.r);
                            r12.b0[i10].h.x1(0, true);
                            pza pzaVar10 = r12.b0[i10];
                            pzaVar10.x = new v87(pzaVar10.h, pzaVar10.s);
                            i10++;
                            i9 = i28;
                            r14 = 1;
                            j3 = j;
                        }
                    }
                    i11 = i27;
                    zxa zxaVar2 = new zxa(r12, context2);
                    r12.addView(zxaVar2, hyg.d(-1, -1.0f, 51, 0.0f, r12.O0(), 0.0f, 0.0f));
                    if (i10 == r14) {
                    }
                    r12.b0[i10] = zxaVar2;
                    zxaVar2.R = bqdVar2;
                    aya ayaVar22 = new aya(r12, zxaVar2);
                    zxaVar2.s = ayaVar22;
                    ayaVar22.O = new bya(r12, zxaVar2);
                    r12.b0[i10].d = new kh3();
                    i12 = i11;
                    r12.b0[i10].d.n(280L);
                    r12.b0[i10].d.o(c93.h);
                    pza pzaVar22 = r12.b0[i10];
                    pzaVar22.d.m = false;
                    cya cyaVar3 = new cya(r12, context2, bqdVar2, zxaVar2, ayaVar22);
                    int i282 = i9;
                    pzaVar22.h = cyaVar3;
                    r12.b0[i10].h.setFastScrollEnabled(1);
                    r12.b0[i10].h.setScrollingTouchSlop(1);
                    r12.b0[i10].h.setPinnedSectionOffsetY(-an.M(f2));
                    r12.b0[i10].h.setPadding(0, an.M(54.0f), 0, 0);
                    r12.b0[i10].h.setItemAnimator(null);
                    r12.b0[i10].h.setClipToPadding(false);
                    r12.b0[i10].h.setSectionsType(2);
                    r12.b0[i10].h.setLayoutManager(ayaVar22);
                    pza pzaVar32 = r12.b0[i10];
                    pzaVar32.addView(pzaVar32.h, hyg.c(-1.0f, -1));
                    r12.b0[i10].h.i(new dya(r12, zxaVar2));
                    sg8 sg8Var2 = new sg8((t0b) r12, zxaVar2);
                    vh5 vh5Var2 = new vh5(zxaVar2.h, sg8Var2, k2);
                    zxaVar2.O = vh5Var2;
                    cya cyaVar22 = zxaVar2.h;
                    zh5 zh5Var2 = new zh5(cyaVar22, vh5Var2, sg8Var2);
                    cyaVar22.s3 = vh5Var2;
                    cyaVar22.t3 = zh5Var2;
                    zxaVar2.h.k(zxaVar2.O.d);
                    bqdVar2 = bqdVar;
                    context2 = context;
                    r12.b0[i10].h.setOnItemClickListener(new kr1(r12, zxaVar2, context2, j3, bqdVar2, (byte) 1));
                    r12.b0[i10].h.setOnScrollListener(new hya(r12, zxaVar2, ayaVar22));
                    r12.b0[i10].h.setOnItemLongClickListener(new iya(r12, zxaVar2));
                    if (i10 == 0) {
                    }
                    i27 = i12;
                    pza pzaVar42 = r12.b0[i10];
                    pzaVar42.w = new jya(context2, pzaVar42.h);
                    r12.b0[i10].w.setVisibility(8);
                    pza pzaVar52 = r12.b0[i10];
                    pzaVar52.h.K0(pzaVar52.w, hyg.c(-1.0f, -1));
                    r12.b0[i10].n = new kya(r12, context2, bqdVar2, zxaVar2);
                    pza[] pzaVarArr22 = r12.b0;
                    pzaVarArr22[i10].n.x = false;
                    pzaVarArr22[i10].n.setClipToOutline(true);
                    r12.b0[i10].n.setOutlineProvider(new lya());
                    if (i10 == 0) {
                    }
                    pza pzaVar62 = r12.b0[i10];
                    pzaVar62.r = new mya(r12, context2, pzaVar62.n, bqdVar2);
                    r12.b0[i10].r.d(8, false);
                    r12.b0[i10].r.setAnimateLayoutChange(true);
                    r12.b0[i10].r.a.addOnLayoutChangeListener(new on1(r12, (byte) 11));
                    pza pzaVar72 = r12.b0[i10];
                    pzaVar72.addView(pzaVar72.r, hyg.c(-1.0f, -1));
                    r12.b0[i10].r.setOnTouchListener(new p72((byte) 21));
                    r12.b0[i10].r.e(true, false);
                    r12.b0[i10].r.d.setText(oo6.M0(2131747736, "NoResult"));
                    r12.b0[i10].r.f.setVisibility(8);
                    r12.b0[i10].r.e.setText(oo6.L0(2131745369));
                    r12.b0[i10].r.f.setVisibility(8);
                    pza pzaVar82 = r12.b0[i10];
                    pzaVar82.r.addView(pzaVar82.n, hyg.d(-1, -1.0f, q28.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    pza pzaVar92 = r12.b0[i10];
                    pzaVar92.h.setEmptyView(pzaVar92.r);
                    r12.b0[i10].h.x1(0, true);
                    pza pzaVar102 = r12.b0[i10];
                    pzaVar102.x = new v87(pzaVar102.h, pzaVar102.s);
                    i10++;
                    i9 = i282;
                    r14 = 1;
                    j3 = j;
                }
                yxaVar = r12.P;
                if (yxaVar != null) {
                    r12.addView(yxaVar, hyg.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
                }
                yn1 yn1Var = new yn1(context2);
                r12.B0 = yn1Var;
                yn1Var.b0((int) (System.currentTimeMillis() / 1000), false, false);
                yn1Var.setAlpha(0.0f);
                yn1Var.setOverrideBackgroundColor(fqd.hd);
                yn1Var.setTranslationY(-an.M(48.0f));
                r12.addView(yn1Var, hyg.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
                for (pza pzaVar11 : r12.b0) {
                    ?? fastScroll = pzaVar11.h.getFastScroll();
                    if (fastScroll != 0) {
                        fastScroll.a(r8, r12.f != null ? d0g.m(bqdVar2) : d0g.o(bqdVar2));
                    }
                }
                if (r12.I()) {
                    jo0 m = r12.f != null ? d0g.m(bqdVar2) : d0g.o(bqdVar2);
                    ?? bq3Var = new bq3(context2);
                    r12.G0 = bq3Var;
                    int M = an.M(11.0f);
                    int i29 = m2;
                    bq3Var.setPadding(M, i29, an.M(11.0f), i29);
                    eo0 b = r8.b(bq3Var, m);
                    b.s(an.M(24.0f));
                    b.r(an.M(7.0f));
                    bq3Var.setBlurredBackground(b);
                    FrameLayout frameLayout = new FrameLayout(context2);
                    r12.H0 = frameLayout;
                    bq3Var.addView(frameLayout);
                    bq3Var.j(frameLayout, true, false);
                    bq3Var.setOnAnimatedHeightChangedListener(new ywa(r12, (byte) 0));
                    nya nyaVar = new nya(r12, context2, eVar, this, bqdVar2);
                    r12.I0 = nyaVar;
                    frameLayout.addView(nyaVar);
                    bq3Var.setCallFragmentContextView(nyaVar);
                    r12.addView(bq3Var, hyg.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
                    nyaVar.setDelegate(new zwa(r12));
                    eo0 b3 = r8.b(r12.z0, m);
                    g09.s(b3, an.M(18.0f), 6.666f);
                    r12.z0.setPadding(0, an.M(7.0f), 0, an.M(7.0f));
                    r12.z0.setClipToPadding(false);
                    r12.z0.setBackground(null);
                    r12.z0.setBlurredBackground(b3);
                    r12.z0.setOpen(false);
                    r12.addView(r12.z0, hyg.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
                    Context context3 = r12.getContext();
                    e eVar4 = r12.k1;
                    ?? oyaVar3 = new oya(r12, context3, eVar4, eVar4.getCurrentAccount(), r12.k0() ? 0L : r12.c1, bqdVar);
                    ?? r13 = r12;
                    r13.A0 = oyaVar3;
                    oyaVar3.d(r8, m);
                    oyaVar3.setShown(0.0f);
                    r13.addView(oyaVar3, hyg.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
                    if (r13.f == null) {
                        eo0 b4 = r8.b(r13.s0, m);
                        g09.s(b4, an.M(18.0f), 6.666f);
                        r13.s0.setBackground(b4);
                        z2 = false;
                        r13.s0.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                        r13.addView(r13.s0, hyg.e(-1, 50, 51));
                    } else {
                        z2 = false;
                    }
                    r13.n();
                    r1 = r13;
                    r142 = z2;
                } else {
                    r142 = 0;
                    r1 = r12;
                }
                r1.S1(r142);
                r1.D1(r142);
                r1.B(r142, r142);
                if (r1.O0[r142] >= 0) {
                    r1.M0(r142);
                }
                yxaVar2 = r1.P;
                if (yxaVar2 != null || i4 <= 0) {
                }
                yxaVar2.setInitialTabId(i4);
                return;
            }
            w5cVar = chatFull2.main_tab;
        }
        iArr = iArr3;
        go0 go0Var32 = go0Var2;
        if (i3 != 14) {
        }
        r12.P0 = i3;
        r12.Z0(i3);
        r12.W0 = chatFull2;
        r12.X0 = userFull;
        if (chatFull2 != null) {
        }
        r12.c1 = j3;
        i6 = 0;
        while (true) {
            i0bVarArr = r12.i1;
            if (i6 < i0bVarArr.length) {
            }
            i6++;
        }
        r12.k1 = eVar;
        r12.e = eVar.getActionBar();
        r12.f = eVar.getSimpleActionBar();
        int[] iArr72 = r12.f1;
        if (r12.f1() > 0) {
        }
        iArr72[0] = f1 > 6 ? Math.max(1, f1) : f1 == 7 ? 6 : 9;
        int[] iArr82 = r12.f1;
        if (r12.f1() > 0) {
        }
        iArr82[1] = f12 > 6 ? Math.max(1, f12) : f12 == 7 ? 6 : 9;
        q28 notificationCenter2 = eVar.getNotificationCenter();
        notificationCenter2.getClass();
        e4f e4fVar2 = new e4f(notificationCenter2, (m28) r12);
        e4fVar2.b(q28.X);
        e4fVar2.b(q28.v);
        e4fVar2.b(1);
        e4fVar2.b(q28.J);
        e4fVar2.b(q28.h2);
        e4fVar2.b(q28.i2);
        e4fVar2.b(q28.j2);
        e4fVar2.b(q28.G5);
        e4fVar2.b(q28.E5);
        e4fVar2.b(q28.l3);
        e4fVar2.b(q28.m3);
        e4fVar2.b(q28.r);
        e4fVar2.b(q28.M3);
        e4fVar2.b(q28.d4);
        e4fVar2.b(q28.h1);
        r12.w1 = e4fVar2;
        while (i7 < 10) {
        }
        r12.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        r12.M0 = false;
        r12.N0 = null;
        oyaVar = r12.A0;
        if (oyaVar != null) {
        }
        r12.L0 = false;
        Drawable drawable2 = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
        r12.p0 = drawable2;
        hrd.x(r12, drawable2, fqd.V6, bqdVar2, PorterDuff.Mode.MULTIPLY);
        qya qyaVar2 = r12.z0;
        if (qyaVar2 == null) {
        }
        r12.z0 = H(context);
        while (i8 >= 0) {
        }
        r12.T0 = 0;
        r12.E0.clear();
        e0bVar = r12.K;
        if (e0bVar != null) {
        }
        if (r12 instanceof rq5) {
        }
        ImageView imageView3 = new ImageView(context2);
        r12.i0 = imageView3;
        imageView3.setContentDescription(oo6.M0(2131754834, "AccDescrMoreOptions"));
        imageView3.setTranslationY(an.M(f));
        imageView3.setVisibility(4);
        if (r12.f == null) {
        }
        f2 = 2.0f;
        imageView3.setOnClickListener(new xwa(r12, (byte) 0));
        v3bVar = r12.h;
        if (v3bVar != null) {
        }
        t7Var = r12.e0;
        if (t7Var != null) {
            EditTextBoldCursor searchField2 = t7Var.getSearchField();
            int i232 = fqd.A6;
            hrd.X(searchField2, i232, bqdVar2);
            hrd.D(searchField2, fqd.Bj, bqdVar2);
            hrd.v(searchField2, i232, bqdVar2);
        }
        r12.o0 = (byte) 0;
        ?? linearLayout2 = new LinearLayout(context2);
        r12.s0 = linearLayout2;
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setClickable(true);
        linearLayout2.setVisibility(4);
        ImageView imageView22 = new ImageView(context2);
        r12.t0 = imageView22;
        imageView22.setScaleType(ImageView.ScaleType.CENTER);
        yf0 yf0Var2 = new yf0(true);
        r12.u0 = yf0Var2;
        imageView22.setImageDrawable(yf0Var2);
        int i242 = fqd.s8;
        yf0Var2.a(r12.d0(i242));
        int i252 = fqd.t8;
        hrd.R(imageView22, fqd.c0(r12.d0(i252), 1), null, hrd.M(i252), bqdVar2);
        imageView22.setContentDescription(oo6.M0(2131751964, "Close"));
        linearLayout2.addView(imageView22, new LinearLayout.LayoutParams(an.M(54.0f), -1));
        r12.E0.add(imageView22);
        imageView22.setOnClickListener(new xwa(r12, (byte) 2));
        NumberTextView numberTextView2 = new NumberTextView(context2);
        r12.r0 = numberTextView2;
        numberTextView2.setTextSize(18);
        numberTextView2.setTypeface(an.o());
        numberTextView2.setTextColor(r12.d0(i242));
        linearLayout2.addView(numberTextView2, hyg.m(1.0f, 0, -1, 18, 0, 0));
        r12.E0.add(numberTextView2);
        if (!cm3.B(r12.c1)) {
        }
        r12.c0 = r12.F(context2, 101, R.drawable.msg_delete, oo6.M0(2131751521, "Delete"));
        r12.n = new n0b(r12, context2);
        r12.s = new g0b(r12, context2, 1);
        r12.w = new g0b(r12, context2, 2);
        r12.x = new g0b(r12, context2, 4);
        r12.y = new c0b(r12, context2, r12.k1.getCurrentAccount(), r12.k1.getResourceProvider());
        r12.H = new kza(r12, context2);
        r12.U = new qza(r12, context2, 1);
        r12.V = new qza(r12, context2, 4);
        r12.W = new qza(r12, context2, 3);
        r12.a0 = new nza(r12, context2);
        r12.I = new iza(r12, context2);
        r12.J = new gza(r12, context2);
        r12.K = new e0b(r12, context2);
        r12.L = new f0b(r12, context2);
        if (!r12.y0()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", r12.k1.getUserConfig().e());
            bundle2.putInt("chatMode", 3);
            bza bzaVar2 = new bza(r12, context2, r12.k1.getParentLayout(), bundle2);
            r12.M = bzaVar2;
            long j52 = r12.c1;
            yx1 yx1Var2 = bzaVar2.a;
            yx1Var2.w4 = j52;
            yx1Var2.zb = true;
            bzaVar2.setClipToOutline(true);
            bzaVar2.setOutlineProvider(new cza());
        }
        hza hzaVar2 = new hza(r12, context2);
        r12.Q = hzaVar2;
        if (r12.d == 0) {
        }
        r12.S = new dza(r12, context2);
        r12.R = new c76(new eza(r12));
        r12.T = new fza(r12, context2);
        r12.r = new h0b(r12, context2);
        o0 = r12.o0();
        e eVar22 = r12.k1;
        if (!o0) {
        }
        if (r12.k1 instanceof ProfileActivity) {
        }
        z = true;
        if (r12.k1 instanceof ProfileActivity) {
        }
        r12.setWillNotDraw(false);
        int i272 = 0;
        i9 = -1;
        i10 = 0;
        r14 = z;
        while (true) {
            pzaVarArr = r12.b0;
            if (i10 < pzaVarArr.length) {
            }
            pza pzaVar622 = r12.b0[i10];
            pzaVar622.r = new mya(r12, context2, pzaVar622.n, bqdVar2);
            r12.b0[i10].r.d(8, false);
            r12.b0[i10].r.setAnimateLayoutChange(true);
            r12.b0[i10].r.a.addOnLayoutChangeListener(new on1(r12, (byte) 11));
            pza pzaVar722 = r12.b0[i10];
            pzaVar722.addView(pzaVar722.r, hyg.c(-1.0f, -1));
            r12.b0[i10].r.setOnTouchListener(new p72((byte) 21));
            r12.b0[i10].r.e(true, false);
            r12.b0[i10].r.d.setText(oo6.M0(2131747736, "NoResult"));
            r12.b0[i10].r.f.setVisibility(8);
            r12.b0[i10].r.e.setText(oo6.L0(2131745369));
            r12.b0[i10].r.f.setVisibility(8);
            pza pzaVar822 = r12.b0[i10];
            pzaVar822.r.addView(pzaVar822.n, hyg.d(-1, -1.0f, q28.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            pza pzaVar922 = r12.b0[i10];
            pzaVar922.h.setEmptyView(pzaVar922.r);
            r12.b0[i10].h.x1(0, true);
            pza pzaVar1022 = r12.b0[i10];
            pzaVar1022.x = new v87(pzaVar1022.h, pzaVar1022.s);
            i10++;
            i9 = i282;
            r14 = 1;
            j3 = j;
        }
        yxaVar = r12.P;
        if (yxaVar != null) {
        }
        yn1 yn1Var2 = new yn1(context2);
        r12.B0 = yn1Var2;
        yn1Var2.b0((int) (System.currentTimeMillis() / 1000), false, false);
        yn1Var2.setAlpha(0.0f);
        yn1Var2.setOverrideBackgroundColor(fqd.hd);
        yn1Var2.setTranslationY(-an.M(48.0f));
        r12.addView(yn1Var2, hyg.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        while (r4 < r2) {
        }
        if (r12.I()) {
        }
        r1.S1(r142);
        r1.D1(r142);
        r1.B(r142, r142);
        if (r1.O0[r142] >= 0) {
        }
        yxaVar2 = r1.P;
        if (yxaVar2 != null) {
        }
    }

    public static wj G(int i, long j, bqd bqdVar, Context context) {
        wj wjVar = new wj(context, bqdVar);
        ImageView imageView = (ImageView) wjVar.d;
        TextView textView = (TextView) wjVar.c;
        if (i == 0) {
            if (cm3.B(j)) {
                textView.setText(oo6.M0(2131747765, null));
                return wjVar;
            }
            textView.setText(oo6.M0(2131747767, null));
            return wjVar;
        }
        if (i == 1) {
            if (cm3.B(j)) {
                textView.setText(oo6.M0(2131747726, null));
                return wjVar;
            }
            textView.setText(oo6.M0(2131747727, null));
            return wjVar;
        }
        if (i == 2) {
            if (cm3.B(j)) {
                textView.setText(oo6.M0(2131747721, null));
                return wjVar;
            }
            textView.setText(oo6.M0(2131747722, null));
            return wjVar;
        }
        if (i == 3) {
            if (cm3.B(j)) {
                textView.setText(oo6.M0(2131747723, null));
                return wjVar;
            }
            textView.setText(oo6.M0(2131747724, null));
            return wjVar;
        }
        if (i == 4) {
            if (cm3.B(j)) {
                textView.setText(oo6.M0(2131747728, null));
                return wjVar;
            }
            textView.setText(oo6.M0(2131747729, null));
            return wjVar;
        }
        if (i == 5) {
            if (cm3.B(j)) {
                textView.setText(oo6.M0(2131747725, null));
                return wjVar;
            }
            textView.setText(oo6.M0(2131747777, null));
            return wjVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(oo6.M0(2131747775, null));
            return wjVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return wjVar;
    }

    public static void K1(zxa zxaVar, int i) {
        int i3;
        int i4;
        if (!r0(zxaVar) || i <= 0) {
            i3 = 0;
            i4 = 0;
        } else {
            aya ayaVar = zxaVar.s;
            o42 o42Var = zxaVar.N;
            int i5 = ayaVar.J;
            o42Var.b(i, e0(i5), i5, e0(i5));
            i3 = o42Var.d;
            i4 = o42Var.e;
        }
        if (zxaVar.h.getPaddingLeft() == i3 && zxaVar.h.getPaddingRight() == i4) {
            return;
        }
        cya cyaVar = zxaVar.h;
        cyaVar.setPadding(i3, cyaVar.getPaddingTop(), i4, zxaVar.h.getPaddingBottom());
    }

    public static int R(View view) {
        if (view instanceof w0b) {
            return ((w0b) view).getMessageId();
        }
        if (view instanceof rwa) {
            return ((rwa) view).getMessage().i1();
        }
        if (view instanceof nwa) {
            return ((nwa) view).getMessage().i1();
        }
        return 0;
    }

    public static w5c Z(int i, boolean z) {
        if (i != 8 && i != 14 && !z) {
            return null;
        }
        if (i == 0) {
            return w5c.e;
        }
        if (i == 1) {
            return w5c.a;
        }
        if (i == 2) {
            return w5c.n;
        }
        if (i == 3) {
            return w5c.d;
        }
        if (i == 4) {
            return w5c.f;
        }
        if (i == 5) {
            return w5c.b;
        }
        if (i == 8) {
            return w5c.h;
        }
        if (i != 14) {
            return null;
        }
        return w5c.c;
    }

    public static int a0(w5c w5cVar) {
        if (w5cVar == w5c.h) {
            return 8;
        }
        if (w5cVar == w5c.e) {
            return 0;
        }
        if (w5cVar == w5c.c) {
            return 14;
        }
        if (w5cVar == w5c.f) {
            return 4;
        }
        if (w5cVar == w5c.n) {
            return 2;
        }
        if (w5cVar == w5c.d) {
            return 3;
        }
        if (w5cVar == w5c.a) {
            return 1;
        }
        return w5cVar == w5c.b ? 5 : -1;
    }

    public static int e0(int i) {
        return an.M(i >= 9 ? 1.0f : 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getPlaylistTopicId() {
        if (xg2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private q0b getReorderingAlbumAdapter() {
        return z1(y1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public nob getStoriesController() {
        return wp7.w1(this.k1.getCurrentAccount()).S1();
    }

    public static int k1(pn9 pn9Var) {
        int i = 0;
        if (pn9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = pn9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof w0b) {
            pn9Var.getLayoutManager().getClass();
            i = ((co9) childAt.getLayoutParams()).b.bottom;
        }
        return measuredHeight + i;
    }

    public static boolean m0(int i) {
        return i == 8 || i == 9 || z0(i);
    }

    public static void q1(int i, View view) {
        if (view == null || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.topMargin != i) {
            marginLayoutParams.topMargin = i;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static boolean r0(pza pzaVar) {
        cya cyaVar;
        return (pzaVar == null || (cyaVar = pzaVar.h) == null || !(cyaVar.getAdapter() instanceof n0b)) ? false : true;
    }

    public static void s1(pza pzaVar, i0b[] i0bVarArr, boolean z) {
        oma omaVar;
        if (!z) {
            if (pzaVar.H == null || (omaVar = pzaVar.I) == null) {
                return;
            }
            an.r(omaVar);
            pzaVar.I.run();
            pzaVar.I = null;
            pzaVar.H = null;
            return;
        }
        if (pwa.r1 <= 0 || pzaVar.H != null || pzaVar.J || pzaVar.h.getFastScroll() == null || !pzaVar.h.getFastScroll().e0 || pzaVar.h.getFastScroll().getVisibility() != 0 || i0bVarArr[0].c() < 50) {
            return;
        }
        int i = pwa.r1;
        int i3 = i - 1;
        if (i != i3) {
            pwa.r1 = i3;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", pwa.r1).apply();
        }
        pzaVar.J = true;
        Context context = pzaVar.getContext();
        l69 l69Var = new l69(context, (byte) 7);
        TextView textView = new TextView(context);
        jl4.u(14.0f, 2131744964, 1, textView, null);
        textView.setMaxLines(3);
        int i4 = fqd.ag;
        hrd.X(textView, i4, null);
        int M = an.M(6.0f);
        int i5 = fqd.bg;
        ShapeDrawable Z = fqd.Z(M, fqd.v0(null, i5, false));
        drd M2 = hrd.M(i5);
        l69Var.setBackground(Z);
        hrd.j(l69Var, Z, M2, null, null);
        l69Var.addView(textView, hyg.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        vwa vwaVar = new vwa(context);
        vwaVar.a = new Random();
        Paint paint = new Paint(1);
        vwaVar.b = paint;
        Paint paint2 = new Paint(1);
        vwaVar.c = paint2;
        vwaVar.f = 1.0f;
        vwaVar.h = 0.0f;
        paint.setColor(fr2.p(fqd.v0(null, i4, false), 76));
        paint2.setColor(fqd.v0(null, i4, false));
        Paint paint3 = new Paint();
        vwaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, an.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        vwaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, an.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        l69Var.addView(vwaVar, hyg.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        pzaVar.H = l69Var;
        pzaVar.addView(l69Var, hyg.c(-2.0f, -2));
        pzaVar.H.setAlpha(0.0f);
        pzaVar.H.setScaleX(0.8f);
        pzaVar.H.setScaleY(0.8f);
        pzaVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        pzaVar.invalidate();
        oma omaVar2 = new oma((Object) pzaVar, (Object) l69Var, (byte) 10);
        pzaVar.I = omaVar2;
        an.i3(omaVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        o3b o3bVar = this.f;
        if (o3bVar != null) {
            o3bVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(oza ozaVar) {
        if (!this.R1 || ozaVar == null) {
            return;
        }
        ozaVar.m3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ozaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i3 = -this.T1;
            if (i == i3 && marginLayoutParams.bottomMargin == (-this.U1)) {
                return;
            }
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = -this.U1;
            ozaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        r3b r3bVar = this.A1;
        if (r3bVar != null) {
            r3bVar.c(z, true);
            return;
        }
        TextView textView = this.h0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new jxa(this, z, b)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSearchItemVisibility(int i) {
        t7 t7Var = this.e0;
        if (t7Var == null) {
            return;
        }
        if (this.f != null) {
            B(true, true);
        } else {
            t7Var.setVisibility(i);
        }
    }

    public static boolean z0(int i) {
        return (i & (-65536)) == 65536;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0235  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(pza pzaVar, pn9 pn9Var, vh6 vh6Var) {
        int i;
        int i3;
        boolean[] zArr;
        qo9 N;
        cya cyaVar;
        gob gobVar;
        if (this.z1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (pn9Var.getFastScroll() == null || !pn9Var.getFastScroll().n || currentTimeMillis - pzaVar.a >= 300) {
                pzaVar.a = currentTimeMillis;
                byte b = 11;
                if (this.M0 && this.L0 && pzaVar.y != 11) {
                    return;
                }
                int i4 = 7;
                if (pzaVar.y != 7) {
                    int K0 = vh6Var.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(vh6Var.M0() - K0) + 1;
                    int b2 = pn9Var.getAdapter() == null ? 0 : pn9Var.getAdapter().b();
                    int i5 = pzaVar.y;
                    int[] iArr = this.f1;
                    i0b[] i0bVarArr = this.i1;
                    if (i5 == 0 || i5 == 1 || i5 == 2 || i5 == 4) {
                        i0b i0bVar = i0bVarArr[i5];
                        b2 = i0bVar.a.size() + i0bVar.m;
                        i0b i0bVar2 = i0bVarArr[i5];
                        if (i0bVar2.h && i0bVar2.e.size() > 2 && pzaVar.y == 0 && i0bVarArr[i5].a.size() != 0) {
                            float f = i5 == 0 ? iArr[0] : 1;
                            int measuredHeight = (int) ((pn9Var.getMeasuredHeight() / (pn9Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((tza) i0bVarArr[i5].e.get(1)).b) {
                                measuredHeight = ((tza) i0bVarArr[i5].e.get(1)).b;
                            }
                            if ((K0 > b2 && K0 - b2 > measuredHeight) || ((i = K0 + abs) < i0bVarArr[i5].m && i0bVarArr[0].m - i > measuredHeight)) {
                                q79 q79Var = new q79(this, i5, pn9Var, b);
                                this.z1 = q79Var;
                                an.h3(q79Var);
                                return;
                            }
                        }
                    }
                    int i6 = pzaVar.y;
                    if (i6 != 7) {
                        boolean m0 = m0(i6);
                        int i7 = pzaVar.y;
                        if (m0) {
                            q0b B1 = B1(i7);
                            if (B1 == null || (gobVar = B1.s) == null || K0 + abs <= gobVar.i() - iArr[1]) {
                                return;
                            }
                            B1.Q();
                            return;
                        }
                        int i8 = 6;
                        if (i7 == 6) {
                            if (abs > 0) {
                                iza izaVar = this.I;
                                boolean z = izaVar.h;
                                ArrayList arrayList = izaVar.d;
                                if (z || izaVar.e || arrayList.isEmpty() || K0 + abs < b2 - 5) {
                                    return;
                                }
                                izaVar.E(((TLRPC.Chat) w50.g(1, arrayList)).id);
                                return;
                            }
                            return;
                        }
                        e eVar = this.k1;
                        if (i7 == 11) {
                            int i9 = 0;
                            int i10 = -1;
                            while (true) {
                                int childCount = pzaVar.h.getChildCount();
                                cyaVar = pzaVar.h;
                                if (i9 >= childCount) {
                                    break;
                                }
                                View childAt = cyaVar.getChildAt(i9);
                                pzaVar.h.getClass();
                                i10 = Math.max(RecyclerView.U(childAt), i10);
                                i9++;
                            }
                            un9 adapter = cyaVar.getAdapter();
                            f0b f0bVar = this.L;
                            int i11 = i10 + 1;
                            if (adapter != f0bVar) {
                                if (i11 >= eVar.getMessagesController().J1().i.size()) {
                                    eVar.getMessagesController().J1().g(false);
                                    return;
                                }
                                return;
                            } else {
                                if (i11 < f0bVar.h.size() + f0bVar.e.size() || f0bVar.s || f0bVar.r) {
                                    return;
                                }
                                f0bVar.r = true;
                                f0bVar.F();
                                return;
                            }
                        }
                        if (i7 == 10 || i7 == 12 || i7 == 13 || i7 == 14) {
                            return;
                        }
                        int i12 = i7 == 0 ? 3 : i7 == 5 ? 10 : 6;
                        int i13 = i7 == 15 ? 8 : i7;
                        if (abs + K0 > b2 - i12 || i0bVarArr[i13].o) {
                            i0b i0bVar3 = i0bVarArr[i13];
                            if (!i0bVar3.g) {
                                if (i7 == 0) {
                                    byte b3 = i0bVarArr[0].q;
                                    if (b3 != 1) {
                                        if (b3 != 2) {
                                            i3 = 0;
                                            zArr = i0bVar3.i;
                                            if (zArr[0]) {
                                                i0bVar3.g = true;
                                                eVar.getMediaDataController().R0(this.c1, 50, i0bVarArr[i13].j[0], 0, i3, this.d, 1, eVar.getClassGuid(), i0bVarArr[i13].p, null, null);
                                            } else if (this.V0 != 0 && !zArr[1]) {
                                                i0bVar3.g = true;
                                                eVar.getMediaDataController().R0(this.V0, 50, i0bVarArr[i13].j[1], 0, i3, this.d, 1, eVar.getClassGuid(), i0bVarArr[i13].p, null, null);
                                            }
                                        }
                                        i3 = i4;
                                        zArr = i0bVar3.i;
                                        if (zArr[0]) {
                                        }
                                    }
                                    i3 = i8;
                                    zArr = i0bVar3.i;
                                    if (zArr[0]) {
                                    }
                                } else {
                                    i8 = 2;
                                    if (i7 == 1) {
                                        i3 = 1;
                                    } else {
                                        if (i7 != 2) {
                                            i4 = 4;
                                            if (i7 != 4) {
                                                i3 = i7 == 5 ? 5 : i7 == 15 ? 8 : 3;
                                            }
                                            i3 = i4;
                                        }
                                        i3 = i8;
                                    }
                                    zArr = i0bVar3.i;
                                    if (zArr[0]) {
                                    }
                                }
                            }
                        }
                        int i14 = i0bVarArr[i13].m;
                        if (i13 == 0) {
                            i14 = this.n.L(0);
                        }
                        if (K0 - i14 < i12 + 1) {
                            i0b i0bVar4 = i0bVarArr[i13];
                            if (!i0bVar4.g && !i0bVar4.l && !i0bVar4.o) {
                                N0(pzaVar.y);
                            }
                        }
                        pza pzaVar2 = this.b0[0];
                        if (pzaVar2.h == pn9Var) {
                            int i15 = pzaVar2.y;
                            if ((i15 != 0 && i15 != 5) || K0 == -1 || (N = pn9Var.N(K0)) == null) {
                                return;
                            }
                            int i16 = N.f;
                            if (i16 == 0 || i16 == 12) {
                                View view = N.a;
                                boolean z2 = view instanceof x0b;
                                yn1 yn1Var = this.B0;
                                if (!z2) {
                                    if (view instanceof k13) {
                                        yn1Var.b0(((k13) view).getDate(), false, true);
                                    }
                                } else {
                                    x0b x0bVar = (x0b) view;
                                    hh7 hh7Var = x0bVar.e <= 0 ? null : x0bVar.b[0];
                                    if (hh7Var != null) {
                                        yn1Var.b0(hh7Var.k.date, false, true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean A0() {
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || z0(getClosestTab())) && this.r1)) {
            return false;
        }
        vxa vxaVar = this.O;
        if (vxaVar != null && vxaVar.h()) {
            return false;
        }
        yxa yxaVar = this.P;
        return ((yxaVar != null && yxaVar.f) || s0() || this.Z0) ? false : true;
    }

    public final s0b A1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (s0b) this.b2.get(num);
    }

    public final void B(boolean z, boolean z2) {
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.f2 && !u0();
            t7 t7Var = this.e0;
            if (t7Var != null) {
                ((v3b) t7Var).Y(z4 && q() && (v0(closestTab) || (closestTab == 11 && k0())), z);
            }
            v3b v3bVar = this.h;
            if (v3bVar != null) {
                if (z4 && q() && !n0() && h0(closestTab)) {
                    z3 = true;
                }
                v3bVar.Y(z3, z2);
            }
        }
    }

    public final void B0(int i, int i3, int i4, boolean z) {
        w();
        i0b[] i0bVarArr = this.i1;
        i0bVarArr[i].a.clear();
        i0bVarArr[i].b[0].clear();
        i0bVarArr[i].b[1].clear();
        i0b i0bVar = i0bVarArr[i];
        i0bVar.j[0] = i3;
        i0bVar.i[0] = false;
        i0bVar.l = false;
        i0bVar.m = i4;
        i0bVar.n = (i0bVar.c() - i4) - 1;
        i0b i0bVar2 = i0bVarArr[i];
        if (i0bVar2.n < 0) {
            i0bVar2.n = 0;
        }
        i0bVar2.k = i3;
        i0bVar2.o = true;
        i0bVar2.g = false;
        i0bVar2.p++;
        pza Q = Q(i);
        if (Q != null && Q.h.getAdapter() != null) {
            Q.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        w();
        int i5 = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i5 >= pzaVarArr.length) {
                return;
            }
            pza pzaVar = pzaVarArr[i5];
            if (pzaVar.y == i) {
                pzaVar.s.g1(Math.min(i0bVarArr[i].c() - 1, i0bVarArr[i].m), 0);
            }
            i5++;
        }
    }

    public final q0b B1(int i) {
        s0b A1;
        if (i == 8) {
            return this.S;
        }
        if (i == 9) {
            return this.T;
        }
        if (!z0(i) || (A1 = A1(i)) == null) {
            return null;
        }
        return A1.c;
    }

    public final void C() {
        float abs;
        float measuredWidth;
        pza[] pzaVarArr = this.b0;
        pza pzaVar = pzaVarArr[0];
        if (pzaVar == null || pzaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        yxa yxaVar = this.P;
        if (yxaVar != null) {
            char c = (!m0(pzaVar.y) || pzaVarArr[0].y == 9) ? (char) 0 : (char) 1;
            if (c == (pzaVarArr[1].getVisibility() == 0 ? (!m0(pzaVarArr[1].y) || pzaVarArr[1].y == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = pzaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                yxaVar.setTranslationX(measuredWidth);
            } else {
                yxaVar.setTranslationX(pzaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(yxaVar.getTranslationX()) / yxaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < pzaVarArr.length; i++) {
                if (pzaVarArr[i].getVisibility() == 0) {
                    cya cyaVar = pzaVarArr[i].h;
                    View childAt = cyaVar.getChildCount() == 0 ? null : cyaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (pzaVarArr[i].getTranslationX() / pzaVarArr[i].getMeasuredWidth())) * (pzaVarArr[i].e() ? Math.max(-an.M(48.0f), pzaVarArr[i].d() - cyaVar.getPaddingTop()) : (childAt == null ? -1 : RecyclerView.U(childAt)) == 0 ? childAt.getY() - cyaVar.getPaddingTop() : cyaVar.getChildCount() == 0 ? 0.0f : -an.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / an.O(48.0f)));
            float V1 = an.V1(0.9f, 1.0f, l);
            yxaVar.setAlpha(l);
            yxaVar.setScaleX(V1);
            yxaVar.setScaleY(V1);
            yxaVar.setTranslationY(this.B1 + f2);
            f = abs;
        }
        bq3 bq3Var = this.G0;
        if (bq3Var != null) {
            bq3Var.setTranslationY(this.B1);
        }
        if (this.L1 != f) {
            this.L1 = f;
            invalidate();
        }
    }

    public final /* synthetic */ void C0(String str) {
        getStoriesController().q(this.c1, str, new rxa(this, (byte) 0));
    }

    public final int C1(un9 un9Var) {
        if (un9Var == this.S) {
            return 8;
        }
        if (un9Var == this.T) {
            return 9;
        }
        for (s0b s0bVar : this.b2.values()) {
            if (s0bVar.c == un9Var) {
                return s0bVar.a;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D() {
        AnimatorSet animatorSet;
        if (!this.Z0) {
            return false;
        }
        boolean z = this.b1;
        pza[] pzaVarArr = this.b0;
        if (!z) {
            if (Math.abs(pzaVarArr[1].getTranslationX()) < 1.0f) {
                pzaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.a1 ? -1 : 1));
                pzaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.Y0;
                if (animatorSet != null) {
                }
                this.Z0 = false;
            }
            Z0(getTabProgress());
            return this.Z0;
        }
        if (Math.abs(pzaVarArr[0].getTranslationX()) < 1.0f) {
            pzaVarArr[0].setTranslationX(0.0f);
            pzaVarArr[1].setTranslationX(pzaVarArr[0].getMeasuredWidth() * (this.a1 ? 1 : -1));
            animatorSet = this.Y0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Y0 = null;
            }
            this.Z0 = false;
        }
        Z0(getTabProgress());
        return this.Z0;
    }

    public final void D0(TL_stories.StoryItem storyItem, hob hobVar) {
        getStoriesController().b(hobVar.a, this.c1, storyItem);
        an.i3(new oma((Object) this, (Object) hobVar, (byte) 12), 100L);
    }

    public final void D1(boolean z) {
        pza[] pzaVarArr;
        pza[] pzaVarArr2;
        t7 t7Var;
        io9 io9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        io9 io9Var2;
        int i;
        byte b;
        int i3;
        boolean z5;
        io9 io9Var3;
        int i4;
        int i5;
        boolean z6;
        io9 io9Var4;
        w();
        vxa vxaVar = this.O;
        if (vxaVar != null) {
            vxaVar.j();
        }
        int i6 = 0;
        while (true) {
            pzaVarArr = this.b0;
            if (i6 >= pzaVarArr.length) {
                break;
            }
            pzaVarArr[i6].h.I0();
            i6++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pzaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = an.M(O0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        un9 adapter = pzaVarArr[z ? 1 : 0].h.getAdapter();
        un9 un9Var = this.S;
        c76 c76Var = this.R;
        if (adapter == un9Var) {
            c76Var.h(null);
        }
        boolean z7 = this.M0;
        o3b o3bVar = this.f;
        jza jzaVar = this.s1;
        a aVar = this.e;
        c0b c0bVar = this.y;
        t7 t7Var2 = this.e0;
        int i7 = 100;
        if (z7 && this.L0) {
            pza pzaVar = pzaVarArr[z ? 1 : 0];
            if (pzaVar.f == null) {
                pzaVar.f = new io9();
            }
            pza pzaVar2 = pzaVarArr[z ? 1 : 0];
            io9 io9Var5 = pzaVar2.f;
            f0b f0bVar = this.L;
            nza nzaVar = this.a0;
            qza qzaVar = this.V;
            qza qzaVar2 = this.W;
            qza qzaVar3 = this.U;
            if (z) {
                int i8 = pzaVar2.y;
                if (i8 != 0) {
                    io9Var4 = io9Var5;
                    if (i8 != 2 && i8 != 5 && i8 != 6 && (i8 != 7 || jzaVar.f0())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i9 = pzaVarArr[z ? 1 : 0].y;
                        if (i9 == 1) {
                            if (qzaVar3 != null) {
                                qzaVar3.G(obj, false);
                                if (adapter != qzaVar3) {
                                    j1(adapter);
                                    pzaVarArr[z ? 1 : 0].h.setAdapter(qzaVar3);
                                }
                            }
                        } else if (i9 == 3) {
                            if (qzaVar2 != null) {
                                qzaVar2.G(obj, false);
                                if (adapter != qzaVar2) {
                                    j1(adapter);
                                    pzaVarArr[z ? 1 : 0].h.setAdapter(qzaVar2);
                                }
                            }
                        } else if (i9 == 4) {
                            if (qzaVar != null) {
                                qzaVar.G(obj, false);
                                if (adapter != qzaVar) {
                                    j1(adapter);
                                    pzaVarArr[z ? 1 : 0].h.setAdapter(qzaVar);
                                }
                            }
                        } else if (i9 == 7) {
                            if (nzaVar != null) {
                                nzaVar.F(obj, false);
                                if (adapter != nzaVar) {
                                    j1(adapter);
                                    pzaVarArr[z ? 1 : 0].h.setAdapter(nzaVar);
                                }
                            }
                        } else if (i9 == 11) {
                            if (f0bVar != null) {
                                f0bVar.E(this.N0, obj);
                                if (adapter != f0bVar) {
                                    j1(adapter);
                                    pzaVarArr[z ? 1 : 0].h.setAdapter(f0bVar);
                                }
                            }
                        } else if (i9 == 15 && c0bVar != null && adapter != c0bVar) {
                            j1(adapter);
                            cya cyaVar = pzaVarArr[z ? 1 : 0].h;
                            c0bVar.r = cyaVar;
                            cyaVar.setAdapter(c0bVar);
                        }
                    }
                }
                this.M0 = false;
                oya oyaVar = this.A0;
                if (oyaVar != null) {
                    oyaVar.g(false);
                }
                this.L0 = false;
                D1(true);
                return;
            }
            io9Var4 = io9Var5;
            if (pzaVar2.h != null) {
                int i10 = pzaVar2.y;
                if (i10 == 1) {
                    if (adapter != qzaVar3) {
                        j1(adapter);
                        pzaVarArr[z ? 1 : 0].h.setAdapter(qzaVar3);
                    }
                    qzaVar3.f();
                } else if (i10 == 3) {
                    if (adapter != qzaVar2) {
                        j1(adapter);
                        pzaVarArr[z ? 1 : 0].h.setAdapter(qzaVar2);
                    }
                    qzaVar2.f();
                } else if (i10 == 4) {
                    if (adapter != qzaVar) {
                        j1(adapter);
                        pzaVarArr[z ? 1 : 0].h.setAdapter(qzaVar);
                    }
                    qzaVar.f();
                } else if (i10 == 7) {
                    if (adapter != nzaVar) {
                        j1(adapter);
                        pzaVarArr[z ? 1 : 0].h.setAdapter(nzaVar);
                    }
                    nzaVar.f();
                } else if (i10 == 11) {
                    if (adapter != f0bVar) {
                        j1(adapter);
                        pzaVarArr[z ? 1 : 0].h.setAdapter(f0bVar);
                    }
                    f0bVar.f();
                }
            }
            pzaVarArr2 = pzaVarArr;
            t7Var = t7Var2;
            io9Var3 = io9Var4;
            b = 4;
            z4 = false;
            z5 = false;
            i3 = 8;
        } else {
            pza pzaVar3 = pzaVarArr[z ? 1 : 0];
            if (pzaVar3.e == null) {
                pzaVar3.e = new io9();
            }
            pza pzaVar4 = pzaVarArr[z ? 1 : 0];
            io9 io9Var6 = pzaVar4.e;
            pzaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i11 = pzaVarArr[z ? 1 : 0].y;
            if (i11 == 8 || z0(i11)) {
                layoutParams.topMargin = an.M(O0());
            }
            cya cyaVar2 = pzaVarArr[z ? 1 : 0].h;
            int paddingLeft = cyaVar2.getPaddingLeft();
            pza pzaVar5 = pzaVarArr[z ? 1 : 0];
            pzaVarArr2 = pzaVarArr;
            cya cyaVar3 = pzaVar5.h;
            int U = U(pzaVar5.y);
            cyaVar3.k3 = U;
            int paddingRight = pzaVarArr2[z ? 1 : 0].h.getPaddingRight();
            cya cyaVar4 = pzaVarArr2[z ? 1 : 0].h;
            int T = T(y0());
            cyaVar4.l3 = T;
            cyaVar2.setPadding(paddingLeft, U, paddingRight, T);
            int i12 = pzaVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            un9 un9Var2 = this.s;
            iza izaVar = this.I;
            e0b e0bVar = this.K;
            View view = this.N;
            bza bzaVar = this.M;
            t7Var = t7Var2;
            i0b[] i0bVarArr = this.i1;
            if (i12 == 0) {
                un9 un9Var3 = this.n;
                if (adapter != un9Var3) {
                    j1(adapter);
                    pzaVarArr2[z ? 1 : 0].h.setAdapter(un9Var3);
                }
                int i13 = -an.M(1.0f);
                layoutParams.rightMargin = i13;
                layoutParams.leftMargin = i13;
                i0b i0bVar = i0bVarArr[0];
                boolean z8 = i0bVar.h && !i0bVar.e.isEmpty();
                i7 = iArr[0];
                pzaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                io9Var = i0bVarArr[0].t;
                z4 = z8;
                z2 = false;
            } else {
                if (i12 == 1) {
                    i0b i0bVar2 = i0bVarArr[1];
                    z3 = i0bVar2.h && !i0bVar2.e.isEmpty();
                    if (adapter != un9Var2) {
                        j1(adapter);
                        pzaVarArr2[z ? 1 : 0].h.setAdapter(un9Var2);
                    }
                } else if (i12 == 2) {
                    i0b i0bVar3 = i0bVarArr[2];
                    z3 = i0bVar3.h && !i0bVar3.e.isEmpty();
                    un9 un9Var4 = this.w;
                    if (adapter != un9Var4) {
                        j1(adapter);
                        pzaVarArr2[z ? 1 : 0].h.setAdapter(un9Var4);
                    }
                } else {
                    if (i12 == 3) {
                        un9 un9Var5 = this.r;
                        if (adapter != un9Var5) {
                            j1(adapter);
                            pzaVarArr2[z ? 1 : 0].h.setAdapter(un9Var5);
                        }
                    } else if (i12 == 4) {
                        i0b i0bVar4 = i0bVarArr[4];
                        z3 = i0bVar4.h && !i0bVar4.e.isEmpty();
                        un9 un9Var6 = this.x;
                        if (adapter != un9Var6) {
                            j1(adapter);
                            pzaVarArr2[z ? 1 : 0].h.setAdapter(un9Var6);
                        }
                    } else {
                        if (i12 == 5) {
                            un9 un9Var7 = this.H;
                            if (adapter != un9Var7) {
                                j1(adapter);
                                pzaVarArr2[z ? 1 : 0].h.setAdapter(un9Var7);
                            }
                        } else if (i12 == 15) {
                            if (adapter != c0bVar) {
                                j1(adapter);
                                cya cyaVar5 = pzaVarArr2[z ? 1 : 0].h;
                                c0bVar.r = cyaVar5;
                                cyaVar5.setAdapter(c0bVar);
                            }
                        } else if (i12 == 6) {
                            if (adapter != izaVar) {
                                j1(adapter);
                                pzaVarArr2[z ? 1 : 0].h.setAdapter(izaVar);
                            }
                        } else if (i12 == 7) {
                            un9 un9Var8 = this.Q;
                            if (adapter != un9Var8) {
                                j1(adapter);
                                pzaVarArr2[z ? 1 : 0].h.setAdapter(un9Var8);
                            }
                        } else if (m0(i12)) {
                            un9 B1 = B1(pzaVarArr2[z ? 1 : 0].y);
                            if (adapter != B1) {
                                j1(adapter);
                                pzaVarArr2[z ? 1 : 0].h.setAdapter(B1);
                                pzaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            pza pzaVar6 = pzaVarArr2[z ? 1 : 0];
                            if (pzaVar6.y != 9) {
                                c76Var.h(pzaVar6.h);
                            }
                            i7 = iArr[1];
                        } else {
                            int i14 = pzaVarArr2[z ? 1 : 0].y;
                            if (i14 == 10) {
                                un9 un9Var9 = this.J;
                                if (adapter != un9Var9) {
                                    j1(adapter);
                                    pzaVarArr2[z ? 1 : 0].h.setAdapter(un9Var9);
                                }
                            } else if (i14 == 11) {
                                if (adapter != e0bVar) {
                                    j1(adapter);
                                    pzaVarArr2[z ? 1 : 0].h.setAdapter(e0bVar);
                                    c76 c76Var2 = e0bVar.w;
                                    cya cyaVar6 = pzaVarArr2[z ? 1 : 0].h;
                                    e0bVar.s = cyaVar6;
                                    c76Var2.h(cyaVar6);
                                }
                                io9Var = e0bVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i14 == 12) {
                                if (adapter != null) {
                                    j1(adapter);
                                    pzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (bzaVar.getParent() != pzaVarArr2[z ? 1 : 0]) {
                                    an.F2(bzaVar);
                                    pzaVarArr2[z ? 1 : 0].addView(bzaVar, hyg.d(-1, -1.0f, q28.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    q1(an.M(56.0f) + this.S1, bzaVar);
                                }
                            } else if (i14 == 13) {
                                if (adapter != null) {
                                    j1(adapter);
                                    pzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != pzaVarArr2[z ? 1 : 0]) {
                                    an.F2(view);
                                    pzaVarArr2[z ? 1 : 0].addView(view);
                                    q1(this.S1, view);
                                }
                            } else if (i14 == 14) {
                                if (adapter != null) {
                                    j1(adapter);
                                    pzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (vxaVar != null && vxaVar.getParent() != pzaVarArr2[z ? 1 : 0]) {
                                    an.F2(vxaVar);
                                    pzaVarArr2[z ? 1 : 0].addView(vxaVar);
                                    pzaVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        io9Var = io9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    io9Var = io9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                io9Var = io9Var6;
                z2 = true;
            }
            N1(pzaVarArr2[z ? 1 : 0]);
            if (z2) {
                pzaVarArr2[z ? 1 : 0].h.setSections(false);
                io9Var2 = io9Var;
            } else {
                cya cyaVar7 = pzaVarArr2[z ? 1 : 0].h;
                cyaVar7.getClass();
                io9Var2 = io9Var;
                hrd.l(cyaVar7, 20, fqd.c6, cyaVar7.r2);
                cyaVar7.X2 = false;
                cyaVar7.L2 = null;
                cyaVar7.M2 = null;
                cyaVar7.P2 = 0.0f;
                cyaVar7.Q2 = null;
                cyaVar7.R2 = null;
                cyaVar7.N2 = null;
                bn9 bn9Var = cyaVar7.K2;
                if (bn9Var != null) {
                    cyaVar7.v0(bn9Var);
                    cyaVar7.K2 = null;
                }
                rm0 rm0Var = cyaVar7.V2;
                if (rm0Var != null) {
                    cyaVar7.v0(rm0Var);
                    cyaVar7.V2 = null;
                }
            }
            M1(pzaVarArr2[z ? 1 : 0]);
            pza pzaVar7 = pzaVarArr2[z ? 1 : 0];
            int i15 = pzaVar7.y;
            cya cyaVar8 = pzaVar7.h;
            if (i15 == 11) {
                cyaVar8.setItemAnimator(pzaVar7.d);
            } else {
                cyaVar8.setItemAnimator(null);
                if (e0bVar != null && pzaVarArr2[z ? 1 : 0].h == e0bVar.s) {
                    c76 c76Var3 = e0bVar.w;
                    e0bVar.s = null;
                    c76Var3.h(null);
                }
            }
            if (bzaVar != null && pzaVarArr2[z ? 1 : 0].y != 12 && bzaVar.getParent() == pzaVarArr2[z ? 1 : 0]) {
                bzaVar.a.onRemoveFromParent();
                pzaVarArr2[z ? 1 : 0].removeView(bzaVar);
            }
            if (view != null && pzaVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                pza pzaVar8 = pzaVarArr2[z ? 1 : 0];
                if (parent == pzaVar8) {
                    pzaVar8.removeView(view);
                }
            }
            if (vxaVar != null && pzaVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = vxaVar.getParent();
                pza pzaVar9 = pzaVarArr2[z ? 1 : 0];
                if (parent2 == pzaVar9) {
                    pzaVar9.removeView(vxaVar);
                }
            }
            int i16 = pzaVarArr2[z ? 1 : 0].y;
            if (i16 != 0 && i16 != 11 && !m0(i16) && (i4 = pzaVarArr2[z ? 1 : 0].y) != 2 && i4 != 5 && i4 != 6 && ((i4 != 7 || jzaVar.f0()) && (i5 = pzaVarArr2[z ? 1 : 0].y) != 10 && i5 != 13 && i5 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (!(o3bVar != null ? o3bVar.Q : aVar.r0)) {
                            if (q()) {
                                this.o0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                setSearchItemVisibility(y0() ? 8 : 4);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.f0 = W(f);
                            P1(1.0f - f);
                            z6 = false;
                        }
                    }
                    z6 = false;
                    this.o0 = (byte) 0;
                    this.f0 = 1.0f;
                } else {
                    z6 = false;
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (q()) {
                            this.o0 = (byte) 0;
                            this.f0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            setSearchItemVisibility(y0() ? 8 : 4);
                            this.f0 = 0.0f;
                        }
                    }
                }
                L1(z6);
            } else if (z) {
                this.o0 = (byte) 2;
            } else {
                this.o0 = (byte) 0;
                if (t7Var != null) {
                    setSearchItemVisibility((y0() || this.M0) ? 8 : 4);
                }
            }
            int i17 = pzaVarArr2[z ? 1 : 0].y;
            if (i17 == 6) {
                if (!izaVar.e && !izaVar.h && izaVar.d.isEmpty()) {
                    izaVar.E(0L);
                }
            } else if (i17 != 7) {
                if (m0(i17)) {
                    q0b B12 = B1(pzaVarArr2[z ? 1 : 0].y);
                    if (B12 != null) {
                        gob gobVar = B12.s;
                        B12.Q();
                        pzaVarArr2[z ? 1 : 0].r.e(gobVar != null && (gobVar.k() || (f0() && gobVar.g() > 0)), z);
                        z4 = (gobVar == null || gobVar.g() <= 0 || w0()) ? false : true;
                    }
                } else {
                    int i18 = pzaVarArr2[z ? 1 : 0].y;
                    if (i18 != 10 && i18 != 11 && i18 != 12 && i18 != 13 && i18 != 14) {
                        if (i18 == 15) {
                            i18 = 8;
                        }
                        i0b i0bVar5 = i0bVarArr[i18];
                        if (!i0bVar5.g && !i0bVar5.i[0] && i0bVar5.a.isEmpty()) {
                            i0bVarArr[i18].g = true;
                            un9Var2.f();
                            if (i18 == 0) {
                                byte b2 = i0bVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i, this.d, 1, eVar.getClassGuid(), i0bVarArr[i].p, null, null);
                            }
                            i = i18;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i, this.d, 1, eVar2.getClassGuid(), i0bVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i19 = pzaVarArr2[z ? 1 : 0].y;
            if (i19 == 8 || z0(i19)) {
                b = 4;
                pza pzaVar10 = pzaVarArr2[z ? 1 : 0];
                mya myaVar = pzaVar10.r;
                boolean z0 = z0(pzaVar10.y);
                int y1 = y1(pzaVarArr2[z ? 1 : 0].y);
                vg0 vg0Var = myaVar.b;
                y71 y71Var = myaVar.f;
                vg0Var.setVisibility((z0 || x0() || o0()) ? 8 : 0);
                if (z0) {
                    y71Var.setVisibility(0);
                    y71Var.h(oo6.M0(2131744258, null), false);
                    i3 = 8;
                } else if (x0()) {
                    i3 = 8;
                    y71Var.setVisibility(8);
                } else {
                    i3 = 8;
                    myaVar.setStickerType(11);
                    y71Var.setVisibility(!w0() ? 0 : 8);
                    y71Var.h(g(), false);
                }
                y7b y7bVar = myaVar.d;
                if (z0) {
                    y7bVar.setText(oo6.M0(2131744236, null));
                    myaVar.e.setText(oo6.M0(2131744237, null));
                } else {
                    y7bVar.setText(oo6.M0(!w0() ? y0() ? 2131747745 : 2131747716 : 2131747773, null));
                    myaVar.e.setText(y0() ? oo6.M0(2131747717, null) : "");
                }
                y71Var.setOnClickListener(new w99(this, z0, y1, (byte) 1));
            } else {
                pza pzaVar11 = pzaVarArr2[z ? 1 : 0];
                if (pzaVar11.y == 9) {
                    if (x0()) {
                        pzaVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        pzaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        pzaVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        pzaVarArr2[z ? 1 : 0].r.setStickerType(11);
                        pzaVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        pzaVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    pzaVarArr2[z ? 1 : 0].r.d.setText(oo6.M0(2131747815, null));
                    pzaVarArr2[z ? 1 : 0].r.e.setText(y0() ? oo6.M0(2131747816, null) : "");
                    b = 4;
                    pzaVarArr2[z ? 1 : 0].r.f.setOnClickListener(new xwa(this, b));
                    i3 = 8;
                } else {
                    b = 4;
                    pzaVar11.r.b.setVisibility(0);
                    pzaVarArr2[z ? 1 : 0].r.setStickerType(1);
                    pzaVarArr2[z ? 1 : 0].r.d.setText(oo6.M0(2131747736, null));
                    pzaVarArr2[z ? 1 : 0].r.e.setText(oo6.M0(2131745369, null));
                    i3 = 8;
                    pzaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            }
            z5 = false;
            pzaVarArr2[z ? 1 : 0].h.setVisibility(0);
            io9Var3 = io9Var2;
        }
        int i20 = i7;
        pza pzaVar12 = pzaVarArr2[z ? 1 : 0];
        pzaVar12.b = z4;
        H1(pzaVar12, z5);
        pzaVarArr2[z ? 1 : 0].s.x1(i20);
        pzaVarArr2[z ? 1 : 0].h.e0();
        if (io9Var3 != null) {
            pzaVarArr2[z ? 1 : 0].h.setRecycledViewPool(io9Var3);
        }
        if (this.o0 == 2) {
            if (o3bVar != null ? o3bVar.Q : aVar.r0) {
                this.q0 = true;
                if (o3bVar != null) {
                    o3bVar.y(true);
                } else {
                    aVar.t(true);
                }
                this.o0 = (byte) 0;
                this.f0 = 0.0f;
                if (t7Var != null) {
                    setSearchItemVisibility(y0() ? i3 : b);
                }
                L1(false);
            }
        }
    }

    public final boolean E(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.r1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.S0;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.T0 = 0;
        P0(sparseArrayArr[0]);
        uxa uxaVar = this.N;
        if (uxaVar != null) {
            uxaVar.h();
            uxaVar.j();
        }
        r1(false);
        O1(z);
        e0b e0bVar = this.K;
        if (e0bVar != null) {
            e0bVar.x.clear();
        }
        return true;
    }

    public final /* synthetic */ void E0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.c1, str, new qt9(this, storyItem, (byte) 11));
    }

    public final void E1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.x1) {
            return;
        }
        if (c8Var2.getCheckView().a.q || !c8Var.getCheckView().a.q) {
            c8Var.setChecked(!c8Var.getCheckView().a.q);
            runnable.run();
        } else {
            float f = -this.h1;
            this.h1 = f;
            an.F3(f, c8Var, null);
        }
    }

    public final t7 F(Context context, int i, int i3, String str) {
        t7 t7Var;
        o3b o3bVar = this.f;
        if (o3bVar != null) {
            t7Var = o3bVar.B().a(i, i3);
        } else {
            int i4 = fqd.t8;
            int d0 = d0(i4);
            int i5 = fqd.s8;
            t7 t7Var2 = new t7(context, null, d0, d0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(t7Var2, new LinearLayout.LayoutParams(an.M(54.0f), -1));
            this.E0.add(t7Var2);
            ti9 iconView = t7Var2.getIconView();
            bqd bqdVar = this.u1;
            if (iconView != null) {
                hrd.s(t7Var2.getIconView(), i5, bqdVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                drd M = hrd.M(i4);
                t7Var2.setBackground(background);
                hrd.j(t7Var2, background, null, M, bqdVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void F0(HashSet hashSet, TL_stories.StoryItem storyItem, w66 w66Var, hob hobVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(hobVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(hobVar.a, j, storyItem);
            a0 = oo6.a0(null, null, 2131744184, hobVar.b);
        } else {
            nob storiesController = getStoriesController();
            int i = hobVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = oo6.a0(null, null, 2131743944, hobVar.b);
        }
        w51.b0(this.k1).Q(R.raw.contact_check, 36, an.X2(a0)).j();
        w66Var.v();
    }

    public final void F1() {
        if (this.f == null) {
            try {
                int d0 = d0(fqd.s8);
                int d02 = d0(fqd.t8);
                if (d0 == this.g2 && d02 == this.h2) {
                    return;
                }
                this.g2 = d0;
                this.h2 = d02;
                t7[] t7VarArr = {this.l0, this.k0, this.m0, this.n0, this.c0};
                for (int i = 0; i < 5; i++) {
                    t7 t7Var = t7VarArr[i];
                    if (t7Var != null) {
                        t7Var.setIconColor(d0);
                        if (t7Var.getBackground() != null) {
                            fqd.G1(t7Var.getBackground(), d02, true);
                        }
                    }
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    public final /* synthetic */ void G0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.c1, storyItem);
    }

    public final void G1() {
        cya cyaVar;
        int i = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i >= pzaVarArr.length) {
                n0b n0bVar = this.n;
                if (n0bVar != null) {
                    n0bVar.f();
                }
                g0b g0bVar = this.s;
                if (g0bVar != null) {
                    g0bVar.f();
                }
                g0b g0bVar2 = this.w;
                if (g0bVar2 != null) {
                    g0bVar2.f();
                }
                h0b h0bVar = this.r;
                if (h0bVar != null) {
                    h0bVar.X(false);
                }
                g0b g0bVar3 = this.x;
                if (g0bVar3 != null) {
                    g0bVar3.f();
                }
                c0b c0bVar = this.y;
                if (c0bVar != null) {
                    c0bVar.f();
                }
                kza kzaVar = this.H;
                if (kzaVar != null) {
                    kzaVar.f();
                }
                dza dzaVar = this.S;
                if (dzaVar != null) {
                    dzaVar.f();
                }
                Iterator it = this.b2.values().iterator();
                while (it.hasNext()) {
                    ((s0b) it.next()).c.f();
                }
                return;
            }
            pza pzaVar = pzaVarArr[i];
            if (pzaVar != null && (cyaVar = pzaVar.h) != null && cyaVar.g0()) {
                post(new ywa(this, (byte) 13));
                return;
            }
            i++;
        }
    }

    public final qya H(Context context) {
        qya qyaVar = new qya(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            qyaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        qyaVar.f0 = (short) 320;
        int i3 = fqd.oi;
        int i4 = fqd.ni;
        qyaVar.P = i3;
        qyaVar.Q = i4;
        qyaVar.updateColors();
        qyaVar.setUseMinimalWidth(true);
        qyaVar.setDelegate(new rya(this));
        return qyaVar;
    }

    public final void H0(int i, TL_stories.StoryItem storyItem, String str) {
        q79 q79Var = new q79((Object) this, i, (Object) storyItem, (byte) 12);
        nob storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.c1, arrayList);
        w51.b0(this.k1).K(R.raw.chats_archived, an.X2(oo6.G(1, "StoryRemovedFromAlbumTitle", str)), oo6.M0(2131743334, null), q79Var).j();
    }

    public final void H1(pza pzaVar, boolean z) {
        boolean z2 = pzaVar.b && this.a && !pzaVar.e();
        wm9 fastScroll = pzaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = pzaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            pzaVar.c.cancel();
        }
        if (!z) {
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setVisibility(z2 ? 0 : 8);
            fastScroll.setTag(z2 ? 1 : null);
            fastScroll.setAlpha(1.0f);
            fastScroll.setScaleX(1.0f);
            fastScroll.setScaleY(1.0f);
            return;
        }
        Property property = View.ALPHA;
        if (!z2) {
            if (fastScroll.getTag() != null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<wm9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new op4(fastScroll));
                pzaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.animate().setListener(null).cancel();
                fastScroll.setTag(null);
                return;
            }
            return;
        }
        if (fastScroll.getTag() == null) {
            fastScroll.animate().setListener(null).cancel();
            if (fastScroll.getVisibility() != 0) {
                fastScroll.setVisibility(0);
                fastScroll.setAlpha(0.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<wm9, Float>) property, fastScroll.getAlpha(), 1.0f);
            pzaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public boolean I() {
        return this instanceof rq5;
    }

    public final /* synthetic */ void I0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        w51.b0(this.k1).G(R.raw.chats_archived, 5000, oo6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void I1() {
        t7 t7Var = this.k0;
        if (t7Var != null) {
            boolean z = this.k1.getMessagesController().I2(this.c1) || g0();
            t7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (t7Var.getBackground() != null) {
                    t7Var.setBackground(null);
                }
            } else if (t7Var.getBackground() == null) {
                int i = fqd.t8;
                f3a d0 = fqd.d0(d0(i), 5, -1);
                drd M = hrd.M(i);
                t7Var.setBackground(d0);
                hrd.j(t7Var, d0, null, M, this.u1);
            }
        }
    }

    public final void J() {
        vxa vxaVar = this.O;
        if (vxaVar != null && vxaVar.h()) {
            la9 currentPage = vxaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            vxaVar.m(false, false);
        }
        yxa yxaVar = this.P;
        if (yxaVar == null || !yxaVar.f) {
            return;
        }
        w1(false);
    }

    public final /* synthetic */ void J0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void J1() {
        vxa vxaVar = this.O;
        if (vxaVar != null) {
            int M = an.M(48.0f) + this.S1;
            bq3 bq3Var = this.G0;
            vxaVar.setPaddingTop(M + (bq3Var != null ? (int) bq3Var.c(an.M(7.0f)) : 0));
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        pza[] pzaVarArr = this.b0;
        motionEvent.offsetLocation(x - pzaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - pzaVarArr[0].getY()) - pzaVarArr[0].h.getFastScroll().getY());
        return pzaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(int i, long j) {
        cob A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        hob hobVar = (hob) A.h.remove(c);
        ugd ugdVar = new ugd();
        ugdVar.peer = wp7.w1(i3).n1(A.b);
        ugdVar.album_id = hobVar.a;
        ConnectionsManager.getInstance(i3).sendRequest(ugdVar, null);
        A.g(true);
    }

    public final boolean L(int i) {
        i0b[] i0bVarArr = this.j1.n;
        if (i0bVarArr == null) {
            return false;
        }
        i0b[] i0bVarArr2 = this.i1;
        if (i == 0) {
            i0b i0bVar = i0bVarArr2[i];
            if (!i0bVar.h) {
                int[] iArr = i0bVar.f;
                int[] iArr2 = i0bVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = i0bVarArr2[i].f;
            int[] iArr4 = i0bVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        i0bVarArr2[i].a.addAll(i0bVarArr[i].a);
        i0bVarArr2[i].c.addAll(i0bVarArr[i].c);
        for (Map.Entry entry : i0bVarArr[i].d.entrySet()) {
            i0bVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            i0bVarArr2[i].b[i3] = i0bVarArr[i].b[i3].clone();
            i0b i0bVar2 = i0bVarArr2[i];
            int[] iArr5 = i0bVar2.j;
            i0b i0bVar3 = i0bVarArr[i];
            iArr5[i3] = i0bVar3.j[i3];
            i0bVar2.i[i3] = i0bVar3.i[i3];
        }
        i0bVarArr2[i].e.addAll(i0bVarArr[i].e);
        return !i0bVarArr[i].a.isEmpty();
    }

    public final void L0(int i, String str, long j) {
        cob A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((hob) A.h.get(c)).b = str;
        vhd vhdVar = new vhd();
        vhdVar.peer = wp7.w1(i3).n1(A.b);
        vhdVar.album_id = i;
        vhdVar.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(vhdVar, null);
        A.g(true);
    }

    public final void L1(boolean z) {
        vxa vxaVar;
        yxa yxaVar;
        B(true, true);
        ti9 ti9Var = this.j0;
        if (ti9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((vxaVar = this.O) == null || !vxaVar.h()) && ((yxaVar = this.P) == null || !yxaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        ti9Var.setAlpha(f);
        if (z) {
            m(V(1.0f) > 0.5f);
        } else if (this.o0 == 2) {
            m(this.g0 > 0.1f);
        } else {
            m(this.f0 < 0.1f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v4 */
    public final boolean M(int i, sza szaVar) {
        final ?? r14;
        sza szaVar2;
        sza szaVar3;
        gob gobVar;
        TLRPC.Chat O0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        uxa uxaVar;
        ?? r10;
        uxa uxaVar2;
        String str;
        c8 c8Var;
        boolean z;
        sza szaVar4;
        c8 c8Var2;
        c8 c8Var3;
        s0b A1;
        boolean m0 = m0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        wp7 w1 = wp7.w1(currentAccount);
        long j = this.c1;
        TLRPC.User b2 = w1.b2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b = 3;
        byte b3 = 2;
        final byte b4 = 0;
        if (z0(i) && h && (A1 = A1(i)) != null) {
            int i3 = A1.b;
            szaVar.a2(R.drawable.menu_add_stories, new cxa(this, i3, b4), oo6.M0(2131744251, null), false, true);
            h(szaVar, eVar, this.c1, i3);
            szaVar.a2(R.drawable.tabs_reorder, new cxa(this, i3, b3), oo6.M0(2131744243, null), false, true);
            szaVar.a2(R.drawable.msg_delete, new cxa(this, i3, b), oo6.M0(2131744249, null), true, true);
            szaVar.z0();
            i(szaVar);
            return true;
        }
        byte b5 = 5;
        byte b6 = 11;
        byte b7 = 8;
        if (i == 14) {
            vxa vxaVar = this.O;
            if (vxaVar != null) {
                la9 currentPage = vxaVar.getCurrentPage();
                kfb kfbVar = currentPage == null ? null : currentPage.e;
                if (kfbVar != null) {
                    long j3 = vxaVar.c;
                    int i4 = vxaVar.b;
                    boolean w = j3 == aee.h(i4).e() ? true : j3 >= 0 ? false : xg2.w(5, wp7.w1(i4).O0(Long.valueOf(-j3)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (kfbVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = szaVar.a2(R.drawable.menu_sort_value, new oma(kfbVar, runnableArr, b6), oo6.M0(2131750075, null), false, false);
                        z = true;
                    }
                    if (vxaVar.b()) {
                        szaVar.a2(R.drawable.menu_folder_add, new ywa(this, b6), oo6.M0(2131749976, str), false, true);
                        z = true;
                    }
                    if (vxaVar.e.h()) {
                        if (!kfbVar.i().isEmpty() || currentPage.d) {
                            szaVar.a2(R.drawable.tabs_reorder, new ywa(this, (byte) 12), oo6.M0(2131749910, str), false, true);
                            szaVar4 = szaVar;
                        } else {
                            szaVar4 = szaVar;
                        }
                        z = true;
                    } else {
                        szaVar4 = szaVar;
                    }
                    if (z) {
                        szaVar4.z0();
                    }
                    c8 D0 = szaVar4.D0(oo6.M0(2131750073, str));
                    c8 D02 = szaVar4.D0(oo6.M0(2131750077, str));
                    c8 D03 = szaVar4.D0(oo6.M0(2131750072, str));
                    c8 D04 = szaVar4.D0(oo6.M0(2131750074, str));
                    if (w) {
                        szaVar4.z0();
                        c8 D05 = szaVar4.D0(oo6.M0(2131750079, str));
                        c8Var3 = szaVar4.D0(oo6.M0(2131750078, str));
                        c8Var2 = D05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    kfb kfbVar2 = kfbVar;
                    jja jjaVar = new jja(c8Var, kfbVar2, D0, D02, D03, D04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = jjaVar;
                    jjaVar.run();
                    pa9.l(D0, kfbVar2, runnableArr[0], 1);
                    pa9.l(D02, kfbVar2, runnableArr[0], 2);
                    pa9.l(D03, kfbVar2, runnableArr[0], 4);
                    pa9.l(D04, kfbVar2, runnableArr[0], 8);
                    if (w) {
                        pa9.l(c8Var4, kfbVar2, runnableArr[0], 256);
                        pa9.l(c8Var5, kfbVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || b2 == null || !b2.bot || !b2.bot_has_main_app || !b2.bot_can_edit || (uxaVar = this.N) == null) {
            if (i == 11) {
                szaVar.a2(R.drawable.msg_discussion, new ywa(this, b7), oo6.M0(2131745426, null), false, true);
                szaVar.z0();
                szaVar.a2(R.drawable.msg_home, new ywa(this, (byte) 9), oo6.M0(2131754383, null), false, true);
                szaVar.a2(R.drawable.msg_delete, new ywa(this, (byte) 10), oo6.M0(2131751513, null), false, true);
                return true;
            }
            if ((i == 8 || z0(i)) && h) {
                r14 = 1;
                szaVar2 = szaVar;
                szaVar2.a2(R.drawable.menu_album_add, new ywa(this, (byte) 2), oo6.M0(2131744260, null), false, true);
                szaVar2.z0();
            } else {
                szaVar2 = szaVar;
                r14 = 1;
            }
            i(szaVar2);
            if (cm3.B(j)) {
                return r14;
            }
            if (b2 != null && b2.bot) {
                return r14;
            }
            szaVar2.a2(R.drawable.msg_calendar2, new cxa(this, i, r14), oo6.M0(2131752585, null), false, true);
            if (this.W0 == null || y0() || (O0 = wp7.w1(currentAccount).O0(Long.valueOf(this.W0.id))) == null || (tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                szaVar3 = szaVar;
            } else {
                szaVar3 = szaVar;
                szaVar3.a2(R.drawable.msg_archive, new ywa(this, (byte) 3), oo6.M0(2131747375, null), false, true);
            }
            i0b[] i0bVarArr = this.i1;
            if (!m0) {
                i0b i0bVar = i0bVarArr[0];
                if (!i0bVar.s || !i0bVar.r) {
                    boolean[] zArr = i0bVar.i;
                    if (zArr[0] && zArr[r14] && i0bVar.l) {
                        return r14;
                    }
                }
            }
            szaVar3.z0();
            final c8 D06 = szaVar3.D0(oo6.M0(2131748292, null));
            final c8 D07 = szaVar3.D0(oo6.M0(2131748291, null));
            if (!m0) {
                byte b8 = i0bVarArr[0].q;
                D06.setChecked((b8 == 0 || b8 == r14) ? r14 : false);
                byte b9 = i0bVarArr[0].q;
                D07.setChecked((b9 == 0 || b9 == 2) ? r14 : false);
                D06.setOnClickListener(new View.OnClickListener(this) { // from class: exa
                    public final /* synthetic */ t0b b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = b4;
                        final c8 c8Var6 = D07;
                        final c8 c8Var7 = D06;
                        final t0b t0bVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                t0bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: ixa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b12 = b11;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        t0b t0bVar2 = t0bVar;
                                        switch (b12) {
                                            case 0:
                                                t0bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                t0bVar2.y();
                                                break;
                                            default:
                                                t0bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                t0bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                t0bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: ixa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        t0b t0bVar2 = t0bVar;
                                        switch (b122) {
                                            case 0:
                                                t0bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                t0bVar2.y();
                                                break;
                                            default:
                                                t0bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                t0bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                D07.setOnClickListener(new View.OnClickListener(this) { // from class: exa
                    public final /* synthetic */ t0b b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = r14;
                        final c8 c8Var6 = D06;
                        final c8 c8Var7 = D07;
                        final t0b t0bVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                t0bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: ixa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b11;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        t0b t0bVar2 = t0bVar;
                                        switch (b122) {
                                            case 0:
                                                t0bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                t0bVar2.y();
                                                break;
                                            default:
                                                t0bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                t0bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                t0bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: ixa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        t0b t0bVar2 = t0bVar;
                                        switch (b122) {
                                            case 0:
                                                t0bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                t0bVar2.y();
                                                break;
                                            default:
                                                t0bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                t0bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return r14;
            }
            final q0b B1 = B1(i);
            if (B1 != null && (gobVar = B1.s) != null) {
                D06.setChecked(gobVar.n);
                D07.setChecked(B1.s.o);
            }
            final byte b10 = 0;
            D06.setOnClickListener(new View.OnClickListener(this) { // from class: dxa
                public final /* synthetic */ t0b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b11 = b10;
                    final q0b q0bVar = B1;
                    final c8 c8Var6 = D07;
                    final c8 c8Var7 = D06;
                    t0b t0bVar = this.b;
                    switch (b11) {
                        case 0:
                            final byte b12 = 0;
                            t0bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: fxa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    gob gobVar2;
                                    gob gobVar3;
                                    byte b13 = b12;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    q0b q0bVar2 = q0bVar;
                                    switch (b13) {
                                        case 0:
                                            if (q0bVar2 != null && (gobVar2 = q0bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                gobVar2.n = z2;
                                                gobVar2.o = z3;
                                                gobVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (q0bVar2 != null && (gobVar3 = q0bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                gobVar3.n = z4;
                                                gobVar3.o = z5;
                                                gobVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 1;
                            t0bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: fxa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    gob gobVar2;
                                    gob gobVar3;
                                    byte b132 = b13;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    q0b q0bVar2 = q0bVar;
                                    switch (b132) {
                                        case 0:
                                            if (q0bVar2 != null && (gobVar2 = q0bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                gobVar2.n = z2;
                                                gobVar2.o = z3;
                                                gobVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (q0bVar2 != null && (gobVar3 = q0bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                gobVar3.n = z4;
                                                gobVar3.o = z5;
                                                gobVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            final byte b11 = 1;
            D07.setOnClickListener(new View.OnClickListener(this) { // from class: dxa
                public final /* synthetic */ t0b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b112 = b11;
                    final q0b q0bVar = B1;
                    final c8 c8Var6 = D06;
                    final c8 c8Var7 = D07;
                    t0b t0bVar = this.b;
                    switch (b112) {
                        case 0:
                            final byte b12 = 0;
                            t0bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: fxa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    gob gobVar2;
                                    gob gobVar3;
                                    byte b132 = b12;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    q0b q0bVar2 = q0bVar;
                                    switch (b132) {
                                        case 0:
                                            if (q0bVar2 != null && (gobVar2 = q0bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                gobVar2.n = z2;
                                                gobVar2.o = z3;
                                                gobVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (q0bVar2 != null && (gobVar3 = q0bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                gobVar3.n = z4;
                                                gobVar3.o = z5;
                                                gobVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 1;
                            t0bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: fxa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    gob gobVar2;
                                    gob gobVar3;
                                    byte b132 = b13;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    q0b q0bVar2 = q0bVar;
                                    switch (b132) {
                                        case 0:
                                            if (q0bVar2 != null && (gobVar2 = q0bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                gobVar2.n = z2;
                                                gobVar2.o = z3;
                                                gobVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (q0bVar2 != null && (gobVar3 = q0bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                gobVar3.n = z4;
                                                gobVar3.o = z5;
                                                gobVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            return r14;
        }
        int itemsCount = uxaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().r4.I2.f()) {
            uxaVar2 = uxaVar;
            r10 = 0;
            szaVar.a2(R.drawable.msg_addbot, new ywa(this, (byte) 4), oo6.M0(2131746281, null), false, true);
        } else {
            r10 = 0;
            uxaVar2 = uxaVar;
        }
        if (itemsCount > 1 && !uxaVar2.d()) {
            szaVar.a2(R.drawable.tabs_reorder, new ywa(this, b5), oo6.M0(2131746254, r10), false, true);
        }
        if (itemsCount > 0) {
            szaVar.a2(R.drawable.msg_select, new ywa(this, (byte) 6), oo6.M0(uxaVar2.d() ? 2131746252 : 2131746253, r10), false, true);
        }
        if (!TextUtils.isEmpty(uxaVar2.getCurrentLang())) {
            szaVar.a2(R.drawable.msg_delete, new ywa(this, (byte) 7), oo6.a0(r10, r10, 2131746255, o6e.G0(uxaVar2.getCurrentLang(), r10, r10)), true, true);
            return true;
        }
        return true;
    }

    public final void M0(boolean z) {
        long j = this.d;
        if (j != 0 || w0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i3 = i2[i];
            i0b[] i0bVarArr = this.i1;
            if (i0bVarArr[i3].h && !z) {
                return;
            }
            long j3 = this.c1;
            if (cm3.B(j3)) {
                return;
            }
            i0bVarArr[i3].h = false;
            w6d w6dVar = new w6d();
            byte b = 2;
            if (i3 == 0) {
                byte b2 = i0bVarArr[i3].q;
                if (b2 == 1) {
                    w6dVar.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                } else if (b2 == 2) {
                    w6dVar.filter = new TLRPC.TL_inputMessagesFilterVideo();
                } else {
                    w6dVar.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                }
            } else if (i3 == 1) {
                w6dVar.filter = new TLRPC.TL_inputMessagesFilterDocument();
            } else if (i3 == 2) {
                w6dVar.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
            } else {
                w6dVar.filter = new TLRPC.TL_inputMessagesFilterMusic();
            }
            w6dVar.limit = 100;
            e eVar = this.k1;
            w6dVar.peer = eVar.getMessagesController().n1(j3);
            if (j != 0 && eVar.getUserConfig().e() == j3) {
                w6dVar.saved_peer_id = eVar.getMessagesController().n1(j);
            }
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(w6dVar, new n07(this, i0bVarArr[i3].p, i3, b)), eVar.getClassGuid());
        }
    }

    public final void M1(pza pzaVar) {
        boolean h1 = pzaVar.h.h1();
        if (h1) {
            pzaVar.h.setSectionsDrawBackground(this.R1);
        }
        byte b = 15;
        pzaVar.setDrawPageBackground((!this.R1 || h1 || pzaVar.y == 15) ? false : true);
        if (pzaVar.y != 15) {
            pzaVar.setClipToOutline(false);
            pzaVar.setBackground(null);
            pzaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = pzaVar.S;
        if (drawable == null) {
            drawable = pzaVar.getBackground();
        }
        Drawable d = n29.d(drawable, this.k1.getCurrentAccount(), this.c1, fqd.I.o());
        if (this.R1) {
            pzaVar.setBackground(null);
            pzaVar.setClipToOutline(false);
            pzaVar.setWallpaper(d);
        } else {
            pzaVar.setWallpaper(null);
            pzaVar.setBackground(d);
            pzaVar.setOutlineProvider(new sk(b));
            pzaVar.setClipToOutline(true);
        }
    }

    public final void N(int i, pn9 pn9Var, boolean z) {
        tza tzaVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((vh6) pn9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    tzaVar = null;
                    break;
                } else {
                    if (K0 <= ((tza) arrayList.get(i3)).b) {
                        tzaVar = (tza) arrayList.get(i3);
                        break;
                    }
                    i3++;
                }
            }
            if (tzaVar == null) {
                tzaVar = (tza) w50.g(1, arrayList);
            }
            if (tzaVar != null) {
                B0(i, tzaVar.d, tzaVar.b + 1, z);
            }
        }
    }

    public final void N0(int i) {
        int i3;
        int i4 = 2;
        i0b[] i0bVarArr = this.i1;
        if (i == 0) {
            byte b = i0bVarArr[0].q;
            if (b == 1) {
                i4 = 6;
            } else if (b == 2) {
                i4 = 7;
            } else {
                i3 = 0;
            }
            i3 = i4;
        } else if (i == 1) {
            i3 = 1;
        } else {
            if (i != 2) {
                i4 = 4;
                if (i != 4) {
                    i4 = 5;
                    if (i != 5) {
                        i4 = 3;
                    }
                }
            }
            i3 = i4;
        }
        i0bVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, i0bVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), i0bVarArr[i].p, null, null);
    }

    public final void N1(pza pzaVar) {
        int i = pzaVar.y;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = hyg.d(-1, -1.0f, q28.D1, f, f2, f3, f3);
        d.topMargin = Y(pzaVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = pzaVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        pzaVar.n.setLayoutParams(d);
    }

    public final void O(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (an.S1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
                this.r0.setTextSize(20);
            } else {
                this.r0.setTextSize(18);
            }
        }
        if (i == 0) {
            this.n.f();
        }
    }

    public int O0() {
        return 0;
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i >= pzaVarArr.length) {
                return;
            }
            int childCount = pzaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = pzaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof rwa) {
                    ((rwa) childAt).b(false, z);
                } else if (childAt instanceof w0b) {
                    ((w0b) childAt).j(false, z);
                } else if (childAt instanceof uwa) {
                    ((uwa) childAt).f(false, z);
                } else if (childAt instanceof nwa) {
                    ((nwa) childAt).e(false, z);
                } else if (childAt instanceof k13) {
                    ((k13) childAt).c(false, z);
                } else if (childAt instanceof ul3) {
                    ((ul3) childAt).a0(false, z);
                }
            }
            i++;
        }
    }

    public final String P(boolean z) {
        int i;
        int i3;
        TLRPC.MessageMedia messageMedia;
        uxa uxaVar;
        if (!o0()) {
            return oo6.M0(2131752960, null);
        }
        if (z && (uxaVar = this.N) != null) {
            return uxaVar.getBotPreviewsSubtitle();
        }
        dza dzaVar = this.S;
        if (dzaVar == null || dzaVar.s == null) {
            i = 0;
            i3 = 0;
        } else {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < dzaVar.s.i.size(); i4++) {
                hh7 hh7Var = (hh7) dzaVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = hh7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (hh7.W4(messageMedia.document)) {
                        i3++;
                    } else if (hh7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i3 == 0) {
            return oo6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(oo6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(oo6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void P1(float f) {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        pza[] pzaVarArr = this.b0;
        pza pzaVar = pzaVarArr[1];
        float f2 = 0.0f;
        if (pzaVar != null && pzaVar.y == 11) {
            f2 = 0.0f + f;
        }
        pza pzaVar2 = pzaVarArr[0];
        if (pzaVar2 != null && pzaVar2.y == 11) {
            f2 += 1.0f - f;
        }
        t7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        t7Var.setScaleX(f3);
        t7Var.setScaleY(f3);
        t7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final pza Q(int i) {
        int i3 = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i3 >= pzaVarArr.length) {
                return null;
            }
            pza pzaVar = pzaVarArr[i3];
            if (pzaVar != null && pzaVar.y == i) {
                return pzaVar;
            }
            i3++;
        }
    }

    public final void Q1() {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        pza pzaVar = this.b0[1];
        byte b = 0;
        boolean z = pzaVar != null && pzaVar.y == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new jxa(this, z, b)).setDuration(420L).setInterpolator(c93.h).start();
    }

    public final void R0() {
        gob gobVar;
        gob gobVar2;
        this.w1.a();
        dza dzaVar = this.S;
        if (dzaVar != null && (gobVar2 = dzaVar.s) != null && gobVar2 != null) {
            gobVar2.z(dzaVar.w);
        }
        fza fzaVar = this.T;
        if (fzaVar != null && (gobVar = fzaVar.s) != null && gobVar != null) {
            gobVar.z(fzaVar.w);
        }
        Iterator it = this.b2.values().iterator();
        while (it.hasNext()) {
            r0b r0bVar = ((s0b) it.next()).c;
            gob gobVar3 = r0bVar.s;
            if (gobVar3 != null && gobVar3 != null) {
                gobVar3.z(r0bVar.w);
            }
        }
    }

    public final void R1() {
        boolean z;
        gob gobVar;
        boolean o0 = o0();
        t7 t7Var = this.n0;
        t7 t7Var2 = this.m0;
        if (o0) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
                return;
            }
            return;
        }
        if (getClosestTab() == 9) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
                return;
            }
            return;
        }
        if (getClosestTab() != 8) {
            if (z0(getClosestTab())) {
                if (t7Var2 != null) {
                    t7Var2.setVisibility(8);
                }
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        int i = 0;
        while (true) {
            SparseArray[] sparseArrayArr = this.S0;
            if (i >= sparseArrayArr[0].size()) {
                z = false;
                break;
            }
            hh7 hh7Var = (hh7) sparseArrayArr[0].valueAt(i);
            dza dzaVar = this.S;
            if (dzaVar != null && (gobVar = dzaVar.s) != null && !gobVar.m(hh7Var.i1())) {
                z = true;
                break;
            }
            i++;
        }
        if (t7Var2 != null) {
            t7Var2.setVisibility(z ? 0 : 8);
        }
        if (t7Var != null) {
            t7Var.setVisibility(z ? 8 : 0);
        }
    }

    public final int S(int i, int i3, boolean z) {
        int i4 = i3 + (!z ? 1 : -1);
        if (i4 > 6) {
            i4 = !z ? 9 : 6;
        }
        return Utilities.j(i4, 9, (this.d1 && i == 1) ? 1 : 2);
    }

    public final void S0(int i, View view, hh7 hh7Var, int i3) {
        String str;
        if (hh7Var == null || s0()) {
            return;
        }
        yxa yxaVar = this.P;
        if (yxaVar == null || !yxaVar.f) {
            int i4 = 0;
            i4 = 0;
            if (this.r1) {
                int i5 = 8;
                if (i3 == 8 && !p()) {
                    return;
                }
                char c = hh7.E0(hh7Var.k) == this.c1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.S0;
                if (sparseArrayArr[c].indexOfKey(hh7Var.i1()) >= 0) {
                    sparseArrayArr[c].remove(hh7Var.i1());
                    if (!hh7Var.s(null, false)) {
                        this.T0--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(hh7Var.i1(), hh7Var);
                    if (!hh7Var.s(null, false)) {
                        this.T0++;
                    }
                }
                P0(sparseArrayArr[0]);
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    r1(false);
                } else {
                    p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    this.c0.setVisibility(this.T0 == 0 ? 0 : 8);
                    t7 t7Var = this.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14 || sparseArrayArr[0].size() != 1) ? 8 : 0);
                    }
                    t7 t7Var2 = this.k0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i5 = 0;
                        }
                        t7Var2.setVisibility(i5);
                    }
                    R1();
                }
                this.U0 = false;
                if (view instanceof rwa) {
                    ((rwa) view).b(sparseArrayArr[c].indexOfKey(hh7Var.i1()) >= 0, true);
                } else if (view instanceof x0b) {
                    ((x0b) view).b(0, sparseArrayArr[c].indexOfKey(hh7Var.i1()) >= 0, true);
                } else if (view instanceof uwa) {
                    ((uwa) view).f(sparseArrayArr[c].indexOfKey(hh7Var.i1()) >= 0, true);
                } else if (view instanceof nwa) {
                    ((nwa) view).e(sparseArrayArr[c].indexOfKey(hh7Var.i1()) >= 0, true);
                } else if (view instanceof k13) {
                    ((k13) view).c(sparseArrayArr[c].indexOfKey(hh7Var.i1()) >= 0, true);
                } else if (view instanceof w0b) {
                    ((w0b) view).j(sparseArrayArr[c].indexOfKey(hh7Var.i1()) >= 0, true);
                }
            } else {
                fya fyaVar = this.g1;
                i0b[] i0bVarArr = this.i1;
                e eVar = this.k1;
                if (i3 == 0) {
                    i0b i0bVar = i0bVarArr[i3];
                    int i6 = i - i0bVar.m;
                    if (i6 >= 0 && i6 < i0bVar.a.size()) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(i0bVarArr[i3].a, i6, this.c1, this.V0, this.d, fyaVar);
                    }
                } else if (i3 == 2 || i3 == 4) {
                    if (view instanceof nwa) {
                        ((nwa) view).a();
                    }
                } else if (i3 == 5) {
                    PhotoViewer.s0().U1(null, eVar, null);
                    int indexOf = i0bVarArr[i3].a.indexOf(hh7Var);
                    if (indexOf < 0) {
                        PhotoViewer.s0().o1(cz6.s(hh7Var), 0, 0L, 0L, 0L, fyaVar);
                    } else {
                        PhotoViewer.s0().o1(i0bVarArr[i3].a, indexOf, this.c1, this.V0, this.d, fyaVar);
                    }
                } else if (i3 != 1) {
                    byte b = 3;
                    if (i3 == 3) {
                        try {
                            TLRPC.WebPage webPage = hh7.r1(hh7Var.k) != null ? hh7.r1(hh7Var.k).webpage : null;
                            if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                                str = null;
                            } else {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(hh7Var) == null) {
                                        eVar.createArticleViewer(false).L(hh7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str2 = webPage.embed_url;
                                if (str2 != null && str2.length() != 0) {
                                    h24.E0(eVar, hh7Var, this.g1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            }
                            if (str == null) {
                                ArrayList arrayList = ((uwa) view).I;
                                str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                            }
                            if (str != null) {
                                e1(str);
                            }
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                    } else if (m0(i3)) {
                        q0b B1 = B1(i3);
                        gob gobVar = B1 != null ? B1.s : null;
                        if (gobVar == null) {
                            return;
                        }
                        gvb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = getContext();
                        int i1 = hh7Var.i1();
                        vob a = vob.a(this.b0[0].h);
                        a.e = new vja(gobVar, b);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                            i4 = an.M(68.0f);
                        }
                        a.s += i4;
                        orCreateStoryViewer.G(context, i1, gobVar, a);
                    }
                } else if (view instanceof rwa) {
                    rwa rwaVar = (rwa) view;
                    TLRPC.Document I0 = hh7Var.I0();
                    if (rwaVar.K) {
                        if (hh7Var.x()) {
                            PhotoViewer.s0().U1(null, eVar, null);
                            int indexOf2 = i0bVarArr[i3].a.indexOf(hh7Var);
                            if (indexOf2 < 0) {
                                PhotoViewer.s0().o1(cz6.s(hh7Var), 0, 0L, 0L, 0L, fyaVar);
                                return;
                            } else {
                                PhotoViewer.s0().o1(i0bVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, fyaVar);
                                return;
                            }
                        }
                        an.u2(hh7Var, eVar.getParentActivity(), eVar);
                    } else if (rwaVar.J) {
                        eVar.getFileLoader().g(I0);
                        rwaVar.f(true);
                    } else {
                        hh7 message = rwaVar.getMessage();
                        message.P = true;
                        eVar.getFileLoader().a0(I0, message, 0, 0);
                        rwaVar.f(true);
                    }
                }
            }
            I1();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01ee, code lost:
    
        if ((r9[8] <= 0) == r8.e(15)) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0205, code lost:
    
        r6 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0202, code lost:
    
        r6 = r37 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x0200, code lost:
    
        if ((r9[4] <= 0) == r8.e(4)) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void S1(boolean z) {
        int i;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        w5c w5cVar;
        w5c w5cVar2;
        int i3;
        boolean y0;
        boolean z2;
        boolean z3;
        boolean z4;
        int selectedTab;
        int[] iArr;
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        TLRPC.UserFull userFull2;
        TLRPC.ChatFull chatFull2;
        SparseArray sparseArray;
        Integer num;
        int i4;
        boolean z8;
        Pair pair;
        int i5;
        int size;
        int i6;
        SparseArray sparseArray2;
        Boolean bool;
        String M0;
        String str2;
        String M02;
        String str3;
        String str4;
        String str5;
        String str6;
        vxa vxaVar;
        char c;
        int i7;
        int i8;
        Object obj;
        boolean z9;
        int i9;
        int i10;
        boolean z10;
        int i11;
        int i12;
        TLRPC.UserFull userFull3;
        TLRPC.ChatFull chatFull3;
        TLRPC.UserFull userFull4;
        TL_bots.BotInfo botInfo;
        l0b l0bVar;
        qya qyaVar = this.z0;
        if (qyaVar == null) {
            return;
        }
        boolean z11 = !this.s1.v() ? false : z;
        boolean z12 = (this.M == null || (l0bVar = this.j1) == null || !l0bVar.f) ? false : true;
        long j = this.c1;
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e eVar = this.k1;
        if (i13 <= 0 || eVar == null) {
            i = 1;
            user = null;
        } else {
            i = 1;
            user = eVar.getMessagesController().b2(Long.valueOf(j));
        }
        boolean z13 = (user != null && user.bot && user.bot_has_main_app && user.bot_can_edit) ? i : false;
        int i14 = (user == null || !user.bot || user.bot_can_edit || (userFull4 = this.X0) == null || (botInfo = userFull4.bot_info) == null || !botInfo.has_preview_medias || z13) ? 0 : i;
        int i15 = ((cm3.D(j) || cm3.y(j)) && !cm3.B(j) && (((userFull = this.X0) != null && userFull.stories_pinned_available) || (((chatFull = this.W0) != null && chatFull.stories_pinned_available) || y0())) && l0()) ? i : 0;
        vxa vxaVar2 = this.O;
        int i16 = i14;
        boolean z14 = (vxaVar2 == null || (((userFull3 = this.X0) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.W0) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i17 = i15;
        TLRPC.ChatFull chatFull4 = this.W0;
        if (chatFull4 != null) {
            w5cVar2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.X0;
            if (userFull5 == null) {
                w5cVar = null;
                boolean z15 = z11;
                int i18 = this.H1 == qyaVar.s0 ? i : 0;
                boolean z16 = (i17 == 0 || i16 != 0) ? i : false;
                int i19 = i18;
                i3 = z16 == qyaVar.e(8) ? i19 + 1 : i19;
                if (z13 != qyaVar.e(13)) {
                    i3++;
                }
                if (w0() != qyaVar.e(8)) {
                    i3++;
                }
                if (z14 == qyaVar.e(14) || (vxaVar2 != null && z14 && this.G1 != vxaVar2.getLastEmojisHash())) {
                    i3++;
                }
                y0 = y0();
                int i20 = 14;
                hza hzaVar = this.Q;
                int[] iArr2 = this.O0;
                if (y0) {
                    z2 = z14;
                    int i21 = i3;
                    int i22 = (hzaVar.d == null ? i : false) == qyaVar.e(7) ? i21 + 1 : i21;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i9 = 0;
                    } else {
                        z9 = false;
                        i9 = 0;
                    }
                    int i23 = i22;
                    int i24 = z9 == qyaVar.e(i9) ? i23 + 1 : i23;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i10 = z10;
                    } else {
                        i10 = i;
                        z10 = false;
                    }
                    int i25 = i24;
                    int i26 = z10 == qyaVar.e(i10) ? i25 + 1 : i25;
                    if (cm3.B(j)) {
                        i11 = i26;
                    } else {
                        int i27 = i26;
                        int i28 = (iArr2[3] <= 0) == qyaVar.e(3) ? i27 + 1 : i27;
                        i11 = (iArr2[4] <= 0) == qyaVar.e(4) ? i28 + 1 : i28;
                    }
                    int i29 = i12;
                    int i30 = (iArr2[2] <= 0) == qyaVar.e(2) ? i29 + 1 : i29;
                    int i31 = (iArr2[5] <= 0) == qyaVar.e(5) ? i30 + 1 : i30;
                    int i32 = (iArr2[6] <= 0) == qyaVar.e(6) ? i31 + 1 : i31;
                    boolean z17 = !this.J.d.isEmpty();
                    int i33 = i32;
                    i3 = z17 != qyaVar.e(10) ? i33 + 1 : i33;
                    z3 = k0() && !eVar.getMessagesController().J1().b && eVar.getMessagesController().J1().e();
                    z4 = z17;
                    if (z3 != qyaVar.e(11)) {
                        i3++;
                    }
                    if (z12 != qyaVar.e(12)) {
                        i3++;
                    }
                } else {
                    z2 = z14;
                    z3 = false;
                    z4 = false;
                }
                if (i3 > 0) {
                    if (z15) {
                        TransitionSet transitionSet = new TransitionSet();
                        transitionSet.setOrdering(0);
                        iArr = iArr2;
                        transitionSet.addTransition(new j7((byte) 3));
                        z5 = z12;
                        transitionSet.setDuration(200L);
                        TransitionManager.beginDelayedTransition(qyaVar.getTabsContainer(), transitionSet);
                        qyaVar.b0 = qyaVar.w;
                        qyaVar.c0 = qyaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray g = qyaVar.g();
                    if (i3 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (w0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, oo6.M0(2131746199, null)));
                        qyaVar.f0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i16 != 0) {
                        arrayList.add(new Pair(8, oo6.M0(2131746256, str)));
                    } else if ((cm3.D(j) || cm3.y(j)) && !cm3.B(j) && ((((userFull2 = this.X0) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.W0) != null && chatFull2.stories_pinned_available) || y0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, oo6.M0(2131746291, null)));
                            qyaVar.f0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, oo6.M0(2131746199, null)));
                            if (y0()) {
                                arrayList.add(new Pair(9, oo6.M0(2131746291, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M03 = oo6.M0(2131746240, null);
                        HashMap hashMap = pa9.d0;
                        kfb kfbVar = vxaVar2.d;
                        Object obj2 = "";
                        if (kfbVar == null) {
                            vxaVar = vxaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M03;
                            i4 = i13;
                        } else {
                            ArrayList arrayList2 = kfbVar.l;
                            str6 = M03;
                            i4 = i13;
                            sparseArray = g;
                            num = 4;
                            Pair pair2 = new Pair(Integer.valueOf(aee.w0), Long.valueOf(vxaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (kfbVar.i && (obj = (CharSequence) hashMap.get(pair2)) != null) {
                                    obj2 = obj;
                                }
                                vxaVar = vxaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i34 = 0;
                                while (true) {
                                    vxaVar = vxaVar2;
                                    if (arrayList3.size() >= 3 || i34 >= arrayList2.size()) {
                                        break;
                                    }
                                    TLRPC.Document document = ((TL_stars.SavedStarGift) arrayList2.get(i34)).gift.getDocument();
                                    boolean z18 = z5;
                                    if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                        hashSet.add(Long.valueOf(document.id));
                                        arrayList3.add(document);
                                    }
                                    i34++;
                                    vxaVar2 = vxaVar;
                                    z5 = z18;
                                }
                                z8 = z5;
                                if (!arrayList3.isEmpty()) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                                    int i35 = 0;
                                    while (i35 < arrayList3.size()) {
                                        TLRPC.Document document2 = (TLRPC.Document) arrayList3.get(i35);
                                        String str7 = "😀";
                                        if (document2 == null) {
                                            i8 = i35;
                                        } else {
                                            i8 = i35;
                                            TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) an.W(TLRPC.TL_documentAttributeCustomEmoji.class, document2.attributes);
                                            if (tL_documentAttributeCustomEmoji == null || TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt)) {
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = (TLRPC.TL_documentAttributeSticker) an.W(TLRPC.TL_documentAttributeSticker.class, document2.attributes);
                                                if (tL_documentAttributeSticker != null && !TextUtils.isEmpty(tL_documentAttributeSticker.alt)) {
                                                    str7 = tL_documentAttributeSticker.alt;
                                                }
                                            } else {
                                                str7 = tL_documentAttributeCustomEmoji.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new ao(document2, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
                                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                                        i35 = i8 + 1;
                                    }
                                    c = 0;
                                    hashMap.put(pair2, spannableStringBuilder);
                                    obj2 = spannableStringBuilder;
                                    i7 = 2;
                                    CharSequence[] charSequenceArr = new CharSequence[i7];
                                    charSequenceArr[c] = str6;
                                    charSequenceArr[1] = obj2;
                                    pair = new Pair(14, TextUtils.concat(charSequenceArr));
                                    this.G1 = vxaVar.getLastEmojisHash();
                                }
                                i7 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i7];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                pair = new Pair(14, TextUtils.concat(charSequenceArr2));
                                this.G1 = vxaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i7 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i7];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        pair = new Pair(14, TextUtils.concat(charSequenceArr22));
                        this.G1 = vxaVar.getLastEmojisHash();
                    } else {
                        sparseArray = g;
                        num = 4;
                        i4 = i13;
                        z8 = z5;
                        pair = null;
                    }
                    boolean z19 = !y0() && p0();
                    if (pair != null && !z19) {
                        arrayList.add(pair);
                    }
                    if (z6) {
                        arrayList.add(new Pair(13, oo6.M0(2131746256, null)));
                    }
                    if (!y0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, oo6.M0(2131745469, null)));
                        } else {
                            str3 = null;
                        }
                        if (hzaVar.d != null) {
                            arrayList.add(new Pair(7, oo6.M0(2131749071, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && hzaVar.d == null) {
                                arrayList.add(new Pair(0, oo6.M0(2131744962, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, oo6.M0(2131744963, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, oo6.M0(2131745455, str4)));
                                    wp7.g1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] > 0) {
                                    arrayList.add(new Pair(1, oo6.M0(2131744970, null)));
                                }
                                if (pair != null && z19) {
                                    arrayList.add(pair);
                                }
                                if (cm3.B(j)) {
                                    if (iArr[3] > 0) {
                                        str5 = null;
                                        arrayList.add(new Pair(3, oo6.M0(2131744966, null)));
                                    } else {
                                        str5 = null;
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, oo6.M0(2131744961, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, oo6.M0(2131744959, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    str5 = null;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, oo6.M0(2131744961, null)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, oo6.M0(2131744958, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, oo6.M0(2131744969, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, oo6.M0(2131744968, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, oo6.M0(i4 > 0 ? 2131744845 : 2131744841, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z8) {
                        }
                        if (iArr[1] > 0) {
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                        if (cm3.B(j)) {
                        }
                        if (iArr[2] > 0) {
                        }
                        if (iArr[5] > 0) {
                        }
                        if (iArr[6] > 0) {
                        }
                        if (z4) {
                        }
                    }
                    if (qyaVar.s0) {
                        boolean p0 = p0();
                        int i36 = 0;
                        while (i36 < 15) {
                            if (Z(i36, p0) != null) {
                                Integer valueOf = Integer.valueOf(i36);
                                int i37 = 0;
                                while (true) {
                                    if (i37 >= arrayList.size()) {
                                        bool = Boolean.FALSE;
                                        break;
                                    } else {
                                        if (((Pair) arrayList.get(i37)).first == valueOf) {
                                            bool = Boolean.TRUE;
                                            break;
                                        }
                                        i37++;
                                    }
                                }
                                if (!bool.booleanValue()) {
                                    Integer valueOf2 = Integer.valueOf(i36);
                                    if (i36 == 0) {
                                        M0 = oo6.M0(2131744962, null);
                                    } else if (i36 == 1) {
                                        M0 = oo6.M0(2131744970, null);
                                    } else if (i36 == 2) {
                                        M0 = oo6.M0(2131744958, null);
                                    } else if (i36 == 3) {
                                        M0 = oo6.M0(2131744966, null);
                                    } else if (i36 == 4) {
                                        M0 = oo6.M0(2131744961, null);
                                    } else if (i36 != 5) {
                                        if (i36 == 8) {
                                            M02 = oo6.M0(2131746199, null);
                                        } else if (i36 != i20) {
                                            str2 = null;
                                            arrayList.add(new Pair(valueOf2, str2));
                                        } else {
                                            M02 = oo6.M0(2131746240, null);
                                        }
                                        str2 = M02;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = oo6.M0(2131744969, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i20 = 14;
                        }
                    }
                    if (w5cVar != null) {
                        int a0 = a0(w5cVar);
                        int i38 = 0;
                        while (true) {
                            if (i38 >= arrayList.size()) {
                                i38 = -1;
                                break;
                            } else if (((Integer) ((Pair) arrayList.get(i38)).first).intValue() == a0) {
                                break;
                            } else {
                                i38++;
                            }
                        }
                        if (i38 >= 0) {
                            i5 = 0;
                            arrayList.add(0, (Pair) arrayList.remove(i38));
                            if (!arrayList.isEmpty()) {
                                this.I1 = ((Integer) ((Pair) arrayList.get(i5)).first).intValue();
                            }
                            size = arrayList.size();
                            i6 = 0;
                            while (i6 < size) {
                                Object obj3 = arrayList.get(i6);
                                i6++;
                                Pair pair3 = (Pair) obj3;
                                if (qyaVar.e(((Integer) pair3.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    qyaVar.a(((Integer) pair3.first).intValue(), (CharSequence) pair3.second, sparseArray2);
                                }
                                sparseArray = sparseArray2;
                            }
                        }
                    }
                    i5 = 0;
                    if (!arrayList.isEmpty()) {
                    }
                    size = arrayList.size();
                    i6 = 0;
                    while (i6 < size) {
                    }
                }
                selectedTab = getSelectedTab();
                if (selectedTab >= 0) {
                    this.b0[0].y = selectedTab;
                }
                this.H1 = qyaVar.s0;
                qyaVar.c();
                Y0();
                C();
            }
            w5cVar2 = userFull5.main_tab;
        }
        w5cVar = w5cVar2;
        boolean z152 = z11;
        if (this.H1 == qyaVar.s0) {
        }
        if (i17 == 0) {
        }
        int i192 = i18;
        if (z16 == qyaVar.e(8)) {
        }
        if (z13 != qyaVar.e(13)) {
        }
        if (w0() != qyaVar.e(8)) {
        }
        if (z14 == qyaVar.e(14)) {
        }
        i3++;
        y0 = y0();
        int i202 = 14;
        hza hzaVar2 = this.Q;
        int[] iArr22 = this.O0;
        if (y0) {
        }
        if (i3 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.H1 = qyaVar.s0;
        qyaVar.c();
        Y0();
        C();
    }

    public final int T(boolean z) {
        return this.O1 + this.U1 + (z ? an.M(52.0f) : 0);
    }

    public final boolean T0(hh7 hh7Var, View view, int i, boolean z) {
        yxa yxaVar;
        final TL_stories.StoryItem storyItem;
        dza dzaVar;
        gob gobVar;
        final byte b = 0;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && hh7Var != null && ((yxaVar = this.P) == null || !yxaVar.f)) {
                an.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.c1;
                int i3 = 8;
                final byte b2 = 1;
                if (!z || (!(z0(getClosestTab()) || getClosestTab() == 8) || this.r1)) {
                    char c = hh7.E0(hh7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(hh7Var.i1(), hh7Var);
                    if (!hh7Var.s(null, false)) {
                        this.T0++;
                    }
                    this.c0.setVisibility(this.T0 == 0 ? 0 : 8);
                    t7 t7Var = this.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    t7 t7Var2 = this.k0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i3 = 0;
                        }
                        t7Var2.setVisibility(i3);
                    }
                    p1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.E0;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        View view2 = (View) arrayList2.get(i4);
                        an.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i4++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.U0 = false;
                    if (view instanceof rwa) {
                        ((rwa) view).b(true, true);
                    } else if (view instanceof x0b) {
                        ((x0b) view).b(i, true, true);
                    } else if (view instanceof uwa) {
                        ((uwa) view).f(true, true);
                    } else if (view instanceof nwa) {
                        ((nwa) view).e(true, true);
                    } else if (view instanceof k13) {
                        ((k13) view).c(true, true);
                    } else if (view instanceof w0b) {
                        ((w0b) view).j(true, true);
                    }
                    if (!this.r1) {
                        r1(true);
                    }
                    P0(sparseArrayArr[0]);
                    I1();
                    return true;
                }
                if (view instanceof w0b) {
                    w0b w0bVar = (w0b) view;
                    w0bVar.k(w0bVar.r, w0bVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = hh7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean z0 = z0(getClosestTab());
                    w66 L = w66.L(eVar, view);
                    w66 M = L.M();
                    M.b(R.drawable.ic_ab_back, oo6.M0(2131753710, null), new rq1(L, b), false);
                    M.k();
                    w66.e(M, getStoriesController().A(j, true), hashSet, true, new hxa(this, storyItem2, L, b2), new bx0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, oo6.M0(2131744258, null), new s30(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, oo6.M0(2131744242, null), new iwa((Object) this, (Object) hh7Var, (Object) view, i, (byte) 2), false);
                    final byte b3 = 3;
                    if (z0) {
                        int y1 = y1(getClosestTab());
                        String v = getStoriesController().v(y1, j);
                        L.b(R.drawable.tabs_reorder, oo6.M0(2131744243, null), new cxa(this, y1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, oo6.M0(2131744244, null), new iwa((Object) this, y1, (Object) storyItem, (Object) v, (byte) 3), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (dzaVar = this.S) != null && (gobVar = dzaVar.s) != null) {
                            if (gobVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, oo6.M0(2131744240, null), new Runnable(this) { // from class: lxa
                                    public final /* synthetic */ t0b b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        t0b t0bVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t0bVar.u1, t0bVar.getContext());
                                                String M0 = oo6.M0(2131751410, null);
                                                df dfVar = alertDialog$Builder.a;
                                                dfVar.V = M0;
                                                dfVar.X = oo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(oo6.M0(2131751521, null), new qxa(t0bVar, storyItem3));
                                                alertDialog$Builder.g(oo6.M0(2131752532, null), new pfa((byte) 11));
                                                dfVar.show();
                                                dfVar.i();
                                                break;
                                            case 1:
                                                t0bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                t0bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                t0bVar.I0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, oo6.M0(2131744245, null), new Runnable(this) { // from class: lxa
                                    public final /* synthetic */ t0b b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        t0b t0bVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t0bVar.u1, t0bVar.getContext());
                                                String M0 = oo6.M0(2131751410, null);
                                                df dfVar = alertDialog$Builder.a;
                                                dfVar.V = M0;
                                                dfVar.X = oo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(oo6.M0(2131751521, null), new qxa(t0bVar, storyItem3));
                                                alertDialog$Builder.g(oo6.M0(2131752532, null), new pfa((byte) 11));
                                                dfVar.show();
                                                dfVar.i();
                                                break;
                                            case 1:
                                                t0bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                t0bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                t0bVar.I0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, oo6.M0(2131744250, null), new Runnable(this) { // from class: lxa
                            public final /* synthetic */ t0b b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                t0b t0bVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t0bVar.u1, t0bVar.getContext());
                                        String M0 = oo6.M0(2131751410, null);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.V = M0;
                                        dfVar.X = oo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(oo6.M0(2131751521, null), new qxa(t0bVar, storyItem3));
                                        alertDialog$Builder.g(oo6.M0(2131752532, null), new pfa((byte) 11));
                                        dfVar.show();
                                        dfVar.i();
                                        break;
                                    case 1:
                                        t0bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        t0bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        t0bVar.I0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, oo6.M0(2131751521, null), new Runnable(this) { // from class: lxa
                        public final /* synthetic */ t0b b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            t0b t0bVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t0bVar.u1, t0bVar.getContext());
                                    String M0 = oo6.M0(2131751410, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    dfVar.X = oo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(oo6.M0(2131751521, null), new qxa(t0bVar, storyItem3));
                                    alertDialog$Builder.g(oo6.M0(2131752532, null), new pfa((byte) 11));
                                    dfVar.show();
                                    dfVar.i();
                                    break;
                                case 1:
                                    t0bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    t0bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    t0bVar.I0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = (byte) 3;
                    L.u = true;
                    L.v = true;
                    L.S = true;
                    L.T = (byte) 3;
                    Point point = an.q;
                    int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                    L.U = min;
                    L.V = (min << 2) / 3;
                    L.t = true;
                    L.g0 = true;
                    L.o0 = true;
                    L.c0();
                    return true;
                }
            }
        }
        return false;
    }

    public final void T1(int i, int i3) {
        pza pzaVar = this.b0[0];
        if (r0(pzaVar)) {
            vh5 vh5Var = pzaVar.O;
            uh5 uh5Var = vh5Var.b;
            pn9 pn9Var = vh5Var.a;
            if (vh5Var.e == 0 && vh5Var.c.g(i3) >= 0 && pn9Var.getWidth() > 0 && pn9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(pn9Var.getHeight(), uh5Var.I()));
                float height = pn9Var.getHeight() - pn9Var.getPaddingBottom();
                float width = pn9Var.getWidth() / 2.0f;
                float height2 = height > max ? (max + height) / 2.0f : pn9Var.getHeight() / 2.0f;
                if (uh5Var.w(height2)) {
                    wh5 wh5Var = vh5Var.d;
                    if (wh5Var.e == 2) {
                        wh5Var.e = (byte) 3;
                        wh5Var.g = -1;
                        wh5Var.f = -1;
                    }
                    if (vh5Var.b(width, height2)) {
                        vh5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (r0(pzaVar)) {
            pzaVar.s.x1(i3);
            pzaVar.h.e0();
            an.a4(pzaVar.h);
        }
    }

    public final int U(int i) {
        return Y(i) + an.M(54.0f) + this.S1 + this.T1 + this.e2 + (i == 9 ? an.M(64.0f) : 0) + ((i == 0 || m0(i)) ? an.M(2.0f) : 0);
    }

    public boolean U0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean U1(View view, View view2) {
        if (s0()) {
            return null;
        }
        pza[] pzaVarArr = this.b0;
        pza pzaVar = pzaVarArr[0];
        if (pzaVar == null) {
            return null;
        }
        boolean m0 = m0(pzaVar.y);
        int[] iArr = this.f1;
        int S = S(m0 ? 1 : 0, iArr[m0 ? 1 : 0], true);
        if (view != null && S == S(m0 ? 1 : 0, S, true)) {
            view.setEnabled(false);
            view.animate().alpha(0.5f).start();
        }
        if (iArr[m0 ? 1 : 0] != S) {
            if (view2 != null && !view2.isEnabled()) {
                view2.setEnabled(true);
                view2.animate().alpha(1.0f).start();
            }
            if (!m0) {
                pwa.C(S);
            } else if (X(pzaVarArr[0].y) >= 5 || z0(pzaVarArr[0].y)) {
                pwa.G(S);
            }
            T1(m0 ? 1 : 0, S);
        }
        return Boolean.valueOf(S != S(m0 ? 1 : 0, S, true));
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        pza[] pzaVarArr = this.b0;
        pza pzaVar = pzaVarArr[1];
        if (pzaVar != null && h0(pzaVar.y)) {
            f2 = 0.0f + f;
        }
        pza pzaVar2 = pzaVarArr[0];
        return (pzaVar2 == null || !h0(pzaVar2.y)) ? f2 : (1.0f - f) + f2;
    }

    public final void V0(float f) {
        pza[] pzaVarArr = this.b0;
        if (f != 1.0f || pzaVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                pzaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                pzaVarArr[1].setTranslationX(pzaVarArr[0].getMeasuredWidth() - (pzaVarArr[0].getMeasuredWidth() * f));
            } else {
                pzaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                pzaVarArr[1].setTranslationX((pzaVarArr[0].getMeasuredWidth() * f) - pzaVarArr[0].getMeasuredWidth());
            }
            Z0(getTabProgress());
            float V = V(f);
            this.g0 = V;
            this.i0.setVisibility((V == 0.0f || !q() || n0()) ? 4 : 0);
            t7 t7Var = this.e0;
            if (t7Var == null || q()) {
                this.f0 = W(f);
                Q1();
            } else {
                setSearchItemVisibility(y0() ? 8 : 4);
                this.f0 = 0.0f;
            }
            L1(false);
            if (f == 1.0f) {
                pza pzaVar = pzaVarArr[0];
                pzaVarArr[0] = pzaVarArr[1];
                pzaVarArr[1] = pzaVar;
                pzaVar.setVisibility(8);
                if (t7Var != null && this.o0 == 2) {
                    setSearchItemVisibility(y0() ? 8 : 4);
                }
                this.o0 = (byte) 0;
                v1();
            }
        }
    }

    public final Boolean V1(View view, View view2) {
        if (s0()) {
            return null;
        }
        pza[] pzaVarArr = this.b0;
        pza pzaVar = pzaVarArr[0];
        if (pzaVar == null) {
            return null;
        }
        if (this.d1 && m0(pzaVar.y)) {
            return null;
        }
        boolean m0 = m0(pzaVarArr[0].y);
        int[] iArr = this.f1;
        int S = S(m0 ? 1 : 0, iArr[m0 ? 1 : 0], false);
        if (view2 != null && S == S(m0 ? 1 : 0, S, false)) {
            view2.setEnabled(false);
            view2.animate().alpha(0.5f).start();
        }
        if (iArr[m0 ? 1 : 0] != S) {
            if (view != null && !view.isEnabled()) {
                view.setEnabled(true);
                view.animate().alpha(1.0f).start();
            }
            if (!m0) {
                pwa.C(S);
            } else if (X(pzaVarArr[0].y) >= 5 || z0(pzaVarArr[0].y)) {
                pwa.G(S);
            }
            T1(m0 ? 1 : 0, S);
        }
        return Boolean.valueOf(S != S(m0 ? 1 : 0, S, false));
    }

    public final float W(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        pza[] pzaVarArr = this.b0;
        pza pzaVar = pzaVarArr[1];
        if (pzaVar != null && v0(pzaVar.y) && pzaVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        pza pzaVar2 = pzaVarArr[0];
        return (pzaVar2 == null || !v0(pzaVar2.y) || pzaVarArr[0].y == 11) ? f2 : (1.0f - f) + f2;
    }

    public final int X(int i) {
        q0b B1;
        gob gobVar;
        if (!m0(i) || (B1 = B1(i)) == null || (gobVar = B1.s) == null) {
            return 0;
        }
        return gobVar.g();
    }

    public final int Y(int i) {
        yxa yxaVar = this.P;
        return (int) ((yxaVar == null || !(z0(i) || i == 8)) ? 0.0f : yxaVar.getVisibilityFactor() * an.M(40.0f));
    }

    public void Y0() {
        boolean z = y0() || n0();
        o0b o0bVar = this.T.x;
        if (o0bVar != null) {
            o0bVar.b(z && getClosestTab() == 9);
        }
        o0b o0bVar2 = this.S.x;
        if (o0bVar2 != null) {
            o0bVar2.b(z && getClosestTab() == 8);
        }
        for (s0b s0bVar : this.b2.values()) {
            r0b r0bVar = s0bVar.c;
            if (r0bVar.s != null) {
                r0bVar.x.b(z && getClosestTab() == s0bVar.a);
            }
        }
        t7 t7Var = this.e0;
        if (t7Var != null) {
            oya oyaVar = this.A0;
            t7Var.setSearchFieldHint(oo6.M0((oyaVar != null && oyaVar.a() && getSelectedTab() == 11) ? 2131745430 : 2131745398, null));
        }
        C();
        B(true, true);
    }

    public void Z0(float f) {
        Q0();
    }

    public final void a1(int i, long j, e eVar) {
        new oja(eVar, j, this.f1[1], new o08(this, j, i, (byte) 2)).show();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.ui));
        hashSet.add(Integer.valueOf(fqd.X5));
        hashSet.add(Integer.valueOf(fqd.si));
        hashSet.add(Integer.valueOf(fqd.ti));
        hashSet.add(Integer.valueOf(fqd.E6));
        hashSet.add(Integer.valueOf(fqd.D6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.kj));
        hashSet.add(Integer.valueOf(fqd.ri));
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.T8));
        hashSet.add(Integer.valueOf(fqd.R8));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.g6));
        hashSet.add(Integer.valueOf(fqd.di));
        hashSet.add(Integer.valueOf(fqd.Y6));
        hashSet.add(Integer.valueOf(fqd.Z6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.r7));
        hashSet.add(Integer.valueOf(fqd.n7));
        hashSet.add(Integer.valueOf(fqd.q7));
        hashSet.add(Integer.valueOf(fqd.Vd));
        hashSet.add(Integer.valueOf(fqd.hd));
    }

    public final float b0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i3 >= pzaVarArr.length) {
                break;
            }
            pza pzaVar = pzaVarArr[i3];
            if (pzaVar != null) {
                int i5 = pzaVar.y;
                if ((z && i == 8 && z0(i5)) || i5 == i) {
                    i4++;
                    width = pzaVarArr[i3].getTranslationX();
                }
            }
            i3++;
        }
        if (i4 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void b1(int i, long j, e eVar) {
        dl.s0(eVar, oo6.M0(2131751521, null), an.X2(oo6.a0(null, null, 2131744248, getStoriesController().v(i, j))), oo6.M0(2131751521, null), true, new a12((Object) this, j, i, (byte) 6));
    }

    public final float c0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i3 >= pzaVarArr.length) {
                return f;
            }
            pza pzaVar = pzaVarArr[i3];
            if (pzaVar != null) {
                int i4 = pzaVar.y;
                if ((z && i == 8 && z0(i4)) || i4 == i) {
                    f = (1.0f - Math.abs(pzaVarArr[i3].getTranslationX() / getWidth())) + f;
                }
            }
            i3++;
        }
    }

    public final void c1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        bqd resourceProvider = eVar.getResourceProvider();
        fh fhVar = new fh((Object) this, j, i, (byte) 6);
        Pattern pattern = dl.a;
        dl.O(context, eVar, oo6.M0(2131744235, null), oo6.M0(2131744234, null), oo6.M0(2131744233, null), v, 12, oo6.M0(2131745842, null), resourceProvider, fhVar);
    }

    public final int d0(int i) {
        bqd bqdVar = this.u1;
        return bqdVar != null ? bqdVar.h(i) : fqd.v0(null, i, false);
    }

    public final void d1(int i, boolean z) {
        pza[] pzaVarArr = this.b0;
        if (pzaVarArr[0].y == i) {
            return;
        }
        pza pzaVar = pzaVarArr[1];
        pzaVar.y = i;
        pzaVar.setVisibility(0);
        j0();
        D1(true);
        this.a1 = z;
        Y0();
        m(!v0(i));
        L1(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x045c  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v8 */
    @Override // m28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i3, Object... objArr) {
        cya cyaVar;
        hh7 hh7Var;
        TL_stories.StoryItem storyItem;
        TL_stories.StoryViews storyViews;
        int i4;
        ArrayList arrayList;
        n0b n0bVar;
        int i5;
        int size;
        int i6;
        boolean z;
        cya cyaVar2;
        int i7;
        int i8;
        cya cyaVar3;
        int i9;
        int i10;
        cya cyaVar4;
        int i11 = q28.X;
        un9 un9Var = this.H;
        un9 un9Var2 = this.x;
        h0b h0bVar = this.r;
        un9 un9Var3 = this.w;
        un9 un9Var4 = this.s;
        e eVar = this.k1;
        c0b c0bVar = this.y;
        n0b n0bVar2 = this.n;
        long j = this.c1;
        pza[] pzaVarArr = this.b0;
        i0b[] i0bVarArr = this.i1;
        if (i == i11) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != i0bVarArr[intValue3].p) {
                if (this.j1 == null || !i0bVarArr[intValue3].a.isEmpty() || i0bVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    un9Var = n0bVar2;
                } else if (intValue3 == 1) {
                    un9Var = un9Var4;
                } else if (intValue3 == 2) {
                    un9Var = un9Var3;
                } else if (intValue3 == 3) {
                    un9Var = h0bVar;
                } else if (intValue3 == 4) {
                    un9Var = un9Var2;
                } else if (intValue3 != 5) {
                    un9Var = intValue3 == 15 ? c0bVar : null;
                }
                if (un9Var != null) {
                    for (int i12 = 0; i12 < pzaVarArr.length; i12++) {
                        pza pzaVar = pzaVarArr[i12];
                        if (pzaVar != null && (cyaVar2 = pzaVar.h) != null && cyaVar2.getAdapter() == un9Var) {
                            pzaVarArr[i12].h.I0();
                        }
                    }
                    un9Var.f();
                }
                this.U0 = true;
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[2];
            boolean B = cm3.B(j);
            int i13 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                i0bVarArr[intValue3].f[i13] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                un9Var = n0bVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                un9Var = un9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                un9Var = un9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                un9Var = h0bVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                un9Var = un9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                un9Var = c0bVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                un9Var = null;
            }
            int size2 = i0bVarArr[i7].a.size();
            if (un9Var != null) {
                i8 = un9Var.b();
                if (un9Var instanceof kn9) {
                    ((kn9) un9Var).L();
                }
            } else {
                i8 = 0;
            }
            i0bVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r11 = 1;
                int size3 = arrayList2.size() - 1;
                while (size3 >= 0) {
                    hh7 hh7Var2 = (hh7) arrayList2.get(size3);
                    if (i0bVarArr[i7].a(hh7Var2, i13, r11, B)) {
                        sparseBooleanArray.put(hh7Var2.i1(), r11);
                        i0b i0bVar = i0bVarArr[i7];
                        int i14 = i0bVar.m - r11;
                        i0bVar.m = i14;
                        if (i14 < 0) {
                            i0bVar.m = 0;
                        }
                    }
                    size3--;
                    r11 = 1;
                }
                i0bVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                i0b i0bVar2 = i0bVarArr[i7];
                if (i0bVar2.l) {
                    i0bVar2.m = 0;
                }
            } else {
                ?? r10 = 0;
                int i15 = 0;
                while (i15 < arrayList2.size()) {
                    hh7 hh7Var3 = (hh7) arrayList2.get(i15);
                    if (i0bVarArr[i7].a(hh7Var3, i13, r10, B)) {
                        sparseBooleanArray.put(hh7Var3.i1(), true);
                        i0b i0bVar3 = i0bVarArr[i7];
                        int i16 = i0bVar3.n - 1;
                        i0bVar3.n = i16;
                        if (i16 < 0) {
                            i0bVar3.n = r10;
                        }
                    }
                    i15++;
                    r10 = 0;
                }
                i0b i0bVar4 = i0bVarArr[i7];
                if (i0bVar4.o && i0bVar4.a.size() > 0) {
                    i0b i0bVar5 = i0bVarArr[i7];
                    i0bVar5.k = ((hh7) i0bVar5.a.get(0)).i1();
                }
                i0bVarArr[i7].i[i13] = ((Boolean) objArr[5]).booleanValue();
                i0b i0bVar6 = i0bVarArr[i7];
                if (i0bVar6.i[i13]) {
                    int size4 = i0bVar6.b[i13].size();
                    if (i13 == 0) {
                        size4 += i0bVarArr[i7].m;
                    }
                    i0bVarArr[i7].f[i13] = size4;
                }
            }
            if (!booleanValue && i13 == 0) {
                i0b i0bVar7 = i0bVarArr[i7];
                if (i0bVar7.i[i13] && this.V0 != 0) {
                    i0bVar7.g = true;
                    eVar.getMediaDataController().R0(this.V0, 50, i0bVarArr[i7].j[1], 0, i7, this.d, 1, eVar.getClassGuid(), i0bVarArr[i7].p, null, null);
                }
            }
            int i17 = i7;
            if (un9Var != null) {
                cya cyaVar5 = null;
                for (int i18 = 0; i18 < pzaVarArr.length; i18++) {
                    pza pzaVar2 = pzaVarArr[i18];
                    if (pzaVar2 != null && (cyaVar4 = pzaVar2.h) != null && cyaVar4.getAdapter() == un9Var) {
                        cya cyaVar6 = pzaVarArr[i18].h;
                        cyaVar6.I0();
                        cyaVar5 = cyaVar6;
                    }
                }
                int b = un9Var.b();
                if (un9Var != n0bVar2) {
                    try {
                        un9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (n0bVar2.b() == i8) {
                    an.a4(cyaVar5);
                } else {
                    n0bVar2.f();
                }
                if (!i0bVarArr[i17].a.isEmpty() || i0bVarArr[i17].g) {
                    if (cyaVar5 != null && (un9Var == n0bVar2 || b >= i8)) {
                        j(cyaVar5, i8, sparseBooleanArray);
                    }
                } else if (cyaVar5 != null) {
                    j(cyaVar5, i8, sparseBooleanArray);
                }
                if (cyaVar5 != null && !i0bVarArr[i17].o) {
                    if (size2 == 0) {
                        for (int i19 = 0; i19 < 2; i19++) {
                            if (pzaVarArr[i19].y == 0) {
                                int L = n0bVar2.L(0);
                                w();
                                ((vh6) cyaVar5.getLayoutManager()).g1(L, 0);
                            }
                        }
                    } else {
                        for (int i20 = 0; i20 < pzaVarArr.length; i20++) {
                            if (!pzaVarArr[i20].e() && (cyaVar3 = pzaVarArr[i20].h) != null) {
                                int i21 = 0;
                                int i22 = 0;
                                for (int i23 = 0; i23 < cyaVar3.getChildCount(); i23++) {
                                    View childAt = cyaVar3.getChildAt(i23);
                                    if (childAt instanceof w0b) {
                                        w0b w0bVar = (w0b) childAt;
                                        int messageId = w0bVar.getMessageId();
                                        i22 = w0bVar.getTop();
                                        i21 = messageId;
                                    }
                                    if (childAt instanceof rwa) {
                                        rwa rwaVar = (rwa) childAt;
                                        int i1 = rwaVar.getMessage().i1();
                                        i22 = rwaVar.getTop();
                                        i21 = i1;
                                    }
                                    if (childAt instanceof nwa) {
                                        nwa nwaVar = (nwa) childAt;
                                        i21 = nwaVar.getMessage().i1();
                                        i22 = nwaVar.getTop();
                                    }
                                    if (i21 != 0) {
                                        break;
                                    }
                                }
                                if (i21 != 0) {
                                    int i24 = pzaVarArr[i20].y;
                                    if (m0(i24)) {
                                        q0b B1 = B1(i24);
                                        if (B1 != null && B1.s != null) {
                                            i9 = 0;
                                            while (i9 < B1.s.i.size()) {
                                                if (i21 == ((hh7) B1.s.i.get(i9)).i1()) {
                                                    break;
                                                } else {
                                                    i9++;
                                                }
                                            }
                                        }
                                        i9 = -1;
                                        i10 = i9;
                                    } else if (i24 >= 0 && i24 < i0bVarArr.length) {
                                        i9 = 0;
                                        while (true) {
                                            if (i9 >= i0bVarArr[i24].a.size()) {
                                                i9 = -1;
                                                break;
                                            } else if (i21 == ((hh7) i0bVarArr[i24].a.get(i9)).i1()) {
                                                break;
                                            } else {
                                                i9++;
                                            }
                                        }
                                        i10 = i0bVarArr[i24].m + i9;
                                    }
                                    if (i9 >= 0) {
                                        w();
                                        ((vh6) cyaVar3.getLayoutManager()).g1(i10, (-pzaVarArr[i20].h.getPaddingTop()) + i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            i0b i0bVar8 = i0bVarArr[i17];
            if (i0bVar8.o) {
                if (i0bVar8.a.size() == 0) {
                    N0(i17);
                } else {
                    i0bVarArr[i17].o = false;
                }
            }
            this.U0 = true;
            return;
        }
        n0b n0bVar3 = n0bVar2;
        if (i == q28.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat O0 = cm3.y(j) ? eVar.getMessagesController().O0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (xg2.T(O0)) {
                if (longValue2 == 0 && this.V0 != 0) {
                    i5 = 1;
                    ArrayList arrayList3 = (ArrayList) objArr[0];
                    size = arrayList3.size();
                    i6 = 0;
                    z = false;
                    int i25 = -1;
                    while (i6 < size) {
                        int i26 = size;
                        int i27 = 0;
                        while (i27 < i0bVarArr.length) {
                            ArrayList arrayList4 = arrayList3;
                            if (i0bVarArr[i27].b(((Integer) arrayList3.get(i6)).intValue(), i5) != null) {
                                i25 = i27;
                                z = true;
                            }
                            i27++;
                            arrayList3 = arrayList4;
                        }
                        i6++;
                        size = i26;
                    }
                    if (z) {
                        this.U0 = true;
                        if (n0bVar3 != null) {
                            n0bVar3.f();
                        }
                        if (un9Var4 != null) {
                            un9Var4.f();
                        }
                        if (un9Var3 != null) {
                            un9Var3.f();
                        }
                        if (h0bVar != null) {
                            h0bVar.X(false);
                        }
                        if (un9Var2 != null) {
                            un9Var2.f();
                        }
                        if (c0bVar != null) {
                            c0bVar.f();
                        }
                        if (un9Var != null) {
                            un9Var.f();
                        }
                        if (i25 == 0 || i25 == 1 || i25 == 2 || i25 == 4) {
                            M0(true);
                        }
                    }
                    Q(i25);
                    return;
                }
                if (longValue2 != O0.id) {
                    return;
                }
            } else if (longValue2 != 0) {
                return;
            }
            i5 = 0;
            ArrayList arrayList32 = (ArrayList) objArr[0];
            size = arrayList32.size();
            i6 = 0;
            z = false;
            int i252 = -1;
            while (i6 < size) {
            }
            if (z) {
            }
            Q(i252);
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != j) {
                return;
            }
            ArrayList arrayList5 = (ArrayList) objArr[1];
            boolean B2 = cm3.B(j);
            int i28 = 0;
            boolean z2 = false;
            while (i28 < arrayList5.size()) {
                hh7 hh7Var4 = (hh7) arrayList5.get(i28);
                if (hh7.r1(hh7Var4.k) == null || hh7Var4.A5()) {
                    arrayList = arrayList5;
                    n0bVar = n0bVar3;
                } else {
                    int i0 = c57.i0(hh7Var4.k);
                    n0bVar = n0bVar3;
                    if (i0 == -1) {
                        return;
                    }
                    i0b i0bVar9 = i0bVarArr[i0];
                    arrayList = arrayList5;
                    if (i0bVar9.l) {
                        if (i0bVar9.a(hh7Var4, hh7.E0(hh7Var4.k) == j ? 0 : 1, true, B2)) {
                            this.O0[i0] = 1;
                            z2 = true;
                        }
                    }
                }
                i28++;
                arrayList5 = arrayList;
                n0bVar3 = n0bVar;
            }
            n0b n0bVar4 = n0bVar3;
            boolean z3 = true;
            if (z2) {
                this.U0 = true;
                int i29 = 0;
                while (i29 < pzaVarArr.length) {
                    int i30 = pzaVarArr[i29].y;
                    un9 un9Var5 = i30 == 0 ? n0bVar4 : i30 == z3 ? un9Var4 : i30 == 2 ? un9Var3 : i30 == 3 ? h0bVar : i30 == 4 ? un9Var2 : i30 == 5 ? un9Var : i30 == 15 ? c0bVar : null;
                    if (un9Var5 != null) {
                        un9Var5.b();
                        n0bVar4.f();
                        un9Var4.f();
                        un9Var3.f();
                        h0bVar.X(false);
                        un9Var2.f();
                        c0bVar.f();
                        un9Var.f();
                    }
                    i29++;
                    z3 = true;
                }
                S1(z3);
                return;
            }
            return;
        }
        if (i == q28.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.V0) {
                int i31 = l.longValue() == j ? 0 : 1;
                for (i0b i0bVar10 : i0bVarArr) {
                    i0bVar10.d(i31, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i32 = q28.j2;
        int i33 = q28.h2;
        int i34 = q28.i2;
        if (i == i32 || i == i34 || i == i33) {
            if (i != i33 && i != i34) {
                if (((hh7) objArr[0]).T == 0) {
                    for (int i35 = 0; i35 < pzaVarArr.length; i35++) {
                        int childCount = pzaVarArr[i35].h.getChildCount();
                        for (int i36 = 0; i36 < childCount; i36++) {
                            View childAt2 = pzaVarArr[i35].h.getChildAt(i36);
                            if (childAt2 instanceof nwa) {
                                nwa nwaVar2 = (nwa) childAt2;
                                if (nwaVar2.getMessage() != null) {
                                    nwaVar2.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i37 = 0; i37 < pzaVarArr.length; i37++) {
                pza pzaVar3 = pzaVarArr[i37];
                if (pzaVar3 != null && (cyaVar = pzaVar3.h) != null) {
                    int childCount2 = cyaVar.getChildCount();
                    for (int i38 = 0; i38 < childCount2; i38++) {
                        View childAt3 = pzaVarArr[i37].h.getChildAt(i38);
                        if (childAt3 instanceof nwa) {
                            nwa nwaVar3 = (nwa) childAt3;
                            if (nwaVar3.getMessage() != null) {
                                nwaVar3.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == q28.G5) {
            gob gobVar = (gob) objArr[0];
            dza dzaVar = this.S;
            if (dzaVar == null || gobVar != dzaVar.s) {
                fza fzaVar = this.T;
                if (fzaVar == null || gobVar != fzaVar.s) {
                    Iterator it = this.b2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        s0b s0bVar = (s0b) it.next();
                        if (s0bVar.c.s == gobVar) {
                            i4 = s0bVar.a;
                            break;
                        }
                    }
                } else {
                    i4 = 9;
                }
            } else {
                i4 = 8;
            }
            pza Q = Q(i4);
            if (Q != null) {
                if (Q.b != (gobVar.g() > 0)) {
                    Q.b = gobVar.g() > 0;
                    H1(Q, true);
                }
            }
            if (Q != null) {
                an.t2(Q.h);
                if (Q.h.getLayoutManager() instanceof vh6) {
                    pn9 pn9Var = Q.h;
                    A(Q, pn9Var, (vh6) pn9Var.getLayoutManager());
                }
            }
            jza jzaVar = this.s1;
            if (jzaVar != null) {
                jzaVar.c0();
                return;
            }
            return;
        }
        if (i == q28.E5) {
            for (pza pzaVar4 : pzaVarArr) {
                if (pzaVar4 != null && pzaVar4.h != null && m0(pzaVar4.y)) {
                    if (!o0() || pzaVar4.h.getAdapter() == null) {
                        for (int i39 = 0; i39 < pzaVar4.h.getChildCount(); i39++) {
                            View childAt4 = pzaVar4.h.getChildAt(i39);
                            if (childAt4 instanceof w0b) {
                                w0b w0bVar2 = (w0b) childAt4;
                                hp hpVar = w0bVar2.T;
                                if (!w0bVar2.h0 || (hh7Var = w0bVar2.n) == null || (storyItem = hh7Var.l) == null || (storyViews = storyItem.views) == null) {
                                    w0bVar2.R = false;
                                    hpVar.t("", false, true);
                                } else {
                                    int i40 = storyViews.views_count;
                                    w0bVar2.R = i40 > 0;
                                    hpVar.t(an.p0(i40, 0), true, true);
                                }
                            }
                        }
                    } else {
                        an.t2(pzaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == q28.l3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.J.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i41 = q28.m3;
        e0b e0bVar = this.K;
        if (i == i41) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                e0bVar.F(true);
                S1(true);
                z();
                Y0();
                return;
            }
            return;
        }
        if (i == q28.r) {
            e0bVar.F(true);
            return;
        }
        if (i == q28.M3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == q28.d4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                hza hzaVar = this.Q;
                if (hzaVar != null) {
                    TLRPC.ChatFull chatFull = hzaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i42 = 0; i42 < hzaVar.d.participants.participants.size(); i42++) {
                            hzaVar.d.participants.participants.get(i42).setRank(longValue4, str);
                        }
                    }
                    for (pza pzaVar5 : pzaVarArr) {
                        if (pzaVar5.y == 7) {
                            an.a4(pzaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i43 = 0; i43 < pzaVarArr.length; i43++) {
                if (pzaVarArr[i43].h.getAdapter() == c0bVar) {
                    cya cyaVar7 = pzaVarArr[i43].h;
                    ArrayList arrayList6 = c0bVar.n;
                    for (int i44 = 0; i44 < arrayList6.size(); i44++) {
                        hh7 hh7Var5 = (hh7) arrayList6.get(i44);
                        if (hh7Var5 != null && hh7Var5.H1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = hh7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                hh7.r6(tL_messageMediaPoll, pollResults);
                                c0bVar.g(i44);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qya qyaVar = this.z0;
        if (qyaVar != null) {
            canvas.save();
            canvas.translate(qyaVar.getX(), qyaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        nya nyaVar = this.I0;
        if (nyaVar != null) {
            int i = nyaVar.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(nyaVar.getX(), nyaVar.getY());
                nyaVar.setDrawOverlay(true);
                nyaVar.draw(canvas);
                nyaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof pza) && this.V1 < this.T1) {
            canvas.save();
            canvas.clipRect(0, -this.V1, getWidth(), getHeight() + this.U1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != this.I0 || this.G0 != null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        pza[] pzaVarArr = this.b0;
        float top = pzaVarArr[0].getTop();
        yxa yxaVar = this.P;
        if (yxaVar != null && ((i = pzaVarArr[0].y) == 8 || z0(i))) {
            top -= yxaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + an.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final void e1(String str) {
        boolean I3 = an.I3(str);
        e eVar = this.k1;
        if (I3) {
            dl.n0(eVar, str, true, true);
        } else {
            f31.u(eVar.getParentActivity(), str);
        }
    }

    public final void f(View view) {
        pza[] pzaVarArr = this.b0;
        addView(view, Math.max(indexOfChild(pzaVarArr[0]), indexOfChild(pzaVarArr[1])) + 1, hyg.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        return this.k1.getConnectionsManager().getConnectionState() == 3;
    }

    public int f1() {
        return -1;
    }

    public final SpannableStringBuilder g() {
        if (this.N1 == null) {
            this.N1 = new SpannableStringBuilder();
            boolean o0 = o0();
            SpannableStringBuilder spannableStringBuilder = this.N1;
            if (o0) {
                spannableStringBuilder.append((CharSequence) oo6.M0(2131746266, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new gr2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) oo6.M0(2131744262, null));
            }
        }
        return this.N1;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        hh7 hh7Var;
        TLRPC.Message message;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (true) {
                sparseArrayArr = this.S0;
                if (i3 >= sparseArrayArr[i].size()) {
                    break;
                }
                arrayList.add(Integer.valueOf(sparseArrayArr[i].keyAt(i3)));
                i3++;
            }
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                Object obj = arrayList.get(i4);
                i4++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0 && (hh7Var = (hh7) sparseArrayArr[i].get(num.intValue())) != null && (message = hh7Var.k) != null && message.noforwards) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return z;
            }
        }
        return z;
    }

    public final void g1(ArrayList arrayList, boolean z) {
        dza dzaVar = this.S;
        if (dzaVar == null || dzaVar.s == null) {
            return;
        }
        e eVar = this.k1;
        if (z && arrayList.size() > eVar.getMessagesController().r4.F2.f()) {
            w50.w(oo6.G(eVar.getMessagesController().r4.F2.f(), "StoriesPinLimit", new Object[0]), w51.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        gob gobVar = dzaVar.s;
        int i = gobVar.c;
        ArrayList arrayList2 = gobVar.g;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        boolean z2 = true;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Integer num = (Integer) arrayList.get(size);
            num.getClass();
            if (z) {
                if (!arrayList3.contains(num)) {
                    arrayList3.add(0, num);
                }
            } else if (arrayList3.contains(num)) {
                arrayList3.remove(num);
            }
        }
        boolean z3 = arrayList3.size() > wp7.w1(i).r4.F2.f();
        if (!z3) {
            boolean z4 = arrayList2.size() != arrayList3.size();
            if (!z4) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        break;
                    }
                    if (arrayList2.get(i3) != arrayList3.get(i3)) {
                        z4 = true;
                        break;
                    }
                    i3++;
                }
            }
            if (z4) {
                arrayList2.clear();
                arrayList2.addAll(arrayList3);
                gobVar.d(true);
                uhd uhdVar = new uhd();
                uhdVar.id.addAll(arrayList2);
                uhdVar.peer = wp7.w1(i).n1(gobVar.d);
                ConnectionsManager.getInstance(i).sendRequest(uhdVar, new bj2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            w50.w(oo6.G(eVar.getMessagesController().r4.F2.f(), "StoriesPinLimit", new Object[0]), w51.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            w51.b0(eVar).I(R.raw.ic_pin, an.X2(oo6.G(arrayList.size(), "StoriesPinned", new Object[0])), oo6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            w50.w(oo6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), w51.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public SparseArray<hh7> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        pza pzaVar;
        pza pzaVar2;
        gob gobVar;
        gob gobVar2;
        float f = 1.0f;
        pza[] pzaVarArr = this.b0;
        if (pzaVarArr != null && (pzaVar = pzaVarArr[0]) != null && (pzaVar2 = pzaVarArr[1]) != null && pzaVar.r != null && pzaVar2.r != null) {
            int i = pzaVar.y;
            int i3 = pzaVar2.y;
            boolean z = z0(i) || i == 8;
            boolean z2 = z0(i3) || i3 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - pzaVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - pzaVarArr[1].r.getVisibilityFactor();
                q0b B1 = B1(pzaVarArr[0].y);
                if (i == 8 || (B1 != null && (gobVar2 = B1.s) != null && gobVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                q0b B12 = B1(i3);
                if (i3 != 8 && (B12 == null || (gobVar = B12.s) == null || gobVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return an.V1(visibilityFactor, f, Math.abs(pzaVarArr[0].getTranslationX() / pzaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        pza[] pzaVarArr = this.b0;
        pza pzaVar = pzaVarArr[1];
        if (pzaVar != null && pzaVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return pzaVarArr[1].y;
            }
            if (Math.abs(pzaVarArr[1].getTranslationX()) < pzaVarArr[1].getMeasuredWidth() / 2.0f) {
                return pzaVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public pn9 getCurrentListView() {
        bza bzaVar;
        pza pzaVar = this.b0[0];
        int i = pzaVar.y;
        return i == 13 ? this.N.getCurrentListView() : i == 14 ? this.O.getCurrentListView() : (i != 12 || (bzaVar = this.M) == null) ? pzaVar.h : bzaVar.a.E0;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.i1[0].q;
    }

    public TextView getSaveItem() {
        return this.h0;
    }

    public t7 getSearchItem() {
        return this.e0;
    }

    public ti9 getSearchOptionsItem() {
        return this.j0;
    }

    public int getSectionContentAboveTop() {
        if (this.R1) {
            return Math.min(this.V1, this.T1);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.z0.getCurrentTabId();
        yxa yxaVar = this.P;
        if (yxaVar != null && currentTabId == 8) {
            int currentAlbumId = yxaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return z1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public TL_stories.MediaArea getStoriesArea() {
        return null;
    }

    public String getStoriesHashtag() {
        return null;
    }

    public String getStoriesHashtagUsername() {
        return null;
    }

    @Deprecated
    public float getTabProgress() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i >= pzaVarArr.length) {
                return f;
            }
            pza pzaVar = pzaVarArr[i];
            if (pzaVar != null) {
                f = ((1.0f - Math.abs(pzaVar.getTranslationX() / getWidth())) * pzaVar.y) + f;
            }
            i++;
        }
    }

    public ArrayList<jrd> getThemeDescriptions() {
        ArrayList<jrd> arrayList = new ArrayList<>();
        arrayList.add(new jrd(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.t6));
        int i = fqd.t8;
        arrayList.add(new jrd(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        t7 t7Var = this.l0;
        if (t7Var != null) {
            arrayList.add(new jrd(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        }
        t7 t7Var2 = this.k0;
        if (t7Var2 != null) {
            arrayList.add(new jrd(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = fqd.s8;
        ImageView imageView = this.t0;
        arrayList.add(new jrd(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (ird) null, i3));
        arrayList.add(new jrd(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
        arrayList.add(new jrd(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (ird) null, fqd.pi));
        qya qyaVar = this.z0;
        arrayList.add(new jrd(qyaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.oi));
        arrayList.add(new jrd(qyaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.ni));
        arrayList.add(new jrd(qyaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.qi));
        nya nyaVar = this.I0;
        if (nyaVar != null) {
            arrayList.add(new jrd(nyaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ird) null, fqd.p7));
            arrayList.add(new jrd(nyaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (ird) null, fqd.o7));
            arrayList.add(new jrd(nyaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ird) null, fqd.s7));
            arrayList.add(new jrd(nyaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (ird) null, fqd.u7));
        }
        final int i4 = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i4 >= pzaVarArr.length) {
                return arrayList;
            }
            ird irdVar = new ird() { // from class: mxa
                @Override // ird
                public final void b() {
                    pza[] pzaVarArr2 = t0b.this.b0;
                    int i5 = i4;
                    cya cyaVar = pzaVarArr2[i5].h;
                    if (cyaVar != null) {
                        int childCount = cyaVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = pzaVarArr2[i5].h.getChildAt(i6);
                            if (childAt instanceof x0b) {
                                x0b x0bVar = (x0b) childAt;
                                for (int i7 = 0; i7 < 6; i7++) {
                                    x0bVar.a[i7].e.invalidate();
                                }
                            } else if (childAt instanceof qb9) {
                                ((qb9) childAt).u(0);
                            } else if (childAt instanceof xde) {
                                ((xde) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // ird
                public final void a(float f) {
                }
            };
            arrayList.add(new jrd(pzaVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.m8));
            arrayList.add(new jrd(pzaVarArr[i4].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.c6));
            arrayList.add(new jrd(pzaVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.W6));
            int i5 = fqd.b6;
            arrayList.add(new jrd(pzaVarArr[i4].h, 0, new Class[]{tn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ird) null, i5));
            arrayList.add(new jrd(pzaVarArr[i4].h, 0, new Class[]{xde.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, irdVar, fqd.h6));
            arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, irdVar, fqd.I7));
            arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, irdVar, fqd.J7));
            arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, irdVar, fqd.K7));
            arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, irdVar, fqd.L7));
            arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, irdVar, fqd.M7));
            arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, irdVar, fqd.N7));
            arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, irdVar, fqd.O7));
            int i6 = fqd.c7;
            arrayList.add(new jrd(pzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{rwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i6));
            int i7 = fqd.e7;
            arrayList.add(new jrd(pzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{rwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i7));
            arrayList.add(new jrd(pzaVarArr[i4].h, 8, new Class[]{rwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (ird) null, fqd.ij));
            arrayList.add(new jrd(pzaVarArr[i4].h, 0, new Class[]{tn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ird) null, i5));
            arrayList.add(new jrd(pzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{nwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i6));
            arrayList.add(new jrd(pzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{nwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i7));
            arrayList.add(new jrd(pzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{uwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i6));
            arrayList.add(new jrd(pzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{uwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i7));
            arrayList.add(new jrd(pzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{x0b.class}, (Paint) null, (Drawable[]) null, irdVar, i6));
            arrayList.add(new jrd(pzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{x0b.class}, (Paint) null, (Drawable[]) null, irdVar, i7));
            arrayList.add(new jrd(pzaVarArr[i4].h, 0, new Class[]{k13.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (ird) null, fqd.ui));
            arrayList.add(new jrd(pzaVarArr[i4].h, TLObject.FLAG_13, new Class[]{k13.class}, (Paint) null, (Drawable[]) null, irdVar, i6));
            arrayList.add(new jrd(pzaVarArr[i4].h, TLObject.FLAG_14, new Class[]{k13.class}, (Paint) null, (Drawable[]) null, irdVar, i7));
            arrayList.add(new jrd(pzaVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (ird) null, fqd.V6));
            arrayList.add(new jrd(pzaVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.A6));
            arrayList.add(new jrd(pzaVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.s6));
            i4++;
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(sza szaVar, e eVar, long j, int i) {
        byte b = 0;
        String p = j > 0 ? nee.p(wp7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j))) : xg2.K(wp7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        cz6.w(sb, wp7.w1(eVar.getCurrentAccount()).S2, "/", p, "/a/");
        sb.append(i);
        szaVar.a2(R.drawable.media_share, new hxa(this, sb.toString(), eVar, b), oo6.M0(2131744241, null), false, true);
    }

    public final boolean h0(int i) {
        if (i == 0) {
            return true;
        }
        if (((i == 8 || z0(i)) && TextUtils.isEmpty(getStoriesHashtag())) || i == 9 || i == 11 || i == 13) {
            return true;
        }
        return i == 14 && this.O != null;
    }

    public final boolean h1(MotionEvent motionEvent, boolean z) {
        pza pzaVar;
        uxa uxaVar;
        int closestTab = getClosestTab();
        qya qyaVar = this.z0;
        int i = -1;
        int i3 = qyaVar.S.get(qyaVar.n + (z ? 1 : -1), -1);
        yxa yxaVar = this.P;
        if (yxaVar != null) {
            if (z0(closestTab) || closestTab == 8) {
                pne pneVar = yxaVar.b;
                i = pneVar.f0.get(pneVar.J + (z ? 1 : -1), -1);
            } else if (z0(i3) || i3 == 8) {
                i = yxaVar.getCurrentAlbumId();
            }
            if (i == 0) {
                i3 = 8;
            } else if (i > 0) {
                i3 = z1(i).a;
            }
        }
        if (i3 >= 0) {
            if (this.e0 == null || q()) {
                this.f0 = W(0.0f);
                P1(0.0f);
            } else {
                setSearchItemVisibility(y0() ? 8 : 4);
                this.f0 = 0.0f;
            }
            if ((!this.M0 || getSelectedTab() != 11) && (!p() || !this.r1 || (getClosestTab() != 8 && !z0(getClosestTab())))) {
                pza[] pzaVarArr = this.b0;
                pza pzaVar2 = pzaVarArr[0];
                if (pzaVar2 != null && pzaVar2.y == 13 && (uxaVar = this.N) != null) {
                    ot0 ot0Var = uxaVar.n;
                    if (!z) {
                    }
                }
                pza pzaVar3 = pzaVarArr[0];
                vxa vxaVar = this.O;
                if (pzaVar3 != null && pzaVar3.y == 14 && vxaVar != null) {
                    ot0 ot0Var2 = vxaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (pzaVar = pzaVarArr[0]) == null || pzaVar.y != 13) && ((vxaVar == null || !vxaVar.h()) && (yxaVar == null || !yxaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    qyaVar.setEnabled(false);
                    pza pzaVar4 = pzaVarArr[1];
                    pzaVar4.y = i3;
                    pzaVar4.setVisibility(0);
                    this.a1 = z;
                    D1(true);
                    if (z) {
                        pzaVarArr[1].setTranslationX(pzaVarArr[0].getMeasuredWidth());
                    } else {
                        pzaVarArr[1].setTranslationX(-pzaVarArr[0].getMeasuredWidth());
                    }
                    Z0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void i(sza szaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = szaVar.a2(R.drawable.msg_zoomin, new Runnable(this) { // from class: gxa
            public final /* synthetic */ t0b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                t0b t0bVar = this.b;
                switch (b2) {
                    case 0:
                        t0bVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        t0bVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, oo6.M0(2131748289, null), false, false);
        final byte b2 = 1;
        viewArr[1] = szaVar.a2(R.drawable.msg_zoomout, new Runnable(this) { // from class: gxa
            public final /* synthetic */ t0b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                t0b t0bVar = this.b;
                switch (b22) {
                    case 0:
                        t0bVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        t0bVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, oo6.M0(2131748288, null), false, false);
        View view = viewArr[0];
        if (view != null) {
            view.setEnabled(s());
            viewArr[0].setAlpha(s() ? 1.0f : 0.5f);
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            view2.setEnabled(t());
            viewArr[1].setAlpha(t() ? 1.0f : 0.5f);
        }
    }

    public final boolean i0() {
        ArrayList arrayList;
        vxa vxaVar = this.O;
        if (vxaVar != null && vxaVar.h()) {
            return vxaVar.g();
        }
        yxa yxaVar = this.P;
        if (yxaVar == null || !yxaVar.f) {
            return false;
        }
        if (yxaVar.a()) {
            return true;
        }
        q0b reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.y1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void j(cya cyaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = cyaVar.getChildCount();
        View view = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = cyaVar.getChildAt(i3);
            if (childAt instanceof ht4) {
                view = childAt;
            }
        }
        if (view != null) {
            cyaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new vya(this, cyaVar, sparseBooleanArray, (ht4) view, i));
    }

    public final void j0() {
        an.r(this.D0);
        yn1 yn1Var = this.B0;
        if (yn1Var.getTag() == null) {
            return;
        }
        yn1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(yn1Var, (Property<yn1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(yn1Var, (Property<yn1, Float>) View.TRANSLATION_Y, (-an.M(48.0f)) + this.F0));
        this.C0.setInterpolator(c93.g);
        this.C0.addListener(new sya(this, (byte) 0));
        this.C0.start();
    }

    public final void j1(un9 un9Var) {
        if (un9Var instanceof n0b) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (un9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        c0b c0bVar = this.y;
        if (un9Var == c0bVar) {
            c0bVar.r = null;
        }
    }

    @Override // ql3
    public final void k(ul3 ul3Var) {
        e eVar = this.k1;
        if (eVar == null || !eVar.getMessagesController().S1().J(ul3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        gvb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = ul3Var.getDialogId();
        vob a = vob.a((pn9) ul3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) ? an.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    @Override // ql3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof rq5);
    }

    public final void l1(int i) {
        qya qyaVar;
        if (this.C1 || (qyaVar = this.z0) == null) {
            return;
        }
        this.R0 = true;
        qyaVar.h(null, i, qyaVar.T.get(i));
    }

    public final void m(boolean z) {
        ti9 ti9Var = this.j0;
        if (ti9Var == null || this.M1 == z) {
            return;
        }
        this.M1 = z;
        if (z || ti9Var.getAnimatedDrawable().e0 >= 20) {
            ti9Var.getAnimatedDrawable().L(this.M1 ? 50 : 100);
        } else {
            ti9Var.getAnimatedDrawable().L(0);
        }
        ti9Var.getAnimatedDrawable().start();
    }

    public final void m1(float f, int i) {
        qya qyaVar = this.z0;
        if (qyaVar != null) {
            qyaVar.j(f, z0(i) ? 8 : i);
        }
        yxa yxaVar = this.P;
        if (yxaVar != null) {
            pne pneVar = yxaVar.b;
            if (z0(i)) {
                pneVar.h(f, y1(i));
            } else if (i == 8) {
                pneVar.h(f, 0);
            }
        }
    }

    public final void n() {
        int i = this.S1;
        int i3 = this.e2;
        q1((an.M(6.666f) + i) - m2, this.G0);
        int i4 = i + i3;
        q1(i4, this.z0);
        q1(i4, this.s0);
        q1(an.M(52.0f) + i + i3, this.B0);
        q1(an.M(4.0f) + i + i3, this.A0);
        q1(an.M(48.0f) + i + i3, this.P);
        if (this.a2 != i3) {
            this.a2 = i3;
            Runnable runnable = this.Z1;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public boolean n0() {
        return false;
    }

    public final void n1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i >= pzaVarArr.length) {
                if (this.d == 0) {
                    hza hzaVar = this.Q;
                    hzaVar.d = chatFull;
                    hzaVar.e = arrayList;
                }
                S1(true);
                for (int i3 = 0; i3 < pzaVarArr.length; i3++) {
                    pza pzaVar = pzaVarArr[i3];
                    if (pzaVar.y == 7 && pzaVar.h.getAdapter() != null) {
                        an.t2(pzaVarArr[i3].h);
                    }
                }
                return;
            }
            pza pzaVar2 = pzaVarArr[i];
            if (pzaVar2.y == 7 && pzaVar2.h.getAdapter() != null && pzaVarArr[i].h.getAdapter().b() != 0 && this.k1.getMessagesController().S1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean o0() {
        TLRPC.User b2;
        long j = this.c1;
        return j > 0 && (b2 = wp7.w1(this.k1.getCurrentAccount()).b2(Long.valueOf(j))) != null && b2.bot;
    }

    public final void o1(int i, int i3, int i4, int i5) {
        byte b = 1;
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        n();
        vxa vxaVar = this.O;
        if (vxaVar != null) {
            if (vxaVar.Q != i3 || vxaVar.R != i4) {
                vxaVar.Q = i3;
                vxaVar.R = i4;
                vxaVar.setClipChildren(i3 == 0 && i4 == 0);
                vxaVar.h.setClipChildren(i3 == 0 && i4 == 0);
                vxaVar.q();
            }
            J1();
        }
        for (pza pzaVar : this.b0) {
            if (pzaVar != null) {
                pzaVar.setClipChildren(false);
                M1(pzaVar);
                setPageOverscan(pzaVar.h);
                int paddingTop = pzaVar.h.getPaddingTop();
                cya cyaVar = pzaVar.h;
                int paddingLeft = cyaVar.getPaddingLeft();
                cya cyaVar2 = pzaVar.h;
                int U = U(pzaVar.y);
                cyaVar2.k3 = U;
                int paddingRight = pzaVar.h.getPaddingRight();
                cya cyaVar3 = pzaVar.h;
                int T = T(y0());
                cyaVar3.l3 = T;
                cyaVar.setPadding(paddingLeft, U, paddingRight, T);
                int paddingTop2 = paddingTop - pzaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    an.K(pzaVar.h, new bxa(pzaVar, paddingTop2, b));
                }
                pzaVar.r.setPadding(0, i, 0, i5);
                bza bzaVar = this.M;
                if (bzaVar != null && bzaVar.getParent() == pzaVar) {
                    q1(an.M(56.0f) + i, bzaVar);
                }
                uxa uxaVar = this.N;
                if (uxaVar != null && uxaVar.getParent() == pzaVar) {
                    q1(i, uxaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i >= pzaVarArr.length) {
                return;
            }
            cya cyaVar = pzaVarArr[i].h;
            if (cyaVar != null) {
                cyaVar.getViewTreeObserver().addOnPreDrawListener(new wya(this, i, b));
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return D() || this.z0.L || onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        t0b t0bVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        jza jzaVar = this.s1;
        int i6 = 0;
        int height = jzaVar.d() != null ? jzaVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i3);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt == null || childAt.getVisibility() == 8) {
                t0bVar = this;
                i4 = i;
            } else if (childAt instanceof pza) {
                t0bVar = this;
                i4 = i;
                t0bVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                cya cyaVar = ((pza) childAt).h;
                cyaVar.setPadding(cyaVar.getPaddingLeft(), cyaVar.i3, cyaVar.getPaddingRight(), cyaVar.j3);
            } else {
                t0bVar = this;
                i4 = i;
                i5 = i3;
                t0bVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                i6++;
                this = t0bVar;
                i = i4;
                i3 = i5;
            }
            i5 = i3;
            i6++;
            this = t0bVar;
            i = i4;
            i3 = i5;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.C1) {
            e eVar = this.k1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).i() && !D() && !s0()) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.q1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.q1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    ls5 ls5Var = this.t1;
                    if (ls5Var != null) {
                        ls5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.m1 && !this.n1) {
                    if (motionEvent.getY() >= an.M(90.0f) + this.S1) {
                        this.l1 = motionEvent.getPointerId(0);
                        this.n1 = true;
                        this.o1 = (int) motionEvent.getX();
                        this.p1 = (int) motionEvent.getY();
                        this.q1.clear();
                        return this.m1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.l1) {
                    int x = (int) (motionEvent.getX() - this.o1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.p1);
                    boolean z = this.m1;
                    pza[] pzaVarArr = this.b0;
                    if (z && (!this.a1 ? x < 0 : x > 0)) {
                        if (!h1(motionEvent, x < 0)) {
                            this.n1 = true;
                            this.m1 = false;
                            pzaVarArr[0].setTranslationX(0.0f);
                            pzaVarArr[1].setTranslationX(this.a1 ? pzaVarArr[0].getMeasuredWidth() : -pzaVarArr[0].getMeasuredWidth());
                            m1(0.0f, pzaVarArr[1].y);
                            Z0(getTabProgress());
                        }
                    }
                    if (this.n1 && !this.m1) {
                        if (Math.abs(x) >= an.d1(true, 0.3f) && Math.abs(x) > abs) {
                            h1(motionEvent, x < 0);
                        }
                    } else if (this.m1) {
                        pzaVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            pzaVarArr[1].setTranslationX(pzaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            pzaVarArr[1].setTranslationX(x - pzaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / pzaVarArr[0].getMeasuredWidth();
                        if (q()) {
                            this.f0 = W(abs2);
                            P1(abs2);
                            float V = V(abs2);
                            this.g0 = V;
                            this.i0.setVisibility((V == 0.0f || !q() || n0()) ? 4 : 0);
                        } else {
                            this.f0 = 0.0f;
                        }
                        L1(false);
                        m1(abs2, pzaVarArr[1].y);
                        Z0(getTabProgress());
                        Y0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.l1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    x1(motionEvent);
                }
                return this.m1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean o0 = o0();
        long j = this.c1;
        e eVar = this.k1;
        if (o0) {
            TLRPC.User b2 = wp7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j));
            return b2 != null && b2.bot && b2.bot_can_edit;
        }
        if (y0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().S1().g(j);
    }

    public final boolean p0() {
        e eVar;
        if (this.W0 == null || (eVar = this.k1) == null) {
            return false;
        }
        return xg2.V(eVar.getMessagesController().O0(Long.valueOf(this.W0.id)));
    }

    public final void p1(int i, boolean z) {
        this.r0.a(i, z);
        o3b o3bVar = this.f;
        if (o3bVar != null) {
            o3bVar.Z(i, z);
        }
    }

    public boolean q() {
        return !(this instanceof rq5);
    }

    public final boolean q0() {
        if (u0()) {
            return true;
        }
        int closestTab = getClosestTab();
        if (p() && this.r1) {
            return closestTab == 8 || closestTab == 13 || z0(closestTab);
        }
        return false;
    }

    public void r1(boolean z) {
        if (this.r1 != z) {
            this.r1 = z;
            W0();
            o3b o3bVar = this.f;
            if (o3bVar != null) {
                if (z) {
                    R1();
                    o3bVar.h0();
                } else {
                    o3bVar.L();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.E1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            byte b = 0;
            LinearLayout linearLayout = this.s0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.E1 = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.E1.setDuration(180L);
            this.E1.addListener(new tya(b, this, z));
            this.E1.start();
            if (z) {
                R1();
            }
        }
    }

    public final boolean s() {
        pza pzaVar;
        pza[] pzaVarArr = this.b0;
        if (pzaVarArr != null && (pzaVar = pzaVarArr[0]) != null) {
            boolean m0 = m0(pzaVar.y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean s0() {
        pza[] pzaVarArr = this.b0;
        if (pzaVarArr == null) {
            return false;
        }
        for (pza pzaVar : pzaVarArr) {
            if (pzaVar != null && pzaVar.e()) {
                return true;
            }
        }
        return false;
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        TLRPC.ChatFull chatFull2 = this.W0;
        boolean z = chatFull2 != null && chatFull2.stories_pinned_available;
        this.W0 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.V0 == 0) {
                this.V0 = -j;
                int i = 0;
                while (true) {
                    i0b[] i0bVarArr = this.i1;
                    if (i >= i0bVarArr.length) {
                        break;
                    }
                    if (i0bVarArr[i].b[1].size() == 0) {
                        i0b i0bVar = i0bVarArr[i];
                        i0bVar.j[1] = this.W0.migrated_from_max_id;
                        i0bVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.W0;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        qya qyaVar = this.z0;
        if (qyaVar != null) {
            qyaVar.setInitialTabId(n0() ? 9 : 8);
        }
        S1(true);
        D1(false);
    }

    public void setCommonGroupsCount(int i) {
        if (this.d == 0) {
            this.O0[6] = i;
        }
        S1(true);
        z();
    }

    public void setForwardRestrictedHint(ls5 ls5Var) {
        this.t1 = ls5Var;
    }

    public void setMergeDialogId(long j) {
        this.V0 = j;
    }

    public void setNewMediaCounts(int[] iArr) {
        int[] iArr2;
        int i = 0;
        while (true) {
            iArr2 = this.O0;
            if (i > 6 || iArr2[i] >= 0) {
                break;
            } else {
                i++;
            }
        }
        System.arraycopy(iArr, 0, iArr2, 0, 6);
        S1(true);
        z();
        if (this.Q0 != -1) {
            int[] iArr3 = this.j1.a;
            if (iArr3[0] >= 0 && iArr3[1] >= 0) {
                qya qyaVar = this.z0;
                int currentTabId = qyaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && p0() && currentTabId != qyaVar.getFirstTabId()) {
                    int firstTabId = qyaVar.getFirstTabId();
                    qyaVar.setInitialTabId(firstTabId);
                    this.b0[0].y = firstTabId;
                    D1(false);
                }
                this.Q0 = -1;
            }
        }
        if (iArr2[0] >= 0) {
            M0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.Z1 = runnable;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i3, int i4, int i5) {
        this.B1 = i3;
        int i6 = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i6 >= pzaVarArr.length) {
                break;
            }
            pzaVarArr[i6].setTranslationY(this.B1);
            i6++;
        }
        bq3 bq3Var = this.G0;
        if (bq3Var == null) {
            nya nyaVar = this.I0;
            if (nyaVar != null) {
                nyaVar.setTranslationY(an.M(48.0f) + i3);
            }
        } else if (bq3Var != null) {
            bq3Var.setTranslationY(this.B1);
        }
        this.F0 = i3;
        yn1 yn1Var = this.B0;
        yn1Var.setTranslationY((yn1Var.getTag() == null ? -an.M(48.0f) : 0) + this.F0);
    }

    public void setPagesGlassEngine(da5 da5Var) {
        this.W1 = da5Var;
        vxa vxaVar = this.O;
        if (vxaVar != null) {
            vxaVar.setGlassEngine(da5Var);
        }
        for (pza pzaVar : this.b0) {
            if (pzaVar != null) {
                pzaVar.h.setCaptureSectionsDecoratorAllowed(true);
                da5Var.b(pzaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            pza[] pzaVarArr = this.b0;
            if (pzaVarArr != null) {
                for (pza pzaVar : pzaVarArr) {
                    if (pzaVar != null) {
                        cya cyaVar = pzaVar.h;
                        int paddingLeft = cyaVar.getPaddingLeft();
                        cya cyaVar2 = pzaVar.h;
                        int i3 = cyaVar2.i3;
                        int paddingRight = cyaVar2.getPaddingRight();
                        cya cyaVar3 = pzaVar.h;
                        int T = T(y0());
                        cyaVar3.l3 = T;
                        cyaVar.setPadding(paddingLeft, i3, paddingRight, T);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.V1 != i) {
            this.V1 = i;
            invalidate();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setPinnedToTop(boolean z) {
        if (this.a == z) {
            return;
        }
        w();
        this.a = z;
        int i = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i >= pzaVarArr.length) {
                return;
            }
            H1(pzaVarArr[i], true);
            i++;
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        TLRPC.UserFull userFull2 = this.X0;
        boolean z = userFull2 != null && userFull2.stories_pinned_available;
        this.X0 = userFull;
        S1(true);
        if (userFull == null || z == userFull.stories_pinned_available) {
            return;
        }
        l1(8);
    }

    public void setVisibleHeight(int i) {
        int M;
        this.D1 = i;
        int i3 = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i3 >= pzaVarArr.length) {
                break;
            }
            mya myaVar = pzaVarArr[i3].r;
            int measuredHeight = getMeasuredHeight();
            pza pzaVar = pzaVarArr[i3];
            mya myaVar2 = pzaVar.r;
            int i4 = pzaVar.y;
            boolean z = i4 == 8 || z0(i4);
            int M2 = an.M(12.0f) + an.M(48.0f) + this.S1 + (z ? an.M(42.0f) : 0);
            if (myaVar2.a.getMeasuredHeight() > 0) {
                M = myaVar2.a.getMeasuredHeight();
            } else {
                M = an.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, an.M(30.0f) + (((M2 << 1) + M) - (myaVar2.getPaddingTop() - myaVar2.getPaddingBottom()))))) / 2.0f;
            myaVar.setTranslationY(f);
            pzaVarArr[i3].n.setTranslationY(-f);
            i3++;
        }
        uxa uxaVar = this.N;
        if (uxaVar != null) {
            uxaVar.setVisibleHeight(i);
        }
        vxa vxaVar = this.O;
        if (vxaVar != null) {
            vxaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        pza pzaVar;
        pza[] pzaVarArr = this.b0;
        if (pzaVarArr != null && (pzaVar = pzaVarArr[0]) != null && (!this.d1 || !m0(pzaVar.y))) {
            boolean m0 = m0(pzaVarArr[0].y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        pza[] pzaVarArr = this.b0;
        pza pzaVar = pzaVarArr[0];
        return (pzaVar == null || pzaVar.h.getFastScroll() == null || !pzaVarArr[0].h.getFastScroll().n) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t1(int i, boolean z) {
        int i3;
        pza Q;
        tza tzaVar;
        if (z && getY() != 0.0f && this.c) {
            return;
        }
        if (z && m0(i) && X(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.c1);
        bundle.putLong("topic_id", this.d);
        i0b[] i0bVarArr = this.i1;
        if (z && (Q = Q(0)) != null) {
            ArrayList arrayList = i0bVarArr[0].e;
            int K0 = Q.s.K0();
            if (K0 >= 0) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        tzaVar = null;
                        break;
                    } else {
                        if (K0 <= ((tza) arrayList.get(i4)).b) {
                            tzaVar = (tza) arrayList.get(i4);
                            break;
                        }
                        i4++;
                    }
                }
                if (tzaVar == null) {
                    tzaVar = (tza) w50.g(1, arrayList);
                }
                if (tzaVar != null) {
                    i3 = tzaVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    hb1 hb1Var = new hb1(i0bVarArr[0].q, i3, bundle);
                    hb1Var.Q = new zk8(this, (byte) 20);
                    this.k1.presentFragment(hb1Var);
                }
            }
        }
        i3 = 0;
        if (i != 9) {
        }
        hb1 hb1Var2 = new hb1(i0bVarArr[0].q, i3, bundle);
        hb1Var2.Q = new zk8(this, (byte) 20);
        this.k1.presentFragment(hb1Var2);
    }

    public final boolean u0() {
        vxa vxaVar = this.O;
        if (vxaVar != null && vxaVar.h()) {
            return true;
        }
        yxa yxaVar = this.P;
        return yxaVar != null && yxaVar.f;
    }

    public final void u1(int i) {
        int y1 = y1(getClosestTab());
        yxa yxaVar = this.P;
        if (y1 != i) {
            if (yxaVar != null) {
                yxaVar.b.f(i, yxaVar.d.i(i));
                return;
            }
            return;
        }
        yxaVar.setReorderingAlbums(true);
        s0b z1 = z1(i);
        r0b r0bVar = z1.c;
        pza Q = Q(z1.a);
        if (Q == null) {
            return;
        }
        cya cyaVar = Q.h;
        for (int i3 = 0; i3 < cyaVar.getChildCount(); i3++) {
            View childAt = cyaVar.getChildAt(i3);
            if (childAt instanceof w0b) {
                ((w0b) childAt).l(true, true);
            }
        }
        if (r0bVar != null) {
            if (!r0bVar.y) {
                r0bVar.y = true;
            }
            this.y1 = r0bVar.P();
        }
        L1(true);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.v1.a(d0(fqd.X5));
            yf0 yf0Var = this.u0;
            if (yf0Var != null) {
                yf0Var.a(d0(fqd.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(d0(fqd.s8));
            }
            F1();
            invalidate();
            for (pza pzaVar : this.b0) {
                if (pzaVar != null && pzaVar.P) {
                    pzaVar.invalidate();
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final boolean v0(int i) {
        return i == 7 ? this.s1.f0() : (w0() || i == 0 || m0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    public final void v1() {
        int i = 0;
        while (true) {
            pza[] pzaVarArr = this.b0;
            if (i >= pzaVarArr.length) {
                return;
            }
            int childCount = pzaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = pzaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof k13) {
                    ImageReceiver photoImage = ((k13) childAt).getPhotoImage();
                    if (i == 0) {
                        photoImage.x0 = true;
                        photoImage.v0(false);
                    } else {
                        photoImage.x0 = false;
                        photoImage.w0();
                    }
                }
            }
            i++;
        }
    }

    public final void w() {
        vh5 vh5Var;
        View[] viewPages;
        uxa uxaVar = this.N;
        if (uxaVar != null && (viewPages = uxaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof yt0) {
                    ((yt0) view).h.c();
                }
            }
        }
        pza[] pzaVarArr = this.b0;
        if (pzaVarArr != null) {
            for (pza pzaVar : pzaVarArr) {
                if (pzaVar != null && (vh5Var = pzaVar.O) != null) {
                    vh5Var.c();
                }
            }
        }
    }

    public boolean w0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void w1(boolean z) {
        s0b z1 = z1(y1(getClosestTab()));
        r0b r0bVar = z1.c;
        if (r0bVar != null && r0bVar.s != null) {
            ArrayList P = r0bVar.P();
            ArrayList arrayList = this.y1;
            boolean z2 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.y1 == null || z2) {
                    r0bVar.s.C(P, true);
                }
            } else if (z2) {
                r0bVar.s.C(this.y1, false);
                r0bVar.f();
            }
        }
        this.y1 = null;
        yxa yxaVar = this.P;
        if (z) {
            yxaVar.setReorderingAlbums(false);
        } else {
            yxaVar.d(false, false);
        }
        pza Q = Q(z1.a);
        if (Q != null) {
            cya cyaVar = Q.h;
            for (int i = 0; i < cyaVar.getChildCount(); i++) {
                View childAt = cyaVar.getChildAt(i);
                if (childAt instanceof w0b) {
                    ((w0b) childAt).l(false, true);
                }
            }
        }
        if (r0bVar == null || !r0bVar.y) {
            return;
        }
        r0bVar.y = false;
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        uxa uxaVar;
        bza bzaVar;
        vxa vxaVar;
        pza[] pzaVarArr = this.b0;
        int length = pzaVarArr.length;
        for (int i = 0; i < length; i++) {
            pza pzaVar = pzaVarArr[i];
            if (pzaVar != null && pzaVar.getVisibility() == 0) {
                if (pzaVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (tne.c(pzaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        pzaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (pzaVar.y == 14 && (vxaVar = this.O) != null && vxaVar.getParent() == pzaVar) {
                    for (View view : vxaVar.h.getViewPages()) {
                        if ((view instanceof la9) && view.getVisibility() == 0) {
                            za zaVar = ((la9) view).f;
                            rn0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    pn9 currentListView = (pzaVar.y == 12 && (bzaVar = this.M) != null && bzaVar.getParent() == pzaVar) ? bzaVar.a.E0 : (pzaVar.y == 13 && (uxaVar = this.N) != null && uxaVar.getParent() == pzaVar) ? uxaVar.getCurrentListView() : pzaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        rn0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public boolean x0() {
        return false;
    }

    public final void x1(MotionEvent motionEvent) {
        float f;
        float f2;
        float measuredWidth;
        VelocityTracker velocityTracker = this.q1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.J0);
            byte b = 1;
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.q1.getXVelocity();
                f2 = this.q1.getYVelocity();
                if (!this.m1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    h1(motionEvent, f < 0.0f);
                }
            }
            if (this.m1) {
                pza[] pzaVarArr = this.b0;
                float x = pzaVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                this.b1 = Math.abs(x) < ((float) pzaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new gfa(this, (byte) 11));
                boolean z = this.b1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(pzaVarArr[0], (Property<pza, Float>) property, 0.0f), ObjectAnimator.ofFloat(pzaVarArr[1], (Property<pza, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(pzaVarArr[0], (Property<pza, Float>) property, 0.0f), ObjectAnimator.ofFloat(pzaVarArr[1], (Property<pza, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = pzaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(pzaVarArr[0], (Property<pza, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(pzaVarArr[1], (Property<pza, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(pzaVarArr[0], (Property<pza, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(pzaVarArr[1], (Property<pza, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.Y0.setInterpolator(j2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (an.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.Y0.setDuration(Math.max(q28.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.Y0.addListener(new sya(this, b));
                this.Y0.start();
                this.Z0 = true;
                this.m1 = false;
                Y0();
            } else {
                this.n1 = false;
                setHeaderEnabled(true);
                this.z0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.q1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.q1 = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y() {
        t0b t0bVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        pza Q = Q(0);
        if (Q != null && Q.getMeasuredHeight() > 0 && Q.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(Q.getMeasuredWidth(), Q.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                lk4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.x1 = true;
                Q.h.draw(new Canvas(bitmap2));
                View view = new View(Q.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                Q.addView(view);
                t0bVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new x32(t0bVar, view, Q, bitmap2, (byte) 5)).start();
                Q.h.setAlpha(0.0f);
                Q.h.animate().alpha(1.0f).setUpdateListener(new gfa(Q, (byte) 12)).setDuration(200L).start();
                l0b l0bVar = t0bVar.j1;
                int[] iArr = l0bVar.c;
                arrayList = l0bVar.n[0].a;
                i0b[] i0bVarArr = t0bVar.i1;
                i0b i0bVar = i0bVarArr[0];
                int[] iArr2 = i0bVar.f;
                iArr2[1] = 0;
                b = i0bVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                i0bVar.h = false;
                long j = t0bVar.c1;
                t0bVar.B0(0, !cm3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                t0bVar.M0(false);
                t0bVar.s1.c0();
                boolean B = cm3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    hh7 hh7Var = (hh7) arrayList.get(i);
                    i0b i0bVar2 = i0bVarArr[0];
                    byte b2 = i0bVar2.q;
                    if (b2 == 0) {
                        i0bVar2.a(hh7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (hh7.d4(hh7Var.k)) {
                            i0bVarArr[0].a(hh7Var, 0, false, B);
                        }
                    } else if (!hh7.d4(hh7Var.k)) {
                        i0bVarArr[0].a(hh7Var, 0, false, B);
                    }
                }
            }
        }
        t0bVar = this;
        l0b l0bVar2 = t0bVar.j1;
        int[] iArr3 = l0bVar2.c;
        arrayList = l0bVar2.n[0].a;
        i0b[] i0bVarArr2 = t0bVar.i1;
        i0b i0bVar3 = i0bVarArr2[0];
        int[] iArr22 = i0bVar3.f;
        iArr22[1] = 0;
        b = i0bVar3.q;
        if (b != 0) {
        }
        i0bVar3.h = false;
        long j3 = t0bVar.c1;
        t0bVar.B0(0, !cm3.B(j3) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        t0bVar.M0(false);
        t0bVar.s1.c0();
        boolean B2 = cm3.B(j3);
        while (i < arrayList.size()) {
        }
    }

    public boolean y0() {
        return false;
    }

    public final int y1(int i) {
        s0b A1 = A1(i);
        if (A1 == null) {
            return -1;
        }
        return A1.b;
    }

    public final void z() {
        qya qyaVar = this.z0;
        if (qyaVar.e(qyaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = qyaVar.getFirstTabId();
        qyaVar.setInitialTabId(firstTabId);
        this.b0[0].y = firstTabId;
        D1(false);
        int[] iArr = this.j1.a;
        this.Q0 = (iArr[0] < 0 || iArr[1] < 0) ? qyaVar.getCurrentTabId() : -1;
    }

    public final s0b z1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        s0b s0bVar = (s0b) hashMap.get(valueOf);
        if (s0bVar != null) {
            return s0bVar;
        }
        s0b s0bVar2 = new s0b(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), s0bVar2);
        this.c2.put(Integer.valueOf(s0bVar2.a), Integer.valueOf(i));
        return s0bVar2;
    }

    public void Q0() {
    }

    public void W0() {
    }

    @Override // ql3
    public final void r() {
    }

    public void P0(SparseArray sparseArray) {
    }

    public void X0(boolean z) {
    }

    public int i1(int i) {
        return i;
    }

    @Override // ql3
    public final void o(ul3 ul3Var) {
    }

    @Override // ql3
    public final void u(ul3 ul3Var) {
    }

    @Override // ql3
    public final void v(ul3 ul3Var) {
    }
}
