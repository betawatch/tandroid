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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class bqa extends FrameLayout implements evb, nt7, ih3, nd9 {
    public static final int[] v2 = {0, 1, 2, 4};
    public static final wh3 w2 = new wh3((byte) 3);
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
    public final vn4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final ee0 G0;
    public final roa G1;
    public final a H;
    public final ArrayList H0;
    public ok5 H1;
    public final nsa I;
    public final ArrayList I0;
    public final hvb I1;
    public final usa J;
    public final ArrayList J0;
    public final h35 J1;
    public final joa K;
    public final ArrayList K0;
    public final ofa K1;
    public final vpa L;
    public final zna L0;
    public boolean L1;
    public final ppa M;
    public final wna M0;
    public final co M1;
    public final opa N;
    public final em1 N0;
    public ArrayList N1;
    public final opa O;
    public AnimatorSet O0;
    public a69 O1;
    public final opa P;
    public final cma P0;
    public final qsa P1;
    public final kpa Q;
    public final ArrayList Q0;
    public int Q1;
    public final soa R;
    public float R0;
    public boolean R1;
    public final qoa S;
    public final ul3 S0;
    public int S1;
    public final ooa T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final mpa U;
    public final vna U0;
    public final SparseArray U1;
    public final npa V;
    public final int V0;
    public long V1;
    public final koa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final goa Y1;
    public nb9 Z0;
    public fdb Z1;
    public boolean a;
    public final zma a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final ana b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final dna c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final poa d0;
    public int d1;
    public int d2;
    public int e;
    public final ty5 e0;
    public boolean e1;
    public boolean e2;
    public int f;
    public final moa f0;
    public long f1;
    public int f2;
    public final ypa g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final xma h0;
    public TLRPC.UserFull h1;
    public int h2;
    public final ypa i0;
    public AnimatorSet i1;
    public int i2;
    public final yoa j0;
    public boolean j1;
    public n25 j2;
    public final yoa k0;
    public boolean k1;
    public float k2;
    public final yoa l0;
    public boolean l1;
    public final RectF l2;
    public final voa m0;
    public final long m1;
    public Runnable m2;
    public float n;
    public final xoa[] n0;
    public boolean n1;
    public int n2;
    public final s7 o0;
    public boolean o1;
    public final HashMap o2;
    public final s7 p0;
    public final int[] p1;
    public final HashMap p2;
    public final s7 q0;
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
    public final jna u1;
    public int u2;
    public final x89 v0;
    public float v1;
    public int w;
    public final s7 w0;
    public final qpa[] w1;
    public int x;
    public final s7 x0;
    public final tpa x1;
    public final Rect y;
    public final s7 y0;
    public final e y1;
    public final s7 z0;
    public int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v52 */
    /* JADX WARN: Type inference failed for: r15v21, types: [int] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v43 */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, android.view.ViewGroup, bqa, java.lang.Object, nt7] */
    /* JADX WARN: Type inference failed for: r1v1, types: [bqa] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewGroup, bqa] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, android.view.ViewGroup, ul3, xm] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.view.View, g3a, wna] */
    /* JADX WARN: Type inference failed for: r2v43, types: [hna, td9] */
    /* JADX WARN: Type inference failed for: r2v46, types: [androidx.recyclerview.widget.RecyclerView, hna] */
    /* JADX WARN: Type inference failed for: r4v23, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r53v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v41, types: [ad9] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [jm0] */
    /* JADX WARN: Type inference failed for: r8v22 */
    public bqa(Context context, long j, tpa tpaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, roa roaVar, int i4, hvb hvbVar, jm0 jm0Var) {
        super(context);
        float f;
        float f2;
        nsa nsaVar;
        boolean z;
        ?? r8;
        boolean z2;
        ?? r14;
        ?? r1;
        boolean z3;
        xoa xoaVar;
        fna fnaVar;
        dd9 dd9Var;
        s7 a;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        TL_bots.BotInfo botInfo;
        ?? r12 = this;
        Context context2 = context;
        TLRPC.ChatFull chatFull2 = chatFull;
        hvb hvbVar2 = hvbVar;
        r12.y = new Rect();
        r12.n0 = new xoa[2];
        r12.H0 = new ArrayList(10);
        r12.I0 = new ArrayList(10);
        r12.J0 = new ArrayList(10);
        r12.K0 = new ArrayList(10);
        r12.P0 = new cma(r12, (byte) 14);
        r12.Q0 = new ArrayList();
        r12.W0 = new Paint();
        r12.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        r12.n1 = false;
        r12.o1 = false;
        r12.p1 = new int[]{3, 3};
        r12.u1 = new jna(r12);
        r12.v1 = -5.0f;
        r12.w1 = new qpa[9];
        r12.M1 = new co((byte) 0);
        r12.U1 = new SparseArray();
        r12.X1 = -1;
        r12.Y1 = new goa(r12);
        r12.a2 = 0.0f;
        r12.i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        r12.l2 = new RectF();
        r12.n2 = -1;
        r12.o2 = new HashMap();
        r12.p2 = new HashMap();
        r12.s2 = true;
        h35 h35Var = new h35();
        r12.J1 = h35Var;
        h35Var.a(r12.e0(lvb.d6));
        jm0 jm0Var2 = jm0Var == null ? new jm0(h35Var, h35Var, h35Var) : jm0Var;
        r12.F = i4;
        r12.I1 = hvbVar2;
        vn4 vn4Var = new vn4(context2);
        r12.E = vn4Var;
        vn4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        r12.x1 = tpaVar;
        r12.G1 = roaVar;
        int[] iArr = tpaVar.c;
        long j2 = tpaVar.s;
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
            qpa[] qpaVarArr = r12.w1;
            if (i14 >= qpaVarArr.length) {
                break;
            }
            qpaVarArr[i14] = new qpa();
            r12.w1[i14].j[0] = uh3.B(r12.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            r12.w1[i14].j[1] = Integer.MAX_VALUE;
            r12.L(i14);
            if (r12.f1 != 0 && r12.g1 != null && r12.w1[i14].b[1].size() == 0) {
                qpa qpaVar = r12.w1[i14];
                qpaVar.j[1] = r12.g1.migrated_from_max_id;
                qpaVar.i[1] = false;
            }
            i14++;
        }
        r12.y1 = eVar;
        r12.H = eVar.getActionBar();
        r12.I = eVar.getSimpleActionBar();
        r12.p1[0] = r12.d1() <= 0 ? tla.o1 : r12.d1();
        r12.p1[1] = r12.d1() <= 0 ? tla.p1 : r12.d1();
        rt7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        ofa ofaVar = new ofa(notificationCenter, (nt7) r12);
        ofaVar.b(rt7.X);
        ofaVar.b(rt7.v);
        ofaVar.b(1);
        ofaVar.b(rt7.J);
        ofaVar.b(rt7.h2);
        ofaVar.b(rt7.i2);
        ofaVar.b(rt7.j2);
        ofaVar.b(rt7.C5);
        ofaVar.b(rt7.A5);
        ofaVar.b(rt7.i3);
        ofaVar.b(rt7.j3);
        ofaVar.b(rt7.r);
        ofaVar.b(rt7.J3);
        ofaVar.b(rt7.a4);
        ofaVar.b(rt7.h1);
        r12.K1 = ofaVar;
        for (int i15 = 0; i15 < 10; i15++) {
            if (i2 == 4) {
                una unaVar = new una(r12, context2);
                unaVar.U.c();
                r12.J0.add(unaVar);
            }
        }
        r12.V0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        r12.Y0 = false;
        r12.Z0 = null;
        wna wnaVar = r12.M0;
        if (wnaVar != null) {
            wnaVar.g(false);
        }
        r12.X0 = false;
        Drawable drawable = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
        r12.B0 = drawable;
        jwb.x(r12, drawable, lvb.b7, hvbVar2, PorterDuff.Mode.MULTIPLY);
        zna znaVar = r12.L0;
        int currentTabId = znaVar != null ? znaVar.getCurrentTabId() : i2;
        zna znaVar2 = new zna(r12, context2, r12.I1);
        int i16 = r12.b1;
        if (i16 != -1) {
            znaVar2.setInitialTabId(i16);
            r12.b1 = -1;
        }
        znaVar2.c0 = (short) 320;
        int i17 = lvb.wi;
        int i18 = lvb.vi;
        znaVar2.M = i17;
        znaVar2.N = i18;
        znaVar2.updateColors();
        znaVar2.setUseMinimalWidth(true);
        znaVar2.setDelegate(new boa(r12));
        r12.L0 = znaVar2;
        for (int i19 = 1; i19 >= 0; i19--) {
            r12.c1[i19].clear();
        }
        r12.d1 = 0;
        r12.Q0.clear();
        mpa mpaVar = r12.U;
        if (mpaVar != null) {
            mpaVar.x.clear();
        }
        if (r12 instanceof ui5) {
            f = 10.0f;
        } else {
            nsa nsaVar2 = r12.I;
            if (nsaVar2 != null) {
                tsa D = nsaVar2.D();
                a = D.a(0, R.drawable.outline_header_search);
                if (!r12.n0() && !r12.u0()) {
                    usa a2 = D.a(0, R.drawable.ic_ab_other);
                    r12.J = a2;
                    a2.setContentDescription(ag6.L0(2131754834));
                    a2.Y(false, false);
                }
                f = 10.0f;
            } else {
                r6 w = r12.H.w();
                w.addOnLayoutChangeListener(new aoa(r12));
                f = 10.0f;
                if (r12.m1 == r12.y1.getUserConfig().e() && (r12.y1 instanceof pq6) && r12.s()) {
                    r12.p0 = w.a(11, R.drawable.outline_header_search);
                }
                a = w.a(0, 0);
            }
            s7 K = a.M().K(new hoa(r12));
            r12.q0 = K;
            wna wnaVar2 = r12.M0;
            K.setSearchFieldHint(ag6.L0((wnaVar2 != null && wnaVar2.a() && r12.getSelectedTab() == 11) ? 2131745540 : 2131745508));
            K.setContentDescription(ag6.M0(2131745508, "Search"));
            if (r12.I != null) {
                ((usa) K).Y(false, false);
            } else {
                K.setTranslationY(pl.M(f));
                r12.setSearchItemVisibility(r12.w0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context2);
        r12.u0 = imageView;
        imageView.setContentDescription(ag6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(pl.M(f));
        imageView.setVisibility(4);
        if (r12.I != null || r12.n0() || r12.u0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            r12.H.addView(imageView, j0f.e(48, 56, 85));
            x89 x89Var = new x89(context2);
            r12.v0 = x89Var;
            x89Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            x89Var.e(R.raw.options_to_search, 24, 24);
            x89Var.getAnimatedDrawable().G *= 2.0f;
            x89Var.getAnimatedDrawable().h = true;
            jwb.s(x89Var, lvb.y8, hvbVar2, PorterDuff.Mode.SRC_IN);
            x89Var.setVisibility(8);
            r12.H.addView(x89Var, j0f.e(48, 56, 85));
        }
        imageView.setOnClickListener(new bma(r12, (byte) 0));
        usa usaVar = r12.J;
        if (usaVar != null) {
            usaVar.setOnClickListener(new bma(r12, (byte) 1));
        }
        s7 s7Var = r12.q0;
        if (s7Var != null && r12.I == null) {
            EditTextBoldCursor searchField = s7Var.getSearchField();
            int i20 = lvb.G6;
            jwb.X(searchField, i20, hvbVar2);
            jwb.D(searchField, lvb.Jj, hvbVar2);
            jwb.v(searchField, i20, hvbVar2);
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
        int i21 = lvb.y8;
        ee0Var.a(r12.e0(i21));
        int i22 = lvb.z8;
        jwb.R(imageView2, lvb.e0(r12.e0(i22), 1), null, jwb.M(i22), hvbVar2);
        imageView2.setContentDescription(ag6.M0(2131751998, "Close"));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(pl.M(54.0f), -1));
        r12.Q0.add(imageView2);
        imageView2.setOnClickListener(new bma(r12, (byte) 2));
        NumberTextView numberTextView = new NumberTextView(context2);
        r12.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(pl.o());
        numberTextView.setTextColor(r12.e0(i21));
        linearLayout.addView(numberTextView, j0f.m(1.0f, 0, -1, 18, 0, 0));
        r12.Q0.add(numberTextView);
        if (!uh3.B(r12.m1)) {
            if (!r12.w0()) {
                r12.x0 = r12.G(context2, rt7.m1, R.drawable.msg_message, ag6.L0(2131754873));
                r12.w0 = r12.G(context2, 100, R.drawable.msg_forward, ag6.L0(2131750539));
            }
            s7 G = r12.G(context2, rt7.n1, R.drawable.msg_pin, ag6.L0(2131746919));
            r12.y0 = G;
            G.setVisibility(8);
            s7 G2 = r12.G(context2, rt7.o1, R.drawable.msg_unpin, ag6.L0(2131743440));
            r12.z0 = G2;
            G2.setVisibility(8);
            r12.J1();
        }
        r12.o0 = r12.G(context2, 101, R.drawable.msg_delete, ag6.M0(2131751555, "Delete"));
        r12.K = new joa(r12, context2);
        r12.L = new vpa(r12, context2);
        r12.N = new opa(r12, context2, 1);
        r12.O = new opa(r12, context2, 2);
        r12.P = new opa(r12, context2, 4);
        r12.Q = new kpa(r12, context2, r12.y1.getCurrentAccount(), r12.y1.getResourceProvider());
        r12.R = new soa(r12, context2);
        r12.j0 = new yoa(r12, context2, 1);
        r12.k0 = new yoa(r12, context2, 4);
        r12.l0 = new yoa(r12, context2, 3);
        r12.m0 = new voa(r12, context2);
        r12.S = new qoa(r12, context2);
        r12.T = new ooa(r12, context2);
        r12.U = new mpa(r12, context2);
        r12.V = new npa(r12, context2);
        if (!r12.w0() && !r12.k0() && r12.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", r12.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            koa koaVar = new koa(r12, context2, r12.y1.getParentLayout(), bundle);
            r12.W = koaVar;
            long j4 = r12.m1;
            iw1 iw1Var = koaVar.a;
            iw1Var.s4 = j4;
            iw1Var.pb = true;
            koaVar.setClipToOutline(true);
            koaVar.setOutlineProvider(new loa());
        }
        poa poaVar = new poa(r12, context2);
        r12.d0 = poaVar;
        if (r12.G == 0) {
            poaVar.e = arrayList;
            poaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        r12.f0 = new moa(r12, context2);
        r12.e0 = new ty5(new noa(r12));
        r12.g0 = new ypa(r12, context2, false);
        r12.h0 = new xma(r12, context2);
        r12.i0 = new ypa(r12, context2, true);
        r12.M = new ppa(r12, context2);
        boolean o0 = r12.o0();
        e eVar2 = r12.y1;
        if (o0) {
            r12.a0 = new zma(r12, context2, eVar2, r12.m1);
        } else if ((eVar2 instanceof ProfileActivity) && (nsaVar = r12.I) != null) {
            qsa C = nsaVar.C(1592593678, ag6.L0(2131745618), null, null);
            r12.P1 = C;
            C.a(true, false);
            C.c(false, false);
        }
        if ((r12.y1 instanceof ProfileActivity) && r12.t0 == null && r12.P1 == null && r12.H != null) {
            TextView textView = new TextView(context2);
            r12.t0 = textView;
            textView.setText(ag6.L0(2131745618).toUpperCase());
            textView.setTypeface(pl.o());
            int i23 = lvb.Fi;
            jwb.X(textView, i23, hvbVar2);
            z = true;
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            jwb.R(textView, lvb.e0(lvb.p1(0.15f, r12.e0(i23)), 3), null, jwb.K(0.15f, i23), hvbVar2);
            textView.setPadding(pl.M(19.0f), 0, pl.M(19.0f), 0);
            r12.H.addView(textView, j0f.e(-2, 56, 85));
            textView.setOnClickListener(new bma(r12, (byte) 3));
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
            ana anaVar = new ana(r12, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) r12.y1).a(), hvbVar2, jm0Var3);
            hvbVar2 = hvbVar2;
            r12.b0 = anaVar;
            r12.K1();
            r12.c0 = new dna(r12, context2, r12.getStoriesController().A(r12.m1, z4), new cna(r12, context2, eVar, hvbVar2));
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
            xoa[] xoaVarArr = r12.n0;
            if (i24 >= xoaVarArr.length) {
                break;
            }
            if (i24 == 0 && (xoaVar = xoaVarArr[i24]) != null && (fnaVar = xoaVar.x) != null) {
                i26 = fnaVar.K0();
                if (i26 == r12.n0[i24].x.A() - r15 || (dd9Var = (dd9) r12.n0[i24].h.L(i26)) == null) {
                    i26 = -1;
                } else {
                    i25 = dd9Var.a.getTop();
                }
            }
            ena enaVar = new ena(r12, context2);
            r12.addView(enaVar, j0f.d(-1, -1.0f, 51, 0.0f, r12.M0(), 0.0f, 0.0f));
            if (i24 == r15) {
                enaVar.setTranslationX(pl.q.x);
            }
            r12.n0[i24] = enaVar;
            enaVar.O = hvbVar2;
            fna fnaVar2 = new fna(r12, enaVar);
            enaVar.x = fnaVar2;
            fnaVar2.O = new gna(r12, enaVar);
            r12.n0[i24].d = new yd3();
            int i27 = i25;
            r12.n0[i24].d.n(280L);
            r12.n0[i24].d.o(j63.h);
            xoa xoaVar2 = r12.n0[i24];
            xoaVar2.d.m = false;
            context2 = context;
            xoaVar2.h = new hna(r12, context, hvbVar2, enaVar, fnaVar2);
            r12.n0[i24].h.setFastScrollEnabled(r15);
            r12.n0[i24].h.setScrollingTouchSlop(r15);
            r12.n0[i24].h.setPinnedSectionOffsetY(-pl.M(f2));
            r12.n0[i24].h.setPadding(0, pl.M(54.0f), 0, 0);
            r12.n0[i24].h.setItemAnimator(null);
            r12.n0[i24].h.setClipToPadding(false);
            r12.n0[i24].h.setSectionsType(2);
            r12.n0[i24].h.setLayoutManager(fnaVar2);
            xoa xoaVar3 = r12.n0[i24];
            int i28 = i24;
            xoaVar3.addView(xoaVar3.h, j0f.c(-1.0f, -1));
            r12.n0[i28].n = new woa(context2);
            xoa xoaVar4 = r12.n0[i28];
            woa woaVar = xoaVar4.n;
            ina inaVar = new ina(r12);
            xoaVar4.r = inaVar;
            woaVar.setLayoutManager(inaVar);
            xoa xoaVar5 = r12.n0[i28];
            xoaVar5.addView(xoaVar5.n, j0f.c(-1.0f, -1));
            r12.n0[i28].n.setVisibility(8);
            r12.n0[i28].n.i(new kna(enaVar));
            r12.n0[i28].h.i(new lna(r12, enaVar));
            long j5 = j3;
            int i29 = i26;
            r12.n0[i28].h.setOnItemClickListener(new qp1(r12, enaVar, context2, j5, hvbVar, (byte) 1));
            r12.n0[i28].h.setOnScrollListener(new ona(r12, enaVar, fnaVar2));
            r12.n0[i28].h.setOnItemLongClickListener(new pna(r12, enaVar));
            if (i28 == 0 && i29 != -1) {
                fnaVar2.g1(i29, i27);
            }
            xoa xoaVar6 = r12.n0[i28];
            xoaVar6.y = new qna(context2, xoaVar6.h);
            r12.n0[i28].y.setVisibility(8);
            xoa xoaVar7 = r12.n0[i28];
            hna hnaVar = xoaVar7.h;
            qna qnaVar = xoaVar7.y;
            FrameLayout.LayoutParams c = j0f.c(-1.0f, -1);
            k66 k66Var = hnaVar.c1;
            if (k66Var == null) {
                k66Var = new k66((byte) 17, hnaVar.getContext(), hnaVar);
                hnaVar.c1 = k66Var;
            }
            k66Var.addView(qnaVar, c);
            r12.n0[i28].s = new rna(r12, context2, enaVar);
            rna rnaVar = r12.n0[i28].s;
            rnaVar.x = false;
            rnaVar.setClipToOutline(true);
            r12.n0[i28].s.setOutlineProvider(new sna());
            if (i28 != 0) {
                r12.n0[i28].setVisibility(8);
            }
            xoa xoaVar8 = r12.n0[i28];
            xoaVar8.w = new tna(r12, context2, xoaVar8.s);
            r12.n0[i28].w.d(8, false);
            r12.n0[i28].w.setAnimateLayoutChange(true);
            xoa xoaVar9 = r12.n0[i28];
            xoaVar9.addView(xoaVar9.w, j0f.c(-1.0f, -1));
            r12.n0[i28].w.setOnTouchListener(new d12((byte) 25));
            r12.n0[i28].w.e(true, false);
            r12.n0[i28].w.d.setText(ag6.M0(2131747845, "NoResult"));
            r12.n0[i28].w.f.setVisibility(8);
            r12.n0[i28].w.e.setText(ag6.L0(2131745479));
            r12.n0[i28].w.f.setVisibility(8);
            xoa xoaVar10 = r12.n0[i28];
            xoaVar10.w.addView(xoaVar10.s, j0f.d(-1, -1.0f, rt7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            xoa xoaVar11 = r12.n0[i28];
            xoaVar11.h.setEmptyView(xoaVar11.w);
            r12.n0[i28].h.v1(0, true);
            xoa[] xoaVarArr2 = r12.n0;
            xoa xoaVar12 = xoaVarArr2[i28];
            xoaVar12.E = new p07(xoaVar12.h, xoaVarArr2[i28].x);
            i24 = i28 + 1;
            hvbVar2 = hvbVar;
            i26 = i29;
            i25 = i27;
            r15 = 1;
            j3 = j;
        }
        dna dnaVar = r12.c0;
        if (dnaVar != null) {
            r12.addView(dnaVar, j0f.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        em1 em1Var = new em1(context2);
        r12.N0 = em1Var;
        em1Var.h0((int) (System.currentTimeMillis() / 1000), false, false);
        em1Var.setAlpha(0.0f);
        int i30 = lvb.nd;
        int i31 = lvb.be;
        em1Var.U0 = i30;
        em1Var.V0 = i31;
        em1Var.setTranslationY(-pl.M(48.0f));
        r12.addView(em1Var, j0f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (xoa xoaVar13 : r12.n0) {
            ?? fastScroll = xoaVar13.h.getFastScroll();
            if (fastScroll != 0) {
                fastScroll.a(r8, r12.I != null ? x1e.l(hvbVar) : x1e.n(hvbVar));
            }
        }
        if (r12.I()) {
            r14 = 0;
            r1 = r12;
        } else {
            mm0 l = r12.I != null ? x1e.l(hvbVar) : x1e.n(hvbVar);
            ?? ul3Var = new ul3(context2);
            r12.S0 = ul3Var;
            int M = pl.M(11.0f);
            int i32 = y2;
            ul3Var.setPadding(M, i32, pl.M(11.0f), i32);
            hm0 b = r8.b(ul3Var, l);
            b.s(pl.M(24.0f));
            b.r(pl.M(7.0f));
            ul3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context2);
            r12.T0 = frameLayout;
            ul3Var.addView(frameLayout);
            ul3Var.j(frameLayout, true, false);
            ul3Var.setOnAnimatedHeightChangedListener(new cma(r12, (byte) 0));
            vna vnaVar = new vna(r12, context2, eVar, this, hvbVar);
            r12.U0 = vnaVar;
            frameLayout.addView(vnaVar);
            ul3Var.setCallFragmentContextView(vnaVar);
            r12.addView(ul3Var, j0f.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            vnaVar.setDelegate(new dma(r12));
            hm0 b2 = r8.b(r12.L0, l);
            xq8.r(b2, pl.M(18.0f), 6.666f);
            r12.L0.setPadding(0, pl.M(7.0f), 0, pl.M(7.0f));
            r12.L0.setClipToPadding(false);
            r12.L0.setBackground(null);
            r12.L0.setBlurredBackground(b2);
            r12.L0.setOpen(false);
            r12.addView(r12.L0, j0f.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context3 = r12.getContext();
            e eVar4 = r12.y1;
            ?? wnaVar3 = new wna(r12, context3, eVar4, eVar4.getCurrentAccount(), r12.k0() ? 0L : r12.m1, hvbVar);
            ?? r13 = r12;
            r13.M0 = wnaVar3;
            wnaVar3.d(r8, l);
            wnaVar3.setShown(0.0f);
            r13.addView(wnaVar3, j0f.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (r13.I == null) {
                hm0 b3 = r8.b(r13.E0, l);
                xq8.r(b3, pl.M(18.0f), 6.666f);
                r13.E0.setBackground(b3);
                z3 = false;
                r13.E0.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                r13.addView(r13.E0, j0f.e(-1, 50, 51));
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
        dna dnaVar2 = r1.c0;
        if (dnaVar2 == null || i3 <= 0) {
            return;
        }
        dnaVar2.setInitialTabId(i3);
    }

    public static ki H(int i, long j, hvb hvbVar, Context context) {
        ki kiVar = new ki(context, hvbVar);
        ImageView imageView = (ImageView) kiVar.d;
        TextView textView = (TextView) kiVar.c;
        if (i == 0) {
            if (uh3.B(j)) {
                textView.setText(ag6.M0(2131747874, null));
                return kiVar;
            }
            textView.setText(ag6.M0(2131747876, null));
            return kiVar;
        }
        if (i == 1) {
            if (uh3.B(j)) {
                textView.setText(ag6.M0(2131747835, null));
                return kiVar;
            }
            textView.setText(ag6.M0(2131747836, null));
            return kiVar;
        }
        if (i == 2) {
            if (uh3.B(j)) {
                textView.setText(ag6.M0(2131747830, null));
                return kiVar;
            }
            textView.setText(ag6.M0(2131747831, null));
            return kiVar;
        }
        if (i == 3) {
            if (uh3.B(j)) {
                textView.setText(ag6.M0(2131747832, null));
                return kiVar;
            }
            textView.setText(ag6.M0(2131747833, null));
            return kiVar;
        }
        if (i == 4) {
            if (uh3.B(j)) {
                textView.setText(ag6.M0(2131747837, null));
                return kiVar;
            }
            textView.setText(ag6.M0(2131747838, null));
            return kiVar;
        }
        if (i == 5) {
            if (uh3.B(j)) {
                textView.setText(ag6.M0(2131747834, null));
                return kiVar;
            }
            textView.setText(ag6.M0(2131747886, null));
            return kiVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(ag6.M0(2131747884, null));
            return kiVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return kiVar;
    }

    public static int S(View view) {
        if (view instanceof fqa) {
            return ((fqa) view).getMessageId();
        }
        if (view instanceof vla) {
            return ((vla) view).getMessage().f1();
        }
        if (view instanceof qla) {
            return ((qla) view).getMessage().f1();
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
        if (ne2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    private ypa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public mdb getStoriesController() {
        return kh7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(xoa xoaVar, qpa[] qpaVarArr, boolean z) {
        r3a r3aVar;
        if (!z) {
            if (xoaVar.G == null || (r3aVar = xoaVar.H) == null) {
                return;
            }
            pl.r(r3aVar);
            xoaVar.H.run();
            xoaVar.H = null;
            xoaVar.G = null;
            return;
        }
        if (tla.q1 <= 0 || xoaVar.G != null || xoaVar.I || xoaVar.h.getFastScroll() == null || !xoaVar.h.getFastScroll().b0 || xoaVar.h.getFastScroll().getVisibility() != 0 || qpaVarArr[0].e() < 50) {
            return;
        }
        int i = tla.q1;
        int i2 = i - 1;
        if (i != i2) {
            tla.q1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", tla.q1).apply();
        }
        xoaVar.I = true;
        Context context = xoaVar.getContext();
        yx8 yx8Var = new yx8(context, (byte) 7);
        TextView textView = new TextView(context);
        tg4.v(14.0f, 2131745080, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = lvb.gg;
        jwb.X(textView, i3, null);
        int M = pl.M(6.0f);
        int i4 = lvb.hg;
        ShapeDrawable b0 = lvb.b0(M, lvb.w0(null, i4, false));
        fwb M2 = jwb.M(i4);
        yx8Var.setBackground(b0);
        jwb.j(yx8Var, b0, M2, null, null);
        yx8Var.addView(textView, j0f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        zla zlaVar = new zla(context);
        zlaVar.a = new Random();
        Paint paint = new Paint(1);
        zlaVar.b = paint;
        Paint paint2 = new Paint(1);
        zlaVar.c = paint2;
        zlaVar.f = 1.0f;
        zlaVar.h = 0.0f;
        paint.setColor(mo2.o(lvb.w0(null, i3, false), 76));
        paint2.setColor(lvb.w0(null, i3, false));
        Paint paint3 = new Paint();
        zlaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, pl.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        zlaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        yx8Var.addView(zlaVar, j0f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        xoaVar.G = yx8Var;
        xoaVar.addView(yx8Var, j0f.c(-2.0f, -2));
        xoaVar.G.setAlpha(0.0f);
        xoaVar.G.setScaleX(0.8f);
        xoaVar.G.setScaleY(0.8f);
        xoaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        xoaVar.invalidate();
        r3a r3aVar2 = new r3a((Object) xoaVar, (Object) yx8Var, (byte) 18);
        xoaVar.H = r3aVar2;
        pl.f3(r3aVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        nsa nsaVar = this.I;
        if (nsaVar != null) {
            nsaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(woa woaVar) {
        if (!this.e2 || woaVar == null) {
            return;
        }
        woaVar.j3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) woaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.g2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.h2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.h2;
            woaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        qsa qsaVar = this.P1;
        if (qsaVar != null) {
            qsaVar.c(z, true);
            return;
        }
        TextView textView = this.t0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new mma(this, z, b)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSearchItemVisibility(int i) {
        s7 s7Var = this.q0;
        if (s7Var == null) {
            return;
        }
        if (this.I != null) {
            C(true, true);
        } else {
            s7Var.setVisibility(i);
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
    public final void A(xoa xoaVar, td9 td9Var, g96 g96Var) {
        int i;
        byte b;
        boolean[] zArr;
        ue9 L;
        hna hnaVar;
        fdb fdbVar;
        if (this.r1 || this.O1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (td9Var.getFastScroll() == null || !td9Var.getFastScroll().n || currentTimeMillis - xoaVar.a >= 300) {
            xoaVar.a = currentTimeMillis;
            if (this.Y0 && this.X0 && xoaVar.F != 11) {
                return;
            }
            byte b2 = 7;
            if (xoaVar.F != 7) {
                int K0 = g96Var.K0();
                int abs = K0 == -1 ? 0 : Math.abs(g96Var.M0() - K0) + 1;
                int b3 = td9Var.getAdapter() == null ? 0 : td9Var.getAdapter().b();
                int i2 = xoaVar.F;
                int[] iArr = this.p1;
                qpa[] qpaVarArr = this.w1;
                if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 4) {
                    b3 = qpaVarArr[i2].d() + qpaVarArr[i2].a.size();
                    qpa qpaVar = qpaVarArr[i2];
                    if (qpaVar.h && qpaVar.e.size() > 2 && xoaVar.F == 0 && qpaVarArr[i2].a.size() != 0) {
                        float f = i2 == 0 ? iArr[0] : 1;
                        int measuredHeight = (int) ((td9Var.getMeasuredHeight() / (td9Var.getMeasuredWidth() / f)) * f * 1.5f);
                        if (measuredHeight < 100) {
                            measuredHeight = 100;
                        }
                        if (measuredHeight < ((bpa) qpaVarArr[i2].e.get(1)).b) {
                            measuredHeight = ((bpa) qpaVarArr[i2].e.get(1)).b;
                        }
                        if ((K0 > b3 && K0 - b3 > measuredHeight) || ((i = K0 + abs) < qpaVarArr[i2].m && qpaVarArr[0].m - i > measuredHeight)) {
                            a69 a69Var = new a69(this, i2, td9Var, b2);
                            this.O1 = a69Var;
                            pl.e3(a69Var);
                            return;
                        }
                    }
                }
                int i3 = xoaVar.F;
                if (i3 != 7) {
                    boolean m0 = m0(i3);
                    int i4 = xoaVar.F;
                    if (m0) {
                        ypa A1 = A1(i4);
                        if (A1 == null || (fdbVar = A1.s) == null || K0 + abs <= fdbVar.i() - iArr[1]) {
                            return;
                        }
                        A1.Q();
                        return;
                    }
                    byte b4 = 6;
                    if (i4 == 6) {
                        if (abs > 0) {
                            qoa qoaVar = this.S;
                            boolean z = qoaVar.h;
                            ArrayList arrayList = qoaVar.d;
                            if (z || qoaVar.e || arrayList.isEmpty() || K0 + abs < b3 - 5) {
                                return;
                            }
                            qoaVar.E(((TLRPC.Chat) a10.g(1, arrayList)).id);
                            return;
                        }
                        return;
                    }
                    e eVar = this.y1;
                    if (i4 == 11) {
                        int i5 = 0;
                        int i6 = -1;
                        while (true) {
                            int childCount = xoaVar.h.getChildCount();
                            hnaVar = xoaVar.h;
                            if (i5 >= childCount) {
                                break;
                            }
                            View childAt = hnaVar.getChildAt(i5);
                            xoaVar.h.getClass();
                            i6 = Math.max(RecyclerView.S(childAt), i6);
                            i5++;
                        }
                        yd9 adapter = hnaVar.getAdapter();
                        npa npaVar = this.V;
                        int i7 = i6 + 1;
                        if (adapter != npaVar) {
                            if (i7 >= eVar.getMessagesController().F1().i.size()) {
                                eVar.getMessagesController().F1().g(false);
                                return;
                            }
                            return;
                        } else {
                            if (i7 < npaVar.h.size() + npaVar.e.size() || npaVar.s || npaVar.r) {
                                return;
                            }
                            npaVar.r = true;
                            npaVar.F();
                            return;
                        }
                    }
                    if (i4 == 10 || i4 == 12 || i4 == 13 || i4 == 14) {
                        return;
                    }
                    int i8 = i4 == 0 ? 3 : i4 == 5 ? 10 : 6;
                    int i9 = i4 == 15 ? 8 : i4;
                    if (abs + K0 > b3 - i8 || qpaVarArr[i9].o) {
                        qpa qpaVar2 = qpaVarArr[i9];
                        if (!qpaVar2.g) {
                            if (i4 == 0) {
                                byte b5 = qpaVarArr[0].q;
                                if (b5 != 1) {
                                    if (b5 != 2) {
                                        b = 0;
                                        zArr = qpaVar2.i;
                                        if (zArr[0]) {
                                            qpaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.m1, 50, qpaVarArr[i9].j[0], 0, b, this.G, 1, eVar.getClassGuid(), qpaVarArr[i9].p, null, null);
                                        } else if (this.f1 != 0 && !zArr[1]) {
                                            qpaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.f1, 50, qpaVarArr[i9].j[1], 0, b, this.G, 1, eVar.getClassGuid(), qpaVarArr[i9].p, null, null);
                                        }
                                    }
                                    b = b2;
                                    zArr = qpaVar2.i;
                                    if (zArr[0]) {
                                    }
                                }
                                b = b4;
                                zArr = qpaVar2.i;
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
                                zArr = qpaVar2.i;
                                if (zArr[0]) {
                                }
                            }
                        }
                    }
                    int i10 = qpaVarArr[i9].m;
                    if (i9 == 0) {
                        i10 = this.K.L(0);
                    }
                    if (K0 - i10 < i8 + 1) {
                        qpa qpaVar3 = qpaVarArr[i9];
                        if (!qpaVar3.g && !qpaVar3.l && !qpaVar3.o) {
                            L0(xoaVar.F);
                        }
                    }
                    xoa xoaVar2 = this.n0[0];
                    if (xoaVar2.h == td9Var) {
                        int i11 = xoaVar2.F;
                        if ((i11 != 0 && i11 != 5) || K0 == -1 || (L = td9Var.L(K0)) == null) {
                            return;
                        }
                        int i12 = L.f;
                        if (i12 == 0 || i12 == 12) {
                            View view = L.a;
                            boolean z2 = view instanceof gqa;
                            em1 em1Var = this.N0;
                            if (!z2) {
                                if (view instanceof sy2) {
                                    em1Var.h0(((sy2) view).getDate(), false, true);
                                }
                            } else {
                                gqa gqaVar = (gqa) view;
                                e97 e97Var = gqaVar.e <= 0 ? null : gqaVar.b[0];
                                if (e97Var != null) {
                                    em1Var.h0(e97Var.k.date, false, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final /* synthetic */ void A0(String str) {
        getStoriesController().q(this.m1, str, new sma(this, (byte) 0));
    }

    public final ypa A1(int i) {
        aqa z1;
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
        zma zmaVar;
        float f;
        float f2;
        xoa[] xoaVarArr = this.n0;
        int i = xoaVarArr[0].F;
        if (i == 13 && (zmaVar = this.a0) != null) {
            View currentView = zmaVar.n.getCurrentView();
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
                                        f = tg4.y(2.0f, f3, 1.0f, 1.0f);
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
                        xoaVarArr[0].h.M0(false);
                        xoaVarArr[0].h.cancelLongPress();
                        xoaVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - xoaVarArr[0].getX());
                        int y3 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - xoaVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y3 - xoaVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < xoaVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = xoaVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                xoaVarArr[0].h.getClass();
                                this.s = RecyclerView.T(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.Y() && this.s == -1) {
                            this.s = (int) (((this.p1[m0(xoaVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / xoaVarArr[0].h.getMeasuredWidth(), 0.0f))) + xoaVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - xoaVarArr[0].getY() > this.f2) {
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
                            max = Math.max(0.0f, Math.min(1.0f, z4 ? tg4.y(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            yd9 A1 = m0(this.s1) ? A1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (xoaVarArr[0].h.getMeasuredWidth() - ((int) (xoaVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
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
                        xoaVarArr[0].h.invalidate();
                        xoa xoaVar = xoaVarArr[0];
                        if (xoaVar.G != null) {
                            xoaVar.invalidate();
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

    public final void B0(TL_stories.StoryItem storyItem, gdb gdbVar) {
        getStoriesController().b(gdbVar.a, this.m1, storyItem);
        pl.f3(new r3a((Object) this, (Object) gdbVar, (byte) 20), 100L);
    }

    public final ypa B1(int i) {
        aqa z1;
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
            s7 s7Var = this.q0;
            if (s7Var != null) {
                ((usa) s7Var).Y(z4 && s() && (t0(closestTab) || (closestTab == 11 && k0())), z);
            }
            usa usaVar = this.J;
            if (usaVar != null) {
                if (z4 && s() && !n0() && h0(closestTab)) {
                    z3 = true;
                }
                usaVar.Y(z3, z2);
            }
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new xx9(this, storyItem, (byte) 7));
    }

    public final int C1(yd9 yd9Var) {
        if (yd9Var == this.f0) {
            return 8;
        }
        if (yd9Var == this.h0) {
            return 9;
        }
        for (aqa aqaVar : this.o2.values()) {
            if (aqaVar.c == yd9Var) {
                return aqaVar.a;
            }
        }
        return -1;
    }

    public final void D() {
        float abs;
        float measuredWidth;
        xoa[] xoaVarArr = this.n0;
        xoa xoaVar = xoaVarArr[0];
        if (xoaVar == null || xoaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        dna dnaVar = this.c0;
        if (dnaVar != null) {
            char c = (!m0(xoaVar.F) || xoaVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (xoaVarArr[1].getVisibility() == 0 ? (!m0(xoaVarArr[1].F) || xoaVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = xoaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                dnaVar.setTranslationX(measuredWidth);
            } else {
                dnaVar.setTranslationX(xoaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(dnaVar.getTranslationX()) / dnaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < xoaVarArr.length; i++) {
                if (xoaVarArr[i].getVisibility() == 0) {
                    hna hnaVar = xoaVarArr[i].h;
                    View childAt = hnaVar.getChildCount() == 0 ? null : hnaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (xoaVarArr[i].getTranslationX() / xoaVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.S(childAt)) == 0 ? childAt.getY() - hnaVar.getPaddingTop() : hnaVar.getChildCount() == 0 ? 0.0f : -pl.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / pl.O(48.0f)));
            float T1 = pl.T1(0.9f, 1.0f, l);
            dnaVar.setAlpha(l);
            dnaVar.setScaleX(T1);
            dnaVar.setScaleY(T1);
            dnaVar.setTranslationY(this.Q1 + f2);
            f = abs;
        }
        ul3 ul3Var = this.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(this.Q1);
        }
        if (this.a2 != f) {
            this.a2 = f;
            invalidate();
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, ny5 ny5Var, gdb gdbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(gdbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(gdbVar.a, j, storyItem);
            a0 = ag6.a0(null, null, 2131744329, gdbVar.b);
        } else {
            mdb storiesController = getStoriesController();
            int i = gdbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = ag6.a0(null, null, 2131744089, gdbVar.b);
        }
        c41.b0(this.y1).Q(R.raw.contact_check, 36, pl.U2(a0)).j();
        ny5Var.v();
    }

    public final int D1(yd9 yd9Var) {
        if (yd9Var == this.g0) {
            return 8;
        }
        if (yd9Var == this.i0) {
            return 9;
        }
        for (aqa aqaVar : this.o2.values()) {
            if (aqaVar.d == yd9Var) {
                return aqaVar.a;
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
        xoa[] xoaVarArr = this.n0;
        if (!z) {
            if (Math.abs(xoaVarArr[1].getTranslationX()) < 1.0f) {
                xoaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                xoaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            X0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(xoaVarArr[0].getTranslationX()) < 1.0f) {
            xoaVarArr[0].setTranslationX(0.0f);
            xoaVarArr[1].setTranslationX(xoaVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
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
        xoa[] xoaVarArr;
        xoa[] xoaVarArr2;
        s7 s7Var;
        me9 me9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        me9 me9Var2;
        int i;
        byte b;
        int i2;
        boolean z5;
        me9 me9Var3;
        int i3;
        int i4;
        boolean z6;
        me9 me9Var4;
        ana anaVar = this.b0;
        if (anaVar != null) {
            anaVar.j();
        }
        int i5 = 0;
        while (true) {
            xoaVarArr = this.n0;
            if (i5 >= xoaVarArr.length) {
                break;
            }
            xoaVarArr[i5].h.G0();
            i5++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xoaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = pl.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        yd9 adapter = xoaVarArr[z ? 1 : 0].h.getAdapter();
        yd9 yd9Var = this.f0;
        ty5 ty5Var = this.e0;
        if (adapter == yd9Var) {
            ty5Var.h(null);
        }
        boolean z7 = this.Y0;
        nsa nsaVar = this.I;
        roa roaVar = this.G1;
        a aVar = this.H;
        kpa kpaVar = this.Q;
        s7 s7Var2 = this.q0;
        int i6 = 100;
        if (z7 && this.X0) {
            xoa xoaVar = xoaVarArr[z ? 1 : 0];
            if (xoaVar.f == null) {
                xoaVar.f = new me9();
            }
            xoa xoaVar2 = xoaVarArr[z ? 1 : 0];
            me9 me9Var5 = xoaVar2.f;
            npa npaVar = this.V;
            voa voaVar = this.m0;
            yoa yoaVar = this.k0;
            yoa yoaVar2 = this.l0;
            yoa yoaVar3 = this.j0;
            if (z) {
                int i7 = xoaVar2.F;
                if (i7 != 0) {
                    me9Var4 = me9Var5;
                    if (i7 != 2 && i7 != 5 && i7 != 6 && (i7 != 7 || roaVar.Y())) {
                        String obj = s7Var2 != null ? s7Var2.getSearchField().getText().toString() : "";
                        int i8 = xoaVarArr[z ? 1 : 0].F;
                        if (i8 == 1) {
                            if (yoaVar3 != null) {
                                yoaVar3.G(obj, false);
                                if (adapter != yoaVar3) {
                                    h1(adapter);
                                    xoaVarArr[z ? 1 : 0].h.setAdapter(yoaVar3);
                                }
                            }
                        } else if (i8 == 3) {
                            if (yoaVar2 != null) {
                                yoaVar2.G(obj, false);
                                if (adapter != yoaVar2) {
                                    h1(adapter);
                                    xoaVarArr[z ? 1 : 0].h.setAdapter(yoaVar2);
                                }
                            }
                        } else if (i8 == 4) {
                            if (yoaVar != null) {
                                yoaVar.G(obj, false);
                                if (adapter != yoaVar) {
                                    h1(adapter);
                                    xoaVarArr[z ? 1 : 0].h.setAdapter(yoaVar);
                                }
                            }
                        } else if (i8 == 7) {
                            if (voaVar != null) {
                                voaVar.F(obj, false);
                                if (adapter != voaVar) {
                                    h1(adapter);
                                    xoaVarArr[z ? 1 : 0].h.setAdapter(voaVar);
                                }
                            }
                        } else if (i8 == 11) {
                            if (npaVar != null) {
                                npaVar.E(this.Z0, obj);
                                if (adapter != npaVar) {
                                    h1(adapter);
                                    xoaVarArr[z ? 1 : 0].h.setAdapter(npaVar);
                                }
                            }
                        } else if (i8 == 15 && kpaVar != null && adapter != kpaVar) {
                            h1(adapter);
                            hna hnaVar = xoaVarArr[z ? 1 : 0].h;
                            kpaVar.r = hnaVar;
                            hnaVar.setAdapter(kpaVar);
                        }
                    }
                }
                this.Y0 = false;
                wna wnaVar = this.M0;
                if (wnaVar != null) {
                    wnaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            me9Var4 = me9Var5;
            if (xoaVar2.h != null) {
                int i9 = xoaVar2.F;
                if (i9 == 1) {
                    if (adapter != yoaVar3) {
                        h1(adapter);
                        xoaVarArr[z ? 1 : 0].h.setAdapter(yoaVar3);
                    }
                    yoaVar3.f();
                } else if (i9 == 3) {
                    if (adapter != yoaVar2) {
                        h1(adapter);
                        xoaVarArr[z ? 1 : 0].h.setAdapter(yoaVar2);
                    }
                    yoaVar2.f();
                } else if (i9 == 4) {
                    if (adapter != yoaVar) {
                        h1(adapter);
                        xoaVarArr[z ? 1 : 0].h.setAdapter(yoaVar);
                    }
                    yoaVar.f();
                } else if (i9 == 7) {
                    if (adapter != voaVar) {
                        h1(adapter);
                        xoaVarArr[z ? 1 : 0].h.setAdapter(voaVar);
                    }
                    voaVar.f();
                } else if (i9 == 11) {
                    if (adapter != npaVar) {
                        h1(adapter);
                        xoaVarArr[z ? 1 : 0].h.setAdapter(npaVar);
                    }
                    npaVar.f();
                }
            }
            xoaVarArr2 = xoaVarArr;
            s7Var = s7Var2;
            me9Var3 = me9Var4;
            b = 4;
            z4 = false;
            z5 = false;
            i2 = 8;
        } else {
            xoa xoaVar3 = xoaVarArr[z ? 1 : 0];
            if (xoaVar3.e == null) {
                xoaVar3.e = new me9();
            }
            xoa xoaVar4 = xoaVarArr[z ? 1 : 0];
            me9 me9Var6 = xoaVar4.e;
            xoaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i10 = xoaVarArr[z ? 1 : 0].F;
            if (i10 == 8 || x0(i10)) {
                layoutParams.topMargin = pl.M(M0());
            }
            hna hnaVar2 = xoaVarArr[z ? 1 : 0].h;
            int paddingLeft = hnaVar2.getPaddingLeft();
            xoa xoaVar5 = xoaVarArr[z ? 1 : 0];
            xoaVarArr2 = xoaVarArr;
            hna hnaVar3 = xoaVar5.h;
            int V = V(xoaVar5.F);
            hnaVar3.h3 = V;
            int paddingRight = xoaVarArr2[z ? 1 : 0].h.getPaddingRight();
            hna hnaVar4 = xoaVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            hnaVar4.i3 = U;
            hnaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i11 = xoaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            yd9 yd9Var2 = this.N;
            qoa qoaVar = this.S;
            mpa mpaVar = this.U;
            View view = this.a0;
            koa koaVar = this.W;
            s7Var = s7Var2;
            qpa[] qpaVarArr = this.w1;
            if (i11 == 0) {
                yd9 yd9Var3 = this.K;
                if (adapter != yd9Var3) {
                    h1(adapter);
                    xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var3);
                }
                int i12 = -pl.M(1.0f);
                layoutParams.rightMargin = i12;
                layoutParams.leftMargin = i12;
                qpa qpaVar = qpaVarArr[0];
                boolean z8 = qpaVar.h && !qpaVar.e.isEmpty();
                i6 = iArr[0];
                xoaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                me9Var = qpaVarArr[0].x;
                z4 = z8;
                z2 = false;
            } else {
                if (i11 == 1) {
                    qpa qpaVar2 = qpaVarArr[1];
                    z3 = qpaVar2.h && !qpaVar2.e.isEmpty();
                    if (adapter != yd9Var2) {
                        h1(adapter);
                        xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var2);
                    }
                } else if (i11 == 2) {
                    qpa qpaVar3 = qpaVarArr[2];
                    z3 = qpaVar3.h && !qpaVar3.e.isEmpty();
                    yd9 yd9Var4 = this.O;
                    if (adapter != yd9Var4) {
                        h1(adapter);
                        xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var4);
                    }
                } else {
                    if (i11 == 3) {
                        yd9 yd9Var5 = this.M;
                        if (adapter != yd9Var5) {
                            h1(adapter);
                            xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var5);
                        }
                    } else if (i11 == 4) {
                        qpa qpaVar4 = qpaVarArr[4];
                        z3 = qpaVar4.h && !qpaVar4.e.isEmpty();
                        yd9 yd9Var6 = this.P;
                        if (adapter != yd9Var6) {
                            h1(adapter);
                            xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var6);
                        }
                    } else {
                        if (i11 == 5) {
                            yd9 yd9Var7 = this.R;
                            if (adapter != yd9Var7) {
                                h1(adapter);
                                xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var7);
                            }
                        } else if (i11 == 15) {
                            if (adapter != kpaVar) {
                                h1(adapter);
                                hna hnaVar5 = xoaVarArr2[z ? 1 : 0].h;
                                kpaVar.r = hnaVar5;
                                hnaVar5.setAdapter(kpaVar);
                            }
                        } else if (i11 == 6) {
                            if (adapter != qoaVar) {
                                h1(adapter);
                                xoaVarArr2[z ? 1 : 0].h.setAdapter(qoaVar);
                            }
                        } else if (i11 == 7) {
                            yd9 yd9Var8 = this.d0;
                            if (adapter != yd9Var8) {
                                h1(adapter);
                                xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var8);
                            }
                        } else if (m0(i11)) {
                            yd9 A1 = A1(xoaVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                xoaVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                xoaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            xoa xoaVar6 = xoaVarArr2[z ? 1 : 0];
                            if (xoaVar6.F != 9) {
                                ty5Var.h(xoaVar6.h);
                            }
                            i6 = iArr[1];
                        } else {
                            int i13 = xoaVarArr2[z ? 1 : 0].F;
                            if (i13 == 10) {
                                yd9 yd9Var9 = this.T;
                                if (adapter != yd9Var9) {
                                    h1(adapter);
                                    xoaVarArr2[z ? 1 : 0].h.setAdapter(yd9Var9);
                                }
                            } else if (i13 == 11) {
                                if (adapter != mpaVar) {
                                    h1(adapter);
                                    xoaVarArr2[z ? 1 : 0].h.setAdapter(mpaVar);
                                    ty5 ty5Var2 = mpaVar.w;
                                    hna hnaVar6 = xoaVarArr2[z ? 1 : 0].h;
                                    mpaVar.s = hnaVar6;
                                    ty5Var2.h(hnaVar6);
                                }
                                me9Var = mpaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i13 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    xoaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (koaVar.getParent() != xoaVarArr2[z ? 1 : 0]) {
                                    pl.D2(koaVar);
                                    xoaVarArr2[z ? 1 : 0].addView(koaVar, j0f.d(-1, -1.0f, rt7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(pl.M(56.0f) + this.f2, koaVar);
                                }
                            } else if (i13 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    xoaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != xoaVarArr2[z ? 1 : 0]) {
                                    pl.D2(view);
                                    xoaVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.f2, view);
                                }
                            } else if (i13 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    xoaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (anaVar != null && anaVar.getParent() != xoaVarArr2[z ? 1 : 0]) {
                                    pl.D2(anaVar);
                                    xoaVarArr2[z ? 1 : 0].addView(anaVar);
                                    xoaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        me9Var = me9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    me9Var = me9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                me9Var = me9Var6;
                z2 = true;
            }
            N1(xoaVarArr2[z ? 1 : 0]);
            if (z2) {
                xoaVarArr2[z ? 1 : 0].h.setSections(false);
                me9Var2 = me9Var;
            } else {
                hna hnaVar7 = xoaVarArr2[z ? 1 : 0].h;
                hnaVar7.getClass();
                me9Var2 = me9Var;
                jwb.l(hnaVar7, 20, lvb.i6, hnaVar7.o2);
                hnaVar7.U2 = false;
                hnaVar7.I2 = null;
                hnaVar7.J2 = null;
                hnaVar7.M2 = 0.0f;
                hnaVar7.N2 = null;
                hnaVar7.O2 = null;
                hnaVar7.K2 = null;
                fd9 fd9Var = hnaVar7.H2;
                if (fd9Var != null) {
                    hnaVar7.t0(fd9Var);
                    hnaVar7.H2 = null;
                }
                xk0 xk0Var = hnaVar7.S2;
                if (xk0Var != null) {
                    hnaVar7.t0(xk0Var);
                    hnaVar7.S2 = null;
                }
            }
            M1(xoaVarArr2[z ? 1 : 0]);
            xoa xoaVar7 = xoaVarArr2[z ? 1 : 0];
            int i14 = xoaVar7.F;
            hna hnaVar8 = xoaVar7.h;
            if (i14 == 11) {
                hnaVar8.setItemAnimator(xoaVar7.d);
            } else {
                hnaVar8.setItemAnimator(null);
                if (mpaVar != null && xoaVarArr2[z ? 1 : 0].h == mpaVar.s) {
                    ty5 ty5Var3 = mpaVar.w;
                    mpaVar.s = null;
                    ty5Var3.h(null);
                }
            }
            if (koaVar != null && xoaVarArr2[z ? 1 : 0].F != 12 && koaVar.getParent() == xoaVarArr2[z ? 1 : 0]) {
                koaVar.a.onRemoveFromParent();
                xoaVarArr2[z ? 1 : 0].removeView(koaVar);
            }
            if (view != null && xoaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                xoa xoaVar8 = xoaVarArr2[z ? 1 : 0];
                if (parent == xoaVar8) {
                    xoaVar8.removeView(view);
                }
            }
            if (anaVar != null && xoaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = anaVar.getParent();
                xoa xoaVar9 = xoaVarArr2[z ? 1 : 0];
                if (parent2 == xoaVar9) {
                    xoaVar9.removeView(anaVar);
                }
            }
            int i15 = xoaVarArr2[z ? 1 : 0].F;
            if (i15 != 0 && i15 != 11 && !m0(i15) && (i3 = xoaVarArr2[z ? 1 : 0].F) != 2 && i3 != 5 && i3 != 6 && ((i3 != 7 || roaVar.Y()) && (i4 = xoaVarArr2[z ? 1 : 0].F) != 10 && i4 != 13 && i4 != 14)) {
                if (z) {
                    if (s7Var != null && s7Var.getVisibility() == 4) {
                        if (!(nsaVar != null ? nsaVar.N : aVar.o0)) {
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
                    if (s7Var != null && s7Var.getVisibility() == 4) {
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
                if (s7Var != null) {
                    setSearchItemVisibility((w0() || this.Y0) ? 8 : 4);
                }
            }
            int i16 = xoaVarArr2[z ? 1 : 0].F;
            if (i16 == 6) {
                if (!qoaVar.e && !qoaVar.h && qoaVar.d.isEmpty()) {
                    qoaVar.E(0L);
                }
            } else if (i16 != 7) {
                if (m0(i16)) {
                    ypa A12 = A1(xoaVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        fdb fdbVar = A12.s;
                        A12.Q();
                        xoaVarArr2[z ? 1 : 0].w.e(fdbVar != null && (fdbVar.k() || (f0() && fdbVar.g() > 0)), z);
                        z4 = (fdbVar == null || fdbVar.g() <= 0 || u0()) ? false : true;
                    }
                } else {
                    int i17 = xoaVarArr2[z ? 1 : 0].F;
                    if (i17 != 10 && i17 != 11 && i17 != 12 && i17 != 13 && i17 != 14) {
                        if (i17 == 15) {
                            i17 = 8;
                        }
                        qpa qpaVar5 = qpaVarArr[i17];
                        if (!qpaVar5.g && !qpaVar5.i[0] && qpaVar5.a.isEmpty()) {
                            qpaVarArr[i17].g = true;
                            yd9Var2.f();
                            if (i17 == 0) {
                                byte b2 = qpaVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar.getClassGuid(), qpaVarArr[i].p, null, null);
                            }
                            i = i17;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar2.getClassGuid(), qpaVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i18 = xoaVarArr2[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                b = 4;
                xoa xoaVar10 = xoaVarArr2[z ? 1 : 0];
                tna tnaVar = xoaVar10.w;
                boolean x0 = x0(xoaVar10.F);
                int x1 = x1(xoaVarArr2[z ? 1 : 0].F);
                bf0 bf0Var = tnaVar.b;
                b61 b61Var = tnaVar.f;
                bf0Var.setVisibility((x0 || v0() || o0()) ? 8 : 0);
                if (x0) {
                    b61Var.setVisibility(0);
                    b61Var.h(ag6.M0(2131744403, null), false);
                    i2 = 8;
                } else if (v0()) {
                    i2 = 8;
                    b61Var.setVisibility(8);
                } else {
                    i2 = 8;
                    tnaVar.setStickerType(11);
                    b61Var.setVisibility(!u0() ? 0 : 8);
                    b61Var.h(g(), false);
                }
                ywa ywaVar = tnaVar.d;
                if (x0) {
                    ywaVar.setText(ag6.M0(2131744381, null));
                    tnaVar.e.setText(ag6.M0(2131744382, null));
                } else {
                    ywaVar.setText(ag6.M0(!u0() ? w0() ? 2131747854 : 2131747825 : 2131747882, null));
                    tnaVar.e.setText(w0() ? ag6.M0(2131747826, null) : "");
                }
                b61Var.setOnClickListener(new c09(this, x0, x1, (byte) 1));
            } else {
                xoa xoaVar11 = xoaVarArr2[z ? 1 : 0];
                if (xoaVar11.F == 9) {
                    if (v0()) {
                        xoaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        xoaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        xoaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        xoaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        xoaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        xoaVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    xoaVarArr2[z ? 1 : 0].w.d.setText(ag6.M0(2131747924, null));
                    xoaVarArr2[z ? 1 : 0].w.e.setText(w0() ? ag6.M0(2131747925, null) : "");
                    b = 4;
                    xoaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new bma(this, b));
                    i2 = 8;
                } else {
                    b = 4;
                    xoaVar11.w.b.setVisibility(0);
                    xoaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    xoaVarArr2[z ? 1 : 0].w.d.setText(ag6.M0(2131747845, null));
                    xoaVarArr2[z ? 1 : 0].w.e.setText(ag6.M0(2131745479, null));
                    i2 = 8;
                    xoaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z5 = false;
            xoaVarArr2[z ? 1 : 0].h.setVisibility(0);
            me9Var3 = me9Var2;
        }
        int i19 = i6;
        xoa xoaVar12 = xoaVarArr2[z ? 1 : 0];
        xoaVar12.b = z4;
        I1(xoaVar12, z5);
        xoaVarArr2[z ? 1 : 0].x.x1(i19);
        xoaVarArr2[z ? 1 : 0].h.c0();
        if (me9Var3 != null) {
            xoaVarArr2[z ? 1 : 0].h.setRecycledViewPool(me9Var3);
            xoaVarArr2[z ? 1 : 0].n.setRecycledViewPool(me9Var3);
        }
        if (this.A0 == 2) {
            if (nsaVar != null ? nsaVar.N : aVar.o0) {
                this.C0 = true;
                if (nsaVar != null) {
                    nsaVar.w(true);
                } else {
                    aVar.r(true);
                }
                this.A0 = (byte) 0;
                this.r0 = 0.0f;
                if (s7Var != null) {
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
        zma zmaVar = this.a0;
        if (zmaVar != null) {
            zmaVar.h();
            zmaVar.j();
        }
        p1(false);
        O1(z);
        mpa mpaVar = this.U;
        if (mpaVar != null) {
            mpaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        a69 a69Var = new a69((Object) this, i, (Object) storyItem, (byte) 8);
        mdb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        c41.b0(this.y1).K(R.raw.chats_archived, pl.U2(ag6.G(1, "StoryRemovedFromAlbumTitle", str)), ag6.M0(2131743481, null), a69Var).j();
    }

    public final void F1(b8 b8Var, b8 b8Var2, Runnable runnable) {
        if (this.L1) {
            return;
        }
        if (b8Var2.getCheckView().a.q || !b8Var.getCheckView().a.q) {
            b8Var.setChecked(!b8Var.getCheckView().a.q);
            runnable.run();
        } else {
            float f = -this.v1;
            this.v1 = f;
            pl.C3(f, b8Var, null);
        }
    }

    public final s7 G(Context context, int i, int i2, String str) {
        s7 s7Var;
        nsa nsaVar = this.I;
        if (nsaVar != null) {
            s7Var = nsaVar.z().a(i, i2);
        } else {
            int i3 = lvb.z8;
            int e0 = e0(i3);
            int i4 = lvb.y8;
            s7 s7Var2 = new s7(context, null, e0, e0(i4), false, null);
            s7Var2.setIcon(i2);
            s7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(s7Var2, new LinearLayout.LayoutParams(pl.M(54.0f), -1));
            this.Q0.add(s7Var2);
            x89 iconView = s7Var2.getIconView();
            hvb hvbVar = this.I1;
            if (iconView != null) {
                jwb.s(s7Var2.getIconView(), i4, hvbVar, PorterDuff.Mode.SRC_IN);
            }
            if (s7Var2.getBackground() != null) {
                Drawable background = s7Var2.getBackground();
                fwb M = jwb.M(i3);
                s7Var2.setBackground(background);
                jwb.j(s7Var2, background, null, M, hvbVar);
            }
            s7Var = s7Var2;
        }
        s7Var.setContentDescription(str);
        s7Var.setOnClickListener(new ib(this, i, (byte) 7));
        return s7Var;
    }

    public final /* synthetic */ void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        c41.b0(this.y1).G(R.raw.chats_archived, 5000, ag6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(lvb.y8);
                int e02 = e0(lvb.z8);
                if (e0 == this.t2 && e02 == this.u2) {
                    return;
                }
                this.t2 = e0;
                this.u2 = e02;
                s7[] s7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                for (int i = 0; i < 5; i++) {
                    s7 s7Var = s7VarArr[i];
                    if (s7Var != null) {
                        s7Var.setIconColor(e0);
                        if (s7Var.getBackground() != null) {
                            lvb.F1(s7Var.getBackground(), e02, true);
                        }
                    }
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    public final /* synthetic */ void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new cma(this, (byte) 12));
            return;
        }
        joa joaVar = this.K;
        if (joaVar != null) {
            joaVar.f();
        }
        opa opaVar = this.N;
        if (opaVar != null) {
            opaVar.f();
        }
        opa opaVar2 = this.O;
        if (opaVar2 != null) {
            opaVar2.f();
        }
        ppa ppaVar = this.M;
        if (ppaVar != null) {
            ppaVar.X(false);
        }
        opa opaVar3 = this.P;
        if (opaVar3 != null) {
            opaVar3.f();
        }
        kpa kpaVar = this.Q;
        if (kpaVar != null) {
            kpaVar.f();
        }
        soa soaVar = this.R;
        if (soaVar != null) {
            soaVar.f();
        }
        moa moaVar = this.f0;
        if (moaVar != null) {
            moaVar.f();
        }
        Iterator it = this.o2.values().iterator();
        while (it.hasNext()) {
            ((aqa) it.next()).c.f();
        }
    }

    public boolean I() {
        return this instanceof ui5;
    }

    public final void I0(int i, long j) {
        bdb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        gdb gdbVar = (gdb) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = kh7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = gdbVar.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(xoa xoaVar, boolean z) {
        boolean z2 = xoaVar.b && this.d;
        ad9 fastScroll = xoaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = xoaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            xoaVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<ad9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new ki4(fastScroll));
                xoaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<ad9, Float>) property, fastScroll.getAlpha(), 1.0f);
            xoaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final void J() {
        ana anaVar = this.b0;
        if (anaVar != null && anaVar.h()) {
            s09 currentPage = anaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            anaVar.l(false, false);
        }
        dna dnaVar = this.c0;
        if (dnaVar == null || !dnaVar.f) {
            return;
        }
        v1(false);
    }

    public final void J0(int i, String str, long j) {
        bdb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((gdb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = kh7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.g(true);
    }

    public final void J1() {
        s7 s7Var = this.w0;
        if (s7Var != null) {
            boolean z = this.y1.getMessagesController().E2(this.m1) || g0();
            s7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (s7Var.getBackground() != null) {
                    s7Var.setBackground(null);
                }
            } else if (s7Var.getBackground() == null) {
                int i = lvb.z8;
                fg0 f0 = lvb.f0(e0(i), 5, -1);
                fwb M = jwb.M(i);
                s7Var.setBackground(f0);
                jwb.j(s7Var, f0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        xoa[] xoaVarArr = this.n0;
        motionEvent.offsetLocation(x - xoaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - xoaVarArr[0].getY()) - xoaVarArr[0].h.getFastScroll().getY());
        return xoaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        if (j != 0 || u0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = v2[i];
            qpa[] qpaVarArr = this.w1;
            if (qpaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (uh3.B(j2)) {
                return;
            }
            qpaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = qpaVarArr[i2].q;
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
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new wr6(this, qpaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void K1() {
        ana anaVar = this.b0;
        if (anaVar != null) {
            int M = pl.M(48.0f) + this.f2;
            ul3 ul3Var = this.S0;
            anaVar.setPaddingTop(M + (ul3Var != null ? (int) ul3Var.c(pl.M(7.0f)) : 0));
        }
    }

    public final boolean L(int i) {
        qpa[] qpaVarArr = this.x1.n;
        if (qpaVarArr == null) {
            return false;
        }
        qpa[] qpaVarArr2 = this.w1;
        if (i == 0) {
            qpa qpaVar = qpaVarArr2[i];
            if (!qpaVar.h) {
                int[] iArr = qpaVar.f;
                int[] iArr2 = qpaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = qpaVarArr2[i].f;
            int[] iArr4 = qpaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        qpaVarArr2[i].a.addAll(qpaVarArr[i].a);
        qpaVarArr2[i].c.addAll(qpaVarArr[i].c);
        for (Map.Entry entry : qpaVarArr[i].d.entrySet()) {
            qpaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            qpaVarArr2[i].b[i2] = qpaVarArr[i].b[i2].clone();
            qpa qpaVar2 = qpaVarArr2[i];
            int[] iArr5 = qpaVar2.j;
            qpa qpaVar3 = qpaVarArr[i];
            iArr5[i2] = qpaVar3.j[i2];
            qpaVar2.i[i2] = qpaVar3.i[i2];
        }
        qpaVarArr2[i].e.addAll(qpaVarArr[i].e);
        return !qpaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        qpa[] qpaVarArr = this.w1;
        if (i == 0) {
            byte b = qpaVarArr[0].q;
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
        qpaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, qpaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), qpaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        ana anaVar;
        dna dnaVar;
        C(true, true);
        x89 x89Var = this.v0;
        if (x89Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((anaVar = this.b0) == null || !anaVar.h()) && ((dnaVar = this.c0) == null || !dnaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        x89Var.setAlpha(f);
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
    public final boolean M(int i, apa apaVar) {
        final ?? r15;
        apa apaVar2;
        apa apaVar3;
        fdb fdbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        zma zmaVar;
        zma zmaVar2;
        ?? r11;
        byte b;
        String str;
        b8 b8Var;
        boolean z;
        apa apaVar4;
        b8 b8Var2;
        b8 b8Var3;
        aqa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        kh7 s1 = kh7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b2 = 3;
        byte b3 = 2;
        final byte b4 = 0;
        byte b5 = 1;
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i2 = z1.b;
            apaVar.X(R.drawable.menu_add_stories, new gma(this, i2, b4), ag6.M0(2131744396, null), false, true);
            h(apaVar, eVar, this.m1, i2);
            apaVar.X(R.drawable.tabs_reorder, new gma(this, i2, b3), ag6.M0(2131744388, null), false, true);
            apaVar.X(R.drawable.msg_delete, new gma(this, i2, b2), ag6.M0(2131744394, null), true, true);
            apaVar.D();
            i(apaVar);
            return true;
        }
        byte b6 = 11;
        byte b7 = 8;
        if (i == 14) {
            ana anaVar = this.b0;
            if (anaVar != null) {
                s09 currentPage = anaVar.getCurrentPage();
                f4b f4bVar = currentPage == null ? null : currentPage.e;
                if (f4bVar != null) {
                    long j2 = anaVar.c;
                    int i3 = anaVar.b;
                    boolean w = j2 == nic.h(i3).e() ? true : j2 >= 0 ? false : ne2.w(5, kh7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (f4bVar.c) {
                        str = 0;
                        b8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        b8Var = apaVar.X(R.drawable.menu_sort_value, new r3a((Object) f4bVar, (Object) runnableArr, (byte) 19), ag6.M0(2131750148, null), false, false);
                        z = true;
                    }
                    if (anaVar.b()) {
                        apaVar.X(R.drawable.menu_folder_add, new cma(this, (byte) 10), ag6.M0(2131750049, str), false, true);
                        z = true;
                    }
                    if (anaVar.e.h()) {
                        if (!f4bVar.i().isEmpty() || currentPage.d) {
                            apaVar.X(R.drawable.tabs_reorder, new cma(this, b6), ag6.M0(2131749983, str), false, true);
                            apaVar4 = apaVar;
                        } else {
                            apaVar4 = apaVar;
                        }
                        z = true;
                    } else {
                        apaVar4 = apaVar;
                    }
                    if (z) {
                        apaVar4.D();
                    }
                    b8 H = apaVar4.H(ag6.M0(2131750146, str));
                    b8 H2 = apaVar4.H(ag6.M0(2131750150, str));
                    b8 H3 = apaVar4.H(ag6.M0(2131750145, str));
                    b8 H4 = apaVar4.H(ag6.M0(2131750147, str));
                    if (w) {
                        apaVar4.D();
                        b8 H5 = apaVar4.H(ag6.M0(2131750152, str));
                        b8Var3 = apaVar4.H(ag6.M0(2131750151, str));
                        b8Var2 = H5;
                    } else {
                        b8Var2 = str;
                        b8Var3 = b8Var2;
                    }
                    f4b f4bVar2 = f4bVar;
                    x8a x8aVar = new x8a(b8Var, f4bVar2, H, H2, H3, H4, w, b8Var2, b8Var3);
                    b8 b8Var4 = b8Var2;
                    b8 b8Var5 = b8Var3;
                    runnableArr[0] = x8aVar;
                    x8aVar.run();
                    w09.k(H, f4bVar2, runnableArr[0], 1);
                    w09.k(H2, f4bVar2, runnableArr[0], 2);
                    w09.k(H3, f4bVar2, runnableArr[0], 4);
                    w09.k(H4, f4bVar2, runnableArr[0], 8);
                    if (w) {
                        w09.k(b8Var4, f4bVar2, runnableArr[0], 256);
                        w09.k(b8Var5, f4bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (zmaVar = this.a0) == null) {
            if (i == 11) {
                apaVar.X(R.drawable.msg_discussion, new cma(this, (byte) 7), ag6.M0(2131745536, null), false, true);
                apaVar.D();
                apaVar.X(R.drawable.msg_home, new cma(this, b7), ag6.M0(2131754383, null), false, true);
                apaVar.X(R.drawable.msg_delete, new cma(this, (byte) 9), ag6.M0(2131751547, null), false, true);
                return true;
            }
            if ((i == 8 || x0(i)) && h) {
                r15 = 1;
                apaVar2 = apaVar;
                apaVar2.X(R.drawable.menu_album_add, new cma(this, b5), ag6.M0(2131744405, null), false, true);
                apaVar2.D();
            } else {
                apaVar2 = apaVar;
                r15 = 1;
            }
            i(apaVar2);
            if (uh3.B(j)) {
                return r15;
            }
            if (X1 != null && X1.bot) {
                return r15;
            }
            apaVar2.X(R.drawable.msg_calendar2, new gma(this, i, r15), ag6.M0(2131752615, null), false, true);
            if (this.g1 == null || w0() || (M0 = kh7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                apaVar3 = apaVar;
            } else {
                apaVar3 = apaVar;
                apaVar3.X(R.drawable.msg_archive, new cma(this, b3), ag6.M0(2131747484, null), false, true);
            }
            qpa[] qpaVarArr = this.w1;
            if (!m0) {
                qpa qpaVar = qpaVarArr[0];
                if (!qpaVar.w || !qpaVar.v) {
                    boolean[] zArr = qpaVar.i;
                    if (zArr[0] && zArr[r15] && qpaVar.l) {
                        return r15;
                    }
                }
            }
            apaVar3.D();
            final b8 H6 = apaVar3.H(ag6.M0(2131748396, null));
            final b8 H7 = apaVar3.H(ag6.M0(2131748395, null));
            if (!m0) {
                byte b8 = qpaVarArr[0].q;
                H6.setChecked((b8 == 0 || b8 == r15) ? r15 : false);
                byte b9 = qpaVarArr[0].q;
                H7.setChecked((b9 == 0 || b9 == 2) ? r15 : false);
                H6.setOnClickListener(new View.OnClickListener(this) { // from class: ima
                    public final /* synthetic */ bqa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = b4;
                        final b8 b8Var6 = H7;
                        final b8 b8Var7 = H6;
                        final bqa bqaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                bqaVar.F1(b8Var7, b8Var6, new Runnable() { // from class: lma
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b12 = b11;
                                        b8 b8Var8 = b8Var6;
                                        b8 b8Var9 = b8Var7;
                                        bqa bqaVar2 = bqaVar;
                                        switch (b12) {
                                            case 0:
                                                bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                bqaVar2.y();
                                                break;
                                            default:
                                                bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                bqaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                bqaVar.F1(b8Var7, b8Var6, new Runnable() { // from class: lma
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        b8 b8Var8 = b8Var7;
                                        b8 b8Var9 = b8Var6;
                                        bqa bqaVar2 = bqaVar;
                                        switch (b122) {
                                            case 0:
                                                bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                bqaVar2.y();
                                                break;
                                            default:
                                                bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                bqaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                H7.setOnClickListener(new View.OnClickListener(this) { // from class: ima
                    public final /* synthetic */ bqa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = r15;
                        final b8 b8Var6 = H6;
                        final b8 b8Var7 = H7;
                        final bqa bqaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                bqaVar.F1(b8Var7, b8Var6, new Runnable() { // from class: lma
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b11;
                                        b8 b8Var8 = b8Var6;
                                        b8 b8Var9 = b8Var7;
                                        bqa bqaVar2 = bqaVar;
                                        switch (b122) {
                                            case 0:
                                                bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                bqaVar2.y();
                                                break;
                                            default:
                                                bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                bqaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                bqaVar.F1(b8Var7, b8Var6, new Runnable() { // from class: lma
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        b8 b8Var8 = b8Var7;
                                        b8 b8Var9 = b8Var6;
                                        bqa bqaVar2 = bqaVar;
                                        switch (b122) {
                                            case 0:
                                                bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                bqaVar2.y();
                                                break;
                                            default:
                                                bqaVar2.w1[0].q = (b8Var9.getCheckView().a.q && b8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                bqaVar2.y();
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
            final ypa A1 = A1(i);
            if (A1 != null && (fdbVar = A1.s) != null) {
                H6.setChecked(fdbVar.n);
                H7.setChecked(A1.s.o);
            }
            final byte b10 = 0;
            H6.setOnClickListener(new View.OnClickListener(this) { // from class: hma
                public final /* synthetic */ bqa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b11 = b10;
                    final ypa ypaVar = A1;
                    final b8 b8Var6 = H7;
                    final b8 b8Var7 = H6;
                    bqa bqaVar = this.b;
                    switch (b11) {
                        case 0:
                            final byte b12 = 0;
                            bqaVar.F1(b8Var7, b8Var6, new Runnable() { // from class: jma
                                @Override // java.lang.Runnable
                                public final void run() {
                                    fdb fdbVar2;
                                    fdb fdbVar3;
                                    byte b13 = b12;
                                    b8 b8Var8 = b8Var6;
                                    b8 b8Var9 = b8Var7;
                                    ypa ypaVar2 = ypaVar;
                                    switch (b13) {
                                        case 0:
                                            if (ypaVar2 != null && (fdbVar2 = ypaVar2.s) != null) {
                                                boolean z2 = b8Var9.getCheckView().a.q;
                                                boolean z3 = b8Var8.getCheckView().a.q;
                                                fdbVar2.n = z2;
                                                fdbVar2.o = z3;
                                                fdbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (ypaVar2 != null && (fdbVar3 = ypaVar2.s) != null) {
                                                boolean z4 = b8Var9.getCheckView().a.q;
                                                boolean z5 = b8Var8.getCheckView().a.q;
                                                fdbVar3.n = z4;
                                                fdbVar3.o = z5;
                                                fdbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 1;
                            bqaVar.F1(b8Var7, b8Var6, new Runnable() { // from class: jma
                                @Override // java.lang.Runnable
                                public final void run() {
                                    fdb fdbVar2;
                                    fdb fdbVar3;
                                    byte b132 = b13;
                                    b8 b8Var8 = b8Var7;
                                    b8 b8Var9 = b8Var6;
                                    ypa ypaVar2 = ypaVar;
                                    switch (b132) {
                                        case 0:
                                            if (ypaVar2 != null && (fdbVar2 = ypaVar2.s) != null) {
                                                boolean z2 = b8Var9.getCheckView().a.q;
                                                boolean z3 = b8Var8.getCheckView().a.q;
                                                fdbVar2.n = z2;
                                                fdbVar2.o = z3;
                                                fdbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (ypaVar2 != null && (fdbVar3 = ypaVar2.s) != null) {
                                                boolean z4 = b8Var9.getCheckView().a.q;
                                                boolean z5 = b8Var8.getCheckView().a.q;
                                                fdbVar3.n = z4;
                                                fdbVar3.o = z5;
                                                fdbVar3.d(true);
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
            H7.setOnClickListener(new View.OnClickListener(this) { // from class: hma
                public final /* synthetic */ bqa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b112 = b11;
                    final ypa ypaVar = A1;
                    final b8 b8Var6 = H6;
                    final b8 b8Var7 = H7;
                    bqa bqaVar = this.b;
                    switch (b112) {
                        case 0:
                            final byte b12 = 0;
                            bqaVar.F1(b8Var7, b8Var6, new Runnable() { // from class: jma
                                @Override // java.lang.Runnable
                                public final void run() {
                                    fdb fdbVar2;
                                    fdb fdbVar3;
                                    byte b132 = b12;
                                    b8 b8Var8 = b8Var6;
                                    b8 b8Var9 = b8Var7;
                                    ypa ypaVar2 = ypaVar;
                                    switch (b132) {
                                        case 0:
                                            if (ypaVar2 != null && (fdbVar2 = ypaVar2.s) != null) {
                                                boolean z2 = b8Var9.getCheckView().a.q;
                                                boolean z3 = b8Var8.getCheckView().a.q;
                                                fdbVar2.n = z2;
                                                fdbVar2.o = z3;
                                                fdbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (ypaVar2 != null && (fdbVar3 = ypaVar2.s) != null) {
                                                boolean z4 = b8Var9.getCheckView().a.q;
                                                boolean z5 = b8Var8.getCheckView().a.q;
                                                fdbVar3.n = z4;
                                                fdbVar3.o = z5;
                                                fdbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 1;
                            bqaVar.F1(b8Var7, b8Var6, new Runnable() { // from class: jma
                                @Override // java.lang.Runnable
                                public final void run() {
                                    fdb fdbVar2;
                                    fdb fdbVar3;
                                    byte b132 = b13;
                                    b8 b8Var8 = b8Var7;
                                    b8 b8Var9 = b8Var6;
                                    ypa ypaVar2 = ypaVar;
                                    switch (b132) {
                                        case 0:
                                            if (ypaVar2 != null && (fdbVar2 = ypaVar2.s) != null) {
                                                boolean z2 = b8Var9.getCheckView().a.q;
                                                boolean z3 = b8Var8.getCheckView().a.q;
                                                fdbVar2.n = z2;
                                                fdbVar2.o = z3;
                                                fdbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (ypaVar2 != null && (fdbVar3 = ypaVar2.s) != null) {
                                                boolean z4 = b8Var9.getCheckView().a.q;
                                                boolean z5 = b8Var8.getCheckView().a.q;
                                                fdbVar3.n = z4;
                                                fdbVar3.o = z5;
                                                fdbVar3.d(true);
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
        int itemsCount = zmaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().n4.D2.f()) {
            r11 = 0;
            zmaVar2 = zmaVar;
            b = 5;
            apaVar.X(R.drawable.msg_addbot, new cma(this, (byte) 3), ag6.M0(2131746391, null), false, true);
        } else {
            zmaVar2 = zmaVar;
            r11 = 0;
            b = 5;
        }
        if (itemsCount > 1 && !zmaVar2.d()) {
            apaVar.X(R.drawable.tabs_reorder, new cma(this, (byte) 4), ag6.M0(2131746364, r11), false, true);
        }
        if (itemsCount > 0) {
            apaVar.X(R.drawable.msg_select, new cma(this, b), ag6.M0(zmaVar2.d() ? 2131746362 : 2131746363, r11), false, true);
        }
        if (!TextUtils.isEmpty(zmaVar2.getCurrentLang())) {
            apaVar.X(R.drawable.msg_delete, new cma(this, (byte) 6), ag6.a0(r11, r11, 2131746365, dbc.F0(zmaVar2.getCurrentLang(), r11, r11)), true, true);
            return true;
        }
        return true;
    }

    public int M0() {
        return 0;
    }

    public final void M1(xoa xoaVar) {
        boolean f1 = xoaVar.h.f1();
        if (f1) {
            xoaVar.h.setSectionsDrawBackground(this.e2);
        }
        xoaVar.setDrawPageBackground((!this.e2 || f1 || xoaVar.F == 15) ? false : true);
        if (xoaVar.F != 15) {
            xoaVar.setClipToOutline(false);
            xoaVar.setBackground(null);
            xoaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = xoaVar.P;
        if (drawable == null) {
            drawable = xoaVar.getBackground();
        }
        Drawable d = dt8.d(drawable, this.y1.getCurrentAccount(), this.m1, lvb.I.o());
        if (this.e2) {
            xoaVar.setBackground(null);
            xoaVar.setClipToOutline(false);
            xoaVar.setWallpaper(d);
        } else {
            xoaVar.setWallpaper(null);
            xoaVar.setBackground(d);
            xoaVar.setOutlineProvider(new gj((byte) 17));
            xoaVar.setClipToOutline(true);
        }
    }

    public final void N(int i, td9 td9Var, boolean z) {
        bpa bpaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((g96) td9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    bpaVar = null;
                    break;
                } else {
                    if (K0 <= ((bpa) arrayList.get(i2)).b) {
                        bpaVar = (bpa) arrayList.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (bpaVar == null) {
                bpaVar = (bpa) a10.g(1, arrayList);
            }
            if (bpaVar != null) {
                z0(i, bpaVar.d, bpaVar.b + 1, z);
            }
        }
    }

    public final void N1(xoa xoaVar) {
        int i = xoaVar.F;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = j0f.d(-1, -1.0f, rt7.D1, f, f2, f3, f3);
        d.topMargin = Z(xoaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = xoaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        xoaVar.s.setLayoutParams(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        xoa[] xoaVarArr;
        xoa xoaVar;
        int i;
        yd9 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                xoaVarArr = this.n0;
                if (i2 >= xoaVarArr.length) {
                    xoaVar = null;
                    break;
                }
                xoaVar = xoaVarArr[i2];
                if (xoaVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (xoaVar != null) {
                boolean m0 = m0(xoaVar.F);
                float f = this.q1;
                qpa[] qpaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            qpaVarArr[0].g(false);
                        }
                        xoaVar.n.setVisibility(8);
                        xoaVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new yna(this, xoaVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new gr1(this, z, m0 ? 1 : 0, xoaVar));
                    ofFloat.setInterpolator(j63.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                    return;
                }
                this.r1 = false;
                int i3 = this.t1;
                int[] iArr = this.p1;
                iArr[m0 ? 1 : 0] = i3;
                if (!m0) {
                    tla.A(i3);
                } else if (Y(xoaVar.F) >= 5) {
                    tla.E(this.t1);
                }
                for (int i4 = 0; i4 < xoaVarArr.length; i4++) {
                    xoa xoaVar2 = xoaVarArr[i4];
                    if (xoaVar2 != null && xoaVar2.h != null && (((i = xoaVar2.F) == 0 || m0(i)) && (adapter = xoaVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            qpaVarArr[0].g(false);
                        }
                        xoaVarArr[i4].n.setVisibility(8);
                        xoaVarArr[i4].x.x1(iArr[m0 ? 1 : 0]);
                        xoaVarArr[i4].h.c0();
                        xoaVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            pl.X3(xoaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (int i5 = 0; i5 < xoaVarArr.length; i5++) {
                    xoa xoaVar3 = xoaVarArr[i5];
                    if (xoaVar3.F == this.s1) {
                        View m = xoaVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        xoa xoaVar4 = xoaVarArr[i5];
                        xoaVar4.x.g1(this.s, (-xoaVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i >= xoaVarArr.length) {
                return;
            }
            int childCount = xoaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = xoaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof vla) {
                    ((vla) childAt).b(false, z);
                } else if (childAt instanceof fqa) {
                    ((fqa) childAt).i(false, z);
                } else if (childAt instanceof yla) {
                    ((yla) childAt).f(false, z);
                } else if (childAt instanceof qla) {
                    ((qla) childAt).e(false, z);
                } else if (childAt instanceof sy2) {
                    ((sy2) childAt).c(false, z);
                } else if (childAt instanceof mh3) {
                    ((mh3) childAt).d0(false, z);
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
        fdb fdbVar;
        fdb fdbVar2;
        this.K1.a();
        moa moaVar = this.f0;
        if (moaVar != null && (fdbVar2 = moaVar.s) != null && fdbVar2 != null) {
            fdbVar2.z(moaVar.w);
        }
        xma xmaVar = this.h0;
        if (xmaVar != null && (fdbVar = xmaVar.s) != null && fdbVar != null) {
            fdbVar.z(xmaVar.w);
        }
        Iterator it = this.o2.values().iterator();
        while (it.hasNext()) {
            zpa zpaVar = ((aqa) it.next()).c;
            fdb fdbVar3 = zpaVar.s;
            if (fdbVar3 != null && fdbVar3 != null) {
                fdbVar3.z(zpaVar.w);
            }
        }
    }

    public final void P1(float f) {
        s7 s7Var = this.p0;
        if (s7Var == null) {
            return;
        }
        xoa[] xoaVarArr = this.n0;
        xoa xoaVar = xoaVarArr[1];
        float f2 = 0.0f;
        if (xoaVar != null && xoaVar.F == 11) {
            f2 = 0.0f + f;
        }
        xoa xoaVar2 = xoaVarArr[0];
        if (xoaVar2 != null && xoaVar2.F == 11) {
            f2 += 1.0f - f;
        }
        s7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        s7Var.setScaleX(f3);
        s7Var.setScaleY(f3);
        s7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final String Q(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        zma zmaVar;
        if (!o0()) {
            return ag6.M0(2131752990, null);
        }
        if (z && (zmaVar = this.a0) != null) {
            return zmaVar.getBotPreviewsSubtitle();
        }
        moa moaVar = this.f0;
        if (moaVar == null || moaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < moaVar.s.i.size(); i3++) {
                e97 e97Var = (e97) moaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = e97Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (e97.K4(messageMedia.document)) {
                        i2++;
                    } else if (e97Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return ag6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(ag6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ag6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, e97 e97Var, int i2) {
        String str;
        if (e97Var == null || this.r1) {
            return;
        }
        dna dnaVar = this.c0;
        if (dnaVar == null || !dnaVar.f) {
            int i3 = 0;
            i3 = 0;
            if (this.F1) {
                int i4 = 8;
                if (i2 == 8 && !q()) {
                    return;
                }
                char c = e97.B0(e97Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0) {
                    sparseArrayArr[c].remove(e97Var.f1());
                    if (!e97Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(e97Var.f1(), e97Var);
                    if (!e97Var.s(null, false)) {
                        this.d1++;
                    }
                }
                N0(sparseArrayArr[0]);
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    p1(false);
                } else {
                    n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    this.o0.setVisibility(this.d1 == 0 ? 0 : 8);
                    s7 s7Var = this.x0;
                    if (s7Var != null) {
                        s7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14 || sparseArrayArr[0].size() != 1) ? 8 : 0);
                    }
                    s7 s7Var2 = this.w0;
                    if (s7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        }
                        s7Var2.setVisibility(i4);
                    }
                    R1();
                }
                this.e1 = false;
                if (view instanceof vla) {
                    ((vla) view).b(sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0, true);
                } else if (view instanceof gqa) {
                    ((gqa) view).b(0, sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0, true);
                } else if (view instanceof yla) {
                    ((yla) view).f(sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0, true);
                } else if (view instanceof qla) {
                    ((qla) view).e(sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0, true);
                } else if (view instanceof sy2) {
                    ((sy2) view).c(sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0, true);
                } else if (view instanceof fqa) {
                    ((fqa) view).i(sparseArrayArr[c].indexOfKey(e97Var.f1()) >= 0, true);
                }
            } else {
                jna jnaVar = this.u1;
                qpa[] qpaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    qpa qpaVar = qpaVarArr[i2];
                    int i5 = i - qpaVar.m;
                    if (i5 >= 0 && i5 < qpaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(qpaVarArr[i2].a, i5, this.m1, this.f1, this.G, jnaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof qla) {
                        ((qla) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = qpaVarArr[i2].a.indexOf(e97Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(tg4.u(e97Var), 0, 0L, 0L, 0L, jnaVar);
                    } else {
                        PhotoViewer.r0().n1(qpaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, jnaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof vla) {
                        vla vlaVar = (vla) view;
                        TLRPC.Document F0 = e97Var.F0();
                        if (vlaVar.H) {
                            if (e97Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = qpaVarArr[i2].a.indexOf(e97Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(tg4.u(e97Var), 0, 0L, 0L, 0L, jnaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(qpaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, jnaVar);
                                    return;
                                }
                            }
                            pl.s2(e97Var, eVar.getParentActivity(), eVar);
                        } else if (vlaVar.G) {
                            eVar.getFileLoader().g(F0);
                            vlaVar.f(true);
                        } else {
                            e97 message = vlaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Z(F0, message, 0, 0);
                            vlaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = e97.o1(e97Var.k) != null ? e97.o1(e97Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(e97Var) == null) {
                                    eVar.createArticleViewer(false).L(e97Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                nx3.D0(eVar, e97Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((yla) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            c1(str);
                        }
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                } else if (m0(i2)) {
                    ypa A1 = A1(i2);
                    fdb fdbVar = A1 != null ? A1.s : null;
                    if (fdbVar == null) {
                        return;
                    }
                    ujb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int f1 = e97Var.f1();
                    udb a = udb.a(this.n0[0].h);
                    a.e = new pl9(fdbVar, (byte) 28);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = pl.M(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, f1, fdbVar, a);
                }
            }
            J1();
        }
    }

    public final void Q1() {
        s7 s7Var = this.p0;
        if (s7Var == null) {
            return;
        }
        xoa xoaVar = this.n0[1];
        byte b = 0;
        boolean z = xoaVar != null && xoaVar.F == 11;
        if (z) {
            s7Var.setVisibility(0);
        }
        s7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new mma(this, z, b)).setDuration(420L).setInterpolator(j63.h).start();
    }

    public final xoa R(int i) {
        int i2 = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i2 >= xoaVarArr.length) {
                return null;
            }
            xoa xoaVar = xoaVarArr[i2];
            if (xoaVar != null && xoaVar.F == i) {
                return xoaVar;
            }
            i2++;
        }
    }

    public final boolean R0(e97 e97Var, View view, int i, boolean z) {
        dna dnaVar;
        final TL_stories.StoryItem storyItem;
        moa moaVar;
        fdb fdbVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && e97Var != null && ((dnaVar = this.c0) == null || !dnaVar.f)) {
                pl.v1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(x0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = e97.B0(e97Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(e97Var.f1(), e97Var);
                    if (!e97Var.s(null, false)) {
                        this.d1++;
                    }
                    this.o0.setVisibility(this.d1 == 0 ? 0 : 8);
                    s7 s7Var = this.x0;
                    if (s7Var != null) {
                        s7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    s7 s7Var2 = this.w0;
                    if (s7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i2 = 0;
                        }
                        s7Var2.setVisibility(i2);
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
                    if (view instanceof vla) {
                        ((vla) view).b(true, true);
                    } else if (view instanceof gqa) {
                        ((gqa) view).b(i, true, true);
                    } else if (view instanceof yla) {
                        ((yla) view).f(true, true);
                    } else if (view instanceof qla) {
                        ((qla) view).e(true, true);
                    } else if (view instanceof sy2) {
                        ((sy2) view).c(true, true);
                    } else if (view instanceof fqa) {
                        ((fqa) view).i(true, true);
                    }
                    if (!this.F1) {
                        p1(true);
                    }
                    N0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
                if (view instanceof fqa) {
                    fqa fqaVar = (fqa) view;
                    fqaVar.k(fqaVar.r, fqaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = e97Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean x0 = x0(getClosestTab());
                    ny5 L = ny5.L(eVar, view);
                    ny5 M = L.M();
                    M.b(R.drawable.ic_ab_back, ag6.M0(2131753741, null), new oo1(L, b), false);
                    M.k();
                    ny5.e(M, getStoriesController().A(j, true), hashSet, true, new ts9(this, storyItem2, L, (byte) 21), new jv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, ag6.M0(2131744403, null), new a20(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, ag6.M0(2131744387, null), new ama((Object) this, (Object) e97Var, (Object) view, i, (byte) 1), false);
                    final byte b3 = 3;
                    if (x0) {
                        int x1 = x1(getClosestTab());
                        String v = getStoriesController().v(x1, j);
                        L.b(R.drawable.tabs_reorder, ag6.M0(2131744388, null), new gma(this, x1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, ag6.M0(2131744389, null), new ama((Object) this, x1, (Object) storyItem, (Object) v, (byte) 2), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (moaVar = this.f0) != null && (fdbVar = moaVar.s) != null) {
                            if (fdbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, ag6.M0(2131744385, null), new Runnable(this) { // from class: oma
                                    public final /* synthetic */ bqa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        bqa bqaVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqaVar.I1, bqaVar.getContext());
                                                String M0 = ag6.M0(2131751444, null);
                                                qd qdVar = alertDialog$Builder.a;
                                                qdVar.S = M0;
                                                qdVar.U = ag6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(ag6.M0(2131751555, null), new tma(bqaVar, storyItem3));
                                                alertDialog$Builder.g(ag6.M0(2131752562, null), new rla((byte) 4));
                                                qdVar.show();
                                                qdVar.h();
                                                break;
                                            case 1:
                                                bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                bqaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, ag6.M0(2131744390, null), new Runnable(this) { // from class: oma
                                    public final /* synthetic */ bqa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        bqa bqaVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqaVar.I1, bqaVar.getContext());
                                                String M0 = ag6.M0(2131751444, null);
                                                qd qdVar = alertDialog$Builder.a;
                                                qdVar.S = M0;
                                                qdVar.U = ag6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(ag6.M0(2131751555, null), new tma(bqaVar, storyItem3));
                                                alertDialog$Builder.g(ag6.M0(2131752562, null), new rla((byte) 4));
                                                qdVar.show();
                                                qdVar.h();
                                                break;
                                            case 1:
                                                bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                bqaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, ag6.M0(2131744395, null), new Runnable(this) { // from class: oma
                            public final /* synthetic */ bqa b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                bqa bqaVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqaVar.I1, bqaVar.getContext());
                                        String M0 = ag6.M0(2131751444, null);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.S = M0;
                                        qdVar.U = ag6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(ag6.M0(2131751555, null), new tma(bqaVar, storyItem3));
                                        alertDialog$Builder.g(ag6.M0(2131752562, null), new rla((byte) 4));
                                        qdVar.show();
                                        qdVar.h();
                                        break;
                                    case 1:
                                        bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        bqaVar.G0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, ag6.M0(2131751555, null), new Runnable(this) { // from class: oma
                        public final /* synthetic */ bqa b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            bqa bqaVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqaVar.I1, bqaVar.getContext());
                                    String M0 = ag6.M0(2131751444, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M0;
                                    qdVar.U = ag6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(ag6.M0(2131751555, null), new tma(bqaVar, storyItem3));
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), new rla((byte) 4));
                                    qdVar.show();
                                    qdVar.h();
                                    break;
                                case 1:
                                    bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    bqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    bqaVar.G0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = (byte) 3;
                    L.u = true;
                    L.v = true;
                    L.R = true;
                    L.S = (byte) 3;
                    Point point = pl.q;
                    int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                    L.T = min;
                    L.U = (min << 2) / 3;
                    L.t = true;
                    L.f0 = true;
                    L.n0 = true;
                    L.c0();
                    return true;
                }
            }
        }
        return false;
    }

    public final void R1() {
        boolean z;
        fdb fdbVar;
        boolean o0 = o0();
        s7 s7Var = this.z0;
        s7 s7Var2 = this.y0;
        if (o0) {
            if (s7Var2 != null) {
                s7Var2.setVisibility(8);
            }
            if (s7Var != null) {
                s7Var.setVisibility(8);
                return;
            }
            return;
        }
        if (getClosestTab() == 9) {
            if (s7Var2 != null) {
                s7Var2.setVisibility(8);
            }
            if (s7Var != null) {
                s7Var.setVisibility(8);
                return;
            }
            return;
        }
        if (getClosestTab() != 8) {
            if (x0(getClosestTab())) {
                if (s7Var2 != null) {
                    s7Var2.setVisibility(8);
                }
                if (s7Var != null) {
                    s7Var.setVisibility(8);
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
            e97 e97Var = (e97) sparseArrayArr[0].valueAt(i);
            moa moaVar = this.f0;
            if (moaVar != null && (fdbVar = moaVar.s) != null && !fdbVar.m(e97Var.f1())) {
                z = true;
                break;
            }
            i++;
        }
        if (s7Var2 != null) {
            s7Var2.setVisibility(z ? 0 : 8);
        }
        if (s7Var != null) {
            s7Var.setVisibility(z ? 8 : 0);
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
        ana anaVar;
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
        tpa tpaVar;
        zna znaVar = this.L0;
        if (znaVar == null) {
            return;
        }
        boolean z11 = !this.G1.u() ? false : z;
        boolean z12 = (this.W == null || (tpaVar = this.x1) == null || !tpaVar.f) ? false : true;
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
        int i14 = ((uh3.D(j) || uh3.y(j)) && !uh3.B(j) && (((userFull = this.h1) != null && userFull.stories_pinned_available) || (((chatFull = this.g1) != null && chatFull.stories_pinned_available) || w0())) && l0()) ? i : 0;
        ana anaVar2 = this.b0;
        int i15 = i13;
        boolean z14 = (anaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z15 = z11;
                int i17 = this.W1 == znaVar.o0 ? i : 0;
                boolean z16 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z16 == znaVar.d(8) ? i18 + 1 : i18;
                if (z13 != znaVar.d(13)) {
                    i2++;
                }
                if (u0() != znaVar.d(8)) {
                    i2++;
                }
                if (z14 == znaVar.d(14) || (anaVar2 != null && z14 && this.V1 != anaVar2.getLastEmojisHash())) {
                    i2++;
                }
                w0 = w0();
                int i19 = 14;
                poa poaVar = this.d0;
                int[] iArr2 = this.a1;
                if (w0) {
                    z2 = z14;
                    int i20 = i2;
                    int i21 = (poaVar.d == null ? i : false) == znaVar.d(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i8 = 0;
                    } else {
                        z9 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z9 == znaVar.d(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i9 = z10;
                    } else {
                        i9 = i;
                        z10 = false;
                    }
                    int i24 = i23;
                    int i25 = z10 == znaVar.d(i9) ? i24 + 1 : i24;
                    if (uh3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == znaVar.d(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == znaVar.d(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == znaVar.d(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == znaVar.d(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == znaVar.d(6) ? i30 + 1 : i30;
                    boolean z17 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z17 != znaVar.d(10) ? i32 + 1 : i32;
                    z3 = k0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z4 = z17;
                    if (z3 != znaVar.d(11)) {
                        i2++;
                    }
                    if (z12 != znaVar.d(12)) {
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
                        transitionSet.addTransition(new i7((byte) 3));
                        z5 = z12;
                        transitionSet.setDuration(200L);
                        TransitionManager.beginDelayedTransition(znaVar.getTabsContainer(), transitionSet);
                        znaVar.V = znaVar.w;
                        znaVar.W = znaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray f = znaVar.f();
                    if (i2 > 3) {
                        f = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (u0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, ag6.M0(2131746309, null)));
                        znaVar.c0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, ag6.M0(2131746366, str)));
                    } else if ((uh3.D(j) || uh3.y(j)) && !uh3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || w0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, ag6.M0(2131746401, null)));
                            znaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, ag6.M0(2131746309, null)));
                            if (w0()) {
                                arrayList.add(new Pair(9, ag6.M0(2131746401, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M02 = ag6.M0(2131746350, null);
                        HashMap hashMap = w09.W;
                        f4b f4bVar = anaVar2.d;
                        Object obj2 = "";
                        if (f4bVar == null) {
                            anaVar = anaVar2;
                            sparseArray = f;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = f4bVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = f;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(nic.t0), Long.valueOf(anaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (f4bVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                anaVar = anaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    anaVar = anaVar2;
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
                                    anaVar2 = anaVar;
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
                                    this.V1 = anaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.V1 = anaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.V1 = anaVar.getLastEmojisHash();
                    } else {
                        sparseArray = f;
                        num = 4;
                        i3 = i12;
                        z8 = z5;
                    }
                    if (z6) {
                        arrayList.add(new Pair(13, ag6.M0(2131746366, null)));
                    }
                    int i35 = 2131745085;
                    if (!w0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, ag6.M0(2131745579, null)));
                        } else {
                            str3 = null;
                        }
                        if (poaVar.d != null) {
                            arrayList.add(new Pair(7, ag6.M0(2131749175, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && poaVar.d == null) {
                                arrayList.add(new Pair(0, ag6.M0(2131745078, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, ag6.M0(2131745079, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, ag6.M0(2131745565, str4)));
                                    kh7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, ag6.M0(2131745086, null)));
                                } else {
                                    str5 = null;
                                }
                                if (uh3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, ag6.M0(2131745082, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, ag6.M0(2131745077, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, ag6.M0(2131745075, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, ag6.M0(2131745077, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, ag6.M0(2131745074, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, ag6.M0(2131745085, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, ag6.M0(2131745084, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, ag6.M0(i3 > 0 ? 2131744990 : 2131744986, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z8) {
                        }
                        if (iArr[1] <= 0) {
                        }
                        if (uh3.B(j)) {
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
                    if (znaVar.o0) {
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
                                        M0 = ag6.M0(2131745078, null);
                                    } else if (i36 == 1) {
                                        M0 = ag6.M0(2131745086, null);
                                    } else if (i36 == 2) {
                                        M0 = ag6.M0(2131745074, null);
                                    } else if (i36 == 3) {
                                        M0 = ag6.M0(2131745082, null);
                                    } else if (i36 == 4) {
                                        M0 = ag6.M0(2131745077, null);
                                    } else if (i36 == 5) {
                                        M0 = ag6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = ag6.M0(2131746309, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = ag6.M0(2131746350, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i35 = 2131745085;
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
                                if (znaVar.d(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    znaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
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
                this.W1 = znaVar.o0;
                znaVar.c();
                W0();
                D();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z152 = z11;
        if (this.W1 == znaVar.o0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z16 == znaVar.d(8)) {
        }
        if (z13 != znaVar.d(13)) {
        }
        if (u0() != znaVar.d(8)) {
        }
        if (z14 == znaVar.d(14)) {
        }
        i2++;
        w0 = w0();
        int i192 = 14;
        poa poaVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (w0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.W1 = znaVar.o0;
        znaVar.c();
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
        xoa[] xoaVarArr = this.n0;
        if (f != 1.0f || xoaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                xoaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                xoaVarArr[1].setTranslationX(xoaVarArr[0].getMeasuredWidth() - (xoaVarArr[0].getMeasuredWidth() * f));
            } else {
                xoaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                xoaVarArr[1].setTranslationX((xoaVarArr[0].getMeasuredWidth() * f) - xoaVarArr[0].getMeasuredWidth());
            }
            X0(getTabProgress());
            float W = W(f);
            this.s0 = W;
            this.u0.setVisibility((W == 0.0f || !s() || n0()) ? 4 : 0);
            s7 s7Var = this.q0;
            if (s7Var == null || s()) {
                this.r0 = X(f);
                Q1();
            } else {
                setSearchItemVisibility(w0() ? 8 : 4);
                this.r0 = 0.0f;
            }
            L1(false);
            if (f == 1.0f) {
                xoa xoaVar = xoaVarArr[0];
                xoaVarArr[0] = xoaVarArr[1];
                xoaVarArr[1] = xoaVar;
                xoaVar.setVisibility(8);
                if (s7Var != null && this.A0 == 2) {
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
        xoa[] xoaVarArr = this.n0;
        xoa xoaVar = xoaVarArr[0];
        if (xoaVar == null) {
            return null;
        }
        int i = xoaVar.F;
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
                tla.A(T);
            } else if (Y(xoaVarArr[0].F) >= 5 || x0(xoaVarArr[0].F)) {
                tla.E(T);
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
        xoa[] xoaVarArr = this.n0;
        xoa xoaVar = xoaVarArr[0];
        if (xoaVar == null) {
            return null;
        }
        if (this.n1 && m0(xoaVar.F)) {
            return null;
        }
        int i = xoaVarArr[0].F;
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
                tla.A(T);
            } else if (Y(xoaVarArr[0].F) >= 5 || x0(xoaVarArr[0].F)) {
                tla.E(T);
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
        xoa[] xoaVarArr = this.n0;
        xoa xoaVar = xoaVarArr[1];
        if (xoaVar != null && h0(xoaVar.F)) {
            f2 = 0.0f + f;
        }
        xoa xoaVar2 = xoaVarArr[0];
        return (xoaVar2 == null || !h0(xoaVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public void W0() {
        boolean z = w0() || n0();
        wpa wpaVar = this.h0.x;
        if (wpaVar != null) {
            wpaVar.b(z && getClosestTab() == 9);
        }
        wpa wpaVar2 = this.f0.x;
        if (wpaVar2 != null) {
            wpaVar2.b(z && getClosestTab() == 8);
        }
        for (aqa aqaVar : this.o2.values()) {
            zpa zpaVar = aqaVar.c;
            if (zpaVar.s != null) {
                zpaVar.x.b(z && getClosestTab() == aqaVar.a);
            }
        }
        s7 s7Var = this.q0;
        if (s7Var != null) {
            wna wnaVar = this.M0;
            s7Var.setSearchFieldHint(ag6.M0((wnaVar != null && wnaVar.a() && getSelectedTab() == 11) ? 2131745540 : 2131745508, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        xoa[] xoaVarArr = this.n0;
        xoa xoaVar = xoaVarArr[1];
        if (xoaVar != null && t0(xoaVar.F) && xoaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        xoa xoaVar2 = xoaVarArr[0];
        return (xoaVar2 == null || !t0(xoaVar2.F) || xoaVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        ypa A1;
        fdb fdbVar;
        if (!m0(i) || (A1 = A1(i)) == null || (fdbVar = A1.s) == null) {
            return 0;
        }
        return fdbVar.g();
    }

    public final void Y0(int i, long j, e eVar) {
        new c9a(eVar, j, this.p1[1], new pr7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        dna dnaVar = this.c0;
        return (int) ((dnaVar == null || !(x0(i) || i == 8)) ? 0.0f : dnaVar.getVisibilityFactor() * pl.M(40.0f));
    }

    public final void Z0(int i, long j, e eVar) {
        rj.s0(eVar, ag6.M0(2131751555, null), pl.U2(ag6.a0(null, null, 2131744393, getStoriesController().v(i, j))), ag6.M0(2131751555, null), true, new yc2((Object) this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        hvb resourceProvider = eVar.getResourceProvider();
        tf tfVar = new tf((Object) this, j, i, (byte) 6);
        Pattern pattern = rj.a;
        rj.O(context, eVar, ag6.M0(2131744380, null), ag6.M0(2131744379, null), ag6.M0(2131744378, null), v, 12, ag6.M0(2131745952, null), resourceProvider, tfVar);
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Ci));
        hashSet.add(Integer.valueOf(lvb.d6));
        hashSet.add(Integer.valueOf(lvb.Ai));
        hashSet.add(Integer.valueOf(lvb.Bi));
        hashSet.add(Integer.valueOf(lvb.K6));
        hashSet.add(Integer.valueOf(lvb.J6));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.sj));
        hashSet.add(Integer.valueOf(lvb.zi));
        hashSet.add(Integer.valueOf(lvb.A6));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.Z8));
        hashSet.add(Integer.valueOf(lvb.X8));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.m6));
        hashSet.add(Integer.valueOf(lvb.li));
        hashSet.add(Integer.valueOf(lvb.e7));
        hashSet.add(Integer.valueOf(lvb.f7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.x7));
        hashSet.add(Integer.valueOf(lvb.t7));
        hashSet.add(Integer.valueOf(lvb.w7));
        hashSet.add(Integer.valueOf(lvb.be));
        hashSet.add(Integer.valueOf(lvb.nd));
    }

    public final void b1(int i, boolean z) {
        xoa[] xoaVarArr = this.n0;
        if (xoaVarArr[0].F == i) {
            return;
        }
        xoa xoaVar = xoaVarArr[1];
        xoaVar.F = i;
        xoaVar.setVisibility(0);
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
            xoa[] xoaVarArr = this.n0;
            if (i2 >= xoaVarArr.length) {
                break;
            }
            xoa xoaVar = xoaVarArr[i2];
            if (xoaVar != null) {
                int i4 = xoaVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = xoaVarArr[i2].getTranslationX();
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
            xoa[] xoaVarArr = this.n0;
            if (i2 >= xoaVarArr.length) {
                return f;
            }
            xoa xoaVar = xoaVarArr[i2];
            if (xoaVar != null) {
                int i3 = xoaVar.F;
                if ((z && i == 8 && x0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(xoaVarArr[i2].getTranslationX() / getWidth())) + f;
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
    @Override // nt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hna hnaVar;
        e97 e97Var;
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
        joa joaVar;
        hna hnaVar2;
        int i7;
        int i8;
        hna hnaVar3;
        int i9 = rt7.X;
        sd9 sd9Var = this.R;
        sd9 sd9Var2 = this.P;
        ppa ppaVar = this.M;
        sd9 sd9Var3 = this.O;
        sd9 sd9Var4 = this.N;
        e eVar = this.y1;
        kpa kpaVar = this.Q;
        joa joaVar2 = this.K;
        long j = this.m1;
        xoa[] xoaVarArr = this.n0;
        qpa[] qpaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != qpaVarArr[intValue3].p) {
                if (this.x1 == null || !qpaVarArr[intValue3].a.isEmpty() || qpaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    sd9Var = joaVar2;
                } else if (intValue3 == 1) {
                    sd9Var = sd9Var4;
                } else if (intValue3 == 2) {
                    sd9Var = sd9Var3;
                } else if (intValue3 == 3) {
                    sd9Var = ppaVar;
                } else if (intValue3 == 4) {
                    sd9Var = sd9Var2;
                } else if (intValue3 != 5) {
                    sd9Var = intValue3 == 15 ? kpaVar : null;
                }
                if (sd9Var != null) {
                    for (int i10 = 0; i10 < xoaVarArr.length; i10++) {
                        xoa xoaVar = xoaVarArr[i10];
                        if (xoaVar != null && (hnaVar2 = xoaVar.h) != null && hnaVar2.getAdapter() == sd9Var) {
                            xoaVarArr[i10].h.G0();
                        }
                    }
                    sd9Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = uh3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                qpaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                sd9Var = joaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                sd9Var = sd9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                sd9Var = sd9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                sd9Var = ppaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                sd9Var = sd9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                sd9Var = kpaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                sd9Var = null;
            }
            int size2 = qpaVarArr[i7].a.size();
            if (sd9Var != null) {
                i8 = sd9Var.b();
                if (sd9Var instanceof od9) {
                    ((od9) sd9Var).L();
                }
            } else {
                i8 = 0;
            }
            qpaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    e97 e97Var2 = (e97) arrayList.get(size3);
                    if (qpaVarArr[i7].a(e97Var2, i11, r13, B)) {
                        sparseBooleanArray.put(e97Var2.f1(), r13);
                        qpa qpaVar = qpaVarArr[i7];
                        int i12 = qpaVar.m - r13;
                        qpaVar.m = i12;
                        if (i12 < 0) {
                            qpaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                qpaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                qpa qpaVar2 = qpaVarArr[i7];
                if (qpaVar2.l) {
                    qpaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    e97 e97Var3 = (e97) arrayList.get(i13);
                    if (qpaVarArr[i7].a(e97Var3, i11, r12, B)) {
                        sparseBooleanArray.put(e97Var3.f1(), true);
                        qpa qpaVar3 = qpaVarArr[i7];
                        int i14 = qpaVar3.n - 1;
                        qpaVar3.n = i14;
                        if (i14 < 0) {
                            qpaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                qpa qpaVar4 = qpaVarArr[i7];
                if (qpaVar4.o && qpaVar4.a.size() > 0) {
                    qpa qpaVar5 = qpaVarArr[i7];
                    qpaVar5.k = ((e97) qpaVar5.a.get(0)).f1();
                }
                qpaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                qpa qpaVar6 = qpaVarArr[i7];
                if (qpaVar6.i[i11]) {
                    int size4 = qpaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += qpaVarArr[i7].m;
                    }
                    qpaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                qpa qpaVar7 = qpaVarArr[i7];
                if (qpaVar7.i[i11] && this.f1 != 0) {
                    qpaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, qpaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), qpaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (sd9Var != null) {
                hna hnaVar4 = null;
                for (int i16 = 0; i16 < xoaVarArr.length; i16++) {
                    xoa xoaVar2 = xoaVarArr[i16];
                    if (xoaVar2 != null && (hnaVar3 = xoaVar2.h) != null && hnaVar3.getAdapter() == sd9Var) {
                        hna hnaVar5 = xoaVarArr[i16].h;
                        hnaVar5.G0();
                        hnaVar4 = hnaVar5;
                    }
                }
                int b = sd9Var.b();
                if (sd9Var != joaVar2) {
                    try {
                        sd9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (joaVar2.b() == i8) {
                    pl.X3(hnaVar4);
                } else {
                    joaVar2.f();
                }
                if (!qpaVarArr[i15].a.isEmpty() || qpaVarArr[i15].g) {
                    if (hnaVar4 != null && (sd9Var == joaVar2 || b >= i8)) {
                        j(hnaVar4, i8, sparseBooleanArray);
                    }
                } else if (hnaVar4 != null) {
                    j(hnaVar4, i8, sparseBooleanArray);
                }
                if (hnaVar4 != null && !qpaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (xoaVarArr[i17].F == 0) {
                                ((g96) hnaVar4.getLayoutManager()).g1(joaVar2.L(0), 0);
                            }
                        }
                    } else {
                        i1();
                    }
                }
            }
            qpa qpaVar8 = qpaVarArr[i15];
            if (qpaVar8.o) {
                if (qpaVar8.a.size() == 0) {
                    L0(i15);
                } else {
                    qpaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == rt7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat M0 = uh3.y(j) ? eVar.getMessagesController().M0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (ne2.T(M0)) {
                if (longValue2 == 0 && this.f1 != 0) {
                    i5 = 1;
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    size = arrayList2.size();
                    int i18 = -1;
                    i6 = 0;
                    z3 = false;
                    while (true) {
                        joaVar = joaVar2;
                        if (i6 < size) {
                            break;
                        }
                        int i19 = 0;
                        while (i19 < qpaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (qpaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
                                i18 = i19;
                                z3 = true;
                            }
                            i19++;
                            arrayList2 = arrayList3;
                        }
                        i6++;
                        joaVar2 = joaVar;
                    }
                    if (z3) {
                        this.e1 = true;
                        if (joaVar != null) {
                            joaVar.f();
                        }
                        if (sd9Var4 != null) {
                            sd9Var4.f();
                        }
                        if (sd9Var3 != null) {
                            sd9Var3.f();
                        }
                        if (ppaVar != null) {
                            ppaVar.X(false);
                        }
                        if (sd9Var2 != null) {
                            sd9Var2.f();
                        }
                        if (kpaVar != null) {
                            kpaVar.f();
                        }
                        if (sd9Var != null) {
                            sd9Var.f();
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
                joaVar = joaVar2;
                if (i6 < size) {
                }
                i6++;
                joaVar2 = joaVar;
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
            boolean B2 = uh3.B(j);
            int i20 = 0;
            boolean z4 = false;
            while (i20 < arrayList4.size()) {
                e97 e97Var4 = (e97) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (e97.o1(e97Var4.k) == null || e97Var4.n5()) {
                    i4 = i20;
                } else {
                    int h0 = sw6.h0(e97Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    qpa qpaVar9 = qpaVarArr[h0];
                    if (qpaVar9.l) {
                        z = z4;
                        if (qpaVar9.a(e97Var4, e97.B0(e97Var4.k) == j ? 0 : 1, true, B2)) {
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
                while (i21 < xoaVarArr.length) {
                    int i22 = xoaVarArr[i21].F;
                    sd9 sd9Var5 = i22 == 0 ? joaVar2 : i22 == z6 ? sd9Var4 : i22 == 2 ? sd9Var3 : i22 == 3 ? ppaVar : i22 == 4 ? sd9Var2 : i22 == 5 ? sd9Var : i22 == 15 ? kpaVar : null;
                    if (sd9Var5 != null) {
                        sd9Var5.b();
                        joaVar2.f();
                        sd9Var4.f();
                        sd9Var3.f();
                        ppaVar.X(false);
                        sd9Var2.f();
                        kpaVar.f();
                        sd9Var.f();
                    }
                    i21++;
                    z6 = true;
                }
                S1(z6);
                return;
            }
            return;
        }
        if (i == rt7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (qpa qpaVar10 : qpaVarArr) {
                    qpaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = rt7.j2;
        int i25 = rt7.h2;
        int i26 = rt7.i2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((e97) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < xoaVarArr.length; i27++) {
                        int childCount = xoaVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = xoaVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof qla) {
                                qla qlaVar = (qla) childAt;
                                if (qlaVar.getMessage() != null) {
                                    qlaVar.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i29 = 0; i29 < xoaVarArr.length; i29++) {
                xoa xoaVar3 = xoaVarArr[i29];
                if (xoaVar3 != null && (hnaVar = xoaVar3.h) != null) {
                    int childCount2 = hnaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = xoaVarArr[i29].h.getChildAt(i30);
                        if (childAt2 instanceof qla) {
                            qla qlaVar2 = (qla) childAt2;
                            if (qlaVar2.getMessage() != null) {
                                qlaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == rt7.C5) {
            fdb fdbVar = (fdb) objArr[0];
            moa moaVar = this.f0;
            if (moaVar == null || fdbVar != moaVar.s) {
                xma xmaVar = this.h0;
                if (xmaVar == null || fdbVar != xmaVar.s) {
                    Iterator it = this.o2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        aqa aqaVar = (aqa) it.next();
                        if (aqaVar.c.s == fdbVar) {
                            i3 = aqaVar.a;
                            break;
                        }
                    }
                } else {
                    i3 = 9;
                }
            } else {
                i3 = 8;
            }
            xoa R = R(i3);
            if (R != null) {
                if (R.b != (fdbVar.g() > 0)) {
                    R.b = fdbVar.g() > 0;
                    I1(R, true);
                }
            }
            if (R != null) {
                pl.r2(R.h);
                if (R.h.getLayoutManager() instanceof g96) {
                    td9 td9Var = R.h;
                    A(R, td9Var, (g96) td9Var.getLayoutManager());
                }
            }
            roa roaVar = this.G1;
            if (roaVar != null) {
                roaVar.W();
                return;
            }
            return;
        }
        if (i == rt7.A5) {
            for (xoa xoaVar4 : xoaVarArr) {
                if (xoaVar4 != null && xoaVar4.h != null && m0(xoaVar4.F)) {
                    if (!o0() || xoaVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < xoaVar4.h.getChildCount(); i31++) {
                            View childAt3 = xoaVar4.h.getChildAt(i31);
                            if (childAt3 instanceof fqa) {
                                fqa fqaVar = (fqa) childAt3;
                                un unVar = fqaVar.O;
                                if (!fqaVar.e0 || (e97Var = fqaVar.n) == null || (storyItem = e97Var.l) == null || (storyViews = storyItem.views) == null) {
                                    fqaVar.M = false;
                                    unVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    fqaVar.M = i32 > 0;
                                    unVar.t(pl.p0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        pl.r2(xoaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == rt7.i3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i33 = rt7.j3;
        mpa mpaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                mpaVar.F(true);
                S1(true);
                z();
                W0();
                return;
            }
            return;
        }
        if (i == rt7.r) {
            mpaVar.F(true);
            return;
        }
        if (i == rt7.J3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == rt7.a4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                poa poaVar = this.d0;
                if (poaVar != null) {
                    TLRPC.ChatFull chatFull = poaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < poaVar.d.participants.participants.size(); i34++) {
                            poaVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (xoa xoaVar5 : xoaVarArr) {
                        if (xoaVar5.F == 7) {
                            pl.X3(xoaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == rt7.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < xoaVarArr.length; i35++) {
                if (xoaVarArr[i35].h.getAdapter() == kpaVar) {
                    hna hnaVar6 = xoaVarArr[i35].h;
                    ArrayList arrayList6 = kpaVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        e97 e97Var5 = (e97) arrayList6.get(i36);
                        if (e97Var5 != null && e97Var5.E1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = e97Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                e97.e6(tL_messageMediaPoll, pollResults);
                                kpaVar.g(i36);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zna znaVar = this.L0;
        if (znaVar != null) {
            canvas.save();
            canvas.translate(znaVar.getX(), znaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        vna vnaVar = this.U0;
        if (vnaVar != null) {
            int i = vnaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(vnaVar.getX(), vnaVar.getY());
                vnaVar.setDrawOverlay(true);
                vnaVar.draw(canvas);
                vnaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.e2 && (view instanceof xoa) && this.i2 < this.g2) {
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
        xoa[] xoaVarArr = this.n0;
        float top = xoaVarArr[0].getTop();
        dna dnaVar = this.c0;
        if (dnaVar != null && ((i = xoaVarArr[0].F) == 8 || x0(i))) {
            top -= dnaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + pl.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final int e0(int i) {
        hvb hvbVar = this.I1;
        return hvbVar != null ? hvbVar.i(i) : lvb.w0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        moa moaVar = this.f0;
        if (moaVar == null || moaVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().n4.A2.f()) {
            a10.v(ag6.G(eVar.getMessagesController().n4.A2.f(), "StoriesPinLimit", new Object[0]), c41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        fdb fdbVar = moaVar.s;
        int i = fdbVar.c;
        ArrayList arrayList2 = fdbVar.g;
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
        boolean z3 = arrayList3.size() > kh7.s1(i).n4.A2.f();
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
                fdbVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = kh7.s1(i).j1(fdbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new ng2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            a10.v(ag6.G(eVar.getMessagesController().n4.A2.f(), "StoriesPinLimit", new Object[0]), c41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            c41.b0(eVar).I(R.raw.ic_pin, pl.U2(ag6.G(arrayList.size(), "StoriesPinned", new Object[0])), ag6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            a10.v(ag6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), c41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final void f(View view) {
        xoa[] xoaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(xoaVarArr[0]), indexOfChild(xoaVarArr[1])) + 1, j0f.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final boolean f1(MotionEvent motionEvent, boolean z) {
        xoa xoaVar;
        zma zmaVar;
        int closestTab = getClosestTab();
        zna znaVar = this.L0;
        int i = -1;
        int i2 = znaVar.P.get(znaVar.n + (z ? 1 : -1), -1);
        dna dnaVar = this.c0;
        if (dnaVar != null) {
            if (x0(closestTab) || closestTab == 8) {
                lqc lqcVar = dnaVar.b;
                i = lqcVar.c0.get(lqcVar.G + (z ? 1 : -1), -1);
            } else if (x0(i2) || i2 == 8) {
                i = dnaVar.getCurrentAlbumId();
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
                xoa[] xoaVarArr = this.n0;
                xoa xoaVar2 = xoaVarArr[0];
                if (xoaVar2 != null && xoaVar2.F == 13 && (zmaVar = this.a0) != null) {
                    sr0 sr0Var = zmaVar.n;
                    if (!z) {
                    }
                }
                xoa xoaVar3 = xoaVarArr[0];
                ana anaVar = this.b0;
                if (xoaVar3 != null && xoaVar3.F == 14 && anaVar != null) {
                    sr0 sr0Var2 = anaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (xoaVar = xoaVarArr[0]) == null || xoaVar.F != 13) && ((anaVar == null || !anaVar.h()) && (dnaVar == null || !dnaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    znaVar.setEnabled(false);
                    xoa xoaVar4 = xoaVarArr[1];
                    xoaVar4.F = i2;
                    xoaVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        xoaVarArr[1].setTranslationX(xoaVarArr[0].getMeasuredWidth());
                    } else {
                        xoaVarArr[1].setTranslationX(-xoaVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) ag6.M0(2131746376, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new no2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) ag6.M0(2131744407, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        e97 e97Var;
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
                if (num.intValue() > 0 && (e97Var = (e97) sparseArrayArr[i].get(num.intValue())) != null && (message = e97Var.k) != null && message.noforwards) {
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

    public SparseArray<e97> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        xoa xoaVar;
        xoa xoaVar2;
        fdb fdbVar;
        fdb fdbVar2;
        float f = 1.0f;
        xoa[] xoaVarArr = this.n0;
        if (xoaVarArr != null && (xoaVar = xoaVarArr[0]) != null && (xoaVar2 = xoaVarArr[1]) != null && xoaVar.w != null && xoaVar2.w != null) {
            int i = xoaVar.F;
            int i2 = xoaVar2.F;
            boolean z = x0(i) || i == 8;
            boolean z2 = x0(i2) || i2 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - xoaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - xoaVarArr[1].w.getVisibilityFactor();
                ypa A1 = A1(xoaVarArr[0].F);
                if (i == 8 || (A1 != null && (fdbVar2 = A1.s) != null && fdbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                ypa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (fdbVar = A12.s) == null || fdbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return pl.T1(visibilityFactor, f, Math.abs(xoaVarArr[0].getTranslationX() / xoaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        xoa[] xoaVarArr = this.n0;
        xoa xoaVar = xoaVarArr[1];
        if (xoaVar != null && xoaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return xoaVarArr[1].F;
            }
            if (Math.abs(xoaVarArr[1].getTranslationX()) < xoaVarArr[1].getMeasuredWidth() / 2.0f) {
                return xoaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public td9 getCurrentListView() {
        koa koaVar;
        xoa xoaVar = this.n0[0];
        int i = xoaVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (koaVar = this.W) == null) ? xoaVar.h : koaVar.a.A0;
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

    public s7 getSearchItem() {
        return this.q0;
    }

    public x89 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSectionContentAboveTop() {
        if (this.e2) {
            return Math.min(this.i2, this.g2);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        dna dnaVar = this.c0;
        if (dnaVar != null && currentTabId == 8) {
            int currentAlbumId = dnaVar.getCurrentAlbumId();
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
            xoa[] xoaVarArr = this.n0;
            if (i >= xoaVarArr.length) {
                return f;
            }
            xoa xoaVar = xoaVarArr[i];
            if (xoaVar != null) {
                f = ((1.0f - Math.abs(xoaVar.getTranslationX() / getWidth())) * xoaVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<lwb> getThemeDescriptions() {
        ArrayList<lwb> arrayList = new ArrayList<>();
        arrayList.add(new lwb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.z6));
        int i = lvb.z8;
        arrayList.add(new lwb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        s7 s7Var = this.x0;
        if (s7Var != null) {
            arrayList.add(new lwb(s7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        }
        s7 s7Var2 = this.w0;
        if (s7Var2 != null) {
            arrayList.add(new lwb(s7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = lvb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new lwb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (kwb) null, i2));
        arrayList.add(new lwb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        arrayList.add(new lwb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (kwb) null, lvb.xi));
        zna znaVar = this.L0;
        arrayList.add(new lwb(znaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.wi));
        arrayList.add(new lwb(znaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.vi));
        arrayList.add(new lwb(znaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.yi));
        vna vnaVar = this.U0;
        if (vnaVar != null) {
            arrayList.add(new lwb(vnaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (kwb) null, lvb.v7));
            arrayList.add(new lwb(vnaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (kwb) null, lvb.u7));
            arrayList.add(new lwb(vnaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (kwb) null, lvb.y7));
            arrayList.add(new lwb(vnaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (kwb) null, lvb.A7));
        }
        final int i3 = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i3 >= xoaVarArr.length) {
                return arrayList;
            }
            kwb kwbVar = new kwb() { // from class: pma
                @Override // kwb
                public final void b() {
                    xoa[] xoaVarArr2 = bqa.this.n0;
                    int i4 = i3;
                    hna hnaVar = xoaVarArr2[i4].h;
                    if (hnaVar != null) {
                        int childCount = hnaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = xoaVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof gqa) {
                                gqa gqaVar = (gqa) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    gqaVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof t19) {
                                ((t19) childAt).y(0);
                            } else if (childAt instanceof kic) {
                                ((kic) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // kwb
                public final void a(float f) {
                }
            };
            arrayList.add(new lwb(xoaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.s8));
            arrayList.add(new lwb(xoaVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.i6));
            arrayList.add(new lwb(xoaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.c7));
            int i4 = lvb.h6;
            arrayList.add(new lwb(xoaVarArr[i3].h, 0, new Class[]{ff6.class}, new String[]{"progressBar"}, (Drawable[]) null, (kwb) null, i4));
            arrayList.add(new lwb(xoaVarArr[i3].h, 0, new Class[]{kic.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, kwbVar, lvb.n6));
            arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.O7));
            arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.P7));
            arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.Q7));
            arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.R7));
            arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.S7));
            arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.T7));
            arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, kwbVar, lvb.U7));
            int i5 = lvb.i7;
            arrayList.add(new lwb(xoaVarArr[i3].h, TLObject.FLAG_13, new Class[]{vla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i5));
            int i6 = lvb.k7;
            arrayList.add(new lwb(xoaVarArr[i3].h, TLObject.FLAG_14, new Class[]{vla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i6));
            arrayList.add(new lwb(xoaVarArr[i3].h, 8, new Class[]{vla.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (kwb) null, lvb.qj));
            arrayList.add(new lwb(xoaVarArr[i3].h, 0, new Class[]{ff6.class}, new String[]{"progressBar"}, (Drawable[]) null, (kwb) null, i4));
            arrayList.add(new lwb(xoaVarArr[i3].h, TLObject.FLAG_13, new Class[]{qla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i5));
            arrayList.add(new lwb(xoaVarArr[i3].h, TLObject.FLAG_14, new Class[]{qla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i6));
            arrayList.add(new lwb(xoaVarArr[i3].h, TLObject.FLAG_13, new Class[]{yla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i5));
            arrayList.add(new lwb(xoaVarArr[i3].h, TLObject.FLAG_14, new Class[]{yla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i6));
            arrayList.add(new lwb(xoaVarArr[i3].h, TLObject.FLAG_13, new Class[]{gqa.class}, (Paint) null, (Drawable[]) null, kwbVar, i5));
            arrayList.add(new lwb(xoaVarArr[i3].h, TLObject.FLAG_14, new Class[]{gqa.class}, (Paint) null, (Drawable[]) null, kwbVar, i6));
            arrayList.add(new lwb(xoaVarArr[i3].h, 0, new Class[]{sy2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (kwb) null, lvb.Ci));
            arrayList.add(new lwb(xoaVarArr[i3].h, TLObject.FLAG_13, new Class[]{sy2.class}, (Paint) null, (Drawable[]) null, kwbVar, i5));
            arrayList.add(new lwb(xoaVarArr[i3].h, TLObject.FLAG_14, new Class[]{sy2.class}, (Paint) null, (Drawable[]) null, kwbVar, i6));
            arrayList.add(new lwb(xoaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (kwb) null, lvb.b7));
            arrayList.add(new lwb(xoaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.G6));
            arrayList.add(new lwb(xoaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.y6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.r2;
    }

    public final void h(apa apaVar, e eVar, long j, int i) {
        String p = j > 0 ? bjc.p(kh7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : ne2.K(kh7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        wx6.v(sb, kh7.s1(eVar.getCurrentAccount()).P2, "/", p, "/a/");
        sb.append(i);
        apaVar.X(R.drawable.media_share, new ts9(this, sb.toString(), eVar, (byte) 20), ag6.M0(2131744386, null), false, true);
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

    public final void h1(yd9 yd9Var) {
        if (yd9Var instanceof vpa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (yd9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        kpa kpaVar = this.Q;
        if (yd9Var == kpaVar) {
            kpaVar.r = null;
        }
    }

    public final void i(apa apaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = apaVar.X(R.drawable.msg_zoomin, new Runnable(this) { // from class: kma
            public final /* synthetic */ bqa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                bqa bqaVar = this.b;
                switch (b2) {
                    case 0:
                        bqaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        bqaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, ag6.M0(2131748393, null), false, false);
        final byte b2 = 1;
        viewArr[1] = apaVar.X(R.drawable.msg_zoomout, new Runnable(this) { // from class: kma
            public final /* synthetic */ bqa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                bqa bqaVar = this.b;
                switch (b22) {
                    case 0:
                        bqaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        bqaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, ag6.M0(2131748392, null), false, false);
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
        ana anaVar = this.b0;
        if (anaVar != null && anaVar.h()) {
            return anaVar.g();
        }
        dna dnaVar = this.c0;
        if (dnaVar == null || !dnaVar.f) {
            return false;
        }
        if (dnaVar.a()) {
            return true;
        }
        ypa reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.N1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void i1() {
        int i;
        int i2 = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i2 >= xoaVarArr.length) {
                return;
            }
            hna hnaVar = xoaVarArr[i2].h;
            if (hnaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < hnaVar.getChildCount(); i5++) {
                    View childAt = hnaVar.getChildAt(i5);
                    if (childAt instanceof fqa) {
                        fqa fqaVar = (fqa) childAt;
                        int messageId = fqaVar.getMessageId();
                        i4 = fqaVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof vla) {
                        vla vlaVar = (vla) childAt;
                        int f1 = vlaVar.getMessage().f1();
                        i4 = vlaVar.getTop();
                        i3 = f1;
                    }
                    if (childAt instanceof qla) {
                        qla qlaVar = (qla) childAt;
                        i3 = qlaVar.getMessage().f1();
                        i4 = qlaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = xoaVarArr[i2].F;
                    int i7 = -1;
                    if (m0(i6)) {
                        ypa A1 = A1(i6);
                        if (A1 != null && A1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= A1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((e97) A1.s.i.get(i8)).f1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        qpa[] qpaVarArr = this.w1;
                        if (i6 < qpaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= qpaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((e97) qpaVarArr[i6].a.get(i9)).f1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = qpaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((g96) hnaVar.getLayoutManager()).g1(i, (-xoaVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            xoa xoaVar = xoaVarArr[i2];
                            xoaVar.r.g1(i, (-xoaVar.h.getPaddingTop()) + i4);
                        }
                    }
                }
            }
            i2++;
        }
    }

    public final void j(hna hnaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = hnaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = hnaVar.getChildAt(i2);
            if (childAt instanceof vn4) {
                view = childAt;
            }
        }
        if (view != null) {
            hnaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new eoa(this, hnaVar, sparseBooleanArray, (vn4) view, i));
    }

    public final void j0() {
        pl.r(this.P0);
        em1 em1Var = this.N0;
        if (em1Var.getTag() == null) {
            return;
        }
        em1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(em1Var, (Property<em1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(em1Var, (Property<em1, Float>) View.TRANSLATION_Y, (-pl.M(48.0f)) + this.R0));
        this.O0.setInterpolator(j63.g);
        this.O0.addListener(new coa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        zna znaVar;
        if (this.R1 || (znaVar = this.L0) == null) {
            return;
        }
        znaVar.g(null, i, znaVar.Q.get(i));
    }

    @Override // ih3
    public final void k(mh3 mh3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(mh3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        ujb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = mh3Var.getDialogId();
        udb a = udb.a((td9) mh3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? pl.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    public final void k1(float f, int i) {
        zna znaVar = this.L0;
        if (znaVar != null) {
            znaVar.i(f, x0(i) ? 8 : i);
        }
        dna dnaVar = this.c0;
        if (dnaVar != null) {
            lqc lqcVar = dnaVar.b;
            if (x0(i)) {
                lqcVar.g(f, x1(i));
            } else if (i == 8) {
                lqcVar.g(f, 0);
            }
        }
    }

    @Override // ih3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof ui5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i >= xoaVarArr.length) {
                if (this.G == 0) {
                    poa poaVar = this.d0;
                    poaVar.d = chatFull;
                    poaVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < xoaVarArr.length; i2++) {
                    xoa xoaVar = xoaVarArr[i2];
                    if (xoaVar.F == 7 && xoaVar.h.getAdapter() != null) {
                        pl.r2(xoaVarArr[i2].h);
                    }
                }
                return;
            }
            xoa xoaVar2 = xoaVarArr[i];
            if (xoaVar2.F == 7 && xoaVar2.h.getAdapter() != null && xoaVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void m(boolean z) {
        x89 x89Var = this.v0;
        if (x89Var == null || this.b2 == z) {
            return;
        }
        this.b2 = z;
        if (z || x89Var.getAnimatedDrawable().b0 >= 20) {
            x89Var.getAnimatedDrawable().L(this.b2 ? 50 : 100);
        } else {
            x89Var.getAnimatedDrawable().L(0);
        }
        x89Var.getAnimatedDrawable().start();
    }

    public final void m1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.e2 = true;
        this.f2 = i;
        this.g2 = i2;
        this.h2 = i3;
        this.d2 = i4;
        p();
        ana anaVar = this.b0;
        if (anaVar != null) {
            if (anaVar.M != i2 || anaVar.N != i3) {
                anaVar.M = i2;
                anaVar.N = i3;
                anaVar.setClipChildren(i2 == 0 && i3 == 0);
                anaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                anaVar.p();
            }
            K1();
        }
        for (xoa xoaVar : this.n0) {
            if (xoaVar != null) {
                xoaVar.setClipChildren(false);
                M1(xoaVar);
                setPageOverscan(xoaVar.h);
                setPageOverscan(xoaVar.n);
                int paddingTop = xoaVar.h.getPaddingTop();
                hna hnaVar = xoaVar.h;
                int paddingLeft = hnaVar.getPaddingLeft();
                hna hnaVar2 = xoaVar.h;
                int V = V(xoaVar.F);
                hnaVar2.h3 = V;
                int paddingRight = xoaVar.h.getPaddingRight();
                hna hnaVar3 = xoaVar.h;
                int U = U(w0());
                hnaVar3.i3 = U;
                hnaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - xoaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    pl.K(xoaVar.h, new fma(xoaVar, paddingTop2, b));
                }
                xoaVar.w.setPadding(0, i, 0, i4);
                koa koaVar = this.W;
                if (koaVar != null && koaVar.getParent() == xoaVar) {
                    o1(pl.M(56.0f) + i, koaVar);
                }
                zma zmaVar = this.a0;
                if (zmaVar != null && zmaVar.getParent() == xoaVar) {
                    o1(i, zmaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        xoa R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.G0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            woa woaVar = R.n;
            if (m0) {
                woaVar.setAdapter(B1(this.s1));
            } else {
                woaVar.setAdapter(this.L);
            }
            woa woaVar2 = R.n;
            int paddingLeft = woaVar2.getPaddingLeft();
            woa woaVar3 = R.n;
            int V = V(R.F);
            woaVar3.h3 = V;
            int paddingRight = R.n.getPaddingRight();
            woa woaVar4 = R.n;
            int U = U(w0());
            woaVar4.i3 = U;
            woaVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.c0();
            int i3 = 0;
            while (true) {
                xoa[] xoaVarArr = this.n0;
                if (i3 >= xoaVarArr.length) {
                    break;
                }
                xoa xoaVar = xoaVarArr[i3];
                if (xoaVar != null && ((i2 = xoaVar.F) == 0 || m0(i2))) {
                    pl.X3(xoaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new yna(this, R, b));
            ofFloat.addListener(new kx0(this, m0(R.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(j63.f);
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
        nsa nsaVar = this.I;
        if (nsaVar != null) {
            nsaVar.Y(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        return j > 0 && (X1 = kh7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i >= xoaVarArr.length) {
                return;
            }
            hna hnaVar = xoaVarArr[i].h;
            if (hnaVar != null) {
                hnaVar.getViewTreeObserver().addOnPreDrawListener(new foa(this, i, b));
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
        bqa bqaVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        roa roaVar = this.G1;
        int height = roaVar.e() != null ? roaVar.e().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt == null || childAt.getVisibility() == 8) {
                bqaVar = this;
                i3 = i;
            } else if (childAt instanceof xoa) {
                bqaVar = this;
                i3 = i;
                bqaVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                hna hnaVar = ((xoa) childAt).h;
                hnaVar.setPadding(0, hnaVar.f3, 0, hnaVar.g3);
            } else {
                bqaVar = this;
                i3 = i;
                i4 = i2;
                bqaVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = bqaVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = bqaVar;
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
                    ok5 ok5Var = this.H1;
                    if (ok5Var != null) {
                        ok5Var.f(true);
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
                    xoa[] xoaVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!f1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            xoaVarArr[0].setTranslationX(0.0f);
                            xoaVarArr[1].setTranslationX(this.k1 ? xoaVarArr[0].getMeasuredWidth() : -xoaVarArr[0].getMeasuredWidth());
                            k1(0.0f, xoaVarArr[1].F);
                            X0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= pl.b1(true, 0.3f) && Math.abs(x) > abs) {
                            f1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        xoaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            xoaVarArr[1].setTranslationX(xoaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            xoaVarArr[1].setTranslationX(x - xoaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / xoaVarArr[0].getMeasuredWidth();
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
                        k1(abs2, xoaVarArr[1].F);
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
        return ne2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
    }

    public void p1(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            U0();
            nsa nsaVar = this.I;
            if (nsaVar != null) {
                if (z) {
                    R1();
                    nsaVar.f0();
                } else {
                    nsaVar.L();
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
            this.T1.addListener(new b8a((byte) 2, this, z));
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
            TLRPC.User X1 = kh7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            xoa[] xoaVarArr = this.n0;
            if (i >= xoaVarArr.length) {
                return false;
            }
            xoa xoaVar = xoaVarArr[i];
            if (xoaVar != null) {
                hna hnaVar = xoaVar.h;
                if (hnaVar != null && hnaVar.e0()) {
                    return true;
                }
                woa woaVar = xoaVarArr[i].n;
                if (woaVar != null && woaVar.e0()) {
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
        xoa R;
        bpa bpaVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && m0(i) && Y(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        qpa[] qpaVarArr = this.w1;
        if (z && (R = R(0)) != null) {
            ArrayList arrayList = qpaVarArr[0].e;
            int K0 = R.x.K0();
            if (K0 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        bpaVar = null;
                        break;
                    } else {
                        if (K0 <= ((bpa) arrayList.get(i3)).b) {
                            bpaVar = (bpa) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
                if (bpaVar == null) {
                    bpaVar = (bpa) a10.g(1, arrayList);
                }
                if (bpaVar != null) {
                    i2 = bpaVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    k91 k91Var = new k91(qpaVarArr[0].q, i2, bundle);
                    k91Var.N = new ct8(this, (byte) 13);
                    this.y1.presentFragment(k91Var);
                }
            }
        }
        i2 = 0;
        if (i != 9) {
        }
        k91 k91Var2 = new k91(qpaVarArr[0].q, i2, bundle);
        k91Var2.N = new ct8(this, (byte) 13);
        this.y1.presentFragment(k91Var2);
    }

    public boolean s() {
        return !(this instanceof ui5);
    }

    public final boolean s0() {
        ana anaVar = this.b0;
        if (anaVar != null && anaVar.h()) {
            return true;
        }
        dna dnaVar = this.c0;
        return dnaVar != null && dnaVar.f;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        dna dnaVar = this.c0;
        if (x1 != i) {
            if (dnaVar != null) {
                dnaVar.b.e(i, dnaVar.d.i(i));
                return;
            }
            return;
        }
        dnaVar.setReorderingAlbums(true);
        aqa y1 = y1(i);
        zpa zpaVar = y1.c;
        xoa R = R(y1.a);
        if (R == null) {
            return;
        }
        hna hnaVar = R.h;
        for (int i2 = 0; i2 < hnaVar.getChildCount(); i2++) {
            View childAt = hnaVar.getChildAt(i2);
            if (childAt instanceof fqa) {
                ((fqa) childAt).l(true, true);
            }
        }
        if (zpaVar != null) {
            if (!zpaVar.y) {
                zpaVar.y = true;
            }
            this.N1 = zpaVar.P();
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
                    qpa[] qpaVarArr = this.w1;
                    if (i >= qpaVarArr.length) {
                        break;
                    }
                    if (qpaVarArr[i].b[1].size() == 0) {
                        qpa qpaVar = qpaVarArr[i];
                        qpaVar.j[1] = this.g1.migrated_from_max_id;
                        qpaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        zna znaVar = this.L0;
        if (znaVar != null) {
            znaVar.setInitialTabId(n0() ? 9 : 8);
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

    public void setForwardRestrictedHint(ok5 ok5Var) {
        this.H1 = ok5Var;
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
            xoa[] xoaVarArr = this.n0;
            if (i5 >= xoaVarArr.length) {
                break;
            }
            xoaVarArr[i5].setTranslationY(this.Q1);
            i5++;
        }
        ul3 ul3Var = this.S0;
        if (ul3Var == null) {
            vna vnaVar = this.U0;
            if (vnaVar != null) {
                vnaVar.setTranslationY(pl.M(48.0f) + i2);
            }
        } else if (ul3Var != null) {
            ul3Var.setTranslationY(this.Q1);
        }
        this.R0 = i2;
        em1 em1Var = this.N0;
        em1Var.setTranslationY((em1Var.getTag() == null ? -pl.M(48.0f) : 0) + this.R0);
    }

    public void setPagesGlassEngine(n25 n25Var) {
        this.j2 = n25Var;
        ana anaVar = this.b0;
        if (anaVar != null) {
            anaVar.setGlassEngine(n25Var);
        }
        for (xoa xoaVar : this.n0) {
            if (xoaVar != null) {
                xoaVar.h.setCaptureSectionsDecoratorAllowed(true);
                n25Var.b(xoaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            xoa[] xoaVarArr = this.n0;
            if (xoaVarArr != null) {
                for (xoa xoaVar : xoaVarArr) {
                    if (xoaVar != null) {
                        hna hnaVar = xoaVar.h;
                        int paddingLeft = hnaVar.getPaddingLeft();
                        hna hnaVar2 = xoaVar.h;
                        int i2 = hnaVar2.f3;
                        int paddingRight = hnaVar2.getPaddingRight();
                        hna hnaVar3 = xoaVar.h;
                        int U = U(w0());
                        hnaVar3.i3 = U;
                        hnaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
            xoa[] xoaVarArr = this.n0;
            if (i >= xoaVarArr.length) {
                return;
            }
            I1(xoaVarArr[i], true);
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
            xoa[] xoaVarArr = this.n0;
            if (i2 >= xoaVarArr.length) {
                break;
            }
            float f = (-(getMeasuredHeight() - Math.max(i, pl.M(xoaVarArr[i2].F == 8 ? 280.0f : 120.0f)))) / 2.0f;
            xoaVarArr[i2].w.setTranslationY(f);
            xoaVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        zma zmaVar = this.a0;
        if (zmaVar != null) {
            zmaVar.setVisibleHeight(i);
        }
        ana anaVar = this.b0;
        if (anaVar != null) {
            anaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        xoa xoaVar;
        xoa[] xoaVarArr = this.n0;
        if (xoaVarArr != null && (xoaVar = xoaVarArr[0]) != null) {
            boolean m0 = m0(xoaVar.F);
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
        xoa[] xoaVarArr;
        xoa xoaVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            xoaVarArr = this.n0;
            if (i >= xoaVarArr.length) {
                xoaVar = null;
                break;
            }
            int i2 = xoaVarArr[i].F;
            if (i2 == 0 || m0(i2)) {
                break;
            } else {
                i++;
            }
        }
        xoaVar = xoaVarArr[i];
        if (xoaVar != null) {
            int i3 = xoaVar.F;
            this.s1 = i3;
            boolean m0 = m0(i3);
            int[] iArr = this.p1;
            int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
            this.t1 = T;
            if (T != iArr[m0 ? 1 : 0]) {
                if (this.n1 && m0(this.s1)) {
                    return;
                }
                xoaVar.n.setVisibility(0);
                boolean m02 = m0(this.s1);
                woa woaVar = xoaVar.n;
                if (m02) {
                    woaVar.setAdapter(B1(this.s1));
                } else {
                    woaVar.setAdapter(this.L);
                }
                woa woaVar2 = xoaVar.n;
                woaVar2.setPadding(woaVar2.getPaddingLeft(), V(this.s1), xoaVar.n.getPaddingRight(), U(w0()));
                xoaVar.r.x1(T);
                xoaVar.n.c0();
                xoaVar.r.O = new xna(this, xoaVar, objArr == true ? 1 : 0);
                pl.X3(xoaVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (xoa xoaVar2 : xoaVarArr) {
                    if (xoaVar2.F == this.s1) {
                        xoaVar2.r.g1(this.s, this.w - xoaVar2.n.getPaddingTop());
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
            xoa[] xoaVarArr = this.n0;
            if (i >= xoaVarArr.length) {
                return;
            }
            int childCount = xoaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = xoaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof sy2) {
                    ImageReceiver photoImage = ((sy2) childAt).getPhotoImage();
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

    @Override // evb
    public final void updateColors() {
        try {
            this.J1.a(e0(lvb.d6));
            ee0 ee0Var = this.G0;
            if (ee0Var != null) {
                ee0Var.a(e0(lvb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(lvb.y8));
            }
            G1();
            invalidate();
            for (xoa xoaVar : this.n0) {
                if (xoaVar != null && xoaVar.M) {
                    xoaVar.invalidate();
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        aqa y1 = y1(x1(getClosestTab()));
        zpa zpaVar = y1.c;
        if (zpaVar != null && zpaVar.s != null) {
            ArrayList P = zpaVar.P();
            ArrayList arrayList = this.N1;
            boolean z2 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.N1 == null || z2) {
                    zpaVar.s.C(P, true);
                }
            } else if (z2) {
                zpaVar.s.C(this.N1, false);
                zpaVar.f();
            }
        }
        this.N1 = null;
        dna dnaVar = this.c0;
        if (z) {
            dnaVar.setReorderingAlbums(false);
        } else {
            dnaVar.d(false, false);
        }
        xoa R = R(y1.a);
        if (R != null) {
            hna hnaVar = R.h;
            for (int i = 0; i < hnaVar.getChildCount(); i++) {
                View childAt = hnaVar.getChildAt(i);
                if (childAt instanceof fqa) {
                    ((fqa) childAt).l(false, true);
                }
            }
        }
        if (zpaVar == null || !zpaVar.y) {
            return;
        }
        zpaVar.y = false;
    }

    public final boolean w() {
        xoa xoaVar;
        xoa[] xoaVarArr = this.n0;
        if (xoaVarArr != null && (xoaVar = xoaVarArr[0]) != null && (!this.n1 || !m0(xoaVar.F))) {
            boolean m0 = m0(xoaVarArr[0].F);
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
                xoa[] xoaVarArr = this.n0;
                float x = xoaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) xoaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new saa(this, (byte) 5));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(xoaVarArr[0], (Property<xoa, Float>) property, 0.0f), ObjectAnimator.ofFloat(xoaVarArr[1], (Property<xoa, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(xoaVarArr[0], (Property<xoa, Float>) property, 0.0f), ObjectAnimator.ofFloat(xoaVarArr[1], (Property<xoa, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = xoaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(xoaVarArr[0], (Property<xoa, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(xoaVarArr[1], (Property<xoa, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(xoaVarArr[0], (Property<xoa, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(xoaVarArr[1], (Property<xoa, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(w2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (pl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(rt7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new coa(this, b));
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
        zma zmaVar;
        koa koaVar;
        ana anaVar;
        xoa[] xoaVarArr = this.n0;
        int length = xoaVarArr.length;
        for (int i = 0; i < length; i++) {
            xoa xoaVar = xoaVarArr[i];
            if (xoaVar != null && xoaVar.getVisibility() == 0) {
                if (xoaVar.P != null) {
                    RectF rectF2 = this.l2;
                    if (pqc.c(xoaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        xoaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (xoaVar.F == 14 && (anaVar = this.b0) != null && anaVar.getParent() == xoaVar) {
                    for (View view : anaVar.h.getViewPages()) {
                        if ((view instanceof s09) && view.getVisibility() == 0) {
                            wa waVar = ((s09) view).f;
                            sl0.a(waVar, canvas, rectF, waVar, viewGroup);
                        }
                    }
                } else {
                    td9 currentListView = (xoaVar.F == 12 && (koaVar = this.W) != null && koaVar.getParent() == xoaVar) ? koaVar.a.A0 : (xoaVar.F == 13 && (zmaVar = this.a0) != null && zmaVar.getParent() == xoaVar) ? zmaVar.getCurrentListView() : xoaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        sl0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        aqa z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y() {
        bqa bqaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        xoa R = R(0);
        byte b2 = 6;
        if (R != null && R.getMeasuredHeight() > 0 && R.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(R.getMeasuredWidth(), R.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                ef4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                R.h.draw(new Canvas(bitmap2));
                View view = new View(R.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                R.addView(view);
                bqaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new b22(bqaVar, view, R, bitmap2, (byte) 5)).start();
                R.h.setAlpha(0.0f);
                R.h.animate().alpha(1.0f).setUpdateListener(new saa(R, b2)).setDuration(200L).start();
                tpa tpaVar = bqaVar.x1;
                int[] iArr = tpaVar.c;
                arrayList = tpaVar.n[0].a;
                qpa[] qpaVarArr = bqaVar.w1;
                qpa qpaVar = qpaVarArr[0];
                int[] iArr2 = qpaVar.f;
                iArr2[1] = 0;
                b = qpaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                qpaVar.h = false;
                long j = bqaVar.m1;
                bqaVar.z0(0, !uh3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                bqaVar.K0(false);
                bqaVar.G1.W();
                boolean B = uh3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    e97 e97Var = (e97) arrayList.get(i);
                    qpa qpaVar2 = qpaVarArr[0];
                    byte b3 = qpaVar2.q;
                    if (b3 == 0) {
                        qpaVar2.a(e97Var, 0, false, B);
                    } else if (b3 == 1) {
                        if (e97.S3(e97Var.k)) {
                            qpaVarArr[0].a(e97Var, 0, false, B);
                        }
                    } else if (!e97.S3(e97Var.k)) {
                        qpaVarArr[0].a(e97Var, 0, false, B);
                    }
                }
            }
        }
        bqaVar = this;
        tpa tpaVar2 = bqaVar.x1;
        int[] iArr3 = tpaVar2.c;
        arrayList = tpaVar2.n[0].a;
        qpa[] qpaVarArr2 = bqaVar.w1;
        qpa qpaVar3 = qpaVarArr2[0];
        int[] iArr22 = qpaVar3.f;
        iArr22[1] = 0;
        b = qpaVar3.q;
        if (b != 0) {
        }
        qpaVar3.h = false;
        long j2 = bqaVar.m1;
        bqaVar.z0(0, !uh3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        bqaVar.K0(false);
        bqaVar.G1.W();
        boolean B2 = uh3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final boolean y0() {
        if (q() && ((getClosestTab() == 8 || getClosestTab() == 13 || x0(getClosestTab())) && this.F1)) {
            return false;
        }
        ana anaVar = this.b0;
        if (anaVar != null && anaVar.h()) {
            return false;
        }
        dna dnaVar = this.c0;
        return ((dnaVar != null && dnaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final aqa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.o2;
        aqa aqaVar = (aqa) hashMap.get(valueOf);
        if (aqaVar != null) {
            return aqaVar;
        }
        aqa aqaVar2 = new aqa(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), aqaVar2);
        this.p2.put(Integer.valueOf(aqaVar2.a), Integer.valueOf(i));
        return aqaVar2;
    }

    public final void z() {
        zna znaVar = this.L0;
        if (znaVar.d(znaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = znaVar.getFirstTabId();
        znaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        E1(false);
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        qpa[] qpaVarArr = this.w1;
        qpaVarArr[i].a.clear();
        qpaVarArr[i].b[0].clear();
        qpaVarArr[i].b[1].clear();
        qpa qpaVar = qpaVarArr[i];
        qpaVar.j[0] = i2;
        qpaVar.i[0] = false;
        qpaVar.l = false;
        qpaVar.m = i3;
        qpaVar.n = (qpaVar.e() - i3) - 1;
        qpa qpaVar2 = qpaVarArr[i];
        if (qpaVar2.n < 0) {
            qpaVar2.n = 0;
        }
        qpaVar2.k = i2;
        qpaVar2.o = true;
        qpaVar2.g = false;
        qpaVar2.p++;
        xoa R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            xoa[] xoaVarArr = this.n0;
            if (i4 >= xoaVarArr.length) {
                return;
            }
            xoa xoaVar = xoaVarArr[i4];
            if (xoaVar.F == i) {
                xoaVar.x.g1(Math.min(qpaVarArr[i].e() - 1, qpaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final aqa z1(int i) {
        Integer num = (Integer) this.p2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (aqa) this.o2.get(num);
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

    @Override // ih3
    public final void o(mh3 mh3Var) {
    }

    @Override // ih3
    public final void r() {
    }

    @Override // ih3
    public final void u(mh3 mh3Var) {
    }

    @Override // ih3
    public final void v(mh3 mh3Var) {
    }
}
