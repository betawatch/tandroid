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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class s1b extends FrameLayout implements hrd, a38, rl3, io9 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final fm3 j2 = new fm3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = an.M(7.0f);
    public static final int m2 = an.M(7.0f) + an.M(14.0f);
    public final nza A0;
    public final q4b A1;
    public final zn1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final yxa D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final cq3 G0;
    public long G1;
    public final j0b H;
    public final FrameLayout H0;
    public boolean H1;
    public final h0b I;
    public final mza I0;
    public int I1;
    public final f0b J;
    public final int J0;
    public final xza J1;
    public final d1b K;
    public final Paint K0;
    public fpb K1;
    public final e1b L;
    public boolean L0;
    public float L1;
    public final a0b M;
    public boolean M0;
    public boolean M1;
    public final tya N;
    public jm9 N0;
    public SpannableStringBuilder N1;
    public final uya O;
    public final int[] O0;
    public int O1;
    public final xya P;
    public int P0;
    public go0 P1;
    public final g0b Q;
    public int Q0;
    public jo0 Q1;
    public final e76 R;
    public boolean R0;
    public boolean R1;
    public final c0b S;
    public final SparseArray[] S0;
    public int S1;
    public final e0b T;
    public int T0;
    public int T1;
    public final p0b U;
    public boolean U0;
    public int U1;
    public final p0b V;
    public long V0;
    public int V1;
    public final p0b W;
    public TLRPC.ChatFull W0;
    public ea5 W1;
    public TLRPC.UserFull X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final m0b a0;
    public boolean a1;
    public int a2;
    public final it4 b;
    public final o0b[] b0;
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
    public final n4b f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final eza g1;
    public int g2;
    public final u4b h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final h1b[] i1;
    public final tj9 j0;
    public final k1b j1;
    public final t7 k0;
    public final e k1;
    public final t7 l0;
    public int l1;
    public final t7 m0;
    public boolean m1;
    public final m1b n;
    public final t7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final g1b r;
    public final NumberTextView r0;
    public boolean r1;
    public final f1b s;
    public final LinearLayout s0;
    public final i0b s1;
    public final ImageView t0;
    public ns5 t1;
    public final yf0 u0;
    public final krd u1;
    public final ArrayList v0;
    public final bb5 v1;
    public final f1b w;
    public final ArrayList w0;
    public final t5f w1;
    public final f1b x;
    public final ArrayList x0;
    public boolean x1;
    public final b1b y;
    public final ArrayList y0;
    public ArrayList y1;
    public final pza z0;
    public p89 z1;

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
    /* JADX WARN: Type inference failed for: r1v0, types: [a38, android.view.View, android.view.ViewGroup, java.lang.Object, s1b] */
    /* JADX WARN: Type inference failed for: r1v1, types: [s1b] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewGroup, s1b] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, android.view.ViewGroup, cq3, jo] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.view.View, mea, nza] */
    /* JADX WARN: Type inference failed for: r4v23, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r55v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v37, types: [vn9] */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [go0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s1b(Context context, long j, k1b k1bVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i3, int i4, e eVar, i0b i0bVar, int i5, krd krdVar, go0 go0Var) {
        super(context);
        int[] iArr;
        e7c e7cVar;
        int i6;
        h1b[] h1bVarArr;
        int i7;
        nza nzaVar;
        int i8;
        d1b d1bVar;
        float f;
        float f2;
        u4b u4bVar;
        t7 t7Var;
        boolean o0;
        n4b n4bVar;
        boolean z;
        ?? r8;
        int i9;
        int i10;
        ?? r14;
        o0b[] o0bVarArr;
        xya xyaVar;
        ?? r142;
        ?? r1;
        xya xyaVar2;
        boolean z2;
        int i11;
        int i12;
        o0b o0bVar;
        zya zyaVar;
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
        krd krdVar2 = krdVar;
        r12.b0 = new o0b[2];
        r12.v0 = new ArrayList(10);
        r12.w0 = new ArrayList(10);
        r12.x0 = new ArrayList(10);
        r12.y0 = new ArrayList(10);
        r12.D0 = new yxa(r12, (byte) 15);
        r12.E0 = new ArrayList();
        r12.K0 = new Paint();
        r12.Q0 = -1;
        r12.S0 = new SparseArray[]{new SparseArray(), new SparseArray()};
        r12.d1 = false;
        r12.e1 = false;
        r12.f1 = new int[]{3, 3};
        r12.g1 = new eza(r12);
        r12.h1 = -5.0f;
        r12.i1 = new h1b[9];
        r12.F1 = new SparseArray();
        r12.I1 = -1;
        r12.J1 = new xza(r12);
        r12.L1 = 0.0f;
        r12.V1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        r12.Y1 = new RectF();
        r12.a2 = -1;
        r12.b2 = new HashMap();
        r12.c2 = new HashMap();
        r12.f2 = true;
        bb5 bb5Var = new bb5();
        r12.v1 = bb5Var;
        bb5Var.a(r12.d0(ord.X5));
        go0 go0Var2 = go0Var == null ? new go0(bb5Var, bb5Var, bb5Var) : go0Var;
        r12.c = i5;
        r12.u1 = krdVar2;
        it4 it4Var = new it4(context2, krdVar2);
        r12.b = it4Var;
        it4Var.setIsSingleCell(true);
        TLRPC.User b2 = eVar.getMessagesController().b2(Long.valueOf(j3));
        r12.j1 = k1bVar;
        r12.s1 = i0bVar;
        int[] iArr2 = k1bVar.c;
        long j4 = k1bVar.s;
        r12.d = j4;
        int[] iArr3 = {iArr2[0], iArr2[1], iArr2[2], iArr2[3], iArr2[4], iArr2[5], j4 == 0 ? i : 0, iArr2[7], iArr2[8]};
        r12.O0 = iArr3;
        if (userFull != null) {
            e7cVar = userFull.main_tab;
        } else {
            if (chatFull2 == null) {
                iArr = iArr3;
                e7cVar = null;
                go0 go0Var3 = go0Var2;
                if (i3 != 14 || i3 == 10 || i3 == 11 || i3 == 6) {
                    r12.P0 = i3;
                } else if (b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit) {
                    r12.P0 = 13;
                } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                    r12.P0 = 8;
                } else if (e7cVar == e7c.h && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || r12.y0()))) {
                    r12.P0 = 8;
                } else if (e7cVar != e7c.c || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
                    if (e7cVar == e7c.a) {
                        int i19 = iArr[1];
                        i13 = -1;
                        if (i19 == -1 || i19 > 0) {
                            r12.P0 = 1;
                        }
                    } else {
                        i13 = -1;
                    }
                    if (e7cVar == e7c.b && ((i18 = iArr[5]) == i13 || i18 > 0)) {
                        r12.P0 = 5;
                    } else if (e7cVar == e7c.d && ((i17 = iArr[3]) == i13 || i17 > 0)) {
                        r12.P0 = 3;
                    } else if (e7cVar == e7c.f && ((i16 = iArr[4]) == i13 || i16 > 0)) {
                        r12.P0 = 4;
                    } else if (e7cVar == e7c.n && ((i15 = iArr[2]) == i13 || i15 > 0)) {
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
                        if (yg2.V(eVar.getMessagesController().O0(Long.valueOf(-j3)))) {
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
                                    int[] iArr6 = k1bVar.a;
                                    r12.Q0 = (iArr6[0] >= 0 || iArr6[c] < 0) ? r12.P0 : -1;
                                }
                            }
                            c = 1;
                            r12.P0 = i14;
                            int[] iArr62 = k1bVar.a;
                            r12.Q0 = (iArr62[0] >= 0 || iArr62[c] < 0) ? r12.P0 : -1;
                        } else {
                            c = 1;
                        }
                        i14 = 14;
                        r12.P0 = i14;
                        int[] iArr622 = k1bVar.a;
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
                    h1bVarArr = r12.i1;
                    if (i6 < h1bVarArr.length) {
                        break;
                    }
                    h1bVarArr[i6] = new h1b();
                    r12.i1[i6].j[0] = dm3.B(r12.c1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
                    r12.i1[i6].j[1] = Integer.MAX_VALUE;
                    r12.L(i6);
                    if (r12.V0 != 0 && r12.W0 != null && r12.i1[i6].b[1].size() == 0) {
                        h1b h1bVar = r12.i1[i6];
                        h1bVar.j[1] = r12.W0.migrated_from_max_id;
                        h1bVar.i[1] = false;
                    }
                    i6++;
                }
                r12.k1 = eVar;
                r12.e = eVar.getActionBar();
                r12.f = eVar.getSimpleActionBar();
                int[] iArr7 = r12.f1;
                int f1 = r12.f1() > 0 ? pxa.p1 : r12.f1();
                iArr7[0] = f1 > 6 ? Math.max(1, f1) : f1 == 7 ? 6 : 9;
                int[] iArr8 = r12.f1;
                int f12 = r12.f1() > 0 ? pxa.q1 : r12.f1();
                iArr8[1] = f12 > 6 ? Math.max(1, f12) : f12 == 7 ? 6 : 9;
                e38 notificationCenter = eVar.getNotificationCenter();
                notificationCenter.getClass();
                t5f t5fVar = new t5f(notificationCenter, (a38) r12);
                t5fVar.b(e38.X);
                t5fVar.b(e38.v);
                t5fVar.b(1);
                t5fVar.b(e38.J);
                t5fVar.b(e38.h2);
                t5fVar.b(e38.i2);
                t5fVar.b(e38.j2);
                t5fVar.b(e38.G5);
                t5fVar.b(e38.E5);
                t5fVar.b(e38.l3);
                t5fVar.b(e38.m3);
                t5fVar.b(e38.r);
                t5fVar.b(e38.M3);
                t5fVar.b(e38.d4);
                t5fVar.b(e38.h1);
                r12.w1 = t5fVar;
                for (i7 = 0; i7 < 10; i7++) {
                    if (i3 == 4) {
                        oza ozaVar = new oza(r12, context2, krdVar2);
                        ozaVar.a0.b();
                        r12.x0.add(ozaVar);
                    }
                }
                r12.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
                r12.M0 = false;
                r12.N0 = null;
                nzaVar = r12.A0;
                if (nzaVar != null) {
                    nzaVar.g(false);
                }
                r12.L0 = false;
                Drawable drawable = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
                r12.p0 = drawable;
                qsd.x(r12, drawable, ord.V6, krdVar2, PorterDuff.Mode.MULTIPLY);
                pza pzaVar = r12.z0;
                int currentTabId = pzaVar == null ? pzaVar.getCurrentTabId() : i3;
                r12.z0 = H(context);
                for (i8 = 1; i8 >= 0; i8--) {
                    r12.S0[i8].clear();
                }
                r12.T0 = 0;
                r12.E0.clear();
                d1bVar = r12.K;
                if (d1bVar != null) {
                    d1bVar.x.clear();
                }
                if (r12 instanceof tq5) {
                    n4b n4bVar2 = r12.f;
                    if (n4bVar2 != null) {
                        t4b E = n4bVar2.E();
                        a = E.a(0, R.drawable.outline_header_search);
                        if (!r12.n0() && !r12.w0()) {
                            u4b a2 = E.a(0, R.drawable.ic_ab_other);
                            r12.h = a2;
                            a2.setContentDescription(qo6.L0(2131754834));
                            a2.Y(false, false);
                        }
                        f = 10.0f;
                    } else {
                        s6 y = r12.e.y();
                        y.addOnLayoutChangeListener(new wza(r12));
                        f = 10.0f;
                        if (r12.c1 == r12.k1.getUserConfig().e() && (r12.k1 instanceof xz6) && r12.q()) {
                            r12.d0 = y.a(11, R.drawable.outline_header_search);
                        }
                        a = y.a(0, 0);
                    }
                    t7 K = a.M().K(new zza(r12));
                    r12.e0 = K;
                    nza nzaVar2 = r12.A0;
                    K.setSearchFieldHint(qo6.L0((nzaVar2 != null && nzaVar2.a() && r12.getSelectedTab() == 11) ? 2131745430 : 2131745398));
                    K.setContentDescription(qo6.M0(2131745398, "Search"));
                    if (r12.f != null) {
                        ((u4b) K).Y(false, false);
                    } else {
                        K.setTranslationY(an.M(f));
                        r12.setSearchItemVisibility(r12.y0() ? 8 : 4);
                    }
                } else {
                    f = 10.0f;
                }
                ImageView imageView = new ImageView(context2);
                r12.i0 = imageView;
                imageView.setContentDescription(qo6.M0(2131754834, "AccDescrMoreOptions"));
                imageView.setTranslationY(an.M(f));
                imageView.setVisibility(4);
                if (r12.f == null || r12.n0() || r12.w0()) {
                    f2 = 2.0f;
                } else {
                    f2 = 2.0f;
                    r12.e.addView(imageView, tzg.e(48, 56, 85));
                    tj9 tj9Var = new tj9(context2);
                    r12.j0 = tj9Var;
                    tj9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    tj9Var.e(R.raw.options_to_search, 24, 24);
                    tj9Var.getAnimatedDrawable().J *= 2.0f;
                    tj9Var.getAnimatedDrawable().h = true;
                    qsd.s(tj9Var, ord.s8, krdVar2, PorterDuff.Mode.SRC_IN);
                    tj9Var.setVisibility(8);
                    r12.e.addView(tj9Var, tzg.e(48, 56, 85));
                }
                imageView.setOnClickListener(new xxa(r12, (byte) 0));
                u4bVar = r12.h;
                if (u4bVar != null) {
                    u4bVar.setOnClickListener(new xxa(r12, (byte) 1));
                }
                t7Var = r12.e0;
                if (t7Var != null && r12.f == null) {
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    int i23 = ord.A6;
                    qsd.X(searchField, i23, krdVar2);
                    qsd.D(searchField, ord.Bj, krdVar2);
                    qsd.v(searchField, i23, krdVar2);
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
                int i24 = ord.s8;
                yf0Var.a(r12.d0(i24));
                int i25 = ord.t8;
                qsd.R(imageView2, ord.c0(r12.d0(i25), 1), null, qsd.M(i25), krdVar2);
                imageView2.setContentDescription(qo6.M0(2131751964, "Close"));
                linearLayout.addView(imageView2, new LinearLayout.LayoutParams(an.M(54.0f), -1));
                r12.E0.add(imageView2);
                imageView2.setOnClickListener(new xxa(r12, (byte) 2));
                NumberTextView numberTextView = new NumberTextView(context2);
                r12.r0 = numberTextView;
                numberTextView.setTextSize(18);
                numberTextView.setTypeface(an.o());
                numberTextView.setTextColor(r12.d0(i24));
                linearLayout.addView(numberTextView, tzg.m(1.0f, 0, -1, 18, 0, 0));
                r12.E0.add(numberTextView);
                if (!dm3.B(r12.c1)) {
                    if (!r12.y0()) {
                        r12.l0 = r12.F(context2, e38.m1, R.drawable.msg_message, qo6.L0(2131754873));
                        r12.k0 = r12.F(context2, 100, R.drawable.msg_forward, qo6.L0(2131750505));
                    }
                    t7 F = r12.F(context2, e38.n1, R.drawable.msg_pin, qo6.L0(2131746809));
                    r12.m0 = F;
                    F.setVisibility(8);
                    t7 F2 = r12.F(context2, e38.o1, R.drawable.msg_unpin, qo6.L0(2131743293));
                    r12.n0 = F2;
                    F2.setVisibility(8);
                    r12.I1();
                }
                r12.c0 = r12.F(context2, 101, R.drawable.msg_delete, qo6.M0(2131751521, "Delete"));
                r12.n = new m1b(r12, context2);
                r12.s = new f1b(r12, context2, 1);
                r12.w = new f1b(r12, context2, 2);
                r12.x = new f1b(r12, context2, 4);
                r12.y = new b1b(r12, context2, r12.k1.getCurrentAccount(), r12.k1.getResourceProvider());
                r12.H = new j0b(r12, context2);
                r12.U = new p0b(r12, context2, 1);
                r12.V = new p0b(r12, context2, 4);
                r12.W = new p0b(r12, context2, 3);
                r12.a0 = new m0b(r12, context2);
                r12.I = new h0b(r12, context2);
                r12.J = new f0b(r12, context2);
                r12.K = new d1b(r12, context2);
                r12.L = new e1b(r12, context2);
                if (!r12.y0() && !r12.k0() && r12.d == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", r12.k1.getUserConfig().e());
                    bundle.putInt("chatMode", 3);
                    a0b a0bVar = new a0b(r12, context2, r12.k1.getParentLayout(), bundle);
                    r12.M = a0bVar;
                    long j5 = r12.c1;
                    zx1 zx1Var = a0bVar.a;
                    zx1Var.w4 = j5;
                    zx1Var.zb = true;
                    a0bVar.setClipToOutline(true);
                    a0bVar.setOutlineProvider(new b0b());
                }
                g0b g0bVar = new g0b(r12, context2);
                r12.Q = g0bVar;
                if (r12.d == 0) {
                    g0bVar.e = arrayList;
                    g0bVar.d = currentTabId != 7 ? null : chatFull2;
                }
                r12.S = new c0b(r12, context2);
                r12.R = new e76(new d0b(r12));
                r12.T = new e0b(r12, context2);
                r12.r = new g1b(r12, context2);
                o0 = r12.o0();
                e eVar2 = r12.k1;
                if (!o0) {
                    r12.N = new tya(r12, context2, eVar2, r12.c1);
                } else if ((eVar2 instanceof ProfileActivity) && (n4bVar = r12.f) != null) {
                    q4b D = n4bVar.D(1592593678, qo6.L0(2131745508), null, null);
                    r12.A1 = D;
                    D.a(true, false);
                    D.c(false, false);
                }
                if ((r12.k1 instanceof ProfileActivity) || r12.h0 != null || r12.A1 != null || r12.e == null) {
                    z = true;
                } else {
                    TextView textView = new TextView(context2);
                    r12.h0 = textView;
                    textView.setText(qo6.L0(2131745508).toUpperCase());
                    textView.setTypeface(an.o());
                    int i26 = ord.xi;
                    qsd.X(textView, i26, krdVar2);
                    z = true;
                    textView.setTextSize(1, 15.0f);
                    textView.setGravity(17);
                    qsd.R(textView, ord.c0(ord.q1(0.15f, r12.d0(i26)), 3), null, qsd.K(0.15f, i26), krdVar2);
                    textView.setPadding(an.M(19.0f), 0, an.M(19.0f), 0);
                    r12.e.addView(textView, tzg.e(-2, 56, 85));
                    textView.setOnClickListener(new xxa(r12, (byte) 3));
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
                    uya uyaVar = new uya(r12, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) r12.k1).a(), krdVar2, go0Var4);
                    krdVar2 = krdVar2;
                    r12.O = uyaVar;
                    go0 go0Var5 = r12.P1;
                    if (go0Var5 != null) {
                        uyaVar.k(go0Var5, r12.Q1);
                    }
                    r12.J1();
                    r12.P = new xya(r12, context2, r12.getStoriesController().A(r12.c1, z), new wya(r12, context2, eVar, krdVar2), krdVar2);
                    r8 = go0Var4;
                }
                r12.setWillNotDraw(false);
                int i27 = 0;
                i9 = -1;
                i10 = 0;
                r14 = z;
                while (true) {
                    o0bVarArr = r12.b0;
                    if (i10 < o0bVarArr.length) {
                        break;
                    }
                    if (i10 == 0 && (o0bVar = o0bVarArr[i10]) != null && (zyaVar = o0bVar.s) != null) {
                        i9 = zyaVar.K0();
                        if (i9 != r12.b0[i10].s.A() - r14) {
                            yn9 yn9Var = (yn9) r12.b0[i10].h.N(i9);
                            if (yn9Var != null) {
                                i27 = yn9Var.a.getTop();
                            } else {
                                i9 = -1;
                            }
                        } else {
                            i11 = i27;
                            i9 = -1;
                            yya yyaVar = new yya(r12, context2);
                            r12.addView(yyaVar, tzg.d(-1, -1.0f, 51, 0.0f, r12.O0(), 0.0f, 0.0f));
                            if (i10 == r14) {
                                yyaVar.setTranslationX(an.q.x);
                            }
                            r12.b0[i10] = yyaVar;
                            yyaVar.R = krdVar2;
                            zya zyaVar2 = new zya(r12, yyaVar);
                            yyaVar.s = zyaVar2;
                            zyaVar2.O = new aza(r12, yyaVar);
                            r12.b0[i10].d = new lh3();
                            i12 = i11;
                            r12.b0[i10].d.n(280L);
                            r12.b0[i10].d.o(d93.h);
                            o0b o0bVar2 = r12.b0[i10];
                            o0bVar2.d.m = false;
                            bza bzaVar = new bza(r12, context2, krdVar2, yyaVar, zyaVar2);
                            int i28 = i9;
                            o0bVar2.h = bzaVar;
                            r12.b0[i10].h.setFastScrollEnabled(1);
                            r12.b0[i10].h.setScrollingTouchSlop(1);
                            r12.b0[i10].h.setPinnedSectionOffsetY(-an.M(f2));
                            r12.b0[i10].h.setPadding(0, an.M(54.0f), 0, 0);
                            r12.b0[i10].h.setItemAnimator(null);
                            r12.b0[i10].h.setClipToPadding(false);
                            r12.b0[i10].h.setSectionsType(2);
                            r12.b0[i10].h.setLayoutManager(zyaVar2);
                            o0b o0bVar3 = r12.b0[i10];
                            o0bVar3.addView(o0bVar3.h, tzg.c(-1.0f, -1));
                            r12.b0[i10].h.i(new cza(r12, yyaVar));
                            sh8 sh8Var = new sh8((s1b) r12, yyaVar);
                            xh5 xh5Var = new xh5(yyaVar.h, sh8Var, k2);
                            yyaVar.O = xh5Var;
                            bza bzaVar2 = yyaVar.h;
                            bi5 bi5Var = new bi5(bzaVar2, xh5Var, sh8Var);
                            bzaVar2.s3 = xh5Var;
                            bzaVar2.t3 = bi5Var;
                            yyaVar.h.k(yyaVar.O.d);
                            krdVar2 = krdVar;
                            context2 = context;
                            r12.b0[i10].h.setOnItemClickListener(new lr1(r12, yyaVar, context2, j3, krdVar2, (byte) 1));
                            r12.b0[i10].h.setOnScrollListener(new gza(r12, yyaVar, zyaVar2));
                            r12.b0[i10].h.setOnItemLongClickListener(new hza(r12, yyaVar));
                            if (i10 == 0 || i28 == -1) {
                                i27 = i12;
                            } else {
                                i27 = i12;
                                zyaVar2.g1(i28, i27);
                            }
                            o0b o0bVar4 = r12.b0[i10];
                            o0bVar4.w = new iza(context2, o0bVar4.h);
                            r12.b0[i10].w.setVisibility(8);
                            o0b o0bVar5 = r12.b0[i10];
                            o0bVar5.h.K0(o0bVar5.w, tzg.c(-1.0f, -1));
                            r12.b0[i10].n = new jza(r12, context2, krdVar2, yyaVar);
                            o0b[] o0bVarArr2 = r12.b0;
                            o0bVarArr2[i10].n.x = false;
                            o0bVarArr2[i10].n.setClipToOutline(true);
                            r12.b0[i10].n.setOutlineProvider(new kza());
                            if (i10 == 0) {
                                r12.b0[i10].setVisibility(8);
                            }
                            o0b o0bVar6 = r12.b0[i10];
                            o0bVar6.r = new lza(r12, context2, o0bVar6.n, krdVar2);
                            r12.b0[i10].r.d(8, false);
                            r12.b0[i10].r.setAnimateLayoutChange(true);
                            r12.b0[i10].r.a.addOnLayoutChangeListener(new pn1(r12, (byte) 11));
                            o0b o0bVar7 = r12.b0[i10];
                            o0bVar7.addView(o0bVar7.r, tzg.c(-1.0f, -1));
                            r12.b0[i10].r.setOnTouchListener(new q72((byte) 21));
                            r12.b0[i10].r.e(true, false);
                            r12.b0[i10].r.d.setText(qo6.M0(2131747736, "NoResult"));
                            r12.b0[i10].r.f.setVisibility(8);
                            r12.b0[i10].r.e.setText(qo6.L0(2131745369));
                            r12.b0[i10].r.f.setVisibility(8);
                            o0b o0bVar8 = r12.b0[i10];
                            o0bVar8.r.addView(o0bVar8.n, tzg.d(-1, -1.0f, e38.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                            o0b o0bVar9 = r12.b0[i10];
                            o0bVar9.h.setEmptyView(o0bVar9.r);
                            r12.b0[i10].h.x1(0, true);
                            o0b o0bVar10 = r12.b0[i10];
                            o0bVar10.x = new j97(o0bVar10.h, o0bVar10.s);
                            i10++;
                            i9 = i28;
                            r14 = 1;
                            j3 = j;
                        }
                    }
                    i11 = i27;
                    yya yyaVar2 = new yya(r12, context2);
                    r12.addView(yyaVar2, tzg.d(-1, -1.0f, 51, 0.0f, r12.O0(), 0.0f, 0.0f));
                    if (i10 == r14) {
                    }
                    r12.b0[i10] = yyaVar2;
                    yyaVar2.R = krdVar2;
                    zya zyaVar22 = new zya(r12, yyaVar2);
                    yyaVar2.s = zyaVar22;
                    zyaVar22.O = new aza(r12, yyaVar2);
                    r12.b0[i10].d = new lh3();
                    i12 = i11;
                    r12.b0[i10].d.n(280L);
                    r12.b0[i10].d.o(d93.h);
                    o0b o0bVar22 = r12.b0[i10];
                    o0bVar22.d.m = false;
                    bza bzaVar3 = new bza(r12, context2, krdVar2, yyaVar2, zyaVar22);
                    int i282 = i9;
                    o0bVar22.h = bzaVar3;
                    r12.b0[i10].h.setFastScrollEnabled(1);
                    r12.b0[i10].h.setScrollingTouchSlop(1);
                    r12.b0[i10].h.setPinnedSectionOffsetY(-an.M(f2));
                    r12.b0[i10].h.setPadding(0, an.M(54.0f), 0, 0);
                    r12.b0[i10].h.setItemAnimator(null);
                    r12.b0[i10].h.setClipToPadding(false);
                    r12.b0[i10].h.setSectionsType(2);
                    r12.b0[i10].h.setLayoutManager(zyaVar22);
                    o0b o0bVar32 = r12.b0[i10];
                    o0bVar32.addView(o0bVar32.h, tzg.c(-1.0f, -1));
                    r12.b0[i10].h.i(new cza(r12, yyaVar2));
                    sh8 sh8Var2 = new sh8((s1b) r12, yyaVar2);
                    xh5 xh5Var2 = new xh5(yyaVar2.h, sh8Var2, k2);
                    yyaVar2.O = xh5Var2;
                    bza bzaVar22 = yyaVar2.h;
                    bi5 bi5Var2 = new bi5(bzaVar22, xh5Var2, sh8Var2);
                    bzaVar22.s3 = xh5Var2;
                    bzaVar22.t3 = bi5Var2;
                    yyaVar2.h.k(yyaVar2.O.d);
                    krdVar2 = krdVar;
                    context2 = context;
                    r12.b0[i10].h.setOnItemClickListener(new lr1(r12, yyaVar2, context2, j3, krdVar2, (byte) 1));
                    r12.b0[i10].h.setOnScrollListener(new gza(r12, yyaVar2, zyaVar22));
                    r12.b0[i10].h.setOnItemLongClickListener(new hza(r12, yyaVar2));
                    if (i10 == 0) {
                    }
                    i27 = i12;
                    o0b o0bVar42 = r12.b0[i10];
                    o0bVar42.w = new iza(context2, o0bVar42.h);
                    r12.b0[i10].w.setVisibility(8);
                    o0b o0bVar52 = r12.b0[i10];
                    o0bVar52.h.K0(o0bVar52.w, tzg.c(-1.0f, -1));
                    r12.b0[i10].n = new jza(r12, context2, krdVar2, yyaVar2);
                    o0b[] o0bVarArr22 = r12.b0;
                    o0bVarArr22[i10].n.x = false;
                    o0bVarArr22[i10].n.setClipToOutline(true);
                    r12.b0[i10].n.setOutlineProvider(new kza());
                    if (i10 == 0) {
                    }
                    o0b o0bVar62 = r12.b0[i10];
                    o0bVar62.r = new lza(r12, context2, o0bVar62.n, krdVar2);
                    r12.b0[i10].r.d(8, false);
                    r12.b0[i10].r.setAnimateLayoutChange(true);
                    r12.b0[i10].r.a.addOnLayoutChangeListener(new pn1(r12, (byte) 11));
                    o0b o0bVar72 = r12.b0[i10];
                    o0bVar72.addView(o0bVar72.r, tzg.c(-1.0f, -1));
                    r12.b0[i10].r.setOnTouchListener(new q72((byte) 21));
                    r12.b0[i10].r.e(true, false);
                    r12.b0[i10].r.d.setText(qo6.M0(2131747736, "NoResult"));
                    r12.b0[i10].r.f.setVisibility(8);
                    r12.b0[i10].r.e.setText(qo6.L0(2131745369));
                    r12.b0[i10].r.f.setVisibility(8);
                    o0b o0bVar82 = r12.b0[i10];
                    o0bVar82.r.addView(o0bVar82.n, tzg.d(-1, -1.0f, e38.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    o0b o0bVar92 = r12.b0[i10];
                    o0bVar92.h.setEmptyView(o0bVar92.r);
                    r12.b0[i10].h.x1(0, true);
                    o0b o0bVar102 = r12.b0[i10];
                    o0bVar102.x = new j97(o0bVar102.h, o0bVar102.s);
                    i10++;
                    i9 = i282;
                    r14 = 1;
                    j3 = j;
                }
                xyaVar = r12.P;
                if (xyaVar != null) {
                    r12.addView(xyaVar, tzg.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
                }
                zn1 zn1Var = new zn1(context2);
                r12.B0 = zn1Var;
                zn1Var.b0((int) (System.currentTimeMillis() / 1000), false, false);
                zn1Var.setAlpha(0.0f);
                zn1Var.setOverrideBackgroundColor(ord.hd);
                zn1Var.setTranslationY(-an.M(48.0f));
                r12.addView(zn1Var, tzg.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
                for (o0b o0bVar11 : r12.b0) {
                    ?? fastScroll = o0bVar11.h.getFastScroll();
                    if (fastScroll != 0) {
                        fastScroll.a(r8, r12.f != null ? r1g.m(krdVar2) : r1g.o(krdVar2));
                    }
                }
                if (r12.I()) {
                    jo0 m = r12.f != null ? r1g.m(krdVar2) : r1g.o(krdVar2);
                    ?? cq3Var = new cq3(context2);
                    r12.G0 = cq3Var;
                    int M = an.M(11.0f);
                    int i29 = m2;
                    cq3Var.setPadding(M, i29, an.M(11.0f), i29);
                    eo0 b = r8.b(cq3Var, m);
                    b.s(an.M(24.0f));
                    b.r(an.M(7.0f));
                    cq3Var.setBlurredBackground(b);
                    FrameLayout frameLayout = new FrameLayout(context2);
                    r12.H0 = frameLayout;
                    cq3Var.addView(frameLayout);
                    cq3Var.j(frameLayout, true, false);
                    cq3Var.setOnAnimatedHeightChangedListener(new yxa(r12, (byte) 0));
                    mza mzaVar = new mza(r12, context2, eVar, this, krdVar2);
                    r12.I0 = mzaVar;
                    frameLayout.addView(mzaVar);
                    cq3Var.setCallFragmentContextView(mzaVar);
                    r12.addView(cq3Var, tzg.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
                    mzaVar.setDelegate(new zxa(r12));
                    eo0 b3 = r8.b(r12.z0, m);
                    g19.s(b3, an.M(18.0f), 6.666f);
                    r12.z0.setPadding(0, an.M(7.0f), 0, an.M(7.0f));
                    r12.z0.setClipToPadding(false);
                    r12.z0.setBackground(null);
                    r12.z0.setBlurredBackground(b3);
                    r12.z0.setOpen(false);
                    r12.addView(r12.z0, tzg.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
                    Context context3 = r12.getContext();
                    e eVar4 = r12.k1;
                    ?? nzaVar3 = new nza(r12, context3, eVar4, eVar4.getCurrentAccount(), r12.k0() ? 0L : r12.c1, krdVar);
                    ?? r13 = r12;
                    r13.A0 = nzaVar3;
                    nzaVar3.d(r8, m);
                    nzaVar3.setShown(0.0f);
                    r13.addView(nzaVar3, tzg.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
                    if (r13.f == null) {
                        eo0 b4 = r8.b(r13.s0, m);
                        g19.s(b4, an.M(18.0f), 6.666f);
                        r13.s0.setBackground(b4);
                        z2 = false;
                        r13.s0.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                        r13.addView(r13.s0, tzg.e(-1, 50, 51));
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
                xyaVar2 = r1.P;
                if (xyaVar2 != null || i4 <= 0) {
                }
                xyaVar2.setInitialTabId(i4);
                return;
            }
            e7cVar = chatFull2.main_tab;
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
            h1bVarArr = r12.i1;
            if (i6 < h1bVarArr.length) {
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
        e38 notificationCenter2 = eVar.getNotificationCenter();
        notificationCenter2.getClass();
        t5f t5fVar2 = new t5f(notificationCenter2, (a38) r12);
        t5fVar2.b(e38.X);
        t5fVar2.b(e38.v);
        t5fVar2.b(1);
        t5fVar2.b(e38.J);
        t5fVar2.b(e38.h2);
        t5fVar2.b(e38.i2);
        t5fVar2.b(e38.j2);
        t5fVar2.b(e38.G5);
        t5fVar2.b(e38.E5);
        t5fVar2.b(e38.l3);
        t5fVar2.b(e38.m3);
        t5fVar2.b(e38.r);
        t5fVar2.b(e38.M3);
        t5fVar2.b(e38.d4);
        t5fVar2.b(e38.h1);
        r12.w1 = t5fVar2;
        while (i7 < 10) {
        }
        r12.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        r12.M0 = false;
        r12.N0 = null;
        nzaVar = r12.A0;
        if (nzaVar != null) {
        }
        r12.L0 = false;
        Drawable drawable2 = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
        r12.p0 = drawable2;
        qsd.x(r12, drawable2, ord.V6, krdVar2, PorterDuff.Mode.MULTIPLY);
        pza pzaVar2 = r12.z0;
        if (pzaVar2 == null) {
        }
        r12.z0 = H(context);
        while (i8 >= 0) {
        }
        r12.T0 = 0;
        r12.E0.clear();
        d1bVar = r12.K;
        if (d1bVar != null) {
        }
        if (r12 instanceof tq5) {
        }
        ImageView imageView3 = new ImageView(context2);
        r12.i0 = imageView3;
        imageView3.setContentDescription(qo6.M0(2131754834, "AccDescrMoreOptions"));
        imageView3.setTranslationY(an.M(f));
        imageView3.setVisibility(4);
        if (r12.f == null) {
        }
        f2 = 2.0f;
        imageView3.setOnClickListener(new xxa(r12, (byte) 0));
        u4bVar = r12.h;
        if (u4bVar != null) {
        }
        t7Var = r12.e0;
        if (t7Var != null) {
            EditTextBoldCursor searchField2 = t7Var.getSearchField();
            int i232 = ord.A6;
            qsd.X(searchField2, i232, krdVar2);
            qsd.D(searchField2, ord.Bj, krdVar2);
            qsd.v(searchField2, i232, krdVar2);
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
        int i242 = ord.s8;
        yf0Var2.a(r12.d0(i242));
        int i252 = ord.t8;
        qsd.R(imageView22, ord.c0(r12.d0(i252), 1), null, qsd.M(i252), krdVar2);
        imageView22.setContentDescription(qo6.M0(2131751964, "Close"));
        linearLayout2.addView(imageView22, new LinearLayout.LayoutParams(an.M(54.0f), -1));
        r12.E0.add(imageView22);
        imageView22.setOnClickListener(new xxa(r12, (byte) 2));
        NumberTextView numberTextView2 = new NumberTextView(context2);
        r12.r0 = numberTextView2;
        numberTextView2.setTextSize(18);
        numberTextView2.setTypeface(an.o());
        numberTextView2.setTextColor(r12.d0(i242));
        linearLayout2.addView(numberTextView2, tzg.m(1.0f, 0, -1, 18, 0, 0));
        r12.E0.add(numberTextView2);
        if (!dm3.B(r12.c1)) {
        }
        r12.c0 = r12.F(context2, 101, R.drawable.msg_delete, qo6.M0(2131751521, "Delete"));
        r12.n = new m1b(r12, context2);
        r12.s = new f1b(r12, context2, 1);
        r12.w = new f1b(r12, context2, 2);
        r12.x = new f1b(r12, context2, 4);
        r12.y = new b1b(r12, context2, r12.k1.getCurrentAccount(), r12.k1.getResourceProvider());
        r12.H = new j0b(r12, context2);
        r12.U = new p0b(r12, context2, 1);
        r12.V = new p0b(r12, context2, 4);
        r12.W = new p0b(r12, context2, 3);
        r12.a0 = new m0b(r12, context2);
        r12.I = new h0b(r12, context2);
        r12.J = new f0b(r12, context2);
        r12.K = new d1b(r12, context2);
        r12.L = new e1b(r12, context2);
        if (!r12.y0()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", r12.k1.getUserConfig().e());
            bundle2.putInt("chatMode", 3);
            a0b a0bVar2 = new a0b(r12, context2, r12.k1.getParentLayout(), bundle2);
            r12.M = a0bVar2;
            long j52 = r12.c1;
            zx1 zx1Var2 = a0bVar2.a;
            zx1Var2.w4 = j52;
            zx1Var2.zb = true;
            a0bVar2.setClipToOutline(true);
            a0bVar2.setOutlineProvider(new b0b());
        }
        g0b g0bVar2 = new g0b(r12, context2);
        r12.Q = g0bVar2;
        if (r12.d == 0) {
        }
        r12.S = new c0b(r12, context2);
        r12.R = new e76(new d0b(r12));
        r12.T = new e0b(r12, context2);
        r12.r = new g1b(r12, context2);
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
            o0bVarArr = r12.b0;
            if (i10 < o0bVarArr.length) {
            }
            o0b o0bVar622 = r12.b0[i10];
            o0bVar622.r = new lza(r12, context2, o0bVar622.n, krdVar2);
            r12.b0[i10].r.d(8, false);
            r12.b0[i10].r.setAnimateLayoutChange(true);
            r12.b0[i10].r.a.addOnLayoutChangeListener(new pn1(r12, (byte) 11));
            o0b o0bVar722 = r12.b0[i10];
            o0bVar722.addView(o0bVar722.r, tzg.c(-1.0f, -1));
            r12.b0[i10].r.setOnTouchListener(new q72((byte) 21));
            r12.b0[i10].r.e(true, false);
            r12.b0[i10].r.d.setText(qo6.M0(2131747736, "NoResult"));
            r12.b0[i10].r.f.setVisibility(8);
            r12.b0[i10].r.e.setText(qo6.L0(2131745369));
            r12.b0[i10].r.f.setVisibility(8);
            o0b o0bVar822 = r12.b0[i10];
            o0bVar822.r.addView(o0bVar822.n, tzg.d(-1, -1.0f, e38.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            o0b o0bVar922 = r12.b0[i10];
            o0bVar922.h.setEmptyView(o0bVar922.r);
            r12.b0[i10].h.x1(0, true);
            o0b o0bVar1022 = r12.b0[i10];
            o0bVar1022.x = new j97(o0bVar1022.h, o0bVar1022.s);
            i10++;
            i9 = i282;
            r14 = 1;
            j3 = j;
        }
        xyaVar = r12.P;
        if (xyaVar != null) {
        }
        zn1 zn1Var2 = new zn1(context2);
        r12.B0 = zn1Var2;
        zn1Var2.b0((int) (System.currentTimeMillis() / 1000), false, false);
        zn1Var2.setAlpha(0.0f);
        zn1Var2.setOverrideBackgroundColor(ord.hd);
        zn1Var2.setTranslationY(-an.M(48.0f));
        r12.addView(zn1Var2, tzg.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        while (r4 < r2) {
        }
        if (r12.I()) {
        }
        r1.S1(r142);
        r1.D1(r142);
        r1.B(r142, r142);
        if (r1.O0[r142] >= 0) {
        }
        xyaVar2 = r1.P;
        if (xyaVar2 != null) {
        }
    }

    public static wj G(int i, long j, krd krdVar, Context context) {
        wj wjVar = new wj(context, krdVar);
        ImageView imageView = (ImageView) wjVar.d;
        TextView textView = (TextView) wjVar.c;
        if (i == 0) {
            if (dm3.B(j)) {
                textView.setText(qo6.M0(2131747765, null));
                return wjVar;
            }
            textView.setText(qo6.M0(2131747767, null));
            return wjVar;
        }
        if (i == 1) {
            if (dm3.B(j)) {
                textView.setText(qo6.M0(2131747726, null));
                return wjVar;
            }
            textView.setText(qo6.M0(2131747727, null));
            return wjVar;
        }
        if (i == 2) {
            if (dm3.B(j)) {
                textView.setText(qo6.M0(2131747721, null));
                return wjVar;
            }
            textView.setText(qo6.M0(2131747722, null));
            return wjVar;
        }
        if (i == 3) {
            if (dm3.B(j)) {
                textView.setText(qo6.M0(2131747723, null));
                return wjVar;
            }
            textView.setText(qo6.M0(2131747724, null));
            return wjVar;
        }
        if (i == 4) {
            if (dm3.B(j)) {
                textView.setText(qo6.M0(2131747728, null));
                return wjVar;
            }
            textView.setText(qo6.M0(2131747729, null));
            return wjVar;
        }
        if (i == 5) {
            if (dm3.B(j)) {
                textView.setText(qo6.M0(2131747725, null));
                return wjVar;
            }
            textView.setText(qo6.M0(2131747777, null));
            return wjVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(qo6.M0(2131747775, null));
            return wjVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return wjVar;
    }

    public static void K1(yya yyaVar, int i) {
        int i3;
        int i4;
        if (!r0(yyaVar) || i <= 0) {
            i3 = 0;
            i4 = 0;
        } else {
            zya zyaVar = yyaVar.s;
            p42 p42Var = yyaVar.N;
            int i5 = zyaVar.J;
            p42Var.b(i, e0(i5), i5, e0(i5));
            i3 = p42Var.d;
            i4 = p42Var.e;
        }
        if (yyaVar.h.getPaddingLeft() == i3 && yyaVar.h.getPaddingRight() == i4) {
            return;
        }
        bza bzaVar = yyaVar.h;
        bzaVar.setPadding(i3, bzaVar.getPaddingTop(), i4, yyaVar.h.getPaddingBottom());
    }

    public static int R(View view) {
        if (view instanceof v1b) {
            return ((v1b) view).getMessageId();
        }
        if (view instanceof rxa) {
            return ((rxa) view).getMessage().i1();
        }
        if (view instanceof nxa) {
            return ((nxa) view).getMessage().i1();
        }
        return 0;
    }

    public static e7c Z(int i, boolean z) {
        if (i != 8 && i != 14 && !z) {
            return null;
        }
        if (i == 0) {
            return e7c.e;
        }
        if (i == 1) {
            return e7c.a;
        }
        if (i == 2) {
            return e7c.n;
        }
        if (i == 3) {
            return e7c.d;
        }
        if (i == 4) {
            return e7c.f;
        }
        if (i == 5) {
            return e7c.b;
        }
        if (i == 8) {
            return e7c.h;
        }
        if (i != 14) {
            return null;
        }
        return e7c.c;
    }

    public static int a0(e7c e7cVar) {
        if (e7cVar == e7c.h) {
            return 8;
        }
        if (e7cVar == e7c.e) {
            return 0;
        }
        if (e7cVar == e7c.c) {
            return 14;
        }
        if (e7cVar == e7c.f) {
            return 4;
        }
        if (e7cVar == e7c.n) {
            return 2;
        }
        if (e7cVar == e7c.d) {
            return 3;
        }
        if (e7cVar == e7c.a) {
            return 1;
        }
        return e7cVar == e7c.b ? 5 : -1;
    }

    public static int e0(int i) {
        return an.M(i >= 9 ? 1.0f : 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getPlaylistTopicId() {
        if (yg2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private p1b getReorderingAlbumAdapter() {
        return z1(y1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public npb getStoriesController() {
        return kq7.w1(this.k1.getCurrentAccount()).S1();
    }

    public static int k1(oo9 oo9Var) {
        int i = 0;
        if (oo9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = oo9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof v1b) {
            oo9Var.getLayoutManager().getClass();
            i = ((bp9) childAt.getLayoutParams()).b.bottom;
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

    public static boolean r0(o0b o0bVar) {
        bza bzaVar;
        return (o0bVar == null || (bzaVar = o0bVar.h) == null || !(bzaVar.getAdapter() instanceof m1b)) ? false : true;
    }

    public static void s1(o0b o0bVar, h1b[] h1bVarArr, boolean z) {
        tja tjaVar;
        if (!z) {
            if (o0bVar.H == null || (tjaVar = o0bVar.I) == null) {
                return;
            }
            an.r(tjaVar);
            o0bVar.I.run();
            o0bVar.I = null;
            o0bVar.H = null;
            return;
        }
        if (pxa.r1 <= 0 || o0bVar.H != null || o0bVar.J || o0bVar.h.getFastScroll() == null || !o0bVar.h.getFastScroll().e0 || o0bVar.h.getFastScroll().getVisibility() != 0 || h1bVarArr[0].c() < 50) {
            return;
        }
        int i = pxa.r1;
        int i3 = i - 1;
        if (i != i3) {
            pxa.r1 = i3;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", pxa.r1).apply();
        }
        o0bVar.J = true;
        Context context = o0bVar.getContext();
        k79 k79Var = new k79(context, (byte) 7);
        TextView textView = new TextView(context);
        kl4.u(14.0f, 2131744964, 1, textView, null);
        textView.setMaxLines(3);
        int i4 = ord.ag;
        qsd.X(textView, i4, null);
        int M = an.M(6.0f);
        int i5 = ord.bg;
        ShapeDrawable Z = ord.Z(M, ord.v0(null, i5, false));
        msd M2 = qsd.M(i5);
        k79Var.setBackground(Z);
        qsd.j(k79Var, Z, M2, null, null);
        k79Var.addView(textView, tzg.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        vxa vxaVar = new vxa(context);
        vxaVar.a = new Random();
        Paint paint = new Paint(1);
        vxaVar.b = paint;
        Paint paint2 = new Paint(1);
        vxaVar.c = paint2;
        vxaVar.f = 1.0f;
        vxaVar.h = 0.0f;
        paint.setColor(gr2.p(ord.v0(null, i4, false), 76));
        paint2.setColor(ord.v0(null, i4, false));
        Paint paint3 = new Paint();
        vxaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, an.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        vxaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, an.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        k79Var.addView(vxaVar, tzg.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        o0bVar.H = k79Var;
        o0bVar.addView(k79Var, tzg.c(-2.0f, -2));
        o0bVar.H.setAlpha(0.0f);
        o0bVar.H.setScaleX(0.8f);
        o0bVar.H.setScaleY(0.8f);
        o0bVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        o0bVar.invalidate();
        tja tjaVar2 = new tja((Object) o0bVar, (Object) k79Var, (byte) 13);
        o0bVar.I = tjaVar2;
        an.i3(tjaVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        n4b n4bVar = this.f;
        if (n4bVar != null) {
            n4bVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(n0b n0bVar) {
        if (!this.R1 || n0bVar == null) {
            return;
        }
        n0bVar.m3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) n0bVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i3 = -this.T1;
            if (i == i3 && marginLayoutParams.bottomMargin == (-this.U1)) {
                return;
            }
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = -this.U1;
            n0bVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        q4b q4bVar = this.A1;
        if (q4bVar != null) {
            q4bVar.c(z, true);
            return;
        }
        TextView textView = this.h0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new iya(this, z, b)).start();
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
    public final void A(o0b o0bVar, oo9 oo9Var, xh6 xh6Var) {
        int i;
        int i3;
        boolean[] zArr;
        pp9 N;
        bza bzaVar;
        fpb fpbVar;
        if (this.z1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (oo9Var.getFastScroll() == null || !oo9Var.getFastScroll().n || currentTimeMillis - o0bVar.a >= 300) {
                o0bVar.a = currentTimeMillis;
                byte b = 11;
                if (this.M0 && this.L0 && o0bVar.y != 11) {
                    return;
                }
                int i4 = 7;
                if (o0bVar.y != 7) {
                    int K0 = xh6Var.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(xh6Var.M0() - K0) + 1;
                    int b2 = oo9Var.getAdapter() == null ? 0 : oo9Var.getAdapter().b();
                    int i5 = o0bVar.y;
                    int[] iArr = this.f1;
                    h1b[] h1bVarArr = this.i1;
                    if (i5 == 0 || i5 == 1 || i5 == 2 || i5 == 4) {
                        h1b h1bVar = h1bVarArr[i5];
                        b2 = h1bVar.a.size() + h1bVar.m;
                        h1b h1bVar2 = h1bVarArr[i5];
                        if (h1bVar2.h && h1bVar2.e.size() > 2 && o0bVar.y == 0 && h1bVarArr[i5].a.size() != 0) {
                            float f = i5 == 0 ? iArr[0] : 1;
                            int measuredHeight = (int) ((oo9Var.getMeasuredHeight() / (oo9Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((s0b) h1bVarArr[i5].e.get(1)).b) {
                                measuredHeight = ((s0b) h1bVarArr[i5].e.get(1)).b;
                            }
                            if ((K0 > b2 && K0 - b2 > measuredHeight) || ((i = K0 + abs) < h1bVarArr[i5].m && h1bVarArr[0].m - i > measuredHeight)) {
                                p89 p89Var = new p89(this, i5, oo9Var, b);
                                this.z1 = p89Var;
                                an.h3(p89Var);
                                return;
                            }
                        }
                    }
                    int i6 = o0bVar.y;
                    if (i6 != 7) {
                        boolean m0 = m0(i6);
                        int i7 = o0bVar.y;
                        if (m0) {
                            p1b B1 = B1(i7);
                            if (B1 == null || (fpbVar = B1.s) == null || K0 + abs <= fpbVar.i() - iArr[1]) {
                                return;
                            }
                            B1.Q();
                            return;
                        }
                        int i8 = 6;
                        if (i7 == 6) {
                            if (abs > 0) {
                                h0b h0bVar = this.I;
                                boolean z = h0bVar.h;
                                ArrayList arrayList = h0bVar.d;
                                if (z || h0bVar.e || arrayList.isEmpty() || K0 + abs < b2 - 5) {
                                    return;
                                }
                                h0bVar.E(((TLRPC.Chat) w50.g(1, arrayList)).id);
                                return;
                            }
                            return;
                        }
                        e eVar = this.k1;
                        if (i7 == 11) {
                            int i9 = 0;
                            int i10 = -1;
                            while (true) {
                                int childCount = o0bVar.h.getChildCount();
                                bzaVar = o0bVar.h;
                                if (i9 >= childCount) {
                                    break;
                                }
                                View childAt = bzaVar.getChildAt(i9);
                                o0bVar.h.getClass();
                                i10 = Math.max(RecyclerView.U(childAt), i10);
                                i9++;
                            }
                            to9 adapter = bzaVar.getAdapter();
                            e1b e1bVar = this.L;
                            int i11 = i10 + 1;
                            if (adapter != e1bVar) {
                                if (i11 >= eVar.getMessagesController().J1().i.size()) {
                                    eVar.getMessagesController().J1().g(false);
                                    return;
                                }
                                return;
                            } else {
                                if (i11 < e1bVar.h.size() + e1bVar.e.size() || e1bVar.s || e1bVar.r) {
                                    return;
                                }
                                e1bVar.r = true;
                                e1bVar.F();
                                return;
                            }
                        }
                        if (i7 == 10 || i7 == 12 || i7 == 13 || i7 == 14) {
                            return;
                        }
                        int i12 = i7 == 0 ? 3 : i7 == 5 ? 10 : 6;
                        int i13 = i7 == 15 ? 8 : i7;
                        if (abs + K0 > b2 - i12 || h1bVarArr[i13].o) {
                            h1b h1bVar3 = h1bVarArr[i13];
                            if (!h1bVar3.g) {
                                if (i7 == 0) {
                                    byte b3 = h1bVarArr[0].q;
                                    if (b3 != 1) {
                                        if (b3 != 2) {
                                            i3 = 0;
                                            zArr = h1bVar3.i;
                                            if (zArr[0]) {
                                                h1bVar3.g = true;
                                                eVar.getMediaDataController().R0(this.c1, 50, h1bVarArr[i13].j[0], 0, i3, this.d, 1, eVar.getClassGuid(), h1bVarArr[i13].p, null, null);
                                            } else if (this.V0 != 0 && !zArr[1]) {
                                                h1bVar3.g = true;
                                                eVar.getMediaDataController().R0(this.V0, 50, h1bVarArr[i13].j[1], 0, i3, this.d, 1, eVar.getClassGuid(), h1bVarArr[i13].p, null, null);
                                            }
                                        }
                                        i3 = i4;
                                        zArr = h1bVar3.i;
                                        if (zArr[0]) {
                                        }
                                    }
                                    i3 = i8;
                                    zArr = h1bVar3.i;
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
                                    zArr = h1bVar3.i;
                                    if (zArr[0]) {
                                    }
                                }
                            }
                        }
                        int i14 = h1bVarArr[i13].m;
                        if (i13 == 0) {
                            i14 = this.n.L(0);
                        }
                        if (K0 - i14 < i12 + 1) {
                            h1b h1bVar4 = h1bVarArr[i13];
                            if (!h1bVar4.g && !h1bVar4.l && !h1bVar4.o) {
                                N0(o0bVar.y);
                            }
                        }
                        o0b o0bVar2 = this.b0[0];
                        if (o0bVar2.h == oo9Var) {
                            int i15 = o0bVar2.y;
                            if ((i15 != 0 && i15 != 5) || K0 == -1 || (N = oo9Var.N(K0)) == null) {
                                return;
                            }
                            int i16 = N.f;
                            if (i16 == 0 || i16 == 12) {
                                View view = N.a;
                                boolean z2 = view instanceof w1b;
                                zn1 zn1Var = this.B0;
                                if (!z2) {
                                    if (view instanceof l13) {
                                        zn1Var.b0(((l13) view).getDate(), false, true);
                                    }
                                } else {
                                    w1b w1bVar = (w1b) view;
                                    vh7 vh7Var = w1bVar.e <= 0 ? null : w1bVar.b[0];
                                    if (vh7Var != null) {
                                        zn1Var.b0(vh7Var.k.date, false, true);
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
        uya uyaVar = this.O;
        if (uyaVar != null && uyaVar.h()) {
            return false;
        }
        xya xyaVar = this.P;
        return ((xyaVar != null && xyaVar.f) || s0() || this.Z0) ? false : true;
    }

    public final r1b A1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (r1b) this.b2.get(num);
    }

    public final void B(boolean z, boolean z2) {
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.f2 && !u0();
            t7 t7Var = this.e0;
            if (t7Var != null) {
                ((u4b) t7Var).Y(z4 && q() && (v0(closestTab) || (closestTab == 11 && k0())), z);
            }
            u4b u4bVar = this.h;
            if (u4bVar != null) {
                if (z4 && q() && !n0() && h0(closestTab)) {
                    z3 = true;
                }
                u4bVar.Y(z3, z2);
            }
        }
    }

    public final void B0(int i, int i3, int i4, boolean z) {
        w();
        h1b[] h1bVarArr = this.i1;
        h1bVarArr[i].a.clear();
        h1bVarArr[i].b[0].clear();
        h1bVarArr[i].b[1].clear();
        h1b h1bVar = h1bVarArr[i];
        h1bVar.j[0] = i3;
        h1bVar.i[0] = false;
        h1bVar.l = false;
        h1bVar.m = i4;
        h1bVar.n = (h1bVar.c() - i4) - 1;
        h1b h1bVar2 = h1bVarArr[i];
        if (h1bVar2.n < 0) {
            h1bVar2.n = 0;
        }
        h1bVar2.k = i3;
        h1bVar2.o = true;
        h1bVar2.g = false;
        h1bVar2.p++;
        o0b Q = Q(i);
        if (Q != null && Q.h.getAdapter() != null) {
            Q.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        w();
        int i5 = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i5 >= o0bVarArr.length) {
                return;
            }
            o0b o0bVar = o0bVarArr[i5];
            if (o0bVar.y == i) {
                o0bVar.s.g1(Math.min(h1bVarArr[i].c() - 1, h1bVarArr[i].m), 0);
            }
            i5++;
        }
    }

    public final p1b B1(int i) {
        r1b A1;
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
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[0];
        if (o0bVar == null || o0bVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        xya xyaVar = this.P;
        if (xyaVar != null) {
            char c = (!m0(o0bVar.y) || o0bVarArr[0].y == 9) ? (char) 0 : (char) 1;
            if (c == (o0bVarArr[1].getVisibility() == 0 ? (!m0(o0bVarArr[1].y) || o0bVarArr[1].y == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = o0bVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                xyaVar.setTranslationX(measuredWidth);
            } else {
                xyaVar.setTranslationX(o0bVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(xyaVar.getTranslationX()) / xyaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < o0bVarArr.length; i++) {
                if (o0bVarArr[i].getVisibility() == 0) {
                    bza bzaVar = o0bVarArr[i].h;
                    View childAt = bzaVar.getChildCount() == 0 ? null : bzaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (o0bVarArr[i].getTranslationX() / o0bVarArr[i].getMeasuredWidth())) * (o0bVarArr[i].e() ? Math.max(-an.M(48.0f), o0bVarArr[i].d() - bzaVar.getPaddingTop()) : (childAt == null ? -1 : RecyclerView.U(childAt)) == 0 ? childAt.getY() - bzaVar.getPaddingTop() : bzaVar.getChildCount() == 0 ? 0.0f : -an.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / an.O(48.0f)));
            float V1 = an.V1(0.9f, 1.0f, l);
            xyaVar.setAlpha(l);
            xyaVar.setScaleX(V1);
            xyaVar.setScaleY(V1);
            xyaVar.setTranslationY(this.B1 + f2);
            f = abs;
        }
        cq3 cq3Var = this.G0;
        if (cq3Var != null) {
            cq3Var.setTranslationY(this.B1);
        }
        if (this.L1 != f) {
            this.L1 = f;
            invalidate();
        }
    }

    public final /* synthetic */ void C0(String str) {
        getStoriesController().q(this.c1, str, new qya(this, (byte) 0));
    }

    public final int C1(to9 to9Var) {
        if (to9Var == this.S) {
            return 8;
        }
        if (to9Var == this.T) {
            return 9;
        }
        for (r1b r1bVar : this.b2.values()) {
            if (r1bVar.c == to9Var) {
                return r1bVar.a;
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
        o0b[] o0bVarArr = this.b0;
        if (!z) {
            if (Math.abs(o0bVarArr[1].getTranslationX()) < 1.0f) {
                o0bVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.a1 ? -1 : 1));
                o0bVarArr[1].setTranslationX(0.0f);
                animatorSet = this.Y0;
                if (animatorSet != null) {
                }
                this.Z0 = false;
            }
            Z0(getTabProgress());
            return this.Z0;
        }
        if (Math.abs(o0bVarArr[0].getTranslationX()) < 1.0f) {
            o0bVarArr[0].setTranslationX(0.0f);
            o0bVarArr[1].setTranslationX(o0bVarArr[0].getMeasuredWidth() * (this.a1 ? 1 : -1));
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

    public final void D0(TL_stories.StoryItem storyItem, gpb gpbVar) {
        getStoriesController().b(gpbVar.a, this.c1, storyItem);
        an.i3(new tja((Object) this, (Object) gpbVar, (byte) 15), 100L);
    }

    public final void D1(boolean z) {
        o0b[] o0bVarArr;
        o0b[] o0bVarArr2;
        t7 t7Var;
        hp9 hp9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        hp9 hp9Var2;
        int i;
        byte b;
        int i3;
        boolean z5;
        hp9 hp9Var3;
        int i4;
        int i5;
        boolean z6;
        hp9 hp9Var4;
        w();
        uya uyaVar = this.O;
        if (uyaVar != null) {
            uyaVar.j();
        }
        int i6 = 0;
        while (true) {
            o0bVarArr = this.b0;
            if (i6 >= o0bVarArr.length) {
                break;
            }
            o0bVarArr[i6].h.I0();
            i6++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o0bVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = an.M(O0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        to9 adapter = o0bVarArr[z ? 1 : 0].h.getAdapter();
        to9 to9Var = this.S;
        e76 e76Var = this.R;
        if (adapter == to9Var) {
            e76Var.h(null);
        }
        boolean z7 = this.M0;
        n4b n4bVar = this.f;
        i0b i0bVar = this.s1;
        a aVar = this.e;
        b1b b1bVar = this.y;
        t7 t7Var2 = this.e0;
        int i7 = 100;
        if (z7 && this.L0) {
            o0b o0bVar = o0bVarArr[z ? 1 : 0];
            if (o0bVar.f == null) {
                o0bVar.f = new hp9();
            }
            o0b o0bVar2 = o0bVarArr[z ? 1 : 0];
            hp9 hp9Var5 = o0bVar2.f;
            e1b e1bVar = this.L;
            m0b m0bVar = this.a0;
            p0b p0bVar = this.V;
            p0b p0bVar2 = this.W;
            p0b p0bVar3 = this.U;
            if (z) {
                int i8 = o0bVar2.y;
                if (i8 != 0) {
                    hp9Var4 = hp9Var5;
                    if (i8 != 2 && i8 != 5 && i8 != 6 && (i8 != 7 || i0bVar.f0())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i9 = o0bVarArr[z ? 1 : 0].y;
                        if (i9 == 1) {
                            if (p0bVar3 != null) {
                                p0bVar3.G(obj, false);
                                if (adapter != p0bVar3) {
                                    j1(adapter);
                                    o0bVarArr[z ? 1 : 0].h.setAdapter(p0bVar3);
                                }
                            }
                        } else if (i9 == 3) {
                            if (p0bVar2 != null) {
                                p0bVar2.G(obj, false);
                                if (adapter != p0bVar2) {
                                    j1(adapter);
                                    o0bVarArr[z ? 1 : 0].h.setAdapter(p0bVar2);
                                }
                            }
                        } else if (i9 == 4) {
                            if (p0bVar != null) {
                                p0bVar.G(obj, false);
                                if (adapter != p0bVar) {
                                    j1(adapter);
                                    o0bVarArr[z ? 1 : 0].h.setAdapter(p0bVar);
                                }
                            }
                        } else if (i9 == 7) {
                            if (m0bVar != null) {
                                m0bVar.F(obj, false);
                                if (adapter != m0bVar) {
                                    j1(adapter);
                                    o0bVarArr[z ? 1 : 0].h.setAdapter(m0bVar);
                                }
                            }
                        } else if (i9 == 11) {
                            if (e1bVar != null) {
                                e1bVar.E(this.N0, obj);
                                if (adapter != e1bVar) {
                                    j1(adapter);
                                    o0bVarArr[z ? 1 : 0].h.setAdapter(e1bVar);
                                }
                            }
                        } else if (i9 == 15 && b1bVar != null && adapter != b1bVar) {
                            j1(adapter);
                            bza bzaVar = o0bVarArr[z ? 1 : 0].h;
                            b1bVar.r = bzaVar;
                            bzaVar.setAdapter(b1bVar);
                        }
                    }
                }
                this.M0 = false;
                nza nzaVar = this.A0;
                if (nzaVar != null) {
                    nzaVar.g(false);
                }
                this.L0 = false;
                D1(true);
                return;
            }
            hp9Var4 = hp9Var5;
            if (o0bVar2.h != null) {
                int i10 = o0bVar2.y;
                if (i10 == 1) {
                    if (adapter != p0bVar3) {
                        j1(adapter);
                        o0bVarArr[z ? 1 : 0].h.setAdapter(p0bVar3);
                    }
                    p0bVar3.f();
                } else if (i10 == 3) {
                    if (adapter != p0bVar2) {
                        j1(adapter);
                        o0bVarArr[z ? 1 : 0].h.setAdapter(p0bVar2);
                    }
                    p0bVar2.f();
                } else if (i10 == 4) {
                    if (adapter != p0bVar) {
                        j1(adapter);
                        o0bVarArr[z ? 1 : 0].h.setAdapter(p0bVar);
                    }
                    p0bVar.f();
                } else if (i10 == 7) {
                    if (adapter != m0bVar) {
                        j1(adapter);
                        o0bVarArr[z ? 1 : 0].h.setAdapter(m0bVar);
                    }
                    m0bVar.f();
                } else if (i10 == 11) {
                    if (adapter != e1bVar) {
                        j1(adapter);
                        o0bVarArr[z ? 1 : 0].h.setAdapter(e1bVar);
                    }
                    e1bVar.f();
                }
            }
            o0bVarArr2 = o0bVarArr;
            t7Var = t7Var2;
            hp9Var3 = hp9Var4;
            b = 4;
            z4 = false;
            z5 = false;
            i3 = 8;
        } else {
            o0b o0bVar3 = o0bVarArr[z ? 1 : 0];
            if (o0bVar3.e == null) {
                o0bVar3.e = new hp9();
            }
            o0b o0bVar4 = o0bVarArr[z ? 1 : 0];
            hp9 hp9Var6 = o0bVar4.e;
            o0bVar4.h.setPinnedHeaderShadowDrawable(null);
            int i11 = o0bVarArr[z ? 1 : 0].y;
            if (i11 == 8 || z0(i11)) {
                layoutParams.topMargin = an.M(O0());
            }
            bza bzaVar2 = o0bVarArr[z ? 1 : 0].h;
            int paddingLeft = bzaVar2.getPaddingLeft();
            o0b o0bVar5 = o0bVarArr[z ? 1 : 0];
            o0bVarArr2 = o0bVarArr;
            bza bzaVar3 = o0bVar5.h;
            int U = U(o0bVar5.y);
            bzaVar3.k3 = U;
            int paddingRight = o0bVarArr2[z ? 1 : 0].h.getPaddingRight();
            bza bzaVar4 = o0bVarArr2[z ? 1 : 0].h;
            int T = T(y0());
            bzaVar4.l3 = T;
            bzaVar2.setPadding(paddingLeft, U, paddingRight, T);
            int i12 = o0bVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            to9 to9Var2 = this.s;
            h0b h0bVar = this.I;
            d1b d1bVar = this.K;
            View view = this.N;
            a0b a0bVar = this.M;
            t7Var = t7Var2;
            h1b[] h1bVarArr = this.i1;
            if (i12 == 0) {
                to9 to9Var3 = this.n;
                if (adapter != to9Var3) {
                    j1(adapter);
                    o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var3);
                }
                int i13 = -an.M(1.0f);
                layoutParams.rightMargin = i13;
                layoutParams.leftMargin = i13;
                h1b h1bVar = h1bVarArr[0];
                boolean z8 = h1bVar.h && !h1bVar.e.isEmpty();
                i7 = iArr[0];
                o0bVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                hp9Var = h1bVarArr[0].t;
                z4 = z8;
                z2 = false;
            } else {
                if (i12 == 1) {
                    h1b h1bVar2 = h1bVarArr[1];
                    z3 = h1bVar2.h && !h1bVar2.e.isEmpty();
                    if (adapter != to9Var2) {
                        j1(adapter);
                        o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var2);
                    }
                } else if (i12 == 2) {
                    h1b h1bVar3 = h1bVarArr[2];
                    z3 = h1bVar3.h && !h1bVar3.e.isEmpty();
                    to9 to9Var4 = this.w;
                    if (adapter != to9Var4) {
                        j1(adapter);
                        o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var4);
                    }
                } else {
                    if (i12 == 3) {
                        to9 to9Var5 = this.r;
                        if (adapter != to9Var5) {
                            j1(adapter);
                            o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var5);
                        }
                    } else if (i12 == 4) {
                        h1b h1bVar4 = h1bVarArr[4];
                        z3 = h1bVar4.h && !h1bVar4.e.isEmpty();
                        to9 to9Var6 = this.x;
                        if (adapter != to9Var6) {
                            j1(adapter);
                            o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var6);
                        }
                    } else {
                        if (i12 == 5) {
                            to9 to9Var7 = this.H;
                            if (adapter != to9Var7) {
                                j1(adapter);
                                o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var7);
                            }
                        } else if (i12 == 15) {
                            if (adapter != b1bVar) {
                                j1(adapter);
                                bza bzaVar5 = o0bVarArr2[z ? 1 : 0].h;
                                b1bVar.r = bzaVar5;
                                bzaVar5.setAdapter(b1bVar);
                            }
                        } else if (i12 == 6) {
                            if (adapter != h0bVar) {
                                j1(adapter);
                                o0bVarArr2[z ? 1 : 0].h.setAdapter(h0bVar);
                            }
                        } else if (i12 == 7) {
                            to9 to9Var8 = this.Q;
                            if (adapter != to9Var8) {
                                j1(adapter);
                                o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var8);
                            }
                        } else if (m0(i12)) {
                            to9 B1 = B1(o0bVarArr2[z ? 1 : 0].y);
                            if (adapter != B1) {
                                j1(adapter);
                                o0bVarArr2[z ? 1 : 0].h.setAdapter(B1);
                                o0bVarArr2[z ? 1 : 0].h.getClass();
                            }
                            o0b o0bVar6 = o0bVarArr2[z ? 1 : 0];
                            if (o0bVar6.y != 9) {
                                e76Var.h(o0bVar6.h);
                            }
                            i7 = iArr[1];
                        } else {
                            int i14 = o0bVarArr2[z ? 1 : 0].y;
                            if (i14 == 10) {
                                to9 to9Var9 = this.J;
                                if (adapter != to9Var9) {
                                    j1(adapter);
                                    o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var9);
                                }
                            } else if (i14 == 11) {
                                if (adapter != d1bVar) {
                                    j1(adapter);
                                    o0bVarArr2[z ? 1 : 0].h.setAdapter(d1bVar);
                                    e76 e76Var2 = d1bVar.w;
                                    bza bzaVar6 = o0bVarArr2[z ? 1 : 0].h;
                                    d1bVar.s = bzaVar6;
                                    e76Var2.h(bzaVar6);
                                }
                                hp9Var = d1bVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i14 == 12) {
                                if (adapter != null) {
                                    j1(adapter);
                                    o0bVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (a0bVar.getParent() != o0bVarArr2[z ? 1 : 0]) {
                                    an.F2(a0bVar);
                                    o0bVarArr2[z ? 1 : 0].addView(a0bVar, tzg.d(-1, -1.0f, e38.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    q1(an.M(56.0f) + this.S1, a0bVar);
                                }
                            } else if (i14 == 13) {
                                if (adapter != null) {
                                    j1(adapter);
                                    o0bVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != o0bVarArr2[z ? 1 : 0]) {
                                    an.F2(view);
                                    o0bVarArr2[z ? 1 : 0].addView(view);
                                    q1(this.S1, view);
                                }
                            } else if (i14 == 14) {
                                if (adapter != null) {
                                    j1(adapter);
                                    o0bVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (uyaVar != null && uyaVar.getParent() != o0bVarArr2[z ? 1 : 0]) {
                                    an.F2(uyaVar);
                                    o0bVarArr2[z ? 1 : 0].addView(uyaVar);
                                    o0bVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        hp9Var = hp9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    hp9Var = hp9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                hp9Var = hp9Var6;
                z2 = true;
            }
            N1(o0bVarArr2[z ? 1 : 0]);
            if (z2) {
                o0bVarArr2[z ? 1 : 0].h.setSections(false);
                hp9Var2 = hp9Var;
            } else {
                bza bzaVar7 = o0bVarArr2[z ? 1 : 0].h;
                bzaVar7.getClass();
                hp9Var2 = hp9Var;
                qsd.l(bzaVar7, 20, ord.c6, bzaVar7.r2);
                bzaVar7.X2 = false;
                bzaVar7.L2 = null;
                bzaVar7.M2 = null;
                bzaVar7.P2 = 0.0f;
                bzaVar7.Q2 = null;
                bzaVar7.R2 = null;
                bzaVar7.N2 = null;
                ao9 ao9Var = bzaVar7.K2;
                if (ao9Var != null) {
                    bzaVar7.v0(ao9Var);
                    bzaVar7.K2 = null;
                }
                rm0 rm0Var = bzaVar7.V2;
                if (rm0Var != null) {
                    bzaVar7.v0(rm0Var);
                    bzaVar7.V2 = null;
                }
            }
            M1(o0bVarArr2[z ? 1 : 0]);
            o0b o0bVar7 = o0bVarArr2[z ? 1 : 0];
            int i15 = o0bVar7.y;
            bza bzaVar8 = o0bVar7.h;
            if (i15 == 11) {
                bzaVar8.setItemAnimator(o0bVar7.d);
            } else {
                bzaVar8.setItemAnimator(null);
                if (d1bVar != null && o0bVarArr2[z ? 1 : 0].h == d1bVar.s) {
                    e76 e76Var3 = d1bVar.w;
                    d1bVar.s = null;
                    e76Var3.h(null);
                }
            }
            if (a0bVar != null && o0bVarArr2[z ? 1 : 0].y != 12 && a0bVar.getParent() == o0bVarArr2[z ? 1 : 0]) {
                a0bVar.a.onRemoveFromParent();
                o0bVarArr2[z ? 1 : 0].removeView(a0bVar);
            }
            if (view != null && o0bVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                o0b o0bVar8 = o0bVarArr2[z ? 1 : 0];
                if (parent == o0bVar8) {
                    o0bVar8.removeView(view);
                }
            }
            if (uyaVar != null && o0bVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = uyaVar.getParent();
                o0b o0bVar9 = o0bVarArr2[z ? 1 : 0];
                if (parent2 == o0bVar9) {
                    o0bVar9.removeView(uyaVar);
                }
            }
            int i16 = o0bVarArr2[z ? 1 : 0].y;
            if (i16 != 0 && i16 != 11 && !m0(i16) && (i4 = o0bVarArr2[z ? 1 : 0].y) != 2 && i4 != 5 && i4 != 6 && ((i4 != 7 || i0bVar.f0()) && (i5 = o0bVarArr2[z ? 1 : 0].y) != 10 && i5 != 13 && i5 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (!(n4bVar != null ? n4bVar.Q : aVar.r0)) {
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
            int i17 = o0bVarArr2[z ? 1 : 0].y;
            if (i17 == 6) {
                if (!h0bVar.e && !h0bVar.h && h0bVar.d.isEmpty()) {
                    h0bVar.E(0L);
                }
            } else if (i17 != 7) {
                if (m0(i17)) {
                    p1b B12 = B1(o0bVarArr2[z ? 1 : 0].y);
                    if (B12 != null) {
                        fpb fpbVar = B12.s;
                        B12.Q();
                        o0bVarArr2[z ? 1 : 0].r.e(fpbVar != null && (fpbVar.k() || (f0() && fpbVar.g() > 0)), z);
                        z4 = (fpbVar == null || fpbVar.g() <= 0 || w0()) ? false : true;
                    }
                } else {
                    int i18 = o0bVarArr2[z ? 1 : 0].y;
                    if (i18 != 10 && i18 != 11 && i18 != 12 && i18 != 13 && i18 != 14) {
                        if (i18 == 15) {
                            i18 = 8;
                        }
                        h1b h1bVar5 = h1bVarArr[i18];
                        if (!h1bVar5.g && !h1bVar5.i[0] && h1bVar5.a.isEmpty()) {
                            h1bVarArr[i18].g = true;
                            to9Var2.f();
                            if (i18 == 0) {
                                byte b2 = h1bVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i, this.d, 1, eVar.getClassGuid(), h1bVarArr[i].p, null, null);
                            }
                            i = i18;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i, this.d, 1, eVar2.getClassGuid(), h1bVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i19 = o0bVarArr2[z ? 1 : 0].y;
            if (i19 == 8 || z0(i19)) {
                b = 4;
                o0b o0bVar10 = o0bVarArr2[z ? 1 : 0];
                lza lzaVar = o0bVar10.r;
                boolean z0 = z0(o0bVar10.y);
                int y1 = y1(o0bVarArr2[z ? 1 : 0].y);
                vg0 vg0Var = lzaVar.b;
                z71 z71Var = lzaVar.f;
                vg0Var.setVisibility((z0 || x0() || o0()) ? 8 : 0);
                if (z0) {
                    z71Var.setVisibility(0);
                    z71Var.h(qo6.M0(2131744258, null), false);
                    i3 = 8;
                } else if (x0()) {
                    i3 = 8;
                    z71Var.setVisibility(8);
                } else {
                    i3 = 8;
                    lzaVar.setStickerType(11);
                    z71Var.setVisibility(!w0() ? 0 : 8);
                    z71Var.h(g(), false);
                }
                x8b x8bVar = lzaVar.d;
                if (z0) {
                    x8bVar.setText(qo6.M0(2131744236, null));
                    lzaVar.e.setText(qo6.M0(2131744237, null));
                } else {
                    x8bVar.setText(qo6.M0(!w0() ? y0() ? 2131747745 : 2131747716 : 2131747773, null));
                    lzaVar.e.setText(y0() ? qo6.M0(2131747717, null) : "");
                }
                z71Var.setOnClickListener(new va9(this, z0, y1, (byte) 1));
            } else {
                o0b o0bVar11 = o0bVarArr2[z ? 1 : 0];
                if (o0bVar11.y == 9) {
                    if (x0()) {
                        o0bVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        o0bVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        o0bVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        o0bVarArr2[z ? 1 : 0].r.setStickerType(11);
                        o0bVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        o0bVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    o0bVarArr2[z ? 1 : 0].r.d.setText(qo6.M0(2131747815, null));
                    o0bVarArr2[z ? 1 : 0].r.e.setText(y0() ? qo6.M0(2131747816, null) : "");
                    b = 4;
                    o0bVarArr2[z ? 1 : 0].r.f.setOnClickListener(new xxa(this, b));
                    i3 = 8;
                } else {
                    b = 4;
                    o0bVar11.r.b.setVisibility(0);
                    o0bVarArr2[z ? 1 : 0].r.setStickerType(1);
                    o0bVarArr2[z ? 1 : 0].r.d.setText(qo6.M0(2131747736, null));
                    o0bVarArr2[z ? 1 : 0].r.e.setText(qo6.M0(2131745369, null));
                    i3 = 8;
                    o0bVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            }
            z5 = false;
            o0bVarArr2[z ? 1 : 0].h.setVisibility(0);
            hp9Var3 = hp9Var2;
        }
        int i20 = i7;
        o0b o0bVar12 = o0bVarArr2[z ? 1 : 0];
        o0bVar12.b = z4;
        H1(o0bVar12, z5);
        o0bVarArr2[z ? 1 : 0].s.x1(i20);
        o0bVarArr2[z ? 1 : 0].h.e0();
        if (hp9Var3 != null) {
            o0bVarArr2[z ? 1 : 0].h.setRecycledViewPool(hp9Var3);
        }
        if (this.o0 == 2) {
            if (n4bVar != null ? n4bVar.Q : aVar.r0) {
                this.q0 = true;
                if (n4bVar != null) {
                    n4bVar.y(true);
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
        tya tyaVar = this.N;
        if (tyaVar != null) {
            tyaVar.h();
            tyaVar.j();
        }
        r1(false);
        O1(z);
        d1b d1bVar = this.K;
        if (d1bVar != null) {
            d1bVar.x.clear();
        }
        return true;
    }

    public final /* synthetic */ void E0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.c1, str, new pu9(this, storyItem, (byte) 11));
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
        n4b n4bVar = this.f;
        if (n4bVar != null) {
            t7Var = n4bVar.B().a(i, i3);
        } else {
            int i4 = ord.t8;
            int d0 = d0(i4);
            int i5 = ord.s8;
            t7 t7Var2 = new t7(context, null, d0, d0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(t7Var2, new LinearLayout.LayoutParams(an.M(54.0f), -1));
            this.E0.add(t7Var2);
            tj9 iconView = t7Var2.getIconView();
            krd krdVar = this.u1;
            if (iconView != null) {
                qsd.s(t7Var2.getIconView(), i5, krdVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                msd M = qsd.M(i4);
                t7Var2.setBackground(background);
                qsd.j(t7Var2, background, null, M, krdVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void F0(HashSet hashSet, TL_stories.StoryItem storyItem, y66 y66Var, gpb gpbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(gpbVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(gpbVar.a, j, storyItem);
            a0 = qo6.a0(null, null, 2131744184, gpbVar.b);
        } else {
            npb storiesController = getStoriesController();
            int i = gpbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = qo6.a0(null, null, 2131743944, gpbVar.b);
        }
        x51.b0(this.k1).Q(R.raw.contact_check, 36, an.X2(a0)).j();
        y66Var.v();
    }

    public final void F1() {
        if (this.f == null) {
            try {
                int d0 = d0(ord.s8);
                int d02 = d0(ord.t8);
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
                            ord.G1(t7Var.getBackground(), d02, true);
                        }
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public final /* synthetic */ void G0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.c1, storyItem);
    }

    public final void G1() {
        bza bzaVar;
        int i = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i >= o0bVarArr.length) {
                m1b m1bVar = this.n;
                if (m1bVar != null) {
                    m1bVar.f();
                }
                f1b f1bVar = this.s;
                if (f1bVar != null) {
                    f1bVar.f();
                }
                f1b f1bVar2 = this.w;
                if (f1bVar2 != null) {
                    f1bVar2.f();
                }
                g1b g1bVar = this.r;
                if (g1bVar != null) {
                    g1bVar.X(false);
                }
                f1b f1bVar3 = this.x;
                if (f1bVar3 != null) {
                    f1bVar3.f();
                }
                b1b b1bVar = this.y;
                if (b1bVar != null) {
                    b1bVar.f();
                }
                j0b j0bVar = this.H;
                if (j0bVar != null) {
                    j0bVar.f();
                }
                c0b c0bVar = this.S;
                if (c0bVar != null) {
                    c0bVar.f();
                }
                Iterator it = this.b2.values().iterator();
                while (it.hasNext()) {
                    ((r1b) it.next()).c.f();
                }
                return;
            }
            o0b o0bVar = o0bVarArr[i];
            if (o0bVar != null && (bzaVar = o0bVar.h) != null && bzaVar.g0()) {
                post(new yxa(this, (byte) 13));
                return;
            }
            i++;
        }
    }

    public final pza H(Context context) {
        pza pzaVar = new pza(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            pzaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        pzaVar.f0 = (short) 320;
        int i3 = ord.oi;
        int i4 = ord.ni;
        pzaVar.P = i3;
        pzaVar.Q = i4;
        pzaVar.updateColors();
        pzaVar.setUseMinimalWidth(true);
        pzaVar.setDelegate(new qza(this));
        return pzaVar;
    }

    public final void H0(int i, TL_stories.StoryItem storyItem, String str) {
        p89 p89Var = new p89((Object) this, i, (Object) storyItem, (byte) 12);
        npb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.c1, arrayList);
        x51.b0(this.k1).K(R.raw.chats_archived, an.X2(qo6.G(1, "StoryRemovedFromAlbumTitle", str)), qo6.M0(2131743334, null), p89Var).j();
    }

    public final void H1(o0b o0bVar, boolean z) {
        boolean z2 = o0bVar.b && this.a && !o0bVar.e();
        vn9 fastScroll = o0bVar.h.getFastScroll();
        ObjectAnimator objectAnimator = o0bVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            o0bVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<vn9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new pp4(fastScroll));
                o0bVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<vn9, Float>) property, fastScroll.getAlpha(), 1.0f);
            o0bVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public boolean I() {
        return this instanceof tq5;
    }

    public final /* synthetic */ void I0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        x51.b0(this.k1).G(R.raw.chats_archived, 5000, qo6.G(1, "StoryArchived", new Object[0])).j();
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
                int i = ord.t8;
                e4a d0 = ord.d0(d0(i), 5, -1);
                msd M = qsd.M(i);
                t7Var.setBackground(d0);
                qsd.j(t7Var, d0, null, M, this.u1);
            }
        }
    }

    public final void J() {
        uya uyaVar = this.O;
        if (uyaVar != null && uyaVar.h()) {
            kb9 currentPage = uyaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            uyaVar.m(false, false);
        }
        xya xyaVar = this.P;
        if (xyaVar == null || !xyaVar.f) {
            return;
        }
        w1(false);
    }

    public final /* synthetic */ void J0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void J1() {
        uya uyaVar = this.O;
        if (uyaVar != null) {
            int M = an.M(48.0f) + this.S1;
            cq3 cq3Var = this.G0;
            uyaVar.setPaddingTop(M + (cq3Var != null ? (int) cq3Var.c(an.M(7.0f)) : 0));
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        o0b[] o0bVarArr = this.b0;
        motionEvent.offsetLocation(x - o0bVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - o0bVarArr[0].getY()) - o0bVarArr[0].h.getFastScroll().getY());
        return o0bVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(int i, long j) {
        bpb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        gpb gpbVar = (gpb) A.h.remove(c);
        eid eidVar = new eid();
        eidVar.peer = kq7.w1(i3).n1(A.b);
        eidVar.album_id = gpbVar.a;
        ConnectionsManager.getInstance(i3).sendRequest(eidVar, null);
        A.g(true);
    }

    public final boolean L(int i) {
        h1b[] h1bVarArr = this.j1.n;
        if (h1bVarArr == null) {
            return false;
        }
        h1b[] h1bVarArr2 = this.i1;
        if (i == 0) {
            h1b h1bVar = h1bVarArr2[i];
            if (!h1bVar.h) {
                int[] iArr = h1bVar.f;
                int[] iArr2 = h1bVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = h1bVarArr2[i].f;
            int[] iArr4 = h1bVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        h1bVarArr2[i].a.addAll(h1bVarArr[i].a);
        h1bVarArr2[i].c.addAll(h1bVarArr[i].c);
        for (Map.Entry entry : h1bVarArr[i].d.entrySet()) {
            h1bVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            h1bVarArr2[i].b[i3] = h1bVarArr[i].b[i3].clone();
            h1b h1bVar2 = h1bVarArr2[i];
            int[] iArr5 = h1bVar2.j;
            h1b h1bVar3 = h1bVarArr[i];
            iArr5[i3] = h1bVar3.j[i3];
            h1bVar2.i[i3] = h1bVar3.i[i3];
        }
        h1bVarArr2[i].e.addAll(h1bVarArr[i].e);
        return !h1bVarArr[i].a.isEmpty();
    }

    public final void L0(int i, String str, long j) {
        bpb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((gpb) A.h.get(c)).b = str;
        fjd fjdVar = new fjd();
        fjdVar.peer = kq7.w1(i3).n1(A.b);
        fjdVar.album_id = i;
        fjdVar.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(fjdVar, null);
        A.g(true);
    }

    public final void L1(boolean z) {
        uya uyaVar;
        xya xyaVar;
        B(true, true);
        tj9 tj9Var = this.j0;
        if (tj9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((uyaVar = this.O) == null || !uyaVar.h()) && ((xyaVar = this.P) == null || !xyaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        tj9Var.setAlpha(f);
        if (z) {
            m(V(1.0f) > 0.5f);
        } else if (this.o0 == 2) {
            m(this.g0 > 0.1f);
        } else {
            m(this.f0 < 0.1f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final boolean M(int i, r0b r0bVar) {
        final ?? r14;
        r0b r0bVar2;
        r0b r0bVar3;
        fpb fpbVar;
        TLRPC.Chat O0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        tya tyaVar;
        ?? r9;
        String str;
        int i3;
        c8 c8Var;
        boolean z;
        r0b r0bVar4;
        c8 c8Var2;
        c8 c8Var3;
        r1b A1;
        boolean m0 = m0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        kq7 w1 = kq7.w1(currentAccount);
        long j = this.c1;
        TLRPC.User b2 = w1.b2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b = 3;
        byte b3 = 2;
        final byte b4 = 0;
        if (z0(i) && h && (A1 = A1(i)) != null) {
            int i4 = A1.b;
            r0bVar.a2(R.drawable.menu_add_stories, new cya(this, i4, b4), qo6.M0(2131744251, null), false, true);
            h(r0bVar, eVar, this.c1, i4);
            r0bVar.a2(R.drawable.tabs_reorder, new cya(this, i4, b3), qo6.M0(2131744243, null), false, true);
            r0bVar.a2(R.drawable.msg_delete, new cya(this, i4, b), qo6.M0(2131744249, null), true, true);
            r0bVar.A0();
            i(r0bVar);
            return true;
        }
        byte b5 = 11;
        byte b6 = 5;
        byte b7 = 14;
        if (i == 14) {
            uya uyaVar = this.O;
            if (uyaVar != null) {
                kb9 currentPage = uyaVar.getCurrentPage();
                jgb jgbVar = currentPage == null ? null : currentPage.e;
                if (jgbVar != null) {
                    long j3 = uyaVar.c;
                    int i5 = uyaVar.b;
                    boolean w = j3 == mfe.h(i5).e() ? true : j3 >= 0 ? false : yg2.w(5, kq7.w1(i5).O0(Long.valueOf(-j3)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (jgbVar.c) {
                        str = 0;
                        i3 = 4;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        i3 = 4;
                        c8Var = r0bVar.a2(R.drawable.menu_sort_value, new tja(jgbVar, runnableArr, b7), qo6.M0(2131750075, null), false, false);
                        z = true;
                    }
                    if (uyaVar.b()) {
                        r0bVar.a2(R.drawable.menu_folder_add, new yxa(this, b5), qo6.M0(2131749976, str), false, true);
                        z = true;
                    }
                    if (uyaVar.e.h()) {
                        if (!jgbVar.i().isEmpty() || currentPage.d) {
                            r0bVar.a2(R.drawable.tabs_reorder, new yxa(this, (byte) 12), qo6.M0(2131749910, str), false, true);
                            r0bVar4 = r0bVar;
                        } else {
                            r0bVar4 = r0bVar;
                        }
                        z = true;
                    } else {
                        r0bVar4 = r0bVar;
                    }
                    if (z) {
                        r0bVar4.A0();
                    }
                    c8 E0 = r0bVar4.E0(qo6.M0(2131750073, str));
                    c8 E02 = r0bVar4.E0(qo6.M0(2131750077, str));
                    c8 E03 = r0bVar4.E0(qo6.M0(2131750072, str));
                    c8 E04 = r0bVar4.E0(qo6.M0(2131750074, str));
                    if (w) {
                        r0bVar4.A0();
                        c8 E05 = r0bVar4.E0(qo6.M0(2131750079, str));
                        c8Var3 = r0bVar4.E0(qo6.M0(2131750078, str));
                        c8Var2 = E05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    jgb jgbVar2 = jgbVar;
                    kka kkaVar = new kka(c8Var, jgbVar2, E0, E02, E03, E04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = kkaVar;
                    kkaVar.run();
                    ob9.l(E0, jgbVar2, runnableArr[0], 1);
                    ob9.l(E02, jgbVar2, runnableArr[0], 2);
                    ob9.l(E03, jgbVar2, runnableArr[0], i3);
                    ob9.l(E04, jgbVar2, runnableArr[0], 8);
                    if (w) {
                        ob9.l(c8Var4, jgbVar2, runnableArr[0], 256);
                        ob9.l(c8Var5, jgbVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        byte b8 = 4;
        if (i != 13 || b2 == null || !b2.bot || !b2.bot_has_main_app || !b2.bot_can_edit || (tyaVar = this.N) == null) {
            if (i == 11) {
                r0bVar.a2(R.drawable.msg_discussion, new yxa(this, (byte) 8), qo6.M0(2131745426, null), false, true);
                r0bVar.A0();
                r0bVar.a2(R.drawable.msg_home, new yxa(this, (byte) 9), qo6.M0(2131754383, null), false, true);
                r0bVar.a2(R.drawable.msg_delete, new yxa(this, (byte) 10), qo6.M0(2131751513, null), false, true);
                return true;
            }
            if ((i == 8 || z0(i)) && h) {
                r14 = 1;
                r0bVar2 = r0bVar;
                r0bVar2.a2(R.drawable.menu_album_add, new yxa(this, (byte) 2), qo6.M0(2131744260, null), false, true);
                r0bVar2.A0();
            } else {
                r0bVar2 = r0bVar;
                r14 = 1;
            }
            i(r0bVar2);
            if (dm3.B(j)) {
                return r14;
            }
            if (b2 != null && b2.bot) {
                return r14;
            }
            r0bVar2.a2(R.drawable.msg_calendar2, new cya(this, i, r14), qo6.M0(2131752585, null), false, true);
            if (this.W0 == null || y0() || (O0 = kq7.w1(currentAccount).O0(Long.valueOf(this.W0.id))) == null || (tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                r0bVar3 = r0bVar;
            } else {
                r0bVar3 = r0bVar;
                r0bVar3.a2(R.drawable.msg_archive, new yxa(this, (byte) 3), qo6.M0(2131747375, null), false, true);
            }
            h1b[] h1bVarArr = this.i1;
            if (!m0) {
                h1b h1bVar = h1bVarArr[0];
                if (!h1bVar.s || !h1bVar.r) {
                    boolean[] zArr = h1bVar.i;
                    if (zArr[0] && zArr[r14] && h1bVar.l) {
                        return r14;
                    }
                }
            }
            r0bVar3.A0();
            final c8 E06 = r0bVar3.E0(qo6.M0(2131748292, null));
            final c8 E07 = r0bVar3.E0(qo6.M0(2131748291, null));
            if (!m0) {
                byte b9 = h1bVarArr[0].q;
                E06.setChecked((b9 == 0 || b9 == r14) ? r14 : false);
                byte b10 = h1bVarArr[0].q;
                E07.setChecked((b10 == 0 || b10 == 2) ? r14 : false);
                E06.setOnClickListener(new View.OnClickListener(this) { // from class: eya
                    public final /* synthetic */ s1b b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b4;
                        final c8 c8Var6 = E07;
                        final c8 c8Var7 = E06;
                        final s1b s1bVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 0;
                                s1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: hya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b13 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        s1b s1bVar2 = s1bVar;
                                        switch (b13) {
                                            case 0:
                                                s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                s1bVar2.y();
                                                break;
                                            default:
                                                s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                s1bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 1;
                                s1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: hya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        s1b s1bVar2 = s1bVar;
                                        switch (b132) {
                                            case 0:
                                                s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                s1bVar2.y();
                                                break;
                                            default:
                                                s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                s1bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                E07.setOnClickListener(new View.OnClickListener(this) { // from class: eya
                    public final /* synthetic */ s1b b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = r14;
                        final c8 c8Var6 = E06;
                        final c8 c8Var7 = E07;
                        final s1b s1bVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 0;
                                s1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: hya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        s1b s1bVar2 = s1bVar;
                                        switch (b132) {
                                            case 0:
                                                s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                s1bVar2.y();
                                                break;
                                            default:
                                                s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                s1bVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 1;
                                s1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: hya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        s1b s1bVar2 = s1bVar;
                                        switch (b132) {
                                            case 0:
                                                s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                s1bVar2.y();
                                                break;
                                            default:
                                                s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                s1bVar2.y();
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
            final p1b B1 = B1(i);
            if (B1 != null && (fpbVar = B1.s) != null) {
                E06.setChecked(fpbVar.n);
                E07.setChecked(B1.s.o);
            }
            final byte b11 = 0;
            E06.setOnClickListener(new View.OnClickListener(this) { // from class: dya
                public final /* synthetic */ s1b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b12 = b11;
                    final p1b p1bVar = B1;
                    final c8 c8Var6 = E07;
                    final c8 c8Var7 = E06;
                    s1b s1bVar = this.b;
                    switch (b12) {
                        case 0:
                            final byte b13 = 0;
                            s1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: fya
                                @Override // java.lang.Runnable
                                public final void run() {
                                    fpb fpbVar2;
                                    fpb fpbVar3;
                                    byte b14 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    p1b p1bVar2 = p1bVar;
                                    switch (b14) {
                                        case 0:
                                            if (p1bVar2 != null && (fpbVar2 = p1bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                fpbVar2.n = z2;
                                                fpbVar2.o = z3;
                                                fpbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (p1bVar2 != null && (fpbVar3 = p1bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                fpbVar3.n = z4;
                                                fpbVar3.o = z5;
                                                fpbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            s1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: fya
                                @Override // java.lang.Runnable
                                public final void run() {
                                    fpb fpbVar2;
                                    fpb fpbVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    p1b p1bVar2 = p1bVar;
                                    switch (b142) {
                                        case 0:
                                            if (p1bVar2 != null && (fpbVar2 = p1bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                fpbVar2.n = z2;
                                                fpbVar2.o = z3;
                                                fpbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (p1bVar2 != null && (fpbVar3 = p1bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                fpbVar3.n = z4;
                                                fpbVar3.o = z5;
                                                fpbVar3.d(true);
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
            final byte b12 = 1;
            E07.setOnClickListener(new View.OnClickListener(this) { // from class: dya
                public final /* synthetic */ s1b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b122 = b12;
                    final p1b p1bVar = B1;
                    final c8 c8Var6 = E06;
                    final c8 c8Var7 = E07;
                    s1b s1bVar = this.b;
                    switch (b122) {
                        case 0:
                            final byte b13 = 0;
                            s1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: fya
                                @Override // java.lang.Runnable
                                public final void run() {
                                    fpb fpbVar2;
                                    fpb fpbVar3;
                                    byte b142 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    p1b p1bVar2 = p1bVar;
                                    switch (b142) {
                                        case 0:
                                            if (p1bVar2 != null && (fpbVar2 = p1bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                fpbVar2.n = z2;
                                                fpbVar2.o = z3;
                                                fpbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (p1bVar2 != null && (fpbVar3 = p1bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                fpbVar3.n = z4;
                                                fpbVar3.o = z5;
                                                fpbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            s1bVar.E1(c8Var7, c8Var6, new Runnable() { // from class: fya
                                @Override // java.lang.Runnable
                                public final void run() {
                                    fpb fpbVar2;
                                    fpb fpbVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    p1b p1bVar2 = p1bVar;
                                    switch (b142) {
                                        case 0:
                                            if (p1bVar2 != null && (fpbVar2 = p1bVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                fpbVar2.n = z2;
                                                fpbVar2.o = z3;
                                                fpbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (p1bVar2 != null && (fpbVar3 = p1bVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
                                                fpbVar3.n = z4;
                                                fpbVar3.o = z5;
                                                fpbVar3.d(true);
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
        int itemsCount = tyaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().r4.J2.f()) {
            r9 = 0;
            r0bVar.a2(R.drawable.msg_addbot, new yxa(this, b8), qo6.M0(2131746281, null), false, true);
        } else {
            r9 = 0;
        }
        if (itemsCount > 1 && !tyaVar.d()) {
            r0bVar.a2(R.drawable.tabs_reorder, new yxa(this, b6), qo6.M0(2131746254, r9), false, true);
        }
        if (itemsCount > 0) {
            r0bVar.a2(R.drawable.msg_select, new yxa(this, (byte) 6), qo6.M0(tyaVar.d() ? 2131746252 : 2131746253, r9), false, true);
        }
        if (!TextUtils.isEmpty(tyaVar.getCurrentLang())) {
            r0bVar.a2(R.drawable.msg_delete, new yxa(this, (byte) 7), qo6.a0(r9, r9, 2131746255, a8e.G0(tyaVar.getCurrentLang(), r9, r9)), true, true);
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
            h1b[] h1bVarArr = this.i1;
            if (h1bVarArr[i3].h && !z) {
                return;
            }
            long j3 = this.c1;
            if (dm3.B(j3)) {
                return;
            }
            h1bVarArr[i3].h = false;
            g8d g8dVar = new g8d();
            byte b = 2;
            if (i3 == 0) {
                byte b2 = h1bVarArr[i3].q;
                if (b2 == 1) {
                    g8dVar.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                } else if (b2 == 2) {
                    g8dVar.filter = new TLRPC.TL_inputMessagesFilterVideo();
                } else {
                    g8dVar.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                }
            } else if (i3 == 1) {
                g8dVar.filter = new TLRPC.TL_inputMessagesFilterDocument();
            } else if (i3 == 2) {
                g8dVar.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
            } else {
                g8dVar.filter = new TLRPC.TL_inputMessagesFilterMusic();
            }
            g8dVar.limit = 100;
            e eVar = this.k1;
            g8dVar.peer = eVar.getMessagesController().n1(j3);
            if (j != 0 && eVar.getUserConfig().e() == j3) {
                g8dVar.saved_peer_id = eVar.getMessagesController().n1(j);
            }
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(g8dVar, new b17(this, h1bVarArr[i3].p, i3, b)), eVar.getClassGuid());
        }
    }

    public final void M1(o0b o0bVar) {
        boolean h1 = o0bVar.h.h1();
        if (h1) {
            o0bVar.h.setSectionsDrawBackground(this.R1);
        }
        byte b = 15;
        o0bVar.setDrawPageBackground((!this.R1 || h1 || o0bVar.y == 15) ? false : true);
        if (o0bVar.y != 15) {
            o0bVar.setClipToOutline(false);
            o0bVar.setBackground(null);
            o0bVar.setWallpaper(null);
            return;
        }
        Drawable drawable = o0bVar.S;
        if (drawable == null) {
            drawable = o0bVar.getBackground();
        }
        Drawable d = n39.d(drawable, this.k1.getCurrentAccount(), this.c1, ord.I.o());
        if (this.R1) {
            o0bVar.setBackground(null);
            o0bVar.setClipToOutline(false);
            o0bVar.setWallpaper(d);
        } else {
            o0bVar.setWallpaper(null);
            o0bVar.setBackground(d);
            o0bVar.setOutlineProvider(new sk(b));
            o0bVar.setClipToOutline(true);
        }
    }

    public final void N(int i, oo9 oo9Var, boolean z) {
        s0b s0bVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((xh6) oo9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    s0bVar = null;
                    break;
                } else {
                    if (K0 <= ((s0b) arrayList.get(i3)).b) {
                        s0bVar = (s0b) arrayList.get(i3);
                        break;
                    }
                    i3++;
                }
            }
            if (s0bVar == null) {
                s0bVar = (s0b) w50.g(1, arrayList);
            }
            if (s0bVar != null) {
                B0(i, s0bVar.d, s0bVar.b + 1, z);
            }
        }
    }

    public final void N0(int i) {
        int i3;
        int i4 = 2;
        h1b[] h1bVarArr = this.i1;
        if (i == 0) {
            byte b = h1bVarArr[0].q;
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
        h1bVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, h1bVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), h1bVarArr[i].p, null, null);
    }

    public final void N1(o0b o0bVar) {
        int i = o0bVar.y;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = tzg.d(-1, -1.0f, e38.D1, f, f2, f3, f3);
        d.topMargin = Y(o0bVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = o0bVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        o0bVar.n.setLayoutParams(d);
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
            o0b[] o0bVarArr = this.b0;
            if (i >= o0bVarArr.length) {
                return;
            }
            int childCount = o0bVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = o0bVarArr[i].h.getChildAt(i3);
                if (childAt instanceof rxa) {
                    ((rxa) childAt).b(false, z);
                } else if (childAt instanceof v1b) {
                    ((v1b) childAt).j(false, z);
                } else if (childAt instanceof uxa) {
                    ((uxa) childAt).f(false, z);
                } else if (childAt instanceof nxa) {
                    ((nxa) childAt).e(false, z);
                } else if (childAt instanceof l13) {
                    ((l13) childAt).c(false, z);
                } else if (childAt instanceof vl3) {
                    ((vl3) childAt).a0(false, z);
                }
            }
            i++;
        }
    }

    public final String P(boolean z) {
        int i;
        int i3;
        TLRPC.MessageMedia messageMedia;
        tya tyaVar;
        if (!o0()) {
            return qo6.M0(2131752960, null);
        }
        if (z && (tyaVar = this.N) != null) {
            return tyaVar.getBotPreviewsSubtitle();
        }
        c0b c0bVar = this.S;
        if (c0bVar == null || c0bVar.s == null) {
            i = 0;
            i3 = 0;
        } else {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < c0bVar.s.i.size(); i4++) {
                vh7 vh7Var = (vh7) c0bVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = vh7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (vh7.W4(messageMedia.document)) {
                        i3++;
                    } else if (vh7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i3 == 0) {
            return qo6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(qo6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(qo6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void P1(float f) {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[1];
        float f2 = 0.0f;
        if (o0bVar != null && o0bVar.y == 11) {
            f2 = 0.0f + f;
        }
        o0b o0bVar2 = o0bVarArr[0];
        if (o0bVar2 != null && o0bVar2.y == 11) {
            f2 += 1.0f - f;
        }
        t7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        t7Var.setScaleX(f3);
        t7Var.setScaleY(f3);
        t7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final o0b Q(int i) {
        int i3 = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i3 >= o0bVarArr.length) {
                return null;
            }
            o0b o0bVar = o0bVarArr[i3];
            if (o0bVar != null && o0bVar.y == i) {
                return o0bVar;
            }
            i3++;
        }
    }

    public final void Q1() {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        o0b o0bVar = this.b0[1];
        byte b = 0;
        boolean z = o0bVar != null && o0bVar.y == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new iya(this, z, b)).setDuration(420L).setInterpolator(d93.h).start();
    }

    public final void R0() {
        fpb fpbVar;
        fpb fpbVar2;
        this.w1.a();
        c0b c0bVar = this.S;
        if (c0bVar != null && (fpbVar2 = c0bVar.s) != null && fpbVar2 != null) {
            fpbVar2.z(c0bVar.w);
        }
        e0b e0bVar = this.T;
        if (e0bVar != null && (fpbVar = e0bVar.s) != null && fpbVar != null) {
            fpbVar.z(e0bVar.w);
        }
        Iterator it = this.b2.values().iterator();
        while (it.hasNext()) {
            q1b q1bVar = ((r1b) it.next()).c;
            fpb fpbVar3 = q1bVar.s;
            if (fpbVar3 != null && fpbVar3 != null) {
                fpbVar3.z(q1bVar.w);
            }
        }
    }

    public final void R1() {
        boolean z;
        fpb fpbVar;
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
            vh7 vh7Var = (vh7) sparseArrayArr[0].valueAt(i);
            c0b c0bVar = this.S;
            if (c0bVar != null && (fpbVar = c0bVar.s) != null && !fpbVar.m(vh7Var.i1())) {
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

    public final void S0(int i, View view, vh7 vh7Var, int i3) {
        String str;
        if (vh7Var == null || s0()) {
            return;
        }
        xya xyaVar = this.P;
        if (xyaVar == null || !xyaVar.f) {
            int i4 = 0;
            i4 = 0;
            if (this.r1) {
                int i5 = 8;
                if (i3 == 8 && !p()) {
                    return;
                }
                char c = vh7.E0(vh7Var.k) == this.c1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.S0;
                if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0) {
                    sparseArrayArr[c].remove(vh7Var.i1());
                    if (!vh7Var.s(null, false)) {
                        this.T0--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(vh7Var.i1(), vh7Var);
                    if (!vh7Var.s(null, false)) {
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
                if (view instanceof rxa) {
                    ((rxa) view).b(sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0, true);
                } else if (view instanceof w1b) {
                    ((w1b) view).b(0, sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0, true);
                } else if (view instanceof uxa) {
                    ((uxa) view).f(sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0, true);
                } else if (view instanceof nxa) {
                    ((nxa) view).e(sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0, true);
                } else if (view instanceof l13) {
                    ((l13) view).c(sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0, true);
                } else if (view instanceof v1b) {
                    ((v1b) view).j(sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0, true);
                }
            } else {
                eza ezaVar = this.g1;
                h1b[] h1bVarArr = this.i1;
                e eVar = this.k1;
                if (i3 == 0) {
                    h1b h1bVar = h1bVarArr[i3];
                    int i6 = i - h1bVar.m;
                    if (i6 >= 0 && i6 < h1bVar.a.size()) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(h1bVarArr[i3].a, i6, this.c1, this.V0, this.d, ezaVar);
                    }
                } else if (i3 != 2 && i3 != 4) {
                    byte b = 5;
                    if (i3 == 5) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        int indexOf = h1bVarArr[i3].a.indexOf(vh7Var);
                        if (indexOf < 0) {
                            PhotoViewer.s0().o1(qz6.s(vh7Var), 0, 0L, 0L, 0L, ezaVar);
                        } else {
                            PhotoViewer.s0().o1(h1bVarArr[i3].a, indexOf, this.c1, this.V0, this.d, ezaVar);
                        }
                    } else if (i3 == 1) {
                        if (view instanceof rxa) {
                            rxa rxaVar = (rxa) view;
                            TLRPC.Document I0 = vh7Var.I0();
                            if (rxaVar.K) {
                                if (vh7Var.x()) {
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    int indexOf2 = h1bVarArr[i3].a.indexOf(vh7Var);
                                    if (indexOf2 < 0) {
                                        PhotoViewer.s0().o1(qz6.s(vh7Var), 0, 0L, 0L, 0L, ezaVar);
                                        return;
                                    } else {
                                        PhotoViewer.s0().o1(h1bVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, ezaVar);
                                        return;
                                    }
                                }
                                an.u2(vh7Var, eVar.getParentActivity(), eVar);
                            } else if (rxaVar.J) {
                                eVar.getFileLoader().g(I0);
                                rxaVar.f(true);
                            } else {
                                vh7 message = rxaVar.getMessage();
                                message.P = true;
                                eVar.getFileLoader().a0(I0, message, 0, 0);
                                rxaVar.f(true);
                            }
                        }
                    } else if (i3 == 3) {
                        try {
                            TLRPC.WebPage webPage = vh7.r1(vh7Var.k) != null ? vh7.r1(vh7Var.k).webpage : null;
                            if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                                str = null;
                            } else {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(vh7Var) == null) {
                                        eVar.createArticleViewer(false).L(vh7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str2 = webPage.embed_url;
                                if (str2 != null && str2.length() != 0) {
                                    i24.E0(eVar, vh7Var, this.g1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            }
                            if (str == null) {
                                ArrayList arrayList = ((uxa) view).I;
                                str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                            }
                            if (str != null) {
                                e1(str);
                            }
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                    } else if (m0(i3)) {
                        p1b B1 = B1(i3);
                        fpb fpbVar = B1 != null ? B1.s : null;
                        if (fpbVar == null) {
                            return;
                        }
                        ewb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = getContext();
                        int i1 = vh7Var.i1();
                        vpb a = vpb.a(this.b0[0].h);
                        a.e = new qha(fpbVar, b);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                            i4 = an.M(68.0f);
                        }
                        a.s += i4;
                        orCreateStoryViewer.G(context, i1, fpbVar, a);
                    }
                } else if (view instanceof nxa) {
                    ((nxa) view).a();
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
        e7c e7cVar;
        e7c e7cVar2;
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
        uya uyaVar;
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
        k1b k1bVar;
        pza pzaVar = this.z0;
        if (pzaVar == null) {
            return;
        }
        boolean z11 = !this.s1.v() ? false : z;
        boolean z12 = (this.M == null || (k1bVar = this.j1) == null || !k1bVar.f) ? false : true;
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
        int i15 = ((dm3.D(j) || dm3.y(j)) && !dm3.B(j) && (((userFull = this.X0) != null && userFull.stories_pinned_available) || (((chatFull = this.W0) != null && chatFull.stories_pinned_available) || y0())) && l0()) ? i : 0;
        uya uyaVar2 = this.O;
        int i16 = i14;
        boolean z14 = (uyaVar2 == null || (((userFull3 = this.X0) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.W0) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i17 = i15;
        TLRPC.ChatFull chatFull4 = this.W0;
        if (chatFull4 != null) {
            e7cVar2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.X0;
            if (userFull5 == null) {
                e7cVar = null;
                boolean z15 = z11;
                int i18 = this.H1 == pzaVar.s0 ? i : 0;
                boolean z16 = (i17 == 0 || i16 != 0) ? i : false;
                int i19 = i18;
                i3 = z16 == pzaVar.e(8) ? i19 + 1 : i19;
                if (z13 != pzaVar.e(13)) {
                    i3++;
                }
                if (w0() != pzaVar.e(8)) {
                    i3++;
                }
                if (z14 == pzaVar.e(14) || (uyaVar2 != null && z14 && this.G1 != uyaVar2.getLastEmojisHash())) {
                    i3++;
                }
                y0 = y0();
                int i20 = 14;
                g0b g0bVar = this.Q;
                int[] iArr2 = this.O0;
                if (y0) {
                    z2 = z14;
                    int i21 = i3;
                    int i22 = (g0bVar.d == null ? i : false) == pzaVar.e(7) ? i21 + 1 : i21;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i9 = 0;
                    } else {
                        z9 = false;
                        i9 = 0;
                    }
                    int i23 = i22;
                    int i24 = z9 == pzaVar.e(i9) ? i23 + 1 : i23;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i10 = z10;
                    } else {
                        i10 = i;
                        z10 = false;
                    }
                    int i25 = i24;
                    int i26 = z10 == pzaVar.e(i10) ? i25 + 1 : i25;
                    if (dm3.B(j)) {
                        i11 = i26;
                    } else {
                        int i27 = i26;
                        int i28 = (iArr2[3] <= 0) == pzaVar.e(3) ? i27 + 1 : i27;
                        i11 = (iArr2[4] <= 0) == pzaVar.e(4) ? i28 + 1 : i28;
                    }
                    int i29 = i12;
                    int i30 = (iArr2[2] <= 0) == pzaVar.e(2) ? i29 + 1 : i29;
                    int i31 = (iArr2[5] <= 0) == pzaVar.e(5) ? i30 + 1 : i30;
                    int i32 = (iArr2[6] <= 0) == pzaVar.e(6) ? i31 + 1 : i31;
                    boolean z17 = !this.J.d.isEmpty();
                    int i33 = i32;
                    i3 = z17 != pzaVar.e(10) ? i33 + 1 : i33;
                    z3 = k0() && !eVar.getMessagesController().J1().b && eVar.getMessagesController().J1().e();
                    z4 = z17;
                    if (z3 != pzaVar.e(11)) {
                        i3++;
                    }
                    if (z12 != pzaVar.e(12)) {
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
                        TransitionManager.beginDelayedTransition(pzaVar.getTabsContainer(), transitionSet);
                        pzaVar.b0 = pzaVar.w;
                        pzaVar.c0 = pzaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray g = pzaVar.g();
                    if (i3 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (w0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, qo6.M0(2131746199, null)));
                        pzaVar.f0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i16 != 0) {
                        arrayList.add(new Pair(8, qo6.M0(2131746256, str)));
                    } else if ((dm3.D(j) || dm3.y(j)) && !dm3.B(j) && ((((userFull2 = this.X0) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.W0) != null && chatFull2.stories_pinned_available) || y0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, qo6.M0(2131746291, null)));
                            pzaVar.f0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, qo6.M0(2131746199, null)));
                            if (y0()) {
                                arrayList.add(new Pair(9, qo6.M0(2131746291, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M03 = qo6.M0(2131746240, null);
                        HashMap hashMap = ob9.d0;
                        jgb jgbVar = uyaVar2.d;
                        Object obj2 = "";
                        if (jgbVar == null) {
                            uyaVar = uyaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M03;
                            i4 = i13;
                        } else {
                            ArrayList arrayList2 = jgbVar.l;
                            str6 = M03;
                            i4 = i13;
                            sparseArray = g;
                            num = 4;
                            Pair pair2 = new Pair(Integer.valueOf(mfe.w0), Long.valueOf(uyaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (jgbVar.i && (obj = (CharSequence) hashMap.get(pair2)) != null) {
                                    obj2 = obj;
                                }
                                uyaVar = uyaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i34 = 0;
                                while (true) {
                                    uyaVar = uyaVar2;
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
                                    uyaVar2 = uyaVar;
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
                                    this.G1 = uyaVar.getLastEmojisHash();
                                }
                                i7 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i7];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                pair = new Pair(14, TextUtils.concat(charSequenceArr2));
                                this.G1 = uyaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i7 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i7];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        pair = new Pair(14, TextUtils.concat(charSequenceArr22));
                        this.G1 = uyaVar.getLastEmojisHash();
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
                        arrayList.add(new Pair(13, qo6.M0(2131746256, null)));
                    }
                    if (!y0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, qo6.M0(2131745469, null)));
                        } else {
                            str3 = null;
                        }
                        if (g0bVar.d != null) {
                            arrayList.add(new Pair(7, qo6.M0(2131749071, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && g0bVar.d == null) {
                                arrayList.add(new Pair(0, qo6.M0(2131744962, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, qo6.M0(2131744963, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, qo6.M0(2131745455, str4)));
                                    kq7.g1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] > 0) {
                                    arrayList.add(new Pair(1, qo6.M0(2131744970, null)));
                                }
                                if (pair != null && z19) {
                                    arrayList.add(pair);
                                }
                                if (dm3.B(j)) {
                                    if (iArr[3] > 0) {
                                        str5 = null;
                                        arrayList.add(new Pair(3, qo6.M0(2131744966, null)));
                                    } else {
                                        str5 = null;
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, qo6.M0(2131744961, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, qo6.M0(2131744959, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    str5 = null;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, qo6.M0(2131744961, null)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, qo6.M0(2131744958, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, qo6.M0(2131744969, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, qo6.M0(2131744968, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, qo6.M0(i4 > 0 ? 2131744845 : 2131744841, null)));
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
                        if (dm3.B(j)) {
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
                    if (pzaVar.s0) {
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
                                        M0 = qo6.M0(2131744962, null);
                                    } else if (i36 == 1) {
                                        M0 = qo6.M0(2131744970, null);
                                    } else if (i36 == 2) {
                                        M0 = qo6.M0(2131744958, null);
                                    } else if (i36 == 3) {
                                        M0 = qo6.M0(2131744966, null);
                                    } else if (i36 == 4) {
                                        M0 = qo6.M0(2131744961, null);
                                    } else if (i36 != 5) {
                                        if (i36 == 8) {
                                            M02 = qo6.M0(2131746199, null);
                                        } else if (i36 != i20) {
                                            str2 = null;
                                            arrayList.add(new Pair(valueOf2, str2));
                                        } else {
                                            M02 = qo6.M0(2131746240, null);
                                        }
                                        str2 = M02;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = qo6.M0(2131744969, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i20 = 14;
                        }
                    }
                    if (e7cVar != null) {
                        int a0 = a0(e7cVar);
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
                                if (pzaVar.e(((Integer) pair3.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    pzaVar.a(((Integer) pair3.first).intValue(), (CharSequence) pair3.second, sparseArray2);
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
                this.H1 = pzaVar.s0;
                pzaVar.c();
                Y0();
                C();
            }
            e7cVar2 = userFull5.main_tab;
        }
        e7cVar = e7cVar2;
        boolean z152 = z11;
        if (this.H1 == pzaVar.s0) {
        }
        if (i17 == 0) {
        }
        int i192 = i18;
        if (z16 == pzaVar.e(8)) {
        }
        if (z13 != pzaVar.e(13)) {
        }
        if (w0() != pzaVar.e(8)) {
        }
        if (z14 == pzaVar.e(14)) {
        }
        i3++;
        y0 = y0();
        int i202 = 14;
        g0b g0bVar2 = this.Q;
        int[] iArr22 = this.O0;
        if (y0) {
        }
        if (i3 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.H1 = pzaVar.s0;
        pzaVar.c();
        Y0();
        C();
    }

    public final int T(boolean z) {
        return this.O1 + this.U1 + (z ? an.M(52.0f) : 0);
    }

    public final boolean T0(vh7 vh7Var, View view, int i, boolean z) {
        xya xyaVar;
        final TL_stories.StoryItem storyItem;
        c0b c0bVar;
        fpb fpbVar;
        final byte b = 0;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && vh7Var != null && ((xyaVar = this.P) == null || !xyaVar.f)) {
                an.x1(eVar.getParentActivity().getCurrentFocus());
                final byte b2 = 2;
                long j = this.c1;
                final byte b3 = 1;
                if (!z || (!(z0(getClosestTab()) || getClosestTab() == 8) || this.r1)) {
                    char c = vh7.E0(vh7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(vh7Var.i1(), vh7Var);
                    if (!vh7Var.s(null, false)) {
                        this.T0++;
                    }
                    this.c0.setVisibility(this.T0 == 0 ? 0 : 8);
                    t7 t7Var = this.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    t7 t7Var2 = this.k0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    p1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.E0;
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        View view2 = (View) arrayList2.get(i3);
                        an.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i3++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.U0 = false;
                    if (view instanceof rxa) {
                        ((rxa) view).b(true, true);
                    } else if (view instanceof w1b) {
                        ((w1b) view).b(i, true, true);
                    } else if (view instanceof uxa) {
                        ((uxa) view).f(true, true);
                    } else if (view instanceof nxa) {
                        ((nxa) view).e(true, true);
                    } else if (view instanceof l13) {
                        ((l13) view).c(true, true);
                    } else if (view instanceof v1b) {
                        ((v1b) view).j(true, true);
                    }
                    if (!this.r1) {
                        r1(true);
                    }
                    P0(sparseArrayArr[0]);
                    I1();
                    return true;
                }
                if (view instanceof v1b) {
                    v1b v1bVar = (v1b) view;
                    v1bVar.k(v1bVar.r, v1bVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = vh7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean z0 = z0(getClosestTab());
                    y66 L = y66.L(eVar, view);
                    y66 M = L.M();
                    M.b(R.drawable.ic_ab_back, qo6.M0(2131753710, null), new sq1(L, b), false);
                    M.k();
                    y66.e(M, getStoriesController().A(j, true), hashSet, true, new kta(this, storyItem2, L, b2), new bx0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, qo6.M0(2131744258, null), new s30(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, qo6.M0(2131744242, null), new ixa((Object) this, (Object) vh7Var, (Object) view, i, (byte) 2), false);
                    final byte b4 = 3;
                    if (z0) {
                        int y1 = y1(getClosestTab());
                        String v = getStoriesController().v(y1, j);
                        L.b(R.drawable.tabs_reorder, qo6.M0(2131744243, null), new cya(this, y1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, qo6.M0(2131744244, null), new ixa((Object) this, y1, (Object) storyItem, (Object) v, (byte) 3), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (c0bVar = this.S) != null && (fpbVar = c0bVar.s) != null) {
                            if (fpbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, qo6.M0(2131744240, null), new Runnable(this) { // from class: kya
                                    public final /* synthetic */ s1b b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        s1b s1bVar = this.b;
                                        switch (b5) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s1bVar.u1, s1bVar.getContext());
                                                String M0 = qo6.M0(2131751410, null);
                                                df dfVar = alertDialog$Builder.a;
                                                dfVar.V = M0;
                                                dfVar.X = qo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(qo6.M0(2131751521, null), new pya(s1bVar, storyItem3));
                                                alertDialog$Builder.g(qo6.M0(2131752532, null), new oga((byte) 11));
                                                dfVar.show();
                                                dfVar.i();
                                                break;
                                            case 1:
                                                s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                s1bVar.I0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                L.b(R.drawable.chats_pin, qo6.M0(2131744245, null), new Runnable(this) { // from class: kya
                                    public final /* synthetic */ s1b b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        s1b s1bVar = this.b;
                                        switch (b5) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s1bVar.u1, s1bVar.getContext());
                                                String M0 = qo6.M0(2131751410, null);
                                                df dfVar = alertDialog$Builder.a;
                                                dfVar.V = M0;
                                                dfVar.X = qo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(qo6.M0(2131751521, null), new pya(s1bVar, storyItem3));
                                                alertDialog$Builder.g(qo6.M0(2131752532, null), new oga((byte) 11));
                                                dfVar.show();
                                                dfVar.i();
                                                break;
                                            case 1:
                                                s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                s1bVar.I0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, qo6.M0(2131744250, null), new Runnable(this) { // from class: kya
                            public final /* synthetic */ s1b b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                s1b s1bVar = this.b;
                                switch (b5) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s1bVar.u1, s1bVar.getContext());
                                        String M0 = qo6.M0(2131751410, null);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.V = M0;
                                        dfVar.X = qo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(qo6.M0(2131751521, null), new pya(s1bVar, storyItem3));
                                        alertDialog$Builder.g(qo6.M0(2131752532, null), new oga((byte) 11));
                                        dfVar.show();
                                        dfVar.i();
                                        break;
                                    case 1:
                                        s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        s1bVar.I0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, qo6.M0(2131751521, null), new Runnable(this) { // from class: kya
                        public final /* synthetic */ s1b b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            s1b s1bVar = this.b;
                            switch (b5) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s1bVar.u1, s1bVar.getContext());
                                    String M0 = qo6.M0(2131751410, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    dfVar.X = qo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(qo6.M0(2131751521, null), new pya(s1bVar, storyItem3));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), new oga((byte) 11));
                                    dfVar.show();
                                    dfVar.i();
                                    break;
                                case 1:
                                    s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    s1bVar.I0(storyItem3);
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
        o0b o0bVar = this.b0[0];
        if (r0(o0bVar)) {
            xh5 xh5Var = o0bVar.O;
            wh5 wh5Var = xh5Var.b;
            oo9 oo9Var = xh5Var.a;
            if (xh5Var.e == 0 && xh5Var.c.g(i3) >= 0 && oo9Var.getWidth() > 0 && oo9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(oo9Var.getHeight(), wh5Var.I()));
                float height = oo9Var.getHeight() - oo9Var.getPaddingBottom();
                float width = oo9Var.getWidth() / 2.0f;
                float height2 = height > max ? (max + height) / 2.0f : oo9Var.getHeight() / 2.0f;
                if (wh5Var.w(height2)) {
                    yh5 yh5Var = xh5Var.d;
                    if (yh5Var.e == 2) {
                        yh5Var.e = (byte) 3;
                        yh5Var.g = -1;
                        yh5Var.f = -1;
                    }
                    if (xh5Var.b(width, height2)) {
                        xh5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (r0(o0bVar)) {
            o0bVar.s.x1(i3);
            o0bVar.h.e0();
            an.a4(o0bVar.h);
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
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[0];
        if (o0bVar == null) {
            return null;
        }
        boolean m0 = m0(o0bVar.y);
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
                pxa.C(S);
            } else if (X(o0bVarArr[0].y) >= 5 || z0(o0bVarArr[0].y)) {
                pxa.G(S);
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
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[1];
        if (o0bVar != null && h0(o0bVar.y)) {
            f2 = 0.0f + f;
        }
        o0b o0bVar2 = o0bVarArr[0];
        return (o0bVar2 == null || !h0(o0bVar2.y)) ? f2 : (1.0f - f) + f2;
    }

    public final void V0(float f) {
        o0b[] o0bVarArr = this.b0;
        if (f != 1.0f || o0bVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                o0bVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                o0bVarArr[1].setTranslationX(o0bVarArr[0].getMeasuredWidth() - (o0bVarArr[0].getMeasuredWidth() * f));
            } else {
                o0bVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                o0bVarArr[1].setTranslationX((o0bVarArr[0].getMeasuredWidth() * f) - o0bVarArr[0].getMeasuredWidth());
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
                o0b o0bVar = o0bVarArr[0];
                o0bVarArr[0] = o0bVarArr[1];
                o0bVarArr[1] = o0bVar;
                o0bVar.setVisibility(8);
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
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[0];
        if (o0bVar == null) {
            return null;
        }
        if (this.d1 && m0(o0bVar.y)) {
            return null;
        }
        boolean m0 = m0(o0bVarArr[0].y);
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
                pxa.C(S);
            } else if (X(o0bVarArr[0].y) >= 5 || z0(o0bVarArr[0].y)) {
                pxa.G(S);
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
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[1];
        if (o0bVar != null && v0(o0bVar.y) && o0bVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        o0b o0bVar2 = o0bVarArr[0];
        return (o0bVar2 == null || !v0(o0bVar2.y) || o0bVarArr[0].y == 11) ? f2 : (1.0f - f) + f2;
    }

    public final int X(int i) {
        p1b B1;
        fpb fpbVar;
        if (!m0(i) || (B1 = B1(i)) == null || (fpbVar = B1.s) == null) {
            return 0;
        }
        return fpbVar.g();
    }

    public final int Y(int i) {
        xya xyaVar = this.P;
        return (int) ((xyaVar == null || !(z0(i) || i == 8)) ? 0.0f : xyaVar.getVisibilityFactor() * an.M(40.0f));
    }

    public void Y0() {
        boolean z = y0() || n0();
        n1b n1bVar = this.T.x;
        if (n1bVar != null) {
            n1bVar.b(z && getClosestTab() == 9);
        }
        n1b n1bVar2 = this.S.x;
        if (n1bVar2 != null) {
            n1bVar2.b(z && getClosestTab() == 8);
        }
        for (r1b r1bVar : this.b2.values()) {
            q1b q1bVar = r1bVar.c;
            if (q1bVar.s != null) {
                q1bVar.x.b(z && getClosestTab() == r1bVar.a);
            }
        }
        t7 t7Var = this.e0;
        if (t7Var != null) {
            nza nzaVar = this.A0;
            t7Var.setSearchFieldHint(qo6.M0((nzaVar != null && nzaVar.a() && getSelectedTab() == 11) ? 2131745430 : 2131745398, null));
        }
        C();
        B(true, true);
    }

    public void Z0(float f) {
        Q0();
    }

    public final void a1(int i, long j, e eVar) {
        new pka(eVar, j, this.f1[1], new c18(this, j, i, (byte) 2)).show();
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.ui));
        hashSet.add(Integer.valueOf(ord.X5));
        hashSet.add(Integer.valueOf(ord.si));
        hashSet.add(Integer.valueOf(ord.ti));
        hashSet.add(Integer.valueOf(ord.E6));
        hashSet.add(Integer.valueOf(ord.D6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.kj));
        hashSet.add(Integer.valueOf(ord.ri));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.T8));
        hashSet.add(Integer.valueOf(ord.R8));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.di));
        hashSet.add(Integer.valueOf(ord.Y6));
        hashSet.add(Integer.valueOf(ord.Z6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.r7));
        hashSet.add(Integer.valueOf(ord.n7));
        hashSet.add(Integer.valueOf(ord.q7));
        hashSet.add(Integer.valueOf(ord.Vd));
        hashSet.add(Integer.valueOf(ord.hd));
    }

    public final float b0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i3 >= o0bVarArr.length) {
                break;
            }
            o0b o0bVar = o0bVarArr[i3];
            if (o0bVar != null) {
                int i5 = o0bVar.y;
                if ((z && i == 8 && z0(i5)) || i5 == i) {
                    i4++;
                    width = o0bVarArr[i3].getTranslationX();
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
        dl.s0(eVar, qo6.M0(2131751521, null), an.X2(qo6.a0(null, null, 2131744248, getStoriesController().v(i, j))), qo6.M0(2131751521, null), true, new b12((Object) this, j, i, (byte) 6));
    }

    public final float c0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i3 >= o0bVarArr.length) {
                return f;
            }
            o0b o0bVar = o0bVarArr[i3];
            if (o0bVar != null) {
                int i4 = o0bVar.y;
                if ((z && i == 8 && z0(i4)) || i4 == i) {
                    f = (1.0f - Math.abs(o0bVarArr[i3].getTranslationX() / getWidth())) + f;
                }
            }
            i3++;
        }
    }

    public final void c1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        krd resourceProvider = eVar.getResourceProvider();
        fh fhVar = new fh((Object) this, j, i, (byte) 6);
        Pattern pattern = dl.a;
        dl.O(context, eVar, qo6.M0(2131744235, null), qo6.M0(2131744234, null), qo6.M0(2131744233, null), v, 12, qo6.M0(2131745842, null), resourceProvider, fhVar);
    }

    public final int d0(int i) {
        krd krdVar = this.u1;
        return krdVar != null ? krdVar.h(i) : ord.v0(null, i, false);
    }

    public final void d1(int i, boolean z) {
        o0b[] o0bVarArr = this.b0;
        if (o0bVarArr[0].y == i) {
            return;
        }
        o0b o0bVar = o0bVarArr[1];
        o0bVar.y = i;
        o0bVar.setVisibility(0);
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
    @Override // a38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i3, Object... objArr) {
        bza bzaVar;
        vh7 vh7Var;
        TL_stories.StoryItem storyItem;
        TL_stories.StoryViews storyViews;
        int i4;
        ArrayList arrayList;
        m1b m1bVar;
        int i5;
        int size;
        int i6;
        boolean z;
        bza bzaVar2;
        int i7;
        int i8;
        bza bzaVar3;
        int i9;
        int i10;
        bza bzaVar4;
        int i11 = e38.X;
        no9 no9Var = this.H;
        no9 no9Var2 = this.x;
        g1b g1bVar = this.r;
        no9 no9Var3 = this.w;
        no9 no9Var4 = this.s;
        e eVar = this.k1;
        b1b b1bVar = this.y;
        m1b m1bVar2 = this.n;
        long j = this.c1;
        o0b[] o0bVarArr = this.b0;
        h1b[] h1bVarArr = this.i1;
        if (i == i11) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != h1bVarArr[intValue3].p) {
                if (this.j1 == null || !h1bVarArr[intValue3].a.isEmpty() || h1bVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    no9Var = m1bVar2;
                } else if (intValue3 == 1) {
                    no9Var = no9Var4;
                } else if (intValue3 == 2) {
                    no9Var = no9Var3;
                } else if (intValue3 == 3) {
                    no9Var = g1bVar;
                } else if (intValue3 == 4) {
                    no9Var = no9Var2;
                } else if (intValue3 != 5) {
                    no9Var = intValue3 == 15 ? b1bVar : null;
                }
                if (no9Var != null) {
                    for (int i12 = 0; i12 < o0bVarArr.length; i12++) {
                        o0b o0bVar = o0bVarArr[i12];
                        if (o0bVar != null && (bzaVar2 = o0bVar.h) != null && bzaVar2.getAdapter() == no9Var) {
                            o0bVarArr[i12].h.I0();
                        }
                    }
                    no9Var.f();
                }
                this.U0 = true;
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[2];
            boolean B = dm3.B(j);
            int i13 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                h1bVarArr[intValue3].f[i13] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                no9Var = m1bVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                no9Var = no9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                no9Var = no9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                no9Var = g1bVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                no9Var = no9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                no9Var = b1bVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                no9Var = null;
            }
            int size2 = h1bVarArr[i7].a.size();
            if (no9Var != null) {
                i8 = no9Var.b();
                if (no9Var instanceof jo9) {
                    ((jo9) no9Var).L();
                }
            } else {
                i8 = 0;
            }
            h1bVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r11 = 1;
                int size3 = arrayList2.size() - 1;
                while (size3 >= 0) {
                    vh7 vh7Var2 = (vh7) arrayList2.get(size3);
                    if (h1bVarArr[i7].a(vh7Var2, i13, r11, B)) {
                        sparseBooleanArray.put(vh7Var2.i1(), r11);
                        h1b h1bVar = h1bVarArr[i7];
                        int i14 = h1bVar.m - r11;
                        h1bVar.m = i14;
                        if (i14 < 0) {
                            h1bVar.m = 0;
                        }
                    }
                    size3--;
                    r11 = 1;
                }
                h1bVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                h1b h1bVar2 = h1bVarArr[i7];
                if (h1bVar2.l) {
                    h1bVar2.m = 0;
                }
            } else {
                ?? r10 = 0;
                int i15 = 0;
                while (i15 < arrayList2.size()) {
                    vh7 vh7Var3 = (vh7) arrayList2.get(i15);
                    if (h1bVarArr[i7].a(vh7Var3, i13, r10, B)) {
                        sparseBooleanArray.put(vh7Var3.i1(), true);
                        h1b h1bVar3 = h1bVarArr[i7];
                        int i16 = h1bVar3.n - 1;
                        h1bVar3.n = i16;
                        if (i16 < 0) {
                            h1bVar3.n = r10;
                        }
                    }
                    i15++;
                    r10 = 0;
                }
                h1b h1bVar4 = h1bVarArr[i7];
                if (h1bVar4.o && h1bVar4.a.size() > 0) {
                    h1b h1bVar5 = h1bVarArr[i7];
                    h1bVar5.k = ((vh7) h1bVar5.a.get(0)).i1();
                }
                h1bVarArr[i7].i[i13] = ((Boolean) objArr[5]).booleanValue();
                h1b h1bVar6 = h1bVarArr[i7];
                if (h1bVar6.i[i13]) {
                    int size4 = h1bVar6.b[i13].size();
                    if (i13 == 0) {
                        size4 += h1bVarArr[i7].m;
                    }
                    h1bVarArr[i7].f[i13] = size4;
                }
            }
            if (!booleanValue && i13 == 0) {
                h1b h1bVar7 = h1bVarArr[i7];
                if (h1bVar7.i[i13] && this.V0 != 0) {
                    h1bVar7.g = true;
                    eVar.getMediaDataController().R0(this.V0, 50, h1bVarArr[i7].j[1], 0, i7, this.d, 1, eVar.getClassGuid(), h1bVarArr[i7].p, null, null);
                }
            }
            int i17 = i7;
            if (no9Var != null) {
                bza bzaVar5 = null;
                for (int i18 = 0; i18 < o0bVarArr.length; i18++) {
                    o0b o0bVar2 = o0bVarArr[i18];
                    if (o0bVar2 != null && (bzaVar4 = o0bVar2.h) != null && bzaVar4.getAdapter() == no9Var) {
                        bza bzaVar6 = o0bVarArr[i18].h;
                        bzaVar6.I0();
                        bzaVar5 = bzaVar6;
                    }
                }
                int b = no9Var.b();
                if (no9Var != m1bVar2) {
                    try {
                        no9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (m1bVar2.b() == i8) {
                    an.a4(bzaVar5);
                } else {
                    m1bVar2.f();
                }
                if (!h1bVarArr[i17].a.isEmpty() || h1bVarArr[i17].g) {
                    if (bzaVar5 != null && (no9Var == m1bVar2 || b >= i8)) {
                        j(bzaVar5, i8, sparseBooleanArray);
                    }
                } else if (bzaVar5 != null) {
                    j(bzaVar5, i8, sparseBooleanArray);
                }
                if (bzaVar5 != null && !h1bVarArr[i17].o) {
                    if (size2 == 0) {
                        for (int i19 = 0; i19 < 2; i19++) {
                            if (o0bVarArr[i19].y == 0) {
                                int L = m1bVar2.L(0);
                                w();
                                ((xh6) bzaVar5.getLayoutManager()).g1(L, 0);
                            }
                        }
                    } else {
                        for (int i20 = 0; i20 < o0bVarArr.length; i20++) {
                            if (!o0bVarArr[i20].e() && (bzaVar3 = o0bVarArr[i20].h) != null) {
                                int i21 = 0;
                                int i22 = 0;
                                for (int i23 = 0; i23 < bzaVar3.getChildCount(); i23++) {
                                    View childAt = bzaVar3.getChildAt(i23);
                                    if (childAt instanceof v1b) {
                                        v1b v1bVar = (v1b) childAt;
                                        int messageId = v1bVar.getMessageId();
                                        i22 = v1bVar.getTop();
                                        i21 = messageId;
                                    }
                                    if (childAt instanceof rxa) {
                                        rxa rxaVar = (rxa) childAt;
                                        int i1 = rxaVar.getMessage().i1();
                                        i22 = rxaVar.getTop();
                                        i21 = i1;
                                    }
                                    if (childAt instanceof nxa) {
                                        nxa nxaVar = (nxa) childAt;
                                        i21 = nxaVar.getMessage().i1();
                                        i22 = nxaVar.getTop();
                                    }
                                    if (i21 != 0) {
                                        break;
                                    }
                                }
                                if (i21 != 0) {
                                    int i24 = o0bVarArr[i20].y;
                                    if (m0(i24)) {
                                        p1b B1 = B1(i24);
                                        if (B1 != null && B1.s != null) {
                                            i9 = 0;
                                            while (i9 < B1.s.i.size()) {
                                                if (i21 == ((vh7) B1.s.i.get(i9)).i1()) {
                                                    break;
                                                } else {
                                                    i9++;
                                                }
                                            }
                                        }
                                        i9 = -1;
                                        i10 = i9;
                                    } else if (i24 >= 0 && i24 < h1bVarArr.length) {
                                        i9 = 0;
                                        while (true) {
                                            if (i9 >= h1bVarArr[i24].a.size()) {
                                                i9 = -1;
                                                break;
                                            } else if (i21 == ((vh7) h1bVarArr[i24].a.get(i9)).i1()) {
                                                break;
                                            } else {
                                                i9++;
                                            }
                                        }
                                        i10 = h1bVarArr[i24].m + i9;
                                    }
                                    if (i9 >= 0) {
                                        w();
                                        ((xh6) bzaVar3.getLayoutManager()).g1(i10, (-o0bVarArr[i20].h.getPaddingTop()) + i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            h1b h1bVar8 = h1bVarArr[i17];
            if (h1bVar8.o) {
                if (h1bVar8.a.size() == 0) {
                    N0(i17);
                } else {
                    h1bVarArr[i17].o = false;
                }
            }
            this.U0 = true;
            return;
        }
        m1b m1bVar3 = m1bVar2;
        if (i == e38.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat O0 = dm3.y(j) ? eVar.getMessagesController().O0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (yg2.T(O0)) {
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
                        while (i27 < h1bVarArr.length) {
                            ArrayList arrayList4 = arrayList3;
                            if (h1bVarArr[i27].b(((Integer) arrayList3.get(i6)).intValue(), i5) != null) {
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
                        if (m1bVar3 != null) {
                            m1bVar3.f();
                        }
                        if (no9Var4 != null) {
                            no9Var4.f();
                        }
                        if (no9Var3 != null) {
                            no9Var3.f();
                        }
                        if (g1bVar != null) {
                            g1bVar.X(false);
                        }
                        if (no9Var2 != null) {
                            no9Var2.f();
                        }
                        if (b1bVar != null) {
                            b1bVar.f();
                        }
                        if (no9Var != null) {
                            no9Var.f();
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
            boolean B2 = dm3.B(j);
            int i28 = 0;
            boolean z2 = false;
            while (i28 < arrayList5.size()) {
                vh7 vh7Var4 = (vh7) arrayList5.get(i28);
                if (vh7.r1(vh7Var4.k) == null || vh7Var4.A5()) {
                    arrayList = arrayList5;
                    m1bVar = m1bVar3;
                } else {
                    int i0 = q57.i0(vh7Var4.k);
                    m1bVar = m1bVar3;
                    if (i0 == -1) {
                        return;
                    }
                    h1b h1bVar9 = h1bVarArr[i0];
                    arrayList = arrayList5;
                    if (h1bVar9.l) {
                        if (h1bVar9.a(vh7Var4, vh7.E0(vh7Var4.k) == j ? 0 : 1, true, B2)) {
                            this.O0[i0] = 1;
                            z2 = true;
                        }
                    }
                }
                i28++;
                arrayList5 = arrayList;
                m1bVar3 = m1bVar;
            }
            m1b m1bVar4 = m1bVar3;
            boolean z3 = true;
            if (z2) {
                this.U0 = true;
                int i29 = 0;
                while (i29 < o0bVarArr.length) {
                    int i30 = o0bVarArr[i29].y;
                    no9 no9Var5 = i30 == 0 ? m1bVar4 : i30 == z3 ? no9Var4 : i30 == 2 ? no9Var3 : i30 == 3 ? g1bVar : i30 == 4 ? no9Var2 : i30 == 5 ? no9Var : i30 == 15 ? b1bVar : null;
                    if (no9Var5 != null) {
                        no9Var5.b();
                        m1bVar4.f();
                        no9Var4.f();
                        no9Var3.f();
                        g1bVar.X(false);
                        no9Var2.f();
                        b1bVar.f();
                        no9Var.f();
                    }
                    i29++;
                    z3 = true;
                }
                S1(z3);
                return;
            }
            return;
        }
        if (i == e38.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.V0) {
                int i31 = l.longValue() == j ? 0 : 1;
                for (h1b h1bVar10 : h1bVarArr) {
                    h1bVar10.d(i31, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i32 = e38.j2;
        int i33 = e38.h2;
        int i34 = e38.i2;
        if (i == i32 || i == i34 || i == i33) {
            if (i != i33 && i != i34) {
                if (((vh7) objArr[0]).T == 0) {
                    for (int i35 = 0; i35 < o0bVarArr.length; i35++) {
                        int childCount = o0bVarArr[i35].h.getChildCount();
                        for (int i36 = 0; i36 < childCount; i36++) {
                            View childAt2 = o0bVarArr[i35].h.getChildAt(i36);
                            if (childAt2 instanceof nxa) {
                                nxa nxaVar2 = (nxa) childAt2;
                                if (nxaVar2.getMessage() != null) {
                                    nxaVar2.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i37 = 0; i37 < o0bVarArr.length; i37++) {
                o0b o0bVar3 = o0bVarArr[i37];
                if (o0bVar3 != null && (bzaVar = o0bVar3.h) != null) {
                    int childCount2 = bzaVar.getChildCount();
                    for (int i38 = 0; i38 < childCount2; i38++) {
                        View childAt3 = o0bVarArr[i37].h.getChildAt(i38);
                        if (childAt3 instanceof nxa) {
                            nxa nxaVar3 = (nxa) childAt3;
                            if (nxaVar3.getMessage() != null) {
                                nxaVar3.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == e38.G5) {
            fpb fpbVar = (fpb) objArr[0];
            c0b c0bVar = this.S;
            if (c0bVar == null || fpbVar != c0bVar.s) {
                e0b e0bVar = this.T;
                if (e0bVar == null || fpbVar != e0bVar.s) {
                    Iterator it = this.b2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        r1b r1bVar = (r1b) it.next();
                        if (r1bVar.c.s == fpbVar) {
                            i4 = r1bVar.a;
                            break;
                        }
                    }
                } else {
                    i4 = 9;
                }
            } else {
                i4 = 8;
            }
            o0b Q = Q(i4);
            if (Q != null) {
                if (Q.b != (fpbVar.g() > 0)) {
                    Q.b = fpbVar.g() > 0;
                    H1(Q, true);
                }
            }
            if (Q != null) {
                an.t2(Q.h);
                if (Q.h.getLayoutManager() instanceof xh6) {
                    oo9 oo9Var = Q.h;
                    A(Q, oo9Var, (xh6) oo9Var.getLayoutManager());
                }
            }
            i0b i0bVar = this.s1;
            if (i0bVar != null) {
                i0bVar.c0();
                return;
            }
            return;
        }
        if (i == e38.E5) {
            for (o0b o0bVar4 : o0bVarArr) {
                if (o0bVar4 != null && o0bVar4.h != null && m0(o0bVar4.y)) {
                    if (!o0() || o0bVar4.h.getAdapter() == null) {
                        for (int i39 = 0; i39 < o0bVar4.h.getChildCount(); i39++) {
                            View childAt4 = o0bVar4.h.getChildAt(i39);
                            if (childAt4 instanceof v1b) {
                                v1b v1bVar2 = (v1b) childAt4;
                                hp hpVar = v1bVar2.T;
                                if (!v1bVar2.h0 || (vh7Var = v1bVar2.n) == null || (storyItem = vh7Var.l) == null || (storyViews = storyItem.views) == null) {
                                    v1bVar2.R = false;
                                    hpVar.t("", false, true);
                                } else {
                                    int i40 = storyViews.views_count;
                                    v1bVar2.R = i40 > 0;
                                    hpVar.t(an.p0(i40, 0), true, true);
                                }
                            }
                        }
                    } else {
                        an.t2(o0bVar4.h);
                    }
                }
            }
            return;
        }
        if (i == e38.l3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.J.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i41 = e38.m3;
        d1b d1bVar = this.K;
        if (i == i41) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                d1bVar.F(true);
                S1(true);
                z();
                Y0();
                return;
            }
            return;
        }
        if (i == e38.r) {
            d1bVar.F(true);
            return;
        }
        if (i == e38.M3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == e38.d4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                g0b g0bVar = this.Q;
                if (g0bVar != null) {
                    TLRPC.ChatFull chatFull = g0bVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i42 = 0; i42 < g0bVar.d.participants.participants.size(); i42++) {
                            g0bVar.d.participants.participants.get(i42).setRank(longValue4, str);
                        }
                    }
                    for (o0b o0bVar5 : o0bVarArr) {
                        if (o0bVar5.y == 7) {
                            an.a4(o0bVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == e38.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i43 = 0; i43 < o0bVarArr.length; i43++) {
                if (o0bVarArr[i43].h.getAdapter() == b1bVar) {
                    bza bzaVar7 = o0bVarArr[i43].h;
                    ArrayList arrayList6 = b1bVar.n;
                    for (int i44 = 0; i44 < arrayList6.size(); i44++) {
                        vh7 vh7Var5 = (vh7) arrayList6.get(i44);
                        if (vh7Var5 != null && vh7Var5.H1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = vh7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                vh7.r6(tL_messageMediaPoll, pollResults);
                                b1bVar.g(i44);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pza pzaVar = this.z0;
        if (pzaVar != null) {
            canvas.save();
            canvas.translate(pzaVar.getX(), pzaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        mza mzaVar = this.I0;
        if (mzaVar != null) {
            int i = mzaVar.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(mzaVar.getX(), mzaVar.getY());
                mzaVar.setDrawOverlay(true);
                mzaVar.draw(canvas);
                mzaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof o0b) && this.V1 < this.T1) {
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
        o0b[] o0bVarArr = this.b0;
        float top = o0bVarArr[0].getTop();
        xya xyaVar = this.P;
        if (xyaVar != null && ((i = o0bVarArr[0].y) == 8 || z0(i))) {
            top -= xyaVar.getVisualHeight();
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
            g31.u(eVar.getParentActivity(), str);
        }
    }

    public final void f(View view) {
        o0b[] o0bVarArr = this.b0;
        addView(view, Math.max(indexOfChild(o0bVarArr[0]), indexOfChild(o0bVarArr[1])) + 1, tzg.e(-1, 0, 48));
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
                spannableStringBuilder.append((CharSequence) qo6.M0(2131746266, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new hr2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) qo6.M0(2131744262, null));
            }
        }
        return this.N1;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        vh7 vh7Var;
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
                if (num.intValue() > 0 && (vh7Var = (vh7) sparseArrayArr[i].get(num.intValue())) != null && (message = vh7Var.k) != null && message.noforwards) {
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
        c0b c0bVar = this.S;
        if (c0bVar == null || c0bVar.s == null) {
            return;
        }
        e eVar = this.k1;
        if (z && arrayList.size() > eVar.getMessagesController().r4.G2.f()) {
            w50.w(qo6.G(eVar.getMessagesController().r4.G2.f(), "StoriesPinLimit", new Object[0]), x51.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        fpb fpbVar = c0bVar.s;
        int i = fpbVar.c;
        ArrayList arrayList2 = fpbVar.g;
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
        boolean z3 = arrayList3.size() > kq7.w1(i).r4.G2.f();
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
                fpbVar.d(true);
                ejd ejdVar = new ejd();
                ejdVar.id.addAll(arrayList2);
                ejdVar.peer = kq7.w1(i).n1(fpbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(ejdVar, new cj2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            w50.w(qo6.G(eVar.getMessagesController().r4.G2.f(), "StoriesPinLimit", new Object[0]), x51.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            x51.b0(eVar).I(R.raw.ic_pin, an.X2(qo6.G(arrayList.size(), "StoriesPinned", new Object[0])), qo6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            w50.w(qo6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), x51.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public SparseArray<vh7> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        o0b o0bVar;
        o0b o0bVar2;
        fpb fpbVar;
        fpb fpbVar2;
        float f = 1.0f;
        o0b[] o0bVarArr = this.b0;
        if (o0bVarArr != null && (o0bVar = o0bVarArr[0]) != null && (o0bVar2 = o0bVarArr[1]) != null && o0bVar.r != null && o0bVar2.r != null) {
            int i = o0bVar.y;
            int i3 = o0bVar2.y;
            boolean z = z0(i) || i == 8;
            boolean z2 = z0(i3) || i3 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - o0bVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - o0bVarArr[1].r.getVisibilityFactor();
                p1b B1 = B1(o0bVarArr[0].y);
                if (i == 8 || (B1 != null && (fpbVar2 = B1.s) != null && fpbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                p1b B12 = B1(i3);
                if (i3 != 8 && (B12 == null || (fpbVar = B12.s) == null || fpbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return an.V1(visibilityFactor, f, Math.abs(o0bVarArr[0].getTranslationX() / o0bVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[1];
        if (o0bVar != null && o0bVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return o0bVarArr[1].y;
            }
            if (Math.abs(o0bVarArr[1].getTranslationX()) < o0bVarArr[1].getMeasuredWidth() / 2.0f) {
                return o0bVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public oo9 getCurrentListView() {
        a0b a0bVar;
        o0b o0bVar = this.b0[0];
        int i = o0bVar.y;
        return i == 13 ? this.N.getCurrentListView() : i == 14 ? this.O.getCurrentListView() : (i != 12 || (a0bVar = this.M) == null) ? o0bVar.h : a0bVar.a.E0;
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

    public tj9 getSearchOptionsItem() {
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
        xya xyaVar = this.P;
        if (xyaVar != null && currentTabId == 8) {
            int currentAlbumId = xyaVar.getCurrentAlbumId();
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
            o0b[] o0bVarArr = this.b0;
            if (i >= o0bVarArr.length) {
                return f;
            }
            o0b o0bVar = o0bVarArr[i];
            if (o0bVar != null) {
                f = ((1.0f - Math.abs(o0bVar.getTranslationX() / getWidth())) * o0bVar.y) + f;
            }
            i++;
        }
    }

    public ArrayList<ssd> getThemeDescriptions() {
        ArrayList<ssd> arrayList = new ArrayList<>();
        arrayList.add(new ssd(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.t6));
        int i = ord.t8;
        arrayList.add(new ssd(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        t7 t7Var = this.l0;
        if (t7Var != null) {
            arrayList.add(new ssd(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        }
        t7 t7Var2 = this.k0;
        if (t7Var2 != null) {
            arrayList.add(new ssd(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = ord.s8;
        ImageView imageView = this.t0;
        arrayList.add(new ssd(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (rsd) null, i3));
        arrayList.add(new ssd(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (rsd) null, ord.pi));
        pza pzaVar = this.z0;
        arrayList.add(new ssd(pzaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.oi));
        arrayList.add(new ssd(pzaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.ni));
        arrayList.add(new ssd(pzaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.qi));
        mza mzaVar = this.I0;
        if (mzaVar != null) {
            arrayList.add(new ssd(mzaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rsd) null, ord.p7));
            arrayList.add(new ssd(mzaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (rsd) null, ord.o7));
            arrayList.add(new ssd(mzaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rsd) null, ord.s7));
            arrayList.add(new ssd(mzaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (rsd) null, ord.u7));
        }
        final int i4 = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i4 >= o0bVarArr.length) {
                return arrayList;
            }
            rsd rsdVar = new rsd() { // from class: lya
                @Override // rsd
                public final void b() {
                    o0b[] o0bVarArr2 = s1b.this.b0;
                    int i5 = i4;
                    bza bzaVar = o0bVarArr2[i5].h;
                    if (bzaVar != null) {
                        int childCount = bzaVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = o0bVarArr2[i5].h.getChildAt(i6);
                            if (childAt instanceof w1b) {
                                w1b w1bVar = (w1b) childAt;
                                for (int i7 = 0; i7 < 6; i7++) {
                                    w1bVar.a[i7].e.invalidate();
                                }
                            } else if (childAt instanceof pc9) {
                                ((pc9) childAt).u(0);
                            } else if (childAt instanceof jfe) {
                                ((jfe) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // rsd
                public final void a(float f) {
                }
            };
            arrayList.add(new ssd(o0bVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
            arrayList.add(new ssd(o0bVarArr[i4].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.c6));
            arrayList.add(new ssd(o0bVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
            int i5 = ord.b6;
            arrayList.add(new ssd(o0bVarArr[i4].h, 0, new Class[]{vn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rsd) null, i5));
            arrayList.add(new ssd(o0bVarArr[i4].h, 0, new Class[]{jfe.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, rsdVar, ord.h6));
            arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.I7));
            arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.J7));
            arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.K7));
            arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.L7));
            arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.M7));
            arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.N7));
            arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.O7));
            int i6 = ord.c7;
            arrayList.add(new ssd(o0bVarArr[i4].h, TLObject.FLAG_13, new Class[]{rxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i6));
            int i7 = ord.e7;
            arrayList.add(new ssd(o0bVarArr[i4].h, TLObject.FLAG_14, new Class[]{rxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i7));
            arrayList.add(new ssd(o0bVarArr[i4].h, 8, new Class[]{rxa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (rsd) null, ord.ij));
            arrayList.add(new ssd(o0bVarArr[i4].h, 0, new Class[]{vn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rsd) null, i5));
            arrayList.add(new ssd(o0bVarArr[i4].h, TLObject.FLAG_13, new Class[]{nxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i6));
            arrayList.add(new ssd(o0bVarArr[i4].h, TLObject.FLAG_14, new Class[]{nxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i7));
            arrayList.add(new ssd(o0bVarArr[i4].h, TLObject.FLAG_13, new Class[]{uxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i6));
            arrayList.add(new ssd(o0bVarArr[i4].h, TLObject.FLAG_14, new Class[]{uxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i7));
            arrayList.add(new ssd(o0bVarArr[i4].h, TLObject.FLAG_13, new Class[]{w1b.class}, (Paint) null, (Drawable[]) null, rsdVar, i6));
            arrayList.add(new ssd(o0bVarArr[i4].h, TLObject.FLAG_14, new Class[]{w1b.class}, (Paint) null, (Drawable[]) null, rsdVar, i7));
            arrayList.add(new ssd(o0bVarArr[i4].h, 0, new Class[]{l13.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (rsd) null, ord.ui));
            arrayList.add(new ssd(o0bVarArr[i4].h, TLObject.FLAG_13, new Class[]{l13.class}, (Paint) null, (Drawable[]) null, rsdVar, i6));
            arrayList.add(new ssd(o0bVarArr[i4].h, TLObject.FLAG_14, new Class[]{l13.class}, (Paint) null, (Drawable[]) null, rsdVar, i7));
            arrayList.add(new ssd(o0bVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (rsd) null, ord.V6));
            arrayList.add(new ssd(o0bVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A6));
            arrayList.add(new ssd(o0bVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.s6));
            i4++;
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(r0b r0bVar, e eVar, long j, int i) {
        String p = j > 0 ? zfe.p(kq7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j))) : yg2.K(kq7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        qz6.w(sb, kq7.w1(eVar.getCurrentAccount()).S2, "/", p, "/a/");
        sb.append(i);
        r0bVar.a2(R.drawable.media_share, new kta((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 1), qo6.M0(2131744241, null), false, true);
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
        o0b o0bVar;
        tya tyaVar;
        int closestTab = getClosestTab();
        pza pzaVar = this.z0;
        int i = -1;
        int i3 = pzaVar.S.get(pzaVar.n + (z ? 1 : -1), -1);
        xya xyaVar = this.P;
        if (xyaVar != null) {
            if (z0(closestTab) || closestTab == 8) {
                epe epeVar = xyaVar.b;
                i = epeVar.f0.get(epeVar.J + (z ? 1 : -1), -1);
            } else if (z0(i3) || i3 == 8) {
                i = xyaVar.getCurrentAlbumId();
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
                o0b[] o0bVarArr = this.b0;
                o0b o0bVar2 = o0bVarArr[0];
                if (o0bVar2 != null && o0bVar2.y == 13 && (tyaVar = this.N) != null) {
                    ot0 ot0Var = tyaVar.n;
                    if (!z) {
                    }
                }
                o0b o0bVar3 = o0bVarArr[0];
                uya uyaVar = this.O;
                if (o0bVar3 != null && o0bVar3.y == 14 && uyaVar != null) {
                    ot0 ot0Var2 = uyaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (o0bVar = o0bVarArr[0]) == null || o0bVar.y != 13) && ((uyaVar == null || !uyaVar.h()) && (xyaVar == null || !xyaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    pzaVar.setEnabled(false);
                    o0b o0bVar4 = o0bVarArr[1];
                    o0bVar4.y = i3;
                    o0bVar4.setVisibility(0);
                    this.a1 = z;
                    D1(true);
                    if (z) {
                        o0bVarArr[1].setTranslationX(o0bVarArr[0].getMeasuredWidth());
                    } else {
                        o0bVarArr[1].setTranslationX(-o0bVarArr[0].getMeasuredWidth());
                    }
                    Z0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void i(r0b r0bVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = r0bVar.a2(R.drawable.msg_zoomin, new Runnable(this) { // from class: gya
            public final /* synthetic */ s1b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                s1b s1bVar = this.b;
                switch (b2) {
                    case 0:
                        s1bVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        s1bVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, qo6.M0(2131748289, null), false, false);
        final byte b2 = 1;
        viewArr[1] = r0bVar.a2(R.drawable.msg_zoomout, new Runnable(this) { // from class: gya
            public final /* synthetic */ s1b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                s1b s1bVar = this.b;
                switch (b22) {
                    case 0:
                        s1bVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        s1bVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, qo6.M0(2131748288, null), false, false);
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
        uya uyaVar = this.O;
        if (uyaVar != null && uyaVar.h()) {
            return uyaVar.g();
        }
        xya xyaVar = this.P;
        if (xyaVar == null || !xyaVar.f) {
            return false;
        }
        if (xyaVar.a()) {
            return true;
        }
        p1b reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.y1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void j(bza bzaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = bzaVar.getChildCount();
        View view = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = bzaVar.getChildAt(i3);
            if (childAt instanceof it4) {
                view = childAt;
            }
        }
        if (view != null) {
            bzaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new uza(this, bzaVar, sparseBooleanArray, (it4) view, i));
    }

    public final void j0() {
        an.r(this.D0);
        zn1 zn1Var = this.B0;
        if (zn1Var.getTag() == null) {
            return;
        }
        zn1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(zn1Var, (Property<zn1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(zn1Var, (Property<zn1, Float>) View.TRANSLATION_Y, (-an.M(48.0f)) + this.F0));
        this.C0.setInterpolator(d93.g);
        this.C0.addListener(new rza(this, (byte) 0));
        this.C0.start();
    }

    public final void j1(to9 to9Var) {
        if (to9Var instanceof m1b) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (to9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        b1b b1bVar = this.y;
        if (to9Var == b1bVar) {
            b1bVar.r = null;
        }
    }

    @Override // rl3
    public final void k(vl3 vl3Var) {
        e eVar = this.k1;
        if (eVar == null || !eVar.getMessagesController().S1().J(vl3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        ewb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = vl3Var.getDialogId();
        vpb a = vpb.a((oo9) vl3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) ? an.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    @Override // rl3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof tq5);
    }

    public final void l1(int i) {
        pza pzaVar;
        if (this.C1 || (pzaVar = this.z0) == null) {
            return;
        }
        this.R0 = true;
        pzaVar.h(null, i, pzaVar.T.get(i));
    }

    public final void m(boolean z) {
        tj9 tj9Var = this.j0;
        if (tj9Var == null || this.M1 == z) {
            return;
        }
        this.M1 = z;
        if (z || tj9Var.getAnimatedDrawable().e0 >= 20) {
            tj9Var.getAnimatedDrawable().L(this.M1 ? 50 : 100);
        } else {
            tj9Var.getAnimatedDrawable().L(0);
        }
        tj9Var.getAnimatedDrawable().start();
    }

    public final void m1(float f, int i) {
        pza pzaVar = this.z0;
        if (pzaVar != null) {
            pzaVar.j(f, z0(i) ? 8 : i);
        }
        xya xyaVar = this.P;
        if (xyaVar != null) {
            epe epeVar = xyaVar.b;
            if (z0(i)) {
                epeVar.h(f, y1(i));
            } else if (i == 8) {
                epeVar.h(f, 0);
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
            o0b[] o0bVarArr = this.b0;
            if (i >= o0bVarArr.length) {
                if (this.d == 0) {
                    g0b g0bVar = this.Q;
                    g0bVar.d = chatFull;
                    g0bVar.e = arrayList;
                }
                S1(true);
                for (int i3 = 0; i3 < o0bVarArr.length; i3++) {
                    o0b o0bVar = o0bVarArr[i3];
                    if (o0bVar.y == 7 && o0bVar.h.getAdapter() != null) {
                        an.t2(o0bVarArr[i3].h);
                    }
                }
                return;
            }
            o0b o0bVar2 = o0bVarArr[i];
            if (o0bVar2.y == 7 && o0bVar2.h.getAdapter() != null && o0bVarArr[i].h.getAdapter().b() != 0 && this.k1.getMessagesController().S1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean o0() {
        TLRPC.User b2;
        long j = this.c1;
        return j > 0 && (b2 = kq7.w1(this.k1.getCurrentAccount()).b2(Long.valueOf(j))) != null && b2.bot;
    }

    public final void o1(int i, int i3, int i4, int i5) {
        byte b = 1;
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        n();
        uya uyaVar = this.O;
        if (uyaVar != null) {
            if (uyaVar.Q != i3 || uyaVar.R != i4) {
                uyaVar.Q = i3;
                uyaVar.R = i4;
                uyaVar.setClipChildren(i3 == 0 && i4 == 0);
                uyaVar.h.setClipChildren(i3 == 0 && i4 == 0);
                uyaVar.q();
            }
            J1();
        }
        for (o0b o0bVar : this.b0) {
            if (o0bVar != null) {
                o0bVar.setClipChildren(false);
                M1(o0bVar);
                setPageOverscan(o0bVar.h);
                int paddingTop = o0bVar.h.getPaddingTop();
                bza bzaVar = o0bVar.h;
                int paddingLeft = bzaVar.getPaddingLeft();
                bza bzaVar2 = o0bVar.h;
                int U = U(o0bVar.y);
                bzaVar2.k3 = U;
                int paddingRight = o0bVar.h.getPaddingRight();
                bza bzaVar3 = o0bVar.h;
                int T = T(y0());
                bzaVar3.l3 = T;
                bzaVar.setPadding(paddingLeft, U, paddingRight, T);
                int paddingTop2 = paddingTop - o0bVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    an.K(o0bVar.h, new bya(o0bVar, paddingTop2, b));
                }
                o0bVar.r.setPadding(0, i, 0, i5);
                a0b a0bVar = this.M;
                if (a0bVar != null && a0bVar.getParent() == o0bVar) {
                    q1(an.M(56.0f) + i, a0bVar);
                }
                tya tyaVar = this.N;
                if (tyaVar != null && tyaVar.getParent() == o0bVar) {
                    q1(i, tyaVar);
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
            o0b[] o0bVarArr = this.b0;
            if (i >= o0bVarArr.length) {
                return;
            }
            bza bzaVar = o0bVarArr[i].h;
            if (bzaVar != null) {
                bzaVar.getViewTreeObserver().addOnPreDrawListener(new vza(this, i, b));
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
        s1b s1bVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        i0b i0bVar = this.s1;
        int i6 = 0;
        int height = i0bVar.d() != null ? i0bVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i3);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt == null || childAt.getVisibility() == 8) {
                s1bVar = this;
                i4 = i;
            } else if (childAt instanceof o0b) {
                s1bVar = this;
                i4 = i;
                s1bVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                bza bzaVar = ((o0b) childAt).h;
                bzaVar.setPadding(bzaVar.getPaddingLeft(), bzaVar.i3, bzaVar.getPaddingRight(), bzaVar.j3);
            } else {
                s1bVar = this;
                i4 = i;
                i5 = i3;
                s1bVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                i6++;
                this = s1bVar;
                i = i4;
                i3 = i5;
            }
            i5 = i3;
            i6++;
            this = s1bVar;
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
                    ns5 ns5Var = this.t1;
                    if (ns5Var != null) {
                        ns5Var.f(true);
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
                    o0b[] o0bVarArr = this.b0;
                    if (z && (!this.a1 ? x < 0 : x > 0)) {
                        if (!h1(motionEvent, x < 0)) {
                            this.n1 = true;
                            this.m1 = false;
                            o0bVarArr[0].setTranslationX(0.0f);
                            o0bVarArr[1].setTranslationX(this.a1 ? o0bVarArr[0].getMeasuredWidth() : -o0bVarArr[0].getMeasuredWidth());
                            m1(0.0f, o0bVarArr[1].y);
                            Z0(getTabProgress());
                        }
                    }
                    if (this.n1 && !this.m1) {
                        if (Math.abs(x) >= an.d1(true, 0.3f) && Math.abs(x) > abs) {
                            h1(motionEvent, x < 0);
                        }
                    } else if (this.m1) {
                        o0bVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            o0bVarArr[1].setTranslationX(o0bVarArr[0].getMeasuredWidth() + x);
                        } else {
                            o0bVarArr[1].setTranslationX(x - o0bVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / o0bVarArr[0].getMeasuredWidth();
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
                        m1(abs2, o0bVarArr[1].y);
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
            TLRPC.User b2 = kq7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j));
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
        return yg2.V(eVar.getMessagesController().O0(Long.valueOf(this.W0.id)));
    }

    public final void p1(int i, boolean z) {
        this.r0.a(i, z);
        n4b n4bVar = this.f;
        if (n4bVar != null) {
            n4bVar.Z(i, z);
        }
    }

    public boolean q() {
        return !(this instanceof tq5);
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
            n4b n4bVar = this.f;
            if (n4bVar != null) {
                if (z) {
                    R1();
                    n4bVar.h0();
                } else {
                    n4bVar.L();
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
            this.E1.addListener(new sza(b, this, z));
            this.E1.start();
            if (z) {
                R1();
            }
        }
    }

    public final boolean s() {
        o0b o0bVar;
        o0b[] o0bVarArr = this.b0;
        if (o0bVarArr != null && (o0bVar = o0bVarArr[0]) != null) {
            boolean m0 = m0(o0bVar.y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean s0() {
        o0b[] o0bVarArr = this.b0;
        if (o0bVarArr == null) {
            return false;
        }
        for (o0b o0bVar : o0bVarArr) {
            if (o0bVar != null && o0bVar.e()) {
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
                    h1b[] h1bVarArr = this.i1;
                    if (i >= h1bVarArr.length) {
                        break;
                    }
                    if (h1bVarArr[i].b[1].size() == 0) {
                        h1b h1bVar = h1bVarArr[i];
                        h1bVar.j[1] = this.W0.migrated_from_max_id;
                        h1bVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.W0;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        pza pzaVar = this.z0;
        if (pzaVar != null) {
            pzaVar.setInitialTabId(n0() ? 9 : 8);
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

    public void setForwardRestrictedHint(ns5 ns5Var) {
        this.t1 = ns5Var;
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
                pza pzaVar = this.z0;
                int currentTabId = pzaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && p0() && currentTabId != pzaVar.getFirstTabId()) {
                    int firstTabId = pzaVar.getFirstTabId();
                    pzaVar.setInitialTabId(firstTabId);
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
            o0b[] o0bVarArr = this.b0;
            if (i6 >= o0bVarArr.length) {
                break;
            }
            o0bVarArr[i6].setTranslationY(this.B1);
            i6++;
        }
        cq3 cq3Var = this.G0;
        if (cq3Var == null) {
            mza mzaVar = this.I0;
            if (mzaVar != null) {
                mzaVar.setTranslationY(an.M(48.0f) + i3);
            }
        } else if (cq3Var != null) {
            cq3Var.setTranslationY(this.B1);
        }
        this.F0 = i3;
        zn1 zn1Var = this.B0;
        zn1Var.setTranslationY((zn1Var.getTag() == null ? -an.M(48.0f) : 0) + this.F0);
    }

    public void setPagesGlassEngine(ea5 ea5Var) {
        this.W1 = ea5Var;
        uya uyaVar = this.O;
        if (uyaVar != null) {
            uyaVar.setGlassEngine(ea5Var);
        }
        for (o0b o0bVar : this.b0) {
            if (o0bVar != null) {
                o0bVar.h.setCaptureSectionsDecoratorAllowed(true);
                ea5Var.b(o0bVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            o0b[] o0bVarArr = this.b0;
            if (o0bVarArr != null) {
                for (o0b o0bVar : o0bVarArr) {
                    if (o0bVar != null) {
                        bza bzaVar = o0bVar.h;
                        int paddingLeft = bzaVar.getPaddingLeft();
                        bza bzaVar2 = o0bVar.h;
                        int i3 = bzaVar2.i3;
                        int paddingRight = bzaVar2.getPaddingRight();
                        bza bzaVar3 = o0bVar.h;
                        int T = T(y0());
                        bzaVar3.l3 = T;
                        bzaVar.setPadding(paddingLeft, i3, paddingRight, T);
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
            o0b[] o0bVarArr = this.b0;
            if (i >= o0bVarArr.length) {
                return;
            }
            H1(o0bVarArr[i], true);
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
            o0b[] o0bVarArr = this.b0;
            if (i3 >= o0bVarArr.length) {
                break;
            }
            lza lzaVar = o0bVarArr[i3].r;
            int measuredHeight = getMeasuredHeight();
            o0b o0bVar = o0bVarArr[i3];
            lza lzaVar2 = o0bVar.r;
            int i4 = o0bVar.y;
            boolean z = i4 == 8 || z0(i4);
            int M2 = an.M(12.0f) + an.M(48.0f) + this.S1 + (z ? an.M(42.0f) : 0);
            if (lzaVar2.a.getMeasuredHeight() > 0) {
                M = lzaVar2.a.getMeasuredHeight();
            } else {
                M = an.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, an.M(30.0f) + (((M2 << 1) + M) - (lzaVar2.getPaddingTop() - lzaVar2.getPaddingBottom()))))) / 2.0f;
            lzaVar.setTranslationY(f);
            o0bVarArr[i3].n.setTranslationY(-f);
            i3++;
        }
        tya tyaVar = this.N;
        if (tyaVar != null) {
            tyaVar.setVisibleHeight(i);
        }
        uya uyaVar = this.O;
        if (uyaVar != null) {
            uyaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        o0b o0bVar;
        o0b[] o0bVarArr = this.b0;
        if (o0bVarArr != null && (o0bVar = o0bVarArr[0]) != null && (!this.d1 || !m0(o0bVar.y))) {
            boolean m0 = m0(o0bVarArr[0].y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[0];
        return (o0bVar == null || o0bVar.h.getFastScroll() == null || !o0bVarArr[0].h.getFastScroll().n) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t1(int i, boolean z) {
        int i3;
        o0b Q;
        s0b s0bVar;
        if (z && getY() != 0.0f && this.c) {
            return;
        }
        if (z && m0(i) && X(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.c1);
        bundle.putLong("topic_id", this.d);
        h1b[] h1bVarArr = this.i1;
        if (z && (Q = Q(0)) != null) {
            ArrayList arrayList = h1bVarArr[0].e;
            int K0 = Q.s.K0();
            if (K0 >= 0) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        s0bVar = null;
                        break;
                    } else {
                        if (K0 <= ((s0b) arrayList.get(i4)).b) {
                            s0bVar = (s0b) arrayList.get(i4);
                            break;
                        }
                        i4++;
                    }
                }
                if (s0bVar == null) {
                    s0bVar = (s0b) w50.g(1, arrayList);
                }
                if (s0bVar != null) {
                    i3 = s0bVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    ib1 ib1Var = new ib1(h1bVarArr[0].q, i3, bundle);
                    ib1Var.Q = new zl8(this, (byte) 20);
                    this.k1.presentFragment(ib1Var);
                }
            }
        }
        i3 = 0;
        if (i != 9) {
        }
        ib1 ib1Var2 = new ib1(h1bVarArr[0].q, i3, bundle);
        ib1Var2.Q = new zl8(this, (byte) 20);
        this.k1.presentFragment(ib1Var2);
    }

    public final boolean u0() {
        uya uyaVar = this.O;
        if (uyaVar != null && uyaVar.h()) {
            return true;
        }
        xya xyaVar = this.P;
        return xyaVar != null && xyaVar.f;
    }

    public final void u1(int i) {
        int y1 = y1(getClosestTab());
        xya xyaVar = this.P;
        if (y1 != i) {
            if (xyaVar != null) {
                xyaVar.b.f(i, xyaVar.d.i(i));
                return;
            }
            return;
        }
        xyaVar.setReorderingAlbums(true);
        r1b z1 = z1(i);
        q1b q1bVar = z1.c;
        o0b Q = Q(z1.a);
        if (Q == null) {
            return;
        }
        bza bzaVar = Q.h;
        for (int i3 = 0; i3 < bzaVar.getChildCount(); i3++) {
            View childAt = bzaVar.getChildAt(i3);
            if (childAt instanceof v1b) {
                ((v1b) childAt).l(true, true);
            }
        }
        if (q1bVar != null) {
            if (!q1bVar.y) {
                q1bVar.y = true;
            }
            this.y1 = q1bVar.P();
        }
        L1(true);
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.v1.a(d0(ord.X5));
            yf0 yf0Var = this.u0;
            if (yf0Var != null) {
                yf0Var.a(d0(ord.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(d0(ord.s8));
            }
            F1();
            invalidate();
            for (o0b o0bVar : this.b0) {
                if (o0bVar != null && o0bVar.P) {
                    o0bVar.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final boolean v0(int i) {
        return i == 7 ? this.s1.f0() : (w0() || i == 0 || m0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    public final void v1() {
        int i = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i >= o0bVarArr.length) {
                return;
            }
            int childCount = o0bVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = o0bVarArr[i].h.getChildAt(i3);
                if (childAt instanceof l13) {
                    ImageReceiver photoImage = ((l13) childAt).getPhotoImage();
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
        xh5 xh5Var;
        View[] viewPages;
        tya tyaVar = this.N;
        if (tyaVar != null && (viewPages = tyaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof yt0) {
                    ((yt0) view).h.c();
                }
            }
        }
        o0b[] o0bVarArr = this.b0;
        if (o0bVarArr != null) {
            for (o0b o0bVar : o0bVarArr) {
                if (o0bVar != null && (xh5Var = o0bVar.O) != null) {
                    xh5Var.c();
                }
            }
        }
    }

    public boolean w0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void w1(boolean z) {
        r1b z1 = z1(y1(getClosestTab()));
        q1b q1bVar = z1.c;
        if (q1bVar != null && q1bVar.s != null) {
            ArrayList P = q1bVar.P();
            ArrayList arrayList = this.y1;
            boolean z2 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.y1 == null || z2) {
                    q1bVar.s.C(P, true);
                }
            } else if (z2) {
                q1bVar.s.C(this.y1, false);
                q1bVar.f();
            }
        }
        this.y1 = null;
        xya xyaVar = this.P;
        if (z) {
            xyaVar.setReorderingAlbums(false);
        } else {
            xyaVar.d(false, false);
        }
        o0b Q = Q(z1.a);
        if (Q != null) {
            bza bzaVar = Q.h;
            for (int i = 0; i < bzaVar.getChildCount(); i++) {
                View childAt = bzaVar.getChildAt(i);
                if (childAt instanceof v1b) {
                    ((v1b) childAt).l(false, true);
                }
            }
        }
        if (q1bVar == null || !q1bVar.y) {
            return;
        }
        q1bVar.y = false;
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        tya tyaVar;
        a0b a0bVar;
        uya uyaVar;
        o0b[] o0bVarArr = this.b0;
        int length = o0bVarArr.length;
        for (int i = 0; i < length; i++) {
            o0b o0bVar = o0bVarArr[i];
            if (o0bVar != null && o0bVar.getVisibility() == 0) {
                if (o0bVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (ipe.c(o0bVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        o0bVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (o0bVar.y == 14 && (uyaVar = this.O) != null && uyaVar.getParent() == o0bVar) {
                    for (View view : uyaVar.h.getViewPages()) {
                        if ((view instanceof kb9) && view.getVisibility() == 0) {
                            za zaVar = ((kb9) view).f;
                            rn0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    oo9 currentListView = (o0bVar.y == 12 && (a0bVar = this.M) != null && a0bVar.getParent() == o0bVar) ? a0bVar.a.E0 : (o0bVar.y == 13 && (tyaVar = this.N) != null && tyaVar.getParent() == o0bVar) ? tyaVar.getCurrentListView() : o0bVar.h;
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
                o0b[] o0bVarArr = this.b0;
                float x = o0bVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                this.b1 = Math.abs(x) < ((float) o0bVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new fga(this, (byte) 11));
                boolean z = this.b1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(o0bVarArr[0], (Property<o0b, Float>) property, 0.0f), ObjectAnimator.ofFloat(o0bVarArr[1], (Property<o0b, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(o0bVarArr[0], (Property<o0b, Float>) property, 0.0f), ObjectAnimator.ofFloat(o0bVarArr[1], (Property<o0b, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = o0bVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(o0bVarArr[0], (Property<o0b, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(o0bVarArr[1], (Property<o0b, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(o0bVarArr[0], (Property<o0b, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(o0bVarArr[1], (Property<o0b, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.Y0.setInterpolator(j2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (an.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.Y0.setDuration(Math.max(e38.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.Y0.addListener(new rza(this, b));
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
        s1b s1bVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        o0b Q = Q(0);
        if (Q != null && Q.getMeasuredHeight() > 0 && Q.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(Q.getMeasuredWidth(), Q.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                mk4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.x1 = true;
                Q.h.draw(new Canvas(bitmap2));
                View view = new View(Q.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                Q.addView(view);
                s1bVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new y32(s1bVar, view, Q, bitmap2, (byte) 5)).start();
                Q.h.setAlpha(0.0f);
                Q.h.animate().alpha(1.0f).setUpdateListener(new fga(Q, (byte) 12)).setDuration(200L).start();
                k1b k1bVar = s1bVar.j1;
                int[] iArr = k1bVar.c;
                arrayList = k1bVar.n[0].a;
                h1b[] h1bVarArr = s1bVar.i1;
                h1b h1bVar = h1bVarArr[0];
                int[] iArr2 = h1bVar.f;
                iArr2[1] = 0;
                b = h1bVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                h1bVar.h = false;
                long j = s1bVar.c1;
                s1bVar.B0(0, !dm3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                s1bVar.M0(false);
                s1bVar.s1.c0();
                boolean B = dm3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    vh7 vh7Var = (vh7) arrayList.get(i);
                    h1b h1bVar2 = h1bVarArr[0];
                    byte b2 = h1bVar2.q;
                    if (b2 == 0) {
                        h1bVar2.a(vh7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (vh7.d4(vh7Var.k)) {
                            h1bVarArr[0].a(vh7Var, 0, false, B);
                        }
                    } else if (!vh7.d4(vh7Var.k)) {
                        h1bVarArr[0].a(vh7Var, 0, false, B);
                    }
                }
            }
        }
        s1bVar = this;
        k1b k1bVar2 = s1bVar.j1;
        int[] iArr3 = k1bVar2.c;
        arrayList = k1bVar2.n[0].a;
        h1b[] h1bVarArr2 = s1bVar.i1;
        h1b h1bVar3 = h1bVarArr2[0];
        int[] iArr22 = h1bVar3.f;
        iArr22[1] = 0;
        b = h1bVar3.q;
        if (b != 0) {
        }
        h1bVar3.h = false;
        long j3 = s1bVar.c1;
        s1bVar.B0(0, !dm3.B(j3) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        s1bVar.M0(false);
        s1bVar.s1.c0();
        boolean B2 = dm3.B(j3);
        while (i < arrayList.size()) {
        }
    }

    public boolean y0() {
        return false;
    }

    public final int y1(int i) {
        r1b A1 = A1(i);
        if (A1 == null) {
            return -1;
        }
        return A1.b;
    }

    public final void z() {
        pza pzaVar = this.z0;
        if (pzaVar.e(pzaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = pzaVar.getFirstTabId();
        pzaVar.setInitialTabId(firstTabId);
        this.b0[0].y = firstTabId;
        D1(false);
        int[] iArr = this.j1.a;
        this.Q0 = (iArr[0] < 0 || iArr[1] < 0) ? pzaVar.getCurrentTabId() : -1;
    }

    public final r1b z1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        r1b r1bVar = (r1b) hashMap.get(valueOf);
        if (r1bVar != null) {
            return r1bVar;
        }
        r1b r1bVar2 = new r1b(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), r1bVar2);
        this.c2.put(Integer.valueOf(r1bVar2.a), Integer.valueOf(i));
        return r1bVar2;
    }

    public void Q0() {
    }

    public void W0() {
    }

    @Override // rl3
    public final void r() {
    }

    public void P0(SparseArray sparseArray) {
    }

    public void X0(boolean z) {
    }

    public int i1(int i) {
        return i;
    }

    @Override // rl3
    public final void o(vl3 vl3Var) {
    }

    @Override // rl3
    public final void u(vl3 vl3Var) {
    }

    @Override // rl3
    public final void v(vl3 vl3Var) {
    }
}
