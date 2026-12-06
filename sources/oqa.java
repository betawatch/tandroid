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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class oqa extends FrameLayout implements kvb, ut7, oh3, wd9 {
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final wn4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final je0 G0;
    public final dpa G1;
    public final a H;
    public final ArrayList H0;
    public uk5 H1;
    public final ata I;
    public final ArrayList I0;
    public final nvb I1;
    public final hta J;
    public final ArrayList J0;
    public final n35 J1;
    public final voa K;
    public final ArrayList K0;
    public final zfa K1;
    public final iqa L;
    public final loa L0;
    public boolean L1;
    public final cqa M;
    public final ioa M0;
    public final io M1;
    public final bqa N;
    public final km1 N0;
    public ArrayList N1;
    public final bqa O;
    public AnimatorSet O0;
    public j69 O1;
    public final bqa P;
    public final nma P0;
    public final dta P1;
    public final xpa Q;
    public final ArrayList Q0;
    public int Q1;
    public final epa R;
    public float R0;
    public boolean R1;
    public final cpa S;
    public final am3 S0;
    public int S1;
    public final apa T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final zpa U;
    public final hoa U0;
    public final SparseArray U1;
    public final aqa V;
    public final int V0;
    public long V1;
    public final woa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final soa Y1;
    public wb9 Z0;
    public odb Z1;
    public boolean a;
    public final lna a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final mna b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final pna c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final bpa d0;
    public int d1;
    public int d2;
    public int e;
    public final yy5 e0;
    public boolean e1;
    public npa e2;
    public int f;
    public final yoa f0;
    public long f1;
    public nm0 f2;
    public final lqa g0;
    public TLRPC.ChatFull g1;
    public px8 g2;
    public float h;
    public final jna h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final lqa i0;
    public AnimatorSet i1;
    public int i2;
    public final kpa j0;
    public boolean j1;
    public int j2;
    public final kpa k0;
    public boolean k1;
    public int k2;
    public final kpa l0;
    public boolean l1;
    public int l2;
    public final hpa m0;
    public final long m1;
    public t25 m2;
    public float n;
    public final jpa[] n0;
    public boolean n1;
    public float n2;
    public final t7 o0;
    public boolean o1;
    public final RectF o2;
    public final t7 p0;
    public final int[] p1;
    public Runnable p2;
    public final t7 q0;
    public float q1;
    public int q2;
    public boolean r;
    public float r0;
    public boolean r1;
    public final HashMap r2;
    public int s;
    public float s0;
    public int s1;
    public final HashMap s2;
    public final TextView t0;
    public int t1;
    public int t2;
    public final ImageView u0;
    public final vna u1;
    public int u2;
    public final g99 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final dqa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final gqa x1;
    public int x2;
    public final Rect y;
    public final t7 y0;
    public final e y1;
    public final t7 z0;
    public int z1;
    public static final int[] y2 = {0, 1, 2, 4};
    public static final ci3 z2 = new ci3((byte) 3);
    public static final int A2 = ul.M(7.0f);
    public static final int B2 = ul.M(7.0f) + ul.M(14.0f);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0724  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0b6d A[EDGE_INSN: B:195:0x0b6d->B:196:0x0b6d BREAK  A[LOOP:3: B:168:0x0884->B:193:0x0a87], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0b71  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0bdf  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0c02  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0d94  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0d84  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02a3 A[EDGE_INSN: B:48:0x02a3->B:49:0x02a3 BREAK  A[LOOP:0: B:30:0x024a->B:43:0x02a0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03ae A[LOOP:2: B:75:0x03ac->B:76:0x03ae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03d2  */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, android.view.ViewGroup, java.lang.Object, oqa, ut7] */
    /* JADX WARN: Type inference failed for: r1v1, types: [oqa] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewGroup, oqa] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v15, types: [am3, android.view.View, android.view.ViewGroup, cn] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.view.View, ioa, r3a] */
    /* JADX WARN: Type inference failed for: r46v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v148, types: [t7] */
    /* JADX WARN: Type inference failed for: r4v180 */
    /* JADX WARN: Type inference failed for: r4v24, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v60, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v44, types: [jd9] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [nm0] */
    /* JADX WARN: Type inference failed for: r8v48 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oqa(Context context, long j, gqa gqaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, dpa dpaVar, int i4, nvb nvbVar, nm0 nm0Var) {
        super(context);
        int i5;
        TLRPC.ProfileTab profileTab;
        int i6;
        dqa[] dqaVarArr;
        int i7;
        ioa ioaVar;
        int i8;
        int i9;
        zpa zpaVar;
        ImageView imageView;
        float f;
        hta htaVar;
        t7 t7Var;
        float f2;
        boolean o0;
        ata ataVar;
        ne9 ne9Var;
        int i10;
        ?? r8;
        int i11;
        int i12;
        int i13;
        jpa[] jpaVarArr;
        pna pnaVar;
        ?? r4;
        ?? r1;
        pna pnaVar2;
        boolean z;
        jpa jpaVar;
        rna rnaVar;
        md9 md9Var;
        hta a;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        TL_bots.BotInfo botInfo;
        ?? r12 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        nvb nvbVar2 = nvbVar;
        r12.y = new Rect();
        r12.n0 = new jpa[2];
        r12.H0 = new ArrayList(10);
        r12.I0 = new ArrayList(10);
        r12.J0 = new ArrayList(10);
        r12.K0 = new ArrayList(10);
        r12.P0 = new nma(r12, (byte) 0);
        r12.Q0 = new ArrayList();
        r12.W0 = new Paint();
        r12.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        r12.n1 = false;
        r12.o1 = false;
        r12.p1 = new int[]{3, 3};
        r12.u1 = new vna(r12);
        r12.v1 = -5.0f;
        r12.w1 = new dqa[9];
        r12.M1 = new io((byte) 0);
        r12.U1 = new SparseArray();
        r12.X1 = -1;
        r12.Y1 = new soa(r12);
        r12.a2 = 0.0f;
        r12.l2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        r12.o2 = new RectF();
        r12.q2 = -1;
        r12.r2 = new HashMap();
        r12.s2 = new HashMap();
        r12.v2 = true;
        n35 n35Var = new n35();
        r12.J1 = n35Var;
        n35Var.a(r12.e0(svb.d6));
        nm0 nm0Var2 = nm0Var == null ? new nm0(n35Var, n35Var, n35Var) : nm0Var;
        r12.F = i4;
        r12.I1 = nvbVar2;
        wn4 wn4Var = new wn4(context, nvbVar2);
        r12.E = wn4Var;
        wn4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        r12.x1 = gqaVar;
        r12.G1 = dpaVar;
        int[] iArr = gqaVar.c;
        nm0 nm0Var3 = nm0Var2;
        long j2 = gqaVar.s;
        r12.G = j2;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j2 == 0 ? i : 0, iArr[7], iArr[8]};
        r12.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            if (chatFull2 == null) {
                i5 = 1;
                profileTab = null;
                if (i2 != 14 || i2 == 10 || i2 == 11 || i2 == 6) {
                    r12.b1 = i2;
                } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    r12.b1 = 13;
                } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                    r12.b1 = 8;
                } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || r12.w0()))) {
                    r12.b1 = 8;
                } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
                    if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                        int i19 = iArr2[i5];
                        i14 = -1;
                        if (i19 == -1 || i19 > 0) {
                            r12.b1 = i5;
                        }
                    } else {
                        i14 = -1;
                    }
                    if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i18 = iArr2[5]) == i14 || i18 > 0)) {
                        r12.b1 = 5;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i17 = iArr2[3]) == i14 || i17 > 0)) {
                        r12.b1 = 3;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i16 = iArr2[4]) == i14 || i16 > 0)) {
                        r12.b1 = 4;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i15 = iArr2[2]) == i14 || i15 > 0)) {
                        r12.b1 = 2;
                    } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || r12.w0())) {
                        r12.b1 = r12.getInitialTab();
                    } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                        int i20 = -1;
                        if (i2 == -1 || j2 != 0) {
                            int i21 = 0;
                            while (true) {
                                int[] iArr3 = r12.a1;
                                if (i21 >= iArr3.length) {
                                    break;
                                }
                                int i22 = iArr3[i21];
                                if (i22 == i20 || i22 > 0) {
                                    break;
                                }
                                i21++;
                                i20 = -1;
                            }
                            r12.b1 = i21;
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
                r12.m1 = j;
                i6 = 0;
                while (true) {
                    dqaVarArr = r12.w1;
                    if (i6 < dqaVarArr.length) {
                        break;
                    }
                    dqaVarArr[i6] = new dqa();
                    r12.w1[i6].j[0] = ai3.B(r12.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
                    r12.w1[i6].j[1] = Integer.MAX_VALUE;
                    r12.L(i6);
                    if (r12.f1 != 0 && r12.g1 != null && r12.w1[i6].b[1].size() == 0) {
                        dqa dqaVar = r12.w1[i6];
                        dqaVar.j[1] = r12.g1.migrated_from_max_id;
                        dqaVar.i[1] = false;
                    }
                    i6++;
                }
                r12.y1 = eVar;
                r12.H = eVar.getActionBar();
                r12.I = eVar.getSimpleActionBar();
                r12.p1[0] = r12.d1() > 0 ? fma.o1 : r12.d1();
                r12.p1[1] = r12.d1() > 0 ? fma.p1 : r12.d1();
                yt7 notificationCenter = eVar.getNotificationCenter();
                notificationCenter.getClass();
                zfa zfaVar = new zfa(notificationCenter, (ut7) r12);
                zfaVar.b(yt7.X);
                zfaVar.b(yt7.v);
                zfaVar.b(1);
                zfaVar.b(yt7.J);
                zfaVar.b(yt7.h2);
                zfaVar.b(yt7.i2);
                zfaVar.b(yt7.j2);
                zfaVar.b(yt7.C5);
                zfaVar.b(yt7.A5);
                zfaVar.b(yt7.i3);
                zfaVar.b(yt7.j3);
                zfaVar.b(yt7.r);
                zfaVar.b(yt7.J3);
                zfaVar.b(yt7.a4);
                zfaVar.b(yt7.h1);
                r12.K1 = zfaVar;
                for (i7 = 0; i7 < 10; i7++) {
                    if (i2 == 4) {
                        goa goaVar = new goa(r12, context, nvbVar2);
                        goaVar.U.c();
                        r12.J0.add(goaVar);
                    }
                }
                r12.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
                r12.Y0 = false;
                r12.Z0 = null;
                ioaVar = r12.M0;
                if (ioaVar != null) {
                    ioaVar.g(false);
                }
                r12.X0 = false;
                Drawable drawable = context.getResources().getDrawable(R.drawable.photos_header_shadow);
                r12.B0 = drawable;
                qwb.x(r12, drawable, svb.b7, nvbVar2, PorterDuff.Mode.MULTIPLY);
                loa loaVar = r12.L0;
                int currentTabId = loaVar == null ? loaVar.getCurrentTabId() : i2;
                loa loaVar2 = new loa(r12, context, r12.I1);
                i8 = r12.b1;
                if (i8 != -1) {
                    loaVar2.setInitialTabId(i8);
                    r12.b1 = -1;
                }
                loaVar2.c0 = (short) 320;
                int i23 = svb.ui;
                int i24 = svb.ti;
                loaVar2.M = i23;
                loaVar2.N = i24;
                loaVar2.updateColors();
                loaVar2.setUseMinimalWidth(true);
                loaVar2.setDelegate(new noa(r12));
                r12.L0 = loaVar2;
                for (i9 = 1; i9 >= 0; i9--) {
                    r12.c1[i9].clear();
                }
                r12.d1 = 0;
                r12.Q0.clear();
                zpaVar = r12.U;
                if (zpaVar != null) {
                    zpaVar.x.clear();
                }
                if (!(r12 instanceof aj5)) {
                    ata ataVar2 = r12.I;
                    if (ataVar2 != null) {
                        gta D = ataVar2.D();
                        a = D.a(0, R.drawable.outline_header_search);
                        if (!r12.n0() && !r12.u0()) {
                            hta a2 = D.a(0, R.drawable.ic_ab_other);
                            r12.J = a2;
                            a2.setContentDescription(fg6.L0(2131754834));
                            a2.Y(false, false);
                        }
                    } else {
                        s6 x = r12.H.x();
                        x.addOnLayoutChangeListener(new moa(r12));
                        if (r12.m1 == r12.y1.getUserConfig().e() && (r12.y1 instanceof vq6) && r12.r()) {
                            r12.p0 = x.a(11, R.drawable.outline_header_search);
                        }
                        a = x.a(0, 0);
                    }
                    t7 K = a.M().K(new toa(r12));
                    r12.q0 = K;
                    ioa ioaVar2 = r12.M0;
                    K.setSearchFieldHint(fg6.L0((ioaVar2 != null && ioaVar2.a() && r12.getSelectedTab() == 11) ? 2131745541 : 2131745509));
                    K.setContentDescription(fg6.M0(2131745509, "Search"));
                    if (r12.I != null) {
                        ((hta) K).Y(false, false);
                    } else {
                        K.setTranslationY(ul.M(10.0f));
                        r12.setSearchItemVisibility(r12.w0() ? 8 : 4);
                    }
                }
                imageView = new ImageView(context);
                r12.u0 = imageView;
                imageView.setContentDescription(fg6.M0(2131754834, "AccDescrMoreOptions"));
                imageView.setTranslationY(ul.M(10.0f));
                imageView.setVisibility(4);
                f = 2.0f;
                if (r12.I == null && !r12.n0() && !r12.u0()) {
                    r12.H.addView(imageView, n0f.e(48, 56, 85));
                    g99 g99Var = new g99(context);
                    r12.v0 = g99Var;
                    g99Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    g99Var.e(R.raw.options_to_search, 24, 24);
                    g99Var.getAnimatedDrawable().G *= 2.0f;
                    g99Var.getAnimatedDrawable().h = true;
                    qwb.s(g99Var, svb.y8, nvbVar2, PorterDuff.Mode.SRC_IN);
                    g99Var.setVisibility(8);
                    r12.H.addView(g99Var, n0f.e(48, 56, 85));
                }
                imageView.setOnClickListener(new oma(r12, (byte) 0));
                htaVar = r12.J;
                if (htaVar != null) {
                    htaVar.setOnClickListener(new oma(r12, (byte) 1));
                }
                t7Var = r12.q0;
                if (t7Var != null && r12.I == null) {
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    int i25 = svb.G6;
                    qwb.X(searchField, i25, nvbVar2);
                    qwb.D(searchField, svb.Hj, nvbVar2);
                    qwb.v(searchField, i25, nvbVar2);
                }
                r12.A0 = (byte) 0;
                ?? linearLayout = new LinearLayout(context);
                r12.E0 = linearLayout;
                linearLayout.setAlpha(0.0f);
                linearLayout.setClickable(true);
                linearLayout.setVisibility(4);
                ImageView imageView2 = new ImageView(context);
                r12.F0 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                je0 je0Var = new je0(true);
                r12.G0 = je0Var;
                imageView2.setImageDrawable(je0Var);
                int i26 = svb.y8;
                je0Var.a(r12.e0(i26));
                int i27 = svb.z8;
                qwb.R(imageView2, svb.e0(r12.e0(i27), 1), null, qwb.M(i27), nvbVar2);
                imageView2.setContentDescription(fg6.M0(2131751999, "Close"));
                f2 = 54.0f;
                linearLayout.addView(imageView2, new LinearLayout.LayoutParams(ul.M(54.0f), -1));
                r12.Q0.add(imageView2);
                imageView2.setOnClickListener(new oma(r12, (byte) 2));
                NumberTextView numberTextView = new NumberTextView(context);
                r12.D0 = numberTextView;
                numberTextView.setTextSize(18);
                numberTextView.setTypeface(ul.o());
                numberTextView.setTextColor(r12.e0(i26));
                linearLayout.addView(numberTextView, n0f.m(1.0f, 0, -1, 18, 0, 0));
                r12.Q0.add(numberTextView);
                if (!ai3.B(r12.m1)) {
                    if (!r12.w0()) {
                        r12.x0 = r12.G(context, yt7.m1, R.drawable.msg_message, fg6.L0(2131754873));
                        r12.w0 = r12.G(context, 100, R.drawable.msg_forward, fg6.L0(2131750540));
                    }
                    t7 G = r12.G(context, yt7.n1, R.drawable.msg_pin, fg6.L0(2131746920));
                    r12.y0 = G;
                    G.setVisibility(8);
                    t7 G2 = r12.G(context, yt7.o1, R.drawable.msg_unpin, fg6.L0(2131743441));
                    r12.z0 = G2;
                    G2.setVisibility(8);
                    r12.J1();
                }
                r12.o0 = r12.G(context, 101, R.drawable.msg_delete, fg6.M0(2131751556, "Delete"));
                r12.K = new voa(r12, context);
                r12.L = new iqa(r12, context);
                r12.N = new bqa(r12, context, 1);
                r12.O = new bqa(r12, context, 2);
                r12.P = new bqa(r12, context, 4);
                r12.Q = new xpa(r12, context, r12.y1.getCurrentAccount(), r12.y1.getResourceProvider());
                r12.R = new epa(r12, context);
                r12.j0 = new kpa(r12, context, 1);
                r12.k0 = new kpa(r12, context, 4);
                r12.l0 = new kpa(r12, context, 3);
                r12.m0 = new hpa(r12, context);
                r12.S = new cpa(r12, context);
                r12.T = new apa(r12, context);
                r12.U = new zpa(r12, context);
                r12.V = new aqa(r12, context);
                if (!r12.w0() && !r12.k0() && r12.G == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", r12.y1.getUserConfig().e());
                    bundle.putInt("chatMode", 3);
                    woa woaVar = new woa(r12, context, r12.y1.getParentLayout(), bundle);
                    r12.W = woaVar;
                    long j3 = r12.m1;
                    nw1 nw1Var = woaVar.a;
                    nw1Var.s4 = j3;
                    nw1Var.pb = true;
                    woaVar.setClipToOutline(true);
                    woaVar.setOutlineProvider(new xoa());
                }
                bpa bpaVar = new bpa(r12, context);
                r12.d0 = bpaVar;
                if (r12.G == 0) {
                    bpaVar.e = arrayList;
                    bpaVar.d = currentTabId != 7 ? null : chatFull2;
                }
                r12.f0 = new yoa(r12, context);
                r12.e0 = new yy5(new zoa(r12));
                r12.g0 = new lqa(r12, context, false);
                r12.h0 = new jna(r12, context);
                r12.i0 = new lqa(r12, context, true);
                r12.M = new cqa(r12, context);
                o0 = r12.o0();
                e eVar2 = r12.y1;
                if (!o0) {
                    r12.a0 = new lna(r12, context, eVar2, r12.m1);
                } else if ((eVar2 instanceof ProfileActivity) && (ataVar = r12.I) != null) {
                    dta C = ataVar.C(1592593678, fg6.L0(2131745619), null, null);
                    r12.P1 = C;
                    C.a(true, false);
                    C.c(false, false);
                }
                if ((r12.y1 instanceof ProfileActivity) || r12.t0 != null || r12.P1 != null || r12.H == null) {
                    ne9Var = null;
                    i10 = 8;
                } else {
                    TextView textView = new TextView(context);
                    r12.t0 = textView;
                    textView.setText(fg6.L0(2131745619).toUpperCase());
                    textView.setTypeface(ul.o());
                    int i28 = svb.Di;
                    qwb.X(textView, i28, nvbVar2);
                    textView.setTextSize(1, 15.0f);
                    textView.setGravity(17);
                    ne9Var = null;
                    qwb.R(textView, svb.e0(svb.r1(0.15f, r12.e0(i28)), 3), null, qwb.K(0.15f, i28), nvbVar2);
                    textView.setPadding(ul.M(19.0f), 0, ul.M(19.0f), 0);
                    r12.H.addView(textView, n0f.e(-2, 56, 85));
                    textView.setOnClickListener(new oma(r12, (byte) 3));
                    i10 = 8;
                    textView.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setScaleX(0.4f);
                    textView.setScaleY(0.4f);
                }
                if (r12.y1 instanceof ProfileActivity) {
                    r8 = nm0Var3;
                } else {
                    e eVar3 = r12.y1;
                    nm0 nm0Var4 = nm0Var3;
                    mna mnaVar = new mna(r12, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) r12.y1).a(), nvbVar2, nm0Var4);
                    nvbVar2 = nvbVar2;
                    r12.b0 = mnaVar;
                    nm0 nm0Var5 = r12.f2;
                    if (nm0Var5 != null) {
                        mnaVar.k(nm0Var5, r12.g2);
                    }
                    r12.K1();
                    r12.c0 = new pna(r12, context, r12.getStoriesController().A(r12.m1, true), new ona(r12, context, eVar, nvbVar2), nvbVar2);
                    r8 = nm0Var4;
                }
                r12.setWillNotDraw(false);
                i11 = 0;
                i12 = -1;
                i13 = 0;
                while (true) {
                    jpaVarArr = r12.n0;
                    if (i13 < jpaVarArr.length) {
                        break;
                    }
                    if (i13 == 0 && (jpaVar = jpaVarArr[i13]) != null && (rnaVar = jpaVar.x) != null) {
                        i12 = rnaVar.K0();
                        if (i12 == r12.n0[i13].x.A() - 1 || (md9Var = (md9) r12.n0[i13].h.L(i12)) == null) {
                            i12 = -1;
                        } else {
                            i11 = md9Var.a.getTop();
                        }
                    }
                    qna qnaVar = new qna(r12, context);
                    r12.addView(qnaVar, n0f.d(-1, -1.0f, 51, 0.0f, r12.M0(), 0.0f, 0.0f));
                    if (i13 == 1) {
                        qnaVar.setTranslationX(ul.q.x);
                    }
                    r12.n0[i13] = qnaVar;
                    qnaVar.O = nvbVar2;
                    rna rnaVar2 = new rna(r12, qnaVar);
                    qnaVar.x = rnaVar2;
                    rnaVar2.O = new sna(r12, qnaVar);
                    float f3 = f;
                    r12.n0[i13].d = new ee3();
                    float f4 = f2;
                    int i29 = i13;
                    r12.n0[i13].d.n(280L);
                    r12.n0[i29].d.o(n63.h);
                    jpa jpaVar2 = r12.n0[i29];
                    jpaVar2.d.m = false;
                    tna tnaVar = new tna(r12, context, nvbVar2, qnaVar, rnaVar2);
                    int i30 = i12;
                    jpaVar2.h = tnaVar;
                    r12.n0[i29].h.setFastScrollEnabled(1);
                    r12.n0[i29].h.setScrollingTouchSlop(1);
                    r12.n0[i29].h.setPinnedSectionOffsetY(-ul.M(f3));
                    r12.n0[i29].h.setPadding(0, ul.M(f4), 0, 0);
                    r12.n0[i29].h.setItemAnimator(ne9Var);
                    r12.n0[i29].h.setClipToPadding(false);
                    r12.n0[i29].h.setSectionsType(2);
                    r12.n0[i29].h.setLayoutManager(rnaVar2);
                    jpa jpaVar3 = r12.n0[i29];
                    jpaVar3.addView(jpaVar3.h, n0f.c(-1.0f, -1));
                    r12.n0[i29].n = new ipa(context);
                    jpa jpaVar4 = r12.n0[i29];
                    ipa ipaVar = jpaVar4.n;
                    una unaVar = new una(r12);
                    jpaVar4.r = unaVar;
                    ipaVar.setLayoutManager(unaVar);
                    jpa jpaVar5 = r12.n0[i29];
                    jpaVar5.addView(jpaVar5.n, n0f.c(-1.0f, -1));
                    r12.n0[i29].n.setVisibility(i10);
                    r12.n0[i29].n.i(new wna(qnaVar));
                    r12.n0[i29].h.i(new xna(r12, qnaVar));
                    int i31 = i11;
                    nvbVar2 = nvbVar;
                    r12.n0[i29].h.setOnItemClickListener(new wp1(r12, qnaVar, context, j, nvbVar2, (byte) 1));
                    r12.n0[i29].h.setOnScrollListener(new aoa(r12, qnaVar, rnaVar2));
                    r12.n0[i29].h.setOnItemLongClickListener(new boa(r12, qnaVar));
                    if (i29 == 0 && i30 != -1) {
                        rnaVar2.g1(i30, i31);
                    }
                    jpa jpaVar6 = r12.n0[i29];
                    jpaVar6.y = new coa(context, jpaVar6.h);
                    r12.n0[i29].y.setVisibility(i10);
                    jpa jpaVar7 = r12.n0[i29];
                    jpaVar7.h.I0(jpaVar7.y, n0f.c(-1.0f, -1));
                    r12.n0[i29].s = new doa(r12, context, nvbVar2, qnaVar);
                    doa doaVar = r12.n0[i29].s;
                    doaVar.x = false;
                    doaVar.setClipToOutline(true);
                    r12.n0[i29].s.setOutlineProvider(new eoa());
                    if (i29 != 0) {
                        r12.n0[i29].setVisibility(i10);
                    }
                    jpa jpaVar8 = r12.n0[i29];
                    jpaVar8.w = new foa(r12, context, jpaVar8.s, nvbVar2);
                    r12.n0[i29].w.d(i10, false);
                    r12.n0[i29].w.setAnimateLayoutChange(true);
                    r12.n0[i29].w.a.addOnLayoutChangeListener(new wl1(r12, (byte) 10));
                    jpa jpaVar9 = r12.n0[i29];
                    jpaVar9.addView(jpaVar9.w, n0f.c(-1.0f, -1));
                    r12.n0[i29].w.setOnTouchListener(new i12((byte) 25));
                    r12.n0[i29].w.e(true, false);
                    r12.n0[i29].w.d.setText(fg6.M0(2131747846, "NoResult"));
                    r12.n0[i29].w.f.setVisibility(i10);
                    r12.n0[i29].w.e.setText(fg6.L0(2131745480));
                    r12.n0[i29].w.f.setVisibility(i10);
                    jpa jpaVar10 = r12.n0[i29];
                    jpaVar10.w.addView(jpaVar10.s, n0f.d(-1, -1.0f, yt7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    jpa jpaVar11 = r12.n0[i29];
                    jpaVar11.h.setEmptyView(jpaVar11.w);
                    r12.n0[i29].h.w1(0, true);
                    jpa jpaVar12 = r12.n0[i29];
                    jpaVar12.E = new v07(jpaVar12.h, jpaVar12.x);
                    int i32 = i29 + 1;
                    f = f3;
                    f2 = f4;
                    i12 = i30;
                    ne9Var = null;
                    i13 = i32;
                    i11 = i31;
                }
                pnaVar = r12.c0;
                if (pnaVar != null) {
                    r12.addView(pnaVar, n0f.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
                }
                km1 km1Var = new km1(context);
                r12.N0 = km1Var;
                km1Var.h0((int) (System.currentTimeMillis() / 1000), false, false);
                km1Var.setAlpha(0.0f);
                int i33 = svb.nd;
                int i34 = svb.be;
                km1Var.T0 = i33;
                km1Var.U0 = i34;
                km1Var.setTranslationY(-ul.M(48.0f));
                r12.addView(km1Var, n0f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
                for (jpa jpaVar13 : r12.n0) {
                    ?? fastScroll = jpaVar13.h.getFastScroll();
                    if (fastScroll != 0) {
                        fastScroll.a(r8, r12.I != null ? c2e.l(nvbVar2) : c2e.n(nvbVar2));
                    }
                }
                if (r12.I()) {
                    rm0 l = r12.I != null ? c2e.l(nvbVar2) : c2e.n(nvbVar2);
                    ?? am3Var = new am3(context);
                    r12.S0 = am3Var;
                    int M = ul.M(11.0f);
                    int i35 = B2;
                    am3Var.setPadding(M, i35, ul.M(11.0f), i35);
                    lm0 b = r8.b(am3Var, l);
                    b.s(ul.M(24.0f));
                    b.r(ul.M(7.0f));
                    am3Var.setBlurredBackground(b);
                    FrameLayout frameLayout = new FrameLayout(context);
                    r12.T0 = frameLayout;
                    am3Var.addView(frameLayout);
                    am3Var.j(frameLayout, true, false);
                    am3Var.setOnAnimatedHeightChangedListener(new nma(r12, (byte) 1));
                    hoa hoaVar = new hoa(r12, context, eVar, this, nvbVar2);
                    r12.U0 = hoaVar;
                    frameLayout.addView(hoaVar);
                    am3Var.setCallFragmentContextView(hoaVar);
                    r12.addView(am3Var, n0f.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
                    hoaVar.setDelegate(new pma(r12));
                    lm0 b2 = r8.b(r12.L0, l);
                    er8.r(b2, ul.M(18.0f), 6.666f);
                    r12.L0.setPadding(0, ul.M(7.0f), 0, ul.M(7.0f));
                    r12.L0.setClipToPadding(false);
                    r12.L0.setBackground(null);
                    r12.L0.setBlurredBackground(b2);
                    r12.L0.setOpen(false);
                    r12.addView(r12.L0, n0f.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
                    Context context2 = r12.getContext();
                    e eVar4 = r12.y1;
                    ?? ioaVar3 = new ioa(r12, context2, eVar4, eVar4.getCurrentAccount(), r12.k0() ? 0L : r12.m1, nvbVar);
                    ?? r13 = r12;
                    r13.M0 = ioaVar3;
                    ioaVar3.d(r8, l);
                    ioaVar3.setShown(0.0f);
                    r13.addView(ioaVar3, n0f.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
                    if (r13.I == null) {
                        lm0 b3 = r8.b(r13.E0, l);
                        er8.r(b3, ul.M(18.0f), 6.666f);
                        r13.E0.setBackground(b3);
                        z = false;
                        r13.E0.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                        r13.addView(r13.E0, n0f.e(-1, 50, 51));
                    } else {
                        z = false;
                    }
                    r13.p();
                    r1 = r13;
                    r4 = z;
                } else {
                    r4 = 0;
                    r1 = r12;
                }
                r1.S1(r4);
                r1.E1(r4);
                r1.C(r4, r4);
                if (r1.a1[r4] >= 0) {
                    r1.K0(r4);
                }
                pnaVar2 = r1.c0;
                if (pnaVar2 != null || i3 <= 0) {
                }
                pnaVar2.setInitialTabId(i3);
                return;
            }
            profileTab = chatFull2.main_tab;
        }
        i5 = 1;
        if (i2 != 14) {
        }
        r12.b1 = i2;
        r12.X0(i2);
        r12.g1 = chatFull2;
        r12.h1 = userFull;
        if (chatFull2 != null) {
        }
        r12.m1 = j;
        i6 = 0;
        while (true) {
            dqaVarArr = r12.w1;
            if (i6 < dqaVarArr.length) {
            }
            i6++;
        }
        r12.y1 = eVar;
        r12.H = eVar.getActionBar();
        r12.I = eVar.getSimpleActionBar();
        r12.p1[0] = r12.d1() > 0 ? fma.o1 : r12.d1();
        r12.p1[1] = r12.d1() > 0 ? fma.p1 : r12.d1();
        yt7 notificationCenter2 = eVar.getNotificationCenter();
        notificationCenter2.getClass();
        zfa zfaVar2 = new zfa(notificationCenter2, (ut7) r12);
        zfaVar2.b(yt7.X);
        zfaVar2.b(yt7.v);
        zfaVar2.b(1);
        zfaVar2.b(yt7.J);
        zfaVar2.b(yt7.h2);
        zfaVar2.b(yt7.i2);
        zfaVar2.b(yt7.j2);
        zfaVar2.b(yt7.C5);
        zfaVar2.b(yt7.A5);
        zfaVar2.b(yt7.i3);
        zfaVar2.b(yt7.j3);
        zfaVar2.b(yt7.r);
        zfaVar2.b(yt7.J3);
        zfaVar2.b(yt7.a4);
        zfaVar2.b(yt7.h1);
        r12.K1 = zfaVar2;
        while (i7 < 10) {
        }
        r12.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        r12.Y0 = false;
        r12.Z0 = null;
        ioaVar = r12.M0;
        if (ioaVar != null) {
        }
        r12.X0 = false;
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.photos_header_shadow);
        r12.B0 = drawable2;
        qwb.x(r12, drawable2, svb.b7, nvbVar2, PorterDuff.Mode.MULTIPLY);
        loa loaVar3 = r12.L0;
        if (loaVar3 == null) {
        }
        loa loaVar22 = new loa(r12, context, r12.I1);
        i8 = r12.b1;
        if (i8 != -1) {
        }
        loaVar22.c0 = (short) 320;
        int i232 = svb.ui;
        int i242 = svb.ti;
        loaVar22.M = i232;
        loaVar22.N = i242;
        loaVar22.updateColors();
        loaVar22.setUseMinimalWidth(true);
        loaVar22.setDelegate(new noa(r12));
        r12.L0 = loaVar22;
        while (i9 >= 0) {
        }
        r12.d1 = 0;
        r12.Q0.clear();
        zpaVar = r12.U;
        if (zpaVar != null) {
        }
        if (!(r12 instanceof aj5)) {
        }
        imageView = new ImageView(context);
        r12.u0 = imageView;
        imageView.setContentDescription(fg6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(ul.M(10.0f));
        imageView.setVisibility(4);
        f = 2.0f;
        if (r12.I == null) {
            r12.H.addView(imageView, n0f.e(48, 56, 85));
            g99 g99Var2 = new g99(context);
            r12.v0 = g99Var2;
            g99Var2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            g99Var2.e(R.raw.options_to_search, 24, 24);
            g99Var2.getAnimatedDrawable().G *= 2.0f;
            g99Var2.getAnimatedDrawable().h = true;
            qwb.s(g99Var2, svb.y8, nvbVar2, PorterDuff.Mode.SRC_IN);
            g99Var2.setVisibility(8);
            r12.H.addView(g99Var2, n0f.e(48, 56, 85));
        }
        imageView.setOnClickListener(new oma(r12, (byte) 0));
        htaVar = r12.J;
        if (htaVar != null) {
        }
        t7Var = r12.q0;
        if (t7Var != null) {
            EditTextBoldCursor searchField2 = t7Var.getSearchField();
            int i252 = svb.G6;
            qwb.X(searchField2, i252, nvbVar2);
            qwb.D(searchField2, svb.Hj, nvbVar2);
            qwb.v(searchField2, i252, nvbVar2);
        }
        r12.A0 = (byte) 0;
        ?? linearLayout2 = new LinearLayout(context);
        r12.E0 = linearLayout2;
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setClickable(true);
        linearLayout2.setVisibility(4);
        ImageView imageView22 = new ImageView(context);
        r12.F0 = imageView22;
        imageView22.setScaleType(ImageView.ScaleType.CENTER);
        je0 je0Var2 = new je0(true);
        r12.G0 = je0Var2;
        imageView22.setImageDrawable(je0Var2);
        int i262 = svb.y8;
        je0Var2.a(r12.e0(i262));
        int i272 = svb.z8;
        qwb.R(imageView22, svb.e0(r12.e0(i272), 1), null, qwb.M(i272), nvbVar2);
        imageView22.setContentDescription(fg6.M0(2131751999, "Close"));
        f2 = 54.0f;
        linearLayout2.addView(imageView22, new LinearLayout.LayoutParams(ul.M(54.0f), -1));
        r12.Q0.add(imageView22);
        imageView22.setOnClickListener(new oma(r12, (byte) 2));
        NumberTextView numberTextView2 = new NumberTextView(context);
        r12.D0 = numberTextView2;
        numberTextView2.setTextSize(18);
        numberTextView2.setTypeface(ul.o());
        numberTextView2.setTextColor(r12.e0(i262));
        linearLayout2.addView(numberTextView2, n0f.m(1.0f, 0, -1, 18, 0, 0));
        r12.Q0.add(numberTextView2);
        if (!ai3.B(r12.m1)) {
        }
        r12.o0 = r12.G(context, 101, R.drawable.msg_delete, fg6.M0(2131751556, "Delete"));
        r12.K = new voa(r12, context);
        r12.L = new iqa(r12, context);
        r12.N = new bqa(r12, context, 1);
        r12.O = new bqa(r12, context, 2);
        r12.P = new bqa(r12, context, 4);
        r12.Q = new xpa(r12, context, r12.y1.getCurrentAccount(), r12.y1.getResourceProvider());
        r12.R = new epa(r12, context);
        r12.j0 = new kpa(r12, context, 1);
        r12.k0 = new kpa(r12, context, 4);
        r12.l0 = new kpa(r12, context, 3);
        r12.m0 = new hpa(r12, context);
        r12.S = new cpa(r12, context);
        r12.T = new apa(r12, context);
        r12.U = new zpa(r12, context);
        r12.V = new aqa(r12, context);
        if (!r12.w0()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", r12.y1.getUserConfig().e());
            bundle2.putInt("chatMode", 3);
            woa woaVar2 = new woa(r12, context, r12.y1.getParentLayout(), bundle2);
            r12.W = woaVar2;
            long j32 = r12.m1;
            nw1 nw1Var2 = woaVar2.a;
            nw1Var2.s4 = j32;
            nw1Var2.pb = true;
            woaVar2.setClipToOutline(true);
            woaVar2.setOutlineProvider(new xoa());
        }
        bpa bpaVar2 = new bpa(r12, context);
        r12.d0 = bpaVar2;
        if (r12.G == 0) {
        }
        r12.f0 = new yoa(r12, context);
        r12.e0 = new yy5(new zoa(r12));
        r12.g0 = new lqa(r12, context, false);
        r12.h0 = new jna(r12, context);
        r12.i0 = new lqa(r12, context, true);
        r12.M = new cqa(r12, context);
        o0 = r12.o0();
        e eVar22 = r12.y1;
        if (!o0) {
        }
        if (r12.y1 instanceof ProfileActivity) {
        }
        ne9Var = null;
        i10 = 8;
        if (r12.y1 instanceof ProfileActivity) {
        }
        r12.setWillNotDraw(false);
        i11 = 0;
        i12 = -1;
        i13 = 0;
        while (true) {
            jpaVarArr = r12.n0;
            if (i13 < jpaVarArr.length) {
            }
            jpa jpaVar82 = r12.n0[i29];
            jpaVar82.w = new foa(r12, context, jpaVar82.s, nvbVar2);
            r12.n0[i29].w.d(i10, false);
            r12.n0[i29].w.setAnimateLayoutChange(true);
            r12.n0[i29].w.a.addOnLayoutChangeListener(new wl1(r12, (byte) 10));
            jpa jpaVar92 = r12.n0[i29];
            jpaVar92.addView(jpaVar92.w, n0f.c(-1.0f, -1));
            r12.n0[i29].w.setOnTouchListener(new i12((byte) 25));
            r12.n0[i29].w.e(true, false);
            r12.n0[i29].w.d.setText(fg6.M0(2131747846, "NoResult"));
            r12.n0[i29].w.f.setVisibility(i10);
            r12.n0[i29].w.e.setText(fg6.L0(2131745480));
            r12.n0[i29].w.f.setVisibility(i10);
            jpa jpaVar102 = r12.n0[i29];
            jpaVar102.w.addView(jpaVar102.s, n0f.d(-1, -1.0f, yt7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            jpa jpaVar112 = r12.n0[i29];
            jpaVar112.h.setEmptyView(jpaVar112.w);
            r12.n0[i29].h.w1(0, true);
            jpa jpaVar122 = r12.n0[i29];
            jpaVar122.E = new v07(jpaVar122.h, jpaVar122.x);
            int i322 = i29 + 1;
            f = f3;
            f2 = f4;
            i12 = i30;
            ne9Var = null;
            i13 = i322;
            i11 = i31;
        }
        pnaVar = r12.c0;
        if (pnaVar != null) {
        }
        km1 km1Var2 = new km1(context);
        r12.N0 = km1Var2;
        km1Var2.h0((int) (System.currentTimeMillis() / 1000), false, false);
        km1Var2.setAlpha(0.0f);
        int i332 = svb.nd;
        int i342 = svb.be;
        km1Var2.T0 = i332;
        km1Var2.U0 = i342;
        km1Var2.setTranslationY(-ul.M(48.0f));
        r12.addView(km1Var2, n0f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        while (r4 < r2) {
        }
        if (r12.I()) {
        }
        r1.S1(r4);
        r1.E1(r4);
        r1.C(r4, r4);
        if (r1.a1[r4] >= 0) {
        }
        pnaVar2 = r1.c0;
        if (pnaVar2 != null) {
        }
    }

    public static qi H(int i, long j, nvb nvbVar, Context context) {
        qi qiVar = new qi(context, nvbVar);
        ImageView imageView = (ImageView) qiVar.d;
        TextView textView = (TextView) qiVar.c;
        if (i == 0) {
            if (ai3.B(j)) {
                textView.setText(fg6.M0(2131747875, null));
                return qiVar;
            }
            textView.setText(fg6.M0(2131747877, null));
            return qiVar;
        }
        if (i == 1) {
            if (ai3.B(j)) {
                textView.setText(fg6.M0(2131747836, null));
                return qiVar;
            }
            textView.setText(fg6.M0(2131747837, null));
            return qiVar;
        }
        if (i == 2) {
            if (ai3.B(j)) {
                textView.setText(fg6.M0(2131747831, null));
                return qiVar;
            }
            textView.setText(fg6.M0(2131747832, null));
            return qiVar;
        }
        if (i == 3) {
            if (ai3.B(j)) {
                textView.setText(fg6.M0(2131747833, null));
                return qiVar;
            }
            textView.setText(fg6.M0(2131747834, null));
            return qiVar;
        }
        if (i == 4) {
            if (ai3.B(j)) {
                textView.setText(fg6.M0(2131747838, null));
                return qiVar;
            }
            textView.setText(fg6.M0(2131747839, null));
            return qiVar;
        }
        if (i == 5) {
            if (ai3.B(j)) {
                textView.setText(fg6.M0(2131747835, null));
                return qiVar;
            }
            textView.setText(fg6.M0(2131747887, null));
            return qiVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(fg6.M0(2131747885, null));
            return qiVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return qiVar;
    }

    public static int S(View view) {
        if (view instanceof sqa) {
            return ((sqa) view).getMessageId();
        }
        if (view instanceof hma) {
            return ((hma) view).getMessage().f1();
        }
        if (view instanceof cma) {
            return ((cma) view).getMessage().f1();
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
        if (se2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    private lqa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public vdb getStoriesController() {
        return qh7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(jpa jpaVar, dqa[] dqaVarArr, boolean z) {
        b4a b4aVar;
        if (!z) {
            if (jpaVar.G == null || (b4aVar = jpaVar.H) == null) {
                return;
            }
            ul.r(b4aVar);
            jpaVar.H.run();
            jpaVar.H = null;
            jpaVar.G = null;
            return;
        }
        if (fma.q1 <= 0 || jpaVar.G != null || jpaVar.I || jpaVar.h.getFastScroll() == null || !jpaVar.h.getFastScroll().b0 || jpaVar.h.getFastScroll().getVisibility() != 0 || dqaVarArr[0].e() < 50) {
            return;
        }
        int i = fma.q1;
        int i2 = i - 1;
        if (i != i2) {
            fma.q1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", fma.q1).apply();
        }
        jpaVar.I = true;
        Context context = jpaVar.getContext();
        gy8 gy8Var = new gy8(context, (byte) 7);
        TextView textView = new TextView(context);
        xg4.u(14.0f, 2131745081, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = svb.gg;
        qwb.X(textView, i3, null);
        int M = ul.M(6.0f);
        int i4 = svb.hg;
        ShapeDrawable b0 = svb.b0(M, svb.x0(null, i4, false));
        mwb M2 = qwb.M(i4);
        gy8Var.setBackground(b0);
        qwb.j(gy8Var, b0, M2, null, null);
        gy8Var.addView(textView, n0f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        lma lmaVar = new lma(context);
        lmaVar.a = new Random();
        Paint paint = new Paint(1);
        lmaVar.b = paint;
        Paint paint2 = new Paint(1);
        lmaVar.c = paint2;
        lmaVar.f = 1.0f;
        lmaVar.h = 0.0f;
        paint.setColor(qo2.o(svb.x0(null, i3, false), 76));
        paint2.setColor(svb.x0(null, i3, false));
        Paint paint3 = new Paint();
        lmaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, ul.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        lmaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        gy8Var.addView(lmaVar, n0f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        jpaVar.G = gy8Var;
        jpaVar.addView(gy8Var, n0f.c(-2.0f, -2));
        jpaVar.G.setAlpha(0.0f);
        jpaVar.G.setScaleX(0.8f);
        jpaVar.G.setScaleY(0.8f);
        jpaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        jpaVar.invalidate();
        b4a b4aVar2 = new b4a((Object) jpaVar, (Object) gy8Var, (byte) 18);
        jpaVar.H = b4aVar2;
        ul.f3(b4aVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        ata ataVar = this.I;
        if (ataVar != null) {
            ataVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(ipa ipaVar) {
        if (!this.h2 || ipaVar == null) {
            return;
        }
        ipaVar.k3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ipaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.j2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.k2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.k2;
            ipaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        dta dtaVar = this.P1;
        if (dtaVar != null) {
            dtaVar.c(z, true);
            return;
        }
        TextView textView = this.t0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new yma(this, z, b)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSearchItemVisibility(int i) {
        t7 t7Var = this.q0;
        if (t7Var == null) {
            return;
        }
        if (this.I != null) {
            C(true, true);
        } else {
            t7Var.setVisibility(i);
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
    public final void A(jpa jpaVar, ce9 ce9Var, l96 l96Var) {
        int i;
        byte b;
        boolean[] zArr;
        ef9 L;
        tna tnaVar;
        odb odbVar;
        if (this.r1 || this.O1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (ce9Var.getFastScroll() == null || !ce9Var.getFastScroll().n || currentTimeMillis - jpaVar.a >= 300) {
            jpaVar.a = currentTimeMillis;
            if (this.Y0 && this.X0 && jpaVar.F != 11) {
                return;
            }
            byte b2 = 7;
            if (jpaVar.F != 7) {
                int K0 = l96Var.K0();
                int abs = K0 == -1 ? 0 : Math.abs(l96Var.M0() - K0) + 1;
                int b3 = ce9Var.getAdapter() == null ? 0 : ce9Var.getAdapter().b();
                int i2 = jpaVar.F;
                int[] iArr = this.p1;
                dqa[] dqaVarArr = this.w1;
                if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 4) {
                    b3 = dqaVarArr[i2].d() + dqaVarArr[i2].a.size();
                    dqa dqaVar = dqaVarArr[i2];
                    if (dqaVar.h && dqaVar.e.size() > 2 && jpaVar.F == 0 && dqaVarArr[i2].a.size() != 0) {
                        float f = i2 == 0 ? iArr[0] : 1;
                        int measuredHeight = (int) ((ce9Var.getMeasuredHeight() / (ce9Var.getMeasuredWidth() / f)) * f * 1.5f);
                        if (measuredHeight < 100) {
                            measuredHeight = 100;
                        }
                        if (measuredHeight < ((opa) dqaVarArr[i2].e.get(1)).b) {
                            measuredHeight = ((opa) dqaVarArr[i2].e.get(1)).b;
                        }
                        if ((K0 > b3 && K0 - b3 > measuredHeight) || ((i = K0 + abs) < dqaVarArr[i2].m && dqaVarArr[0].m - i > measuredHeight)) {
                            j69 j69Var = new j69(this, i2, ce9Var, b2);
                            this.O1 = j69Var;
                            ul.e3(j69Var);
                            return;
                        }
                    }
                }
                int i3 = jpaVar.F;
                if (i3 != 7) {
                    boolean m0 = m0(i3);
                    int i4 = jpaVar.F;
                    if (m0) {
                        lqa A1 = A1(i4);
                        if (A1 == null || (odbVar = A1.s) == null || K0 + abs <= odbVar.i() - iArr[1]) {
                            return;
                        }
                        A1.Q();
                        return;
                    }
                    byte b4 = 6;
                    if (i4 == 6) {
                        if (abs > 0) {
                            cpa cpaVar = this.S;
                            boolean z = cpaVar.h;
                            ArrayList arrayList = cpaVar.d;
                            if (z || cpaVar.e || arrayList.isEmpty() || K0 + abs < b3 - 5) {
                                return;
                            }
                            cpaVar.E(((TLRPC.Chat) f10.g(1, arrayList)).id);
                            return;
                        }
                        return;
                    }
                    e eVar = this.y1;
                    if (i4 == 11) {
                        int i5 = 0;
                        int i6 = -1;
                        while (true) {
                            int childCount = jpaVar.h.getChildCount();
                            tnaVar = jpaVar.h;
                            if (i5 >= childCount) {
                                break;
                            }
                            View childAt = tnaVar.getChildAt(i5);
                            jpaVar.h.getClass();
                            i6 = Math.max(RecyclerView.S(childAt), i6);
                            i5++;
                        }
                        ie9 adapter = tnaVar.getAdapter();
                        aqa aqaVar = this.V;
                        int i7 = i6 + 1;
                        if (adapter != aqaVar) {
                            if (i7 >= eVar.getMessagesController().F1().i.size()) {
                                eVar.getMessagesController().F1().g(false);
                                return;
                            }
                            return;
                        } else {
                            if (i7 < aqaVar.h.size() + aqaVar.e.size() || aqaVar.s || aqaVar.r) {
                                return;
                            }
                            aqaVar.r = true;
                            aqaVar.F();
                            return;
                        }
                    }
                    if (i4 == 10 || i4 == 12 || i4 == 13 || i4 == 14) {
                        return;
                    }
                    int i8 = i4 == 0 ? 3 : i4 == 5 ? 10 : 6;
                    int i9 = i4 == 15 ? 8 : i4;
                    if (abs + K0 > b3 - i8 || dqaVarArr[i9].o) {
                        dqa dqaVar2 = dqaVarArr[i9];
                        if (!dqaVar2.g) {
                            if (i4 == 0) {
                                byte b5 = dqaVarArr[0].q;
                                if (b5 != 1) {
                                    if (b5 != 2) {
                                        b = 0;
                                        zArr = dqaVar2.i;
                                        if (zArr[0]) {
                                            dqaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.m1, 50, dqaVarArr[i9].j[0], 0, b, this.G, 1, eVar.getClassGuid(), dqaVarArr[i9].p, null, null);
                                        } else if (this.f1 != 0 && !zArr[1]) {
                                            dqaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.f1, 50, dqaVarArr[i9].j[1], 0, b, this.G, 1, eVar.getClassGuid(), dqaVarArr[i9].p, null, null);
                                        }
                                    }
                                    b = b2;
                                    zArr = dqaVar2.i;
                                    if (zArr[0]) {
                                    }
                                }
                                b = b4;
                                zArr = dqaVar2.i;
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
                                zArr = dqaVar2.i;
                                if (zArr[0]) {
                                }
                            }
                        }
                    }
                    int i10 = dqaVarArr[i9].m;
                    if (i9 == 0) {
                        i10 = this.K.L(0);
                    }
                    if (K0 - i10 < i8 + 1) {
                        dqa dqaVar3 = dqaVarArr[i9];
                        if (!dqaVar3.g && !dqaVar3.l && !dqaVar3.o) {
                            L0(jpaVar.F);
                        }
                    }
                    jpa jpaVar2 = this.n0[0];
                    if (jpaVar2.h == ce9Var) {
                        int i11 = jpaVar2.F;
                        if ((i11 != 0 && i11 != 5) || K0 == -1 || (L = ce9Var.L(K0)) == null) {
                            return;
                        }
                        int i12 = L.f;
                        if (i12 == 0 || i12 == 12) {
                            View view = L.a;
                            boolean z3 = view instanceof tqa;
                            km1 km1Var = this.N0;
                            if (!z3) {
                                if (view instanceof xy2) {
                                    km1Var.h0(((xy2) view).getDate(), false, true);
                                }
                            } else {
                                tqa tqaVar = (tqa) view;
                                k97 k97Var = tqaVar.e <= 0 ? null : tqaVar.b[0];
                                if (k97Var != null) {
                                    km1Var.h0(k97Var.k.date, false, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final /* synthetic */ void A0(String str) {
        getStoriesController().q(this.m1, str, new hna(this, (byte) 0));
    }

    public final lqa A1(int i) {
        nqa z1;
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
        lna lnaVar;
        float f;
        float f2;
        jpa[] jpaVarArr = this.n0;
        int i = jpaVarArr[0].F;
        if (i == 13 && (lnaVar = this.a0) != null) {
            View currentView = lnaVar.n.getCurrentView();
            if (currentView instanceof js0) {
                js0 js0Var = (js0) currentView;
                es0 es0Var = js0Var.w;
                bs0 bs0Var = js0Var.f;
                if (js0Var.a != null && js0Var.getParent() != null) {
                    if (!js0Var.b || js0Var.L) {
                        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                            if (js0Var.M && !js0Var.L && motionEvent.getPointerCount() == 2) {
                                js0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                js0Var.R = 1.0f;
                                js0Var.O = motionEvent.getPointerId(0);
                                js0Var.P = motionEvent.getPointerId(1);
                                bs0Var.N0(false);
                                bs0Var.cancelLongPress();
                                bs0Var.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                View view = (View) js0Var.getParent();
                                js0Var.V = (int) ((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view.getX()) - js0Var.getX());
                                int y = (int) ((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view.getY()) - js0Var.getY());
                                int i2 = js0Var.V;
                                Rect rect = js0Var.W;
                                js0Var.T = -1;
                                int top = y - bs0Var.getTop();
                                for (int i3 = 0; i3 < bs0Var.getChildCount(); i3++) {
                                    View childAt = bs0Var.getChildAt(i3);
                                    childAt.getHitRect(rect);
                                    if (rect.contains(i2, top)) {
                                        js0Var.T = RecyclerView.T(childAt);
                                        js0Var.U = childAt.getTop();
                                    }
                                }
                                js0Var.N = true;
                            }
                            if (motionEvent.getActionMasked() == 0) {
                                if ((motionEvent.getY() - ((View) js0Var.getParent()).getY()) - js0Var.getY() > 0.0f) {
                                    js0Var.M = true;
                                }
                            }
                        } else if (motionEvent.getActionMasked() == 2 && (js0Var.L || js0Var.N)) {
                            int i4 = -1;
                            int i5 = -1;
                            for (int i6 = 0; i6 < motionEvent.getPointerCount(); i6++) {
                                if (js0Var.O == motionEvent.getPointerId(i6)) {
                                    i4 = i6;
                                }
                                if (js0Var.P == motionEvent.getPointerId(i6)) {
                                    i5 = i6;
                                }
                            }
                            if (i4 == -1 || i5 == -1) {
                                js0Var.M = false;
                                js0Var.N = false;
                                js0Var.L = false;
                                js0Var.a();
                                return false;
                            }
                            float hypot = ((float) Math.hypot(motionEvent.getX(i5) - motionEvent.getX(i4), motionEvent.getY(i5) - motionEvent.getY(i4))) / js0Var.Q;
                            js0Var.R = hypot;
                            if (!js0Var.L && (hypot > 1.01f || hypot < 0.99f)) {
                                js0Var.L = true;
                                boolean z = hypot > 1.0f;
                                js0Var.S = z;
                                js0Var.b(z);
                            }
                            if (js0Var.L) {
                                boolean z3 = js0Var.S;
                                float f3 = js0Var.R;
                                if (z3) {
                                    if (f3 >= 1.0f) {
                                        f = xg4.x(2.0f, f3, 1.0f, 1.0f);
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        js0Var.c = f2;
                                    }
                                    js0Var.c = 0.0f;
                                    f2 = 0.0f;
                                } else {
                                    if (f3 <= 1.0f) {
                                        f = (1.0f - f3) / 0.5f;
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        js0Var.c = f2;
                                    }
                                    js0Var.c = 0.0f;
                                    f2 = 0.0f;
                                }
                                if (f2 == 1.0f) {
                                    int i7 = js0Var.e;
                                    int ceil = (((int) Math.ceil(js0Var.T / js0Var.e)) * i7) + ((int) ((js0Var.a0.H.C1 / (bs0Var.getMeasuredWidth() - ((int) (bs0Var.getMeasuredWidth() / js0Var.e)))) * (i7 - 1)));
                                    if (ceil >= es0Var.b()) {
                                        ceil = es0Var.b() - 1;
                                    }
                                    js0Var.T = ceil;
                                }
                                js0Var.a();
                                if (js0Var.c == 0.0f) {
                                    js0Var.S = !js0Var.S;
                                }
                                js0Var.b(js0Var.S);
                                js0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                bs0Var.invalidate();
                            }
                        } else if ((motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((js0Var.O == motionEvent.getPointerId(0) && js0Var.P == motionEvent.getPointerId(1)) || (js0Var.O == motionEvent.getPointerId(1) && js0Var.P == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) && js0Var.L) {
                            js0Var.N = false;
                            js0Var.M = false;
                            js0Var.L = false;
                            js0Var.a();
                        }
                        return js0Var.L;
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
                        jpaVarArr[0].h.N0(false);
                        jpaVarArr[0].h.cancelLongPress();
                        jpaVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - jpaVarArr[0].getX());
                        int y3 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - jpaVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y3 - jpaVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < jpaVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = jpaVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                jpaVarArr[0].h.getClass();
                                this.s = RecyclerView.T(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.Y() && this.s == -1) {
                            this.s = (int) (((this.p1[m0(jpaVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / jpaVarArr[0].h.getMeasuredWidth(), 0.0f))) + jpaVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - jpaVarArr[0].getY() > this.i2) {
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
                        boolean z4 = hypot2 > 1.0f;
                        this.r = z4;
                        t1(z4);
                    }
                    if (this.a) {
                        boolean z5 = this.r;
                        float f4 = this.n;
                        if (!z5 ? f4 <= 1.0f : f4 >= 1.0f) {
                            max = Math.max(0.0f, Math.min(1.0f, z5 ? xg4.x(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            ie9 A1 = m0(this.s1) ? A1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (jpaVarArr[0].h.getMeasuredWidth() - ((int) (jpaVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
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
                        jpaVarArr[0].h.invalidate();
                        jpa jpaVar = jpaVarArr[0];
                        if (jpaVar.G != null) {
                            jpaVar.invalidate();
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

    public final void B0(TL_stories.StoryItem storyItem, pdb pdbVar) {
        getStoriesController().b(pdbVar.a, this.m1, storyItem);
        ul.f3(new b4a((Object) this, (Object) pdbVar, (byte) 20), 100L);
    }

    public final lqa B1(int i) {
        nqa z1;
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

    public final void C(boolean z, boolean z3) {
        if (this.I != null) {
            int closestTab = getClosestTab();
            boolean z4 = false;
            boolean z5 = this.v2 && !s0();
            t7 t7Var = this.q0;
            if (t7Var != null) {
                ((hta) t7Var).Y(z5 && r() && (t0(closestTab) || (closestTab == 11 && k0())), z);
            }
            hta htaVar = this.J;
            if (htaVar != null) {
                if (z5 && r() && !n0() && h0(closestTab)) {
                    z4 = true;
                }
                htaVar.Y(z4, z3);
            }
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new iy9(this, storyItem, (byte) 6));
    }

    public final int C1(ie9 ie9Var) {
        if (ie9Var == this.f0) {
            return 8;
        }
        if (ie9Var == this.h0) {
            return 9;
        }
        for (nqa nqaVar : this.r2.values()) {
            if (nqaVar.c == ie9Var) {
                return nqaVar.a;
            }
        }
        return -1;
    }

    public final void D() {
        float abs;
        float measuredWidth;
        jpa[] jpaVarArr = this.n0;
        jpa jpaVar = jpaVarArr[0];
        if (jpaVar == null || jpaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        pna pnaVar = this.c0;
        if (pnaVar != null) {
            char c = (!m0(jpaVar.F) || jpaVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (jpaVarArr[1].getVisibility() == 0 ? (!m0(jpaVarArr[1].F) || jpaVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = jpaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                pnaVar.setTranslationX(measuredWidth);
            } else {
                pnaVar.setTranslationX(jpaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(pnaVar.getTranslationX()) / pnaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < jpaVarArr.length; i++) {
                if (jpaVarArr[i].getVisibility() == 0) {
                    tna tnaVar = jpaVarArr[i].h;
                    View childAt = tnaVar.getChildCount() == 0 ? null : tnaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (jpaVarArr[i].getTranslationX() / jpaVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.S(childAt)) == 0 ? childAt.getY() - tnaVar.getPaddingTop() : tnaVar.getChildCount() == 0 ? 0.0f : -ul.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / ul.O(48.0f)));
            float T1 = ul.T1(0.9f, 1.0f, l);
            pnaVar.setAlpha(l);
            pnaVar.setScaleX(T1);
            pnaVar.setScaleY(T1);
            pnaVar.setTranslationY(this.Q1 + f2);
            f = abs;
        }
        am3 am3Var = this.S0;
        if (am3Var != null) {
            am3Var.setTranslationY(this.Q1);
        }
        if (this.a2 != f) {
            this.a2 = f;
            invalidate();
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, sy5 sy5Var, pdb pdbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(pdbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(pdbVar.a, j, storyItem);
            a0 = fg6.a0(null, null, 2131744330, pdbVar.b);
        } else {
            vdb storiesController = getStoriesController();
            int i = pdbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = fg6.a0(null, null, 2131744090, pdbVar.b);
        }
        h41.b0(this.y1).Q(R.raw.contact_check, 36, ul.U2(a0)).j();
        sy5Var.v();
    }

    public final int D1(ie9 ie9Var) {
        if (ie9Var == this.g0) {
            return 8;
        }
        if (ie9Var == this.i0) {
            return 9;
        }
        for (nqa nqaVar : this.r2.values()) {
            if (nqaVar.d == ie9Var) {
                return nqaVar.a;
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
        jpa[] jpaVarArr = this.n0;
        if (!z) {
            if (Math.abs(jpaVarArr[1].getTranslationX()) < 1.0f) {
                jpaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                jpaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            X0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(jpaVarArr[0].getTranslationX()) < 1.0f) {
            jpaVarArr[0].setTranslationX(0.0f);
            jpaVarArr[1].setTranslationX(jpaVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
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
        jpa[] jpaVarArr;
        jpa[] jpaVarArr2;
        t7 t7Var;
        we9 we9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        we9 we9Var2;
        int i;
        byte b;
        int i2;
        boolean z6;
        we9 we9Var3;
        int i3;
        int i4;
        boolean z7;
        we9 we9Var4;
        mna mnaVar = this.b0;
        if (mnaVar != null) {
            mnaVar.j();
        }
        int i5 = 0;
        while (true) {
            jpaVarArr = this.n0;
            if (i5 >= jpaVarArr.length) {
                break;
            }
            jpaVarArr[i5].h.G0();
            i5++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jpaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = ul.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        ie9 adapter = jpaVarArr[z ? 1 : 0].h.getAdapter();
        ie9 ie9Var = this.f0;
        yy5 yy5Var = this.e0;
        if (adapter == ie9Var) {
            yy5Var.h(null);
        }
        boolean z8 = this.Y0;
        ata ataVar = this.I;
        dpa dpaVar = this.G1;
        a aVar = this.H;
        xpa xpaVar = this.Q;
        t7 t7Var2 = this.q0;
        int i6 = 100;
        if (z8 && this.X0) {
            jpa jpaVar = jpaVarArr[z ? 1 : 0];
            if (jpaVar.f == null) {
                jpaVar.f = new we9();
            }
            jpa jpaVar2 = jpaVarArr[z ? 1 : 0];
            we9 we9Var5 = jpaVar2.f;
            aqa aqaVar = this.V;
            hpa hpaVar = this.m0;
            kpa kpaVar = this.k0;
            kpa kpaVar2 = this.l0;
            kpa kpaVar3 = this.j0;
            if (z) {
                int i7 = jpaVar2.F;
                if (i7 != 0) {
                    we9Var4 = we9Var5;
                    if (i7 != 2 && i7 != 5 && i7 != 6 && (i7 != 7 || dpaVar.Y())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i8 = jpaVarArr[z ? 1 : 0].F;
                        if (i8 == 1) {
                            if (kpaVar3 != null) {
                                kpaVar3.G(obj, false);
                                if (adapter != kpaVar3) {
                                    h1(adapter);
                                    jpaVarArr[z ? 1 : 0].h.setAdapter(kpaVar3);
                                }
                            }
                        } else if (i8 == 3) {
                            if (kpaVar2 != null) {
                                kpaVar2.G(obj, false);
                                if (adapter != kpaVar2) {
                                    h1(adapter);
                                    jpaVarArr[z ? 1 : 0].h.setAdapter(kpaVar2);
                                }
                            }
                        } else if (i8 == 4) {
                            if (kpaVar != null) {
                                kpaVar.G(obj, false);
                                if (adapter != kpaVar) {
                                    h1(adapter);
                                    jpaVarArr[z ? 1 : 0].h.setAdapter(kpaVar);
                                }
                            }
                        } else if (i8 == 7) {
                            if (hpaVar != null) {
                                hpaVar.F(obj, false);
                                if (adapter != hpaVar) {
                                    h1(adapter);
                                    jpaVarArr[z ? 1 : 0].h.setAdapter(hpaVar);
                                }
                            }
                        } else if (i8 == 11) {
                            if (aqaVar != null) {
                                aqaVar.E(this.Z0, obj);
                                if (adapter != aqaVar) {
                                    h1(adapter);
                                    jpaVarArr[z ? 1 : 0].h.setAdapter(aqaVar);
                                }
                            }
                        } else if (i8 == 15 && xpaVar != null && adapter != xpaVar) {
                            h1(adapter);
                            tna tnaVar = jpaVarArr[z ? 1 : 0].h;
                            xpaVar.r = tnaVar;
                            tnaVar.setAdapter(xpaVar);
                        }
                    }
                }
                this.Y0 = false;
                ioa ioaVar = this.M0;
                if (ioaVar != null) {
                    ioaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            we9Var4 = we9Var5;
            if (jpaVar2.h != null) {
                int i9 = jpaVar2.F;
                if (i9 == 1) {
                    if (adapter != kpaVar3) {
                        h1(adapter);
                        jpaVarArr[z ? 1 : 0].h.setAdapter(kpaVar3);
                    }
                    kpaVar3.f();
                } else if (i9 == 3) {
                    if (adapter != kpaVar2) {
                        h1(adapter);
                        jpaVarArr[z ? 1 : 0].h.setAdapter(kpaVar2);
                    }
                    kpaVar2.f();
                } else if (i9 == 4) {
                    if (adapter != kpaVar) {
                        h1(adapter);
                        jpaVarArr[z ? 1 : 0].h.setAdapter(kpaVar);
                    }
                    kpaVar.f();
                } else if (i9 == 7) {
                    if (adapter != hpaVar) {
                        h1(adapter);
                        jpaVarArr[z ? 1 : 0].h.setAdapter(hpaVar);
                    }
                    hpaVar.f();
                } else if (i9 == 11) {
                    if (adapter != aqaVar) {
                        h1(adapter);
                        jpaVarArr[z ? 1 : 0].h.setAdapter(aqaVar);
                    }
                    aqaVar.f();
                }
            }
            jpaVarArr2 = jpaVarArr;
            t7Var = t7Var2;
            we9Var3 = we9Var4;
            b = 4;
            z5 = false;
            z6 = false;
            i2 = 8;
        } else {
            jpa jpaVar3 = jpaVarArr[z ? 1 : 0];
            if (jpaVar3.e == null) {
                jpaVar3.e = new we9();
            }
            jpa jpaVar4 = jpaVarArr[z ? 1 : 0];
            we9 we9Var6 = jpaVar4.e;
            jpaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i10 = jpaVarArr[z ? 1 : 0].F;
            if (i10 == 8 || x0(i10)) {
                layoutParams.topMargin = ul.M(M0());
            }
            tna tnaVar2 = jpaVarArr[z ? 1 : 0].h;
            int paddingLeft = tnaVar2.getPaddingLeft();
            jpa jpaVar5 = jpaVarArr[z ? 1 : 0];
            jpaVarArr2 = jpaVarArr;
            tna tnaVar3 = jpaVar5.h;
            int V = V(jpaVar5.F);
            tnaVar3.i3 = V;
            int paddingRight = jpaVarArr2[z ? 1 : 0].h.getPaddingRight();
            tna tnaVar4 = jpaVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            tnaVar4.j3 = U;
            tnaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i11 = jpaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            ie9 ie9Var2 = this.N;
            cpa cpaVar = this.S;
            zpa zpaVar = this.U;
            View view = this.a0;
            woa woaVar = this.W;
            t7Var = t7Var2;
            dqa[] dqaVarArr = this.w1;
            if (i11 == 0) {
                ie9 ie9Var3 = this.K;
                if (adapter != ie9Var3) {
                    h1(adapter);
                    jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var3);
                }
                int i12 = -ul.M(1.0f);
                layoutParams.rightMargin = i12;
                layoutParams.leftMargin = i12;
                dqa dqaVar = dqaVarArr[0];
                boolean z9 = dqaVar.h && !dqaVar.e.isEmpty();
                i6 = iArr[0];
                jpaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                we9Var = dqaVarArr[0].x;
                z5 = z9;
                z3 = false;
            } else {
                if (i11 == 1) {
                    dqa dqaVar2 = dqaVarArr[1];
                    z4 = dqaVar2.h && !dqaVar2.e.isEmpty();
                    if (adapter != ie9Var2) {
                        h1(adapter);
                        jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var2);
                    }
                } else if (i11 == 2) {
                    dqa dqaVar3 = dqaVarArr[2];
                    z4 = dqaVar3.h && !dqaVar3.e.isEmpty();
                    ie9 ie9Var4 = this.O;
                    if (adapter != ie9Var4) {
                        h1(adapter);
                        jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var4);
                    }
                } else {
                    if (i11 == 3) {
                        ie9 ie9Var5 = this.M;
                        if (adapter != ie9Var5) {
                            h1(adapter);
                            jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var5);
                        }
                    } else if (i11 == 4) {
                        dqa dqaVar4 = dqaVarArr[4];
                        z4 = dqaVar4.h && !dqaVar4.e.isEmpty();
                        ie9 ie9Var6 = this.P;
                        if (adapter != ie9Var6) {
                            h1(adapter);
                            jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var6);
                        }
                    } else {
                        if (i11 == 5) {
                            ie9 ie9Var7 = this.R;
                            if (adapter != ie9Var7) {
                                h1(adapter);
                                jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var7);
                            }
                        } else if (i11 == 15) {
                            if (adapter != xpaVar) {
                                h1(adapter);
                                tna tnaVar5 = jpaVarArr2[z ? 1 : 0].h;
                                xpaVar.r = tnaVar5;
                                tnaVar5.setAdapter(xpaVar);
                            }
                        } else if (i11 == 6) {
                            if (adapter != cpaVar) {
                                h1(adapter);
                                jpaVarArr2[z ? 1 : 0].h.setAdapter(cpaVar);
                            }
                        } else if (i11 == 7) {
                            ie9 ie9Var8 = this.d0;
                            if (adapter != ie9Var8) {
                                h1(adapter);
                                jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var8);
                            }
                        } else if (m0(i11)) {
                            ie9 A1 = A1(jpaVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                jpaVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                jpaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            jpa jpaVar6 = jpaVarArr2[z ? 1 : 0];
                            if (jpaVar6.F != 9) {
                                yy5Var.h(jpaVar6.h);
                            }
                            i6 = iArr[1];
                        } else {
                            int i13 = jpaVarArr2[z ? 1 : 0].F;
                            if (i13 == 10) {
                                ie9 ie9Var9 = this.T;
                                if (adapter != ie9Var9) {
                                    h1(adapter);
                                    jpaVarArr2[z ? 1 : 0].h.setAdapter(ie9Var9);
                                }
                            } else if (i13 == 11) {
                                if (adapter != zpaVar) {
                                    h1(adapter);
                                    jpaVarArr2[z ? 1 : 0].h.setAdapter(zpaVar);
                                    yy5 yy5Var2 = zpaVar.w;
                                    tna tnaVar6 = jpaVarArr2[z ? 1 : 0].h;
                                    zpaVar.s = tnaVar6;
                                    yy5Var2.h(tnaVar6);
                                }
                                we9Var = zpaVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i13 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    jpaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (woaVar.getParent() != jpaVarArr2[z ? 1 : 0]) {
                                    ul.D2(woaVar);
                                    jpaVarArr2[z ? 1 : 0].addView(woaVar, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(ul.M(56.0f) + this.i2, woaVar);
                                }
                            } else if (i13 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    jpaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != jpaVarArr2[z ? 1 : 0]) {
                                    ul.D2(view);
                                    jpaVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i13 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    jpaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (mnaVar != null && mnaVar.getParent() != jpaVarArr2[z ? 1 : 0]) {
                                    ul.D2(mnaVar);
                                    jpaVarArr2[z ? 1 : 0].addView(mnaVar);
                                    jpaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        we9Var = we9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    we9Var = we9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                we9Var = we9Var6;
                z3 = true;
            }
            N1(jpaVarArr2[z ? 1 : 0]);
            if (z3) {
                jpaVarArr2[z ? 1 : 0].h.setSections(false);
                we9Var2 = we9Var;
            } else {
                tna tnaVar7 = jpaVarArr2[z ? 1 : 0].h;
                tnaVar7.getClass();
                we9Var2 = we9Var;
                qwb.l(tnaVar7, 20, svb.i6, tnaVar7.o2);
                tnaVar7.U2 = false;
                tnaVar7.I2 = null;
                tnaVar7.J2 = null;
                tnaVar7.M2 = 0.0f;
                tnaVar7.N2 = null;
                tnaVar7.O2 = null;
                tnaVar7.K2 = null;
                od9 od9Var = tnaVar7.H2;
                if (od9Var != null) {
                    tnaVar7.t0(od9Var);
                    tnaVar7.H2 = null;
                }
                dl0 dl0Var = tnaVar7.S2;
                if (dl0Var != null) {
                    tnaVar7.t0(dl0Var);
                    tnaVar7.S2 = null;
                }
            }
            M1(jpaVarArr2[z ? 1 : 0]);
            jpa jpaVar7 = jpaVarArr2[z ? 1 : 0];
            int i14 = jpaVar7.F;
            tna tnaVar8 = jpaVar7.h;
            if (i14 == 11) {
                tnaVar8.setItemAnimator(jpaVar7.d);
            } else {
                tnaVar8.setItemAnimator(null);
                if (zpaVar != null && jpaVarArr2[z ? 1 : 0].h == zpaVar.s) {
                    yy5 yy5Var3 = zpaVar.w;
                    zpaVar.s = null;
                    yy5Var3.h(null);
                }
            }
            if (woaVar != null && jpaVarArr2[z ? 1 : 0].F != 12 && woaVar.getParent() == jpaVarArr2[z ? 1 : 0]) {
                woaVar.a.onRemoveFromParent();
                jpaVarArr2[z ? 1 : 0].removeView(woaVar);
            }
            if (view != null && jpaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                jpa jpaVar8 = jpaVarArr2[z ? 1 : 0];
                if (parent == jpaVar8) {
                    jpaVar8.removeView(view);
                }
            }
            if (mnaVar != null && jpaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = mnaVar.getParent();
                jpa jpaVar9 = jpaVarArr2[z ? 1 : 0];
                if (parent2 == jpaVar9) {
                    jpaVar9.removeView(mnaVar);
                }
            }
            int i15 = jpaVarArr2[z ? 1 : 0].F;
            if (i15 != 0 && i15 != 11 && !m0(i15) && (i3 = jpaVarArr2[z ? 1 : 0].F) != 2 && i3 != 5 && i3 != 6 && ((i3 != 7 || dpaVar.Y()) && (i4 = jpaVarArr2[z ? 1 : 0].F) != 10 && i4 != 13 && i4 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (!(ataVar != null ? ataVar.N : aVar.o0)) {
                            if (r()) {
                                this.A0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                setSearchItemVisibility(w0() ? 8 : 4);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.r0 = X(f);
                            P1(1.0f - f);
                            z7 = false;
                        }
                    }
                    z7 = false;
                    this.A0 = (byte) 0;
                    this.r0 = 1.0f;
                } else {
                    z7 = false;
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (r()) {
                            this.A0 = (byte) 0;
                            this.r0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            setSearchItemVisibility(w0() ? 8 : 4);
                            this.r0 = 0.0f;
                        }
                    }
                }
                L1(z7);
            } else if (z) {
                this.A0 = (byte) 2;
            } else {
                this.A0 = (byte) 0;
                if (t7Var != null) {
                    setSearchItemVisibility((w0() || this.Y0) ? 8 : 4);
                }
            }
            int i16 = jpaVarArr2[z ? 1 : 0].F;
            if (i16 == 6) {
                if (!cpaVar.e && !cpaVar.h && cpaVar.d.isEmpty()) {
                    cpaVar.E(0L);
                }
            } else if (i16 != 7) {
                if (m0(i16)) {
                    lqa A12 = A1(jpaVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        odb odbVar = A12.s;
                        A12.Q();
                        jpaVarArr2[z ? 1 : 0].w.e(odbVar != null && (odbVar.k() || (f0() && odbVar.g() > 0)), z);
                        z5 = (odbVar == null || odbVar.g() <= 0 || u0()) ? false : true;
                    }
                } else {
                    int i17 = jpaVarArr2[z ? 1 : 0].F;
                    if (i17 != 10 && i17 != 11 && i17 != 12 && i17 != 13 && i17 != 14) {
                        if (i17 == 15) {
                            i17 = 8;
                        }
                        dqa dqaVar5 = dqaVarArr[i17];
                        if (!dqaVar5.g && !dqaVar5.i[0] && dqaVar5.a.isEmpty()) {
                            dqaVarArr[i17].g = true;
                            ie9Var2.f();
                            if (i17 == 0) {
                                byte b2 = dqaVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar.getClassGuid(), dqaVarArr[i].p, null, null);
                            }
                            i = i17;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar2.getClassGuid(), dqaVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i18 = jpaVarArr2[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                b = 4;
                jpa jpaVar10 = jpaVarArr2[z ? 1 : 0];
                foa foaVar = jpaVar10.w;
                boolean x0 = x0(jpaVar10.F);
                int x1 = x1(jpaVarArr2[z ? 1 : 0].F);
                gf0 gf0Var = foaVar.b;
                g61 g61Var = foaVar.f;
                gf0Var.setVisibility((x0 || v0() || o0()) ? 8 : 0);
                if (x0) {
                    g61Var.setVisibility(0);
                    g61Var.h(fg6.M0(2131744404, null), false);
                    i2 = 8;
                } else if (v0()) {
                    i2 = 8;
                    g61Var.setVisibility(8);
                } else {
                    i2 = 8;
                    foaVar.setStickerType(11);
                    g61Var.setVisibility(!u0() ? 0 : 8);
                    g61Var.h(g(), false);
                }
                hxa hxaVar = foaVar.d;
                if (x0) {
                    hxaVar.setText(fg6.M0(2131744382, null));
                    foaVar.e.setText(fg6.M0(2131744383, null));
                } else {
                    hxaVar.setText(fg6.M0(!u0() ? w0() ? 2131747855 : 2131747826 : 2131747883, null));
                    foaVar.e.setText(w0() ? fg6.M0(2131747827, null) : "");
                }
                g61Var.setOnClickListener(new m09(this, x0, x1, (byte) 1));
            } else {
                jpa jpaVar11 = jpaVarArr2[z ? 1 : 0];
                if (jpaVar11.F == 9) {
                    if (v0()) {
                        jpaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        jpaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        jpaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        jpaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        jpaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        jpaVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    jpaVarArr2[z ? 1 : 0].w.d.setText(fg6.M0(2131747925, null));
                    jpaVarArr2[z ? 1 : 0].w.e.setText(w0() ? fg6.M0(2131747926, null) : "");
                    b = 4;
                    jpaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new oma(this, b));
                    i2 = 8;
                } else {
                    b = 4;
                    jpaVar11.w.b.setVisibility(0);
                    jpaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    jpaVarArr2[z ? 1 : 0].w.d.setText(fg6.M0(2131747846, null));
                    jpaVarArr2[z ? 1 : 0].w.e.setText(fg6.M0(2131745480, null));
                    i2 = 8;
                    jpaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z6 = false;
            jpaVarArr2[z ? 1 : 0].h.setVisibility(0);
            we9Var3 = we9Var2;
        }
        int i19 = i6;
        jpa jpaVar12 = jpaVarArr2[z ? 1 : 0];
        jpaVar12.b = z5;
        I1(jpaVar12, z6);
        jpaVarArr2[z ? 1 : 0].x.x1(i19);
        jpaVarArr2[z ? 1 : 0].h.c0();
        if (we9Var3 != null) {
            jpaVarArr2[z ? 1 : 0].h.setRecycledViewPool(we9Var3);
            jpaVarArr2[z ? 1 : 0].n.setRecycledViewPool(we9Var3);
        }
        if (this.A0 == 2) {
            if (ataVar != null ? ataVar.N : aVar.o0) {
                this.C0 = true;
                if (ataVar != null) {
                    ataVar.x(true);
                } else {
                    aVar.s(true);
                }
                this.A0 = (byte) 0;
                this.r0 = 0.0f;
                if (t7Var != null) {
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
        lna lnaVar = this.a0;
        if (lnaVar != null) {
            lnaVar.h();
            lnaVar.j();
        }
        p1(false);
        O1(z);
        zpa zpaVar = this.U;
        if (zpaVar != null) {
            zpaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        j69 j69Var = new j69((Object) this, i, (Object) storyItem, (byte) 8);
        vdb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        h41.b0(this.y1).K(R.raw.chats_archived, ul.U2(fg6.G(1, "StoryRemovedFromAlbumTitle", str)), fg6.M0(2131743482, null), j69Var).j();
    }

    public final void F1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.L1) {
            return;
        }
        if (c8Var2.getCheckView().a.q || !c8Var.getCheckView().a.q) {
            c8Var.setChecked(!c8Var.getCheckView().a.q);
            runnable.run();
        } else {
            float f = -this.v1;
            this.v1 = f;
            ul.C3(f, c8Var, null);
        }
    }

    public final t7 G(Context context, int i, int i2, String str) {
        t7 t7Var;
        ata ataVar = this.I;
        if (ataVar != null) {
            t7Var = ataVar.A().a(i, i2);
        } else {
            int i3 = svb.z8;
            int e0 = e0(i3);
            int i4 = svb.y8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(ul.M(54.0f), -1));
            this.Q0.add(t7Var2);
            g99 iconView = t7Var2.getIconView();
            nvb nvbVar = this.I1;
            if (iconView != null) {
                qwb.s(t7Var2.getIconView(), i4, nvbVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                mwb M = qwb.M(i3);
                t7Var2.setBackground(background);
                qwb.j(t7Var2, background, null, M, nvbVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new kb(this, i, (byte) 7));
        return t7Var;
    }

    public final /* synthetic */ void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        h41.b0(this.y1).G(R.raw.chats_archived, 5000, fg6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(svb.y8);
                int e02 = e0(svb.z8);
                if (e0 == this.w2 && e02 == this.x2) {
                    return;
                }
                this.w2 = e0;
                this.x2 = e02;
                t7[] t7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                for (int i = 0; i < 5; i++) {
                    t7 t7Var = t7VarArr[i];
                    if (t7Var != null) {
                        t7Var.setIconColor(e0);
                        if (t7Var.getBackground() != null) {
                            svb.H1(t7Var.getBackground(), e02, true);
                        }
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public final /* synthetic */ void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new nma(this, (byte) 14));
            return;
        }
        voa voaVar = this.K;
        if (voaVar != null) {
            voaVar.f();
        }
        bqa bqaVar = this.N;
        if (bqaVar != null) {
            bqaVar.f();
        }
        bqa bqaVar2 = this.O;
        if (bqaVar2 != null) {
            bqaVar2.f();
        }
        cqa cqaVar = this.M;
        if (cqaVar != null) {
            cqaVar.X(false);
        }
        bqa bqaVar3 = this.P;
        if (bqaVar3 != null) {
            bqaVar3.f();
        }
        xpa xpaVar = this.Q;
        if (xpaVar != null) {
            xpaVar.f();
        }
        epa epaVar = this.R;
        if (epaVar != null) {
            epaVar.f();
        }
        yoa yoaVar = this.f0;
        if (yoaVar != null) {
            yoaVar.f();
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            ((nqa) it.next()).c.f();
        }
    }

    public boolean I() {
        return this instanceof aj5;
    }

    public final void I0(int i, long j) {
        kdb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        pdb pdbVar = (pdb) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = qh7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = pdbVar.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(jpa jpaVar, boolean z) {
        boolean z3 = jpaVar.b && this.d;
        jd9 fastScroll = jpaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = jpaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            jpaVar.c.cancel();
        }
        if (!z) {
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setVisibility(z3 ? 0 : 8);
            fastScroll.setTag(z3 ? 1 : null);
            fastScroll.setAlpha(1.0f);
            fastScroll.setScaleX(1.0f);
            fastScroll.setScaleY(1.0f);
            return;
        }
        Property property = View.ALPHA;
        if (!z3) {
            if (fastScroll.getTag() != null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<jd9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new oi4(fastScroll));
                jpaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<jd9, Float>) property, fastScroll.getAlpha(), 1.0f);
            jpaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final void J() {
        mna mnaVar = this.b0;
        if (mnaVar != null && mnaVar.h()) {
            b19 currentPage = mnaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            mnaVar.m(false, false);
        }
        pna pnaVar = this.c0;
        if (pnaVar == null || !pnaVar.f) {
            return;
        }
        v1(false);
    }

    public final void J0(int i, String str, long j) {
        kdb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((pdb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = qh7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.g(true);
    }

    public final void J1() {
        t7 t7Var = this.w0;
        if (t7Var != null) {
            boolean z = this.y1.getMessagesController().E2(this.m1) || g0();
            t7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (t7Var.getBackground() != null) {
                    t7Var.setBackground(null);
                }
            } else if (t7Var.getBackground() == null) {
                int i = svb.z8;
                kg0 f0 = svb.f0(e0(i), 5, -1);
                mwb M = qwb.M(i);
                t7Var.setBackground(f0);
                qwb.j(t7Var, f0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        jpa[] jpaVarArr = this.n0;
        motionEvent.offsetLocation(x - jpaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - jpaVarArr[0].getY()) - jpaVarArr[0].h.getFastScroll().getY());
        return jpaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        if (j != 0 || u0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = y2[i];
            dqa[] dqaVarArr = this.w1;
            if (dqaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (ai3.B(j2)) {
                return;
            }
            dqaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = dqaVarArr[i2].q;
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
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new cs6(this, dqaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void K1() {
        mna mnaVar = this.b0;
        if (mnaVar != null) {
            int M = ul.M(48.0f) + this.i2;
            am3 am3Var = this.S0;
            mnaVar.setPaddingTop(M + (am3Var != null ? (int) am3Var.c(ul.M(7.0f)) : 0));
        }
    }

    public final boolean L(int i) {
        dqa[] dqaVarArr = this.x1.n;
        if (dqaVarArr == null) {
            return false;
        }
        dqa[] dqaVarArr2 = this.w1;
        if (i == 0) {
            dqa dqaVar = dqaVarArr2[i];
            if (!dqaVar.h) {
                int[] iArr = dqaVar.f;
                int[] iArr2 = dqaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = dqaVarArr2[i].f;
            int[] iArr4 = dqaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        dqaVarArr2[i].a.addAll(dqaVarArr[i].a);
        dqaVarArr2[i].c.addAll(dqaVarArr[i].c);
        for (Map.Entry entry : dqaVarArr[i].d.entrySet()) {
            dqaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            dqaVarArr2[i].b[i2] = dqaVarArr[i].b[i2].clone();
            dqa dqaVar2 = dqaVarArr2[i];
            int[] iArr5 = dqaVar2.j;
            dqa dqaVar3 = dqaVarArr[i];
            iArr5[i2] = dqaVar3.j[i2];
            dqaVar2.i[i2] = dqaVar3.i[i2];
        }
        dqaVarArr2[i].e.addAll(dqaVarArr[i].e);
        return !dqaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        dqa[] dqaVarArr = this.w1;
        if (i == 0) {
            byte b = dqaVarArr[0].q;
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
        dqaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, dqaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), dqaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        mna mnaVar;
        pna pnaVar;
        C(true, true);
        g99 g99Var = this.v0;
        if (g99Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((mnaVar = this.b0) == null || !mnaVar.h()) && ((pnaVar = this.c0) == null || !pnaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        g99Var.setAlpha(f);
        if (z) {
            m(W(1.0f) > 0.5f);
        } else if (this.A0 == 2) {
            m(this.s0 > 0.1f);
        } else {
            m(this.r0 < 0.1f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v4 */
    public final boolean M(int i, mpa mpaVar) {
        final ?? r14;
        mpa mpaVar2;
        mpa mpaVar3;
        odb odbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        lna lnaVar;
        ?? r13;
        String str;
        c8 c8Var;
        boolean z;
        mpa mpaVar4;
        c8 c8Var2;
        c8 c8Var3;
        nqa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        qh7 s1 = qh7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b = 3;
        byte b2 = 2;
        byte b3 = 0;
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i2 = z1.b;
            mpaVar.X(R.drawable.menu_add_stories, new sma(this, i2, b3), fg6.M0(2131744397, null), false, true);
            h(mpaVar, eVar, this.m1, i2);
            mpaVar.X(R.drawable.tabs_reorder, new sma(this, i2, b2), fg6.M0(2131744389, null), false, true);
            mpaVar.X(R.drawable.msg_delete, new sma(this, i2, b), fg6.M0(2131744395, null), true, true);
            mpaVar.G();
            i(mpaVar);
            return true;
        }
        byte b4 = 13;
        byte b5 = 5;
        byte b6 = 8;
        if (i == 14) {
            mna mnaVar = this.b0;
            if (mnaVar != null) {
                b19 currentPage = mnaVar.getCurrentPage();
                o4b o4bVar = currentPage == null ? null : currentPage.e;
                if (o4bVar != null) {
                    long j2 = mnaVar.c;
                    int i3 = mnaVar.b;
                    boolean w = j2 == uic.h(i3).e() ? true : j2 >= 0 ? false : se2.w(5, qh7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (o4bVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = mpaVar.X(R.drawable.menu_sort_value, new b4a((Object) o4bVar, (Object) runnableArr, (byte) 19), fg6.M0(2131750149, null), false, false);
                        z = true;
                    }
                    if (mnaVar.b()) {
                        mpaVar.X(R.drawable.menu_folder_add, new nma(this, (byte) 12), fg6.M0(2131750050, str), false, true);
                        z = true;
                    }
                    if (mnaVar.e.h()) {
                        if (!o4bVar.i().isEmpty() || currentPage.d) {
                            mpaVar.X(R.drawable.tabs_reorder, new nma(this, b4), fg6.M0(2131749984, str), false, true);
                            mpaVar4 = mpaVar;
                        } else {
                            mpaVar4 = mpaVar;
                        }
                        z = true;
                    } else {
                        mpaVar4 = mpaVar;
                    }
                    if (z) {
                        mpaVar4.G();
                    }
                    c8 H = mpaVar4.H(fg6.M0(2131750147, str));
                    c8 H2 = mpaVar4.H(fg6.M0(2131750151, str));
                    c8 H3 = mpaVar4.H(fg6.M0(2131750146, str));
                    c8 H4 = mpaVar4.H(fg6.M0(2131750148, str));
                    if (w) {
                        mpaVar4.G();
                        c8 H5 = mpaVar4.H(fg6.M0(2131750153, str));
                        c8Var3 = mpaVar4.H(fg6.M0(2131750152, str));
                        c8Var2 = H5;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    o4b o4bVar2 = o4bVar;
                    i9a i9aVar = new i9a(c8Var, o4bVar2, H, H2, H3, H4, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = i9aVar;
                    i9aVar.run();
                    f19.l(H, o4bVar2, runnableArr[0], 1);
                    f19.l(H2, o4bVar2, runnableArr[0], 2);
                    f19.l(H3, o4bVar2, runnableArr[0], 4);
                    f19.l(H4, o4bVar2, runnableArr[0], 8);
                    if (w) {
                        f19.l(c8Var4, o4bVar2, runnableArr[0], 256);
                        f19.l(c8Var5, o4bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (lnaVar = this.a0) == null) {
            byte b7 = 11;
            if (i == 11) {
                mpaVar.X(R.drawable.msg_discussion, new nma(this, (byte) 9), fg6.M0(2131745537, null), false, true);
                mpaVar.G();
                mpaVar.X(R.drawable.msg_home, new nma(this, (byte) 10), fg6.M0(2131754383, null), false, true);
                mpaVar.X(R.drawable.msg_delete, new nma(this, b7), fg6.M0(2131751548, null), false, true);
                return true;
            }
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                mpaVar2 = mpaVar;
                mpaVar2.X(R.drawable.menu_album_add, new nma(this, (byte) 3), fg6.M0(2131744406, null), false, true);
                mpaVar2.G();
            } else {
                mpaVar2 = mpaVar;
                r14 = 1;
            }
            i(mpaVar2);
            if (ai3.B(j)) {
                return r14;
            }
            if (X1 != null && X1.bot) {
                return r14;
            }
            mpaVar2.X(R.drawable.msg_calendar2, new sma(this, i, r14), fg6.M0(2131752616, null), false, true);
            if (this.g1 == null || w0() || (M0 = qh7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                mpaVar3 = mpaVar;
            } else {
                mpaVar3 = mpaVar;
                mpaVar3.X(R.drawable.msg_archive, new nma(this, (byte) 4), fg6.M0(2131747485, null), false, true);
            }
            dqa[] dqaVarArr = this.w1;
            if (!m0) {
                dqa dqaVar = dqaVarArr[0];
                if (!dqaVar.w || !dqaVar.v) {
                    boolean[] zArr = dqaVar.i;
                    if (zArr[0] && zArr[r14] && dqaVar.l) {
                        return r14;
                    }
                }
            }
            mpaVar3.G();
            final c8 H6 = mpaVar3.H(fg6.M0(2131748397, null));
            final c8 H7 = mpaVar3.H(fg6.M0(2131748396, null));
            if (!m0) {
                final byte b8 = 0;
                byte b9 = dqaVarArr[0].q;
                H6.setChecked((b9 == 0 || b9 == r14) ? r14 : false);
                byte b10 = dqaVarArr[0].q;
                H7.setChecked((b10 == 0 || b10 == 2) ? r14 : false);
                H6.setOnClickListener(new View.OnClickListener(this) { // from class: uma
                    public final /* synthetic */ oqa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b8;
                        final c8 c8Var6 = H7;
                        final c8 c8Var7 = H6;
                        final oqa oqaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                oqaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: xma
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b13 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        oqa oqaVar2 = oqaVar;
                                        switch (b13) {
                                            case 0:
                                                oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                oqaVar2.y();
                                                break;
                                            default:
                                                oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                oqaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                oqaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: xma
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        oqa oqaVar2 = oqaVar;
                                        switch (b132) {
                                            case 0:
                                                oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                oqaVar2.y();
                                                break;
                                            default:
                                                oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                oqaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                H7.setOnClickListener(new View.OnClickListener(this) { // from class: uma
                    public final /* synthetic */ oqa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = r14;
                        final c8 c8Var6 = H6;
                        final c8 c8Var7 = H7;
                        final oqa oqaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                oqaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: xma
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        oqa oqaVar2 = oqaVar;
                                        switch (b132) {
                                            case 0:
                                                oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                oqaVar2.y();
                                                break;
                                            default:
                                                oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                oqaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                oqaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: xma
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        oqa oqaVar2 = oqaVar;
                                        switch (b132) {
                                            case 0:
                                                oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                oqaVar2.y();
                                                break;
                                            default:
                                                oqaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                oqaVar2.y();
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
            final lqa A1 = A1(i);
            if (A1 != null && (odbVar = A1.s) != null) {
                H6.setChecked(odbVar.n);
                H7.setChecked(A1.s.o);
            }
            final byte b11 = 0;
            H6.setOnClickListener(new View.OnClickListener(this) { // from class: tma
                public final /* synthetic */ oqa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b12 = b11;
                    final lqa lqaVar = A1;
                    final c8 c8Var6 = H7;
                    final c8 c8Var7 = H6;
                    oqa oqaVar = this.b;
                    switch (b12) {
                        case 0:
                            final byte b13 = 0;
                            oqaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: vma
                                @Override // java.lang.Runnable
                                public final void run() {
                                    odb odbVar2;
                                    odb odbVar3;
                                    byte b14 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    lqa lqaVar2 = lqaVar;
                                    switch (b14) {
                                        case 0:
                                            if (lqaVar2 != null && (odbVar2 = lqaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                odbVar2.n = z3;
                                                odbVar2.o = z4;
                                                odbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (lqaVar2 != null && (odbVar3 = lqaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                odbVar3.n = z5;
                                                odbVar3.o = z6;
                                                odbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            oqaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: vma
                                @Override // java.lang.Runnable
                                public final void run() {
                                    odb odbVar2;
                                    odb odbVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    lqa lqaVar2 = lqaVar;
                                    switch (b142) {
                                        case 0:
                                            if (lqaVar2 != null && (odbVar2 = lqaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                odbVar2.n = z3;
                                                odbVar2.o = z4;
                                                odbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (lqaVar2 != null && (odbVar3 = lqaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                odbVar3.n = z5;
                                                odbVar3.o = z6;
                                                odbVar3.d(true);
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
            H7.setOnClickListener(new View.OnClickListener(this) { // from class: tma
                public final /* synthetic */ oqa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b122 = b12;
                    final lqa lqaVar = A1;
                    final c8 c8Var6 = H6;
                    final c8 c8Var7 = H7;
                    oqa oqaVar = this.b;
                    switch (b122) {
                        case 0:
                            final byte b13 = 0;
                            oqaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: vma
                                @Override // java.lang.Runnable
                                public final void run() {
                                    odb odbVar2;
                                    odb odbVar3;
                                    byte b142 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    lqa lqaVar2 = lqaVar;
                                    switch (b142) {
                                        case 0:
                                            if (lqaVar2 != null && (odbVar2 = lqaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                odbVar2.n = z3;
                                                odbVar2.o = z4;
                                                odbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (lqaVar2 != null && (odbVar3 = lqaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                odbVar3.n = z5;
                                                odbVar3.o = z6;
                                                odbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            oqaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: vma
                                @Override // java.lang.Runnable
                                public final void run() {
                                    odb odbVar2;
                                    odb odbVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    lqa lqaVar2 = lqaVar;
                                    switch (b142) {
                                        case 0:
                                            if (lqaVar2 != null && (odbVar2 = lqaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                odbVar2.n = z3;
                                                odbVar2.o = z4;
                                                odbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (lqaVar2 != null && (odbVar3 = lqaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                odbVar3.n = z5;
                                                odbVar3.o = z6;
                                                odbVar3.d(true);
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
        int itemsCount = lnaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().n4.D2.f()) {
            String M02 = fg6.M0(2131746392, null);
            nma nmaVar = new nma(this, b5);
            r13 = 0;
            mpaVar.X(R.drawable.msg_addbot, nmaVar, M02, false, true);
        } else {
            r13 = 0;
        }
        if (itemsCount > 1 && !lnaVar.d()) {
            mpaVar.X(R.drawable.tabs_reorder, new nma(this, (byte) 6), fg6.M0(2131746365, r13), false, true);
        }
        if (itemsCount > 0) {
            mpaVar.X(R.drawable.msg_select, new nma(this, (byte) 7), fg6.M0(lnaVar.d() ? 2131746363 : 2131746364, r13), false, true);
        }
        if (!TextUtils.isEmpty(lnaVar.getCurrentLang())) {
            mpaVar.X(R.drawable.msg_delete, new nma(this, b6), fg6.a0(r13, r13, 2131746366, jbc.F0(lnaVar.getCurrentLang(), r13, r13, false)), true, true);
            return true;
        }
        return true;
    }

    public int M0() {
        return 0;
    }

    public final void M1(jpa jpaVar) {
        boolean g1 = jpaVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                jpaVar.h.setSectionsDrawBackground(false);
                tna tnaVar = jpaVar.h;
                tnaVar.setSectionsBackgroundDrawer(new b7a(this, tnaVar, (byte) 4));
            }
            jpaVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                jpaVar.h.setSectionsDrawBackground(this.h2);
            }
            jpaVar.setDrawPageBackground((!this.h2 || g1 || jpaVar.F == 15) ? false : true);
        }
        if (jpaVar.F != 15) {
            jpaVar.setClipToOutline(false);
            jpaVar.setBackground(null);
            jpaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = jpaVar.P;
        if (drawable == null) {
            drawable = jpaVar.getBackground();
        }
        Drawable d = jt8.d(drawable, this.y1.getCurrentAccount(), this.m1, svb.I.o());
        if (this.h2) {
            jpaVar.setBackground(null);
            jpaVar.setClipToOutline(false);
            jpaVar.setWallpaper(d);
        } else {
            jpaVar.setWallpaper(null);
            jpaVar.setBackground(d);
            jpaVar.setOutlineProvider(new mj((byte) 17));
            jpaVar.setClipToOutline(true);
        }
    }

    public final void N(int i, ce9 ce9Var, boolean z) {
        opa opaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((l96) ce9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    opaVar = null;
                    break;
                } else {
                    if (K0 <= ((opa) arrayList.get(i2)).b) {
                        opaVar = (opa) arrayList.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (opaVar == null) {
                opaVar = (opa) f10.g(1, arrayList);
            }
            if (opaVar != null) {
                z0(i, opaVar.d, opaVar.b + 1, z);
            }
        }
    }

    public final void N1(jpa jpaVar) {
        int i = jpaVar.F;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = n0f.d(-1, -1.0f, yt7.D1, f, f2, f3, f3);
        d.topMargin = Z(jpaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = jpaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        jpaVar.s.setLayoutParams(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        jpa[] jpaVarArr;
        jpa jpaVar;
        int i;
        ie9 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                jpaVarArr = this.n0;
                if (i2 >= jpaVarArr.length) {
                    jpaVar = null;
                    break;
                }
                jpaVar = jpaVarArr[i2];
                if (jpaVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (jpaVar != null) {
                boolean m0 = m0(jpaVar.F);
                float f = this.q1;
                dqa[] dqaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            dqaVarArr[0].g(false);
                        }
                        jpaVar.n.setVisibility(8);
                        jpaVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new koa(this, jpaVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new mr1(this, z, m0 ? 1 : 0, jpaVar));
                    ofFloat.setInterpolator(n63.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                    return;
                }
                this.r1 = false;
                int i3 = this.t1;
                int[] iArr = this.p1;
                iArr[m0 ? 1 : 0] = i3;
                if (!m0) {
                    fma.A(i3);
                } else if (Y(jpaVar.F) >= 5) {
                    fma.E(this.t1);
                }
                for (int i4 = 0; i4 < jpaVarArr.length; i4++) {
                    jpa jpaVar2 = jpaVarArr[i4];
                    if (jpaVar2 != null && jpaVar2.h != null && (((i = jpaVar2.F) == 0 || m0(i)) && (adapter = jpaVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            dqaVarArr[0].g(false);
                        }
                        jpaVarArr[i4].n.setVisibility(8);
                        jpaVarArr[i4].x.x1(iArr[m0 ? 1 : 0]);
                        jpaVarArr[i4].h.c0();
                        jpaVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            ul.X3(jpaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (int i5 = 0; i5 < jpaVarArr.length; i5++) {
                    jpa jpaVar3 = jpaVarArr[i5];
                    if (jpaVar3.F == this.s1) {
                        View m = jpaVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        jpa jpaVar4 = jpaVarArr[i5];
                        jpaVar4.x.g1(this.s, (-jpaVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i >= jpaVarArr.length) {
                return;
            }
            int childCount = jpaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = jpaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof hma) {
                    ((hma) childAt).b(false, z);
                } else if (childAt instanceof sqa) {
                    ((sqa) childAt).i(false, z);
                } else if (childAt instanceof kma) {
                    ((kma) childAt).f(false, z);
                } else if (childAt instanceof cma) {
                    ((cma) childAt).e(false, z);
                } else if (childAt instanceof xy2) {
                    ((xy2) childAt).c(false, z);
                } else if (childAt instanceof sh3) {
                    ((sh3) childAt).d0(false, z);
                }
            }
            i++;
        }
    }

    public final void P(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (ul.Q1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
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
        odb odbVar;
        odb odbVar2;
        this.K1.a();
        yoa yoaVar = this.f0;
        if (yoaVar != null && (odbVar2 = yoaVar.s) != null && odbVar2 != null) {
            odbVar2.z(yoaVar.w);
        }
        jna jnaVar = this.h0;
        if (jnaVar != null && (odbVar = jnaVar.s) != null && odbVar != null) {
            odbVar.z(jnaVar.w);
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            mqa mqaVar = ((nqa) it.next()).c;
            odb odbVar3 = mqaVar.s;
            if (odbVar3 != null && odbVar3 != null) {
                odbVar3.z(mqaVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        jpa[] jpaVarArr = this.n0;
        jpa jpaVar = jpaVarArr[1];
        float f2 = 0.0f;
        if (jpaVar != null && jpaVar.F == 11) {
            f2 = 0.0f + f;
        }
        jpa jpaVar2 = jpaVarArr[0];
        if (jpaVar2 != null && jpaVar2.F == 11) {
            f2 += 1.0f - f;
        }
        t7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        t7Var.setScaleX(f3);
        t7Var.setScaleY(f3);
        t7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final String Q(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        lna lnaVar;
        if (!o0()) {
            return fg6.M0(2131752991, null);
        }
        if (z && (lnaVar = this.a0) != null) {
            return lnaVar.getBotPreviewsSubtitle();
        }
        yoa yoaVar = this.f0;
        if (yoaVar == null || yoaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < yoaVar.s.i.size(); i3++) {
                k97 k97Var = (k97) yoaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = k97Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (k97.K4(messageMedia.document)) {
                        i2++;
                    } else if (k97Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return fg6.M0(2131752991, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(fg6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(fg6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, k97 k97Var, int i2) {
        String str;
        if (k97Var == null || this.r1) {
            return;
        }
        pna pnaVar = this.c0;
        if (pnaVar == null || !pnaVar.f) {
            int i3 = 0;
            i3 = 0;
            if (this.F1) {
                int i4 = 8;
                if (i2 == 8 && !q()) {
                    return;
                }
                char c = k97.B0(k97Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0) {
                    sparseArrayArr[c].remove(k97Var.f1());
                    if (!k97Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(k97Var.f1(), k97Var);
                    if (!k97Var.s(null, false)) {
                        this.d1++;
                    }
                }
                N0(sparseArrayArr[0]);
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    p1(false);
                } else {
                    n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    this.o0.setVisibility(this.d1 == 0 ? 0 : 8);
                    t7 t7Var = this.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14 || sparseArrayArr[0].size() != 1) ? 8 : 0);
                    }
                    t7 t7Var2 = this.w0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        }
                        t7Var2.setVisibility(i4);
                    }
                    R1();
                }
                this.e1 = false;
                if (view instanceof hma) {
                    ((hma) view).b(sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0, true);
                } else if (view instanceof tqa) {
                    ((tqa) view).b(0, sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0, true);
                } else if (view instanceof kma) {
                    ((kma) view).f(sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0, true);
                } else if (view instanceof cma) {
                    ((cma) view).e(sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0, true);
                } else if (view instanceof xy2) {
                    ((xy2) view).c(sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0, true);
                } else if (view instanceof sqa) {
                    ((sqa) view).i(sparseArrayArr[c].indexOfKey(k97Var.f1()) >= 0, true);
                }
            } else {
                vna vnaVar = this.u1;
                dqa[] dqaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    dqa dqaVar = dqaVarArr[i2];
                    int i5 = i - dqaVar.m;
                    if (i5 >= 0 && i5 < dqaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(dqaVarArr[i2].a, i5, this.m1, this.f1, this.G, vnaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof cma) {
                        ((cma) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = dqaVarArr[i2].a.indexOf(k97Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(xg4.t(k97Var), 0, 0L, 0L, 0L, vnaVar);
                    } else {
                        PhotoViewer.r0().n1(dqaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, vnaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof hma) {
                        hma hmaVar = (hma) view;
                        TLRPC.Document F0 = k97Var.F0();
                        if (hmaVar.H) {
                            if (k97Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = dqaVarArr[i2].a.indexOf(k97Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(xg4.t(k97Var), 0, 0L, 0L, 0L, vnaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(dqaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, vnaVar);
                                    return;
                                }
                            }
                            ul.s2(k97Var, eVar.getParentActivity(), eVar);
                        } else if (hmaVar.G) {
                            eVar.getFileLoader().g(F0);
                            hmaVar.f(true);
                        } else {
                            k97 message = hmaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Z(F0, message, 0, 0);
                            hmaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = k97.o1(k97Var.k) != null ? k97.o1(k97Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(k97Var) == null) {
                                    eVar.createArticleViewer(false).L(k97Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                rx3.D0(eVar, k97Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((kma) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            c1(str);
                        }
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                } else if (m0(i2)) {
                    lqa A1 = A1(i2);
                    odb odbVar = A1 != null ? A1.s : null;
                    if (odbVar == null) {
                        return;
                    }
                    dkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int f1 = k97Var.f1();
                    deb a = deb.a(this.n0[0].h);
                    a.e = new am9(odbVar, (byte) 28);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = ul.M(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, f1, odbVar, a);
                }
            }
            J1();
        }
    }

    public final void Q1() {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        jpa jpaVar = this.n0[1];
        byte b = 0;
        boolean z = jpaVar != null && jpaVar.F == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new yma(this, z, b)).setDuration(420L).setInterpolator(n63.h).start();
    }

    public final jpa R(int i) {
        int i2 = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i2 >= jpaVarArr.length) {
                return null;
            }
            jpa jpaVar = jpaVarArr[i2];
            if (jpaVar != null && jpaVar.F == i) {
                return jpaVar;
            }
            i2++;
        }
    }

    public final boolean R0(k97 k97Var, View view, int i, boolean z) {
        pna pnaVar;
        final TL_stories.StoryItem storyItem;
        yoa yoaVar;
        odb odbVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && k97Var != null && ((pnaVar = this.c0) == null || !pnaVar.f)) {
                ul.v1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(x0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = k97.B0(k97Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(k97Var.f1(), k97Var);
                    if (!k97Var.s(null, false)) {
                        this.d1++;
                    }
                    this.o0.setVisibility(this.d1 == 0 ? 0 : 8);
                    t7 t7Var = this.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    t7 t7Var2 = this.w0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i2 = 0;
                        }
                        t7Var2.setVisibility(i2);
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
                        ul.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i3++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof hma) {
                        ((hma) view).b(true, true);
                    } else if (view instanceof tqa) {
                        ((tqa) view).b(i, true, true);
                    } else if (view instanceof kma) {
                        ((kma) view).f(true, true);
                    } else if (view instanceof cma) {
                        ((cma) view).e(true, true);
                    } else if (view instanceof xy2) {
                        ((xy2) view).c(true, true);
                    } else if (view instanceof sqa) {
                        ((sqa) view).i(true, true);
                    }
                    if (!this.F1) {
                        p1(true);
                    }
                    N0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
                if (view instanceof sqa) {
                    sqa sqaVar = (sqa) view;
                    sqaVar.k(sqaVar.r, sqaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = k97Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean x0 = x0(getClosestTab());
                    sy5 L = sy5.L(eVar, view);
                    sy5 M = L.M();
                    M.b(R.drawable.ic_ab_back, fg6.M0(2131753741, null), new uo1(L, b), false);
                    M.k();
                    sy5.e(M, getStoriesController().A(j, true), hashSet, true, new et9(this, storyItem2, L, (byte) 21), new ov0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, fg6.M0(2131744404, null), new f20(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, fg6.M0(2131744388, null), new xla((Object) this, (Object) k97Var, (Object) view, i, (byte) 2), false);
                    final byte b3 = 3;
                    if (x0) {
                        int x1 = x1(getClosestTab());
                        String v = getStoriesController().v(x1, j);
                        L.b(R.drawable.tabs_reorder, fg6.M0(2131744389, null), new sma(this, x1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, fg6.M0(2131744390, null), new xla((Object) this, x1, (Object) storyItem, (Object) v, (byte) 3), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (yoaVar = this.f0) != null && (odbVar = yoaVar.s) != null) {
                            if (odbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, fg6.M0(2131744386, null), new Runnable(this) { // from class: ana
                                    public final /* synthetic */ oqa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        oqa oqaVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, oqaVar.I1, oqaVar.getContext());
                                                String M0 = fg6.M0(2131751445, null);
                                                wd wdVar = alertDialog$Builder.a;
                                                wdVar.S = M0;
                                                wdVar.U = fg6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(fg6.M0(2131751556, null), new fna(oqaVar, storyItem3));
                                                alertDialog$Builder.g(fg6.M0(2131752563, null), new dma((byte) 3));
                                                wdVar.show();
                                                wdVar.k();
                                                break;
                                            case 1:
                                                oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                oqaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, fg6.M0(2131744391, null), new Runnable(this) { // from class: ana
                                    public final /* synthetic */ oqa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        oqa oqaVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, oqaVar.I1, oqaVar.getContext());
                                                String M0 = fg6.M0(2131751445, null);
                                                wd wdVar = alertDialog$Builder.a;
                                                wdVar.S = M0;
                                                wdVar.U = fg6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(fg6.M0(2131751556, null), new fna(oqaVar, storyItem3));
                                                alertDialog$Builder.g(fg6.M0(2131752563, null), new dma((byte) 3));
                                                wdVar.show();
                                                wdVar.k();
                                                break;
                                            case 1:
                                                oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                oqaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, fg6.M0(2131744396, null), new Runnable(this) { // from class: ana
                            public final /* synthetic */ oqa b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                oqa oqaVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, oqaVar.I1, oqaVar.getContext());
                                        String M0 = fg6.M0(2131751445, null);
                                        wd wdVar = alertDialog$Builder.a;
                                        wdVar.S = M0;
                                        wdVar.U = fg6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(fg6.M0(2131751556, null), new fna(oqaVar, storyItem3));
                                        alertDialog$Builder.g(fg6.M0(2131752563, null), new dma((byte) 3));
                                        wdVar.show();
                                        wdVar.k();
                                        break;
                                    case 1:
                                        oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        oqaVar.G0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, fg6.M0(2131751556, null), new Runnable(this) { // from class: ana
                        public final /* synthetic */ oqa b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            oqa oqaVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, oqaVar.I1, oqaVar.getContext());
                                    String M0 = fg6.M0(2131751445, null);
                                    wd wdVar = alertDialog$Builder.a;
                                    wdVar.S = M0;
                                    wdVar.U = fg6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(fg6.M0(2131751556, null), new fna(oqaVar, storyItem3));
                                    alertDialog$Builder.g(fg6.M0(2131752563, null), new dma((byte) 3));
                                    wdVar.show();
                                    wdVar.k();
                                    break;
                                case 1:
                                    oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    oqaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    oqaVar.G0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = (byte) 3;
                    L.u = true;
                    L.v = true;
                    L.S = true;
                    L.T = (byte) 3;
                    Point point = ul.q;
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

    public final void R1() {
        boolean z;
        odb odbVar;
        boolean o0 = o0();
        t7 t7Var = this.z0;
        t7 t7Var2 = this.y0;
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
            if (x0(getClosestTab())) {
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
            SparseArray[] sparseArrayArr = this.c1;
            if (i >= sparseArrayArr[0].size()) {
                z = false;
                break;
            }
            k97 k97Var = (k97) sparseArrayArr[0].valueAt(i);
            yoa yoaVar = this.f0;
            if (yoaVar != null && (odbVar = yoaVar.s) != null && !odbVar.m(k97Var.f1())) {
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
        boolean z3;
        boolean z4;
        boolean z5;
        int selectedTab;
        int[] iArr;
        boolean z6;
        boolean z7;
        boolean z8;
        String str;
        TLRPC.UserFull userFull2;
        TLRPC.ChatFull chatFull2;
        SparseArray sparseArray;
        Integer num;
        int i3;
        boolean z9;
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
        mna mnaVar;
        char c;
        int i6;
        int i7;
        Object obj;
        boolean z10;
        int i8;
        int i9;
        boolean z11;
        int i10;
        int i11;
        TLRPC.UserFull userFull3;
        TLRPC.ChatFull chatFull3;
        TLRPC.UserFull userFull4;
        TL_bots.BotInfo botInfo;
        gqa gqaVar;
        loa loaVar = this.L0;
        if (loaVar == null) {
            return;
        }
        boolean z12 = !this.G1.v() ? false : z;
        boolean z13 = (this.W == null || (gqaVar = this.x1) == null || !gqaVar.f) ? false : true;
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
        boolean z14 = (user != null && user.bot && user.bot_has_main_app && user.bot_can_edit) ? i : false;
        int i13 = (user == null || !user.bot || user.bot_can_edit || (userFull4 = this.h1) == null || (botInfo = userFull4.bot_info) == null || !botInfo.has_preview_medias || z14) ? 0 : i;
        int i14 = ((ai3.D(j) || ai3.y(j)) && !ai3.B(j) && (((userFull = this.h1) != null && userFull.stories_pinned_available) || (((chatFull = this.g1) != null && chatFull.stories_pinned_available) || w0())) && l0()) ? i : 0;
        mna mnaVar2 = this.b0;
        int i15 = i13;
        boolean z15 = (mnaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z16 = z12;
                int i17 = this.W1 == loaVar.o0 ? i : 0;
                boolean z17 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z17 == loaVar.d(8) ? i18 + 1 : i18;
                if (z14 != loaVar.d(13)) {
                    i2++;
                }
                if (u0() != loaVar.d(8)) {
                    i2++;
                }
                if (z15 == loaVar.d(14) || (mnaVar2 != null && z15 && this.V1 != mnaVar2.getLastEmojisHash())) {
                    i2++;
                }
                w0 = w0();
                int i19 = 14;
                bpa bpaVar = this.d0;
                int[] iArr2 = this.a1;
                if (w0) {
                    z3 = z15;
                    int i20 = i2;
                    int i21 = (bpaVar.d == null ? i : false) == loaVar.d(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z10 = i;
                        i8 = 0;
                    } else {
                        z10 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z10 == loaVar.d(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z11 = i;
                        i9 = z11;
                    } else {
                        i9 = i;
                        z11 = false;
                    }
                    int i24 = i23;
                    int i25 = z11 == loaVar.d(i9) ? i24 + 1 : i24;
                    if (ai3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == loaVar.d(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == loaVar.d(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == loaVar.d(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == loaVar.d(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == loaVar.d(6) ? i30 + 1 : i30;
                    boolean z18 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z18 != loaVar.d(10) ? i32 + 1 : i32;
                    z4 = k0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z5 = z18;
                    if (z4 != loaVar.d(11)) {
                        i2++;
                    }
                    if (z13 != loaVar.d(12)) {
                        i2++;
                    }
                } else {
                    z3 = z15;
                    z4 = false;
                    z5 = false;
                }
                if (i2 > 0) {
                    if (z16) {
                        TransitionSet transitionSet = new TransitionSet();
                        transitionSet.setOrdering(0);
                        iArr = iArr2;
                        transitionSet.addTransition(new j7((byte) 3));
                        z6 = z13;
                        transitionSet.setDuration(200L);
                        TransitionManager.beginDelayedTransition(loaVar.getTabsContainer(), transitionSet);
                        loaVar.V = loaVar.w;
                        loaVar.W = loaVar.x;
                    } else {
                        iArr = iArr2;
                        z6 = z13;
                    }
                    SparseArray f = loaVar.f();
                    if (i2 > 3) {
                        f = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (u0()) {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                        arrayList.add(new Pair(8, fg6.M0(2131746310, null)));
                        loaVar.c0 = (short) 420;
                    } else {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, fg6.M0(2131746367, str)));
                    } else if ((ai3.D(j) || ai3.y(j)) && !ai3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || w0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, fg6.M0(2131746402, null)));
                            loaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, fg6.M0(2131746310, null)));
                            if (w0()) {
                                arrayList.add(new Pair(9, fg6.M0(2131746402, null)));
                            }
                        }
                    }
                    if (z3) {
                        String M02 = fg6.M0(2131746351, null);
                        HashMap hashMap = f19.a0;
                        o4b o4bVar = mnaVar2.d;
                        Object obj2 = "";
                        if (o4bVar == null) {
                            mnaVar = mnaVar2;
                            sparseArray = f;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = o4bVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = f;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(uic.t0), Long.valueOf(mnaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (o4bVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                mnaVar = mnaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    mnaVar = mnaVar2;
                                    if (arrayList3.size() >= 3 || i33 >= arrayList2.size()) {
                                        break;
                                    }
                                    TLRPC.Document document = ((TL_stars.SavedStarGift) arrayList2.get(i33)).gift.getDocument();
                                    boolean z19 = z6;
                                    if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                        hashSet.add(Long.valueOf(document.id));
                                        arrayList3.add(document);
                                    }
                                    i33++;
                                    mnaVar2 = mnaVar;
                                    z6 = z19;
                                }
                                z9 = z6;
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
                                            TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) ul.W(TLRPC.TL_documentAttributeCustomEmoji.class, document2.attributes);
                                            if (tL_documentAttributeCustomEmoji == null || TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt)) {
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = (TLRPC.TL_documentAttributeSticker) ul.W(TLRPC.TL_documentAttributeSticker.class, document2.attributes);
                                                if (tL_documentAttributeSticker != null && !TextUtils.isEmpty(tL_documentAttributeSticker.alt)) {
                                                    str7 = tL_documentAttributeSticker.alt;
                                                }
                                            } else {
                                                str7 = tL_documentAttributeCustomEmoji.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new um(document2, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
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
                                    this.V1 = mnaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.V1 = mnaVar.getLastEmojisHash();
                            }
                        }
                        z9 = z6;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.V1 = mnaVar.getLastEmojisHash();
                    } else {
                        sparseArray = f;
                        num = 4;
                        i3 = i12;
                        z9 = z6;
                    }
                    if (z7) {
                        arrayList.add(new Pair(13, fg6.M0(2131746367, null)));
                    }
                    int i35 = 2131745086;
                    if (!w0()) {
                        if (z8) {
                            str3 = null;
                            arrayList.add(new Pair(11, fg6.M0(2131745580, null)));
                        } else {
                            str3 = null;
                        }
                        if (bpaVar.d != null) {
                            arrayList.add(new Pair(7, fg6.M0(2131749176, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && bpaVar.d == null) {
                                arrayList.add(new Pair(0, fg6.M0(2131745079, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, fg6.M0(2131745080, null)));
                                if (z9) {
                                    arrayList.add(new Pair(12, fg6.M0(2131745566, str4)));
                                    qh7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, fg6.M0(2131745087, null)));
                                } else {
                                    str5 = null;
                                }
                                if (ai3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, fg6.M0(2131745083, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, fg6.M0(2131745078, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, fg6.M0(2131745076, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, fg6.M0(2131745078, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, fg6.M0(2131745075, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, fg6.M0(2131745086, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, fg6.M0(2131745085, str5)));
                                }
                                if (z5) {
                                    arrayList.add(new Pair(10, fg6.M0(i3 > 0 ? 2131744991 : 2131744987, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z9) {
                        }
                        if (iArr[1] <= 0) {
                        }
                        if (ai3.B(j)) {
                        }
                        if (iArr[2] > 0) {
                        }
                        if (iArr[5] > 0) {
                        }
                        if (iArr[6] > 0) {
                        }
                        if (z5) {
                        }
                    }
                    if (loaVar.o0) {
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
                                        M0 = fg6.M0(2131745079, null);
                                    } else if (i36 == 1) {
                                        M0 = fg6.M0(2131745087, null);
                                    } else if (i36 == 2) {
                                        M0 = fg6.M0(2131745075, null);
                                    } else if (i36 == 3) {
                                        M0 = fg6.M0(2131745083, null);
                                    } else if (i36 == 4) {
                                        M0 = fg6.M0(2131745078, null);
                                    } else if (i36 == 5) {
                                        M0 = fg6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = fg6.M0(2131746310, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = fg6.M0(2131746351, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i35 = 2131745086;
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
                                if (loaVar.d(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    loaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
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
                this.W1 = loaVar.o0;
                loaVar.c();
                W0();
                D();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z162 = z12;
        if (this.W1 == loaVar.o0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z17 == loaVar.d(8)) {
        }
        if (z14 != loaVar.d(13)) {
        }
        if (u0() != loaVar.d(8)) {
        }
        if (z15 == loaVar.d(14)) {
        }
        i2++;
        w0 = w0();
        int i192 = 14;
        bpa bpaVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (w0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.W1 = loaVar.o0;
        loaVar.c();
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
        jpa[] jpaVarArr = this.n0;
        if (f != 1.0f || jpaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                jpaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                jpaVarArr[1].setTranslationX(jpaVarArr[0].getMeasuredWidth() - (jpaVarArr[0].getMeasuredWidth() * f));
            } else {
                jpaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                jpaVarArr[1].setTranslationX((jpaVarArr[0].getMeasuredWidth() * f) - jpaVarArr[0].getMeasuredWidth());
            }
            X0(getTabProgress());
            float W = W(f);
            this.s0 = W;
            this.u0.setVisibility((W == 0.0f || !r() || n0()) ? 4 : 0);
            t7 t7Var = this.q0;
            if (t7Var == null || r()) {
                this.r0 = X(f);
                Q1();
            } else {
                setSearchItemVisibility(w0() ? 8 : 4);
                this.r0 = 0.0f;
            }
            L1(false);
            if (f == 1.0f) {
                jpa jpaVar = jpaVarArr[0];
                jpaVarArr[0] = jpaVarArr[1];
                jpaVarArr[1] = jpaVar;
                jpaVar.setVisibility(8);
                if (t7Var != null && this.A0 == 2) {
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
        jpa[] jpaVarArr = this.n0;
        jpa jpaVar = jpaVarArr[0];
        if (jpaVar == null) {
            return null;
        }
        int i = jpaVar.F;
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
                fma.A(T);
            } else if (Y(jpaVarArr[0].F) >= 5 || x0(jpaVarArr[0].F)) {
                fma.E(T);
            }
            n(T);
        }
        return Boolean.valueOf(T != T(m0 ? 1 : 0, T, true));
    }

    public final int U(boolean z) {
        return this.d2 + this.k2 + (z ? ul.M(52.0f) : 0);
    }

    public final Boolean U1(View view, View view2) {
        if (this.r1) {
            return null;
        }
        jpa[] jpaVarArr = this.n0;
        jpa jpaVar = jpaVarArr[0];
        if (jpaVar == null) {
            return null;
        }
        if (this.n1 && m0(jpaVar.F)) {
            return null;
        }
        int i = jpaVarArr[0].F;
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
                fma.A(T);
            } else if (Y(jpaVarArr[0].F) >= 5 || x0(jpaVarArr[0].F)) {
                fma.E(T);
            }
            n(T);
        }
        return Boolean.valueOf(T != T(m0 ? 1 : 0, T, false));
    }

    public final int V(int i) {
        return Z(i) + ul.M(54.0f) + this.i2 + this.j2 + this.u2 + (i == 9 ? ul.M(64.0f) : 0);
    }

    public final float W(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        jpa[] jpaVarArr = this.n0;
        jpa jpaVar = jpaVarArr[1];
        if (jpaVar != null && h0(jpaVar.F)) {
            f2 = 0.0f + f;
        }
        jpa jpaVar2 = jpaVarArr[0];
        return (jpaVar2 == null || !h0(jpaVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public void W0() {
        boolean z = w0() || n0();
        jqa jqaVar = this.h0.x;
        if (jqaVar != null) {
            jqaVar.b(z && getClosestTab() == 9);
        }
        jqa jqaVar2 = this.f0.x;
        if (jqaVar2 != null) {
            jqaVar2.b(z && getClosestTab() == 8);
        }
        for (nqa nqaVar : this.r2.values()) {
            mqa mqaVar = nqaVar.c;
            if (mqaVar.s != null) {
                mqaVar.x.b(z && getClosestTab() == nqaVar.a);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            ioa ioaVar = this.M0;
            t7Var.setSearchFieldHint(fg6.M0((ioaVar != null && ioaVar.a() && getSelectedTab() == 11) ? 2131745541 : 2131745509, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        jpa[] jpaVarArr = this.n0;
        jpa jpaVar = jpaVarArr[1];
        if (jpaVar != null && t0(jpaVar.F) && jpaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        jpa jpaVar2 = jpaVarArr[0];
        return (jpaVar2 == null || !t0(jpaVar2.F) || jpaVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        lqa A1;
        odb odbVar;
        if (!m0(i) || (A1 = A1(i)) == null || (odbVar = A1.s) == null) {
            return 0;
        }
        return odbVar.g();
    }

    public final void Y0(int i, long j, e eVar) {
        new n9a(eVar, j, this.p1[1], new vr7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        pna pnaVar = this.c0;
        return (int) ((pnaVar == null || !(x0(i) || i == 8)) ? 0.0f : pnaVar.getVisibilityFactor() * ul.M(40.0f));
    }

    public final void Z0(int i, long j, e eVar) {
        xj.s0(eVar, fg6.M0(2131751556, null), ul.U2(fg6.a0(null, null, 2131744394, getStoriesController().v(i, j))), fg6.M0(2131751556, null), true, new dd2((Object) this, j, i, (byte) 6));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        nvb resourceProvider = eVar.getResourceProvider();
        zf zfVar = new zf((Object) this, j, i, (byte) 6);
        Pattern pattern = xj.a;
        xj.O(context, eVar, fg6.M0(2131744381, null), fg6.M0(2131744380, null), fg6.M0(2131744379, null), v, 12, fg6.M0(2131745953, null), resourceProvider, zfVar);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Ai));
        hashSet.add(Integer.valueOf(svb.d6));
        hashSet.add(Integer.valueOf(svb.yi));
        hashSet.add(Integer.valueOf(svb.zi));
        hashSet.add(Integer.valueOf(svb.K6));
        hashSet.add(Integer.valueOf(svb.J6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.qj));
        hashSet.add(Integer.valueOf(svb.xi));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.Z8));
        hashSet.add(Integer.valueOf(svb.X8));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.ji));
        hashSet.add(Integer.valueOf(svb.e7));
        hashSet.add(Integer.valueOf(svb.f7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.x7));
        hashSet.add(Integer.valueOf(svb.t7));
        hashSet.add(Integer.valueOf(svb.w7));
        hashSet.add(Integer.valueOf(svb.be));
        hashSet.add(Integer.valueOf(svb.nd));
    }

    public final void b1(int i, boolean z) {
        jpa[] jpaVarArr = this.n0;
        if (jpaVarArr[0].F == i) {
            return;
        }
        jpa jpaVar = jpaVarArr[1];
        jpaVar.F = i;
        jpaVar.setVisibility(0);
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
            jpa[] jpaVarArr = this.n0;
            if (i2 >= jpaVarArr.length) {
                break;
            }
            jpa jpaVar = jpaVarArr[i2];
            if (jpaVar != null) {
                int i4 = jpaVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = jpaVarArr[i2].getTranslationX();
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
        boolean F3 = ul.F3(str);
        e eVar = this.y1;
        if (F3) {
            xj.n0(eVar, str, true, true);
        } else {
            q11.u(eVar.getParentActivity(), str);
        }
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i2 >= jpaVarArr.length) {
                return f;
            }
            jpa jpaVar = jpaVarArr[i2];
            if (jpaVar != null) {
                int i3 = jpaVar.F;
                if ((z && i == 8 && x0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(jpaVarArr[i2].getTranslationX() / getWidth())) + f;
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
    @Override // ut7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tna tnaVar;
        k97 k97Var;
        TL_stories.StoryItem storyItem;
        TL_stories.StoryViews storyViews;
        int i3;
        int i4;
        boolean z;
        boolean z3;
        int i5;
        int size;
        int i6;
        boolean z4;
        voa voaVar;
        tna tnaVar2;
        int i7;
        int i8;
        tna tnaVar3;
        int i9 = yt7.X;
        be9 be9Var = this.R;
        be9 be9Var2 = this.P;
        cqa cqaVar = this.M;
        be9 be9Var3 = this.O;
        be9 be9Var4 = this.N;
        e eVar = this.y1;
        xpa xpaVar = this.Q;
        voa voaVar2 = this.K;
        long j = this.m1;
        jpa[] jpaVarArr = this.n0;
        dqa[] dqaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != dqaVarArr[intValue3].p) {
                if (this.x1 == null || !dqaVarArr[intValue3].a.isEmpty() || dqaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    be9Var = voaVar2;
                } else if (intValue3 == 1) {
                    be9Var = be9Var4;
                } else if (intValue3 == 2) {
                    be9Var = be9Var3;
                } else if (intValue3 == 3) {
                    be9Var = cqaVar;
                } else if (intValue3 == 4) {
                    be9Var = be9Var2;
                } else if (intValue3 != 5) {
                    be9Var = intValue3 == 15 ? xpaVar : null;
                }
                if (be9Var != null) {
                    for (int i10 = 0; i10 < jpaVarArr.length; i10++) {
                        jpa jpaVar = jpaVarArr[i10];
                        if (jpaVar != null && (tnaVar2 = jpaVar.h) != null && tnaVar2.getAdapter() == be9Var) {
                            jpaVarArr[i10].h.G0();
                        }
                    }
                    be9Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = ai3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                dqaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                be9Var = voaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                be9Var = be9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                be9Var = be9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                be9Var = cqaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                be9Var = be9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                be9Var = xpaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                be9Var = null;
            }
            int size2 = dqaVarArr[i7].a.size();
            if (be9Var != null) {
                i8 = be9Var.b();
                if (be9Var instanceof xd9) {
                    ((xd9) be9Var).L();
                }
            } else {
                i8 = 0;
            }
            dqaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    k97 k97Var2 = (k97) arrayList.get(size3);
                    if (dqaVarArr[i7].a(k97Var2, i11, r13, B)) {
                        sparseBooleanArray.put(k97Var2.f1(), r13);
                        dqa dqaVar = dqaVarArr[i7];
                        int i12 = dqaVar.m - r13;
                        dqaVar.m = i12;
                        if (i12 < 0) {
                            dqaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                dqaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                dqa dqaVar2 = dqaVarArr[i7];
                if (dqaVar2.l) {
                    dqaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    k97 k97Var3 = (k97) arrayList.get(i13);
                    if (dqaVarArr[i7].a(k97Var3, i11, r12, B)) {
                        sparseBooleanArray.put(k97Var3.f1(), true);
                        dqa dqaVar3 = dqaVarArr[i7];
                        int i14 = dqaVar3.n - 1;
                        dqaVar3.n = i14;
                        if (i14 < 0) {
                            dqaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                dqa dqaVar4 = dqaVarArr[i7];
                if (dqaVar4.o && dqaVar4.a.size() > 0) {
                    dqa dqaVar5 = dqaVarArr[i7];
                    dqaVar5.k = ((k97) dqaVar5.a.get(0)).f1();
                }
                dqaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                dqa dqaVar6 = dqaVarArr[i7];
                if (dqaVar6.i[i11]) {
                    int size4 = dqaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += dqaVarArr[i7].m;
                    }
                    dqaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                dqa dqaVar7 = dqaVarArr[i7];
                if (dqaVar7.i[i11] && this.f1 != 0) {
                    dqaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, dqaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), dqaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (be9Var != null) {
                tna tnaVar4 = null;
                for (int i16 = 0; i16 < jpaVarArr.length; i16++) {
                    jpa jpaVar2 = jpaVarArr[i16];
                    if (jpaVar2 != null && (tnaVar3 = jpaVar2.h) != null && tnaVar3.getAdapter() == be9Var) {
                        tna tnaVar5 = jpaVarArr[i16].h;
                        tnaVar5.G0();
                        tnaVar4 = tnaVar5;
                    }
                }
                int b = be9Var.b();
                if (be9Var != voaVar2) {
                    try {
                        be9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (voaVar2.b() == i8) {
                    ul.X3(tnaVar4);
                } else {
                    voaVar2.f();
                }
                if (!dqaVarArr[i15].a.isEmpty() || dqaVarArr[i15].g) {
                    if (tnaVar4 != null && (be9Var == voaVar2 || b >= i8)) {
                        j(tnaVar4, i8, sparseBooleanArray);
                    }
                } else if (tnaVar4 != null) {
                    j(tnaVar4, i8, sparseBooleanArray);
                }
                if (tnaVar4 != null && !dqaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (jpaVarArr[i17].F == 0) {
                                ((l96) tnaVar4.getLayoutManager()).g1(voaVar2.L(0), 0);
                            }
                        }
                    } else {
                        i1();
                    }
                }
            }
            dqa dqaVar8 = dqaVarArr[i15];
            if (dqaVar8.o) {
                if (dqaVar8.a.size() == 0) {
                    L0(i15);
                } else {
                    dqaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == yt7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat M0 = ai3.y(j) ? eVar.getMessagesController().M0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (se2.T(M0)) {
                if (longValue2 == 0 && this.f1 != 0) {
                    i5 = 1;
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    size = arrayList2.size();
                    int i18 = -1;
                    i6 = 0;
                    z4 = false;
                    while (true) {
                        voaVar = voaVar2;
                        if (i6 < size) {
                            break;
                        }
                        int i19 = 0;
                        while (i19 < dqaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (dqaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
                                i18 = i19;
                                z4 = true;
                            }
                            i19++;
                            arrayList2 = arrayList3;
                        }
                        i6++;
                        voaVar2 = voaVar;
                    }
                    if (z4) {
                        this.e1 = true;
                        if (voaVar != null) {
                            voaVar.f();
                        }
                        if (be9Var4 != null) {
                            be9Var4.f();
                        }
                        if (be9Var3 != null) {
                            be9Var3.f();
                        }
                        if (cqaVar != null) {
                            cqaVar.X(false);
                        }
                        if (be9Var2 != null) {
                            be9Var2.f();
                        }
                        if (xpaVar != null) {
                            xpaVar.f();
                        }
                        if (be9Var != null) {
                            be9Var.f();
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
            z4 = false;
            while (true) {
                voaVar = voaVar2;
                if (i6 < size) {
                }
                i6++;
                voaVar2 = voaVar;
            }
            if (z4) {
            }
            R(i182);
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != j) {
                return;
            }
            ArrayList arrayList4 = (ArrayList) objArr[1];
            boolean B3 = ai3.B(j);
            int i20 = 0;
            boolean z5 = false;
            while (i20 < arrayList4.size()) {
                k97 k97Var4 = (k97) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (k97.o1(k97Var4.k) == null || k97Var4.n5()) {
                    i4 = i20;
                } else {
                    int h0 = yw6.h0(k97Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    dqa dqaVar9 = dqaVarArr[h0];
                    if (dqaVar9.l) {
                        z = z5;
                        if (dqaVar9.a(k97Var4, k97.B0(k97Var4.k) == j ? 0 : 1, true, B3)) {
                            this.a1[h0] = 1;
                            z3 = true;
                            i20 = i4 + 1;
                            z5 = z3;
                            arrayList4 = arrayList5;
                        }
                        z3 = z;
                        i20 = i4 + 1;
                        z5 = z3;
                        arrayList4 = arrayList5;
                    }
                }
                z = z5;
                z3 = z;
                i20 = i4 + 1;
                z5 = z3;
                arrayList4 = arrayList5;
            }
            boolean z6 = z5;
            boolean z7 = true;
            if (z6) {
                this.e1 = true;
                int i21 = 0;
                while (i21 < jpaVarArr.length) {
                    int i22 = jpaVarArr[i21].F;
                    be9 be9Var5 = i22 == 0 ? voaVar2 : i22 == z7 ? be9Var4 : i22 == 2 ? be9Var3 : i22 == 3 ? cqaVar : i22 == 4 ? be9Var2 : i22 == 5 ? be9Var : i22 == 15 ? xpaVar : null;
                    if (be9Var5 != null) {
                        be9Var5.b();
                        voaVar2.f();
                        be9Var4.f();
                        be9Var3.f();
                        cqaVar.X(false);
                        be9Var2.f();
                        xpaVar.f();
                        be9Var.f();
                    }
                    i21++;
                    z7 = true;
                }
                S1(z7);
                return;
            }
            return;
        }
        if (i == yt7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (dqa dqaVar10 : dqaVarArr) {
                    dqaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = yt7.j2;
        int i25 = yt7.h2;
        int i26 = yt7.i2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((k97) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < jpaVarArr.length; i27++) {
                        int childCount = jpaVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = jpaVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof cma) {
                                cma cmaVar = (cma) childAt;
                                if (cmaVar.getMessage() != null) {
                                    cmaVar.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i29 = 0; i29 < jpaVarArr.length; i29++) {
                jpa jpaVar3 = jpaVarArr[i29];
                if (jpaVar3 != null && (tnaVar = jpaVar3.h) != null) {
                    int childCount2 = tnaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = jpaVarArr[i29].h.getChildAt(i30);
                        if (childAt2 instanceof cma) {
                            cma cmaVar2 = (cma) childAt2;
                            if (cmaVar2.getMessage() != null) {
                                cmaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == yt7.C5) {
            odb odbVar = (odb) objArr[0];
            yoa yoaVar = this.f0;
            if (yoaVar == null || odbVar != yoaVar.s) {
                jna jnaVar = this.h0;
                if (jnaVar == null || odbVar != jnaVar.s) {
                    Iterator it = this.r2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        nqa nqaVar = (nqa) it.next();
                        if (nqaVar.c.s == odbVar) {
                            i3 = nqaVar.a;
                            break;
                        }
                    }
                } else {
                    i3 = 9;
                }
            } else {
                i3 = 8;
            }
            jpa R = R(i3);
            if (R != null) {
                if (R.b != (odbVar.g() > 0)) {
                    R.b = odbVar.g() > 0;
                    I1(R, true);
                }
            }
            if (R != null) {
                ul.r2(R.h);
                if (R.h.getLayoutManager() instanceof l96) {
                    ce9 ce9Var = R.h;
                    A(R, ce9Var, (l96) ce9Var.getLayoutManager());
                }
            }
            dpa dpaVar = this.G1;
            if (dpaVar != null) {
                dpaVar.W();
                return;
            }
            return;
        }
        if (i == yt7.A5) {
            for (jpa jpaVar4 : jpaVarArr) {
                if (jpaVar4 != null && jpaVar4.h != null && m0(jpaVar4.F)) {
                    if (!o0() || jpaVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < jpaVar4.h.getChildCount(); i31++) {
                            View childAt3 = jpaVar4.h.getChildAt(i31);
                            if (childAt3 instanceof sqa) {
                                sqa sqaVar = (sqa) childAt3;
                                zn znVar = sqaVar.O;
                                if (!sqaVar.e0 || (k97Var = sqaVar.n) == null || (storyItem = k97Var.l) == null || (storyViews = storyItem.views) == null) {
                                    sqaVar.M = false;
                                    znVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    sqaVar.M = i32 > 0;
                                    znVar.t(ul.p0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        ul.r2(jpaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == yt7.i3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i33 = yt7.j3;
        zpa zpaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                zpaVar.F(true);
                S1(true);
                z();
                W0();
                return;
            }
            return;
        }
        if (i == yt7.r) {
            zpaVar.F(true);
            return;
        }
        if (i == yt7.J3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == yt7.a4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                bpa bpaVar = this.d0;
                if (bpaVar != null) {
                    TLRPC.ChatFull chatFull = bpaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < bpaVar.d.participants.participants.size(); i34++) {
                            bpaVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (jpa jpaVar5 : jpaVarArr) {
                        if (jpaVar5.F == 7) {
                            ul.X3(jpaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == yt7.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < jpaVarArr.length; i35++) {
                if (jpaVarArr[i35].h.getAdapter() == xpaVar) {
                    tna tnaVar6 = jpaVarArr[i35].h;
                    ArrayList arrayList6 = xpaVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        k97 k97Var5 = (k97) arrayList6.get(i36);
                        if (k97Var5 != null && k97Var5.E1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = k97Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                k97.e6(tL_messageMediaPoll, pollResults);
                                xpaVar.g(i36);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        loa loaVar = this.L0;
        if (loaVar != null) {
            canvas.save();
            canvas.translate(loaVar.getX(), loaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        hoa hoaVar = this.U0;
        if (hoaVar != null) {
            int i = hoaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(hoaVar.getX(), hoaVar.getY());
                hoaVar.setDrawOverlay(true);
                hoaVar.draw(canvas);
                hoaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof jpa) && this.l2 < this.j2) {
            canvas.save();
            canvas.clipRect(0, -this.l2, getWidth(), getHeight() + this.k2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != this.U0 || this.S0 != null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        jpa[] jpaVarArr = this.n0;
        float top = jpaVarArr[0].getTop();
        pna pnaVar = this.c0;
        if (pnaVar != null && ((i = jpaVarArr[0].F) == 8 || x0(i))) {
            top -= pnaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + ul.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final int e0(int i) {
        nvb nvbVar = this.I1;
        return nvbVar != null ? nvbVar.j(i) : svb.x0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        yoa yoaVar = this.f0;
        if (yoaVar == null || yoaVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().n4.A2.f()) {
            f10.v(fg6.G(eVar.getMessagesController().n4.A2.f(), "StoriesPinLimit", new Object[0]), h41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        odb odbVar = yoaVar.s;
        int i = odbVar.c;
        ArrayList arrayList2 = odbVar.g;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        boolean z3 = true;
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
        boolean z4 = arrayList3.size() > qh7.s1(i).n4.A2.f();
        if (!z4) {
            boolean z5 = arrayList2.size() != arrayList3.size();
            if (!z5) {
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList2.size()) {
                        break;
                    }
                    if (arrayList2.get(i2) != arrayList3.get(i2)) {
                        z5 = true;
                        break;
                    }
                    i2++;
                }
            }
            if (z5) {
                arrayList2.clear();
                arrayList2.addAll(arrayList3);
                odbVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = qh7.s1(i).j1(odbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new sg2((byte) 11));
            }
            z3 = z4;
        }
        if (z3) {
            f10.v(fg6.G(eVar.getMessagesController().n4.A2.f(), "StoriesPinLimit", new Object[0]), h41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            h41.b0(eVar).I(R.raw.ic_pin, ul.U2(fg6.G(arrayList.size(), "StoriesPinned", new Object[0])), fg6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            f10.v(fg6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), h41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final void f(View view) {
        jpa[] jpaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(jpaVarArr[0]), indexOfChild(jpaVarArr[1])) + 1, n0f.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final boolean f1(MotionEvent motionEvent, boolean z) {
        jpa jpaVar;
        lna lnaVar;
        int closestTab = getClosestTab();
        loa loaVar = this.L0;
        int i = -1;
        int i2 = loaVar.P.get(loaVar.n + (z ? 1 : -1), -1);
        pna pnaVar = this.c0;
        if (pnaVar != null) {
            if (x0(closestTab) || closestTab == 8) {
                sqc sqcVar = pnaVar.b;
                i = sqcVar.c0.get(sqcVar.G + (z ? 1 : -1), -1);
            } else if (x0(i2) || i2 == 8) {
                i = pnaVar.getCurrentAlbumId();
            }
            if (i == 0) {
                i2 = 8;
            } else if (i > 0) {
                i2 = y1(i).a;
            }
        }
        if (i2 >= 0) {
            if (this.q0 == null || r()) {
                this.r0 = X(0.0f);
                P1(0.0f);
            } else {
                setSearchItemVisibility(w0() ? 8 : 4);
                this.r0 = 0.0f;
            }
            if ((!this.Y0 || getSelectedTab() != 11) && (!q() || !this.F1 || (getClosestTab() != 8 && !x0(getClosestTab())))) {
                jpa[] jpaVarArr = this.n0;
                jpa jpaVar2 = jpaVarArr[0];
                if (jpaVar2 != null && jpaVar2.F == 13 && (lnaVar = this.a0) != null) {
                    xr0 xr0Var = lnaVar.n;
                    if (!z) {
                    }
                }
                jpa jpaVar3 = jpaVarArr[0];
                mna mnaVar = this.b0;
                if (jpaVar3 != null && jpaVar3.F == 14 && mnaVar != null) {
                    xr0 xr0Var2 = mnaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (jpaVar = jpaVarArr[0]) == null || jpaVar.F != 13) && ((mnaVar == null || !mnaVar.h()) && (pnaVar == null || !pnaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    loaVar.setEnabled(false);
                    jpa jpaVar4 = jpaVarArr[1];
                    jpaVar4.F = i2;
                    jpaVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        jpaVarArr[1].setTranslationX(jpaVarArr[0].getMeasuredWidth());
                    } else {
                        jpaVarArr[1].setTranslationX(-jpaVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) fg6.M0(2131746377, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new ro2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) fg6.M0(2131744408, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        k97 k97Var;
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
                if (num.intValue() > 0 && (k97Var = (k97) sparseArrayArr[i].get(num.intValue())) != null && (message = k97Var.k) != null && message.noforwards) {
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

    public SparseArray<k97> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        jpa jpaVar;
        jpa jpaVar2;
        odb odbVar;
        odb odbVar2;
        float f = 1.0f;
        jpa[] jpaVarArr = this.n0;
        if (jpaVarArr != null && (jpaVar = jpaVarArr[0]) != null && (jpaVar2 = jpaVarArr[1]) != null && jpaVar.w != null && jpaVar2.w != null) {
            int i = jpaVar.F;
            int i2 = jpaVar2.F;
            boolean z = x0(i) || i == 8;
            boolean z3 = x0(i2) || i2 == 8;
            if (z || z3) {
                float visibilityFactor = 1.0f - jpaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - jpaVarArr[1].w.getVisibilityFactor();
                lqa A1 = A1(jpaVarArr[0].F);
                if (i == 8 || (A1 != null && (odbVar2 = A1.s) != null && odbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                lqa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (odbVar = A12.s) == null || odbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return ul.T1(visibilityFactor, f, Math.abs(jpaVarArr[0].getTranslationX() / jpaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        jpa[] jpaVarArr = this.n0;
        jpa jpaVar = jpaVarArr[1];
        if (jpaVar != null && jpaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return jpaVarArr[1].F;
            }
            if (Math.abs(jpaVarArr[1].getTranslationX()) < jpaVarArr[1].getMeasuredWidth() / 2.0f) {
                return jpaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public ce9 getCurrentListView() {
        woa woaVar;
        jpa jpaVar = this.n0[0];
        int i = jpaVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (woaVar = this.W) == null) ? jpaVar.h : woaVar.a.A0;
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

    public t7 getSearchItem() {
        return this.q0;
    }

    public g99 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSectionContentAboveTop() {
        if (this.h2) {
            return Math.min(this.l2, this.j2);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        pna pnaVar = this.c0;
        if (pnaVar != null && currentTabId == 8) {
            int currentAlbumId = pnaVar.getCurrentAlbumId();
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
            jpa[] jpaVarArr = this.n0;
            if (i >= jpaVarArr.length) {
                return f;
            }
            jpa jpaVar = jpaVarArr[i];
            if (jpaVar != null) {
                f = ((1.0f - Math.abs(jpaVar.getTranslationX() / getWidth())) * jpaVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<swb> getThemeDescriptions() {
        ArrayList<swb> arrayList = new ArrayList<>();
        arrayList.add(new swb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.z6));
        int i = svb.z8;
        arrayList.add(new swb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new swb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new swb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = svb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new swb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (rwb) null, i2));
        arrayList.add(new swb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (rwb) null, svb.vi));
        loa loaVar = this.L0;
        arrayList.add(new swb(loaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.ui));
        arrayList.add(new swb(loaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.ti));
        arrayList.add(new swb(loaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.wi));
        hoa hoaVar = this.U0;
        if (hoaVar != null) {
            arrayList.add(new swb(hoaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rwb) null, svb.v7));
            arrayList.add(new swb(hoaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (rwb) null, svb.u7));
            arrayList.add(new swb(hoaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rwb) null, svb.y7));
            arrayList.add(new swb(hoaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (rwb) null, svb.A7));
        }
        final int i3 = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i3 >= jpaVarArr.length) {
                return arrayList;
            }
            rwb rwbVar = new rwb() { // from class: dna
                @Override // rwb
                public final void b() {
                    jpa[] jpaVarArr2 = oqa.this.n0;
                    int i4 = i3;
                    tna tnaVar = jpaVarArr2[i4].h;
                    if (tnaVar != null) {
                        int childCount = tnaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = jpaVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof tqa) {
                                tqa tqaVar = (tqa) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    tqaVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof c29) {
                                ((c29) childAt).A(0);
                            } else if (childAt instanceof ric) {
                                ((ric) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // rwb
                public final void a(float f) {
                }
            };
            arrayList.add(new swb(jpaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.s8));
            arrayList.add(new swb(jpaVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.i6));
            arrayList.add(new swb(jpaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
            int i4 = svb.h6;
            arrayList.add(new swb(jpaVarArr[i3].h, 0, new Class[]{kf6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rwb) null, i4));
            arrayList.add(new swb(jpaVarArr[i3].h, 0, new Class[]{ric.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, rwbVar, svb.n6));
            arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.O7));
            arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.P7));
            arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.Q7));
            arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.R7));
            arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.S7));
            arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.T7));
            arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rwbVar, svb.U7));
            int i5 = svb.i7;
            arrayList.add(new swb(jpaVarArr[i3].h, TLObject.FLAG_13, new Class[]{hma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i5));
            int i6 = svb.k7;
            arrayList.add(new swb(jpaVarArr[i3].h, TLObject.FLAG_14, new Class[]{hma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i6));
            arrayList.add(new swb(jpaVarArr[i3].h, 8, new Class[]{hma.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (rwb) null, svb.oj));
            arrayList.add(new swb(jpaVarArr[i3].h, 0, new Class[]{kf6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rwb) null, i4));
            arrayList.add(new swb(jpaVarArr[i3].h, TLObject.FLAG_13, new Class[]{cma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i5));
            arrayList.add(new swb(jpaVarArr[i3].h, TLObject.FLAG_14, new Class[]{cma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i6));
            arrayList.add(new swb(jpaVarArr[i3].h, TLObject.FLAG_13, new Class[]{kma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i5));
            arrayList.add(new swb(jpaVarArr[i3].h, TLObject.FLAG_14, new Class[]{kma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i6));
            arrayList.add(new swb(jpaVarArr[i3].h, TLObject.FLAG_13, new Class[]{tqa.class}, (Paint) null, (Drawable[]) null, rwbVar, i5));
            arrayList.add(new swb(jpaVarArr[i3].h, TLObject.FLAG_14, new Class[]{tqa.class}, (Paint) null, (Drawable[]) null, rwbVar, i6));
            arrayList.add(new swb(jpaVarArr[i3].h, 0, new Class[]{xy2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (rwb) null, svb.Ai));
            arrayList.add(new swb(jpaVarArr[i3].h, TLObject.FLAG_13, new Class[]{xy2.class}, (Paint) null, (Drawable[]) null, rwbVar, i5));
            arrayList.add(new swb(jpaVarArr[i3].h, TLObject.FLAG_14, new Class[]{xy2.class}, (Paint) null, (Drawable[]) null, rwbVar, i6));
            arrayList.add(new swb(jpaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (rwb) null, svb.b7));
            arrayList.add(new swb(jpaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G6));
            arrayList.add(new swb(jpaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.y6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(mpa mpaVar, e eVar, long j, int i) {
        String p = j > 0 ? ijc.p(qh7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : se2.K(qh7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        ez6.u(sb, qh7.s1(eVar.getCurrentAccount()).P2, "/", p, "/a/");
        sb.append(i);
        mpaVar.X(R.drawable.media_share, new et9(this, sb.toString(), eVar, (byte) 20), fg6.M0(2131744387, null), false, true);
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

    public final void h1(ie9 ie9Var) {
        if (ie9Var instanceof iqa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (ie9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        xpa xpaVar = this.Q;
        if (ie9Var == xpaVar) {
            xpaVar.r = null;
        }
    }

    public final void i(mpa mpaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = mpaVar.X(R.drawable.msg_zoomin, new Runnable(this) { // from class: wma
            public final /* synthetic */ oqa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                oqa oqaVar = this.b;
                switch (b2) {
                    case 0:
                        oqaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        oqaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, fg6.M0(2131748394, null), false, false);
        final byte b2 = 1;
        viewArr[1] = mpaVar.X(R.drawable.msg_zoomout, new Runnable(this) { // from class: wma
            public final /* synthetic */ oqa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                oqa oqaVar = this.b;
                switch (b22) {
                    case 0:
                        oqaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        oqaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, fg6.M0(2131748393, null), false, false);
        View view = viewArr[0];
        if (view != null) {
            view.setEnabled(t());
            viewArr[0].setAlpha(t() ? 1.0f : 0.5f);
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            view2.setEnabled(u());
            viewArr[1].setAlpha(u() ? 1.0f : 0.5f);
        }
    }

    public final boolean i0() {
        ArrayList arrayList;
        mna mnaVar = this.b0;
        if (mnaVar != null && mnaVar.h()) {
            return mnaVar.g();
        }
        pna pnaVar = this.c0;
        if (pnaVar == null || !pnaVar.f) {
            return false;
        }
        if (pnaVar.a()) {
            return true;
        }
        lqa reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.N1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void i1() {
        int i;
        int i2 = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i2 >= jpaVarArr.length) {
                return;
            }
            tna tnaVar = jpaVarArr[i2].h;
            if (tnaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < tnaVar.getChildCount(); i5++) {
                    View childAt = tnaVar.getChildAt(i5);
                    if (childAt instanceof sqa) {
                        sqa sqaVar = (sqa) childAt;
                        int messageId = sqaVar.getMessageId();
                        i4 = sqaVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof hma) {
                        hma hmaVar = (hma) childAt;
                        int f1 = hmaVar.getMessage().f1();
                        i4 = hmaVar.getTop();
                        i3 = f1;
                    }
                    if (childAt instanceof cma) {
                        cma cmaVar = (cma) childAt;
                        i3 = cmaVar.getMessage().f1();
                        i4 = cmaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = jpaVarArr[i2].F;
                    int i7 = -1;
                    if (m0(i6)) {
                        lqa A1 = A1(i6);
                        if (A1 != null && A1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= A1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((k97) A1.s.i.get(i8)).f1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        dqa[] dqaVarArr = this.w1;
                        if (i6 < dqaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= dqaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((k97) dqaVarArr[i6].a.get(i9)).f1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = dqaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((l96) tnaVar.getLayoutManager()).g1(i, (-jpaVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            jpa jpaVar = jpaVarArr[i2];
                            jpaVar.r.g1(i, (-jpaVar.h.getPaddingTop()) + i4);
                        }
                    }
                }
            }
            i2++;
        }
    }

    public final void j(tna tnaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = tnaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = tnaVar.getChildAt(i2);
            if (childAt instanceof wn4) {
                view = childAt;
            }
        }
        if (view != null) {
            tnaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new qoa(this, tnaVar, sparseBooleanArray, (wn4) view, i));
    }

    public final void j0() {
        ul.r(this.P0);
        km1 km1Var = this.N0;
        if (km1Var.getTag() == null) {
            return;
        }
        km1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(km1Var, (Property<km1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(km1Var, (Property<km1, Float>) View.TRANSLATION_Y, (-ul.M(48.0f)) + this.R0));
        this.O0.setInterpolator(n63.g);
        this.O0.addListener(new ooa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        loa loaVar;
        if (this.R1 || (loaVar = this.L0) == null) {
            return;
        }
        loaVar.g(null, i, loaVar.Q.get(i));
    }

    @Override // oh3
    public final void k(sh3 sh3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(sh3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        dkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = sh3Var.getDialogId();
        deb a = deb.a((ce9) sh3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? ul.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    public final void k1(float f, int i) {
        loa loaVar = this.L0;
        if (loaVar != null) {
            loaVar.i(f, x0(i) ? 8 : i);
        }
        pna pnaVar = this.c0;
        if (pnaVar != null) {
            sqc sqcVar = pnaVar.b;
            if (x0(i)) {
                sqcVar.g(f, x1(i));
            } else if (i == 8) {
                sqcVar.g(f, 0);
            }
        }
    }

    @Override // oh3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof aj5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i >= jpaVarArr.length) {
                if (this.G == 0) {
                    bpa bpaVar = this.d0;
                    bpaVar.d = chatFull;
                    bpaVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < jpaVarArr.length; i2++) {
                    jpa jpaVar = jpaVarArr[i2];
                    if (jpaVar.F == 7 && jpaVar.h.getAdapter() != null) {
                        ul.r2(jpaVarArr[i2].h);
                    }
                }
                return;
            }
            jpa jpaVar2 = jpaVarArr[i];
            if (jpaVar2.F == 7 && jpaVar2.h.getAdapter() != null && jpaVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void m(boolean z) {
        g99 g99Var = this.v0;
        if (g99Var == null || this.b2 == z) {
            return;
        }
        this.b2 = z;
        if (z || g99Var.getAnimatedDrawable().b0 >= 20) {
            g99Var.getAnimatedDrawable().L(this.b2 ? 50 : 100);
        } else {
            g99Var.getAnimatedDrawable().L(0);
        }
        g99Var.getAnimatedDrawable().start();
    }

    public final void m1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        mna mnaVar = this.b0;
        if (mnaVar != null) {
            if (mnaVar.N != i2 || mnaVar.O != i3) {
                mnaVar.N = i2;
                mnaVar.O = i3;
                mnaVar.setClipChildren(i2 == 0 && i3 == 0);
                mnaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                mnaVar.q();
            }
            K1();
        }
        for (jpa jpaVar : this.n0) {
            if (jpaVar != null) {
                jpaVar.setClipChildren(false);
                M1(jpaVar);
                setPageOverscan(jpaVar.h);
                setPageOverscan(jpaVar.n);
                int paddingTop = jpaVar.h.getPaddingTop();
                tna tnaVar = jpaVar.h;
                int paddingLeft = tnaVar.getPaddingLeft();
                tna tnaVar2 = jpaVar.h;
                int V = V(jpaVar.F);
                tnaVar2.i3 = V;
                int paddingRight = jpaVar.h.getPaddingRight();
                tna tnaVar3 = jpaVar.h;
                int U = U(w0());
                tnaVar3.j3 = U;
                tnaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - jpaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    ul.K(jpaVar.h, new rma(jpaVar, paddingTop2, b));
                }
                jpaVar.w.setPadding(0, i, 0, i4);
                woa woaVar = this.W;
                if (woaVar != null && woaVar.getParent() == jpaVar) {
                    o1(ul.M(56.0f) + i, woaVar);
                }
                lna lnaVar = this.a0;
                if (lnaVar != null && lnaVar.getParent() == jpaVar) {
                    o1(i, lnaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        jpa R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.G0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            ipa ipaVar = R.n;
            if (m0) {
                ipaVar.setAdapter(B1(this.s1));
            } else {
                ipaVar.setAdapter(this.L);
            }
            ipa ipaVar2 = R.n;
            int paddingLeft = ipaVar2.getPaddingLeft();
            ipa ipaVar3 = R.n;
            int V = V(R.F);
            ipaVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            ipa ipaVar4 = R.n;
            int U = U(w0());
            ipaVar4.j3 = U;
            ipaVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.c0();
            int i3 = 0;
            while (true) {
                jpa[] jpaVarArr = this.n0;
                if (i3 >= jpaVarArr.length) {
                    break;
                }
                jpa jpaVar = jpaVarArr[i3];
                if (jpaVar != null && ((i2 = jpaVar.F) == 0 || m0(i2))) {
                    ul.X3(jpaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new koa(this, R, b));
            ofFloat.addListener(new px0(this, m0(R.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(n63.f);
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
        ata ataVar = this.I;
        if (ataVar != null) {
            ataVar.Z(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        return j > 0 && (X1 = qh7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i >= jpaVarArr.length) {
                return;
            }
            tna tnaVar = jpaVarArr[i].h;
            if (tnaVar != null) {
                tnaVar.getViewTreeObserver().addOnPreDrawListener(new roa(this, i, b));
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
        oqa oqaVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        dpa dpaVar = this.G1;
        int height = dpaVar.d() != null ? dpaVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt == null || childAt.getVisibility() == 8) {
                oqaVar = this;
                i3 = i;
            } else if (childAt instanceof jpa) {
                oqaVar = this;
                i3 = i;
                oqaVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                tna tnaVar = ((jpa) childAt).h;
                tnaVar.setPadding(0, tnaVar.g3, 0, tnaVar.h3);
            } else {
                oqaVar = this;
                i3 = i;
                i4 = i2;
                oqaVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = oqaVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = oqaVar;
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
                    uk5 uk5Var = this.H1;
                    if (uk5Var != null) {
                        uk5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= ul.M(90.0f) + this.i2) {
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
                    jpa[] jpaVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!f1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            jpaVarArr[0].setTranslationX(0.0f);
                            jpaVarArr[1].setTranslationX(this.k1 ? jpaVarArr[0].getMeasuredWidth() : -jpaVarArr[0].getMeasuredWidth());
                            k1(0.0f, jpaVarArr[1].F);
                            X0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= ul.b1(true, 0.3f) && Math.abs(x) > abs) {
                            f1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        jpaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            jpaVarArr[1].setTranslationX(jpaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            jpaVarArr[1].setTranslationX(x - jpaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / jpaVarArr[0].getMeasuredWidth();
                        if (r()) {
                            this.r0 = X(abs2);
                            P1(abs2);
                            float W = W(abs2);
                            this.s0 = W;
                            this.u0.setVisibility((W == 0.0f || !r() || n0()) ? 4 : 0);
                        } else {
                            this.r0 = 0.0f;
                        }
                        L1(false);
                        k1(abs2, jpaVarArr[1].F);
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
        int i = this.i2;
        int i2 = this.u2;
        o1((ul.M(6.666f) + i) - B2, this.S0);
        int i3 = i + i2;
        o1(i3, this.L0);
        o1(i3, this.E0);
        o1(ul.M(52.0f) + i + i2, this.N0);
        o1(ul.M(4.0f) + i + i2, this.M0);
        o1(ul.M(48.0f) + i + i2, this.c0);
        if (this.q2 != i2) {
            this.q2 = i2;
            Runnable runnable = this.p2;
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
        return se2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
    }

    public void p1(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            U0();
            ata ataVar = this.I;
            if (ataVar != null) {
                if (z) {
                    R1();
                    ataVar.g0();
                } else {
                    ataVar.L();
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
            this.T1.addListener(new m8a((byte) 2, this, z));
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
            TLRPC.User X1 = qh7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            jpa[] jpaVarArr = this.n0;
            if (i >= jpaVarArr.length) {
                return false;
            }
            jpa jpaVar = jpaVarArr[i];
            if (jpaVar != null) {
                tna tnaVar = jpaVar.h;
                if (tnaVar != null && tnaVar.e0()) {
                    return true;
                }
                ipa ipaVar = jpaVarArr[i].n;
                if (ipaVar != null && ipaVar.e0()) {
                    return true;
                }
            }
            i++;
        }
    }

    public boolean r() {
        return !(this instanceof aj5);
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
        jpa R;
        opa opaVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && m0(i) && Y(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        dqa[] dqaVarArr = this.w1;
        if (z && (R = R(0)) != null) {
            ArrayList arrayList = dqaVarArr[0].e;
            int K0 = R.x.K0();
            if (K0 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        opaVar = null;
                        break;
                    } else {
                        if (K0 <= ((opa) arrayList.get(i3)).b) {
                            opaVar = (opa) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
                if (opaVar == null) {
                    opaVar = (opa) f10.g(1, arrayList);
                }
                if (opaVar != null) {
                    i2 = opaVar.c;
                    byte b = 9;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    p91 p91Var = new p91(dqaVarArr[0].q, i2, bundle);
                    p91Var.N = new he9(this, b);
                    this.y1.presentFragment(p91Var);
                }
            }
        }
        i2 = 0;
        byte b2 = 9;
        if (i != 9) {
        }
        p91 p91Var2 = new p91(dqaVarArr[0].q, i2, bundle);
        p91Var2.N = new he9(this, b2);
        this.y1.presentFragment(p91Var2);
    }

    public final boolean s0() {
        mna mnaVar = this.b0;
        if (mnaVar != null && mnaVar.h()) {
            return true;
        }
        pna pnaVar = this.c0;
        return pnaVar != null && pnaVar.f;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        pna pnaVar = this.c0;
        if (x1 != i) {
            if (pnaVar != null) {
                pnaVar.b.e(i, pnaVar.d.i(i));
                return;
            }
            return;
        }
        pnaVar.setReorderingAlbums(true);
        nqa y1 = y1(i);
        mqa mqaVar = y1.c;
        jpa R = R(y1.a);
        if (R == null) {
            return;
        }
        tna tnaVar = R.h;
        for (int i2 = 0; i2 < tnaVar.getChildCount(); i2++) {
            View childAt = tnaVar.getChildAt(i2);
            if (childAt instanceof sqa) {
                ((sqa) childAt).l(true, true);
            }
        }
        if (mqaVar != null) {
            if (!mqaVar.y) {
                mqaVar.y = true;
            }
            this.N1 = mqaVar.P();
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
                    dqa[] dqaVarArr = this.w1;
                    if (i >= dqaVarArr.length) {
                        break;
                    }
                    if (dqaVarArr[i].b[1].size() == 0) {
                        dqa dqaVar = dqaVarArr[i];
                        dqaVar.j[1] = this.g1.migrated_from_max_id;
                        dqaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        loa loaVar = this.L0;
        if (loaVar != null) {
            loaVar.setInitialTabId(n0() ? 9 : 8);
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

    public void setForwardRestrictedHint(uk5 uk5Var) {
        this.H1 = uk5Var;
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
        this.p2 = runnable;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.Q1 = i2;
        int i5 = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i5 >= jpaVarArr.length) {
                break;
            }
            jpaVarArr[i5].setTranslationY(this.Q1);
            i5++;
        }
        am3 am3Var = this.S0;
        if (am3Var == null) {
            hoa hoaVar = this.U0;
            if (hoaVar != null) {
                hoaVar.setTranslationY(ul.M(48.0f) + i2);
            }
        } else if (am3Var != null) {
            am3Var.setTranslationY(this.Q1);
        }
        this.R0 = i2;
        km1 km1Var = this.N0;
        km1Var.setTranslationY((km1Var.getTag() == null ? -ul.M(48.0f) : 0) + this.R0);
    }

    public void setPagesBackground(npa npaVar) {
        this.e2 = npaVar;
        for (jpa jpaVar : this.n0) {
            if (jpaVar != null) {
                M1(jpaVar);
                jpaVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(t25 t25Var) {
        this.m2 = t25Var;
        mna mnaVar = this.b0;
        if (mnaVar != null) {
            mnaVar.setGlassEngine(t25Var);
        }
        for (jpa jpaVar : this.n0) {
            if (jpaVar != null) {
                jpaVar.h.setCaptureSectionsDecoratorAllowed(true);
                t25Var.b(jpaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            jpa[] jpaVarArr = this.n0;
            if (jpaVarArr != null) {
                for (jpa jpaVar : jpaVarArr) {
                    if (jpaVar != null) {
                        tna tnaVar = jpaVar.h;
                        int paddingLeft = tnaVar.getPaddingLeft();
                        tna tnaVar2 = jpaVar.h;
                        int i2 = tnaVar2.g3;
                        int paddingRight = tnaVar2.getPaddingRight();
                        tna tnaVar3 = jpaVar.h;
                        int U = U(w0());
                        tnaVar3.j3 = U;
                        tnaVar.setPadding(paddingLeft, i2, paddingRight, U);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.l2 != i) {
            this.l2 = i;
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
            jpa[] jpaVarArr = this.n0;
            if (i >= jpaVarArr.length) {
                return;
            }
            I1(jpaVarArr[i], true);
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
        int M;
        this.S1 = i;
        int i2 = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i2 >= jpaVarArr.length) {
                break;
            }
            foa foaVar = jpaVarArr[i2].w;
            int measuredHeight = getMeasuredHeight();
            jpa jpaVar = jpaVarArr[i2];
            foa foaVar2 = jpaVar.w;
            int i3 = jpaVar.F;
            boolean z = i3 == 8 || x0(i3);
            int M2 = ul.M(12.0f) + ul.M(48.0f) + this.i2 + (z ? ul.M(42.0f) : 0);
            if (foaVar2.a.getMeasuredHeight() > 0) {
                M = foaVar2.a.getMeasuredHeight();
            } else {
                M = ul.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, ul.M(30.0f) + (((M2 << 1) + M) - (foaVar2.getPaddingTop() - foaVar2.getPaddingBottom()))))) / 2.0f;
            foaVar.setTranslationY(f);
            jpaVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        lna lnaVar = this.a0;
        if (lnaVar != null) {
            lnaVar.setVisibleHeight(i);
        }
        mna mnaVar = this.b0;
        if (mnaVar != null) {
            mnaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        jpa jpaVar;
        jpa[] jpaVarArr = this.n0;
        if (jpaVarArr != null && (jpaVar = jpaVarArr[0]) != null) {
            boolean m0 = m0(jpaVar.F);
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
        jpa[] jpaVarArr;
        jpa jpaVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            jpaVarArr = this.n0;
            if (i >= jpaVarArr.length) {
                jpaVar = null;
                break;
            }
            int i2 = jpaVarArr[i].F;
            if (i2 == 0 || m0(i2)) {
                break;
            } else {
                i++;
            }
        }
        jpaVar = jpaVarArr[i];
        if (jpaVar != null) {
            int i3 = jpaVar.F;
            this.s1 = i3;
            boolean m0 = m0(i3);
            int[] iArr = this.p1;
            int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
            this.t1 = T;
            if (T != iArr[m0 ? 1 : 0]) {
                if (this.n1 && m0(this.s1)) {
                    return;
                }
                jpaVar.n.setVisibility(0);
                boolean m02 = m0(this.s1);
                ipa ipaVar = jpaVar.n;
                if (m02) {
                    ipaVar.setAdapter(B1(this.s1));
                } else {
                    ipaVar.setAdapter(this.L);
                }
                ipa ipaVar2 = jpaVar.n;
                ipaVar2.setPadding(ipaVar2.getPaddingLeft(), V(this.s1), jpaVar.n.getPaddingRight(), U(w0()));
                jpaVar.r.x1(T);
                jpaVar.n.c0();
                jpaVar.r.O = new joa(this, jpaVar, objArr == true ? 1 : 0);
                ul.X3(jpaVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (jpa jpaVar2 : jpaVarArr) {
                    if (jpaVar2.F == this.s1) {
                        jpaVar2.r.g1(this.s, this.w - jpaVar2.n.getPaddingTop());
                    }
                }
            }
        }
    }

    public final boolean u() {
        jpa jpaVar;
        jpa[] jpaVarArr = this.n0;
        if (jpaVarArr != null && (jpaVar = jpaVarArr[0]) != null && (!this.n1 || !m0(jpaVar.F))) {
            boolean m0 = m0(jpaVarArr[0].F);
            int i = this.p1[m0 ? 1 : 0];
            if (i != T(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public boolean u0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void u1() {
        int i = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i >= jpaVarArr.length) {
                return;
            }
            int childCount = jpaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = jpaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof xy2) {
                    ImageReceiver photoImage = ((xy2) childAt).getPhotoImage();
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

    @Override // kvb
    public final void updateColors() {
        try {
            this.J1.a(e0(svb.d6));
            je0 je0Var = this.G0;
            if (je0Var != null) {
                je0Var.a(e0(svb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(svb.y8));
            }
            G1();
            invalidate();
            for (jpa jpaVar : this.n0) {
                if (jpaVar != null && jpaVar.M) {
                    jpaVar.invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        nqa y1 = y1(x1(getClosestTab()));
        mqa mqaVar = y1.c;
        if (mqaVar != null && mqaVar.s != null) {
            ArrayList P = mqaVar.P();
            ArrayList arrayList = this.N1;
            boolean z3 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.N1 == null || z3) {
                    mqaVar.s.C(P, true);
                }
            } else if (z3) {
                mqaVar.s.C(this.N1, false);
                mqaVar.f();
            }
        }
        this.N1 = null;
        pna pnaVar = this.c0;
        if (z) {
            pnaVar.setReorderingAlbums(false);
        } else {
            pnaVar.d(false, false);
        }
        jpa R = R(y1.a);
        if (R != null) {
            tna tnaVar = R.h;
            for (int i = 0; i < tnaVar.getChildCount(); i++) {
                View childAt = tnaVar.getChildAt(i);
                if (childAt instanceof sqa) {
                    ((sqa) childAt).l(false, true);
                }
            }
        }
        if (mqaVar == null || !mqaVar.y) {
            return;
        }
        mqaVar.y = false;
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
                jpa[] jpaVarArr = this.n0;
                float x = jpaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) jpaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new dba(this, (byte) 5));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z3) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jpaVarArr[0], (Property<jpa, Float>) property, 0.0f), ObjectAnimator.ofFloat(jpaVarArr[1], (Property<jpa, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jpaVarArr[0], (Property<jpa, Float>) property, 0.0f), ObjectAnimator.ofFloat(jpaVarArr[1], (Property<jpa, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = jpaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z4) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jpaVarArr[0], (Property<jpa, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(jpaVarArr[1], (Property<jpa, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jpaVarArr[0], (Property<jpa, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(jpaVarArr[1], (Property<jpa, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(z2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (ul.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(yt7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new ooa(this, b));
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
        lna lnaVar;
        woa woaVar;
        mna mnaVar;
        jpa[] jpaVarArr = this.n0;
        int length = jpaVarArr.length;
        for (int i = 0; i < length; i++) {
            jpa jpaVar = jpaVarArr[i];
            if (jpaVar != null && jpaVar.getVisibility() == 0) {
                if (jpaVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (wqc.c(jpaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        jpaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (jpaVar.F == 14 && (mnaVar = this.b0) != null && mnaVar.getParent() == jpaVar) {
                    for (View view : mnaVar.h.getViewPages()) {
                        if ((view instanceof b19) && view.getVisibility() == 0) {
                            ya yaVar = ((b19) view).f;
                            yl0.a(yaVar, canvas, rectF, yaVar, viewGroup);
                        }
                    }
                } else {
                    ce9 currentListView = (jpaVar.F == 12 && (woaVar = this.W) != null && woaVar.getParent() == jpaVar) ? woaVar.a.A0 : (jpaVar.F == 13 && (lnaVar = this.a0) != null && lnaVar.getParent() == jpaVar) ? lnaVar.getCurrentListView() : jpaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        yl0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        nqa z1 = z1(i);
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
        oqa oqaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        jpa R = R(0);
        byte b2 = 6;
        if (R != null && R.getMeasuredHeight() > 0 && R.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(R.getMeasuredWidth(), R.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                if4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                R.h.draw(new Canvas(bitmap2));
                View view = new View(R.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                R.addView(view);
                oqaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new g22(oqaVar, view, R, bitmap2, (byte) 5)).start();
                R.h.setAlpha(0.0f);
                R.h.animate().alpha(1.0f).setUpdateListener(new dba(R, b2)).setDuration(200L).start();
                gqa gqaVar = oqaVar.x1;
                int[] iArr = gqaVar.c;
                arrayList = gqaVar.n[0].a;
                dqa[] dqaVarArr = oqaVar.w1;
                dqa dqaVar = dqaVarArr[0];
                int[] iArr2 = dqaVar.f;
                iArr2[1] = 0;
                b = dqaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                dqaVar.h = false;
                long j = oqaVar.m1;
                oqaVar.z0(0, !ai3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                oqaVar.K0(false);
                oqaVar.G1.W();
                boolean B = ai3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    k97 k97Var = (k97) arrayList.get(i);
                    dqa dqaVar2 = dqaVarArr[0];
                    byte b3 = dqaVar2.q;
                    if (b3 == 0) {
                        dqaVar2.a(k97Var, 0, false, B);
                    } else if (b3 == 1) {
                        if (k97.S3(k97Var.k)) {
                            dqaVarArr[0].a(k97Var, 0, false, B);
                        }
                    } else if (!k97.S3(k97Var.k)) {
                        dqaVarArr[0].a(k97Var, 0, false, B);
                    }
                }
            }
        }
        oqaVar = this;
        gqa gqaVar2 = oqaVar.x1;
        int[] iArr3 = gqaVar2.c;
        arrayList = gqaVar2.n[0].a;
        dqa[] dqaVarArr2 = oqaVar.w1;
        dqa dqaVar3 = dqaVarArr2[0];
        int[] iArr22 = dqaVar3.f;
        iArr22[1] = 0;
        b = dqaVar3.q;
        if (b != 0) {
        }
        dqaVar3.h = false;
        long j2 = oqaVar.m1;
        oqaVar.z0(0, !ai3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        oqaVar.K0(false);
        oqaVar.G1.W();
        boolean B3 = ai3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final boolean y0() {
        if (q() && ((getClosestTab() == 8 || getClosestTab() == 13 || x0(getClosestTab())) && this.F1)) {
            return false;
        }
        mna mnaVar = this.b0;
        if (mnaVar != null && mnaVar.h()) {
            return false;
        }
        pna pnaVar = this.c0;
        return ((pnaVar != null && pnaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final nqa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        nqa nqaVar = (nqa) hashMap.get(valueOf);
        if (nqaVar != null) {
            return nqaVar;
        }
        nqa nqaVar2 = new nqa(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), nqaVar2);
        this.s2.put(Integer.valueOf(nqaVar2.a), Integer.valueOf(i));
        return nqaVar2;
    }

    public final void z() {
        loa loaVar = this.L0;
        if (loaVar.d(loaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = loaVar.getFirstTabId();
        loaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        E1(false);
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        dqa[] dqaVarArr = this.w1;
        dqaVarArr[i].a.clear();
        dqaVarArr[i].b[0].clear();
        dqaVarArr[i].b[1].clear();
        dqa dqaVar = dqaVarArr[i];
        dqaVar.j[0] = i2;
        dqaVar.i[0] = false;
        dqaVar.l = false;
        dqaVar.m = i3;
        dqaVar.n = (dqaVar.e() - i3) - 1;
        dqa dqaVar2 = dqaVarArr[i];
        if (dqaVar2.n < 0) {
            dqaVar2.n = 0;
        }
        dqaVar2.k = i2;
        dqaVar2.o = true;
        dqaVar2.g = false;
        dqaVar2.p++;
        jpa R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            jpa[] jpaVarArr = this.n0;
            if (i4 >= jpaVarArr.length) {
                return;
            }
            jpa jpaVar = jpaVarArr[i4];
            if (jpaVar.F == i) {
                jpaVar.x.g1(Math.min(dqaVarArr[i].e() - 1, dqaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final nqa z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (nqa) this.r2.get(num);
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

    @Override // oh3
    public final void o(sh3 sh3Var) {
    }

    @Override // oh3
    public final void s() {
    }

    @Override // oh3
    public final void v(sh3 sh3Var) {
    }

    @Override // oh3
    public final void w(sh3 sh3Var) {
    }
}
