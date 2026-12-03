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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class uoa extends FrameLayout implements ptb, as7, ih3, gc9 {
    public static final int[] t2 = {0, 1, 2, 4};
    public static final wh3 u2 = new wh3((byte) 3);
    public static final int v2 = ol.M(7.0f);
    public static final int w2 = ol.M(7.0f) + ol.M(14.0f);
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final ln4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final de0 G0;
    public final ina G1;
    public final a H;
    public final ArrayList H0;
    public fk5 H1;
    public final bra I;
    public final ArrayList I0;
    public final stb I1;
    public final ira J;
    public final ArrayList J0;
    public final y25 J1;
    public final ana K;
    public final ArrayList K0;
    public final hea K1;
    public final ooa L;
    public final qma L0;
    public boolean L1;
    public final ioa M;
    public final nma M0;
    public final bo M1;
    public final hoa N;
    public final em1 N0;
    public q49 N1;
    public final hoa O;
    public AnimatorSet O0;
    public int O1;
    public final hoa P;
    public final vka P0;
    public boolean P1;
    public final coa Q;
    public final ArrayList Q0;
    public int Q1;
    public final jna R;
    public float R0;
    public AnimatorSet R1;
    public final hna S;
    public final ul3 S0;
    public final SparseArray S1;
    public final fna T;
    public final FrameLayout T0;
    public long T1;
    public final eoa U;
    public final mma U0;
    public boolean U1;
    public final goa V;
    public final int V0;
    public int V1;
    public final bna W;
    public final Paint W0;
    public final xma W1;
    public boolean X0;
    public qbb X1;
    public boolean Y0;
    public float Y1;
    public fa9 Z0;
    public boolean Z1;
    public boolean a;
    public final qla a0;
    public final int[] a1;
    public SpannableStringBuilder a2;
    public boolean b;
    public final rla b0;
    public int b1;
    public int b2;
    public boolean c;
    public final ula c0;
    public final SparseArray[] c1;
    public boolean c2;
    public boolean d;
    public final gna d0;
    public int d1;
    public int d2;
    public int e;
    public final iy5 e0;
    public boolean e1;
    public int e2;
    public int f;
    public final dna f0;
    public long f1;
    public int f2;
    public final roa g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final pla h0;
    public TLRPC.UserFull h1;
    public e25 h2;
    public final roa i0;
    public AnimatorSet i1;
    public float i2;
    public final qna j0;
    public boolean j1;
    public final RectF j2;
    public final qna k0;
    public boolean k1;
    public Runnable k2;
    public final qna l0;
    public boolean l1;
    public int l2;
    public final mna m0;
    public final long m1;
    public final HashMap m2;
    public float n;
    public final ona[] n0;
    public boolean n1;
    public final HashMap n2;
    public final r7 o0;
    public boolean o1;
    public int o2;
    public final r7 p0;
    public final int[] p1;
    public int p2;
    public final r7 q0;
    public float q1;
    public boolean q2;
    public boolean r;
    public float r0;
    public boolean r1;
    public int r2;
    public int s;
    public float s0;
    public int s1;
    public int s2;
    public final TextView t0;
    public int t1;
    public final ImageView u0;
    public final ama u1;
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
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v61 */
    public uoa(Context context, long j, moa moaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, ina inaVar, int i4, stb stbVar, im0 im0Var) {
        super(context);
        float f;
        float f2;
        im0 im0Var2;
        int i5;
        boolean z;
        im0 im0Var3;
        ?? r14;
        uoa uoaVar;
        boolean z2;
        ona onaVar;
        wla wlaVar;
        wb9 wb9Var;
        r7 a;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TL_bots.BotInfo botInfo;
        uoa uoaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        stb stbVar2 = stbVar;
        uoaVar2.y = new Rect();
        uoaVar2.n0 = new ona[2];
        uoaVar2.H0 = new ArrayList(10);
        uoaVar2.I0 = new ArrayList(10);
        uoaVar2.J0 = new ArrayList(10);
        uoaVar2.K0 = new ArrayList(10);
        uoaVar2.P0 = new vka(uoaVar2, (byte) 14);
        uoaVar2.Q0 = new ArrayList();
        uoaVar2.W0 = new Paint();
        uoaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        uoaVar2.n1 = false;
        uoaVar2.o1 = false;
        uoaVar2.p1 = new int[]{3, 3};
        uoaVar2.u1 = new ama(uoaVar2);
        uoaVar2.v1 = -5.0f;
        uoaVar2.w1 = new joa[9];
        uoaVar2.M1 = new bo((int[]) null);
        uoaVar2.S1 = new SparseArray();
        uoaVar2.V1 = -1;
        uoaVar2.W1 = new xma(uoaVar2);
        uoaVar2.Y1 = 0.0f;
        uoaVar2.g2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        uoaVar2.j2 = new RectF();
        uoaVar2.l2 = -1;
        uoaVar2.m2 = new HashMap();
        uoaVar2.n2 = new HashMap();
        uoaVar2.q2 = true;
        y25 y25Var = new y25();
        uoaVar2.J1 = y25Var;
        y25Var.a(uoaVar2.c0(xtb.d6));
        im0 im0Var4 = im0Var == null ? new im0(y25Var, y25Var, y25Var) : im0Var;
        uoaVar2.F = i4;
        uoaVar2.I1 = stbVar2;
        ln4 ln4Var = new ln4(context, null);
        uoaVar2.E = ln4Var;
        ln4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        uoaVar2.x1 = moaVar;
        uoaVar2.G1 = inaVar;
        int[] iArr = moaVar.c;
        long j2 = moaVar.s;
        uoaVar2.G = j2;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j2 == 0 ? i : 0, iArr[7], iArr[8]};
        uoaVar2.a1 = iArr2;
        TLRPC.ProfileTab profileTab = userFull != null ? userFull.main_tab : chatFull2 != null ? chatFull2.main_tab : null;
        if (i2 == 14 || i2 == 10 || i2 == 11 || i2 == 6) {
            uoaVar2.b1 = i2;
        } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            uoaVar2.b1 = 13;
        } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
            uoaVar2.b1 = 8;
        } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || uoaVar2.s0()))) {
            uoaVar2.b1 = 8;
        } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
            if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                int i11 = iArr2[1];
                i6 = -1;
                if (i11 == -1 || i11 > 0) {
                    uoaVar2.b1 = 1;
                }
            } else {
                i6 = -1;
            }
            if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i10 = iArr2[5]) == i6 || i10 > 0)) {
                uoaVar2.b1 = 5;
            } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i9 = iArr2[3]) == i6 || i9 > 0)) {
                uoaVar2.b1 = 3;
            } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i8 = iArr2[4]) == i6 || i8 > 0)) {
                uoaVar2.b1 = 4;
            } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i7 = iArr2[2]) == i6 || i7 > 0)) {
                uoaVar2.b1 = 2;
            } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || uoaVar2.s0())) {
                uoaVar2.b1 = uoaVar2.getInitialTab();
            } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                int i12 = -1;
                if (i2 == -1 || j2 != 0) {
                    int i13 = 0;
                    while (true) {
                        int[] iArr3 = uoaVar2.a1;
                        if (i13 >= iArr3.length) {
                            break;
                        }
                        int i14 = iArr3[i13];
                        if (i14 == i12 || i14 > 0) {
                            break;
                        }
                        i13++;
                        i12 = -1;
                    }
                    uoaVar2.b1 = i13;
                } else {
                    uoaVar2.b1 = i2;
                }
            } else {
                uoaVar2.b1 = 14;
            }
        } else {
            uoaVar2.b1 = 14;
        }
        uoaVar2.T0(i2);
        uoaVar2.g1 = chatFull2;
        uoaVar2.h1 = userFull;
        if (chatFull2 != null) {
            uoaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        uoaVar2.m1 = j3;
        int i15 = 0;
        while (true) {
            joa[] joaVarArr = uoaVar2.w1;
            if (i15 >= joaVarArr.length) {
                break;
            }
            joaVarArr[i15] = new joa();
            uoaVar2.w1[i15].j[0] = uh3.B(uoaVar2.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            uoaVar2.w1[i15].j[1] = Integer.MAX_VALUE;
            uoaVar2.J(i15);
            if (uoaVar2.f1 != 0 && uoaVar2.g1 != null && uoaVar2.w1[i15].b[1].size() == 0) {
                joa joaVar = uoaVar2.w1[i15];
                joaVar.j[1] = uoaVar2.g1.migrated_from_max_id;
                joaVar.i[1] = false;
            }
            i15++;
        }
        uoaVar2.y1 = eVar;
        uoaVar2.H = eVar.getActionBar();
        uoaVar2.I = eVar.getSimpleActionBar();
        uoaVar2.p1[0] = uoaVar2.Z0() <= 0 ? mka.o1 : uoaVar2.Z0();
        uoaVar2.p1[1] = uoaVar2.Z0() <= 0 ? mka.p1 : uoaVar2.Z0();
        es7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        hea heaVar = new hea(notificationCenter, uoaVar2);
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
        uoaVar2.K1 = heaVar;
        for (int i16 = 0; i16 < 10; i16++) {
            if (i2 == 4) {
                lma lmaVar = new lma(uoaVar2, context);
                lmaVar.U.c();
                uoaVar2.J0.add(lmaVar);
            }
        }
        uoaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        uoaVar2.Y0 = false;
        uoaVar2.Z0 = null;
        nma nmaVar = uoaVar2.M0;
        if (nmaVar != null) {
            nmaVar.g(false);
        }
        uoaVar2.X0 = false;
        Drawable drawable = context.getResources().getDrawable(R.drawable.photos_header_shadow);
        uoaVar2.B0 = drawable;
        vub.x(uoaVar2, drawable, xtb.b7, stbVar2, PorterDuff.Mode.MULTIPLY);
        qma qmaVar = uoaVar2.L0;
        int currentTabId = qmaVar != null ? qmaVar.getCurrentTabId() : i2;
        qma qmaVar2 = new qma(uoaVar2, context, uoaVar2.I1);
        int i17 = uoaVar2.b1;
        if (i17 != -1) {
            qmaVar2.setInitialTabId(i17);
            uoaVar2.b1 = -1;
        }
        qmaVar2.c0 = (short) 320;
        int i18 = xtb.wi;
        int i19 = xtb.vi;
        qmaVar2.M = i18;
        qmaVar2.N = i19;
        qmaVar2.updateColors();
        qmaVar2.setUseMinimalWidth(true);
        qmaVar2.setDelegate(new sma(uoaVar2));
        uoaVar2.L0 = qmaVar2;
        for (int i20 = 1; i20 >= 0; i20--) {
            uoaVar2.c1[i20].clear();
        }
        uoaVar2.d1 = 0;
        uoaVar2.Q0.clear();
        eoa eoaVar = uoaVar2.U;
        if (eoaVar != null) {
            eoaVar.x.clear();
        }
        if (uoaVar2 instanceof li5) {
            f = 10.0f;
        } else {
            bra braVar = uoaVar2.I;
            if (braVar != null) {
                hra E = braVar.E();
                a = E.a(0, R.drawable.outline_header_search);
                if (uoaVar2.k0() || uoaVar2.q0()) {
                    f = 10.0f;
                } else {
                    ira a2 = E.a(0, R.drawable.ic_ab_other);
                    uoaVar2.J = a2;
                    f = 10.0f;
                    a2.setContentDescription(pf6.M0(2131754834, null));
                    a2.Y(false, false);
                }
            } else {
                f = 10.0f;
                r6 w = uoaVar2.H.w();
                w.addOnLayoutChangeListener(new rma(uoaVar2));
                if (uoaVar2.m1 == uoaVar2.y1.getUserConfig().e() && (uoaVar2.y1 instanceof dq6) && uoaVar2.q()) {
                    uoaVar2.p0 = w.a(11, R.drawable.outline_header_search);
                }
                a = w.a(0, 0);
            }
            r7 K = a.M().K(new yma(uoaVar2));
            uoaVar2.q0 = K;
            nma nmaVar2 = uoaVar2.M0;
            K.setSearchFieldHint(pf6.M0((nmaVar2 != null && nmaVar2.a() && uoaVar2.getSelectedTab() == 11) ? 2131745583 : 2131745551, null));
            K.setContentDescription(pf6.M0(2131745551, "Search"));
            if (uoaVar2.I != null) {
                ((ira) K).Y(false, false);
            } else {
                K.setTranslationY(ol.M(f));
                uoaVar2.setSearchItemVisibility(uoaVar2.s0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context);
        uoaVar2.u0 = imageView;
        imageView.setContentDescription(pf6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(ol.M(f));
        imageView.setVisibility(4);
        if (uoaVar2.I != null || uoaVar2.k0() || uoaVar2.q0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            uoaVar2.H.addView(imageView, tye.e(48, 56, 85));
            o79 o79Var = new o79(context);
            uoaVar2.v0 = o79Var;
            o79Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            o79Var.e(R.raw.options_to_search, 24, 24);
            o79Var.getAnimatedDrawable().G *= 2.0f;
            o79Var.getAnimatedDrawable().h = true;
            vub.s(o79Var, xtb.y8, stbVar2, PorterDuff.Mode.SRC_IN);
            o79Var.setVisibility(8);
            uoaVar2.H.addView(o79Var, tye.e(48, 56, 85));
        }
        imageView.setOnClickListener(new uka(uoaVar2, (byte) 4));
        ira iraVar = uoaVar2.J;
        if (iraVar != null) {
            iraVar.setOnClickListener(new uka(uoaVar2, (byte) 0));
        }
        r7 r7Var = uoaVar2.q0;
        if (r7Var != null && uoaVar2.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i21 = xtb.G6;
            vub.X(searchField, i21, stbVar2);
            vub.D(searchField, xtb.Jj, stbVar2);
            vub.v(searchField, i21, stbVar2);
        }
        uoaVar2.A0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context);
        uoaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView2 = new ImageView(context);
        uoaVar2.F0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        de0 de0Var = new de0(true);
        uoaVar2.G0 = de0Var;
        imageView2.setImageDrawable(de0Var);
        int i22 = xtb.y8;
        de0Var.a(uoaVar2.c0(i22));
        int i23 = xtb.z8;
        vub.R(imageView2, xtb.e0(uoaVar2.c0(i23), 1), null, vub.M(i23), stbVar2);
        imageView2.setContentDescription(pf6.M0(2131751998, "Close"));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(ol.M(54.0f), -1));
        uoaVar2.Q0.add(imageView2);
        imageView2.setOnClickListener(new uka(uoaVar2, (byte) 1));
        NumberTextView numberTextView = new NumberTextView(context);
        uoaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(ol.o());
        numberTextView.setTextColor(uoaVar2.c0(i22));
        linearLayout.addView(numberTextView, tye.m(1.0f, 0, -1, 18, 0, 0));
        uoaVar2.Q0.add(numberTextView);
        if (!uh3.B(uoaVar2.m1)) {
            if (!uoaVar2.s0()) {
                uoaVar2.x0 = uoaVar2.F(context, es7.m1, R.drawable.msg_message, pf6.L0(2131754873));
                uoaVar2.w0 = uoaVar2.F(context, 100, R.drawable.msg_forward, pf6.L0(2131750539));
            }
            r7 F = uoaVar2.F(context, es7.n1, R.drawable.msg_pin, pf6.L0(2131746959));
            uoaVar2.y0 = F;
            F.setVisibility(8);
            r7 F2 = uoaVar2.F(context, es7.o1, R.drawable.msg_unpin, pf6.L0(2131743485));
            uoaVar2.z0 = F2;
            F2.setVisibility(8);
            uoaVar2.E1();
        }
        uoaVar2.o0 = uoaVar2.F(context, 101, R.drawable.msg_delete, pf6.M0(2131751555, "Delete"));
        uoaVar2.K = new ana(uoaVar2, context);
        uoaVar2.L = new ooa(uoaVar2, context);
        uoaVar2.N = new hoa(uoaVar2, context, 1);
        uoaVar2.O = new hoa(uoaVar2, context, 2);
        uoaVar2.P = new hoa(uoaVar2, context, 4);
        uoaVar2.Q = new coa(uoaVar2, context, uoaVar2.y1.getCurrentAccount(), uoaVar2.y1.getResourceProvider());
        uoaVar2.R = new jna(uoaVar2, context);
        uoaVar2.j0 = new qna(uoaVar2, context, 1);
        uoaVar2.k0 = new qna(uoaVar2, context, 4);
        uoaVar2.l0 = new qna(uoaVar2, context, 3);
        uoaVar2.m0 = new mna(uoaVar2, context);
        uoaVar2.S = new hna(uoaVar2, context);
        uoaVar2.T = new fna(uoaVar2, context);
        uoaVar2.U = new eoa(uoaVar2, context);
        uoaVar2.V = new goa(uoaVar2, context);
        if (!uoaVar2.s0() && !uoaVar2.h0() && uoaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", uoaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            bna bnaVar = new bna(uoaVar2, context, uoaVar2.y1.getParentLayout(), bundle);
            uoaVar2.W = bnaVar;
            long j4 = uoaVar2.m1;
            iw1 iw1Var = bnaVar.a;
            iw1Var.s4 = j4;
            iw1Var.pb = true;
            bnaVar.setClipToOutline(true);
            bnaVar.setOutlineProvider(new cna());
        }
        gna gnaVar = new gna(uoaVar2, context);
        uoaVar2.d0 = gnaVar;
        if (uoaVar2.G == 0) {
            gnaVar.e = arrayList;
            gnaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        uoaVar2.f0 = new dna(uoaVar2, context);
        uoaVar2.e0 = new iy5(new ena(uoaVar2));
        uoaVar2.g0 = new roa(uoaVar2, context, false);
        uoaVar2.h0 = new pla(uoaVar2, context);
        uoaVar2.i0 = new roa(uoaVar2, context, true);
        uoaVar2.M = new ioa(uoaVar2, context);
        boolean l0 = uoaVar2.l0();
        e eVar2 = uoaVar2.y1;
        if (l0) {
            uoaVar2.a0 = new qla(uoaVar2, context, eVar2, uoaVar2.m1);
            im0Var3 = im0Var4;
            z = false;
            i5 = 1;
        } else {
            if (eVar2 instanceof ProfileActivity) {
                TextView textView = new TextView(context);
                uoaVar2.t0 = textView;
                textView.setText(pf6.L0(2131745661).toUpperCase());
                textView.setTypeface(ol.o());
                int i24 = xtb.Fi;
                vub.X(textView, i24, stbVar2);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(17);
                vub.R(textView, xtb.e0(xtb.p1(0.15f, uoaVar2.c0(i24)), 3), null, vub.K(0.15f, i24), stbVar2);
                textView.setPadding(ol.M(19.0f), 0, ol.M(19.0f), 0);
                ViewGroup viewGroup = uoaVar2.I;
                (viewGroup == null ? uoaVar2.H : viewGroup).addView(textView, tye.e(-2, 56, 85));
                textView.setOnClickListener(new uka(uoaVar2, (byte) 2));
                textView.setVisibility(8);
                textView.setAlpha(0.0f);
                textView.setScaleX(0.4f);
                textView.setScaleY(0.4f);
                e eVar3 = uoaVar2.y1;
                im0 im0Var5 = im0Var4;
                i5 = 1;
                rla rlaVar = new rla(uoaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) uoaVar2.y1).a(), stbVar2, im0Var5);
                stbVar2 = stbVar2;
                uoaVar2.b0 = rlaVar;
                uoaVar2.F1();
                uoaVar2.c0 = new ula(uoaVar2, context, uoaVar2.getStoriesController().A(uoaVar2.m1, true), new tla(uoaVar2, context, eVar, stbVar2));
                im0Var2 = im0Var5;
            } else {
                im0Var2 = im0Var4;
                i5 = 1;
            }
            z = false;
            im0Var3 = im0Var2;
        }
        uoaVar2.setWillNotDraw(z);
        int i25 = 0;
        int i26 = -1;
        int i27 = 0;
        while (true) {
            ona[] onaVarArr = uoaVar2.n0;
            if (i27 >= onaVarArr.length) {
                break;
            }
            if (i27 == 0 && (onaVar = onaVarArr[i27]) != null && (wlaVar = onaVar.x) != null) {
                i26 = wlaVar.K0();
                if (i26 == uoaVar2.n0[i27].x.A() - i5 || (wb9Var = (wb9) uoaVar2.n0[i27].h.L(i26)) == null) {
                    i26 = -1;
                } else {
                    i25 = wb9Var.a.getTop();
                }
            }
            vla vlaVar = new vla(uoaVar2, context);
            uoaVar2.addView(vlaVar, tye.d(-1, -1.0f, 51, 0.0f, uoaVar2.I0(), 0.0f, 0.0f));
            if (i27 == i5) {
                vlaVar.setTranslationX(ol.q.x);
            }
            uoaVar2.n0[i27] = vlaVar;
            vlaVar.O = stbVar2;
            wla wlaVar2 = new wla(uoaVar2, vlaVar);
            vlaVar.x = wlaVar2;
            wlaVar2.O = new xla(uoaVar2, vlaVar);
            uoaVar2.n0[i27].d = new yd3();
            uoaVar2.n0[i27].d.n(280L);
            uoaVar2.n0[i27].d.o(j63.h);
            ona onaVar2 = uoaVar2.n0[i27];
            onaVar2.d.m = false;
            yla ylaVar = new yla(uoaVar2, context, stbVar2, vlaVar, wlaVar2);
            int i28 = i26;
            onaVar2.h = ylaVar;
            uoaVar2.n0[i27].h.setFastScrollEnabled(1);
            uoaVar2.n0[i27].h.setScrollingTouchSlop(1);
            uoaVar2.n0[i27].h.setPinnedSectionOffsetY(-ol.M(f2));
            uoaVar2.n0[i27].h.setPadding(0, ol.M(54.0f), 0, 0);
            uoaVar2.n0[i27].h.setItemAnimator(null);
            uoaVar2.n0[i27].h.setClipToPadding(false);
            uoaVar2.n0[i27].h.setSectionsType(2);
            uoaVar2.n0[i27].h.setLayoutManager(wlaVar2);
            ona onaVar3 = uoaVar2.n0[i27];
            int i29 = i25;
            onaVar3.addView(onaVar3.h, tye.c(-1.0f, -1));
            uoaVar2.n0[i27].n = new nna(context);
            ona onaVar4 = uoaVar2.n0[i27];
            nna nnaVar = onaVar4.n;
            zla zlaVar = new zla(uoaVar2);
            onaVar4.r = zlaVar;
            nnaVar.setLayoutManager(zlaVar);
            ona onaVar5 = uoaVar2.n0[i27];
            onaVar5.addView(onaVar5.n, tye.c(-1.0f, -1));
            uoaVar2.n0[i27].n.setVisibility(8);
            uoaVar2.n0[i27].n.i(new bma(vlaVar));
            uoaVar2.n0[i27].h.i(new cma(uoaVar2, vlaVar));
            uoaVar2.n0[i27].h.setOnItemClickListener(new pp1(uoaVar2, vlaVar, context, j3, stbVar, (byte) 1));
            uoaVar2.n0[i27].h.setOnScrollListener(new fma(uoaVar2, vlaVar, wlaVar2));
            uoaVar2.n0[i27].h.setOnItemLongClickListener(new gma(uoaVar2, vlaVar));
            if (i27 == 0 && i28 != -1) {
                wlaVar2.g1(i28, i29);
            }
            ona onaVar6 = uoaVar2.n0[i27];
            onaVar6.y = new hma(context, onaVar6.h);
            uoaVar2.n0[i27].y.setVisibility(8);
            ona onaVar7 = uoaVar2.n0[i27];
            yla ylaVar2 = onaVar7.h;
            hma hmaVar = onaVar7.y;
            FrameLayout.LayoutParams c = tye.c(-1.0f, -1);
            a66 a66Var = ylaVar2.c1;
            if (a66Var == null) {
                a66Var = new a66((byte) 17, ylaVar2.getContext(), ylaVar2);
                ylaVar2.c1 = a66Var;
            }
            a66Var.addView(hmaVar, c);
            uoaVar2.n0[i27].s = new ima(uoaVar2, context, vlaVar);
            ima imaVar = uoaVar2.n0[i27].s;
            imaVar.x = false;
            imaVar.setClipToOutline(true);
            uoaVar2.n0[i27].s.setOutlineProvider(new jma());
            if (i27 != 0) {
                uoaVar2.n0[i27].setVisibility(8);
            }
            ona onaVar8 = uoaVar2.n0[i27];
            onaVar8.w = new kma(uoaVar2, context, onaVar8.s);
            uoaVar2.n0[i27].w.d(8, false);
            uoaVar2.n0[i27].w.setAnimateLayoutChange(true);
            ona onaVar9 = uoaVar2.n0[i27];
            onaVar9.addView(onaVar9.w, tye.c(-1.0f, -1));
            uoaVar2.n0[i27].w.setOnTouchListener(new d12((byte) 25));
            uoaVar2.n0[i27].w.e(true, false);
            uoaVar2.n0[i27].w.d.setText(pf6.M0(2131747885, "NoResult"));
            uoaVar2.n0[i27].w.f.setVisibility(8);
            uoaVar2.n0[i27].w.e.setText(pf6.L0(2131745522));
            uoaVar2.n0[i27].w.f.setVisibility(8);
            ona onaVar10 = uoaVar2.n0[i27];
            onaVar10.w.addView(onaVar10.s, tye.d(-1, -1.0f, es7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            ona onaVar11 = uoaVar2.n0[i27];
            onaVar11.h.setEmptyView(onaVar11.w);
            uoaVar2.n0[i27].h.w1(0, true);
            ona[] onaVarArr2 = uoaVar2.n0;
            ona onaVar12 = onaVarArr2[i27];
            onaVar12.E = new e07(onaVar12.h, onaVarArr2[i27].x);
            i27++;
            stbVar2 = stbVar;
            i26 = i28;
            i25 = i29;
            i5 = 1;
            j3 = j;
        }
        View view = uoaVar2.c0;
        if (view != null) {
            uoaVar2.addView(view, tye.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        em1 em1Var = new em1(context);
        uoaVar2.N0 = em1Var;
        em1Var.i0((int) (System.currentTimeMillis() / 1000), false, false);
        em1Var.setAlpha(0.0f);
        int i30 = xtb.nd;
        int i31 = xtb.be;
        em1Var.U0 = i30;
        em1Var.V0 = i31;
        em1Var.setTranslationY(-ol.M(48.0f));
        uoaVar2.addView(em1Var, tye.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (ona onaVar13 : uoaVar2.n0) {
            tb9 fastScroll = onaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(im0Var3, uoaVar2.I != null ? i0e.l(stbVar) : i0e.n(stbVar));
            }
        }
        if (uoaVar2.H()) {
            r14 = 0;
            uoaVar = uoaVar2;
        } else {
            lm0 l = uoaVar2.I != null ? i0e.l(stbVar) : i0e.n(stbVar);
            ul3 ul3Var = new ul3(context);
            uoaVar2.S0 = ul3Var;
            int M = ol.M(11.0f);
            int i32 = w2;
            ul3Var.setPadding(M, i32, ol.M(11.0f), i32);
            gm0 b = im0Var3.b(ul3Var, l);
            b.s(ol.M(24.0f));
            b.r(ol.M(7.0f));
            ul3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context);
            uoaVar2.T0 = frameLayout;
            ul3Var.addView(frameLayout);
            ul3Var.j(frameLayout, true, false);
            ul3Var.setOnAnimatedHeightChangedListener(new vka(uoaVar2, (byte) 0));
            mma mmaVar = new mma(uoaVar2, context, eVar, this, stbVar);
            uoaVar2.U0 = mmaVar;
            frameLayout.addView(mmaVar);
            ul3Var.setCallFragmentContextView(mmaVar);
            uoaVar2.addView(ul3Var, tye.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            mmaVar.setDelegate(new wka(uoaVar2));
            gm0 b2 = im0Var3.b(uoaVar2.L0, l);
            op8.r(b2, ol.M(18.0f), 6.666f);
            uoaVar2.L0.setPadding(0, ol.M(7.0f), 0, ol.M(7.0f));
            uoaVar2.L0.setClipToPadding(false);
            uoaVar2.L0.setBackground(null);
            uoaVar2.L0.setBlurredBackground(b2);
            uoaVar2.L0.setOpen(false);
            uoaVar2.addView(uoaVar2.L0, tye.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context2 = uoaVar2.getContext();
            e eVar4 = uoaVar2.y1;
            nma nmaVar3 = new nma(uoaVar2, context2, eVar4, eVar4.getCurrentAccount(), uoaVar2.h0() ? 0L : uoaVar2.m1, stbVar);
            uoa uoaVar3 = uoaVar2;
            uoaVar3.M0 = nmaVar3;
            nmaVar3.d(im0Var3, l);
            nmaVar3.setShown(0.0f);
            uoaVar3.addView(nmaVar3, tye.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (uoaVar3.I == null) {
                gm0 b3 = im0Var3.b(uoaVar3.E0, l);
                op8.r(b3, ol.M(18.0f), 6.666f);
                uoaVar3.E0.setBackground(b3);
                z2 = false;
                uoaVar3.E0.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                uoaVar3.addView(uoaVar3.E0, tye.e(-1, 50, 51));
            } else {
                z2 = false;
            }
            uoaVar3.n();
            uoaVar = uoaVar3;
            r14 = z2;
        }
        uoaVar.N1(r14);
        uoaVar.z1(r14);
        uoaVar.B(r14, r14);
        if (uoaVar.a1[r14] >= 0) {
            uoaVar.G0(r14);
        }
        ula ulaVar = uoaVar.c0;
        if (ulaVar == null || i3 <= 0) {
            return;
        }
        ulaVar.setInitialTabId(i3);
    }

    public static ji G(int i, long j, stb stbVar, Context context) {
        ji jiVar = new ji(context, stbVar);
        ImageView imageView = (ImageView) jiVar.d;
        TextView textView = (TextView) jiVar.c;
        if (i == 0) {
            if (uh3.B(j)) {
                textView.setText(pf6.M0(2131747914, null));
                return jiVar;
            }
            textView.setText(pf6.M0(2131747916, null));
            return jiVar;
        }
        if (i == 1) {
            if (uh3.B(j)) {
                textView.setText(pf6.M0(2131747875, null));
                return jiVar;
            }
            textView.setText(pf6.M0(2131747876, null));
            return jiVar;
        }
        if (i == 2) {
            if (uh3.B(j)) {
                textView.setText(pf6.M0(2131747870, null));
                return jiVar;
            }
            textView.setText(pf6.M0(2131747871, null));
            return jiVar;
        }
        if (i == 3) {
            if (uh3.B(j)) {
                textView.setText(pf6.M0(2131747872, null));
                return jiVar;
            }
            textView.setText(pf6.M0(2131747873, null));
            return jiVar;
        }
        if (i == 4) {
            if (uh3.B(j)) {
                textView.setText(pf6.M0(2131747877, null));
                return jiVar;
            }
            textView.setText(pf6.M0(2131747878, null));
            return jiVar;
        }
        if (i == 5) {
            if (uh3.B(j)) {
                textView.setText(pf6.M0(2131747874, null));
                return jiVar;
            }
            textView.setText(pf6.M0(2131747926, null));
            return jiVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(pf6.M0(2131747924, null));
            return jiVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return jiVar;
    }

    public static int Q(View view) {
        if (view instanceof yoa) {
            return ((yoa) view).getMessageId();
        }
        if (view instanceof oka) {
            return ((oka) view).getMessage().e1();
        }
        if (view instanceof kka) {
            return ((kka) view).getMessage().e1();
        }
        return 0;
    }

    public static TLRPC.ProfileTab Y(int i, boolean z) {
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

    public static int Z(TLRPC.ProfileTab profileTab) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public xbb getStoriesController() {
        return zg7.s1(this.y1.getCurrentAccount()).O1();
    }

    public static boolean j0(int i) {
        return i == 8 || i == 9 || t0(i);
    }

    public static void k1(int i, View view) {
        if (view == null || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.topMargin != i) {
            marginLayoutParams.topMargin = i;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static void m1(ona onaVar, joa[] joaVarArr, boolean z) {
        kca kcaVar;
        if (!z) {
            if (onaVar.G == null || (kcaVar = onaVar.H) == null) {
                return;
            }
            ol.r(kcaVar);
            onaVar.H.run();
            onaVar.H = null;
            onaVar.G = null;
            return;
        }
        if (mka.q1 <= 0 || onaVar.G != null || onaVar.I || onaVar.h.getFastScroll() == null || !onaVar.h.getFastScroll().b0 || onaVar.h.getFastScroll().getVisibility() != 0 || joaVarArr[0].e() < 50) {
            return;
        }
        int i = mka.q1;
        int i2 = i - 1;
        if (i != i2) {
            mka.q1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", mka.q1).apply();
        }
        onaVar.I = true;
        Context context = onaVar.getContext();
        sw8 sw8Var = new sw8(context, (byte) 7);
        TextView textView = new TextView(context);
        jg4.u(14.0f, 2131745123, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = xtb.gg;
        vub.X(textView, i3, null);
        int M = ol.M(6.0f);
        int i4 = xtb.hg;
        ShapeDrawable b0 = xtb.b0(M, xtb.w0(null, i4, false));
        rub M2 = vub.M(i4);
        sw8Var.setBackground(b0);
        vub.j(sw8Var, b0, M2, null, null);
        sw8Var.addView(textView, tye.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        ska skaVar = new ska(context);
        skaVar.a = new Random();
        Paint paint = new Paint(1);
        skaVar.b = paint;
        Paint paint2 = new Paint(1);
        skaVar.c = paint2;
        skaVar.f = 1.0f;
        skaVar.h = 0.0f;
        paint.setColor(lo2.o(xtb.w0(null, i3, false), 76));
        paint2.setColor(xtb.w0(null, i3, false));
        Paint paint3 = new Paint();
        skaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, ol.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        skaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        sw8Var.addView(skaVar, tye.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        onaVar.G = sw8Var;
        onaVar.addView(sw8Var, tye.c(-2.0f, -2));
        onaVar.G.setAlpha(0.0f);
        onaVar.G.setScaleX(0.8f);
        onaVar.G.setScaleY(0.8f);
        onaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        onaVar.invalidate();
        kca kcaVar2 = new kca((Object) onaVar, (Object) sw8Var, (byte) 8);
        onaVar.H = kcaVar2;
        ol.e3(kcaVar2, 4000L);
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

    private void setPageOverscan(nna nnaVar) {
        if (!this.c2 || nnaVar == null) {
            return;
        }
        nnaVar.j3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nnaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.e2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.f2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.f2;
            nnaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSearchItemVisibility(int i) {
        r7 r7Var = this.q0;
        if (r7Var == null) {
            return;
        }
        if (this.I != null) {
            B(true, true);
        } else {
            r7Var.setVisibility(i);
        }
    }

    public static boolean t0(int i) {
        return (i & (-65536)) == 65536;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00eb, code lost:
    
        if (r5 == 0.0f) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(MotionEvent motionEvent) {
        float max;
        qla qlaVar;
        float f;
        float f2;
        ona[] onaVarArr = this.n0;
        int i = onaVarArr[0].F;
        if (i == 13 && (qlaVar = this.a0) != null) {
            View currentView = qlaVar.n.getCurrentView();
            if (currentView instanceof ds0) {
                ds0 ds0Var = (ds0) currentView;
                yr0 yr0Var = ds0Var.w;
                vr0 vr0Var = ds0Var.f;
                if (ds0Var.a != null && ds0Var.getParent() != null) {
                    if (!ds0Var.b || ds0Var.L) {
                        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                            if (ds0Var.M && !ds0Var.L && motionEvent.getPointerCount() == 2) {
                                ds0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                ds0Var.R = 1.0f;
                                ds0Var.O = motionEvent.getPointerId(0);
                                ds0Var.P = motionEvent.getPointerId(1);
                                vr0Var.M0(false);
                                vr0Var.cancelLongPress();
                                vr0Var.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                View view = (View) ds0Var.getParent();
                                ds0Var.V = (int) ((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view.getX()) - ds0Var.getX());
                                int y = (int) ((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view.getY()) - ds0Var.getY());
                                int i2 = ds0Var.V;
                                Rect rect = ds0Var.W;
                                ds0Var.T = -1;
                                int top = y - vr0Var.getTop();
                                for (int i3 = 0; i3 < vr0Var.getChildCount(); i3++) {
                                    View childAt = vr0Var.getChildAt(i3);
                                    childAt.getHitRect(rect);
                                    if (rect.contains(i2, top)) {
                                        ds0Var.T = RecyclerView.T(childAt);
                                        ds0Var.U = childAt.getTop();
                                    }
                                }
                                ds0Var.N = true;
                            }
                            if (motionEvent.getActionMasked() == 0) {
                                if ((motionEvent.getY() - ((View) ds0Var.getParent()).getY()) - ds0Var.getY() > 0.0f) {
                                    ds0Var.M = true;
                                }
                            }
                        } else if (motionEvent.getActionMasked() == 2 && (ds0Var.L || ds0Var.N)) {
                            int i4 = -1;
                            int i5 = -1;
                            for (int i6 = 0; i6 < motionEvent.getPointerCount(); i6++) {
                                if (ds0Var.O == motionEvent.getPointerId(i6)) {
                                    i4 = i6;
                                }
                                if (ds0Var.P == motionEvent.getPointerId(i6)) {
                                    i5 = i6;
                                }
                            }
                            if (i4 == -1 || i5 == -1) {
                                ds0Var.M = false;
                                ds0Var.N = false;
                                ds0Var.L = false;
                                ds0Var.a();
                                return false;
                            }
                            float hypot = ((float) Math.hypot(motionEvent.getX(i5) - motionEvent.getX(i4), motionEvent.getY(i5) - motionEvent.getY(i4))) / ds0Var.Q;
                            ds0Var.R = hypot;
                            if (!ds0Var.L && (hypot > 1.01f || hypot < 0.99f)) {
                                ds0Var.L = true;
                                boolean z = hypot > 1.0f;
                                ds0Var.S = z;
                                ds0Var.b(z);
                            }
                            if (ds0Var.L) {
                                boolean z2 = ds0Var.S;
                                float f3 = ds0Var.R;
                                if (z2) {
                                    if (f3 >= 1.0f) {
                                        f = jg4.x(2.0f, f3, 1.0f, 1.0f);
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        ds0Var.c = f2;
                                    }
                                    ds0Var.c = 0.0f;
                                    f2 = 0.0f;
                                } else {
                                    if (f3 <= 1.0f) {
                                        f = (1.0f - f3) / 0.5f;
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        ds0Var.c = f2;
                                    }
                                    ds0Var.c = 0.0f;
                                    f2 = 0.0f;
                                }
                                if (f2 == 1.0f) {
                                    int i7 = ds0Var.e;
                                    int ceil = (((int) Math.ceil(ds0Var.T / ds0Var.e)) * i7) + ((int) ((ds0Var.a0.H.C1 / (vr0Var.getMeasuredWidth() - ((int) (vr0Var.getMeasuredWidth() / ds0Var.e)))) * (i7 - 1)));
                                    if (ceil >= yr0Var.b()) {
                                        ceil = yr0Var.b() - 1;
                                    }
                                    ds0Var.T = ceil;
                                }
                                ds0Var.a();
                                if (ds0Var.c == 0.0f) {
                                    ds0Var.S = !ds0Var.S;
                                }
                                ds0Var.b(ds0Var.S);
                                ds0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                vr0Var.invalidate();
                            }
                        } else if ((motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((ds0Var.O == motionEvent.getPointerId(0) && ds0Var.P == motionEvent.getPointerId(1)) || (ds0Var.O == motionEvent.getPointerId(1) && ds0Var.P == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) && ds0Var.L) {
                            ds0Var.N = false;
                            ds0Var.M = false;
                            ds0Var.L = false;
                            ds0Var.a();
                        }
                        return ds0Var.L;
                    }
                    return true;
                }
            }
            return false;
        }
        if ((i == 0 || j0(i)) && getParent() != null) {
            if (!this.r1 || this.a) {
                if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                    if (this.b && !this.a && motionEvent.getPointerCount() == 2) {
                        this.h = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                        this.n = 1.0f;
                        this.e = motionEvent.getPointerId(0);
                        this.f = motionEvent.getPointerId(1);
                        onaVarArr[0].h.M0(false);
                        onaVarArr[0].h.cancelLongPress();
                        onaVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - onaVarArr[0].getX());
                        int y2 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - onaVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y2 - onaVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < onaVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = onaVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                onaVarArr[0].h.getClass();
                                this.s = RecyclerView.T(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.Y() && this.s == -1) {
                            this.s = (int) (((this.p1[j0(onaVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / onaVarArr[0].h.getMeasuredWidth(), 0.0f))) + onaVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - onaVarArr[0].getY() > this.d2) {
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
                        M();
                        return false;
                    }
                    float hypot2 = ((float) Math.hypot(motionEvent.getX(i11) - motionEvent.getX(i10), motionEvent.getY(i11) - motionEvent.getY(i10))) / this.h;
                    this.n = hypot2;
                    if (!this.a && (hypot2 > 1.01f || hypot2 < 0.99f)) {
                        this.a = true;
                        boolean z3 = hypot2 > 1.0f;
                        this.r = z3;
                        p1(z3);
                    }
                    if (this.a) {
                        boolean z4 = this.r;
                        float f4 = this.n;
                        if (!z4 ? f4 <= 1.0f : f4 >= 1.0f) {
                            max = Math.max(0.0f, Math.min(1.0f, z4 ? jg4.x(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            sc9 v1 = j0(this.s1) ? v1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (onaVarArr[0].h.getMeasuredWidth() - ((int) (onaVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
                                if (ceil2 >= v1.b()) {
                                    ceil2 = v1.b() - 1;
                                }
                                this.s = ceil2;
                            }
                            M();
                            if (this.q1 == 0.0f) {
                                this.r = !this.r;
                            }
                            p1(this.r);
                            this.h = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                        }
                        onaVarArr[0].h.invalidate();
                        ona onaVar = onaVarArr[0];
                        if (onaVar.G != null) {
                            onaVar.invalidate();
                        }
                    }
                } else if ((motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((this.e == motionEvent.getPointerId(0) && this.f == motionEvent.getPointerId(1)) || (this.e == motionEvent.getPointerId(1) && this.f == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) && this.a) {
                    this.c = false;
                    this.b = false;
                    this.a = false;
                    M();
                }
                return this.a;
            }
            return true;
        }
        return false;
    }

    public final /* synthetic */ void A0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void A1(a8 a8Var, a8 a8Var2, Runnable runnable) {
        if (this.L1) {
            return;
        }
        if (a8Var2.getCheckView().a.q || !a8Var.getCheckView().a.q) {
            a8Var.setChecked(!a8Var.getCheckView().a.q);
            runnable.run();
        } else {
            float f = -this.v1;
            this.v1 = f;
            ol.B3(f, a8Var, null);
        }
    }

    public final void B(boolean z, boolean z2) {
        if (this.I != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.q2 && !o0();
            r7 r7Var = this.q0;
            if (r7Var != null) {
                ((ira) r7Var).Y(z4 && q() && (p0(closestTab) || (closestTab == 11 && h0())), z);
            }
            ira iraVar = this.J;
            if (iraVar != null) {
                if (z4 && q() && !k0() && f0(closestTab)) {
                    z3 = true;
                }
                iraVar.Y(z3, z2);
            }
        }
    }

    public final void B0(int i, TL_stories.StoryItem storyItem, String str) {
        q49 q49Var = new q49((Object) this, i, (Object) storyItem, (byte) 8);
        xbb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        b41.b0(this.y1).K(R.raw.chats_archived, ol.T2(pf6.G(1, "StoryRemovedFromAlbumTitle", str)), pf6.M0(2131743526, null), q49Var).j();
    }

    public final void B1() {
        if (this.I == null) {
            try {
                int c0 = c0(xtb.y8);
                int c02 = c0(xtb.z8);
                if (c0 == this.r2 && c02 == this.s2) {
                    return;
                }
                this.r2 = c0;
                this.s2 = c02;
                r7[] r7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                for (int i = 0; i < 5; i++) {
                    r7 r7Var = r7VarArr[i];
                    if (r7Var != null) {
                        r7Var.setIconColor(c0);
                        if (r7Var.getBackground() != null) {
                            xtb.F1(r7Var.getBackground(), c02, true);
                        }
                    }
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final void C() {
        float abs;
        float measuredWidth;
        ona[] onaVarArr = this.n0;
        ona onaVar = onaVarArr[0];
        if (onaVar == null || onaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        ula ulaVar = this.c0;
        if (ulaVar != null) {
            char c = (!j0(onaVar.F) || onaVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (onaVarArr[1].getVisibility() == 0 ? (!j0(onaVarArr[1].F) || onaVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = onaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                ulaVar.setTranslationX(measuredWidth);
            } else {
                ulaVar.setTranslationX(onaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(ulaVar.getTranslationX()) / ulaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < onaVarArr.length; i++) {
                if (onaVarArr[i].getVisibility() == 0) {
                    yla ylaVar = onaVarArr[i].h;
                    View childAt = ylaVar.getChildCount() == 0 ? null : ylaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (onaVarArr[i].getTranslationX() / onaVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.S(childAt)) == 0 ? childAt.getY() - ylaVar.getPaddingTop() : ylaVar.getChildCount() == 0 ? 0.0f : -ol.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / ol.O(48.0f)));
            float S1 = ol.S1(0.9f, 1.0f, l);
            ulaVar.setAlpha(l);
            ulaVar.setScaleX(S1);
            ulaVar.setScaleY(S1);
            ulaVar.setTranslationY(this.O1 + f2);
            f = abs;
        }
        ul3 ul3Var = this.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(this.O1);
        }
        if (this.Y1 != f) {
            this.Y1 = f;
            invalidate();
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        b41.b0(this.y1).G(R.raw.chats_archived, 5000, pf6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void C1() {
        if (n0()) {
            post(new vka(this, (byte) 12));
            return;
        }
        ana anaVar = this.K;
        if (anaVar != null) {
            anaVar.f();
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
        jna jnaVar = this.R;
        if (jnaVar != null) {
            jnaVar.f();
        }
        dna dnaVar = this.f0;
        if (dnaVar != null) {
            dnaVar.f();
        }
        Iterator it = this.m2.values().iterator();
        while (it.hasNext()) {
            ((toa) it.next()).c.f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D() {
        AnimatorSet animatorSet;
        if (!this.j1) {
            return false;
        }
        boolean z = this.l1;
        ona[] onaVarArr = this.n0;
        if (!z) {
            if (Math.abs(onaVarArr[1].getTranslationX()) < 1.0f) {
                onaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                onaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            T0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(onaVarArr[0].getTranslationX()) < 1.0f) {
            onaVarArr[0].setTranslationX(0.0f);
            onaVarArr[1].setTranslationX(onaVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
            animatorSet = this.i1;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.i1 = null;
            }
            this.j1 = false;
        }
        T0(getTabProgress());
        return this.j1;
    }

    public final /* synthetic */ void D0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void D1(ona onaVar, boolean z) {
        boolean z2 = onaVar.b && this.d;
        tb9 fastScroll = onaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = onaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            onaVar.c.cancel();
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
                onaVar.c = ofFloat;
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
            onaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final boolean E(boolean z) {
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
        J0(sparseArrayArr[0]);
        qla qlaVar = this.a0;
        if (qlaVar != null) {
            qlaVar.h();
            qlaVar.j();
        }
        l1(false);
        J1(z);
        eoa eoaVar = this.U;
        if (eoaVar != null) {
            eoaVar.x.clear();
        }
        return true;
    }

    public final void E0(int i, long j) {
        mbb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        rbb rbbVar = (rbb) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = zg7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = rbbVar.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.f(true);
    }

    public final void E1() {
        r7 r7Var = this.w0;
        if (r7Var != null) {
            boolean z = this.y1.getMessagesController().D2(this.m1) || e0();
            r7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (r7Var.getBackground() != null) {
                    r7Var.setBackground(null);
                }
            } else if (r7Var.getBackground() == null) {
                int i = xtb.z8;
                eg0 f0 = xtb.f0(c0(i), 5, -1);
                rub M = vub.M(i);
                r7Var.setBackground(f0);
                vub.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final r7 F(Context context, int i, int i2, String str) {
        r7 r7Var;
        bra braVar = this.I;
        if (braVar != null) {
            r7Var = braVar.z().a(i, i2);
        } else {
            int i3 = xtb.z8;
            int c0 = c0(i3);
            int i4 = xtb.y8;
            r7 r7Var2 = new r7(context, null, c0, c0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(ol.M(54.0f), -1));
            this.Q0.add(r7Var2);
            o79 iconView = r7Var2.getIconView();
            stb stbVar = this.I1;
            if (iconView != null) {
                vub.s(r7Var2.getIconView(), i4, stbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                rub M = vub.M(i3);
                r7Var2.setBackground(background);
                vub.j(r7Var2, background, null, M, stbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new ib(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(int i, String str, long j) {
        mbb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((rbb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = zg7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.f(true);
    }

    public final void F1() {
        rla rlaVar = this.b0;
        if (rlaVar != null) {
            int M = ol.M(48.0f) + this.d2;
            ul3 ul3Var = this.S0;
            rlaVar.setPaddingTop(M + (ul3Var != null ? (int) ul3Var.c(ol.M(7.0f)) : 0));
        }
    }

    public final void G0(boolean z) {
        long j = this.G;
        if (j != 0 || q0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = t2[i];
            joa[] joaVarArr = this.w1;
            if (joaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (uh3.B(j2)) {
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
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new kr6(this, joaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void G1(boolean z) {
        rla rlaVar;
        ula ulaVar;
        B(true, true);
        o79 o79Var = this.v0;
        if (o79Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((rlaVar = this.b0) == null || !rlaVar.g()) && ((ulaVar = this.c0) == null || !ulaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        o79Var.setAlpha(f);
        if (z) {
            j(U(1.0f) > 0.5f);
        } else if (this.A0 == 2) {
            j(this.s0 > 0.1f);
        } else {
            j(this.r0 < 0.1f);
        }
    }

    public boolean H() {
        return this instanceof li5;
    }

    public final void H0(int i) {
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

    public final void H1(ona onaVar) {
        boolean g1 = onaVar.h.g1();
        if (g1) {
            onaVar.h.setSectionsDrawBackground(this.c2);
        }
        onaVar.setDrawPageBackground((!this.c2 || g1 || onaVar.F == 15) ? false : true);
        if (onaVar.F != 15) {
            onaVar.setClipToOutline(false);
            onaVar.setBackground(null);
            onaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = onaVar.P;
        if (drawable == null) {
            drawable = onaVar.getBackground();
        }
        Drawable d = tr8.d(drawable, this.y1.getCurrentAccount(), this.m1, xtb.I.o());
        if (this.c2) {
            onaVar.setBackground(null);
            onaVar.setClipToOutline(false);
            onaVar.setWallpaper(d);
        } else {
            onaVar.setWallpaper(null);
            onaVar.setBackground(d);
            onaVar.setOutlineProvider(new fj((byte) 17));
            onaVar.setClipToOutline(true);
        }
    }

    public final boolean I(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        ona[] onaVarArr = this.n0;
        motionEvent.offsetLocation(x - onaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - onaVarArr[0].getY()) - onaVarArr[0].h.getFastScroll().getY());
        return onaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public int I0() {
        return 0;
    }

    public final void I1(ona onaVar) {
        int i = onaVar.F;
        boolean z = i == 0 || j0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = tye.d(-1, -1.0f, es7.D1, f, f2, f3, f3);
        d.topMargin = X(onaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = onaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        onaVar.s.setLayoutParams(d);
    }

    public final boolean J(int i) {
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

    public final void J1(boolean z) {
        int i = 0;
        while (true) {
            ona[] onaVarArr = this.n0;
            if (i >= onaVarArr.length) {
                return;
            }
            int childCount = onaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = onaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof oka) {
                    ((oka) childAt).b(false, z);
                } else if (childAt instanceof yoa) {
                    ((yoa) childAt).i(false, z);
                } else if (childAt instanceof rka) {
                    ((rka) childAt).f(false, z);
                } else if (childAt instanceof kka) {
                    ((kka) childAt).e(false, z);
                } else if (childAt instanceof sy2) {
                    ((sy2) childAt).c(false, z);
                } else if (childAt instanceof mh3) {
                    ((mh3) childAt).e0(false, z);
                }
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final boolean K(int i, sna snaVar) {
        final ?? r15;
        sna snaVar2;
        sna snaVar3;
        qbb qbbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        qla qlaVar;
        qla qlaVar2;
        byte b;
        ?? r11;
        String str;
        a8 a8Var;
        boolean z;
        sna snaVar4;
        a8 a8Var2;
        a8 a8Var3;
        toa u1;
        boolean j0 = j0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        zg7 s1 = zg7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b2 = 3;
        byte b3 = 2;
        final byte b4 = 0;
        byte b5 = 1;
        if (t0(i) && h && (u1 = u1(i)) != null) {
            int i2 = u1.b;
            snaVar.X(R.drawable.menu_add_stories, new zka(this, i2, b4), pf6.M0(2131744441, null), false, true);
            g(snaVar, eVar, this.m1, i2);
            snaVar.X(R.drawable.tabs_reorder, new zka(this, i2, b3), pf6.M0(2131744433, null), false, true);
            snaVar.X(R.drawable.msg_delete, new zka(this, i2, b2), pf6.M0(2131744439, null), true, true);
            snaVar.I();
            h(snaVar);
            return true;
        }
        byte b6 = 11;
        byte b7 = 9;
        byte b8 = 8;
        if (i == 14) {
            rla rlaVar = this.b0;
            if (rlaVar != null) {
                kz8 currentPage = rlaVar.getCurrentPage();
                t2b t2bVar = currentPage == null ? null : currentPage.e;
                if (t2bVar != null) {
                    long j2 = rlaVar.c;
                    int i3 = rlaVar.b;
                    boolean w = j2 == ygc.h(i3).e() ? true : j2 >= 0 ? false : ne2.w(5, zg7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (t2bVar.c) {
                        str = 0;
                        a8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        a8Var = snaVar.X(R.drawable.menu_sort_value, new kca(t2bVar, runnableArr, b7), pf6.M0(2131750148, null), false, false);
                        z = true;
                    }
                    if (rlaVar.b()) {
                        snaVar.X(R.drawable.menu_folder_add, new vka(this, (byte) 10), pf6.M0(2131750049, str), false, true);
                        z = true;
                    }
                    if (rlaVar.e.h()) {
                        if (!t2bVar.i().isEmpty() || currentPage.d) {
                            snaVar.X(R.drawable.tabs_reorder, new vka(this, b6), pf6.M0(2131749983, str), false, true);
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
                    a8 J = snaVar4.J(pf6.M0(2131750146, str));
                    a8 J2 = snaVar4.J(pf6.M0(2131750150, str));
                    a8 J3 = snaVar4.J(pf6.M0(2131750145, str));
                    a8 J4 = snaVar4.J(pf6.M0(2131750147, str));
                    if (w) {
                        snaVar4.I();
                        a8 J5 = snaVar4.J(pf6.M0(2131750152, str));
                        a8Var3 = snaVar4.J(pf6.M0(2131750151, str));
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
                    oz8.j(J, t2bVar2, runnableArr[0], 1);
                    oz8.j(J2, t2bVar2, runnableArr[0], 2);
                    oz8.j(J3, t2bVar2, runnableArr[0], 4);
                    oz8.j(J4, t2bVar2, runnableArr[0], 8);
                    if (w) {
                        oz8.j(a8Var4, t2bVar2, runnableArr[0], 256);
                        oz8.j(a8Var5, t2bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (qlaVar = this.a0) == null) {
            if (i == 11) {
                snaVar.X(R.drawable.msg_discussion, new vka(this, (byte) 7), pf6.M0(2131745579, null), false, true);
                snaVar.I();
                snaVar.X(R.drawable.msg_home, new vka(this, b8), pf6.M0(2131754383, null), false, true);
                snaVar.X(R.drawable.msg_delete, new vka(this, (byte) 9), pf6.M0(2131751547, null), false, true);
                return true;
            }
            if ((i == 8 || t0(i)) && h) {
                r15 = 1;
                snaVar2 = snaVar;
                snaVar2.X(R.drawable.menu_album_add, new vka(this, b5), pf6.M0(2131744450, null), false, true);
                snaVar2.I();
            } else {
                snaVar2 = snaVar;
                r15 = 1;
            }
            h(snaVar2);
            if (uh3.B(j)) {
                return r15;
            }
            if (X1 != null && X1.bot) {
                return r15;
            }
            snaVar2.X(R.drawable.msg_calendar2, new zka(this, i, r15), pf6.M0(2131752615, null), false, true);
            if (this.g1 == null || s0() || (M0 = zg7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                snaVar3 = snaVar;
            } else {
                snaVar3 = snaVar;
                snaVar3.X(R.drawable.msg_archive, new vka(this, b3), pf6.M0(2131747524, null), false, true);
            }
            joa[] joaVarArr = this.w1;
            if (!j0) {
                joa joaVar = joaVarArr[0];
                if (!joaVar.w || !joaVar.v) {
                    boolean[] zArr = joaVar.i;
                    if (zArr[0] && zArr[r15] && joaVar.l) {
                        return r15;
                    }
                }
            }
            snaVar3.I();
            final a8 J6 = snaVar3.J(pf6.M0(2131748396, null));
            final a8 J7 = snaVar3.J(pf6.M0(2131748395, null));
            if (!j0) {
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
                                final byte b12 = 1;
                                uoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b13 = b12;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        uoa uoaVar2 = uoaVar;
                                        switch (b13) {
                                            case 0:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                uoaVar2.x();
                                                break;
                                            default:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                uoaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                uoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        uoa uoaVar2 = uoaVar;
                                        switch (b132) {
                                            case 0:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                uoaVar2.x();
                                                break;
                                            default:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                uoaVar2.x();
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
                                final byte b12 = 1;
                                uoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b12;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        uoa uoaVar2 = uoaVar;
                                        switch (b132) {
                                            case 0:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                uoaVar2.x();
                                                break;
                                            default:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                uoaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                uoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        uoa uoaVar2 = uoaVar;
                                        switch (b132) {
                                            case 0:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                uoaVar2.x();
                                                break;
                                            default:
                                                uoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                uoaVar2.x();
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
            final roa v1 = v1(i);
            if (v1 != null && (qbbVar = v1.s) != null) {
                J6.setChecked(qbbVar.n);
                J7.setChecked(v1.s.o);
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
                    final roa roaVar = v1;
                    final a8 a8Var6 = J7;
                    final a8 a8Var7 = J6;
                    uoa uoaVar = this.b;
                    switch (b12) {
                        case 0:
                            final byte b13 = 1;
                            uoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: cla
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
                            final byte b14 = 0;
                            uoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: cla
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
                    final roa roaVar = v1;
                    final a8 a8Var6 = J6;
                    final a8 a8Var7 = J7;
                    uoa uoaVar = this.b;
                    switch (b122) {
                        case 0:
                            final byte b13 = 1;
                            uoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: cla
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
                            final byte b14 = 0;
                            uoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: cla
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
        int itemsCount = qlaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().l4.B2.f()) {
            qlaVar2 = qlaVar;
            b = 5;
            r11 = 0;
            snaVar.X(R.drawable.msg_addbot, new vka(this, (byte) 3), pf6.M0(2131746431, null), false, true);
        } else {
            qlaVar2 = qlaVar;
            b = 5;
            r11 = 0;
        }
        if (itemsCount > 1 && !qlaVar2.d()) {
            snaVar.X(R.drawable.tabs_reorder, new vka(this, (byte) 4), pf6.M0(2131746404, r11), false, true);
        }
        if (itemsCount > 0) {
            snaVar.X(R.drawable.msg_select, new vka(this, b), pf6.M0(qlaVar2.d() ? 2131746402 : 2131746403, r11), false, true);
        }
        if (!TextUtils.isEmpty(qlaVar2.getCurrentLang())) {
            snaVar.X(R.drawable.msg_delete, new vka(this, (byte) 6), pf6.a0(r11, r11, 2131746405, p9c.E0(qlaVar2.getCurrentLang(), r11, r11)), true, true);
            return true;
        }
        return true;
    }

    public final void K1(float f) {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        ona[] onaVarArr = this.n0;
        ona onaVar = onaVarArr[1];
        float f2 = 0.0f;
        if (onaVar != null && onaVar.F == 11) {
            f2 = 0.0f + f;
        }
        ona onaVar2 = onaVarArr[0];
        if (onaVar2 != null && onaVar2.F == 11) {
            f2 += 1.0f - f;
        }
        r7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        r7Var.setScaleX(f3);
        r7Var.setScaleY(f3);
        r7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final void L(int i, mc9 mc9Var, boolean z) {
        tna tnaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((v86) mc9Var.getLayoutManager()).K0();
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
                tnaVar = (tna) z00.g(1, arrayList);
            }
            if (tnaVar != null) {
                v0(i, tnaVar.d, tnaVar.b + 1, z);
            }
        }
    }

    public final void L0() {
        qbb qbbVar;
        qbb qbbVar2;
        this.K1.a();
        dna dnaVar = this.f0;
        if (dnaVar != null && (qbbVar2 = dnaVar.s) != null && qbbVar2 != null) {
            qbbVar2.z(dnaVar.w);
        }
        pla plaVar = this.h0;
        if (plaVar != null && (qbbVar = plaVar.s) != null && qbbVar != null) {
            qbbVar.z(plaVar.w);
        }
        Iterator it = this.m2.values().iterator();
        while (it.hasNext()) {
            soa soaVar = ((toa) it.next()).c;
            qbb qbbVar3 = soaVar.s;
            if (qbbVar3 != null && qbbVar3 != null) {
                qbbVar3.z(soaVar.w);
            }
        }
    }

    public final void L1() {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        ona onaVar = this.n0[1];
        boolean z = onaVar != null && onaVar.F == 11;
        if (z) {
            r7Var.setVisibility(0);
        }
        r7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new r88((byte) 12, (Object) this, z)).setDuration(420L).setInterpolator(j63.h).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        ona[] onaVarArr;
        ona onaVar;
        int i;
        sc9 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                onaVarArr = this.n0;
                if (i2 >= onaVarArr.length) {
                    onaVar = null;
                    break;
                }
                onaVar = onaVarArr[i2];
                if (onaVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (onaVar != null) {
                boolean j0 = j0(onaVar.F);
                float f = this.q1;
                joa[] joaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            joaVarArr[0].g(false);
                        }
                        onaVar.n.setVisibility(8);
                        onaVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new pma(this, onaVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new gr1(this, z, j0 ? 1 : 0, onaVar));
                    ofFloat.setInterpolator(j63.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                    return;
                }
                this.r1 = false;
                int i3 = this.t1;
                int[] iArr = this.p1;
                iArr[j0 ? 1 : 0] = i3;
                if (!j0) {
                    mka.A(i3);
                } else if (W(onaVar.F) >= 5) {
                    mka.E(this.t1);
                }
                for (int i4 = 0; i4 < onaVarArr.length; i4++) {
                    ona onaVar2 = onaVarArr[i4];
                    if (onaVar2 != null && onaVar2.h != null && (((i = onaVar2.F) == 0 || j0(i)) && (adapter = onaVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            joaVarArr[0].g(false);
                        }
                        onaVarArr[i4].n.setVisibility(8);
                        onaVarArr[i4].x.x1(iArr[j0 ? 1 : 0]);
                        onaVarArr[i4].h.c0();
                        onaVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            ol.W3(onaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    e1();
                    return;
                }
                for (int i5 = 0; i5 < onaVarArr.length; i5++) {
                    ona onaVar3 = onaVarArr[i5];
                    if (onaVar3.F == this.s1) {
                        View m = onaVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        ona onaVar4 = onaVarArr[i5];
                        onaVar4.x.g1(this.s, (-onaVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void M0(int i, View view, t87 t87Var, int i2) {
        String str;
        if (t87Var == null || this.r1) {
            return;
        }
        ula ulaVar = this.c0;
        if (ulaVar == null || !ulaVar.f) {
            int i3 = 0;
            i3 = 0;
            if (this.F1) {
                int i4 = 8;
                if (i2 == 8 && !p()) {
                    return;
                }
                char c = t87.B0(t87Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(t87Var.e1()) >= 0) {
                    sparseArrayArr[c].remove(t87Var.e1());
                    if (!t87Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(t87Var.e1(), t87Var);
                    if (!t87Var.s(null, false)) {
                        this.d1++;
                    }
                }
                J0(sparseArrayArr[0]);
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    l1(false);
                } else {
                    j1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
                    M1();
                }
                this.e1 = false;
                if (view instanceof oka) {
                    ((oka) view).b(sparseArrayArr[c].indexOfKey(t87Var.e1()) >= 0, true);
                } else if (view instanceof zoa) {
                    ((zoa) view).b(0, sparseArrayArr[c].indexOfKey(t87Var.e1()) >= 0, true);
                } else if (view instanceof rka) {
                    ((rka) view).f(sparseArrayArr[c].indexOfKey(t87Var.e1()) >= 0, true);
                } else if (view instanceof kka) {
                    ((kka) view).e(sparseArrayArr[c].indexOfKey(t87Var.e1()) >= 0, true);
                } else if (view instanceof sy2) {
                    ((sy2) view).c(sparseArrayArr[c].indexOfKey(t87Var.e1()) >= 0, true);
                } else if (view instanceof yoa) {
                    ((yoa) view).i(sparseArrayArr[c].indexOfKey(t87Var.e1()) >= 0, true);
                }
            } else {
                ama amaVar = this.u1;
                joa[] joaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    joa joaVar = joaVarArr[i2];
                    int i5 = i - joaVar.m;
                    if (i5 >= 0 && i5 < joaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(joaVarArr[i2].a, i5, this.m1, this.f1, this.G, amaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof kka) {
                        ((kka) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = joaVarArr[i2].a.indexOf(t87Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(jg4.t(t87Var), 0, 0L, 0L, 0L, amaVar);
                    } else {
                        PhotoViewer.r0().n1(joaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, amaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof oka) {
                        oka okaVar = (oka) view;
                        TLRPC.Document F0 = t87Var.F0();
                        if (okaVar.H) {
                            if (t87Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = joaVarArr[i2].a.indexOf(t87Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(jg4.t(t87Var), 0, 0L, 0L, 0L, amaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(joaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, amaVar);
                                    return;
                                }
                            }
                            ol.r2(t87Var, eVar.getParentActivity(), eVar);
                        } else if (okaVar.G) {
                            eVar.getFileLoader().g(F0);
                            okaVar.f(true);
                        } else {
                            t87 message = okaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Z(F0, message, 0, 0);
                            okaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = t87.n1(t87Var.k) != null ? t87.n1(t87Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(t87Var) == null) {
                                    eVar.createArticleViewer(false).L(t87Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                lx3.D0(eVar, t87Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((rka) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            Y0(str);
                        }
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                } else if (j0(i2)) {
                    roa v1 = v1(i2);
                    qbb qbbVar = v1 != null ? v1.s : null;
                    if (qbbVar == null) {
                        return;
                    }
                    hib orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int e1 = t87Var.e1();
                    fcb a = fcb.a(this.n0[0].h);
                    a.e = new jk9(qbbVar, (byte) 28);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = ol.M(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, e1, qbbVar, a);
                }
            }
            E1();
        }
    }

    public final void M1() {
        boolean z;
        qbb qbbVar;
        boolean l0 = l0();
        r7 r7Var = this.z0;
        r7 r7Var2 = this.y0;
        if (l0) {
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
            if (t0(getClosestTab())) {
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
            t87 t87Var = (t87) sparseArrayArr[0].valueAt(i);
            dna dnaVar = this.f0;
            if (dnaVar != null && (qbbVar = dnaVar.s) != null && !qbbVar.m(t87Var.e1())) {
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

    public final void N(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (ol.P1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
                this.D0.setTextSize(20);
            } else {
                this.D0.setTextSize(18);
            }
        }
        if (i == 0) {
            this.K.f();
        }
    }

    public final boolean N0(t87 t87Var, View view, int i, boolean z) {
        ula ulaVar;
        final TL_stories.StoryItem storyItem;
        dna dnaVar;
        qbb qbbVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && t87Var != null && ((ulaVar = this.c0) == null || !ulaVar.f)) {
                ol.u1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(t0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = t87.B0(t87Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(t87Var.e1(), t87Var);
                    if (!t87Var.s(null, false)) {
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
                    j1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.Q0;
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        View view2 = (View) arrayList2.get(i3);
                        ol.y(view2);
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
                    } else if (view instanceof sy2) {
                        ((sy2) view).c(true, true);
                    } else if (view instanceof yoa) {
                        ((yoa) view).i(true, true);
                    }
                    if (!this.F1) {
                        l1(true);
                    }
                    J0(sparseArrayArr[0]);
                    E1();
                    return true;
                }
                if (view instanceof yoa) {
                    yoa yoaVar = (yoa) view;
                    yoaVar.k(yoaVar.r, yoaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = t87Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean t0 = t0(getClosestTab());
                    cy5 L = cy5.L(eVar, view);
                    cy5 M = L.M();
                    M.b(R.drawable.ic_ab_back, pf6.M0(2131753741, null), new wo1(L, b), false);
                    M.k();
                    cy5.e(M, getStoriesController().A(j, true), hashSet, true, new is9((Object) this, (Object) storyItem2, (Object) L, (byte) 20), new iv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 21));
                    L.b(R.drawable.menu_album_add, pf6.M0(2131744448, null), new z10(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, pf6.M0(2131744432, null), new tka((Object) this, (Object) t87Var, (Object) view, i, (byte) 1), false);
                    final byte b3 = 3;
                    if (t0) {
                        int s1 = s1(getClosestTab());
                        String v = getStoriesController().v(s1, j);
                        L.b(R.drawable.tabs_reorder, pf6.M0(2131744433, null), new zka(this, s1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, pf6.M0(2131744434, null), new tka((Object) this, s1, (Object) storyItem, (Object) v, (byte) 2), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (dnaVar = this.f0) != null && (qbbVar = dnaVar.s) != null) {
                            if (qbbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, pf6.M0(2131744430, null), new Runnable(this) { // from class: hla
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
                                                String M0 = pf6.M0(2131751444, null);
                                                pd pdVar = alertDialog$Builder.a;
                                                pdVar.S = M0;
                                                pdVar.U = pf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(pf6.M0(2131751555, null), new kla(uoaVar, storyItem3));
                                                alertDialog$Builder.g(pf6.M0(2131752562, null), new dx9((byte) 29));
                                                pdVar.show();
                                                pdVar.h();
                                                break;
                                            case 1:
                                                uoaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                uoaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                uoaVar.C0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, pf6.M0(2131744435, null), new Runnable(this) { // from class: hla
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
                                                String M0 = pf6.M0(2131751444, null);
                                                pd pdVar = alertDialog$Builder.a;
                                                pdVar.S = M0;
                                                pdVar.U = pf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(pf6.M0(2131751555, null), new kla(uoaVar, storyItem3));
                                                alertDialog$Builder.g(pf6.M0(2131752562, null), new dx9((byte) 29));
                                                pdVar.show();
                                                pdVar.h();
                                                break;
                                            case 1:
                                                uoaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                uoaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                uoaVar.C0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, pf6.M0(2131744440, null), new Runnable(this) { // from class: hla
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
                                        String M0 = pf6.M0(2131751444, null);
                                        pd pdVar = alertDialog$Builder.a;
                                        pdVar.S = M0;
                                        pdVar.U = pf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(pf6.M0(2131751555, null), new kla(uoaVar, storyItem3));
                                        alertDialog$Builder.g(pf6.M0(2131752562, null), new dx9((byte) 29));
                                        pdVar.show();
                                        pdVar.h();
                                        break;
                                    case 1:
                                        uoaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        uoaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        uoaVar.C0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, pf6.M0(2131751555, null), new Runnable(this) { // from class: hla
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
                                    String M0 = pf6.M0(2131751444, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M0;
                                    pdVar.U = pf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(pf6.M0(2131751555, null), new kla(uoaVar, storyItem3));
                                    alertDialog$Builder.g(pf6.M0(2131752562, null), new dx9((byte) 29));
                                    pdVar.show();
                                    pdVar.h();
                                    break;
                                case 1:
                                    uoaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    uoaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    uoaVar.C0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = (byte) 3;
                    L.u = true;
                    L.v = true;
                    L.Q = true;
                    L.R = (byte) 3;
                    Point point = ol.q;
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
    public void N1(boolean z) {
        int i;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.ProfileTab profileTab;
        TLRPC.ProfileTab profileTab2;
        int i2;
        boolean s0;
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
        rla rlaVar;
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
        qma qmaVar = this.L0;
        if (qmaVar == null) {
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
        int i14 = ((uh3.D(j) || uh3.y(j)) && !uh3.B(j) && (((userFull = this.h1) != null && userFull.stories_pinned_available) || (((chatFull = this.g1) != null && chatFull.stories_pinned_available) || s0())) && i0()) ? i : 0;
        rla rlaVar2 = this.b0;
        int i15 = i13;
        boolean z14 = (rlaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z15 = z11;
                int i17 = this.U1 == qmaVar.o0 ? i : 0;
                boolean z16 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z16 == qmaVar.d(8) ? i18 + 1 : i18;
                if (z13 != qmaVar.d(13)) {
                    i2++;
                }
                if (q0() != qmaVar.d(8)) {
                    i2++;
                }
                if (z14 == qmaVar.d(14) || (rlaVar2 != null && z14 && this.T1 != rlaVar2.getLastEmojisHash())) {
                    i2++;
                }
                s0 = s0();
                int i19 = 14;
                gna gnaVar = this.d0;
                int[] iArr2 = this.a1;
                if (s0) {
                    z2 = z14;
                    int i20 = i2;
                    int i21 = (gnaVar.d == null ? i : false) == qmaVar.d(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i8 = 0;
                    } else {
                        z9 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z9 == qmaVar.d(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i9 = z10;
                    } else {
                        i9 = i;
                        z10 = false;
                    }
                    int i24 = i23;
                    int i25 = z10 == qmaVar.d(i9) ? i24 + 1 : i24;
                    if (uh3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == qmaVar.d(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == qmaVar.d(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == qmaVar.d(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == qmaVar.d(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == qmaVar.d(6) ? i30 + 1 : i30;
                    boolean z17 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z17 != qmaVar.d(10) ? i32 + 1 : i32;
                    z3 = h0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z4 = z17;
                    if (z3 != qmaVar.d(11)) {
                        i2++;
                    }
                    if (z12 != qmaVar.d(12)) {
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
                        TransitionManager.beginDelayedTransition(qmaVar.getTabsContainer(), transitionSet);
                        qmaVar.V = qmaVar.w;
                        qmaVar.W = qmaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray f = qmaVar.f();
                    if (i2 > 3) {
                        f = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (q0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, pf6.M0(2131746349, null)));
                        qmaVar.c0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, pf6.M0(2131746406, str)));
                    } else if ((uh3.D(j) || uh3.y(j)) && !uh3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || s0())) && i0())) {
                        if (k0()) {
                            arrayList.add(new Pair(9, pf6.M0(2131746441, null)));
                            qmaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, pf6.M0(2131746349, null)));
                            if (s0()) {
                                arrayList.add(new Pair(9, pf6.M0(2131746441, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M02 = pf6.M0(2131746390, null);
                        HashMap hashMap = oz8.V;
                        t2b t2bVar = rlaVar2.d;
                        Object obj2 = "";
                        if (t2bVar == null) {
                            rlaVar = rlaVar2;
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
                            Pair pair = new Pair(Integer.valueOf(ygc.t0), Long.valueOf(rlaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (t2bVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                rlaVar = rlaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    rlaVar = rlaVar2;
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
                                    rlaVar2 = rlaVar;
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
                                            TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) ol.W(TLRPC.TL_documentAttributeCustomEmoji.class, document2.attributes);
                                            if (tL_documentAttributeCustomEmoji == null || TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt)) {
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = (TLRPC.TL_documentAttributeSticker) ol.W(TLRPC.TL_documentAttributeSticker.class, document2.attributes);
                                                if (tL_documentAttributeSticker != null && !TextUtils.isEmpty(tL_documentAttributeSticker.alt)) {
                                                    str7 = tL_documentAttributeSticker.alt;
                                                }
                                            } else {
                                                str7 = tL_documentAttributeCustomEmoji.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new om(document2, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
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
                                    this.T1 = rlaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.T1 = rlaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.T1 = rlaVar.getLastEmojisHash();
                    } else {
                        sparseArray = f;
                        num = 4;
                        i3 = i12;
                        z8 = z5;
                    }
                    if (z6) {
                        arrayList.add(new Pair(13, pf6.M0(2131746406, null)));
                    }
                    int i35 = 2131745128;
                    if (!s0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, pf6.M0(2131745622, null)));
                        } else {
                            str3 = null;
                        }
                        if (gnaVar.d != null) {
                            arrayList.add(new Pair(7, pf6.M0(2131749175, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && gnaVar.d == null) {
                                arrayList.add(new Pair(0, pf6.M0(2131745121, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, pf6.M0(2131745122, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, pf6.M0(2131745608, str4)));
                                    zg7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, pf6.M0(2131745129, null)));
                                } else {
                                    str5 = null;
                                }
                                if (uh3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, pf6.M0(2131745125, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, pf6.M0(2131745120, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, pf6.M0(2131745118, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, pf6.M0(2131745120, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, pf6.M0(2131745117, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, pf6.M0(2131745128, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, pf6.M0(2131745127, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, pf6.M0(i3 > 0 ? 2131745033 : 2131745029, null)));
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
                    if (qmaVar.o0) {
                        boolean m0 = m0();
                        int i36 = 0;
                        while (i36 < 15) {
                            if (Y(i36, m0) != null) {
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
                                        M0 = pf6.M0(2131745121, null);
                                    } else if (i36 == 1) {
                                        M0 = pf6.M0(2131745129, null);
                                    } else if (i36 == 2) {
                                        M0 = pf6.M0(2131745117, null);
                                    } else if (i36 == 3) {
                                        M0 = pf6.M0(2131745125, null);
                                    } else if (i36 == 4) {
                                        M0 = pf6.M0(2131745120, null);
                                    } else if (i36 == 5) {
                                        M0 = pf6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = pf6.M0(2131746349, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = pf6.M0(2131746390, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i35 = 2131745128;
                            i19 = 14;
                        }
                    }
                    if (profileTab != null) {
                        int Z = Z(profileTab);
                        int i38 = 0;
                        while (true) {
                            if (i38 >= arrayList.size()) {
                                i38 = -1;
                                break;
                            } else if (((Integer) ((Pair) arrayList.get(i38)).first).intValue() == Z) {
                                break;
                            } else {
                                i38++;
                            }
                        }
                        if (i38 >= 0) {
                            i4 = 0;
                            arrayList.add(0, (Pair) arrayList.remove(i38));
                            if (!arrayList.isEmpty()) {
                                this.V1 = ((Integer) ((Pair) arrayList.get(i4)).first).intValue();
                            }
                            size = arrayList.size();
                            i5 = 0;
                            while (i5 < size) {
                                Object obj3 = arrayList.get(i5);
                                i5++;
                                Pair pair2 = (Pair) obj3;
                                if (qmaVar.d(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    qmaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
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
                this.U1 = qmaVar.o0;
                qmaVar.c();
                S0();
                C();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z152 = z11;
        if (this.U1 == qmaVar.o0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z16 == qmaVar.d(8)) {
        }
        if (z13 != qmaVar.d(13)) {
        }
        if (q0() != qmaVar.d(8)) {
        }
        if (z14 == qmaVar.d(14)) {
        }
        i2++;
        s0 = s0();
        int i192 = 14;
        gna gnaVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (s0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.U1 = qmaVar.o0;
        qmaVar.c();
        S0();
        C();
    }

    public final String O(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        qla qlaVar;
        if (!l0()) {
            return pf6.M0(2131752990, null);
        }
        if (z && (qlaVar = this.a0) != null) {
            return qlaVar.getBotPreviewsSubtitle();
        }
        dna dnaVar = this.f0;
        if (dnaVar == null || dnaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < dnaVar.s.i.size(); i3++) {
                t87 t87Var = (t87) dnaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = t87Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (t87.J4(messageMedia.document)) {
                        i2++;
                    } else if (t87Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return pf6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(pf6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(pf6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public boolean O0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean O1(View view, View view2) {
        if (this.r1) {
            return null;
        }
        ona[] onaVarArr = this.n0;
        ona onaVar = onaVarArr[0];
        if (onaVar == null) {
            return null;
        }
        int i = onaVar.F;
        this.s1 = i;
        boolean j0 = j0(i);
        int[] iArr = this.p1;
        int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], true);
        if (view != null && R == R(j0 ? 1 : 0, R, true)) {
            view.setEnabled(false);
            view.animate().alpha(0.5f).start();
        }
        if (iArr[j0 ? 1 : 0] != R) {
            if (view2 != null && !view2.isEnabled()) {
                view2.setEnabled(true);
                view2.animate().alpha(1.0f).start();
            }
            if (!j0) {
                mka.A(R);
            } else if (W(onaVarArr[0].F) >= 5 || t0(onaVarArr[0].F)) {
                mka.E(R);
            }
            m(R);
        }
        return Boolean.valueOf(R != R(j0 ? 1 : 0, R, true));
    }

    public final ona P(int i) {
        int i2 = 0;
        while (true) {
            ona[] onaVarArr = this.n0;
            if (i2 >= onaVarArr.length) {
                return null;
            }
            ona onaVar = onaVarArr[i2];
            if (onaVar != null && onaVar.F == i) {
                return onaVar;
            }
            i2++;
        }
    }

    public final void P0(float f) {
        ona[] onaVarArr = this.n0;
        if (f != 1.0f || onaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                onaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                onaVarArr[1].setTranslationX(onaVarArr[0].getMeasuredWidth() - (onaVarArr[0].getMeasuredWidth() * f));
            } else {
                onaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                onaVarArr[1].setTranslationX((onaVarArr[0].getMeasuredWidth() * f) - onaVarArr[0].getMeasuredWidth());
            }
            T0(getTabProgress());
            float U = U(f);
            this.s0 = U;
            this.u0.setVisibility((U == 0.0f || !q() || k0()) ? 4 : 0);
            r7 r7Var = this.q0;
            if (r7Var == null || q()) {
                this.r0 = V(f);
                L1();
            } else {
                setSearchItemVisibility(s0() ? 8 : 4);
                this.r0 = 0.0f;
            }
            G1(false);
            if (f == 1.0f) {
                ona onaVar = onaVarArr[0];
                onaVarArr[0] = onaVarArr[1];
                onaVarArr[1] = onaVar;
                onaVar.setVisibility(8);
                if (r7Var != null && this.A0 == 2) {
                    setSearchItemVisibility(s0() ? 8 : 4);
                }
                this.A0 = (byte) 0;
                q1();
            }
        }
    }

    public final Boolean P1(View view, View view2) {
        if (this.r1) {
            return null;
        }
        ona[] onaVarArr = this.n0;
        ona onaVar = onaVarArr[0];
        if (onaVar == null) {
            return null;
        }
        if (this.n1 && j0(onaVar.F)) {
            return null;
        }
        int i = onaVarArr[0].F;
        this.s1 = i;
        boolean j0 = j0(i);
        int[] iArr = this.p1;
        int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], false);
        if (view2 != null && R == R(j0 ? 1 : 0, R, false)) {
            view2.setEnabled(false);
            view2.animate().alpha(0.5f).start();
        }
        if (iArr[j0 ? 1 : 0] != R) {
            if (view != null && !view.isEnabled()) {
                view.setEnabled(true);
                view.animate().alpha(1.0f).start();
            }
            if (!j0) {
                mka.A(R);
            } else if (W(onaVarArr[0].F) >= 5 || t0(onaVarArr[0].F)) {
                mka.E(R);
            }
            m(R);
        }
        return Boolean.valueOf(R != R(j0 ? 1 : 0, R, false));
    }

    public final int R(int i, int i2, boolean z) {
        int i3 = i2 + (!z ? 1 : -1);
        if (i3 > 6) {
            i3 = !z ? 9 : 6;
        }
        return Utilities.j(i3, 9, (this.n1 && i == 1) ? 1 : 2);
    }

    public final int S(boolean z) {
        return this.b2 + this.f2 + (z ? ol.M(52.0f) : 0);
    }

    public void S0() {
        boolean z = s0() || k0();
        poa poaVar = this.h0.x;
        if (poaVar != null) {
            poaVar.b(z && getClosestTab() == 9);
        }
        poa poaVar2 = this.f0.x;
        if (poaVar2 != null) {
            poaVar2.b(z && getClosestTab() == 8);
        }
        for (toa toaVar : this.m2.values()) {
            soa soaVar = toaVar.c;
            if (soaVar.s != null) {
                soaVar.x.b(z && getClosestTab() == toaVar.a);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            nma nmaVar = this.M0;
            r7Var.setSearchFieldHint(pf6.M0((nmaVar != null && nmaVar.a() && getSelectedTab() == 11) ? 2131745583 : 2131745551, null));
        }
        C();
        B(true, true);
    }

    public final int T(int i) {
        return X(i) + ol.M(54.0f) + this.d2 + this.e2 + this.p2 + (i == 9 ? ol.M(64.0f) : 0);
    }

    public void T0(float f) {
        K0();
    }

    public final float U(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        ona[] onaVarArr = this.n0;
        ona onaVar = onaVarArr[1];
        if (onaVar != null && f0(onaVar.F)) {
            f2 = 0.0f + f;
        }
        ona onaVar2 = onaVarArr[0];
        return (onaVar2 == null || !f0(onaVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public final void U0(int i, long j, e eVar) {
        new v7a(eVar, j, this.p1[1], new ky7(this, j, i, (byte) 1)).show();
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        ona[] onaVarArr = this.n0;
        ona onaVar = onaVarArr[1];
        if (onaVar != null && p0(onaVar.F) && onaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        ona onaVar2 = onaVarArr[0];
        return (onaVar2 == null || !p0(onaVar2.F) || onaVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public final void V0(int i, long j, e eVar) {
        qj.s0(eVar, pf6.M0(2131751555, null), ol.T2(pf6.a0(null, null, 2131744438, getStoriesController().v(i, j))), pf6.M0(2131751555, null), true, new yc2((Object) this, j, i, (byte) 5));
    }

    public final int W(int i) {
        roa v1;
        qbb qbbVar;
        if (!j0(i) || (v1 = v1(i)) == null || (qbbVar = v1.s) == null) {
            return 0;
        }
        return qbbVar.g();
    }

    public final void W0(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        stb resourceProvider = eVar.getResourceProvider();
        sf sfVar = new sf((Object) this, j, i, (byte) 6);
        Pattern pattern = qj.a;
        qj.O(context, eVar, pf6.M0(2131744425, null), pf6.M0(2131744424, null), pf6.M0(2131744423, null), v, 12, pf6.M0(2131745992, null), resourceProvider, sfVar);
    }

    public final int X(int i) {
        ula ulaVar = this.c0;
        return (int) ((ulaVar == null || !(t0(i) || i == 8)) ? 0.0f : ulaVar.getVisibilityFactor() * ol.M(40.0f));
    }

    public final void X0(int i, boolean z) {
        ona[] onaVarArr = this.n0;
        if (onaVarArr[0].F == i) {
            return;
        }
        ona onaVar = onaVarArr[1];
        onaVar.F = i;
        onaVar.setVisibility(0);
        g0();
        z1(true);
        this.k1 = z;
        S0();
        j(!p0(i));
        G1(true);
    }

    public final void Y0(String str) {
        boolean E3 = ol.E3(str);
        e eVar = this.y1;
        if (E3) {
            qj.n0(eVar, str, true, true);
        } else {
            k11.u(eVar.getParentActivity(), str);
        }
    }

    public int Z0() {
        return -1;
    }

    public final float a0(int i, boolean z) {
        float width = getWidth();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ona[] onaVarArr = this.n0;
            if (i2 >= onaVarArr.length) {
                break;
            }
            ona onaVar = onaVarArr[i2];
            if (onaVar != null) {
                int i4 = onaVar.F;
                if ((z && i == 8 && t0(i4)) || i4 == i) {
                    i3++;
                    width = onaVarArr[i2].getTranslationX();
                }
            }
            i2++;
        }
        if (i3 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void a1(ArrayList arrayList, boolean z) {
        dna dnaVar = this.f0;
        if (dnaVar == null || dnaVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().l4.y2.f()) {
            z00.v(pf6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), b41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        qbb qbbVar = dnaVar.s;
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
        boolean z3 = arrayList3.size() > zg7.s1(i).l4.y2.f();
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
                tL_togglePinnedToTop.peer = zg7.s1(i).j1(qbbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new ng2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            z00.v(pf6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), b41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            b41.b0(eVar).I(R.raw.ic_pin, ol.T2(pf6.G(arrayList.size(), "StoriesPinned", new Object[0])), pf6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            z00.v(pf6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), b41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.Ci));
        hashSet.add(Integer.valueOf(xtb.d6));
        hashSet.add(Integer.valueOf(xtb.Ai));
        hashSet.add(Integer.valueOf(xtb.Bi));
        hashSet.add(Integer.valueOf(xtb.K6));
        hashSet.add(Integer.valueOf(xtb.J6));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.sj));
        hashSet.add(Integer.valueOf(xtb.zi));
        hashSet.add(Integer.valueOf(xtb.A6));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.Z8));
        hashSet.add(Integer.valueOf(xtb.X8));
        hashSet.add(Integer.valueOf(xtb.y6));
        hashSet.add(Integer.valueOf(xtb.m6));
        hashSet.add(Integer.valueOf(xtb.li));
        hashSet.add(Integer.valueOf(xtb.e7));
        hashSet.add(Integer.valueOf(xtb.f7));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.x7));
        hashSet.add(Integer.valueOf(xtb.t7));
        hashSet.add(Integer.valueOf(xtb.w7));
        hashSet.add(Integer.valueOf(xtb.be));
        hashSet.add(Integer.valueOf(xtb.nd));
    }

    public final float b0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            ona[] onaVarArr = this.n0;
            if (i2 >= onaVarArr.length) {
                return f;
            }
            ona onaVar = onaVarArr[i2];
            if (onaVar != null) {
                int i3 = onaVar.F;
                if ((z && i == 8 && t0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(onaVarArr[i2].getTranslationX() / getWidth())) + f;
                }
            }
            i2++;
        }
    }

    public final boolean b1(MotionEvent motionEvent, boolean z) {
        ona onaVar;
        qla qlaVar;
        int closestTab = getClosestTab();
        qma qmaVar = this.L0;
        int i = -1;
        int i2 = qmaVar.P.get(qmaVar.n + (z ? 1 : -1), -1);
        ula ulaVar = this.c0;
        if (ulaVar != null) {
            if (t0(closestTab) || closestTab == 8) {
                voc vocVar = ulaVar.b;
                i = vocVar.c0.get(vocVar.G + (z ? 1 : -1), -1);
            } else if (t0(i2) || i2 == 8) {
                i = ulaVar.getCurrentAlbumId();
            }
            if (i == 0) {
                i2 = 8;
            } else if (i > 0) {
                i2 = t1(i).a;
            }
        }
        if (i2 >= 0) {
            if (this.q0 == null || q()) {
                this.r0 = V(0.0f);
                K1(0.0f);
            } else {
                setSearchItemVisibility(s0() ? 8 : 4);
                this.r0 = 0.0f;
            }
            if ((!this.Y0 || getSelectedTab() != 11) && (!p() || !this.F1 || (getClosestTab() != 8 && !t0(getClosestTab())))) {
                ona[] onaVarArr = this.n0;
                ona onaVar2 = onaVarArr[0];
                if (onaVar2 != null && onaVar2.F == 13 && (qlaVar = this.a0) != null) {
                    rr0 rr0Var = qlaVar.n;
                    if (!z) {
                    }
                }
                ona onaVar3 = onaVarArr[0];
                rla rlaVar = this.b0;
                if (onaVar3 != null && onaVar3.F == 14 && rlaVar != null) {
                    rr0 rr0Var2 = rlaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (onaVar = onaVarArr[0]) == null || onaVar.F != 13) && ((rlaVar == null || !rlaVar.g()) && (ulaVar == null || !ulaVar.f))) {
                    G1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    g0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    qmaVar.setEnabled(false);
                    ona onaVar4 = onaVarArr[1];
                    onaVar4.F = i2;
                    onaVar4.setVisibility(0);
                    this.k1 = z;
                    z1(true);
                    if (z) {
                        onaVarArr[1].setTranslationX(onaVarArr[0].getMeasuredWidth());
                    } else {
                        onaVarArr[1].setTranslationX(-onaVarArr[0].getMeasuredWidth());
                    }
                    T0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final int c0(int i) {
        stb stbVar = this.I1;
        return stbVar != null ? stbVar.i(i) : xtb.w0(null, i, false);
    }

    public final boolean d0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final void d1(sc9 sc9Var) {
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
        yla ylaVar;
        t87 t87Var;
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
        ana anaVar;
        yla ylaVar2;
        int i7;
        int i8;
        yla ylaVar3;
        int i9 = es7.V;
        lc9 lc9Var = this.R;
        lc9 lc9Var2 = this.P;
        ioa ioaVar = this.M;
        lc9 lc9Var3 = this.O;
        lc9 lc9Var4 = this.N;
        e eVar = this.y1;
        coa coaVar = this.Q;
        ana anaVar2 = this.K;
        long j = this.m1;
        ona[] onaVarArr = this.n0;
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
                if (this.x1 == null || !joaVarArr[intValue3].a.isEmpty() || joaVarArr[intValue3].o || !J(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    lc9Var = anaVar2;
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
                    for (int i10 = 0; i10 < onaVarArr.length; i10++) {
                        ona onaVar = onaVarArr[i10];
                        if (onaVar != null && (ylaVar2 = onaVar.h) != null && ylaVar2.getAdapter() == lc9Var) {
                            onaVarArr[i10].h.G0();
                        }
                    }
                    lc9Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = uh3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                joaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                lc9Var = anaVar2;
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
                    t87 t87Var2 = (t87) arrayList.get(size3);
                    if (joaVarArr[i7].a(t87Var2, i11, r13, B)) {
                        sparseBooleanArray.put(t87Var2.e1(), r13);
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
                    t87 t87Var3 = (t87) arrayList.get(i13);
                    if (joaVarArr[i7].a(t87Var3, i11, r12, B)) {
                        sparseBooleanArray.put(t87Var3.e1(), true);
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
                    joaVar5.k = ((t87) joaVar5.a.get(0)).e1();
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
                yla ylaVar4 = null;
                for (int i16 = 0; i16 < onaVarArr.length; i16++) {
                    ona onaVar2 = onaVarArr[i16];
                    if (onaVar2 != null && (ylaVar3 = onaVar2.h) != null && ylaVar3.getAdapter() == lc9Var) {
                        yla ylaVar5 = onaVarArr[i16].h;
                        ylaVar5.G0();
                        ylaVar4 = ylaVar5;
                    }
                }
                int b = lc9Var.b();
                if (lc9Var != anaVar2) {
                    try {
                        lc9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (anaVar2.b() == i8) {
                    ol.W3(ylaVar4);
                } else {
                    anaVar2.f();
                }
                if (!joaVarArr[i15].a.isEmpty() || joaVarArr[i15].g) {
                    if (ylaVar4 != null && (lc9Var == anaVar2 || b >= i8)) {
                        i(ylaVar4, i8, sparseBooleanArray);
                    }
                } else if (ylaVar4 != null) {
                    i(ylaVar4, i8, sparseBooleanArray);
                }
                if (ylaVar4 != null && !joaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (onaVarArr[i17].F == 0) {
                                ((v86) ylaVar4.getLayoutManager()).g1(anaVar2.L(0), 0);
                            }
                        }
                    } else {
                        e1();
                    }
                }
            }
            joa joaVar8 = joaVarArr[i15];
            if (joaVar8.o) {
                if (joaVar8.a.size() == 0) {
                    H0(i15);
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
                        anaVar = anaVar2;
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
                        anaVar2 = anaVar;
                    }
                    if (z3) {
                        this.e1 = true;
                        if (anaVar != null) {
                            anaVar.f();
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
                            G0(true);
                        }
                    }
                    P(i18);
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
                anaVar = anaVar2;
                if (i6 < size) {
                }
                i6++;
                anaVar2 = anaVar;
            }
            if (z3) {
            }
            P(i182);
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
                t87 t87Var4 = (t87) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (t87.n1(t87Var4.k) == null || t87Var4.m5()) {
                    i4 = i20;
                } else {
                    int h0 = hw6.h0(t87Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    joa joaVar9 = joaVarArr[h0];
                    if (joaVar9.l) {
                        z = z4;
                        if (joaVar9.a(t87Var4, t87.B0(t87Var4.k) == j ? 0 : 1, true, B2)) {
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
                while (i21 < onaVarArr.length) {
                    int i22 = onaVarArr[i21].F;
                    lc9 lc9Var5 = i22 == 0 ? anaVar2 : i22 == z6 ? lc9Var4 : i22 == 2 ? lc9Var3 : i22 == 3 ? ioaVar : i22 == 4 ? lc9Var2 : i22 == 5 ? lc9Var : i22 == 15 ? coaVar : null;
                    if (lc9Var5 != null) {
                        lc9Var5.b();
                        anaVar2.f();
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
                N1(z6);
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
                if (((t87) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < onaVarArr.length; i27++) {
                        int childCount = onaVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = onaVarArr[i27].h.getChildAt(i28);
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
            for (int i29 = 0; i29 < onaVarArr.length; i29++) {
                ona onaVar3 = onaVarArr[i29];
                if (onaVar3 != null && (ylaVar = onaVar3.h) != null) {
                    int childCount2 = ylaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = onaVarArr[i29].h.getChildAt(i30);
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
            dna dnaVar = this.f0;
            if (dnaVar == null || qbbVar != dnaVar.s) {
                pla plaVar = this.h0;
                if (plaVar == null || qbbVar != plaVar.s) {
                    Iterator it = this.m2.values().iterator();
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
            ona P = P(i3);
            if (P != null) {
                if (P.b != (qbbVar.g() > 0)) {
                    P.b = qbbVar.g() > 0;
                    D1(P, true);
                }
            }
            if (P != null) {
                ol.q2(P.h);
                if (P.h.getLayoutManager() instanceof v86) {
                    mc9 mc9Var = P.h;
                    z(P, mc9Var, (v86) mc9Var.getLayoutManager());
                }
            }
            ina inaVar = this.G1;
            if (inaVar != null) {
                inaVar.W();
                return;
            }
            return;
        }
        if (i == es7.y5) {
            for (ona onaVar4 : onaVarArr) {
                if (onaVar4 != null && onaVar4.h != null && j0(onaVar4.F)) {
                    if (!l0() || onaVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < onaVar4.h.getChildCount(); i31++) {
                            View childAt3 = onaVar4.h.getChildAt(i31);
                            if (childAt3 instanceof yoa) {
                                yoa yoaVar = (yoa) childAt3;
                                tn tnVar = yoaVar.O;
                                if (!yoaVar.e0 || (t87Var = yoaVar.n) == null || (storyItem = t87Var.l) == null || (storyViews = storyItem.views) == null) {
                                    yoaVar.M = false;
                                    tnVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    yoaVar.M = i32 > 0;
                                    tnVar.t(ol.p0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        ol.q2(onaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == es7.g3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                N1(true);
                y();
                return;
            }
            return;
        }
        int i33 = es7.h3;
        eoa eoaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                eoaVar.F(true);
                N1(true);
                y();
                S0();
                return;
            }
            return;
        }
        if (i == es7.r) {
            eoaVar.F(true);
            return;
        }
        if (i == es7.H3) {
            if (((Long) objArr[0]).longValue() == j) {
                N1(true);
                return;
            }
            return;
        }
        if (i == es7.Y3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                gna gnaVar = this.d0;
                if (gnaVar != null) {
                    TLRPC.ChatFull chatFull = gnaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < gnaVar.d.participants.participants.size(); i34++) {
                            gnaVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (ona onaVar5 : onaVarArr) {
                        if (onaVar5.F == 7) {
                            ol.W3(onaVar5.h);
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
            for (int i35 = 0; i35 < onaVarArr.length; i35++) {
                if (onaVarArr[i35].h.getAdapter() == coaVar) {
                    yla ylaVar6 = onaVarArr[i35].h;
                    ArrayList arrayList6 = coaVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        t87 t87Var5 = (t87) arrayList6.get(i36);
                        if (t87Var5 != null && t87Var5.D1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = t87Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                t87.d6(tL_messageMediaPoll, pollResults);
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
        qma qmaVar = this.L0;
        if (qmaVar != null) {
            canvas.save();
            canvas.translate(qmaVar.getX(), qmaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        mma mmaVar = this.U0;
        if (mmaVar != null) {
            int i = mmaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(mmaVar.getX(), mmaVar.getY());
                mmaVar.setDrawOverlay(true);
                mmaVar.draw(canvas);
                mmaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.c2 && (view instanceof ona) && this.g2 < this.e2) {
            canvas.save();
            canvas.clipRect(0, -this.g2, getWidth(), getHeight() + this.f2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != this.U0 || this.S0 != null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        ona[] onaVarArr = this.n0;
        float top = onaVarArr[0].getTop();
        ula ulaVar = this.c0;
        if (ulaVar != null && ((i = onaVarArr[0].F) == 8 || t0(i))) {
            top -= ulaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + ol.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final void e(View view) {
        ona[] onaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(onaVarArr[0]), indexOfChild(onaVarArr[1])) + 1, tye.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean e0() {
        SparseArray[] sparseArrayArr;
        t87 t87Var;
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
                if (num.intValue() > 0 && (t87Var = (t87) sparseArrayArr[i].get(num.intValue())) != null && (message = t87Var.k) != null && message.noforwards) {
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

    public final void e1() {
        int i;
        int i2 = 0;
        while (true) {
            ona[] onaVarArr = this.n0;
            if (i2 >= onaVarArr.length) {
                return;
            }
            yla ylaVar = onaVarArr[i2].h;
            if (ylaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < ylaVar.getChildCount(); i5++) {
                    View childAt = ylaVar.getChildAt(i5);
                    if (childAt instanceof yoa) {
                        yoa yoaVar = (yoa) childAt;
                        int messageId = yoaVar.getMessageId();
                        i4 = yoaVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof oka) {
                        oka okaVar = (oka) childAt;
                        int e1 = okaVar.getMessage().e1();
                        i4 = okaVar.getTop();
                        i3 = e1;
                    }
                    if (childAt instanceof kka) {
                        kka kkaVar = (kka) childAt;
                        i3 = kkaVar.getMessage().e1();
                        i4 = kkaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = onaVarArr[i2].F;
                    int i7 = -1;
                    if (j0(i6)) {
                        roa v1 = v1(i6);
                        if (v1 != null && v1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= v1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((t87) v1.s.i.get(i8)).e1()) {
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
                                if (i3 == ((t87) joaVarArr[i6].a.get(i9)).e1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = joaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((v86) ylaVar.getLayoutManager()).g1(i, (-onaVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            ona onaVar = onaVarArr[i2];
                            onaVar.r.g1(i, (-onaVar.h.getPaddingTop()) + i4);
                        }
                    }
                }
            }
            i2++;
        }
    }

    public final SpannableStringBuilder f() {
        if (this.a2 == null) {
            this.a2 = new SpannableStringBuilder();
            boolean l0 = l0();
            SpannableStringBuilder spannableStringBuilder = this.a2;
            if (l0) {
                spannableStringBuilder.append((CharSequence) pf6.M0(2131746416, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.a2.setSpan(new mo2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.a2.append((CharSequence) "  ").append((CharSequence) pf6.M0(2131744452, null));
            }
        }
        return this.a2;
    }

    public final boolean f0(int i) {
        if (i == 0) {
            return true;
        }
        if (((i == 8 || t0(i)) && TextUtils.isEmpty(getStoriesHashtag())) || i == 9 || i == 11 || i == 13) {
            return true;
        }
        return i == 14 && this.b0 != null;
    }

    public final void f1(int i) {
        qma qmaVar;
        if (this.P1 || (qmaVar = this.L0) == null) {
            return;
        }
        qmaVar.g(null, i, qmaVar.Q.get(i));
    }

    public final void g(sna snaVar, e eVar, long j, int i) {
        String p = j > 0 ? mhc.p(zg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : ne2.K(zg7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        ny6.u(sb, zg7.s1(eVar.getCurrentAccount()).N2, "/", p, "/a/");
        sb.append(i);
        snaVar.X(R.drawable.media_share, new is9((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 19), pf6.M0(2131744431, null), false, true);
    }

    public final void g0() {
        ol.r(this.P0);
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
        this.O0.playTogether(ObjectAnimator.ofFloat(em1Var, (Property<em1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(em1Var, (Property<em1, Float>) View.TRANSLATION_Y, (-ol.M(48.0f)) + this.R0));
        this.O0.setInterpolator(j63.g);
        this.O0.addListener(new tma(this, (byte) 0));
        this.O0.start();
    }

    public final void g1(float f, int i) {
        qma qmaVar = this.L0;
        if (qmaVar != null) {
            qmaVar.i(f, t0(i) ? 8 : i);
        }
        ula ulaVar = this.c0;
        if (ulaVar != null) {
            voc vocVar = ulaVar.b;
            if (t0(i)) {
                vocVar.g(f, s1(i));
            } else if (i == 8) {
                vocVar.g(f, 0);
            }
        }
    }

    public SparseArray<t87> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        ona onaVar;
        ona onaVar2;
        qbb qbbVar;
        qbb qbbVar2;
        float f = 1.0f;
        ona[] onaVarArr = this.n0;
        if (onaVarArr != null && (onaVar = onaVarArr[0]) != null && (onaVar2 = onaVarArr[1]) != null && onaVar.w != null && onaVar2.w != null) {
            int i = onaVar.F;
            int i2 = onaVar2.F;
            boolean z = t0(i) || i == 8;
            boolean z2 = t0(i2) || i2 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - onaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - onaVarArr[1].w.getVisibilityFactor();
                roa v1 = v1(onaVarArr[0].F);
                if (i == 8 || (v1 != null && (qbbVar2 = v1.s) != null && qbbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                roa v12 = v1(i2);
                if (i2 != 8 && (v12 == null || (qbbVar = v12.s) == null || qbbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return ol.S1(visibilityFactor, f, Math.abs(onaVarArr[0].getTranslationX() / onaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        ona[] onaVarArr = this.n0;
        ona onaVar = onaVarArr[1];
        if (onaVar != null && onaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return onaVarArr[1].F;
            }
            if (Math.abs(onaVarArr[1].getTranslationX()) < onaVarArr[1].getMeasuredWidth() / 2.0f) {
                return onaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public mc9 getCurrentListView() {
        bna bnaVar;
        ona onaVar = this.n0[0];
        int i = onaVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (bnaVar = this.W) == null) ? onaVar.h : bnaVar.a.A0;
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
        ula ulaVar = this.c0;
        if (ulaVar != null && currentTabId == 8) {
            int currentAlbumId = ulaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return t1(currentAlbumId).a;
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
            ona[] onaVarArr = this.n0;
            if (i >= onaVarArr.length) {
                return f;
            }
            ona onaVar = onaVarArr[i];
            if (onaVar != null) {
                f = ((1.0f - Math.abs(onaVar.getTranslationX() / getWidth())) * onaVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<xub> getThemeDescriptions() {
        ArrayList<xub> arrayList = new ArrayList<>();
        arrayList.add(new xub(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.z6));
        int i = xtb.z8;
        arrayList.add(new xub(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        r7 r7Var = this.x0;
        if (r7Var != null) {
            arrayList.add(new xub(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        }
        r7 r7Var2 = this.w0;
        if (r7Var2 != null) {
            arrayList.add(new xub(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = xtb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new xub(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (wub) null, i2));
        arrayList.add(new xub(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.d6));
        arrayList.add(new xub(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (wub) null, xtb.xi));
        qma qmaVar = this.L0;
        arrayList.add(new xub(qmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.wi));
        arrayList.add(new xub(qmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.vi));
        arrayList.add(new xub(qmaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.yi));
        mma mmaVar = this.U0;
        if (mmaVar != null) {
            arrayList.add(new xub(mmaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wub) null, xtb.v7));
            arrayList.add(new xub(mmaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (wub) null, xtb.u7));
            arrayList.add(new xub(mmaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wub) null, xtb.y7));
            arrayList.add(new xub(mmaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (wub) null, xtb.A7));
        }
        final int i3 = 0;
        while (true) {
            ona[] onaVarArr = this.n0;
            if (i3 >= onaVarArr.length) {
                return arrayList;
            }
            wub wubVar = new wub() { // from class: gla
                @Override // wub
                public final void b() {
                    ona[] onaVarArr2 = uoa.this.n0;
                    int i4 = i3;
                    yla ylaVar = onaVarArr2[i4].h;
                    if (ylaVar != null) {
                        int childCount = ylaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = onaVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof zoa) {
                                zoa zoaVar = (zoa) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    zoaVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof l09) {
                                ((l09) childAt).z(0);
                            } else if (childAt instanceof vgc) {
                                ((vgc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // wub
                public final void a(float f) {
                }
            };
            arrayList.add(new xub(onaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.s8));
            arrayList.add(new xub(onaVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.i6));
            arrayList.add(new xub(onaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.c7));
            int i4 = xtb.h6;
            arrayList.add(new xub(onaVarArr[i3].h, 0, new Class[]{ue6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wub) null, i4));
            arrayList.add(new xub(onaVarArr[i3].h, 0, new Class[]{vgc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, wubVar, xtb.n6));
            arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wubVar, xtb.O7));
            arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wubVar, xtb.P7));
            arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wubVar, xtb.Q7));
            arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wubVar, xtb.R7));
            arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wubVar, xtb.S7));
            arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wubVar, xtb.T7));
            arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wubVar, xtb.U7));
            int i5 = xtb.i7;
            arrayList.add(new xub(onaVarArr[i3].h, TLObject.FLAG_13, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i5));
            int i6 = xtb.k7;
            arrayList.add(new xub(onaVarArr[i3].h, TLObject.FLAG_14, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i6));
            arrayList.add(new xub(onaVarArr[i3].h, 8, new Class[]{oka.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (wub) null, xtb.qj));
            arrayList.add(new xub(onaVarArr[i3].h, 0, new Class[]{ue6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wub) null, i4));
            arrayList.add(new xub(onaVarArr[i3].h, TLObject.FLAG_13, new Class[]{kka.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i5));
            arrayList.add(new xub(onaVarArr[i3].h, TLObject.FLAG_14, new Class[]{kka.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i6));
            arrayList.add(new xub(onaVarArr[i3].h, TLObject.FLAG_13, new Class[]{rka.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i5));
            arrayList.add(new xub(onaVarArr[i3].h, TLObject.FLAG_14, new Class[]{rka.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i6));
            arrayList.add(new xub(onaVarArr[i3].h, TLObject.FLAG_13, new Class[]{zoa.class}, (Paint) null, (Drawable[]) null, wubVar, i5));
            arrayList.add(new xub(onaVarArr[i3].h, TLObject.FLAG_14, new Class[]{zoa.class}, (Paint) null, (Drawable[]) null, wubVar, i6));
            arrayList.add(new xub(onaVarArr[i3].h, 0, new Class[]{sy2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (wub) null, xtb.Ci));
            arrayList.add(new xub(onaVarArr[i3].h, TLObject.FLAG_13, new Class[]{sy2.class}, (Paint) null, (Drawable[]) null, wubVar, i5));
            arrayList.add(new xub(onaVarArr[i3].h, TLObject.FLAG_14, new Class[]{sy2.class}, (Paint) null, (Drawable[]) null, wubVar, i6));
            arrayList.add(new xub(onaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (wub) null, xtb.b7));
            arrayList.add(new xub(onaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.G6));
            arrayList.add(new xub(onaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.y6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.p2;
    }

    public final void h(sna snaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = snaVar.X(R.drawable.msg_zoomin, new Runnable(this) { // from class: ela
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
                        uoaVar.O1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        uoaVar.P1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, pf6.M0(2131748393, null), false, false);
        final byte b2 = 1;
        viewArr[1] = snaVar.X(R.drawable.msg_zoomout, new Runnable(this) { // from class: ela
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
                        uoaVar.O1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        uoaVar.P1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, pf6.M0(2131748392, null), false, false);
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

    public boolean h0() {
        return false;
    }

    public final void h1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            ona[] onaVarArr = this.n0;
            if (i >= onaVarArr.length) {
                if (this.G == 0) {
                    gna gnaVar = this.d0;
                    gnaVar.d = chatFull;
                    gnaVar.e = arrayList;
                }
                N1(true);
                for (int i2 = 0; i2 < onaVarArr.length; i2++) {
                    ona onaVar = onaVarArr[i2];
                    if (onaVar.F == 7 && onaVar.h.getAdapter() != null) {
                        ol.q2(onaVarArr[i2].h);
                    }
                }
                return;
            }
            ona onaVar2 = onaVarArr[i];
            if (onaVar2.F == 7 && onaVar2.h.getAdapter() != null && onaVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void i(yla ylaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = ylaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ylaVar.getChildAt(i2);
            if (childAt instanceof ln4) {
                view = childAt;
            }
        }
        if (view != null) {
            ylaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new vma(this, ylaVar, sparseBooleanArray, (ln4) view, i));
    }

    public boolean i0() {
        return !(this instanceof li5);
    }

    public final void i1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.c2 = true;
        this.d2 = i;
        this.e2 = i2;
        this.f2 = i3;
        this.b2 = i4;
        n();
        rla rlaVar = this.b0;
        if (rlaVar != null) {
            if (rlaVar.M != i2 || rlaVar.N != i3) {
                rlaVar.M = i2;
                rlaVar.N = i3;
                rlaVar.setClipChildren(i2 == 0 && i3 == 0);
                rlaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                rlaVar.n();
            }
            F1();
        }
        for (ona onaVar : this.n0) {
            if (onaVar != null) {
                onaVar.setClipChildren(false);
                H1(onaVar);
                setPageOverscan(onaVar.h);
                setPageOverscan(onaVar.n);
                int paddingTop = onaVar.h.getPaddingTop();
                yla ylaVar = onaVar.h;
                int paddingLeft = ylaVar.getPaddingLeft();
                yla ylaVar2 = onaVar.h;
                int T = T(onaVar.F);
                ylaVar2.h3 = T;
                int paddingRight = onaVar.h.getPaddingRight();
                yla ylaVar3 = onaVar.h;
                int S = S(s0());
                ylaVar3.i3 = S;
                ylaVar.setPadding(paddingLeft, T, paddingRight, S);
                int paddingTop2 = paddingTop - onaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    ol.K(onaVar.h, new yka(onaVar, paddingTop2, b));
                }
                onaVar.w.setPadding(0, i, 0, i4);
                bna bnaVar = this.W;
                if (bnaVar != null && bnaVar.getParent() == onaVar) {
                    k1(ol.M(56.0f) + i, bnaVar);
                }
                qla qlaVar = this.a0;
                if (qlaVar != null && qlaVar.getParent() == onaVar) {
                    k1(i, qlaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void j(boolean z) {
        o79 o79Var = this.v0;
        if (o79Var == null || this.Z1 == z) {
            return;
        }
        this.Z1 = z;
        if (z || o79Var.getAnimatedDrawable().b0 >= 20) {
            o79Var.getAnimatedDrawable().K(this.Z1 ? 50 : 100);
        } else {
            o79Var.getAnimatedDrawable().K(0);
        }
        o79Var.getAnimatedDrawable().start();
    }

    public final void j1(int i, boolean z) {
        this.D0.a(i, z);
        bra braVar = this.I;
        if (braVar != null) {
            braVar.Z(i, z);
        }
    }

    @Override // ih3
    public final void k(mh3 mh3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(mh3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        hib orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = mh3Var.getDialogId();
        fcb a = fcb.a((mc9) mh3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? ol.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    @Override // ih3
    public final boolean l() {
        return false;
    }

    public final boolean l0() {
        TLRPC.User X1;
        long j = this.m1;
        return j > 0 && (X1 = zg7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    public void l1(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            bra braVar = this.I;
            if (braVar != null) {
                if (z) {
                    M1();
                    braVar.g0();
                } else {
                    braVar.M();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.R1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.E0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.R1 = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.R1.setDuration(180L);
            this.R1.addListener(new t6a((byte) 2, this, z));
            this.R1.start();
            if (z) {
                M1();
            }
        }
    }

    public final void m(int i) {
        int i2;
        ona P = P(this.s1);
        this.s = -1;
        if (P != null) {
            P.h.G0();
            this.t1 = i;
            P.n.setVisibility(0);
            boolean j0 = j0(this.s1);
            nna nnaVar = P.n;
            if (j0) {
                nnaVar.setAdapter(w1(this.s1));
            } else {
                nnaVar.setAdapter(this.L);
            }
            nna nnaVar2 = P.n;
            int paddingLeft = nnaVar2.getPaddingLeft();
            nna nnaVar3 = P.n;
            int T = T(P.F);
            nnaVar3.h3 = T;
            int paddingRight = P.n.getPaddingRight();
            nna nnaVar4 = P.n;
            int S = S(s0());
            nnaVar4.i3 = S;
            nnaVar2.setPadding(paddingLeft, T, paddingRight, S);
            P.r.x1(i);
            P.n.c0();
            int i3 = 0;
            while (true) {
                ona[] onaVarArr = this.n0;
                if (i3 >= onaVarArr.length) {
                    break;
                }
                ona onaVar = onaVarArr[i3];
                if (onaVar != null && ((i2 = onaVar.F) == 0 || j0(i2))) {
                    ol.W3(onaVarArr[i3].h);
                }
                i3++;
            }
            byte b = 1;
            this.r1 = true;
            if (this.s1 == 0) {
                this.w1[0].g(true);
            }
            this.q1 = 0.0f;
            e1();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.M1.d();
            ofFloat.addUpdateListener(new pma(this, P, b));
            ofFloat.addListener(new jx0(this, j0(P.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(j63.f);
            ofFloat.setStartDelay(100L);
            ofFloat.setDuration(350L);
            ofFloat.start();
        }
    }

    public final boolean m0() {
        e eVar;
        if (this.g1 == null || (eVar = this.y1) == null) {
            return false;
        }
        return ne2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
    }

    public final void n() {
        int i = this.d2;
        int i2 = this.p2;
        k1((ol.M(6.666f) + i) - w2, this.S0);
        int i3 = i + i2;
        k1(i3, this.L0);
        k1(i3, this.E0);
        k1(ol.M(52.0f) + i + i2, this.N0);
        k1(ol.M(4.0f) + i + i2, this.M0);
        k1(ol.M(48.0f) + i + i2, this.c0);
        if (this.l2 != i2) {
            this.l2 = i2;
            Runnable runnable = this.k2;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final boolean n0() {
        int i = 0;
        while (true) {
            ona[] onaVarArr = this.n0;
            if (i >= onaVarArr.length) {
                return false;
            }
            ona onaVar = onaVarArr[i];
            if (onaVar != null) {
                yla ylaVar = onaVar.h;
                if (ylaVar != null && ylaVar.e0()) {
                    return true;
                }
                nna nnaVar = onaVarArr[i].n;
                if (nnaVar != null && nnaVar.e0()) {
                    return true;
                }
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n1(int i, boolean z) {
        int i2;
        ona P;
        tna tnaVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && j0(i) && W(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        joa[] joaVarArr = this.w1;
        if (z && (P = P(0)) != null) {
            ArrayList arrayList = joaVarArr[0].e;
            int K0 = P.x.K0();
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
                    tnaVar = (tna) z00.g(1, arrayList);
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
                    j91 j91Var = new j91(joaVarArr[0].q, i2, bundle);
                    j91Var.N = new v59(this, b);
                    this.y1.presentFragment(j91Var);
                }
            }
        }
        i2 = 0;
        byte b2 = 9;
        if (i != 9) {
        }
        j91 j91Var2 = new j91(joaVarArr[0].q, i2, bundle);
        j91Var2.N = new v59(this, b2);
        this.y1.presentFragment(j91Var2);
    }

    public final boolean o0() {
        rla rlaVar = this.b0;
        if (rlaVar != null && rlaVar.g()) {
            return true;
        }
        ula ulaVar = this.c0;
        return ulaVar != null && ulaVar.f;
    }

    public final void o1(int i) {
        int s1 = s1(getClosestTab());
        ula ulaVar = this.c0;
        if (s1 != i) {
            if (ulaVar != null) {
                ulaVar.b.e(i, ulaVar.d.i(i));
                return;
            }
            return;
        }
        ulaVar.setReorderingAlbums(true);
        toa t1 = t1(i);
        ona P = P(t1.a);
        if (P == null) {
            return;
        }
        yla ylaVar = P.h;
        for (int i2 = 0; i2 < ylaVar.getChildCount(); i2++) {
            View childAt = ylaVar.getChildAt(i2);
            if (childAt instanceof yoa) {
                ((yoa) childAt).l(true, true);
            }
        }
        soa soaVar = t1.c;
        if (soaVar != null && !soaVar.y) {
            soaVar.y = true;
        }
        G1(true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            ona[] onaVarArr = this.n0;
            if (i >= onaVarArr.length) {
                return;
            }
            yla ylaVar = onaVarArr[i].h;
            if (ylaVar != null) {
                ylaVar.getViewTreeObserver().addOnPreDrawListener(new wma(this, i, b));
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return D() || this.L0.I || onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        uoa uoaVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        ina inaVar = this.G1;
        int height = inaVar.e() != null ? inaVar.e().getHeight() : 0;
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
            } else if (childAt instanceof ona) {
                uoaVar = this;
                i3 = i;
                uoaVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                yla ylaVar = ((ona) childAt).h;
                ylaVar.setPadding(0, ylaVar.f3, 0, ylaVar.g3);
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
        if (!this.P1) {
            e eVar = this.y1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).h() && !D() && !this.a) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.E1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.E1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    fk5 fk5Var = this.H1;
                    if (fk5Var != null) {
                        fk5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= ol.M(90.0f) + this.d2) {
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
                    ona[] onaVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!b1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            onaVarArr[0].setTranslationX(0.0f);
                            onaVarArr[1].setTranslationX(this.k1 ? onaVarArr[0].getMeasuredWidth() : -onaVarArr[0].getMeasuredWidth());
                            g1(0.0f, onaVarArr[1].F);
                            T0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= ol.a1(true, 0.3f) && Math.abs(x) > abs) {
                            b1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        onaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            onaVarArr[1].setTranslationX(onaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            onaVarArr[1].setTranslationX(x - onaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / onaVarArr[0].getMeasuredWidth();
                        if (q()) {
                            this.r0 = V(abs2);
                            K1(abs2);
                            float U = U(abs2);
                            this.s0 = U;
                            this.u0.setVisibility((U == 0.0f || !q() || k0()) ? 4 : 0);
                        } else {
                            this.r0 = 0.0f;
                        }
                        G1(false);
                        g1(abs2, onaVarArr[1].F);
                        T0(getTabProgress());
                        S0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.z1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    r1(motionEvent);
                }
                return this.A1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean l0 = l0();
        long j = this.m1;
        e eVar = this.y1;
        if (l0) {
            TLRPC.User X1 = zg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
            return X1 != null && X1.bot && X1.bot_can_edit;
        }
        if (s0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().O1().g(j);
    }

    public final boolean p0(int i) {
        return i == 7 ? this.G1.Y() : (q0() || i == 0 || j0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p1(boolean z) {
        ona[] onaVarArr;
        ona onaVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            onaVarArr = this.n0;
            if (i >= onaVarArr.length) {
                onaVar = null;
                break;
            }
            int i2 = onaVarArr[i].F;
            if (i2 == 0 || j0(i2)) {
                break;
            } else {
                i++;
            }
        }
        onaVar = onaVarArr[i];
        if (onaVar != null) {
            int i3 = onaVar.F;
            this.s1 = i3;
            boolean j0 = j0(i3);
            int[] iArr = this.p1;
            int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], z);
            this.t1 = R;
            if (R != iArr[j0 ? 1 : 0]) {
                if (this.n1 && j0(this.s1)) {
                    return;
                }
                onaVar.n.setVisibility(0);
                boolean j02 = j0(this.s1);
                nna nnaVar = onaVar.n;
                if (j02) {
                    nnaVar.setAdapter(w1(this.s1));
                } else {
                    nnaVar.setAdapter(this.L);
                }
                nna nnaVar2 = onaVar.n;
                nnaVar2.setPadding(nnaVar2.getPaddingLeft(), T(this.s1), onaVar.n.getPaddingRight(), S(s0()));
                onaVar.r.x1(R);
                onaVar.n.c0();
                onaVar.r.O = new oma(this, onaVar, objArr == true ? 1 : 0);
                ol.W3(onaVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    e1();
                    return;
                }
                for (ona onaVar2 : onaVarArr) {
                    if (onaVar2.F == this.s1) {
                        onaVar2.r.g1(this.s, this.w - onaVar2.n.getPaddingTop());
                    }
                }
            }
        }
    }

    public boolean q() {
        return !(this instanceof li5);
    }

    public boolean q0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void q1() {
        int i = 0;
        while (true) {
            ona[] onaVarArr = this.n0;
            if (i >= onaVarArr.length) {
                return;
            }
            int childCount = onaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = onaVarArr[i].h.getChildAt(i2);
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

    public boolean r0() {
        return false;
    }

    public final void r1(MotionEvent motionEvent) {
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
                    b1(motionEvent, f < 0.0f);
                }
            }
            if (this.A1) {
                ona[] onaVarArr = this.n0;
                float x = onaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) onaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new dja(this, b));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(onaVarArr[0], (Property<ona, Float>) property, 0.0f), ObjectAnimator.ofFloat(onaVarArr[1], (Property<ona, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(onaVarArr[0], (Property<ona, Float>) property, 0.0f), ObjectAnimator.ofFloat(onaVarArr[1], (Property<ona, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = onaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(onaVarArr[0], (Property<ona, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(onaVarArr[1], (Property<ona, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(onaVarArr[0], (Property<ona, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(onaVarArr[1], (Property<ona, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(u2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (ol.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(es7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new tma(this, b));
                this.i1.start();
                this.j1 = true;
                this.A1 = false;
                S0();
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

    public final boolean s() {
        ona onaVar;
        ona[] onaVarArr = this.n0;
        if (onaVarArr != null && (onaVar = onaVarArr[0]) != null) {
            boolean j0 = j0(onaVar.F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public boolean s0() {
        return false;
    }

    public final int s1(int i) {
        toa u1 = u1(i);
        if (u1 == null) {
            return -1;
        }
        return u1.b;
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
        qma qmaVar = this.L0;
        if (qmaVar != null) {
            qmaVar.setInitialTabId(k0() ? 9 : 8);
        }
        N1(true);
        z1(false);
    }

    public void setCommonGroupsCount(int i) {
        if (this.G == 0) {
            this.a1[6] = i;
        }
        N1(true);
        y();
    }

    public void setForwardRestrictedHint(fk5 fk5Var) {
        this.H1 = fk5Var;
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
        N1(true);
        y();
        if (iArr2[0] >= 0) {
            G0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.k2 = runnable;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.O1 = i2;
        int i5 = 0;
        while (true) {
            ona[] onaVarArr = this.n0;
            if (i5 >= onaVarArr.length) {
                break;
            }
            onaVarArr[i5].setTranslationY(this.O1);
            i5++;
        }
        ul3 ul3Var = this.S0;
        if (ul3Var == null) {
            mma mmaVar = this.U0;
            if (mmaVar != null) {
                mmaVar.setTranslationY(ol.M(48.0f) + i2);
            }
        } else if (ul3Var != null) {
            ul3Var.setTranslationY(this.O1);
        }
        this.R0 = i2;
        em1 em1Var = this.N0;
        em1Var.setTranslationY((em1Var.getTag() == null ? -ol.M(48.0f) : 0) + this.R0);
    }

    public void setPagesGlassEngine(e25 e25Var) {
        this.h2 = e25Var;
        rla rlaVar = this.b0;
        if (rlaVar != null) {
            rlaVar.setGlassEngine(e25Var);
        }
        for (ona onaVar : this.n0) {
            if (onaVar != null) {
                onaVar.h.setCaptureSectionsDecoratorAllowed(true);
                e25Var.b(onaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.b2 != i) {
            this.b2 = i;
            ona[] onaVarArr = this.n0;
            if (onaVarArr != null) {
                for (ona onaVar : onaVarArr) {
                    if (onaVar != null) {
                        yla ylaVar = onaVar.h;
                        int paddingLeft = ylaVar.getPaddingLeft();
                        yla ylaVar2 = onaVar.h;
                        int i2 = ylaVar2.f3;
                        int paddingRight = ylaVar2.getPaddingRight();
                        yla ylaVar3 = onaVar.h;
                        int S = S(s0());
                        ylaVar3.i3 = S;
                        ylaVar.setPadding(paddingLeft, i2, paddingRight, S);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.g2 != i) {
            this.g2 = i;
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
            ona[] onaVarArr = this.n0;
            if (i >= onaVarArr.length) {
                return;
            }
            D1(onaVarArr[i], true);
            i++;
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        TLRPC.UserFull userFull2 = this.h1;
        boolean z = userFull2 != null && userFull2.stories_pinned_available;
        this.h1 = userFull;
        N1(true);
        if (userFull == null || z == userFull.stories_pinned_available) {
            return;
        }
        f1(8);
    }

    public void setVisibleHeight(int i) {
        this.Q1 = i;
        int i2 = 0;
        while (true) {
            ona[] onaVarArr = this.n0;
            if (i2 >= onaVarArr.length) {
                break;
            }
            float f = (-(getMeasuredHeight() - Math.max(i, ol.M(onaVarArr[i2].F == 8 ? 280.0f : 120.0f)))) / 2.0f;
            onaVarArr[i2].w.setTranslationY(f);
            onaVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        qla qlaVar = this.a0;
        if (qlaVar != null) {
            qlaVar.setVisibleHeight(i);
        }
        rla rlaVar = this.b0;
        if (rlaVar != null) {
            rlaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        ona onaVar;
        ona[] onaVarArr = this.n0;
        if (onaVarArr != null && (onaVar = onaVarArr[0]) != null && (!this.n1 || !j0(onaVar.F))) {
            boolean j0 = j0(onaVarArr[0].F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final toa t1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.m2;
        toa toaVar = (toa) hashMap.get(valueOf);
        if (toaVar != null) {
            return toaVar;
        }
        toa toaVar2 = new toa(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), toaVar2);
        this.n2.put(Integer.valueOf(toaVar2.a), Integer.valueOf(i));
        return toaVar2;
    }

    public final boolean u0() {
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || t0(getClosestTab())) && this.F1)) {
            return false;
        }
        rla rlaVar = this.b0;
        if (rlaVar != null && rlaVar.g()) {
            return false;
        }
        ula ulaVar = this.c0;
        return ((ulaVar != null && ulaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final toa u1(int i) {
        Integer num = (Integer) this.n2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (toa) this.m2.get(num);
    }

    @Override // ptb
    public final void updateColors() {
        try {
            this.J1.a(c0(xtb.d6));
            de0 de0Var = this.G0;
            if (de0Var != null) {
                de0Var.a(c0(xtb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(xtb.y8));
            }
            B1();
            invalidate();
            for (ona onaVar : this.n0) {
                if (onaVar != null && onaVar.M) {
                    onaVar.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void v0(int i, int i2, int i3, boolean z) {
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
        ona P = P(i);
        if (P != null && P.h.getAdapter() != null) {
            P.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            ona[] onaVarArr = this.n0;
            if (i4 >= onaVarArr.length) {
                return;
            }
            ona onaVar = onaVarArr[i4];
            if (onaVar.F == i) {
                onaVar.x.g1(Math.min(joaVarArr[i].e() - 1, joaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final roa v1(int i) {
        toa u1;
        if (i == 8) {
            return this.f0;
        }
        if (i == 9) {
            return this.h0;
        }
        if (!t0(i) || (u1 = u1(i)) == null) {
            return null;
        }
        return u1.c;
    }

    public final void w(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        qla qlaVar;
        bna bnaVar;
        rla rlaVar;
        ona[] onaVarArr = this.n0;
        int length = onaVarArr.length;
        for (int i = 0; i < length; i++) {
            ona onaVar = onaVarArr[i];
            if (onaVar != null && onaVar.getVisibility() == 0) {
                if (onaVar.P != null) {
                    RectF rectF2 = this.j2;
                    if (zoc.c(onaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        onaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (onaVar.F == 14 && (rlaVar = this.b0) != null && rlaVar.getParent() == onaVar) {
                    for (View view : rlaVar.h.getViewPages()) {
                        if ((view instanceof kz8) && view.getVisibility() == 0) {
                            wa waVar = ((kz8) view).f;
                            rl0.a(waVar, canvas, rectF, waVar, viewGroup);
                        }
                    }
                } else {
                    mc9 currentListView = (onaVar.F == 12 && (bnaVar = this.W) != null && bnaVar.getParent() == onaVar) ? bnaVar.a.A0 : (onaVar.F == 13 && (qlaVar = this.a0) != null && qlaVar.getParent() == onaVar) ? qlaVar.getCurrentListView() : onaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        rl0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final /* synthetic */ void w0(String str) {
        getStoriesController().q(this.m1, str, new nla(this, (byte) 0));
    }

    public final roa w1(int i) {
        toa u1;
        if (i == 8) {
            return this.g0;
        }
        if (i == 9) {
            return this.i0;
        }
        if (!t0(i) || (u1 = u1(i)) == null) {
            return null;
        }
        return u1.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x() {
        uoa uoaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        ona P = P(0);
        if (P != null && P.getMeasuredHeight() > 0 && P.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(P.getMeasuredWidth(), P.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                ve4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                P.h.draw(new Canvas(bitmap2));
                View view = new View(P.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                P.addView(view);
                uoaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new b22(uoaVar, view, P, bitmap2, (byte) 5)).start();
                P.h.setAlpha(0.0f);
                P.h.animate().alpha(1.0f).setUpdateListener(new dja(P, (byte) 2)).setDuration(200L).start();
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
                uoaVar.v0(0, !uh3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                uoaVar.G0(false);
                uoaVar.G1.W();
                boolean B = uh3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    t87 t87Var = (t87) arrayList.get(i);
                    joa joaVar2 = joaVarArr[0];
                    byte b2 = joaVar2.q;
                    if (b2 == 0) {
                        joaVar2.a(t87Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (t87.R3(t87Var.k)) {
                            joaVarArr[0].a(t87Var, 0, false, B);
                        }
                    } else if (!t87.R3(t87Var.k)) {
                        joaVarArr[0].a(t87Var, 0, false, B);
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
        uoaVar.v0(0, !uh3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        uoaVar.G0(false);
        uoaVar.G1.W();
        boolean B2 = uh3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final void x0(TL_stories.StoryItem storyItem, rbb rbbVar) {
        getStoriesController().b(rbbVar.a, this.m1, storyItem);
        ol.e3(new kca((Object) this, (Object) rbbVar, (byte) 10), 100L);
    }

    public final int x1(sc9 sc9Var) {
        if (sc9Var == this.f0) {
            return 8;
        }
        if (sc9Var == this.h0) {
            return 9;
        }
        for (toa toaVar : this.m2.values()) {
            if (toaVar.c == sc9Var) {
                return toaVar.a;
            }
        }
        return -1;
    }

    public final void y() {
        qma qmaVar = this.L0;
        if (qmaVar.d(qmaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = qmaVar.getFirstTabId();
        qmaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        z1(false);
    }

    public final /* synthetic */ void y0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new pw9(this, storyItem, (byte) 7));
    }

    public final int y1(sc9 sc9Var) {
        if (sc9Var == this.g0) {
            return 8;
        }
        if (sc9Var == this.i0) {
            return 9;
        }
        for (toa toaVar : this.m2.values()) {
            if (toaVar.d == sc9Var) {
                return toaVar.a;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(ona onaVar, mc9 mc9Var, v86 v86Var) {
        int i;
        byte b;
        boolean[] zArr;
        pd9 L;
        yla ylaVar;
        qbb qbbVar;
        if (this.r1 || this.N1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (mc9Var.getFastScroll() == null || !mc9Var.getFastScroll().n || currentTimeMillis - onaVar.a >= 300) {
            onaVar.a = currentTimeMillis;
            if (this.Y0 && this.X0 && onaVar.F != 11) {
                return;
            }
            byte b2 = 7;
            if (onaVar.F != 7) {
                int K0 = v86Var.K0();
                int abs = K0 == -1 ? 0 : Math.abs(v86Var.M0() - K0) + 1;
                int b3 = mc9Var.getAdapter() == null ? 0 : mc9Var.getAdapter().b();
                int i2 = onaVar.F;
                int[] iArr = this.p1;
                joa[] joaVarArr = this.w1;
                if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 4) {
                    b3 = joaVarArr[i2].d() + joaVarArr[i2].a.size();
                    joa joaVar = joaVarArr[i2];
                    if (joaVar.h && joaVar.e.size() > 2 && onaVar.F == 0 && joaVarArr[i2].a.size() != 0) {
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
                            this.N1 = q49Var;
                            ol.d3(q49Var);
                            return;
                        }
                    }
                }
                int i3 = onaVar.F;
                if (i3 != 7) {
                    boolean j0 = j0(i3);
                    int i4 = onaVar.F;
                    if (j0) {
                        roa v1 = v1(i4);
                        if (v1 == null || (qbbVar = v1.s) == null || K0 + abs <= qbbVar.i() - iArr[1]) {
                            return;
                        }
                        v1.P();
                        return;
                    }
                    byte b4 = 6;
                    if (i4 == 6) {
                        if (abs > 0) {
                            hna hnaVar = this.S;
                            boolean z = hnaVar.h;
                            ArrayList arrayList = hnaVar.d;
                            if (z || hnaVar.e || arrayList.isEmpty() || K0 + abs < b3 - 5) {
                                return;
                            }
                            hnaVar.E(((TLRPC.Chat) z00.g(1, arrayList)).id);
                            return;
                        }
                        return;
                    }
                    e eVar = this.y1;
                    if (i4 == 11) {
                        int i5 = 0;
                        int i6 = -1;
                        while (true) {
                            int childCount = onaVar.h.getChildCount();
                            ylaVar = onaVar.h;
                            if (i5 >= childCount) {
                                break;
                            }
                            View childAt = ylaVar.getChildAt(i5);
                            onaVar.h.getClass();
                            i6 = Math.max(RecyclerView.S(childAt), i6);
                            i5++;
                        }
                        sc9 adapter = ylaVar.getAdapter();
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
                            H0(onaVar.F);
                        }
                    }
                    ona onaVar2 = this.n0[0];
                    if (onaVar2.h == mc9Var) {
                        int i11 = onaVar2.F;
                        if ((i11 != 0 && i11 != 5) || K0 == -1 || (L = mc9Var.L(K0)) == null) {
                            return;
                        }
                        int i12 = L.f;
                        if (i12 == 0 || i12 == 12) {
                            View view = L.a;
                            boolean z2 = view instanceof zoa;
                            em1 em1Var = this.N0;
                            if (!z2) {
                                if (view instanceof sy2) {
                                    em1Var.i0(((sy2) view).getDate(), false, true);
                                }
                            } else {
                                zoa zoaVar = (zoa) view;
                                t87 t87Var = zoaVar.e <= 0 ? null : zoaVar.b[0];
                                if (t87Var != null) {
                                    em1Var.i0(t87Var.k.date, false, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void z0(HashSet hashSet, TL_stories.StoryItem storyItem, cy5 cy5Var, rbb rbbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(rbbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(rbbVar.a, j, storyItem);
            a0 = pf6.a0(null, null, 2131744374, rbbVar.b);
        } else {
            xbb storiesController = getStoriesController();
            int i = rbbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = pf6.a0(null, null, 2131744134, rbbVar.b);
        }
        b41.b0(this.y1).Q(R.raw.contact_check, 36, ol.T2(a0)).j();
        cy5Var.v();
    }

    public final void z1(boolean z) {
        ona[] onaVarArr;
        ona[] onaVarArr2;
        r7 r7Var;
        hd9 hd9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        hd9 hd9Var2;
        int i;
        int i2;
        int i3;
        boolean z5;
        hd9 hd9Var3;
        int i4;
        int i5;
        boolean z6;
        hd9 hd9Var4;
        rla rlaVar = this.b0;
        if (rlaVar != null) {
            rlaVar.i();
        }
        int i6 = 0;
        while (true) {
            onaVarArr = this.n0;
            if (i6 >= onaVarArr.length) {
                break;
            }
            onaVarArr[i6].h.G0();
            i6++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) onaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = ol.M(I0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        sc9 adapter = onaVarArr[z ? 1 : 0].h.getAdapter();
        sc9 sc9Var = this.f0;
        iy5 iy5Var = this.e0;
        if (adapter == sc9Var) {
            iy5Var.h(null);
        }
        boolean z7 = this.Y0;
        bra braVar = this.I;
        ina inaVar = this.G1;
        a aVar = this.H;
        coa coaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i7 = 100;
        if (z7 && this.X0) {
            ona onaVar = onaVarArr[z ? 1 : 0];
            if (onaVar.f == null) {
                onaVar.f = new hd9();
            }
            ona onaVar2 = onaVarArr[z ? 1 : 0];
            hd9 hd9Var5 = onaVar2.f;
            goa goaVar = this.V;
            mna mnaVar = this.m0;
            qna qnaVar = this.k0;
            qna qnaVar2 = this.l0;
            qna qnaVar3 = this.j0;
            if (z) {
                int i8 = onaVar2.F;
                if (i8 != 0) {
                    hd9Var4 = hd9Var5;
                    if (i8 != 2 && i8 != 5 && i8 != 6 && (i8 != 7 || inaVar.Y())) {
                        String obj = r7Var2 != null ? r7Var2.getSearchField().getText().toString() : "";
                        int i9 = onaVarArr[z ? 1 : 0].F;
                        if (i9 == 1) {
                            if (qnaVar3 != null) {
                                qnaVar3.G(obj, false);
                                if (adapter != qnaVar3) {
                                    d1(adapter);
                                    onaVarArr[z ? 1 : 0].h.setAdapter(qnaVar3);
                                }
                            }
                        } else if (i9 == 3) {
                            if (qnaVar2 != null) {
                                qnaVar2.G(obj, false);
                                if (adapter != qnaVar2) {
                                    d1(adapter);
                                    onaVarArr[z ? 1 : 0].h.setAdapter(qnaVar2);
                                }
                            }
                        } else if (i9 == 4) {
                            if (qnaVar != null) {
                                qnaVar.G(obj, false);
                                if (adapter != qnaVar) {
                                    d1(adapter);
                                    onaVarArr[z ? 1 : 0].h.setAdapter(qnaVar);
                                }
                            }
                        } else if (i9 == 7) {
                            if (mnaVar != null) {
                                mnaVar.F(obj, false);
                                if (adapter != mnaVar) {
                                    d1(adapter);
                                    onaVarArr[z ? 1 : 0].h.setAdapter(mnaVar);
                                }
                            }
                        } else if (i9 == 11) {
                            if (goaVar != null) {
                                goaVar.E(this.Z0, obj);
                                if (adapter != goaVar) {
                                    d1(adapter);
                                    onaVarArr[z ? 1 : 0].h.setAdapter(goaVar);
                                }
                            }
                        } else if (i9 == 15 && coaVar != null && adapter != coaVar) {
                            d1(adapter);
                            yla ylaVar = onaVarArr[z ? 1 : 0].h;
                            coaVar.r = ylaVar;
                            ylaVar.setAdapter(coaVar);
                        }
                    }
                }
                this.Y0 = false;
                nma nmaVar = this.M0;
                if (nmaVar != null) {
                    nmaVar.g(false);
                }
                this.X0 = false;
                z1(true);
                return;
            }
            hd9Var4 = hd9Var5;
            if (onaVar2.h != null) {
                int i10 = onaVar2.F;
                if (i10 == 1) {
                    if (adapter != qnaVar3) {
                        d1(adapter);
                        onaVarArr[z ? 1 : 0].h.setAdapter(qnaVar3);
                    }
                    qnaVar3.f();
                } else if (i10 == 3) {
                    if (adapter != qnaVar2) {
                        d1(adapter);
                        onaVarArr[z ? 1 : 0].h.setAdapter(qnaVar2);
                    }
                    qnaVar2.f();
                } else if (i10 == 4) {
                    if (adapter != qnaVar) {
                        d1(adapter);
                        onaVarArr[z ? 1 : 0].h.setAdapter(qnaVar);
                    }
                    qnaVar.f();
                } else if (i10 == 7) {
                    if (adapter != mnaVar) {
                        d1(adapter);
                        onaVarArr[z ? 1 : 0].h.setAdapter(mnaVar);
                    }
                    mnaVar.f();
                } else if (i10 == 11) {
                    if (adapter != goaVar) {
                        d1(adapter);
                        onaVarArr[z ? 1 : 0].h.setAdapter(goaVar);
                    }
                    goaVar.f();
                }
            }
            onaVarArr2 = onaVarArr;
            r7Var = r7Var2;
            hd9Var3 = hd9Var4;
            i = 4;
            z4 = false;
            z5 = false;
            i3 = 8;
        } else {
            ona onaVar3 = onaVarArr[z ? 1 : 0];
            if (onaVar3.e == null) {
                onaVar3.e = new hd9();
            }
            ona onaVar4 = onaVarArr[z ? 1 : 0];
            hd9 hd9Var6 = onaVar4.e;
            onaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i11 = onaVarArr[z ? 1 : 0].F;
            if (i11 == 8 || t0(i11)) {
                layoutParams.topMargin = ol.M(I0());
            }
            yla ylaVar2 = onaVarArr[z ? 1 : 0].h;
            int paddingLeft = ylaVar2.getPaddingLeft();
            ona onaVar5 = onaVarArr[z ? 1 : 0];
            onaVarArr2 = onaVarArr;
            yla ylaVar3 = onaVar5.h;
            int T = T(onaVar5.F);
            ylaVar3.h3 = T;
            int paddingRight = onaVarArr2[z ? 1 : 0].h.getPaddingRight();
            yla ylaVar4 = onaVarArr2[z ? 1 : 0].h;
            int S = S(s0());
            ylaVar4.i3 = S;
            ylaVar2.setPadding(paddingLeft, T, paddingRight, S);
            int i12 = onaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            sc9 sc9Var2 = this.N;
            hna hnaVar = this.S;
            eoa eoaVar = this.U;
            View view = this.a0;
            bna bnaVar = this.W;
            r7Var = r7Var2;
            joa[] joaVarArr = this.w1;
            if (i12 == 0) {
                sc9 sc9Var3 = this.K;
                if (adapter != sc9Var3) {
                    d1(adapter);
                    onaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var3);
                }
                int i13 = -ol.M(1.0f);
                layoutParams.rightMargin = i13;
                layoutParams.leftMargin = i13;
                joa joaVar = joaVarArr[0];
                boolean z8 = joaVar.h && !joaVar.e.isEmpty();
                i7 = iArr[0];
                onaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                hd9Var = joaVarArr[0].x;
                z4 = z8;
                z2 = false;
            } else {
                if (i12 == 1) {
                    joa joaVar2 = joaVarArr[1];
                    z3 = joaVar2.h && !joaVar2.e.isEmpty();
                    if (adapter != sc9Var2) {
                        d1(adapter);
                        onaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var2);
                    }
                } else if (i12 == 2) {
                    joa joaVar3 = joaVarArr[2];
                    z3 = joaVar3.h && !joaVar3.e.isEmpty();
                    sc9 sc9Var4 = this.O;
                    if (adapter != sc9Var4) {
                        d1(adapter);
                        onaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var4);
                    }
                } else {
                    if (i12 == 3) {
                        sc9 sc9Var5 = this.M;
                        if (adapter != sc9Var5) {
                            d1(adapter);
                            onaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var5);
                        }
                    } else if (i12 == 4) {
                        joa joaVar4 = joaVarArr[4];
                        z3 = joaVar4.h && !joaVar4.e.isEmpty();
                        sc9 sc9Var6 = this.P;
                        if (adapter != sc9Var6) {
                            d1(adapter);
                            onaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var6);
                        }
                    } else {
                        if (i12 == 5) {
                            sc9 sc9Var7 = this.R;
                            if (adapter != sc9Var7) {
                                d1(adapter);
                                onaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var7);
                            }
                        } else if (i12 == 15) {
                            if (adapter != coaVar) {
                                d1(adapter);
                                yla ylaVar5 = onaVarArr2[z ? 1 : 0].h;
                                coaVar.r = ylaVar5;
                                ylaVar5.setAdapter(coaVar);
                            }
                        } else if (i12 == 6) {
                            if (adapter != hnaVar) {
                                d1(adapter);
                                onaVarArr2[z ? 1 : 0].h.setAdapter(hnaVar);
                            }
                        } else if (i12 == 7) {
                            sc9 sc9Var8 = this.d0;
                            if (adapter != sc9Var8) {
                                d1(adapter);
                                onaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var8);
                            }
                        } else if (j0(i12)) {
                            sc9 v1 = v1(onaVarArr2[z ? 1 : 0].F);
                            if (adapter != v1) {
                                d1(adapter);
                                onaVarArr2[z ? 1 : 0].h.setAdapter(v1);
                                onaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            ona onaVar6 = onaVarArr2[z ? 1 : 0];
                            if (onaVar6.F != 9) {
                                iy5Var.h(onaVar6.h);
                            }
                            i7 = iArr[1];
                        } else {
                            int i14 = onaVarArr2[z ? 1 : 0].F;
                            if (i14 == 10) {
                                sc9 sc9Var9 = this.T;
                                if (adapter != sc9Var9) {
                                    d1(adapter);
                                    onaVarArr2[z ? 1 : 0].h.setAdapter(sc9Var9);
                                }
                            } else if (i14 == 11) {
                                if (adapter != eoaVar) {
                                    d1(adapter);
                                    onaVarArr2[z ? 1 : 0].h.setAdapter(eoaVar);
                                    iy5 iy5Var2 = eoaVar.w;
                                    yla ylaVar6 = onaVarArr2[z ? 1 : 0].h;
                                    eoaVar.s = ylaVar6;
                                    iy5Var2.h(ylaVar6);
                                }
                                hd9Var = eoaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i14 == 12) {
                                if (adapter != null) {
                                    d1(adapter);
                                    onaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (bnaVar.getParent() != onaVarArr2[z ? 1 : 0]) {
                                    ol.C2(bnaVar);
                                    onaVarArr2[z ? 1 : 0].addView(bnaVar, tye.d(-1, -1.0f, es7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    k1(ol.M(56.0f) + this.d2, bnaVar);
                                }
                            } else if (i14 == 13) {
                                if (adapter != null) {
                                    d1(adapter);
                                    onaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != onaVarArr2[z ? 1 : 0]) {
                                    ol.C2(view);
                                    onaVarArr2[z ? 1 : 0].addView(view);
                                    k1(this.d2, view);
                                }
                            } else if (i14 == 14) {
                                if (adapter != null) {
                                    d1(adapter);
                                    onaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (rlaVar != null && rlaVar.getParent() != onaVarArr2[z ? 1 : 0]) {
                                    ol.C2(rlaVar);
                                    onaVarArr2[z ? 1 : 0].addView(rlaVar);
                                    onaVarArr2[z ? 1 : 0].w.setVisibility(4);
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
            I1(onaVarArr2[z ? 1 : 0]);
            if (z2) {
                onaVarArr2[z ? 1 : 0].h.setSections(false);
                hd9Var2 = hd9Var;
            } else {
                yla ylaVar7 = onaVarArr2[z ? 1 : 0].h;
                ylaVar7.getClass();
                hd9Var2 = hd9Var;
                vub.l(ylaVar7, 20, xtb.i6, ylaVar7.o2);
                ylaVar7.U2 = false;
                ylaVar7.I2 = null;
                ylaVar7.J2 = null;
                ylaVar7.M2 = 0.0f;
                ylaVar7.N2 = null;
                ylaVar7.O2 = null;
                ylaVar7.K2 = null;
                yb9 yb9Var = ylaVar7.H2;
                if (yb9Var != null) {
                    ylaVar7.t0(yb9Var);
                    ylaVar7.H2 = null;
                }
                wk0 wk0Var = ylaVar7.S2;
                if (wk0Var != null) {
                    ylaVar7.t0(wk0Var);
                    ylaVar7.S2 = null;
                }
            }
            H1(onaVarArr2[z ? 1 : 0]);
            ona onaVar7 = onaVarArr2[z ? 1 : 0];
            int i15 = onaVar7.F;
            yla ylaVar8 = onaVar7.h;
            if (i15 == 11) {
                ylaVar8.setItemAnimator(onaVar7.d);
            } else {
                ylaVar8.setItemAnimator(null);
                if (eoaVar != null && onaVarArr2[z ? 1 : 0].h == eoaVar.s) {
                    iy5 iy5Var3 = eoaVar.w;
                    eoaVar.s = null;
                    iy5Var3.h(null);
                }
            }
            if (bnaVar != null && onaVarArr2[z ? 1 : 0].F != 12 && bnaVar.getParent() == onaVarArr2[z ? 1 : 0]) {
                bnaVar.a.onRemoveFromParent();
                onaVarArr2[z ? 1 : 0].removeView(bnaVar);
            }
            if (view != null && onaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                ona onaVar8 = onaVarArr2[z ? 1 : 0];
                if (parent == onaVar8) {
                    onaVar8.removeView(view);
                }
            }
            if (rlaVar != null && onaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = rlaVar.getParent();
                ona onaVar9 = onaVarArr2[z ? 1 : 0];
                if (parent2 == onaVar9) {
                    onaVar9.removeView(rlaVar);
                }
            }
            int i16 = onaVarArr2[z ? 1 : 0].F;
            if (i16 == 0 || i16 == 11 || j0(i16) || (i4 = onaVarArr2[z ? 1 : 0].F) == 2 || i4 == 5 || i4 == 6 || ((i4 == 7 && !inaVar.Y()) || (i5 = onaVarArr2[z ? 1 : 0].F) == 10 || i5 == 13 || i5 == 14)) {
                i = 4;
                if (z) {
                    this.A0 = (byte) 2;
                } else {
                    this.A0 = (byte) 0;
                    if (r7Var != null) {
                        setSearchItemVisibility((s0() || this.Y0) ? 8 : 4);
                    }
                }
            } else if (z) {
                if (r7Var != null && r7Var.getVisibility() == 4) {
                    if (!(braVar != null ? braVar.N : aVar.o0)) {
                        if (q()) {
                            this.A0 = (byte) 1;
                            setSearchItemVisibility(0);
                        } else {
                            setSearchItemVisibility(s0() ? 8 : 4);
                        }
                        float f = z ? 1.0f : 0.0f;
                        this.r0 = V(f);
                        K1(1.0f - f);
                        i = 4;
                        z6 = false;
                        G1(z6);
                    }
                }
                z6 = false;
                this.A0 = (byte) 0;
                this.r0 = 1.0f;
                i = 4;
                G1(z6);
            } else {
                z6 = false;
                if (r7Var != null) {
                    i = 4;
                    if (r7Var.getVisibility() == 4) {
                        if (q()) {
                            this.A0 = (byte) 0;
                            this.r0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            setSearchItemVisibility(s0() ? 8 : 4);
                            this.r0 = 0.0f;
                        }
                    }
                    G1(z6);
                }
                i = 4;
                G1(z6);
            }
            int i17 = onaVarArr2[z ? 1 : 0].F;
            if (i17 == 6) {
                if (!hnaVar.e && !hnaVar.h && hnaVar.d.isEmpty()) {
                    hnaVar.E(0L);
                }
            } else if (i17 != 7) {
                if (j0(i17)) {
                    roa v12 = v1(onaVarArr2[z ? 1 : 0].F);
                    if (v12 != null) {
                        qbb qbbVar = v12.s;
                        v12.P();
                        onaVarArr2[z ? 1 : 0].w.e(qbbVar != null && (qbbVar.k() || (d0() && qbbVar.g() > 0)), z);
                        z4 = (qbbVar == null || qbbVar.g() <= 0 || q0()) ? false : true;
                    }
                } else {
                    int i18 = onaVarArr2[z ? 1 : 0].F;
                    if (i18 != 10 && i18 != 11 && i18 != 12 && i18 != 13 && i18 != 14) {
                        if (i18 == 15) {
                            i18 = 8;
                        }
                        joa joaVar5 = joaVarArr[i18];
                        if (!joaVar5.g && !joaVar5.i[0] && joaVar5.a.isEmpty()) {
                            joaVarArr[i18].g = true;
                            sc9Var2.f();
                            if (i18 == 0) {
                                byte b = joaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), joaVarArr[i2].p, null, null);
                            }
                            i2 = i18;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), joaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i19 = onaVarArr2[z ? 1 : 0].F;
            if (i19 == 8 || t0(i19)) {
                ona onaVar10 = onaVarArr2[z ? 1 : 0];
                kma kmaVar = onaVar10.w;
                boolean t0 = t0(onaVar10.F);
                int s1 = s1(onaVarArr2[z ? 1 : 0].F);
                af0 af0Var = kmaVar.b;
                a61 a61Var = kmaVar.f;
                af0Var.setVisibility((t0 || r0() || l0()) ? 8 : 0);
                if (t0) {
                    a61Var.setVisibility(0);
                    a61Var.h(pf6.M0(2131744448, null), false);
                    i3 = 8;
                } else if (r0()) {
                    i3 = 8;
                    a61Var.setVisibility(8);
                } else {
                    i3 = 8;
                    kmaVar.setStickerType(11);
                    a61Var.setVisibility(!q0() ? 0 : 8);
                    a61Var.h(f(), false);
                }
                lva lvaVar = kmaVar.d;
                if (t0) {
                    lvaVar.setText(pf6.M0(2131744426, null));
                    kmaVar.e.setText(pf6.M0(2131744427, null));
                } else {
                    lvaVar.setText(pf6.M0(!q0() ? s0() ? 2131747894 : 2131747865 : 2131747922, null));
                    kmaVar.e.setText(s0() ? pf6.M0(2131747866, null) : "");
                }
                a61Var.setOnClickListener(new uy8(this, t0, s1, (byte) 1));
            } else {
                ona onaVar11 = onaVarArr2[z ? 1 : 0];
                if (onaVar11.F == 9) {
                    if (r0()) {
                        onaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        onaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        onaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        onaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        onaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        onaVarArr2[z ? 1 : 0].w.f.h(f(), false);
                    }
                    onaVarArr2[z ? 1 : 0].w.d.setText(pf6.M0(2131747964, null));
                    onaVarArr2[z ? 1 : 0].w.e.setText(s0() ? pf6.M0(2131747965, null) : "");
                    onaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new uka(this, (byte) 3));
                    i3 = 8;
                } else {
                    onaVar11.w.b.setVisibility(0);
                    onaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    onaVarArr2[z ? 1 : 0].w.d.setText(pf6.M0(2131747885, null));
                    onaVarArr2[z ? 1 : 0].w.e.setText(pf6.M0(2131745522, null));
                    i3 = 8;
                    onaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z5 = false;
            onaVarArr2[z ? 1 : 0].h.setVisibility(0);
            hd9Var3 = hd9Var2;
        }
        int i20 = i7;
        ona onaVar12 = onaVarArr2[z ? 1 : 0];
        onaVar12.b = z4;
        D1(onaVar12, z5);
        onaVarArr2[z ? 1 : 0].x.x1(i20);
        onaVarArr2[z ? 1 : 0].h.c0();
        if (hd9Var3 != null) {
            onaVarArr2[z ? 1 : 0].h.setRecycledViewPool(hd9Var3);
            onaVarArr2[z ? 1 : 0].n.setRecycledViewPool(hd9Var3);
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
                    setSearchItemVisibility(s0() ? i3 : i);
                }
                G1(false);
            }
        }
    }

    public void J0(SparseArray sparseArray) {
    }

    public void K0() {
    }

    public void Q0() {
    }

    public void R0(boolean z) {
    }

    public int c1(int i) {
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
