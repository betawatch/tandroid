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
import android.graphics.Rect;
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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class uoa extends FrameLayout implements ptb, as7, jh3, gc9 {
    public static final int[] v2 = {0, 1, 2, 4};
    public static final xh3 w2 = new xh3((byte) 3);
    public static final int x2 = pl.M(7.0f);
    public static final int y2 = pl.M(7.0f) + pl.M(14.0f);
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final mn4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final ee0 G0;
    public final jna G1;
    public final a H;
    public final ArrayList H0;
    public gk5 H1;
    public final bra I;
    public final ArrayList I0;
    public final stb I1;
    public final ira J;
    public final ArrayList J0;
    public final z25 J1;
    public final bna K;
    public final ArrayList K0;
    public final hea K1;
    public final ooa L;
    public final rma L0;
    public boolean L1;
    public final ioa M;
    public final oma M0;
    public final co M1;
    public final hoa N;
    public final fm1 N0;
    public ArrayList N1;
    public final hoa O;
    public AnimatorSet O0;
    public q49 O1;
    public final hoa P;
    public final vka P0;
    public final era P1;
    public final coa Q;
    public final ArrayList Q0;
    public int Q1;
    public final kna R;
    public float R0;
    public boolean R1;
    public final ina S;
    public final vl3 S0;
    public int S1;
    public final gna T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final foa U;
    public final nma U0;
    public final SparseArray U1;
    public final goa V;
    public final int V0;
    public long V1;
    public final cna W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final yma Y1;
    public ga9 Z0;
    public qbb Z1;
    public boolean a;
    public final rla a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final sla b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final vla c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final hna d0;
    public int d1;
    public int d2;
    public int e;
    public final jy5 e0;
    public boolean e1;
    public boolean e2;
    public int f;
    public final ena f0;
    public long f1;
    public int f2;
    public final roa g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final qla h0;
    public TLRPC.UserFull h1;
    public int h2;
    public final roa i0;
    public AnimatorSet i1;
    public int i2;
    public final qna j0;
    public boolean j1;
    public f25 j2;
    public final qna k0;
    public boolean k1;
    public float k2;
    public final qna l0;
    public boolean l1;
    public final RectF l2;
    public final nna m0;
    public final long m1;
    public Runnable m2;
    public float n;
    public final pna[] n0;
    public boolean n1;
    public int n2;
    public final r7 o0;
    public boolean o1;
    public final HashMap o2;
    public final r7 p0;
    public final int[] p1;
    public final HashMap p2;
    public final r7 q0;
    public float q1;
    public int q2;
    public boolean r;
    public float r0;
    public boolean r1;
    public int r2;
    public int s;
    public float s0;
    public int s1;
    public boolean s2;
    public final TextView t0;
    public int t1;
    public int t2;
    public final ImageView u0;
    public final bma u1;
    public int u2;
    public final o79 v0;
    public float v1;
    public int w;
    public final r7 w0;
    public final joa[] w1;
    public int x;
    public final r7 x0;
    public final moa x1;
    public final Rect y;
    public final r7 y0;
    public final e y1;
    public final r7 z0;
    public int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v52 */
    /* JADX WARN: Type inference failed for: r15v21, types: [int] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v43 */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, android.view.ViewGroup, as7, java.lang.Object, uoa] */
    /* JADX WARN: Type inference failed for: r1v1, types: [uoa] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewGroup, uoa] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, android.view.ViewGroup, vl3, xm] */
    /* JADX WARN: Type inference failed for: r2v21, types: [a2a, android.view.View, oma] */
    /* JADX WARN: Type inference failed for: r2v43, types: [mc9, zla] */
    /* JADX WARN: Type inference failed for: r2v46, types: [androidx.recyclerview.widget.RecyclerView, zla] */
    /* JADX WARN: Type inference failed for: r4v23, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r53v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v41, types: [tb9] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [jm0] */
    /* JADX WARN: Type inference failed for: r8v22 */
    public uoa(Context context, long j, moa moaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, jna jnaVar, int i4, stb stbVar, jm0 jm0Var) {
        super(context);
        float f;
        float f2;
        bra braVar;
        boolean z;
        ?? r8;
        boolean z2;
        ?? r14;
        ?? r1;
        boolean z3;
        pna pnaVar;
        xla xlaVar;
        wb9 wb9Var;
        r7 a;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        TL_bots.BotInfo botInfo;
        ?? r12 = this;
        Context context2 = context;
        TLRPC.ChatFull chatFull2 = chatFull;
        stb stbVar2 = stbVar;
        r12.y = new Rect();
        r12.n0 = new pna[2];
        r12.H0 = new ArrayList(10);
        r12.I0 = new ArrayList(10);
        r12.J0 = new ArrayList(10);
        r12.K0 = new ArrayList(10);
        r12.P0 = new vka(r12, (byte) 14);
        r12.Q0 = new ArrayList();
        r12.W0 = new Paint();
        r12.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        r12.n1 = false;
        r12.o1 = false;
        r12.p1 = new int[]{3, 3};
        r12.u1 = new bma(r12);
        r12.v1 = -5.0f;
        r12.w1 = new joa[9];
        r12.M1 = new co((byte) 0);
        r12.U1 = new SparseArray();
        r12.X1 = -1;
        r12.Y1 = new yma(r12);
        r12.a2 = 0.0f;
        r12.i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        r12.l2 = new RectF();
        r12.n2 = -1;
        r12.o2 = new HashMap();
        r12.p2 = new HashMap();
        r12.s2 = true;
        z25 z25Var = new z25();
        r12.J1 = z25Var;
        z25Var.a(r12.e0(wtb.d6));
        jm0 jm0Var2 = jm0Var == null ? new jm0(z25Var, z25Var, z25Var) : jm0Var;
        r12.F = i4;
        r12.I1 = stbVar2;
        mn4 mn4Var = new mn4(context2);
        r12.E = mn4Var;
        mn4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        r12.x1 = moaVar;
        r12.G1 = jnaVar;
        int[] iArr = moaVar.c;
        long j2 = moaVar.s;
        r12.G = j2;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j2 == 0 ? i : 0, iArr[7], iArr[8]};
        r12.a1 = iArr2;
        TLRPC.ProfileTab profileTab = userFull != null ? userFull.main_tab : chatFull2 != null ? chatFull2.main_tab : null;
        if (i2 == 14 || i2 == 10 || i2 == 11 || i2 == 6) {
            r12.b1 = i2;
        } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            r12.b1 = 13;
        } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
            r12.b1 = 8;
        } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || r12.w0()))) {
            r12.b1 = 8;
        } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
            if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                int i10 = iArr2[1];
                i5 = -1;
                if (i10 == -1 || i10 > 0) {
                    r12.b1 = 1;
                }
            } else {
                i5 = -1;
            }
            if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i9 = iArr2[5]) == i5 || i9 > 0)) {
                r12.b1 = 5;
            } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i8 = iArr2[3]) == i5 || i8 > 0)) {
                r12.b1 = 3;
            } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i7 = iArr2[4]) == i5 || i7 > 0)) {
                r12.b1 = 4;
            } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i6 = iArr2[2]) == i5 || i6 > 0)) {
                r12.b1 = 2;
            } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || r12.w0())) {
                r12.b1 = r12.getInitialTab();
            } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                int i11 = -1;
                if (i2 == -1 || j2 != 0) {
                    int i12 = 0;
                    while (true) {
                        int[] iArr3 = r12.a1;
                        if (i12 >= iArr3.length) {
                            break;
                        }
                        int i13 = iArr3[i12];
                        if (i13 == i11 || i13 > 0) {
                            break;
                        }
                        i12++;
                        i11 = -1;
                    }
                    r12.b1 = i12;
                } else {
                    r12.b1 = i2;
                }
            } else {
                r12.b1 = 14;
            }
        } else {
            r12.b1 = 14;
        }
        r12.X0(i2);
        r12.g1 = chatFull2;
        r12.h1 = userFull;
        if (chatFull2 != null) {
            r12.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        r12.m1 = j3;
        int i14 = 0;
        while (true) {
            joa[] joaVarArr = r12.w1;
            if (i14 >= joaVarArr.length) {
                break;
            }
            joaVarArr[i14] = new joa();
            r12.w1[i14].j[0] = vh3.B(r12.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            r12.w1[i14].j[1] = Integer.MAX_VALUE;
            r12.L(i14);
            if (r12.f1 != 0 && r12.g1 != null && r12.w1[i14].b[1].size() == 0) {
                joa joaVar = r12.w1[i14];
                joaVar.j[1] = r12.g1.migrated_from_max_id;
                joaVar.i[1] = false;
            }
            i14++;
        }
        r12.y1 = eVar;
        r12.H = eVar.getActionBar();
        r12.I = eVar.getSimpleActionBar();
        r12.p1[0] = r12.d1() <= 0 ? mka.o1 : r12.d1();
        r12.p1[1] = r12.d1() <= 0 ? mka.p1 : r12.d1();
        es7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        hea heaVar = new hea(notificationCenter, (as7) r12);
        heaVar.b(es7.V);
        heaVar.b(es7.v);
        heaVar.b(1);
        heaVar.b(es7.J);
        heaVar.b(es7.f2);
        heaVar.b(es7.g2);
        heaVar.b(es7.h2);
        heaVar.b(es7.A5);
        heaVar.b(es7.y5);
        heaVar.b(es7.g3);
        heaVar.b(es7.h3);
        heaVar.b(es7.r);
        heaVar.b(es7.H3);
        heaVar.b(es7.Y3);
        heaVar.b(es7.f1);
        r12.K1 = heaVar;
        for (int i15 = 0; i15 < 10; i15++) {
            if (i2 == 4) {
                mma mmaVar = new mma(r12, context2);
                mmaVar.U.c();
                r12.J0.add(mmaVar);
            }
        }
        r12.V0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        r12.Y0 = false;
        r12.Z0 = null;
        oma omaVar = r12.M0;
        if (omaVar != null) {
            omaVar.g(false);
        }
        r12.X0 = false;
        Drawable drawable = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
        r12.B0 = drawable;
        uub.x(r12, drawable, wtb.b7, stbVar2, PorterDuff.Mode.MULTIPLY);
        rma rmaVar = r12.L0;
        int currentTabId = rmaVar != null ? rmaVar.getCurrentTabId() : i2;
        rma rmaVar2 = new rma(r12, context2, r12.I1);
        int i16 = r12.b1;
        if (i16 != -1) {
            rmaVar2.setInitialTabId(i16);
            r12.b1 = -1;
        }
        rmaVar2.c0 = (short) 320;
        int i17 = wtb.wi;
        int i18 = wtb.vi;
        rmaVar2.M = i17;
        rmaVar2.N = i18;
        rmaVar2.updateColors();
        rmaVar2.setUseMinimalWidth(true);
        rmaVar2.setDelegate(new tma(r12));
        r12.L0 = rmaVar2;
        for (int i19 = 1; i19 >= 0; i19--) {
            r12.c1[i19].clear();
        }
        r12.d1 = 0;
        r12.Q0.clear();
        foa foaVar = r12.U;
        if (foaVar != null) {
            foaVar.x.clear();
        }
        if (r12 instanceof mi5) {
            f = 10.0f;
        } else {
            bra braVar2 = r12.I;
            if (braVar2 != null) {
                hra C = braVar2.C();
                a = C.a(0, R.drawable.outline_header_search);
                if (!r12.n0() && !r12.u0()) {
                    ira a2 = C.a(0, R.drawable.ic_ab_other);
                    r12.J = a2;
                    a2.setContentDescription(qf6.L0(2131754834));
                    a2.Y(false, false);
                }
                f = 10.0f;
            } else {
                r6 w = r12.H.w();
                w.addOnLayoutChangeListener(new sma(r12));
                f = 10.0f;
                if (r12.m1 == r12.y1.getUserConfig().e() && (r12.y1 instanceof eq6) && r12.s()) {
                    r12.p0 = w.a(11, R.drawable.outline_header_search);
                }
                a = w.a(0, 0);
            }
            r7 K = a.M().K(new zma(r12));
            r12.q0 = K;
            oma omaVar2 = r12.M0;
            K.setSearchFieldHint(qf6.L0((omaVar2 != null && omaVar2.a() && r12.getSelectedTab() == 11) ? 2131745581 : 2131745549));
            K.setContentDescription(qf6.M0(2131745549, "Search"));
            if (r12.I != null) {
                ((ira) K).Y(false, false);
            } else {
                K.setTranslationY(pl.M(f));
                r12.setSearchItemVisibility(r12.w0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context2);
        r12.u0 = imageView;
        imageView.setContentDescription(qf6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(pl.M(f));
        imageView.setVisibility(4);
        if (r12.I != null || r12.n0() || r12.u0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            r12.H.addView(imageView, sye.e(48, 56, 85));
            o79 o79Var = new o79(context2);
            r12.v0 = o79Var;
            o79Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            o79Var.e(R.raw.options_to_search, 24, 24);
            o79Var.getAnimatedDrawable().G *= 2.0f;
            o79Var.getAnimatedDrawable().h = true;
            uub.s(o79Var, wtb.y8, stbVar2, PorterDuff.Mode.SRC_IN);
            o79Var.setVisibility(8);
            r12.H.addView(o79Var, sye.e(48, 56, 85));
        }
        imageView.setOnClickListener(new uka(r12, (byte) 0));
        ira iraVar = r12.J;
        if (iraVar != null) {
            iraVar.setOnClickListener(new uka(r12, (byte) 1));
        }
        r7 r7Var = r12.q0;
        if (r7Var != null && r12.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i20 = wtb.G6;
            uub.X(searchField, i20, stbVar2);
            uub.D(searchField, wtb.Jj, stbVar2);
            uub.v(searchField, i20, stbVar2);
        }
        r12.A0 = (byte) 0;
        ?? linearLayout = new LinearLayout(context2);
        r12.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView2 = new ImageView(context2);
        r12.F0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        ee0 ee0Var = new ee0(true);
        r12.G0 = ee0Var;
        imageView2.setImageDrawable(ee0Var);
        int i21 = wtb.y8;
        ee0Var.a(r12.e0(i21));
        int i22 = wtb.z8;
        uub.R(imageView2, wtb.e0(r12.e0(i22), 1), null, uub.M(i22), stbVar2);
        imageView2.setContentDescription(qf6.M0(2131751998, "Close"));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(pl.M(54.0f), -1));
        r12.Q0.add(imageView2);
        imageView2.setOnClickListener(new uka(r12, (byte) 2));
        NumberTextView numberTextView = new NumberTextView(context2);
        r12.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(pl.o());
        numberTextView.setTextColor(r12.e0(i21));
        linearLayout.addView(numberTextView, sye.m(1.0f, 0, -1, 18, 0, 0));
        r12.Q0.add(numberTextView);
        if (!vh3.B(r12.m1)) {
            if (!r12.w0()) {
                r12.x0 = r12.G(context2, es7.m1, R.drawable.msg_message, qf6.L0(2131754873));
                r12.w0 = r12.G(context2, 100, R.drawable.msg_forward, qf6.L0(2131750539));
            }
            r7 G = r12.G(context2, es7.n1, R.drawable.msg_pin, qf6.L0(2131746959));
            r12.y0 = G;
            G.setVisibility(8);
            r7 G2 = r12.G(context2, es7.o1, R.drawable.msg_unpin, qf6.L0(2131743483));
            r12.z0 = G2;
            G2.setVisibility(8);
            r12.J1();
        }
        r12.o0 = r12.G(context2, 101, R.drawable.msg_delete, qf6.M0(2131751555, "Delete"));
        r12.K = new bna(r12, context2);
        r12.L = new ooa(r12, context2);
        r12.N = new hoa(r12, context2, 1);
        r12.O = new hoa(r12, context2, 2);
        r12.P = new hoa(r12, context2, 4);
        r12.Q = new coa(r12, context2, r12.y1.getCurrentAccount(), r12.y1.getResourceProvider());
        r12.R = new kna(r12, context2);
        r12.j0 = new qna(r12, context2, 1);
        r12.k0 = new qna(r12, context2, 4);
        r12.l0 = new qna(r12, context2, 3);
        r12.m0 = new nna(r12, context2);
        r12.S = new ina(r12, context2);
        r12.T = new gna(r12, context2);
        r12.U = new foa(r12, context2);
        r12.V = new goa(r12, context2);
        if (!r12.w0() && !r12.k0() && r12.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", r12.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            cna cnaVar = new cna(r12, context2, r12.y1.getParentLayout(), bundle);
            r12.W = cnaVar;
            long j4 = r12.m1;
            jw1 jw1Var = cnaVar.a;
            jw1Var.s4 = j4;
            jw1Var.pb = true;
            cnaVar.setClipToOutline(true);
            cnaVar.setOutlineProvider(new dna());
        }
        hna hnaVar = new hna(r12, context2);
        r12.d0 = hnaVar;
        if (r12.G == 0) {
            hnaVar.e = arrayList;
            hnaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        r12.f0 = new ena(r12, context2);
        r12.e0 = new jy5(new fna(r12));
        r12.g0 = new roa(r12, context2, false);
        r12.h0 = new qla(r12, context2);
        r12.i0 = new roa(r12, context2, true);
        r12.M = new ioa(r12, context2);
        boolean o0 = r12.o0();
        e eVar2 = r12.y1;
        if (o0) {
            r12.a0 = new rla(r12, context2, eVar2, r12.m1);
        } else if ((eVar2 instanceof ProfileActivity) && (braVar = r12.I) != null) {
            era B = braVar.B(1592593678, qf6.L0(2131745659), null, null);
            r12.P1 = B;
            B.a(true, false);
            B.c(false, false);
        }
        if ((r12.y1 instanceof ProfileActivity) && r12.t0 == null && r12.P1 == null && r12.H != null) {
            TextView textView = new TextView(context2);
            r12.t0 = textView;
            textView.setText(qf6.L0(2131745659).toUpperCase());
            textView.setTypeface(pl.o());
            int i23 = wtb.Fi;
            uub.X(textView, i23, stbVar2);
            z = true;
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            uub.R(textView, wtb.e0(wtb.p1(0.15f, r12.e0(i23)), 3), null, uub.K(0.15f, i23), stbVar2);
            textView.setPadding(pl.M(19.0f), 0, pl.M(19.0f), 0);
            r12.H.addView(textView, sye.e(-2, 56, 85));
            textView.setOnClickListener(new uka(r12, (byte) 3));
            textView.setVisibility(8);
            textView.setAlpha(0.0f);
            textView.setScaleX(0.4f);
            textView.setScaleY(0.4f);
        } else {
            z = true;
        }
        if (r12.y1 instanceof ProfileActivity) {
            e eVar3 = r12.y1;
            jm0 jm0Var3 = jm0Var2;
            boolean z4 = z;
            sla slaVar = new sla(r12, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) r12.y1).a(), stbVar2, jm0Var3);
            stbVar2 = stbVar2;
            r12.b0 = slaVar;
            r12.K1();
            r12.c0 = new vla(r12, context2, r12.getStoriesController().A(r12.m1, z4), new ula(r12, context2, eVar, stbVar2));
            r8 = jm0Var3;
            z2 = z4;
        } else {
            r8 = jm0Var2;
            z2 = z;
        }
        r12.setWillNotDraw(false);
        int i24 = 0;
        int i25 = 0;
        int i26 = -1;
        ?? r15 = z2;
        while (true) {
            pna[] pnaVarArr = r12.n0;
            if (i24 >= pnaVarArr.length) {
                break;
            }
            if (i24 == 0 && (pnaVar = pnaVarArr[i24]) != null && (xlaVar = pnaVar.x) != null) {
                i26 = xlaVar.K0();
                if (i26 == r12.n0[i24].x.A() - r15 || (wb9Var = (wb9) r12.n0[i24].h.L(i26)) == null) {
                    i26 = -1;
                } else {
                    i25 = wb9Var.a.getTop();
                }
            }
            wla wlaVar = new wla(r12, context2);
            r12.addView(wlaVar, sye.d(-1, -1.0f, 51, 0.0f, r12.M0(), 0.0f, 0.0f));
            if (i24 == r15) {
                wlaVar.setTranslationX(pl.q.x);
            }
            r12.n0[i24] = wlaVar;
            wlaVar.O = stbVar2;
            xla xlaVar2 = new xla(r12, wlaVar);
            wlaVar.x = xlaVar2;
            xlaVar2.O = new yla(r12, wlaVar);
            r12.n0[i24].d = new zd3();
            int i27 = i25;
            r12.n0[i24].d.n(280L);
            r12.n0[i24].d.o(k63.h);
            pna pnaVar2 = r12.n0[i24];
            pnaVar2.d.m = false;
            context2 = context;
            pnaVar2.h = new zla(r12, context, stbVar2, wlaVar, xlaVar2);
            r12.n0[i24].h.setFastScrollEnabled(r15);
            r12.n0[i24].h.setScrollingTouchSlop(r15);
            r12.n0[i24].h.setPinnedSectionOffsetY(-pl.M(f2));
            r12.n0[i24].h.setPadding(0, pl.M(54.0f), 0, 0);
            r12.n0[i24].h.setItemAnimator(null);
            r12.n0[i24].h.setClipToPadding(false);
            r12.n0[i24].h.setSectionsType(2);
            r12.n0[i24].h.setLayoutManager(xlaVar2);
            pna pnaVar3 = r12.n0[i24];
            int i28 = i24;
            pnaVar3.addView(pnaVar3.h, sye.c(-1.0f, -1));
            r12.n0[i28].n = new ona(context2);
            pna pnaVar4 = r12.n0[i28];
            ona onaVar = pnaVar4.n;
            ama amaVar = new ama(r12);
            pnaVar4.r = amaVar;
            onaVar.setLayoutManager(amaVar);
            pna pnaVar5 = r12.n0[i28];
            pnaVar5.addView(pnaVar5.n, sye.c(-1.0f, -1));
            r12.n0[i28].n.setVisibility(8);
            r12.n0[i28].n.i(new cma(wlaVar));
            r12.n0[i28].h.i(new dma(r12, wlaVar));
            long j5 = j3;
            int i29 = i26;
            r12.n0[i28].h.setOnItemClickListener(new rp1(r12, wlaVar, context2, j5, stbVar, (byte) 1));
            r12.n0[i28].h.setOnScrollListener(new gma(r12, wlaVar, xlaVar2));
            r12.n0[i28].h.setOnItemLongClickListener(new hma(r12, wlaVar));
            if (i28 == 0 && i29 != -1) {
                xlaVar2.g1(i29, i27);
            }
            pna pnaVar6 = r12.n0[i28];
            pnaVar6.y = new ima(context2, pnaVar6.h);
            r12.n0[i28].y.setVisibility(8);
            pna pnaVar7 = r12.n0[i28];
            zla zlaVar = pnaVar7.h;
            ima imaVar = pnaVar7.y;
            FrameLayout.LayoutParams c = sye.c(-1.0f, -1);
            b66 b66Var = zlaVar.c1;
            if (b66Var == null) {
                b66Var = new b66((byte) 17, zlaVar.getContext(), zlaVar);
                zlaVar.c1 = b66Var;
            }
            b66Var.addView(imaVar, c);
            r12.n0[i28].s = new jma(r12, context2, wlaVar);
            jma jmaVar = r12.n0[i28].s;
            jmaVar.x = false;
            jmaVar.setClipToOutline(true);
            r12.n0[i28].s.setOutlineProvider(new kma());
            if (i28 != 0) {
                r12.n0[i28].setVisibility(8);
            }
            pna pnaVar8 = r12.n0[i28];
            pnaVar8.w = new lma(r12, context2, pnaVar8.s);
            r12.n0[i28].w.d(8, false);
            r12.n0[i28].w.setAnimateLayoutChange(true);
            pna pnaVar9 = r12.n0[i28];
            pnaVar9.addView(pnaVar9.w, sye.c(-1.0f, -1));
            r12.n0[i28].w.setOnTouchListener(new e12((byte) 25));
            r12.n0[i28].w.e(true, false);
            r12.n0[i28].w.d.setText(qf6.M0(2131747885, "NoResult"));
            r12.n0[i28].w.f.setVisibility(8);
            r12.n0[i28].w.e.setText(qf6.L0(2131745520));
            r12.n0[i28].w.f.setVisibility(8);
            pna pnaVar10 = r12.n0[i28];
            pnaVar10.w.addView(pnaVar10.s, sye.d(-1, -1.0f, es7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            pna pnaVar11 = r12.n0[i28];
            pnaVar11.h.setEmptyView(pnaVar11.w);
            r12.n0[i28].h.w1(0, true);
            pna[] pnaVarArr2 = r12.n0;
            pna pnaVar12 = pnaVarArr2[i28];
            pnaVar12.E = new e07(pnaVar12.h, pnaVarArr2[i28].x);
            i24 = i28 + 1;
            stbVar2 = stbVar;
            i26 = i29;
            i25 = i27;
            r15 = 1;
            j3 = j;
        }
        vla vlaVar = r12.c0;
        if (vlaVar != null) {
            r12.addView(vlaVar, sye.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        fm1 fm1Var = new fm1(context2);
        r12.N0 = fm1Var;
        fm1Var.i0((int) (System.currentTimeMillis() / 1000), false, false);
        fm1Var.setAlpha(0.0f);
        int i30 = wtb.nd;
        int i31 = wtb.be;
        fm1Var.U0 = i30;
        fm1Var.V0 = i31;
        fm1Var.setTranslationY(-pl.M(48.0f));
        r12.addView(fm1Var, sye.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (pna pnaVar13 : r12.n0) {
            ?? fastScroll = pnaVar13.h.getFastScroll();
            if (fastScroll != 0) {
                fastScroll.a(r8, r12.I != null ? h0e.l(stbVar) : h0e.n(stbVar));
            }
        }
        if (r12.I()) {
            r14 = 0;
            r1 = r12;
        } else {
            mm0 l = r12.I != null ? h0e.l(stbVar) : h0e.n(stbVar);
            ?? vl3Var = new vl3(context2);
            r12.S0 = vl3Var;
            int M = pl.M(11.0f);
            int i32 = y2;
            vl3Var.setPadding(M, i32, pl.M(11.0f), i32);
            hm0 b = r8.b(vl3Var, l);
            b.s(pl.M(24.0f));
            b.r(pl.M(7.0f));
            vl3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context2);
            r12.T0 = frameLayout;
            vl3Var.addView(frameLayout);
            vl3Var.j(frameLayout, true, false);
            vl3Var.setOnAnimatedHeightChangedListener(new vka(r12, (byte) 0));
            nma nmaVar = new nma(r12, context2, eVar, this, stbVar);
            r12.U0 = nmaVar;
            frameLayout.addView(nmaVar);
            vl3Var.setCallFragmentContextView(nmaVar);
            r12.addView(vl3Var, sye.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            nmaVar.setDelegate(new wka(r12));
            hm0 b2 = r8.b(r12.L0, l);
            op8.r(b2, pl.M(18.0f), 6.666f);
            r12.L0.setPadding(0, pl.M(7.0f), 0, pl.M(7.0f));
            r12.L0.setClipToPadding(false);
            r12.L0.setBackground(null);
            r12.L0.setBlurredBackground(b2);
            r12.L0.setOpen(false);
            r12.addView(r12.L0, sye.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context3 = r12.getContext();
            e eVar4 = r12.y1;
            ?? omaVar3 = new oma(r12, context3, eVar4, eVar4.getCurrentAccount(), r12.k0() ? 0L : r12.m1, stbVar);
            ?? r13 = r12;
            r13.M0 = omaVar3;
            omaVar3.d(r8, l);
            omaVar3.setShown(0.0f);
            r13.addView(omaVar3, sye.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (r13.I == null) {
                hm0 b3 = r8.b(r13.E0, l);
                op8.r(b3, pl.M(18.0f), 6.666f);
                r13.E0.setBackground(b3);
                z3 = false;
                r13.E0.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                r13.addView(r13.E0, sye.e(-1, 50, 51));
            } else {
                z3 = false;
            }
            r13.p();
            r1 = r13;
            r14 = z3;
        }
        r1.S1(r14);
        r1.E1(r14);
        r1.C(r14, r14);
        if (r1.a1[r14] >= 0) {
            r1.K0(r14);
        }
        vla vlaVar2 = r1.c0;
        if (vlaVar2 == null || i3 <= 0) {
            return;
        }
        vlaVar2.setInitialTabId(i3);
    }

    public static ki H(int i, long j, stb stbVar, Context context) {
        ki kiVar = new ki(context, stbVar);
        ImageView imageView = (ImageView) kiVar.d;
        TextView textView = (TextView) kiVar.c;
        if (i == 0) {
            if (vh3.B(j)) {
                textView.setText(qf6.M0(2131747914, null));
                return kiVar;
            }
            textView.setText(qf6.M0(2131747916, null));
            return kiVar;
        }
        if (i == 1) {
            if (vh3.B(j)) {
                textView.setText(qf6.M0(2131747875, null));
                return kiVar;
            }
            textView.setText(qf6.M0(2131747876, null));
            return kiVar;
        }
        if (i == 2) {
            if (vh3.B(j)) {
                textView.setText(qf6.M0(2131747870, null));
                return kiVar;
            }
            textView.setText(qf6.M0(2131747871, null));
            return kiVar;
        }
        if (i == 3) {
            if (vh3.B(j)) {
                textView.setText(qf6.M0(2131747872, null));
                return kiVar;
            }
            textView.setText(qf6.M0(2131747873, null));
            return kiVar;
        }
        if (i == 4) {
            if (vh3.B(j)) {
                textView.setText(qf6.M0(2131747877, null));
                return kiVar;
            }
            textView.setText(qf6.M0(2131747878, null));
            return kiVar;
        }
        if (i == 5) {
            if (vh3.B(j)) {
                textView.setText(qf6.M0(2131747874, null));
                return kiVar;
            }
            textView.setText(qf6.M0(2131747926, null));
            return kiVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(qf6.M0(2131747924, null));
            return kiVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return kiVar;
    }

    public static int S(View view) {
        if (view instanceof yoa) {
            return ((yoa) view).getMessageId();
        }
        if (view instanceof oka) {
            return ((oka) view).getMessage().f1();
        }
        if (view instanceof kka) {
            return ((kka) view).getMessage().f1();
        }
        return 0;
    }

    public static TLRPC.ProfileTab a0(int i, boolean z) {
        if (i != 8 && i != 14 && !z) {
            return null;
        }
        if (i == 0) {
            return new TLRPC.TL_profileTabMedia();
        }
        if (i == 1) {
            return new TLRPC.TL_profileTabFiles();
        }
        if (i == 2) {
            return new TLRPC.TL_profileTabVoice();
        }
        if (i == 3) {
            return new TLRPC.TL_profileTabLinks();
        }
        if (i == 4) {
            return new TLRPC.TL_profileTabMusic();
        }
        if (i == 5) {
            return new TLRPC.TL_profileTabGifs();
        }
        if (i == 8) {
            return new TLRPC.TL_profileTabPosts();
        }
        if (i != 14) {
            return null;
        }
        return new TLRPC.TL_profileTabGifts();
    }

    public static int b0(TLRPC.ProfileTab profileTab) {
        if (profileTab instanceof TLRPC.TL_profileTabPosts) {
            return 8;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMedia) {
            return 0;
        }
        if (profileTab instanceof TLRPC.TL_profileTabGifts) {
            return 14;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMusic) {
            return 4;
        }
        if (profileTab instanceof TLRPC.TL_profileTabVoice) {
            return 2;
        }
        if (profileTab instanceof TLRPC.TL_profileTabLinks) {
            return 3;
        }
        if (profileTab instanceof TLRPC.TL_profileTabFiles) {
            return 1;
        }
        return profileTab instanceof TLRPC.TL_profileTabGifs ? 5 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getPlaylistTopicId() {
        if (oe2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    private roa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public xbb getStoriesController() {
        return ah7.s1(this.y1.getCurrentAccount()).O1();
    }

    public static boolean m0(int i) {
        return i == 8 || i == 9 || x0(i);
    }

    public static void o1(int i, View view) {
        if (view == null || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.topMargin != i) {
            marginLayoutParams.topMargin = i;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static void q1(pna pnaVar, joa[] joaVarArr, boolean z) {
        kca kcaVar;
        if (!z) {
            if (pnaVar.G == null || (kcaVar = pnaVar.H) == null) {
                return;
            }
            pl.r(kcaVar);
            pnaVar.H.run();
            pnaVar.H = null;
            pnaVar.G = null;
            return;
        }
        if (mka.q1 <= 0 || pnaVar.G != null || pnaVar.I || pnaVar.h.getFastScroll() == null || !pnaVar.h.getFastScroll().b0 || pnaVar.h.getFastScroll().getVisibility() != 0 || joaVarArr[0].e() < 50) {
            return;
        }
        int i = mka.q1;
        int i2 = i - 1;
        if (i != i2) {
            mka.q1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", mka.q1).apply();
        }
        pnaVar.I = true;
        Context context = pnaVar.getContext();
        sw8 sw8Var = new sw8(context, (byte) 7);
        TextView textView = new TextView(context);
        en4.u(14.0f, 2131745121, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = wtb.gg;
        uub.X(textView, i3, null);
        int M = pl.M(6.0f);
        int i4 = wtb.hg;
        ShapeDrawable b0 = wtb.b0(M, wtb.w0(null, i4, false));
        qub M2 = uub.M(i4);
        sw8Var.setBackground(b0);
        uub.j(sw8Var, b0, M2, null, null);
        sw8Var.addView(textView, sye.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        ska skaVar = new ska(context);
        skaVar.a = new Random();
        Paint paint = new Paint(1);
        skaVar.b = paint;
        Paint paint2 = new Paint(1);
        skaVar.c = paint2;
        skaVar.f = 1.0f;
        skaVar.h = 0.0f;
        paint.setColor(mo2.o(wtb.w0(null, i3, false), 76));
        paint2.setColor(wtb.w0(null, i3, false));
        Paint paint3 = new Paint();
        skaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, pl.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        skaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        sw8Var.addView(skaVar, sye.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        pnaVar.G = sw8Var;
        pnaVar.addView(sw8Var, sye.c(-2.0f, -2));
        pnaVar.G.setAlpha(0.0f);
        pnaVar.G.setScaleX(0.8f);
        pnaVar.G.setScaleY(0.8f);
        pnaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        pnaVar.invalidate();
        kca kcaVar2 = new kca((Object) pnaVar, (Object) sw8Var, (byte) 8);
        pnaVar.H = kcaVar2;
        pl.f3(kcaVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        bra braVar = this.I;
        if (braVar != null) {
            braVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(ona onaVar) {
        if (!this.e2 || onaVar == null) {
            return;
        }
        onaVar.j3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) onaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.g2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.h2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.h2;
            onaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        era eraVar = this.P1;
        if (eraVar != null) {
            eraVar.c(z, true);
            return;
        }
        TextView textView = this.t0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new fla(this, z, b)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSearchItemVisibility(int i) {
        r7 r7Var = this.q0;
        if (r7Var == null) {
            return;
        }
        if (this.I != null) {
            C(true, true);
        } else {
            r7Var.setVisibility(i);
        }
    }

    public static boolean x0(int i) {
        return (i & (-65536)) == 65536;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(pna pnaVar, mc9 mc9Var, w86 w86Var) {
        int i;
        byte b;
        boolean[] zArr;
        pd9 L;
        zla zlaVar;
        qbb qbbVar;
        if (this.r1 || this.O1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (mc9Var.getFastScroll() == null || !mc9Var.getFastScroll().n || currentTimeMillis - pnaVar.a >= 300) {
            pnaVar.a = currentTimeMillis;
            if (this.Y0 && this.X0 && pnaVar.F != 11) {
                return;
            }
            byte b2 = 7;
            if (pnaVar.F != 7) {
                int K0 = w86Var.K0();
                int abs = K0 == -1 ? 0 : Math.abs(w86Var.M0() - K0) + 1;
                int b3 = mc9Var.getAdapter() == null ? 0 : mc9Var.getAdapter().b();
                int i2 = pnaVar.F;
                int[] iArr = this.p1;
                joa[] joaVarArr = this.w1;
                if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 4) {
                    b3 = joaVarArr[i2].d() + joaVarArr[i2].a.size();
                    joa joaVar = joaVarArr[i2];
                    if (joaVar.h && joaVar.e.size() > 2 && pnaVar.F == 0 && joaVarArr[i2].a.size() != 0) {
                        float f = i2 == 0 ? iArr[0] : 1;
                        int measuredHeight = (int) ((mc9Var.getMeasuredHeight() / (mc9Var.getMeasuredWidth() / f)) * f * 1.5f);
                        if (measuredHeight < 100) {
                            measuredHeight = 100;
                        }
                        if (measuredHeight < ((tna) joaVarArr[i2].e.get(1)).b) {
                            measuredHeight = ((tna) joaVarArr[i2].e.get(1)).b;
                        }
                        if ((K0 > b3 && K0 - b3 > measuredHeight) || ((i = K0 + abs) < joaVarArr[i2].m && joaVarArr[0].m - i > measuredHeight)) {
                            q49 q49Var = new q49(this, i2, mc9Var, b2);
                            this.O1 = q49Var;
                            pl.e3(q49Var);
                            return;
                        }
                    }
                }
                int i3 = pnaVar.F;
                if (i3 != 7) {
                    boolean m0 = m0(i3);
                    int i4 = pnaVar.F;
                    if (m0) {
                        roa A1 = A1(i4);
                        if (A1 == null || (qbbVar = A1.s) == null || K0 + abs <= qbbVar.i() - iArr[1]) {
                            return;
                        }
                        A1.Q();
                        return;
                    }
                    byte b4 = 6;
                    if (i4 == 6) {
                        if (abs > 0) {
                            ina inaVar = this.S;
                            boolean z = inaVar.h;
                            ArrayList arrayList = inaVar.d;
                            if (z || inaVar.e || arrayList.isEmpty() || K0 + abs < b3 - 5) {
                                return;
                            }
                            inaVar.E(((TLRPC.Chat) a10.g(1, arrayList)).id);
                            return;
                        }
                        return;
                    }
                    e eVar = this.y1;
                    if (i4 == 11) {
                        int i5 = 0;
                        int i6 = -1;
                        while (true) {
                            int childCount = pnaVar.h.getChildCount();
                            zlaVar = pnaVar.h;
                            if (i5 >= childCount) {
                                break;
                            }
                            View childAt = zlaVar.getChildAt(i5);
                            pnaVar.h.getClass();
                            i6 = Math.max(RecyclerView.S(childAt), i6);
                            i5++;
                        }
                        sc9 adapter = zlaVar.getAdapter();
                        goa goaVar = this.V;
                        int i7 = i6 + 1;
                        if (adapter != goaVar) {
                            if (i7 >= eVar.getMessagesController().F1().i.size()) {
                                eVar.getMessagesController().F1().g(false);
                                return;
                            }
                            return;
                        } else {
                            if (i7 < goaVar.h.size() + goaVar.e.size() || goaVar.s || goaVar.r) {
                                return;
                            }
                            goaVar.r = true;
                            goaVar.F();
                            return;
                        }
                    }
                    if (i4 == 10 || i4 == 12 || i4 == 13 || i4 == 14) {
                        return;
                    }
                    int i8 = i4 == 0 ? 3 : i4 == 5 ? 10 : 6;
                    int i9 = i4 == 15 ? 8 : i4;
                    if (abs + K0 > b3 - i8 || joaVarArr[i9].o) {
                        joa joaVar2 = joaVarArr[i9];
                        if (!joaVar2.g) {
                            if (i4 == 0) {
                                byte b5 = joaVarArr[0].q;
                                if (b5 != 1) {
                                    if (b5 != 2) {
                                        b = 0;
                                        zArr = joaVar2.i;
                                        if (zArr[0]) {
                                            joaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.m1, 50, joaVarArr[i9].j[0], 0, b, this.G, 1, eVar.getClassGuid(), joaVarArr[i9].p, null, null);
                                        } else if (this.f1 != 0 && !zArr[1]) {
                                            joaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.f1, 50, joaVarArr[i9].j[1], 0, b, this.G, 1, eVar.getClassGuid(), joaVarArr[i9].p, null, null);
                                        }
                                    }
                                    b = b2;
                                    zArr = joaVar2.i;
                                    if (zArr[0]) {
                                    }
                                }
                                b = b4;
                                zArr = joaVar2.i;
                                if (zArr[0]) {
                                }
                            } else {
                                b4 = 2;
                                if (i4 == 1) {
                                    b = 1;
                                } else {
                                    if (i4 != 2) {
                                        b2 = 4;
                                        if (i4 != 4) {
                                            b = i4 == 5 ? (byte) 5 : i4 == 15 ? (byte) 8 : (byte) 3;
                                        }
                                        b = b2;
                                    }
                                    b = b4;
                                }
                                zArr = joaVar2.i;
                                if (zArr[0]) {
                                }
                            }
                        }
                    }
                    int i10 = joaVarArr[i9].m;
                    if (i9 == 0) {
                        i10 = this.K.L(0);
                    }
                    if (K0 - i10 < i8 + 1) {
                        joa joaVar3 = joaVarArr[i9];
                        if (!joaVar3.g && !joaVar3.l && !joaVar3.o) {
                            L0(pnaVar.F);
                        }
                    }
                    pna pnaVar2 = this.n0[0];
                    if (pnaVar2.h == mc9Var) {
                        int i11 = pnaVar2.F;
                        if ((i11 != 0 && i11 != 5) || K0 == -1 || (L = mc9Var.L(K0)) == null) {
                            return;
                        }
                        int i12 = L.f;
                        if (i12 == 0 || i12 == 12) {
                            View view = L.a;
                            boolean z2 = view instanceof zoa;
                            fm1 fm1Var = this.N0;
                            if (!z2) {
                                if (view instanceof ty2) {
                                    fm1Var.i0(((ty2) view).getDate(), false, true);
                                }
                            } else {
                                zoa zoaVar = (zoa) view;
                                u87 u87Var = zoaVar.e <= 0 ? null : zoaVar.b[0];
                                if (u87Var != null) {
                                    fm1Var.i0(u87Var.k.date, false, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final /* synthetic */ void A0(String str) {
        getStoriesController().q(this.m1, str, new lla(this, (byte) 0));
    }

    public final roa A1(int i) {
        toa z1;
        if (i == 8) {
            return this.f0;
        }
        if (i == 9) {
            return this.h0;
        }
        if (!x0(i) || (z1 = z1(i)) == null) {
            return null;
        }
        return z1.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00eb, code lost:
    
        if (r5 == 0.0f) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B(MotionEvent motionEvent) {
        float max;
        rla rlaVar;
        float f;
        float f2;
        pna[] pnaVarArr = this.n0;
        int i = pnaVarArr[0].F;
        if (i == 13 && (rlaVar = this.a0) != null) {
            View currentView = rlaVar.n.getCurrentView();
            if (currentView instanceof es0) {
                es0 es0Var = (es0) currentView;
                zr0 zr0Var = es0Var.w;
                wr0 wr0Var = es0Var.f;
                if (es0Var.a != null && es0Var.getParent() != null) {
                    if (!es0Var.b || es0Var.L) {
                        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                            if (es0Var.M && !es0Var.L && motionEvent.getPointerCount() == 2) {
                                es0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                es0Var.R = 1.0f;
                                es0Var.O = motionEvent.getPointerId(0);
                                es0Var.P = motionEvent.getPointerId(1);
                                wr0Var.M0(false);
                                wr0Var.cancelLongPress();
                                wr0Var.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                View view = (View) es0Var.getParent();
                                es0Var.V = (int) ((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view.getX()) - es0Var.getX());
                                int y = (int) ((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view.getY()) - es0Var.getY());
                                int i2 = es0Var.V;
                                Rect rect = es0Var.W;
                                es0Var.T = -1;
                                int top = y - wr0Var.getTop();
                                for (int i3 = 0; i3 < wr0Var.getChildCount(); i3++) {
                                    View childAt = wr0Var.getChildAt(i3);
                                    childAt.getHitRect(rect);
                                    if (rect.contains(i2, top)) {
                                        es0Var.T = RecyclerView.T(childAt);
                                        es0Var.U = childAt.getTop();
                                    }
                                }
                                es0Var.N = true;
                            }
                            if (motionEvent.getActionMasked() == 0) {
                                if ((motionEvent.getY() - ((View) es0Var.getParent()).getY()) - es0Var.getY() > 0.0f) {
                                    es0Var.M = true;
                                }
                            }
                        } else if (motionEvent.getActionMasked() == 2 && (es0Var.L || es0Var.N)) {
                            int i4 = -1;
                            int i5 = -1;
                            for (int i6 = 0; i6 < motionEvent.getPointerCount(); i6++) {
                                if (es0Var.O == motionEvent.getPointerId(i6)) {
                                    i4 = i6;
                                }
                                if (es0Var.P == motionEvent.getPointerId(i6)) {
                                    i5 = i6;
                                }
                            }
                            if (i4 == -1 || i5 == -1) {
                                es0Var.M = false;
                                es0Var.N = false;
                                es0Var.L = false;
                                es0Var.a();
                                return false;
                            }
                            float hypot = ((float) Math.hypot(motionEvent.getX(i5) - motionEvent.getX(i4), motionEvent.getY(i5) - motionEvent.getY(i4))) / es0Var.Q;
                            es0Var.R = hypot;
                            if (!es0Var.L && (hypot > 1.01f || hypot < 0.99f)) {
                                es0Var.L = true;
                                boolean z = hypot > 1.0f;
                                es0Var.S = z;
                                es0Var.b(z);
                            }
                            if (es0Var.L) {
                                boolean z2 = es0Var.S;
                                float f3 = es0Var.R;
                                if (z2) {
                                    if (f3 >= 1.0f) {
                                        f = en4.w(2.0f, f3, 1.0f, 1.0f);
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        es0Var.c = f2;
                                    }
                                    es0Var.c = 0.0f;
                                    f2 = 0.0f;
                                } else {
                                    if (f3 <= 1.0f) {
                                        f = (1.0f - f3) / 0.5f;
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        es0Var.c = f2;
                                    }
                                    es0Var.c = 0.0f;
                                    f2 = 0.0f;
                                }
                                if (f2 == 1.0f) {
                                    int i7 = es0Var.e;
                                    int ceil = (((int) Math.ceil(es0Var.T / es0Var.e)) * i7) + ((int) ((es0Var.a0.H.C1 / (wr0Var.getMeasuredWidth() - ((int) (wr0Var.getMeasuredWidth() / es0Var.e)))) * (i7 - 1)));
                                    if (ceil >= zr0Var.b()) {
                                        ceil = zr0Var.b() - 1;
                                    }
                                    es0Var.T = ceil;
                                }
                                es0Var.a();
                                if (es0Var.c == 0.0f) {
                                    es0Var.S = !es0Var.S;
                                }
                                es0Var.b(es0Var.S);
                                es0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                wr0Var.invalidate();
                            }
                        } else if ((motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((es0Var.O == motionEvent.getPointerId(0) && es0Var.P == motionEvent.getPointerId(1)) || (es0Var.O == motionEvent.getPointerId(1) && es0Var.P == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) && es0Var.L) {
                            es0Var.N = false;
                            es0Var.M = false;
                            es0Var.L = false;
                            es0Var.a();
                        }
                        return es0Var.L;
                    }
                    return true;
                }
            }
            return false;
        }
        if ((i == 0 || m0(i)) && getParent() != null) {
            if (!this.r1 || this.a) {
                if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                    if (this.b && !this.a && motionEvent.getPointerCount() == 2) {
                        this.h = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                        this.n = 1.0f;
                        this.e = motionEvent.getPointerId(0);
                        this.f = motionEvent.getPointerId(1);
                        pnaVarArr[0].h.M0(false);
                        pnaVarArr[0].h.cancelLongPress();
                        pnaVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - pnaVarArr[0].getX());
                        int y3 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - pnaVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y3 - pnaVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < pnaVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = pnaVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                pnaVarArr[0].h.getClass();
                                this.s = RecyclerView.T(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.Y() && this.s == -1) {
                            this.s = (int) (((this.p1[m0(pnaVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / pnaVarArr[0].h.getMeasuredWidth(), 0.0f))) + pnaVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - pnaVarArr[0].getY() > this.f2) {
                            this.b = true;
                        }
                    }
                } else if (motionEvent.getActionMasked() == 2 && (this.a || this.c)) {
                    int i10 = -1;
                    int i11 = -1;
                    for (int i12 = 0; i12 < motionEvent.getPointerCount(); i12++) {
                        if (this.e == motionEvent.getPointerId(i12)) {
                            i10 = i12;
                        }
                        if (this.f == motionEvent.getPointerId(i12)) {
                            i11 = i12;
                        }
                    }
                    if (i10 == -1 || i11 == -1) {
                        this.b = false;
                        this.c = false;
                        this.a = false;
                        O();
                        return false;
                    }
                    float hypot2 = ((float) Math.hypot(motionEvent.getX(i11) - motionEvent.getX(i10), motionEvent.getY(i11) - motionEvent.getY(i10))) / this.h;
                    this.n = hypot2;
                    if (!this.a && (hypot2 > 1.01f || hypot2 < 0.99f)) {
                        this.a = true;
                        boolean z3 = hypot2 > 1.0f;
                        this.r = z3;
                        t1(z3);
                    }
                    if (this.a) {
                        boolean z4 = this.r;
                        float f4 = this.n;
                        if (!z4 ? f4 <= 1.0f : f4 >= 1.0f) {
                            max = Math.max(0.0f, Math.min(1.0f, z4 ? en4.w(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            sc9 A1 = m0(this.s1) ? A1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (pnaVarArr[0].h.getMeasuredWidth() - ((int) (pnaVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
                                if (ceil2 >= A1.b()) {
                                    ceil2 = A1.b() - 1;
                                }
                                this.s = ceil2;
                            }
                            O();
                            if (this.q1 == 0.0f) {
                                this.r = !this.r;
                            }
                            t1(this.r);
                            this.h = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                        }
                        pnaVarArr[0].h.invalidate();
                        pna pnaVar = pnaVarArr[0];
                        if (pnaVar.G != null) {
                            pnaVar.invalidate();
                        }
                    }
                } else if ((motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((this.e == motionEvent.getPointerId(0) && this.f == motionEvent.getPointerId(1)) || (this.e == motionEvent.getPointerId(1) && this.f == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) && this.a) {
                    this.c = false;
                    this.b = false;
                    this.a = false;
                    O();
                }
                return this.a;
            }
            return true;
        }
        return false;
    }

    public final void B0(TL_stories.StoryItem storyItem, rbb rbbVar) {
        getStoriesController().b(rbbVar.a, this.m1, storyItem);
        pl.f3(new kca((Object) this, (Object) rbbVar, (byte) 10), 100L);
    }

    public final roa B1(int i) {
        toa z1;
        if (i == 8) {
            return this.g0;
        }
        if (i == 9) {
            return this.i0;
        }
        if (!x0(i) || (z1 = z1(i)) == null) {
            return null;
        }
        return z1.d;
    }

    public final void C(boolean z, boolean z2) {
        if (this.I != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.s2 && !s0();
            r7 r7Var = this.q0;
            if (r7Var != null) {
                ((ira) r7Var).Y(z4 && s() && (t0(closestTab) || (closestTab == 11 && k0())), z);
            }
            ira iraVar = this.J;
            if (iraVar != null) {
                if (z4 && s() && !n0() && h0(closestTab)) {
                    z3 = true;
                }
                iraVar.Y(z3, z2);
            }
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new pw9(this, storyItem, (byte) 7));
    }

    public final int C1(sc9 sc9Var) {
        if (sc9Var == this.f0) {
            return 8;
        }
        if (sc9Var == this.h0) {
            return 9;
        }
        for (toa toaVar : this.o2.values()) {
            if (toaVar.c == sc9Var) {
                return toaVar.a;
            }
        }
        return -1;
    }

    public final void D() {
        float abs;
        float measuredWidth;
        pna[] pnaVarArr = this.n0;
        pna pnaVar = pnaVarArr[0];
        if (pnaVar == null || pnaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        vla vlaVar = this.c0;
        if (vlaVar != null) {
            char c = (!m0(pnaVar.F) || pnaVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (pnaVarArr[1].getVisibility() == 0 ? (!m0(pnaVarArr[1].F) || pnaVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = pnaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                vlaVar.setTranslationX(measuredWidth);
            } else {
                vlaVar.setTranslationX(pnaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(vlaVar.getTranslationX()) / vlaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < pnaVarArr.length; i++) {
                if (pnaVarArr[i].getVisibility() == 0) {
                    zla zlaVar = pnaVarArr[i].h;
                    View childAt = zlaVar.getChildCount() == 0 ? null : zlaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (pnaVarArr[i].getTranslationX() / pnaVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.S(childAt)) == 0 ? childAt.getY() - zlaVar.getPaddingTop() : zlaVar.getChildCount() == 0 ? 0.0f : -pl.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / pl.O(48.0f)));
            float T1 = pl.T1(0.9f, 1.0f, l);
            vlaVar.setAlpha(l);
            vlaVar.setScaleX(T1);
            vlaVar.setScaleY(T1);
            vlaVar.setTranslationY(this.Q1 + f2);
            f = abs;
        }
        vl3 vl3Var = this.S0;
        if (vl3Var != null) {
            vl3Var.setTranslationY(this.Q1);
        }
        if (this.a2 != f) {
            this.a2 = f;
            invalidate();
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, dy5 dy5Var, rbb rbbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(rbbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(rbbVar.a, j, storyItem);
            a0 = qf6.a0(null, null, 2131744372, rbbVar.b);
        } else {
            xbb storiesController = getStoriesController();
            int i = rbbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = qf6.a0(null, null, 2131744132, rbbVar.b);
        }
        c41.b0(this.y1).Q(R.raw.contact_check, 36, pl.U2(a0)).j();
        dy5Var.v();
    }

    public final int D1(sc9 sc9Var) {
        if (sc9Var == this.g0) {
            return 8;
        }
        if (sc9Var == this.i0) {
            return 9;
        }
        for (toa toaVar : this.o2.values()) {
            if (toaVar.d == sc9Var) {
                return toaVar.a;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E() {
        AnimatorSet animatorSet;
        if (!this.j1) {
            return false;
        }
        boolean z = this.l1;
        pna[] pnaVarArr = this.n0;
        if (!z) {
            if (Math.abs(pnaVarArr[1].getTranslationX()) < 1.0f) {
                pnaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                pnaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            X0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(pnaVarArr[0].getTranslationX()) < 1.0f) {
            pnaVarArr[0].setTranslationX(0.0f);
            pnaVarArr[1].setTranslationX(pnaVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
            animatorSet = this.i1;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.i1 = null;
            }
            this.j1 = false;
        }
        X0(getTabProgress());
        return this.j1;
    }

    public final /* synthetic */ void E0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void E1(boolean z) {
        pna[] pnaVarArr;
        pna[] pnaVarArr2;
        r7 r7Var;
        hd9 hd9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        hd9 hd9Var2;
        int i;
        byte b;
        int i2;
        boolean z5;
        hd9 hd9Var3;
        int i3;
        int i4;
        boolean z6;
        hd9 hd9Var4;
        sla slaVar = this.b0;
        if (slaVar != null) {
            slaVar.j();
        }
        int i5 = 0;
        while (true) {
            pnaVarArr = this.n0;
            if (i5 >= pnaVarArr.length) {
                break;
            }
            pnaVarArr[i5].h.G0();
            i5++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pnaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = pl.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        sc9 adapter = pnaVarArr[z ? 1 : 0].h.getAdapter();
        sc9 sc9Var = this.f0;
        jy5 jy5Var = this.e0;
        if (adapter == sc9Var) {
            jy5Var.h(null);
        }
        boolean z7 = this.Y0;
        bra braVar = this.I;
        jna jnaVar = this.G1;
        a aVar = this.H;
        coa coaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i6 = 100;
        if (z7 && this.X0) {
            pna pnaVar = pnaVarArr[z ? 1 : 0];
            if (pnaVar.f == null) {
                pnaVar.f = new hd9();
            }
            pna pnaVar2 = pnaVarArr[z ? 1 : 0];
            hd9 hd9Var5 = pnaVar2.f;
            goa goaVar = this.V;
            nna nnaVar = this.m0;
            qna qnaVar = this.k0;
            qna qnaVar2 = this.l0;
            qna qnaVar3 = this.j0;
            if (z) {
                int i7 = pnaVar2.F;
                if (i7 != 0) {
                    hd9Var4 = hd9Var5;
                    if (i7 != 2 && i7 != 5 && i7 != 6 && (i7 != 7 || jnaVar.Y())) {
                        String obj = r7Var2 != null ? r7Var2.getSearchField().getText().toString() : "";
                        int i8 = pnaVarArr[z ? 1 : 0].F;
                        if (i8 == 1) {
                            if (qnaVar3 != null) {
                                qnaVar3.G(obj, false);
                                if (adapter != qnaVar3) {
                                    h1(adapter);
                                    pnaVarArr[z ? 1 : 0].h.setAdapter(qnaVar3);
                                }
                            }
                        } else if (i8 == 3) {
                            if (qnaVar2 != null) {
                                qnaVar2.G(obj, false);
                                if (adapter != qnaVar2) {
                                    h1(adapter);
                                    pnaVarArr[z ? 1 : 0].h.setAdapter(qnaVar2);
                                }
                            }
                        } else if (i8 == 4) {
                            if (qnaVar != null) {
                                qnaVar.G(obj, false);
                                if (adapter != qnaVar) {
                                    h1(adapter);
                                    pnaVarArr[z ? 1 : 0].h.setAdapter(qnaVar);
                                }
                            }
                        } else if (i8 == 7) {
                            if (nnaVar != null) {
                                nnaVar.F(obj, false);
                                if (adapter != nnaVar) {
                                    h1(adapter);
                                    pnaVarArr[z ? 1 : 0].h.setAdapter(nnaVar);
                                }
                            }
                        } else if (i8 == 11) {
                            if (goaVar != null) {
                                goaVar.E(this.Z0, obj);
                                if (adapter != goaVar) {
                                    h1(adapter);
                                    pnaVarArr[z ? 1 : 0].h.setAdapter(goaVar);
                                }
                            }
                        } else if (i8 == 15 && coaVar != null && adapter != coaVar) {
                            h1(adapter);
                            zla zlaVar = pnaVarArr[z ? 1 : 0].h;
                            coaVar.r = zlaVar;
                            zlaVar.setAdapter(coaVar);
                        }
                    }
                }
                this.Y0 = false;
                oma omaVar = this.M0;
                if (omaVar != null) {
                    omaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            hd9Var4 = hd9Var5;
            if (pnaVar2.h != null) {
                int i9 = pnaVar2.F;
                if (i9 == 1) {
                    if (adapter != qnaVar3) {
                        h1(adapter);
                        pnaVarArr[z ? 1 : 0].h.setAdapter(qnaVar3);
                    }
                    qnaVar3.f();
                } else if (i9 == 3) {
                    if (adapter != qnaVar2) {
                        h1(adapter);
                        pnaVarArr[z ? 1 : 0].h.setAdapter(qnaVar2);
                    }
                    qnaVar2.f();
                } else if (i9 == 4) {
                    if (adapter != qnaVar) {
                        h1(adapter);
                        pnaVarArr[z ? 1 : 0].h.setAdapter(qnaVar);
                    }
                    qnaVar.f();
                } else if (i9 == 7) {
                    if (adapter != nnaVar) {
                        h1(adapter);
                        pnaVarArr[z ? 1 : 0].h.setAdapter(nnaVar);
                    }
                    nnaVar.f();
                } else if (i9 == 11) {
                    if (adapter != goaVar) {
                        h1(adapter);
                        pnaVarArr[z ? 1 : 0].h.setAdapter(goaVar);
                    }
                    goaVar.f();
                }
            }
            pnaVarArr2 = pnaVarArr;
            r7Var = r7Var2;
            hd9Var3 = hd9Var4;
            b = 4;
            z4 = false;
            z5 = false;
            i2 = 8;
        } else {
            pna pnaVar3 = pnaVarArr[z ? 1 : 0];
            if (pnaVar3.e == null) {
                pnaVar3.e = new hd9();
            }
            pna pnaVar4 = pnaVarArr[z ? 1 : 0];
            hd9 hd9Var6 = pnaVar4.e;
            pnaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i10 = pnaVarArr[z ? 1 : 0].F;
            if (i10 == 8 || x0(i10)) {
                layoutParams.topMargin = pl.M(M0());
            }
            zla zlaVar2 = pnaVarArr[z ? 1 : 0].h;
            int paddingLeft = zlaVar2.getPaddingLeft();
            pna pnaVar5 = pnaVarArr[z ? 1 : 0];
            pnaVarArr2 = pnaVarArr;
            zla zlaVar3 = pnaVar5.h;
            int V = V(pnaVar5.F);
            zlaVar3.h3 = V;
            int paddingRight = pnaVarArr2[z ? 1 : 0].h.getPaddingRight();
            zla zlaVar4 = pnaVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            zlaVar4.i3 = U;
            zlaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i11 = pnaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            sc9 sc9Var2 = this.N;
            ina inaVar = this.S;
            foa foaVar = this.U;
            View view = this.a0;
            cna cnaVar = this.W;
            r7Var = r7Var2;
            joa[] joaVarArr = this.w1;
            if (i11 == 0) {
                sc9 sc9Var3 = this.K;
                if (adapter != sc9Var3) {
                    h1(adapter);
                    pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var3);
                }
                int i12 = -pl.M(1.0f);
                layoutParams.rightMargin = i12;
                layoutParams.leftMargin = i12;
                joa joaVar = joaVarArr[0];
                boolean z8 = joaVar.h && !joaVar.e.isEmpty();
                i6 = iArr[0];
                pnaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                hd9Var = joaVarArr[0].x;
                z4 = z8;
                z2 = false;
            } else {
                if (i11 == 1) {
                    joa joaVar2 = joaVarArr[1];
                    z3 = joaVar2.h && !joaVar2.e.isEmpty();
                    if (adapter != sc9Var2) {
                        h1(adapter);
                        pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var2);
                    }
                } else if (i11 == 2) {
                    joa joaVar3 = joaVarArr[2];
                    z3 = joaVar3.h && !joaVar3.e.isEmpty();
                    sc9 sc9Var4 = this.O;
                    if (adapter != sc9Var4) {
                        h1(adapter);
                        pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var4);
                    }
                } else {
                    if (i11 == 3) {
                        sc9 sc9Var5 = this.M;
                        if (adapter != sc9Var5) {
                            h1(adapter);
                            pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var5);
                        }
                    } else if (i11 == 4) {
                        joa joaVar4 = joaVarArr[4];
                        z3 = joaVar4.h && !joaVar4.e.isEmpty();
                        sc9 sc9Var6 = this.P;
                        if (adapter != sc9Var6) {
                            h1(adapter);
                            pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var6);
                        }
                    } else {
                        if (i11 == 5) {
                            sc9 sc9Var7 = this.R;
                            if (adapter != sc9Var7) {
                                h1(adapter);
                                pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var7);
                            }
                        } else if (i11 == 15) {
                            if (adapter != coaVar) {
                                h1(adapter);
                                zla zlaVar5 = pnaVarArr2[z ? 1 : 0].h;
                                coaVar.r = zlaVar5;
                                zlaVar5.setAdapter(coaVar);
                            }
                        } else if (i11 == 6) {
                            if (adapter != inaVar) {
                                h1(adapter);
                                pnaVarArr2[z ? 1 : 0].h.setAdapter(inaVar);
                            }
                        } else if (i11 == 7) {
                            sc9 sc9Var8 = this.d0;
                            if (adapter != sc9Var8) {
                                h1(adapter);
                                pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var8);
                            }
                        } else if (m0(i11)) {
                            sc9 A1 = A1(pnaVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                pnaVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                pnaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            pna pnaVar6 = pnaVarArr2[z ? 1 : 0];
                            if (pnaVar6.F != 9) {
                                jy5Var.h(pnaVar6.h);
                            }
                            i6 = iArr[1];
                        } else {
                            int i13 = pnaVarArr2[z ? 1 : 0].F;
                            if (i13 == 10) {
                                sc9 sc9Var9 = this.T;
                                if (adapter != sc9Var9) {
                                    h1(adapter);
                                    pnaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var9);
                                }
                            } else if (i13 == 11) {
                                if (adapter != foaVar) {
                                    h1(adapter);
                                    pnaVarArr2[z ? 1 : 0].h.setAdapter(foaVar);
                                    jy5 jy5Var2 = foaVar.w;
                                    zla zlaVar6 = pnaVarArr2[z ? 1 : 0].h;
                                    foaVar.s = zlaVar6;
                                    jy5Var2.h(zlaVar6);
                                }
                                hd9Var = foaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i13 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    pnaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (cnaVar.getParent() != pnaVarArr2[z ? 1 : 0]) {
                                    pl.D2(cnaVar);
                                    pnaVarArr2[z ? 1 : 0].addView(cnaVar, sye.d(-1, -1.0f, es7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(pl.M(56.0f) + this.f2, cnaVar);
                                }
                            } else if (i13 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    pnaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != pnaVarArr2[z ? 1 : 0]) {
                                    pl.D2(view);
                                    pnaVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.f2, view);
                                }
                            } else if (i13 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    pnaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (slaVar != null && slaVar.getParent() != pnaVarArr2[z ? 1 : 0]) {
                                    pl.D2(slaVar);
                                    pnaVarArr2[z ? 1 : 0].addView(slaVar);
                                    pnaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        hd9Var = hd9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    hd9Var = hd9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                hd9Var = hd9Var6;
                z2 = true;
            }
            N1(pnaVarArr2[z ? 1 : 0]);
            if (z2) {
                pnaVarArr2[z ? 1 : 0].h.setSections(false);
                hd9Var2 = hd9Var;
            } else {
                zla zlaVar7 = pnaVarArr2[z ? 1 : 0].h;
                zlaVar7.getClass();
                hd9Var2 = hd9Var;
                uub.l(zlaVar7, 20, wtb.i6, zlaVar7.o2);
                zlaVar7.U2 = false;
                zlaVar7.I2 = null;
                zlaVar7.J2 = null;
                zlaVar7.M2 = 0.0f;
                zlaVar7.N2 = null;
                zlaVar7.O2 = null;
                zlaVar7.K2 = null;
                yb9 yb9Var = zlaVar7.H2;
                if (yb9Var != null) {
                    zlaVar7.t0(yb9Var);
                    zlaVar7.H2 = null;
                }
                xk0 xk0Var = zlaVar7.S2;
                if (xk0Var != null) {
                    zlaVar7.t0(xk0Var);
                    zlaVar7.S2 = null;
                }
            }
            M1(pnaVarArr2[z ? 1 : 0]);
            pna pnaVar7 = pnaVarArr2[z ? 1 : 0];
            int i14 = pnaVar7.F;
            zla zlaVar8 = pnaVar7.h;
            if (i14 == 11) {
                zlaVar8.setItemAnimator(pnaVar7.d);
            } else {
                zlaVar8.setItemAnimator(null);
                if (foaVar != null && pnaVarArr2[z ? 1 : 0].h == foaVar.s) {
                    jy5 jy5Var3 = foaVar.w;
                    foaVar.s = null;
                    jy5Var3.h(null);
                }
            }
            if (cnaVar != null && pnaVarArr2[z ? 1 : 0].F != 12 && cnaVar.getParent() == pnaVarArr2[z ? 1 : 0]) {
                cnaVar.a.onRemoveFromParent();
                pnaVarArr2[z ? 1 : 0].removeView(cnaVar);
            }
            if (view != null && pnaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                pna pnaVar8 = pnaVarArr2[z ? 1 : 0];
                if (parent == pnaVar8) {
                    pnaVar8.removeView(view);
                }
            }
            if (slaVar != null && pnaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = slaVar.getParent();
                pna pnaVar9 = pnaVarArr2[z ? 1 : 0];
                if (parent2 == pnaVar9) {
                    pnaVar9.removeView(slaVar);
                }
            }
            int i15 = pnaVarArr2[z ? 1 : 0].F;
            if (i15 != 0 && i15 != 11 && !m0(i15) && (i3 = pnaVarArr2[z ? 1 : 0].F) != 2 && i3 != 5 && i3 != 6 && ((i3 != 7 || jnaVar.Y()) && (i4 = pnaVarArr2[z ? 1 : 0].F) != 10 && i4 != 13 && i4 != 14)) {
                if (z) {
                    if (r7Var != null && r7Var.getVisibility() == 4) {
                        if (!(braVar != null ? braVar.N : aVar.o0)) {
                            if (s()) {
                                this.A0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                setSearchItemVisibility(w0() ? 8 : 4);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.r0 = X(f);
                            P1(1.0f - f);
                            z6 = false;
                        }
                    }
                    z6 = false;
                    this.A0 = (byte) 0;
                    this.r0 = 1.0f;
                } else {
                    z6 = false;
                    if (r7Var != null && r7Var.getVisibility() == 4) {
                        if (s()) {
                            this.A0 = (byte) 0;
                            this.r0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            setSearchItemVisibility(w0() ? 8 : 4);
                            this.r0 = 0.0f;
                        }
                    }
                }
                L1(z6);
            } else if (z) {
                this.A0 = (byte) 2;
            } else {
                this.A0 = (byte) 0;
                if (r7Var != null) {
                    setSearchItemVisibility((w0() || this.Y0) ? 8 : 4);
                }
            }
            int i16 = pnaVarArr2[z ? 1 : 0].F;
            if (i16 == 6) {
                if (!inaVar.e && !inaVar.h && inaVar.d.isEmpty()) {
                    inaVar.E(0L);
                }
            } else if (i16 != 7) {
                if (m0(i16)) {
                    roa A12 = A1(pnaVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        qbb qbbVar = A12.s;
                        A12.Q();
                        pnaVarArr2[z ? 1 : 0].w.e(qbbVar != null && (qbbVar.k() || (f0() && qbbVar.g() > 0)), z);
                        z4 = (qbbVar == null || qbbVar.g() <= 0 || u0()) ? false : true;
                    }
                } else {
                    int i17 = pnaVarArr2[z ? 1 : 0].F;
                    if (i17 != 10 && i17 != 11 && i17 != 12 && i17 != 13 && i17 != 14) {
                        if (i17 == 15) {
                            i17 = 8;
                        }
                        joa joaVar5 = joaVarArr[i17];
                        if (!joaVar5.g && !joaVar5.i[0] && joaVar5.a.isEmpty()) {
                            joaVarArr[i17].g = true;
                            sc9Var2.f();
                            if (i17 == 0) {
                                byte b2 = joaVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar.getClassGuid(), joaVarArr[i].p, null, null);
                            }
                            i = i17;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar2.getClassGuid(), joaVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i18 = pnaVarArr2[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                b = 4;
                pna pnaVar10 = pnaVarArr2[z ? 1 : 0];
                lma lmaVar = pnaVar10.w;
                boolean x0 = x0(pnaVar10.F);
                int x1 = x1(pnaVarArr2[z ? 1 : 0].F);
                bf0 bf0Var = lmaVar.b;
                b61 b61Var = lmaVar.f;
                bf0Var.setVisibility((x0 || v0() || o0()) ? 8 : 0);
                if (x0) {
                    b61Var.setVisibility(0);
                    b61Var.h(qf6.M0(2131744446, null), false);
                    i2 = 8;
                } else if (v0()) {
                    i2 = 8;
                    b61Var.setVisibility(8);
                } else {
                    i2 = 8;
                    lmaVar.setStickerType(11);
                    b61Var.setVisibility(!u0() ? 0 : 8);
                    b61Var.h(g(), false);
                }
                lva lvaVar = lmaVar.d;
                if (x0) {
                    lvaVar.setText(qf6.M0(2131744424, null));
                    lmaVar.e.setText(qf6.M0(2131744425, null));
                } else {
                    lvaVar.setText(qf6.M0(!u0() ? w0() ? 2131747894 : 2131747865 : 2131747922, null));
                    lmaVar.e.setText(w0() ? qf6.M0(2131747866, null) : "");
                }
                b61Var.setOnClickListener(new vy8(this, x0, x1, (byte) 1));
            } else {
                pna pnaVar11 = pnaVarArr2[z ? 1 : 0];
                if (pnaVar11.F == 9) {
                    if (v0()) {
                        pnaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        pnaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        pnaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        pnaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        pnaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        pnaVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    pnaVarArr2[z ? 1 : 0].w.d.setText(qf6.M0(2131747964, null));
                    pnaVarArr2[z ? 1 : 0].w.e.setText(w0() ? qf6.M0(2131747965, null) : "");
                    b = 4;
                    pnaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new uka(this, b));
                    i2 = 8;
                } else {
                    b = 4;
                    pnaVar11.w.b.setVisibility(0);
                    pnaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    pnaVarArr2[z ? 1 : 0].w.d.setText(qf6.M0(2131747885, null));
                    pnaVarArr2[z ? 1 : 0].w.e.setText(qf6.M0(2131745520, null));
                    i2 = 8;
                    pnaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z5 = false;
            pnaVarArr2[z ? 1 : 0].h.setVisibility(0);
            hd9Var3 = hd9Var2;
        }
        int i19 = i6;
        pna pnaVar12 = pnaVarArr2[z ? 1 : 0];
        pnaVar12.b = z4;
        I1(pnaVar12, z5);
        pnaVarArr2[z ? 1 : 0].x.x1(i19);
        pnaVarArr2[z ? 1 : 0].h.c0();
        if (hd9Var3 != null) {
            pnaVarArr2[z ? 1 : 0].h.setRecycledViewPool(hd9Var3);
            pnaVarArr2[z ? 1 : 0].n.setRecycledViewPool(hd9Var3);
        }
        if (this.A0 == 2) {
            if (braVar != null ? braVar.N : aVar.o0) {
                this.C0 = true;
                if (braVar != null) {
                    braVar.w(true);
                } else {
                    aVar.r(true);
                }
                this.A0 = (byte) 0;
                this.r0 = 0.0f;
                if (r7Var != null) {
                    setSearchItemVisibility(w0() ? i2 : b);
                }
                L1(false);
            }
        }
    }

    public final boolean F(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.F1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.c1;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.d1 = 0;
        N0(sparseArrayArr[0]);
        rla rlaVar = this.a0;
        if (rlaVar != null) {
            rlaVar.h();
            rlaVar.j();
        }
        p1(false);
        O1(z);
        foa foaVar = this.U;
        if (foaVar != null) {
            foaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        q49 q49Var = new q49((Object) this, i, (Object) storyItem, (byte) 8);
        xbb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        c41.b0(this.y1).K(R.raw.chats_archived, pl.U2(qf6.G(1, "StoryRemovedFromAlbumTitle", str)), qf6.M0(2131743524, null), q49Var).j();
    }

    public final void F1(a8 a8Var, a8 a8Var2, Runnable runnable) {
        if (this.L1) {
            return;
        }
        if (a8Var2.getCheckView().a.q || !a8Var.getCheckView().a.q) {
            a8Var.setChecked(!a8Var.getCheckView().a.q);
            runnable.run();
        } else {
            float f = -this.v1;
            this.v1 = f;
            pl.C3(f, a8Var, null);
        }
    }

    public final r7 G(Context context, int i, int i2, String str) {
        r7 r7Var;
        bra braVar = this.I;
        if (braVar != null) {
            r7Var = braVar.z().a(i, i2);
        } else {
            int i3 = wtb.z8;
            int e0 = e0(i3);
            int i4 = wtb.y8;
            r7 r7Var2 = new r7(context, null, e0, e0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(pl.M(54.0f), -1));
            this.Q0.add(r7Var2);
            o79 iconView = r7Var2.getIconView();
            stb stbVar = this.I1;
            if (iconView != null) {
                uub.s(r7Var2.getIconView(), i4, stbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                qub M = uub.M(i3);
                r7Var2.setBackground(background);
                uub.j(r7Var2, background, null, M, stbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new ib(this, i, (byte) 7));
        return r7Var;
    }

    public final /* synthetic */ void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        c41.b0(this.y1).G(R.raw.chats_archived, 5000, qf6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(wtb.y8);
                int e02 = e0(wtb.z8);
                if (e0 == this.t2 && e02 == this.u2) {
                    return;
                }
                this.t2 = e0;
                this.u2 = e02;
                r7[] r7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                for (int i = 0; i < 5; i++) {
                    r7 r7Var = r7VarArr[i];
                    if (r7Var != null) {
                        r7Var.setIconColor(e0);
                        if (r7Var.getBackground() != null) {
                            wtb.F1(r7Var.getBackground(), e02, true);
                        }
                    }
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final /* synthetic */ void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new vka(this, (byte) 12));
            return;
        }
        bna bnaVar = this.K;
        if (bnaVar != null) {
            bnaVar.f();
        }
        hoa hoaVar = this.N;
        if (hoaVar != null) {
            hoaVar.f();
        }
        hoa hoaVar2 = this.O;
        if (hoaVar2 != null) {
            hoaVar2.f();
        }
        ioa ioaVar = this.M;
        if (ioaVar != null) {
            ioaVar.X(false);
        }
        hoa hoaVar3 = this.P;
        if (hoaVar3 != null) {
            hoaVar3.f();
        }
        coa coaVar = this.Q;
        if (coaVar != null) {
            coaVar.f();
        }
        kna knaVar = this.R;
        if (knaVar != null) {
            knaVar.f();
        }
        ena enaVar = this.f0;
        if (enaVar != null) {
            enaVar.f();
        }
        Iterator it = this.o2.values().iterator();
        while (it.hasNext()) {
            ((toa) it.next()).c.f();
        }
    }

    public boolean I() {
        return this instanceof mi5;
    }

    public final void I0(int i, long j) {
        mbb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        rbb rbbVar = (rbb) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = ah7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = rbbVar.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(pna pnaVar, boolean z) {
        boolean z2 = pnaVar.b && this.d;
        tb9 fastScroll = pnaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = pnaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            pnaVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<tb9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new ai4(fastScroll));
                pnaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<tb9, Float>) property, fastScroll.getAlpha(), 1.0f);
            pnaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final void J() {
        sla slaVar = this.b0;
        if (slaVar != null && slaVar.h()) {
            lz8 currentPage = slaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            slaVar.l(false, false);
        }
        vla vlaVar = this.c0;
        if (vlaVar == null || !vlaVar.f) {
            return;
        }
        v1(false);
    }

    public final void J0(int i, String str, long j) {
        mbb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((rbb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = ah7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.g(true);
    }

    public final void J1() {
        r7 r7Var = this.w0;
        if (r7Var != null) {
            boolean z = this.y1.getMessagesController().E2(this.m1) || g0();
            r7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (r7Var.getBackground() != null) {
                    r7Var.setBackground(null);
                }
            } else if (r7Var.getBackground() == null) {
                int i = wtb.z8;
                fg0 f0 = wtb.f0(e0(i), 5, -1);
                qub M = uub.M(i);
                r7Var.setBackground(f0);
                uub.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        pna[] pnaVarArr = this.n0;
        motionEvent.offsetLocation(x - pnaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - pnaVarArr[0].getY()) - pnaVarArr[0].h.getFastScroll().getY());
        return pnaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        if (j != 0 || u0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = v2[i];
            joa[] joaVarArr = this.w1;
            if (joaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (vh3.B(j2)) {
                return;
            }
            joaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = joaVarArr[i2].q;
                if (b2 == 1) {
                    tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                } else if (b2 == 2) {
                    tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterVideo();
                } else {
                    tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                }
            } else if (i2 == 1) {
                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterDocument();
            } else if (i2 == 2) {
                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
            } else {
                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterMusic();
            }
            tL_messages_getSearchResultsPositions.limit = 100;
            e eVar = this.y1;
            tL_messages_getSearchResultsPositions.peer = eVar.getMessagesController().j1(j2);
            if (j != 0 && eVar.getUserConfig().e() == j2) {
                tL_messages_getSearchResultsPositions.flags |= 4;
                tL_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().j1(j);
            }
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new lr6(this, joaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void K1() {
        sla slaVar = this.b0;
        if (slaVar != null) {
            int M = pl.M(48.0f) + this.f2;
            vl3 vl3Var = this.S0;
            slaVar.setPaddingTop(M + (vl3Var != null ? (int) vl3Var.c(pl.M(7.0f)) : 0));
        }
    }

    public final boolean L(int i) {
        joa[] joaVarArr = this.x1.n;
        if (joaVarArr == null) {
            return false;
        }
        joa[] joaVarArr2 = this.w1;
        if (i == 0) {
            joa joaVar = joaVarArr2[i];
            if (!joaVar.h) {
                int[] iArr = joaVar.f;
                int[] iArr2 = joaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = joaVarArr2[i].f;
            int[] iArr4 = joaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        joaVarArr2[i].a.addAll(joaVarArr[i].a);
        joaVarArr2[i].c.addAll(joaVarArr[i].c);
        for (Map.Entry entry : joaVarArr[i].d.entrySet()) {
            joaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            joaVarArr2[i].b[i2] = joaVarArr[i].b[i2].clone();
            joa joaVar2 = joaVarArr2[i];
            int[] iArr5 = joaVar2.j;
            joa joaVar3 = joaVarArr[i];
            iArr5[i2] = joaVar3.j[i2];
            joaVar2.i[i2] = joaVar3.i[i2];
        }
        joaVarArr2[i].e.addAll(joaVarArr[i].e);
        return !joaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        joa[] joaVarArr = this.w1;
        if (i == 0) {
            byte b = joaVarArr[0].q;
            if (b == 1) {
                i3 = 6;
            } else if (b == 2) {
                i3 = 7;
            } else {
                i2 = 0;
            }
            i2 = i3;
        } else if (i == 1) {
            i2 = 1;
        } else {
            if (i != 2) {
                i3 = 4;
                if (i != 4) {
                    i3 = 5;
                    if (i != 5) {
                        i3 = 3;
                    }
                }
            }
            i2 = i3;
        }
        joaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, joaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), joaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        sla slaVar;
        vla vlaVar;
        C(true, true);
        o79 o79Var = this.v0;
        if (o79Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((slaVar = this.b0) == null || !slaVar.h()) && ((vlaVar = this.c0) == null || !vlaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        o79Var.setAlpha(f);
        if (z) {
            m(W(1.0f) > 0.5f);
        } else if (this.A0 == 2) {
            m(this.s0 > 0.1f);
        } else {
            m(this.r0 < 0.1f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final boolean M(int i, sna snaVar) {
        final ?? r15;
        sna snaVar2;
        sna snaVar3;
        qbb qbbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        rla rlaVar;
        rla rlaVar2;
        byte b;
        ?? r11;
        String str;
        a8 a8Var;
        boolean z;
        sna snaVar4;
        a8 a8Var2;
        a8 a8Var3;
        toa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        ah7 s1 = ah7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b2 = 3;
        byte b3 = 2;
        final byte b4 = 0;
        byte b5 = 1;
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i2 = z1.b;
            snaVar.X(R.drawable.menu_add_stories, new zka(this, i2, b4), qf6.M0(2131744439, null), false, true);
            h(snaVar, eVar, this.m1, i2);
            snaVar.X(R.drawable.tabs_reorder, new zka(this, i2, b3), qf6.M0(2131744431, null), false, true);
            snaVar.X(R.drawable.msg_delete, new zka(this, i2, b2), qf6.M0(2131744437, null), true, true);
            snaVar.I();
            i(snaVar);
            return true;
        }
        byte b6 = 11;
        byte b7 = 9;
        byte b8 = 8;
        if (i == 14) {
            sla slaVar = this.b0;
            if (slaVar != null) {
                lz8 currentPage = slaVar.getCurrentPage();
                t2b t2bVar = currentPage == null ? null : currentPage.e;
                if (t2bVar != null) {
                    long j2 = slaVar.c;
                    int i3 = slaVar.b;
                    boolean w = j2 == ygc.h(i3).e() ? true : j2 >= 0 ? false : oe2.w(5, ah7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (t2bVar.c) {
                        str = 0;
                        a8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        a8Var = snaVar.X(R.drawable.menu_sort_value, new kca(t2bVar, runnableArr, b7), qf6.M0(2131750148, null), false, false);
                        z = true;
                    }
                    if (slaVar.b()) {
                        snaVar.X(R.drawable.menu_folder_add, new vka(this, (byte) 10), qf6.M0(2131750049, str), false, true);
                        z = true;
                    }
                    if (slaVar.e.h()) {
                        if (!t2bVar.i().isEmpty() || currentPage.d) {
                            snaVar.X(R.drawable.tabs_reorder, new vka(this, b6), qf6.M0(2131749983, str), false, true);
                            snaVar4 = snaVar;
                        } else {
                            snaVar4 = snaVar;
                        }
                        z = true;
                    } else {
                        snaVar4 = snaVar;
                    }
                    if (z) {
                        snaVar4.I();
                    }
                    a8 J = snaVar4.J(qf6.M0(2131750146, str));
                    a8 J2 = snaVar4.J(qf6.M0(2131750150, str));
                    a8 J3 = snaVar4.J(qf6.M0(2131750145, str));
                    a8 J4 = snaVar4.J(qf6.M0(2131750147, str));
                    if (w) {
                        snaVar4.I();
                        a8 J5 = snaVar4.J(qf6.M0(2131750152, str));
                        a8Var3 = snaVar4.J(qf6.M0(2131750151, str));
                        a8Var2 = J5;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    t2b t2bVar2 = t2bVar;
                    q7a q7aVar = new q7a(a8Var, t2bVar2, J, J2, J3, J4, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = q7aVar;
                    q7aVar.run();
                    pz8.k(J, t2bVar2, runnableArr[0], 1);
                    pz8.k(J2, t2bVar2, runnableArr[0], 2);
                    pz8.k(J3, t2bVar2, runnableArr[0], 4);
                    pz8.k(J4, t2bVar2, runnableArr[0], 8);
                    if (w) {
                        pz8.k(a8Var4, t2bVar2, runnableArr[0], 256);
                        pz8.k(a8Var5, t2bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (rlaVar = this.a0) == null) {
            if (i == 11) {
                snaVar.X(R.drawable.msg_discussion, new vka(this, (byte) 7), qf6.M0(2131745577, null), false, true);
                snaVar.I();
                snaVar.X(R.drawable.msg_home, new vka(this, b8), qf6.M0(2131754383, null), false, true);
                snaVar.X(R.drawable.msg_delete, new vka(this, (byte) 9), qf6.M0(2131751547, null), false, true);
                return true;
            }
            if ((i == 8 || x0(i)) && h) {
                r15 = 1;
                snaVar2 = snaVar;
                snaVar2.X(R.drawable.menu_album_add, new vka(this, b5), qf6.M0(2131744448, null), false, true);
                snaVar2.I();
            } else {
                snaVar2 = snaVar;
                r15 = 1;
            }
            i(snaVar2);
            if (vh3.B(j)) {
                return r15;
            }
            if (X1 != null && X1.bot) {
                return r15;
            }
            snaVar2.X(R.drawable.msg_calendar2, new zka(this, i, r15), qf6.M0(2131752615, null), false, true);
            if (this.g1 == null || w0() || (M0 = ah7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                snaVar3 = snaVar;
            } else {
                snaVar3 = snaVar;
                snaVar3.X(R.drawable.msg_archive, new vka(this, b3), qf6.M0(2131747524, null), false, true);
            }
            joa[] joaVarArr = this.w1;
            if (!m0) {
                joa joaVar = joaVarArr[0];
                if (!joaVar.w || !joaVar.v) {
                    boolean[] zArr = joaVar.i;
                    if (zArr[0] && zArr[r15] && joaVar.l) {
                        return r15;
                    }
                }
            }
            snaVar3.I();
            final a8 J6 = snaVar3.J(qf6.M0(2131748396, null));
            final a8 J7 = snaVar3.J(qf6.M0(2131748395, null));
            if (!m0) {
                byte b9 = joaVarArr[0].q;
                J6.setChecked((b9 == 0 || b9 == r15) ? r15 : false);
                byte b10 = joaVarArr[0].q;
                J7.setChecked((b10 == 0 || b10 == 2) ? r15 : false);
                J6.setOnClickListener(new View.OnClickListener(this) { // from class: bla
                    public final /* synthetic */ uoa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b4;
                        final a8 a8Var6 = J7;
                        final a8 a8Var7 = J6;
                        final uoa uoaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 0;
                                uoaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: ela
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b13 = b12;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        uoa uoaVar2 = uoaVar;
                                        switch (b13) {
                                            case 0:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                uoaVar2.y();
                                                break;
                                            default:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                uoaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 1;
                                uoaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: ela
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        uoa uoaVar2 = uoaVar;
                                        switch (b132) {
                                            case 0:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                uoaVar2.y();
                                                break;
                                            default:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                uoaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                J7.setOnClickListener(new View.OnClickListener(this) { // from class: bla
                    public final /* synthetic */ uoa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = r15;
                        final a8 a8Var6 = J6;
                        final a8 a8Var7 = J7;
                        final uoa uoaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 0;
                                uoaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: ela
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b12;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        uoa uoaVar2 = uoaVar;
                                        switch (b132) {
                                            case 0:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                uoaVar2.y();
                                                break;
                                            default:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                uoaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 1;
                                uoaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: ela
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        uoa uoaVar2 = uoaVar;
                                        switch (b132) {
                                            case 0:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                uoaVar2.y();
                                                break;
                                            default:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                uoaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return r15;
            }
            final roa A1 = A1(i);
            if (A1 != null && (qbbVar = A1.s) != null) {
                J6.setChecked(qbbVar.n);
                J7.setChecked(A1.s.o);
            }
            final byte b11 = 0;
            J6.setOnClickListener(new View.OnClickListener(this) { // from class: ala
                public final /* synthetic */ uoa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b12 = b11;
                    final roa roaVar = A1;
                    final a8 a8Var6 = J7;
                    final a8 a8Var7 = J6;
                    uoa uoaVar = this.b;
                    switch (b12) {
                        case 0:
                            final byte b13 = 0;
                            uoaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: cla
                                @Override // java.lang.Runnable
                                public final void run() {
                                    qbb qbbVar2;
                                    qbb qbbVar3;
                                    byte b14 = b13;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    roa roaVar2 = roaVar;
                                    switch (b14) {
                                        case 0:
                                            if (roaVar2 != null && (qbbVar2 = roaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                qbbVar2.n = z2;
                                                qbbVar2.o = z3;
                                                qbbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (roaVar2 != null && (qbbVar3 = roaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                qbbVar3.n = z4;
                                                qbbVar3.o = z5;
                                                qbbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            uoaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: cla
                                @Override // java.lang.Runnable
                                public final void run() {
                                    qbb qbbVar2;
                                    qbb qbbVar3;
                                    byte b142 = b14;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    roa roaVar2 = roaVar;
                                    switch (b142) {
                                        case 0:
                                            if (roaVar2 != null && (qbbVar2 = roaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                qbbVar2.n = z2;
                                                qbbVar2.o = z3;
                                                qbbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (roaVar2 != null && (qbbVar3 = roaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                qbbVar3.n = z4;
                                                qbbVar3.o = z5;
                                                qbbVar3.d(true);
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
            J7.setOnClickListener(new View.OnClickListener(this) { // from class: ala
                public final /* synthetic */ uoa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b122 = b12;
                    final roa roaVar = A1;
                    final a8 a8Var6 = J6;
                    final a8 a8Var7 = J7;
                    uoa uoaVar = this.b;
                    switch (b122) {
                        case 0:
                            final byte b13 = 0;
                            uoaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: cla
                                @Override // java.lang.Runnable
                                public final void run() {
                                    qbb qbbVar2;
                                    qbb qbbVar3;
                                    byte b142 = b13;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    roa roaVar2 = roaVar;
                                    switch (b142) {
                                        case 0:
                                            if (roaVar2 != null && (qbbVar2 = roaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                qbbVar2.n = z2;
                                                qbbVar2.o = z3;
                                                qbbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (roaVar2 != null && (qbbVar3 = roaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                qbbVar3.n = z4;
                                                qbbVar3.o = z5;
                                                qbbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            uoaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: cla
                                @Override // java.lang.Runnable
                                public final void run() {
                                    qbb qbbVar2;
                                    qbb qbbVar3;
                                    byte b142 = b14;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    roa roaVar2 = roaVar;
                                    switch (b142) {
                                        case 0:
                                            if (roaVar2 != null && (qbbVar2 = roaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                qbbVar2.n = z2;
                                                qbbVar2.o = z3;
                                                qbbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (roaVar2 != null && (qbbVar3 = roaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                qbbVar3.n = z4;
                                                qbbVar3.o = z5;
                                                qbbVar3.d(true);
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
            return r15;
        }
        int itemsCount = rlaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().n4.C2.f()) {
            rlaVar2 = rlaVar;
            b = 5;
            r11 = 0;
            snaVar.X(R.drawable.msg_addbot, new vka(this, (byte) 3), qf6.M0(2131746431, null), false, true);
        } else {
            rlaVar2 = rlaVar;
            b = 5;
            r11 = 0;
        }
        if (itemsCount > 1 && !rlaVar2.d()) {
            snaVar.X(R.drawable.tabs_reorder, new vka(this, (byte) 4), qf6.M0(2131746404, r11), false, true);
        }
        if (itemsCount > 0) {
            snaVar.X(R.drawable.msg_select, new vka(this, b), qf6.M0(rlaVar2.d() ? 2131746402 : 2131746403, r11), false, true);
        }
        if (!TextUtils.isEmpty(rlaVar2.getCurrentLang())) {
            snaVar.X(R.drawable.msg_delete, new vka(this, (byte) 6), qf6.a0(r11, r11, 2131746405, p9c.E0(rlaVar2.getCurrentLang(), r11, r11)), true, true);
            return true;
        }
        return true;
    }

    public int M0() {
        return 0;
    }

    public final void M1(pna pnaVar) {
        boolean g1 = pnaVar.h.g1();
        if (g1) {
            pnaVar.h.setSectionsDrawBackground(this.e2);
        }
        pnaVar.setDrawPageBackground((!this.e2 || g1 || pnaVar.F == 15) ? false : true);
        if (pnaVar.F != 15) {
            pnaVar.setClipToOutline(false);
            pnaVar.setBackground(null);
            pnaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = pnaVar.P;
        if (drawable == null) {
            drawable = pnaVar.getBackground();
        }
        Drawable d = tr8.d(drawable, this.y1.getCurrentAccount(), this.m1, wtb.I.o());
        if (this.e2) {
            pnaVar.setBackground(null);
            pnaVar.setClipToOutline(false);
            pnaVar.setWallpaper(d);
        } else {
            pnaVar.setWallpaper(null);
            pnaVar.setBackground(d);
            pnaVar.setOutlineProvider(new gj((byte) 17));
            pnaVar.setClipToOutline(true);
        }
    }

    public final void N(int i, mc9 mc9Var, boolean z) {
        tna tnaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((w86) mc9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    tnaVar = null;
                    break;
                } else {
                    if (K0 <= ((tna) arrayList.get(i2)).b) {
                        tnaVar = (tna) arrayList.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (tnaVar == null) {
                tnaVar = (tna) a10.g(1, arrayList);
            }
            if (tnaVar != null) {
                z0(i, tnaVar.d, tnaVar.b + 1, z);
            }
        }
    }

    public final void N1(pna pnaVar) {
        int i = pnaVar.F;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = sye.d(-1, -1.0f, es7.D1, f, f2, f3, f3);
        d.topMargin = Z(pnaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = pnaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        pnaVar.s.setLayoutParams(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        pna[] pnaVarArr;
        pna pnaVar;
        int i;
        sc9 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                pnaVarArr = this.n0;
                if (i2 >= pnaVarArr.length) {
                    pnaVar = null;
                    break;
                }
                pnaVar = pnaVarArr[i2];
                if (pnaVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (pnaVar != null) {
                boolean m0 = m0(pnaVar.F);
                float f = this.q1;
                joa[] joaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            joaVarArr[0].g(false);
                        }
                        pnaVar.n.setVisibility(8);
                        pnaVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new qma(this, pnaVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new hr1(this, z, m0 ? 1 : 0, pnaVar));
                    ofFloat.setInterpolator(k63.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                    return;
                }
                this.r1 = false;
                int i3 = this.t1;
                int[] iArr = this.p1;
                iArr[m0 ? 1 : 0] = i3;
                if (!m0) {
                    mka.A(i3);
                } else if (Y(pnaVar.F) >= 5) {
                    mka.E(this.t1);
                }
                for (int i4 = 0; i4 < pnaVarArr.length; i4++) {
                    pna pnaVar2 = pnaVarArr[i4];
                    if (pnaVar2 != null && pnaVar2.h != null && (((i = pnaVar2.F) == 0 || m0(i)) && (adapter = pnaVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            joaVarArr[0].g(false);
                        }
                        pnaVarArr[i4].n.setVisibility(8);
                        pnaVarArr[i4].x.x1(iArr[m0 ? 1 : 0]);
                        pnaVarArr[i4].h.c0();
                        pnaVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            pl.X3(pnaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (int i5 = 0; i5 < pnaVarArr.length; i5++) {
                    pna pnaVar3 = pnaVarArr[i5];
                    if (pnaVar3.F == this.s1) {
                        View m = pnaVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        pna pnaVar4 = pnaVarArr[i5];
                        pnaVar4.x.g1(this.s, (-pnaVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i >= pnaVarArr.length) {
                return;
            }
            int childCount = pnaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = pnaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof oka) {
                    ((oka) childAt).b(false, z);
                } else if (childAt instanceof yoa) {
                    ((yoa) childAt).i(false, z);
                } else if (childAt instanceof rka) {
                    ((rka) childAt).f(false, z);
                } else if (childAt instanceof kka) {
                    ((kka) childAt).e(false, z);
                } else if (childAt instanceof ty2) {
                    ((ty2) childAt).c(false, z);
                } else if (childAt instanceof nh3) {
                    ((nh3) childAt).e0(false, z);
                }
            }
            i++;
        }
    }

    public final void P(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (pl.Q1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
                this.D0.setTextSize(20);
            } else {
                this.D0.setTextSize(18);
            }
        }
        if (i == 0) {
            this.K.f();
        }
    }

    public final void P0() {
        qbb qbbVar;
        qbb qbbVar2;
        this.K1.a();
        ena enaVar = this.f0;
        if (enaVar != null && (qbbVar2 = enaVar.s) != null && qbbVar2 != null) {
            qbbVar2.z(enaVar.w);
        }
        qla qlaVar = this.h0;
        if (qlaVar != null && (qbbVar = qlaVar.s) != null && qbbVar != null) {
            qbbVar.z(qlaVar.w);
        }
        Iterator it = this.o2.values().iterator();
        while (it.hasNext()) {
            soa soaVar = ((toa) it.next()).c;
            qbb qbbVar3 = soaVar.s;
            if (qbbVar3 != null && qbbVar3 != null) {
                qbbVar3.z(soaVar.w);
            }
        }
    }

    public final void P1(float f) {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        pna[] pnaVarArr = this.n0;
        pna pnaVar = pnaVarArr[1];
        float f2 = 0.0f;
        if (pnaVar != null && pnaVar.F == 11) {
            f2 = 0.0f + f;
        }
        pna pnaVar2 = pnaVarArr[0];
        if (pnaVar2 != null && pnaVar2.F == 11) {
            f2 += 1.0f - f;
        }
        r7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        r7Var.setScaleX(f3);
        r7Var.setScaleY(f3);
        r7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final String Q(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        rla rlaVar;
        if (!o0()) {
            return qf6.M0(2131752990, null);
        }
        if (z && (rlaVar = this.a0) != null) {
            return rlaVar.getBotPreviewsSubtitle();
        }
        ena enaVar = this.f0;
        if (enaVar == null || enaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < enaVar.s.i.size(); i3++) {
                u87 u87Var = (u87) enaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = u87Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (u87.K4(messageMedia.document)) {
                        i2++;
                    } else if (u87Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return qf6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(qf6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(qf6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, u87 u87Var, int i2) {
        String str;
        if (u87Var == null || this.r1) {
            return;
        }
        vla vlaVar = this.c0;
        if (vlaVar == null || !vlaVar.f) {
            int i3 = 0;
            i3 = 0;
            if (this.F1) {
                int i4 = 8;
                if (i2 == 8 && !q()) {
                    return;
                }
                char c = u87.B0(u87Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0) {
                    sparseArrayArr[c].remove(u87Var.f1());
                    if (!u87Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(u87Var.f1(), u87Var);
                    if (!u87Var.s(null, false)) {
                        this.d1++;
                    }
                }
                N0(sparseArrayArr[0]);
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    p1(false);
                } else {
                    n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    this.o0.setVisibility(this.d1 == 0 ? 0 : 8);
                    r7 r7Var = this.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14 || sparseArrayArr[0].size() != 1) ? 8 : 0);
                    }
                    r7 r7Var2 = this.w0;
                    if (r7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        }
                        r7Var2.setVisibility(i4);
                    }
                    R1();
                }
                this.e1 = false;
                if (view instanceof oka) {
                    ((oka) view).b(sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0, true);
                } else if (view instanceof zoa) {
                    ((zoa) view).b(0, sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0, true);
                } else if (view instanceof rka) {
                    ((rka) view).f(sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0, true);
                } else if (view instanceof kka) {
                    ((kka) view).e(sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0, true);
                } else if (view instanceof ty2) {
                    ((ty2) view).c(sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0, true);
                } else if (view instanceof yoa) {
                    ((yoa) view).i(sparseArrayArr[c].indexOfKey(u87Var.f1()) >= 0, true);
                }
            } else {
                bma bmaVar = this.u1;
                joa[] joaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    joa joaVar = joaVarArr[i2];
                    int i5 = i - joaVar.m;
                    if (i5 >= 0 && i5 < joaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(joaVarArr[i2].a, i5, this.m1, this.f1, this.G, bmaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof kka) {
                        ((kka) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = joaVarArr[i2].a.indexOf(u87Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(en4.t(u87Var), 0, 0L, 0L, 0L, bmaVar);
                    } else {
                        PhotoViewer.r0().n1(joaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, bmaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof oka) {
                        oka okaVar = (oka) view;
                        TLRPC.Document F0 = u87Var.F0();
                        if (okaVar.H) {
                            if (u87Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = joaVarArr[i2].a.indexOf(u87Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(en4.t(u87Var), 0, 0L, 0L, 0L, bmaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(joaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, bmaVar);
                                    return;
                                }
                            }
                            pl.s2(u87Var, eVar.getParentActivity(), eVar);
                        } else if (okaVar.G) {
                            eVar.getFileLoader().g(F0);
                            okaVar.f(true);
                        } else {
                            u87 message = okaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Z(F0, message, 0, 0);
                            okaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = u87.o1(u87Var.k) != null ? u87.o1(u87Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(u87Var) == null) {
                                    eVar.createArticleViewer(false).L(u87Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                mx3.D0(eVar, u87Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((rka) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            c1(str);
                        }
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                } else if (m0(i2)) {
                    roa A1 = A1(i2);
                    qbb qbbVar = A1 != null ? A1.s : null;
                    if (qbbVar == null) {
                        return;
                    }
                    hib orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int f1 = u87Var.f1();
                    fcb a = fcb.a(this.n0[0].h);
                    a.e = new jk9(qbbVar, (byte) 28);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = pl.M(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, f1, qbbVar, a);
                }
            }
            J1();
        }
    }

    public final void Q1() {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        pna pnaVar = this.n0[1];
        byte b = 0;
        boolean z = pnaVar != null && pnaVar.F == 11;
        if (z) {
            r7Var.setVisibility(0);
        }
        r7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new fla(this, z, b)).setDuration(420L).setInterpolator(k63.h).start();
    }

    public final pna R(int i) {
        int i2 = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i2 >= pnaVarArr.length) {
                return null;
            }
            pna pnaVar = pnaVarArr[i2];
            if (pnaVar != null && pnaVar.F == i) {
                return pnaVar;
            }
            i2++;
        }
    }

    public final boolean R0(u87 u87Var, View view, int i, boolean z) {
        vla vlaVar;
        final TL_stories.StoryItem storyItem;
        ena enaVar;
        qbb qbbVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && u87Var != null && ((vlaVar = this.c0) == null || !vlaVar.f)) {
                pl.v1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(x0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = u87.B0(u87Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(u87Var.f1(), u87Var);
                    if (!u87Var.s(null, false)) {
                        this.d1++;
                    }
                    this.o0.setVisibility(this.d1 == 0 ? 0 : 8);
                    r7 r7Var = this.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    r7 r7Var2 = this.w0;
                    if (r7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i2 = 0;
                        }
                        r7Var2.setVisibility(i2);
                    }
                    n1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.Q0;
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        View view2 = (View) arrayList2.get(i3);
                        pl.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i3++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof oka) {
                        ((oka) view).b(true, true);
                    } else if (view instanceof zoa) {
                        ((zoa) view).b(i, true, true);
                    } else if (view instanceof rka) {
                        ((rka) view).f(true, true);
                    } else if (view instanceof kka) {
                        ((kka) view).e(true, true);
                    } else if (view instanceof ty2) {
                        ((ty2) view).c(true, true);
                    } else if (view instanceof yoa) {
                        ((yoa) view).i(true, true);
                    }
                    if (!this.F1) {
                        p1(true);
                    }
                    N0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
                if (view instanceof yoa) {
                    yoa yoaVar = (yoa) view;
                    yoaVar.k(yoaVar.r, yoaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = u87Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean x0 = x0(getClosestTab());
                    dy5 L = dy5.L(eVar, view);
                    dy5 M = L.M();
                    M.b(R.drawable.ic_ab_back, qf6.M0(2131753741, null), new jo1(L, b), false);
                    M.k();
                    dy5.e(M, getStoriesController().A(j, true), hashSet, true, new is9((Object) this, (Object) storyItem2, (Object) L, (byte) 20), new jv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 21));
                    L.b(R.drawable.menu_album_add, qf6.M0(2131744446, null), new a20(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, qf6.M0(2131744430, null), new tka((Object) this, (Object) u87Var, (Object) view, i, (byte) 1), false);
                    final byte b3 = 3;
                    if (x0) {
                        int x1 = x1(getClosestTab());
                        String v = getStoriesController().v(x1, j);
                        L.b(R.drawable.tabs_reorder, qf6.M0(2131744431, null), new zka(this, x1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, qf6.M0(2131744432, null), new tka((Object) this, x1, (Object) storyItem, (Object) v, (byte) 2), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (enaVar = this.f0) != null && (qbbVar = enaVar.s) != null) {
                            if (qbbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, qf6.M0(2131744428, null), new Runnable(this) { // from class: hla
                                    public final /* synthetic */ uoa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        uoa uoaVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uoaVar.I1, uoaVar.getContext());
                                                String M0 = qf6.M0(2131751444, null);
                                                qd qdVar = alertDialog$Builder.a;
                                                qdVar.S = M0;
                                                qdVar.U = qf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(qf6.M0(2131751555, null), new mla(uoaVar, storyItem3));
                                                alertDialog$Builder.g(qf6.M0(2131752562, null), new dx9((byte) 29));
                                                qdVar.show();
                                                qdVar.h();
                                                break;
                                            case 1:
                                                uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                uoaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, qf6.M0(2131744433, null), new Runnable(this) { // from class: hla
                                    public final /* synthetic */ uoa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        uoa uoaVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uoaVar.I1, uoaVar.getContext());
                                                String M0 = qf6.M0(2131751444, null);
                                                qd qdVar = alertDialog$Builder.a;
                                                qdVar.S = M0;
                                                qdVar.U = qf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(qf6.M0(2131751555, null), new mla(uoaVar, storyItem3));
                                                alertDialog$Builder.g(qf6.M0(2131752562, null), new dx9((byte) 29));
                                                qdVar.show();
                                                qdVar.h();
                                                break;
                                            case 1:
                                                uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                uoaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, qf6.M0(2131744438, null), new Runnable(this) { // from class: hla
                            public final /* synthetic */ uoa b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                uoa uoaVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uoaVar.I1, uoaVar.getContext());
                                        String M0 = qf6.M0(2131751444, null);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.S = M0;
                                        qdVar.U = qf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(qf6.M0(2131751555, null), new mla(uoaVar, storyItem3));
                                        alertDialog$Builder.g(qf6.M0(2131752562, null), new dx9((byte) 29));
                                        qdVar.show();
                                        qdVar.h();
                                        break;
                                    case 1:
                                        uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        uoaVar.G0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, qf6.M0(2131751555, null), new Runnable(this) { // from class: hla
                        public final /* synthetic */ uoa b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            uoa uoaVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uoaVar.I1, uoaVar.getContext());
                                    String M0 = qf6.M0(2131751444, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M0;
                                    qdVar.U = qf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(qf6.M0(2131751555, null), new mla(uoaVar, storyItem3));
                                    alertDialog$Builder.g(qf6.M0(2131752562, null), new dx9((byte) 29));
                                    qdVar.show();
                                    qdVar.h();
                                    break;
                                case 1:
                                    uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    uoaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    uoaVar.G0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = (byte) 3;
                    L.u = true;
                    L.v = true;
                    L.Q = true;
                    L.R = (byte) 3;
                    Point point = pl.q;
                    int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                    L.S = min;
                    L.T = (min << 2) / 3;
                    L.t = true;
                    L.a0 = true;
                    L.h0 = true;
                    L.c0();
                    return true;
                }
            }
        }
        return false;
    }

    public final void R1() {
        boolean z;
        qbb qbbVar;
        boolean o0 = o0();
        r7 r7Var = this.z0;
        r7 r7Var2 = this.y0;
        if (o0) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
                return;
            }
            return;
        }
        if (getClosestTab() == 9) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
                return;
            }
            return;
        }
        if (getClosestTab() != 8) {
            if (x0(getClosestTab())) {
                if (r7Var2 != null) {
                    r7Var2.setVisibility(8);
                }
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        int i = 0;
        while (true) {
            SparseArray[] sparseArrayArr = this.c1;
            if (i >= sparseArrayArr[0].size()) {
                z = false;
                break;
            }
            u87 u87Var = (u87) sparseArrayArr[0].valueAt(i);
            ena enaVar = this.f0;
            if (enaVar != null && (qbbVar = enaVar.s) != null && !qbbVar.m(u87Var.f1())) {
                z = true;
                break;
            }
            i++;
        }
        if (r7Var2 != null) {
            r7Var2.setVisibility(z ? 0 : 8);
        }
        if (r7Var != null) {
            r7Var.setVisibility(z ? 8 : 0);
        }
    }

    public boolean S0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01ee, code lost:
    
        if ((r9[8] <= 0) == r8.d(15)) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0205, code lost:
    
        r6 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0202, code lost:
    
        r6 = r37 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0200, code lost:
    
        if ((r9[4] <= 0) == r8.d(4)) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x00f7  */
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
        TLRPC.ProfileTab profileTab;
        TLRPC.ProfileTab profileTab2;
        int i2;
        boolean w0;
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
        int i3;
        boolean z8;
        int i4;
        int size;
        int i5;
        SparseArray sparseArray2;
        Boolean bool;
        String M0;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        sla slaVar;
        char c;
        int i6;
        int i7;
        Object obj;
        boolean z9;
        int i8;
        int i9;
        boolean z10;
        int i10;
        int i11;
        TLRPC.UserFull userFull3;
        TLRPC.ChatFull chatFull3;
        TLRPC.UserFull userFull4;
        TL_bots.BotInfo botInfo;
        moa moaVar;
        rma rmaVar = this.L0;
        if (rmaVar == null) {
            return;
        }
        boolean z11 = !this.G1.u() ? false : z;
        boolean z12 = (this.W == null || (moaVar = this.x1) == null || !moaVar.f) ? false : true;
        long j = this.m1;
        int i12 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e eVar = this.y1;
        if (i12 <= 0 || eVar == null) {
            i = 1;
            user = null;
        } else {
            i = 1;
            user = eVar.getMessagesController().X1(Long.valueOf(j));
        }
        boolean z13 = (user != null && user.bot && user.bot_has_main_app && user.bot_can_edit) ? i : false;
        int i13 = (user == null || !user.bot || user.bot_can_edit || (userFull4 = this.h1) == null || (botInfo = userFull4.bot_info) == null || !botInfo.has_preview_medias || z13) ? 0 : i;
        int i14 = ((vh3.D(j) || vh3.y(j)) && !vh3.B(j) && (((userFull = this.h1) != null && userFull.stories_pinned_available) || (((chatFull = this.g1) != null && chatFull.stories_pinned_available) || w0())) && l0()) ? i : 0;
        sla slaVar2 = this.b0;
        int i15 = i13;
        boolean z14 = (slaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z15 = z11;
                int i17 = this.W1 == rmaVar.o0 ? i : 0;
                boolean z16 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z16 == rmaVar.d(8) ? i18 + 1 : i18;
                if (z13 != rmaVar.d(13)) {
                    i2++;
                }
                if (u0() != rmaVar.d(8)) {
                    i2++;
                }
                if (z14 == rmaVar.d(14) || (slaVar2 != null && z14 && this.V1 != slaVar2.getLastEmojisHash())) {
                    i2++;
                }
                w0 = w0();
                int i19 = 14;
                hna hnaVar = this.d0;
                int[] iArr2 = this.a1;
                if (w0) {
                    z2 = z14;
                    int i20 = i2;
                    int i21 = (hnaVar.d == null ? i : false) == rmaVar.d(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i8 = 0;
                    } else {
                        z9 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z9 == rmaVar.d(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i9 = z10;
                    } else {
                        i9 = i;
                        z10 = false;
                    }
                    int i24 = i23;
                    int i25 = z10 == rmaVar.d(i9) ? i24 + 1 : i24;
                    if (vh3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == rmaVar.d(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == rmaVar.d(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == rmaVar.d(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == rmaVar.d(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == rmaVar.d(6) ? i30 + 1 : i30;
                    boolean z17 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z17 != rmaVar.d(10) ? i32 + 1 : i32;
                    z3 = k0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z4 = z17;
                    if (z3 != rmaVar.d(11)) {
                        i2++;
                    }
                    if (z12 != rmaVar.d(12)) {
                        i2++;
                    }
                } else {
                    z2 = z14;
                    z3 = false;
                    z4 = false;
                }
                if (i2 > 0) {
                    if (z15) {
                        TransitionSet transitionSet = new TransitionSet();
                        transitionSet.setOrdering(0);
                        iArr = iArr2;
                        transitionSet.addTransition(new h7((byte) 3));
                        z5 = z12;
                        transitionSet.setDuration(200L);
                        TransitionManager.beginDelayedTransition(rmaVar.getTabsContainer(), transitionSet);
                        rmaVar.V = rmaVar.w;
                        rmaVar.W = rmaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray f = rmaVar.f();
                    if (i2 > 3) {
                        f = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (u0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, qf6.M0(2131746349, null)));
                        rmaVar.c0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, qf6.M0(2131746406, str)));
                    } else if ((vh3.D(j) || vh3.y(j)) && !vh3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || w0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, qf6.M0(2131746441, null)));
                            rmaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, qf6.M0(2131746349, null)));
                            if (w0()) {
                                arrayList.add(new Pair(9, qf6.M0(2131746441, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M02 = qf6.M0(2131746390, null);
                        HashMap hashMap = pz8.W;
                        t2b t2bVar = slaVar2.d;
                        Object obj2 = "";
                        if (t2bVar == null) {
                            slaVar = slaVar2;
                            sparseArray = f;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = t2bVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = f;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(ygc.t0), Long.valueOf(slaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (t2bVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                slaVar = slaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    slaVar = slaVar2;
                                    if (arrayList3.size() >= 3 || i33 >= arrayList2.size()) {
                                        break;
                                    }
                                    TLRPC.Document document = ((TL_stars.SavedStarGift) arrayList2.get(i33)).gift.getDocument();
                                    boolean z18 = z5;
                                    if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                        hashSet.add(Long.valueOf(document.id));
                                        arrayList3.add(document);
                                    }
                                    i33++;
                                    slaVar2 = slaVar;
                                    z5 = z18;
                                }
                                z8 = z5;
                                if (!arrayList3.isEmpty()) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                                    int i34 = 0;
                                    while (i34 < arrayList3.size()) {
                                        TLRPC.Document document2 = (TLRPC.Document) arrayList3.get(i34);
                                        String str7 = "😀";
                                        if (document2 == null) {
                                            i7 = i34;
                                        } else {
                                            i7 = i34;
                                            TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) pl.W(TLRPC.TL_documentAttributeCustomEmoji.class, document2.attributes);
                                            if (tL_documentAttributeCustomEmoji == null || TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt)) {
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = (TLRPC.TL_documentAttributeSticker) pl.W(TLRPC.TL_documentAttributeSticker.class, document2.attributes);
                                                if (tL_documentAttributeSticker != null && !TextUtils.isEmpty(tL_documentAttributeSticker.alt)) {
                                                    str7 = tL_documentAttributeSticker.alt;
                                                }
                                            } else {
                                                str7 = tL_documentAttributeCustomEmoji.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new pm(document2, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
                                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                                        i34 = i7 + 1;
                                    }
                                    c = 0;
                                    hashMap.put(pair, spannableStringBuilder);
                                    obj2 = spannableStringBuilder;
                                    i6 = 2;
                                    CharSequence[] charSequenceArr = new CharSequence[i6];
                                    charSequenceArr[c] = str6;
                                    charSequenceArr[1] = obj2;
                                    arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr)));
                                    this.V1 = slaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.V1 = slaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.V1 = slaVar.getLastEmojisHash();
                    } else {
                        sparseArray = f;
                        num = 4;
                        i3 = i12;
                        z8 = z5;
                    }
                    if (z6) {
                        arrayList.add(new Pair(13, qf6.M0(2131746406, null)));
                    }
                    int i35 = 2131745126;
                    if (!w0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, qf6.M0(2131745620, null)));
                        } else {
                            str3 = null;
                        }
                        if (hnaVar.d != null) {
                            arrayList.add(new Pair(7, qf6.M0(2131749175, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && hnaVar.d == null) {
                                arrayList.add(new Pair(0, qf6.M0(2131745119, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, qf6.M0(2131745120, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, qf6.M0(2131745606, str4)));
                                    ah7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, qf6.M0(2131745127, null)));
                                } else {
                                    str5 = null;
                                }
                                if (vh3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, qf6.M0(2131745123, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, qf6.M0(2131745118, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, qf6.M0(2131745116, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, qf6.M0(2131745118, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, qf6.M0(2131745115, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, qf6.M0(2131745126, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, qf6.M0(2131745125, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, qf6.M0(i3 > 0 ? 2131745031 : 2131745027, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z8) {
                        }
                        if (iArr[1] <= 0) {
                        }
                        if (vh3.B(j)) {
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
                    if (rmaVar.o0) {
                        boolean p0 = p0();
                        int i36 = 0;
                        while (i36 < 15) {
                            if (a0(i36, p0) != null) {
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
                                        M0 = qf6.M0(2131745119, null);
                                    } else if (i36 == 1) {
                                        M0 = qf6.M0(2131745127, null);
                                    } else if (i36 == 2) {
                                        M0 = qf6.M0(2131745115, null);
                                    } else if (i36 == 3) {
                                        M0 = qf6.M0(2131745123, null);
                                    } else if (i36 == 4) {
                                        M0 = qf6.M0(2131745118, null);
                                    } else if (i36 == 5) {
                                        M0 = qf6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = qf6.M0(2131746349, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = qf6.M0(2131746390, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i35 = 2131745126;
                            i19 = 14;
                        }
                    }
                    if (profileTab != null) {
                        int b0 = b0(profileTab);
                        int i38 = 0;
                        while (true) {
                            if (i38 >= arrayList.size()) {
                                i38 = -1;
                                break;
                            } else if (((Integer) ((Pair) arrayList.get(i38)).first).intValue() == b0) {
                                break;
                            } else {
                                i38++;
                            }
                        }
                        if (i38 >= 0) {
                            i4 = 0;
                            arrayList.add(0, (Pair) arrayList.remove(i38));
                            if (!arrayList.isEmpty()) {
                                this.X1 = ((Integer) ((Pair) arrayList.get(i4)).first).intValue();
                            }
                            size = arrayList.size();
                            i5 = 0;
                            while (i5 < size) {
                                Object obj3 = arrayList.get(i5);
                                i5++;
                                Pair pair2 = (Pair) obj3;
                                if (rmaVar.d(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    rmaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
                                }
                                sparseArray = sparseArray2;
                            }
                        }
                    }
                    i4 = 0;
                    if (!arrayList.isEmpty()) {
                    }
                    size = arrayList.size();
                    i5 = 0;
                    while (i5 < size) {
                    }
                }
                selectedTab = getSelectedTab();
                if (selectedTab >= 0) {
                    this.n0[0].F = selectedTab;
                }
                this.W1 = rmaVar.o0;
                rmaVar.c();
                W0();
                D();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z152 = z11;
        if (this.W1 == rmaVar.o0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z16 == rmaVar.d(8)) {
        }
        if (z13 != rmaVar.d(13)) {
        }
        if (u0() != rmaVar.d(8)) {
        }
        if (z14 == rmaVar.d(14)) {
        }
        i2++;
        w0 = w0();
        int i192 = 14;
        hna hnaVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (w0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.W1 = rmaVar.o0;
        rmaVar.c();
        W0();
        D();
    }

    public final int T(int i, int i2, boolean z) {
        int i3 = i2 + (!z ? 1 : -1);
        if (i3 > 6) {
            i3 = !z ? 9 : 6;
        }
        return Utilities.j(i3, 9, (this.n1 && i == 1) ? 1 : 2);
    }

    public final void T0(float f) {
        pna[] pnaVarArr = this.n0;
        if (f != 1.0f || pnaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                pnaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                pnaVarArr[1].setTranslationX(pnaVarArr[0].getMeasuredWidth() - (pnaVarArr[0].getMeasuredWidth() * f));
            } else {
                pnaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                pnaVarArr[1].setTranslationX((pnaVarArr[0].getMeasuredWidth() * f) - pnaVarArr[0].getMeasuredWidth());
            }
            X0(getTabProgress());
            float W = W(f);
            this.s0 = W;
            this.u0.setVisibility((W == 0.0f || !s() || n0()) ? 4 : 0);
            r7 r7Var = this.q0;
            if (r7Var == null || s()) {
                this.r0 = X(f);
                Q1();
            } else {
                setSearchItemVisibility(w0() ? 8 : 4);
                this.r0 = 0.0f;
            }
            L1(false);
            if (f == 1.0f) {
                pna pnaVar = pnaVarArr[0];
                pnaVarArr[0] = pnaVarArr[1];
                pnaVarArr[1] = pnaVar;
                pnaVar.setVisibility(8);
                if (r7Var != null && this.A0 == 2) {
                    setSearchItemVisibility(w0() ? 8 : 4);
                }
                this.A0 = (byte) 0;
                u1();
            }
        }
    }

    public final Boolean T1(View view, View view2) {
        if (this.r1) {
            return null;
        }
        pna[] pnaVarArr = this.n0;
        pna pnaVar = pnaVarArr[0];
        if (pnaVar == null) {
            return null;
        }
        int i = pnaVar.F;
        this.s1 = i;
        boolean m0 = m0(i);
        int[] iArr = this.p1;
        int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], true);
        if (view != null && T == T(m0 ? 1 : 0, T, true)) {
            view.setEnabled(false);
            view.animate().alpha(0.5f).start();
        }
        if (iArr[m0 ? 1 : 0] != T) {
            if (view2 != null && !view2.isEnabled()) {
                view2.setEnabled(true);
                view2.animate().alpha(1.0f).start();
            }
            if (!m0) {
                mka.A(T);
            } else if (Y(pnaVarArr[0].F) >= 5 || x0(pnaVarArr[0].F)) {
                mka.E(T);
            }
            n(T);
        }
        return Boolean.valueOf(T != T(m0 ? 1 : 0, T, true));
    }

    public final int U(boolean z) {
        return this.d2 + this.h2 + (z ? pl.M(52.0f) : 0);
    }

    public final Boolean U1(View view, View view2) {
        if (this.r1) {
            return null;
        }
        pna[] pnaVarArr = this.n0;
        pna pnaVar = pnaVarArr[0];
        if (pnaVar == null) {
            return null;
        }
        if (this.n1 && m0(pnaVar.F)) {
            return null;
        }
        int i = pnaVarArr[0].F;
        this.s1 = i;
        boolean m0 = m0(i);
        int[] iArr = this.p1;
        int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], false);
        if (view2 != null && T == T(m0 ? 1 : 0, T, false)) {
            view2.setEnabled(false);
            view2.animate().alpha(0.5f).start();
        }
        if (iArr[m0 ? 1 : 0] != T) {
            if (view != null && !view.isEnabled()) {
                view.setEnabled(true);
                view.animate().alpha(1.0f).start();
            }
            if (!m0) {
                mka.A(T);
            } else if (Y(pnaVarArr[0].F) >= 5 || x0(pnaVarArr[0].F)) {
                mka.E(T);
            }
            n(T);
        }
        return Boolean.valueOf(T != T(m0 ? 1 : 0, T, false));
    }

    public final int V(int i) {
        return Z(i) + pl.M(54.0f) + this.f2 + this.g2 + this.r2 + (i == 9 ? pl.M(64.0f) : 0);
    }

    public final float W(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        pna[] pnaVarArr = this.n0;
        pna pnaVar = pnaVarArr[1];
        if (pnaVar != null && h0(pnaVar.F)) {
            f2 = 0.0f + f;
        }
        pna pnaVar2 = pnaVarArr[0];
        return (pnaVar2 == null || !h0(pnaVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public void W0() {
        boolean z = w0() || n0();
        poa poaVar = this.h0.x;
        if (poaVar != null) {
            poaVar.b(z && getClosestTab() == 9);
        }
        poa poaVar2 = this.f0.x;
        if (poaVar2 != null) {
            poaVar2.b(z && getClosestTab() == 8);
        }
        for (toa toaVar : this.o2.values()) {
            soa soaVar = toaVar.c;
            if (soaVar.s != null) {
                soaVar.x.b(z && getClosestTab() == toaVar.a);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            oma omaVar = this.M0;
            r7Var.setSearchFieldHint(qf6.M0((omaVar != null && omaVar.a() && getSelectedTab() == 11) ? 2131745581 : 2131745549, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        pna[] pnaVarArr = this.n0;
        pna pnaVar = pnaVarArr[1];
        if (pnaVar != null && t0(pnaVar.F) && pnaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        pna pnaVar2 = pnaVarArr[0];
        return (pnaVar2 == null || !t0(pnaVar2.F) || pnaVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        roa A1;
        qbb qbbVar;
        if (!m0(i) || (A1 = A1(i)) == null || (qbbVar = A1.s) == null) {
            return 0;
        }
        return qbbVar.g();
    }

    public final void Y0(int i, long j, e eVar) {
        new v7a(eVar, j, this.p1[1], new ky7(this, j, i, (byte) 1)).show();
    }

    public final int Z(int i) {
        vla vlaVar = this.c0;
        return (int) ((vlaVar == null || !(x0(i) || i == 8)) ? 0.0f : vlaVar.getVisibilityFactor() * pl.M(40.0f));
    }

    public final void Z0(int i, long j, e eVar) {
        rj.s0(eVar, qf6.M0(2131751555, null), pl.U2(qf6.a0(null, null, 2131744436, getStoriesController().v(i, j))), qf6.M0(2131751555, null), true, new zc2((Object) this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        stb resourceProvider = eVar.getResourceProvider();
        tf tfVar = new tf((Object) this, j, i, (byte) 6);
        Pattern pattern = rj.a;
        rj.O(context, eVar, qf6.M0(2131744423, null), qf6.M0(2131744422, null), qf6.M0(2131744421, null), v, 12, qf6.M0(2131745992, null), resourceProvider, tfVar);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Ci));
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.Ai));
        hashSet.add(Integer.valueOf(wtb.Bi));
        hashSet.add(Integer.valueOf(wtb.K6));
        hashSet.add(Integer.valueOf(wtb.J6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.sj));
        hashSet.add(Integer.valueOf(wtb.zi));
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.Z8));
        hashSet.add(Integer.valueOf(wtb.X8));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.li));
        hashSet.add(Integer.valueOf(wtb.e7));
        hashSet.add(Integer.valueOf(wtb.f7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.x7));
        hashSet.add(Integer.valueOf(wtb.t7));
        hashSet.add(Integer.valueOf(wtb.w7));
        hashSet.add(Integer.valueOf(wtb.be));
        hashSet.add(Integer.valueOf(wtb.nd));
    }

    public final void b1(int i, boolean z) {
        pna[] pnaVarArr = this.n0;
        if (pnaVarArr[0].F == i) {
            return;
        }
        pna pnaVar = pnaVarArr[1];
        pnaVar.F = i;
        pnaVar.setVisibility(0);
        j0();
        E1(true);
        this.k1 = z;
        W0();
        m(!t0(i));
        L1(true);
    }

    public final float c0(int i, boolean z) {
        float width = getWidth();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i2 >= pnaVarArr.length) {
                break;
            }
            pna pnaVar = pnaVarArr[i2];
            if (pnaVar != null) {
                int i4 = pnaVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = pnaVarArr[i2].getTranslationX();
                }
            }
            i2++;
        }
        if (i3 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void c1(String str) {
        boolean F3 = pl.F3(str);
        e eVar = this.y1;
        if (F3) {
            rj.n0(eVar, str, true, true);
        } else {
            l11.u(eVar.getParentActivity(), str);
        }
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i2 >= pnaVarArr.length) {
                return f;
            }
            pna pnaVar = pnaVarArr[i2];
            if (pnaVar != null) {
                int i3 = pnaVar.F;
                if ((z && i == 8 && x0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(pnaVarArr[i2].getTranslationX() / getWidth())) + f;
                }
            }
            i2++;
        }
    }

    public int d1() {
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0375 A[EDGE_INSN: B:244:0x0375->B:245:0x0375 BREAK  A[LOOP:5: B:231:0x034d->B:243:0x0370], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0377  */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v31 */
    @Override // as7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zla zlaVar;
        u87 u87Var;
        TL_stories.StoryItem storyItem;
        TL_stories.StoryViews storyViews;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        int i5;
        int size;
        int i6;
        boolean z3;
        bna bnaVar;
        zla zlaVar2;
        int i7;
        int i8;
        zla zlaVar3;
        int i9 = es7.V;
        lc9 lc9Var = this.R;
        lc9 lc9Var2 = this.P;
        ioa ioaVar = this.M;
        lc9 lc9Var3 = this.O;
        lc9 lc9Var4 = this.N;
        e eVar = this.y1;
        coa coaVar = this.Q;
        bna bnaVar2 = this.K;
        long j = this.m1;
        pna[] pnaVarArr = this.n0;
        joa[] joaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != joaVarArr[intValue3].p) {
                if (this.x1 == null || !joaVarArr[intValue3].a.isEmpty() || joaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    lc9Var = bnaVar2;
                } else if (intValue3 == 1) {
                    lc9Var = lc9Var4;
                } else if (intValue3 == 2) {
                    lc9Var = lc9Var3;
                } else if (intValue3 == 3) {
                    lc9Var = ioaVar;
                } else if (intValue3 == 4) {
                    lc9Var = lc9Var2;
                } else if (intValue3 != 5) {
                    lc9Var = intValue3 == 15 ? coaVar : null;
                }
                if (lc9Var != null) {
                    for (int i10 = 0; i10 < pnaVarArr.length; i10++) {
                        pna pnaVar = pnaVarArr[i10];
                        if (pnaVar != null && (zlaVar2 = pnaVar.h) != null && zlaVar2.getAdapter() == lc9Var) {
                            pnaVarArr[i10].h.G0();
                        }
                    }
                    lc9Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = vh3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                joaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                lc9Var = bnaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                lc9Var = lc9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                lc9Var = lc9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                lc9Var = ioaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                lc9Var = lc9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                lc9Var = coaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                lc9Var = null;
            }
            int size2 = joaVarArr[i7].a.size();
            if (lc9Var != null) {
                i8 = lc9Var.b();
                if (lc9Var instanceof hc9) {
                    ((hc9) lc9Var).L();
                }
            } else {
                i8 = 0;
            }
            joaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    u87 u87Var2 = (u87) arrayList.get(size3);
                    if (joaVarArr[i7].a(u87Var2, i11, r13, B)) {
                        sparseBooleanArray.put(u87Var2.f1(), r13);
                        joa joaVar = joaVarArr[i7];
                        int i12 = joaVar.m - r13;
                        joaVar.m = i12;
                        if (i12 < 0) {
                            joaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                joaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                joa joaVar2 = joaVarArr[i7];
                if (joaVar2.l) {
                    joaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    u87 u87Var3 = (u87) arrayList.get(i13);
                    if (joaVarArr[i7].a(u87Var3, i11, r12, B)) {
                        sparseBooleanArray.put(u87Var3.f1(), true);
                        joa joaVar3 = joaVarArr[i7];
                        int i14 = joaVar3.n - 1;
                        joaVar3.n = i14;
                        if (i14 < 0) {
                            joaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                joa joaVar4 = joaVarArr[i7];
                if (joaVar4.o && joaVar4.a.size() > 0) {
                    joa joaVar5 = joaVarArr[i7];
                    joaVar5.k = ((u87) joaVar5.a.get(0)).f1();
                }
                joaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                joa joaVar6 = joaVarArr[i7];
                if (joaVar6.i[i11]) {
                    int size4 = joaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += joaVarArr[i7].m;
                    }
                    joaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                joa joaVar7 = joaVarArr[i7];
                if (joaVar7.i[i11] && this.f1 != 0) {
                    joaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, joaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), joaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (lc9Var != null) {
                zla zlaVar4 = null;
                for (int i16 = 0; i16 < pnaVarArr.length; i16++) {
                    pna pnaVar2 = pnaVarArr[i16];
                    if (pnaVar2 != null && (zlaVar3 = pnaVar2.h) != null && zlaVar3.getAdapter() == lc9Var) {
                        zla zlaVar5 = pnaVarArr[i16].h;
                        zlaVar5.G0();
                        zlaVar4 = zlaVar5;
                    }
                }
                int b = lc9Var.b();
                if (lc9Var != bnaVar2) {
                    try {
                        lc9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (bnaVar2.b() == i8) {
                    pl.X3(zlaVar4);
                } else {
                    bnaVar2.f();
                }
                if (!joaVarArr[i15].a.isEmpty() || joaVarArr[i15].g) {
                    if (zlaVar4 != null && (lc9Var == bnaVar2 || b >= i8)) {
                        j(zlaVar4, i8, sparseBooleanArray);
                    }
                } else if (zlaVar4 != null) {
                    j(zlaVar4, i8, sparseBooleanArray);
                }
                if (zlaVar4 != null && !joaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (pnaVarArr[i17].F == 0) {
                                ((w86) zlaVar4.getLayoutManager()).g1(bnaVar2.L(0), 0);
                            }
                        }
                    } else {
                        i1();
                    }
                }
            }
            joa joaVar8 = joaVarArr[i15];
            if (joaVar8.o) {
                if (joaVar8.a.size() == 0) {
                    L0(i15);
                } else {
                    joaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == es7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat M0 = vh3.y(j) ? eVar.getMessagesController().M0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (oe2.T(M0)) {
                if (longValue2 == 0 && this.f1 != 0) {
                    i5 = 1;
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    size = arrayList2.size();
                    int i18 = -1;
                    i6 = 0;
                    z3 = false;
                    while (true) {
                        bnaVar = bnaVar2;
                        if (i6 < size) {
                            break;
                        }
                        int i19 = 0;
                        while (i19 < joaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (joaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
                                i18 = i19;
                                z3 = true;
                            }
                            i19++;
                            arrayList2 = arrayList3;
                        }
                        i6++;
                        bnaVar2 = bnaVar;
                    }
                    if (z3) {
                        this.e1 = true;
                        if (bnaVar != null) {
                            bnaVar.f();
                        }
                        if (lc9Var4 != null) {
                            lc9Var4.f();
                        }
                        if (lc9Var3 != null) {
                            lc9Var3.f();
                        }
                        if (ioaVar != null) {
                            ioaVar.X(false);
                        }
                        if (lc9Var2 != null) {
                            lc9Var2.f();
                        }
                        if (coaVar != null) {
                            coaVar.f();
                        }
                        if (lc9Var != null) {
                            lc9Var.f();
                        }
                        if (i18 == 0 || i18 == 1 || i18 == 2 || i18 == 4) {
                            K0(true);
                        }
                    }
                    R(i18);
                    return;
                }
                if (longValue2 != M0.id) {
                    return;
                }
            } else if (longValue2 != 0) {
                return;
            }
            i5 = 0;
            ArrayList arrayList22 = (ArrayList) objArr[0];
            size = arrayList22.size();
            int i182 = -1;
            i6 = 0;
            z3 = false;
            while (true) {
                bnaVar = bnaVar2;
                if (i6 < size) {
                }
                i6++;
                bnaVar2 = bnaVar;
            }
            if (z3) {
            }
            R(i182);
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != j) {
                return;
            }
            ArrayList arrayList4 = (ArrayList) objArr[1];
            boolean B2 = vh3.B(j);
            int i20 = 0;
            boolean z4 = false;
            while (i20 < arrayList4.size()) {
                u87 u87Var4 = (u87) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (u87.o1(u87Var4.k) == null || u87Var4.n5()) {
                    i4 = i20;
                } else {
                    int h0 = iw6.h0(u87Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    joa joaVar9 = joaVarArr[h0];
                    if (joaVar9.l) {
                        z = z4;
                        if (joaVar9.a(u87Var4, u87.B0(u87Var4.k) == j ? 0 : 1, true, B2)) {
                            this.a1[h0] = 1;
                            z2 = true;
                            i20 = i4 + 1;
                            z4 = z2;
                            arrayList4 = arrayList5;
                        }
                        z2 = z;
                        i20 = i4 + 1;
                        z4 = z2;
                        arrayList4 = arrayList5;
                    }
                }
                z = z4;
                z2 = z;
                i20 = i4 + 1;
                z4 = z2;
                arrayList4 = arrayList5;
            }
            boolean z5 = z4;
            boolean z6 = true;
            if (z5) {
                this.e1 = true;
                int i21 = 0;
                while (i21 < pnaVarArr.length) {
                    int i22 = pnaVarArr[i21].F;
                    lc9 lc9Var5 = i22 == 0 ? bnaVar2 : i22 == z6 ? lc9Var4 : i22 == 2 ? lc9Var3 : i22 == 3 ? ioaVar : i22 == 4 ? lc9Var2 : i22 == 5 ? lc9Var : i22 == 15 ? coaVar : null;
                    if (lc9Var5 != null) {
                        lc9Var5.b();
                        bnaVar2.f();
                        lc9Var4.f();
                        lc9Var3.f();
                        ioaVar.X(false);
                        lc9Var2.f();
                        coaVar.f();
                        lc9Var.f();
                    }
                    i21++;
                    z6 = true;
                }
                S1(z6);
                return;
            }
            return;
        }
        if (i == es7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (joa joaVar10 : joaVarArr) {
                    joaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = es7.h2;
        int i25 = es7.f2;
        int i26 = es7.g2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((u87) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < pnaVarArr.length; i27++) {
                        int childCount = pnaVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = pnaVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof kka) {
                                kka kkaVar = (kka) childAt;
                                if (kkaVar.getMessage() != null) {
                                    kkaVar.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i29 = 0; i29 < pnaVarArr.length; i29++) {
                pna pnaVar3 = pnaVarArr[i29];
                if (pnaVar3 != null && (zlaVar = pnaVar3.h) != null) {
                    int childCount2 = zlaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = pnaVarArr[i29].h.getChildAt(i30);
                        if (childAt2 instanceof kka) {
                            kka kkaVar2 = (kka) childAt2;
                            if (kkaVar2.getMessage() != null) {
                                kkaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == es7.A5) {
            qbb qbbVar = (qbb) objArr[0];
            ena enaVar = this.f0;
            if (enaVar == null || qbbVar != enaVar.s) {
                qla qlaVar = this.h0;
                if (qlaVar == null || qbbVar != qlaVar.s) {
                    Iterator it = this.o2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        toa toaVar = (toa) it.next();
                        if (toaVar.c.s == qbbVar) {
                            i3 = toaVar.a;
                            break;
                        }
                    }
                } else {
                    i3 = 9;
                }
            } else {
                i3 = 8;
            }
            pna R = R(i3);
            if (R != null) {
                if (R.b != (qbbVar.g() > 0)) {
                    R.b = qbbVar.g() > 0;
                    I1(R, true);
                }
            }
            if (R != null) {
                pl.r2(R.h);
                if (R.h.getLayoutManager() instanceof w86) {
                    mc9 mc9Var = R.h;
                    A(R, mc9Var, (w86) mc9Var.getLayoutManager());
                }
            }
            jna jnaVar = this.G1;
            if (jnaVar != null) {
                jnaVar.W();
                return;
            }
            return;
        }
        if (i == es7.y5) {
            for (pna pnaVar4 : pnaVarArr) {
                if (pnaVar4 != null && pnaVar4.h != null && m0(pnaVar4.F)) {
                    if (!o0() || pnaVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < pnaVar4.h.getChildCount(); i31++) {
                            View childAt3 = pnaVar4.h.getChildAt(i31);
                            if (childAt3 instanceof yoa) {
                                yoa yoaVar = (yoa) childAt3;
                                un unVar = yoaVar.O;
                                if (!yoaVar.e0 || (u87Var = yoaVar.n) == null || (storyItem = u87Var.l) == null || (storyViews = storyItem.views) == null) {
                                    yoaVar.M = false;
                                    unVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    yoaVar.M = i32 > 0;
                                    unVar.t(pl.p0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        pl.r2(pnaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == es7.g3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i33 = es7.h3;
        foa foaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                foaVar.F(true);
                S1(true);
                z();
                W0();
                return;
            }
            return;
        }
        if (i == es7.r) {
            foaVar.F(true);
            return;
        }
        if (i == es7.H3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == es7.Y3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                hna hnaVar = this.d0;
                if (hnaVar != null) {
                    TLRPC.ChatFull chatFull = hnaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < hnaVar.d.participants.participants.size(); i34++) {
                            hnaVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (pna pnaVar5 : pnaVarArr) {
                        if (pnaVar5.F == 7) {
                            pl.X3(pnaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == es7.f1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < pnaVarArr.length; i35++) {
                if (pnaVarArr[i35].h.getAdapter() == coaVar) {
                    zla zlaVar6 = pnaVarArr[i35].h;
                    ArrayList arrayList6 = coaVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        u87 u87Var5 = (u87) arrayList6.get(i36);
                        if (u87Var5 != null && u87Var5.E1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = u87Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                u87.e6(tL_messageMediaPoll, pollResults);
                                coaVar.g(i36);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rma rmaVar = this.L0;
        if (rmaVar != null) {
            canvas.save();
            canvas.translate(rmaVar.getX(), rmaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        nma nmaVar = this.U0;
        if (nmaVar != null) {
            int i = nmaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(nmaVar.getX(), nmaVar.getY());
                nmaVar.setDrawOverlay(true);
                nmaVar.draw(canvas);
                nmaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.e2 && (view instanceof pna) && this.i2 < this.g2) {
            canvas.save();
            canvas.clipRect(0, -this.i2, getWidth(), getHeight() + this.h2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != this.U0 || this.S0 != null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        pna[] pnaVarArr = this.n0;
        float top = pnaVarArr[0].getTop();
        vla vlaVar = this.c0;
        if (vlaVar != null && ((i = pnaVarArr[0].F) == 8 || x0(i))) {
            top -= vlaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + pl.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final int e0(int i) {
        stb stbVar = this.I1;
        return stbVar != null ? stbVar.i(i) : wtb.w0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        ena enaVar = this.f0;
        if (enaVar == null || enaVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().n4.z2.f()) {
            a10.v(qf6.G(eVar.getMessagesController().n4.z2.f(), "StoriesPinLimit", new Object[0]), c41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        qbb qbbVar = enaVar.s;
        int i = qbbVar.c;
        ArrayList arrayList2 = qbbVar.g;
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
        boolean z3 = arrayList3.size() > ah7.s1(i).n4.z2.f();
        if (!z3) {
            boolean z4 = arrayList2.size() != arrayList3.size();
            if (!z4) {
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList2.size()) {
                        break;
                    }
                    if (arrayList2.get(i2) != arrayList3.get(i2)) {
                        z4 = true;
                        break;
                    }
                    i2++;
                }
            }
            if (z4) {
                arrayList2.clear();
                arrayList2.addAll(arrayList3);
                qbbVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = ah7.s1(i).j1(qbbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new og2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            a10.v(qf6.G(eVar.getMessagesController().n4.z2.f(), "StoriesPinLimit", new Object[0]), c41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            c41.b0(eVar).I(R.raw.ic_pin, pl.U2(qf6.G(arrayList.size(), "StoriesPinned", new Object[0])), qf6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            a10.v(qf6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), c41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final void f(View view) {
        pna[] pnaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(pnaVarArr[0]), indexOfChild(pnaVarArr[1])) + 1, sye.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final boolean f1(MotionEvent motionEvent, boolean z) {
        pna pnaVar;
        rla rlaVar;
        int closestTab = getClosestTab();
        rma rmaVar = this.L0;
        int i = -1;
        int i2 = rmaVar.P.get(rmaVar.n + (z ? 1 : -1), -1);
        vla vlaVar = this.c0;
        if (vlaVar != null) {
            if (x0(closestTab) || closestTab == 8) {
                voc vocVar = vlaVar.b;
                i = vocVar.c0.get(vocVar.G + (z ? 1 : -1), -1);
            } else if (x0(i2) || i2 == 8) {
                i = vlaVar.getCurrentAlbumId();
            }
            if (i == 0) {
                i2 = 8;
            } else if (i > 0) {
                i2 = y1(i).a;
            }
        }
        if (i2 >= 0) {
            if (this.q0 == null || s()) {
                this.r0 = X(0.0f);
                P1(0.0f);
            } else {
                setSearchItemVisibility(w0() ? 8 : 4);
                this.r0 = 0.0f;
            }
            if ((!this.Y0 || getSelectedTab() != 11) && (!q() || !this.F1 || (getClosestTab() != 8 && !x0(getClosestTab())))) {
                pna[] pnaVarArr = this.n0;
                pna pnaVar2 = pnaVarArr[0];
                if (pnaVar2 != null && pnaVar2.F == 13 && (rlaVar = this.a0) != null) {
                    sr0 sr0Var = rlaVar.n;
                    if (!z) {
                    }
                }
                pna pnaVar3 = pnaVarArr[0];
                sla slaVar = this.b0;
                if (pnaVar3 != null && pnaVar3.F == 14 && slaVar != null) {
                    sr0 sr0Var2 = slaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (pnaVar = pnaVarArr[0]) == null || pnaVar.F != 13) && ((slaVar == null || !slaVar.h()) && (vlaVar == null || !vlaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    rmaVar.setEnabled(false);
                    pna pnaVar4 = pnaVarArr[1];
                    pnaVar4.F = i2;
                    pnaVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        pnaVarArr[1].setTranslationX(pnaVarArr[0].getMeasuredWidth());
                    } else {
                        pnaVarArr[1].setTranslationX(-pnaVarArr[0].getMeasuredWidth());
                    }
                    X0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final SpannableStringBuilder g() {
        if (this.c2 == null) {
            this.c2 = new SpannableStringBuilder();
            boolean o0 = o0();
            SpannableStringBuilder spannableStringBuilder = this.c2;
            if (o0) {
                spannableStringBuilder.append((CharSequence) qf6.M0(2131746416, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new no2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) qf6.M0(2131744450, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        u87 u87Var;
        TLRPC.Message message;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (true) {
                sparseArrayArr = this.c1;
                if (i2 >= sparseArrayArr[i].size()) {
                    break;
                }
                arrayList.add(Integer.valueOf(sparseArrayArr[i].keyAt(i2)));
                i2++;
            }
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                Object obj = arrayList.get(i3);
                i3++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0 && (u87Var = (u87) sparseArrayArr[i].get(num.intValue())) != null && (message = u87Var.k) != null && message.noforwards) {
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

    public SparseArray<u87> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        pna pnaVar;
        pna pnaVar2;
        qbb qbbVar;
        qbb qbbVar2;
        float f = 1.0f;
        pna[] pnaVarArr = this.n0;
        if (pnaVarArr != null && (pnaVar = pnaVarArr[0]) != null && (pnaVar2 = pnaVarArr[1]) != null && pnaVar.w != null && pnaVar2.w != null) {
            int i = pnaVar.F;
            int i2 = pnaVar2.F;
            boolean z = x0(i) || i == 8;
            boolean z2 = x0(i2) || i2 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - pnaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - pnaVarArr[1].w.getVisibilityFactor();
                roa A1 = A1(pnaVarArr[0].F);
                if (i == 8 || (A1 != null && (qbbVar2 = A1.s) != null && qbbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                roa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (qbbVar = A12.s) == null || qbbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return pl.T1(visibilityFactor, f, Math.abs(pnaVarArr[0].getTranslationX() / pnaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        pna[] pnaVarArr = this.n0;
        pna pnaVar = pnaVarArr[1];
        if (pnaVar != null && pnaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return pnaVarArr[1].F;
            }
            if (Math.abs(pnaVarArr[1].getTranslationX()) < pnaVarArr[1].getMeasuredWidth() / 2.0f) {
                return pnaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public mc9 getCurrentListView() {
        cna cnaVar;
        pna pnaVar = this.n0[0];
        int i = pnaVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (cnaVar = this.W) == null) ? pnaVar.h : cnaVar.a.A0;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.w1[0].q;
    }

    public TextView getSaveItem() {
        return this.t0;
    }

    public r7 getSearchItem() {
        return this.q0;
    }

    public o79 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        vla vlaVar = this.c0;
        if (vlaVar != null && currentTabId == 8) {
            int currentAlbumId = vlaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return y1(currentAlbumId).a;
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
            pna[] pnaVarArr = this.n0;
            if (i >= pnaVarArr.length) {
                return f;
            }
            pna pnaVar = pnaVarArr[i];
            if (pnaVar != null) {
                f = ((1.0f - Math.abs(pnaVar.getTranslationX() / getWidth())) * pnaVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<wub> getThemeDescriptions() {
        ArrayList<wub> arrayList = new ArrayList<>();
        arrayList.add(new wub(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.z6));
        int i = wtb.z8;
        arrayList.add(new wub(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        r7 r7Var = this.x0;
        if (r7Var != null) {
            arrayList.add(new wub(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        }
        r7 r7Var2 = this.w0;
        if (r7Var2 != null) {
            arrayList.add(new wub(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = wtb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new wub(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (vub) null, i2));
        arrayList.add(new wub(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (vub) null, wtb.xi));
        rma rmaVar = this.L0;
        arrayList.add(new wub(rmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.wi));
        arrayList.add(new wub(rmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.vi));
        arrayList.add(new wub(rmaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.yi));
        nma nmaVar = this.U0;
        if (nmaVar != null) {
            arrayList.add(new wub(nmaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (vub) null, wtb.v7));
            arrayList.add(new wub(nmaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (vub) null, wtb.u7));
            arrayList.add(new wub(nmaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (vub) null, wtb.y7));
            arrayList.add(new wub(nmaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (vub) null, wtb.A7));
        }
        final int i3 = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i3 >= pnaVarArr.length) {
                return arrayList;
            }
            vub vubVar = new vub() { // from class: ila
                @Override // vub
                public final void b() {
                    pna[] pnaVarArr2 = uoa.this.n0;
                    int i4 = i3;
                    zla zlaVar = pnaVarArr2[i4].h;
                    if (zlaVar != null) {
                        int childCount = zlaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = pnaVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof zoa) {
                                zoa zoaVar = (zoa) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    zoaVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof m09) {
                                ((m09) childAt).z(0);
                            } else if (childAt instanceof vgc) {
                                ((vgc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // vub
                public final void a(float f) {
                }
            };
            arrayList.add(new wub(pnaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s8));
            arrayList.add(new wub(pnaVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.i6));
            arrayList.add(new wub(pnaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
            int i4 = wtb.h6;
            arrayList.add(new wub(pnaVarArr[i3].h, 0, new Class[]{ve6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, i4));
            arrayList.add(new wub(pnaVarArr[i3].h, 0, new Class[]{vgc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, vubVar, wtb.n6));
            arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.O7));
            arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.P7));
            arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.Q7));
            arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.R7));
            arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.S7));
            arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.T7));
            arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, vubVar, wtb.U7));
            int i5 = wtb.i7;
            arrayList.add(new wub(pnaVarArr[i3].h, TLObject.FLAG_13, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i5));
            int i6 = wtb.k7;
            arrayList.add(new wub(pnaVarArr[i3].h, TLObject.FLAG_14, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i6));
            arrayList.add(new wub(pnaVarArr[i3].h, 8, new Class[]{oka.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (vub) null, wtb.qj));
            arrayList.add(new wub(pnaVarArr[i3].h, 0, new Class[]{ve6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, i4));
            arrayList.add(new wub(pnaVarArr[i3].h, TLObject.FLAG_13, new Class[]{kka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i5));
            arrayList.add(new wub(pnaVarArr[i3].h, TLObject.FLAG_14, new Class[]{kka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i6));
            arrayList.add(new wub(pnaVarArr[i3].h, TLObject.FLAG_13, new Class[]{rka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i5));
            arrayList.add(new wub(pnaVarArr[i3].h, TLObject.FLAG_14, new Class[]{rka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i6));
            arrayList.add(new wub(pnaVarArr[i3].h, TLObject.FLAG_13, new Class[]{zoa.class}, (Paint) null, (Drawable[]) null, vubVar, i5));
            arrayList.add(new wub(pnaVarArr[i3].h, TLObject.FLAG_14, new Class[]{zoa.class}, (Paint) null, (Drawable[]) null, vubVar, i6));
            arrayList.add(new wub(pnaVarArr[i3].h, 0, new Class[]{ty2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (vub) null, wtb.Ci));
            arrayList.add(new wub(pnaVarArr[i3].h, TLObject.FLAG_13, new Class[]{ty2.class}, (Paint) null, (Drawable[]) null, vubVar, i5));
            arrayList.add(new wub(pnaVarArr[i3].h, TLObject.FLAG_14, new Class[]{ty2.class}, (Paint) null, (Drawable[]) null, vubVar, i6));
            arrayList.add(new wub(pnaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (vub) null, wtb.b7));
            arrayList.add(new wub(pnaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G6));
            arrayList.add(new wub(pnaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.y6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.r2;
    }

    public final void h(sna snaVar, e eVar, long j, int i) {
        String p = j > 0 ? mhc.p(ah7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : oe2.K(ah7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        x07.u(sb, ah7.s1(eVar.getCurrentAccount()).P2, "/", p, "/a/");
        sb.append(i);
        snaVar.X(R.drawable.media_share, new is9((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 19), qf6.M0(2131744429, null), false, true);
    }

    public final boolean h0(int i) {
        if (i == 0) {
            return true;
        }
        if (((i == 8 || x0(i)) && TextUtils.isEmpty(getStoriesHashtag())) || i == 9 || i == 11 || i == 13) {
            return true;
        }
        return i == 14 && this.b0 != null;
    }

    public final void h1(sc9 sc9Var) {
        if (sc9Var instanceof ooa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (sc9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        coa coaVar = this.Q;
        if (sc9Var == coaVar) {
            coaVar.r = null;
        }
    }

    public final void i(sna snaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = snaVar.X(R.drawable.msg_zoomin, new Runnable(this) { // from class: dla
            public final /* synthetic */ uoa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                uoa uoaVar = this.b;
                switch (b2) {
                    case 0:
                        uoaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        uoaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, qf6.M0(2131748393, null), false, false);
        final byte b2 = 1;
        viewArr[1] = snaVar.X(R.drawable.msg_zoomout, new Runnable(this) { // from class: dla
            public final /* synthetic */ uoa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                uoa uoaVar = this.b;
                switch (b22) {
                    case 0:
                        uoaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        uoaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, qf6.M0(2131748392, null), false, false);
        View view = viewArr[0];
        if (view != null) {
            view.setEnabled(t());
            viewArr[0].setAlpha(t() ? 1.0f : 0.5f);
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            view2.setEnabled(w());
            viewArr[1].setAlpha(w() ? 1.0f : 0.5f);
        }
    }

    public final boolean i0() {
        ArrayList arrayList;
        sla slaVar = this.b0;
        if (slaVar != null && slaVar.h()) {
            return slaVar.g();
        }
        vla vlaVar = this.c0;
        if (vlaVar == null || !vlaVar.f) {
            return false;
        }
        if (vlaVar.a()) {
            return true;
        }
        roa reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.N1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void i1() {
        int i;
        int i2 = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i2 >= pnaVarArr.length) {
                return;
            }
            zla zlaVar = pnaVarArr[i2].h;
            if (zlaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < zlaVar.getChildCount(); i5++) {
                    View childAt = zlaVar.getChildAt(i5);
                    if (childAt instanceof yoa) {
                        yoa yoaVar = (yoa) childAt;
                        int messageId = yoaVar.getMessageId();
                        i4 = yoaVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof oka) {
                        oka okaVar = (oka) childAt;
                        int f1 = okaVar.getMessage().f1();
                        i4 = okaVar.getTop();
                        i3 = f1;
                    }
                    if (childAt instanceof kka) {
                        kka kkaVar = (kka) childAt;
                        i3 = kkaVar.getMessage().f1();
                        i4 = kkaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = pnaVarArr[i2].F;
                    int i7 = -1;
                    if (m0(i6)) {
                        roa A1 = A1(i6);
                        if (A1 != null && A1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= A1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((u87) A1.s.i.get(i8)).f1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        joa[] joaVarArr = this.w1;
                        if (i6 < joaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= joaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((u87) joaVarArr[i6].a.get(i9)).f1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = joaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((w86) zlaVar.getLayoutManager()).g1(i, (-pnaVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            pna pnaVar = pnaVarArr[i2];
                            pnaVar.r.g1(i, (-pnaVar.h.getPaddingTop()) + i4);
                        }
                    }
                }
            }
            i2++;
        }
    }

    public final void j(zla zlaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = zlaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = zlaVar.getChildAt(i2);
            if (childAt instanceof mn4) {
                view = childAt;
            }
        }
        if (view != null) {
            zlaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new wma(this, zlaVar, sparseBooleanArray, (mn4) view, i));
    }

    public final void j0() {
        pl.r(this.P0);
        fm1 fm1Var = this.N0;
        if (fm1Var.getTag() == null) {
            return;
        }
        fm1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(fm1Var, (Property<fm1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(fm1Var, (Property<fm1, Float>) View.TRANSLATION_Y, (-pl.M(48.0f)) + this.R0));
        this.O0.setInterpolator(k63.g);
        this.O0.addListener(new uma(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        rma rmaVar;
        if (this.R1 || (rmaVar = this.L0) == null) {
            return;
        }
        rmaVar.g(null, i, rmaVar.Q.get(i));
    }

    @Override // jh3
    public final void k(nh3 nh3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(nh3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        hib orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = nh3Var.getDialogId();
        fcb a = fcb.a((mc9) nh3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? pl.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    public final void k1(float f, int i) {
        rma rmaVar = this.L0;
        if (rmaVar != null) {
            rmaVar.i(f, x0(i) ? 8 : i);
        }
        vla vlaVar = this.c0;
        if (vlaVar != null) {
            voc vocVar = vlaVar.b;
            if (x0(i)) {
                vocVar.g(f, x1(i));
            } else if (i == 8) {
                vocVar.g(f, 0);
            }
        }
    }

    @Override // jh3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof mi5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i >= pnaVarArr.length) {
                if (this.G == 0) {
                    hna hnaVar = this.d0;
                    hnaVar.d = chatFull;
                    hnaVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < pnaVarArr.length; i2++) {
                    pna pnaVar = pnaVarArr[i2];
                    if (pnaVar.F == 7 && pnaVar.h.getAdapter() != null) {
                        pl.r2(pnaVarArr[i2].h);
                    }
                }
                return;
            }
            pna pnaVar2 = pnaVarArr[i];
            if (pnaVar2.F == 7 && pnaVar2.h.getAdapter() != null && pnaVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void m(boolean z) {
        o79 o79Var = this.v0;
        if (o79Var == null || this.b2 == z) {
            return;
        }
        this.b2 = z;
        if (z || o79Var.getAnimatedDrawable().b0 >= 20) {
            o79Var.getAnimatedDrawable().L(this.b2 ? 50 : 100);
        } else {
            o79Var.getAnimatedDrawable().L(0);
        }
        o79Var.getAnimatedDrawable().start();
    }

    public final void m1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.e2 = true;
        this.f2 = i;
        this.g2 = i2;
        this.h2 = i3;
        this.d2 = i4;
        p();
        sla slaVar = this.b0;
        if (slaVar != null) {
            if (slaVar.M != i2 || slaVar.N != i3) {
                slaVar.M = i2;
                slaVar.N = i3;
                slaVar.setClipChildren(i2 == 0 && i3 == 0);
                slaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                slaVar.p();
            }
            K1();
        }
        for (pna pnaVar : this.n0) {
            if (pnaVar != null) {
                pnaVar.setClipChildren(false);
                M1(pnaVar);
                setPageOverscan(pnaVar.h);
                setPageOverscan(pnaVar.n);
                int paddingTop = pnaVar.h.getPaddingTop();
                zla zlaVar = pnaVar.h;
                int paddingLeft = zlaVar.getPaddingLeft();
                zla zlaVar2 = pnaVar.h;
                int V = V(pnaVar.F);
                zlaVar2.h3 = V;
                int paddingRight = pnaVar.h.getPaddingRight();
                zla zlaVar3 = pnaVar.h;
                int U = U(w0());
                zlaVar3.i3 = U;
                zlaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - pnaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    pl.K(pnaVar.h, new yka(pnaVar, paddingTop2, b));
                }
                pnaVar.w.setPadding(0, i, 0, i4);
                cna cnaVar = this.W;
                if (cnaVar != null && cnaVar.getParent() == pnaVar) {
                    o1(pl.M(56.0f) + i, cnaVar);
                }
                rla rlaVar = this.a0;
                if (rlaVar != null && rlaVar.getParent() == pnaVar) {
                    o1(i, rlaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        pna R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.G0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            ona onaVar = R.n;
            if (m0) {
                onaVar.setAdapter(B1(this.s1));
            } else {
                onaVar.setAdapter(this.L);
            }
            ona onaVar2 = R.n;
            int paddingLeft = onaVar2.getPaddingLeft();
            ona onaVar3 = R.n;
            int V = V(R.F);
            onaVar3.h3 = V;
            int paddingRight = R.n.getPaddingRight();
            ona onaVar4 = R.n;
            int U = U(w0());
            onaVar4.i3 = U;
            onaVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.c0();
            int i3 = 0;
            while (true) {
                pna[] pnaVarArr = this.n0;
                if (i3 >= pnaVarArr.length) {
                    break;
                }
                pna pnaVar = pnaVarArr[i3];
                if (pnaVar != null && ((i2 = pnaVar.F) == 0 || m0(i2))) {
                    pl.X3(pnaVarArr[i3].h);
                }
                i3++;
            }
            byte b = 1;
            this.r1 = true;
            if (this.s1 == 0) {
                this.w1[0].g(true);
            }
            this.q1 = 0.0f;
            i1();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.M1.d();
            ofFloat.addUpdateListener(new qma(this, R, b));
            ofFloat.addListener(new kx0(this, m0(R.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(k63.f);
            ofFloat.setStartDelay(100L);
            ofFloat.setDuration(350L);
            ofFloat.start();
        }
    }

    public boolean n0() {
        return false;
    }

    public final void n1(int i, boolean z) {
        this.D0.a(i, z);
        bra braVar = this.I;
        if (braVar != null) {
            braVar.Y(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        return j > 0 && (X1 = ah7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i >= pnaVarArr.length) {
                return;
            }
            zla zlaVar = pnaVarArr[i].h;
            if (zlaVar != null) {
                zlaVar.getViewTreeObserver().addOnPreDrawListener(new xma(this, i, b));
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return E() || this.L0.I || onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        uoa uoaVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        jna jnaVar = this.G1;
        int height = jnaVar.e() != null ? jnaVar.e().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt == null || childAt.getVisibility() == 8) {
                uoaVar = this;
                i3 = i;
            } else if (childAt instanceof pna) {
                uoaVar = this;
                i3 = i;
                uoaVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                zla zlaVar = ((pna) childAt).h;
                zlaVar.setPadding(0, zlaVar.f3, 0, zlaVar.g3);
            } else {
                uoaVar = this;
                i3 = i;
                i4 = i2;
                uoaVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = uoaVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = uoaVar;
            i = i3;
            i2 = i4;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.R1) {
            e eVar = this.y1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).h() && !E() && !this.a) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.E1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.E1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    gk5 gk5Var = this.H1;
                    if (gk5Var != null) {
                        gk5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= pl.M(90.0f) + this.f2) {
                        this.z1 = motionEvent.getPointerId(0);
                        this.B1 = true;
                        this.C1 = (int) motionEvent.getX();
                        this.D1 = (int) motionEvent.getY();
                        this.E1.clear();
                        return this.A1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.z1) {
                    int x = (int) (motionEvent.getX() - this.C1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.D1);
                    boolean z = this.A1;
                    pna[] pnaVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!f1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            pnaVarArr[0].setTranslationX(0.0f);
                            pnaVarArr[1].setTranslationX(this.k1 ? pnaVarArr[0].getMeasuredWidth() : -pnaVarArr[0].getMeasuredWidth());
                            k1(0.0f, pnaVarArr[1].F);
                            X0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= pl.b1(true, 0.3f) && Math.abs(x) > abs) {
                            f1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        pnaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            pnaVarArr[1].setTranslationX(pnaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            pnaVarArr[1].setTranslationX(x - pnaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / pnaVarArr[0].getMeasuredWidth();
                        if (s()) {
                            this.r0 = X(abs2);
                            P1(abs2);
                            float W = W(abs2);
                            this.s0 = W;
                            this.u0.setVisibility((W == 0.0f || !s() || n0()) ? 4 : 0);
                        } else {
                            this.r0 = 0.0f;
                        }
                        L1(false);
                        k1(abs2, pnaVarArr[1].F);
                        X0(getTabProgress());
                        W0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.z1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    w1(motionEvent);
                }
                return this.A1;
            }
        }
        return false;
    }

    public final void p() {
        int i = this.f2;
        int i2 = this.r2;
        o1((pl.M(6.666f) + i) - y2, this.S0);
        int i3 = i + i2;
        o1(i3, this.L0);
        o1(i3, this.E0);
        o1(pl.M(52.0f) + i + i2, this.N0);
        o1(pl.M(4.0f) + i + i2, this.M0);
        o1(pl.M(48.0f) + i + i2, this.c0);
        if (this.n2 != i2) {
            this.n2 = i2;
            Runnable runnable = this.m2;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final boolean p0() {
        e eVar;
        if (this.g1 == null || (eVar = this.y1) == null) {
            return false;
        }
        return oe2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
    }

    public void p1(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            U0();
            bra braVar = this.I;
            if (braVar != null) {
                if (z) {
                    R1();
                    braVar.f0();
                } else {
                    braVar.L();
                }
                C(true, true);
                return;
            }
            AnimatorSet animatorSet = this.T1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.E0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.T1 = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.T1.setDuration(180L);
            this.T1.addListener(new t6a((byte) 2, this, z));
            this.T1.start();
            if (z) {
                R1();
            }
        }
    }

    public final boolean q() {
        boolean o0 = o0();
        long j = this.m1;
        e eVar = this.y1;
        if (o0) {
            TLRPC.User X1 = ah7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
            return X1 != null && X1.bot && X1.bot_can_edit;
        }
        if (w0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().O1().g(j);
    }

    public final boolean q0() {
        int i = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i >= pnaVarArr.length) {
                return false;
            }
            pna pnaVar = pnaVarArr[i];
            if (pnaVar != null) {
                zla zlaVar = pnaVar.h;
                if (zlaVar != null && zlaVar.e0()) {
                    return true;
                }
                ona onaVar = pnaVarArr[i].n;
                if (onaVar != null && onaVar.e0()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final boolean r0() {
        if (s0()) {
            return true;
        }
        int closestTab = getClosestTab();
        if (q() && this.F1) {
            return closestTab == 8 || closestTab == 13 || x0(closestTab);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r1(int i, boolean z) {
        int i2;
        pna R;
        tna tnaVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && m0(i) && Y(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        joa[] joaVarArr = this.w1;
        if (z && (R = R(0)) != null) {
            ArrayList arrayList = joaVarArr[0].e;
            int K0 = R.x.K0();
            if (K0 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        tnaVar = null;
                        break;
                    } else {
                        if (K0 <= ((tna) arrayList.get(i3)).b) {
                            tnaVar = (tna) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
                if (tnaVar == null) {
                    tnaVar = (tna) a10.g(1, arrayList);
                }
                if (tnaVar != null) {
                    i2 = tnaVar.c;
                    byte b = 9;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    k91 k91Var = new k91(joaVarArr[0].q, i2, bundle);
                    k91Var.N = new v59(this, b);
                    this.y1.presentFragment(k91Var);
                }
            }
        }
        i2 = 0;
        byte b2 = 9;
        if (i != 9) {
        }
        k91 k91Var2 = new k91(joaVarArr[0].q, i2, bundle);
        k91Var2.N = new v59(this, b2);
        this.y1.presentFragment(k91Var2);
    }

    public boolean s() {
        return !(this instanceof mi5);
    }

    public final boolean s0() {
        sla slaVar = this.b0;
        if (slaVar != null && slaVar.h()) {
            return true;
        }
        vla vlaVar = this.c0;
        return vlaVar != null && vlaVar.f;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        vla vlaVar = this.c0;
        if (x1 != i) {
            if (vlaVar != null) {
                vlaVar.b.e(i, vlaVar.d.i(i));
                return;
            }
            return;
        }
        vlaVar.setReorderingAlbums(true);
        toa y1 = y1(i);
        soa soaVar = y1.c;
        pna R = R(y1.a);
        if (R == null) {
            return;
        }
        zla zlaVar = R.h;
        for (int i2 = 0; i2 < zlaVar.getChildCount(); i2++) {
            View childAt = zlaVar.getChildAt(i2);
            if (childAt instanceof yoa) {
                ((yoa) childAt).l(true, true);
            }
        }
        if (soaVar != null) {
            if (!soaVar.y) {
                soaVar.y = true;
            }
            this.N1 = soaVar.P();
        }
        L1(true);
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        TLRPC.ChatFull chatFull2 = this.g1;
        boolean z = chatFull2 != null && chatFull2.stories_pinned_available;
        this.g1 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.f1 == 0) {
                this.f1 = -j;
                int i = 0;
                while (true) {
                    joa[] joaVarArr = this.w1;
                    if (i >= joaVarArr.length) {
                        break;
                    }
                    if (joaVarArr[i].b[1].size() == 0) {
                        joa joaVar = joaVarArr[i];
                        joaVar.j[1] = this.g1.migrated_from_max_id;
                        joaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        rma rmaVar = this.L0;
        if (rmaVar != null) {
            rmaVar.setInitialTabId(n0() ? 9 : 8);
        }
        S1(true);
        E1(false);
    }

    public void setCommonGroupsCount(int i) {
        if (this.G == 0) {
            this.a1[6] = i;
        }
        S1(true);
        z();
    }

    public void setForwardRestrictedHint(gk5 gk5Var) {
        this.H1 = gk5Var;
    }

    public void setMergeDialogId(long j) {
        this.f1 = j;
    }

    public void setNewMediaCounts(int[] iArr) {
        int[] iArr2;
        int i = 0;
        while (true) {
            iArr2 = this.a1;
            if (i > 6 || iArr2[i] >= 0) {
                break;
            } else {
                i++;
            }
        }
        System.arraycopy(iArr, 0, iArr2, 0, 6);
        S1(true);
        z();
        if (iArr2[0] >= 0) {
            K0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.m2 = runnable;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.Q1 = i2;
        int i5 = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i5 >= pnaVarArr.length) {
                break;
            }
            pnaVarArr[i5].setTranslationY(this.Q1);
            i5++;
        }
        vl3 vl3Var = this.S0;
        if (vl3Var == null) {
            nma nmaVar = this.U0;
            if (nmaVar != null) {
                nmaVar.setTranslationY(pl.M(48.0f) + i2);
            }
        } else if (vl3Var != null) {
            vl3Var.setTranslationY(this.Q1);
        }
        this.R0 = i2;
        fm1 fm1Var = this.N0;
        fm1Var.setTranslationY((fm1Var.getTag() == null ? -pl.M(48.0f) : 0) + this.R0);
    }

    public void setPagesGlassEngine(f25 f25Var) {
        this.j2 = f25Var;
        sla slaVar = this.b0;
        if (slaVar != null) {
            slaVar.setGlassEngine(f25Var);
        }
        for (pna pnaVar : this.n0) {
            if (pnaVar != null) {
                pnaVar.h.setCaptureSectionsDecoratorAllowed(true);
                f25Var.b(pnaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            pna[] pnaVarArr = this.n0;
            if (pnaVarArr != null) {
                for (pna pnaVar : pnaVarArr) {
                    if (pnaVar != null) {
                        zla zlaVar = pnaVar.h;
                        int paddingLeft = zlaVar.getPaddingLeft();
                        zla zlaVar2 = pnaVar.h;
                        int i2 = zlaVar2.f3;
                        int paddingRight = zlaVar2.getPaddingRight();
                        zla zlaVar3 = pnaVar.h;
                        int U = U(w0());
                        zlaVar3.i3 = U;
                        zlaVar.setPadding(paddingLeft, i2, paddingRight, U);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.i2 != i) {
            this.i2 = i;
            invalidate();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setPinnedToTop(boolean z) {
        if (this.d == z) {
            return;
        }
        this.d = z;
        int i = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i >= pnaVarArr.length) {
                return;
            }
            I1(pnaVarArr[i], true);
            i++;
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        TLRPC.UserFull userFull2 = this.h1;
        boolean z = userFull2 != null && userFull2.stories_pinned_available;
        this.h1 = userFull;
        S1(true);
        if (userFull == null || z == userFull.stories_pinned_available) {
            return;
        }
        j1(8);
    }

    public void setVisibleHeight(int i) {
        this.S1 = i;
        int i2 = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i2 >= pnaVarArr.length) {
                break;
            }
            float f = (-(getMeasuredHeight() - Math.max(i, pl.M(pnaVarArr[i2].F == 8 ? 280.0f : 120.0f)))) / 2.0f;
            pnaVarArr[i2].w.setTranslationY(f);
            pnaVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        rla rlaVar = this.a0;
        if (rlaVar != null) {
            rlaVar.setVisibleHeight(i);
        }
        sla slaVar = this.b0;
        if (slaVar != null) {
            slaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        pna pnaVar;
        pna[] pnaVarArr = this.n0;
        if (pnaVarArr != null && (pnaVar = pnaVarArr[0]) != null) {
            boolean m0 = m0(pnaVar.F);
            int i = this.p1[m0 ? 1 : 0];
            if (i != T(m0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0(int i) {
        return i == 7 ? this.G1.Y() : (u0() || i == 0 || m0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t1(boolean z) {
        pna[] pnaVarArr;
        pna pnaVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            pnaVarArr = this.n0;
            if (i >= pnaVarArr.length) {
                pnaVar = null;
                break;
            }
            int i2 = pnaVarArr[i].F;
            if (i2 == 0 || m0(i2)) {
                break;
            } else {
                i++;
            }
        }
        pnaVar = pnaVarArr[i];
        if (pnaVar != null) {
            int i3 = pnaVar.F;
            this.s1 = i3;
            boolean m0 = m0(i3);
            int[] iArr = this.p1;
            int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
            this.t1 = T;
            if (T != iArr[m0 ? 1 : 0]) {
                if (this.n1 && m0(this.s1)) {
                    return;
                }
                pnaVar.n.setVisibility(0);
                boolean m02 = m0(this.s1);
                ona onaVar = pnaVar.n;
                if (m02) {
                    onaVar.setAdapter(B1(this.s1));
                } else {
                    onaVar.setAdapter(this.L);
                }
                ona onaVar2 = pnaVar.n;
                onaVar2.setPadding(onaVar2.getPaddingLeft(), V(this.s1), pnaVar.n.getPaddingRight(), U(w0()));
                pnaVar.r.x1(T);
                pnaVar.n.c0();
                pnaVar.r.O = new pma(this, pnaVar, objArr == true ? 1 : 0);
                pl.X3(pnaVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (pna pnaVar2 : pnaVarArr) {
                    if (pnaVar2.F == this.s1) {
                        pnaVar2.r.g1(this.s, this.w - pnaVar2.n.getPaddingTop());
                    }
                }
            }
        }
    }

    public boolean u0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void u1() {
        int i = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i >= pnaVarArr.length) {
                return;
            }
            int childCount = pnaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = pnaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof ty2) {
                    ImageReceiver photoImage = ((ty2) childAt).getPhotoImage();
                    if (i == 0) {
                        photoImage.u0 = true;
                        photoImage.w0(false);
                    } else {
                        photoImage.u0 = false;
                        photoImage.x0();
                    }
                }
            }
            i++;
        }
    }

    @Override // ptb
    public final void updateColors() {
        try {
            this.J1.a(e0(wtb.d6));
            ee0 ee0Var = this.G0;
            if (ee0Var != null) {
                ee0Var.a(e0(wtb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(wtb.y8));
            }
            G1();
            invalidate();
            for (pna pnaVar : this.n0) {
                if (pnaVar != null && pnaVar.M) {
                    pnaVar.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        toa y1 = y1(x1(getClosestTab()));
        soa soaVar = y1.c;
        if (soaVar != null && soaVar.s != null) {
            ArrayList P = soaVar.P();
            ArrayList arrayList = this.N1;
            boolean z2 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.N1 == null || z2) {
                    soaVar.s.C(P, true);
                }
            } else if (z2) {
                soaVar.s.C(this.N1, false);
                soaVar.f();
            }
        }
        this.N1 = null;
        vla vlaVar = this.c0;
        if (z) {
            vlaVar.setReorderingAlbums(false);
        } else {
            vlaVar.d(false, false);
        }
        pna R = R(y1.a);
        if (R != null) {
            zla zlaVar = R.h;
            for (int i = 0; i < zlaVar.getChildCount(); i++) {
                View childAt = zlaVar.getChildAt(i);
                if (childAt instanceof yoa) {
                    ((yoa) childAt).l(false, true);
                }
            }
        }
        if (soaVar == null || !soaVar.y) {
            return;
        }
        soaVar.y = false;
    }

    public final boolean w() {
        pna pnaVar;
        pna[] pnaVarArr = this.n0;
        if (pnaVarArr != null && (pnaVar = pnaVarArr[0]) != null && (!this.n1 || !m0(pnaVar.F))) {
            boolean m0 = m0(pnaVarArr[0].F);
            int i = this.p1[m0 ? 1 : 0];
            if (i != T(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public boolean w0() {
        return false;
    }

    public final void w1(MotionEvent motionEvent) {
        float f;
        float f2;
        float measuredWidth;
        VelocityTracker velocityTracker = this.E1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.V0);
            byte b = 1;
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.E1.getXVelocity();
                f2 = this.E1.getYVelocity();
                if (!this.A1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    f1(motionEvent, f < 0.0f);
                }
            }
            if (this.A1) {
                pna[] pnaVarArr = this.n0;
                float x = pnaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) pnaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new dja(this, b));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(pnaVarArr[0], (Property<pna, Float>) property, 0.0f), ObjectAnimator.ofFloat(pnaVarArr[1], (Property<pna, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(pnaVarArr[0], (Property<pna, Float>) property, 0.0f), ObjectAnimator.ofFloat(pnaVarArr[1], (Property<pna, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = pnaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(pnaVarArr[0], (Property<pna, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(pnaVarArr[1], (Property<pna, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(pnaVarArr[0], (Property<pna, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(pnaVarArr[1], (Property<pna, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(w2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (pl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(es7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new uma(this, b));
                this.i1.start();
                this.j1 = true;
                this.A1 = false;
                W0();
            } else {
                this.B1 = false;
                setHeaderEnabled(true);
                this.L0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.E1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.E1 = null;
            }
        }
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        rla rlaVar;
        cna cnaVar;
        sla slaVar;
        pna[] pnaVarArr = this.n0;
        int length = pnaVarArr.length;
        for (int i = 0; i < length; i++) {
            pna pnaVar = pnaVarArr[i];
            if (pnaVar != null && pnaVar.getVisibility() == 0) {
                if (pnaVar.P != null) {
                    RectF rectF2 = this.l2;
                    if (zoc.c(pnaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        pnaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (pnaVar.F == 14 && (slaVar = this.b0) != null && slaVar.getParent() == pnaVar) {
                    for (View view : slaVar.h.getViewPages()) {
                        if ((view instanceof lz8) && view.getVisibility() == 0) {
                            wa waVar = ((lz8) view).f;
                            sl0.a(waVar, canvas, rectF, waVar, viewGroup);
                        }
                    }
                } else {
                    mc9 currentListView = (pnaVar.F == 12 && (cnaVar = this.W) != null && cnaVar.getParent() == pnaVar) ? cnaVar.a.A0 : (pnaVar.F == 13 && (rlaVar = this.a0) != null && rlaVar.getParent() == pnaVar) ? rlaVar.getCurrentListView() : pnaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        sl0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        toa z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y() {
        uoa uoaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        pna R = R(0);
        if (R != null && R.getMeasuredHeight() > 0 && R.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(R.getMeasuredWidth(), R.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                ve4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                R.h.draw(new Canvas(bitmap2));
                View view = new View(R.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                R.addView(view);
                uoaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new c22(uoaVar, view, R, bitmap2, (byte) 5)).start();
                R.h.setAlpha(0.0f);
                R.h.animate().alpha(1.0f).setUpdateListener(new dja(R, (byte) 2)).setDuration(200L).start();
                moa moaVar = uoaVar.x1;
                int[] iArr = moaVar.c;
                arrayList = moaVar.n[0].a;
                joa[] joaVarArr = uoaVar.w1;
                joa joaVar = joaVarArr[0];
                int[] iArr2 = joaVar.f;
                iArr2[1] = 0;
                b = joaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                joaVar.h = false;
                long j = uoaVar.m1;
                uoaVar.z0(0, !vh3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                uoaVar.K0(false);
                uoaVar.G1.W();
                boolean B = vh3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    u87 u87Var = (u87) arrayList.get(i);
                    joa joaVar2 = joaVarArr[0];
                    byte b2 = joaVar2.q;
                    if (b2 == 0) {
                        joaVar2.a(u87Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (u87.S3(u87Var.k)) {
                            joaVarArr[0].a(u87Var, 0, false, B);
                        }
                    } else if (!u87.S3(u87Var.k)) {
                        joaVarArr[0].a(u87Var, 0, false, B);
                    }
                }
            }
        }
        uoaVar = this;
        moa moaVar2 = uoaVar.x1;
        int[] iArr3 = moaVar2.c;
        arrayList = moaVar2.n[0].a;
        joa[] joaVarArr2 = uoaVar.w1;
        joa joaVar3 = joaVarArr2[0];
        int[] iArr22 = joaVar3.f;
        iArr22[1] = 0;
        b = joaVar3.q;
        if (b != 0) {
        }
        joaVar3.h = false;
        long j2 = uoaVar.m1;
        uoaVar.z0(0, !vh3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        uoaVar.K0(false);
        uoaVar.G1.W();
        boolean B2 = vh3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final boolean y0() {
        if (q() && ((getClosestTab() == 8 || getClosestTab() == 13 || x0(getClosestTab())) && this.F1)) {
            return false;
        }
        sla slaVar = this.b0;
        if (slaVar != null && slaVar.h()) {
            return false;
        }
        vla vlaVar = this.c0;
        return ((vlaVar != null && vlaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final toa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.o2;
        toa toaVar = (toa) hashMap.get(valueOf);
        if (toaVar != null) {
            return toaVar;
        }
        toa toaVar2 = new toa(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), toaVar2);
        this.p2.put(Integer.valueOf(toaVar2.a), Integer.valueOf(i));
        return toaVar2;
    }

    public final void z() {
        rma rmaVar = this.L0;
        if (rmaVar.d(rmaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = rmaVar.getFirstTabId();
        rmaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        E1(false);
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        joa[] joaVarArr = this.w1;
        joaVarArr[i].a.clear();
        joaVarArr[i].b[0].clear();
        joaVarArr[i].b[1].clear();
        joa joaVar = joaVarArr[i];
        joaVar.j[0] = i2;
        joaVar.i[0] = false;
        joaVar.l = false;
        joaVar.m = i3;
        joaVar.n = (joaVar.e() - i3) - 1;
        joa joaVar2 = joaVarArr[i];
        if (joaVar2.n < 0) {
            joaVar2.n = 0;
        }
        joaVar2.k = i2;
        joaVar2.o = true;
        joaVar2.g = false;
        joaVar2.p++;
        pna R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            pna[] pnaVarArr = this.n0;
            if (i4 >= pnaVarArr.length) {
                return;
            }
            pna pnaVar = pnaVarArr[i4];
            if (pnaVar.F == i) {
                pnaVar.x.g1(Math.min(joaVarArr[i].e() - 1, joaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final toa z1(int i) {
        Integer num = (Integer) this.p2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (toa) this.o2.get(num);
    }

    public void N0(SparseArray sparseArray) {
    }

    public void O0() {
    }

    public void U0() {
    }

    public void V0(boolean z) {
    }

    public int g1(int i) {
        return i;
    }

    @Override // jh3
    public final void o(nh3 nh3Var) {
    }

    @Override // jh3
    public final void r() {
    }

    @Override // jh3
    public final void u(nh3 nh3Var) {
    }

    @Override // jh3
    public final void v(nh3 nh3Var) {
    }
}
