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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class kra extends FrameLayout implements fwb, zu7, uh3, bf9 {
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final bo4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final oe0 G0;
    public final ypa G1;
    public final a H;
    public final ArrayList H0;
    public yl5 H1;
    public final xta I;
    public final ArrayList I0;
    public final iwb I1;
    public final eua J;
    public final ArrayList J0;
    public final s45 J1;
    public final qpa K;
    public final ArrayList K0;
    public final t7d K1;
    public final era L;
    public final gpa L0;
    public boolean L1;
    public final yqa M;
    public final dpa M0;
    public final po M1;
    public final xqa N;
    public final pm1 N0;
    public ArrayList N1;
    public final xqa O;
    public AnimatorSet O0;
    public qz8 O1;
    public final xqa P;
    public final jna P0;
    public final aua P1;
    public final tqa Q;
    public final ArrayList Q0;
    public int Q1;
    public final zpa R;
    public float R0;
    public boolean R1;
    public final xpa S;
    public final em3 S0;
    public int S1;
    public final vpa T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final vqa U;
    public final cpa U0;
    public final SparseArray U1;
    public final wqa V;
    public final int V0;
    public long V1;
    public final rpa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final npa Y1;
    public bd9 Z0;
    public keb Z1;
    public boolean a;
    public final foa a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final goa b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final koa c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final wpa d0;
    public int d1;
    public int d2;
    public int e;
    public final c06 e0;
    public boolean e1;
    public jqa e2;
    public int f;
    public final tpa f0;
    public long f1;
    public sm0 f2;
    public final hra g0;
    public TLRPC.ChatFull g1;
    public vy8 g2;
    public float h;
    public final eoa h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final hra i0;
    public AnimatorSet i1;
    public int i2;
    public final gqa j0;
    public boolean j1;
    public int j2;
    public final gqa k0;
    public boolean k1;
    public int k2;
    public final gqa l0;
    public boolean l1;
    public int l2;
    public final cqa m0;
    public final long m1;
    public y35 m2;
    public float n;
    public final eqa[] n0;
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
    public final qoa u1;
    public int u2;
    public final la9 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final zqa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final cra x1;
    public int x2;
    public final Rect y;
    public final t7 y0;
    public final e y1;
    public final t7 z0;
    public int z1;
    public static final int[] y2 = {0, 1, 2, 4};
    public static final ii3 z2 = new ii3((byte) 3);
    public static final int A2 = bm.M(7.0f);
    public static final int B2 = bm.M(7.0f) + bm.M(14.0f);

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
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kra(Context context, long j, cra craVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, ypa ypaVar, int i4, iwb iwbVar, sm0 sm0Var) {
        super(context);
        int i5;
        TLRPC.ProfileTab profileTab;
        long j2;
        int i6;
        zqa[] zqaVarArr;
        int i7;
        dpa dpaVar;
        int i8;
        int i9;
        vqa vqaVar;
        float f;
        float f2;
        iwb iwbVar2;
        eua euaVar;
        t7 t7Var;
        boolean o0;
        xta xtaVar;
        iwb iwbVar3;
        sm0 sm0Var2;
        int i10;
        int i11;
        int i12;
        eqa[] eqaVarArr;
        View view;
        ?? r9;
        kra kraVar;
        koa koaVar;
        boolean z;
        int i13;
        int i14;
        moa moaVar;
        eqa eqaVar;
        moa moaVar2;
        t7 a;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        TL_bots.BotInfo botInfo;
        kra kraVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        kraVar2.y = new Rect();
        kraVar2.n0 = new eqa[2];
        kraVar2.H0 = new ArrayList(10);
        kraVar2.I0 = new ArrayList(10);
        kraVar2.J0 = new ArrayList(10);
        kraVar2.K0 = new ArrayList(10);
        kraVar2.P0 = new jna(kraVar2, (byte) 0);
        kraVar2.Q0 = new ArrayList();
        kraVar2.W0 = new Paint();
        kraVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        kraVar2.n1 = false;
        kraVar2.o1 = false;
        kraVar2.p1 = new int[]{3, 3};
        kraVar2.u1 = new qoa(kraVar2);
        kraVar2.v1 = -5.0f;
        kraVar2.w1 = new zqa[9];
        kraVar2.M1 = new po((byte) 0);
        kraVar2.U1 = new SparseArray();
        kraVar2.X1 = -1;
        kraVar2.Y1 = new npa(kraVar2);
        kraVar2.a2 = 0.0f;
        kraVar2.l2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        kraVar2.o2 = new RectF();
        kraVar2.q2 = -1;
        kraVar2.r2 = new HashMap();
        kraVar2.s2 = new HashMap();
        kraVar2.v2 = true;
        s45 s45Var = new s45();
        kraVar2.J1 = s45Var;
        s45Var.a(kraVar2.e0(nwb.d6));
        sm0 sm0Var3 = sm0Var == null ? new sm0(s45Var, s45Var, s45Var) : sm0Var;
        kraVar2.F = i4;
        kraVar2.I1 = iwbVar;
        bo4 bo4Var = new bo4(context, iwbVar);
        kraVar2.E = bo4Var;
        bo4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        kraVar2.x1 = craVar;
        kraVar2.G1 = ypaVar;
        int[] iArr = craVar.c;
        long j3 = craVar.s;
        kraVar2.G = j3;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j3 == 0 ? i : 0, iArr[7], iArr[8]};
        kraVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            if (chatFull2 == null) {
                i5 = 1;
                profileTab = null;
                if (i2 != 14 || i2 == 10 || i2 == 11 || i2 == 6) {
                    kraVar2.b1 = i2;
                } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    kraVar2.b1 = 13;
                } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                    kraVar2.b1 = 8;
                } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || kraVar2.w0()))) {
                    kraVar2.b1 = 8;
                } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
                    if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                        int i20 = iArr2[i5];
                        i15 = -1;
                        if (i20 == -1 || i20 > 0) {
                            kraVar2.b1 = i5;
                        }
                    } else {
                        i15 = -1;
                    }
                    if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i19 = iArr2[5]) == i15 || i19 > 0)) {
                        kraVar2.b1 = 5;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i18 = iArr2[3]) == i15 || i18 > 0)) {
                        kraVar2.b1 = 3;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i17 = iArr2[4]) == i15 || i17 > 0)) {
                        kraVar2.b1 = 4;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i16 = iArr2[2]) == i15 || i16 > 0)) {
                        kraVar2.b1 = 2;
                    } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || kraVar2.w0())) {
                        kraVar2.b1 = kraVar2.getInitialTab();
                    } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                        int i21 = -1;
                        if (i2 == -1 || j3 != 0) {
                            int i22 = 0;
                            while (true) {
                                int[] iArr3 = kraVar2.a1;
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
                            kraVar2.b1 = i22;
                        } else {
                            kraVar2.b1 = i2;
                        }
                    } else {
                        kraVar2.b1 = 14;
                    }
                } else {
                    kraVar2.b1 = 14;
                }
                kraVar2.X0(i2);
                kraVar2.g1 = chatFull2;
                kraVar2.h1 = userFull;
                if (chatFull2 != null) {
                    kraVar2.f1 = -chatFull2.migrated_from_chat_id;
                }
                j2 = j;
                kraVar2.m1 = j2;
                i6 = 0;
                while (true) {
                    zqaVarArr = kraVar2.w1;
                    if (i6 < zqaVarArr.length) {
                        break;
                    }
                    zqaVarArr[i6] = new zqa();
                    kraVar2.w1[i6].j[0] = gi3.B(kraVar2.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
                    kraVar2.w1[i6].j[1] = Integer.MAX_VALUE;
                    kraVar2.L(i6);
                    if (kraVar2.f1 != 0 && kraVar2.g1 != null && kraVar2.w1[i6].b[1].size() == 0) {
                        zqa zqaVar = kraVar2.w1[i6];
                        zqaVar.j[1] = kraVar2.g1.migrated_from_max_id;
                        zqaVar.i[1] = false;
                    }
                    i6++;
                }
                kraVar2.y1 = eVar;
                kraVar2.H = eVar.getActionBar();
                kraVar2.I = eVar.getSimpleActionBar();
                kraVar2.p1[0] = kraVar2.d1() > 0 ? bna.o1 : kraVar2.d1();
                kraVar2.p1[1] = kraVar2.d1() > 0 ? bna.p1 : kraVar2.d1();
                dv7 notificationCenter = eVar.getNotificationCenter();
                notificationCenter.getClass();
                t7d t7dVar = new t7d(notificationCenter, kraVar2);
                t7dVar.b(dv7.X);
                t7dVar.b(dv7.v);
                t7dVar.b(1);
                t7dVar.b(dv7.J);
                t7dVar.b(dv7.h2);
                t7dVar.b(dv7.i2);
                t7dVar.b(dv7.j2);
                t7dVar.b(dv7.C5);
                t7dVar.b(dv7.A5);
                t7dVar.b(dv7.i3);
                t7dVar.b(dv7.j3);
                t7dVar.b(dv7.r);
                t7dVar.b(dv7.J3);
                t7dVar.b(dv7.a4);
                t7dVar.b(dv7.h1);
                kraVar2.K1 = t7dVar;
                for (i7 = 0; i7 < 10; i7++) {
                    if (i2 == 4) {
                        bpa bpaVar = new bpa(kraVar2, context, iwbVar);
                        bpaVar.U.c();
                        kraVar2.J0.add(bpaVar);
                    }
                }
                kraVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
                kraVar2.Y0 = false;
                kraVar2.Z0 = null;
                dpaVar = kraVar2.M0;
                if (dpaVar != null) {
                    dpaVar.g(false);
                }
                kraVar2.X0 = false;
                Drawable drawable = context.getResources().getDrawable(R.drawable.photos_header_shadow);
                kraVar2.B0 = drawable;
                lxb.x(kraVar2, drawable, nwb.b7, iwbVar, PorterDuff.Mode.MULTIPLY);
                gpa gpaVar = kraVar2.L0;
                int currentTabId = gpaVar == null ? gpaVar.getCurrentTabId() : i2;
                gpa gpaVar2 = new gpa(kraVar2, context, kraVar2.I1);
                i8 = kraVar2.b1;
                if (i8 != -1) {
                    gpaVar2.setInitialTabId(i8);
                    kraVar2.b1 = -1;
                }
                gpaVar2.c0 = (short) 320;
                int i24 = nwb.ui;
                int i25 = nwb.ti;
                gpaVar2.M = i24;
                gpaVar2.N = i25;
                gpaVar2.updateColors();
                gpaVar2.setUseMinimalWidth(true);
                gpaVar2.setDelegate(new ipa(kraVar2));
                kraVar2.L0 = gpaVar2;
                for (i9 = 1; i9 >= 0; i9--) {
                    kraVar2.c1[i9].clear();
                }
                kraVar2.d1 = 0;
                kraVar2.Q0.clear();
                vqaVar = kraVar2.U;
                if (vqaVar != null) {
                    vqaVar.x.clear();
                }
                if (kraVar2 instanceof ek5) {
                    xta xtaVar2 = kraVar2.I;
                    if (xtaVar2 != null) {
                        dua E = xtaVar2.E();
                        a = E.a(0, R.drawable.outline_header_search);
                        if (!kraVar2.n0() && !kraVar2.u0()) {
                            eua a2 = E.a(0, R.drawable.ic_ab_other);
                            kraVar2.J = a2;
                            a2.setContentDescription(kh6.L0(2131754834));
                            a2.Y(false, false);
                        }
                        f = 10.0f;
                    } else {
                        s6 x = kraVar2.H.x();
                        x.addOnLayoutChangeListener(new hpa(kraVar2));
                        f = 10.0f;
                        if (kraVar2.m1 == kraVar2.y1.getUserConfig().e() && (kraVar2.y1 instanceof as6) && kraVar2.s()) {
                            kraVar2.p0 = x.a(11, R.drawable.outline_header_search);
                        }
                        a = x.a(0, 0);
                    }
                    t7 K = a.M().K(new opa(kraVar2));
                    kraVar2.q0 = K;
                    dpa dpaVar2 = kraVar2.M0;
                    K.setSearchFieldHint(kh6.L0((dpaVar2 != null && dpaVar2.a() && kraVar2.getSelectedTab() == 11) ? 2131745532 : 2131745500));
                    K.setContentDescription(kh6.M0(2131745500, "Search"));
                    if (kraVar2.I != null) {
                        ((eua) K).Y(false, false);
                    } else {
                        K.setTranslationY(bm.M(f));
                        kraVar2.setSearchItemVisibility(kraVar2.w0() ? 8 : 4);
                    }
                } else {
                    f = 10.0f;
                }
                ImageView imageView = new ImageView(context);
                kraVar2.u0 = imageView;
                imageView.setContentDescription(kh6.M0(2131754834, "AccDescrMoreOptions"));
                imageView.setTranslationY(bm.M(f));
                imageView.setVisibility(4);
                if (kraVar2.I == null || kraVar2.n0() || kraVar2.u0()) {
                    f2 = 2.0f;
                    iwbVar2 = iwbVar;
                } else {
                    kraVar2.H.addView(imageView, k1f.e(48, 56, 85));
                    la9 la9Var = new la9(context);
                    kraVar2.v0 = la9Var;
                    la9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    la9Var.e(R.raw.options_to_search, 24, 24);
                    la9Var.getAnimatedDrawable().G *= 2.0f;
                    la9Var.getAnimatedDrawable().h = true;
                    f2 = 2.0f;
                    iwbVar2 = iwbVar;
                    lxb.s(la9Var, nwb.y8, iwbVar2, PorterDuff.Mode.SRC_IN);
                    la9Var.setVisibility(8);
                    kraVar2.H.addView(la9Var, k1f.e(48, 56, 85));
                }
                imageView.setOnClickListener(new kna(kraVar2, (byte) 0));
                euaVar = kraVar2.J;
                if (euaVar != null) {
                    euaVar.setOnClickListener(new kna(kraVar2, (byte) 1));
                }
                t7Var = kraVar2.q0;
                if (t7Var != null && kraVar2.I == null) {
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    int i26 = nwb.G6;
                    lxb.X(searchField, i26, iwbVar2);
                    lxb.D(searchField, nwb.Hj, iwbVar2);
                    lxb.v(searchField, i26, iwbVar2);
                }
                kraVar2.A0 = (byte) 0;
                LinearLayout linearLayout = new LinearLayout(context);
                kraVar2.E0 = linearLayout;
                linearLayout.setAlpha(0.0f);
                linearLayout.setClickable(true);
                linearLayout.setVisibility(4);
                ImageView imageView2 = new ImageView(context);
                kraVar2.F0 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                oe0 oe0Var = new oe0(true);
                kraVar2.G0 = oe0Var;
                imageView2.setImageDrawable(oe0Var);
                int i27 = nwb.y8;
                oe0Var.a(kraVar2.e0(i27));
                int i28 = nwb.z8;
                lxb.R(imageView2, nwb.e0(kraVar2.e0(i28), 1), null, lxb.M(i28), iwbVar2);
                imageView2.setContentDescription(kh6.M0(2131751999, "Close"));
                linearLayout.addView(imageView2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
                kraVar2.Q0.add(imageView2);
                imageView2.setOnClickListener(new kna(kraVar2, (byte) 2));
                NumberTextView numberTextView = new NumberTextView(context);
                kraVar2.D0 = numberTextView;
                numberTextView.setTextSize(18);
                numberTextView.setTypeface(bm.o());
                numberTextView.setTextColor(kraVar2.e0(i27));
                linearLayout.addView(numberTextView, k1f.m(1.0f, 0, -1, 18, 0, 0));
                kraVar2.Q0.add(numberTextView);
                if (!gi3.B(kraVar2.m1)) {
                    if (!kraVar2.w0()) {
                        kraVar2.x0 = kraVar2.G(context, dv7.m1, R.drawable.msg_message, kh6.L0(2131754873));
                        kraVar2.w0 = kraVar2.G(context, 100, R.drawable.msg_forward, kh6.L0(2131750540));
                    }
                    t7 G = kraVar2.G(context, dv7.n1, R.drawable.msg_pin, kh6.L0(2131746911));
                    kraVar2.y0 = G;
                    G.setVisibility(8);
                    t7 G2 = kraVar2.G(context, dv7.o1, R.drawable.msg_unpin, kh6.L0(2131743432));
                    kraVar2.z0 = G2;
                    G2.setVisibility(8);
                    kraVar2.J1();
                }
                kraVar2.o0 = kraVar2.G(context, 101, R.drawable.msg_delete, kh6.M0(2131751556, "Delete"));
                kraVar2.K = new qpa(kraVar2, context);
                kraVar2.L = new era(kraVar2, context);
                kraVar2.N = new xqa(kraVar2, context, 1);
                kraVar2.O = new xqa(kraVar2, context, 2);
                kraVar2.P = new xqa(kraVar2, context, 4);
                kraVar2.Q = new tqa(kraVar2, context, kraVar2.y1.getCurrentAccount(), kraVar2.y1.getResourceProvider());
                kraVar2.R = new zpa(kraVar2, context);
                kraVar2.j0 = new gqa(kraVar2, context, 1);
                kraVar2.k0 = new gqa(kraVar2, context, 4);
                kraVar2.l0 = new gqa(kraVar2, context, 3);
                kraVar2.m0 = new cqa(kraVar2, context);
                kraVar2.S = new xpa(kraVar2, context);
                kraVar2.T = new vpa(kraVar2, context);
                kraVar2.U = new vqa(kraVar2, context);
                kraVar2.V = new wqa(kraVar2, context);
                if (!kraVar2.w0() && !kraVar2.k0() && kraVar2.G == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", kraVar2.y1.getUserConfig().e());
                    bundle.putInt("chatMode", 3);
                    rpa rpaVar = new rpa(kraVar2, context, kraVar2.y1.getParentLayout(), bundle);
                    kraVar2.W = rpaVar;
                    long j4 = kraVar2.m1;
                    rw1 rw1Var = rpaVar.a;
                    rw1Var.s4 = j4;
                    rw1Var.pb = true;
                    rpaVar.setClipToOutline(true);
                    rpaVar.setOutlineProvider(new spa());
                }
                wpa wpaVar = new wpa(kraVar2, context);
                kraVar2.d0 = wpaVar;
                if (kraVar2.G == 0) {
                    wpaVar.e = arrayList;
                    wpaVar.d = currentTabId != 7 ? null : chatFull2;
                }
                kraVar2.f0 = new tpa(kraVar2, context);
                kraVar2.e0 = new c06(new upa(kraVar2));
                kraVar2.g0 = new hra(kraVar2, context, false);
                kraVar2.h0 = new eoa(kraVar2, context);
                kraVar2.i0 = new hra(kraVar2, context, true);
                kraVar2.M = new yqa(kraVar2, context);
                o0 = kraVar2.o0();
                e eVar2 = kraVar2.y1;
                if (!o0) {
                    kraVar2.a0 = new foa(kraVar2, context, eVar2, kraVar2.m1);
                } else if ((eVar2 instanceof ProfileActivity) && (xtaVar = kraVar2.I) != null) {
                    aua C = xtaVar.C(1592593678, kh6.L0(2131745610), null, null);
                    kraVar2.P1 = C;
                    C.a(true, false);
                    C.c(false, false);
                }
                if ((kraVar2.y1 instanceof ProfileActivity) && kraVar2.t0 == null && kraVar2.P1 == null && kraVar2.H != null) {
                    TextView textView = new TextView(context);
                    kraVar2.t0 = textView;
                    textView.setText(kh6.L0(2131745610).toUpperCase());
                    textView.setTypeface(bm.o());
                    int i29 = nwb.Di;
                    lxb.X(textView, i29, iwbVar2);
                    textView.setTextSize(1, 15.0f);
                    textView.setGravity(17);
                    lxb.R(textView, nwb.e0(nwb.r1(0.15f, kraVar2.e0(i29)), 3), null, lxb.K(0.15f, i29), iwbVar2);
                    textView.setPadding(bm.M(19.0f), 0, bm.M(19.0f), 0);
                    kraVar2.H.addView(textView, k1f.e(-2, 56, 85));
                    textView.setOnClickListener(new kna(kraVar2, (byte) 3));
                    textView.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setScaleX(0.4f);
                    textView.setScaleY(0.4f);
                }
                if (kraVar2.y1 instanceof ProfileActivity) {
                    iwbVar3 = iwbVar2;
                    sm0Var2 = sm0Var3;
                } else {
                    e eVar3 = kraVar2.y1;
                    iwb iwbVar4 = iwbVar2;
                    sm0 sm0Var4 = sm0Var3;
                    goa goaVar = new goa(kraVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) kraVar2.y1).a(), iwbVar4, sm0Var4);
                    iwbVar3 = iwbVar4;
                    kraVar2.b0 = goaVar;
                    sm0 sm0Var5 = kraVar2.f2;
                    if (sm0Var5 != null) {
                        goaVar.k(sm0Var5, kraVar2.g2);
                    }
                    kraVar2.K1();
                    kraVar2.c0 = new koa(kraVar2, context, kraVar2.getStoriesController().A(kraVar2.m1, true), new joa(kraVar2, context, eVar, iwbVar3), iwbVar3);
                    sm0Var2 = sm0Var4;
                }
                kraVar2.setWillNotDraw(false);
                i10 = 0;
                i11 = -1;
                i12 = 0;
                while (true) {
                    eqaVarArr = kraVar2.n0;
                    if (i12 < eqaVarArr.length) {
                        break;
                    }
                    if (i12 == 0 && (eqaVar = eqaVarArr[i12]) != null && (moaVar2 = eqaVar.x) != null) {
                        i11 = moaVar2.K0();
                        if (i11 != kraVar2.n0[i12].x.A() - 1) {
                            re9 re9Var = (re9) kraVar2.n0[i12].h.L(i11);
                            if (re9Var != null) {
                                i10 = re9Var.a.getTop();
                            } else {
                                i11 = -1;
                            }
                        } else {
                            i13 = i10;
                            i14 = -1;
                            loa loaVar = new loa(kraVar2, context);
                            kraVar2.addView(loaVar, k1f.d(-1, -1.0f, 51, 0.0f, kraVar2.M0(), 0.0f, 0.0f));
                            if (i12 == 1) {
                                loaVar.setTranslationX(bm.q.x);
                            }
                            kraVar2.n0[i12] = loaVar;
                            loaVar.O = iwbVar3;
                            moaVar = new moa(kraVar2, loaVar);
                            loaVar.x = moaVar;
                            moaVar.O = new noa(kraVar2, loaVar);
                            kraVar2.n0[i12].d = new je3();
                            kraVar2.n0[i12].d.n(280L);
                            kraVar2.n0[i12].d.o(t63.h);
                            eqa eqaVar2 = kraVar2.n0[i12];
                            eqaVar2.d.m = false;
                            eqaVar2.h = new ooa(kraVar2, context, iwbVar3, loaVar, moaVar);
                            kraVar2.n0[i12].h.setFastScrollEnabled(1);
                            kraVar2.n0[i12].h.setScrollingTouchSlop(1);
                            kraVar2.n0[i12].h.setPinnedSectionOffsetY(-bm.M(f2));
                            kraVar2.n0[i12].h.setPadding(0, bm.M(54.0f), 0, 0);
                            kraVar2.n0[i12].h.setItemAnimator(null);
                            kraVar2.n0[i12].h.setClipToPadding(false);
                            kraVar2.n0[i12].h.setSectionsType(2);
                            kraVar2.n0[i12].h.setLayoutManager(moaVar);
                            eqa eqaVar3 = kraVar2.n0[i12];
                            eqaVar3.addView(eqaVar3.h, k1f.c(-1.0f, -1));
                            kraVar2.n0[i12].n = new dqa(context);
                            eqa eqaVar4 = kraVar2.n0[i12];
                            dqa dqaVar = eqaVar4.n;
                            poa poaVar = new poa(kraVar2);
                            eqaVar4.r = poaVar;
                            dqaVar.setLayoutManager(poaVar);
                            eqa eqaVar5 = kraVar2.n0[i12];
                            eqaVar5.addView(eqaVar5.n, k1f.c(-1.0f, -1));
                            kraVar2.n0[i12].n.setVisibility(8);
                            kraVar2.n0[i12].n.i(new roa(loaVar));
                            kraVar2.n0[i12].h.i(new soa(kraVar2, loaVar));
                            iwbVar3 = iwbVar;
                            kraVar2.n0[i12].h.setOnItemClickListener(new aq1(kraVar2, loaVar, context, j2, iwbVar3, (byte) 2));
                            kraVar2.n0[i12].h.setOnScrollListener(new voa(kraVar2, loaVar, moaVar));
                            kraVar2.n0[i12].h.setOnItemLongClickListener(new woa(kraVar2, loaVar));
                            if (i12 == 0 && i14 != -1) {
                                moaVar.g1(i14, i13);
                            }
                            eqa eqaVar6 = kraVar2.n0[i12];
                            eqaVar6.y = new xoa(context, eqaVar6.h);
                            kraVar2.n0[i12].y.setVisibility(8);
                            eqa eqaVar7 = kraVar2.n0[i12];
                            eqaVar7.h.I0(eqaVar7.y, k1f.c(-1.0f, -1));
                            kraVar2.n0[i12].s = new yoa(kraVar2, context, iwbVar3, loaVar);
                            yoa yoaVar = kraVar2.n0[i12].s;
                            yoaVar.x = false;
                            yoaVar.setClipToOutline(true);
                            kraVar2.n0[i12].s.setOutlineProvider(new zoa());
                            if (i12 == 0) {
                                kraVar2.n0[i12].setVisibility(8);
                            }
                            eqa eqaVar8 = kraVar2.n0[i12];
                            eqaVar8.w = new apa(kraVar2, context, eqaVar8.s, iwbVar3);
                            kraVar2.n0[i12].w.d(8, false);
                            kraVar2.n0[i12].w.setAnimateLayoutChange(true);
                            kraVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(kraVar2, (byte) 11));
                            eqa eqaVar9 = kraVar2.n0[i12];
                            eqaVar9.addView(eqaVar9.w, k1f.c(-1.0f, -1));
                            kraVar2.n0[i12].w.setOnTouchListener(new m12((byte) 25));
                            kraVar2.n0[i12].w.e(true, false);
                            kraVar2.n0[i12].w.d.setText(kh6.M0(2131747837, "NoResult"));
                            kraVar2.n0[i12].w.f.setVisibility(8);
                            kraVar2.n0[i12].w.e.setText(kh6.L0(2131745471));
                            kraVar2.n0[i12].w.f.setVisibility(8);
                            eqa eqaVar10 = kraVar2.n0[i12];
                            eqaVar10.w.addView(eqaVar10.s, k1f.d(-1, -1.0f, dv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                            eqa eqaVar11 = kraVar2.n0[i12];
                            eqaVar11.h.setEmptyView(eqaVar11.w);
                            kraVar2.n0[i12].h.w1(0, true);
                            eqa eqaVar12 = kraVar2.n0[i12];
                            eqaVar12.E = new z17(eqaVar12.h, eqaVar12.x);
                            i12++;
                            j2 = j;
                            i10 = i13;
                            i11 = i14;
                        }
                    }
                    i13 = i10;
                    i14 = i11;
                    loa loaVar2 = new loa(kraVar2, context);
                    kraVar2.addView(loaVar2, k1f.d(-1, -1.0f, 51, 0.0f, kraVar2.M0(), 0.0f, 0.0f));
                    if (i12 == 1) {
                    }
                    kraVar2.n0[i12] = loaVar2;
                    loaVar2.O = iwbVar3;
                    moaVar = new moa(kraVar2, loaVar2);
                    loaVar2.x = moaVar;
                    moaVar.O = new noa(kraVar2, loaVar2);
                    kraVar2.n0[i12].d = new je3();
                    kraVar2.n0[i12].d.n(280L);
                    kraVar2.n0[i12].d.o(t63.h);
                    eqa eqaVar22 = kraVar2.n0[i12];
                    eqaVar22.d.m = false;
                    eqaVar22.h = new ooa(kraVar2, context, iwbVar3, loaVar2, moaVar);
                    kraVar2.n0[i12].h.setFastScrollEnabled(1);
                    kraVar2.n0[i12].h.setScrollingTouchSlop(1);
                    kraVar2.n0[i12].h.setPinnedSectionOffsetY(-bm.M(f2));
                    kraVar2.n0[i12].h.setPadding(0, bm.M(54.0f), 0, 0);
                    kraVar2.n0[i12].h.setItemAnimator(null);
                    kraVar2.n0[i12].h.setClipToPadding(false);
                    kraVar2.n0[i12].h.setSectionsType(2);
                    kraVar2.n0[i12].h.setLayoutManager(moaVar);
                    eqa eqaVar32 = kraVar2.n0[i12];
                    eqaVar32.addView(eqaVar32.h, k1f.c(-1.0f, -1));
                    kraVar2.n0[i12].n = new dqa(context);
                    eqa eqaVar42 = kraVar2.n0[i12];
                    dqa dqaVar2 = eqaVar42.n;
                    poa poaVar2 = new poa(kraVar2);
                    eqaVar42.r = poaVar2;
                    dqaVar2.setLayoutManager(poaVar2);
                    eqa eqaVar52 = kraVar2.n0[i12];
                    eqaVar52.addView(eqaVar52.n, k1f.c(-1.0f, -1));
                    kraVar2.n0[i12].n.setVisibility(8);
                    kraVar2.n0[i12].n.i(new roa(loaVar2));
                    kraVar2.n0[i12].h.i(new soa(kraVar2, loaVar2));
                    iwbVar3 = iwbVar;
                    kraVar2.n0[i12].h.setOnItemClickListener(new aq1(kraVar2, loaVar2, context, j2, iwbVar3, (byte) 2));
                    kraVar2.n0[i12].h.setOnScrollListener(new voa(kraVar2, loaVar2, moaVar));
                    kraVar2.n0[i12].h.setOnItemLongClickListener(new woa(kraVar2, loaVar2));
                    if (i12 == 0) {
                        moaVar.g1(i14, i13);
                    }
                    eqa eqaVar62 = kraVar2.n0[i12];
                    eqaVar62.y = new xoa(context, eqaVar62.h);
                    kraVar2.n0[i12].y.setVisibility(8);
                    eqa eqaVar72 = kraVar2.n0[i12];
                    eqaVar72.h.I0(eqaVar72.y, k1f.c(-1.0f, -1));
                    kraVar2.n0[i12].s = new yoa(kraVar2, context, iwbVar3, loaVar2);
                    yoa yoaVar2 = kraVar2.n0[i12].s;
                    yoaVar2.x = false;
                    yoaVar2.setClipToOutline(true);
                    kraVar2.n0[i12].s.setOutlineProvider(new zoa());
                    if (i12 == 0) {
                    }
                    eqa eqaVar82 = kraVar2.n0[i12];
                    eqaVar82.w = new apa(kraVar2, context, eqaVar82.s, iwbVar3);
                    kraVar2.n0[i12].w.d(8, false);
                    kraVar2.n0[i12].w.setAnimateLayoutChange(true);
                    kraVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(kraVar2, (byte) 11));
                    eqa eqaVar92 = kraVar2.n0[i12];
                    eqaVar92.addView(eqaVar92.w, k1f.c(-1.0f, -1));
                    kraVar2.n0[i12].w.setOnTouchListener(new m12((byte) 25));
                    kraVar2.n0[i12].w.e(true, false);
                    kraVar2.n0[i12].w.d.setText(kh6.M0(2131747837, "NoResult"));
                    kraVar2.n0[i12].w.f.setVisibility(8);
                    kraVar2.n0[i12].w.e.setText(kh6.L0(2131745471));
                    kraVar2.n0[i12].w.f.setVisibility(8);
                    eqa eqaVar102 = kraVar2.n0[i12];
                    eqaVar102.w.addView(eqaVar102.s, k1f.d(-1, -1.0f, dv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    eqa eqaVar112 = kraVar2.n0[i12];
                    eqaVar112.h.setEmptyView(eqaVar112.w);
                    kraVar2.n0[i12].h.w1(0, true);
                    eqa eqaVar122 = kraVar2.n0[i12];
                    eqaVar122.E = new z17(eqaVar122.h, eqaVar122.x);
                    i12++;
                    j2 = j;
                    i10 = i13;
                    i11 = i14;
                }
                view = kraVar2.c0;
                if (view != null) {
                    kraVar2.addView(view, k1f.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
                }
                pm1 pm1Var = new pm1(context);
                kraVar2.N0 = pm1Var;
                pm1Var.g0((int) (System.currentTimeMillis() / 1000), false, false);
                pm1Var.setAlpha(0.0f);
                int i30 = nwb.nd;
                int i31 = nwb.be;
                pm1Var.T0 = i30;
                pm1Var.U0 = i31;
                pm1Var.setTranslationY(-bm.M(48.0f));
                kraVar2.addView(pm1Var, k1f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
                for (eqa eqaVar13 : kraVar2.n0) {
                    oe9 fastScroll = eqaVar13.h.getFastScroll();
                    if (fastScroll != null) {
                        fastScroll.a(sm0Var2, kraVar2.I != null ? v2e.l(iwbVar3) : v2e.n(iwbVar3));
                    }
                }
                if (kraVar2.I()) {
                    wm0 l = kraVar2.I != null ? v2e.l(iwbVar3) : v2e.n(iwbVar3);
                    em3 em3Var = new em3(context);
                    kraVar2.S0 = em3Var;
                    int M = bm.M(11.0f);
                    int i32 = B2;
                    em3Var.setPadding(M, i32, bm.M(11.0f), i32);
                    qm0 b = sm0Var2.b(em3Var, l);
                    b.s(bm.M(24.0f));
                    b.r(bm.M(7.0f));
                    em3Var.setBlurredBackground(b);
                    FrameLayout frameLayout = new FrameLayout(context);
                    kraVar2.T0 = frameLayout;
                    em3Var.addView(frameLayout);
                    em3Var.j(frameLayout, true, false);
                    em3Var.setOnAnimatedHeightChangedListener(new jna(kraVar2, (byte) 1));
                    cpa cpaVar = new cpa(kraVar2, context, eVar, this, iwbVar3);
                    kraVar2.U0 = cpaVar;
                    frameLayout.addView(cpaVar);
                    em3Var.setCallFragmentContextView(cpaVar);
                    kraVar2.addView(em3Var, k1f.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
                    cpaVar.setDelegate(new lna(kraVar2));
                    qm0 b2 = sm0Var2.b(kraVar2.L0, l);
                    js8.r(b2, bm.M(18.0f), 6.666f);
                    kraVar2.L0.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
                    kraVar2.L0.setClipToPadding(false);
                    kraVar2.L0.setBackground(null);
                    kraVar2.L0.setBlurredBackground(b2);
                    kraVar2.L0.setOpen(false);
                    kraVar2.addView(kraVar2.L0, k1f.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
                    Context context2 = kraVar2.getContext();
                    e eVar4 = kraVar2.y1;
                    dpa dpaVar3 = new dpa(kraVar2, context2, eVar4, eVar4.getCurrentAccount(), kraVar2.k0() ? 0L : kraVar2.m1, iwbVar);
                    kra kraVar3 = kraVar2;
                    kraVar3.M0 = dpaVar3;
                    dpaVar3.d(sm0Var2, l);
                    dpaVar3.setShown(0.0f);
                    kraVar3.addView(dpaVar3, k1f.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
                    if (kraVar3.I == null) {
                        qm0 b3 = sm0Var2.b(kraVar3.E0, l);
                        js8.r(b3, bm.M(18.0f), 6.666f);
                        kraVar3.E0.setBackground(b3);
                        z = false;
                        kraVar3.E0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                        kraVar3.addView(kraVar3.E0, k1f.e(-1, 50, 51));
                    } else {
                        z = false;
                    }
                    kraVar3.p();
                    kraVar = kraVar3;
                    r9 = z;
                } else {
                    r9 = 0;
                    kraVar = kraVar2;
                }
                kraVar.S1(r9);
                kraVar.E1(r9);
                kraVar.C(r9, r9);
                if (kraVar.a1[r9] >= 0) {
                    kraVar.K0(r9);
                }
                koaVar = kraVar.c0;
                if (koaVar != null || i3 <= 0) {
                }
                koaVar.setInitialTabId(i3);
                return;
            }
            profileTab = chatFull2.main_tab;
        }
        i5 = 1;
        if (i2 != 14) {
        }
        kraVar2.b1 = i2;
        kraVar2.X0(i2);
        kraVar2.g1 = chatFull2;
        kraVar2.h1 = userFull;
        if (chatFull2 != null) {
        }
        j2 = j;
        kraVar2.m1 = j2;
        i6 = 0;
        while (true) {
            zqaVarArr = kraVar2.w1;
            if (i6 < zqaVarArr.length) {
            }
            i6++;
        }
        kraVar2.y1 = eVar;
        kraVar2.H = eVar.getActionBar();
        kraVar2.I = eVar.getSimpleActionBar();
        kraVar2.p1[0] = kraVar2.d1() > 0 ? bna.o1 : kraVar2.d1();
        kraVar2.p1[1] = kraVar2.d1() > 0 ? bna.p1 : kraVar2.d1();
        dv7 notificationCenter2 = eVar.getNotificationCenter();
        notificationCenter2.getClass();
        t7d t7dVar2 = new t7d(notificationCenter2, kraVar2);
        t7dVar2.b(dv7.X);
        t7dVar2.b(dv7.v);
        t7dVar2.b(1);
        t7dVar2.b(dv7.J);
        t7dVar2.b(dv7.h2);
        t7dVar2.b(dv7.i2);
        t7dVar2.b(dv7.j2);
        t7dVar2.b(dv7.C5);
        t7dVar2.b(dv7.A5);
        t7dVar2.b(dv7.i3);
        t7dVar2.b(dv7.j3);
        t7dVar2.b(dv7.r);
        t7dVar2.b(dv7.J3);
        t7dVar2.b(dv7.a4);
        t7dVar2.b(dv7.h1);
        kraVar2.K1 = t7dVar2;
        while (i7 < 10) {
        }
        kraVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        kraVar2.Y0 = false;
        kraVar2.Z0 = null;
        dpaVar = kraVar2.M0;
        if (dpaVar != null) {
        }
        kraVar2.X0 = false;
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.photos_header_shadow);
        kraVar2.B0 = drawable2;
        lxb.x(kraVar2, drawable2, nwb.b7, iwbVar, PorterDuff.Mode.MULTIPLY);
        gpa gpaVar3 = kraVar2.L0;
        if (gpaVar3 == null) {
        }
        gpa gpaVar22 = new gpa(kraVar2, context, kraVar2.I1);
        i8 = kraVar2.b1;
        if (i8 != -1) {
        }
        gpaVar22.c0 = (short) 320;
        int i242 = nwb.ui;
        int i252 = nwb.ti;
        gpaVar22.M = i242;
        gpaVar22.N = i252;
        gpaVar22.updateColors();
        gpaVar22.setUseMinimalWidth(true);
        gpaVar22.setDelegate(new ipa(kraVar2));
        kraVar2.L0 = gpaVar22;
        while (i9 >= 0) {
        }
        kraVar2.d1 = 0;
        kraVar2.Q0.clear();
        vqaVar = kraVar2.U;
        if (vqaVar != null) {
        }
        if (kraVar2 instanceof ek5) {
        }
        ImageView imageView3 = new ImageView(context);
        kraVar2.u0 = imageView3;
        imageView3.setContentDescription(kh6.M0(2131754834, "AccDescrMoreOptions"));
        imageView3.setTranslationY(bm.M(f));
        imageView3.setVisibility(4);
        if (kraVar2.I == null) {
        }
        f2 = 2.0f;
        iwbVar2 = iwbVar;
        imageView3.setOnClickListener(new kna(kraVar2, (byte) 0));
        euaVar = kraVar2.J;
        if (euaVar != null) {
        }
        t7Var = kraVar2.q0;
        if (t7Var != null) {
            EditTextBoldCursor searchField2 = t7Var.getSearchField();
            int i262 = nwb.G6;
            lxb.X(searchField2, i262, iwbVar2);
            lxb.D(searchField2, nwb.Hj, iwbVar2);
            lxb.v(searchField2, i262, iwbVar2);
        }
        kraVar2.A0 = (byte) 0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        kraVar2.E0 = linearLayout2;
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setClickable(true);
        linearLayout2.setVisibility(4);
        ImageView imageView22 = new ImageView(context);
        kraVar2.F0 = imageView22;
        imageView22.setScaleType(ImageView.ScaleType.CENTER);
        oe0 oe0Var2 = new oe0(true);
        kraVar2.G0 = oe0Var2;
        imageView22.setImageDrawable(oe0Var2);
        int i272 = nwb.y8;
        oe0Var2.a(kraVar2.e0(i272));
        int i282 = nwb.z8;
        lxb.R(imageView22, nwb.e0(kraVar2.e0(i282), 1), null, lxb.M(i282), iwbVar2);
        imageView22.setContentDescription(kh6.M0(2131751999, "Close"));
        linearLayout2.addView(imageView22, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
        kraVar2.Q0.add(imageView22);
        imageView22.setOnClickListener(new kna(kraVar2, (byte) 2));
        NumberTextView numberTextView2 = new NumberTextView(context);
        kraVar2.D0 = numberTextView2;
        numberTextView2.setTextSize(18);
        numberTextView2.setTypeface(bm.o());
        numberTextView2.setTextColor(kraVar2.e0(i272));
        linearLayout2.addView(numberTextView2, k1f.m(1.0f, 0, -1, 18, 0, 0));
        kraVar2.Q0.add(numberTextView2);
        if (!gi3.B(kraVar2.m1)) {
        }
        kraVar2.o0 = kraVar2.G(context, 101, R.drawable.msg_delete, kh6.M0(2131751556, "Delete"));
        kraVar2.K = new qpa(kraVar2, context);
        kraVar2.L = new era(kraVar2, context);
        kraVar2.N = new xqa(kraVar2, context, 1);
        kraVar2.O = new xqa(kraVar2, context, 2);
        kraVar2.P = new xqa(kraVar2, context, 4);
        kraVar2.Q = new tqa(kraVar2, context, kraVar2.y1.getCurrentAccount(), kraVar2.y1.getResourceProvider());
        kraVar2.R = new zpa(kraVar2, context);
        kraVar2.j0 = new gqa(kraVar2, context, 1);
        kraVar2.k0 = new gqa(kraVar2, context, 4);
        kraVar2.l0 = new gqa(kraVar2, context, 3);
        kraVar2.m0 = new cqa(kraVar2, context);
        kraVar2.S = new xpa(kraVar2, context);
        kraVar2.T = new vpa(kraVar2, context);
        kraVar2.U = new vqa(kraVar2, context);
        kraVar2.V = new wqa(kraVar2, context);
        if (!kraVar2.w0()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", kraVar2.y1.getUserConfig().e());
            bundle2.putInt("chatMode", 3);
            rpa rpaVar2 = new rpa(kraVar2, context, kraVar2.y1.getParentLayout(), bundle2);
            kraVar2.W = rpaVar2;
            long j42 = kraVar2.m1;
            rw1 rw1Var2 = rpaVar2.a;
            rw1Var2.s4 = j42;
            rw1Var2.pb = true;
            rpaVar2.setClipToOutline(true);
            rpaVar2.setOutlineProvider(new spa());
        }
        wpa wpaVar2 = new wpa(kraVar2, context);
        kraVar2.d0 = wpaVar2;
        if (kraVar2.G == 0) {
        }
        kraVar2.f0 = new tpa(kraVar2, context);
        kraVar2.e0 = new c06(new upa(kraVar2));
        kraVar2.g0 = new hra(kraVar2, context, false);
        kraVar2.h0 = new eoa(kraVar2, context);
        kraVar2.i0 = new hra(kraVar2, context, true);
        kraVar2.M = new yqa(kraVar2, context);
        o0 = kraVar2.o0();
        e eVar22 = kraVar2.y1;
        if (!o0) {
        }
        if (kraVar2.y1 instanceof ProfileActivity) {
            TextView textView2 = new TextView(context);
            kraVar2.t0 = textView2;
            textView2.setText(kh6.L0(2131745610).toUpperCase());
            textView2.setTypeface(bm.o());
            int i292 = nwb.Di;
            lxb.X(textView2, i292, iwbVar2);
            textView2.setTextSize(1, 15.0f);
            textView2.setGravity(17);
            lxb.R(textView2, nwb.e0(nwb.r1(0.15f, kraVar2.e0(i292)), 3), null, lxb.K(0.15f, i292), iwbVar2);
            textView2.setPadding(bm.M(19.0f), 0, bm.M(19.0f), 0);
            kraVar2.H.addView(textView2, k1f.e(-2, 56, 85));
            textView2.setOnClickListener(new kna(kraVar2, (byte) 3));
            textView2.setVisibility(8);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.4f);
            textView2.setScaleY(0.4f);
        }
        if (kraVar2.y1 instanceof ProfileActivity) {
        }
        kraVar2.setWillNotDraw(false);
        i10 = 0;
        i11 = -1;
        i12 = 0;
        while (true) {
            eqaVarArr = kraVar2.n0;
            if (i12 < eqaVarArr.length) {
            }
            eqa eqaVar822 = kraVar2.n0[i12];
            eqaVar822.w = new apa(kraVar2, context, eqaVar822.s, iwbVar3);
            kraVar2.n0[i12].w.d(8, false);
            kraVar2.n0[i12].w.setAnimateLayoutChange(true);
            kraVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(kraVar2, (byte) 11));
            eqa eqaVar922 = kraVar2.n0[i12];
            eqaVar922.addView(eqaVar922.w, k1f.c(-1.0f, -1));
            kraVar2.n0[i12].w.setOnTouchListener(new m12((byte) 25));
            kraVar2.n0[i12].w.e(true, false);
            kraVar2.n0[i12].w.d.setText(kh6.M0(2131747837, "NoResult"));
            kraVar2.n0[i12].w.f.setVisibility(8);
            kraVar2.n0[i12].w.e.setText(kh6.L0(2131745471));
            kraVar2.n0[i12].w.f.setVisibility(8);
            eqa eqaVar1022 = kraVar2.n0[i12];
            eqaVar1022.w.addView(eqaVar1022.s, k1f.d(-1, -1.0f, dv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            eqa eqaVar1122 = kraVar2.n0[i12];
            eqaVar1122.h.setEmptyView(eqaVar1122.w);
            kraVar2.n0[i12].h.w1(0, true);
            eqa eqaVar1222 = kraVar2.n0[i12];
            eqaVar1222.E = new z17(eqaVar1222.h, eqaVar1222.x);
            i12++;
            j2 = j;
            i10 = i13;
            i11 = i14;
        }
        view = kraVar2.c0;
        if (view != null) {
        }
        pm1 pm1Var2 = new pm1(context);
        kraVar2.N0 = pm1Var2;
        pm1Var2.g0((int) (System.currentTimeMillis() / 1000), false, false);
        pm1Var2.setAlpha(0.0f);
        int i302 = nwb.nd;
        int i312 = nwb.be;
        pm1Var2.T0 = i302;
        pm1Var2.U0 = i312;
        pm1Var2.setTranslationY(-bm.M(48.0f));
        kraVar2.addView(pm1Var2, k1f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        while (r4 < r2) {
        }
        if (kraVar2.I()) {
        }
        kraVar.S1(r9);
        kraVar.E1(r9);
        kraVar.C(r9, r9);
        if (kraVar.a1[r9] >= 0) {
        }
        koaVar = kraVar.c0;
        if (koaVar != null) {
        }
    }

    public static wi H(int i, long j, iwb iwbVar, Context context) {
        wi wiVar = new wi(context, iwbVar);
        ImageView imageView = (ImageView) wiVar.d;
        TextView textView = (TextView) wiVar.c;
        if (i == 0) {
            if (gi3.B(j)) {
                textView.setText(kh6.M0(2131747866, null));
                return wiVar;
            }
            textView.setText(kh6.M0(2131747868, null));
            return wiVar;
        }
        if (i == 1) {
            if (gi3.B(j)) {
                textView.setText(kh6.M0(2131747827, null));
                return wiVar;
            }
            textView.setText(kh6.M0(2131747828, null));
            return wiVar;
        }
        if (i == 2) {
            if (gi3.B(j)) {
                textView.setText(kh6.M0(2131747822, null));
                return wiVar;
            }
            textView.setText(kh6.M0(2131747823, null));
            return wiVar;
        }
        if (i == 3) {
            if (gi3.B(j)) {
                textView.setText(kh6.M0(2131747824, null));
                return wiVar;
            }
            textView.setText(kh6.M0(2131747825, null));
            return wiVar;
        }
        if (i == 4) {
            if (gi3.B(j)) {
                textView.setText(kh6.M0(2131747829, null));
                return wiVar;
            }
            textView.setText(kh6.M0(2131747830, null));
            return wiVar;
        }
        if (i == 5) {
            if (gi3.B(j)) {
                textView.setText(kh6.M0(2131747826, null));
                return wiVar;
            }
            textView.setText(kh6.M0(2131747878, null));
            return wiVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(kh6.M0(2131747876, null));
            return wiVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return wiVar;
    }

    public static int S(View view) {
        if (view instanceof ora) {
            return ((ora) view).getMessageId();
        }
        if (view instanceof dna) {
            return ((dna) view).getMessage().f1();
        }
        if (view instanceof yma) {
            return ((yma) view).getMessage().f1();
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
        if (we2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    private hra getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public reb getStoriesController() {
        return xi7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(eqa eqaVar, zqa[] zqaVarArr, boolean z) {
        wx9 wx9Var;
        if (!z) {
            if (eqaVar.G == null || (wx9Var = eqaVar.H) == null) {
                return;
            }
            bm.r(wx9Var);
            eqaVar.H.run();
            eqaVar.H = null;
            eqaVar.G = null;
            return;
        }
        if (bna.q1 <= 0 || eqaVar.G != null || eqaVar.I || eqaVar.h.getFastScroll() == null || !eqaVar.h.getFastScroll().b0 || eqaVar.h.getFastScroll().getVisibility() != 0 || zqaVarArr[0].e() < 50) {
            return;
        }
        int i = bna.q1;
        int i2 = i - 1;
        if (i != i2) {
            bna.q1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", bna.q1).apply();
        }
        eqaVar.I = true;
        Context context = eqaVar.getContext();
        mz8 mz8Var = new mz8(context, (byte) 7);
        TextView textView = new TextView(context);
        bh4.u(14.0f, 2131745072, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = nwb.gg;
        lxb.X(textView, i3, null);
        int M = bm.M(6.0f);
        int i4 = nwb.hg;
        ShapeDrawable b0 = nwb.b0(M, nwb.x0(null, i4, false));
        hxb M2 = lxb.M(i4);
        mz8Var.setBackground(b0);
        lxb.j(mz8Var, b0, M2, null, null);
        mz8Var.addView(textView, k1f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        hna hnaVar = new hna(context);
        hnaVar.a = new Random();
        Paint paint = new Paint(1);
        hnaVar.b = paint;
        Paint paint2 = new Paint(1);
        hnaVar.c = paint2;
        hnaVar.f = 1.0f;
        hnaVar.h = 0.0f;
        paint.setColor(vo2.o(nwb.x0(null, i3, false), 76));
        paint2.setColor(nwb.x0(null, i3, false));
        Paint paint3 = new Paint();
        hnaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, bm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        hnaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        mz8Var.addView(hnaVar, k1f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        eqaVar.G = mz8Var;
        eqaVar.addView(mz8Var, k1f.c(-2.0f, -2));
        eqaVar.G.setAlpha(0.0f);
        eqaVar.G.setScaleX(0.8f);
        eqaVar.G.setScaleY(0.8f);
        eqaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        eqaVar.invalidate();
        wx9 wx9Var2 = new wx9((Object) eqaVar, (Object) mz8Var, (byte) 26);
        eqaVar.H = wx9Var2;
        bm.g3(wx9Var2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        xta xtaVar = this.I;
        if (xtaVar != null) {
            xtaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(dqa dqaVar) {
        if (!this.h2 || dqaVar == null) {
            return;
        }
        dqaVar.k3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dqaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.j2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.k2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.k2;
            dqaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        aua auaVar = this.P1;
        if (auaVar != null) {
            auaVar.c(z, true);
            return;
        }
        TextView textView = this.t0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new una(this, z, b)).start();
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
    public final void A(eqa eqaVar, hf9 hf9Var, ra6 ra6Var) {
        int i;
        int i2;
        boolean[] zArr;
        ig9 L;
        ooa ooaVar;
        keb kebVar;
        if (this.r1 || this.O1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (hf9Var.getFastScroll() == null || !hf9Var.getFastScroll().n || currentTimeMillis - eqaVar.a >= 300) {
            eqaVar.a = currentTimeMillis;
            if (this.Y0 && this.X0 && eqaVar.F != 11) {
                return;
            }
            int i3 = 7;
            if (eqaVar.F != 7) {
                int K0 = ra6Var.K0();
                int abs = K0 == -1 ? 0 : Math.abs(ra6Var.M0() - K0) + 1;
                int b = hf9Var.getAdapter() == null ? 0 : hf9Var.getAdapter().b();
                int i4 = eqaVar.F;
                int[] iArr = this.p1;
                zqa[] zqaVarArr = this.w1;
                if (i4 == 0 || i4 == 1 || i4 == 2 || i4 == 4) {
                    b = zqaVarArr[i4].d() + zqaVarArr[i4].a.size();
                    zqa zqaVar = zqaVarArr[i4];
                    if (zqaVar.h && zqaVar.e.size() > 2 && eqaVar.F == 0 && zqaVarArr[i4].a.size() != 0) {
                        float f = i4 == 0 ? iArr[0] : 1;
                        int measuredHeight = (int) ((hf9Var.getMeasuredHeight() / (hf9Var.getMeasuredWidth() / f)) * f * 1.5f);
                        if (measuredHeight < 100) {
                            measuredHeight = 100;
                        }
                        if (measuredHeight < ((kqa) zqaVarArr[i4].e.get(1)).b) {
                            measuredHeight = ((kqa) zqaVarArr[i4].e.get(1)).b;
                        }
                        if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < zqaVarArr[i4].m && zqaVarArr[0].m - i > measuredHeight)) {
                            qz8 qz8Var = new qz8((Object) this, i4, (Object) hf9Var, (byte) 9);
                            this.O1 = qz8Var;
                            bm.f3(qz8Var);
                            return;
                        }
                    }
                }
                int i5 = eqaVar.F;
                if (i5 != 7) {
                    boolean m0 = m0(i5);
                    int i6 = eqaVar.F;
                    if (m0) {
                        hra A1 = A1(i6);
                        if (A1 == null || (kebVar = A1.s) == null || K0 + abs <= kebVar.i() - iArr[1]) {
                            return;
                        }
                        A1.P();
                        return;
                    }
                    int i7 = 6;
                    if (i6 == 6) {
                        if (abs > 0) {
                            xpa xpaVar = this.S;
                            boolean z = xpaVar.h;
                            ArrayList arrayList = xpaVar.d;
                            if (z || xpaVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                                return;
                            }
                            xpaVar.E(((TLRPC.Chat) k10.g(1, arrayList)).id);
                            return;
                        }
                        return;
                    }
                    e eVar = this.y1;
                    if (i6 == 11) {
                        int i8 = 0;
                        int i9 = -1;
                        while (true) {
                            int childCount = eqaVar.h.getChildCount();
                            ooaVar = eqaVar.h;
                            if (i8 >= childCount) {
                                break;
                            }
                            View childAt = ooaVar.getChildAt(i8);
                            eqaVar.h.getClass();
                            i9 = Math.max(RecyclerView.S(childAt), i9);
                            i8++;
                        }
                        mf9 adapter = ooaVar.getAdapter();
                        wqa wqaVar = this.V;
                        int i10 = i9 + 1;
                        if (adapter != wqaVar) {
                            if (i10 >= eVar.getMessagesController().F1().i.size()) {
                                eVar.getMessagesController().F1().g(false);
                                return;
                            }
                            return;
                        } else {
                            if (i10 < wqaVar.h.size() + wqaVar.e.size() || wqaVar.s || wqaVar.r) {
                                return;
                            }
                            wqaVar.r = true;
                            wqaVar.F();
                            return;
                        }
                    }
                    if (i6 == 10 || i6 == 12 || i6 == 13 || i6 == 14) {
                        return;
                    }
                    int i11 = i6 == 0 ? 3 : i6 == 5 ? 10 : 6;
                    int i12 = i6 == 15 ? 8 : i6;
                    if (abs + K0 > b - i11 || zqaVarArr[i12].o) {
                        zqa zqaVar2 = zqaVarArr[i12];
                        if (!zqaVar2.g) {
                            if (i6 == 0) {
                                byte b2 = zqaVarArr[0].q;
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        i2 = 0;
                                        zArr = zqaVar2.i;
                                        if (zArr[0]) {
                                            zqaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.m1, 50, zqaVarArr[i12].j[0], 0, i2, this.G, 1, eVar.getClassGuid(), zqaVarArr[i12].p, null, null);
                                        } else if (this.f1 != 0 && !zArr[1]) {
                                            zqaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.f1, 50, zqaVarArr[i12].j[1], 0, i2, this.G, 1, eVar.getClassGuid(), zqaVarArr[i12].p, null, null);
                                        }
                                    }
                                    i2 = i3;
                                    zArr = zqaVar2.i;
                                    if (zArr[0]) {
                                    }
                                }
                                i2 = i7;
                                zArr = zqaVar2.i;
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
                                zArr = zqaVar2.i;
                                if (zArr[0]) {
                                }
                            }
                        }
                    }
                    zqa zqaVar3 = zqaVarArr[i12];
                    int i13 = zqaVar3.m;
                    if (i12 == 0) {
                        i13 = this.K.f.w1[0].m;
                    }
                    if (K0 - i13 < i11 + 1 && !zqaVar3.g && !zqaVar3.l && !zqaVar3.o) {
                        L0(eqaVar.F);
                    }
                    eqa eqaVar2 = this.n0[0];
                    if (eqaVar2.h == hf9Var) {
                        int i14 = eqaVar2.F;
                        if ((i14 != 0 && i14 != 5) || K0 == -1 || (L = hf9Var.L(K0)) == null) {
                            return;
                        }
                        int i15 = L.f;
                        if (i15 == 0 || i15 == 12) {
                            View view = L.a;
                            boolean z3 = view instanceof pra;
                            pm1 pm1Var = this.N0;
                            if (!z3) {
                                if (view instanceof cz2) {
                                    pm1Var.g0(((cz2) view).getDate(), false, true);
                                }
                            } else {
                                pra praVar = (pra) view;
                                pa7 pa7Var = praVar.e <= 0 ? null : praVar.b[0];
                                if (pa7Var != null) {
                                    pm1Var.g0(pa7Var.k.date, false, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final /* synthetic */ void A0(String str) {
        getStoriesController().q(this.m1, str, new coa(this, (byte) 0));
    }

    public final hra A1(int i) {
        jra z1;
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
        foa foaVar;
        float f;
        float f2;
        eqa[] eqaVarArr = this.n0;
        int i = eqaVarArr[0].F;
        if (i == 13 && (foaVar = this.a0) != null) {
            View currentView = foaVar.n.getCurrentView();
            if (currentView instanceof os0) {
                os0 os0Var = (os0) currentView;
                js0 js0Var = os0Var.w;
                gs0 gs0Var = os0Var.f;
                if (os0Var.a != null && os0Var.getParent() != null) {
                    if (!os0Var.b || os0Var.L) {
                        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                            if (os0Var.M && !os0Var.L && motionEvent.getPointerCount() == 2) {
                                os0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                os0Var.R = 1.0f;
                                os0Var.O = motionEvent.getPointerId(0);
                                os0Var.P = motionEvent.getPointerId(1);
                                gs0Var.N0(false);
                                gs0Var.cancelLongPress();
                                gs0Var.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                View view = (View) os0Var.getParent();
                                os0Var.V = (int) ((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view.getX()) - os0Var.getX());
                                int y = (int) ((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view.getY()) - os0Var.getY());
                                int i2 = os0Var.V;
                                Rect rect = os0Var.W;
                                os0Var.T = -1;
                                int top = y - gs0Var.getTop();
                                for (int i3 = 0; i3 < gs0Var.getChildCount(); i3++) {
                                    View childAt = gs0Var.getChildAt(i3);
                                    childAt.getHitRect(rect);
                                    if (rect.contains(i2, top)) {
                                        os0Var.T = RecyclerView.T(childAt);
                                        os0Var.U = childAt.getTop();
                                    }
                                }
                                os0Var.N = true;
                            }
                            if (motionEvent.getActionMasked() == 0) {
                                if ((motionEvent.getY() - ((View) os0Var.getParent()).getY()) - os0Var.getY() > 0.0f) {
                                    os0Var.M = true;
                                }
                            }
                        } else if (motionEvent.getActionMasked() == 2 && (os0Var.L || os0Var.N)) {
                            int i4 = -1;
                            int i5 = -1;
                            for (int i6 = 0; i6 < motionEvent.getPointerCount(); i6++) {
                                if (os0Var.O == motionEvent.getPointerId(i6)) {
                                    i4 = i6;
                                }
                                if (os0Var.P == motionEvent.getPointerId(i6)) {
                                    i5 = i6;
                                }
                            }
                            if (i4 == -1 || i5 == -1) {
                                os0Var.M = false;
                                os0Var.N = false;
                                os0Var.L = false;
                                os0Var.a();
                                return false;
                            }
                            float hypot = ((float) Math.hypot(motionEvent.getX(i5) - motionEvent.getX(i4), motionEvent.getY(i5) - motionEvent.getY(i4))) / os0Var.Q;
                            os0Var.R = hypot;
                            if (!os0Var.L && (hypot > 1.01f || hypot < 0.99f)) {
                                os0Var.L = true;
                                boolean z = hypot > 1.0f;
                                os0Var.S = z;
                                os0Var.b(z);
                            }
                            if (os0Var.L) {
                                boolean z3 = os0Var.S;
                                float f3 = os0Var.R;
                                if (z3) {
                                    if (f3 >= 1.0f) {
                                        f = bh4.x(2.0f, f3, 1.0f, 1.0f);
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        os0Var.c = f2;
                                    }
                                    os0Var.c = 0.0f;
                                    f2 = 0.0f;
                                } else {
                                    if (f3 <= 1.0f) {
                                        f = (1.0f - f3) / 0.5f;
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        os0Var.c = f2;
                                    }
                                    os0Var.c = 0.0f;
                                    f2 = 0.0f;
                                }
                                if (f2 == 1.0f) {
                                    int i7 = os0Var.e;
                                    int ceil = (((int) Math.ceil(os0Var.T / os0Var.e)) * i7) + ((int) ((os0Var.a0.H.C1 / (gs0Var.getMeasuredWidth() - ((int) (gs0Var.getMeasuredWidth() / os0Var.e)))) * (i7 - 1)));
                                    if (ceil >= js0Var.b()) {
                                        ceil = js0Var.b() - 1;
                                    }
                                    os0Var.T = ceil;
                                }
                                os0Var.a();
                                if (os0Var.c == 0.0f) {
                                    os0Var.S = !os0Var.S;
                                }
                                os0Var.b(os0Var.S);
                                os0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                gs0Var.invalidate();
                            }
                        } else if ((motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((os0Var.O == motionEvent.getPointerId(0) && os0Var.P == motionEvent.getPointerId(1)) || (os0Var.O == motionEvent.getPointerId(1) && os0Var.P == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) && os0Var.L) {
                            os0Var.N = false;
                            os0Var.M = false;
                            os0Var.L = false;
                            os0Var.a();
                        }
                        return os0Var.L;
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
                        eqaVarArr[0].h.N0(false);
                        eqaVarArr[0].h.cancelLongPress();
                        eqaVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - eqaVarArr[0].getX());
                        int y3 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - eqaVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y3 - eqaVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < eqaVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = eqaVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                eqaVarArr[0].h.getClass();
                                this.s = RecyclerView.T(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.Y() && this.s == -1) {
                            this.s = (int) (((this.p1[m0(eqaVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / eqaVarArr[0].h.getMeasuredWidth(), 0.0f))) + eqaVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - eqaVarArr[0].getY() > this.i2) {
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
                            max = Math.max(0.0f, Math.min(1.0f, z5 ? bh4.x(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            mf9 A1 = m0(this.s1) ? A1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (eqaVarArr[0].h.getMeasuredWidth() - ((int) (eqaVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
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
                        eqaVarArr[0].h.invalidate();
                        eqa eqaVar = eqaVarArr[0];
                        if (eqaVar.G != null) {
                            eqaVar.invalidate();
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

    public final void B0(TL_stories.StoryItem storyItem, leb lebVar) {
        getStoriesController().b(lebVar.a, this.m1, storyItem);
        bm.g3(new wx9((Object) this, (Object) lebVar, (byte) 28), 100L);
    }

    public final hra B1(int i) {
        jra z1;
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
                ((eua) t7Var).Y(z5 && s() && (t0(closestTab) || (closestTab == 11 && k0())), z);
            }
            eua euaVar = this.J;
            if (euaVar != null) {
                if (z5 && s() && !n0() && h0(closestTab)) {
                    z4 = true;
                }
                euaVar.Y(z4, z3);
            }
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new jp9(this, storyItem, (byte) 7));
    }

    public final int C1(mf9 mf9Var) {
        if (mf9Var == this.f0) {
            return 8;
        }
        if (mf9Var == this.h0) {
            return 9;
        }
        for (jra jraVar : this.r2.values()) {
            if (jraVar.c == mf9Var) {
                return jraVar.a;
            }
        }
        return -1;
    }

    public final void D() {
        float abs;
        float measuredWidth;
        eqa[] eqaVarArr = this.n0;
        eqa eqaVar = eqaVarArr[0];
        if (eqaVar == null || eqaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        koa koaVar = this.c0;
        if (koaVar != null) {
            char c = (!m0(eqaVar.F) || eqaVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (eqaVarArr[1].getVisibility() == 0 ? (!m0(eqaVarArr[1].F) || eqaVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = eqaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                koaVar.setTranslationX(measuredWidth);
            } else {
                koaVar.setTranslationX(eqaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(koaVar.getTranslationX()) / koaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < eqaVarArr.length; i++) {
                if (eqaVarArr[i].getVisibility() == 0) {
                    ooa ooaVar = eqaVarArr[i].h;
                    View childAt = ooaVar.getChildCount() == 0 ? null : ooaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (eqaVarArr[i].getTranslationX() / eqaVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.S(childAt)) == 0 ? childAt.getY() - ooaVar.getPaddingTop() : ooaVar.getChildCount() == 0 ? 0.0f : -bm.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / bm.O(48.0f)));
            float U1 = bm.U1(0.9f, 1.0f, l);
            koaVar.setAlpha(l);
            koaVar.setScaleX(U1);
            koaVar.setScaleY(U1);
            koaVar.setTranslationY(this.Q1 + f2);
            f = abs;
        }
        em3 em3Var = this.S0;
        if (em3Var != null) {
            em3Var.setTranslationY(this.Q1);
        }
        if (this.a2 != f) {
            this.a2 = f;
            invalidate();
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, wz5 wz5Var, leb lebVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(lebVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(lebVar.a, j, storyItem);
            a0 = kh6.a0(null, null, 2131744321, lebVar.b);
        } else {
            reb storiesController = getStoriesController();
            int i = lebVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = kh6.a0(null, null, 2131744081, lebVar.b);
        }
        m41.b0(this.y1).Q(R.raw.contact_check, 36, bm.V2(a0)).j();
        wz5Var.v();
    }

    public final int D1(mf9 mf9Var) {
        if (mf9Var == this.g0) {
            return 8;
        }
        if (mf9Var == this.i0) {
            return 9;
        }
        for (jra jraVar : this.r2.values()) {
            if (jraVar.d == mf9Var) {
                return jraVar.a;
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
        eqa[] eqaVarArr = this.n0;
        if (!z) {
            if (Math.abs(eqaVarArr[1].getTranslationX()) < 1.0f) {
                eqaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                eqaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            X0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(eqaVarArr[0].getTranslationX()) < 1.0f) {
            eqaVarArr[0].setTranslationX(0.0f);
            eqaVarArr[1].setTranslationX(eqaVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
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
        eqa[] eqaVarArr;
        eqa[] eqaVarArr2;
        t7 t7Var;
        ag9 ag9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        ag9 ag9Var2;
        int i;
        byte b;
        int i2;
        boolean z6;
        ag9 ag9Var3;
        int i3;
        int i4;
        boolean z7;
        ag9 ag9Var4;
        goa goaVar = this.b0;
        if (goaVar != null) {
            goaVar.j();
        }
        int i5 = 0;
        while (true) {
            eqaVarArr = this.n0;
            if (i5 >= eqaVarArr.length) {
                break;
            }
            eqaVarArr[i5].h.G0();
            i5++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) eqaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = bm.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        mf9 adapter = eqaVarArr[z ? 1 : 0].h.getAdapter();
        mf9 mf9Var = this.f0;
        c06 c06Var = this.e0;
        if (adapter == mf9Var) {
            c06Var.h(null);
        }
        boolean z8 = this.Y0;
        xta xtaVar = this.I;
        ypa ypaVar = this.G1;
        a aVar = this.H;
        tqa tqaVar = this.Q;
        t7 t7Var2 = this.q0;
        int i6 = 100;
        if (z8 && this.X0) {
            eqa eqaVar = eqaVarArr[z ? 1 : 0];
            if (eqaVar.f == null) {
                eqaVar.f = new ag9();
            }
            eqa eqaVar2 = eqaVarArr[z ? 1 : 0];
            ag9 ag9Var5 = eqaVar2.f;
            wqa wqaVar = this.V;
            cqa cqaVar = this.m0;
            gqa gqaVar = this.k0;
            gqa gqaVar2 = this.l0;
            gqa gqaVar3 = this.j0;
            if (z) {
                int i7 = eqaVar2.F;
                if (i7 != 0) {
                    ag9Var4 = ag9Var5;
                    if (i7 != 2 && i7 != 5 && i7 != 6 && (i7 != 7 || ypaVar.Y())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i8 = eqaVarArr[z ? 1 : 0].F;
                        if (i8 == 1) {
                            if (gqaVar3 != null) {
                                gqaVar3.G(obj, false);
                                if (adapter != gqaVar3) {
                                    h1(adapter);
                                    eqaVarArr[z ? 1 : 0].h.setAdapter(gqaVar3);
                                }
                            }
                        } else if (i8 == 3) {
                            if (gqaVar2 != null) {
                                gqaVar2.G(obj, false);
                                if (adapter != gqaVar2) {
                                    h1(adapter);
                                    eqaVarArr[z ? 1 : 0].h.setAdapter(gqaVar2);
                                }
                            }
                        } else if (i8 == 4) {
                            if (gqaVar != null) {
                                gqaVar.G(obj, false);
                                if (adapter != gqaVar) {
                                    h1(adapter);
                                    eqaVarArr[z ? 1 : 0].h.setAdapter(gqaVar);
                                }
                            }
                        } else if (i8 == 7) {
                            if (cqaVar != null) {
                                cqaVar.F(obj, false);
                                if (adapter != cqaVar) {
                                    h1(adapter);
                                    eqaVarArr[z ? 1 : 0].h.setAdapter(cqaVar);
                                }
                            }
                        } else if (i8 == 11) {
                            if (wqaVar != null) {
                                wqaVar.E(this.Z0, obj);
                                if (adapter != wqaVar) {
                                    h1(adapter);
                                    eqaVarArr[z ? 1 : 0].h.setAdapter(wqaVar);
                                }
                            }
                        } else if (i8 == 15 && tqaVar != null && adapter != tqaVar) {
                            h1(adapter);
                            ooa ooaVar = eqaVarArr[z ? 1 : 0].h;
                            tqaVar.r = ooaVar;
                            ooaVar.setAdapter(tqaVar);
                        }
                    }
                }
                this.Y0 = false;
                dpa dpaVar = this.M0;
                if (dpaVar != null) {
                    dpaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            ag9Var4 = ag9Var5;
            if (eqaVar2.h != null) {
                int i9 = eqaVar2.F;
                if (i9 == 1) {
                    if (adapter != gqaVar3) {
                        h1(adapter);
                        eqaVarArr[z ? 1 : 0].h.setAdapter(gqaVar3);
                    }
                    gqaVar3.f();
                } else if (i9 == 3) {
                    if (adapter != gqaVar2) {
                        h1(adapter);
                        eqaVarArr[z ? 1 : 0].h.setAdapter(gqaVar2);
                    }
                    gqaVar2.f();
                } else if (i9 == 4) {
                    if (adapter != gqaVar) {
                        h1(adapter);
                        eqaVarArr[z ? 1 : 0].h.setAdapter(gqaVar);
                    }
                    gqaVar.f();
                } else if (i9 == 7) {
                    if (adapter != cqaVar) {
                        h1(adapter);
                        eqaVarArr[z ? 1 : 0].h.setAdapter(cqaVar);
                    }
                    cqaVar.f();
                } else if (i9 == 11) {
                    if (adapter != wqaVar) {
                        h1(adapter);
                        eqaVarArr[z ? 1 : 0].h.setAdapter(wqaVar);
                    }
                    wqaVar.f();
                }
            }
            eqaVarArr2 = eqaVarArr;
            t7Var = t7Var2;
            ag9Var3 = ag9Var4;
            b = 4;
            z5 = false;
            z6 = false;
            i2 = 8;
        } else {
            eqa eqaVar3 = eqaVarArr[z ? 1 : 0];
            if (eqaVar3.e == null) {
                eqaVar3.e = new ag9();
            }
            eqa eqaVar4 = eqaVarArr[z ? 1 : 0];
            ag9 ag9Var6 = eqaVar4.e;
            eqaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i10 = eqaVarArr[z ? 1 : 0].F;
            if (i10 == 8 || x0(i10)) {
                layoutParams.topMargin = bm.M(M0());
            }
            ooa ooaVar2 = eqaVarArr[z ? 1 : 0].h;
            int paddingLeft = ooaVar2.getPaddingLeft();
            eqa eqaVar5 = eqaVarArr[z ? 1 : 0];
            eqaVarArr2 = eqaVarArr;
            ooa ooaVar3 = eqaVar5.h;
            int V = V(eqaVar5.F);
            ooaVar3.i3 = V;
            int paddingRight = eqaVarArr2[z ? 1 : 0].h.getPaddingRight();
            ooa ooaVar4 = eqaVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            ooaVar4.j3 = U;
            ooaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i11 = eqaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            mf9 mf9Var2 = this.N;
            xpa xpaVar = this.S;
            vqa vqaVar = this.U;
            View view = this.a0;
            rpa rpaVar = this.W;
            t7Var = t7Var2;
            zqa[] zqaVarArr = this.w1;
            if (i11 == 0) {
                mf9 mf9Var3 = this.K;
                if (adapter != mf9Var3) {
                    h1(adapter);
                    eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var3);
                }
                int i12 = -bm.M(1.0f);
                layoutParams.rightMargin = i12;
                layoutParams.leftMargin = i12;
                zqa zqaVar = zqaVarArr[0];
                boolean z9 = zqaVar.h && !zqaVar.e.isEmpty();
                i6 = iArr[0];
                eqaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                ag9Var = zqaVarArr[0].x;
                z5 = z9;
                z3 = false;
            } else {
                if (i11 == 1) {
                    zqa zqaVar2 = zqaVarArr[1];
                    z4 = zqaVar2.h && !zqaVar2.e.isEmpty();
                    if (adapter != mf9Var2) {
                        h1(adapter);
                        eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var2);
                    }
                } else if (i11 == 2) {
                    zqa zqaVar3 = zqaVarArr[2];
                    z4 = zqaVar3.h && !zqaVar3.e.isEmpty();
                    mf9 mf9Var4 = this.O;
                    if (adapter != mf9Var4) {
                        h1(adapter);
                        eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var4);
                    }
                } else {
                    if (i11 == 3) {
                        mf9 mf9Var5 = this.M;
                        if (adapter != mf9Var5) {
                            h1(adapter);
                            eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var5);
                        }
                    } else if (i11 == 4) {
                        zqa zqaVar4 = zqaVarArr[4];
                        z4 = zqaVar4.h && !zqaVar4.e.isEmpty();
                        mf9 mf9Var6 = this.P;
                        if (adapter != mf9Var6) {
                            h1(adapter);
                            eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var6);
                        }
                    } else {
                        if (i11 == 5) {
                            mf9 mf9Var7 = this.R;
                            if (adapter != mf9Var7) {
                                h1(adapter);
                                eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var7);
                            }
                        } else if (i11 == 15) {
                            if (adapter != tqaVar) {
                                h1(adapter);
                                ooa ooaVar5 = eqaVarArr2[z ? 1 : 0].h;
                                tqaVar.r = ooaVar5;
                                ooaVar5.setAdapter(tqaVar);
                            }
                        } else if (i11 == 6) {
                            if (adapter != xpaVar) {
                                h1(adapter);
                                eqaVarArr2[z ? 1 : 0].h.setAdapter(xpaVar);
                            }
                        } else if (i11 == 7) {
                            mf9 mf9Var8 = this.d0;
                            if (adapter != mf9Var8) {
                                h1(adapter);
                                eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var8);
                            }
                        } else if (m0(i11)) {
                            mf9 A1 = A1(eqaVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                eqaVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                eqaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            eqa eqaVar6 = eqaVarArr2[z ? 1 : 0];
                            if (eqaVar6.F != 9) {
                                c06Var.h(eqaVar6.h);
                            }
                            i6 = iArr[1];
                        } else {
                            int i13 = eqaVarArr2[z ? 1 : 0].F;
                            if (i13 == 10) {
                                mf9 mf9Var9 = this.T;
                                if (adapter != mf9Var9) {
                                    h1(adapter);
                                    eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var9);
                                }
                            } else if (i13 == 11) {
                                if (adapter != vqaVar) {
                                    h1(adapter);
                                    eqaVarArr2[z ? 1 : 0].h.setAdapter(vqaVar);
                                    c06 c06Var2 = vqaVar.w;
                                    ooa ooaVar6 = eqaVarArr2[z ? 1 : 0].h;
                                    vqaVar.s = ooaVar6;
                                    c06Var2.h(ooaVar6);
                                }
                                ag9Var = vqaVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i13 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    eqaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (rpaVar.getParent() != eqaVarArr2[z ? 1 : 0]) {
                                    bm.E2(rpaVar);
                                    eqaVarArr2[z ? 1 : 0].addView(rpaVar, k1f.d(-1, -1.0f, dv7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(bm.M(56.0f) + this.i2, rpaVar);
                                }
                            } else if (i13 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    eqaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != eqaVarArr2[z ? 1 : 0]) {
                                    bm.E2(view);
                                    eqaVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i13 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    eqaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (goaVar != null && goaVar.getParent() != eqaVarArr2[z ? 1 : 0]) {
                                    bm.E2(goaVar);
                                    eqaVarArr2[z ? 1 : 0].addView(goaVar);
                                    eqaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        ag9Var = ag9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    ag9Var = ag9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                ag9Var = ag9Var6;
                z3 = true;
            }
            N1(eqaVarArr2[z ? 1 : 0]);
            if (z3) {
                eqaVarArr2[z ? 1 : 0].h.setSections(false);
                ag9Var2 = ag9Var;
            } else {
                ooa ooaVar7 = eqaVarArr2[z ? 1 : 0].h;
                ooaVar7.getClass();
                ag9Var2 = ag9Var;
                lxb.l(ooaVar7, 20, nwb.i6, ooaVar7.o2);
                ooaVar7.U2 = false;
                ooaVar7.I2 = null;
                ooaVar7.J2 = null;
                ooaVar7.M2 = 0.0f;
                ooaVar7.N2 = null;
                ooaVar7.O2 = null;
                ooaVar7.K2 = null;
                te9 te9Var = ooaVar7.H2;
                if (te9Var != null) {
                    ooaVar7.t0(te9Var);
                    ooaVar7.H2 = null;
                }
                il0 il0Var = ooaVar7.S2;
                if (il0Var != null) {
                    ooaVar7.t0(il0Var);
                    ooaVar7.S2 = null;
                }
            }
            M1(eqaVarArr2[z ? 1 : 0]);
            eqa eqaVar7 = eqaVarArr2[z ? 1 : 0];
            int i14 = eqaVar7.F;
            ooa ooaVar8 = eqaVar7.h;
            if (i14 == 11) {
                ooaVar8.setItemAnimator(eqaVar7.d);
            } else {
                ooaVar8.setItemAnimator(null);
                if (vqaVar != null && eqaVarArr2[z ? 1 : 0].h == vqaVar.s) {
                    c06 c06Var3 = vqaVar.w;
                    vqaVar.s = null;
                    c06Var3.h(null);
                }
            }
            if (rpaVar != null && eqaVarArr2[z ? 1 : 0].F != 12 && rpaVar.getParent() == eqaVarArr2[z ? 1 : 0]) {
                rpaVar.a.onRemoveFromParent();
                eqaVarArr2[z ? 1 : 0].removeView(rpaVar);
            }
            if (view != null && eqaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                eqa eqaVar8 = eqaVarArr2[z ? 1 : 0];
                if (parent == eqaVar8) {
                    eqaVar8.removeView(view);
                }
            }
            if (goaVar != null && eqaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = goaVar.getParent();
                eqa eqaVar9 = eqaVarArr2[z ? 1 : 0];
                if (parent2 == eqaVar9) {
                    eqaVar9.removeView(goaVar);
                }
            }
            int i15 = eqaVarArr2[z ? 1 : 0].F;
            if (i15 != 0 && i15 != 11 && !m0(i15) && (i3 = eqaVarArr2[z ? 1 : 0].F) != 2 && i3 != 5 && i3 != 6 && ((i3 != 7 || ypaVar.Y()) && (i4 = eqaVarArr2[z ? 1 : 0].F) != 10 && i4 != 13 && i4 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (!(xtaVar != null ? xtaVar.N : aVar.o0)) {
                            if (s()) {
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
                L1(z7);
            } else if (z) {
                this.A0 = (byte) 2;
            } else {
                this.A0 = (byte) 0;
                if (t7Var != null) {
                    setSearchItemVisibility((w0() || this.Y0) ? 8 : 4);
                }
            }
            int i16 = eqaVarArr2[z ? 1 : 0].F;
            if (i16 == 6) {
                if (!xpaVar.e && !xpaVar.h && xpaVar.d.isEmpty()) {
                    xpaVar.E(0L);
                }
            } else if (i16 != 7) {
                if (m0(i16)) {
                    hra A12 = A1(eqaVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        keb kebVar = A12.s;
                        A12.P();
                        eqaVarArr2[z ? 1 : 0].w.e(kebVar != null && (kebVar.k() || (f0() && kebVar.g() > 0)), z);
                        z5 = (kebVar == null || kebVar.g() <= 0 || u0()) ? false : true;
                    }
                } else {
                    int i17 = eqaVarArr2[z ? 1 : 0].F;
                    if (i17 != 10 && i17 != 11 && i17 != 12 && i17 != 13 && i17 != 14) {
                        if (i17 == 15) {
                            i17 = 8;
                        }
                        zqa zqaVar5 = zqaVarArr[i17];
                        if (!zqaVar5.g && !zqaVar5.i[0] && zqaVar5.a.isEmpty()) {
                            zqaVarArr[i17].g = true;
                            mf9Var2.f();
                            if (i17 == 0) {
                                byte b2 = zqaVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar.getClassGuid(), zqaVarArr[i].p, null, null);
                            }
                            i = i17;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar2.getClassGuid(), zqaVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i18 = eqaVarArr2[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                b = 4;
                eqa eqaVar10 = eqaVarArr2[z ? 1 : 0];
                apa apaVar = eqaVar10.w;
                boolean x0 = x0(eqaVar10.F);
                int x1 = x1(eqaVarArr2[z ? 1 : 0].F);
                lf0 lf0Var = apaVar.b;
                l61 l61Var = apaVar.f;
                lf0Var.setVisibility((x0 || v0() || o0()) ? 8 : 0);
                if (x0) {
                    l61Var.setVisibility(0);
                    l61Var.h(kh6.M0(2131744395, null), false);
                    i2 = 8;
                } else if (v0()) {
                    i2 = 8;
                    l61Var.setVisibility(8);
                } else {
                    i2 = 8;
                    apaVar.setStickerType(11);
                    l61Var.setVisibility(!u0() ? 0 : 8);
                    l61Var.h(g(), false);
                }
                dya dyaVar = apaVar.d;
                if (x0) {
                    dyaVar.setText(kh6.M0(2131744373, null));
                    apaVar.e.setText(kh6.M0(2131744374, null));
                } else {
                    dyaVar.setText(kh6.M0(!u0() ? w0() ? 2131747846 : 2131747817 : 2131747874, null));
                    apaVar.e.setText(w0() ? kh6.M0(2131747818, null) : "");
                }
                l61Var.setOnClickListener(new v19(this, x0, x1, (byte) 1));
            } else {
                eqa eqaVar11 = eqaVarArr2[z ? 1 : 0];
                if (eqaVar11.F == 9) {
                    if (v0()) {
                        eqaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        eqaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        eqaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        eqaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        eqaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        eqaVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    eqaVarArr2[z ? 1 : 0].w.d.setText(kh6.M0(2131747916, null));
                    eqaVarArr2[z ? 1 : 0].w.e.setText(w0() ? kh6.M0(2131747917, null) : "");
                    b = 4;
                    eqaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new kna(this, b));
                    i2 = 8;
                } else {
                    b = 4;
                    eqaVar11.w.b.setVisibility(0);
                    eqaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    eqaVarArr2[z ? 1 : 0].w.d.setText(kh6.M0(2131747837, null));
                    eqaVarArr2[z ? 1 : 0].w.e.setText(kh6.M0(2131745471, null));
                    i2 = 8;
                    eqaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z6 = false;
            eqaVarArr2[z ? 1 : 0].h.setVisibility(0);
            ag9Var3 = ag9Var2;
        }
        int i19 = i6;
        eqa eqaVar12 = eqaVarArr2[z ? 1 : 0];
        eqaVar12.b = z5;
        I1(eqaVar12, z6);
        eqaVarArr2[z ? 1 : 0].x.x1(i19);
        eqaVarArr2[z ? 1 : 0].h.c0();
        if (ag9Var3 != null) {
            eqaVarArr2[z ? 1 : 0].h.setRecycledViewPool(ag9Var3);
            eqaVarArr2[z ? 1 : 0].n.setRecycledViewPool(ag9Var3);
        }
        if (this.A0 == 2) {
            if (xtaVar != null ? xtaVar.N : aVar.o0) {
                this.C0 = true;
                if (xtaVar != null) {
                    xtaVar.x(true);
                } else {
                    aVar.r(true);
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
        foa foaVar = this.a0;
        if (foaVar != null) {
            foaVar.h();
            foaVar.j();
        }
        p1(false);
        O1(z);
        vqa vqaVar = this.U;
        if (vqaVar != null) {
            vqaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        qz8 qz8Var = new qz8((Object) this, i, (Object) storyItem, (byte) 10);
        reb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        m41.b0(this.y1).K(R.raw.chats_archived, bm.V2(kh6.G(1, "StoryRemovedFromAlbumTitle", str)), kh6.M0(2131743473, null), qz8Var).j();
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
            bm.D3(f, c8Var, null);
        }
    }

    public final t7 G(Context context, int i, int i2, String str) {
        t7 t7Var;
        xta xtaVar = this.I;
        if (xtaVar != null) {
            t7Var = xtaVar.A().a(i, i2);
        } else {
            int i3 = nwb.z8;
            int e0 = e0(i3);
            int i4 = nwb.y8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
            this.Q0.add(t7Var2);
            la9 iconView = t7Var2.getIconView();
            iwb iwbVar = this.I1;
            if (iconView != null) {
                lxb.s(t7Var2.getIconView(), i4, iwbVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                hxb M = lxb.M(i3);
                t7Var2.setBackground(background);
                lxb.j(t7Var2, background, null, M, iwbVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final /* synthetic */ void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        m41.b0(this.y1).G(R.raw.chats_archived, 5000, kh6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(nwb.y8);
                int e02 = e0(nwb.z8);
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
                            nwb.H1(t7Var.getBackground(), e02, true);
                        }
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public final /* synthetic */ void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new jna(this, (byte) 14));
            return;
        }
        qpa qpaVar = this.K;
        if (qpaVar != null) {
            qpaVar.f();
        }
        xqa xqaVar = this.N;
        if (xqaVar != null) {
            xqaVar.f();
        }
        xqa xqaVar2 = this.O;
        if (xqaVar2 != null) {
            xqaVar2.f();
        }
        yqa yqaVar = this.M;
        if (yqaVar != null) {
            yqaVar.X(false);
        }
        xqa xqaVar3 = this.P;
        if (xqaVar3 != null) {
            xqaVar3.f();
        }
        tqa tqaVar = this.Q;
        if (tqaVar != null) {
            tqaVar.f();
        }
        zpa zpaVar = this.R;
        if (zpaVar != null) {
            zpaVar.f();
        }
        tpa tpaVar = this.f0;
        if (tpaVar != null) {
            tpaVar.f();
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            ((jra) it.next()).c.f();
        }
    }

    public boolean I() {
        return this instanceof ek5;
    }

    public final void I0(int i, long j) {
        geb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        leb lebVar = (leb) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = xi7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = lebVar.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(eqa eqaVar, boolean z) {
        boolean z3 = eqaVar.b && this.d;
        oe9 fastScroll = eqaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = eqaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            eqaVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<oe9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new si4(fastScroll));
                eqaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<oe9, Float>) property, fastScroll.getAlpha(), 1.0f);
            eqaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final void J() {
        goa goaVar = this.b0;
        if (goaVar != null && goaVar.h()) {
            k29 currentPage = goaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            goaVar.m(false, false);
        }
        koa koaVar = this.c0;
        if (koaVar == null || !koaVar.f) {
            return;
        }
        v1(false);
    }

    public final void J0(int i, String str, long j) {
        geb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((leb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = xi7.s1(i2).j1(A.b);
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
                int i = nwb.z8;
                pg0 f0 = nwb.f0(e0(i), 5, -1);
                hxb M = lxb.M(i);
                t7Var.setBackground(f0);
                lxb.j(t7Var, f0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        eqa[] eqaVarArr = this.n0;
        motionEvent.offsetLocation(x - eqaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - eqaVarArr[0].getY()) - eqaVarArr[0].h.getFastScroll().getY());
        return eqaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        if (j != 0 || u0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = y2[i];
            zqa[] zqaVarArr = this.w1;
            if (zqaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (gi3.B(j2)) {
                return;
            }
            zqaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = zqaVarArr[i2].q;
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
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new ht6(this, zqaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void K1() {
        goa goaVar = this.b0;
        if (goaVar != null) {
            int M = bm.M(48.0f) + this.i2;
            em3 em3Var = this.S0;
            goaVar.setPaddingTop(M + (em3Var != null ? (int) em3Var.c(bm.M(7.0f)) : 0));
        }
    }

    public final boolean L(int i) {
        zqa[] zqaVarArr = this.x1.n;
        if (zqaVarArr == null) {
            return false;
        }
        zqa[] zqaVarArr2 = this.w1;
        if (i == 0) {
            zqa zqaVar = zqaVarArr2[i];
            if (!zqaVar.h) {
                int[] iArr = zqaVar.f;
                int[] iArr2 = zqaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = zqaVarArr2[i].f;
            int[] iArr4 = zqaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        zqaVarArr2[i].a.addAll(zqaVarArr[i].a);
        zqaVarArr2[i].c.addAll(zqaVarArr[i].c);
        for (Map.Entry entry : zqaVarArr[i].d.entrySet()) {
            zqaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            zqaVarArr2[i].b[i2] = zqaVarArr[i].b[i2].clone();
            zqa zqaVar2 = zqaVarArr2[i];
            int[] iArr5 = zqaVar2.j;
            zqa zqaVar3 = zqaVarArr[i];
            iArr5[i2] = zqaVar3.j[i2];
            zqaVar2.i[i2] = zqaVar3.i[i2];
        }
        zqaVarArr2[i].e.addAll(zqaVarArr[i].e);
        return !zqaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        zqa[] zqaVarArr = this.w1;
        if (i == 0) {
            byte b = zqaVarArr[0].q;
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
        zqaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, zqaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), zqaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        goa goaVar;
        koa koaVar;
        C(true, true);
        la9 la9Var = this.v0;
        if (la9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((goaVar = this.b0) == null || !goaVar.h()) && ((koaVar = this.c0) == null || !koaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        la9Var.setAlpha(f);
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
    public final boolean M(int i, iqa iqaVar) {
        final ?? r14;
        iqa iqaVar2;
        iqa iqaVar3;
        keb kebVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        foa foaVar;
        ?? r13;
        String str;
        c8 c8Var;
        boolean z;
        iqa iqaVar4;
        c8 c8Var2;
        c8 c8Var3;
        jra z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        xi7 s1 = xi7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b = 3;
        byte b2 = 2;
        byte b3 = 0;
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i2 = z1.b;
            iqaVar.Y(R.drawable.menu_add_stories, new ona(this, i2, b3), kh6.M0(2131744388, null), false, true);
            h(iqaVar, eVar, this.m1, i2);
            iqaVar.Y(R.drawable.tabs_reorder, new ona(this, i2, b2), kh6.M0(2131744380, null), false, true);
            iqaVar.Y(R.drawable.msg_delete, new ona(this, i2, b), kh6.M0(2131744386, null), true, true);
            iqaVar.H();
            i(iqaVar);
            return true;
        }
        byte b4 = 13;
        byte b5 = 5;
        byte b6 = 8;
        if (i == 14) {
            goa goaVar = this.b0;
            if (goaVar != null) {
                k29 currentPage = goaVar.getCurrentPage();
                j5b j5bVar = currentPage == null ? null : currentPage.e;
                if (j5bVar != null) {
                    long j2 = goaVar.c;
                    int i3 = goaVar.b;
                    boolean w = j2 == njc.h(i3).e() ? true : j2 >= 0 ? false : we2.w(5, xi7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (j5bVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = iqaVar.Y(R.drawable.menu_sort_value, new wx9((Object) j5bVar, (Object) runnableArr, (byte) 27), kh6.M0(2131750149, null), false, false);
                        z = true;
                    }
                    if (goaVar.b()) {
                        iqaVar.Y(R.drawable.menu_folder_add, new jna(this, (byte) 12), kh6.M0(2131750050, str), false, true);
                        z = true;
                    }
                    if (goaVar.e.h()) {
                        if (!j5bVar.i().isEmpty() || currentPage.d) {
                            iqaVar.Y(R.drawable.tabs_reorder, new jna(this, b4), kh6.M0(2131749984, str), false, true);
                            iqaVar4 = iqaVar;
                        } else {
                            iqaVar4 = iqaVar;
                        }
                        z = true;
                    } else {
                        iqaVar4 = iqaVar;
                    }
                    if (z) {
                        iqaVar4.H();
                    }
                    c8 J = iqaVar4.J(kh6.M0(2131750147, str));
                    c8 J2 = iqaVar4.J(kh6.M0(2131750151, str));
                    c8 J3 = iqaVar4.J(kh6.M0(2131750146, str));
                    c8 J4 = iqaVar4.J(kh6.M0(2131750148, str));
                    if (w) {
                        iqaVar4.H();
                        c8 J5 = iqaVar4.J(kh6.M0(2131750153, str));
                        c8Var3 = iqaVar4.J(kh6.M0(2131750152, str));
                        c8Var2 = J5;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    j5b j5bVar2 = j5bVar;
                    daa daaVar = new daa(c8Var, j5bVar2, J, J2, J3, J4, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = daaVar;
                    daaVar.run();
                    o29.l(J, j5bVar2, runnableArr[0], 1);
                    o29.l(J2, j5bVar2, runnableArr[0], 2);
                    o29.l(J3, j5bVar2, runnableArr[0], 4);
                    o29.l(J4, j5bVar2, runnableArr[0], 8);
                    if (w) {
                        o29.l(c8Var4, j5bVar2, runnableArr[0], 256);
                        o29.l(c8Var5, j5bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (foaVar = this.a0) == null) {
            byte b7 = 11;
            if (i == 11) {
                iqaVar.Y(R.drawable.msg_discussion, new jna(this, (byte) 9), kh6.M0(2131745528, null), false, true);
                iqaVar.H();
                iqaVar.Y(R.drawable.msg_home, new jna(this, (byte) 10), kh6.M0(2131754383, null), false, true);
                iqaVar.Y(R.drawable.msg_delete, new jna(this, b7), kh6.M0(2131751548, null), false, true);
                return true;
            }
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                iqaVar2 = iqaVar;
                iqaVar2.Y(R.drawable.menu_album_add, new jna(this, (byte) 3), kh6.M0(2131744397, null), false, true);
                iqaVar2.H();
            } else {
                iqaVar2 = iqaVar;
                r14 = 1;
            }
            i(iqaVar2);
            if (gi3.B(j)) {
                return r14;
            }
            if (X1 != null && X1.bot) {
                return r14;
            }
            iqaVar2.Y(R.drawable.msg_calendar2, new ona(this, i, r14), kh6.M0(2131752616, null), false, true);
            if (this.g1 == null || w0() || (M0 = xi7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                iqaVar3 = iqaVar;
            } else {
                iqaVar3 = iqaVar;
                iqaVar3.Y(R.drawable.msg_archive, new jna(this, (byte) 4), kh6.M0(2131747476, null), false, true);
            }
            zqa[] zqaVarArr = this.w1;
            if (!m0) {
                zqa zqaVar = zqaVarArr[0];
                if (!zqaVar.w || !zqaVar.v) {
                    boolean[] zArr = zqaVar.i;
                    if (zArr[0] && zArr[r14] && zqaVar.l) {
                        return r14;
                    }
                }
            }
            iqaVar3.H();
            final c8 J6 = iqaVar3.J(kh6.M0(2131748388, null));
            final c8 J7 = iqaVar3.J(kh6.M0(2131748387, null));
            if (!m0) {
                final byte b8 = 0;
                byte b9 = zqaVarArr[0].q;
                J6.setChecked((b9 == 0 || b9 == r14) ? r14 : false);
                byte b10 = zqaVarArr[0].q;
                J7.setChecked((b10 == 0 || b10 == 2) ? r14 : false);
                J6.setOnClickListener(new View.OnClickListener(this) { // from class: qna
                    public final /* synthetic */ kra b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b8;
                        final c8 c8Var6 = J7;
                        final c8 c8Var7 = J6;
                        final kra kraVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                kraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: tna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b13 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        kra kraVar2 = kraVar;
                                        switch (b13) {
                                            case 0:
                                                kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                kraVar2.y();
                                                break;
                                            default:
                                                kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                kraVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                kraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: tna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        kra kraVar2 = kraVar;
                                        switch (b132) {
                                            case 0:
                                                kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                kraVar2.y();
                                                break;
                                            default:
                                                kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                kraVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                J7.setOnClickListener(new View.OnClickListener(this) { // from class: qna
                    public final /* synthetic */ kra b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = r14;
                        final c8 c8Var6 = J6;
                        final c8 c8Var7 = J7;
                        final kra kraVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                kraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: tna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        kra kraVar2 = kraVar;
                                        switch (b132) {
                                            case 0:
                                                kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                kraVar2.y();
                                                break;
                                            default:
                                                kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                kraVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                kraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: tna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        kra kraVar2 = kraVar;
                                        switch (b132) {
                                            case 0:
                                                kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                kraVar2.y();
                                                break;
                                            default:
                                                kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                kraVar2.y();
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
            final hra A1 = A1(i);
            if (A1 != null && (kebVar = A1.s) != null) {
                J6.setChecked(kebVar.n);
                J7.setChecked(A1.s.o);
            }
            final byte b11 = 0;
            J6.setOnClickListener(new View.OnClickListener(this) { // from class: pna
                public final /* synthetic */ kra b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b12 = b11;
                    final hra hraVar = A1;
                    final c8 c8Var6 = J7;
                    final c8 c8Var7 = J6;
                    kra kraVar = this.b;
                    switch (b12) {
                        case 0:
                            final byte b13 = 0;
                            kraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: rna
                                @Override // java.lang.Runnable
                                public final void run() {
                                    keb kebVar2;
                                    keb kebVar3;
                                    byte b14 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    hra hraVar2 = hraVar;
                                    switch (b14) {
                                        case 0:
                                            if (hraVar2 != null && (kebVar2 = hraVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                kebVar2.n = z3;
                                                kebVar2.o = z4;
                                                kebVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (hraVar2 != null && (kebVar3 = hraVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                kebVar3.n = z5;
                                                kebVar3.o = z6;
                                                kebVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            kraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: rna
                                @Override // java.lang.Runnable
                                public final void run() {
                                    keb kebVar2;
                                    keb kebVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    hra hraVar2 = hraVar;
                                    switch (b142) {
                                        case 0:
                                            if (hraVar2 != null && (kebVar2 = hraVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                kebVar2.n = z3;
                                                kebVar2.o = z4;
                                                kebVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (hraVar2 != null && (kebVar3 = hraVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                kebVar3.n = z5;
                                                kebVar3.o = z6;
                                                kebVar3.d(true);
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
            J7.setOnClickListener(new View.OnClickListener(this) { // from class: pna
                public final /* synthetic */ kra b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b122 = b12;
                    final hra hraVar = A1;
                    final c8 c8Var6 = J6;
                    final c8 c8Var7 = J7;
                    kra kraVar = this.b;
                    switch (b122) {
                        case 0:
                            final byte b13 = 0;
                            kraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: rna
                                @Override // java.lang.Runnable
                                public final void run() {
                                    keb kebVar2;
                                    keb kebVar3;
                                    byte b142 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    hra hraVar2 = hraVar;
                                    switch (b142) {
                                        case 0:
                                            if (hraVar2 != null && (kebVar2 = hraVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                kebVar2.n = z3;
                                                kebVar2.o = z4;
                                                kebVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (hraVar2 != null && (kebVar3 = hraVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                kebVar3.n = z5;
                                                kebVar3.o = z6;
                                                kebVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            kraVar.F1(c8Var7, c8Var6, new Runnable() { // from class: rna
                                @Override // java.lang.Runnable
                                public final void run() {
                                    keb kebVar2;
                                    keb kebVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    hra hraVar2 = hraVar;
                                    switch (b142) {
                                        case 0:
                                            if (hraVar2 != null && (kebVar2 = hraVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                kebVar2.n = z3;
                                                kebVar2.o = z4;
                                                kebVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (hraVar2 != null && (kebVar3 = hraVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                kebVar3.n = z5;
                                                kebVar3.o = z6;
                                                kebVar3.d(true);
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
        int itemsCount = foaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().n4.D2.f()) {
            String M02 = kh6.M0(2131746383, null);
            jna jnaVar = new jna(this, b5);
            r13 = 0;
            iqaVar.Y(R.drawable.msg_addbot, jnaVar, M02, false, true);
        } else {
            r13 = 0;
        }
        if (itemsCount > 1 && !foaVar.d()) {
            iqaVar.Y(R.drawable.tabs_reorder, new jna(this, (byte) 6), kh6.M0(2131746356, r13), false, true);
        }
        if (itemsCount > 0) {
            iqaVar.Y(R.drawable.msg_select, new jna(this, (byte) 7), kh6.M0(foaVar.d() ? 2131746354 : 2131746355, r13), false, true);
        }
        if (!TextUtils.isEmpty(foaVar.getCurrentLang())) {
            iqaVar.Y(R.drawable.msg_delete, new jna(this, b6), kh6.a0(r13, r13, 2131746357, dcc.F0(foaVar.getCurrentLang(), r13, r13, false)), true, true);
            return true;
        }
        return true;
    }

    public int M0() {
        return 0;
    }

    public final void M1(eqa eqaVar) {
        boolean g1 = eqaVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                eqaVar.h.setSectionsDrawBackground(false);
                ooa ooaVar = eqaVar.h;
                ooaVar.setSectionsBackgroundDrawer(new v7a(this, ooaVar, (byte) 4));
            }
            eqaVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                eqaVar.h.setSectionsDrawBackground(this.h2);
            }
            eqaVar.setDrawPageBackground((!this.h2 || g1 || eqaVar.F == 15) ? false : true);
        }
        if (eqaVar.F != 15) {
            eqaVar.setClipToOutline(false);
            eqaVar.setBackground(null);
            eqaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = eqaVar.P;
        if (drawable == null) {
            drawable = eqaVar.getBackground();
        }
        Drawable d = pu8.d(drawable, this.y1.getCurrentAccount(), this.m1, nwb.I.o());
        if (this.h2) {
            eqaVar.setBackground(null);
            eqaVar.setClipToOutline(false);
            eqaVar.setWallpaper(d);
        } else {
            eqaVar.setWallpaper(null);
            eqaVar.setBackground(d);
            eqaVar.setOutlineProvider(new sj((byte) 17));
            eqaVar.setClipToOutline(true);
        }
    }

    public final void N(int i, hf9 hf9Var, boolean z) {
        kqa kqaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((ra6) hf9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    kqaVar = null;
                    break;
                } else {
                    if (K0 <= ((kqa) arrayList.get(i2)).b) {
                        kqaVar = (kqa) arrayList.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (kqaVar == null) {
                kqaVar = (kqa) k10.g(1, arrayList);
            }
            if (kqaVar != null) {
                z0(i, kqaVar.d, kqaVar.b + 1, z);
            }
        }
    }

    public final void N1(eqa eqaVar) {
        int i = eqaVar.F;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = k1f.d(-1, -1.0f, dv7.D1, f, f2, f3, f3);
        d.topMargin = Z(eqaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = eqaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        eqaVar.s.setLayoutParams(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        eqa[] eqaVarArr;
        eqa eqaVar;
        int i;
        mf9 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                eqaVarArr = this.n0;
                if (i2 >= eqaVarArr.length) {
                    eqaVar = null;
                    break;
                }
                eqaVar = eqaVarArr[i2];
                if (eqaVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (eqaVar != null) {
                boolean m0 = m0(eqaVar.F);
                float f = this.q1;
                zqa[] zqaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            zqaVarArr[0].g(false);
                        }
                        eqaVar.n.setVisibility(8);
                        eqaVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new fpa(this, eqaVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new rr1(this, z, m0 ? 1 : 0, eqaVar));
                    ofFloat.setInterpolator(t63.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                    return;
                }
                this.r1 = false;
                int i3 = this.t1;
                int[] iArr = this.p1;
                iArr[m0 ? 1 : 0] = i3;
                if (!m0) {
                    bna.A(i3);
                } else if (Y(eqaVar.F) >= 5) {
                    bna.E(this.t1);
                }
                for (int i4 = 0; i4 < eqaVarArr.length; i4++) {
                    eqa eqaVar2 = eqaVarArr[i4];
                    if (eqaVar2 != null && eqaVar2.h != null && (((i = eqaVar2.F) == 0 || m0(i)) && (adapter = eqaVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            zqaVarArr[0].g(false);
                        }
                        eqaVarArr[i4].n.setVisibility(8);
                        eqaVarArr[i4].x.x1(iArr[m0 ? 1 : 0]);
                        eqaVarArr[i4].h.c0();
                        eqaVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            bm.Y3(eqaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (int i5 = 0; i5 < eqaVarArr.length; i5++) {
                    eqa eqaVar3 = eqaVarArr[i5];
                    if (eqaVar3.F == this.s1) {
                        View m = eqaVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        eqa eqaVar4 = eqaVarArr[i5];
                        eqaVar4.x.g1(this.s, (-eqaVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            eqa[] eqaVarArr = this.n0;
            if (i >= eqaVarArr.length) {
                return;
            }
            int childCount = eqaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = eqaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof dna) {
                    ((dna) childAt).b(false, z);
                } else if (childAt instanceof ora) {
                    ((ora) childAt).i(false, z);
                } else if (childAt instanceof gna) {
                    ((gna) childAt).f(false, z);
                } else if (childAt instanceof yma) {
                    ((yma) childAt).e(false, z);
                } else if (childAt instanceof cz2) {
                    ((cz2) childAt).c(false, z);
                } else if (childAt instanceof yh3) {
                    ((yh3) childAt).c0(false, z);
                }
            }
            i++;
        }
    }

    public final void P(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (bm.R1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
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
        keb kebVar;
        keb kebVar2;
        this.K1.a();
        tpa tpaVar = this.f0;
        if (tpaVar != null && (kebVar2 = tpaVar.s) != null && kebVar2 != null) {
            kebVar2.z(tpaVar.w);
        }
        eoa eoaVar = this.h0;
        if (eoaVar != null && (kebVar = eoaVar.s) != null && kebVar != null) {
            kebVar.z(eoaVar.w);
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            ira iraVar = ((jra) it.next()).c;
            keb kebVar3 = iraVar.s;
            if (kebVar3 != null && kebVar3 != null) {
                kebVar3.z(iraVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        eqa[] eqaVarArr = this.n0;
        eqa eqaVar = eqaVarArr[1];
        float f2 = 0.0f;
        if (eqaVar != null && eqaVar.F == 11) {
            f2 = 0.0f + f;
        }
        eqa eqaVar2 = eqaVarArr[0];
        if (eqaVar2 != null && eqaVar2.F == 11) {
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
        foa foaVar;
        if (!o0()) {
            return kh6.M0(2131752991, null);
        }
        if (z && (foaVar = this.a0) != null) {
            return foaVar.getBotPreviewsSubtitle();
        }
        tpa tpaVar = this.f0;
        if (tpaVar == null || tpaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < tpaVar.s.i.size(); i3++) {
                pa7 pa7Var = (pa7) tpaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = pa7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (pa7.K4(messageMedia.document)) {
                        i2++;
                    } else if (pa7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return kh6.M0(2131752991, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(kh6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(kh6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, pa7 pa7Var, int i2) {
        String str;
        if (pa7Var == null || this.r1) {
            return;
        }
        koa koaVar = this.c0;
        if (koaVar == null || !koaVar.f) {
            int i3 = 0;
            i3 = 0;
            if (this.F1) {
                int i4 = 8;
                if (i2 == 8 && !q()) {
                    return;
                }
                char c = pa7.B0(pa7Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0) {
                    sparseArrayArr[c].remove(pa7Var.f1());
                    if (!pa7Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(pa7Var.f1(), pa7Var);
                    if (!pa7Var.s(null, false)) {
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
                if (view instanceof dna) {
                    ((dna) view).b(sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0, true);
                } else if (view instanceof pra) {
                    ((pra) view).b(0, sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0, true);
                } else if (view instanceof gna) {
                    ((gna) view).f(sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0, true);
                } else if (view instanceof yma) {
                    ((yma) view).e(sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0, true);
                } else if (view instanceof cz2) {
                    ((cz2) view).c(sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0, true);
                } else if (view instanceof ora) {
                    ((ora) view).i(sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0, true);
                }
            } else {
                qoa qoaVar = this.u1;
                zqa[] zqaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    zqa zqaVar = zqaVarArr[i2];
                    int i5 = i - zqaVar.m;
                    if (i5 >= 0 && i5 < zqaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(zqaVarArr[i2].a, i5, this.m1, this.f1, this.G, qoaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof yma) {
                        ((yma) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = zqaVarArr[i2].a.indexOf(pa7Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(bh4.t(pa7Var), 0, 0L, 0L, 0L, qoaVar);
                    } else {
                        PhotoViewer.r0().n1(zqaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, qoaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof dna) {
                        dna dnaVar = (dna) view;
                        TLRPC.Document F0 = pa7Var.F0();
                        if (dnaVar.H) {
                            if (pa7Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = zqaVarArr[i2].a.indexOf(pa7Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(bh4.t(pa7Var), 0, 0L, 0L, 0L, qoaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(zqaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, qoaVar);
                                    return;
                                }
                            }
                            bm.t2(pa7Var, eVar.getParentActivity(), eVar);
                        } else if (dnaVar.G) {
                            eVar.getFileLoader().g(F0);
                            dnaVar.f(true);
                        } else {
                            pa7 message = dnaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Z(F0, message, 0, 0);
                            dnaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = pa7.o1(pa7Var.k) != null ? pa7.o1(pa7Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(pa7Var) == null) {
                                    eVar.createArticleViewer(false).L(pa7Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                wx3.D0(eVar, pa7Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((gna) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            c1(str);
                        }
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                } else if (m0(i2)) {
                    hra A1 = A1(i2);
                    keb kebVar = A1 != null ? A1.s : null;
                    if (kebVar == null) {
                        return;
                    }
                    zkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int f1 = pa7Var.f1();
                    zeb a = zeb.a(this.n0[0].h);
                    a.e = new qj9(kebVar, (byte) 29);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = bm.M(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, f1, kebVar, a);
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
        eqa eqaVar = this.n0[1];
        byte b = 0;
        boolean z = eqaVar != null && eqaVar.F == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new una(this, z, b)).setDuration(420L).setInterpolator(t63.h).start();
    }

    public final eqa R(int i) {
        int i2 = 0;
        while (true) {
            eqa[] eqaVarArr = this.n0;
            if (i2 >= eqaVarArr.length) {
                return null;
            }
            eqa eqaVar = eqaVarArr[i2];
            if (eqaVar != null && eqaVar.F == i) {
                return eqaVar;
            }
            i2++;
        }
    }

    public final boolean R0(pa7 pa7Var, View view, int i, boolean z) {
        koa koaVar;
        final TL_stories.StoryItem storyItem;
        tpa tpaVar;
        keb kebVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && pa7Var != null && ((koaVar = this.c0) == null || !koaVar.f)) {
                bm.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(x0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = pa7.B0(pa7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(pa7Var.f1(), pa7Var);
                    if (!pa7Var.s(null, false)) {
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
                        bm.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i3++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof dna) {
                        ((dna) view).b(true, true);
                    } else if (view instanceof pra) {
                        ((pra) view).b(i, true, true);
                    } else if (view instanceof gna) {
                        ((gna) view).f(true, true);
                    } else if (view instanceof yma) {
                        ((yma) view).e(true, true);
                    } else if (view instanceof cz2) {
                        ((cz2) view).c(true, true);
                    } else if (view instanceof ora) {
                        ((ora) view).i(true, true);
                    }
                    if (!this.F1) {
                        p1(true);
                    }
                    N0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
                if (view instanceof ora) {
                    ora oraVar = (ora) view;
                    oraVar.k(oraVar.r, oraVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = pa7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean x0 = x0(getClosestTab());
                    wz5 L = wz5.L(eVar, view);
                    wz5 M = L.M();
                    M.b(R.drawable.ic_ab_back, kh6.M0(2131753741, null), new zo1(L, b), false);
                    M.k();
                    wz5.e(M, getStoriesController().A(j, true), hashSet, true, new zt9(this, storyItem2, L, (byte) 21), new tv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, kh6.M0(2131744395, null), new k20(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, kh6.M0(2131744379, null), new wka((FrameLayout) this, (Object) pa7Var, (Object) view, i, (byte) 3), false);
                    final byte b3 = 3;
                    if (x0) {
                        int x1 = x1(getClosestTab());
                        String v = getStoriesController().v(x1, j);
                        L.b(R.drawable.tabs_reorder, kh6.M0(2131744380, null), new ona(this, x1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, kh6.M0(2131744381, null), new wka((FrameLayout) this, x1, (Object) storyItem, (Object) v, (byte) 4), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (tpaVar = this.f0) != null && (kebVar = tpaVar.s) != null) {
                            if (kebVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, kh6.M0(2131744377, null), new Runnable(this) { // from class: wna
                                    public final /* synthetic */ kra b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        kra kraVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kraVar.I1, kraVar.getContext());
                                                String M0 = kh6.M0(2131751445, null);
                                                de deVar = alertDialog$Builder.a;
                                                deVar.S = M0;
                                                deVar.U = kh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(kh6.M0(2131751556, null), new aoa(kraVar, storyItem3));
                                                alertDialog$Builder.g(kh6.M0(2131752563, null), new zma((byte) 3));
                                                deVar.show();
                                                deVar.i();
                                                break;
                                            case 1:
                                                kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                kraVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, kh6.M0(2131744382, null), new Runnable(this) { // from class: wna
                                    public final /* synthetic */ kra b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        kra kraVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kraVar.I1, kraVar.getContext());
                                                String M0 = kh6.M0(2131751445, null);
                                                de deVar = alertDialog$Builder.a;
                                                deVar.S = M0;
                                                deVar.U = kh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(kh6.M0(2131751556, null), new aoa(kraVar, storyItem3));
                                                alertDialog$Builder.g(kh6.M0(2131752563, null), new zma((byte) 3));
                                                deVar.show();
                                                deVar.i();
                                                break;
                                            case 1:
                                                kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                kraVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, kh6.M0(2131744387, null), new Runnable(this) { // from class: wna
                            public final /* synthetic */ kra b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                kra kraVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kraVar.I1, kraVar.getContext());
                                        String M0 = kh6.M0(2131751445, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = kh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(kh6.M0(2131751556, null), new aoa(kraVar, storyItem3));
                                        alertDialog$Builder.g(kh6.M0(2131752563, null), new zma((byte) 3));
                                        deVar.show();
                                        deVar.i();
                                        break;
                                    case 1:
                                        kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        kraVar.G0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, kh6.M0(2131751556, null), new Runnable(this) { // from class: wna
                        public final /* synthetic */ kra b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            kra kraVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kraVar.I1, kraVar.getContext());
                                    String M0 = kh6.M0(2131751445, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = kh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(kh6.M0(2131751556, null), new aoa(kraVar, storyItem3));
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), new zma((byte) 3));
                                    deVar.show();
                                    deVar.i();
                                    break;
                                case 1:
                                    kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    kraVar.G0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = (byte) 3;
                    L.u = true;
                    L.v = true;
                    L.S = true;
                    L.T = (byte) 3;
                    Point point = bm.q;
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
        keb kebVar;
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
            pa7 pa7Var = (pa7) sparseArrayArr[0].valueAt(i);
            tpa tpaVar = this.f0;
            if (tpaVar != null && (kebVar = tpaVar.s) != null && !kebVar.m(pa7Var.f1())) {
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
        goa goaVar;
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
        cra craVar;
        gpa gpaVar = this.L0;
        if (gpaVar == null) {
            return;
        }
        boolean z12 = !this.G1.v() ? false : z;
        boolean z13 = (this.W == null || (craVar = this.x1) == null || !craVar.f) ? false : true;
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
        int i14 = ((gi3.D(j) || gi3.y(j)) && !gi3.B(j) && (((userFull = this.h1) != null && userFull.stories_pinned_available) || (((chatFull = this.g1) != null && chatFull.stories_pinned_available) || w0())) && l0()) ? i : 0;
        goa goaVar2 = this.b0;
        int i15 = i13;
        boolean z15 = (goaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z16 = z12;
                int i17 = this.W1 == gpaVar.o0 ? i : 0;
                boolean z17 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z17 == gpaVar.d(8) ? i18 + 1 : i18;
                if (z14 != gpaVar.d(13)) {
                    i2++;
                }
                if (u0() != gpaVar.d(8)) {
                    i2++;
                }
                if (z15 == gpaVar.d(14) || (goaVar2 != null && z15 && this.V1 != goaVar2.getLastEmojisHash())) {
                    i2++;
                }
                w0 = w0();
                int i19 = 14;
                wpa wpaVar = this.d0;
                int[] iArr2 = this.a1;
                if (w0) {
                    z3 = z15;
                    int i20 = i2;
                    int i21 = (wpaVar.d == null ? i : false) == gpaVar.d(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z10 = i;
                        i8 = 0;
                    } else {
                        z10 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z10 == gpaVar.d(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z11 = i;
                        i9 = z11;
                    } else {
                        i9 = i;
                        z11 = false;
                    }
                    int i24 = i23;
                    int i25 = z11 == gpaVar.d(i9) ? i24 + 1 : i24;
                    if (gi3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == gpaVar.d(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == gpaVar.d(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == gpaVar.d(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == gpaVar.d(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == gpaVar.d(6) ? i30 + 1 : i30;
                    boolean z18 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z18 != gpaVar.d(10) ? i32 + 1 : i32;
                    z4 = k0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z5 = z18;
                    if (z4 != gpaVar.d(11)) {
                        i2++;
                    }
                    if (z13 != gpaVar.d(12)) {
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
                        TransitionManager.beginDelayedTransition(gpaVar.getTabsContainer(), transitionSet);
                        gpaVar.V = gpaVar.w;
                        gpaVar.W = gpaVar.x;
                    } else {
                        iArr = iArr2;
                        z6 = z13;
                    }
                    SparseArray f = gpaVar.f();
                    if (i2 > 3) {
                        f = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (u0()) {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                        arrayList.add(new Pair(8, kh6.M0(2131746301, null)));
                        gpaVar.c0 = (short) 420;
                    } else {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, kh6.M0(2131746358, str)));
                    } else if ((gi3.D(j) || gi3.y(j)) && !gi3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || w0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, kh6.M0(2131746393, null)));
                            gpaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, kh6.M0(2131746301, null)));
                            if (w0()) {
                                arrayList.add(new Pair(9, kh6.M0(2131746393, null)));
                            }
                        }
                    }
                    if (z3) {
                        String M02 = kh6.M0(2131746342, null);
                        HashMap hashMap = o29.a0;
                        j5b j5bVar = goaVar2.d;
                        Object obj2 = "";
                        if (j5bVar == null) {
                            goaVar = goaVar2;
                            sparseArray = f;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = j5bVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = f;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(njc.t0), Long.valueOf(goaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (j5bVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                goaVar = goaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    goaVar = goaVar2;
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
                                    goaVar2 = goaVar;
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
                                            TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) bm.W(TLRPC.TL_documentAttributeCustomEmoji.class, document2.attributes);
                                            if (tL_documentAttributeCustomEmoji == null || TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt)) {
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = (TLRPC.TL_documentAttributeSticker) bm.W(TLRPC.TL_documentAttributeSticker.class, document2.attributes);
                                                if (tL_documentAttributeSticker != null && !TextUtils.isEmpty(tL_documentAttributeSticker.alt)) {
                                                    str7 = tL_documentAttributeSticker.alt;
                                                }
                                            } else {
                                                str7 = tL_documentAttributeCustomEmoji.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new bn(document2, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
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
                                    this.V1 = goaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.V1 = goaVar.getLastEmojisHash();
                            }
                        }
                        z9 = z6;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.V1 = goaVar.getLastEmojisHash();
                    } else {
                        sparseArray = f;
                        num = 4;
                        i3 = i12;
                        z9 = z6;
                    }
                    if (z7) {
                        arrayList.add(new Pair(13, kh6.M0(2131746358, null)));
                    }
                    int i35 = 2131745077;
                    if (!w0()) {
                        if (z8) {
                            str3 = null;
                            arrayList.add(new Pair(11, kh6.M0(2131745571, null)));
                        } else {
                            str3 = null;
                        }
                        if (wpaVar.d != null) {
                            arrayList.add(new Pair(7, kh6.M0(2131749167, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && wpaVar.d == null) {
                                arrayList.add(new Pair(0, kh6.M0(2131745070, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, kh6.M0(2131745071, null)));
                                if (z9) {
                                    arrayList.add(new Pair(12, kh6.M0(2131745557, str4)));
                                    xi7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, kh6.M0(2131745078, null)));
                                } else {
                                    str5 = null;
                                }
                                if (gi3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, kh6.M0(2131745074, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, kh6.M0(2131745069, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, kh6.M0(2131745067, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, kh6.M0(2131745069, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, kh6.M0(2131745066, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, kh6.M0(2131745077, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, kh6.M0(2131745076, str5)));
                                }
                                if (z5) {
                                    arrayList.add(new Pair(10, kh6.M0(i3 > 0 ? 2131744982 : 2131744978, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z9) {
                        }
                        if (iArr[1] <= 0) {
                        }
                        if (gi3.B(j)) {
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
                    if (gpaVar.o0) {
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
                                        M0 = kh6.M0(2131745070, null);
                                    } else if (i36 == 1) {
                                        M0 = kh6.M0(2131745078, null);
                                    } else if (i36 == 2) {
                                        M0 = kh6.M0(2131745066, null);
                                    } else if (i36 == 3) {
                                        M0 = kh6.M0(2131745074, null);
                                    } else if (i36 == 4) {
                                        M0 = kh6.M0(2131745069, null);
                                    } else if (i36 == 5) {
                                        M0 = kh6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = kh6.M0(2131746301, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = kh6.M0(2131746342, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i35 = 2131745077;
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
                                if (gpaVar.d(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    gpaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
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
                this.W1 = gpaVar.o0;
                gpaVar.c();
                W0();
                D();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z162 = z12;
        if (this.W1 == gpaVar.o0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z17 == gpaVar.d(8)) {
        }
        if (z14 != gpaVar.d(13)) {
        }
        if (u0() != gpaVar.d(8)) {
        }
        if (z15 == gpaVar.d(14)) {
        }
        i2++;
        w0 = w0();
        int i192 = 14;
        wpa wpaVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (w0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.W1 = gpaVar.o0;
        gpaVar.c();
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
        eqa[] eqaVarArr = this.n0;
        if (f != 1.0f || eqaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                eqaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                eqaVarArr[1].setTranslationX(eqaVarArr[0].getMeasuredWidth() - (eqaVarArr[0].getMeasuredWidth() * f));
            } else {
                eqaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                eqaVarArr[1].setTranslationX((eqaVarArr[0].getMeasuredWidth() * f) - eqaVarArr[0].getMeasuredWidth());
            }
            X0(getTabProgress());
            float W = W(f);
            this.s0 = W;
            this.u0.setVisibility((W == 0.0f || !s() || n0()) ? 4 : 0);
            t7 t7Var = this.q0;
            if (t7Var == null || s()) {
                this.r0 = X(f);
                Q1();
            } else {
                setSearchItemVisibility(w0() ? 8 : 4);
                this.r0 = 0.0f;
            }
            L1(false);
            if (f == 1.0f) {
                eqa eqaVar = eqaVarArr[0];
                eqaVarArr[0] = eqaVarArr[1];
                eqaVarArr[1] = eqaVar;
                eqaVar.setVisibility(8);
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
        eqa[] eqaVarArr = this.n0;
        eqa eqaVar = eqaVarArr[0];
        if (eqaVar == null) {
            return null;
        }
        int i = eqaVar.F;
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
                bna.A(T);
            } else if (Y(eqaVarArr[0].F) >= 5 || x0(eqaVarArr[0].F)) {
                bna.E(T);
            }
            n(T);
        }
        return Boolean.valueOf(T != T(m0 ? 1 : 0, T, true));
    }

    public final int U(boolean z) {
        return this.d2 + this.k2 + (z ? bm.M(52.0f) : 0);
    }

    public final Boolean U1(View view, View view2) {
        if (this.r1) {
            return null;
        }
        eqa[] eqaVarArr = this.n0;
        eqa eqaVar = eqaVarArr[0];
        if (eqaVar == null) {
            return null;
        }
        if (this.n1 && m0(eqaVar.F)) {
            return null;
        }
        int i = eqaVarArr[0].F;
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
                bna.A(T);
            } else if (Y(eqaVarArr[0].F) >= 5 || x0(eqaVarArr[0].F)) {
                bna.E(T);
            }
            n(T);
        }
        return Boolean.valueOf(T != T(m0 ? 1 : 0, T, false));
    }

    public final int V(int i) {
        return Z(i) + bm.M(54.0f) + this.i2 + this.j2 + this.u2 + (i == 9 ? bm.M(64.0f) : 0);
    }

    public final float W(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        eqa[] eqaVarArr = this.n0;
        eqa eqaVar = eqaVarArr[1];
        if (eqaVar != null && h0(eqaVar.F)) {
            f2 = 0.0f + f;
        }
        eqa eqaVar2 = eqaVarArr[0];
        return (eqaVar2 == null || !h0(eqaVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public void W0() {
        boolean z = w0() || n0();
        fra fraVar = this.h0.x;
        if (fraVar != null) {
            fraVar.b(z && getClosestTab() == 9);
        }
        fra fraVar2 = this.f0.x;
        if (fraVar2 != null) {
            fraVar2.b(z && getClosestTab() == 8);
        }
        for (jra jraVar : this.r2.values()) {
            ira iraVar = jraVar.c;
            if (iraVar.s != null) {
                iraVar.x.b(z && getClosestTab() == jraVar.a);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            dpa dpaVar = this.M0;
            t7Var.setSearchFieldHint(kh6.M0((dpaVar != null && dpaVar.a() && getSelectedTab() == 11) ? 2131745532 : 2131745500, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        eqa[] eqaVarArr = this.n0;
        eqa eqaVar = eqaVarArr[1];
        if (eqaVar != null && t0(eqaVar.F) && eqaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        eqa eqaVar2 = eqaVarArr[0];
        return (eqaVar2 == null || !t0(eqaVar2.F) || eqaVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        hra A1;
        keb kebVar;
        if (!m0(i) || (A1 = A1(i)) == null || (kebVar = A1.s) == null) {
            return 0;
        }
        return kebVar.g();
    }

    public final void Y0(int i, long j, e eVar) {
        new iaa(eVar, j, this.p1[1], new dt7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        koa koaVar = this.c0;
        return (int) ((koaVar == null || !(x0(i) || i == 8)) ? 0.0f : koaVar.getVisibilityFactor() * bm.M(40.0f));
    }

    public final void Z0(int i, long j, e eVar) {
        dk.s0(eVar, kh6.M0(2131751556, null), bm.V2(kh6.a0(null, null, 2131744385, getStoriesController().v(i, j))), kh6.M0(2131751556, null), true, new id2((Object) this, j, i, (byte) 6));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        iwb resourceProvider = eVar.getResourceProvider();
        fg fgVar = new fg((Object) this, j, i, (byte) 6);
        Pattern pattern = dk.a;
        dk.O(context, eVar, kh6.M0(2131744372, null), kh6.M0(2131744371, null), kh6.M0(2131744370, null), v, 12, kh6.M0(2131745944, null), resourceProvider, fgVar);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Ai));
        hashSet.add(Integer.valueOf(nwb.d6));
        hashSet.add(Integer.valueOf(nwb.yi));
        hashSet.add(Integer.valueOf(nwb.zi));
        hashSet.add(Integer.valueOf(nwb.K6));
        hashSet.add(Integer.valueOf(nwb.J6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.qj));
        hashSet.add(Integer.valueOf(nwb.xi));
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.Z8));
        hashSet.add(Integer.valueOf(nwb.X8));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.ji));
        hashSet.add(Integer.valueOf(nwb.e7));
        hashSet.add(Integer.valueOf(nwb.f7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.x7));
        hashSet.add(Integer.valueOf(nwb.t7));
        hashSet.add(Integer.valueOf(nwb.w7));
        hashSet.add(Integer.valueOf(nwb.be));
        hashSet.add(Integer.valueOf(nwb.nd));
    }

    public final void b1(int i, boolean z) {
        eqa[] eqaVarArr = this.n0;
        if (eqaVarArr[0].F == i) {
            return;
        }
        eqa eqaVar = eqaVarArr[1];
        eqaVar.F = i;
        eqaVar.setVisibility(0);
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
            eqa[] eqaVarArr = this.n0;
            if (i2 >= eqaVarArr.length) {
                break;
            }
            eqa eqaVar = eqaVarArr[i2];
            if (eqaVar != null) {
                int i4 = eqaVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = eqaVarArr[i2].getTranslationX();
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
        boolean G3 = bm.G3(str);
        e eVar = this.y1;
        if (G3) {
            dk.n0(eVar, str, true, true);
        } else {
            v11.u(eVar.getParentActivity(), str);
        }
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            eqa[] eqaVarArr = this.n0;
            if (i2 >= eqaVarArr.length) {
                return f;
            }
            eqa eqaVar = eqaVarArr[i2];
            if (eqaVar != null) {
                int i3 = eqaVar.F;
                if ((z && i == 8 && x0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(eqaVarArr[i2].getTranslationX() / getWidth())) + f;
                }
            }
            i2++;
        }
    }

    public int d1() {
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0379 A[EDGE_INSN: B:244:0x0379->B:245:0x0379 BREAK  A[LOOP:5: B:231:0x0351->B:243:0x0374], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x037b  */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v31 */
    @Override // zu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ooa ooaVar;
        pa7 pa7Var;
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
        qpa qpaVar;
        ooa ooaVar2;
        int i7;
        int i8;
        ooa ooaVar3;
        int i9 = dv7.X;
        mf9 mf9Var = this.R;
        mf9 mf9Var2 = this.P;
        yqa yqaVar = this.M;
        mf9 mf9Var3 = this.O;
        mf9 mf9Var4 = this.N;
        e eVar = this.y1;
        tqa tqaVar = this.Q;
        qpa qpaVar2 = this.K;
        long j = this.m1;
        eqa[] eqaVarArr = this.n0;
        zqa[] zqaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != zqaVarArr[intValue3].p) {
                if (this.x1 == null || !zqaVarArr[intValue3].a.isEmpty() || zqaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    mf9Var = qpaVar2;
                } else if (intValue3 == 1) {
                    mf9Var = mf9Var4;
                } else if (intValue3 == 2) {
                    mf9Var = mf9Var3;
                } else if (intValue3 == 3) {
                    mf9Var = yqaVar;
                } else if (intValue3 == 4) {
                    mf9Var = mf9Var2;
                } else if (intValue3 != 5) {
                    mf9Var = intValue3 == 15 ? tqaVar : null;
                }
                if (mf9Var != null) {
                    for (int i10 = 0; i10 < eqaVarArr.length; i10++) {
                        eqa eqaVar = eqaVarArr[i10];
                        if (eqaVar != null && (ooaVar2 = eqaVar.h) != null && ooaVar2.getAdapter() == mf9Var) {
                            eqaVarArr[i10].h.G0();
                        }
                    }
                    mf9Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = gi3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                zqaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                mf9Var = qpaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                mf9Var = mf9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                mf9Var = mf9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                mf9Var = yqaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                mf9Var = mf9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                mf9Var = tqaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                mf9Var = null;
            }
            int size2 = zqaVarArr[i7].a.size();
            if (mf9Var != null) {
                i8 = mf9Var.b();
                if (mf9Var instanceof cf9) {
                    ((cf9) mf9Var).L();
                }
            } else {
                i8 = 0;
            }
            zqaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    pa7 pa7Var2 = (pa7) arrayList.get(size3);
                    if (zqaVarArr[i7].a(pa7Var2, i11, r13, B)) {
                        sparseBooleanArray.put(pa7Var2.f1(), r13);
                        zqa zqaVar = zqaVarArr[i7];
                        int i12 = zqaVar.m - r13;
                        zqaVar.m = i12;
                        if (i12 < 0) {
                            zqaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                zqaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                zqa zqaVar2 = zqaVarArr[i7];
                if (zqaVar2.l) {
                    zqaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    pa7 pa7Var3 = (pa7) arrayList.get(i13);
                    if (zqaVarArr[i7].a(pa7Var3, i11, r12, B)) {
                        sparseBooleanArray.put(pa7Var3.f1(), true);
                        zqa zqaVar3 = zqaVarArr[i7];
                        int i14 = zqaVar3.n - 1;
                        zqaVar3.n = i14;
                        if (i14 < 0) {
                            zqaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                zqa zqaVar4 = zqaVarArr[i7];
                if (zqaVar4.o && zqaVar4.a.size() > 0) {
                    zqa zqaVar5 = zqaVarArr[i7];
                    zqaVar5.k = ((pa7) zqaVar5.a.get(0)).f1();
                }
                zqaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                zqa zqaVar6 = zqaVarArr[i7];
                if (zqaVar6.i[i11]) {
                    int size4 = zqaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += zqaVarArr[i7].m;
                    }
                    zqaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                zqa zqaVar7 = zqaVarArr[i7];
                if (zqaVar7.i[i11] && this.f1 != 0) {
                    zqaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, zqaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), zqaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (mf9Var != null) {
                ooa ooaVar4 = null;
                for (int i16 = 0; i16 < eqaVarArr.length; i16++) {
                    eqa eqaVar2 = eqaVarArr[i16];
                    if (eqaVar2 != null && (ooaVar3 = eqaVar2.h) != null && ooaVar3.getAdapter() == mf9Var) {
                        ooa ooaVar5 = eqaVarArr[i16].h;
                        ooaVar5.G0();
                        ooaVar4 = ooaVar5;
                    }
                }
                int b = mf9Var.b();
                if (mf9Var != qpaVar2) {
                    try {
                        mf9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (qpaVar2.b() == i8) {
                    bm.Y3(ooaVar4);
                } else {
                    qpaVar2.f();
                }
                if (!zqaVarArr[i15].a.isEmpty() || zqaVarArr[i15].g) {
                    if (ooaVar4 != null && (mf9Var == qpaVar2 || b >= i8)) {
                        j(ooaVar4, i8, sparseBooleanArray);
                    }
                } else if (ooaVar4 != null) {
                    j(ooaVar4, i8, sparseBooleanArray);
                }
                if (ooaVar4 != null && !zqaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (eqaVarArr[i17].F == 0) {
                                ((ra6) ooaVar4.getLayoutManager()).g1(qpaVar2.f.w1[0].m, 0);
                            }
                        }
                    } else {
                        i1();
                    }
                }
            }
            zqa zqaVar8 = zqaVarArr[i15];
            if (zqaVar8.o) {
                if (zqaVar8.a.size() == 0) {
                    L0(i15);
                } else {
                    zqaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == dv7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat M0 = gi3.y(j) ? eVar.getMessagesController().M0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (we2.T(M0)) {
                if (longValue2 == 0 && this.f1 != 0) {
                    i5 = 1;
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    size = arrayList2.size();
                    int i18 = -1;
                    i6 = 0;
                    z4 = false;
                    while (true) {
                        qpaVar = qpaVar2;
                        if (i6 < size) {
                            break;
                        }
                        int i19 = 0;
                        while (i19 < zqaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (zqaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
                                i18 = i19;
                                z4 = true;
                            }
                            i19++;
                            arrayList2 = arrayList3;
                        }
                        i6++;
                        qpaVar2 = qpaVar;
                    }
                    if (z4) {
                        this.e1 = true;
                        if (qpaVar != null) {
                            qpaVar.f();
                        }
                        if (mf9Var4 != null) {
                            mf9Var4.f();
                        }
                        if (mf9Var3 != null) {
                            mf9Var3.f();
                        }
                        if (yqaVar != null) {
                            yqaVar.X(false);
                        }
                        if (mf9Var2 != null) {
                            mf9Var2.f();
                        }
                        if (tqaVar != null) {
                            tqaVar.f();
                        }
                        if (mf9Var != null) {
                            mf9Var.f();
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
                qpaVar = qpaVar2;
                if (i6 < size) {
                }
                i6++;
                qpaVar2 = qpaVar;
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
            boolean B3 = gi3.B(j);
            int i20 = 0;
            boolean z5 = false;
            while (i20 < arrayList4.size()) {
                pa7 pa7Var4 = (pa7) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (pa7.o1(pa7Var4.k) == null || pa7Var4.n5()) {
                    i4 = i20;
                } else {
                    int h0 = dy6.h0(pa7Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    zqa zqaVar9 = zqaVarArr[h0];
                    if (zqaVar9.l) {
                        z = z5;
                        if (zqaVar9.a(pa7Var4, pa7.B0(pa7Var4.k) == j ? 0 : 1, true, B3)) {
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
                while (i21 < eqaVarArr.length) {
                    int i22 = eqaVarArr[i21].F;
                    mf9 mf9Var5 = i22 == 0 ? qpaVar2 : i22 == z7 ? mf9Var4 : i22 == 2 ? mf9Var3 : i22 == 3 ? yqaVar : i22 == 4 ? mf9Var2 : i22 == 5 ? mf9Var : i22 == 15 ? tqaVar : null;
                    if (mf9Var5 != null) {
                        mf9Var5.b();
                        qpaVar2.f();
                        mf9Var4.f();
                        mf9Var3.f();
                        yqaVar.X(false);
                        mf9Var2.f();
                        tqaVar.f();
                        mf9Var.f();
                    }
                    i21++;
                    z7 = true;
                }
                S1(z7);
                return;
            }
            return;
        }
        if (i == dv7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (zqa zqaVar10 : zqaVarArr) {
                    zqaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = dv7.j2;
        int i25 = dv7.h2;
        int i26 = dv7.i2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((pa7) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < eqaVarArr.length; i27++) {
                        int childCount = eqaVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = eqaVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof yma) {
                                yma ymaVar = (yma) childAt;
                                if (ymaVar.getMessage() != null) {
                                    ymaVar.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i29 = 0; i29 < eqaVarArr.length; i29++) {
                eqa eqaVar3 = eqaVarArr[i29];
                if (eqaVar3 != null && (ooaVar = eqaVar3.h) != null) {
                    int childCount2 = ooaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = eqaVarArr[i29].h.getChildAt(i30);
                        if (childAt2 instanceof yma) {
                            yma ymaVar2 = (yma) childAt2;
                            if (ymaVar2.getMessage() != null) {
                                ymaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == dv7.C5) {
            keb kebVar = (keb) objArr[0];
            tpa tpaVar = this.f0;
            if (tpaVar == null || kebVar != tpaVar.s) {
                eoa eoaVar = this.h0;
                if (eoaVar == null || kebVar != eoaVar.s) {
                    Iterator it = this.r2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        jra jraVar = (jra) it.next();
                        if (jraVar.c.s == kebVar) {
                            i3 = jraVar.a;
                            break;
                        }
                    }
                } else {
                    i3 = 9;
                }
            } else {
                i3 = 8;
            }
            eqa R = R(i3);
            if (R != null) {
                if (R.b != (kebVar.g() > 0)) {
                    R.b = kebVar.g() > 0;
                    I1(R, true);
                }
            }
            if (R != null) {
                bm.s2(R.h);
                if (R.h.getLayoutManager() instanceof ra6) {
                    hf9 hf9Var = R.h;
                    A(R, hf9Var, (ra6) hf9Var.getLayoutManager());
                }
            }
            ypa ypaVar = this.G1;
            if (ypaVar != null) {
                ypaVar.W();
                return;
            }
            return;
        }
        if (i == dv7.A5) {
            for (eqa eqaVar4 : eqaVarArr) {
                if (eqaVar4 != null && eqaVar4.h != null && m0(eqaVar4.F)) {
                    if (!o0() || eqaVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < eqaVar4.h.getChildCount(); i31++) {
                            View childAt3 = eqaVar4.h.getChildAt(i31);
                            if (childAt3 instanceof ora) {
                                ora oraVar = (ora) childAt3;
                                ho hoVar = oraVar.O;
                                if (!oraVar.e0 || (pa7Var = oraVar.n) == null || (storyItem = pa7Var.l) == null || (storyViews = storyItem.views) == null) {
                                    oraVar.M = false;
                                    hoVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    oraVar.M = i32 > 0;
                                    hoVar.t(bm.p0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        bm.s2(eqaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == dv7.i3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i33 = dv7.j3;
        vqa vqaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                vqaVar.F(true);
                S1(true);
                z();
                W0();
                return;
            }
            return;
        }
        if (i == dv7.r) {
            vqaVar.F(true);
            return;
        }
        if (i == dv7.J3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == dv7.a4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                wpa wpaVar = this.d0;
                if (wpaVar != null) {
                    TLRPC.ChatFull chatFull = wpaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < wpaVar.d.participants.participants.size(); i34++) {
                            wpaVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (eqa eqaVar5 : eqaVarArr) {
                        if (eqaVar5.F == 7) {
                            bm.Y3(eqaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == dv7.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < eqaVarArr.length; i35++) {
                if (eqaVarArr[i35].h.getAdapter() == tqaVar) {
                    ooa ooaVar6 = eqaVarArr[i35].h;
                    ArrayList arrayList6 = tqaVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        pa7 pa7Var5 = (pa7) arrayList6.get(i36);
                        if (pa7Var5 != null && pa7Var5.E1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = pa7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                pa7.e6(tL_messageMediaPoll, pollResults);
                                tqaVar.g(i36);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gpa gpaVar = this.L0;
        if (gpaVar != null) {
            canvas.save();
            canvas.translate(gpaVar.getX(), gpaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        cpa cpaVar = this.U0;
        if (cpaVar != null) {
            int i = cpaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(cpaVar.getX(), cpaVar.getY());
                cpaVar.setDrawOverlay(true);
                cpaVar.draw(canvas);
                cpaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof eqa) && this.l2 < this.j2) {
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
        eqa[] eqaVarArr = this.n0;
        float top = eqaVarArr[0].getTop();
        koa koaVar = this.c0;
        if (koaVar != null && ((i = eqaVarArr[0].F) == 8 || x0(i))) {
            top -= koaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + bm.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final int e0(int i) {
        iwb iwbVar = this.I1;
        return iwbVar != null ? iwbVar.j(i) : nwb.x0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        tpa tpaVar = this.f0;
        if (tpaVar == null || tpaVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().n4.A2.f()) {
            k10.v(kh6.G(eVar.getMessagesController().n4.A2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        keb kebVar = tpaVar.s;
        int i = kebVar.c;
        ArrayList arrayList2 = kebVar.g;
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
        boolean z4 = arrayList3.size() > xi7.s1(i).n4.A2.f();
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
                kebVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = xi7.s1(i).j1(kebVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new wg2((byte) 11));
            }
            z3 = z4;
        }
        if (z3) {
            k10.v(kh6.G(eVar.getMessagesController().n4.A2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            m41.b0(eVar).I(R.raw.ic_pin, bm.V2(kh6.G(arrayList.size(), "StoriesPinned", new Object[0])), kh6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            k10.v(kh6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), m41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final void f(View view) {
        eqa[] eqaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(eqaVarArr[0]), indexOfChild(eqaVarArr[1])) + 1, k1f.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final boolean f1(MotionEvent motionEvent, boolean z) {
        eqa eqaVar;
        foa foaVar;
        int closestTab = getClosestTab();
        gpa gpaVar = this.L0;
        int i = -1;
        int i2 = gpaVar.P.get(gpaVar.n + (z ? 1 : -1), -1);
        koa koaVar = this.c0;
        if (koaVar != null) {
            if (x0(closestTab) || closestTab == 8) {
                lrc lrcVar = koaVar.b;
                i = lrcVar.c0.get(lrcVar.G + (z ? 1 : -1), -1);
            } else if (x0(i2) || i2 == 8) {
                i = koaVar.getCurrentAlbumId();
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
                eqa[] eqaVarArr = this.n0;
                eqa eqaVar2 = eqaVarArr[0];
                if (eqaVar2 != null && eqaVar2.F == 13 && (foaVar = this.a0) != null) {
                    cs0 cs0Var = foaVar.n;
                    if (!z) {
                    }
                }
                eqa eqaVar3 = eqaVarArr[0];
                goa goaVar = this.b0;
                if (eqaVar3 != null && eqaVar3.F == 14 && goaVar != null) {
                    cs0 cs0Var2 = goaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (eqaVar = eqaVarArr[0]) == null || eqaVar.F != 13) && ((goaVar == null || !goaVar.h()) && (koaVar == null || !koaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    gpaVar.setEnabled(false);
                    eqa eqaVar4 = eqaVarArr[1];
                    eqaVar4.F = i2;
                    eqaVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        eqaVarArr[1].setTranslationX(eqaVarArr[0].getMeasuredWidth());
                    } else {
                        eqaVarArr[1].setTranslationX(-eqaVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) kh6.M0(2131746368, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new wo2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) kh6.M0(2131744399, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        pa7 pa7Var;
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
                if (num.intValue() > 0 && (pa7Var = (pa7) sparseArrayArr[i].get(num.intValue())) != null && (message = pa7Var.k) != null && message.noforwards) {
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

    public SparseArray<pa7> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        eqa eqaVar;
        eqa eqaVar2;
        keb kebVar;
        keb kebVar2;
        float f = 1.0f;
        eqa[] eqaVarArr = this.n0;
        if (eqaVarArr != null && (eqaVar = eqaVarArr[0]) != null && (eqaVar2 = eqaVarArr[1]) != null && eqaVar.w != null && eqaVar2.w != null) {
            int i = eqaVar.F;
            int i2 = eqaVar2.F;
            boolean z = x0(i) || i == 8;
            boolean z3 = x0(i2) || i2 == 8;
            if (z || z3) {
                float visibilityFactor = 1.0f - eqaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - eqaVarArr[1].w.getVisibilityFactor();
                hra A1 = A1(eqaVarArr[0].F);
                if (i == 8 || (A1 != null && (kebVar2 = A1.s) != null && kebVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                hra A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (kebVar = A12.s) == null || kebVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return bm.U1(visibilityFactor, f, Math.abs(eqaVarArr[0].getTranslationX() / eqaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        eqa[] eqaVarArr = this.n0;
        eqa eqaVar = eqaVarArr[1];
        if (eqaVar != null && eqaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return eqaVarArr[1].F;
            }
            if (Math.abs(eqaVarArr[1].getTranslationX()) < eqaVarArr[1].getMeasuredWidth() / 2.0f) {
                return eqaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public hf9 getCurrentListView() {
        rpa rpaVar;
        eqa eqaVar = this.n0[0];
        int i = eqaVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (rpaVar = this.W) == null) ? eqaVar.h : rpaVar.a.A0;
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

    public la9 getSearchOptionsItem() {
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
        koa koaVar = this.c0;
        if (koaVar != null && currentTabId == 8) {
            int currentAlbumId = koaVar.getCurrentAlbumId();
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
            eqa[] eqaVarArr = this.n0;
            if (i >= eqaVarArr.length) {
                return f;
            }
            eqa eqaVar = eqaVarArr[i];
            if (eqaVar != null) {
                f = ((1.0f - Math.abs(eqaVar.getTranslationX() / getWidth())) * eqaVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<nxb> getThemeDescriptions() {
        ArrayList<nxb> arrayList = new ArrayList<>();
        arrayList.add(new nxb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.z6));
        int i = nwb.z8;
        arrayList.add(new nxb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new nxb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new nxb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = nwb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new nxb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (mxb) null, i2));
        arrayList.add(new nxb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        arrayList.add(new nxb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (mxb) null, nwb.vi));
        gpa gpaVar = this.L0;
        arrayList.add(new nxb(gpaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ui));
        arrayList.add(new nxb(gpaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ti));
        arrayList.add(new nxb(gpaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.wi));
        cpa cpaVar = this.U0;
        if (cpaVar != null) {
            arrayList.add(new nxb(cpaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (mxb) null, nwb.v7));
            arrayList.add(new nxb(cpaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (mxb) null, nwb.u7));
            arrayList.add(new nxb(cpaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (mxb) null, nwb.y7));
            arrayList.add(new nxb(cpaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (mxb) null, nwb.A7));
        }
        final int i3 = 0;
        while (true) {
            eqa[] eqaVarArr = this.n0;
            if (i3 >= eqaVarArr.length) {
                return arrayList;
            }
            mxb mxbVar = new mxb() { // from class: zna
                @Override // mxb
                public final void b() {
                    eqa[] eqaVarArr2 = kra.this.n0;
                    int i4 = i3;
                    ooa ooaVar = eqaVarArr2[i4].h;
                    if (ooaVar != null) {
                        int childCount = ooaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = eqaVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof pra) {
                                pra praVar = (pra) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    praVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof m39) {
                                ((m39) childAt).y(0);
                            } else if (childAt instanceof kjc) {
                                ((kjc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // mxb
                public final void a(float f) {
                }
            };
            arrayList.add(new nxb(eqaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.s8));
            arrayList.add(new nxb(eqaVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.i6));
            arrayList.add(new nxb(eqaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
            int i4 = nwb.h6;
            arrayList.add(new nxb(eqaVarArr[i3].h, 0, new Class[]{pg6.class}, new String[]{"progressBar"}, (Drawable[]) null, (mxb) null, i4));
            arrayList.add(new nxb(eqaVarArr[i3].h, 0, new Class[]{kjc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, mxbVar, nwb.n6));
            arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.O7));
            arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.P7));
            arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.Q7));
            arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.R7));
            arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.S7));
            arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.T7));
            arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.U7));
            int i5 = nwb.i7;
            arrayList.add(new nxb(eqaVarArr[i3].h, TLObject.FLAG_13, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i5));
            int i6 = nwb.k7;
            arrayList.add(new nxb(eqaVarArr[i3].h, TLObject.FLAG_14, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i6));
            arrayList.add(new nxb(eqaVarArr[i3].h, 8, new Class[]{dna.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (mxb) null, nwb.oj));
            arrayList.add(new nxb(eqaVarArr[i3].h, 0, new Class[]{pg6.class}, new String[]{"progressBar"}, (Drawable[]) null, (mxb) null, i4));
            arrayList.add(new nxb(eqaVarArr[i3].h, TLObject.FLAG_13, new Class[]{yma.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i5));
            arrayList.add(new nxb(eqaVarArr[i3].h, TLObject.FLAG_14, new Class[]{yma.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i6));
            arrayList.add(new nxb(eqaVarArr[i3].h, TLObject.FLAG_13, new Class[]{gna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i5));
            arrayList.add(new nxb(eqaVarArr[i3].h, TLObject.FLAG_14, new Class[]{gna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i6));
            arrayList.add(new nxb(eqaVarArr[i3].h, TLObject.FLAG_13, new Class[]{pra.class}, (Paint) null, (Drawable[]) null, mxbVar, i5));
            arrayList.add(new nxb(eqaVarArr[i3].h, TLObject.FLAG_14, new Class[]{pra.class}, (Paint) null, (Drawable[]) null, mxbVar, i6));
            arrayList.add(new nxb(eqaVarArr[i3].h, 0, new Class[]{cz2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (mxb) null, nwb.Ai));
            arrayList.add(new nxb(eqaVarArr[i3].h, TLObject.FLAG_13, new Class[]{cz2.class}, (Paint) null, (Drawable[]) null, mxbVar, i5));
            arrayList.add(new nxb(eqaVarArr[i3].h, TLObject.FLAG_14, new Class[]{cz2.class}, (Paint) null, (Drawable[]) null, mxbVar, i6));
            arrayList.add(new nxb(eqaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (mxb) null, nwb.b7));
            arrayList.add(new nxb(eqaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G6));
            arrayList.add(new nxb(eqaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.y6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(iqa iqaVar, e eVar, long j, int i) {
        String p = j > 0 ? bkc.p(xi7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : we2.K(xi7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        j07.u(sb, xi7.s1(eVar.getCurrentAccount()).P2, "/", p, "/a/");
        sb.append(i);
        iqaVar.Y(R.drawable.media_share, new zt9(this, sb.toString(), eVar, (byte) 20), kh6.M0(2131744378, null), false, true);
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

    public final void h1(mf9 mf9Var) {
        if (mf9Var instanceof era) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (mf9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        tqa tqaVar = this.Q;
        if (mf9Var == tqaVar) {
            tqaVar.r = null;
        }
    }

    public final void i(iqa iqaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = iqaVar.Y(R.drawable.msg_zoomin, new Runnable(this) { // from class: sna
            public final /* synthetic */ kra b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                kra kraVar = this.b;
                switch (b2) {
                    case 0:
                        kraVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        kraVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, kh6.M0(2131748385, null), false, false);
        final byte b2 = 1;
        viewArr[1] = iqaVar.Y(R.drawable.msg_zoomout, new Runnable(this) { // from class: sna
            public final /* synthetic */ kra b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                kra kraVar = this.b;
                switch (b22) {
                    case 0:
                        kraVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        kraVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, kh6.M0(2131748384, null), false, false);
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
        goa goaVar = this.b0;
        if (goaVar != null && goaVar.h()) {
            return goaVar.g();
        }
        koa koaVar = this.c0;
        if (koaVar == null || !koaVar.f) {
            return false;
        }
        if (koaVar.a()) {
            return true;
        }
        hra reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.N1) == null || arrayList.equals(reorderingAlbumAdapter.O())) ? false : true;
    }

    public final void i1() {
        int i;
        int i2 = 0;
        while (true) {
            eqa[] eqaVarArr = this.n0;
            if (i2 >= eqaVarArr.length) {
                return;
            }
            ooa ooaVar = eqaVarArr[i2].h;
            if (ooaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < ooaVar.getChildCount(); i5++) {
                    View childAt = ooaVar.getChildAt(i5);
                    if (childAt instanceof ora) {
                        ora oraVar = (ora) childAt;
                        int messageId = oraVar.getMessageId();
                        i4 = oraVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof dna) {
                        dna dnaVar = (dna) childAt;
                        int f1 = dnaVar.getMessage().f1();
                        i4 = dnaVar.getTop();
                        i3 = f1;
                    }
                    if (childAt instanceof yma) {
                        yma ymaVar = (yma) childAt;
                        i3 = ymaVar.getMessage().f1();
                        i4 = ymaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = eqaVarArr[i2].F;
                    int i7 = -1;
                    if (m0(i6)) {
                        hra A1 = A1(i6);
                        if (A1 != null && A1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= A1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((pa7) A1.s.i.get(i8)).f1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        zqa[] zqaVarArr = this.w1;
                        if (i6 < zqaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= zqaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((pa7) zqaVarArr[i6].a.get(i9)).f1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = zqaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((ra6) ooaVar.getLayoutManager()).g1(i, (-eqaVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            eqa eqaVar = eqaVarArr[i2];
                            eqaVar.r.g1(i, (-eqaVar.h.getPaddingTop()) + i4);
                        }
                    }
                }
            }
            i2++;
        }
    }

    public final void j(ooa ooaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = ooaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ooaVar.getChildAt(i2);
            if (childAt instanceof bo4) {
                view = childAt;
            }
        }
        if (view != null) {
            ooaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new lpa(this, ooaVar, sparseBooleanArray, (bo4) view, i));
    }

    public final void j0() {
        bm.r(this.P0);
        pm1 pm1Var = this.N0;
        if (pm1Var.getTag() == null) {
            return;
        }
        pm1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(pm1Var, (Property<pm1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(pm1Var, (Property<pm1, Float>) View.TRANSLATION_Y, (-bm.M(48.0f)) + this.R0));
        this.O0.setInterpolator(t63.g);
        this.O0.addListener(new jpa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        gpa gpaVar;
        if (this.R1 || (gpaVar = this.L0) == null) {
            return;
        }
        gpaVar.g(null, i, gpaVar.Q.get(i));
    }

    @Override // uh3
    public final void k(yh3 yh3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(yh3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        zkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = yh3Var.getDialogId();
        zeb a = zeb.a((hf9) yh3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? bm.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    public final void k1(float f, int i) {
        gpa gpaVar = this.L0;
        if (gpaVar != null) {
            gpaVar.i(f, x0(i) ? 8 : i);
        }
        koa koaVar = this.c0;
        if (koaVar != null) {
            lrc lrcVar = koaVar.b;
            if (x0(i)) {
                lrcVar.g(f, x1(i));
            } else if (i == 8) {
                lrcVar.g(f, 0);
            }
        }
    }

    @Override // uh3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof ek5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            eqa[] eqaVarArr = this.n0;
            if (i >= eqaVarArr.length) {
                if (this.G == 0) {
                    wpa wpaVar = this.d0;
                    wpaVar.d = chatFull;
                    wpaVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < eqaVarArr.length; i2++) {
                    eqa eqaVar = eqaVarArr[i2];
                    if (eqaVar.F == 7 && eqaVar.h.getAdapter() != null) {
                        bm.s2(eqaVarArr[i2].h);
                    }
                }
                return;
            }
            eqa eqaVar2 = eqaVarArr[i];
            if (eqaVar2.F == 7 && eqaVar2.h.getAdapter() != null && eqaVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void m(boolean z) {
        la9 la9Var = this.v0;
        if (la9Var == null || this.b2 == z) {
            return;
        }
        this.b2 = z;
        if (z || la9Var.getAnimatedDrawable().b0 >= 20) {
            la9Var.getAnimatedDrawable().L(this.b2 ? 50 : 100);
        } else {
            la9Var.getAnimatedDrawable().L(0);
        }
        la9Var.getAnimatedDrawable().start();
    }

    public final void m1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        goa goaVar = this.b0;
        if (goaVar != null) {
            if (goaVar.N != i2 || goaVar.O != i3) {
                goaVar.N = i2;
                goaVar.O = i3;
                goaVar.setClipChildren(i2 == 0 && i3 == 0);
                goaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                goaVar.q();
            }
            K1();
        }
        for (eqa eqaVar : this.n0) {
            if (eqaVar != null) {
                eqaVar.setClipChildren(false);
                M1(eqaVar);
                setPageOverscan(eqaVar.h);
                setPageOverscan(eqaVar.n);
                int paddingTop = eqaVar.h.getPaddingTop();
                ooa ooaVar = eqaVar.h;
                int paddingLeft = ooaVar.getPaddingLeft();
                ooa ooaVar2 = eqaVar.h;
                int V = V(eqaVar.F);
                ooaVar2.i3 = V;
                int paddingRight = eqaVar.h.getPaddingRight();
                ooa ooaVar3 = eqaVar.h;
                int U = U(w0());
                ooaVar3.j3 = U;
                ooaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - eqaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(eqaVar.h, new nna(eqaVar, paddingTop2, b));
                }
                eqaVar.w.setPadding(0, i, 0, i4);
                rpa rpaVar = this.W;
                if (rpaVar != null && rpaVar.getParent() == eqaVar) {
                    o1(bm.M(56.0f) + i, rpaVar);
                }
                foa foaVar = this.a0;
                if (foaVar != null && foaVar.getParent() == eqaVar) {
                    o1(i, foaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        eqa R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.G0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            dqa dqaVar = R.n;
            if (m0) {
                dqaVar.setAdapter(B1(this.s1));
            } else {
                dqaVar.setAdapter(this.L);
            }
            dqa dqaVar2 = R.n;
            int paddingLeft = dqaVar2.getPaddingLeft();
            dqa dqaVar3 = R.n;
            int V = V(R.F);
            dqaVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            dqa dqaVar4 = R.n;
            int U = U(w0());
            dqaVar4.j3 = U;
            dqaVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.c0();
            int i3 = 0;
            while (true) {
                eqa[] eqaVarArr = this.n0;
                if (i3 >= eqaVarArr.length) {
                    break;
                }
                eqa eqaVar = eqaVarArr[i3];
                if (eqaVar != null && ((i2 = eqaVar.F) == 0 || m0(i2))) {
                    bm.Y3(eqaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new fpa(this, R, b));
            ofFloat.addListener(new ux0(this, m0(R.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(t63.f);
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
        xta xtaVar = this.I;
        if (xtaVar != null) {
            xtaVar.Z(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        return j > 0 && (X1 = xi7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            eqa[] eqaVarArr = this.n0;
            if (i >= eqaVarArr.length) {
                return;
            }
            ooa ooaVar = eqaVarArr[i].h;
            if (ooaVar != null) {
                ooaVar.getViewTreeObserver().addOnPreDrawListener(new mpa(this, i, b));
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
        kra kraVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        ypa ypaVar = this.G1;
        int height = ypaVar.d() != null ? ypaVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt == null || childAt.getVisibility() == 8) {
                kraVar = this;
                i3 = i;
            } else if (childAt instanceof eqa) {
                kraVar = this;
                i3 = i;
                kraVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                ooa ooaVar = ((eqa) childAt).h;
                ooaVar.setPadding(0, ooaVar.g3, 0, ooaVar.h3);
            } else {
                kraVar = this;
                i3 = i;
                i4 = i2;
                kraVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = kraVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = kraVar;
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
                    yl5 yl5Var = this.H1;
                    if (yl5Var != null) {
                        yl5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= bm.M(90.0f) + this.i2) {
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
                    eqa[] eqaVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!f1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            eqaVarArr[0].setTranslationX(0.0f);
                            eqaVarArr[1].setTranslationX(this.k1 ? eqaVarArr[0].getMeasuredWidth() : -eqaVarArr[0].getMeasuredWidth());
                            k1(0.0f, eqaVarArr[1].F);
                            X0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= bm.c1(true, 0.3f) && Math.abs(x) > abs) {
                            f1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        eqaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            eqaVarArr[1].setTranslationX(eqaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            eqaVarArr[1].setTranslationX(x - eqaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / eqaVarArr[0].getMeasuredWidth();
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
                        k1(abs2, eqaVarArr[1].F);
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
        o1((bm.M(6.666f) + i) - B2, this.S0);
        int i3 = i + i2;
        o1(i3, this.L0);
        o1(i3, this.E0);
        o1(bm.M(52.0f) + i + i2, this.N0);
        o1(bm.M(4.0f) + i + i2, this.M0);
        o1(bm.M(48.0f) + i + i2, this.c0);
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
        return we2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
    }

    public void p1(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            U0();
            xta xtaVar = this.I;
            if (xtaVar != null) {
                if (z) {
                    R1();
                    xtaVar.g0();
                } else {
                    xtaVar.L();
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
            this.T1.addListener(new h9a((byte) 2, this, z));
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
            TLRPC.User X1 = xi7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            eqa[] eqaVarArr = this.n0;
            if (i >= eqaVarArr.length) {
                return false;
            }
            eqa eqaVar = eqaVarArr[i];
            if (eqaVar != null) {
                ooa ooaVar = eqaVar.h;
                if (ooaVar != null && ooaVar.e0()) {
                    return true;
                }
                dqa dqaVar = eqaVarArr[i].n;
                if (dqaVar != null && dqaVar.e0()) {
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
        eqa R;
        kqa kqaVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && m0(i) && Y(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        zqa[] zqaVarArr = this.w1;
        if (z && (R = R(0)) != null) {
            ArrayList arrayList = zqaVarArr[0].e;
            int K0 = R.x.K0();
            if (K0 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        kqaVar = null;
                        break;
                    } else {
                        if (K0 <= ((kqa) arrayList.get(i3)).b) {
                            kqaVar = (kqa) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
                if (kqaVar == null) {
                    kqaVar = (kqa) k10.g(1, arrayList);
                }
                if (kqaVar != null) {
                    i2 = kqaVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    v91 v91Var = new v91(zqaVarArr[0].q, i2, bundle);
                    v91Var.N = new n19(this, (byte) 12);
                    this.y1.presentFragment(v91Var);
                }
            }
        }
        i2 = 0;
        if (i != 9) {
        }
        v91 v91Var2 = new v91(zqaVarArr[0].q, i2, bundle);
        v91Var2.N = new n19(this, (byte) 12);
        this.y1.presentFragment(v91Var2);
    }

    public boolean s() {
        return !(this instanceof ek5);
    }

    public final boolean s0() {
        goa goaVar = this.b0;
        if (goaVar != null && goaVar.h()) {
            return true;
        }
        koa koaVar = this.c0;
        return koaVar != null && koaVar.f;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        koa koaVar = this.c0;
        if (x1 != i) {
            if (koaVar != null) {
                koaVar.b.e(i, koaVar.d.i(i));
                return;
            }
            return;
        }
        koaVar.setReorderingAlbums(true);
        jra y1 = y1(i);
        ira iraVar = y1.c;
        eqa R = R(y1.a);
        if (R == null) {
            return;
        }
        ooa ooaVar = R.h;
        for (int i2 = 0; i2 < ooaVar.getChildCount(); i2++) {
            View childAt = ooaVar.getChildAt(i2);
            if (childAt instanceof ora) {
                ((ora) childAt).l(true, true);
            }
        }
        if (iraVar != null) {
            if (!iraVar.y) {
                iraVar.y = true;
            }
            this.N1 = iraVar.O();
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
                    zqa[] zqaVarArr = this.w1;
                    if (i >= zqaVarArr.length) {
                        break;
                    }
                    if (zqaVarArr[i].b[1].size() == 0) {
                        zqa zqaVar = zqaVarArr[i];
                        zqaVar.j[1] = this.g1.migrated_from_max_id;
                        zqaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        gpa gpaVar = this.L0;
        if (gpaVar != null) {
            gpaVar.setInitialTabId(n0() ? 9 : 8);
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

    public void setForwardRestrictedHint(yl5 yl5Var) {
        this.H1 = yl5Var;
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
            eqa[] eqaVarArr = this.n0;
            if (i5 >= eqaVarArr.length) {
                break;
            }
            eqaVarArr[i5].setTranslationY(this.Q1);
            i5++;
        }
        em3 em3Var = this.S0;
        if (em3Var == null) {
            cpa cpaVar = this.U0;
            if (cpaVar != null) {
                cpaVar.setTranslationY(bm.M(48.0f) + i2);
            }
        } else if (em3Var != null) {
            em3Var.setTranslationY(this.Q1);
        }
        this.R0 = i2;
        pm1 pm1Var = this.N0;
        pm1Var.setTranslationY((pm1Var.getTag() == null ? -bm.M(48.0f) : 0) + this.R0);
    }

    public void setPagesBackground(jqa jqaVar) {
        this.e2 = jqaVar;
        for (eqa eqaVar : this.n0) {
            if (eqaVar != null) {
                M1(eqaVar);
                eqaVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(y35 y35Var) {
        this.m2 = y35Var;
        goa goaVar = this.b0;
        if (goaVar != null) {
            goaVar.setGlassEngine(y35Var);
        }
        for (eqa eqaVar : this.n0) {
            if (eqaVar != null) {
                eqaVar.h.setCaptureSectionsDecoratorAllowed(true);
                y35Var.b(eqaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            eqa[] eqaVarArr = this.n0;
            if (eqaVarArr != null) {
                for (eqa eqaVar : eqaVarArr) {
                    if (eqaVar != null) {
                        ooa ooaVar = eqaVar.h;
                        int paddingLeft = ooaVar.getPaddingLeft();
                        ooa ooaVar2 = eqaVar.h;
                        int i2 = ooaVar2.g3;
                        int paddingRight = ooaVar2.getPaddingRight();
                        ooa ooaVar3 = eqaVar.h;
                        int U = U(w0());
                        ooaVar3.j3 = U;
                        ooaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
            eqa[] eqaVarArr = this.n0;
            if (i >= eqaVarArr.length) {
                return;
            }
            I1(eqaVarArr[i], true);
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
            eqa[] eqaVarArr = this.n0;
            if (i2 >= eqaVarArr.length) {
                break;
            }
            apa apaVar = eqaVarArr[i2].w;
            int measuredHeight = getMeasuredHeight();
            eqa eqaVar = eqaVarArr[i2];
            apa apaVar2 = eqaVar.w;
            int i3 = eqaVar.F;
            boolean z = i3 == 8 || x0(i3);
            int M2 = bm.M(12.0f) + bm.M(48.0f) + this.i2 + (z ? bm.M(42.0f) : 0);
            if (apaVar2.a.getMeasuredHeight() > 0) {
                M = apaVar2.a.getMeasuredHeight();
            } else {
                M = bm.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, bm.M(30.0f) + (((M2 << 1) + M) - (apaVar2.getPaddingTop() - apaVar2.getPaddingBottom()))))) / 2.0f;
            apaVar.setTranslationY(f);
            eqaVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        foa foaVar = this.a0;
        if (foaVar != null) {
            foaVar.setVisibleHeight(i);
        }
        goa goaVar = this.b0;
        if (goaVar != null) {
            goaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        eqa eqaVar;
        eqa[] eqaVarArr = this.n0;
        if (eqaVarArr != null && (eqaVar = eqaVarArr[0]) != null) {
            boolean m0 = m0(eqaVar.F);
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
        eqa[] eqaVarArr;
        eqa eqaVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            eqaVarArr = this.n0;
            if (i >= eqaVarArr.length) {
                eqaVar = null;
                break;
            }
            int i2 = eqaVarArr[i].F;
            if (i2 == 0 || m0(i2)) {
                break;
            } else {
                i++;
            }
        }
        eqaVar = eqaVarArr[i];
        if (eqaVar != null) {
            int i3 = eqaVar.F;
            this.s1 = i3;
            boolean m0 = m0(i3);
            int[] iArr = this.p1;
            int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
            this.t1 = T;
            if (T != iArr[m0 ? 1 : 0]) {
                if (this.n1 && m0(this.s1)) {
                    return;
                }
                eqaVar.n.setVisibility(0);
                boolean m02 = m0(this.s1);
                dqa dqaVar = eqaVar.n;
                if (m02) {
                    dqaVar.setAdapter(B1(this.s1));
                } else {
                    dqaVar.setAdapter(this.L);
                }
                dqa dqaVar2 = eqaVar.n;
                dqaVar2.setPadding(dqaVar2.getPaddingLeft(), V(this.s1), eqaVar.n.getPaddingRight(), U(w0()));
                eqaVar.r.x1(T);
                eqaVar.n.c0();
                eqaVar.r.O = new epa(this, eqaVar, objArr == true ? 1 : 0);
                bm.Y3(eqaVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (eqa eqaVar2 : eqaVarArr) {
                    if (eqaVar2.F == this.s1) {
                        eqaVar2.r.g1(this.s, this.w - eqaVar2.n.getPaddingTop());
                    }
                }
            }
        }
    }

    public final boolean u() {
        eqa eqaVar;
        eqa[] eqaVarArr = this.n0;
        if (eqaVarArr != null && (eqaVar = eqaVarArr[0]) != null && (!this.n1 || !m0(eqaVar.F))) {
            boolean m0 = m0(eqaVarArr[0].F);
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
            eqa[] eqaVarArr = this.n0;
            if (i >= eqaVarArr.length) {
                return;
            }
            int childCount = eqaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = eqaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof cz2) {
                    ImageReceiver photoImage = ((cz2) childAt).getPhotoImage();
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

    @Override // fwb
    public final void updateColors() {
        try {
            this.J1.a(e0(nwb.d6));
            oe0 oe0Var = this.G0;
            if (oe0Var != null) {
                oe0Var.a(e0(nwb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(nwb.y8));
            }
            G1();
            invalidate();
            for (eqa eqaVar : this.n0) {
                if (eqaVar != null && eqaVar.M) {
                    eqaVar.invalidate();
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        jra y1 = y1(x1(getClosestTab()));
        ira iraVar = y1.c;
        if (iraVar != null && iraVar.s != null) {
            ArrayList O = iraVar.O();
            ArrayList arrayList = this.N1;
            boolean z3 = (arrayList == null || arrayList.equals(O)) ? false : true;
            if (z) {
                if (this.N1 == null || z3) {
                    iraVar.s.C(O, true);
                }
            } else if (z3) {
                iraVar.s.C(this.N1, false);
                iraVar.f();
            }
        }
        this.N1 = null;
        koa koaVar = this.c0;
        if (z) {
            koaVar.setReorderingAlbums(false);
        } else {
            koaVar.d(false, false);
        }
        eqa R = R(y1.a);
        if (R != null) {
            ooa ooaVar = R.h;
            for (int i = 0; i < ooaVar.getChildCount(); i++) {
                View childAt = ooaVar.getChildAt(i);
                if (childAt instanceof ora) {
                    ((ora) childAt).l(false, true);
                }
            }
        }
        if (iraVar == null || !iraVar.y) {
            return;
        }
        iraVar.y = false;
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
                eqa[] eqaVarArr = this.n0;
                float x = eqaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) eqaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new y8a(this, (byte) 9));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z3) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(eqaVarArr[0], (Property<eqa, Float>) property, 0.0f), ObjectAnimator.ofFloat(eqaVarArr[1], (Property<eqa, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(eqaVarArr[0], (Property<eqa, Float>) property, 0.0f), ObjectAnimator.ofFloat(eqaVarArr[1], (Property<eqa, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = eqaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z4) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(eqaVarArr[0], (Property<eqa, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(eqaVarArr[1], (Property<eqa, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(eqaVarArr[0], (Property<eqa, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(eqaVarArr[1], (Property<eqa, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(z2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(dv7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new jpa(this, b));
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
        foa foaVar;
        rpa rpaVar;
        goa goaVar;
        eqa[] eqaVarArr = this.n0;
        int length = eqaVarArr.length;
        for (int i = 0; i < length; i++) {
            eqa eqaVar = eqaVarArr[i];
            if (eqaVar != null && eqaVar.getVisibility() == 0) {
                if (eqaVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (prc.c(eqaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        eqaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (eqaVar.F == 14 && (goaVar = this.b0) != null && goaVar.getParent() == eqaVar) {
                    for (View view : goaVar.h.getViewPages()) {
                        if ((view instanceof k29) && view.getVisibility() == 0) {
                            za zaVar = ((k29) view).f;
                            dm0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    hf9 currentListView = (eqaVar.F == 12 && (rpaVar = this.W) != null && rpaVar.getParent() == eqaVar) ? rpaVar.a.A0 : (eqaVar.F == 13 && (foaVar = this.a0) != null && foaVar.getParent() == eqaVar) ? foaVar.getCurrentListView() : eqaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        dm0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        jra z1 = z1(i);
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
        kra kraVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        eqa R = R(0);
        if (R != null && R.getMeasuredHeight() > 0 && R.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(R.getMeasuredWidth(), R.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                mf4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                R.h.draw(new Canvas(bitmap2));
                View view = new View(R.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                R.addView(view);
                kraVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new k22(kraVar, view, R, bitmap2, (byte) 5)).start();
                R.h.setAlpha(0.0f);
                R.h.animate().alpha(1.0f).setUpdateListener(new y8a(R, (byte) 10)).setDuration(200L).start();
                cra craVar = kraVar.x1;
                int[] iArr = craVar.c;
                arrayList = craVar.n[0].a;
                zqa[] zqaVarArr = kraVar.w1;
                zqa zqaVar = zqaVarArr[0];
                int[] iArr2 = zqaVar.f;
                iArr2[1] = 0;
                b = zqaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                zqaVar.h = false;
                long j = kraVar.m1;
                kraVar.z0(0, !gi3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                kraVar.K0(false);
                kraVar.G1.W();
                boolean B = gi3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    pa7 pa7Var = (pa7) arrayList.get(i);
                    zqa zqaVar2 = zqaVarArr[0];
                    byte b2 = zqaVar2.q;
                    if (b2 == 0) {
                        zqaVar2.a(pa7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (pa7.S3(pa7Var.k)) {
                            zqaVarArr[0].a(pa7Var, 0, false, B);
                        }
                    } else if (!pa7.S3(pa7Var.k)) {
                        zqaVarArr[0].a(pa7Var, 0, false, B);
                    }
                }
            }
        }
        kraVar = this;
        cra craVar2 = kraVar.x1;
        int[] iArr3 = craVar2.c;
        arrayList = craVar2.n[0].a;
        zqa[] zqaVarArr2 = kraVar.w1;
        zqa zqaVar3 = zqaVarArr2[0];
        int[] iArr22 = zqaVar3.f;
        iArr22[1] = 0;
        b = zqaVar3.q;
        if (b != 0) {
        }
        zqaVar3.h = false;
        long j2 = kraVar.m1;
        kraVar.z0(0, !gi3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        kraVar.K0(false);
        kraVar.G1.W();
        boolean B3 = gi3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final boolean y0() {
        if (q() && ((getClosestTab() == 8 || getClosestTab() == 13 || x0(getClosestTab())) && this.F1)) {
            return false;
        }
        goa goaVar = this.b0;
        if (goaVar != null && goaVar.h()) {
            return false;
        }
        koa koaVar = this.c0;
        return ((koaVar != null && koaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final jra y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        jra jraVar = (jra) hashMap.get(valueOf);
        if (jraVar != null) {
            return jraVar;
        }
        jra jraVar2 = new jra(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), jraVar2);
        this.s2.put(Integer.valueOf(jraVar2.a), Integer.valueOf(i));
        return jraVar2;
    }

    public final void z() {
        gpa gpaVar = this.L0;
        if (gpaVar.d(gpaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = gpaVar.getFirstTabId();
        gpaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        E1(false);
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        zqa[] zqaVarArr = this.w1;
        zqaVarArr[i].a.clear();
        zqaVarArr[i].b[0].clear();
        zqaVarArr[i].b[1].clear();
        zqa zqaVar = zqaVarArr[i];
        zqaVar.j[0] = i2;
        zqaVar.i[0] = false;
        zqaVar.l = false;
        zqaVar.m = i3;
        zqaVar.n = (zqaVar.e() - i3) - 1;
        zqa zqaVar2 = zqaVarArr[i];
        if (zqaVar2.n < 0) {
            zqaVar2.n = 0;
        }
        zqaVar2.k = i2;
        zqaVar2.o = true;
        zqaVar2.g = false;
        zqaVar2.p++;
        eqa R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            eqa[] eqaVarArr = this.n0;
            if (i4 >= eqaVarArr.length) {
                return;
            }
            eqa eqaVar = eqaVarArr[i4];
            if (eqaVar.F == i) {
                eqaVar.x.g1(Math.min(zqaVarArr[i].e() - 1, zqaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final jra z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (jra) this.r2.get(num);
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

    @Override // uh3
    public final void o(yh3 yh3Var) {
    }

    @Override // uh3
    public final void r() {
    }

    @Override // uh3
    public final void v(yh3 yh3Var) {
    }

    @Override // uh3
    public final void w(yh3 yh3Var) {
    }
}
