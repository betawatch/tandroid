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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class qsa extends FrameLayout implements vxb, nv7, gi3, xf9 {
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final qo4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final pe0 G0;
    public final era G1;
    public final a H;
    public final ArrayList H0;
    public um5 H1;
    public final bva I;
    public final ArrayList I0;
    public final yxb I1;
    public final iva J;
    public final ArrayList J0;
    public final i55 J1;
    public final vqa K;
    public final ArrayList K0;
    public final o9d K1;
    public final ksa L;
    public final lqa L0;
    public boolean L1;
    public final esa M;
    public final iqa M0;
    public final qo M1;
    public final dsa N;
    public final lm1 N0;
    public ArrayList N1;
    public final dsa O;
    public AnimatorSet O0;
    public iy8 O1;
    public final dsa P;
    public final ooa P0;
    public final eva P1;
    public final zra Q;
    public final ArrayList Q0;
    public int Q1;
    public final fra R;
    public float R0;
    public boolean R1;
    public final dra S;
    public final rm3 S0;
    public int S1;
    public final bra T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final bsa U;
    public final hqa U0;
    public final SparseArray U1;
    public final csa V;
    public final int V0;
    public long V1;
    public final wqa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final sqa Y1;
    public xd9 Z0;
    public ufb Z1;
    public boolean a;
    public final kpa a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final lpa b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final ppa c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final cra d0;
    public int d1;
    public int d2;
    public int e;
    public final y06 e0;
    public boolean e1;
    public pra e2;
    public int f;
    public final yqa f0;
    public long f1;
    public tm0 f2;
    public final nsa g0;
    public TLRPC.ChatFull g1;
    public qz8 g2;
    public float h;
    public final jpa h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final nsa i0;
    public AnimatorSet i1;
    public int i2;
    public final lra j0;
    public boolean j1;
    public int j2;
    public final lra k0;
    public boolean k1;
    public int k2;
    public final lra l0;
    public boolean l1;
    public int l2;
    public final ira m0;
    public final long m1;
    public l45 m2;
    public float n;
    public final kra[] n0;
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
    public final vpa u1;
    public int u2;
    public final gb9 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final fsa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final isa x1;
    public int x2;
    public final Rect y;
    public final t7 y0;
    public final e y1;
    public final t7 z0;
    public int z1;
    public static final int[] y2 = {0, 1, 2, 4};
    public static final ui3 z2 = new ui3((byte) 3);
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
    /* JADX WARN: Removed duplicated region for block: B:190:0x0bf2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0c15  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0da7  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0d97  */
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
    public qsa(Context context, long j, isa isaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, era eraVar, int i4, yxb yxbVar, tm0 tm0Var) {
        super(context);
        int i5;
        TLRPC.ProfileTab profileTab;
        long j2;
        int i6;
        fsa[] fsaVarArr;
        int i7;
        iqa iqaVar;
        int i8;
        int i9;
        bsa bsaVar;
        float f;
        float f2;
        yxb yxbVar2;
        iva ivaVar;
        t7 t7Var;
        boolean o0;
        bva bvaVar;
        yxb yxbVar3;
        tm0 tm0Var2;
        int i10;
        int i11;
        int i12;
        kra[] kraVarArr;
        View view;
        ?? r9;
        qsa qsaVar;
        ppa ppaVar;
        boolean z;
        int i13;
        int i14;
        rpa rpaVar;
        kra kraVar;
        rpa rpaVar2;
        t7 a;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        TL_bots.BotInfo botInfo;
        qsa qsaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        qsaVar2.y = new Rect();
        qsaVar2.n0 = new kra[2];
        qsaVar2.H0 = new ArrayList(10);
        qsaVar2.I0 = new ArrayList(10);
        qsaVar2.J0 = new ArrayList(10);
        qsaVar2.K0 = new ArrayList(10);
        qsaVar2.P0 = new ooa(qsaVar2, (byte) 0);
        qsaVar2.Q0 = new ArrayList();
        qsaVar2.W0 = new Paint();
        qsaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        qsaVar2.n1 = false;
        qsaVar2.o1 = false;
        qsaVar2.p1 = new int[]{3, 3};
        qsaVar2.u1 = new vpa(qsaVar2);
        qsaVar2.v1 = -5.0f;
        qsaVar2.w1 = new fsa[9];
        qsaVar2.M1 = new qo((byte) 0);
        qsaVar2.U1 = new SparseArray();
        qsaVar2.X1 = -1;
        qsaVar2.Y1 = new sqa(qsaVar2);
        qsaVar2.a2 = 0.0f;
        qsaVar2.l2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        qsaVar2.o2 = new RectF();
        qsaVar2.q2 = -1;
        qsaVar2.r2 = new HashMap();
        qsaVar2.s2 = new HashMap();
        qsaVar2.v2 = true;
        i55 i55Var = new i55();
        qsaVar2.J1 = i55Var;
        i55Var.a(qsaVar2.e0(cyb.X5));
        tm0 tm0Var3 = tm0Var == null ? new tm0(i55Var, i55Var, i55Var) : tm0Var;
        qsaVar2.F = i4;
        qsaVar2.I1 = yxbVar;
        qo4 qo4Var = new qo4(context, yxbVar);
        qsaVar2.E = qo4Var;
        qo4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        qsaVar2.x1 = isaVar;
        qsaVar2.G1 = eraVar;
        int[] iArr = isaVar.c;
        long j3 = isaVar.s;
        qsaVar2.G = j3;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j3 == 0 ? i : 0, iArr[7], iArr[8]};
        qsaVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            if (chatFull2 == null) {
                i5 = 1;
                profileTab = null;
                if (i2 != 14 || i2 == 10 || i2 == 11 || i2 == 6) {
                    qsaVar2.b1 = i2;
                } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    qsaVar2.b1 = 13;
                } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                    qsaVar2.b1 = 8;
                } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || qsaVar2.w0()))) {
                    qsaVar2.b1 = 8;
                } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
                    if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                        int i20 = iArr2[i5];
                        i15 = -1;
                        if (i20 == -1 || i20 > 0) {
                            qsaVar2.b1 = i5;
                        }
                    } else {
                        i15 = -1;
                    }
                    if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i19 = iArr2[5]) == i15 || i19 > 0)) {
                        qsaVar2.b1 = 5;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i18 = iArr2[3]) == i15 || i18 > 0)) {
                        qsaVar2.b1 = 3;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i17 = iArr2[4]) == i15 || i17 > 0)) {
                        qsaVar2.b1 = 4;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i16 = iArr2[2]) == i15 || i16 > 0)) {
                        qsaVar2.b1 = 2;
                    } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || qsaVar2.w0())) {
                        qsaVar2.b1 = qsaVar2.getInitialTab();
                    } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                        int i21 = -1;
                        if (i2 == -1 || j3 != 0) {
                            int i22 = 0;
                            while (true) {
                                int[] iArr3 = qsaVar2.a1;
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
                            qsaVar2.b1 = i22;
                        } else {
                            qsaVar2.b1 = i2;
                        }
                    } else {
                        qsaVar2.b1 = 14;
                    }
                } else {
                    qsaVar2.b1 = 14;
                }
                qsaVar2.X0(i2);
                qsaVar2.g1 = chatFull2;
                qsaVar2.h1 = userFull;
                if (chatFull2 != null) {
                    qsaVar2.f1 = -chatFull2.migrated_from_chat_id;
                }
                j2 = j;
                qsaVar2.m1 = j2;
                i6 = 0;
                while (true) {
                    fsaVarArr = qsaVar2.w1;
                    if (i6 < fsaVarArr.length) {
                        break;
                    }
                    fsaVarArr[i6] = new fsa();
                    qsaVar2.w1[i6].j[0] = si3.B(qsaVar2.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
                    qsaVar2.w1[i6].j[1] = Integer.MAX_VALUE;
                    qsaVar2.L(i6);
                    if (qsaVar2.f1 != 0 && qsaVar2.g1 != null && qsaVar2.w1[i6].b[1].size() == 0) {
                        fsa fsaVar = qsaVar2.w1[i6];
                        fsaVar.j[1] = qsaVar2.g1.migrated_from_max_id;
                        fsaVar.i[1] = false;
                    }
                    i6++;
                }
                qsaVar2.y1 = eVar;
                qsaVar2.H = eVar.getActionBar();
                qsaVar2.I = eVar.getSimpleActionBar();
                qsaVar2.p1[0] = qsaVar2.d1() > 0 ? goa.p1 : qsaVar2.d1();
                qsaVar2.p1[1] = qsaVar2.d1() > 0 ? goa.q1 : qsaVar2.d1();
                rv7 notificationCenter = eVar.getNotificationCenter();
                notificationCenter.getClass();
                o9d o9dVar = new o9d(notificationCenter, qsaVar2);
                o9dVar.b(rv7.X);
                o9dVar.b(rv7.v);
                o9dVar.b(1);
                o9dVar.b(rv7.J);
                o9dVar.b(rv7.h2);
                o9dVar.b(rv7.i2);
                o9dVar.b(rv7.j2);
                o9dVar.b(rv7.C5);
                o9dVar.b(rv7.A5);
                o9dVar.b(rv7.i3);
                o9dVar.b(rv7.j3);
                o9dVar.b(rv7.r);
                o9dVar.b(rv7.J3);
                o9dVar.b(rv7.a4);
                o9dVar.b(rv7.h1);
                qsaVar2.K1 = o9dVar;
                for (i7 = 0; i7 < 10; i7++) {
                    if (i2 == 4) {
                        gqa gqaVar = new gqa(qsaVar2, context, yxbVar);
                        gqaVar.U.b();
                        qsaVar2.J0.add(gqaVar);
                    }
                }
                qsaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
                qsaVar2.Y0 = false;
                qsaVar2.Z0 = null;
                iqaVar = qsaVar2.M0;
                if (iqaVar != null) {
                    iqaVar.g(false);
                }
                qsaVar2.X0 = false;
                Drawable drawable = context.getResources().getDrawable(R.drawable.photos_header_shadow);
                qsaVar2.B0 = drawable;
                ezb.x(qsaVar2, drawable, cyb.V6, yxbVar, PorterDuff.Mode.MULTIPLY);
                lqa lqaVar = qsaVar2.L0;
                int currentTabId = lqaVar == null ? lqaVar.getCurrentTabId() : i2;
                lqa lqaVar2 = new lqa(qsaVar2, context, qsaVar2.I1);
                i8 = qsaVar2.b1;
                if (i8 != -1) {
                    lqaVar2.setInitialTabId(i8);
                    qsaVar2.b1 = -1;
                }
                lqaVar2.c0 = (short) 320;
                int i24 = cyb.oi;
                int i25 = cyb.ni;
                lqaVar2.M = i24;
                lqaVar2.N = i25;
                lqaVar2.updateColors();
                lqaVar2.setUseMinimalWidth(true);
                lqaVar2.setDelegate(new nqa(qsaVar2));
                qsaVar2.L0 = lqaVar2;
                for (i9 = 1; i9 >= 0; i9--) {
                    qsaVar2.c1[i9].clear();
                }
                qsaVar2.d1 = 0;
                qsaVar2.Q0.clear();
                bsaVar = qsaVar2.U;
                if (bsaVar != null) {
                    bsaVar.x.clear();
                }
                if (qsaVar2 instanceof al5) {
                    bva bvaVar2 = qsaVar2.I;
                    if (bvaVar2 != null) {
                        hva D = bvaVar2.D();
                        a = D.a(0, R.drawable.outline_header_search);
                        if (!qsaVar2.n0() && !qsaVar2.u0()) {
                            iva a2 = D.a(0, R.drawable.ic_ab_other);
                            qsaVar2.J = a2;
                            a2.setContentDescription(hi6.L0(2131754834));
                            a2.Y(false, false);
                        }
                        f = 10.0f;
                    } else {
                        s6 x = qsaVar2.H.x();
                        x.addOnLayoutChangeListener(new mqa(qsaVar2));
                        f = 10.0f;
                        if (qsaVar2.m1 == qsaVar2.y1.getUserConfig().e() && (qsaVar2.y1 instanceof ws6) && qsaVar2.s()) {
                            qsaVar2.p0 = x.a(11, R.drawable.outline_header_search);
                        }
                        a = x.a(0, 0);
                    }
                    t7 K = a.M().K(new tqa(qsaVar2));
                    qsaVar2.q0 = K;
                    iqa iqaVar2 = qsaVar2.M0;
                    K.setSearchFieldHint(hi6.L0((iqaVar2 != null && iqaVar2.a() && qsaVar2.getSelectedTab() == 11) ? 2131745508 : 2131745476));
                    K.setContentDescription(hi6.M0(2131745476, "Search"));
                    if (qsaVar2.I != null) {
                        ((iva) K).Y(false, false);
                    } else {
                        K.setTranslationY(bm.M(f));
                        qsaVar2.setSearchItemVisibility(qsaVar2.w0() ? 8 : 4);
                    }
                } else {
                    f = 10.0f;
                }
                ImageView imageView = new ImageView(context);
                qsaVar2.u0 = imageView;
                imageView.setContentDescription(hi6.M0(2131754834, "AccDescrMoreOptions"));
                imageView.setTranslationY(bm.M(f));
                imageView.setVisibility(4);
                if (qsaVar2.I == null || qsaVar2.n0() || qsaVar2.u0()) {
                    f2 = 2.0f;
                    yxbVar2 = yxbVar;
                } else {
                    qsaVar2.H.addView(imageView, h3f.e(48, 56, 85));
                    gb9 gb9Var = new gb9(context);
                    qsaVar2.v0 = gb9Var;
                    gb9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    gb9Var.e(R.raw.options_to_search, 24, 24);
                    gb9Var.getAnimatedDrawable().G *= 2.0f;
                    gb9Var.getAnimatedDrawable().h = true;
                    f2 = 2.0f;
                    yxbVar2 = yxbVar;
                    ezb.s(gb9Var, cyb.s8, yxbVar2, PorterDuff.Mode.SRC_IN);
                    gb9Var.setVisibility(8);
                    qsaVar2.H.addView(gb9Var, h3f.e(48, 56, 85));
                }
                imageView.setOnClickListener(new poa(qsaVar2, (byte) 0));
                ivaVar = qsaVar2.J;
                if (ivaVar != null) {
                    ivaVar.setOnClickListener(new poa(qsaVar2, (byte) 1));
                }
                t7Var = qsaVar2.q0;
                if (t7Var != null && qsaVar2.I == null) {
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    int i26 = cyb.A6;
                    ezb.X(searchField, i26, yxbVar2);
                    ezb.D(searchField, cyb.Bj, yxbVar2);
                    ezb.v(searchField, i26, yxbVar2);
                }
                qsaVar2.A0 = (byte) 0;
                LinearLayout linearLayout = new LinearLayout(context);
                qsaVar2.E0 = linearLayout;
                linearLayout.setAlpha(0.0f);
                linearLayout.setClickable(true);
                linearLayout.setVisibility(4);
                ImageView imageView2 = new ImageView(context);
                qsaVar2.F0 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                pe0 pe0Var = new pe0(true);
                qsaVar2.G0 = pe0Var;
                imageView2.setImageDrawable(pe0Var);
                int i27 = cyb.s8;
                pe0Var.a(qsaVar2.e0(i27));
                int i28 = cyb.t8;
                ezb.R(imageView2, cyb.b0(qsaVar2.e0(i28), 1), null, ezb.M(i28), yxbVar2);
                imageView2.setContentDescription(hi6.M0(2131752000, "Close"));
                linearLayout.addView(imageView2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
                qsaVar2.Q0.add(imageView2);
                imageView2.setOnClickListener(new poa(qsaVar2, (byte) 2));
                NumberTextView numberTextView = new NumberTextView(context);
                qsaVar2.D0 = numberTextView;
                numberTextView.setTextSize(18);
                numberTextView.setTypeface(bm.o());
                numberTextView.setTextColor(qsaVar2.e0(i27));
                linearLayout.addView(numberTextView, h3f.m(1.0f, 0, -1, 18, 0, 0));
                qsaVar2.Q0.add(numberTextView);
                if (!si3.B(qsaVar2.m1)) {
                    if (!qsaVar2.w0()) {
                        qsaVar2.x0 = qsaVar2.G(context, rv7.m1, R.drawable.msg_message, hi6.L0(2131754873));
                        qsaVar2.w0 = qsaVar2.G(context, 100, R.drawable.msg_forward, hi6.L0(2131750541));
                    }
                    t7 G = qsaVar2.G(context, rv7.n1, R.drawable.msg_pin, hi6.L0(2131746887));
                    qsaVar2.y0 = G;
                    G.setVisibility(8);
                    t7 G2 = qsaVar2.G(context, rv7.o1, R.drawable.msg_unpin, hi6.L0(2131743402));
                    qsaVar2.z0 = G2;
                    G2.setVisibility(8);
                    qsaVar2.J1();
                }
                qsaVar2.o0 = qsaVar2.G(context, 101, R.drawable.msg_delete, hi6.M0(2131751557, "Delete"));
                qsaVar2.K = new vqa(qsaVar2, context);
                qsaVar2.L = new ksa(qsaVar2, context);
                qsaVar2.N = new dsa(qsaVar2, context, 1);
                qsaVar2.O = new dsa(qsaVar2, context, 2);
                qsaVar2.P = new dsa(qsaVar2, context, 4);
                qsaVar2.Q = new zra(qsaVar2, context, qsaVar2.y1.getCurrentAccount(), qsaVar2.y1.getResourceProvider());
                qsaVar2.R = new fra(qsaVar2, context);
                qsaVar2.j0 = new lra(qsaVar2, context, 1);
                qsaVar2.k0 = new lra(qsaVar2, context, 4);
                qsaVar2.l0 = new lra(qsaVar2, context, 3);
                qsaVar2.m0 = new ira(qsaVar2, context);
                qsaVar2.S = new dra(qsaVar2, context);
                qsaVar2.T = new bra(qsaVar2, context);
                qsaVar2.U = new bsa(qsaVar2, context);
                qsaVar2.V = new csa(qsaVar2, context);
                if (!qsaVar2.w0() && !qsaVar2.k0() && qsaVar2.G == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", qsaVar2.y1.getUserConfig().e());
                    bundle.putInt("chatMode", 3);
                    wqa wqaVar = new wqa(qsaVar2, context, qsaVar2.y1.getParentLayout(), bundle);
                    qsaVar2.W = wqaVar;
                    long j4 = qsaVar2.m1;
                    ow1 ow1Var = wqaVar.a;
                    ow1Var.s4 = j4;
                    ow1Var.sb = true;
                    wqaVar.setClipToOutline(true);
                    wqaVar.setOutlineProvider(new xqa());
                }
                cra craVar = new cra(qsaVar2, context);
                qsaVar2.d0 = craVar;
                if (qsaVar2.G == 0) {
                    craVar.e = arrayList;
                    craVar.d = currentTabId != 7 ? null : chatFull2;
                }
                qsaVar2.f0 = new yqa(qsaVar2, context);
                qsaVar2.e0 = new y06(new zqa(qsaVar2));
                qsaVar2.g0 = new nsa(qsaVar2, context, false);
                qsaVar2.h0 = new jpa(qsaVar2, context);
                qsaVar2.i0 = new nsa(qsaVar2, context, true);
                qsaVar2.M = new esa(qsaVar2, context);
                o0 = qsaVar2.o0();
                e eVar2 = qsaVar2.y1;
                if (!o0) {
                    qsaVar2.a0 = new kpa(qsaVar2, context, eVar2, qsaVar2.m1);
                } else if ((eVar2 instanceof ProfileActivity) && (bvaVar = qsaVar2.I) != null) {
                    eva C = bvaVar.C(1592593678, hi6.L0(2131745586), null, null);
                    qsaVar2.P1 = C;
                    C.a(true, false);
                    C.c(false, false);
                }
                if ((qsaVar2.y1 instanceof ProfileActivity) && qsaVar2.t0 == null && qsaVar2.P1 == null && qsaVar2.H != null) {
                    TextView textView = new TextView(context);
                    qsaVar2.t0 = textView;
                    textView.setText(hi6.L0(2131745586).toUpperCase());
                    textView.setTypeface(bm.o());
                    int i29 = cyb.xi;
                    ezb.X(textView, i29, yxbVar2);
                    textView.setTextSize(1, 15.0f);
                    textView.setGravity(17);
                    ezb.R(textView, cyb.b0(cyb.p1(0.15f, qsaVar2.e0(i29)), 3), null, ezb.K(0.15f, i29), yxbVar2);
                    textView.setPadding(bm.M(19.0f), 0, bm.M(19.0f), 0);
                    qsaVar2.H.addView(textView, h3f.e(-2, 56, 85));
                    textView.setOnClickListener(new poa(qsaVar2, (byte) 3));
                    textView.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setScaleX(0.4f);
                    textView.setScaleY(0.4f);
                }
                if (qsaVar2.y1 instanceof ProfileActivity) {
                    yxbVar3 = yxbVar2;
                    tm0Var2 = tm0Var3;
                } else {
                    e eVar3 = qsaVar2.y1;
                    yxb yxbVar4 = yxbVar2;
                    tm0 tm0Var4 = tm0Var3;
                    lpa lpaVar = new lpa(qsaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) qsaVar2.y1).a(), yxbVar4, tm0Var4);
                    yxbVar3 = yxbVar4;
                    qsaVar2.b0 = lpaVar;
                    tm0 tm0Var5 = qsaVar2.f2;
                    if (tm0Var5 != null) {
                        lpaVar.k(tm0Var5, qsaVar2.g2);
                    }
                    qsaVar2.K1();
                    qsaVar2.c0 = new ppa(qsaVar2, context, qsaVar2.getStoriesController().A(qsaVar2.m1, true), new opa(qsaVar2, context, eVar, yxbVar3), yxbVar3);
                    tm0Var2 = tm0Var4;
                }
                qsaVar2.setWillNotDraw(false);
                i10 = 0;
                i11 = -1;
                i12 = 0;
                while (true) {
                    kraVarArr = qsaVar2.n0;
                    if (i12 < kraVarArr.length) {
                        break;
                    }
                    if (i12 == 0 && (kraVar = kraVarArr[i12]) != null && (rpaVar2 = kraVar.x) != null) {
                        i11 = rpaVar2.K0();
                        if (i11 != qsaVar2.n0[i12].x.A() - 1) {
                            nf9 nf9Var = (nf9) qsaVar2.n0[i12].h.M(i11);
                            if (nf9Var != null) {
                                i10 = nf9Var.a.getTop();
                            } else {
                                i11 = -1;
                            }
                        } else {
                            i13 = i10;
                            i14 = -1;
                            qpa qpaVar = new qpa(qsaVar2, context);
                            qsaVar2.addView(qpaVar, h3f.d(-1, -1.0f, 51, 0.0f, qsaVar2.M0(), 0.0f, 0.0f));
                            if (i12 == 1) {
                                qpaVar.setTranslationX(bm.q.x);
                            }
                            qsaVar2.n0[i12] = qpaVar;
                            qpaVar.O = yxbVar3;
                            rpaVar = new rpa(qsaVar2, qpaVar);
                            qpaVar.x = rpaVar;
                            rpaVar.O = new spa(qsaVar2, qpaVar);
                            qsaVar2.n0[i12].d = new ve3();
                            qsaVar2.n0[i12].d.n(280L);
                            qsaVar2.n0[i12].d.o(f73.h);
                            kra kraVar2 = qsaVar2.n0[i12];
                            kraVar2.d.m = false;
                            kraVar2.h = new tpa(qsaVar2, context, yxbVar3, qpaVar, rpaVar);
                            qsaVar2.n0[i12].h.setFastScrollEnabled(1);
                            qsaVar2.n0[i12].h.setScrollingTouchSlop(1);
                            qsaVar2.n0[i12].h.setPinnedSectionOffsetY(-bm.M(f2));
                            qsaVar2.n0[i12].h.setPadding(0, bm.M(54.0f), 0, 0);
                            qsaVar2.n0[i12].h.setItemAnimator(null);
                            qsaVar2.n0[i12].h.setClipToPadding(false);
                            qsaVar2.n0[i12].h.setSectionsType(2);
                            qsaVar2.n0[i12].h.setLayoutManager(rpaVar);
                            kra kraVar3 = qsaVar2.n0[i12];
                            kraVar3.addView(kraVar3.h, h3f.c(-1.0f, -1));
                            qsaVar2.n0[i12].n = new jra(context);
                            kra kraVar4 = qsaVar2.n0[i12];
                            jra jraVar = kraVar4.n;
                            upa upaVar = new upa(qsaVar2);
                            kraVar4.r = upaVar;
                            jraVar.setLayoutManager(upaVar);
                            kra kraVar5 = qsaVar2.n0[i12];
                            kraVar5.addView(kraVar5.n, h3f.c(-1.0f, -1));
                            qsaVar2.n0[i12].n.setVisibility(8);
                            qsaVar2.n0[i12].n.i(new wpa(qpaVar));
                            qsaVar2.n0[i12].h.i(new xpa(qsaVar2, qpaVar));
                            yxbVar3 = yxbVar;
                            qsaVar2.n0[i12].h.setOnItemClickListener(new xp1(qsaVar2, qpaVar, context, j2, yxbVar3, (byte) 2));
                            qsaVar2.n0[i12].h.setOnScrollListener(new aqa(qsaVar2, qpaVar, rpaVar));
                            qsaVar2.n0[i12].h.setOnItemLongClickListener(new bqa(qsaVar2, qpaVar));
                            if (i12 == 0 && i14 != -1) {
                                rpaVar.g1(i14, i13);
                            }
                            kra kraVar6 = qsaVar2.n0[i12];
                            kraVar6.y = new cqa(context, kraVar6.h);
                            qsaVar2.n0[i12].y.setVisibility(8);
                            kra kraVar7 = qsaVar2.n0[i12];
                            kraVar7.h.J0(kraVar7.y, h3f.c(-1.0f, -1));
                            qsaVar2.n0[i12].s = new dqa(qsaVar2, context, yxbVar3, qpaVar);
                            dqa dqaVar = qsaVar2.n0[i12].s;
                            dqaVar.x = false;
                            dqaVar.setClipToOutline(true);
                            qsaVar2.n0[i12].s.setOutlineProvider(new eqa());
                            if (i12 == 0) {
                                qsaVar2.n0[i12].setVisibility(8);
                            }
                            kra kraVar8 = qsaVar2.n0[i12];
                            kraVar8.w = new fqa(qsaVar2, context, kraVar8.s, yxbVar3);
                            qsaVar2.n0[i12].w.d(8, false);
                            qsaVar2.n0[i12].w.setAnimateLayoutChange(true);
                            qsaVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(qsaVar2, (byte) 11));
                            kra kraVar9 = qsaVar2.n0[i12];
                            kraVar9.addView(kraVar9.w, h3f.c(-1.0f, -1));
                            qsaVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
                            qsaVar2.n0[i12].w.e(true, false);
                            qsaVar2.n0[i12].w.d.setText(hi6.M0(2131747813, "NoResult"));
                            qsaVar2.n0[i12].w.f.setVisibility(8);
                            qsaVar2.n0[i12].w.e.setText(hi6.L0(2131745447));
                            qsaVar2.n0[i12].w.f.setVisibility(8);
                            kra kraVar10 = qsaVar2.n0[i12];
                            kraVar10.w.addView(kraVar10.s, h3f.d(-1, -1.0f, rv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                            kra kraVar11 = qsaVar2.n0[i12];
                            kraVar11.h.setEmptyView(kraVar11.w);
                            qsaVar2.n0[i12].h.w1(0, true);
                            kra kraVar12 = qsaVar2.n0[i12];
                            kraVar12.E = new k27(kraVar12.h, kraVar12.x);
                            i12++;
                            j2 = j;
                            i10 = i13;
                            i11 = i14;
                        }
                    }
                    i13 = i10;
                    i14 = i11;
                    qpa qpaVar2 = new qpa(qsaVar2, context);
                    qsaVar2.addView(qpaVar2, h3f.d(-1, -1.0f, 51, 0.0f, qsaVar2.M0(), 0.0f, 0.0f));
                    if (i12 == 1) {
                    }
                    qsaVar2.n0[i12] = qpaVar2;
                    qpaVar2.O = yxbVar3;
                    rpaVar = new rpa(qsaVar2, qpaVar2);
                    qpaVar2.x = rpaVar;
                    rpaVar.O = new spa(qsaVar2, qpaVar2);
                    qsaVar2.n0[i12].d = new ve3();
                    qsaVar2.n0[i12].d.n(280L);
                    qsaVar2.n0[i12].d.o(f73.h);
                    kra kraVar22 = qsaVar2.n0[i12];
                    kraVar22.d.m = false;
                    kraVar22.h = new tpa(qsaVar2, context, yxbVar3, qpaVar2, rpaVar);
                    qsaVar2.n0[i12].h.setFastScrollEnabled(1);
                    qsaVar2.n0[i12].h.setScrollingTouchSlop(1);
                    qsaVar2.n0[i12].h.setPinnedSectionOffsetY(-bm.M(f2));
                    qsaVar2.n0[i12].h.setPadding(0, bm.M(54.0f), 0, 0);
                    qsaVar2.n0[i12].h.setItemAnimator(null);
                    qsaVar2.n0[i12].h.setClipToPadding(false);
                    qsaVar2.n0[i12].h.setSectionsType(2);
                    qsaVar2.n0[i12].h.setLayoutManager(rpaVar);
                    kra kraVar32 = qsaVar2.n0[i12];
                    kraVar32.addView(kraVar32.h, h3f.c(-1.0f, -1));
                    qsaVar2.n0[i12].n = new jra(context);
                    kra kraVar42 = qsaVar2.n0[i12];
                    jra jraVar2 = kraVar42.n;
                    upa upaVar2 = new upa(qsaVar2);
                    kraVar42.r = upaVar2;
                    jraVar2.setLayoutManager(upaVar2);
                    kra kraVar52 = qsaVar2.n0[i12];
                    kraVar52.addView(kraVar52.n, h3f.c(-1.0f, -1));
                    qsaVar2.n0[i12].n.setVisibility(8);
                    qsaVar2.n0[i12].n.i(new wpa(qpaVar2));
                    qsaVar2.n0[i12].h.i(new xpa(qsaVar2, qpaVar2));
                    yxbVar3 = yxbVar;
                    qsaVar2.n0[i12].h.setOnItemClickListener(new xp1(qsaVar2, qpaVar2, context, j2, yxbVar3, (byte) 2));
                    qsaVar2.n0[i12].h.setOnScrollListener(new aqa(qsaVar2, qpaVar2, rpaVar));
                    qsaVar2.n0[i12].h.setOnItemLongClickListener(new bqa(qsaVar2, qpaVar2));
                    if (i12 == 0) {
                        rpaVar.g1(i14, i13);
                    }
                    kra kraVar62 = qsaVar2.n0[i12];
                    kraVar62.y = new cqa(context, kraVar62.h);
                    qsaVar2.n0[i12].y.setVisibility(8);
                    kra kraVar72 = qsaVar2.n0[i12];
                    kraVar72.h.J0(kraVar72.y, h3f.c(-1.0f, -1));
                    qsaVar2.n0[i12].s = new dqa(qsaVar2, context, yxbVar3, qpaVar2);
                    dqa dqaVar2 = qsaVar2.n0[i12].s;
                    dqaVar2.x = false;
                    dqaVar2.setClipToOutline(true);
                    qsaVar2.n0[i12].s.setOutlineProvider(new eqa());
                    if (i12 == 0) {
                    }
                    kra kraVar82 = qsaVar2.n0[i12];
                    kraVar82.w = new fqa(qsaVar2, context, kraVar82.s, yxbVar3);
                    qsaVar2.n0[i12].w.d(8, false);
                    qsaVar2.n0[i12].w.setAnimateLayoutChange(true);
                    qsaVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(qsaVar2, (byte) 11));
                    kra kraVar92 = qsaVar2.n0[i12];
                    kraVar92.addView(kraVar92.w, h3f.c(-1.0f, -1));
                    qsaVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
                    qsaVar2.n0[i12].w.e(true, false);
                    qsaVar2.n0[i12].w.d.setText(hi6.M0(2131747813, "NoResult"));
                    qsaVar2.n0[i12].w.f.setVisibility(8);
                    qsaVar2.n0[i12].w.e.setText(hi6.L0(2131745447));
                    qsaVar2.n0[i12].w.f.setVisibility(8);
                    kra kraVar102 = qsaVar2.n0[i12];
                    kraVar102.w.addView(kraVar102.s, h3f.d(-1, -1.0f, rv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    kra kraVar112 = qsaVar2.n0[i12];
                    kraVar112.h.setEmptyView(kraVar112.w);
                    qsaVar2.n0[i12].h.w1(0, true);
                    kra kraVar122 = qsaVar2.n0[i12];
                    kraVar122.E = new k27(kraVar122.h, kraVar122.x);
                    i12++;
                    j2 = j;
                    i10 = i13;
                    i11 = i14;
                }
                view = qsaVar2.c0;
                if (view != null) {
                    qsaVar2.addView(view, h3f.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
                }
                lm1 lm1Var = new lm1(context);
                qsaVar2.N0 = lm1Var;
                lm1Var.d0((int) (System.currentTimeMillis() / 1000), false, false);
                lm1Var.setAlpha(0.0f);
                lm1Var.setOverrideBackgroundColor(cyb.hd);
                lm1Var.setTranslationY(-bm.M(48.0f));
                qsaVar2.addView(lm1Var, h3f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
                for (kra kraVar13 : qsaVar2.n0) {
                    kf9 fastScroll = kraVar13.h.getFastScroll();
                    if (fastScroll != null) {
                        fastScroll.a(tm0Var2, qsaVar2.I != null ? q4e.l(yxbVar3) : q4e.n(yxbVar3));
                    }
                }
                if (qsaVar2.I()) {
                    xm0 l = qsaVar2.I != null ? q4e.l(yxbVar3) : q4e.n(yxbVar3);
                    rm3 rm3Var = new rm3(context);
                    qsaVar2.S0 = rm3Var;
                    int M = bm.M(11.0f);
                    int i30 = B2;
                    rm3Var.setPadding(M, i30, bm.M(11.0f), i30);
                    rm0 b = tm0Var2.b(rm3Var, l);
                    b.s(bm.M(24.0f));
                    b.r(bm.M(7.0f));
                    rm3Var.setBlurredBackground(b);
                    FrameLayout frameLayout = new FrameLayout(context);
                    qsaVar2.T0 = frameLayout;
                    rm3Var.addView(frameLayout);
                    rm3Var.j(frameLayout, true, false);
                    rm3Var.setOnAnimatedHeightChangedListener(new ooa(qsaVar2, (byte) 1));
                    hqa hqaVar = new hqa(qsaVar2, context, eVar, this, yxbVar3);
                    qsaVar2.U0 = hqaVar;
                    frameLayout.addView(hqaVar);
                    rm3Var.setCallFragmentContextView(hqaVar);
                    qsaVar2.addView(rm3Var, h3f.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
                    hqaVar.setDelegate(new qoa(qsaVar2));
                    rm0 b2 = tm0Var2.b(qsaVar2.L0, l);
                    ct8.s(b2, bm.M(18.0f), 6.666f);
                    qsaVar2.L0.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
                    qsaVar2.L0.setClipToPadding(false);
                    qsaVar2.L0.setBackground(null);
                    qsaVar2.L0.setBlurredBackground(b2);
                    qsaVar2.L0.setOpen(false);
                    qsaVar2.addView(qsaVar2.L0, h3f.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
                    Context context2 = qsaVar2.getContext();
                    e eVar4 = qsaVar2.y1;
                    iqa iqaVar3 = new iqa(qsaVar2, context2, eVar4, eVar4.getCurrentAccount(), qsaVar2.k0() ? 0L : qsaVar2.m1, yxbVar);
                    qsa qsaVar3 = qsaVar2;
                    qsaVar3.M0 = iqaVar3;
                    iqaVar3.d(tm0Var2, l);
                    iqaVar3.setShown(0.0f);
                    qsaVar3.addView(iqaVar3, h3f.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
                    if (qsaVar3.I == null) {
                        rm0 b3 = tm0Var2.b(qsaVar3.E0, l);
                        ct8.s(b3, bm.M(18.0f), 6.666f);
                        qsaVar3.E0.setBackground(b3);
                        z = false;
                        qsaVar3.E0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                        qsaVar3.addView(qsaVar3.E0, h3f.e(-1, 50, 51));
                    } else {
                        z = false;
                    }
                    qsaVar3.p();
                    qsaVar = qsaVar3;
                    r9 = z;
                } else {
                    r9 = 0;
                    qsaVar = qsaVar2;
                }
                qsaVar.S1(r9);
                qsaVar.E1(r9);
                qsaVar.C(r9, r9);
                if (qsaVar.a1[r9] >= 0) {
                    qsaVar.K0(r9);
                }
                ppaVar = qsaVar.c0;
                if (ppaVar != null || i3 <= 0) {
                }
                ppaVar.setInitialTabId(i3);
                return;
            }
            profileTab = chatFull2.main_tab;
        }
        i5 = 1;
        if (i2 != 14) {
        }
        qsaVar2.b1 = i2;
        qsaVar2.X0(i2);
        qsaVar2.g1 = chatFull2;
        qsaVar2.h1 = userFull;
        if (chatFull2 != null) {
        }
        j2 = j;
        qsaVar2.m1 = j2;
        i6 = 0;
        while (true) {
            fsaVarArr = qsaVar2.w1;
            if (i6 < fsaVarArr.length) {
            }
            i6++;
        }
        qsaVar2.y1 = eVar;
        qsaVar2.H = eVar.getActionBar();
        qsaVar2.I = eVar.getSimpleActionBar();
        qsaVar2.p1[0] = qsaVar2.d1() > 0 ? goa.p1 : qsaVar2.d1();
        qsaVar2.p1[1] = qsaVar2.d1() > 0 ? goa.q1 : qsaVar2.d1();
        rv7 notificationCenter2 = eVar.getNotificationCenter();
        notificationCenter2.getClass();
        o9d o9dVar2 = new o9d(notificationCenter2, qsaVar2);
        o9dVar2.b(rv7.X);
        o9dVar2.b(rv7.v);
        o9dVar2.b(1);
        o9dVar2.b(rv7.J);
        o9dVar2.b(rv7.h2);
        o9dVar2.b(rv7.i2);
        o9dVar2.b(rv7.j2);
        o9dVar2.b(rv7.C5);
        o9dVar2.b(rv7.A5);
        o9dVar2.b(rv7.i3);
        o9dVar2.b(rv7.j3);
        o9dVar2.b(rv7.r);
        o9dVar2.b(rv7.J3);
        o9dVar2.b(rv7.a4);
        o9dVar2.b(rv7.h1);
        qsaVar2.K1 = o9dVar2;
        while (i7 < 10) {
        }
        qsaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        qsaVar2.Y0 = false;
        qsaVar2.Z0 = null;
        iqaVar = qsaVar2.M0;
        if (iqaVar != null) {
        }
        qsaVar2.X0 = false;
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.photos_header_shadow);
        qsaVar2.B0 = drawable2;
        ezb.x(qsaVar2, drawable2, cyb.V6, yxbVar, PorterDuff.Mode.MULTIPLY);
        lqa lqaVar3 = qsaVar2.L0;
        if (lqaVar3 == null) {
        }
        lqa lqaVar22 = new lqa(qsaVar2, context, qsaVar2.I1);
        i8 = qsaVar2.b1;
        if (i8 != -1) {
        }
        lqaVar22.c0 = (short) 320;
        int i242 = cyb.oi;
        int i252 = cyb.ni;
        lqaVar22.M = i242;
        lqaVar22.N = i252;
        lqaVar22.updateColors();
        lqaVar22.setUseMinimalWidth(true);
        lqaVar22.setDelegate(new nqa(qsaVar2));
        qsaVar2.L0 = lqaVar22;
        while (i9 >= 0) {
        }
        qsaVar2.d1 = 0;
        qsaVar2.Q0.clear();
        bsaVar = qsaVar2.U;
        if (bsaVar != null) {
        }
        if (qsaVar2 instanceof al5) {
        }
        ImageView imageView3 = new ImageView(context);
        qsaVar2.u0 = imageView3;
        imageView3.setContentDescription(hi6.M0(2131754834, "AccDescrMoreOptions"));
        imageView3.setTranslationY(bm.M(f));
        imageView3.setVisibility(4);
        if (qsaVar2.I == null) {
        }
        f2 = 2.0f;
        yxbVar2 = yxbVar;
        imageView3.setOnClickListener(new poa(qsaVar2, (byte) 0));
        ivaVar = qsaVar2.J;
        if (ivaVar != null) {
        }
        t7Var = qsaVar2.q0;
        if (t7Var != null) {
            EditTextBoldCursor searchField2 = t7Var.getSearchField();
            int i262 = cyb.A6;
            ezb.X(searchField2, i262, yxbVar2);
            ezb.D(searchField2, cyb.Bj, yxbVar2);
            ezb.v(searchField2, i262, yxbVar2);
        }
        qsaVar2.A0 = (byte) 0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        qsaVar2.E0 = linearLayout2;
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setClickable(true);
        linearLayout2.setVisibility(4);
        ImageView imageView22 = new ImageView(context);
        qsaVar2.F0 = imageView22;
        imageView22.setScaleType(ImageView.ScaleType.CENTER);
        pe0 pe0Var2 = new pe0(true);
        qsaVar2.G0 = pe0Var2;
        imageView22.setImageDrawable(pe0Var2);
        int i272 = cyb.s8;
        pe0Var2.a(qsaVar2.e0(i272));
        int i282 = cyb.t8;
        ezb.R(imageView22, cyb.b0(qsaVar2.e0(i282), 1), null, ezb.M(i282), yxbVar2);
        imageView22.setContentDescription(hi6.M0(2131752000, "Close"));
        linearLayout2.addView(imageView22, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
        qsaVar2.Q0.add(imageView22);
        imageView22.setOnClickListener(new poa(qsaVar2, (byte) 2));
        NumberTextView numberTextView2 = new NumberTextView(context);
        qsaVar2.D0 = numberTextView2;
        numberTextView2.setTextSize(18);
        numberTextView2.setTypeface(bm.o());
        numberTextView2.setTextColor(qsaVar2.e0(i272));
        linearLayout2.addView(numberTextView2, h3f.m(1.0f, 0, -1, 18, 0, 0));
        qsaVar2.Q0.add(numberTextView2);
        if (!si3.B(qsaVar2.m1)) {
        }
        qsaVar2.o0 = qsaVar2.G(context, 101, R.drawable.msg_delete, hi6.M0(2131751557, "Delete"));
        qsaVar2.K = new vqa(qsaVar2, context);
        qsaVar2.L = new ksa(qsaVar2, context);
        qsaVar2.N = new dsa(qsaVar2, context, 1);
        qsaVar2.O = new dsa(qsaVar2, context, 2);
        qsaVar2.P = new dsa(qsaVar2, context, 4);
        qsaVar2.Q = new zra(qsaVar2, context, qsaVar2.y1.getCurrentAccount(), qsaVar2.y1.getResourceProvider());
        qsaVar2.R = new fra(qsaVar2, context);
        qsaVar2.j0 = new lra(qsaVar2, context, 1);
        qsaVar2.k0 = new lra(qsaVar2, context, 4);
        qsaVar2.l0 = new lra(qsaVar2, context, 3);
        qsaVar2.m0 = new ira(qsaVar2, context);
        qsaVar2.S = new dra(qsaVar2, context);
        qsaVar2.T = new bra(qsaVar2, context);
        qsaVar2.U = new bsa(qsaVar2, context);
        qsaVar2.V = new csa(qsaVar2, context);
        if (!qsaVar2.w0()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", qsaVar2.y1.getUserConfig().e());
            bundle2.putInt("chatMode", 3);
            wqa wqaVar2 = new wqa(qsaVar2, context, qsaVar2.y1.getParentLayout(), bundle2);
            qsaVar2.W = wqaVar2;
            long j42 = qsaVar2.m1;
            ow1 ow1Var2 = wqaVar2.a;
            ow1Var2.s4 = j42;
            ow1Var2.sb = true;
            wqaVar2.setClipToOutline(true);
            wqaVar2.setOutlineProvider(new xqa());
        }
        cra craVar2 = new cra(qsaVar2, context);
        qsaVar2.d0 = craVar2;
        if (qsaVar2.G == 0) {
        }
        qsaVar2.f0 = new yqa(qsaVar2, context);
        qsaVar2.e0 = new y06(new zqa(qsaVar2));
        qsaVar2.g0 = new nsa(qsaVar2, context, false);
        qsaVar2.h0 = new jpa(qsaVar2, context);
        qsaVar2.i0 = new nsa(qsaVar2, context, true);
        qsaVar2.M = new esa(qsaVar2, context);
        o0 = qsaVar2.o0();
        e eVar22 = qsaVar2.y1;
        if (!o0) {
        }
        if (qsaVar2.y1 instanceof ProfileActivity) {
            TextView textView2 = new TextView(context);
            qsaVar2.t0 = textView2;
            textView2.setText(hi6.L0(2131745586).toUpperCase());
            textView2.setTypeface(bm.o());
            int i292 = cyb.xi;
            ezb.X(textView2, i292, yxbVar2);
            textView2.setTextSize(1, 15.0f);
            textView2.setGravity(17);
            ezb.R(textView2, cyb.b0(cyb.p1(0.15f, qsaVar2.e0(i292)), 3), null, ezb.K(0.15f, i292), yxbVar2);
            textView2.setPadding(bm.M(19.0f), 0, bm.M(19.0f), 0);
            qsaVar2.H.addView(textView2, h3f.e(-2, 56, 85));
            textView2.setOnClickListener(new poa(qsaVar2, (byte) 3));
            textView2.setVisibility(8);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.4f);
            textView2.setScaleY(0.4f);
        }
        if (qsaVar2.y1 instanceof ProfileActivity) {
        }
        qsaVar2.setWillNotDraw(false);
        i10 = 0;
        i11 = -1;
        i12 = 0;
        while (true) {
            kraVarArr = qsaVar2.n0;
            if (i12 < kraVarArr.length) {
            }
            kra kraVar822 = qsaVar2.n0[i12];
            kraVar822.w = new fqa(qsaVar2, context, kraVar822.s, yxbVar3);
            qsaVar2.n0[i12].w.d(8, false);
            qsaVar2.n0[i12].w.setAnimateLayoutChange(true);
            qsaVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(qsaVar2, (byte) 11));
            kra kraVar922 = qsaVar2.n0[i12];
            kraVar922.addView(kraVar922.w, h3f.c(-1.0f, -1));
            qsaVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
            qsaVar2.n0[i12].w.e(true, false);
            qsaVar2.n0[i12].w.d.setText(hi6.M0(2131747813, "NoResult"));
            qsaVar2.n0[i12].w.f.setVisibility(8);
            qsaVar2.n0[i12].w.e.setText(hi6.L0(2131745447));
            qsaVar2.n0[i12].w.f.setVisibility(8);
            kra kraVar1022 = qsaVar2.n0[i12];
            kraVar1022.w.addView(kraVar1022.s, h3f.d(-1, -1.0f, rv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            kra kraVar1122 = qsaVar2.n0[i12];
            kraVar1122.h.setEmptyView(kraVar1122.w);
            qsaVar2.n0[i12].h.w1(0, true);
            kra kraVar1222 = qsaVar2.n0[i12];
            kraVar1222.E = new k27(kraVar1222.h, kraVar1222.x);
            i12++;
            j2 = j;
            i10 = i13;
            i11 = i14;
        }
        view = qsaVar2.c0;
        if (view != null) {
        }
        lm1 lm1Var2 = new lm1(context);
        qsaVar2.N0 = lm1Var2;
        lm1Var2.d0((int) (System.currentTimeMillis() / 1000), false, false);
        lm1Var2.setAlpha(0.0f);
        lm1Var2.setOverrideBackgroundColor(cyb.hd);
        lm1Var2.setTranslationY(-bm.M(48.0f));
        qsaVar2.addView(lm1Var2, h3f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        while (r4 < r2) {
        }
        if (qsaVar2.I()) {
        }
        qsaVar.S1(r9);
        qsaVar.E1(r9);
        qsaVar.C(r9, r9);
        if (qsaVar.a1[r9] >= 0) {
        }
        ppaVar = qsaVar.c0;
        if (ppaVar != null) {
        }
    }

    public static wi H(int i, long j, yxb yxbVar, Context context) {
        wi wiVar = new wi(context, yxbVar);
        ImageView imageView = (ImageView) wiVar.d;
        TextView textView = (TextView) wiVar.c;
        if (i == 0) {
            if (si3.B(j)) {
                textView.setText(hi6.M0(2131747842, null));
                return wiVar;
            }
            textView.setText(hi6.M0(2131747844, null));
            return wiVar;
        }
        if (i == 1) {
            if (si3.B(j)) {
                textView.setText(hi6.M0(2131747803, null));
                return wiVar;
            }
            textView.setText(hi6.M0(2131747804, null));
            return wiVar;
        }
        if (i == 2) {
            if (si3.B(j)) {
                textView.setText(hi6.M0(2131747798, null));
                return wiVar;
            }
            textView.setText(hi6.M0(2131747799, null));
            return wiVar;
        }
        if (i == 3) {
            if (si3.B(j)) {
                textView.setText(hi6.M0(2131747800, null));
                return wiVar;
            }
            textView.setText(hi6.M0(2131747801, null));
            return wiVar;
        }
        if (i == 4) {
            if (si3.B(j)) {
                textView.setText(hi6.M0(2131747805, null));
                return wiVar;
            }
            textView.setText(hi6.M0(2131747806, null));
            return wiVar;
        }
        if (i == 5) {
            if (si3.B(j)) {
                textView.setText(hi6.M0(2131747802, null));
                return wiVar;
            }
            textView.setText(hi6.M0(2131747854, null));
            return wiVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(hi6.M0(2131747852, null));
            return wiVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return wiVar;
    }

    public static int S(View view) {
        if (view instanceof tsa) {
            return ((tsa) view).getMessageId();
        }
        if (view instanceof ioa) {
            return ((ioa) view).getMessage().f1();
        }
        if (view instanceof eoa) {
            return ((eoa) view).getMessage().f1();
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
        if (bf2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    private nsa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public bgb getStoriesController() {
        return lj7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(kra kraVar, fsa[] fsaVarArr, boolean z) {
        ty9 ty9Var;
        if (!z) {
            if (kraVar.G == null || (ty9Var = kraVar.H) == null) {
                return;
            }
            bm.r(ty9Var);
            kraVar.H.run();
            kraVar.H = null;
            kraVar.G = null;
            return;
        }
        if (goa.r1 <= 0 || kraVar.G != null || kraVar.I || kraVar.h.getFastScroll() == null || !kraVar.h.getFastScroll().b0 || kraVar.h.getFastScroll().getVisibility() != 0 || fsaVarArr[0].e() < 50) {
            return;
        }
        int i = goa.r1;
        int i2 = i - 1;
        if (i != i2) {
            goa.r1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", goa.r1).apply();
        }
        kraVar.I = true;
        Context context = kraVar.getContext();
        j09 j09Var = new j09(context, (byte) 7);
        TextView textView = new TextView(context);
        io4.u(14.0f, 2131745042, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = cyb.ag;
        ezb.X(textView, i3, null);
        int M = bm.M(6.0f);
        int i4 = cyb.bg;
        ShapeDrawable Y = cyb.Y(M, cyb.v0(null, i4, false));
        azb M2 = ezb.M(i4);
        j09Var.setBackground(Y);
        ezb.j(j09Var, Y, M2, null, null);
        j09Var.addView(textView, h3f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        moa moaVar = new moa(context);
        moaVar.a = new Random();
        Paint paint = new Paint(1);
        moaVar.b = paint;
        Paint paint2 = new Paint(1);
        moaVar.c = paint2;
        moaVar.f = 1.0f;
        moaVar.h = 0.0f;
        paint.setColor(hp2.o(cyb.v0(null, i3, false), 76));
        paint2.setColor(cyb.v0(null, i3, false));
        Paint paint3 = new Paint();
        moaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, bm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        moaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        j09Var.addView(moaVar, h3f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        kraVar.G = j09Var;
        kraVar.addView(j09Var, h3f.c(-2.0f, -2));
        kraVar.G.setAlpha(0.0f);
        kraVar.G.setScaleX(0.8f);
        kraVar.G.setScaleY(0.8f);
        kraVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        kraVar.invalidate();
        ty9 ty9Var2 = new ty9((Object) kraVar, (Object) j09Var, (byte) 27);
        kraVar.H = ty9Var2;
        bm.g3(ty9Var2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        bva bvaVar = this.I;
        if (bvaVar != null) {
            bvaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(jra jraVar) {
        if (!this.h2 || jraVar == null) {
            return;
        }
        jraVar.k3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jraVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.j2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.k2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.k2;
            jraVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        eva evaVar = this.P1;
        if (evaVar != null) {
            evaVar.c(z, true);
            return;
        }
        TextView textView = this.t0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new zoa(this, z, b)).start();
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0244  */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, tpa] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(kra kraVar, dg9 dg9Var, nb6 nb6Var) {
        boolean z;
        int i;
        int i2;
        boolean[] zArr;
        eh9 M;
        boolean z3;
        ab7 ab7Var;
        ?? r4;
        ufb ufbVar;
        if (this.r1 || this.O1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (dg9Var.getFastScroll() == null || !dg9Var.getFastScroll().n || currentTimeMillis - kraVar.a >= 300) {
            kraVar.a = currentTimeMillis;
            if ((this.Y0 && this.X0 && kraVar.F != 11) || kraVar.F == 7) {
                return;
            }
            int K0 = nb6Var.K0();
            int abs = K0 == -1 ? 0 : Math.abs(nb6Var.M0() - K0) + 1;
            int b = dg9Var.getAdapter() == null ? 0 : dg9Var.getAdapter().b();
            int i3 = kraVar.F;
            byte b2 = 10;
            int[] iArr = this.p1;
            fsa[] fsaVarArr = this.w1;
            if (i3 == 0 || i3 == 1 || i3 == 2 || i3 == 4) {
                b = fsaVarArr[i3].d() + fsaVarArr[i3].a.size();
                fsa fsaVar = fsaVarArr[i3];
                z = false;
                if (fsaVar.h && fsaVar.e.size() > 2 && kraVar.F == 0 && fsaVarArr[i3].a.size() != 0) {
                    float f = i3 == 0 ? iArr[0] : 1;
                    int measuredHeight = (int) ((dg9Var.getMeasuredHeight() / (dg9Var.getMeasuredWidth() / f)) * f * 1.5f);
                    if (measuredHeight < 100) {
                        measuredHeight = 100;
                    }
                    if (measuredHeight < ((qra) fsaVarArr[i3].e.get(1)).b) {
                        measuredHeight = ((qra) fsaVarArr[i3].e.get(1)).b;
                    }
                    if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < fsaVarArr[i3].m && fsaVarArr[0].m - i > measuredHeight)) {
                        iy8 iy8Var = new iy8(this, i3, dg9Var, b2);
                        this.O1 = iy8Var;
                        bm.f3(iy8Var);
                        return;
                    }
                }
            } else {
                z = false;
            }
            int i4 = kraVar.F;
            if (i4 != 7) {
                boolean m0 = m0(i4);
                int i5 = kraVar.F;
                if (m0) {
                    nsa A1 = A1(i5);
                    if (A1 == null || (ufbVar = A1.s) == null || K0 + abs <= ufbVar.i() - iArr[1]) {
                        return;
                    }
                    A1.Q();
                    return;
                }
                int i6 = 6;
                if (i5 == 6) {
                    if (abs > 0) {
                        dra draVar = this.S;
                        boolean z4 = draVar.h;
                        ArrayList arrayList = draVar.d;
                        if (z4 || draVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                            return;
                        }
                        draVar.E(((TLRPC.Chat) o40.h(1, arrayList)).id);
                        return;
                    }
                    return;
                }
                e eVar = this.y1;
                if (i5 == 11) {
                    ?? r2 = z;
                    int i7 = -1;
                    while (true) {
                        int childCount = kraVar.h.getChildCount();
                        r4 = kraVar.h;
                        if (r2 >= childCount) {
                            break;
                        }
                        View childAt = r4.getChildAt(r2);
                        kraVar.h.getClass();
                        i7 = Math.max(RecyclerView.T(childAt), i7);
                        r2++;
                    }
                    ig9 adapter = r4.getAdapter();
                    csa csaVar = this.V;
                    int i8 = i7 + 1;
                    if (adapter != csaVar) {
                        if (i8 >= eVar.getMessagesController().F1().i.size()) {
                            eVar.getMessagesController().F1().g(z);
                            return;
                        }
                        return;
                    } else {
                        if (i8 < csaVar.h.size() + csaVar.e.size() || csaVar.s || csaVar.r) {
                            return;
                        }
                        csaVar.r = true;
                        csaVar.F();
                        return;
                    }
                }
                if (i5 == 10 || i5 == 12 || i5 == 13 || i5 == 14) {
                    return;
                }
                if (i5 == 0) {
                    b2 = 3;
                } else if (i5 != 5) {
                    b2 = 6;
                }
                int i9 = i5 == 15 ? 8 : i5;
                if (abs + K0 > b - b2 || fsaVarArr[i9].o) {
                    fsa fsaVar2 = fsaVarArr[i9];
                    if (!fsaVar2.g) {
                        if (i5 == 0) {
                            byte b3 = fsaVarArr[0].q;
                            if (b3 != 1) {
                                i2 = b3 == 2 ? 7 : 0;
                                zArr = fsaVar2.i;
                                if (!zArr[0]) {
                                    fsaVar2.g = true;
                                    eVar.getMediaDataController().Q0(this.m1, 50, fsaVarArr[i9].j[0], 0, i2, this.G, 1, eVar.getClassGuid(), fsaVarArr[i9].p, null, null);
                                } else if (this.f1 != 0 && !zArr[1]) {
                                    fsaVar2.g = true;
                                    eVar.getMediaDataController().Q0(this.f1, 50, fsaVarArr[i9].j[1], 0, i2, this.G, 1, eVar.getClassGuid(), fsaVarArr[i9].p, null, null);
                                }
                            }
                            i2 = i6;
                            zArr = fsaVar2.i;
                            if (!zArr[0]) {
                            }
                        } else {
                            i6 = 2;
                            if (i5 == 1) {
                                i2 = 1;
                            } else {
                                if (i5 != 2) {
                                    i6 = 4;
                                    if (i5 != 4) {
                                        i2 = i5 == 5 ? 5 : i5 == 15 ? 8 : 3;
                                    }
                                }
                                i2 = i6;
                            }
                            zArr = fsaVar2.i;
                            if (!zArr[0]) {
                            }
                        }
                    }
                }
                int i10 = fsaVarArr[i9].m;
                if (i9 == 0) {
                    i10 = this.K.L(0);
                }
                if (K0 - i10 < b2 + 1) {
                    fsa fsaVar3 = fsaVarArr[i9];
                    if (!fsaVar3.g && !fsaVar3.l && !fsaVar3.o) {
                        L0(kraVar.F);
                    }
                }
                kra kraVar2 = this.n0[0];
                if (kraVar2.h == dg9Var) {
                    int i11 = kraVar2.F;
                    if ((i11 != 0 && i11 != 5) || K0 == -1 || (M = dg9Var.M(K0)) == null) {
                        return;
                    }
                    int i12 = M.f;
                    if (i12 == 0 || i12 == 12) {
                        View view = M.a;
                        boolean z5 = view instanceof usa;
                        lm1 lm1Var = this.N0;
                        if (!z5) {
                            if (view instanceof mz2) {
                                lm1Var.d0(((mz2) view).getDate(), false, true);
                                return;
                            }
                            return;
                        }
                        usa usaVar = (usa) view;
                        if (usaVar.e <= 0) {
                            ab7Var = null;
                            z3 = false;
                        } else {
                            z3 = false;
                            ab7Var = usaVar.b[0];
                        }
                        if (ab7Var != null) {
                            lm1Var.d0(ab7Var.k.date, z3, true);
                        }
                    }
                }
            }
        }
    }

    public final /* synthetic */ void A0(String str) {
        getStoriesController().q(this.m1, str, new hpa(this, (byte) 0));
    }

    public final nsa A1(int i) {
        psa z1;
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
        kpa kpaVar;
        float f;
        float f2;
        kra[] kraVarArr = this.n0;
        int i = kraVarArr[0].F;
        if (i == 13 && (kpaVar = this.a0) != null) {
            View currentView = kpaVar.n.getCurrentView();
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
                                hs0Var.O0(false);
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
                                        ps0Var.T = RecyclerView.U(childAt);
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
                                        f = io4.w(2.0f, f3, 1.0f, 1.0f);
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
                        kraVarArr[0].h.O0(false);
                        kraVarArr[0].h.cancelLongPress();
                        kraVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - kraVarArr[0].getX());
                        int y3 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - kraVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y3 - kraVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < kraVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = kraVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                kraVarArr[0].h.getClass();
                                this.s = RecyclerView.U(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.Y() && this.s == -1) {
                            this.s = (int) (((this.p1[m0(kraVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / kraVarArr[0].h.getMeasuredWidth(), 0.0f))) + kraVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - kraVarArr[0].getY() > this.i2) {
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
                            max = Math.max(0.0f, Math.min(1.0f, z5 ? io4.w(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            ig9 A1 = m0(this.s1) ? A1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (kraVarArr[0].h.getMeasuredWidth() - ((int) (kraVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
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
                        kraVarArr[0].h.invalidate();
                        kra kraVar = kraVarArr[0];
                        if (kraVar.G != null) {
                            kraVar.invalidate();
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

    public final void B0(TL_stories.StoryItem storyItem, vfb vfbVar) {
        getStoriesController().b(vfbVar.a, this.m1, storyItem);
        bm.g3(new ty9((Object) this, (Object) vfbVar, (byte) 29), 100L);
    }

    public final nsa B1(int i) {
        psa z1;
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
                ((iva) t7Var).Y(z5 && s() && (t0(closestTab) || (closestTab == 11 && k0())), z);
            }
            iva ivaVar = this.J;
            if (ivaVar != null) {
                if (z5 && s() && !n0() && h0(closestTab)) {
                    z4 = true;
                }
                ivaVar.Y(z4, z3);
            }
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new to9(this, storyItem, (byte) 9));
    }

    public final int C1(ig9 ig9Var) {
        if (ig9Var == this.f0) {
            return 8;
        }
        if (ig9Var == this.h0) {
            return 9;
        }
        for (psa psaVar : this.r2.values()) {
            if (psaVar.c == ig9Var) {
                return psaVar.a;
            }
        }
        return -1;
    }

    public final void D() {
        float abs;
        float measuredWidth;
        kra[] kraVarArr = this.n0;
        kra kraVar = kraVarArr[0];
        if (kraVar == null || kraVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        ppa ppaVar = this.c0;
        if (ppaVar != null) {
            char c = (!m0(kraVar.F) || kraVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (kraVarArr[1].getVisibility() == 0 ? (!m0(kraVarArr[1].F) || kraVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = kraVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                ppaVar.setTranslationX(measuredWidth);
            } else {
                ppaVar.setTranslationX(kraVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(ppaVar.getTranslationX()) / ppaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < kraVarArr.length; i++) {
                if (kraVarArr[i].getVisibility() == 0) {
                    tpa tpaVar = kraVarArr[i].h;
                    View childAt = tpaVar.getChildCount() == 0 ? null : tpaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (kraVarArr[i].getTranslationX() / kraVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.T(childAt)) == 0 ? childAt.getY() - tpaVar.getPaddingTop() : tpaVar.getChildCount() == 0 ? 0.0f : -bm.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / bm.O(48.0f)));
            float U1 = bm.U1(0.9f, 1.0f, l);
            ppaVar.setAlpha(l);
            ppaVar.setScaleX(U1);
            ppaVar.setScaleY(U1);
            ppaVar.setTranslationY(this.Q1 + f2);
            f = abs;
        }
        rm3 rm3Var = this.S0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(this.Q1);
        }
        if (this.a2 != f) {
            this.a2 = f;
            invalidate();
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, s06 s06Var, vfb vfbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(vfbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(vfbVar.a, j, storyItem);
            a0 = hi6.a0(null, null, 2131744291, vfbVar.b);
        } else {
            bgb storiesController = getStoriesController();
            int i = vfbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = hi6.a0(null, null, 2131744051, vfbVar.b);
        }
        m41.b0(this.y1).Q(R.raw.contact_check, 36, bm.V2(a0)).j();
        s06Var.v();
    }

    public final int D1(ig9 ig9Var) {
        if (ig9Var == this.g0) {
            return 8;
        }
        if (ig9Var == this.i0) {
            return 9;
        }
        for (psa psaVar : this.r2.values()) {
            if (psaVar.d == ig9Var) {
                return psaVar.a;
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
        kra[] kraVarArr = this.n0;
        if (!z) {
            if (Math.abs(kraVarArr[1].getTranslationX()) < 1.0f) {
                kraVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                kraVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            X0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(kraVarArr[0].getTranslationX()) < 1.0f) {
            kraVarArr[0].setTranslationX(0.0f);
            kraVarArr[1].setTranslationX(kraVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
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
        kra[] kraVarArr;
        kra[] kraVarArr2;
        t7 t7Var;
        wg9 wg9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        wg9 wg9Var2;
        int i;
        byte b;
        int i2;
        boolean z6;
        wg9 wg9Var3;
        int i3;
        int i4;
        boolean z7;
        wg9 wg9Var4;
        lpa lpaVar = this.b0;
        if (lpaVar != null) {
            lpaVar.j();
        }
        int i5 = 0;
        while (true) {
            kraVarArr = this.n0;
            if (i5 >= kraVarArr.length) {
                break;
            }
            kraVarArr[i5].h.H0();
            i5++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kraVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = bm.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        ig9 adapter = kraVarArr[z ? 1 : 0].h.getAdapter();
        ig9 ig9Var = this.f0;
        y06 y06Var = this.e0;
        if (adapter == ig9Var) {
            y06Var.h(null);
        }
        boolean z8 = this.Y0;
        bva bvaVar = this.I;
        era eraVar = this.G1;
        a aVar = this.H;
        zra zraVar = this.Q;
        t7 t7Var2 = this.q0;
        int i6 = 100;
        if (z8 && this.X0) {
            kra kraVar = kraVarArr[z ? 1 : 0];
            if (kraVar.f == null) {
                kraVar.f = new wg9();
            }
            kra kraVar2 = kraVarArr[z ? 1 : 0];
            wg9 wg9Var5 = kraVar2.f;
            csa csaVar = this.V;
            ira iraVar = this.m0;
            lra lraVar = this.k0;
            lra lraVar2 = this.l0;
            lra lraVar3 = this.j0;
            if (z) {
                int i7 = kraVar2.F;
                if (i7 != 0) {
                    wg9Var4 = wg9Var5;
                    if (i7 != 2 && i7 != 5 && i7 != 6 && (i7 != 7 || eraVar.Y())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i8 = kraVarArr[z ? 1 : 0].F;
                        if (i8 == 1) {
                            if (lraVar3 != null) {
                                lraVar3.G(obj, false);
                                if (adapter != lraVar3) {
                                    h1(adapter);
                                    kraVarArr[z ? 1 : 0].h.setAdapter(lraVar3);
                                }
                            }
                        } else if (i8 == 3) {
                            if (lraVar2 != null) {
                                lraVar2.G(obj, false);
                                if (adapter != lraVar2) {
                                    h1(adapter);
                                    kraVarArr[z ? 1 : 0].h.setAdapter(lraVar2);
                                }
                            }
                        } else if (i8 == 4) {
                            if (lraVar != null) {
                                lraVar.G(obj, false);
                                if (adapter != lraVar) {
                                    h1(adapter);
                                    kraVarArr[z ? 1 : 0].h.setAdapter(lraVar);
                                }
                            }
                        } else if (i8 == 7) {
                            if (iraVar != null) {
                                iraVar.F(obj, false);
                                if (adapter != iraVar) {
                                    h1(adapter);
                                    kraVarArr[z ? 1 : 0].h.setAdapter(iraVar);
                                }
                            }
                        } else if (i8 == 11) {
                            if (csaVar != null) {
                                csaVar.E(this.Z0, obj);
                                if (adapter != csaVar) {
                                    h1(adapter);
                                    kraVarArr[z ? 1 : 0].h.setAdapter(csaVar);
                                }
                            }
                        } else if (i8 == 15 && zraVar != null && adapter != zraVar) {
                            h1(adapter);
                            tpa tpaVar = kraVarArr[z ? 1 : 0].h;
                            zraVar.r = tpaVar;
                            tpaVar.setAdapter(zraVar);
                        }
                    }
                }
                this.Y0 = false;
                iqa iqaVar = this.M0;
                if (iqaVar != null) {
                    iqaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            wg9Var4 = wg9Var5;
            if (kraVar2.h != null) {
                int i9 = kraVar2.F;
                if (i9 == 1) {
                    if (adapter != lraVar3) {
                        h1(adapter);
                        kraVarArr[z ? 1 : 0].h.setAdapter(lraVar3);
                    }
                    lraVar3.f();
                } else if (i9 == 3) {
                    if (adapter != lraVar2) {
                        h1(adapter);
                        kraVarArr[z ? 1 : 0].h.setAdapter(lraVar2);
                    }
                    lraVar2.f();
                } else if (i9 == 4) {
                    if (adapter != lraVar) {
                        h1(adapter);
                        kraVarArr[z ? 1 : 0].h.setAdapter(lraVar);
                    }
                    lraVar.f();
                } else if (i9 == 7) {
                    if (adapter != iraVar) {
                        h1(adapter);
                        kraVarArr[z ? 1 : 0].h.setAdapter(iraVar);
                    }
                    iraVar.f();
                } else if (i9 == 11) {
                    if (adapter != csaVar) {
                        h1(adapter);
                        kraVarArr[z ? 1 : 0].h.setAdapter(csaVar);
                    }
                    csaVar.f();
                }
            }
            kraVarArr2 = kraVarArr;
            t7Var = t7Var2;
            wg9Var3 = wg9Var4;
            b = 4;
            z5 = false;
            z6 = false;
            i2 = 8;
        } else {
            kra kraVar3 = kraVarArr[z ? 1 : 0];
            if (kraVar3.e == null) {
                kraVar3.e = new wg9();
            }
            kra kraVar4 = kraVarArr[z ? 1 : 0];
            wg9 wg9Var6 = kraVar4.e;
            kraVar4.h.setPinnedHeaderShadowDrawable(null);
            int i10 = kraVarArr[z ? 1 : 0].F;
            if (i10 == 8 || x0(i10)) {
                layoutParams.topMargin = bm.M(M0());
            }
            tpa tpaVar2 = kraVarArr[z ? 1 : 0].h;
            int paddingLeft = tpaVar2.getPaddingLeft();
            kra kraVar5 = kraVarArr[z ? 1 : 0];
            kraVarArr2 = kraVarArr;
            tpa tpaVar3 = kraVar5.h;
            int V = V(kraVar5.F);
            tpaVar3.i3 = V;
            int paddingRight = kraVarArr2[z ? 1 : 0].h.getPaddingRight();
            tpa tpaVar4 = kraVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            tpaVar4.j3 = U;
            tpaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i11 = kraVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            ig9 ig9Var2 = this.N;
            dra draVar = this.S;
            bsa bsaVar = this.U;
            View view = this.a0;
            wqa wqaVar = this.W;
            t7Var = t7Var2;
            fsa[] fsaVarArr = this.w1;
            if (i11 == 0) {
                ig9 ig9Var3 = this.K;
                if (adapter != ig9Var3) {
                    h1(adapter);
                    kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var3);
                }
                int i12 = -bm.M(1.0f);
                layoutParams.rightMargin = i12;
                layoutParams.leftMargin = i12;
                fsa fsaVar = fsaVarArr[0];
                boolean z9 = fsaVar.h && !fsaVar.e.isEmpty();
                i6 = iArr[0];
                kraVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                wg9Var = fsaVarArr[0].x;
                z5 = z9;
                z3 = false;
            } else {
                if (i11 == 1) {
                    fsa fsaVar2 = fsaVarArr[1];
                    z4 = fsaVar2.h && !fsaVar2.e.isEmpty();
                    if (adapter != ig9Var2) {
                        h1(adapter);
                        kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var2);
                    }
                } else if (i11 == 2) {
                    fsa fsaVar3 = fsaVarArr[2];
                    z4 = fsaVar3.h && !fsaVar3.e.isEmpty();
                    ig9 ig9Var4 = this.O;
                    if (adapter != ig9Var4) {
                        h1(adapter);
                        kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var4);
                    }
                } else {
                    if (i11 == 3) {
                        ig9 ig9Var5 = this.M;
                        if (adapter != ig9Var5) {
                            h1(adapter);
                            kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var5);
                        }
                    } else if (i11 == 4) {
                        fsa fsaVar4 = fsaVarArr[4];
                        z4 = fsaVar4.h && !fsaVar4.e.isEmpty();
                        ig9 ig9Var6 = this.P;
                        if (adapter != ig9Var6) {
                            h1(adapter);
                            kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var6);
                        }
                    } else {
                        if (i11 == 5) {
                            ig9 ig9Var7 = this.R;
                            if (adapter != ig9Var7) {
                                h1(adapter);
                                kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var7);
                            }
                        } else if (i11 == 15) {
                            if (adapter != zraVar) {
                                h1(adapter);
                                tpa tpaVar5 = kraVarArr2[z ? 1 : 0].h;
                                zraVar.r = tpaVar5;
                                tpaVar5.setAdapter(zraVar);
                            }
                        } else if (i11 == 6) {
                            if (adapter != draVar) {
                                h1(adapter);
                                kraVarArr2[z ? 1 : 0].h.setAdapter(draVar);
                            }
                        } else if (i11 == 7) {
                            ig9 ig9Var8 = this.d0;
                            if (adapter != ig9Var8) {
                                h1(adapter);
                                kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var8);
                            }
                        } else if (m0(i11)) {
                            ig9 A1 = A1(kraVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                kraVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                kraVarArr2[z ? 1 : 0].h.getClass();
                            }
                            kra kraVar6 = kraVarArr2[z ? 1 : 0];
                            if (kraVar6.F != 9) {
                                y06Var.h(kraVar6.h);
                            }
                            i6 = iArr[1];
                        } else {
                            int i13 = kraVarArr2[z ? 1 : 0].F;
                            if (i13 == 10) {
                                ig9 ig9Var9 = this.T;
                                if (adapter != ig9Var9) {
                                    h1(adapter);
                                    kraVarArr2[z ? 1 : 0].h.setAdapter(ig9Var9);
                                }
                            } else if (i13 == 11) {
                                if (adapter != bsaVar) {
                                    h1(adapter);
                                    kraVarArr2[z ? 1 : 0].h.setAdapter(bsaVar);
                                    y06 y06Var2 = bsaVar.w;
                                    tpa tpaVar6 = kraVarArr2[z ? 1 : 0].h;
                                    bsaVar.s = tpaVar6;
                                    y06Var2.h(tpaVar6);
                                }
                                wg9Var = bsaVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i13 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    kraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (wqaVar.getParent() != kraVarArr2[z ? 1 : 0]) {
                                    bm.E2(wqaVar);
                                    kraVarArr2[z ? 1 : 0].addView(wqaVar, h3f.d(-1, -1.0f, rv7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(bm.M(56.0f) + this.i2, wqaVar);
                                }
                            } else if (i13 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    kraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != kraVarArr2[z ? 1 : 0]) {
                                    bm.E2(view);
                                    kraVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i13 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    kraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (lpaVar != null && lpaVar.getParent() != kraVarArr2[z ? 1 : 0]) {
                                    bm.E2(lpaVar);
                                    kraVarArr2[z ? 1 : 0].addView(lpaVar);
                                    kraVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        wg9Var = wg9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    wg9Var = wg9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                wg9Var = wg9Var6;
                z3 = true;
            }
            N1(kraVarArr2[z ? 1 : 0]);
            if (z3) {
                kraVarArr2[z ? 1 : 0].h.setSections(false);
                wg9Var2 = wg9Var;
            } else {
                tpa tpaVar7 = kraVarArr2[z ? 1 : 0].h;
                tpaVar7.getClass();
                wg9Var2 = wg9Var;
                ezb.l(tpaVar7, 20, cyb.c6, tpaVar7.o2);
                tpaVar7.U2 = false;
                tpaVar7.I2 = null;
                tpaVar7.J2 = null;
                tpaVar7.M2 = 0.0f;
                tpaVar7.N2 = null;
                tpaVar7.O2 = null;
                tpaVar7.K2 = null;
                pf9 pf9Var = tpaVar7.H2;
                if (pf9Var != null) {
                    tpaVar7.u0(pf9Var);
                    tpaVar7.H2 = null;
                }
                jl0 jl0Var = tpaVar7.S2;
                if (jl0Var != null) {
                    tpaVar7.u0(jl0Var);
                    tpaVar7.S2 = null;
                }
            }
            M1(kraVarArr2[z ? 1 : 0]);
            kra kraVar7 = kraVarArr2[z ? 1 : 0];
            int i14 = kraVar7.F;
            tpa tpaVar8 = kraVar7.h;
            if (i14 == 11) {
                tpaVar8.setItemAnimator(kraVar7.d);
            } else {
                tpaVar8.setItemAnimator(null);
                if (bsaVar != null && kraVarArr2[z ? 1 : 0].h == bsaVar.s) {
                    y06 y06Var3 = bsaVar.w;
                    bsaVar.s = null;
                    y06Var3.h(null);
                }
            }
            if (wqaVar != null && kraVarArr2[z ? 1 : 0].F != 12 && wqaVar.getParent() == kraVarArr2[z ? 1 : 0]) {
                wqaVar.a.onRemoveFromParent();
                kraVarArr2[z ? 1 : 0].removeView(wqaVar);
            }
            if (view != null && kraVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                kra kraVar8 = kraVarArr2[z ? 1 : 0];
                if (parent == kraVar8) {
                    kraVar8.removeView(view);
                }
            }
            if (lpaVar != null && kraVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = lpaVar.getParent();
                kra kraVar9 = kraVarArr2[z ? 1 : 0];
                if (parent2 == kraVar9) {
                    kraVar9.removeView(lpaVar);
                }
            }
            int i15 = kraVarArr2[z ? 1 : 0].F;
            if (i15 != 0 && i15 != 11 && !m0(i15) && (i3 = kraVarArr2[z ? 1 : 0].F) != 2 && i3 != 5 && i3 != 6 && ((i3 != 7 || eraVar.Y()) && (i4 = kraVarArr2[z ? 1 : 0].F) != 10 && i4 != 13 && i4 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (!(bvaVar != null ? bvaVar.N : aVar.o0)) {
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
            int i16 = kraVarArr2[z ? 1 : 0].F;
            if (i16 == 6) {
                if (!draVar.e && !draVar.h && draVar.d.isEmpty()) {
                    draVar.E(0L);
                }
            } else if (i16 != 7) {
                if (m0(i16)) {
                    nsa A12 = A1(kraVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        ufb ufbVar = A12.s;
                        A12.Q();
                        kraVarArr2[z ? 1 : 0].w.e(ufbVar != null && (ufbVar.k() || (f0() && ufbVar.g() > 0)), z);
                        z5 = (ufbVar == null || ufbVar.g() <= 0 || u0()) ? false : true;
                    }
                } else {
                    int i17 = kraVarArr2[z ? 1 : 0].F;
                    if (i17 != 10 && i17 != 11 && i17 != 12 && i17 != 13 && i17 != 14) {
                        if (i17 == 15) {
                            i17 = 8;
                        }
                        fsa fsaVar5 = fsaVarArr[i17];
                        if (!fsaVar5.g && !fsaVar5.i[0] && fsaVar5.a.isEmpty()) {
                            fsaVarArr[i17].g = true;
                            ig9Var2.f();
                            if (i17 == 0) {
                                byte b2 = fsaVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar.getClassGuid(), fsaVarArr[i].p, null, null);
                            }
                            i = i17;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar2.getClassGuid(), fsaVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i18 = kraVarArr2[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                b = 4;
                kra kraVar10 = kraVarArr2[z ? 1 : 0];
                fqa fqaVar = kraVar10.w;
                boolean x0 = x0(kraVar10.F);
                int x1 = x1(kraVarArr2[z ? 1 : 0].F);
                mf0 mf0Var = fqaVar.b;
                o61 o61Var = fqaVar.f;
                mf0Var.setVisibility((x0 || v0() || o0()) ? 8 : 0);
                if (x0) {
                    o61Var.setVisibility(0);
                    o61Var.h(hi6.M0(2131744365, null), false);
                    i2 = 8;
                } else if (v0()) {
                    i2 = 8;
                    o61Var.setVisibility(8);
                } else {
                    i2 = 8;
                    fqaVar.setStickerType(11);
                    o61Var.setVisibility(!u0() ? 0 : 8);
                    o61Var.h(g(), false);
                }
                kza kzaVar = fqaVar.d;
                if (x0) {
                    kzaVar.setText(hi6.M0(2131744343, null));
                    fqaVar.e.setText(hi6.M0(2131744344, null));
                } else {
                    kzaVar.setText(hi6.M0(!u0() ? w0() ? 2131747822 : 2131747793 : 2131747850, null));
                    fqaVar.e.setText(w0() ? hi6.M0(2131747794, null) : "");
                }
                o61Var.setOnClickListener(new q29(this, x0, x1, (byte) 1));
            } else {
                kra kraVar11 = kraVarArr2[z ? 1 : 0];
                if (kraVar11.F == 9) {
                    if (v0()) {
                        kraVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        kraVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        kraVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        kraVarArr2[z ? 1 : 0].w.setStickerType(11);
                        kraVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        kraVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    kraVarArr2[z ? 1 : 0].w.d.setText(hi6.M0(2131747892, null));
                    kraVarArr2[z ? 1 : 0].w.e.setText(w0() ? hi6.M0(2131747893, null) : "");
                    b = 4;
                    kraVarArr2[z ? 1 : 0].w.f.setOnClickListener(new poa(this, b));
                    i2 = 8;
                } else {
                    b = 4;
                    kraVar11.w.b.setVisibility(0);
                    kraVarArr2[z ? 1 : 0].w.setStickerType(1);
                    kraVarArr2[z ? 1 : 0].w.d.setText(hi6.M0(2131747813, null));
                    kraVarArr2[z ? 1 : 0].w.e.setText(hi6.M0(2131745447, null));
                    i2 = 8;
                    kraVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z6 = false;
            kraVarArr2[z ? 1 : 0].h.setVisibility(0);
            wg9Var3 = wg9Var2;
        }
        int i19 = i6;
        kra kraVar12 = kraVarArr2[z ? 1 : 0];
        kraVar12.b = z5;
        I1(kraVar12, z6);
        kraVarArr2[z ? 1 : 0].x.x1(i19);
        kraVarArr2[z ? 1 : 0].h.d0();
        if (wg9Var3 != null) {
            kraVarArr2[z ? 1 : 0].h.setRecycledViewPool(wg9Var3);
            kraVarArr2[z ? 1 : 0].n.setRecycledViewPool(wg9Var3);
        }
        if (this.A0 == 2) {
            if (bvaVar != null ? bvaVar.N : aVar.o0) {
                this.C0 = true;
                if (bvaVar != null) {
                    bvaVar.x(true);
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
        kpa kpaVar = this.a0;
        if (kpaVar != null) {
            kpaVar.h();
            kpaVar.j();
        }
        p1(false);
        O1(z);
        bsa bsaVar = this.U;
        if (bsaVar != null) {
            bsaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        iy8 iy8Var = new iy8((Object) this, i, (Object) storyItem, (byte) 11);
        bgb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        m41.b0(this.y1).K(R.raw.chats_archived, bm.V2(hi6.G(1, "StoryRemovedFromAlbumTitle", str)), hi6.M0(2131743443, null), iy8Var).j();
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
        bva bvaVar = this.I;
        if (bvaVar != null) {
            t7Var = bvaVar.A().a(i, i2);
        } else {
            int i3 = cyb.t8;
            int e0 = e0(i3);
            int i4 = cyb.s8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
            this.Q0.add(t7Var2);
            gb9 iconView = t7Var2.getIconView();
            yxb yxbVar = this.I1;
            if (iconView != null) {
                ezb.s(t7Var2.getIconView(), i4, yxbVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                azb M = ezb.M(i3);
                t7Var2.setBackground(background);
                ezb.j(t7Var2, background, null, M, yxbVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final /* synthetic */ void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        m41.b0(this.y1).G(R.raw.chats_archived, 5000, hi6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(cyb.s8);
                int e02 = e0(cyb.t8);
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
                            cyb.F1(t7Var.getBackground(), e02, true);
                        }
                    }
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    public final /* synthetic */ void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new ooa(this, (byte) 14));
            return;
        }
        vqa vqaVar = this.K;
        if (vqaVar != null) {
            vqaVar.f();
        }
        dsa dsaVar = this.N;
        if (dsaVar != null) {
            dsaVar.f();
        }
        dsa dsaVar2 = this.O;
        if (dsaVar2 != null) {
            dsaVar2.f();
        }
        esa esaVar = this.M;
        if (esaVar != null) {
            esaVar.X(false);
        }
        dsa dsaVar3 = this.P;
        if (dsaVar3 != null) {
            dsaVar3.f();
        }
        zra zraVar = this.Q;
        if (zraVar != null) {
            zraVar.f();
        }
        fra fraVar = this.R;
        if (fraVar != null) {
            fraVar.f();
        }
        yqa yqaVar = this.f0;
        if (yqaVar != null) {
            yqaVar.f();
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            ((psa) it.next()).c.f();
        }
    }

    public boolean I() {
        return this instanceof al5;
    }

    public final void I0(int i, long j) {
        qfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        vfb vfbVar = (vfb) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = lj7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = vfbVar.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(kra kraVar, boolean z) {
        boolean z3 = kraVar.b && this.d;
        kf9 fastScroll = kraVar.h.getFastScroll();
        ObjectAnimator objectAnimator = kraVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            kraVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<kf9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new fj4(fastScroll));
                kraVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<kf9, Float>) property, fastScroll.getAlpha(), 1.0f);
            kraVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final void J() {
        lpa lpaVar = this.b0;
        if (lpaVar != null && lpaVar.h()) {
            f39 currentPage = lpaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            lpaVar.m(false, false);
        }
        ppa ppaVar = this.c0;
        if (ppaVar == null || !ppaVar.f) {
            return;
        }
        v1(false);
    }

    public final void J0(int i, String str, long j) {
        qfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((vfb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = lj7.s1(i2).j1(A.b);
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
                int i = cyb.t8;
                wv9 c0 = cyb.c0(e0(i), 5, -1);
                azb M = ezb.M(i);
                t7Var.setBackground(c0);
                ezb.j(t7Var, c0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        kra[] kraVarArr = this.n0;
        motionEvent.offsetLocation(x - kraVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - kraVarArr[0].getY()) - kraVarArr[0].h.getFastScroll().getY());
        return kraVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        if (j != 0 || u0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = y2[i];
            fsa[] fsaVarArr = this.w1;
            if (fsaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (si3.B(j2)) {
                return;
            }
            fsaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = fsaVarArr[i2].q;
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
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new zt6(this, fsaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void K1() {
        lpa lpaVar = this.b0;
        if (lpaVar != null) {
            int M = bm.M(48.0f) + this.i2;
            rm3 rm3Var = this.S0;
            lpaVar.setPaddingTop(M + (rm3Var != null ? (int) rm3Var.c(bm.M(7.0f)) : 0));
        }
    }

    public final boolean L(int i) {
        fsa[] fsaVarArr = this.x1.n;
        if (fsaVarArr == null) {
            return false;
        }
        fsa[] fsaVarArr2 = this.w1;
        if (i == 0) {
            fsa fsaVar = fsaVarArr2[i];
            if (!fsaVar.h) {
                int[] iArr = fsaVar.f;
                int[] iArr2 = fsaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = fsaVarArr2[i].f;
            int[] iArr4 = fsaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        fsaVarArr2[i].a.addAll(fsaVarArr[i].a);
        fsaVarArr2[i].c.addAll(fsaVarArr[i].c);
        for (Map.Entry entry : fsaVarArr[i].d.entrySet()) {
            fsaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            fsaVarArr2[i].b[i2] = fsaVarArr[i].b[i2].clone();
            fsa fsaVar2 = fsaVarArr2[i];
            int[] iArr5 = fsaVar2.j;
            fsa fsaVar3 = fsaVarArr[i];
            iArr5[i2] = fsaVar3.j[i2];
            fsaVar2.i[i2] = fsaVar3.i[i2];
        }
        fsaVarArr2[i].e.addAll(fsaVarArr[i].e);
        return !fsaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        fsa[] fsaVarArr = this.w1;
        if (i == 0) {
            byte b = fsaVarArr[0].q;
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
        fsaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, fsaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), fsaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        lpa lpaVar;
        ppa ppaVar;
        C(true, true);
        gb9 gb9Var = this.v0;
        if (gb9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((lpaVar = this.b0) == null || !lpaVar.h()) && ((ppaVar = this.c0) == null || !ppaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        gb9Var.setAlpha(f);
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
    public final boolean M(int i, ora oraVar) {
        final ?? r14;
        ora oraVar2;
        ora oraVar3;
        ufb ufbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        kpa kpaVar;
        ?? r13;
        String str;
        c8 c8Var;
        boolean z;
        ora oraVar4;
        c8 c8Var2;
        c8 c8Var3;
        psa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        lj7 s1 = lj7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b = 3;
        byte b2 = 2;
        byte b3 = 0;
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i2 = z1.b;
            oraVar.e2(R.drawable.menu_add_stories, new toa(this, i2, b3), hi6.M0(2131744358, null), false, true);
            h(oraVar, eVar, this.m1, i2);
            oraVar.e2(R.drawable.tabs_reorder, new toa(this, i2, b2), hi6.M0(2131744350, null), false, true);
            oraVar.e2(R.drawable.msg_delete, new toa(this, i2, b), hi6.M0(2131744356, null), true, true);
            oraVar.w0();
            i(oraVar);
            return true;
        }
        byte b4 = 13;
        byte b5 = 5;
        byte b6 = 8;
        if (i == 14) {
            lpa lpaVar = this.b0;
            if (lpaVar != null) {
                f39 currentPage = lpaVar.getCurrentPage();
                u6b u6bVar = currentPage == null ? null : currentPage.e;
                if (u6bVar != null) {
                    long j2 = lpaVar.c;
                    int i3 = lpaVar.b;
                    boolean w = j2 == dlc.h(i3).e() ? true : j2 >= 0 ? false : bf2.w(5, lj7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (u6bVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = oraVar.e2(R.drawable.menu_sort_value, new ty9((Object) u6bVar, (Object) runnableArr, (byte) 28), hi6.M0(2131750146, null), false, false);
                        z = true;
                    }
                    if (lpaVar.b()) {
                        oraVar.e2(R.drawable.menu_folder_add, new ooa(this, (byte) 12), hi6.M0(2131750047, str), false, true);
                        z = true;
                    }
                    if (lpaVar.e.h()) {
                        if (!u6bVar.i().isEmpty() || currentPage.d) {
                            oraVar.e2(R.drawable.tabs_reorder, new ooa(this, b4), hi6.M0(2131749981, str), false, true);
                            oraVar4 = oraVar;
                        } else {
                            oraVar4 = oraVar;
                        }
                        z = true;
                    } else {
                        oraVar4 = oraVar;
                    }
                    if (z) {
                        oraVar4.w0();
                    }
                    c8 B0 = oraVar4.B0(hi6.M0(2131750144, str));
                    c8 B02 = oraVar4.B0(hi6.M0(2131750148, str));
                    c8 B03 = oraVar4.B0(hi6.M0(2131750143, str));
                    c8 B04 = oraVar4.B0(hi6.M0(2131750145, str));
                    if (w) {
                        oraVar4.w0();
                        c8 B05 = oraVar4.B0(hi6.M0(2131750150, str));
                        c8Var3 = oraVar4.B0(hi6.M0(2131750149, str));
                        c8Var2 = B05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    u6b u6bVar2 = u6bVar;
                    dba dbaVar = new dba(c8Var, u6bVar2, B0, B02, B03, B04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = dbaVar;
                    dbaVar.run();
                    j39.l(B0, u6bVar2, runnableArr[0], 1);
                    j39.l(B02, u6bVar2, runnableArr[0], 2);
                    j39.l(B03, u6bVar2, runnableArr[0], 4);
                    j39.l(B04, u6bVar2, runnableArr[0], 8);
                    if (w) {
                        j39.l(c8Var4, u6bVar2, runnableArr[0], 256);
                        j39.l(c8Var5, u6bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (kpaVar = this.a0) == null) {
            byte b7 = 11;
            if (i == 11) {
                oraVar.e2(R.drawable.msg_discussion, new ooa(this, (byte) 9), hi6.M0(2131745504, null), false, true);
                oraVar.w0();
                oraVar.e2(R.drawable.msg_home, new ooa(this, (byte) 10), hi6.M0(2131754383, null), false, true);
                oraVar.e2(R.drawable.msg_delete, new ooa(this, b7), hi6.M0(2131751549, null), false, true);
                return true;
            }
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                oraVar2 = oraVar;
                oraVar2.e2(R.drawable.menu_album_add, new ooa(this, (byte) 3), hi6.M0(2131744367, null), false, true);
                oraVar2.w0();
            } else {
                oraVar2 = oraVar;
                r14 = 1;
            }
            i(oraVar2);
            if (si3.B(j)) {
                return r14;
            }
            if (X1 != null && X1.bot) {
                return r14;
            }
            oraVar2.e2(R.drawable.msg_calendar2, new toa(this, i, r14), hi6.M0(2131752617, null), false, true);
            if (this.g1 == null || w0() || (M0 = lj7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                oraVar3 = oraVar;
            } else {
                oraVar3 = oraVar;
                oraVar3.e2(R.drawable.msg_archive, new ooa(this, (byte) 4), hi6.M0(2131747452, null), false, true);
            }
            fsa[] fsaVarArr = this.w1;
            if (!m0) {
                fsa fsaVar = fsaVarArr[0];
                if (!fsaVar.w || !fsaVar.v) {
                    boolean[] zArr = fsaVar.i;
                    if (zArr[0] && zArr[r14] && fsaVar.l) {
                        return r14;
                    }
                }
            }
            oraVar3.w0();
            final c8 B06 = oraVar3.B0(hi6.M0(2131748371, null));
            final c8 B07 = oraVar3.B0(hi6.M0(2131748370, null));
            if (!m0) {
                final byte b8 = 0;
                byte b9 = fsaVarArr[0].q;
                B06.setChecked((b9 == 0 || b9 == r14) ? r14 : false);
                byte b10 = fsaVarArr[0].q;
                B07.setChecked((b10 == 0 || b10 == 2) ? r14 : false);
                B06.setOnClickListener(new View.OnClickListener(this) { // from class: voa
                    public final /* synthetic */ qsa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b8;
                        final c8 c8Var6 = B07;
                        final c8 c8Var7 = B06;
                        final qsa qsaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                qsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: yoa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b13 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        qsa qsaVar2 = qsaVar;
                                        switch (b13) {
                                            case 0:
                                                qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                qsaVar2.y();
                                                break;
                                            default:
                                                qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                qsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                qsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: yoa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        qsa qsaVar2 = qsaVar;
                                        switch (b132) {
                                            case 0:
                                                qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                qsaVar2.y();
                                                break;
                                            default:
                                                qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                qsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                B07.setOnClickListener(new View.OnClickListener(this) { // from class: voa
                    public final /* synthetic */ qsa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = r14;
                        final c8 c8Var6 = B06;
                        final c8 c8Var7 = B07;
                        final qsa qsaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                qsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: yoa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        qsa qsaVar2 = qsaVar;
                                        switch (b132) {
                                            case 0:
                                                qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                qsaVar2.y();
                                                break;
                                            default:
                                                qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                qsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                qsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: yoa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        qsa qsaVar2 = qsaVar;
                                        switch (b132) {
                                            case 0:
                                                qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                qsaVar2.y();
                                                break;
                                            default:
                                                qsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                qsaVar2.y();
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
            final nsa A1 = A1(i);
            if (A1 != null && (ufbVar = A1.s) != null) {
                B06.setChecked(ufbVar.n);
                B07.setChecked(A1.s.o);
            }
            final byte b11 = 0;
            B06.setOnClickListener(new View.OnClickListener(this) { // from class: uoa
                public final /* synthetic */ qsa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b12 = b11;
                    final nsa nsaVar = A1;
                    final c8 c8Var6 = B07;
                    final c8 c8Var7 = B06;
                    qsa qsaVar = this.b;
                    switch (b12) {
                        case 0:
                            final byte b13 = 0;
                            qsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: woa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ufb ufbVar2;
                                    ufb ufbVar3;
                                    byte b14 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    nsa nsaVar2 = nsaVar;
                                    switch (b14) {
                                        case 0:
                                            if (nsaVar2 != null && (ufbVar2 = nsaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                ufbVar2.n = z3;
                                                ufbVar2.o = z4;
                                                ufbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (nsaVar2 != null && (ufbVar3 = nsaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                ufbVar3.n = z5;
                                                ufbVar3.o = z6;
                                                ufbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            qsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: woa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ufb ufbVar2;
                                    ufb ufbVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    nsa nsaVar2 = nsaVar;
                                    switch (b142) {
                                        case 0:
                                            if (nsaVar2 != null && (ufbVar2 = nsaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                ufbVar2.n = z3;
                                                ufbVar2.o = z4;
                                                ufbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (nsaVar2 != null && (ufbVar3 = nsaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                ufbVar3.n = z5;
                                                ufbVar3.o = z6;
                                                ufbVar3.d(true);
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
            B07.setOnClickListener(new View.OnClickListener(this) { // from class: uoa
                public final /* synthetic */ qsa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b122 = b12;
                    final nsa nsaVar = A1;
                    final c8 c8Var6 = B06;
                    final c8 c8Var7 = B07;
                    qsa qsaVar = this.b;
                    switch (b122) {
                        case 0:
                            final byte b13 = 0;
                            qsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: woa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ufb ufbVar2;
                                    ufb ufbVar3;
                                    byte b142 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    nsa nsaVar2 = nsaVar;
                                    switch (b142) {
                                        case 0:
                                            if (nsaVar2 != null && (ufbVar2 = nsaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                ufbVar2.n = z3;
                                                ufbVar2.o = z4;
                                                ufbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (nsaVar2 != null && (ufbVar3 = nsaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                ufbVar3.n = z5;
                                                ufbVar3.o = z6;
                                                ufbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            qsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: woa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ufb ufbVar2;
                                    ufb ufbVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    nsa nsaVar2 = nsaVar;
                                    switch (b142) {
                                        case 0:
                                            if (nsaVar2 != null && (ufbVar2 = nsaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                ufbVar2.n = z3;
                                                ufbVar2.o = z4;
                                                ufbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (nsaVar2 != null && (ufbVar3 = nsaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                ufbVar3.n = z5;
                                                ufbVar3.o = z6;
                                                ufbVar3.d(true);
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
        int itemsCount = kpaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().n4.B2.f()) {
            String M02 = hi6.M0(2131746359, null);
            ooa ooaVar = new ooa(this, b5);
            r13 = 0;
            oraVar.e2(R.drawable.msg_addbot, ooaVar, M02, false, true);
        } else {
            r13 = 0;
        }
        if (itemsCount > 1 && !kpaVar.d()) {
            oraVar.e2(R.drawable.tabs_reorder, new ooa(this, (byte) 6), hi6.M0(2131746332, r13), false, true);
        }
        if (itemsCount > 0) {
            oraVar.e2(R.drawable.msg_select, new ooa(this, (byte) 7), hi6.M0(kpaVar.d() ? 2131746330 : 2131746331, r13), false, true);
        }
        if (!TextUtils.isEmpty(kpaVar.getCurrentLang())) {
            oraVar.e2(R.drawable.msg_delete, new ooa(this, b6), hi6.a0(r13, r13, 2131746333, xdc.F0(kpaVar.getCurrentLang(), r13, r13, false)), true, true);
            return true;
        }
        return true;
    }

    public int M0() {
        return 0;
    }

    public final void M1(kra kraVar) {
        boolean g1 = kraVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                kraVar.h.setSectionsDrawBackground(false);
                tpa tpaVar = kraVar.h;
                tpaVar.setSectionsBackgroundDrawer(new x0a(this, tpaVar, (byte) 6));
            }
            kraVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                kraVar.h.setSectionsDrawBackground(this.h2);
            }
            kraVar.setDrawPageBackground((!this.h2 || g1 || kraVar.F == 15) ? false : true);
        }
        if (kraVar.F != 15) {
            kraVar.setClipToOutline(false);
            kraVar.setBackground(null);
            kraVar.setWallpaper(null);
            return;
        }
        Drawable drawable = kraVar.P;
        if (drawable == null) {
            drawable = kraVar.getBackground();
        }
        Drawable d = jv8.d(drawable, this.y1.getCurrentAccount(), this.m1, cyb.I.o());
        if (this.h2) {
            kraVar.setBackground(null);
            kraVar.setClipToOutline(false);
            kraVar.setWallpaper(d);
        } else {
            kraVar.setWallpaper(null);
            kraVar.setBackground(d);
            kraVar.setOutlineProvider(new sj((byte) 17));
            kraVar.setClipToOutline(true);
        }
    }

    public final void N(int i, dg9 dg9Var, boolean z) {
        qra qraVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((nb6) dg9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    qraVar = null;
                    break;
                } else {
                    if (K0 <= ((qra) arrayList.get(i2)).b) {
                        qraVar = (qra) arrayList.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (qraVar == null) {
                qraVar = (qra) o40.h(1, arrayList);
            }
            if (qraVar != null) {
                z0(i, qraVar.d, qraVar.b + 1, z);
            }
        }
    }

    public final void N1(kra kraVar) {
        int i = kraVar.F;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = h3f.d(-1, -1.0f, rv7.D1, f, f2, f3, f3);
        d.topMargin = Z(kraVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = kraVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        kraVar.s.setLayoutParams(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        kra[] kraVarArr;
        kra kraVar;
        int i;
        ig9 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                kraVarArr = this.n0;
                if (i2 >= kraVarArr.length) {
                    kraVar = null;
                    break;
                }
                kraVar = kraVarArr[i2];
                if (kraVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (kraVar != null) {
                boolean m0 = m0(kraVar.F);
                float f = this.q1;
                fsa[] fsaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            fsaVarArr[0].g(false);
                        }
                        kraVar.n.setVisibility(8);
                        kraVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new kqa(this, kraVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new nr1(this, z, m0 ? 1 : 0, kraVar));
                    ofFloat.setInterpolator(f73.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                    return;
                }
                this.r1 = false;
                int i3 = this.t1;
                int[] iArr = this.p1;
                iArr[m0 ? 1 : 0] = i3;
                if (!m0) {
                    goa.A(i3);
                } else if (Y(kraVar.F) >= 5) {
                    goa.E(this.t1);
                }
                for (int i4 = 0; i4 < kraVarArr.length; i4++) {
                    kra kraVar2 = kraVarArr[i4];
                    if (kraVar2 != null && kraVar2.h != null && (((i = kraVar2.F) == 0 || m0(i)) && (adapter = kraVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            fsaVarArr[0].g(false);
                        }
                        kraVarArr[i4].n.setVisibility(8);
                        kraVarArr[i4].x.x1(iArr[m0 ? 1 : 0]);
                        kraVarArr[i4].h.d0();
                        kraVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            bm.Y3(kraVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (int i5 = 0; i5 < kraVarArr.length; i5++) {
                    kra kraVar3 = kraVarArr[i5];
                    if (kraVar3.F == this.s1) {
                        View m = kraVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        kra kraVar4 = kraVarArr[i5];
                        kraVar4.x.g1(this.s, (-kraVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            kra[] kraVarArr = this.n0;
            if (i >= kraVarArr.length) {
                return;
            }
            int childCount = kraVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = kraVarArr[i].h.getChildAt(i2);
                if (childAt instanceof ioa) {
                    ((ioa) childAt).b(false, z);
                } else if (childAt instanceof tsa) {
                    ((tsa) childAt).i(false, z);
                } else if (childAt instanceof loa) {
                    ((loa) childAt).f(false, z);
                } else if (childAt instanceof eoa) {
                    ((eoa) childAt).e(false, z);
                } else if (childAt instanceof mz2) {
                    ((mz2) childAt).c(false, z);
                } else if (childAt instanceof ki3) {
                    ((ki3) childAt).c0(false, z);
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
        ufb ufbVar;
        ufb ufbVar2;
        this.K1.a();
        yqa yqaVar = this.f0;
        if (yqaVar != null && (ufbVar2 = yqaVar.s) != null && ufbVar2 != null) {
            ufbVar2.z(yqaVar.w);
        }
        jpa jpaVar = this.h0;
        if (jpaVar != null && (ufbVar = jpaVar.s) != null && ufbVar != null) {
            ufbVar.z(jpaVar.w);
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            osa osaVar = ((psa) it.next()).c;
            ufb ufbVar3 = osaVar.s;
            if (ufbVar3 != null && ufbVar3 != null) {
                ufbVar3.z(osaVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        kra[] kraVarArr = this.n0;
        kra kraVar = kraVarArr[1];
        float f2 = 0.0f;
        if (kraVar != null && kraVar.F == 11) {
            f2 = 0.0f + f;
        }
        kra kraVar2 = kraVarArr[0];
        if (kraVar2 != null && kraVar2.F == 11) {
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
        kpa kpaVar;
        if (!o0()) {
            return hi6.M0(2131752992, null);
        }
        if (z && (kpaVar = this.a0) != null) {
            return kpaVar.getBotPreviewsSubtitle();
        }
        yqa yqaVar = this.f0;
        if (yqaVar == null || yqaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < yqaVar.s.i.size(); i3++) {
                ab7 ab7Var = (ab7) yqaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = ab7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (ab7.M4(messageMedia.document)) {
                        i2++;
                    } else if (ab7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return hi6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(hi6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(hi6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, ab7 ab7Var, int i2) {
        String str;
        if (ab7Var == null || this.r1) {
            return;
        }
        ppa ppaVar = this.c0;
        if (ppaVar == null || !ppaVar.f) {
            int i3 = 0;
            i3 = 0;
            if (this.F1) {
                int i4 = 8;
                if (i2 == 8 && !q()) {
                    return;
                }
                char c = ab7.B0(ab7Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0) {
                    sparseArrayArr[c].remove(ab7Var.f1());
                    if (!ab7Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(ab7Var.f1(), ab7Var);
                    if (!ab7Var.s(null, false)) {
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
                if (view instanceof ioa) {
                    ((ioa) view).b(sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0, true);
                } else if (view instanceof usa) {
                    ((usa) view).b(0, sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0, true);
                } else if (view instanceof loa) {
                    ((loa) view).f(sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0, true);
                } else if (view instanceof eoa) {
                    ((eoa) view).e(sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0, true);
                } else if (view instanceof mz2) {
                    ((mz2) view).c(sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0, true);
                } else if (view instanceof tsa) {
                    ((tsa) view).i(sparseArrayArr[c].indexOfKey(ab7Var.f1()) >= 0, true);
                }
            } else {
                vpa vpaVar = this.u1;
                fsa[] fsaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    fsa fsaVar = fsaVarArr[i2];
                    int i5 = i - fsaVar.m;
                    if (i5 >= 0 && i5 < fsaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(fsaVarArr[i2].a, i5, this.m1, this.f1, this.G, vpaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof eoa) {
                        ((eoa) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = fsaVarArr[i2].a.indexOf(ab7Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(io4.t(ab7Var), 0, 0L, 0L, 0L, vpaVar);
                    } else {
                        PhotoViewer.r0().n1(fsaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, vpaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof ioa) {
                        ioa ioaVar = (ioa) view;
                        TLRPC.Document F0 = ab7Var.F0();
                        if (ioaVar.H) {
                            if (ab7Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = fsaVarArr[i2].a.indexOf(ab7Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(io4.t(ab7Var), 0, 0L, 0L, 0L, vpaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(fsaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, vpaVar);
                                    return;
                                }
                            }
                            bm.t2(ab7Var, eVar.getParentActivity(), eVar);
                        } else if (ioaVar.G) {
                            eVar.getFileLoader().g(F0);
                            ioaVar.f(true);
                        } else {
                            ab7 message = ioaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Z(F0, message, 0, 0);
                            ioaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = ab7.o1(ab7Var.k) != null ? ab7.o1(ab7Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.I1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(ab7Var) == null) {
                                    eVar.createArticleViewer(false).L(ab7Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                jy3.D0(eVar, ab7Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((loa) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            c1(str);
                        }
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                } else if (m0(i2)) {
                    nsa A1 = A1(i2);
                    ufb ufbVar = A1 != null ? A1.s : null;
                    if (ufbVar == null) {
                        return;
                    }
                    nmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int f1 = ab7Var.f1();
                    jgb a = jgb.a(this.n0[0].h);
                    a.e = new tn9(ufbVar, (byte) 29);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = bm.M(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, f1, ufbVar, a);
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
        kra kraVar = this.n0[1];
        byte b = 0;
        boolean z = kraVar != null && kraVar.F == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new zoa(this, z, b)).setDuration(420L).setInterpolator(f73.h).start();
    }

    public final kra R(int i) {
        int i2 = 0;
        while (true) {
            kra[] kraVarArr = this.n0;
            if (i2 >= kraVarArr.length) {
                return null;
            }
            kra kraVar = kraVarArr[i2];
            if (kraVar != null && kraVar.F == i) {
                return kraVar;
            }
            i2++;
        }
    }

    public final boolean R0(ab7 ab7Var, View view, int i, boolean z) {
        ppa ppaVar;
        final TL_stories.StoryItem storyItem;
        yqa yqaVar;
        ufb ufbVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && ab7Var != null && ((ppaVar = this.c0) == null || !ppaVar.f)) {
                bm.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(x0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = ab7.B0(ab7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(ab7Var.f1(), ab7Var);
                    if (!ab7Var.s(null, false)) {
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
                    if (view instanceof ioa) {
                        ((ioa) view).b(true, true);
                    } else if (view instanceof usa) {
                        ((usa) view).b(i, true, true);
                    } else if (view instanceof loa) {
                        ((loa) view).f(true, true);
                    } else if (view instanceof eoa) {
                        ((eoa) view).e(true, true);
                    } else if (view instanceof mz2) {
                        ((mz2) view).c(true, true);
                    } else if (view instanceof tsa) {
                        ((tsa) view).i(true, true);
                    }
                    if (!this.F1) {
                        p1(true);
                    }
                    N0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
                if (view instanceof tsa) {
                    tsa tsaVar = (tsa) view;
                    tsaVar.k(tsaVar.r, tsaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = ab7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean x0 = x0(getClosestTab());
                    s06 L = s06.L(eVar, view);
                    s06 M = L.M();
                    M.b(R.drawable.ic_ab_back, hi6.M0(2131753742, null), new uo1(L, b), false);
                    M.k();
                    s06.e(M, getStoriesController().A(j, true), hashSet, true, new eq9((Object) this, (Object) storyItem2, L, (byte) 24), new tv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, hi6.M0(2131744365, null), new j20(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, hi6.M0(2131744349, null), new pla((Object) this, (Object) ab7Var, (Object) view, i, (byte) 4), false);
                    final byte b3 = 3;
                    if (x0) {
                        int x1 = x1(getClosestTab());
                        String v = getStoriesController().v(x1, j);
                        L.b(R.drawable.tabs_reorder, hi6.M0(2131744350, null), new toa(this, x1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, hi6.M0(2131744351, null), new pla((Object) this, x1, (Object) storyItem, (Object) v, (byte) 5), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (yqaVar = this.f0) != null && (ufbVar = yqaVar.s) != null) {
                            if (ufbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, hi6.M0(2131744347, null), new Runnable(this) { // from class: bpa
                                    public final /* synthetic */ qsa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        qsa qsaVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qsaVar.I1, qsaVar.getContext());
                                                String M0 = hi6.M0(2131751446, null);
                                                de deVar = alertDialog$Builder.a;
                                                deVar.S = M0;
                                                deVar.U = hi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(hi6.M0(2131751557, null), new fpa(qsaVar, storyItem3));
                                                alertDialog$Builder.g(hi6.M0(2131752564, null), new jja((byte) 6));
                                                deVar.show();
                                                deVar.i();
                                                break;
                                            case 1:
                                                qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                qsaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, hi6.M0(2131744352, null), new Runnable(this) { // from class: bpa
                                    public final /* synthetic */ qsa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        qsa qsaVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qsaVar.I1, qsaVar.getContext());
                                                String M0 = hi6.M0(2131751446, null);
                                                de deVar = alertDialog$Builder.a;
                                                deVar.S = M0;
                                                deVar.U = hi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(hi6.M0(2131751557, null), new fpa(qsaVar, storyItem3));
                                                alertDialog$Builder.g(hi6.M0(2131752564, null), new jja((byte) 6));
                                                deVar.show();
                                                deVar.i();
                                                break;
                                            case 1:
                                                qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                qsaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, hi6.M0(2131744357, null), new Runnable(this) { // from class: bpa
                            public final /* synthetic */ qsa b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                qsa qsaVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qsaVar.I1, qsaVar.getContext());
                                        String M0 = hi6.M0(2131751446, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = hi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(hi6.M0(2131751557, null), new fpa(qsaVar, storyItem3));
                                        alertDialog$Builder.g(hi6.M0(2131752564, null), new jja((byte) 6));
                                        deVar.show();
                                        deVar.i();
                                        break;
                                    case 1:
                                        qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        qsaVar.G0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, hi6.M0(2131751557, null), new Runnable(this) { // from class: bpa
                        public final /* synthetic */ qsa b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            qsa qsaVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qsaVar.I1, qsaVar.getContext());
                                    String M0 = hi6.M0(2131751446, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = hi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(hi6.M0(2131751557, null), new fpa(qsaVar, storyItem3));
                                    alertDialog$Builder.g(hi6.M0(2131752564, null), new jja((byte) 6));
                                    deVar.show();
                                    deVar.i();
                                    break;
                                case 1:
                                    qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    qsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    qsaVar.G0(storyItem3);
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
        ufb ufbVar;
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
            ab7 ab7Var = (ab7) sparseArrayArr[0].valueAt(i);
            yqa yqaVar = this.f0;
            if (yqaVar != null && (ufbVar = yqaVar.s) != null && !ufbVar.m(ab7Var.f1())) {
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
        lpa lpaVar;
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
        isa isaVar;
        lqa lqaVar = this.L0;
        if (lqaVar == null) {
            return;
        }
        boolean z12 = !this.G1.t() ? false : z;
        boolean z13 = (this.W == null || (isaVar = this.x1) == null || !isaVar.f) ? false : true;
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
        int i14 = ((si3.D(j) || si3.y(j)) && !si3.B(j) && (((userFull = this.h1) != null && userFull.stories_pinned_available) || (((chatFull = this.g1) != null && chatFull.stories_pinned_available) || w0())) && l0()) ? i : 0;
        lpa lpaVar2 = this.b0;
        int i15 = i13;
        boolean z15 = (lpaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z16 = z12;
                int i17 = this.W1 == lqaVar.p0 ? i : 0;
                boolean z17 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z17 == lqaVar.e(8) ? i18 + 1 : i18;
                if (z14 != lqaVar.e(13)) {
                    i2++;
                }
                if (u0() != lqaVar.e(8)) {
                    i2++;
                }
                if (z15 == lqaVar.e(14) || (lpaVar2 != null && z15 && this.V1 != lpaVar2.getLastEmojisHash())) {
                    i2++;
                }
                w0 = w0();
                int i19 = 14;
                cra craVar = this.d0;
                int[] iArr2 = this.a1;
                if (w0) {
                    z3 = z15;
                    int i20 = i2;
                    int i21 = (craVar.d == null ? i : false) == lqaVar.e(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z10 = i;
                        i8 = 0;
                    } else {
                        z10 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z10 == lqaVar.e(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z11 = i;
                        i9 = z11;
                    } else {
                        i9 = i;
                        z11 = false;
                    }
                    int i24 = i23;
                    int i25 = z11 == lqaVar.e(i9) ? i24 + 1 : i24;
                    if (si3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == lqaVar.e(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == lqaVar.e(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == lqaVar.e(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == lqaVar.e(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == lqaVar.e(6) ? i30 + 1 : i30;
                    boolean z18 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z18 != lqaVar.e(10) ? i32 + 1 : i32;
                    z4 = k0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z5 = z18;
                    if (z4 != lqaVar.e(11)) {
                        i2++;
                    }
                    if (z13 != lqaVar.e(12)) {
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
                        TransitionManager.beginDelayedTransition(lqaVar.getTabsContainer(), transitionSet);
                        lqaVar.V = lqaVar.w;
                        lqaVar.W = lqaVar.x;
                    } else {
                        iArr = iArr2;
                        z6 = z13;
                    }
                    SparseArray g = lqaVar.g();
                    if (i2 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (u0()) {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                        arrayList.add(new Pair(8, hi6.M0(2131746277, null)));
                        lqaVar.c0 = (short) 420;
                    } else {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, hi6.M0(2131746334, str)));
                    } else if ((si3.D(j) || si3.y(j)) && !si3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || w0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, hi6.M0(2131746369, null)));
                            lqaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, hi6.M0(2131746277, null)));
                            if (w0()) {
                                arrayList.add(new Pair(9, hi6.M0(2131746369, null)));
                            }
                        }
                    }
                    if (z3) {
                        String M02 = hi6.M0(2131746318, null);
                        HashMap hashMap = j39.a0;
                        u6b u6bVar = lpaVar2.d;
                        Object obj2 = "";
                        if (u6bVar == null) {
                            lpaVar = lpaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = u6bVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = g;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(dlc.t0), Long.valueOf(lpaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (u6bVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                lpaVar = lpaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    lpaVar = lpaVar2;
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
                                    lpaVar2 = lpaVar;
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
                                    this.V1 = lpaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.V1 = lpaVar.getLastEmojisHash();
                            }
                        }
                        z9 = z6;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.V1 = lpaVar.getLastEmojisHash();
                    } else {
                        sparseArray = g;
                        num = 4;
                        i3 = i12;
                        z9 = z6;
                    }
                    if (z7) {
                        arrayList.add(new Pair(13, hi6.M0(2131746334, null)));
                    }
                    int i35 = 2131745047;
                    if (!w0()) {
                        if (z8) {
                            str3 = null;
                            arrayList.add(new Pair(11, hi6.M0(2131745547, null)));
                        } else {
                            str3 = null;
                        }
                        if (craVar.d != null) {
                            arrayList.add(new Pair(7, hi6.M0(2131749150, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && craVar.d == null) {
                                arrayList.add(new Pair(0, hi6.M0(2131745040, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, hi6.M0(2131745041, null)));
                                if (z9) {
                                    arrayList.add(new Pair(12, hi6.M0(2131745533, str4)));
                                    lj7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, hi6.M0(2131745048, null)));
                                } else {
                                    str5 = null;
                                }
                                if (si3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, hi6.M0(2131745044, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, hi6.M0(2131745039, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, hi6.M0(2131745037, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, hi6.M0(2131745039, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, hi6.M0(2131745036, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, hi6.M0(2131745047, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, hi6.M0(2131745046, str5)));
                                }
                                if (z5) {
                                    arrayList.add(new Pair(10, hi6.M0(i3 > 0 ? 2131744952 : 2131744948, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z9) {
                        }
                        if (iArr[1] <= 0) {
                        }
                        if (si3.B(j)) {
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
                    if (lqaVar.p0) {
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
                                        M0 = hi6.M0(2131745040, null);
                                    } else if (i36 == 1) {
                                        M0 = hi6.M0(2131745048, null);
                                    } else if (i36 == 2) {
                                        M0 = hi6.M0(2131745036, null);
                                    } else if (i36 == 3) {
                                        M0 = hi6.M0(2131745044, null);
                                    } else if (i36 == 4) {
                                        M0 = hi6.M0(2131745039, null);
                                    } else if (i36 == 5) {
                                        M0 = hi6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = hi6.M0(2131746277, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = hi6.M0(2131746318, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i35 = 2131745047;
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
                                if (lqaVar.e(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    lqaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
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
                this.W1 = lqaVar.p0;
                lqaVar.c();
                W0();
                D();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z162 = z12;
        if (this.W1 == lqaVar.p0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z17 == lqaVar.e(8)) {
        }
        if (z14 != lqaVar.e(13)) {
        }
        if (u0() != lqaVar.e(8)) {
        }
        if (z15 == lqaVar.e(14)) {
        }
        i2++;
        w0 = w0();
        int i192 = 14;
        cra craVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (w0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.W1 = lqaVar.p0;
        lqaVar.c();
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
        kra[] kraVarArr = this.n0;
        if (f != 1.0f || kraVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                kraVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                kraVarArr[1].setTranslationX(kraVarArr[0].getMeasuredWidth() - (kraVarArr[0].getMeasuredWidth() * f));
            } else {
                kraVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                kraVarArr[1].setTranslationX((kraVarArr[0].getMeasuredWidth() * f) - kraVarArr[0].getMeasuredWidth());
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
                kra kraVar = kraVarArr[0];
                kraVarArr[0] = kraVarArr[1];
                kraVarArr[1] = kraVar;
                kraVar.setVisibility(8);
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
        kra[] kraVarArr = this.n0;
        kra kraVar = kraVarArr[0];
        if (kraVar == null) {
            return null;
        }
        int i = kraVar.F;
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
                goa.A(T);
            } else if (Y(kraVarArr[0].F) >= 5 || x0(kraVarArr[0].F)) {
                goa.E(T);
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
        kra[] kraVarArr = this.n0;
        kra kraVar = kraVarArr[0];
        if (kraVar == null) {
            return null;
        }
        if (this.n1 && m0(kraVar.F)) {
            return null;
        }
        int i = kraVarArr[0].F;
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
                goa.A(T);
            } else if (Y(kraVarArr[0].F) >= 5 || x0(kraVarArr[0].F)) {
                goa.E(T);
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
        kra[] kraVarArr = this.n0;
        kra kraVar = kraVarArr[1];
        if (kraVar != null && h0(kraVar.F)) {
            f2 = 0.0f + f;
        }
        kra kraVar2 = kraVarArr[0];
        return (kraVar2 == null || !h0(kraVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public void W0() {
        boolean z = w0() || n0();
        lsa lsaVar = this.h0.x;
        if (lsaVar != null) {
            lsaVar.b(z && getClosestTab() == 9);
        }
        lsa lsaVar2 = this.f0.x;
        if (lsaVar2 != null) {
            lsaVar2.b(z && getClosestTab() == 8);
        }
        for (psa psaVar : this.r2.values()) {
            osa osaVar = psaVar.c;
            if (osaVar.s != null) {
                osaVar.x.b(z && getClosestTab() == psaVar.a);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            iqa iqaVar = this.M0;
            t7Var.setSearchFieldHint(hi6.M0((iqaVar != null && iqaVar.a() && getSelectedTab() == 11) ? 2131745508 : 2131745476, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        kra[] kraVarArr = this.n0;
        kra kraVar = kraVarArr[1];
        if (kraVar != null && t0(kraVar.F) && kraVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        kra kraVar2 = kraVarArr[0];
        return (kraVar2 == null || !t0(kraVar2.F) || kraVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        nsa A1;
        ufb ufbVar;
        if (!m0(i) || (A1 = A1(i)) == null || (ufbVar = A1.s) == null) {
            return 0;
        }
        return ufbVar.g();
    }

    public final void Y0(int i, long j, e eVar) {
        new iba(eVar, j, this.p1[1], new qt7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        ppa ppaVar = this.c0;
        return (int) ((ppaVar == null || !(x0(i) || i == 8)) ? 0.0f : ppaVar.getVisibilityFactor() * bm.M(40.0f));
    }

    public final void Z0(int i, long j, e eVar) {
        dk.s0(eVar, hi6.M0(2131751557, null), bm.V2(hi6.a0(null, null, 2131744355, getStoriesController().v(i, j))), hi6.M0(2131751557, null), true, new ld2((Object) this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        yxb resourceProvider = eVar.getResourceProvider();
        fg fgVar = new fg((Object) this, j, i, (byte) 6);
        Pattern pattern = dk.a;
        dk.O(context, eVar, hi6.M0(2131744342, null), hi6.M0(2131744341, null), hi6.M0(2131744340, null), v, 12, hi6.M0(2131745920, null), resourceProvider, fgVar);
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.ui));
        hashSet.add(Integer.valueOf(cyb.X5));
        hashSet.add(Integer.valueOf(cyb.si));
        hashSet.add(Integer.valueOf(cyb.ti));
        hashSet.add(Integer.valueOf(cyb.E6));
        hashSet.add(Integer.valueOf(cyb.D6));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.kj));
        hashSet.add(Integer.valueOf(cyb.ri));
        hashSet.add(Integer.valueOf(cyb.u6));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.T8));
        hashSet.add(Integer.valueOf(cyb.R8));
        hashSet.add(Integer.valueOf(cyb.s6));
        hashSet.add(Integer.valueOf(cyb.g6));
        hashSet.add(Integer.valueOf(cyb.di));
        hashSet.add(Integer.valueOf(cyb.Y6));
        hashSet.add(Integer.valueOf(cyb.Z6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.r7));
        hashSet.add(Integer.valueOf(cyb.n7));
        hashSet.add(Integer.valueOf(cyb.q7));
        hashSet.add(Integer.valueOf(cyb.Vd));
        hashSet.add(Integer.valueOf(cyb.hd));
    }

    public final void b1(int i, boolean z) {
        kra[] kraVarArr = this.n0;
        if (kraVarArr[0].F == i) {
            return;
        }
        kra kraVar = kraVarArr[1];
        kraVar.F = i;
        kraVar.setVisibility(0);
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
            kra[] kraVarArr = this.n0;
            if (i2 >= kraVarArr.length) {
                break;
            }
            kra kraVar = kraVarArr[i2];
            if (kraVar != null) {
                int i4 = kraVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = kraVarArr[i2].getTranslationX();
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
            kra[] kraVarArr = this.n0;
            if (i2 >= kraVarArr.length) {
                return f;
            }
            kra kraVar = kraVarArr[i2];
            if (kraVar != null) {
                int i3 = kraVar.F;
                if ((z && i == 8 && x0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(kraVarArr[i2].getTranslationX() / getWidth())) + f;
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
    @Override // nv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tpa tpaVar;
        ab7 ab7Var;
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
        vqa vqaVar;
        tpa tpaVar2;
        int i7;
        int i8;
        tpa tpaVar3;
        int i9 = rv7.X;
        cg9 cg9Var = this.R;
        cg9 cg9Var2 = this.P;
        esa esaVar = this.M;
        cg9 cg9Var3 = this.O;
        cg9 cg9Var4 = this.N;
        e eVar = this.y1;
        zra zraVar = this.Q;
        vqa vqaVar2 = this.K;
        long j = this.m1;
        kra[] kraVarArr = this.n0;
        fsa[] fsaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != fsaVarArr[intValue3].p) {
                if (this.x1 == null || !fsaVarArr[intValue3].a.isEmpty() || fsaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    cg9Var = vqaVar2;
                } else if (intValue3 == 1) {
                    cg9Var = cg9Var4;
                } else if (intValue3 == 2) {
                    cg9Var = cg9Var3;
                } else if (intValue3 == 3) {
                    cg9Var = esaVar;
                } else if (intValue3 == 4) {
                    cg9Var = cg9Var2;
                } else if (intValue3 != 5) {
                    cg9Var = intValue3 == 15 ? zraVar : null;
                }
                if (cg9Var != null) {
                    for (int i10 = 0; i10 < kraVarArr.length; i10++) {
                        kra kraVar = kraVarArr[i10];
                        if (kraVar != null && (tpaVar2 = kraVar.h) != null && tpaVar2.getAdapter() == cg9Var) {
                            kraVarArr[i10].h.H0();
                        }
                    }
                    cg9Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = si3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                fsaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                cg9Var = vqaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                cg9Var = cg9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                cg9Var = cg9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                cg9Var = esaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                cg9Var = cg9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                cg9Var = zraVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                cg9Var = null;
            }
            int size2 = fsaVarArr[i7].a.size();
            if (cg9Var != null) {
                i8 = cg9Var.b();
                if (cg9Var instanceof yf9) {
                    ((yf9) cg9Var).L();
                }
            } else {
                i8 = 0;
            }
            fsaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    ab7 ab7Var2 = (ab7) arrayList.get(size3);
                    if (fsaVarArr[i7].a(ab7Var2, i11, r13, B)) {
                        sparseBooleanArray.put(ab7Var2.f1(), r13);
                        fsa fsaVar = fsaVarArr[i7];
                        int i12 = fsaVar.m - r13;
                        fsaVar.m = i12;
                        if (i12 < 0) {
                            fsaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                fsaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                fsa fsaVar2 = fsaVarArr[i7];
                if (fsaVar2.l) {
                    fsaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    ab7 ab7Var3 = (ab7) arrayList.get(i13);
                    if (fsaVarArr[i7].a(ab7Var3, i11, r12, B)) {
                        sparseBooleanArray.put(ab7Var3.f1(), true);
                        fsa fsaVar3 = fsaVarArr[i7];
                        int i14 = fsaVar3.n - 1;
                        fsaVar3.n = i14;
                        if (i14 < 0) {
                            fsaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                fsa fsaVar4 = fsaVarArr[i7];
                if (fsaVar4.o && fsaVar4.a.size() > 0) {
                    fsa fsaVar5 = fsaVarArr[i7];
                    fsaVar5.k = ((ab7) fsaVar5.a.get(0)).f1();
                }
                fsaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                fsa fsaVar6 = fsaVarArr[i7];
                if (fsaVar6.i[i11]) {
                    int size4 = fsaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += fsaVarArr[i7].m;
                    }
                    fsaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                fsa fsaVar7 = fsaVarArr[i7];
                if (fsaVar7.i[i11] && this.f1 != 0) {
                    fsaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, fsaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), fsaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (cg9Var != null) {
                tpa tpaVar4 = null;
                for (int i16 = 0; i16 < kraVarArr.length; i16++) {
                    kra kraVar2 = kraVarArr[i16];
                    if (kraVar2 != null && (tpaVar3 = kraVar2.h) != null && tpaVar3.getAdapter() == cg9Var) {
                        tpa tpaVar5 = kraVarArr[i16].h;
                        tpaVar5.H0();
                        tpaVar4 = tpaVar5;
                    }
                }
                int b = cg9Var.b();
                if (cg9Var != vqaVar2) {
                    try {
                        cg9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (vqaVar2.b() == i8) {
                    bm.Y3(tpaVar4);
                } else {
                    vqaVar2.f();
                }
                if (!fsaVarArr[i15].a.isEmpty() || fsaVarArr[i15].g) {
                    if (tpaVar4 != null && (cg9Var == vqaVar2 || b >= i8)) {
                        j(tpaVar4, i8, sparseBooleanArray);
                    }
                } else if (tpaVar4 != null) {
                    j(tpaVar4, i8, sparseBooleanArray);
                }
                if (tpaVar4 != null && !fsaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (kraVarArr[i17].F == 0) {
                                ((nb6) tpaVar4.getLayoutManager()).g1(vqaVar2.L(0), 0);
                            }
                        }
                    } else {
                        i1();
                    }
                }
            }
            fsa fsaVar8 = fsaVarArr[i15];
            if (fsaVar8.o) {
                if (fsaVar8.a.size() == 0) {
                    L0(i15);
                } else {
                    fsaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == rv7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat M0 = si3.y(j) ? eVar.getMessagesController().M0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (bf2.T(M0)) {
                if (longValue2 == 0 && this.f1 != 0) {
                    i5 = 1;
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    size = arrayList2.size();
                    int i18 = -1;
                    i6 = 0;
                    z4 = false;
                    while (true) {
                        vqaVar = vqaVar2;
                        if (i6 < size) {
                            break;
                        }
                        int i19 = 0;
                        while (i19 < fsaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (fsaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
                                i18 = i19;
                                z4 = true;
                            }
                            i19++;
                            arrayList2 = arrayList3;
                        }
                        i6++;
                        vqaVar2 = vqaVar;
                    }
                    if (z4) {
                        this.e1 = true;
                        if (vqaVar != null) {
                            vqaVar.f();
                        }
                        if (cg9Var4 != null) {
                            cg9Var4.f();
                        }
                        if (cg9Var3 != null) {
                            cg9Var3.f();
                        }
                        if (esaVar != null) {
                            esaVar.X(false);
                        }
                        if (cg9Var2 != null) {
                            cg9Var2.f();
                        }
                        if (zraVar != null) {
                            zraVar.f();
                        }
                        if (cg9Var != null) {
                            cg9Var.f();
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
                vqaVar = vqaVar2;
                if (i6 < size) {
                }
                i6++;
                vqaVar2 = vqaVar;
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
            boolean B3 = si3.B(j);
            int i20 = 0;
            boolean z5 = false;
            while (i20 < arrayList4.size()) {
                ab7 ab7Var4 = (ab7) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (ab7.o1(ab7Var4.k) == null || ab7Var4.q5()) {
                    i4 = i20;
                } else {
                    int h0 = py6.h0(ab7Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    fsa fsaVar9 = fsaVarArr[h0];
                    if (fsaVar9.l) {
                        z = z5;
                        if (fsaVar9.a(ab7Var4, ab7.B0(ab7Var4.k) == j ? 0 : 1, true, B3)) {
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
                while (i21 < kraVarArr.length) {
                    int i22 = kraVarArr[i21].F;
                    cg9 cg9Var5 = i22 == 0 ? vqaVar2 : i22 == z7 ? cg9Var4 : i22 == 2 ? cg9Var3 : i22 == 3 ? esaVar : i22 == 4 ? cg9Var2 : i22 == 5 ? cg9Var : i22 == 15 ? zraVar : null;
                    if (cg9Var5 != null) {
                        cg9Var5.b();
                        vqaVar2.f();
                        cg9Var4.f();
                        cg9Var3.f();
                        esaVar.X(false);
                        cg9Var2.f();
                        zraVar.f();
                        cg9Var.f();
                    }
                    i21++;
                    z7 = true;
                }
                S1(z7);
                return;
            }
            return;
        }
        if (i == rv7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (fsa fsaVar10 : fsaVarArr) {
                    fsaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = rv7.j2;
        int i25 = rv7.h2;
        int i26 = rv7.i2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((ab7) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < kraVarArr.length; i27++) {
                        int childCount = kraVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = kraVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof eoa) {
                                eoa eoaVar = (eoa) childAt;
                                if (eoaVar.getMessage() != null) {
                                    eoaVar.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i29 = 0; i29 < kraVarArr.length; i29++) {
                kra kraVar3 = kraVarArr[i29];
                if (kraVar3 != null && (tpaVar = kraVar3.h) != null) {
                    int childCount2 = tpaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = kraVarArr[i29].h.getChildAt(i30);
                        if (childAt2 instanceof eoa) {
                            eoa eoaVar2 = (eoa) childAt2;
                            if (eoaVar2.getMessage() != null) {
                                eoaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == rv7.C5) {
            ufb ufbVar = (ufb) objArr[0];
            yqa yqaVar = this.f0;
            if (yqaVar == null || ufbVar != yqaVar.s) {
                jpa jpaVar = this.h0;
                if (jpaVar == null || ufbVar != jpaVar.s) {
                    Iterator it = this.r2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        psa psaVar = (psa) it.next();
                        if (psaVar.c.s == ufbVar) {
                            i3 = psaVar.a;
                            break;
                        }
                    }
                } else {
                    i3 = 9;
                }
            } else {
                i3 = 8;
            }
            kra R = R(i3);
            if (R != null) {
                if (R.b != (ufbVar.g() > 0)) {
                    R.b = ufbVar.g() > 0;
                    I1(R, true);
                }
            }
            if (R != null) {
                bm.s2(R.h);
                if (R.h.getLayoutManager() instanceof nb6) {
                    dg9 dg9Var = R.h;
                    A(R, dg9Var, (nb6) dg9Var.getLayoutManager());
                }
            }
            era eraVar = this.G1;
            if (eraVar != null) {
                eraVar.W();
                return;
            }
            return;
        }
        if (i == rv7.A5) {
            for (kra kraVar4 : kraVarArr) {
                if (kraVar4 != null && kraVar4.h != null && m0(kraVar4.F)) {
                    if (!o0() || kraVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < kraVar4.h.getChildCount(); i31++) {
                            View childAt3 = kraVar4.h.getChildAt(i31);
                            if (childAt3 instanceof tsa) {
                                tsa tsaVar = (tsa) childAt3;
                                io ioVar = tsaVar.O;
                                if (!tsaVar.e0 || (ab7Var = tsaVar.n) == null || (storyItem = ab7Var.l) == null || (storyViews = storyItem.views) == null) {
                                    tsaVar.M = false;
                                    ioVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    tsaVar.M = i32 > 0;
                                    ioVar.t(bm.p0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        bm.s2(kraVar4.h);
                    }
                }
            }
            return;
        }
        if (i == rv7.i3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i33 = rv7.j3;
        bsa bsaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                bsaVar.F(true);
                S1(true);
                z();
                W0();
                return;
            }
            return;
        }
        if (i == rv7.r) {
            bsaVar.F(true);
            return;
        }
        if (i == rv7.J3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == rv7.a4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                cra craVar = this.d0;
                if (craVar != null) {
                    TLRPC.ChatFull chatFull = craVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < craVar.d.participants.participants.size(); i34++) {
                            craVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (kra kraVar5 : kraVarArr) {
                        if (kraVar5.F == 7) {
                            bm.Y3(kraVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == rv7.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < kraVarArr.length; i35++) {
                if (kraVarArr[i35].h.getAdapter() == zraVar) {
                    tpa tpaVar6 = kraVarArr[i35].h;
                    ArrayList arrayList6 = zraVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        ab7 ab7Var5 = (ab7) arrayList6.get(i36);
                        if (ab7Var5 != null && ab7Var5.E1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = ab7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                ab7.h6(tL_messageMediaPoll, pollResults);
                                zraVar.g(i36);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lqa lqaVar = this.L0;
        if (lqaVar != null) {
            canvas.save();
            canvas.translate(lqaVar.getX(), lqaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        hqa hqaVar = this.U0;
        if (hqaVar != null) {
            int i = hqaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(hqaVar.getX(), hqaVar.getY());
                hqaVar.setDrawOverlay(true);
                hqaVar.draw(canvas);
                hqaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof kra) && this.l2 < this.j2) {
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
        kra[] kraVarArr = this.n0;
        float top = kraVarArr[0].getTop();
        ppa ppaVar = this.c0;
        if (ppaVar != null && ((i = kraVarArr[0].F) == 8 || x0(i))) {
            top -= ppaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + bm.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final int e0(int i) {
        yxb yxbVar = this.I1;
        return yxbVar != null ? yxbVar.i(i) : cyb.v0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        yqa yqaVar = this.f0;
        if (yqaVar == null || yqaVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().n4.y2.f()) {
            o40.w(hi6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        ufb ufbVar = yqaVar.s;
        int i = ufbVar.c;
        ArrayList arrayList2 = ufbVar.g;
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
        boolean z4 = arrayList3.size() > lj7.s1(i).n4.y2.f();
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
                ufbVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = lj7.s1(i).j1(ufbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new eh2((byte) 11));
            }
            z3 = z4;
        }
        if (z3) {
            o40.w(hi6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            m41.b0(eVar).I(R.raw.ic_pin, bm.V2(hi6.G(arrayList.size(), "StoriesPinned", new Object[0])), hi6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            o40.w(hi6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), m41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final void f(View view) {
        kra[] kraVarArr = this.n0;
        addView(view, Math.max(indexOfChild(kraVarArr[0]), indexOfChild(kraVarArr[1])) + 1, h3f.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final boolean f1(MotionEvent motionEvent, boolean z) {
        kra kraVar;
        kpa kpaVar;
        int closestTab = getClosestTab();
        lqa lqaVar = this.L0;
        int i = -1;
        int i2 = lqaVar.P.get(lqaVar.n + (z ? 1 : -1), -1);
        ppa ppaVar = this.c0;
        if (ppaVar != null) {
            if (x0(closestTab) || closestTab == 8) {
                ctc ctcVar = ppaVar.b;
                i = ctcVar.c0.get(ctcVar.G + (z ? 1 : -1), -1);
            } else if (x0(i2) || i2 == 8) {
                i = ppaVar.getCurrentAlbumId();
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
                kra[] kraVarArr = this.n0;
                kra kraVar2 = kraVarArr[0];
                if (kraVar2 != null && kraVar2.F == 13 && (kpaVar = this.a0) != null) {
                    ds0 ds0Var = kpaVar.n;
                    if (!z) {
                    }
                }
                kra kraVar3 = kraVarArr[0];
                lpa lpaVar = this.b0;
                if (kraVar3 != null && kraVar3.F == 14 && lpaVar != null) {
                    ds0 ds0Var2 = lpaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (kraVar = kraVarArr[0]) == null || kraVar.F != 13) && ((lpaVar == null || !lpaVar.h()) && (ppaVar == null || !ppaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    lqaVar.setEnabled(false);
                    kra kraVar4 = kraVarArr[1];
                    kraVar4.F = i2;
                    kraVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        kraVarArr[1].setTranslationX(kraVarArr[0].getMeasuredWidth());
                    } else {
                        kraVarArr[1].setTranslationX(-kraVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) hi6.M0(2131746344, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new ip2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) hi6.M0(2131744369, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        ab7 ab7Var;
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
                if (num.intValue() > 0 && (ab7Var = (ab7) sparseArrayArr[i].get(num.intValue())) != null && (message = ab7Var.k) != null && message.noforwards) {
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

    public SparseArray<ab7> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        kra kraVar;
        kra kraVar2;
        ufb ufbVar;
        ufb ufbVar2;
        float f = 1.0f;
        kra[] kraVarArr = this.n0;
        if (kraVarArr != null && (kraVar = kraVarArr[0]) != null && (kraVar2 = kraVarArr[1]) != null && kraVar.w != null && kraVar2.w != null) {
            int i = kraVar.F;
            int i2 = kraVar2.F;
            boolean z = x0(i) || i == 8;
            boolean z3 = x0(i2) || i2 == 8;
            if (z || z3) {
                float visibilityFactor = 1.0f - kraVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - kraVarArr[1].w.getVisibilityFactor();
                nsa A1 = A1(kraVarArr[0].F);
                if (i == 8 || (A1 != null && (ufbVar2 = A1.s) != null && ufbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                nsa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (ufbVar = A12.s) == null || ufbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return bm.U1(visibilityFactor, f, Math.abs(kraVarArr[0].getTranslationX() / kraVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        kra[] kraVarArr = this.n0;
        kra kraVar = kraVarArr[1];
        if (kraVar != null && kraVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return kraVarArr[1].F;
            }
            if (Math.abs(kraVarArr[1].getTranslationX()) < kraVarArr[1].getMeasuredWidth() / 2.0f) {
                return kraVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public dg9 getCurrentListView() {
        wqa wqaVar;
        kra kraVar = this.n0[0];
        int i = kraVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (wqaVar = this.W) == null) ? kraVar.h : wqaVar.a.A0;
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

    public gb9 getSearchOptionsItem() {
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
        ppa ppaVar = this.c0;
        if (ppaVar != null && currentTabId == 8) {
            int currentAlbumId = ppaVar.getCurrentAlbumId();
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
            kra[] kraVarArr = this.n0;
            if (i >= kraVarArr.length) {
                return f;
            }
            kra kraVar = kraVarArr[i];
            if (kraVar != null) {
                f = ((1.0f - Math.abs(kraVar.getTranslationX() / getWidth())) * kraVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<gzb> getThemeDescriptions() {
        ArrayList<gzb> arrayList = new ArrayList<>();
        arrayList.add(new gzb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.t6));
        int i = cyb.t8;
        arrayList.add(new gzb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new gzb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new gzb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = cyb.s8;
        ImageView imageView = this.F0;
        arrayList.add(new gzb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (fzb) null, i2));
        arrayList.add(new gzb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.X5));
        arrayList.add(new gzb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (fzb) null, cyb.pi));
        lqa lqaVar = this.L0;
        arrayList.add(new gzb(lqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.oi));
        arrayList.add(new gzb(lqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.ni));
        arrayList.add(new gzb(lqaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.qi));
        hqa hqaVar = this.U0;
        if (hqaVar != null) {
            arrayList.add(new gzb(hqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (fzb) null, cyb.p7));
            arrayList.add(new gzb(hqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (fzb) null, cyb.o7));
            arrayList.add(new gzb(hqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (fzb) null, cyb.s7));
            arrayList.add(new gzb(hqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (fzb) null, cyb.u7));
        }
        final int i3 = 0;
        while (true) {
            kra[] kraVarArr = this.n0;
            if (i3 >= kraVarArr.length) {
                return arrayList;
            }
            fzb fzbVar = new fzb() { // from class: epa
                @Override // fzb
                public final void b() {
                    kra[] kraVarArr2 = qsa.this.n0;
                    int i4 = i3;
                    tpa tpaVar = kraVarArr2[i4].h;
                    if (tpaVar != null) {
                        int childCount = tpaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = kraVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof usa) {
                                usa usaVar = (usa) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    usaVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof g49) {
                                ((g49) childAt).A(0);
                            } else if (childAt instanceof alc) {
                                ((alc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // fzb
                public final void a(float f) {
                }
            };
            arrayList.add(new gzb(kraVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.m8));
            arrayList.add(new gzb(kraVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.c6));
            arrayList.add(new gzb(kraVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.W6));
            int i4 = cyb.b6;
            arrayList.add(new gzb(kraVarArr[i3].h, 0, new Class[]{mh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (fzb) null, i4));
            arrayList.add(new gzb(kraVarArr[i3].h, 0, new Class[]{alc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fzbVar, cyb.h6));
            arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.I7));
            arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.J7));
            arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.K7));
            arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.L7));
            arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.M7));
            arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.N7));
            arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, fzbVar, cyb.O7));
            int i5 = cyb.c7;
            arrayList.add(new gzb(kraVarArr[i3].h, TLObject.FLAG_13, new Class[]{ioa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i5));
            int i6 = cyb.e7;
            arrayList.add(new gzb(kraVarArr[i3].h, TLObject.FLAG_14, new Class[]{ioa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i6));
            arrayList.add(new gzb(kraVarArr[i3].h, 8, new Class[]{ioa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (fzb) null, cyb.ij));
            arrayList.add(new gzb(kraVarArr[i3].h, 0, new Class[]{mh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (fzb) null, i4));
            arrayList.add(new gzb(kraVarArr[i3].h, TLObject.FLAG_13, new Class[]{eoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i5));
            arrayList.add(new gzb(kraVarArr[i3].h, TLObject.FLAG_14, new Class[]{eoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i6));
            arrayList.add(new gzb(kraVarArr[i3].h, TLObject.FLAG_13, new Class[]{loa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i5));
            arrayList.add(new gzb(kraVarArr[i3].h, TLObject.FLAG_14, new Class[]{loa.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i6));
            arrayList.add(new gzb(kraVarArr[i3].h, TLObject.FLAG_13, new Class[]{usa.class}, (Paint) null, (Drawable[]) null, fzbVar, i5));
            arrayList.add(new gzb(kraVarArr[i3].h, TLObject.FLAG_14, new Class[]{usa.class}, (Paint) null, (Drawable[]) null, fzbVar, i6));
            arrayList.add(new gzb(kraVarArr[i3].h, 0, new Class[]{mz2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (fzb) null, cyb.ui));
            arrayList.add(new gzb(kraVarArr[i3].h, TLObject.FLAG_13, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, fzbVar, i5));
            arrayList.add(new gzb(kraVarArr[i3].h, TLObject.FLAG_14, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, fzbVar, i6));
            arrayList.add(new gzb(kraVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (fzb) null, cyb.V6));
            arrayList.add(new gzb(kraVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.A6));
            arrayList.add(new gzb(kraVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.s6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(ora oraVar, e eVar, long j, int i) {
        String p = j > 0 ? rlc.p(lj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : bf2.K(lj7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        d37.u(sb, lj7.s1(eVar.getCurrentAccount()).P2, "/", p, "/a/");
        sb.append(i);
        oraVar.e2(R.drawable.media_share, new eq9((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 23), hi6.M0(2131744348, null), false, true);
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

    public final void h1(ig9 ig9Var) {
        if (ig9Var instanceof ksa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (ig9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        zra zraVar = this.Q;
        if (ig9Var == zraVar) {
            zraVar.r = null;
        }
    }

    public final void i(ora oraVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = oraVar.e2(R.drawable.msg_zoomin, new Runnable(this) { // from class: xoa
            public final /* synthetic */ qsa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                qsa qsaVar = this.b;
                switch (b2) {
                    case 0:
                        qsaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        qsaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, hi6.M0(2131748368, null), false, false);
        final byte b2 = 1;
        viewArr[1] = oraVar.e2(R.drawable.msg_zoomout, new Runnable(this) { // from class: xoa
            public final /* synthetic */ qsa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                qsa qsaVar = this.b;
                switch (b22) {
                    case 0:
                        qsaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        qsaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, hi6.M0(2131748367, null), false, false);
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
        lpa lpaVar = this.b0;
        if (lpaVar != null && lpaVar.h()) {
            return lpaVar.g();
        }
        ppa ppaVar = this.c0;
        if (ppaVar == null || !ppaVar.f) {
            return false;
        }
        if (ppaVar.a()) {
            return true;
        }
        nsa reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.N1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void i1() {
        int i;
        int i2 = 0;
        while (true) {
            kra[] kraVarArr = this.n0;
            if (i2 >= kraVarArr.length) {
                return;
            }
            tpa tpaVar = kraVarArr[i2].h;
            if (tpaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < tpaVar.getChildCount(); i5++) {
                    View childAt = tpaVar.getChildAt(i5);
                    if (childAt instanceof tsa) {
                        tsa tsaVar = (tsa) childAt;
                        int messageId = tsaVar.getMessageId();
                        i4 = tsaVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof ioa) {
                        ioa ioaVar = (ioa) childAt;
                        int f1 = ioaVar.getMessage().f1();
                        i4 = ioaVar.getTop();
                        i3 = f1;
                    }
                    if (childAt instanceof eoa) {
                        eoa eoaVar = (eoa) childAt;
                        i3 = eoaVar.getMessage().f1();
                        i4 = eoaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = kraVarArr[i2].F;
                    int i7 = -1;
                    if (m0(i6)) {
                        nsa A1 = A1(i6);
                        if (A1 != null && A1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= A1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((ab7) A1.s.i.get(i8)).f1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        fsa[] fsaVarArr = this.w1;
                        if (i6 < fsaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= fsaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((ab7) fsaVarArr[i6].a.get(i9)).f1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = fsaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((nb6) tpaVar.getLayoutManager()).g1(i, (-kraVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            kra kraVar = kraVarArr[i2];
                            kraVar.r.g1(i, (-kraVar.h.getPaddingTop()) + i4);
                        }
                    }
                }
            }
            i2++;
        }
    }

    public final void j(tpa tpaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = tpaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = tpaVar.getChildAt(i2);
            if (childAt instanceof qo4) {
                view = childAt;
            }
        }
        if (view != null) {
            tpaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new qqa(this, tpaVar, sparseBooleanArray, (qo4) view, i));
    }

    public final void j0() {
        bm.r(this.P0);
        lm1 lm1Var = this.N0;
        if (lm1Var.getTag() == null) {
            return;
        }
        lm1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(lm1Var, (Property<lm1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(lm1Var, (Property<lm1, Float>) View.TRANSLATION_Y, (-bm.M(48.0f)) + this.R0));
        this.O0.setInterpolator(f73.g);
        this.O0.addListener(new oqa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        lqa lqaVar;
        if (this.R1 || (lqaVar = this.L0) == null) {
            return;
        }
        lqaVar.h(null, i, lqaVar.Q.get(i));
    }

    @Override // gi3
    public final void k(ki3 ki3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(ki3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        nmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = ki3Var.getDialogId();
        jgb a = jgb.a((dg9) ki3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? bm.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    public final void k1(float f, int i) {
        lqa lqaVar = this.L0;
        if (lqaVar != null) {
            lqaVar.j(f, x0(i) ? 8 : i);
        }
        ppa ppaVar = this.c0;
        if (ppaVar != null) {
            ctc ctcVar = ppaVar.b;
            if (x0(i)) {
                ctcVar.h(f, x1(i));
            } else if (i == 8) {
                ctcVar.h(f, 0);
            }
        }
    }

    @Override // gi3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof al5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            kra[] kraVarArr = this.n0;
            if (i >= kraVarArr.length) {
                if (this.G == 0) {
                    cra craVar = this.d0;
                    craVar.d = chatFull;
                    craVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < kraVarArr.length; i2++) {
                    kra kraVar = kraVarArr[i2];
                    if (kraVar.F == 7 && kraVar.h.getAdapter() != null) {
                        bm.s2(kraVarArr[i2].h);
                    }
                }
                return;
            }
            kra kraVar2 = kraVarArr[i];
            if (kraVar2.F == 7 && kraVar2.h.getAdapter() != null && kraVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void m(boolean z) {
        gb9 gb9Var = this.v0;
        if (gb9Var == null || this.b2 == z) {
            return;
        }
        this.b2 = z;
        if (z || gb9Var.getAnimatedDrawable().b0 >= 20) {
            gb9Var.getAnimatedDrawable().L(this.b2 ? 50 : 100);
        } else {
            gb9Var.getAnimatedDrawable().L(0);
        }
        gb9Var.getAnimatedDrawable().start();
    }

    public final void m1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        lpa lpaVar = this.b0;
        if (lpaVar != null) {
            if (lpaVar.N != i2 || lpaVar.O != i3) {
                lpaVar.N = i2;
                lpaVar.O = i3;
                lpaVar.setClipChildren(i2 == 0 && i3 == 0);
                lpaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                lpaVar.q();
            }
            K1();
        }
        for (kra kraVar : this.n0) {
            if (kraVar != null) {
                kraVar.setClipChildren(false);
                M1(kraVar);
                setPageOverscan(kraVar.h);
                setPageOverscan(kraVar.n);
                int paddingTop = kraVar.h.getPaddingTop();
                tpa tpaVar = kraVar.h;
                int paddingLeft = tpaVar.getPaddingLeft();
                tpa tpaVar2 = kraVar.h;
                int V = V(kraVar.F);
                tpaVar2.i3 = V;
                int paddingRight = kraVar.h.getPaddingRight();
                tpa tpaVar3 = kraVar.h;
                int U = U(w0());
                tpaVar3.j3 = U;
                tpaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - kraVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(kraVar.h, new soa(kraVar, paddingTop2, b));
                }
                kraVar.w.setPadding(0, i, 0, i4);
                wqa wqaVar = this.W;
                if (wqaVar != null && wqaVar.getParent() == kraVar) {
                    o1(bm.M(56.0f) + i, wqaVar);
                }
                kpa kpaVar = this.a0;
                if (kpaVar != null && kpaVar.getParent() == kraVar) {
                    o1(i, kpaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        kra R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.H0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            jra jraVar = R.n;
            if (m0) {
                jraVar.setAdapter(B1(this.s1));
            } else {
                jraVar.setAdapter(this.L);
            }
            jra jraVar2 = R.n;
            int paddingLeft = jraVar2.getPaddingLeft();
            jra jraVar3 = R.n;
            int V = V(R.F);
            jraVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            jra jraVar4 = R.n;
            int U = U(w0());
            jraVar4.j3 = U;
            jraVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.d0();
            int i3 = 0;
            while (true) {
                kra[] kraVarArr = this.n0;
                if (i3 >= kraVarArr.length) {
                    break;
                }
                kra kraVar = kraVarArr[i3];
                if (kraVar != null && ((i2 = kraVar.F) == 0 || m0(i2))) {
                    bm.Y3(kraVarArr[i3].h);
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
            ofFloat.addUpdateListener(new kqa(this, R, b));
            ofFloat.addListener(new ux0(this, m0(R.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(f73.f);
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
        bva bvaVar = this.I;
        if (bvaVar != null) {
            bvaVar.Y(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        return j > 0 && (X1 = lj7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            kra[] kraVarArr = this.n0;
            if (i >= kraVarArr.length) {
                return;
            }
            tpa tpaVar = kraVarArr[i].h;
            if (tpaVar != null) {
                tpaVar.getViewTreeObserver().addOnPreDrawListener(new rqa(this, i, b));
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
        qsa qsaVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        era eraVar = this.G1;
        int height = eraVar.d() != null ? eraVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt == null || childAt.getVisibility() == 8) {
                qsaVar = this;
                i3 = i;
            } else if (childAt instanceof kra) {
                qsaVar = this;
                i3 = i;
                qsaVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                tpa tpaVar = ((kra) childAt).h;
                tpaVar.setPadding(0, tpaVar.g3, 0, tpaVar.h3);
            } else {
                qsaVar = this;
                i3 = i;
                i4 = i2;
                qsaVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = qsaVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = qsaVar;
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
                    um5 um5Var = this.H1;
                    if (um5Var != null) {
                        um5Var.f(true);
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
                    kra[] kraVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!f1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            kraVarArr[0].setTranslationX(0.0f);
                            kraVarArr[1].setTranslationX(this.k1 ? kraVarArr[0].getMeasuredWidth() : -kraVarArr[0].getMeasuredWidth());
                            k1(0.0f, kraVarArr[1].F);
                            X0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= bm.c1(true, 0.3f) && Math.abs(x) > abs) {
                            f1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        kraVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            kraVarArr[1].setTranslationX(kraVarArr[0].getMeasuredWidth() + x);
                        } else {
                            kraVarArr[1].setTranslationX(x - kraVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / kraVarArr[0].getMeasuredWidth();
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
                        k1(abs2, kraVarArr[1].F);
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
        return bf2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
    }

    public void p1(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            U0();
            bva bvaVar = this.I;
            if (bvaVar != null) {
                if (z) {
                    R1();
                    bvaVar.f0();
                } else {
                    bvaVar.L();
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
            this.T1.addListener(new haa((byte) 2, this, z));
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
            TLRPC.User X1 = lj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            kra[] kraVarArr = this.n0;
            if (i >= kraVarArr.length) {
                return false;
            }
            kra kraVar = kraVarArr[i];
            if (kraVar != null) {
                tpa tpaVar = kraVar.h;
                if (tpaVar != null && tpaVar.f0()) {
                    return true;
                }
                jra jraVar = kraVarArr[i].n;
                if (jraVar != null && jraVar.f0()) {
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
        kra R;
        qra qraVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && m0(i) && Y(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        fsa[] fsaVarArr = this.w1;
        if (z && (R = R(0)) != null) {
            ArrayList arrayList = fsaVarArr[0].e;
            int K0 = R.x.K0();
            if (K0 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        qraVar = null;
                        break;
                    } else {
                        if (K0 <= ((qra) arrayList.get(i3)).b) {
                            qraVar = (qra) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
                if (qraVar == null) {
                    qraVar = (qra) o40.h(1, arrayList);
                }
                if (qraVar != null) {
                    i2 = qraVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    y91 y91Var = new y91(fsaVarArr[0].q, i2, bundle);
                    y91Var.N = new zz8(this, (byte) 12);
                    this.y1.presentFragment(y91Var);
                }
            }
        }
        i2 = 0;
        if (i != 9) {
        }
        y91 y91Var2 = new y91(fsaVarArr[0].q, i2, bundle);
        y91Var2.N = new zz8(this, (byte) 12);
        this.y1.presentFragment(y91Var2);
    }

    public boolean s() {
        return !(this instanceof al5);
    }

    public final boolean s0() {
        lpa lpaVar = this.b0;
        if (lpaVar != null && lpaVar.h()) {
            return true;
        }
        ppa ppaVar = this.c0;
        return ppaVar != null && ppaVar.f;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        ppa ppaVar = this.c0;
        if (x1 != i) {
            if (ppaVar != null) {
                ppaVar.b.f(i, ppaVar.d.i(i));
                return;
            }
            return;
        }
        ppaVar.setReorderingAlbums(true);
        psa y1 = y1(i);
        osa osaVar = y1.c;
        kra R = R(y1.a);
        if (R == null) {
            return;
        }
        tpa tpaVar = R.h;
        for (int i2 = 0; i2 < tpaVar.getChildCount(); i2++) {
            View childAt = tpaVar.getChildAt(i2);
            if (childAt instanceof tsa) {
                ((tsa) childAt).l(true, true);
            }
        }
        if (osaVar != null) {
            if (!osaVar.y) {
                osaVar.y = true;
            }
            this.N1 = osaVar.P();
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
                    fsa[] fsaVarArr = this.w1;
                    if (i >= fsaVarArr.length) {
                        break;
                    }
                    if (fsaVarArr[i].b[1].size() == 0) {
                        fsa fsaVar = fsaVarArr[i];
                        fsaVar.j[1] = this.g1.migrated_from_max_id;
                        fsaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        lqa lqaVar = this.L0;
        if (lqaVar != null) {
            lqaVar.setInitialTabId(n0() ? 9 : 8);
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

    public void setForwardRestrictedHint(um5 um5Var) {
        this.H1 = um5Var;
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
            kra[] kraVarArr = this.n0;
            if (i5 >= kraVarArr.length) {
                break;
            }
            kraVarArr[i5].setTranslationY(this.Q1);
            i5++;
        }
        rm3 rm3Var = this.S0;
        if (rm3Var == null) {
            hqa hqaVar = this.U0;
            if (hqaVar != null) {
                hqaVar.setTranslationY(bm.M(48.0f) + i2);
            }
        } else if (rm3Var != null) {
            rm3Var.setTranslationY(this.Q1);
        }
        this.R0 = i2;
        lm1 lm1Var = this.N0;
        lm1Var.setTranslationY((lm1Var.getTag() == null ? -bm.M(48.0f) : 0) + this.R0);
    }

    public void setPagesBackground(pra praVar) {
        this.e2 = praVar;
        for (kra kraVar : this.n0) {
            if (kraVar != null) {
                M1(kraVar);
                kraVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(l45 l45Var) {
        this.m2 = l45Var;
        lpa lpaVar = this.b0;
        if (lpaVar != null) {
            lpaVar.setGlassEngine(l45Var);
        }
        for (kra kraVar : this.n0) {
            if (kraVar != null) {
                kraVar.h.setCaptureSectionsDecoratorAllowed(true);
                l45Var.b(kraVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            kra[] kraVarArr = this.n0;
            if (kraVarArr != null) {
                for (kra kraVar : kraVarArr) {
                    if (kraVar != null) {
                        tpa tpaVar = kraVar.h;
                        int paddingLeft = tpaVar.getPaddingLeft();
                        tpa tpaVar2 = kraVar.h;
                        int i2 = tpaVar2.g3;
                        int paddingRight = tpaVar2.getPaddingRight();
                        tpa tpaVar3 = kraVar.h;
                        int U = U(w0());
                        tpaVar3.j3 = U;
                        tpaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
            kra[] kraVarArr = this.n0;
            if (i >= kraVarArr.length) {
                return;
            }
            I1(kraVarArr[i], true);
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
            kra[] kraVarArr = this.n0;
            if (i2 >= kraVarArr.length) {
                break;
            }
            fqa fqaVar = kraVarArr[i2].w;
            int measuredHeight = getMeasuredHeight();
            kra kraVar = kraVarArr[i2];
            fqa fqaVar2 = kraVar.w;
            int i3 = kraVar.F;
            boolean z = i3 == 8 || x0(i3);
            int M2 = bm.M(12.0f) + bm.M(48.0f) + this.i2 + (z ? bm.M(42.0f) : 0);
            if (fqaVar2.a.getMeasuredHeight() > 0) {
                M = fqaVar2.a.getMeasuredHeight();
            } else {
                M = bm.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, bm.M(30.0f) + (((M2 << 1) + M) - (fqaVar2.getPaddingTop() - fqaVar2.getPaddingBottom()))))) / 2.0f;
            fqaVar.setTranslationY(f);
            kraVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        kpa kpaVar = this.a0;
        if (kpaVar != null) {
            kpaVar.setVisibleHeight(i);
        }
        lpa lpaVar = this.b0;
        if (lpaVar != null) {
            lpaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        kra kraVar;
        kra[] kraVarArr = this.n0;
        if (kraVarArr != null && (kraVar = kraVarArr[0]) != null) {
            boolean m0 = m0(kraVar.F);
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
        kra[] kraVarArr;
        kra kraVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            kraVarArr = this.n0;
            if (i >= kraVarArr.length) {
                kraVar = null;
                break;
            }
            int i2 = kraVarArr[i].F;
            if (i2 == 0 || m0(i2)) {
                break;
            } else {
                i++;
            }
        }
        kraVar = kraVarArr[i];
        if (kraVar != null) {
            int i3 = kraVar.F;
            this.s1 = i3;
            boolean m0 = m0(i3);
            int[] iArr = this.p1;
            int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
            this.t1 = T;
            if (T != iArr[m0 ? 1 : 0]) {
                if (this.n1 && m0(this.s1)) {
                    return;
                }
                kraVar.n.setVisibility(0);
                boolean m02 = m0(this.s1);
                jra jraVar = kraVar.n;
                if (m02) {
                    jraVar.setAdapter(B1(this.s1));
                } else {
                    jraVar.setAdapter(this.L);
                }
                jra jraVar2 = kraVar.n;
                jraVar2.setPadding(jraVar2.getPaddingLeft(), V(this.s1), kraVar.n.getPaddingRight(), U(w0()));
                kraVar.r.x1(T);
                kraVar.n.d0();
                kraVar.r.O = new jqa(this, kraVar, objArr == true ? 1 : 0);
                bm.Y3(kraVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (kra kraVar2 : kraVarArr) {
                    if (kraVar2.F == this.s1) {
                        kraVar2.r.g1(this.s, this.w - kraVar2.n.getPaddingTop());
                    }
                }
            }
        }
    }

    public final boolean u() {
        kra kraVar;
        kra[] kraVarArr = this.n0;
        if (kraVarArr != null && (kraVar = kraVarArr[0]) != null && (!this.n1 || !m0(kraVar.F))) {
            boolean m0 = m0(kraVarArr[0].F);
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
            kra[] kraVarArr = this.n0;
            if (i >= kraVarArr.length) {
                return;
            }
            int childCount = kraVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = kraVarArr[i].h.getChildAt(i2);
                if (childAt instanceof mz2) {
                    ImageReceiver photoImage = ((mz2) childAt).getPhotoImage();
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

    @Override // vxb
    public final void updateColors() {
        try {
            this.J1.a(e0(cyb.X5));
            pe0 pe0Var = this.G0;
            if (pe0Var != null) {
                pe0Var.a(e0(cyb.s8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(cyb.s8));
            }
            G1();
            invalidate();
            for (kra kraVar : this.n0) {
                if (kraVar != null && kraVar.M) {
                    kraVar.invalidate();
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        psa y1 = y1(x1(getClosestTab()));
        osa osaVar = y1.c;
        if (osaVar != null && osaVar.s != null) {
            ArrayList P = osaVar.P();
            ArrayList arrayList = this.N1;
            boolean z3 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.N1 == null || z3) {
                    osaVar.s.C(P, true);
                }
            } else if (z3) {
                osaVar.s.C(this.N1, false);
                osaVar.f();
            }
        }
        this.N1 = null;
        ppa ppaVar = this.c0;
        if (z) {
            ppaVar.setReorderingAlbums(false);
        } else {
            ppaVar.d(false, false);
        }
        kra R = R(y1.a);
        if (R != null) {
            tpa tpaVar = R.h;
            for (int i = 0; i < tpaVar.getChildCount(); i++) {
                View childAt = tpaVar.getChildAt(i);
                if (childAt instanceof tsa) {
                    ((tsa) childAt).l(false, true);
                }
            }
        }
        if (osaVar == null || !osaVar.y) {
            return;
        }
        osaVar.y = false;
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
                kra[] kraVarArr = this.n0;
                float x = kraVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) kraVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new daa(this, (byte) 8));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z3) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(kraVarArr[0], (Property<kra, Float>) property, 0.0f), ObjectAnimator.ofFloat(kraVarArr[1], (Property<kra, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(kraVarArr[0], (Property<kra, Float>) property, 0.0f), ObjectAnimator.ofFloat(kraVarArr[1], (Property<kra, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = kraVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z4) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(kraVarArr[0], (Property<kra, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(kraVarArr[1], (Property<kra, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(kraVarArr[0], (Property<kra, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(kraVarArr[1], (Property<kra, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(z2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(rv7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new oqa(this, b));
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
        kpa kpaVar;
        wqa wqaVar;
        lpa lpaVar;
        kra[] kraVarArr = this.n0;
        int length = kraVarArr.length;
        for (int i = 0; i < length; i++) {
            kra kraVar = kraVarArr[i];
            if (kraVar != null && kraVar.getVisibility() == 0) {
                if (kraVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (gtc.c(kraVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        kraVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (kraVar.F == 14 && (lpaVar = this.b0) != null && lpaVar.getParent() == kraVar) {
                    for (View view : lpaVar.h.getViewPages()) {
                        if ((view instanceof f39) && view.getVisibility() == 0) {
                            za zaVar = ((f39) view).f;
                            em0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    dg9 currentListView = (kraVar.F == 12 && (wqaVar = this.W) != null && wqaVar.getParent() == kraVar) ? wqaVar.a.A0 : (kraVar.F == 13 && (kpaVar = this.a0) != null && kpaVar.getParent() == kraVar) ? kpaVar.getCurrentListView() : kraVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        em0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        psa z1 = z1(i);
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
        qsa qsaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        kra R = R(0);
        if (R != null && R.getMeasuredHeight() > 0 && R.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(R.getMeasuredWidth(), R.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                bg4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                R.h.draw(new Canvas(bitmap2));
                View view = new View(R.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                R.addView(view);
                qsaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new g22(qsaVar, view, R, bitmap2, (byte) 5)).start();
                R.h.setAlpha(0.0f);
                R.h.animate().alpha(1.0f).setUpdateListener(new daa(R, (byte) 9)).setDuration(200L).start();
                isa isaVar = qsaVar.x1;
                int[] iArr = isaVar.c;
                arrayList = isaVar.n[0].a;
                fsa[] fsaVarArr = qsaVar.w1;
                fsa fsaVar = fsaVarArr[0];
                int[] iArr2 = fsaVar.f;
                iArr2[1] = 0;
                b = fsaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                fsaVar.h = false;
                long j = qsaVar.m1;
                qsaVar.z0(0, !si3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                qsaVar.K0(false);
                qsaVar.G1.W();
                boolean B = si3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    ab7 ab7Var = (ab7) arrayList.get(i);
                    fsa fsaVar2 = fsaVarArr[0];
                    byte b2 = fsaVar2.q;
                    if (b2 == 0) {
                        fsaVar2.a(ab7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (ab7.T3(ab7Var.k)) {
                            fsaVarArr[0].a(ab7Var, 0, false, B);
                        }
                    } else if (!ab7.T3(ab7Var.k)) {
                        fsaVarArr[0].a(ab7Var, 0, false, B);
                    }
                }
            }
        }
        qsaVar = this;
        isa isaVar2 = qsaVar.x1;
        int[] iArr3 = isaVar2.c;
        arrayList = isaVar2.n[0].a;
        fsa[] fsaVarArr2 = qsaVar.w1;
        fsa fsaVar3 = fsaVarArr2[0];
        int[] iArr22 = fsaVar3.f;
        iArr22[1] = 0;
        b = fsaVar3.q;
        if (b != 0) {
        }
        fsaVar3.h = false;
        long j2 = qsaVar.m1;
        qsaVar.z0(0, !si3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        qsaVar.K0(false);
        qsaVar.G1.W();
        boolean B3 = si3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final boolean y0() {
        if (q() && ((getClosestTab() == 8 || getClosestTab() == 13 || x0(getClosestTab())) && this.F1)) {
            return false;
        }
        lpa lpaVar = this.b0;
        if (lpaVar != null && lpaVar.h()) {
            return false;
        }
        ppa ppaVar = this.c0;
        return ((ppaVar != null && ppaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final psa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        psa psaVar = (psa) hashMap.get(valueOf);
        if (psaVar != null) {
            return psaVar;
        }
        psa psaVar2 = new psa(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), psaVar2);
        this.s2.put(Integer.valueOf(psaVar2.a), Integer.valueOf(i));
        return psaVar2;
    }

    public final void z() {
        lqa lqaVar = this.L0;
        if (lqaVar.e(lqaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = lqaVar.getFirstTabId();
        lqaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        E1(false);
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        fsa[] fsaVarArr = this.w1;
        fsaVarArr[i].a.clear();
        fsaVarArr[i].b[0].clear();
        fsaVarArr[i].b[1].clear();
        fsa fsaVar = fsaVarArr[i];
        fsaVar.j[0] = i2;
        fsaVar.i[0] = false;
        fsaVar.l = false;
        fsaVar.m = i3;
        fsaVar.n = (fsaVar.e() - i3) - 1;
        fsa fsaVar2 = fsaVarArr[i];
        if (fsaVar2.n < 0) {
            fsaVar2.n = 0;
        }
        fsaVar2.k = i2;
        fsaVar2.o = true;
        fsaVar2.g = false;
        fsaVar2.p++;
        kra R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            kra[] kraVarArr = this.n0;
            if (i4 >= kraVarArr.length) {
                return;
            }
            kra kraVar = kraVarArr[i4];
            if (kraVar.F == i) {
                kraVar.x.g1(Math.min(fsaVarArr[i].e() - 1, fsaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final psa z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (psa) this.r2.get(num);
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

    @Override // gi3
    public final void o(ki3 ki3Var) {
    }

    @Override // gi3
    public final void r() {
    }

    @Override // gi3
    public final void v(ki3 ki3Var) {
    }

    @Override // gi3
    public final void w(ki3 ki3Var) {
    }
}
