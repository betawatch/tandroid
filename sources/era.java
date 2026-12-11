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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class era extends FrameLayout implements bwb, nu7, th3, se9 {
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final ao4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final oe0 G0;
    public final spa G1;
    public final a H;
    public final ArrayList H0;
    public xl5 H1;
    public final qta I;
    public final ArrayList I0;
    public final ewb I1;
    public final xta J;
    public final ArrayList J0;
    public final s45 J1;
    public final jpa K;
    public final ArrayList K0;
    public final k7d K1;
    public final yqa L;
    public final zoa L0;
    public boolean L1;
    public final sqa M;
    public final woa M0;
    public final po M1;
    public final rqa N;
    public final mm1 N0;
    public ArrayList N1;
    public final rqa O;
    public AnimatorSet O0;
    public hz8 O1;
    public final rqa P;
    public final cna P0;
    public final tta P1;
    public final nqa Q;
    public final ArrayList Q0;
    public int Q1;
    public final tpa R;
    public float R0;
    public boolean R1;
    public final rpa S;
    public final dm3 S0;
    public int S1;
    public final ppa T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final pqa U;
    public final voa U0;
    public final SparseArray U1;
    public final qqa V;
    public final int V0;
    public long V1;
    public final kpa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final gpa Y1;
    public sc9 Z0;
    public feb Z1;
    public boolean a;
    public final zna a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final aoa b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final doa c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final qpa d0;
    public int d1;
    public int d2;
    public int e;
    public final a06 e0;
    public boolean e1;
    public dqa e2;
    public int f;
    public final mpa f0;
    public long f1;
    public tm0 f2;
    public final bra g0;
    public TLRPC.ChatFull g1;
    public my8 g2;
    public float h;
    public final yna h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final bra i0;
    public AnimatorSet i1;
    public int i2;
    public final aqa j0;
    public boolean j1;
    public int j2;
    public final aqa k0;
    public boolean k1;
    public int k2;
    public final aqa l0;
    public boolean l1;
    public int l2;
    public final wpa m0;
    public final long m1;
    public y35 m2;
    public float n;
    public final ypa[] n0;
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
    public final joa u1;
    public int u2;
    public final ca9 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final tqa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final wqa x1;
    public int x2;
    public final Rect y;
    public final t7 y0;
    public final e y1;
    public final t7 z0;
    public int z1;
    public static final int[] y2 = {0, 1, 2, 4};
    public static final hi3 z2 = new hi3((byte) 3);
    public static final int A2 = am.M(7.0f);
    public static final int B2 = am.M(7.0f) + am.M(14.0f);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0898  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0a92  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0a9b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0b83 A[EDGE_INSN: B:184:0x0b83->B:185:0x0b83 BREAK  A[LOOP:3: B:155:0x0893->B:181:0x0a9b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0b87  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0bf5  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0c18  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0daa  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0d9a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02a6 A[EDGE_INSN: B:48:0x02a6->B:49:0x02a6 BREAK  A[LOOP:0: B:30:0x024d->B:43:0x02a3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03b3 A[LOOP:2: B:75:0x03b1->B:76:0x03b3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03d5  */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public era(Context context, long j, wqa wqaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, spa spaVar, int i4, ewb ewbVar, tm0 tm0Var) {
        super(context);
        int i5;
        TLRPC.ProfileTab profileTab;
        long j2;
        int i6;
        tqa[] tqaVarArr;
        int i7;
        woa woaVar;
        int i8;
        int i9;
        pqa pqaVar;
        float f;
        float f2;
        ewb ewbVar2;
        xta xtaVar;
        t7 t7Var;
        boolean o0;
        qta qtaVar;
        ewb ewbVar3;
        tm0 tm0Var2;
        int i10;
        int i11;
        int i12;
        ypa[] ypaVarArr;
        View view;
        ?? r9;
        era eraVar;
        doa doaVar;
        boolean z;
        int i13;
        int i14;
        foa foaVar;
        ypa ypaVar;
        foa foaVar2;
        t7 a;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        TL_bots.BotInfo botInfo;
        era eraVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        eraVar2.y = new Rect();
        eraVar2.n0 = new ypa[2];
        eraVar2.H0 = new ArrayList(10);
        eraVar2.I0 = new ArrayList(10);
        eraVar2.J0 = new ArrayList(10);
        eraVar2.K0 = new ArrayList(10);
        eraVar2.P0 = new cna(eraVar2, (byte) 0);
        eraVar2.Q0 = new ArrayList();
        eraVar2.W0 = new Paint();
        eraVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        eraVar2.n1 = false;
        eraVar2.o1 = false;
        eraVar2.p1 = new int[]{3, 3};
        eraVar2.u1 = new joa(eraVar2);
        eraVar2.v1 = -5.0f;
        eraVar2.w1 = new tqa[9];
        eraVar2.M1 = new po((byte) 0);
        eraVar2.U1 = new SparseArray();
        eraVar2.X1 = -1;
        eraVar2.Y1 = new gpa(eraVar2);
        eraVar2.a2 = 0.0f;
        eraVar2.l2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        eraVar2.o2 = new RectF();
        eraVar2.q2 = -1;
        eraVar2.r2 = new HashMap();
        eraVar2.s2 = new HashMap();
        eraVar2.v2 = true;
        s45 s45Var = new s45();
        eraVar2.J1 = s45Var;
        s45Var.a(eraVar2.e0(jwb.d6));
        tm0 tm0Var3 = tm0Var == null ? new tm0(s45Var, s45Var, s45Var) : tm0Var;
        eraVar2.F = i4;
        eraVar2.I1 = ewbVar;
        ao4 ao4Var = new ao4(context, ewbVar);
        eraVar2.E = ao4Var;
        ao4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        eraVar2.x1 = wqaVar;
        eraVar2.G1 = spaVar;
        int[] iArr = wqaVar.c;
        long j3 = wqaVar.s;
        eraVar2.G = j3;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j3 == 0 ? i : 0, iArr[7], iArr[8]};
        eraVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            if (chatFull2 == null) {
                i5 = 1;
                profileTab = null;
                if (i2 != 14 || i2 == 10 || i2 == 11 || i2 == 6) {
                    eraVar2.b1 = i2;
                } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    eraVar2.b1 = 13;
                } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                    eraVar2.b1 = 8;
                } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || eraVar2.w0()))) {
                    eraVar2.b1 = 8;
                } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
                    if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                        int i20 = iArr2[i5];
                        i15 = -1;
                        if (i20 == -1 || i20 > 0) {
                            eraVar2.b1 = i5;
                        }
                    } else {
                        i15 = -1;
                    }
                    if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i19 = iArr2[5]) == i15 || i19 > 0)) {
                        eraVar2.b1 = 5;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i18 = iArr2[3]) == i15 || i18 > 0)) {
                        eraVar2.b1 = 3;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i17 = iArr2[4]) == i15 || i17 > 0)) {
                        eraVar2.b1 = 4;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i16 = iArr2[2]) == i15 || i16 > 0)) {
                        eraVar2.b1 = 2;
                    } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || eraVar2.w0())) {
                        eraVar2.b1 = eraVar2.getInitialTab();
                    } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                        int i21 = -1;
                        if (i2 == -1 || j3 != 0) {
                            int i22 = 0;
                            while (true) {
                                int[] iArr3 = eraVar2.a1;
                                if (i22 >= iArr3.length) {
                                    break;
                                }
                                int i23 = iArr3[i22];
                                if (i23 == i21 || i23 > 0) {
                                    break;
                                }
                                i22++;
                                i21 = -1;
                            }
                            eraVar2.b1 = i22;
                        } else {
                            eraVar2.b1 = i2;
                        }
                    } else {
                        eraVar2.b1 = 14;
                    }
                } else {
                    eraVar2.b1 = 14;
                }
                eraVar2.X0(i2);
                eraVar2.g1 = chatFull2;
                eraVar2.h1 = userFull;
                if (chatFull2 != null) {
                    eraVar2.f1 = -chatFull2.migrated_from_chat_id;
                }
                j2 = j;
                eraVar2.m1 = j2;
                i6 = 0;
                while (true) {
                    tqaVarArr = eraVar2.w1;
                    if (i6 < tqaVarArr.length) {
                        break;
                    }
                    tqaVarArr[i6] = new tqa();
                    eraVar2.w1[i6].j[0] = fi3.B(eraVar2.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
                    eraVar2.w1[i6].j[1] = Integer.MAX_VALUE;
                    eraVar2.L(i6);
                    if (eraVar2.f1 != 0 && eraVar2.g1 != null && eraVar2.w1[i6].b[1].size() == 0) {
                        tqa tqaVar = eraVar2.w1[i6];
                        tqaVar.j[1] = eraVar2.g1.migrated_from_max_id;
                        tqaVar.i[1] = false;
                    }
                    i6++;
                }
                eraVar2.y1 = eVar;
                eraVar2.H = eVar.getActionBar();
                eraVar2.I = eVar.getSimpleActionBar();
                eraVar2.p1[0] = eraVar2.d1() > 0 ? uma.o1 : eraVar2.d1();
                eraVar2.p1[1] = eraVar2.d1() > 0 ? uma.p1 : eraVar2.d1();
                ru7 notificationCenter = eVar.getNotificationCenter();
                notificationCenter.getClass();
                k7d k7dVar = new k7d(notificationCenter, eraVar2);
                k7dVar.b(ru7.X);
                k7dVar.b(ru7.v);
                k7dVar.b(1);
                k7dVar.b(ru7.J);
                k7dVar.b(ru7.h2);
                k7dVar.b(ru7.i2);
                k7dVar.b(ru7.j2);
                k7dVar.b(ru7.C5);
                k7dVar.b(ru7.A5);
                k7dVar.b(ru7.i3);
                k7dVar.b(ru7.j3);
                k7dVar.b(ru7.r);
                k7dVar.b(ru7.J3);
                k7dVar.b(ru7.a4);
                k7dVar.b(ru7.h1);
                eraVar2.K1 = k7dVar;
                for (i7 = 0; i7 < 10; i7++) {
                    if (i2 == 4) {
                        uoa uoaVar = new uoa(eraVar2, context, ewbVar);
                        uoaVar.U.c();
                        eraVar2.J0.add(uoaVar);
                    }
                }
                eraVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
                eraVar2.Y0 = false;
                eraVar2.Z0 = null;
                woaVar = eraVar2.M0;
                if (woaVar != null) {
                    woaVar.g(false);
                }
                eraVar2.X0 = false;
                Drawable drawable = context.getResources().getDrawable(R.drawable.photos_header_shadow);
                eraVar2.B0 = drawable;
                hxb.x(eraVar2, drawable, jwb.b7, ewbVar, PorterDuff.Mode.MULTIPLY);
                zoa zoaVar = eraVar2.L0;
                int currentTabId = zoaVar == null ? zoaVar.getCurrentTabId() : i2;
                zoa zoaVar2 = new zoa(eraVar2, context, eraVar2.I1);
                i8 = eraVar2.b1;
                if (i8 != -1) {
                    zoaVar2.setInitialTabId(i8);
                    eraVar2.b1 = -1;
                }
                zoaVar2.c0 = (short) 320;
                int i24 = jwb.ui;
                int i25 = jwb.ti;
                zoaVar2.M = i24;
                zoaVar2.N = i25;
                zoaVar2.updateColors();
                zoaVar2.setUseMinimalWidth(true);
                zoaVar2.setDelegate(new bpa(eraVar2));
                eraVar2.L0 = zoaVar2;
                for (i9 = 1; i9 >= 0; i9--) {
                    eraVar2.c1[i9].clear();
                }
                eraVar2.d1 = 0;
                eraVar2.Q0.clear();
                pqaVar = eraVar2.U;
                if (pqaVar != null) {
                    pqaVar.x.clear();
                }
                if (eraVar2 instanceof dk5) {
                    qta qtaVar2 = eraVar2.I;
                    if (qtaVar2 != null) {
                        wta D = qtaVar2.D();
                        a = D.a(0, R.drawable.outline_header_search);
                        if (!eraVar2.n0() && !eraVar2.u0()) {
                            xta a2 = D.a(0, R.drawable.ic_ab_other);
                            eraVar2.J = a2;
                            a2.setContentDescription(jh6.L0(2131754834));
                            a2.Y(false, false);
                        }
                        f = 10.0f;
                    } else {
                        s6 x = eraVar2.H.x();
                        x.addOnLayoutChangeListener(new apa(eraVar2));
                        f = 10.0f;
                        if (eraVar2.m1 == eraVar2.y1.getUserConfig().e() && (eraVar2.y1 instanceof zr6) && eraVar2.r()) {
                            eraVar2.p0 = x.a(11, R.drawable.outline_header_search);
                        }
                        a = x.a(0, 0);
                    }
                    t7 K = a.M().K(new hpa(eraVar2));
                    eraVar2.q0 = K;
                    woa woaVar2 = eraVar2.M0;
                    K.setSearchFieldHint(jh6.L0((woaVar2 != null && woaVar2.a() && eraVar2.getSelectedTab() == 11) ? 2131745524 : 2131745492));
                    K.setContentDescription(jh6.M0(2131745492, "Search"));
                    if (eraVar2.I != null) {
                        ((xta) K).Y(false, false);
                    } else {
                        K.setTranslationY(am.M(f));
                        eraVar2.setSearchItemVisibility(eraVar2.w0() ? 8 : 4);
                    }
                } else {
                    f = 10.0f;
                }
                ImageView imageView = new ImageView(context);
                eraVar2.u0 = imageView;
                imageView.setContentDescription(jh6.M0(2131754834, "AccDescrMoreOptions"));
                imageView.setTranslationY(am.M(f));
                imageView.setVisibility(4);
                if (eraVar2.I == null || eraVar2.n0() || eraVar2.u0()) {
                    f2 = 2.0f;
                    ewbVar2 = ewbVar;
                } else {
                    eraVar2.H.addView(imageView, b1f.e(48, 56, 85));
                    ca9 ca9Var = new ca9(context);
                    eraVar2.v0 = ca9Var;
                    ca9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ca9Var.e(R.raw.options_to_search, 24, 24);
                    ca9Var.getAnimatedDrawable().G *= 2.0f;
                    ca9Var.getAnimatedDrawable().h = true;
                    f2 = 2.0f;
                    ewbVar2 = ewbVar;
                    hxb.s(ca9Var, jwb.y8, ewbVar2, PorterDuff.Mode.SRC_IN);
                    ca9Var.setVisibility(8);
                    eraVar2.H.addView(ca9Var, b1f.e(48, 56, 85));
                }
                imageView.setOnClickListener(new dna(eraVar2, (byte) 0));
                xtaVar = eraVar2.J;
                if (xtaVar != null) {
                    xtaVar.setOnClickListener(new dna(eraVar2, (byte) 1));
                }
                t7Var = eraVar2.q0;
                if (t7Var != null && eraVar2.I == null) {
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    int i26 = jwb.G6;
                    hxb.X(searchField, i26, ewbVar2);
                    hxb.D(searchField, jwb.Hj, ewbVar2);
                    hxb.v(searchField, i26, ewbVar2);
                }
                eraVar2.A0 = (byte) 0;
                LinearLayout linearLayout = new LinearLayout(context);
                eraVar2.E0 = linearLayout;
                linearLayout.setAlpha(0.0f);
                linearLayout.setClickable(true);
                linearLayout.setVisibility(4);
                ImageView imageView2 = new ImageView(context);
                eraVar2.F0 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                oe0 oe0Var = new oe0(true);
                eraVar2.G0 = oe0Var;
                imageView2.setImageDrawable(oe0Var);
                int i27 = jwb.y8;
                oe0Var.a(eraVar2.e0(i27));
                int i28 = jwb.z8;
                hxb.R(imageView2, jwb.e0(eraVar2.e0(i28), 1), null, hxb.M(i28), ewbVar2);
                imageView2.setContentDescription(jh6.M0(2131752000, "Close"));
                linearLayout.addView(imageView2, new LinearLayout.LayoutParams(am.M(54.0f), -1));
                eraVar2.Q0.add(imageView2);
                imageView2.setOnClickListener(new dna(eraVar2, (byte) 2));
                NumberTextView numberTextView = new NumberTextView(context);
                eraVar2.D0 = numberTextView;
                numberTextView.setTextSize(18);
                numberTextView.setTypeface(am.o());
                numberTextView.setTextColor(eraVar2.e0(i27));
                linearLayout.addView(numberTextView, b1f.m(1.0f, 0, -1, 18, 0, 0));
                eraVar2.Q0.add(numberTextView);
                if (!fi3.B(eraVar2.m1)) {
                    if (!eraVar2.w0()) {
                        eraVar2.x0 = eraVar2.G(context, ru7.m1, R.drawable.msg_message, jh6.L0(2131754873));
                        eraVar2.w0 = eraVar2.G(context, 100, R.drawable.msg_forward, jh6.L0(2131750541));
                    }
                    t7 G = eraVar2.G(context, ru7.n1, R.drawable.msg_pin, jh6.L0(2131746903));
                    eraVar2.y0 = G;
                    G.setVisibility(8);
                    t7 G2 = eraVar2.G(context, ru7.o1, R.drawable.msg_unpin, jh6.L0(2131743418));
                    eraVar2.z0 = G2;
                    G2.setVisibility(8);
                    eraVar2.J1();
                }
                eraVar2.o0 = eraVar2.G(context, 101, R.drawable.msg_delete, jh6.M0(2131751557, "Delete"));
                eraVar2.K = new jpa(eraVar2, context);
                eraVar2.L = new yqa(eraVar2, context);
                eraVar2.N = new rqa(eraVar2, context, 1);
                eraVar2.O = new rqa(eraVar2, context, 2);
                eraVar2.P = new rqa(eraVar2, context, 4);
                eraVar2.Q = new nqa(eraVar2, context, eraVar2.y1.getCurrentAccount(), eraVar2.y1.getResourceProvider());
                eraVar2.R = new tpa(eraVar2, context);
                eraVar2.j0 = new aqa(eraVar2, context, 1);
                eraVar2.k0 = new aqa(eraVar2, context, 4);
                eraVar2.l0 = new aqa(eraVar2, context, 3);
                eraVar2.m0 = new wpa(eraVar2, context);
                eraVar2.S = new rpa(eraVar2, context);
                eraVar2.T = new ppa(eraVar2, context);
                eraVar2.U = new pqa(eraVar2, context);
                eraVar2.V = new qqa(eraVar2, context);
                if (!eraVar2.w0() && !eraVar2.k0() && eraVar2.G == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", eraVar2.y1.getUserConfig().e());
                    bundle.putInt("chatMode", 3);
                    kpa kpaVar = new kpa(eraVar2, context, eraVar2.y1.getParentLayout(), bundle);
                    eraVar2.W = kpaVar;
                    long j4 = eraVar2.m1;
                    ow1 ow1Var = kpaVar.a;
                    ow1Var.s4 = j4;
                    ow1Var.tb = true;
                    kpaVar.setClipToOutline(true);
                    kpaVar.setOutlineProvider(new lpa());
                }
                qpa qpaVar = new qpa(eraVar2, context);
                eraVar2.d0 = qpaVar;
                if (eraVar2.G == 0) {
                    qpaVar.e = arrayList;
                    qpaVar.d = currentTabId != 7 ? null : chatFull2;
                }
                eraVar2.f0 = new mpa(eraVar2, context);
                eraVar2.e0 = new a06(new npa(eraVar2));
                eraVar2.g0 = new bra(eraVar2, context, false);
                eraVar2.h0 = new yna(eraVar2, context);
                eraVar2.i0 = new bra(eraVar2, context, true);
                eraVar2.M = new sqa(eraVar2, context);
                o0 = eraVar2.o0();
                e eVar2 = eraVar2.y1;
                if (!o0) {
                    eraVar2.a0 = new zna(eraVar2, context, eVar2, eraVar2.m1);
                } else if ((eVar2 instanceof ProfileActivity) && (qtaVar = eraVar2.I) != null) {
                    tta C = qtaVar.C(1592593678, jh6.L0(2131745602), null, null);
                    eraVar2.P1 = C;
                    C.a(true, false);
                    C.c(false, false);
                }
                if ((eraVar2.y1 instanceof ProfileActivity) && eraVar2.t0 == null && eraVar2.P1 == null && eraVar2.H != null) {
                    TextView textView = new TextView(context);
                    eraVar2.t0 = textView;
                    textView.setText(jh6.L0(2131745602).toUpperCase());
                    textView.setTypeface(am.o());
                    int i29 = jwb.Di;
                    hxb.X(textView, i29, ewbVar2);
                    textView.setTextSize(1, 15.0f);
                    textView.setGravity(17);
                    hxb.R(textView, jwb.e0(jwb.r1(0.15f, eraVar2.e0(i29)), 3), null, hxb.K(0.15f, i29), ewbVar2);
                    textView.setPadding(am.M(19.0f), 0, am.M(19.0f), 0);
                    eraVar2.H.addView(textView, b1f.e(-2, 56, 85));
                    textView.setOnClickListener(new dna(eraVar2, (byte) 3));
                    textView.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setScaleX(0.4f);
                    textView.setScaleY(0.4f);
                }
                if (eraVar2.y1 instanceof ProfileActivity) {
                    ewbVar3 = ewbVar2;
                    tm0Var2 = tm0Var3;
                } else {
                    e eVar3 = eraVar2.y1;
                    ewb ewbVar4 = ewbVar2;
                    tm0 tm0Var4 = tm0Var3;
                    aoa aoaVar = new aoa(eraVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) eraVar2.y1).a(), ewbVar4, tm0Var4);
                    ewbVar3 = ewbVar4;
                    eraVar2.b0 = aoaVar;
                    tm0 tm0Var5 = eraVar2.f2;
                    if (tm0Var5 != null) {
                        aoaVar.k(tm0Var5, eraVar2.g2);
                    }
                    eraVar2.K1();
                    eraVar2.c0 = new doa(eraVar2, context, eraVar2.getStoriesController().A(eraVar2.m1, true), new coa(eraVar2, context, eVar, ewbVar3), ewbVar3);
                    tm0Var2 = tm0Var4;
                }
                eraVar2.setWillNotDraw(false);
                i10 = 0;
                i11 = -1;
                i12 = 0;
                while (true) {
                    ypaVarArr = eraVar2.n0;
                    if (i12 < ypaVarArr.length) {
                        break;
                    }
                    if (i12 == 0 && (ypaVar = ypaVarArr[i12]) != null && (foaVar2 = ypaVar.x) != null) {
                        i11 = foaVar2.K0();
                        if (i11 != eraVar2.n0[i12].x.A() - 1) {
                            ie9 ie9Var = (ie9) eraVar2.n0[i12].h.L(i11);
                            if (ie9Var != null) {
                                i10 = ie9Var.a.getTop();
                            } else {
                                i11 = -1;
                            }
                        } else {
                            i13 = i10;
                            i14 = -1;
                            eoa eoaVar = new eoa(eraVar2, context);
                            eraVar2.addView(eoaVar, b1f.d(-1, -1.0f, 51, 0.0f, eraVar2.M0(), 0.0f, 0.0f));
                            if (i12 == 1) {
                                eoaVar.setTranslationX(am.q.x);
                            }
                            eraVar2.n0[i12] = eoaVar;
                            eoaVar.O = ewbVar3;
                            foaVar = new foa(eraVar2, eoaVar);
                            eoaVar.x = foaVar;
                            foaVar.O = new goa(eraVar2, eoaVar);
                            eraVar2.n0[i12].d = new he3();
                            eraVar2.n0[i12].d.n(280L);
                            eraVar2.n0[i12].d.o(r63.h);
                            ypa ypaVar2 = eraVar2.n0[i12];
                            ypaVar2.d.m = false;
                            ypaVar2.h = new hoa(eraVar2, context, ewbVar3, eoaVar, foaVar);
                            eraVar2.n0[i12].h.setFastScrollEnabled(1);
                            eraVar2.n0[i12].h.setScrollingTouchSlop(1);
                            eraVar2.n0[i12].h.setPinnedSectionOffsetY(-am.M(f2));
                            eraVar2.n0[i12].h.setPadding(0, am.M(54.0f), 0, 0);
                            eraVar2.n0[i12].h.setItemAnimator(null);
                            eraVar2.n0[i12].h.setClipToPadding(false);
                            eraVar2.n0[i12].h.setSectionsType(2);
                            eraVar2.n0[i12].h.setLayoutManager(foaVar);
                            ypa ypaVar3 = eraVar2.n0[i12];
                            ypaVar3.addView(ypaVar3.h, b1f.c(-1.0f, -1));
                            eraVar2.n0[i12].n = new xpa(context);
                            ypa ypaVar4 = eraVar2.n0[i12];
                            xpa xpaVar = ypaVar4.n;
                            ioa ioaVar = new ioa(eraVar2);
                            ypaVar4.r = ioaVar;
                            xpaVar.setLayoutManager(ioaVar);
                            ypa ypaVar5 = eraVar2.n0[i12];
                            ypaVar5.addView(ypaVar5.n, b1f.c(-1.0f, -1));
                            eraVar2.n0[i12].n.setVisibility(8);
                            eraVar2.n0[i12].n.i(new koa(eoaVar));
                            eraVar2.n0[i12].h.i(new loa(eraVar2, eoaVar));
                            ewbVar3 = ewbVar;
                            eraVar2.n0[i12].h.setOnItemClickListener(new yp1(eraVar2, eoaVar, context, j2, ewbVar3, (byte) 2));
                            eraVar2.n0[i12].h.setOnScrollListener(new ooa(eraVar2, eoaVar, foaVar));
                            eraVar2.n0[i12].h.setOnItemLongClickListener(new poa(eraVar2, eoaVar));
                            if (i12 == 0 && i14 != -1) {
                                foaVar.g1(i14, i13);
                            }
                            ypa ypaVar6 = eraVar2.n0[i12];
                            ypaVar6.y = new qoa(context, ypaVar6.h);
                            eraVar2.n0[i12].y.setVisibility(8);
                            ypa ypaVar7 = eraVar2.n0[i12];
                            ypaVar7.h.I0(ypaVar7.y, b1f.c(-1.0f, -1));
                            eraVar2.n0[i12].s = new roa(eraVar2, context, ewbVar3, eoaVar);
                            roa roaVar = eraVar2.n0[i12].s;
                            roaVar.x = false;
                            roaVar.setClipToOutline(true);
                            eraVar2.n0[i12].s.setOutlineProvider(new soa());
                            if (i12 == 0) {
                                eraVar2.n0[i12].setVisibility(8);
                            }
                            ypa ypaVar8 = eraVar2.n0[i12];
                            ypaVar8.w = new toa(eraVar2, context, ypaVar8.s, ewbVar3);
                            eraVar2.n0[i12].w.d(8, false);
                            eraVar2.n0[i12].w.setAnimateLayoutChange(true);
                            eraVar2.n0[i12].w.a.addOnLayoutChangeListener(new yl1(eraVar2, (byte) 12));
                            ypa ypaVar9 = eraVar2.n0[i12];
                            ypaVar9.addView(ypaVar9.w, b1f.c(-1.0f, -1));
                            eraVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
                            eraVar2.n0[i12].w.e(true, false);
                            eraVar2.n0[i12].w.d.setText(jh6.M0(2131747829, "NoResult"));
                            eraVar2.n0[i12].w.f.setVisibility(8);
                            eraVar2.n0[i12].w.e.setText(jh6.L0(2131745463));
                            eraVar2.n0[i12].w.f.setVisibility(8);
                            ypa ypaVar10 = eraVar2.n0[i12];
                            ypaVar10.w.addView(ypaVar10.s, b1f.d(-1, -1.0f, ru7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                            ypa ypaVar11 = eraVar2.n0[i12];
                            ypaVar11.h.setEmptyView(ypaVar11.w);
                            eraVar2.n0[i12].h.w1(0, true);
                            ypa ypaVar12 = eraVar2.n0[i12];
                            ypaVar12.E = new n17(ypaVar12.h, ypaVar12.x);
                            i12++;
                            j2 = j;
                            i10 = i13;
                            i11 = i14;
                        }
                    }
                    i13 = i10;
                    i14 = i11;
                    eoa eoaVar2 = new eoa(eraVar2, context);
                    eraVar2.addView(eoaVar2, b1f.d(-1, -1.0f, 51, 0.0f, eraVar2.M0(), 0.0f, 0.0f));
                    if (i12 == 1) {
                    }
                    eraVar2.n0[i12] = eoaVar2;
                    eoaVar2.O = ewbVar3;
                    foaVar = new foa(eraVar2, eoaVar2);
                    eoaVar2.x = foaVar;
                    foaVar.O = new goa(eraVar2, eoaVar2);
                    eraVar2.n0[i12].d = new he3();
                    eraVar2.n0[i12].d.n(280L);
                    eraVar2.n0[i12].d.o(r63.h);
                    ypa ypaVar22 = eraVar2.n0[i12];
                    ypaVar22.d.m = false;
                    ypaVar22.h = new hoa(eraVar2, context, ewbVar3, eoaVar2, foaVar);
                    eraVar2.n0[i12].h.setFastScrollEnabled(1);
                    eraVar2.n0[i12].h.setScrollingTouchSlop(1);
                    eraVar2.n0[i12].h.setPinnedSectionOffsetY(-am.M(f2));
                    eraVar2.n0[i12].h.setPadding(0, am.M(54.0f), 0, 0);
                    eraVar2.n0[i12].h.setItemAnimator(null);
                    eraVar2.n0[i12].h.setClipToPadding(false);
                    eraVar2.n0[i12].h.setSectionsType(2);
                    eraVar2.n0[i12].h.setLayoutManager(foaVar);
                    ypa ypaVar32 = eraVar2.n0[i12];
                    ypaVar32.addView(ypaVar32.h, b1f.c(-1.0f, -1));
                    eraVar2.n0[i12].n = new xpa(context);
                    ypa ypaVar42 = eraVar2.n0[i12];
                    xpa xpaVar2 = ypaVar42.n;
                    ioa ioaVar2 = new ioa(eraVar2);
                    ypaVar42.r = ioaVar2;
                    xpaVar2.setLayoutManager(ioaVar2);
                    ypa ypaVar52 = eraVar2.n0[i12];
                    ypaVar52.addView(ypaVar52.n, b1f.c(-1.0f, -1));
                    eraVar2.n0[i12].n.setVisibility(8);
                    eraVar2.n0[i12].n.i(new koa(eoaVar2));
                    eraVar2.n0[i12].h.i(new loa(eraVar2, eoaVar2));
                    ewbVar3 = ewbVar;
                    eraVar2.n0[i12].h.setOnItemClickListener(new yp1(eraVar2, eoaVar2, context, j2, ewbVar3, (byte) 2));
                    eraVar2.n0[i12].h.setOnScrollListener(new ooa(eraVar2, eoaVar2, foaVar));
                    eraVar2.n0[i12].h.setOnItemLongClickListener(new poa(eraVar2, eoaVar2));
                    if (i12 == 0) {
                        foaVar.g1(i14, i13);
                    }
                    ypa ypaVar62 = eraVar2.n0[i12];
                    ypaVar62.y = new qoa(context, ypaVar62.h);
                    eraVar2.n0[i12].y.setVisibility(8);
                    ypa ypaVar72 = eraVar2.n0[i12];
                    ypaVar72.h.I0(ypaVar72.y, b1f.c(-1.0f, -1));
                    eraVar2.n0[i12].s = new roa(eraVar2, context, ewbVar3, eoaVar2);
                    roa roaVar2 = eraVar2.n0[i12].s;
                    roaVar2.x = false;
                    roaVar2.setClipToOutline(true);
                    eraVar2.n0[i12].s.setOutlineProvider(new soa());
                    if (i12 == 0) {
                    }
                    ypa ypaVar82 = eraVar2.n0[i12];
                    ypaVar82.w = new toa(eraVar2, context, ypaVar82.s, ewbVar3);
                    eraVar2.n0[i12].w.d(8, false);
                    eraVar2.n0[i12].w.setAnimateLayoutChange(true);
                    eraVar2.n0[i12].w.a.addOnLayoutChangeListener(new yl1(eraVar2, (byte) 12));
                    ypa ypaVar92 = eraVar2.n0[i12];
                    ypaVar92.addView(ypaVar92.w, b1f.c(-1.0f, -1));
                    eraVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
                    eraVar2.n0[i12].w.e(true, false);
                    eraVar2.n0[i12].w.d.setText(jh6.M0(2131747829, "NoResult"));
                    eraVar2.n0[i12].w.f.setVisibility(8);
                    eraVar2.n0[i12].w.e.setText(jh6.L0(2131745463));
                    eraVar2.n0[i12].w.f.setVisibility(8);
                    ypa ypaVar102 = eraVar2.n0[i12];
                    ypaVar102.w.addView(ypaVar102.s, b1f.d(-1, -1.0f, ru7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    ypa ypaVar112 = eraVar2.n0[i12];
                    ypaVar112.h.setEmptyView(ypaVar112.w);
                    eraVar2.n0[i12].h.w1(0, true);
                    ypa ypaVar122 = eraVar2.n0[i12];
                    ypaVar122.E = new n17(ypaVar122.h, ypaVar122.x);
                    i12++;
                    j2 = j;
                    i10 = i13;
                    i11 = i14;
                }
                view = eraVar2.c0;
                if (view != null) {
                    eraVar2.addView(view, b1f.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
                }
                mm1 mm1Var = new mm1(context);
                eraVar2.N0 = mm1Var;
                mm1Var.g0((int) (System.currentTimeMillis() / 1000), false, false);
                mm1Var.setAlpha(0.0f);
                int i30 = jwb.nd;
                int i31 = jwb.be;
                mm1Var.T0 = i30;
                mm1Var.U0 = i31;
                mm1Var.setTranslationY(-am.M(48.0f));
                eraVar2.addView(mm1Var, b1f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
                for (ypa ypaVar13 : eraVar2.n0) {
                    fe9 fastScroll = ypaVar13.h.getFastScroll();
                    if (fastScroll != null) {
                        fastScroll.a(tm0Var2, eraVar2.I != null ? o2e.l(ewbVar3) : o2e.n(ewbVar3));
                    }
                }
                if (eraVar2.I()) {
                    xm0 l = eraVar2.I != null ? o2e.l(ewbVar3) : o2e.n(ewbVar3);
                    dm3 dm3Var = new dm3(context);
                    eraVar2.S0 = dm3Var;
                    int M = am.M(11.0f);
                    int i32 = B2;
                    dm3Var.setPadding(M, i32, am.M(11.0f), i32);
                    rm0 b = tm0Var2.b(dm3Var, l);
                    b.s(am.M(24.0f));
                    b.r(am.M(7.0f));
                    dm3Var.setBlurredBackground(b);
                    FrameLayout frameLayout = new FrameLayout(context);
                    eraVar2.T0 = frameLayout;
                    dm3Var.addView(frameLayout);
                    dm3Var.j(frameLayout, true, false);
                    dm3Var.setOnAnimatedHeightChangedListener(new cna(eraVar2, (byte) 1));
                    voa voaVar = new voa(eraVar2, context, eVar, this, ewbVar3);
                    eraVar2.U0 = voaVar;
                    frameLayout.addView(voaVar);
                    dm3Var.setCallFragmentContextView(voaVar);
                    eraVar2.addView(dm3Var, b1f.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
                    voaVar.setDelegate(new ena(eraVar2));
                    rm0 b2 = tm0Var2.b(eraVar2.L0, l);
                    zr8.r(b2, am.M(18.0f), 6.666f);
                    eraVar2.L0.setPadding(0, am.M(7.0f), 0, am.M(7.0f));
                    eraVar2.L0.setClipToPadding(false);
                    eraVar2.L0.setBackground(null);
                    eraVar2.L0.setBlurredBackground(b2);
                    eraVar2.L0.setOpen(false);
                    eraVar2.addView(eraVar2.L0, b1f.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
                    Context context2 = eraVar2.getContext();
                    e eVar4 = eraVar2.y1;
                    woa woaVar3 = new woa(eraVar2, context2, eVar4, eVar4.getCurrentAccount(), eraVar2.k0() ? 0L : eraVar2.m1, ewbVar);
                    era eraVar3 = eraVar2;
                    eraVar3.M0 = woaVar3;
                    woaVar3.d(tm0Var2, l);
                    woaVar3.setShown(0.0f);
                    eraVar3.addView(woaVar3, b1f.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
                    if (eraVar3.I == null) {
                        rm0 b3 = tm0Var2.b(eraVar3.E0, l);
                        zr8.r(b3, am.M(18.0f), 6.666f);
                        eraVar3.E0.setBackground(b3);
                        z = false;
                        eraVar3.E0.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                        eraVar3.addView(eraVar3.E0, b1f.e(-1, 50, 51));
                    } else {
                        z = false;
                    }
                    eraVar3.p();
                    eraVar = eraVar3;
                    r9 = z;
                } else {
                    r9 = 0;
                    eraVar = eraVar2;
                }
                eraVar.S1(r9);
                eraVar.E1(r9);
                eraVar.C(r9, r9);
                if (eraVar.a1[r9] >= 0) {
                    eraVar.K0(r9);
                }
                doaVar = eraVar.c0;
                if (doaVar != null || i3 <= 0) {
                }
                doaVar.setInitialTabId(i3);
                return;
            }
            profileTab = chatFull2.main_tab;
        }
        i5 = 1;
        if (i2 != 14) {
        }
        eraVar2.b1 = i2;
        eraVar2.X0(i2);
        eraVar2.g1 = chatFull2;
        eraVar2.h1 = userFull;
        if (chatFull2 != null) {
        }
        j2 = j;
        eraVar2.m1 = j2;
        i6 = 0;
        while (true) {
            tqaVarArr = eraVar2.w1;
            if (i6 < tqaVarArr.length) {
            }
            i6++;
        }
        eraVar2.y1 = eVar;
        eraVar2.H = eVar.getActionBar();
        eraVar2.I = eVar.getSimpleActionBar();
        eraVar2.p1[0] = eraVar2.d1() > 0 ? uma.o1 : eraVar2.d1();
        eraVar2.p1[1] = eraVar2.d1() > 0 ? uma.p1 : eraVar2.d1();
        ru7 notificationCenter2 = eVar.getNotificationCenter();
        notificationCenter2.getClass();
        k7d k7dVar2 = new k7d(notificationCenter2, eraVar2);
        k7dVar2.b(ru7.X);
        k7dVar2.b(ru7.v);
        k7dVar2.b(1);
        k7dVar2.b(ru7.J);
        k7dVar2.b(ru7.h2);
        k7dVar2.b(ru7.i2);
        k7dVar2.b(ru7.j2);
        k7dVar2.b(ru7.C5);
        k7dVar2.b(ru7.A5);
        k7dVar2.b(ru7.i3);
        k7dVar2.b(ru7.j3);
        k7dVar2.b(ru7.r);
        k7dVar2.b(ru7.J3);
        k7dVar2.b(ru7.a4);
        k7dVar2.b(ru7.h1);
        eraVar2.K1 = k7dVar2;
        while (i7 < 10) {
        }
        eraVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        eraVar2.Y0 = false;
        eraVar2.Z0 = null;
        woaVar = eraVar2.M0;
        if (woaVar != null) {
        }
        eraVar2.X0 = false;
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.photos_header_shadow);
        eraVar2.B0 = drawable2;
        hxb.x(eraVar2, drawable2, jwb.b7, ewbVar, PorterDuff.Mode.MULTIPLY);
        zoa zoaVar3 = eraVar2.L0;
        if (zoaVar3 == null) {
        }
        zoa zoaVar22 = new zoa(eraVar2, context, eraVar2.I1);
        i8 = eraVar2.b1;
        if (i8 != -1) {
        }
        zoaVar22.c0 = (short) 320;
        int i242 = jwb.ui;
        int i252 = jwb.ti;
        zoaVar22.M = i242;
        zoaVar22.N = i252;
        zoaVar22.updateColors();
        zoaVar22.setUseMinimalWidth(true);
        zoaVar22.setDelegate(new bpa(eraVar2));
        eraVar2.L0 = zoaVar22;
        while (i9 >= 0) {
        }
        eraVar2.d1 = 0;
        eraVar2.Q0.clear();
        pqaVar = eraVar2.U;
        if (pqaVar != null) {
        }
        if (eraVar2 instanceof dk5) {
        }
        ImageView imageView3 = new ImageView(context);
        eraVar2.u0 = imageView3;
        imageView3.setContentDescription(jh6.M0(2131754834, "AccDescrMoreOptions"));
        imageView3.setTranslationY(am.M(f));
        imageView3.setVisibility(4);
        if (eraVar2.I == null) {
        }
        f2 = 2.0f;
        ewbVar2 = ewbVar;
        imageView3.setOnClickListener(new dna(eraVar2, (byte) 0));
        xtaVar = eraVar2.J;
        if (xtaVar != null) {
        }
        t7Var = eraVar2.q0;
        if (t7Var != null) {
            EditTextBoldCursor searchField2 = t7Var.getSearchField();
            int i262 = jwb.G6;
            hxb.X(searchField2, i262, ewbVar2);
            hxb.D(searchField2, jwb.Hj, ewbVar2);
            hxb.v(searchField2, i262, ewbVar2);
        }
        eraVar2.A0 = (byte) 0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        eraVar2.E0 = linearLayout2;
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setClickable(true);
        linearLayout2.setVisibility(4);
        ImageView imageView22 = new ImageView(context);
        eraVar2.F0 = imageView22;
        imageView22.setScaleType(ImageView.ScaleType.CENTER);
        oe0 oe0Var2 = new oe0(true);
        eraVar2.G0 = oe0Var2;
        imageView22.setImageDrawable(oe0Var2);
        int i272 = jwb.y8;
        oe0Var2.a(eraVar2.e0(i272));
        int i282 = jwb.z8;
        hxb.R(imageView22, jwb.e0(eraVar2.e0(i282), 1), null, hxb.M(i282), ewbVar2);
        imageView22.setContentDescription(jh6.M0(2131752000, "Close"));
        linearLayout2.addView(imageView22, new LinearLayout.LayoutParams(am.M(54.0f), -1));
        eraVar2.Q0.add(imageView22);
        imageView22.setOnClickListener(new dna(eraVar2, (byte) 2));
        NumberTextView numberTextView2 = new NumberTextView(context);
        eraVar2.D0 = numberTextView2;
        numberTextView2.setTextSize(18);
        numberTextView2.setTypeface(am.o());
        numberTextView2.setTextColor(eraVar2.e0(i272));
        linearLayout2.addView(numberTextView2, b1f.m(1.0f, 0, -1, 18, 0, 0));
        eraVar2.Q0.add(numberTextView2);
        if (!fi3.B(eraVar2.m1)) {
        }
        eraVar2.o0 = eraVar2.G(context, 101, R.drawable.msg_delete, jh6.M0(2131751557, "Delete"));
        eraVar2.K = new jpa(eraVar2, context);
        eraVar2.L = new yqa(eraVar2, context);
        eraVar2.N = new rqa(eraVar2, context, 1);
        eraVar2.O = new rqa(eraVar2, context, 2);
        eraVar2.P = new rqa(eraVar2, context, 4);
        eraVar2.Q = new nqa(eraVar2, context, eraVar2.y1.getCurrentAccount(), eraVar2.y1.getResourceProvider());
        eraVar2.R = new tpa(eraVar2, context);
        eraVar2.j0 = new aqa(eraVar2, context, 1);
        eraVar2.k0 = new aqa(eraVar2, context, 4);
        eraVar2.l0 = new aqa(eraVar2, context, 3);
        eraVar2.m0 = new wpa(eraVar2, context);
        eraVar2.S = new rpa(eraVar2, context);
        eraVar2.T = new ppa(eraVar2, context);
        eraVar2.U = new pqa(eraVar2, context);
        eraVar2.V = new qqa(eraVar2, context);
        if (!eraVar2.w0()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", eraVar2.y1.getUserConfig().e());
            bundle2.putInt("chatMode", 3);
            kpa kpaVar2 = new kpa(eraVar2, context, eraVar2.y1.getParentLayout(), bundle2);
            eraVar2.W = kpaVar2;
            long j42 = eraVar2.m1;
            ow1 ow1Var2 = kpaVar2.a;
            ow1Var2.s4 = j42;
            ow1Var2.tb = true;
            kpaVar2.setClipToOutline(true);
            kpaVar2.setOutlineProvider(new lpa());
        }
        qpa qpaVar2 = new qpa(eraVar2, context);
        eraVar2.d0 = qpaVar2;
        if (eraVar2.G == 0) {
        }
        eraVar2.f0 = new mpa(eraVar2, context);
        eraVar2.e0 = new a06(new npa(eraVar2));
        eraVar2.g0 = new bra(eraVar2, context, false);
        eraVar2.h0 = new yna(eraVar2, context);
        eraVar2.i0 = new bra(eraVar2, context, true);
        eraVar2.M = new sqa(eraVar2, context);
        o0 = eraVar2.o0();
        e eVar22 = eraVar2.y1;
        if (!o0) {
        }
        if (eraVar2.y1 instanceof ProfileActivity) {
            TextView textView2 = new TextView(context);
            eraVar2.t0 = textView2;
            textView2.setText(jh6.L0(2131745602).toUpperCase());
            textView2.setTypeface(am.o());
            int i292 = jwb.Di;
            hxb.X(textView2, i292, ewbVar2);
            textView2.setTextSize(1, 15.0f);
            textView2.setGravity(17);
            hxb.R(textView2, jwb.e0(jwb.r1(0.15f, eraVar2.e0(i292)), 3), null, hxb.K(0.15f, i292), ewbVar2);
            textView2.setPadding(am.M(19.0f), 0, am.M(19.0f), 0);
            eraVar2.H.addView(textView2, b1f.e(-2, 56, 85));
            textView2.setOnClickListener(new dna(eraVar2, (byte) 3));
            textView2.setVisibility(8);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.4f);
            textView2.setScaleY(0.4f);
        }
        if (eraVar2.y1 instanceof ProfileActivity) {
        }
        eraVar2.setWillNotDraw(false);
        i10 = 0;
        i11 = -1;
        i12 = 0;
        while (true) {
            ypaVarArr = eraVar2.n0;
            if (i12 < ypaVarArr.length) {
            }
            ypa ypaVar822 = eraVar2.n0[i12];
            ypaVar822.w = new toa(eraVar2, context, ypaVar822.s, ewbVar3);
            eraVar2.n0[i12].w.d(8, false);
            eraVar2.n0[i12].w.setAnimateLayoutChange(true);
            eraVar2.n0[i12].w.a.addOnLayoutChangeListener(new yl1(eraVar2, (byte) 12));
            ypa ypaVar922 = eraVar2.n0[i12];
            ypaVar922.addView(ypaVar922.w, b1f.c(-1.0f, -1));
            eraVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
            eraVar2.n0[i12].w.e(true, false);
            eraVar2.n0[i12].w.d.setText(jh6.M0(2131747829, "NoResult"));
            eraVar2.n0[i12].w.f.setVisibility(8);
            eraVar2.n0[i12].w.e.setText(jh6.L0(2131745463));
            eraVar2.n0[i12].w.f.setVisibility(8);
            ypa ypaVar1022 = eraVar2.n0[i12];
            ypaVar1022.w.addView(ypaVar1022.s, b1f.d(-1, -1.0f, ru7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            ypa ypaVar1122 = eraVar2.n0[i12];
            ypaVar1122.h.setEmptyView(ypaVar1122.w);
            eraVar2.n0[i12].h.w1(0, true);
            ypa ypaVar1222 = eraVar2.n0[i12];
            ypaVar1222.E = new n17(ypaVar1222.h, ypaVar1222.x);
            i12++;
            j2 = j;
            i10 = i13;
            i11 = i14;
        }
        view = eraVar2.c0;
        if (view != null) {
        }
        mm1 mm1Var2 = new mm1(context);
        eraVar2.N0 = mm1Var2;
        mm1Var2.g0((int) (System.currentTimeMillis() / 1000), false, false);
        mm1Var2.setAlpha(0.0f);
        int i302 = jwb.nd;
        int i312 = jwb.be;
        mm1Var2.T0 = i302;
        mm1Var2.U0 = i312;
        mm1Var2.setTranslationY(-am.M(48.0f));
        eraVar2.addView(mm1Var2, b1f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        while (r4 < r2) {
        }
        if (eraVar2.I()) {
        }
        eraVar.S1(r9);
        eraVar.E1(r9);
        eraVar.C(r9, r9);
        if (eraVar.a1[r9] >= 0) {
        }
        doaVar = eraVar.c0;
        if (doaVar != null) {
        }
    }

    public static vi H(int i, long j, ewb ewbVar, Context context) {
        vi viVar = new vi(context, ewbVar);
        ImageView imageView = (ImageView) viVar.d;
        TextView textView = (TextView) viVar.c;
        if (i == 0) {
            if (fi3.B(j)) {
                textView.setText(jh6.M0(2131747858, null));
                return viVar;
            }
            textView.setText(jh6.M0(2131747860, null));
            return viVar;
        }
        if (i == 1) {
            if (fi3.B(j)) {
                textView.setText(jh6.M0(2131747819, null));
                return viVar;
            }
            textView.setText(jh6.M0(2131747820, null));
            return viVar;
        }
        if (i == 2) {
            if (fi3.B(j)) {
                textView.setText(jh6.M0(2131747814, null));
                return viVar;
            }
            textView.setText(jh6.M0(2131747815, null));
            return viVar;
        }
        if (i == 3) {
            if (fi3.B(j)) {
                textView.setText(jh6.M0(2131747816, null));
                return viVar;
            }
            textView.setText(jh6.M0(2131747817, null));
            return viVar;
        }
        if (i == 4) {
            if (fi3.B(j)) {
                textView.setText(jh6.M0(2131747821, null));
                return viVar;
            }
            textView.setText(jh6.M0(2131747822, null));
            return viVar;
        }
        if (i == 5) {
            if (fi3.B(j)) {
                textView.setText(jh6.M0(2131747818, null));
                return viVar;
            }
            textView.setText(jh6.M0(2131747870, null));
            return viVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(jh6.M0(2131747868, null));
            return viVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return viVar;
    }

    public static int S(View view) {
        if (view instanceof hra) {
            return ((hra) view).getMessageId();
        }
        if (view instanceof wma) {
            return ((wma) view).getMessage().f1();
        }
        if (view instanceof rma) {
            return ((rma) view).getMessage().f1();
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
        if (ve2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    private bra getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public meb getStoriesController() {
        return li7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(ypa ypaVar, tqa[] tqaVarArr, boolean z) {
        nx9 nx9Var;
        if (!z) {
            if (ypaVar.G == null || (nx9Var = ypaVar.H) == null) {
                return;
            }
            am.r(nx9Var);
            ypaVar.H.run();
            ypaVar.H = null;
            ypaVar.G = null;
            return;
        }
        if (uma.q1 <= 0 || ypaVar.G != null || ypaVar.I || ypaVar.h.getFastScroll() == null || !ypaVar.h.getFastScroll().b0 || ypaVar.h.getFastScroll().getVisibility() != 0 || tqaVarArr[0].e() < 50) {
            return;
        }
        int i = uma.q1;
        int i2 = i - 1;
        if (i != i2) {
            uma.q1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", uma.q1).apply();
        }
        ypaVar.I = true;
        Context context = ypaVar.getContext();
        dz8 dz8Var = new dz8(context, (byte) 7);
        TextView textView = new TextView(context);
        ah4.u(14.0f, 2131745058, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = jwb.gg;
        hxb.X(textView, i3, null);
        int M = am.M(6.0f);
        int i4 = jwb.hg;
        ShapeDrawable b0 = jwb.b0(M, jwb.x0(null, i4, false));
        dxb M2 = hxb.M(i4);
        dz8Var.setBackground(b0);
        hxb.j(dz8Var, b0, M2, null, null);
        dz8Var.addView(textView, b1f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        ana anaVar = new ana(context);
        anaVar.a = new Random();
        Paint paint = new Paint(1);
        anaVar.b = paint;
        Paint paint2 = new Paint(1);
        anaVar.c = paint2;
        anaVar.f = 1.0f;
        anaVar.h = 0.0f;
        paint.setColor(vo2.o(jwb.x0(null, i3, false), 76));
        paint2.setColor(jwb.x0(null, i3, false));
        Paint paint3 = new Paint();
        anaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, am.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        anaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, am.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        dz8Var.addView(anaVar, b1f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        ypaVar.G = dz8Var;
        ypaVar.addView(dz8Var, b1f.c(-2.0f, -2));
        ypaVar.G.setAlpha(0.0f);
        ypaVar.G.setScaleX(0.8f);
        ypaVar.G.setScaleY(0.8f);
        ypaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        ypaVar.invalidate();
        nx9 nx9Var2 = new nx9((Object) ypaVar, (Object) dz8Var, (byte) 26);
        ypaVar.H = nx9Var2;
        am.g3(nx9Var2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        qta qtaVar = this.I;
        if (qtaVar != null) {
            qtaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(xpa xpaVar) {
        if (!this.h2 || xpaVar == null) {
            return;
        }
        xpaVar.k3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xpaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.j2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.k2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.k2;
            xpaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        tta ttaVar = this.P1;
        if (ttaVar != null) {
            ttaVar.c(z, true);
            return;
        }
        TextView textView = this.t0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new nna(this, z, b)).start();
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

    /* JADX WARN: Removed duplicated region for block: B:162:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(ypa ypaVar, ye9 ye9Var, pa6 pa6Var) {
        int i;
        int i2;
        boolean[] zArr;
        zf9 L;
        hoa hoaVar;
        feb febVar;
        if (this.r1 || this.O1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (ye9Var.getFastScroll() == null || !ye9Var.getFastScroll().n || currentTimeMillis - ypaVar.a >= 300) {
            ypaVar.a = currentTimeMillis;
            if (this.Y0 && this.X0 && ypaVar.F != 11) {
                return;
            }
            int i3 = 7;
            if (ypaVar.F != 7) {
                int K0 = pa6Var.K0();
                int abs = K0 == -1 ? 0 : Math.abs(pa6Var.M0() - K0) + 1;
                int b = ye9Var.getAdapter() == null ? 0 : ye9Var.getAdapter().b();
                int i4 = ypaVar.F;
                int[] iArr = this.p1;
                tqa[] tqaVarArr = this.w1;
                if (i4 == 0 || i4 == 1 || i4 == 2 || i4 == 4) {
                    b = tqaVarArr[i4].d() + tqaVarArr[i4].a.size();
                    tqa tqaVar = tqaVarArr[i4];
                    if (tqaVar.h && tqaVar.e.size() > 2 && ypaVar.F == 0 && tqaVarArr[i4].a.size() != 0) {
                        float f = i4 == 0 ? iArr[0] : 1;
                        int measuredHeight = (int) ((ye9Var.getMeasuredHeight() / (ye9Var.getMeasuredWidth() / f)) * f * 1.5f);
                        if (measuredHeight < 100) {
                            measuredHeight = 100;
                        }
                        if (measuredHeight < ((eqa) tqaVarArr[i4].e.get(1)).b) {
                            measuredHeight = ((eqa) tqaVarArr[i4].e.get(1)).b;
                        }
                        if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < tqaVarArr[i4].m && tqaVarArr[0].m - i > measuredHeight)) {
                            hz8 hz8Var = new hz8((Object) this, i4, (Object) ye9Var, (byte) 9);
                            this.O1 = hz8Var;
                            am.f3(hz8Var);
                            return;
                        }
                    }
                }
                int i5 = ypaVar.F;
                if (i5 != 7) {
                    boolean m0 = m0(i5);
                    int i6 = ypaVar.F;
                    if (m0) {
                        bra A1 = A1(i6);
                        if (A1 == null || (febVar = A1.s) == null || K0 + abs <= febVar.i() - iArr[1]) {
                            return;
                        }
                        A1.Q();
                        return;
                    }
                    int i7 = 6;
                    if (i6 == 6) {
                        if (abs > 0) {
                            rpa rpaVar = this.S;
                            boolean z = rpaVar.h;
                            ArrayList arrayList = rpaVar.d;
                            if (z || rpaVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                                return;
                            }
                            rpaVar.E(((TLRPC.Chat) j10.g(1, arrayList)).id);
                            return;
                        }
                        return;
                    }
                    e eVar = this.y1;
                    if (i6 == 11) {
                        int i8 = 0;
                        int i9 = -1;
                        while (true) {
                            int childCount = ypaVar.h.getChildCount();
                            hoaVar = ypaVar.h;
                            if (i8 >= childCount) {
                                break;
                            }
                            View childAt = hoaVar.getChildAt(i8);
                            ypaVar.h.getClass();
                            i9 = Math.max(RecyclerView.S(childAt), i9);
                            i8++;
                        }
                        df9 adapter = hoaVar.getAdapter();
                        qqa qqaVar = this.V;
                        int i10 = i9 + 1;
                        if (adapter != qqaVar) {
                            if (i10 >= eVar.getMessagesController().F1().i.size()) {
                                eVar.getMessagesController().F1().g(false);
                                return;
                            }
                            return;
                        } else {
                            if (i10 < qqaVar.h.size() + qqaVar.e.size() || qqaVar.s || qqaVar.r) {
                                return;
                            }
                            qqaVar.r = true;
                            qqaVar.F();
                            return;
                        }
                    }
                    if (i6 == 10 || i6 == 12 || i6 == 13 || i6 == 14) {
                        return;
                    }
                    int i11 = i6 == 0 ? 3 : i6 == 5 ? 10 : 6;
                    int i12 = i6 == 15 ? 8 : i6;
                    if (abs + K0 > b - i11 || tqaVarArr[i12].o) {
                        tqa tqaVar2 = tqaVarArr[i12];
                        if (!tqaVar2.g) {
                            if (i6 == 0) {
                                byte b2 = tqaVarArr[0].q;
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        i2 = 0;
                                        zArr = tqaVar2.i;
                                        if (zArr[0]) {
                                            tqaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.m1, 50, tqaVarArr[i12].j[0], 0, i2, this.G, 1, eVar.getClassGuid(), tqaVarArr[i12].p, null, null);
                                        } else if (this.f1 != 0 && !zArr[1]) {
                                            tqaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.f1, 50, tqaVarArr[i12].j[1], 0, i2, this.G, 1, eVar.getClassGuid(), tqaVarArr[i12].p, null, null);
                                        }
                                    }
                                    i2 = i3;
                                    zArr = tqaVar2.i;
                                    if (zArr[0]) {
                                    }
                                }
                                i2 = i7;
                                zArr = tqaVar2.i;
                                if (zArr[0]) {
                                }
                            } else {
                                i7 = 2;
                                if (i6 == 1) {
                                    i2 = 1;
                                } else {
                                    if (i6 != 2) {
                                        i3 = 4;
                                        if (i6 != 4) {
                                            i2 = i6 == 5 ? 5 : i6 == 15 ? 8 : 3;
                                        }
                                        i2 = i3;
                                    }
                                    i2 = i7;
                                }
                                zArr = tqaVar2.i;
                                if (zArr[0]) {
                                }
                            }
                        }
                    }
                    int i13 = tqaVarArr[i12].m;
                    if (i12 == 0) {
                        i13 = this.K.L(0);
                    }
                    if (K0 - i13 < i11 + 1) {
                        tqa tqaVar3 = tqaVarArr[i12];
                        if (!tqaVar3.g && !tqaVar3.l && !tqaVar3.o) {
                            L0(ypaVar.F);
                        }
                    }
                    ypa ypaVar2 = this.n0[0];
                    if (ypaVar2.h == ye9Var) {
                        int i14 = ypaVar2.F;
                        if ((i14 != 0 && i14 != 5) || K0 == -1 || (L = ye9Var.L(K0)) == null) {
                            return;
                        }
                        int i15 = L.f;
                        if (i15 == 0 || i15 == 12) {
                            View view = L.a;
                            boolean z3 = view instanceof ira;
                            mm1 mm1Var = this.N0;
                            if (!z3) {
                                if (view instanceof zy2) {
                                    mm1Var.g0(((zy2) view).getDate(), false, true);
                                }
                            } else {
                                ira iraVar = (ira) view;
                                ca7 ca7Var = iraVar.e <= 0 ? null : iraVar.b[0];
                                if (ca7Var != null) {
                                    mm1Var.g0(ca7Var.k.date, false, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final /* synthetic */ void A0(String str) {
        getStoriesController().q(this.m1, str, new wna(this, (byte) 0));
    }

    public final bra A1(int i) {
        dra z1;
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
        zna znaVar;
        float f;
        float f2;
        ypa[] ypaVarArr = this.n0;
        int i = ypaVarArr[0].F;
        if (i == 13 && (znaVar = this.a0) != null) {
            View currentView = znaVar.n.getCurrentView();
            if (currentView instanceof ps0) {
                ps0 ps0Var = (ps0) currentView;
                ks0 ks0Var = ps0Var.w;
                hs0 hs0Var = ps0Var.f;
                if (ps0Var.a != null && ps0Var.getParent() != null) {
                    if (!ps0Var.b || ps0Var.L) {
                        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                            if (ps0Var.M && !ps0Var.L && motionEvent.getPointerCount() == 2) {
                                ps0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                ps0Var.R = 1.0f;
                                ps0Var.O = motionEvent.getPointerId(0);
                                ps0Var.P = motionEvent.getPointerId(1);
                                hs0Var.N0(false);
                                hs0Var.cancelLongPress();
                                hs0Var.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                View view = (View) ps0Var.getParent();
                                ps0Var.V = (int) ((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view.getX()) - ps0Var.getX());
                                int y = (int) ((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view.getY()) - ps0Var.getY());
                                int i2 = ps0Var.V;
                                Rect rect = ps0Var.W;
                                ps0Var.T = -1;
                                int top = y - hs0Var.getTop();
                                for (int i3 = 0; i3 < hs0Var.getChildCount(); i3++) {
                                    View childAt = hs0Var.getChildAt(i3);
                                    childAt.getHitRect(rect);
                                    if (rect.contains(i2, top)) {
                                        ps0Var.T = RecyclerView.T(childAt);
                                        ps0Var.U = childAt.getTop();
                                    }
                                }
                                ps0Var.N = true;
                            }
                            if (motionEvent.getActionMasked() == 0) {
                                if ((motionEvent.getY() - ((View) ps0Var.getParent()).getY()) - ps0Var.getY() > 0.0f) {
                                    ps0Var.M = true;
                                }
                            }
                        } else if (motionEvent.getActionMasked() == 2 && (ps0Var.L || ps0Var.N)) {
                            int i4 = -1;
                            int i5 = -1;
                            for (int i6 = 0; i6 < motionEvent.getPointerCount(); i6++) {
                                if (ps0Var.O == motionEvent.getPointerId(i6)) {
                                    i4 = i6;
                                }
                                if (ps0Var.P == motionEvent.getPointerId(i6)) {
                                    i5 = i6;
                                }
                            }
                            if (i4 == -1 || i5 == -1) {
                                ps0Var.M = false;
                                ps0Var.N = false;
                                ps0Var.L = false;
                                ps0Var.a();
                                return false;
                            }
                            float hypot = ((float) Math.hypot(motionEvent.getX(i5) - motionEvent.getX(i4), motionEvent.getY(i5) - motionEvent.getY(i4))) / ps0Var.Q;
                            ps0Var.R = hypot;
                            if (!ps0Var.L && (hypot > 1.01f || hypot < 0.99f)) {
                                ps0Var.L = true;
                                boolean z = hypot > 1.0f;
                                ps0Var.S = z;
                                ps0Var.b(z);
                            }
                            if (ps0Var.L) {
                                boolean z3 = ps0Var.S;
                                float f3 = ps0Var.R;
                                if (z3) {
                                    if (f3 >= 1.0f) {
                                        f = ah4.x(2.0f, f3, 1.0f, 1.0f);
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        ps0Var.c = f2;
                                    }
                                    ps0Var.c = 0.0f;
                                    f2 = 0.0f;
                                } else {
                                    if (f3 <= 1.0f) {
                                        f = (1.0f - f3) / 0.5f;
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        ps0Var.c = f2;
                                    }
                                    ps0Var.c = 0.0f;
                                    f2 = 0.0f;
                                }
                                if (f2 == 1.0f) {
                                    int i7 = ps0Var.e;
                                    int ceil = (((int) Math.ceil(ps0Var.T / ps0Var.e)) * i7) + ((int) ((ps0Var.a0.H.C1 / (hs0Var.getMeasuredWidth() - ((int) (hs0Var.getMeasuredWidth() / ps0Var.e)))) * (i7 - 1)));
                                    if (ceil >= ks0Var.b()) {
                                        ceil = ks0Var.b() - 1;
                                    }
                                    ps0Var.T = ceil;
                                }
                                ps0Var.a();
                                if (ps0Var.c == 0.0f) {
                                    ps0Var.S = !ps0Var.S;
                                }
                                ps0Var.b(ps0Var.S);
                                ps0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                hs0Var.invalidate();
                            }
                        } else if ((motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((ps0Var.O == motionEvent.getPointerId(0) && ps0Var.P == motionEvent.getPointerId(1)) || (ps0Var.O == motionEvent.getPointerId(1) && ps0Var.P == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) && ps0Var.L) {
                            ps0Var.N = false;
                            ps0Var.M = false;
                            ps0Var.L = false;
                            ps0Var.a();
                        }
                        return ps0Var.L;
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
                        ypaVarArr[0].h.N0(false);
                        ypaVarArr[0].h.cancelLongPress();
                        ypaVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - ypaVarArr[0].getX());
                        int y3 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - ypaVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y3 - ypaVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < ypaVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = ypaVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                ypaVarArr[0].h.getClass();
                                this.s = RecyclerView.T(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.Y() && this.s == -1) {
                            this.s = (int) (((this.p1[m0(ypaVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / ypaVarArr[0].h.getMeasuredWidth(), 0.0f))) + ypaVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - ypaVarArr[0].getY() > this.i2) {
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
                            max = Math.max(0.0f, Math.min(1.0f, z5 ? ah4.x(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            df9 A1 = m0(this.s1) ? A1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (ypaVarArr[0].h.getMeasuredWidth() - ((int) (ypaVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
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
                        ypaVarArr[0].h.invalidate();
                        ypa ypaVar = ypaVarArr[0];
                        if (ypaVar.G != null) {
                            ypaVar.invalidate();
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

    public final void B0(TL_stories.StoryItem storyItem, geb gebVar) {
        getStoriesController().b(gebVar.a, this.m1, storyItem);
        am.g3(new nx9((Object) this, (Object) gebVar, (byte) 28), 100L);
    }

    public final bra B1(int i) {
        dra z1;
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
                ((xta) t7Var).Y(z5 && r() && (t0(closestTab) || (closestTab == 11 && k0())), z);
            }
            xta xtaVar = this.J;
            if (xtaVar != null) {
                if (z5 && r() && !n0() && h0(closestTab)) {
                    z4 = true;
                }
                xtaVar.Y(z4, z3);
            }
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new yn9(this, storyItem, (byte) 8));
    }

    public final int C1(df9 df9Var) {
        if (df9Var == this.f0) {
            return 8;
        }
        if (df9Var == this.h0) {
            return 9;
        }
        for (dra draVar : this.r2.values()) {
            if (draVar.c == df9Var) {
                return draVar.a;
            }
        }
        return -1;
    }

    public final void D() {
        float abs;
        float measuredWidth;
        ypa[] ypaVarArr = this.n0;
        ypa ypaVar = ypaVarArr[0];
        if (ypaVar == null || ypaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        doa doaVar = this.c0;
        if (doaVar != null) {
            char c = (!m0(ypaVar.F) || ypaVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (ypaVarArr[1].getVisibility() == 0 ? (!m0(ypaVarArr[1].F) || ypaVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = ypaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                doaVar.setTranslationX(measuredWidth);
            } else {
                doaVar.setTranslationX(ypaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(doaVar.getTranslationX()) / doaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < ypaVarArr.length; i++) {
                if (ypaVarArr[i].getVisibility() == 0) {
                    hoa hoaVar = ypaVarArr[i].h;
                    View childAt = hoaVar.getChildCount() == 0 ? null : hoaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (ypaVarArr[i].getTranslationX() / ypaVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.S(childAt)) == 0 ? childAt.getY() - hoaVar.getPaddingTop() : hoaVar.getChildCount() == 0 ? 0.0f : -am.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / am.O(48.0f)));
            float U1 = am.U1(0.9f, 1.0f, l);
            doaVar.setAlpha(l);
            doaVar.setScaleX(U1);
            doaVar.setScaleY(U1);
            doaVar.setTranslationY(this.Q1 + f2);
            f = abs;
        }
        dm3 dm3Var = this.S0;
        if (dm3Var != null) {
            dm3Var.setTranslationY(this.Q1);
        }
        if (this.a2 != f) {
            this.a2 = f;
            invalidate();
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, uz5 uz5Var, geb gebVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(gebVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(gebVar.a, j, storyItem);
            a0 = jh6.a0(null, null, 2131744307, gebVar.b);
        } else {
            meb storiesController = getStoriesController();
            int i = gebVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = jh6.a0(null, null, 2131744067, gebVar.b);
        }
        m41.b0(this.y1).Q(R.raw.contact_check, 36, am.V2(a0)).j();
        uz5Var.v();
    }

    public final int D1(df9 df9Var) {
        if (df9Var == this.g0) {
            return 8;
        }
        if (df9Var == this.i0) {
            return 9;
        }
        for (dra draVar : this.r2.values()) {
            if (draVar.d == df9Var) {
                return draVar.a;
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
        ypa[] ypaVarArr = this.n0;
        if (!z) {
            if (Math.abs(ypaVarArr[1].getTranslationX()) < 1.0f) {
                ypaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                ypaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            X0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(ypaVarArr[0].getTranslationX()) < 1.0f) {
            ypaVarArr[0].setTranslationX(0.0f);
            ypaVarArr[1].setTranslationX(ypaVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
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
        ypa[] ypaVarArr;
        ypa[] ypaVarArr2;
        t7 t7Var;
        rf9 rf9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        rf9 rf9Var2;
        int i;
        byte b;
        int i2;
        boolean z6;
        rf9 rf9Var3;
        int i3;
        int i4;
        boolean z7;
        rf9 rf9Var4;
        aoa aoaVar = this.b0;
        if (aoaVar != null) {
            aoaVar.j();
        }
        int i5 = 0;
        while (true) {
            ypaVarArr = this.n0;
            if (i5 >= ypaVarArr.length) {
                break;
            }
            ypaVarArr[i5].h.G0();
            i5++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ypaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = am.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        df9 adapter = ypaVarArr[z ? 1 : 0].h.getAdapter();
        df9 df9Var = this.f0;
        a06 a06Var = this.e0;
        if (adapter == df9Var) {
            a06Var.h(null);
        }
        boolean z8 = this.Y0;
        qta qtaVar = this.I;
        spa spaVar = this.G1;
        a aVar = this.H;
        nqa nqaVar = this.Q;
        t7 t7Var2 = this.q0;
        int i6 = 100;
        if (z8 && this.X0) {
            ypa ypaVar = ypaVarArr[z ? 1 : 0];
            if (ypaVar.f == null) {
                ypaVar.f = new rf9();
            }
            ypa ypaVar2 = ypaVarArr[z ? 1 : 0];
            rf9 rf9Var5 = ypaVar2.f;
            qqa qqaVar = this.V;
            wpa wpaVar = this.m0;
            aqa aqaVar = this.k0;
            aqa aqaVar2 = this.l0;
            aqa aqaVar3 = this.j0;
            if (z) {
                int i7 = ypaVar2.F;
                if (i7 != 0) {
                    rf9Var4 = rf9Var5;
                    if (i7 != 2 && i7 != 5 && i7 != 6 && (i7 != 7 || spaVar.Y())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i8 = ypaVarArr[z ? 1 : 0].F;
                        if (i8 == 1) {
                            if (aqaVar3 != null) {
                                aqaVar3.G(obj, false);
                                if (adapter != aqaVar3) {
                                    h1(adapter);
                                    ypaVarArr[z ? 1 : 0].h.setAdapter(aqaVar3);
                                }
                            }
                        } else if (i8 == 3) {
                            if (aqaVar2 != null) {
                                aqaVar2.G(obj, false);
                                if (adapter != aqaVar2) {
                                    h1(adapter);
                                    ypaVarArr[z ? 1 : 0].h.setAdapter(aqaVar2);
                                }
                            }
                        } else if (i8 == 4) {
                            if (aqaVar != null) {
                                aqaVar.G(obj, false);
                                if (adapter != aqaVar) {
                                    h1(adapter);
                                    ypaVarArr[z ? 1 : 0].h.setAdapter(aqaVar);
                                }
                            }
                        } else if (i8 == 7) {
                            if (wpaVar != null) {
                                wpaVar.F(obj, false);
                                if (adapter != wpaVar) {
                                    h1(adapter);
                                    ypaVarArr[z ? 1 : 0].h.setAdapter(wpaVar);
                                }
                            }
                        } else if (i8 == 11) {
                            if (qqaVar != null) {
                                qqaVar.E(this.Z0, obj);
                                if (adapter != qqaVar) {
                                    h1(adapter);
                                    ypaVarArr[z ? 1 : 0].h.setAdapter(qqaVar);
                                }
                            }
                        } else if (i8 == 15 && nqaVar != null && adapter != nqaVar) {
                            h1(adapter);
                            hoa hoaVar = ypaVarArr[z ? 1 : 0].h;
                            nqaVar.r = hoaVar;
                            hoaVar.setAdapter(nqaVar);
                        }
                    }
                }
                this.Y0 = false;
                woa woaVar = this.M0;
                if (woaVar != null) {
                    woaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            rf9Var4 = rf9Var5;
            if (ypaVar2.h != null) {
                int i9 = ypaVar2.F;
                if (i9 == 1) {
                    if (adapter != aqaVar3) {
                        h1(adapter);
                        ypaVarArr[z ? 1 : 0].h.setAdapter(aqaVar3);
                    }
                    aqaVar3.f();
                } else if (i9 == 3) {
                    if (adapter != aqaVar2) {
                        h1(adapter);
                        ypaVarArr[z ? 1 : 0].h.setAdapter(aqaVar2);
                    }
                    aqaVar2.f();
                } else if (i9 == 4) {
                    if (adapter != aqaVar) {
                        h1(adapter);
                        ypaVarArr[z ? 1 : 0].h.setAdapter(aqaVar);
                    }
                    aqaVar.f();
                } else if (i9 == 7) {
                    if (adapter != wpaVar) {
                        h1(adapter);
                        ypaVarArr[z ? 1 : 0].h.setAdapter(wpaVar);
                    }
                    wpaVar.f();
                } else if (i9 == 11) {
                    if (adapter != qqaVar) {
                        h1(adapter);
                        ypaVarArr[z ? 1 : 0].h.setAdapter(qqaVar);
                    }
                    qqaVar.f();
                }
            }
            ypaVarArr2 = ypaVarArr;
            t7Var = t7Var2;
            rf9Var3 = rf9Var4;
            b = 4;
            z5 = false;
            z6 = false;
            i2 = 8;
        } else {
            ypa ypaVar3 = ypaVarArr[z ? 1 : 0];
            if (ypaVar3.e == null) {
                ypaVar3.e = new rf9();
            }
            ypa ypaVar4 = ypaVarArr[z ? 1 : 0];
            rf9 rf9Var6 = ypaVar4.e;
            ypaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i10 = ypaVarArr[z ? 1 : 0].F;
            if (i10 == 8 || x0(i10)) {
                layoutParams.topMargin = am.M(M0());
            }
            hoa hoaVar2 = ypaVarArr[z ? 1 : 0].h;
            int paddingLeft = hoaVar2.getPaddingLeft();
            ypa ypaVar5 = ypaVarArr[z ? 1 : 0];
            ypaVarArr2 = ypaVarArr;
            hoa hoaVar3 = ypaVar5.h;
            int V = V(ypaVar5.F);
            hoaVar3.i3 = V;
            int paddingRight = ypaVarArr2[z ? 1 : 0].h.getPaddingRight();
            hoa hoaVar4 = ypaVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            hoaVar4.j3 = U;
            hoaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i11 = ypaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            df9 df9Var2 = this.N;
            rpa rpaVar = this.S;
            pqa pqaVar = this.U;
            View view = this.a0;
            kpa kpaVar = this.W;
            t7Var = t7Var2;
            tqa[] tqaVarArr = this.w1;
            if (i11 == 0) {
                df9 df9Var3 = this.K;
                if (adapter != df9Var3) {
                    h1(adapter);
                    ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var3);
                }
                int i12 = -am.M(1.0f);
                layoutParams.rightMargin = i12;
                layoutParams.leftMargin = i12;
                tqa tqaVar = tqaVarArr[0];
                boolean z9 = tqaVar.h && !tqaVar.e.isEmpty();
                i6 = iArr[0];
                ypaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                rf9Var = tqaVarArr[0].x;
                z5 = z9;
                z3 = false;
            } else {
                if (i11 == 1) {
                    tqa tqaVar2 = tqaVarArr[1];
                    z4 = tqaVar2.h && !tqaVar2.e.isEmpty();
                    if (adapter != df9Var2) {
                        h1(adapter);
                        ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var2);
                    }
                } else if (i11 == 2) {
                    tqa tqaVar3 = tqaVarArr[2];
                    z4 = tqaVar3.h && !tqaVar3.e.isEmpty();
                    df9 df9Var4 = this.O;
                    if (adapter != df9Var4) {
                        h1(adapter);
                        ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var4);
                    }
                } else {
                    if (i11 == 3) {
                        df9 df9Var5 = this.M;
                        if (adapter != df9Var5) {
                            h1(adapter);
                            ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var5);
                        }
                    } else if (i11 == 4) {
                        tqa tqaVar4 = tqaVarArr[4];
                        z4 = tqaVar4.h && !tqaVar4.e.isEmpty();
                        df9 df9Var6 = this.P;
                        if (adapter != df9Var6) {
                            h1(adapter);
                            ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var6);
                        }
                    } else {
                        if (i11 == 5) {
                            df9 df9Var7 = this.R;
                            if (adapter != df9Var7) {
                                h1(adapter);
                                ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var7);
                            }
                        } else if (i11 == 15) {
                            if (adapter != nqaVar) {
                                h1(adapter);
                                hoa hoaVar5 = ypaVarArr2[z ? 1 : 0].h;
                                nqaVar.r = hoaVar5;
                                hoaVar5.setAdapter(nqaVar);
                            }
                        } else if (i11 == 6) {
                            if (adapter != rpaVar) {
                                h1(adapter);
                                ypaVarArr2[z ? 1 : 0].h.setAdapter(rpaVar);
                            }
                        } else if (i11 == 7) {
                            df9 df9Var8 = this.d0;
                            if (adapter != df9Var8) {
                                h1(adapter);
                                ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var8);
                            }
                        } else if (m0(i11)) {
                            df9 A1 = A1(ypaVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                ypaVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                ypaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            ypa ypaVar6 = ypaVarArr2[z ? 1 : 0];
                            if (ypaVar6.F != 9) {
                                a06Var.h(ypaVar6.h);
                            }
                            i6 = iArr[1];
                        } else {
                            int i13 = ypaVarArr2[z ? 1 : 0].F;
                            if (i13 == 10) {
                                df9 df9Var9 = this.T;
                                if (adapter != df9Var9) {
                                    h1(adapter);
                                    ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var9);
                                }
                            } else if (i13 == 11) {
                                if (adapter != pqaVar) {
                                    h1(adapter);
                                    ypaVarArr2[z ? 1 : 0].h.setAdapter(pqaVar);
                                    a06 a06Var2 = pqaVar.w;
                                    hoa hoaVar6 = ypaVarArr2[z ? 1 : 0].h;
                                    pqaVar.s = hoaVar6;
                                    a06Var2.h(hoaVar6);
                                }
                                rf9Var = pqaVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i13 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    ypaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (kpaVar.getParent() != ypaVarArr2[z ? 1 : 0]) {
                                    am.E2(kpaVar);
                                    ypaVarArr2[z ? 1 : 0].addView(kpaVar, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(am.M(56.0f) + this.i2, kpaVar);
                                }
                            } else if (i13 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    ypaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != ypaVarArr2[z ? 1 : 0]) {
                                    am.E2(view);
                                    ypaVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i13 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    ypaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (aoaVar != null && aoaVar.getParent() != ypaVarArr2[z ? 1 : 0]) {
                                    am.E2(aoaVar);
                                    ypaVarArr2[z ? 1 : 0].addView(aoaVar);
                                    ypaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        rf9Var = rf9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    rf9Var = rf9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                rf9Var = rf9Var6;
                z3 = true;
            }
            N1(ypaVarArr2[z ? 1 : 0]);
            if (z3) {
                ypaVarArr2[z ? 1 : 0].h.setSections(false);
                rf9Var2 = rf9Var;
            } else {
                hoa hoaVar7 = ypaVarArr2[z ? 1 : 0].h;
                hoaVar7.getClass();
                rf9Var2 = rf9Var;
                hxb.l(hoaVar7, 20, jwb.i6, hoaVar7.o2);
                hoaVar7.U2 = false;
                hoaVar7.I2 = null;
                hoaVar7.J2 = null;
                hoaVar7.M2 = 0.0f;
                hoaVar7.N2 = null;
                hoaVar7.O2 = null;
                hoaVar7.K2 = null;
                ke9 ke9Var = hoaVar7.H2;
                if (ke9Var != null) {
                    hoaVar7.t0(ke9Var);
                    hoaVar7.H2 = null;
                }
                jl0 jl0Var = hoaVar7.S2;
                if (jl0Var != null) {
                    hoaVar7.t0(jl0Var);
                    hoaVar7.S2 = null;
                }
            }
            M1(ypaVarArr2[z ? 1 : 0]);
            ypa ypaVar7 = ypaVarArr2[z ? 1 : 0];
            int i14 = ypaVar7.F;
            hoa hoaVar8 = ypaVar7.h;
            if (i14 == 11) {
                hoaVar8.setItemAnimator(ypaVar7.d);
            } else {
                hoaVar8.setItemAnimator(null);
                if (pqaVar != null && ypaVarArr2[z ? 1 : 0].h == pqaVar.s) {
                    a06 a06Var3 = pqaVar.w;
                    pqaVar.s = null;
                    a06Var3.h(null);
                }
            }
            if (kpaVar != null && ypaVarArr2[z ? 1 : 0].F != 12 && kpaVar.getParent() == ypaVarArr2[z ? 1 : 0]) {
                kpaVar.a.onRemoveFromParent();
                ypaVarArr2[z ? 1 : 0].removeView(kpaVar);
            }
            if (view != null && ypaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                ypa ypaVar8 = ypaVarArr2[z ? 1 : 0];
                if (parent == ypaVar8) {
                    ypaVar8.removeView(view);
                }
            }
            if (aoaVar != null && ypaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = aoaVar.getParent();
                ypa ypaVar9 = ypaVarArr2[z ? 1 : 0];
                if (parent2 == ypaVar9) {
                    ypaVar9.removeView(aoaVar);
                }
            }
            int i15 = ypaVarArr2[z ? 1 : 0].F;
            if (i15 != 0 && i15 != 11 && !m0(i15) && (i3 = ypaVarArr2[z ? 1 : 0].F) != 2 && i3 != 5 && i3 != 6 && ((i3 != 7 || spaVar.Y()) && (i4 = ypaVarArr2[z ? 1 : 0].F) != 10 && i4 != 13 && i4 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (!(qtaVar != null ? qtaVar.N : aVar.o0)) {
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
            int i16 = ypaVarArr2[z ? 1 : 0].F;
            if (i16 == 6) {
                if (!rpaVar.e && !rpaVar.h && rpaVar.d.isEmpty()) {
                    rpaVar.E(0L);
                }
            } else if (i16 != 7) {
                if (m0(i16)) {
                    bra A12 = A1(ypaVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        feb febVar = A12.s;
                        A12.Q();
                        ypaVarArr2[z ? 1 : 0].w.e(febVar != null && (febVar.k() || (f0() && febVar.g() > 0)), z);
                        z5 = (febVar == null || febVar.g() <= 0 || u0()) ? false : true;
                    }
                } else {
                    int i17 = ypaVarArr2[z ? 1 : 0].F;
                    if (i17 != 10 && i17 != 11 && i17 != 12 && i17 != 13 && i17 != 14) {
                        if (i17 == 15) {
                            i17 = 8;
                        }
                        tqa tqaVar5 = tqaVarArr[i17];
                        if (!tqaVar5.g && !tqaVar5.i[0] && tqaVar5.a.isEmpty()) {
                            tqaVarArr[i17].g = true;
                            df9Var2.f();
                            if (i17 == 0) {
                                byte b2 = tqaVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar.getClassGuid(), tqaVarArr[i].p, null, null);
                            }
                            i = i17;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar2.getClassGuid(), tqaVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i18 = ypaVarArr2[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                b = 4;
                ypa ypaVar10 = ypaVarArr2[z ? 1 : 0];
                toa toaVar = ypaVar10.w;
                boolean x0 = x0(ypaVar10.F);
                int x1 = x1(ypaVarArr2[z ? 1 : 0].F);
                lf0 lf0Var = toaVar.b;
                l61 l61Var = toaVar.f;
                lf0Var.setVisibility((x0 || v0() || o0()) ? 8 : 0);
                if (x0) {
                    l61Var.setVisibility(0);
                    l61Var.h(jh6.M0(2131744381, null), false);
                    i2 = 8;
                } else if (v0()) {
                    i2 = 8;
                    l61Var.setVisibility(8);
                } else {
                    i2 = 8;
                    toaVar.setStickerType(11);
                    l61Var.setVisibility(!u0() ? 0 : 8);
                    l61Var.h(g(), false);
                }
                xxa xxaVar = toaVar.d;
                if (x0) {
                    xxaVar.setText(jh6.M0(2131744359, null));
                    toaVar.e.setText(jh6.M0(2131744360, null));
                } else {
                    xxaVar.setText(jh6.M0(!u0() ? w0() ? 2131747838 : 2131747809 : 2131747866, null));
                    toaVar.e.setText(w0() ? jh6.M0(2131747810, null) : "");
                }
                l61Var.setOnClickListener(new k19(this, x0, x1, (byte) 1));
            } else {
                ypa ypaVar11 = ypaVarArr2[z ? 1 : 0];
                if (ypaVar11.F == 9) {
                    if (v0()) {
                        ypaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        ypaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        ypaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        ypaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        ypaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        ypaVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    ypaVarArr2[z ? 1 : 0].w.d.setText(jh6.M0(2131747908, null));
                    ypaVarArr2[z ? 1 : 0].w.e.setText(w0() ? jh6.M0(2131747909, null) : "");
                    b = 4;
                    ypaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new dna(this, b));
                    i2 = 8;
                } else {
                    b = 4;
                    ypaVar11.w.b.setVisibility(0);
                    ypaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    ypaVarArr2[z ? 1 : 0].w.d.setText(jh6.M0(2131747829, null));
                    ypaVarArr2[z ? 1 : 0].w.e.setText(jh6.M0(2131745463, null));
                    i2 = 8;
                    ypaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z6 = false;
            ypaVarArr2[z ? 1 : 0].h.setVisibility(0);
            rf9Var3 = rf9Var2;
        }
        int i19 = i6;
        ypa ypaVar12 = ypaVarArr2[z ? 1 : 0];
        ypaVar12.b = z5;
        I1(ypaVar12, z6);
        ypaVarArr2[z ? 1 : 0].x.x1(i19);
        ypaVarArr2[z ? 1 : 0].h.c0();
        if (rf9Var3 != null) {
            ypaVarArr2[z ? 1 : 0].h.setRecycledViewPool(rf9Var3);
            ypaVarArr2[z ? 1 : 0].n.setRecycledViewPool(rf9Var3);
        }
        if (this.A0 == 2) {
            if (qtaVar != null ? qtaVar.N : aVar.o0) {
                this.C0 = true;
                if (qtaVar != null) {
                    qtaVar.x(true);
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
        zna znaVar = this.a0;
        if (znaVar != null) {
            znaVar.h();
            znaVar.j();
        }
        p1(false);
        O1(z);
        pqa pqaVar = this.U;
        if (pqaVar != null) {
            pqaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        hz8 hz8Var = new hz8((Object) this, i, (Object) storyItem, (byte) 10);
        meb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        m41.b0(this.y1).K(R.raw.chats_archived, am.V2(jh6.G(1, "StoryRemovedFromAlbumTitle", str)), jh6.M0(2131743459, null), hz8Var).j();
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
            am.D3(f, c8Var, null);
        }
    }

    public final t7 G(Context context, int i, int i2, String str) {
        t7 t7Var;
        qta qtaVar = this.I;
        if (qtaVar != null) {
            t7Var = qtaVar.A().a(i, i2);
        } else {
            int i3 = jwb.z8;
            int e0 = e0(i3);
            int i4 = jwb.y8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(am.M(54.0f), -1));
            this.Q0.add(t7Var2);
            ca9 iconView = t7Var2.getIconView();
            ewb ewbVar = this.I1;
            if (iconView != null) {
                hxb.s(t7Var2.getIconView(), i4, ewbVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                dxb M = hxb.M(i3);
                t7Var2.setBackground(background);
                hxb.j(t7Var2, background, null, M, ewbVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new kb(this, i, (byte) 7));
        return t7Var;
    }

    public final /* synthetic */ void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        m41.b0(this.y1).G(R.raw.chats_archived, 5000, jh6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(jwb.y8);
                int e02 = e0(jwb.z8);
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
                            jwb.H1(t7Var.getBackground(), e02, true);
                        }
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    public final /* synthetic */ void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new cna(this, (byte) 14));
            return;
        }
        jpa jpaVar = this.K;
        if (jpaVar != null) {
            jpaVar.f();
        }
        rqa rqaVar = this.N;
        if (rqaVar != null) {
            rqaVar.f();
        }
        rqa rqaVar2 = this.O;
        if (rqaVar2 != null) {
            rqaVar2.f();
        }
        sqa sqaVar = this.M;
        if (sqaVar != null) {
            sqaVar.X(false);
        }
        rqa rqaVar3 = this.P;
        if (rqaVar3 != null) {
            rqaVar3.f();
        }
        nqa nqaVar = this.Q;
        if (nqaVar != null) {
            nqaVar.f();
        }
        tpa tpaVar = this.R;
        if (tpaVar != null) {
            tpaVar.f();
        }
        mpa mpaVar = this.f0;
        if (mpaVar != null) {
            mpaVar.f();
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            ((dra) it.next()).c.f();
        }
    }

    public boolean I() {
        return this instanceof dk5;
    }

    public final void I0(int i, long j) {
        beb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        geb gebVar = (geb) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = li7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = gebVar.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(ypa ypaVar, boolean z) {
        boolean z3 = ypaVar.b && this.d;
        fe9 fastScroll = ypaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = ypaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            ypaVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<fe9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new ri4(fastScroll));
                ypaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<fe9, Float>) property, fastScroll.getAlpha(), 1.0f);
            ypaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final void J() {
        aoa aoaVar = this.b0;
        if (aoaVar != null && aoaVar.h()) {
            z19 currentPage = aoaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            aoaVar.m(false, false);
        }
        doa doaVar = this.c0;
        if (doaVar == null || !doaVar.f) {
            return;
        }
        v1(false);
    }

    public final void J0(int i, String str, long j) {
        beb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((geb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = li7.s1(i2).j1(A.b);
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
                int i = jwb.z8;
                pg0 f0 = jwb.f0(e0(i), 5, -1);
                dxb M = hxb.M(i);
                t7Var.setBackground(f0);
                hxb.j(t7Var, f0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        ypa[] ypaVarArr = this.n0;
        motionEvent.offsetLocation(x - ypaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - ypaVarArr[0].getY()) - ypaVarArr[0].h.getFastScroll().getY());
        return ypaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        if (j != 0 || u0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = y2[i];
            tqa[] tqaVarArr = this.w1;
            if (tqaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (fi3.B(j2)) {
                return;
            }
            tqaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = tqaVarArr[i2].q;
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
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new at6(this, tqaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void K1() {
        aoa aoaVar = this.b0;
        if (aoaVar != null) {
            int M = am.M(48.0f) + this.i2;
            dm3 dm3Var = this.S0;
            aoaVar.setPaddingTop(M + (dm3Var != null ? (int) dm3Var.c(am.M(7.0f)) : 0));
        }
    }

    public final boolean L(int i) {
        tqa[] tqaVarArr = this.x1.n;
        if (tqaVarArr == null) {
            return false;
        }
        tqa[] tqaVarArr2 = this.w1;
        if (i == 0) {
            tqa tqaVar = tqaVarArr2[i];
            if (!tqaVar.h) {
                int[] iArr = tqaVar.f;
                int[] iArr2 = tqaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = tqaVarArr2[i].f;
            int[] iArr4 = tqaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        tqaVarArr2[i].a.addAll(tqaVarArr[i].a);
        tqaVarArr2[i].c.addAll(tqaVarArr[i].c);
        for (Map.Entry entry : tqaVarArr[i].d.entrySet()) {
            tqaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            tqaVarArr2[i].b[i2] = tqaVarArr[i].b[i2].clone();
            tqa tqaVar2 = tqaVarArr2[i];
            int[] iArr5 = tqaVar2.j;
            tqa tqaVar3 = tqaVarArr[i];
            iArr5[i2] = tqaVar3.j[i2];
            tqaVar2.i[i2] = tqaVar3.i[i2];
        }
        tqaVarArr2[i].e.addAll(tqaVarArr[i].e);
        return !tqaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        tqa[] tqaVarArr = this.w1;
        if (i == 0) {
            byte b = tqaVarArr[0].q;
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
        tqaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, tqaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), tqaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        aoa aoaVar;
        doa doaVar;
        C(true, true);
        ca9 ca9Var = this.v0;
        if (ca9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((aoaVar = this.b0) == null || !aoaVar.h()) && ((doaVar = this.c0) == null || !doaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        ca9Var.setAlpha(f);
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
    public final boolean M(int i, cqa cqaVar) {
        final ?? r14;
        cqa cqaVar2;
        cqa cqaVar3;
        feb febVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        zna znaVar;
        ?? r13;
        String str;
        c8 c8Var;
        boolean z;
        cqa cqaVar4;
        c8 c8Var2;
        c8 c8Var3;
        dra z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        li7 s1 = li7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b = 3;
        byte b2 = 2;
        byte b3 = 0;
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i2 = z1.b;
            cqaVar.T(R.drawable.menu_add_stories, new hna(this, i2, b3), jh6.M0(2131744374, null), false, true);
            h(cqaVar, eVar, this.m1, i2);
            cqaVar.T(R.drawable.tabs_reorder, new hna(this, i2, b2), jh6.M0(2131744366, null), false, true);
            cqaVar.T(R.drawable.msg_delete, new hna(this, i2, b), jh6.M0(2131744372, null), true, true);
            cqaVar.B();
            i(cqaVar);
            return true;
        }
        byte b4 = 13;
        byte b5 = 5;
        byte b6 = 8;
        if (i == 14) {
            aoa aoaVar = this.b0;
            if (aoaVar != null) {
                z19 currentPage = aoaVar.getCurrentPage();
                f5b f5bVar = currentPage == null ? null : currentPage.e;
                if (f5bVar != null) {
                    long j2 = aoaVar.c;
                    int i3 = aoaVar.b;
                    boolean w = j2 == djc.h(i3).e() ? true : j2 >= 0 ? false : ve2.w(5, li7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (f5bVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = cqaVar.T(R.drawable.menu_sort_value, new nx9((Object) f5bVar, (Object) runnableArr, (byte) 27), jh6.M0(2131750150, null), false, false);
                        z = true;
                    }
                    if (aoaVar.b()) {
                        cqaVar.T(R.drawable.menu_folder_add, new cna(this, (byte) 12), jh6.M0(2131750051, str), false, true);
                        z = true;
                    }
                    if (aoaVar.e.h()) {
                        if (!f5bVar.i().isEmpty() || currentPage.d) {
                            cqaVar.T(R.drawable.tabs_reorder, new cna(this, b4), jh6.M0(2131749985, str), false, true);
                            cqaVar4 = cqaVar;
                        } else {
                            cqaVar4 = cqaVar;
                        }
                        z = true;
                    } else {
                        cqaVar4 = cqaVar;
                    }
                    if (z) {
                        cqaVar4.B();
                    }
                    c8 E = cqaVar4.E(jh6.M0(2131750148, str));
                    c8 E2 = cqaVar4.E(jh6.M0(2131750152, str));
                    c8 E3 = cqaVar4.E(jh6.M0(2131750147, str));
                    c8 E4 = cqaVar4.E(jh6.M0(2131750149, str));
                    if (w) {
                        cqaVar4.B();
                        c8 E5 = cqaVar4.E(jh6.M0(2131750154, str));
                        c8Var3 = cqaVar4.E(jh6.M0(2131750153, str));
                        c8Var2 = E5;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    f5b f5bVar2 = f5bVar;
                    v9a v9aVar = new v9a(c8Var, f5bVar2, E, E2, E3, E4, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = v9aVar;
                    v9aVar.run();
                    d29.l(E, f5bVar2, runnableArr[0], 1);
                    d29.l(E2, f5bVar2, runnableArr[0], 2);
                    d29.l(E3, f5bVar2, runnableArr[0], 4);
                    d29.l(E4, f5bVar2, runnableArr[0], 8);
                    if (w) {
                        d29.l(c8Var4, f5bVar2, runnableArr[0], 256);
                        d29.l(c8Var5, f5bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (znaVar = this.a0) == null) {
            byte b7 = 11;
            if (i == 11) {
                cqaVar.T(R.drawable.msg_discussion, new cna(this, (byte) 9), jh6.M0(2131745520, null), false, true);
                cqaVar.B();
                cqaVar.T(R.drawable.msg_home, new cna(this, (byte) 10), jh6.M0(2131754383, null), false, true);
                cqaVar.T(R.drawable.msg_delete, new cna(this, b7), jh6.M0(2131751549, null), false, true);
                return true;
            }
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                cqaVar2 = cqaVar;
                cqaVar2.T(R.drawable.menu_album_add, new cna(this, (byte) 3), jh6.M0(2131744383, null), false, true);
                cqaVar2.B();
            } else {
                cqaVar2 = cqaVar;
                r14 = 1;
            }
            i(cqaVar2);
            if (fi3.B(j)) {
                return r14;
            }
            if (X1 != null && X1.bot) {
                return r14;
            }
            cqaVar2.T(R.drawable.msg_calendar2, new hna(this, i, r14), jh6.M0(2131752617, null), false, true);
            if (this.g1 == null || w0() || (M0 = li7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                cqaVar3 = cqaVar;
            } else {
                cqaVar3 = cqaVar;
                cqaVar3.T(R.drawable.msg_archive, new cna(this, (byte) 4), jh6.M0(2131747468, null), false, true);
            }
            tqa[] tqaVarArr = this.w1;
            if (!m0) {
                tqa tqaVar = tqaVarArr[0];
                if (!tqaVar.w || !tqaVar.v) {
                    boolean[] zArr = tqaVar.i;
                    if (zArr[0] && zArr[r14] && tqaVar.l) {
                        return r14;
                    }
                }
            }
            cqaVar3.B();
            final c8 E6 = cqaVar3.E(jh6.M0(2131748380, null));
            final c8 E7 = cqaVar3.E(jh6.M0(2131748379, null));
            if (!m0) {
                final byte b8 = 0;
                byte b9 = tqaVarArr[0].q;
                E6.setChecked((b9 == 0 || b9 == r14) ? r14 : false);
                byte b10 = tqaVarArr[0].q;
                E7.setChecked((b10 == 0 || b10 == 2) ? r14 : false);
                E6.setOnClickListener(new View.OnClickListener(this) { // from class: jna
                    public final /* synthetic */ era b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b8;
                        final c8 c8Var6 = E7;
                        final c8 c8Var7 = E6;
                        final era eraVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                eraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: mna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b13 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        era eraVar2 = eraVar;
                                        switch (b13) {
                                            case 0:
                                                eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                eraVar2.y();
                                                break;
                                            default:
                                                eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                eraVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                eraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: mna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        era eraVar2 = eraVar;
                                        switch (b132) {
                                            case 0:
                                                eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                eraVar2.y();
                                                break;
                                            default:
                                                eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                eraVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                E7.setOnClickListener(new View.OnClickListener(this) { // from class: jna
                    public final /* synthetic */ era b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = r14;
                        final c8 c8Var6 = E6;
                        final c8 c8Var7 = E7;
                        final era eraVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                eraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: mna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        era eraVar2 = eraVar;
                                        switch (b132) {
                                            case 0:
                                                eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                eraVar2.y();
                                                break;
                                            default:
                                                eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                eraVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                eraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: mna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        era eraVar2 = eraVar;
                                        switch (b132) {
                                            case 0:
                                                eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                eraVar2.y();
                                                break;
                                            default:
                                                eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                eraVar2.y();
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
            final bra A1 = A1(i);
            if (A1 != null && (febVar = A1.s) != null) {
                E6.setChecked(febVar.n);
                E7.setChecked(A1.s.o);
            }
            final byte b11 = 0;
            E6.setOnClickListener(new View.OnClickListener(this) { // from class: ina
                public final /* synthetic */ era b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b12 = b11;
                    final bra braVar = A1;
                    final c8 c8Var6 = E7;
                    final c8 c8Var7 = E6;
                    era eraVar = this.b;
                    switch (b12) {
                        case 0:
                            final byte b13 = 0;
                            eraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: kna
                                @Override // java.lang.Runnable
                                public final void run() {
                                    feb febVar2;
                                    feb febVar3;
                                    byte b14 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    bra braVar2 = braVar;
                                    switch (b14) {
                                        case 0:
                                            if (braVar2 != null && (febVar2 = braVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                febVar2.n = z3;
                                                febVar2.o = z4;
                                                febVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (braVar2 != null && (febVar3 = braVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                febVar3.n = z5;
                                                febVar3.o = z6;
                                                febVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            eraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: kna
                                @Override // java.lang.Runnable
                                public final void run() {
                                    feb febVar2;
                                    feb febVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    bra braVar2 = braVar;
                                    switch (b142) {
                                        case 0:
                                            if (braVar2 != null && (febVar2 = braVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                febVar2.n = z3;
                                                febVar2.o = z4;
                                                febVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (braVar2 != null && (febVar3 = braVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                febVar3.n = z5;
                                                febVar3.o = z6;
                                                febVar3.d(true);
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
            E7.setOnClickListener(new View.OnClickListener(this) { // from class: ina
                public final /* synthetic */ era b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b122 = b12;
                    final bra braVar = A1;
                    final c8 c8Var6 = E6;
                    final c8 c8Var7 = E7;
                    era eraVar = this.b;
                    switch (b122) {
                        case 0:
                            final byte b13 = 0;
                            eraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: kna
                                @Override // java.lang.Runnable
                                public final void run() {
                                    feb febVar2;
                                    feb febVar3;
                                    byte b142 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    bra braVar2 = braVar;
                                    switch (b142) {
                                        case 0:
                                            if (braVar2 != null && (febVar2 = braVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                febVar2.n = z3;
                                                febVar2.o = z4;
                                                febVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (braVar2 != null && (febVar3 = braVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                febVar3.n = z5;
                                                febVar3.o = z6;
                                                febVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            eraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: kna
                                @Override // java.lang.Runnable
                                public final void run() {
                                    feb febVar2;
                                    feb febVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    bra braVar2 = braVar;
                                    switch (b142) {
                                        case 0:
                                            if (braVar2 != null && (febVar2 = braVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                febVar2.n = z3;
                                                febVar2.o = z4;
                                                febVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (braVar2 != null && (febVar3 = braVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                febVar3.n = z5;
                                                febVar3.o = z6;
                                                febVar3.d(true);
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
        int itemsCount = znaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().n4.C2.f()) {
            String M02 = jh6.M0(2131746375, null);
            cna cnaVar = new cna(this, b5);
            r13 = 0;
            cqaVar.T(R.drawable.msg_addbot, cnaVar, M02, false, true);
        } else {
            r13 = 0;
        }
        if (itemsCount > 1 && !znaVar.d()) {
            cqaVar.T(R.drawable.tabs_reorder, new cna(this, (byte) 6), jh6.M0(2131746348, r13), false, true);
        }
        if (itemsCount > 0) {
            cqaVar.T(R.drawable.msg_select, new cna(this, (byte) 7), jh6.M0(znaVar.d() ? 2131746346 : 2131746347, r13), false, true);
        }
        if (!TextUtils.isEmpty(znaVar.getCurrentLang())) {
            cqaVar.T(R.drawable.msg_delete, new cna(this, b6), jh6.a0(r13, r13, 2131746349, xbc.F0(znaVar.getCurrentLang(), r13, r13, false)), true, true);
            return true;
        }
        return true;
    }

    public int M0() {
        return 0;
    }

    public final void M1(ypa ypaVar) {
        boolean g1 = ypaVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                ypaVar.h.setSectionsDrawBackground(false);
                hoa hoaVar = ypaVar.h;
                hoaVar.setSectionsBackgroundDrawer(new n4a(this, hoaVar, (byte) 5));
            }
            ypaVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                ypaVar.h.setSectionsDrawBackground(this.h2);
            }
            ypaVar.setDrawPageBackground((!this.h2 || g1 || ypaVar.F == 15) ? false : true);
        }
        if (ypaVar.F != 15) {
            ypaVar.setClipToOutline(false);
            ypaVar.setBackground(null);
            ypaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = ypaVar.P;
        if (drawable == null) {
            drawable = ypaVar.getBackground();
        }
        Drawable d = gu8.d(drawable, this.y1.getCurrentAccount(), this.m1, jwb.I.o());
        if (this.h2) {
            ypaVar.setBackground(null);
            ypaVar.setClipToOutline(false);
            ypaVar.setWallpaper(d);
        } else {
            ypaVar.setWallpaper(null);
            ypaVar.setBackground(d);
            ypaVar.setOutlineProvider(new rj((byte) 17));
            ypaVar.setClipToOutline(true);
        }
    }

    public final void N(int i, ye9 ye9Var, boolean z) {
        eqa eqaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((pa6) ye9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    eqaVar = null;
                    break;
                } else {
                    if (K0 <= ((eqa) arrayList.get(i2)).b) {
                        eqaVar = (eqa) arrayList.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (eqaVar == null) {
                eqaVar = (eqa) j10.g(1, arrayList);
            }
            if (eqaVar != null) {
                z0(i, eqaVar.d, eqaVar.b + 1, z);
            }
        }
    }

    public final void N1(ypa ypaVar) {
        int i = ypaVar.F;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = b1f.d(-1, -1.0f, ru7.D1, f, f2, f3, f3);
        d.topMargin = Z(ypaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = ypaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        ypaVar.s.setLayoutParams(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        ypa[] ypaVarArr;
        ypa ypaVar;
        int i;
        df9 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                ypaVarArr = this.n0;
                if (i2 >= ypaVarArr.length) {
                    ypaVar = null;
                    break;
                }
                ypaVar = ypaVarArr[i2];
                if (ypaVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (ypaVar != null) {
                boolean m0 = m0(ypaVar.F);
                float f = this.q1;
                tqa[] tqaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            tqaVarArr[0].g(false);
                        }
                        ypaVar.n.setVisibility(8);
                        ypaVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new yoa(this, ypaVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new pr1(this, z, m0 ? 1 : 0, ypaVar));
                    ofFloat.setInterpolator(r63.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                    return;
                }
                this.r1 = false;
                int i3 = this.t1;
                int[] iArr = this.p1;
                iArr[m0 ? 1 : 0] = i3;
                if (!m0) {
                    uma.A(i3);
                } else if (Y(ypaVar.F) >= 5) {
                    uma.E(this.t1);
                }
                for (int i4 = 0; i4 < ypaVarArr.length; i4++) {
                    ypa ypaVar2 = ypaVarArr[i4];
                    if (ypaVar2 != null && ypaVar2.h != null && (((i = ypaVar2.F) == 0 || m0(i)) && (adapter = ypaVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            tqaVarArr[0].g(false);
                        }
                        ypaVarArr[i4].n.setVisibility(8);
                        ypaVarArr[i4].x.x1(iArr[m0 ? 1 : 0]);
                        ypaVarArr[i4].h.c0();
                        ypaVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            am.Y3(ypaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (int i5 = 0; i5 < ypaVarArr.length; i5++) {
                    ypa ypaVar3 = ypaVarArr[i5];
                    if (ypaVar3.F == this.s1) {
                        View m = ypaVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        ypa ypaVar4 = ypaVarArr[i5];
                        ypaVar4.x.g1(this.s, (-ypaVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i >= ypaVarArr.length) {
                return;
            }
            int childCount = ypaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ypaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof wma) {
                    ((wma) childAt).b(false, z);
                } else if (childAt instanceof hra) {
                    ((hra) childAt).i(false, z);
                } else if (childAt instanceof zma) {
                    ((zma) childAt).f(false, z);
                } else if (childAt instanceof rma) {
                    ((rma) childAt).e(false, z);
                } else if (childAt instanceof zy2) {
                    ((zy2) childAt).c(false, z);
                } else if (childAt instanceof xh3) {
                    ((xh3) childAt).c0(false, z);
                }
            }
            i++;
        }
    }

    public final void P(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (am.R1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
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
        feb febVar;
        feb febVar2;
        this.K1.a();
        mpa mpaVar = this.f0;
        if (mpaVar != null && (febVar2 = mpaVar.s) != null && febVar2 != null) {
            febVar2.z(mpaVar.w);
        }
        yna ynaVar = this.h0;
        if (ynaVar != null && (febVar = ynaVar.s) != null && febVar != null) {
            febVar.z(ynaVar.w);
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            cra craVar = ((dra) it.next()).c;
            feb febVar3 = craVar.s;
            if (febVar3 != null && febVar3 != null) {
                febVar3.z(craVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        ypa[] ypaVarArr = this.n0;
        ypa ypaVar = ypaVarArr[1];
        float f2 = 0.0f;
        if (ypaVar != null && ypaVar.F == 11) {
            f2 = 0.0f + f;
        }
        ypa ypaVar2 = ypaVarArr[0];
        if (ypaVar2 != null && ypaVar2.F == 11) {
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
        zna znaVar;
        if (!o0()) {
            return jh6.M0(2131752992, null);
        }
        if (z && (znaVar = this.a0) != null) {
            return znaVar.getBotPreviewsSubtitle();
        }
        mpa mpaVar = this.f0;
        if (mpaVar == null || mpaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < mpaVar.s.i.size(); i3++) {
                ca7 ca7Var = (ca7) mpaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = ca7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (ca7.K4(messageMedia.document)) {
                        i2++;
                    } else if (ca7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return jh6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(jh6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(jh6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(int i, View view, ca7 ca7Var, int i2) {
        String str;
        if (ca7Var == null || this.r1) {
            return;
        }
        doa doaVar = this.c0;
        if (doaVar == null || !doaVar.f) {
            byte b = 0;
            b = 0;
            if (this.F1) {
                int i3 = 8;
                if (i2 == 8 && !q()) {
                    return;
                }
                char c = ca7.B0(ca7Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0) {
                    sparseArrayArr[c].remove(ca7Var.f1());
                    if (!ca7Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(ca7Var.f1(), ca7Var);
                    if (!ca7Var.s(null, false)) {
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
                            i3 = 0;
                        }
                        t7Var2.setVisibility(i3);
                    }
                    R1();
                }
                this.e1 = false;
                if (view instanceof wma) {
                    ((wma) view).b(sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0, true);
                } else if (view instanceof ira) {
                    ((ira) view).b(0, sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0, true);
                } else if (view instanceof zma) {
                    ((zma) view).f(sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0, true);
                } else if (view instanceof rma) {
                    ((rma) view).e(sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0, true);
                } else if (view instanceof zy2) {
                    ((zy2) view).c(sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0, true);
                } else if (view instanceof hra) {
                    ((hra) view).i(sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0, true);
                }
            } else {
                joa joaVar = this.u1;
                tqa[] tqaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    tqa tqaVar = tqaVarArr[i2];
                    int i4 = i - tqaVar.m;
                    if (i4 >= 0 && i4 < tqaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(tqaVarArr[i2].a, i4, this.m1, this.f1, this.G, joaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof rma) {
                        ((rma) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = tqaVarArr[i2].a.indexOf(ca7Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(ah4.t(ca7Var), 0, 0L, 0L, 0L, joaVar);
                    } else {
                        PhotoViewer.r0().n1(tqaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, joaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof wma) {
                        wma wmaVar = (wma) view;
                        TLRPC.Document F0 = ca7Var.F0();
                        if (wmaVar.H) {
                            if (ca7Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = tqaVarArr[i2].a.indexOf(ca7Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(ah4.t(ca7Var), 0, 0L, 0L, 0L, joaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(tqaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, joaVar);
                                    return;
                                }
                            }
                            am.t2(ca7Var, eVar.getParentActivity(), eVar);
                        } else if (wmaVar.G) {
                            eVar.getFileLoader().g(F0);
                            wmaVar.f(true);
                        } else {
                            ca7 message = wmaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Z(F0, message, 0, 0);
                            wmaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = ca7.o1(ca7Var.k) != null ? ca7.o1(ca7Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.I1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(ca7Var) == null) {
                                    eVar.createArticleViewer(false).L(ca7Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                tx3.D0(eVar, ca7Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((zma) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            c1(str);
                        }
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                } else if (m0(i2)) {
                    bra A1 = A1(i2);
                    feb febVar = A1 != null ? A1.s : null;
                    if (febVar == null) {
                        return;
                    }
                    ukb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int f1 = ca7Var.f1();
                    ueb a = ueb.a(this.n0[0].h);
                    a.e = new una(febVar, b);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        b = am.M(68.0f);
                    }
                    a.s += b;
                    orCreateStoryViewer.G(context, f1, febVar, a);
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
        ypa ypaVar = this.n0[1];
        byte b = 0;
        boolean z = ypaVar != null && ypaVar.F == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new nna(this, z, b)).setDuration(420L).setInterpolator(r63.h).start();
    }

    public final ypa R(int i) {
        int i2 = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i2 >= ypaVarArr.length) {
                return null;
            }
            ypa ypaVar = ypaVarArr[i2];
            if (ypaVar != null && ypaVar.F == i) {
                return ypaVar;
            }
            i2++;
        }
    }

    public final boolean R0(ca7 ca7Var, View view, int i, boolean z) {
        doa doaVar;
        final TL_stories.StoryItem storyItem;
        mpa mpaVar;
        feb febVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && ca7Var != null && ((doaVar = this.c0) == null || !doaVar.f)) {
                am.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(x0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = ca7.B0(ca7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(ca7Var.f1(), ca7Var);
                    if (!ca7Var.s(null, false)) {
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
                        am.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i3++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof wma) {
                        ((wma) view).b(true, true);
                    } else if (view instanceof ira) {
                        ((ira) view).b(i, true, true);
                    } else if (view instanceof zma) {
                        ((zma) view).f(true, true);
                    } else if (view instanceof rma) {
                        ((rma) view).e(true, true);
                    } else if (view instanceof zy2) {
                        ((zy2) view).c(true, true);
                    } else if (view instanceof hra) {
                        ((hra) view).i(true, true);
                    }
                    if (!this.F1) {
                        p1(true);
                    }
                    N0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
                if (view instanceof hra) {
                    hra hraVar = (hra) view;
                    hraVar.k(hraVar.r, hraVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = ca7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean x0 = x0(getClosestTab());
                    uz5 L = uz5.L(eVar, view);
                    uz5 M = L.M();
                    M.b(R.drawable.ic_ab_back, jh6.M0(2131753742, null), new vo1(L, b), false);
                    M.k();
                    uz5.e(M, getStoriesController().A(j, true), hashSet, true, new ep9((Object) this, (Object) storyItem2, (Object) L, (byte) 22), new tv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, jh6.M0(2131744381, null), new j20(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, jh6.M0(2131744365, null), new cka((Object) this, (Object) ca7Var, (Object) view, i, (byte) 4), false);
                    final byte b3 = 3;
                    if (x0) {
                        int x1 = x1(getClosestTab());
                        String v = getStoriesController().v(x1, j);
                        L.b(R.drawable.tabs_reorder, jh6.M0(2131744366, null), new hna(this, x1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, jh6.M0(2131744367, null), new cka((Object) this, x1, (Object) storyItem, (Object) v, (byte) 5), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (mpaVar = this.f0) != null && (febVar = mpaVar.s) != null) {
                            if (febVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, jh6.M0(2131744363, null), new Runnable(this) { // from class: pna
                                    public final /* synthetic */ era b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        era eraVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eraVar.I1, eraVar.getContext());
                                                String M0 = jh6.M0(2131751446, null);
                                                ce ceVar = alertDialog$Builder.a;
                                                ceVar.S = M0;
                                                ceVar.U = jh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(jh6.M0(2131751557, null), new tna(eraVar, storyItem3));
                                                alertDialog$Builder.g(jh6.M0(2131752564, null), new sma((byte) 4));
                                                ceVar.show();
                                                ceVar.i();
                                                break;
                                            case 1:
                                                eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                eraVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, jh6.M0(2131744368, null), new Runnable(this) { // from class: pna
                                    public final /* synthetic */ era b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        era eraVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eraVar.I1, eraVar.getContext());
                                                String M0 = jh6.M0(2131751446, null);
                                                ce ceVar = alertDialog$Builder.a;
                                                ceVar.S = M0;
                                                ceVar.U = jh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(jh6.M0(2131751557, null), new tna(eraVar, storyItem3));
                                                alertDialog$Builder.g(jh6.M0(2131752564, null), new sma((byte) 4));
                                                ceVar.show();
                                                ceVar.i();
                                                break;
                                            case 1:
                                                eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                eraVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, jh6.M0(2131744373, null), new Runnable(this) { // from class: pna
                            public final /* synthetic */ era b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                era eraVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eraVar.I1, eraVar.getContext());
                                        String M0 = jh6.M0(2131751446, null);
                                        ce ceVar = alertDialog$Builder.a;
                                        ceVar.S = M0;
                                        ceVar.U = jh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(jh6.M0(2131751557, null), new tna(eraVar, storyItem3));
                                        alertDialog$Builder.g(jh6.M0(2131752564, null), new sma((byte) 4));
                                        ceVar.show();
                                        ceVar.i();
                                        break;
                                    case 1:
                                        eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        eraVar.G0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, jh6.M0(2131751557, null), new Runnable(this) { // from class: pna
                        public final /* synthetic */ era b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            era eraVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eraVar.I1, eraVar.getContext());
                                    String M0 = jh6.M0(2131751446, null);
                                    ce ceVar = alertDialog$Builder.a;
                                    ceVar.S = M0;
                                    ceVar.U = jh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(jh6.M0(2131751557, null), new tna(eraVar, storyItem3));
                                    alertDialog$Builder.g(jh6.M0(2131752564, null), new sma((byte) 4));
                                    ceVar.show();
                                    ceVar.i();
                                    break;
                                case 1:
                                    eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    eraVar.G0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = (byte) 3;
                    L.u = true;
                    L.v = true;
                    L.S = true;
                    L.T = (byte) 3;
                    Point point = am.q;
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
        feb febVar;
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
            ca7 ca7Var = (ca7) sparseArrayArr[0].valueAt(i);
            mpa mpaVar = this.f0;
            if (mpaVar != null && (febVar = mpaVar.s) != null && !febVar.m(ca7Var.f1())) {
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
    
        if ((r9[8] <= 0) == r8.e(15)) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0205, code lost:
    
        r6 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0202, code lost:
    
        r6 = r37 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0200, code lost:
    
        if ((r9[4] <= 0) == r8.e(4)) goto L177;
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
        aoa aoaVar;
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
        wqa wqaVar;
        zoa zoaVar = this.L0;
        if (zoaVar == null) {
            return;
        }
        boolean z12 = !this.G1.v() ? false : z;
        boolean z13 = (this.W == null || (wqaVar = this.x1) == null || !wqaVar.f) ? false : true;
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
        int i14 = ((fi3.D(j) || fi3.y(j)) && !fi3.B(j) && (((userFull = this.h1) != null && userFull.stories_pinned_available) || (((chatFull = this.g1) != null && chatFull.stories_pinned_available) || w0())) && l0()) ? i : 0;
        aoa aoaVar2 = this.b0;
        int i15 = i13;
        boolean z15 = (aoaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z16 = z12;
                int i17 = this.W1 == zoaVar.p0 ? i : 0;
                boolean z17 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z17 == zoaVar.e(8) ? i18 + 1 : i18;
                if (z14 != zoaVar.e(13)) {
                    i2++;
                }
                if (u0() != zoaVar.e(8)) {
                    i2++;
                }
                if (z15 == zoaVar.e(14) || (aoaVar2 != null && z15 && this.V1 != aoaVar2.getLastEmojisHash())) {
                    i2++;
                }
                w0 = w0();
                int i19 = 14;
                qpa qpaVar = this.d0;
                int[] iArr2 = this.a1;
                if (w0) {
                    z3 = z15;
                    int i20 = i2;
                    int i21 = (qpaVar.d == null ? i : false) == zoaVar.e(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z10 = i;
                        i8 = 0;
                    } else {
                        z10 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z10 == zoaVar.e(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z11 = i;
                        i9 = z11;
                    } else {
                        i9 = i;
                        z11 = false;
                    }
                    int i24 = i23;
                    int i25 = z11 == zoaVar.e(i9) ? i24 + 1 : i24;
                    if (fi3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == zoaVar.e(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == zoaVar.e(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == zoaVar.e(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == zoaVar.e(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == zoaVar.e(6) ? i30 + 1 : i30;
                    boolean z18 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z18 != zoaVar.e(10) ? i32 + 1 : i32;
                    z4 = k0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z5 = z18;
                    if (z4 != zoaVar.e(11)) {
                        i2++;
                    }
                    if (z13 != zoaVar.e(12)) {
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
                        TransitionManager.beginDelayedTransition(zoaVar.getTabsContainer(), transitionSet);
                        zoaVar.V = zoaVar.w;
                        zoaVar.W = zoaVar.x;
                    } else {
                        iArr = iArr2;
                        z6 = z13;
                    }
                    SparseArray g = zoaVar.g();
                    if (i2 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (u0()) {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                        arrayList.add(new Pair(8, jh6.M0(2131746293, null)));
                        zoaVar.c0 = (short) 420;
                    } else {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, jh6.M0(2131746350, str)));
                    } else if ((fi3.D(j) || fi3.y(j)) && !fi3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || w0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, jh6.M0(2131746385, null)));
                            zoaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, jh6.M0(2131746293, null)));
                            if (w0()) {
                                arrayList.add(new Pair(9, jh6.M0(2131746385, null)));
                            }
                        }
                    }
                    if (z3) {
                        String M02 = jh6.M0(2131746334, null);
                        HashMap hashMap = d29.a0;
                        f5b f5bVar = aoaVar2.d;
                        Object obj2 = "";
                        if (f5bVar == null) {
                            aoaVar = aoaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = f5bVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = g;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(djc.t0), Long.valueOf(aoaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (f5bVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                aoaVar = aoaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    aoaVar = aoaVar2;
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
                                    aoaVar2 = aoaVar;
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
                                            TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) am.W(TLRPC.TL_documentAttributeCustomEmoji.class, document2.attributes);
                                            if (tL_documentAttributeCustomEmoji == null || TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt)) {
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = (TLRPC.TL_documentAttributeSticker) am.W(TLRPC.TL_documentAttributeSticker.class, document2.attributes);
                                                if (tL_documentAttributeSticker != null && !TextUtils.isEmpty(tL_documentAttributeSticker.alt)) {
                                                    str7 = tL_documentAttributeSticker.alt;
                                                }
                                            } else {
                                                str7 = tL_documentAttributeCustomEmoji.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new an(document2, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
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
                                    this.V1 = aoaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.V1 = aoaVar.getLastEmojisHash();
                            }
                        }
                        z9 = z6;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.V1 = aoaVar.getLastEmojisHash();
                    } else {
                        sparseArray = g;
                        num = 4;
                        i3 = i12;
                        z9 = z6;
                    }
                    if (z7) {
                        arrayList.add(new Pair(13, jh6.M0(2131746350, null)));
                    }
                    int i35 = 2131745063;
                    if (!w0()) {
                        if (z8) {
                            str3 = null;
                            arrayList.add(new Pair(11, jh6.M0(2131745563, null)));
                        } else {
                            str3 = null;
                        }
                        if (qpaVar.d != null) {
                            arrayList.add(new Pair(7, jh6.M0(2131749159, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && qpaVar.d == null) {
                                arrayList.add(new Pair(0, jh6.M0(2131745056, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, jh6.M0(2131745057, null)));
                                if (z9) {
                                    arrayList.add(new Pair(12, jh6.M0(2131745549, str4)));
                                    li7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, jh6.M0(2131745064, null)));
                                } else {
                                    str5 = null;
                                }
                                if (fi3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, jh6.M0(2131745060, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, jh6.M0(2131745055, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, jh6.M0(2131745053, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, jh6.M0(2131745055, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, jh6.M0(2131745052, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, jh6.M0(2131745063, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, jh6.M0(2131745062, str5)));
                                }
                                if (z5) {
                                    arrayList.add(new Pair(10, jh6.M0(i3 > 0 ? 2131744968 : 2131744964, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z9) {
                        }
                        if (iArr[1] <= 0) {
                        }
                        if (fi3.B(j)) {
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
                    if (zoaVar.p0) {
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
                                        M0 = jh6.M0(2131745056, null);
                                    } else if (i36 == 1) {
                                        M0 = jh6.M0(2131745064, null);
                                    } else if (i36 == 2) {
                                        M0 = jh6.M0(2131745052, null);
                                    } else if (i36 == 3) {
                                        M0 = jh6.M0(2131745060, null);
                                    } else if (i36 == 4) {
                                        M0 = jh6.M0(2131745055, null);
                                    } else if (i36 == 5) {
                                        M0 = jh6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = jh6.M0(2131746293, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = jh6.M0(2131746334, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i35 = 2131745063;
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
                                if (zoaVar.e(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    zoaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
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
                this.W1 = zoaVar.p0;
                zoaVar.c();
                W0();
                D();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z162 = z12;
        if (this.W1 == zoaVar.p0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z17 == zoaVar.e(8)) {
        }
        if (z14 != zoaVar.e(13)) {
        }
        if (u0() != zoaVar.e(8)) {
        }
        if (z15 == zoaVar.e(14)) {
        }
        i2++;
        w0 = w0();
        int i192 = 14;
        qpa qpaVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (w0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.W1 = zoaVar.p0;
        zoaVar.c();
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
        ypa[] ypaVarArr = this.n0;
        if (f != 1.0f || ypaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                ypaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                ypaVarArr[1].setTranslationX(ypaVarArr[0].getMeasuredWidth() - (ypaVarArr[0].getMeasuredWidth() * f));
            } else {
                ypaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                ypaVarArr[1].setTranslationX((ypaVarArr[0].getMeasuredWidth() * f) - ypaVarArr[0].getMeasuredWidth());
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
                ypa ypaVar = ypaVarArr[0];
                ypaVarArr[0] = ypaVarArr[1];
                ypaVarArr[1] = ypaVar;
                ypaVar.setVisibility(8);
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
        ypa[] ypaVarArr = this.n0;
        ypa ypaVar = ypaVarArr[0];
        if (ypaVar == null) {
            return null;
        }
        int i = ypaVar.F;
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
                uma.A(T);
            } else if (Y(ypaVarArr[0].F) >= 5 || x0(ypaVarArr[0].F)) {
                uma.E(T);
            }
            n(T);
        }
        return Boolean.valueOf(T != T(m0 ? 1 : 0, T, true));
    }

    public final int U(boolean z) {
        return this.d2 + this.k2 + (z ? am.M(52.0f) : 0);
    }

    public final Boolean U1(View view, View view2) {
        if (this.r1) {
            return null;
        }
        ypa[] ypaVarArr = this.n0;
        ypa ypaVar = ypaVarArr[0];
        if (ypaVar == null) {
            return null;
        }
        if (this.n1 && m0(ypaVar.F)) {
            return null;
        }
        int i = ypaVarArr[0].F;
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
                uma.A(T);
            } else if (Y(ypaVarArr[0].F) >= 5 || x0(ypaVarArr[0].F)) {
                uma.E(T);
            }
            n(T);
        }
        return Boolean.valueOf(T != T(m0 ? 1 : 0, T, false));
    }

    public final int V(int i) {
        return Z(i) + am.M(54.0f) + this.i2 + this.j2 + this.u2 + (i == 9 ? am.M(64.0f) : 0);
    }

    public final float W(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        ypa[] ypaVarArr = this.n0;
        ypa ypaVar = ypaVarArr[1];
        if (ypaVar != null && h0(ypaVar.F)) {
            f2 = 0.0f + f;
        }
        ypa ypaVar2 = ypaVarArr[0];
        return (ypaVar2 == null || !h0(ypaVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public void W0() {
        boolean z = w0() || n0();
        zqa zqaVar = this.h0.x;
        if (zqaVar != null) {
            zqaVar.b(z && getClosestTab() == 9);
        }
        zqa zqaVar2 = this.f0.x;
        if (zqaVar2 != null) {
            zqaVar2.b(z && getClosestTab() == 8);
        }
        for (dra draVar : this.r2.values()) {
            cra craVar = draVar.c;
            if (craVar.s != null) {
                craVar.x.b(z && getClosestTab() == draVar.a);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            woa woaVar = this.M0;
            t7Var.setSearchFieldHint(jh6.M0((woaVar != null && woaVar.a() && getSelectedTab() == 11) ? 2131745524 : 2131745492, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        ypa[] ypaVarArr = this.n0;
        ypa ypaVar = ypaVarArr[1];
        if (ypaVar != null && t0(ypaVar.F) && ypaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        ypa ypaVar2 = ypaVarArr[0];
        return (ypaVar2 == null || !t0(ypaVar2.F) || ypaVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        bra A1;
        feb febVar;
        if (!m0(i) || (A1 = A1(i)) == null || (febVar = A1.s) == null) {
            return 0;
        }
        return febVar.g();
    }

    public final void Y0(int i, long j, e eVar) {
        new aaa(eVar, j, this.p1[1], new qs7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        doa doaVar = this.c0;
        return (int) ((doaVar == null || !(x0(i) || i == 8)) ? 0.0f : doaVar.getVisibilityFactor() * am.M(40.0f));
    }

    public final void Z0(int i, long j, e eVar) {
        ck.s0(eVar, jh6.M0(2131751557, null), am.V2(jh6.a0(null, null, 2131744371, getStoriesController().v(i, j))), jh6.M0(2131751557, null), true, new gd2((Object) this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        ewb resourceProvider = eVar.getResourceProvider();
        eg egVar = new eg((Object) this, j, i, (byte) 6);
        Pattern pattern = ck.a;
        ck.O(context, eVar, jh6.M0(2131744358, null), jh6.M0(2131744357, null), jh6.M0(2131744356, null), v, 12, jh6.M0(2131745936, null), resourceProvider, egVar);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Ai));
        hashSet.add(Integer.valueOf(jwb.d6));
        hashSet.add(Integer.valueOf(jwb.yi));
        hashSet.add(Integer.valueOf(jwb.zi));
        hashSet.add(Integer.valueOf(jwb.K6));
        hashSet.add(Integer.valueOf(jwb.J6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.qj));
        hashSet.add(Integer.valueOf(jwb.xi));
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.Z8));
        hashSet.add(Integer.valueOf(jwb.X8));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.ji));
        hashSet.add(Integer.valueOf(jwb.e7));
        hashSet.add(Integer.valueOf(jwb.f7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.x7));
        hashSet.add(Integer.valueOf(jwb.t7));
        hashSet.add(Integer.valueOf(jwb.w7));
        hashSet.add(Integer.valueOf(jwb.be));
        hashSet.add(Integer.valueOf(jwb.nd));
    }

    public final void b1(int i, boolean z) {
        ypa[] ypaVarArr = this.n0;
        if (ypaVarArr[0].F == i) {
            return;
        }
        ypa ypaVar = ypaVarArr[1];
        ypaVar.F = i;
        ypaVar.setVisibility(0);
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
            ypa[] ypaVarArr = this.n0;
            if (i2 >= ypaVarArr.length) {
                break;
            }
            ypa ypaVar = ypaVarArr[i2];
            if (ypaVar != null) {
                int i4 = ypaVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = ypaVarArr[i2].getTranslationX();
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
        boolean G3 = am.G3(str);
        e eVar = this.y1;
        if (G3) {
            ck.n0(eVar, str, true, true);
        } else {
            v11.u(eVar.getParentActivity(), str);
        }
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i2 >= ypaVarArr.length) {
                return f;
            }
            ypa ypaVar = ypaVarArr[i2];
            if (ypaVar != null) {
                int i3 = ypaVar.F;
                if ((z && i == 8 && x0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(ypaVarArr[i2].getTranslationX() / getWidth())) + f;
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
    @Override // nu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hoa hoaVar;
        ca7 ca7Var;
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
        jpa jpaVar;
        hoa hoaVar2;
        int i7;
        int i8;
        hoa hoaVar3;
        int i9 = ru7.X;
        df9 df9Var = this.R;
        df9 df9Var2 = this.P;
        sqa sqaVar = this.M;
        df9 df9Var3 = this.O;
        df9 df9Var4 = this.N;
        e eVar = this.y1;
        nqa nqaVar = this.Q;
        jpa jpaVar2 = this.K;
        long j = this.m1;
        ypa[] ypaVarArr = this.n0;
        tqa[] tqaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != tqaVarArr[intValue3].p) {
                if (this.x1 == null || !tqaVarArr[intValue3].a.isEmpty() || tqaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    df9Var = jpaVar2;
                } else if (intValue3 == 1) {
                    df9Var = df9Var4;
                } else if (intValue3 == 2) {
                    df9Var = df9Var3;
                } else if (intValue3 == 3) {
                    df9Var = sqaVar;
                } else if (intValue3 == 4) {
                    df9Var = df9Var2;
                } else if (intValue3 != 5) {
                    df9Var = intValue3 == 15 ? nqaVar : null;
                }
                if (df9Var != null) {
                    for (int i10 = 0; i10 < ypaVarArr.length; i10++) {
                        ypa ypaVar = ypaVarArr[i10];
                        if (ypaVar != null && (hoaVar2 = ypaVar.h) != null && hoaVar2.getAdapter() == df9Var) {
                            ypaVarArr[i10].h.G0();
                        }
                    }
                    df9Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = fi3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                tqaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                df9Var = jpaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                df9Var = df9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                df9Var = df9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                df9Var = sqaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                df9Var = df9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                df9Var = nqaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                df9Var = null;
            }
            int size2 = tqaVarArr[i7].a.size();
            if (df9Var != null) {
                i8 = df9Var.b();
                if (df9Var instanceof te9) {
                    ((te9) df9Var).L();
                }
            } else {
                i8 = 0;
            }
            tqaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    ca7 ca7Var2 = (ca7) arrayList.get(size3);
                    if (tqaVarArr[i7].a(ca7Var2, i11, r13, B)) {
                        sparseBooleanArray.put(ca7Var2.f1(), r13);
                        tqa tqaVar = tqaVarArr[i7];
                        int i12 = tqaVar.m - r13;
                        tqaVar.m = i12;
                        if (i12 < 0) {
                            tqaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                tqaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                tqa tqaVar2 = tqaVarArr[i7];
                if (tqaVar2.l) {
                    tqaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    ca7 ca7Var3 = (ca7) arrayList.get(i13);
                    if (tqaVarArr[i7].a(ca7Var3, i11, r12, B)) {
                        sparseBooleanArray.put(ca7Var3.f1(), true);
                        tqa tqaVar3 = tqaVarArr[i7];
                        int i14 = tqaVar3.n - 1;
                        tqaVar3.n = i14;
                        if (i14 < 0) {
                            tqaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                tqa tqaVar4 = tqaVarArr[i7];
                if (tqaVar4.o && tqaVar4.a.size() > 0) {
                    tqa tqaVar5 = tqaVarArr[i7];
                    tqaVar5.k = ((ca7) tqaVar5.a.get(0)).f1();
                }
                tqaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                tqa tqaVar6 = tqaVarArr[i7];
                if (tqaVar6.i[i11]) {
                    int size4 = tqaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += tqaVarArr[i7].m;
                    }
                    tqaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                tqa tqaVar7 = tqaVarArr[i7];
                if (tqaVar7.i[i11] && this.f1 != 0) {
                    tqaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, tqaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), tqaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (df9Var != null) {
                hoa hoaVar4 = null;
                for (int i16 = 0; i16 < ypaVarArr.length; i16++) {
                    ypa ypaVar2 = ypaVarArr[i16];
                    if (ypaVar2 != null && (hoaVar3 = ypaVar2.h) != null && hoaVar3.getAdapter() == df9Var) {
                        hoa hoaVar5 = ypaVarArr[i16].h;
                        hoaVar5.G0();
                        hoaVar4 = hoaVar5;
                    }
                }
                int b = df9Var.b();
                if (df9Var != jpaVar2) {
                    try {
                        df9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (jpaVar2.b() == i8) {
                    am.Y3(hoaVar4);
                } else {
                    jpaVar2.f();
                }
                if (!tqaVarArr[i15].a.isEmpty() || tqaVarArr[i15].g) {
                    if (hoaVar4 != null && (df9Var == jpaVar2 || b >= i8)) {
                        j(hoaVar4, i8, sparseBooleanArray);
                    }
                } else if (hoaVar4 != null) {
                    j(hoaVar4, i8, sparseBooleanArray);
                }
                if (hoaVar4 != null && !tqaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (ypaVarArr[i17].F == 0) {
                                ((pa6) hoaVar4.getLayoutManager()).g1(jpaVar2.L(0), 0);
                            }
                        }
                    } else {
                        i1();
                    }
                }
            }
            tqa tqaVar8 = tqaVarArr[i15];
            if (tqaVar8.o) {
                if (tqaVar8.a.size() == 0) {
                    L0(i15);
                } else {
                    tqaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == ru7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat M0 = fi3.y(j) ? eVar.getMessagesController().M0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (ve2.T(M0)) {
                if (longValue2 == 0 && this.f1 != 0) {
                    i5 = 1;
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    size = arrayList2.size();
                    int i18 = -1;
                    i6 = 0;
                    z4 = false;
                    while (true) {
                        jpaVar = jpaVar2;
                        if (i6 < size) {
                            break;
                        }
                        int i19 = 0;
                        while (i19 < tqaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (tqaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
                                i18 = i19;
                                z4 = true;
                            }
                            i19++;
                            arrayList2 = arrayList3;
                        }
                        i6++;
                        jpaVar2 = jpaVar;
                    }
                    if (z4) {
                        this.e1 = true;
                        if (jpaVar != null) {
                            jpaVar.f();
                        }
                        if (df9Var4 != null) {
                            df9Var4.f();
                        }
                        if (df9Var3 != null) {
                            df9Var3.f();
                        }
                        if (sqaVar != null) {
                            sqaVar.X(false);
                        }
                        if (df9Var2 != null) {
                            df9Var2.f();
                        }
                        if (nqaVar != null) {
                            nqaVar.f();
                        }
                        if (df9Var != null) {
                            df9Var.f();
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
                jpaVar = jpaVar2;
                if (i6 < size) {
                }
                i6++;
                jpaVar2 = jpaVar;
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
            boolean B3 = fi3.B(j);
            int i20 = 0;
            boolean z5 = false;
            while (i20 < arrayList4.size()) {
                ca7 ca7Var4 = (ca7) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (ca7.o1(ca7Var4.k) == null || ca7Var4.o5()) {
                    i4 = i20;
                } else {
                    int h0 = rx6.h0(ca7Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    tqa tqaVar9 = tqaVarArr[h0];
                    if (tqaVar9.l) {
                        z = z5;
                        if (tqaVar9.a(ca7Var4, ca7.B0(ca7Var4.k) == j ? 0 : 1, true, B3)) {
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
                while (i21 < ypaVarArr.length) {
                    int i22 = ypaVarArr[i21].F;
                    df9 df9Var5 = i22 == 0 ? jpaVar2 : i22 == z7 ? df9Var4 : i22 == 2 ? df9Var3 : i22 == 3 ? sqaVar : i22 == 4 ? df9Var2 : i22 == 5 ? df9Var : i22 == 15 ? nqaVar : null;
                    if (df9Var5 != null) {
                        df9Var5.b();
                        jpaVar2.f();
                        df9Var4.f();
                        df9Var3.f();
                        sqaVar.X(false);
                        df9Var2.f();
                        nqaVar.f();
                        df9Var.f();
                    }
                    i21++;
                    z7 = true;
                }
                S1(z7);
                return;
            }
            return;
        }
        if (i == ru7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (tqa tqaVar10 : tqaVarArr) {
                    tqaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = ru7.j2;
        int i25 = ru7.h2;
        int i26 = ru7.i2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((ca7) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < ypaVarArr.length; i27++) {
                        int childCount = ypaVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = ypaVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof rma) {
                                rma rmaVar = (rma) childAt;
                                if (rmaVar.getMessage() != null) {
                                    rmaVar.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i29 = 0; i29 < ypaVarArr.length; i29++) {
                ypa ypaVar3 = ypaVarArr[i29];
                if (ypaVar3 != null && (hoaVar = ypaVar3.h) != null) {
                    int childCount2 = hoaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = ypaVarArr[i29].h.getChildAt(i30);
                        if (childAt2 instanceof rma) {
                            rma rmaVar2 = (rma) childAt2;
                            if (rmaVar2.getMessage() != null) {
                                rmaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == ru7.C5) {
            feb febVar = (feb) objArr[0];
            mpa mpaVar = this.f0;
            if (mpaVar == null || febVar != mpaVar.s) {
                yna ynaVar = this.h0;
                if (ynaVar == null || febVar != ynaVar.s) {
                    Iterator it = this.r2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        dra draVar = (dra) it.next();
                        if (draVar.c.s == febVar) {
                            i3 = draVar.a;
                            break;
                        }
                    }
                } else {
                    i3 = 9;
                }
            } else {
                i3 = 8;
            }
            ypa R = R(i3);
            if (R != null) {
                if (R.b != (febVar.g() > 0)) {
                    R.b = febVar.g() > 0;
                    I1(R, true);
                }
            }
            if (R != null) {
                am.s2(R.h);
                if (R.h.getLayoutManager() instanceof pa6) {
                    ye9 ye9Var = R.h;
                    A(R, ye9Var, (pa6) ye9Var.getLayoutManager());
                }
            }
            spa spaVar = this.G1;
            if (spaVar != null) {
                spaVar.W();
                return;
            }
            return;
        }
        if (i == ru7.A5) {
            for (ypa ypaVar4 : ypaVarArr) {
                if (ypaVar4 != null && ypaVar4.h != null && m0(ypaVar4.F)) {
                    if (!o0() || ypaVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < ypaVar4.h.getChildCount(); i31++) {
                            View childAt3 = ypaVar4.h.getChildAt(i31);
                            if (childAt3 instanceof hra) {
                                hra hraVar = (hra) childAt3;
                                ho hoVar = hraVar.O;
                                if (!hraVar.e0 || (ca7Var = hraVar.n) == null || (storyItem = ca7Var.l) == null || (storyViews = storyItem.views) == null) {
                                    hraVar.M = false;
                                    hoVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    hraVar.M = i32 > 0;
                                    hoVar.t(am.p0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        am.s2(ypaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == ru7.i3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i33 = ru7.j3;
        pqa pqaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                pqaVar.F(true);
                S1(true);
                z();
                W0();
                return;
            }
            return;
        }
        if (i == ru7.r) {
            pqaVar.F(true);
            return;
        }
        if (i == ru7.J3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == ru7.a4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                qpa qpaVar = this.d0;
                if (qpaVar != null) {
                    TLRPC.ChatFull chatFull = qpaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < qpaVar.d.participants.participants.size(); i34++) {
                            qpaVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (ypa ypaVar5 : ypaVarArr) {
                        if (ypaVar5.F == 7) {
                            am.Y3(ypaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == ru7.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < ypaVarArr.length; i35++) {
                if (ypaVarArr[i35].h.getAdapter() == nqaVar) {
                    hoa hoaVar6 = ypaVarArr[i35].h;
                    ArrayList arrayList6 = nqaVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        ca7 ca7Var5 = (ca7) arrayList6.get(i36);
                        if (ca7Var5 != null && ca7Var5.E1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = ca7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                ca7.f6(tL_messageMediaPoll, pollResults);
                                nqaVar.g(i36);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zoa zoaVar = this.L0;
        if (zoaVar != null) {
            canvas.save();
            canvas.translate(zoaVar.getX(), zoaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        voa voaVar = this.U0;
        if (voaVar != null) {
            int i = voaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(voaVar.getX(), voaVar.getY());
                voaVar.setDrawOverlay(true);
                voaVar.draw(canvas);
                voaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof ypa) && this.l2 < this.j2) {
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
        ypa[] ypaVarArr = this.n0;
        float top = ypaVarArr[0].getTop();
        doa doaVar = this.c0;
        if (doaVar != null && ((i = ypaVarArr[0].F) == 8 || x0(i))) {
            top -= doaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + am.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final int e0(int i) {
        ewb ewbVar = this.I1;
        return ewbVar != null ? ewbVar.j(i) : jwb.x0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        mpa mpaVar = this.f0;
        if (mpaVar == null || mpaVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().n4.z2.f()) {
            j10.v(jh6.G(eVar.getMessagesController().n4.z2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        feb febVar = mpaVar.s;
        int i = febVar.c;
        ArrayList arrayList2 = febVar.g;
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
        boolean z4 = arrayList3.size() > li7.s1(i).n4.z2.f();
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
                febVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = li7.s1(i).j1(febVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new vg2((byte) 11));
            }
            z3 = z4;
        }
        if (z3) {
            j10.v(jh6.G(eVar.getMessagesController().n4.z2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            m41.b0(eVar).I(R.raw.ic_pin, am.V2(jh6.G(arrayList.size(), "StoriesPinned", new Object[0])), jh6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            j10.v(jh6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), m41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final void f(View view) {
        ypa[] ypaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(ypaVarArr[0]), indexOfChild(ypaVarArr[1])) + 1, b1f.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final boolean f1(MotionEvent motionEvent, boolean z) {
        ypa ypaVar;
        zna znaVar;
        int closestTab = getClosestTab();
        zoa zoaVar = this.L0;
        int i = -1;
        int i2 = zoaVar.P.get(zoaVar.n + (z ? 1 : -1), -1);
        doa doaVar = this.c0;
        if (doaVar != null) {
            if (x0(closestTab) || closestTab == 8) {
                brc brcVar = doaVar.b;
                i = brcVar.c0.get(brcVar.G + (z ? 1 : -1), -1);
            } else if (x0(i2) || i2 == 8) {
                i = doaVar.getCurrentAlbumId();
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
                ypa[] ypaVarArr = this.n0;
                ypa ypaVar2 = ypaVarArr[0];
                if (ypaVar2 != null && ypaVar2.F == 13 && (znaVar = this.a0) != null) {
                    ds0 ds0Var = znaVar.n;
                    if (!z) {
                    }
                }
                ypa ypaVar3 = ypaVarArr[0];
                aoa aoaVar = this.b0;
                if (ypaVar3 != null && ypaVar3.F == 14 && aoaVar != null) {
                    ds0 ds0Var2 = aoaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (ypaVar = ypaVarArr[0]) == null || ypaVar.F != 13) && ((aoaVar == null || !aoaVar.h()) && (doaVar == null || !doaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    zoaVar.setEnabled(false);
                    ypa ypaVar4 = ypaVarArr[1];
                    ypaVar4.F = i2;
                    ypaVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        ypaVarArr[1].setTranslationX(ypaVarArr[0].getMeasuredWidth());
                    } else {
                        ypaVarArr[1].setTranslationX(-ypaVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) jh6.M0(2131746360, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new wo2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) jh6.M0(2131744385, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        ca7 ca7Var;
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
                if (num.intValue() > 0 && (ca7Var = (ca7) sparseArrayArr[i].get(num.intValue())) != null && (message = ca7Var.k) != null && message.noforwards) {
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

    public SparseArray<ca7> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        ypa ypaVar;
        ypa ypaVar2;
        feb febVar;
        feb febVar2;
        float f = 1.0f;
        ypa[] ypaVarArr = this.n0;
        if (ypaVarArr != null && (ypaVar = ypaVarArr[0]) != null && (ypaVar2 = ypaVarArr[1]) != null && ypaVar.w != null && ypaVar2.w != null) {
            int i = ypaVar.F;
            int i2 = ypaVar2.F;
            boolean z = x0(i) || i == 8;
            boolean z3 = x0(i2) || i2 == 8;
            if (z || z3) {
                float visibilityFactor = 1.0f - ypaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - ypaVarArr[1].w.getVisibilityFactor();
                bra A1 = A1(ypaVarArr[0].F);
                if (i == 8 || (A1 != null && (febVar2 = A1.s) != null && febVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                bra A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (febVar = A12.s) == null || febVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return am.U1(visibilityFactor, f, Math.abs(ypaVarArr[0].getTranslationX() / ypaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        ypa[] ypaVarArr = this.n0;
        ypa ypaVar = ypaVarArr[1];
        if (ypaVar != null && ypaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return ypaVarArr[1].F;
            }
            if (Math.abs(ypaVarArr[1].getTranslationX()) < ypaVarArr[1].getMeasuredWidth() / 2.0f) {
                return ypaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public ye9 getCurrentListView() {
        kpa kpaVar;
        ypa ypaVar = this.n0[0];
        int i = ypaVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (kpaVar = this.W) == null) ? ypaVar.h : kpaVar.a.A0;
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

    public ca9 getSearchOptionsItem() {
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
        doa doaVar = this.c0;
        if (doaVar != null && currentTabId == 8) {
            int currentAlbumId = doaVar.getCurrentAlbumId();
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
            ypa[] ypaVarArr = this.n0;
            if (i >= ypaVarArr.length) {
                return f;
            }
            ypa ypaVar = ypaVarArr[i];
            if (ypaVar != null) {
                f = ((1.0f - Math.abs(ypaVar.getTranslationX() / getWidth())) * ypaVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<jxb> getThemeDescriptions() {
        ArrayList<jxb> arrayList = new ArrayList<>();
        arrayList.add(new jxb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.z6));
        int i = jwb.z8;
        arrayList.add(new jxb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new jxb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new jxb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = jwb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new jxb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (ixb) null, i2));
        arrayList.add(new jxb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        arrayList.add(new jxb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (ixb) null, jwb.vi));
        zoa zoaVar = this.L0;
        arrayList.add(new jxb(zoaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ui));
        arrayList.add(new jxb(zoaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ti));
        arrayList.add(new jxb(zoaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.wi));
        voa voaVar = this.U0;
        if (voaVar != null) {
            arrayList.add(new jxb(voaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ixb) null, jwb.v7));
            arrayList.add(new jxb(voaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (ixb) null, jwb.u7));
            arrayList.add(new jxb(voaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ixb) null, jwb.y7));
            arrayList.add(new jxb(voaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (ixb) null, jwb.A7));
        }
        final int i3 = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i3 >= ypaVarArr.length) {
                return arrayList;
            }
            ixb ixbVar = new ixb() { // from class: sna
                @Override // ixb
                public final void b() {
                    ypa[] ypaVarArr2 = era.this.n0;
                    int i4 = i3;
                    hoa hoaVar = ypaVarArr2[i4].h;
                    if (hoaVar != null) {
                        int childCount = hoaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = ypaVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof ira) {
                                ira iraVar = (ira) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    iraVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof b39) {
                                ((b39) childAt).y(0);
                            } else if (childAt instanceof ajc) {
                                ((ajc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // ixb
                public final void a(float f) {
                }
            };
            arrayList.add(new jxb(ypaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.s8));
            arrayList.add(new jxb(ypaVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.i6));
            arrayList.add(new jxb(ypaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
            int i4 = jwb.h6;
            arrayList.add(new jxb(ypaVarArr[i3].h, 0, new Class[]{og6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ixb) null, i4));
            arrayList.add(new jxb(ypaVarArr[i3].h, 0, new Class[]{ajc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ixbVar, jwb.n6));
            arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.O7));
            arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.P7));
            arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.Q7));
            arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.R7));
            arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.S7));
            arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.T7));
            arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.U7));
            int i5 = jwb.i7;
            arrayList.add(new jxb(ypaVarArr[i3].h, TLObject.FLAG_13, new Class[]{wma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i5));
            int i6 = jwb.k7;
            arrayList.add(new jxb(ypaVarArr[i3].h, TLObject.FLAG_14, new Class[]{wma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i6));
            arrayList.add(new jxb(ypaVarArr[i3].h, 8, new Class[]{wma.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (ixb) null, jwb.oj));
            arrayList.add(new jxb(ypaVarArr[i3].h, 0, new Class[]{og6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ixb) null, i4));
            arrayList.add(new jxb(ypaVarArr[i3].h, TLObject.FLAG_13, new Class[]{rma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i5));
            arrayList.add(new jxb(ypaVarArr[i3].h, TLObject.FLAG_14, new Class[]{rma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i6));
            arrayList.add(new jxb(ypaVarArr[i3].h, TLObject.FLAG_13, new Class[]{zma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i5));
            arrayList.add(new jxb(ypaVarArr[i3].h, TLObject.FLAG_14, new Class[]{zma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i6));
            arrayList.add(new jxb(ypaVarArr[i3].h, TLObject.FLAG_13, new Class[]{ira.class}, (Paint) null, (Drawable[]) null, ixbVar, i5));
            arrayList.add(new jxb(ypaVarArr[i3].h, TLObject.FLAG_14, new Class[]{ira.class}, (Paint) null, (Drawable[]) null, ixbVar, i6));
            arrayList.add(new jxb(ypaVarArr[i3].h, 0, new Class[]{zy2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (ixb) null, jwb.Ai));
            arrayList.add(new jxb(ypaVarArr[i3].h, TLObject.FLAG_13, new Class[]{zy2.class}, (Paint) null, (Drawable[]) null, ixbVar, i5));
            arrayList.add(new jxb(ypaVarArr[i3].h, TLObject.FLAG_14, new Class[]{zy2.class}, (Paint) null, (Drawable[]) null, ixbVar, i6));
            arrayList.add(new jxb(ypaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (ixb) null, jwb.b7));
            arrayList.add(new jxb(ypaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G6));
            arrayList.add(new jxb(ypaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.y6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(cqa cqaVar, e eVar, long j, int i) {
        String p = j > 0 ? rjc.p(li7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : ve2.K(li7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        xz6.u(sb, li7.s1(eVar.getCurrentAccount()).P2, "/", p, "/a/");
        sb.append(i);
        cqaVar.T(R.drawable.media_share, new ep9((Object) this, sb.toString(), (Object) eVar, (byte) 21), jh6.M0(2131744364, null), false, true);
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

    public final void h1(df9 df9Var) {
        if (df9Var instanceof yqa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (df9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        nqa nqaVar = this.Q;
        if (df9Var == nqaVar) {
            nqaVar.r = null;
        }
    }

    public final void i(cqa cqaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = cqaVar.T(R.drawable.msg_zoomin, new Runnable(this) { // from class: lna
            public final /* synthetic */ era b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                era eraVar = this.b;
                switch (b2) {
                    case 0:
                        eraVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        eraVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, jh6.M0(2131748377, null), false, false);
        final byte b2 = 1;
        viewArr[1] = cqaVar.T(R.drawable.msg_zoomout, new Runnable(this) { // from class: lna
            public final /* synthetic */ era b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                era eraVar = this.b;
                switch (b22) {
                    case 0:
                        eraVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        eraVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, jh6.M0(2131748376, null), false, false);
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
        aoa aoaVar = this.b0;
        if (aoaVar != null && aoaVar.h()) {
            return aoaVar.g();
        }
        doa doaVar = this.c0;
        if (doaVar == null || !doaVar.f) {
            return false;
        }
        if (doaVar.a()) {
            return true;
        }
        bra reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.N1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void i1() {
        int i;
        int i2 = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i2 >= ypaVarArr.length) {
                return;
            }
            hoa hoaVar = ypaVarArr[i2].h;
            if (hoaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < hoaVar.getChildCount(); i5++) {
                    View childAt = hoaVar.getChildAt(i5);
                    if (childAt instanceof hra) {
                        hra hraVar = (hra) childAt;
                        int messageId = hraVar.getMessageId();
                        i4 = hraVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof wma) {
                        wma wmaVar = (wma) childAt;
                        int f1 = wmaVar.getMessage().f1();
                        i4 = wmaVar.getTop();
                        i3 = f1;
                    }
                    if (childAt instanceof rma) {
                        rma rmaVar = (rma) childAt;
                        i3 = rmaVar.getMessage().f1();
                        i4 = rmaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = ypaVarArr[i2].F;
                    int i7 = -1;
                    if (m0(i6)) {
                        bra A1 = A1(i6);
                        if (A1 != null && A1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= A1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((ca7) A1.s.i.get(i8)).f1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        tqa[] tqaVarArr = this.w1;
                        if (i6 < tqaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= tqaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((ca7) tqaVarArr[i6].a.get(i9)).f1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = tqaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((pa6) hoaVar.getLayoutManager()).g1(i, (-ypaVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            ypa ypaVar = ypaVarArr[i2];
                            ypaVar.r.g1(i, (-ypaVar.h.getPaddingTop()) + i4);
                        }
                    }
                }
            }
            i2++;
        }
    }

    public final void j(hoa hoaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = hoaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = hoaVar.getChildAt(i2);
            if (childAt instanceof ao4) {
                view = childAt;
            }
        }
        if (view != null) {
            hoaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new epa(this, hoaVar, sparseBooleanArray, (ao4) view, i));
    }

    public final void j0() {
        am.r(this.P0);
        mm1 mm1Var = this.N0;
        if (mm1Var.getTag() == null) {
            return;
        }
        mm1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(mm1Var, (Property<mm1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(mm1Var, (Property<mm1, Float>) View.TRANSLATION_Y, (-am.M(48.0f)) + this.R0));
        this.O0.setInterpolator(r63.g);
        this.O0.addListener(new cpa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        zoa zoaVar;
        if (this.R1 || (zoaVar = this.L0) == null) {
            return;
        }
        zoaVar.h(null, i, zoaVar.Q.get(i));
    }

    @Override // th3
    public final void k(xh3 xh3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(xh3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        ukb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = xh3Var.getDialogId();
        ueb a = ueb.a((ye9) xh3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? am.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    public final void k1(float f, int i) {
        zoa zoaVar = this.L0;
        if (zoaVar != null) {
            zoaVar.j(f, x0(i) ? 8 : i);
        }
        doa doaVar = this.c0;
        if (doaVar != null) {
            brc brcVar = doaVar.b;
            if (x0(i)) {
                brcVar.h(f, x1(i));
            } else if (i == 8) {
                brcVar.h(f, 0);
            }
        }
    }

    @Override // th3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof dk5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i >= ypaVarArr.length) {
                if (this.G == 0) {
                    qpa qpaVar = this.d0;
                    qpaVar.d = chatFull;
                    qpaVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < ypaVarArr.length; i2++) {
                    ypa ypaVar = ypaVarArr[i2];
                    if (ypaVar.F == 7 && ypaVar.h.getAdapter() != null) {
                        am.s2(ypaVarArr[i2].h);
                    }
                }
                return;
            }
            ypa ypaVar2 = ypaVarArr[i];
            if (ypaVar2.F == 7 && ypaVar2.h.getAdapter() != null && ypaVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void m(boolean z) {
        ca9 ca9Var = this.v0;
        if (ca9Var == null || this.b2 == z) {
            return;
        }
        this.b2 = z;
        if (z || ca9Var.getAnimatedDrawable().b0 >= 20) {
            ca9Var.getAnimatedDrawable().L(this.b2 ? 50 : 100);
        } else {
            ca9Var.getAnimatedDrawable().L(0);
        }
        ca9Var.getAnimatedDrawable().start();
    }

    public final void m1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        aoa aoaVar = this.b0;
        if (aoaVar != null) {
            if (aoaVar.N != i2 || aoaVar.O != i3) {
                aoaVar.N = i2;
                aoaVar.O = i3;
                aoaVar.setClipChildren(i2 == 0 && i3 == 0);
                aoaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                aoaVar.q();
            }
            K1();
        }
        for (ypa ypaVar : this.n0) {
            if (ypaVar != null) {
                ypaVar.setClipChildren(false);
                M1(ypaVar);
                setPageOverscan(ypaVar.h);
                setPageOverscan(ypaVar.n);
                int paddingTop = ypaVar.h.getPaddingTop();
                hoa hoaVar = ypaVar.h;
                int paddingLeft = hoaVar.getPaddingLeft();
                hoa hoaVar2 = ypaVar.h;
                int V = V(ypaVar.F);
                hoaVar2.i3 = V;
                int paddingRight = ypaVar.h.getPaddingRight();
                hoa hoaVar3 = ypaVar.h;
                int U = U(w0());
                hoaVar3.j3 = U;
                hoaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - ypaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    am.K(ypaVar.h, new gna(ypaVar, paddingTop2, b));
                }
                ypaVar.w.setPadding(0, i, 0, i4);
                kpa kpaVar = this.W;
                if (kpaVar != null && kpaVar.getParent() == ypaVar) {
                    o1(am.M(56.0f) + i, kpaVar);
                }
                zna znaVar = this.a0;
                if (znaVar != null && znaVar.getParent() == ypaVar) {
                    o1(i, znaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        ypa R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.G0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            xpa xpaVar = R.n;
            if (m0) {
                xpaVar.setAdapter(B1(this.s1));
            } else {
                xpaVar.setAdapter(this.L);
            }
            xpa xpaVar2 = R.n;
            int paddingLeft = xpaVar2.getPaddingLeft();
            xpa xpaVar3 = R.n;
            int V = V(R.F);
            xpaVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            xpa xpaVar4 = R.n;
            int U = U(w0());
            xpaVar4.j3 = U;
            xpaVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.c0();
            int i3 = 0;
            while (true) {
                ypa[] ypaVarArr = this.n0;
                if (i3 >= ypaVarArr.length) {
                    break;
                }
                ypa ypaVar = ypaVarArr[i3];
                if (ypaVar != null && ((i2 = ypaVar.F) == 0 || m0(i2))) {
                    am.Y3(ypaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new yoa(this, R, b));
            ofFloat.addListener(new ux0(this, m0(R.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(r63.f);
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
        qta qtaVar = this.I;
        if (qtaVar != null) {
            qtaVar.Z(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        return j > 0 && (X1 = li7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i >= ypaVarArr.length) {
                return;
            }
            hoa hoaVar = ypaVarArr[i].h;
            if (hoaVar != null) {
                hoaVar.getViewTreeObserver().addOnPreDrawListener(new fpa(this, i, b));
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
        era eraVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        spa spaVar = this.G1;
        int height = spaVar.d() != null ? spaVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt == null || childAt.getVisibility() == 8) {
                eraVar = this;
                i3 = i;
            } else if (childAt instanceof ypa) {
                eraVar = this;
                i3 = i;
                eraVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                hoa hoaVar = ((ypa) childAt).h;
                hoaVar.setPadding(0, hoaVar.g3, 0, hoaVar.h3);
            } else {
                eraVar = this;
                i3 = i;
                i4 = i2;
                eraVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = eraVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = eraVar;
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
                    xl5 xl5Var = this.H1;
                    if (xl5Var != null) {
                        xl5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= am.M(90.0f) + this.i2) {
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
                    ypa[] ypaVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!f1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            ypaVarArr[0].setTranslationX(0.0f);
                            ypaVarArr[1].setTranslationX(this.k1 ? ypaVarArr[0].getMeasuredWidth() : -ypaVarArr[0].getMeasuredWidth());
                            k1(0.0f, ypaVarArr[1].F);
                            X0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= am.c1(true, 0.3f) && Math.abs(x) > abs) {
                            f1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        ypaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            ypaVarArr[1].setTranslationX(ypaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            ypaVarArr[1].setTranslationX(x - ypaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / ypaVarArr[0].getMeasuredWidth();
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
                        k1(abs2, ypaVarArr[1].F);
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
        o1((am.M(6.666f) + i) - B2, this.S0);
        int i3 = i + i2;
        o1(i3, this.L0);
        o1(i3, this.E0);
        o1(am.M(52.0f) + i + i2, this.N0);
        o1(am.M(4.0f) + i + i2, this.M0);
        o1(am.M(48.0f) + i + i2, this.c0);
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
        return ve2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
    }

    public void p1(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            U0();
            qta qtaVar = this.I;
            if (qtaVar != null) {
                if (z) {
                    R1();
                    qtaVar.g0();
                } else {
                    qtaVar.L();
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
            this.T1.addListener(new z8a((byte) 2, this, z));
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
            TLRPC.User X1 = li7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            ypa[] ypaVarArr = this.n0;
            if (i >= ypaVarArr.length) {
                return false;
            }
            ypa ypaVar = ypaVarArr[i];
            if (ypaVar != null) {
                hoa hoaVar = ypaVar.h;
                if (hoaVar != null && hoaVar.e0()) {
                    return true;
                }
                xpa xpaVar = ypaVarArr[i].n;
                if (xpaVar != null && xpaVar.e0()) {
                    return true;
                }
            }
            i++;
        }
    }

    public boolean r() {
        return !(this instanceof dk5);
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
        ypa R;
        eqa eqaVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && m0(i) && Y(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        tqa[] tqaVarArr = this.w1;
        if (z && (R = R(0)) != null) {
            ArrayList arrayList = tqaVarArr[0].e;
            int K0 = R.x.K0();
            if (K0 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        eqaVar = null;
                        break;
                    } else {
                        if (K0 <= ((eqa) arrayList.get(i3)).b) {
                            eqaVar = (eqa) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
                if (eqaVar == null) {
                    eqaVar = (eqa) j10.g(1, arrayList);
                }
                if (eqaVar != null) {
                    i2 = eqaVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    v91 v91Var = new v91(tqaVarArr[0].q, i2, bundle);
                    v91Var.N = new fu8(this, (byte) 14);
                    this.y1.presentFragment(v91Var);
                }
            }
        }
        i2 = 0;
        if (i != 9) {
        }
        v91 v91Var2 = new v91(tqaVarArr[0].q, i2, bundle);
        v91Var2.N = new fu8(this, (byte) 14);
        this.y1.presentFragment(v91Var2);
    }

    public final boolean s0() {
        aoa aoaVar = this.b0;
        if (aoaVar != null && aoaVar.h()) {
            return true;
        }
        doa doaVar = this.c0;
        return doaVar != null && doaVar.f;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        doa doaVar = this.c0;
        if (x1 != i) {
            if (doaVar != null) {
                doaVar.b.f(i, doaVar.d.i(i));
                return;
            }
            return;
        }
        doaVar.setReorderingAlbums(true);
        dra y1 = y1(i);
        cra craVar = y1.c;
        ypa R = R(y1.a);
        if (R == null) {
            return;
        }
        hoa hoaVar = R.h;
        for (int i2 = 0; i2 < hoaVar.getChildCount(); i2++) {
            View childAt = hoaVar.getChildAt(i2);
            if (childAt instanceof hra) {
                ((hra) childAt).l(true, true);
            }
        }
        if (craVar != null) {
            if (!craVar.y) {
                craVar.y = true;
            }
            this.N1 = craVar.P();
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
                    tqa[] tqaVarArr = this.w1;
                    if (i >= tqaVarArr.length) {
                        break;
                    }
                    if (tqaVarArr[i].b[1].size() == 0) {
                        tqa tqaVar = tqaVarArr[i];
                        tqaVar.j[1] = this.g1.migrated_from_max_id;
                        tqaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        zoa zoaVar = this.L0;
        if (zoaVar != null) {
            zoaVar.setInitialTabId(n0() ? 9 : 8);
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

    public void setForwardRestrictedHint(xl5 xl5Var) {
        this.H1 = xl5Var;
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
            ypa[] ypaVarArr = this.n0;
            if (i5 >= ypaVarArr.length) {
                break;
            }
            ypaVarArr[i5].setTranslationY(this.Q1);
            i5++;
        }
        dm3 dm3Var = this.S0;
        if (dm3Var == null) {
            voa voaVar = this.U0;
            if (voaVar != null) {
                voaVar.setTranslationY(am.M(48.0f) + i2);
            }
        } else if (dm3Var != null) {
            dm3Var.setTranslationY(this.Q1);
        }
        this.R0 = i2;
        mm1 mm1Var = this.N0;
        mm1Var.setTranslationY((mm1Var.getTag() == null ? -am.M(48.0f) : 0) + this.R0);
    }

    public void setPagesBackground(dqa dqaVar) {
        this.e2 = dqaVar;
        for (ypa ypaVar : this.n0) {
            if (ypaVar != null) {
                M1(ypaVar);
                ypaVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(y35 y35Var) {
        this.m2 = y35Var;
        aoa aoaVar = this.b0;
        if (aoaVar != null) {
            aoaVar.setGlassEngine(y35Var);
        }
        for (ypa ypaVar : this.n0) {
            if (ypaVar != null) {
                ypaVar.h.setCaptureSectionsDecoratorAllowed(true);
                y35Var.b(ypaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            ypa[] ypaVarArr = this.n0;
            if (ypaVarArr != null) {
                for (ypa ypaVar : ypaVarArr) {
                    if (ypaVar != null) {
                        hoa hoaVar = ypaVar.h;
                        int paddingLeft = hoaVar.getPaddingLeft();
                        hoa hoaVar2 = ypaVar.h;
                        int i2 = hoaVar2.g3;
                        int paddingRight = hoaVar2.getPaddingRight();
                        hoa hoaVar3 = ypaVar.h;
                        int U = U(w0());
                        hoaVar3.j3 = U;
                        hoaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
            ypa[] ypaVarArr = this.n0;
            if (i >= ypaVarArr.length) {
                return;
            }
            I1(ypaVarArr[i], true);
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
            ypa[] ypaVarArr = this.n0;
            if (i2 >= ypaVarArr.length) {
                break;
            }
            toa toaVar = ypaVarArr[i2].w;
            int measuredHeight = getMeasuredHeight();
            ypa ypaVar = ypaVarArr[i2];
            toa toaVar2 = ypaVar.w;
            int i3 = ypaVar.F;
            boolean z = i3 == 8 || x0(i3);
            int M2 = am.M(12.0f) + am.M(48.0f) + this.i2 + (z ? am.M(42.0f) : 0);
            if (toaVar2.a.getMeasuredHeight() > 0) {
                M = toaVar2.a.getMeasuredHeight();
            } else {
                M = am.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, am.M(30.0f) + (((M2 << 1) + M) - (toaVar2.getPaddingTop() - toaVar2.getPaddingBottom()))))) / 2.0f;
            toaVar.setTranslationY(f);
            ypaVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        zna znaVar = this.a0;
        if (znaVar != null) {
            znaVar.setVisibleHeight(i);
        }
        aoa aoaVar = this.b0;
        if (aoaVar != null) {
            aoaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        ypa ypaVar;
        ypa[] ypaVarArr = this.n0;
        if (ypaVarArr != null && (ypaVar = ypaVarArr[0]) != null) {
            boolean m0 = m0(ypaVar.F);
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
        ypa[] ypaVarArr;
        ypa ypaVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ypaVarArr = this.n0;
            if (i >= ypaVarArr.length) {
                ypaVar = null;
                break;
            }
            int i2 = ypaVarArr[i].F;
            if (i2 == 0 || m0(i2)) {
                break;
            } else {
                i++;
            }
        }
        ypaVar = ypaVarArr[i];
        if (ypaVar != null) {
            int i3 = ypaVar.F;
            this.s1 = i3;
            boolean m0 = m0(i3);
            int[] iArr = this.p1;
            int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
            this.t1 = T;
            if (T != iArr[m0 ? 1 : 0]) {
                if (this.n1 && m0(this.s1)) {
                    return;
                }
                ypaVar.n.setVisibility(0);
                boolean m02 = m0(this.s1);
                xpa xpaVar = ypaVar.n;
                if (m02) {
                    xpaVar.setAdapter(B1(this.s1));
                } else {
                    xpaVar.setAdapter(this.L);
                }
                xpa xpaVar2 = ypaVar.n;
                xpaVar2.setPadding(xpaVar2.getPaddingLeft(), V(this.s1), ypaVar.n.getPaddingRight(), U(w0()));
                ypaVar.r.x1(T);
                ypaVar.n.c0();
                ypaVar.r.O = new xoa(this, ypaVar, objArr == true ? 1 : 0);
                am.Y3(ypaVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (ypa ypaVar2 : ypaVarArr) {
                    if (ypaVar2.F == this.s1) {
                        ypaVar2.r.g1(this.s, this.w - ypaVar2.n.getPaddingTop());
                    }
                }
            }
        }
    }

    public final boolean u() {
        ypa ypaVar;
        ypa[] ypaVarArr = this.n0;
        if (ypaVarArr != null && (ypaVar = ypaVarArr[0]) != null && (!this.n1 || !m0(ypaVar.F))) {
            boolean m0 = m0(ypaVarArr[0].F);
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
            ypa[] ypaVarArr = this.n0;
            if (i >= ypaVarArr.length) {
                return;
            }
            int childCount = ypaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ypaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof zy2) {
                    ImageReceiver photoImage = ((zy2) childAt).getPhotoImage();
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

    @Override // bwb
    public final void updateColors() {
        try {
            this.J1.a(e0(jwb.d6));
            oe0 oe0Var = this.G0;
            if (oe0Var != null) {
                oe0Var.a(e0(jwb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(jwb.y8));
            }
            G1();
            invalidate();
            for (ypa ypaVar : this.n0) {
                if (ypaVar != null && ypaVar.M) {
                    ypaVar.invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        dra y1 = y1(x1(getClosestTab()));
        cra craVar = y1.c;
        if (craVar != null && craVar.s != null) {
            ArrayList P = craVar.P();
            ArrayList arrayList = this.N1;
            boolean z3 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.N1 == null || z3) {
                    craVar.s.C(P, true);
                }
            } else if (z3) {
                craVar.s.C(this.N1, false);
                craVar.f();
            }
        }
        this.N1 = null;
        doa doaVar = this.c0;
        if (z) {
            doaVar.setReorderingAlbums(false);
        } else {
            doaVar.d(false, false);
        }
        ypa R = R(y1.a);
        if (R != null) {
            hoa hoaVar = R.h;
            for (int i = 0; i < hoaVar.getChildCount(); i++) {
                View childAt = hoaVar.getChildAt(i);
                if (childAt instanceof hra) {
                    ((hra) childAt).l(false, true);
                }
            }
        }
        if (craVar == null || !craVar.y) {
            return;
        }
        craVar.y = false;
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
                ypa[] ypaVarArr = this.n0;
                float x = ypaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) ypaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new oaa(this, (byte) 7));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z3) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ypaVarArr[0], (Property<ypa, Float>) property, 0.0f), ObjectAnimator.ofFloat(ypaVarArr[1], (Property<ypa, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ypaVarArr[0], (Property<ypa, Float>) property, 0.0f), ObjectAnimator.ofFloat(ypaVarArr[1], (Property<ypa, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = ypaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z4) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ypaVarArr[0], (Property<ypa, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(ypaVarArr[1], (Property<ypa, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ypaVarArr[0], (Property<ypa, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(ypaVarArr[1], (Property<ypa, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(z2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (am.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(ru7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new cpa(this, b));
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
        zna znaVar;
        kpa kpaVar;
        aoa aoaVar;
        ypa[] ypaVarArr = this.n0;
        int length = ypaVarArr.length;
        for (int i = 0; i < length; i++) {
            ypa ypaVar = ypaVarArr[i];
            if (ypaVar != null && ypaVar.getVisibility() == 0) {
                if (ypaVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (frc.c(ypaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        ypaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (ypaVar.F == 14 && (aoaVar = this.b0) != null && aoaVar.getParent() == ypaVar) {
                    for (View view : aoaVar.h.getViewPages()) {
                        if ((view instanceof z19) && view.getVisibility() == 0) {
                            ya yaVar = ((z19) view).f;
                            em0.a(yaVar, canvas, rectF, yaVar, viewGroup);
                        }
                    }
                } else {
                    ye9 currentListView = (ypaVar.F == 12 && (kpaVar = this.W) != null && kpaVar.getParent() == ypaVar) ? kpaVar.a.A0 : (ypaVar.F == 13 && (znaVar = this.a0) != null && znaVar.getParent() == ypaVar) ? znaVar.getCurrentListView() : ypaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        em0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        dra z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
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
        era eraVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        ypa R = R(0);
        if (R != null && R.getMeasuredHeight() > 0 && R.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(R.getMeasuredWidth(), R.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                lf4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                R.h.draw(new Canvas(bitmap2));
                View view = new View(R.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                R.addView(view);
                eraVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new g22(eraVar, view, R, bitmap2, (byte) 5)).start();
                R.h.setAlpha(0.0f);
                R.h.animate().alpha(1.0f).setUpdateListener(new oaa(R, (byte) 8)).setDuration(200L).start();
                wqa wqaVar = eraVar.x1;
                int[] iArr = wqaVar.c;
                arrayList = wqaVar.n[0].a;
                tqa[] tqaVarArr = eraVar.w1;
                tqa tqaVar = tqaVarArr[0];
                int[] iArr2 = tqaVar.f;
                iArr2[1] = 0;
                b = tqaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                tqaVar.h = false;
                long j = eraVar.m1;
                eraVar.z0(0, !fi3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                eraVar.K0(false);
                eraVar.G1.W();
                boolean B = fi3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    ca7 ca7Var = (ca7) arrayList.get(i);
                    tqa tqaVar2 = tqaVarArr[0];
                    byte b2 = tqaVar2.q;
                    if (b2 == 0) {
                        tqaVar2.a(ca7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (ca7.S3(ca7Var.k)) {
                            tqaVarArr[0].a(ca7Var, 0, false, B);
                        }
                    } else if (!ca7.S3(ca7Var.k)) {
                        tqaVarArr[0].a(ca7Var, 0, false, B);
                    }
                }
            }
        }
        eraVar = this;
        wqa wqaVar2 = eraVar.x1;
        int[] iArr3 = wqaVar2.c;
        arrayList = wqaVar2.n[0].a;
        tqa[] tqaVarArr2 = eraVar.w1;
        tqa tqaVar3 = tqaVarArr2[0];
        int[] iArr22 = tqaVar3.f;
        iArr22[1] = 0;
        b = tqaVar3.q;
        if (b != 0) {
        }
        tqaVar3.h = false;
        long j2 = eraVar.m1;
        eraVar.z0(0, !fi3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        eraVar.K0(false);
        eraVar.G1.W();
        boolean B3 = fi3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final boolean y0() {
        if (q() && ((getClosestTab() == 8 || getClosestTab() == 13 || x0(getClosestTab())) && this.F1)) {
            return false;
        }
        aoa aoaVar = this.b0;
        if (aoaVar != null && aoaVar.h()) {
            return false;
        }
        doa doaVar = this.c0;
        return ((doaVar != null && doaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final dra y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        dra draVar = (dra) hashMap.get(valueOf);
        if (draVar != null) {
            return draVar;
        }
        dra draVar2 = new dra(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), draVar2);
        this.s2.put(Integer.valueOf(draVar2.a), Integer.valueOf(i));
        return draVar2;
    }

    public final void z() {
        zoa zoaVar = this.L0;
        if (zoaVar.e(zoaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = zoaVar.getFirstTabId();
        zoaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        E1(false);
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        tqa[] tqaVarArr = this.w1;
        tqaVarArr[i].a.clear();
        tqaVarArr[i].b[0].clear();
        tqaVarArr[i].b[1].clear();
        tqa tqaVar = tqaVarArr[i];
        tqaVar.j[0] = i2;
        tqaVar.i[0] = false;
        tqaVar.l = false;
        tqaVar.m = i3;
        tqaVar.n = (tqaVar.e() - i3) - 1;
        tqa tqaVar2 = tqaVarArr[i];
        if (tqaVar2.n < 0) {
            tqaVar2.n = 0;
        }
        tqaVar2.k = i2;
        tqaVar2.o = true;
        tqaVar2.g = false;
        tqaVar2.p++;
        ypa R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i4 >= ypaVarArr.length) {
                return;
            }
            ypa ypaVar = ypaVarArr[i4];
            if (ypaVar.F == i) {
                ypaVar.x.g1(Math.min(tqaVarArr[i].e() - 1, tqaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final dra z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (dra) this.r2.get(num);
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

    @Override // th3
    public final void o(xh3 xh3Var) {
    }

    @Override // th3
    public final void s() {
    }

    @Override // th3
    public final void v(xh3 xh3Var) {
    }

    @Override // th3
    public final void w(xh3 xh3Var) {
    }
}
