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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class nsa extends FrameLayout implements oxb, kv7, fi3, uf9 {
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final oo4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final pe0 G0;
    public final ara G1;
    public final a H;
    public final ArrayList H0;
    public sm5 H1;
    public final yua I;
    public final ArrayList I0;
    public final rxb I1;
    public final fva J;
    public final ArrayList J0;
    public final g55 J1;
    public final sqa K;
    public final ArrayList K0;
    public final f9d K1;
    public final hsa L;
    public final iqa L0;
    public boolean L1;
    public final bsa M;
    public final fqa M0;
    public final qo M1;
    public final asa N;
    public final lm1 N0;
    public ArrayList N1;
    public final asa O;
    public AnimatorSet O0;
    public i09 O1;
    public final asa P;
    public final loa P0;
    public final bva P1;
    public final wra Q;
    public final ArrayList Q0;
    public int Q1;
    public final bra R;
    public float R0;
    public boolean R1;
    public final zqa S;
    public final qm3 S0;
    public int S1;
    public final xqa T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final yra U;
    public final eqa U0;
    public final SparseArray U1;
    public final zra V;
    public final int V0;
    public long V1;
    public final tqa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final pqa Y1;
    public ud9 Z0;
    public rfb Z1;
    public boolean a;
    public final hpa a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final ipa b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final mpa c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final yqa d0;
    public int d1;
    public int d2;
    public int e;
    public final w06 e0;
    public boolean e1;
    public mra e2;
    public int f;
    public final vqa f0;
    public long f1;
    public tm0 f2;
    public final ksa g0;
    public TLRPC.ChatFull g1;
    public mz8 g2;
    public float h;
    public final gpa h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final ksa i0;
    public AnimatorSet i1;
    public int i2;
    public final ira j0;
    public boolean j1;
    public int j2;
    public final ira k0;
    public boolean k1;
    public int k2;
    public final ira l0;
    public boolean l1;
    public int l2;
    public final era m0;
    public final long m1;
    public j45 m2;
    public float n;
    public final gra[] n0;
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
    public final spa u1;
    public int u2;
    public final db9 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final csa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final fsa x1;
    public int x2;
    public final Rect y;
    public final t7 y0;
    public final e y1;
    public final t7 z0;
    public int z1;
    public static final int[] y2 = {0, 1, 2, 4};
    public static final ti3 z2 = new ti3((byte) 3);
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
    public nsa(Context context, long j, fsa fsaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, ara araVar, int i4, rxb rxbVar, tm0 tm0Var) {
        super(context);
        int i5;
        TLRPC.ProfileTab profileTab;
        long j2;
        int i6;
        csa[] csaVarArr;
        int i7;
        fqa fqaVar;
        int i8;
        int i9;
        yra yraVar;
        float f;
        float f2;
        rxb rxbVar2;
        fva fvaVar;
        t7 t7Var;
        boolean o0;
        yua yuaVar;
        rxb rxbVar3;
        tm0 tm0Var2;
        int i10;
        int i11;
        int i12;
        gra[] graVarArr;
        View view;
        ?? r9;
        nsa nsaVar;
        mpa mpaVar;
        boolean z;
        int i13;
        int i14;
        opa opaVar;
        gra graVar;
        opa opaVar2;
        t7 a;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        TL_bots.BotInfo botInfo;
        nsa nsaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        nsaVar2.y = new Rect();
        nsaVar2.n0 = new gra[2];
        nsaVar2.H0 = new ArrayList(10);
        nsaVar2.I0 = new ArrayList(10);
        nsaVar2.J0 = new ArrayList(10);
        nsaVar2.K0 = new ArrayList(10);
        nsaVar2.P0 = new loa(nsaVar2, (byte) 0);
        nsaVar2.Q0 = new ArrayList();
        nsaVar2.W0 = new Paint();
        nsaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        nsaVar2.n1 = false;
        nsaVar2.o1 = false;
        nsaVar2.p1 = new int[]{3, 3};
        nsaVar2.u1 = new spa(nsaVar2);
        nsaVar2.v1 = -5.0f;
        nsaVar2.w1 = new csa[9];
        nsaVar2.M1 = new qo((byte) 0);
        nsaVar2.U1 = new SparseArray();
        nsaVar2.X1 = -1;
        nsaVar2.Y1 = new pqa(nsaVar2);
        nsaVar2.a2 = 0.0f;
        nsaVar2.l2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        nsaVar2.o2 = new RectF();
        nsaVar2.q2 = -1;
        nsaVar2.r2 = new HashMap();
        nsaVar2.s2 = new HashMap();
        nsaVar2.v2 = true;
        g55 g55Var = new g55();
        nsaVar2.J1 = g55Var;
        g55Var.a(nsaVar2.e0(vxb.X5));
        tm0 tm0Var3 = tm0Var == null ? new tm0(g55Var, g55Var, g55Var) : tm0Var;
        nsaVar2.F = i4;
        nsaVar2.I1 = rxbVar;
        oo4 oo4Var = new oo4(context, rxbVar);
        nsaVar2.E = oo4Var;
        oo4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        nsaVar2.x1 = fsaVar;
        nsaVar2.G1 = araVar;
        int[] iArr = fsaVar.c;
        long j3 = fsaVar.s;
        nsaVar2.G = j3;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j3 == 0 ? i : 0, iArr[7], iArr[8]};
        nsaVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            if (chatFull2 == null) {
                i5 = 1;
                profileTab = null;
                if (i2 != 14 || i2 == 10 || i2 == 11 || i2 == 6) {
                    nsaVar2.b1 = i2;
                } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    nsaVar2.b1 = 13;
                } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                    nsaVar2.b1 = 8;
                } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || nsaVar2.w0()))) {
                    nsaVar2.b1 = 8;
                } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
                    if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                        int i20 = iArr2[i5];
                        i15 = -1;
                        if (i20 == -1 || i20 > 0) {
                            nsaVar2.b1 = i5;
                        }
                    } else {
                        i15 = -1;
                    }
                    if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i19 = iArr2[5]) == i15 || i19 > 0)) {
                        nsaVar2.b1 = 5;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i18 = iArr2[3]) == i15 || i18 > 0)) {
                        nsaVar2.b1 = 3;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i17 = iArr2[4]) == i15 || i17 > 0)) {
                        nsaVar2.b1 = 4;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i16 = iArr2[2]) == i15 || i16 > 0)) {
                        nsaVar2.b1 = 2;
                    } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || nsaVar2.w0())) {
                        nsaVar2.b1 = nsaVar2.getInitialTab();
                    } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                        int i21 = -1;
                        if (i2 == -1 || j3 != 0) {
                            int i22 = 0;
                            while (true) {
                                int[] iArr3 = nsaVar2.a1;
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
                            nsaVar2.b1 = i22;
                        } else {
                            nsaVar2.b1 = i2;
                        }
                    } else {
                        nsaVar2.b1 = 14;
                    }
                } else {
                    nsaVar2.b1 = 14;
                }
                nsaVar2.X0(i2);
                nsaVar2.g1 = chatFull2;
                nsaVar2.h1 = userFull;
                if (chatFull2 != null) {
                    nsaVar2.f1 = -chatFull2.migrated_from_chat_id;
                }
                j2 = j;
                nsaVar2.m1 = j2;
                i6 = 0;
                while (true) {
                    csaVarArr = nsaVar2.w1;
                    if (i6 < csaVarArr.length) {
                        break;
                    }
                    csaVarArr[i6] = new csa();
                    nsaVar2.w1[i6].j[0] = ri3.B(nsaVar2.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
                    nsaVar2.w1[i6].j[1] = Integer.MAX_VALUE;
                    nsaVar2.L(i6);
                    if (nsaVar2.f1 != 0 && nsaVar2.g1 != null && nsaVar2.w1[i6].b[1].size() == 0) {
                        csa csaVar = nsaVar2.w1[i6];
                        csaVar.j[1] = nsaVar2.g1.migrated_from_max_id;
                        csaVar.i[1] = false;
                    }
                    i6++;
                }
                nsaVar2.y1 = eVar;
                nsaVar2.H = eVar.getActionBar();
                nsaVar2.I = eVar.getSimpleActionBar();
                nsaVar2.p1[0] = nsaVar2.d1() > 0 ? doa.p1 : nsaVar2.d1();
                nsaVar2.p1[1] = nsaVar2.d1() > 0 ? doa.q1 : nsaVar2.d1();
                ov7 notificationCenter = eVar.getNotificationCenter();
                notificationCenter.getClass();
                f9d f9dVar = new f9d(notificationCenter, nsaVar2);
                f9dVar.b(ov7.X);
                f9dVar.b(ov7.v);
                f9dVar.b(1);
                f9dVar.b(ov7.J);
                f9dVar.b(ov7.h2);
                f9dVar.b(ov7.i2);
                f9dVar.b(ov7.j2);
                f9dVar.b(ov7.C5);
                f9dVar.b(ov7.A5);
                f9dVar.b(ov7.i3);
                f9dVar.b(ov7.j3);
                f9dVar.b(ov7.r);
                f9dVar.b(ov7.J3);
                f9dVar.b(ov7.a4);
                f9dVar.b(ov7.h1);
                nsaVar2.K1 = f9dVar;
                for (i7 = 0; i7 < 10; i7++) {
                    if (i2 == 4) {
                        dqa dqaVar = new dqa(nsaVar2, context, rxbVar);
                        dqaVar.U.b();
                        nsaVar2.J0.add(dqaVar);
                    }
                }
                nsaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
                nsaVar2.Y0 = false;
                nsaVar2.Z0 = null;
                fqaVar = nsaVar2.M0;
                if (fqaVar != null) {
                    fqaVar.g(false);
                }
                nsaVar2.X0 = false;
                Drawable drawable = context.getResources().getDrawable(R.drawable.photos_header_shadow);
                nsaVar2.B0 = drawable;
                xyb.x(nsaVar2, drawable, vxb.V6, rxbVar, PorterDuff.Mode.MULTIPLY);
                iqa iqaVar = nsaVar2.L0;
                int currentTabId = iqaVar == null ? iqaVar.getCurrentTabId() : i2;
                iqa iqaVar2 = new iqa(nsaVar2, context, nsaVar2.I1);
                i8 = nsaVar2.b1;
                if (i8 != -1) {
                    iqaVar2.setInitialTabId(i8);
                    nsaVar2.b1 = -1;
                }
                iqaVar2.c0 = (short) 320;
                int i24 = vxb.oi;
                int i25 = vxb.ni;
                iqaVar2.M = i24;
                iqaVar2.N = i25;
                iqaVar2.updateColors();
                iqaVar2.setUseMinimalWidth(true);
                iqaVar2.setDelegate(new kqa(nsaVar2));
                nsaVar2.L0 = iqaVar2;
                for (i9 = 1; i9 >= 0; i9--) {
                    nsaVar2.c1[i9].clear();
                }
                nsaVar2.d1 = 0;
                nsaVar2.Q0.clear();
                yraVar = nsaVar2.U;
                if (yraVar != null) {
                    yraVar.x.clear();
                }
                if (nsaVar2 instanceof yk5) {
                    yua yuaVar2 = nsaVar2.I;
                    if (yuaVar2 != null) {
                        eva D = yuaVar2.D();
                        a = D.a(0, R.drawable.outline_header_search);
                        if (!nsaVar2.n0() && !nsaVar2.u0()) {
                            fva a2 = D.a(0, R.drawable.ic_ab_other);
                            nsaVar2.J = a2;
                            a2.setContentDescription(fi6.L0(2131754834));
                            a2.Y(false, false);
                        }
                        f = 10.0f;
                    } else {
                        s6 x = nsaVar2.H.x();
                        x.addOnLayoutChangeListener(new jqa(nsaVar2));
                        f = 10.0f;
                        if (nsaVar2.m1 == nsaVar2.y1.getUserConfig().e() && (nsaVar2.y1 instanceof us6) && nsaVar2.s()) {
                            nsaVar2.p0 = x.a(11, R.drawable.outline_header_search);
                        }
                        a = x.a(0, 0);
                    }
                    t7 K = a.M().K(new qqa(nsaVar2));
                    nsaVar2.q0 = K;
                    fqa fqaVar2 = nsaVar2.M0;
                    K.setSearchFieldHint(fi6.L0((fqaVar2 != null && fqaVar2.a() && nsaVar2.getSelectedTab() == 11) ? 2131745508 : 2131745476));
                    K.setContentDescription(fi6.M0(2131745476, "Search"));
                    if (nsaVar2.I != null) {
                        ((fva) K).Y(false, false);
                    } else {
                        K.setTranslationY(bm.M(f));
                        nsaVar2.setSearchItemVisibility(nsaVar2.w0() ? 8 : 4);
                    }
                } else {
                    f = 10.0f;
                }
                ImageView imageView = new ImageView(context);
                nsaVar2.u0 = imageView;
                imageView.setContentDescription(fi6.M0(2131754834, "AccDescrMoreOptions"));
                imageView.setTranslationY(bm.M(f));
                imageView.setVisibility(4);
                if (nsaVar2.I == null || nsaVar2.n0() || nsaVar2.u0()) {
                    f2 = 2.0f;
                    rxbVar2 = rxbVar;
                } else {
                    nsaVar2.H.addView(imageView, x2f.e(48, 56, 85));
                    db9 db9Var = new db9(context);
                    nsaVar2.v0 = db9Var;
                    db9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    db9Var.e(R.raw.options_to_search, 24, 24);
                    db9Var.getAnimatedDrawable().G *= 2.0f;
                    db9Var.getAnimatedDrawable().h = true;
                    f2 = 2.0f;
                    rxbVar2 = rxbVar;
                    xyb.s(db9Var, vxb.s8, rxbVar2, PorterDuff.Mode.SRC_IN);
                    db9Var.setVisibility(8);
                    nsaVar2.H.addView(db9Var, x2f.e(48, 56, 85));
                }
                imageView.setOnClickListener(new moa(nsaVar2, (byte) 0));
                fvaVar = nsaVar2.J;
                if (fvaVar != null) {
                    fvaVar.setOnClickListener(new moa(nsaVar2, (byte) 1));
                }
                t7Var = nsaVar2.q0;
                if (t7Var != null && nsaVar2.I == null) {
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    int i26 = vxb.A6;
                    xyb.X(searchField, i26, rxbVar2);
                    xyb.D(searchField, vxb.Bj, rxbVar2);
                    xyb.v(searchField, i26, rxbVar2);
                }
                nsaVar2.A0 = (byte) 0;
                LinearLayout linearLayout = new LinearLayout(context);
                nsaVar2.E0 = linearLayout;
                linearLayout.setAlpha(0.0f);
                linearLayout.setClickable(true);
                linearLayout.setVisibility(4);
                ImageView imageView2 = new ImageView(context);
                nsaVar2.F0 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                pe0 pe0Var = new pe0(true);
                nsaVar2.G0 = pe0Var;
                imageView2.setImageDrawable(pe0Var);
                int i27 = vxb.s8;
                pe0Var.a(nsaVar2.e0(i27));
                int i28 = vxb.t8;
                xyb.R(imageView2, vxb.b0(nsaVar2.e0(i28), 1), null, xyb.M(i28), rxbVar2);
                imageView2.setContentDescription(fi6.M0(2131752000, "Close"));
                linearLayout.addView(imageView2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
                nsaVar2.Q0.add(imageView2);
                imageView2.setOnClickListener(new moa(nsaVar2, (byte) 2));
                NumberTextView numberTextView = new NumberTextView(context);
                nsaVar2.D0 = numberTextView;
                numberTextView.setTextSize(18);
                numberTextView.setTypeface(bm.o());
                numberTextView.setTextColor(nsaVar2.e0(i27));
                linearLayout.addView(numberTextView, x2f.m(1.0f, 0, -1, 18, 0, 0));
                nsaVar2.Q0.add(numberTextView);
                if (!ri3.B(nsaVar2.m1)) {
                    if (!nsaVar2.w0()) {
                        nsaVar2.x0 = nsaVar2.G(context, ov7.m1, R.drawable.msg_message, fi6.L0(2131754873));
                        nsaVar2.w0 = nsaVar2.G(context, 100, R.drawable.msg_forward, fi6.L0(2131750541));
                    }
                    t7 G = nsaVar2.G(context, ov7.n1, R.drawable.msg_pin, fi6.L0(2131746887));
                    nsaVar2.y0 = G;
                    G.setVisibility(8);
                    t7 G2 = nsaVar2.G(context, ov7.o1, R.drawable.msg_unpin, fi6.L0(2131743402));
                    nsaVar2.z0 = G2;
                    G2.setVisibility(8);
                    nsaVar2.J1();
                }
                nsaVar2.o0 = nsaVar2.G(context, 101, R.drawable.msg_delete, fi6.M0(2131751557, "Delete"));
                nsaVar2.K = new sqa(nsaVar2, context);
                nsaVar2.L = new hsa(nsaVar2, context);
                nsaVar2.N = new asa(nsaVar2, context, 1);
                nsaVar2.O = new asa(nsaVar2, context, 2);
                nsaVar2.P = new asa(nsaVar2, context, 4);
                nsaVar2.Q = new wra(nsaVar2, context, nsaVar2.y1.getCurrentAccount(), nsaVar2.y1.getResourceProvider());
                nsaVar2.R = new bra(nsaVar2, context);
                nsaVar2.j0 = new ira(nsaVar2, context, 1);
                nsaVar2.k0 = new ira(nsaVar2, context, 4);
                nsaVar2.l0 = new ira(nsaVar2, context, 3);
                nsaVar2.m0 = new era(nsaVar2, context);
                nsaVar2.S = new zqa(nsaVar2, context);
                nsaVar2.T = new xqa(nsaVar2, context);
                nsaVar2.U = new yra(nsaVar2, context);
                nsaVar2.V = new zra(nsaVar2, context);
                if (!nsaVar2.w0() && !nsaVar2.k0() && nsaVar2.G == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", nsaVar2.y1.getUserConfig().e());
                    bundle.putInt("chatMode", 3);
                    tqa tqaVar = new tqa(nsaVar2, context, nsaVar2.y1.getParentLayout(), bundle);
                    nsaVar2.W = tqaVar;
                    long j4 = nsaVar2.m1;
                    ow1 ow1Var = tqaVar.a;
                    ow1Var.s4 = j4;
                    ow1Var.sb = true;
                    tqaVar.setClipToOutline(true);
                    tqaVar.setOutlineProvider(new uqa());
                }
                yqa yqaVar = new yqa(nsaVar2, context);
                nsaVar2.d0 = yqaVar;
                if (nsaVar2.G == 0) {
                    yqaVar.e = arrayList;
                    yqaVar.d = currentTabId != 7 ? null : chatFull2;
                }
                nsaVar2.f0 = new vqa(nsaVar2, context);
                nsaVar2.e0 = new w06(new wqa(nsaVar2));
                nsaVar2.g0 = new ksa(nsaVar2, context, false);
                nsaVar2.h0 = new gpa(nsaVar2, context);
                nsaVar2.i0 = new ksa(nsaVar2, context, true);
                nsaVar2.M = new bsa(nsaVar2, context);
                o0 = nsaVar2.o0();
                e eVar2 = nsaVar2.y1;
                if (!o0) {
                    nsaVar2.a0 = new hpa(nsaVar2, context, eVar2, nsaVar2.m1);
                } else if ((eVar2 instanceof ProfileActivity) && (yuaVar = nsaVar2.I) != null) {
                    bva C = yuaVar.C(1592593678, fi6.L0(2131745586), null, null);
                    nsaVar2.P1 = C;
                    C.a(true, false);
                    C.c(false, false);
                }
                if ((nsaVar2.y1 instanceof ProfileActivity) && nsaVar2.t0 == null && nsaVar2.P1 == null && nsaVar2.H != null) {
                    TextView textView = new TextView(context);
                    nsaVar2.t0 = textView;
                    textView.setText(fi6.L0(2131745586).toUpperCase());
                    textView.setTypeface(bm.o());
                    int i29 = vxb.xi;
                    xyb.X(textView, i29, rxbVar2);
                    textView.setTextSize(1, 15.0f);
                    textView.setGravity(17);
                    xyb.R(textView, vxb.b0(vxb.p1(0.15f, nsaVar2.e0(i29)), 3), null, xyb.K(0.15f, i29), rxbVar2);
                    textView.setPadding(bm.M(19.0f), 0, bm.M(19.0f), 0);
                    nsaVar2.H.addView(textView, x2f.e(-2, 56, 85));
                    textView.setOnClickListener(new moa(nsaVar2, (byte) 3));
                    textView.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setScaleX(0.4f);
                    textView.setScaleY(0.4f);
                }
                if (nsaVar2.y1 instanceof ProfileActivity) {
                    rxbVar3 = rxbVar2;
                    tm0Var2 = tm0Var3;
                } else {
                    e eVar3 = nsaVar2.y1;
                    rxb rxbVar4 = rxbVar2;
                    tm0 tm0Var4 = tm0Var3;
                    ipa ipaVar = new ipa(nsaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) nsaVar2.y1).a(), rxbVar4, tm0Var4);
                    rxbVar3 = rxbVar4;
                    nsaVar2.b0 = ipaVar;
                    tm0 tm0Var5 = nsaVar2.f2;
                    if (tm0Var5 != null) {
                        ipaVar.k(tm0Var5, nsaVar2.g2);
                    }
                    nsaVar2.K1();
                    nsaVar2.c0 = new mpa(nsaVar2, context, nsaVar2.getStoriesController().A(nsaVar2.m1, true), new lpa(nsaVar2, context, eVar, rxbVar3), rxbVar3);
                    tm0Var2 = tm0Var4;
                }
                nsaVar2.setWillNotDraw(false);
                i10 = 0;
                i11 = -1;
                i12 = 0;
                while (true) {
                    graVarArr = nsaVar2.n0;
                    if (i12 < graVarArr.length) {
                        break;
                    }
                    if (i12 == 0 && (graVar = graVarArr[i12]) != null && (opaVar2 = graVar.x) != null) {
                        i11 = opaVar2.K0();
                        if (i11 != nsaVar2.n0[i12].x.A() - 1) {
                            kf9 kf9Var = (kf9) nsaVar2.n0[i12].h.M(i11);
                            if (kf9Var != null) {
                                i10 = kf9Var.a.getTop();
                            } else {
                                i11 = -1;
                            }
                        } else {
                            i13 = i10;
                            i14 = -1;
                            npa npaVar = new npa(nsaVar2, context);
                            nsaVar2.addView(npaVar, x2f.d(-1, -1.0f, 51, 0.0f, nsaVar2.M0(), 0.0f, 0.0f));
                            if (i12 == 1) {
                                npaVar.setTranslationX(bm.q.x);
                            }
                            nsaVar2.n0[i12] = npaVar;
                            npaVar.O = rxbVar3;
                            opaVar = new opa(nsaVar2, npaVar);
                            npaVar.x = opaVar;
                            opaVar.O = new ppa(nsaVar2, npaVar);
                            nsaVar2.n0[i12].d = new ve3();
                            nsaVar2.n0[i12].d.n(280L);
                            nsaVar2.n0[i12].d.o(f73.h);
                            gra graVar2 = nsaVar2.n0[i12];
                            graVar2.d.m = false;
                            graVar2.h = new qpa(nsaVar2, context, rxbVar3, npaVar, opaVar);
                            nsaVar2.n0[i12].h.setFastScrollEnabled(1);
                            nsaVar2.n0[i12].h.setScrollingTouchSlop(1);
                            nsaVar2.n0[i12].h.setPinnedSectionOffsetY(-bm.M(f2));
                            nsaVar2.n0[i12].h.setPadding(0, bm.M(54.0f), 0, 0);
                            nsaVar2.n0[i12].h.setItemAnimator(null);
                            nsaVar2.n0[i12].h.setClipToPadding(false);
                            nsaVar2.n0[i12].h.setSectionsType(2);
                            nsaVar2.n0[i12].h.setLayoutManager(opaVar);
                            gra graVar3 = nsaVar2.n0[i12];
                            graVar3.addView(graVar3.h, x2f.c(-1.0f, -1));
                            nsaVar2.n0[i12].n = new fra(context);
                            gra graVar4 = nsaVar2.n0[i12];
                            fra fraVar = graVar4.n;
                            rpa rpaVar = new rpa(nsaVar2);
                            graVar4.r = rpaVar;
                            fraVar.setLayoutManager(rpaVar);
                            gra graVar5 = nsaVar2.n0[i12];
                            graVar5.addView(graVar5.n, x2f.c(-1.0f, -1));
                            nsaVar2.n0[i12].n.setVisibility(8);
                            nsaVar2.n0[i12].n.i(new tpa(npaVar));
                            nsaVar2.n0[i12].h.i(new upa(nsaVar2, npaVar));
                            rxbVar3 = rxbVar;
                            nsaVar2.n0[i12].h.setOnItemClickListener(new xp1(nsaVar2, npaVar, context, j2, rxbVar3, (byte) 2));
                            nsaVar2.n0[i12].h.setOnScrollListener(new xpa(nsaVar2, npaVar, opaVar));
                            nsaVar2.n0[i12].h.setOnItemLongClickListener(new ypa(nsaVar2, npaVar));
                            if (i12 == 0 && i14 != -1) {
                                opaVar.g1(i14, i13);
                            }
                            gra graVar6 = nsaVar2.n0[i12];
                            graVar6.y = new zpa(context, graVar6.h);
                            nsaVar2.n0[i12].y.setVisibility(8);
                            gra graVar7 = nsaVar2.n0[i12];
                            graVar7.h.J0(graVar7.y, x2f.c(-1.0f, -1));
                            nsaVar2.n0[i12].s = new aqa(nsaVar2, context, rxbVar3, npaVar);
                            aqa aqaVar = nsaVar2.n0[i12].s;
                            aqaVar.x = false;
                            aqaVar.setClipToOutline(true);
                            nsaVar2.n0[i12].s.setOutlineProvider(new bqa());
                            if (i12 == 0) {
                                nsaVar2.n0[i12].setVisibility(8);
                            }
                            gra graVar8 = nsaVar2.n0[i12];
                            graVar8.w = new cqa(nsaVar2, context, graVar8.s, rxbVar3);
                            nsaVar2.n0[i12].w.d(8, false);
                            nsaVar2.n0[i12].w.setAnimateLayoutChange(true);
                            nsaVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(nsaVar2, (byte) 11));
                            gra graVar9 = nsaVar2.n0[i12];
                            graVar9.addView(graVar9.w, x2f.c(-1.0f, -1));
                            nsaVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
                            nsaVar2.n0[i12].w.e(true, false);
                            nsaVar2.n0[i12].w.d.setText(fi6.M0(2131747813, "NoResult"));
                            nsaVar2.n0[i12].w.f.setVisibility(8);
                            nsaVar2.n0[i12].w.e.setText(fi6.L0(2131745447));
                            nsaVar2.n0[i12].w.f.setVisibility(8);
                            gra graVar10 = nsaVar2.n0[i12];
                            graVar10.w.addView(graVar10.s, x2f.d(-1, -1.0f, ov7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                            gra graVar11 = nsaVar2.n0[i12];
                            graVar11.h.setEmptyView(graVar11.w);
                            nsaVar2.n0[i12].h.w1(0, true);
                            gra graVar12 = nsaVar2.n0[i12];
                            graVar12.E = new h27(graVar12.h, graVar12.x);
                            i12++;
                            j2 = j;
                            i10 = i13;
                            i11 = i14;
                        }
                    }
                    i13 = i10;
                    i14 = i11;
                    npa npaVar2 = new npa(nsaVar2, context);
                    nsaVar2.addView(npaVar2, x2f.d(-1, -1.0f, 51, 0.0f, nsaVar2.M0(), 0.0f, 0.0f));
                    if (i12 == 1) {
                    }
                    nsaVar2.n0[i12] = npaVar2;
                    npaVar2.O = rxbVar3;
                    opaVar = new opa(nsaVar2, npaVar2);
                    npaVar2.x = opaVar;
                    opaVar.O = new ppa(nsaVar2, npaVar2);
                    nsaVar2.n0[i12].d = new ve3();
                    nsaVar2.n0[i12].d.n(280L);
                    nsaVar2.n0[i12].d.o(f73.h);
                    gra graVar22 = nsaVar2.n0[i12];
                    graVar22.d.m = false;
                    graVar22.h = new qpa(nsaVar2, context, rxbVar3, npaVar2, opaVar);
                    nsaVar2.n0[i12].h.setFastScrollEnabled(1);
                    nsaVar2.n0[i12].h.setScrollingTouchSlop(1);
                    nsaVar2.n0[i12].h.setPinnedSectionOffsetY(-bm.M(f2));
                    nsaVar2.n0[i12].h.setPadding(0, bm.M(54.0f), 0, 0);
                    nsaVar2.n0[i12].h.setItemAnimator(null);
                    nsaVar2.n0[i12].h.setClipToPadding(false);
                    nsaVar2.n0[i12].h.setSectionsType(2);
                    nsaVar2.n0[i12].h.setLayoutManager(opaVar);
                    gra graVar32 = nsaVar2.n0[i12];
                    graVar32.addView(graVar32.h, x2f.c(-1.0f, -1));
                    nsaVar2.n0[i12].n = new fra(context);
                    gra graVar42 = nsaVar2.n0[i12];
                    fra fraVar2 = graVar42.n;
                    rpa rpaVar2 = new rpa(nsaVar2);
                    graVar42.r = rpaVar2;
                    fraVar2.setLayoutManager(rpaVar2);
                    gra graVar52 = nsaVar2.n0[i12];
                    graVar52.addView(graVar52.n, x2f.c(-1.0f, -1));
                    nsaVar2.n0[i12].n.setVisibility(8);
                    nsaVar2.n0[i12].n.i(new tpa(npaVar2));
                    nsaVar2.n0[i12].h.i(new upa(nsaVar2, npaVar2));
                    rxbVar3 = rxbVar;
                    nsaVar2.n0[i12].h.setOnItemClickListener(new xp1(nsaVar2, npaVar2, context, j2, rxbVar3, (byte) 2));
                    nsaVar2.n0[i12].h.setOnScrollListener(new xpa(nsaVar2, npaVar2, opaVar));
                    nsaVar2.n0[i12].h.setOnItemLongClickListener(new ypa(nsaVar2, npaVar2));
                    if (i12 == 0) {
                        opaVar.g1(i14, i13);
                    }
                    gra graVar62 = nsaVar2.n0[i12];
                    graVar62.y = new zpa(context, graVar62.h);
                    nsaVar2.n0[i12].y.setVisibility(8);
                    gra graVar72 = nsaVar2.n0[i12];
                    graVar72.h.J0(graVar72.y, x2f.c(-1.0f, -1));
                    nsaVar2.n0[i12].s = new aqa(nsaVar2, context, rxbVar3, npaVar2);
                    aqa aqaVar2 = nsaVar2.n0[i12].s;
                    aqaVar2.x = false;
                    aqaVar2.setClipToOutline(true);
                    nsaVar2.n0[i12].s.setOutlineProvider(new bqa());
                    if (i12 == 0) {
                    }
                    gra graVar82 = nsaVar2.n0[i12];
                    graVar82.w = new cqa(nsaVar2, context, graVar82.s, rxbVar3);
                    nsaVar2.n0[i12].w.d(8, false);
                    nsaVar2.n0[i12].w.setAnimateLayoutChange(true);
                    nsaVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(nsaVar2, (byte) 11));
                    gra graVar92 = nsaVar2.n0[i12];
                    graVar92.addView(graVar92.w, x2f.c(-1.0f, -1));
                    nsaVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
                    nsaVar2.n0[i12].w.e(true, false);
                    nsaVar2.n0[i12].w.d.setText(fi6.M0(2131747813, "NoResult"));
                    nsaVar2.n0[i12].w.f.setVisibility(8);
                    nsaVar2.n0[i12].w.e.setText(fi6.L0(2131745447));
                    nsaVar2.n0[i12].w.f.setVisibility(8);
                    gra graVar102 = nsaVar2.n0[i12];
                    graVar102.w.addView(graVar102.s, x2f.d(-1, -1.0f, ov7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    gra graVar112 = nsaVar2.n0[i12];
                    graVar112.h.setEmptyView(graVar112.w);
                    nsaVar2.n0[i12].h.w1(0, true);
                    gra graVar122 = nsaVar2.n0[i12];
                    graVar122.E = new h27(graVar122.h, graVar122.x);
                    i12++;
                    j2 = j;
                    i10 = i13;
                    i11 = i14;
                }
                view = nsaVar2.c0;
                if (view != null) {
                    nsaVar2.addView(view, x2f.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
                }
                lm1 lm1Var = new lm1(context);
                nsaVar2.N0 = lm1Var;
                lm1Var.d0((int) (System.currentTimeMillis() / 1000), false, false);
                lm1Var.setAlpha(0.0f);
                lm1Var.setOverrideBackgroundColor(vxb.hd);
                lm1Var.setTranslationY(-bm.M(48.0f));
                nsaVar2.addView(lm1Var, x2f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
                for (gra graVar13 : nsaVar2.n0) {
                    hf9 fastScroll = graVar13.h.getFastScroll();
                    if (fastScroll != null) {
                        fastScroll.a(tm0Var2, nsaVar2.I != null ? g4e.l(rxbVar3) : g4e.n(rxbVar3));
                    }
                }
                if (nsaVar2.I()) {
                    xm0 l = nsaVar2.I != null ? g4e.l(rxbVar3) : g4e.n(rxbVar3);
                    qm3 qm3Var = new qm3(context);
                    nsaVar2.S0 = qm3Var;
                    int M = bm.M(11.0f);
                    int i30 = B2;
                    qm3Var.setPadding(M, i30, bm.M(11.0f), i30);
                    rm0 b = tm0Var2.b(qm3Var, l);
                    b.s(bm.M(24.0f));
                    b.r(bm.M(7.0f));
                    qm3Var.setBlurredBackground(b);
                    FrameLayout frameLayout = new FrameLayout(context);
                    nsaVar2.T0 = frameLayout;
                    qm3Var.addView(frameLayout);
                    qm3Var.j(frameLayout, true, false);
                    qm3Var.setOnAnimatedHeightChangedListener(new loa(nsaVar2, (byte) 1));
                    eqa eqaVar = new eqa(nsaVar2, context, eVar, this, rxbVar3);
                    nsaVar2.U0 = eqaVar;
                    frameLayout.addView(eqaVar);
                    qm3Var.setCallFragmentContextView(eqaVar);
                    nsaVar2.addView(qm3Var, x2f.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
                    eqaVar.setDelegate(new noa(nsaVar2));
                    rm0 b2 = tm0Var2.b(nsaVar2.L0, l);
                    zs8.s(b2, bm.M(18.0f), 6.666f);
                    nsaVar2.L0.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
                    nsaVar2.L0.setClipToPadding(false);
                    nsaVar2.L0.setBackground(null);
                    nsaVar2.L0.setBlurredBackground(b2);
                    nsaVar2.L0.setOpen(false);
                    nsaVar2.addView(nsaVar2.L0, x2f.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
                    Context context2 = nsaVar2.getContext();
                    e eVar4 = nsaVar2.y1;
                    fqa fqaVar3 = new fqa(nsaVar2, context2, eVar4, eVar4.getCurrentAccount(), nsaVar2.k0() ? 0L : nsaVar2.m1, rxbVar);
                    nsa nsaVar3 = nsaVar2;
                    nsaVar3.M0 = fqaVar3;
                    fqaVar3.d(tm0Var2, l);
                    fqaVar3.setShown(0.0f);
                    nsaVar3.addView(fqaVar3, x2f.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
                    if (nsaVar3.I == null) {
                        rm0 b3 = tm0Var2.b(nsaVar3.E0, l);
                        zs8.s(b3, bm.M(18.0f), 6.666f);
                        nsaVar3.E0.setBackground(b3);
                        z = false;
                        nsaVar3.E0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                        nsaVar3.addView(nsaVar3.E0, x2f.e(-1, 50, 51));
                    } else {
                        z = false;
                    }
                    nsaVar3.p();
                    nsaVar = nsaVar3;
                    r9 = z;
                } else {
                    r9 = 0;
                    nsaVar = nsaVar2;
                }
                nsaVar.S1(r9);
                nsaVar.E1(r9);
                nsaVar.C(r9, r9);
                if (nsaVar.a1[r9] >= 0) {
                    nsaVar.K0(r9);
                }
                mpaVar = nsaVar.c0;
                if (mpaVar != null || i3 <= 0) {
                }
                mpaVar.setInitialTabId(i3);
                return;
            }
            profileTab = chatFull2.main_tab;
        }
        i5 = 1;
        if (i2 != 14) {
        }
        nsaVar2.b1 = i2;
        nsaVar2.X0(i2);
        nsaVar2.g1 = chatFull2;
        nsaVar2.h1 = userFull;
        if (chatFull2 != null) {
        }
        j2 = j;
        nsaVar2.m1 = j2;
        i6 = 0;
        while (true) {
            csaVarArr = nsaVar2.w1;
            if (i6 < csaVarArr.length) {
            }
            i6++;
        }
        nsaVar2.y1 = eVar;
        nsaVar2.H = eVar.getActionBar();
        nsaVar2.I = eVar.getSimpleActionBar();
        nsaVar2.p1[0] = nsaVar2.d1() > 0 ? doa.p1 : nsaVar2.d1();
        nsaVar2.p1[1] = nsaVar2.d1() > 0 ? doa.q1 : nsaVar2.d1();
        ov7 notificationCenter2 = eVar.getNotificationCenter();
        notificationCenter2.getClass();
        f9d f9dVar2 = new f9d(notificationCenter2, nsaVar2);
        f9dVar2.b(ov7.X);
        f9dVar2.b(ov7.v);
        f9dVar2.b(1);
        f9dVar2.b(ov7.J);
        f9dVar2.b(ov7.h2);
        f9dVar2.b(ov7.i2);
        f9dVar2.b(ov7.j2);
        f9dVar2.b(ov7.C5);
        f9dVar2.b(ov7.A5);
        f9dVar2.b(ov7.i3);
        f9dVar2.b(ov7.j3);
        f9dVar2.b(ov7.r);
        f9dVar2.b(ov7.J3);
        f9dVar2.b(ov7.a4);
        f9dVar2.b(ov7.h1);
        nsaVar2.K1 = f9dVar2;
        while (i7 < 10) {
        }
        nsaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        nsaVar2.Y0 = false;
        nsaVar2.Z0 = null;
        fqaVar = nsaVar2.M0;
        if (fqaVar != null) {
        }
        nsaVar2.X0 = false;
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.photos_header_shadow);
        nsaVar2.B0 = drawable2;
        xyb.x(nsaVar2, drawable2, vxb.V6, rxbVar, PorterDuff.Mode.MULTIPLY);
        iqa iqaVar3 = nsaVar2.L0;
        if (iqaVar3 == null) {
        }
        iqa iqaVar22 = new iqa(nsaVar2, context, nsaVar2.I1);
        i8 = nsaVar2.b1;
        if (i8 != -1) {
        }
        iqaVar22.c0 = (short) 320;
        int i242 = vxb.oi;
        int i252 = vxb.ni;
        iqaVar22.M = i242;
        iqaVar22.N = i252;
        iqaVar22.updateColors();
        iqaVar22.setUseMinimalWidth(true);
        iqaVar22.setDelegate(new kqa(nsaVar2));
        nsaVar2.L0 = iqaVar22;
        while (i9 >= 0) {
        }
        nsaVar2.d1 = 0;
        nsaVar2.Q0.clear();
        yraVar = nsaVar2.U;
        if (yraVar != null) {
        }
        if (nsaVar2 instanceof yk5) {
        }
        ImageView imageView3 = new ImageView(context);
        nsaVar2.u0 = imageView3;
        imageView3.setContentDescription(fi6.M0(2131754834, "AccDescrMoreOptions"));
        imageView3.setTranslationY(bm.M(f));
        imageView3.setVisibility(4);
        if (nsaVar2.I == null) {
        }
        f2 = 2.0f;
        rxbVar2 = rxbVar;
        imageView3.setOnClickListener(new moa(nsaVar2, (byte) 0));
        fvaVar = nsaVar2.J;
        if (fvaVar != null) {
        }
        t7Var = nsaVar2.q0;
        if (t7Var != null) {
            EditTextBoldCursor searchField2 = t7Var.getSearchField();
            int i262 = vxb.A6;
            xyb.X(searchField2, i262, rxbVar2);
            xyb.D(searchField2, vxb.Bj, rxbVar2);
            xyb.v(searchField2, i262, rxbVar2);
        }
        nsaVar2.A0 = (byte) 0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        nsaVar2.E0 = linearLayout2;
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setClickable(true);
        linearLayout2.setVisibility(4);
        ImageView imageView22 = new ImageView(context);
        nsaVar2.F0 = imageView22;
        imageView22.setScaleType(ImageView.ScaleType.CENTER);
        pe0 pe0Var2 = new pe0(true);
        nsaVar2.G0 = pe0Var2;
        imageView22.setImageDrawable(pe0Var2);
        int i272 = vxb.s8;
        pe0Var2.a(nsaVar2.e0(i272));
        int i282 = vxb.t8;
        xyb.R(imageView22, vxb.b0(nsaVar2.e0(i282), 1), null, xyb.M(i282), rxbVar2);
        imageView22.setContentDescription(fi6.M0(2131752000, "Close"));
        linearLayout2.addView(imageView22, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
        nsaVar2.Q0.add(imageView22);
        imageView22.setOnClickListener(new moa(nsaVar2, (byte) 2));
        NumberTextView numberTextView2 = new NumberTextView(context);
        nsaVar2.D0 = numberTextView2;
        numberTextView2.setTextSize(18);
        numberTextView2.setTypeface(bm.o());
        numberTextView2.setTextColor(nsaVar2.e0(i272));
        linearLayout2.addView(numberTextView2, x2f.m(1.0f, 0, -1, 18, 0, 0));
        nsaVar2.Q0.add(numberTextView2);
        if (!ri3.B(nsaVar2.m1)) {
        }
        nsaVar2.o0 = nsaVar2.G(context, 101, R.drawable.msg_delete, fi6.M0(2131751557, "Delete"));
        nsaVar2.K = new sqa(nsaVar2, context);
        nsaVar2.L = new hsa(nsaVar2, context);
        nsaVar2.N = new asa(nsaVar2, context, 1);
        nsaVar2.O = new asa(nsaVar2, context, 2);
        nsaVar2.P = new asa(nsaVar2, context, 4);
        nsaVar2.Q = new wra(nsaVar2, context, nsaVar2.y1.getCurrentAccount(), nsaVar2.y1.getResourceProvider());
        nsaVar2.R = new bra(nsaVar2, context);
        nsaVar2.j0 = new ira(nsaVar2, context, 1);
        nsaVar2.k0 = new ira(nsaVar2, context, 4);
        nsaVar2.l0 = new ira(nsaVar2, context, 3);
        nsaVar2.m0 = new era(nsaVar2, context);
        nsaVar2.S = new zqa(nsaVar2, context);
        nsaVar2.T = new xqa(nsaVar2, context);
        nsaVar2.U = new yra(nsaVar2, context);
        nsaVar2.V = new zra(nsaVar2, context);
        if (!nsaVar2.w0()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", nsaVar2.y1.getUserConfig().e());
            bundle2.putInt("chatMode", 3);
            tqa tqaVar2 = new tqa(nsaVar2, context, nsaVar2.y1.getParentLayout(), bundle2);
            nsaVar2.W = tqaVar2;
            long j42 = nsaVar2.m1;
            ow1 ow1Var2 = tqaVar2.a;
            ow1Var2.s4 = j42;
            ow1Var2.sb = true;
            tqaVar2.setClipToOutline(true);
            tqaVar2.setOutlineProvider(new uqa());
        }
        yqa yqaVar2 = new yqa(nsaVar2, context);
        nsaVar2.d0 = yqaVar2;
        if (nsaVar2.G == 0) {
        }
        nsaVar2.f0 = new vqa(nsaVar2, context);
        nsaVar2.e0 = new w06(new wqa(nsaVar2));
        nsaVar2.g0 = new ksa(nsaVar2, context, false);
        nsaVar2.h0 = new gpa(nsaVar2, context);
        nsaVar2.i0 = new ksa(nsaVar2, context, true);
        nsaVar2.M = new bsa(nsaVar2, context);
        o0 = nsaVar2.o0();
        e eVar22 = nsaVar2.y1;
        if (!o0) {
        }
        if (nsaVar2.y1 instanceof ProfileActivity) {
            TextView textView2 = new TextView(context);
            nsaVar2.t0 = textView2;
            textView2.setText(fi6.L0(2131745586).toUpperCase());
            textView2.setTypeface(bm.o());
            int i292 = vxb.xi;
            xyb.X(textView2, i292, rxbVar2);
            textView2.setTextSize(1, 15.0f);
            textView2.setGravity(17);
            xyb.R(textView2, vxb.b0(vxb.p1(0.15f, nsaVar2.e0(i292)), 3), null, xyb.K(0.15f, i292), rxbVar2);
            textView2.setPadding(bm.M(19.0f), 0, bm.M(19.0f), 0);
            nsaVar2.H.addView(textView2, x2f.e(-2, 56, 85));
            textView2.setOnClickListener(new moa(nsaVar2, (byte) 3));
            textView2.setVisibility(8);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.4f);
            textView2.setScaleY(0.4f);
        }
        if (nsaVar2.y1 instanceof ProfileActivity) {
        }
        nsaVar2.setWillNotDraw(false);
        i10 = 0;
        i11 = -1;
        i12 = 0;
        while (true) {
            graVarArr = nsaVar2.n0;
            if (i12 < graVarArr.length) {
            }
            gra graVar822 = nsaVar2.n0[i12];
            graVar822.w = new cqa(nsaVar2, context, graVar822.s, rxbVar3);
            nsaVar2.n0[i12].w.d(8, false);
            nsaVar2.n0[i12].w.setAnimateLayoutChange(true);
            nsaVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(nsaVar2, (byte) 11));
            gra graVar922 = nsaVar2.n0[i12];
            graVar922.addView(graVar922.w, x2f.c(-1.0f, -1));
            nsaVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
            nsaVar2.n0[i12].w.e(true, false);
            nsaVar2.n0[i12].w.d.setText(fi6.M0(2131747813, "NoResult"));
            nsaVar2.n0[i12].w.f.setVisibility(8);
            nsaVar2.n0[i12].w.e.setText(fi6.L0(2131745447));
            nsaVar2.n0[i12].w.f.setVisibility(8);
            gra graVar1022 = nsaVar2.n0[i12];
            graVar1022.w.addView(graVar1022.s, x2f.d(-1, -1.0f, ov7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            gra graVar1122 = nsaVar2.n0[i12];
            graVar1122.h.setEmptyView(graVar1122.w);
            nsaVar2.n0[i12].h.w1(0, true);
            gra graVar1222 = nsaVar2.n0[i12];
            graVar1222.E = new h27(graVar1222.h, graVar1222.x);
            i12++;
            j2 = j;
            i10 = i13;
            i11 = i14;
        }
        view = nsaVar2.c0;
        if (view != null) {
        }
        lm1 lm1Var2 = new lm1(context);
        nsaVar2.N0 = lm1Var2;
        lm1Var2.d0((int) (System.currentTimeMillis() / 1000), false, false);
        lm1Var2.setAlpha(0.0f);
        lm1Var2.setOverrideBackgroundColor(vxb.hd);
        lm1Var2.setTranslationY(-bm.M(48.0f));
        nsaVar2.addView(lm1Var2, x2f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        while (r4 < r2) {
        }
        if (nsaVar2.I()) {
        }
        nsaVar.S1(r9);
        nsaVar.E1(r9);
        nsaVar.C(r9, r9);
        if (nsaVar.a1[r9] >= 0) {
        }
        mpaVar = nsaVar.c0;
        if (mpaVar != null) {
        }
    }

    public static wi H(int i, long j, rxb rxbVar, Context context) {
        wi wiVar = new wi(context, rxbVar);
        ImageView imageView = (ImageView) wiVar.d;
        TextView textView = (TextView) wiVar.c;
        if (i == 0) {
            if (ri3.B(j)) {
                textView.setText(fi6.M0(2131747842, null));
                return wiVar;
            }
            textView.setText(fi6.M0(2131747844, null));
            return wiVar;
        }
        if (i == 1) {
            if (ri3.B(j)) {
                textView.setText(fi6.M0(2131747803, null));
                return wiVar;
            }
            textView.setText(fi6.M0(2131747804, null));
            return wiVar;
        }
        if (i == 2) {
            if (ri3.B(j)) {
                textView.setText(fi6.M0(2131747798, null));
                return wiVar;
            }
            textView.setText(fi6.M0(2131747799, null));
            return wiVar;
        }
        if (i == 3) {
            if (ri3.B(j)) {
                textView.setText(fi6.M0(2131747800, null));
                return wiVar;
            }
            textView.setText(fi6.M0(2131747801, null));
            return wiVar;
        }
        if (i == 4) {
            if (ri3.B(j)) {
                textView.setText(fi6.M0(2131747805, null));
                return wiVar;
            }
            textView.setText(fi6.M0(2131747806, null));
            return wiVar;
        }
        if (i == 5) {
            if (ri3.B(j)) {
                textView.setText(fi6.M0(2131747802, null));
                return wiVar;
            }
            textView.setText(fi6.M0(2131747854, null));
            return wiVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(fi6.M0(2131747852, null));
            return wiVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return wiVar;
    }

    public static int S(View view) {
        if (view instanceof qsa) {
            return ((qsa) view).getMessageId();
        }
        if (view instanceof foa) {
            return ((foa) view).getMessage().f1();
        }
        if (view instanceof boa) {
            return ((boa) view).getMessage().f1();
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

    private ksa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public yfb getStoriesController() {
        return ij7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(gra graVar, csa[] csaVarArr, boolean z) {
        ty9 ty9Var;
        if (!z) {
            if (graVar.G == null || (ty9Var = graVar.H) == null) {
                return;
            }
            bm.r(ty9Var);
            graVar.H.run();
            graVar.H = null;
            graVar.G = null;
            return;
        }
        if (doa.r1 <= 0 || graVar.G != null || graVar.I || graVar.h.getFastScroll() == null || !graVar.h.getFastScroll().b0 || graVar.h.getFastScroll().getVisibility() != 0 || csaVarArr[0].e() < 50) {
            return;
        }
        int i = doa.r1;
        int i2 = i - 1;
        if (i != i2) {
            doa.r1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", doa.r1).apply();
        }
        graVar.I = true;
        Context context = graVar.getContext();
        e09 e09Var = new e09(context, (byte) 7);
        TextView textView = new TextView(context);
        go4.u(14.0f, 2131745042, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = vxb.ag;
        xyb.X(textView, i3, null);
        int M = bm.M(6.0f);
        int i4 = vxb.bg;
        ShapeDrawable Y = vxb.Y(M, vxb.v0(null, i4, false));
        tyb M2 = xyb.M(i4);
        e09Var.setBackground(Y);
        xyb.j(e09Var, Y, M2, null, null);
        e09Var.addView(textView, x2f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        joa joaVar = new joa(context);
        joaVar.a = new Random();
        Paint paint = new Paint(1);
        joaVar.b = paint;
        Paint paint2 = new Paint(1);
        joaVar.c = paint2;
        joaVar.f = 1.0f;
        joaVar.h = 0.0f;
        paint.setColor(hp2.o(vxb.v0(null, i3, false), 76));
        paint2.setColor(vxb.v0(null, i3, false));
        Paint paint3 = new Paint();
        joaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, bm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        joaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        e09Var.addView(joaVar, x2f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        graVar.G = e09Var;
        graVar.addView(e09Var, x2f.c(-2.0f, -2));
        graVar.G.setAlpha(0.0f);
        graVar.G.setScaleX(0.8f);
        graVar.G.setScaleY(0.8f);
        graVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        graVar.invalidate();
        ty9 ty9Var2 = new ty9((Object) graVar, (Object) e09Var, (byte) 26);
        graVar.H = ty9Var2;
        bm.g3(ty9Var2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        yua yuaVar = this.I;
        if (yuaVar != null) {
            yuaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(fra fraVar) {
        if (!this.h2 || fraVar == null) {
            return;
        }
        fraVar.k3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fraVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.j2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.k2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.k2;
            fraVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        bva bvaVar = this.P1;
        if (bvaVar != null) {
            bvaVar.c(z, true);
            return;
        }
        TextView textView = this.t0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new woa(this, z, b)).start();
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
    public final void A(gra graVar, ag9 ag9Var, lb6 lb6Var) {
        int i;
        int i2;
        boolean[] zArr;
        bh9 M;
        qpa qpaVar;
        rfb rfbVar;
        if (this.r1 || this.O1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (ag9Var.getFastScroll() == null || !ag9Var.getFastScroll().n || currentTimeMillis - graVar.a >= 300) {
            graVar.a = currentTimeMillis;
            if (this.Y0 && this.X0 && graVar.F != 11) {
                return;
            }
            int i3 = 7;
            if (graVar.F != 7) {
                int K0 = lb6Var.K0();
                int abs = K0 == -1 ? 0 : Math.abs(lb6Var.M0() - K0) + 1;
                int b = ag9Var.getAdapter() == null ? 0 : ag9Var.getAdapter().b();
                int i4 = graVar.F;
                int[] iArr = this.p1;
                csa[] csaVarArr = this.w1;
                if (i4 == 0 || i4 == 1 || i4 == 2 || i4 == 4) {
                    b = csaVarArr[i4].d() + csaVarArr[i4].a.size();
                    csa csaVar = csaVarArr[i4];
                    if (csaVar.h && csaVar.e.size() > 2 && graVar.F == 0 && csaVarArr[i4].a.size() != 0) {
                        float f = i4 == 0 ? iArr[0] : 1;
                        int measuredHeight = (int) ((ag9Var.getMeasuredHeight() / (ag9Var.getMeasuredWidth() / f)) * f * 1.5f);
                        if (measuredHeight < 100) {
                            measuredHeight = 100;
                        }
                        if (measuredHeight < ((nra) csaVarArr[i4].e.get(1)).b) {
                            measuredHeight = ((nra) csaVarArr[i4].e.get(1)).b;
                        }
                        if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < csaVarArr[i4].m && csaVarArr[0].m - i > measuredHeight)) {
                            i09 i09Var = new i09((Object) this, i4, (Object) ag9Var, (byte) 9);
                            this.O1 = i09Var;
                            bm.f3(i09Var);
                            return;
                        }
                    }
                }
                int i5 = graVar.F;
                if (i5 != 7) {
                    boolean m0 = m0(i5);
                    int i6 = graVar.F;
                    if (m0) {
                        ksa A1 = A1(i6);
                        if (A1 == null || (rfbVar = A1.s) == null || K0 + abs <= rfbVar.i() - iArr[1]) {
                            return;
                        }
                        A1.Q();
                        return;
                    }
                    int i7 = 6;
                    if (i6 == 6) {
                        if (abs > 0) {
                            zqa zqaVar = this.S;
                            boolean z = zqaVar.h;
                            ArrayList arrayList = zqaVar.d;
                            if (z || zqaVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                                return;
                            }
                            zqaVar.E(((TLRPC.Chat) o40.h(1, arrayList)).id);
                            return;
                        }
                        return;
                    }
                    e eVar = this.y1;
                    if (i6 == 11) {
                        int i8 = 0;
                        int i9 = -1;
                        while (true) {
                            int childCount = graVar.h.getChildCount();
                            qpaVar = graVar.h;
                            if (i8 >= childCount) {
                                break;
                            }
                            View childAt = qpaVar.getChildAt(i8);
                            graVar.h.getClass();
                            i9 = Math.max(RecyclerView.T(childAt), i9);
                            i8++;
                        }
                        fg9 adapter = qpaVar.getAdapter();
                        zra zraVar = this.V;
                        int i10 = i9 + 1;
                        if (adapter != zraVar) {
                            if (i10 >= eVar.getMessagesController().F1().i.size()) {
                                eVar.getMessagesController().F1().g(false);
                                return;
                            }
                            return;
                        } else {
                            if (i10 < zraVar.h.size() + zraVar.e.size() || zraVar.s || zraVar.r) {
                                return;
                            }
                            zraVar.r = true;
                            zraVar.F();
                            return;
                        }
                    }
                    if (i6 == 10 || i6 == 12 || i6 == 13 || i6 == 14) {
                        return;
                    }
                    int i11 = i6 == 0 ? 3 : i6 == 5 ? 10 : 6;
                    int i12 = i6 == 15 ? 8 : i6;
                    if (abs + K0 > b - i11 || csaVarArr[i12].o) {
                        csa csaVar2 = csaVarArr[i12];
                        if (!csaVar2.g) {
                            if (i6 == 0) {
                                byte b2 = csaVarArr[0].q;
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        i2 = 0;
                                        zArr = csaVar2.i;
                                        if (zArr[0]) {
                                            csaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.m1, 50, csaVarArr[i12].j[0], 0, i2, this.G, 1, eVar.getClassGuid(), csaVarArr[i12].p, null, null);
                                        } else if (this.f1 != 0 && !zArr[1]) {
                                            csaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.f1, 50, csaVarArr[i12].j[1], 0, i2, this.G, 1, eVar.getClassGuid(), csaVarArr[i12].p, null, null);
                                        }
                                    }
                                    i2 = i3;
                                    zArr = csaVar2.i;
                                    if (zArr[0]) {
                                    }
                                }
                                i2 = i7;
                                zArr = csaVar2.i;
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
                                zArr = csaVar2.i;
                                if (zArr[0]) {
                                }
                            }
                        }
                    }
                    int i13 = csaVarArr[i12].m;
                    if (i12 == 0) {
                        i13 = this.K.L(0);
                    }
                    if (K0 - i13 < i11 + 1) {
                        csa csaVar3 = csaVarArr[i12];
                        if (!csaVar3.g && !csaVar3.l && !csaVar3.o) {
                            L0(graVar.F);
                        }
                    }
                    gra graVar2 = this.n0[0];
                    if (graVar2.h == ag9Var) {
                        int i14 = graVar2.F;
                        if ((i14 != 0 && i14 != 5) || K0 == -1 || (M = ag9Var.M(K0)) == null) {
                            return;
                        }
                        int i15 = M.f;
                        if (i15 == 0 || i15 == 12) {
                            View view = M.a;
                            boolean z3 = view instanceof rsa;
                            lm1 lm1Var = this.N0;
                            if (!z3) {
                                if (view instanceof mz2) {
                                    lm1Var.d0(((mz2) view).getDate(), false, true);
                                }
                            } else {
                                rsa rsaVar = (rsa) view;
                                xa7 xa7Var = rsaVar.e <= 0 ? null : rsaVar.b[0];
                                if (xa7Var != null) {
                                    lm1Var.d0(xa7Var.k.date, false, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final /* synthetic */ void A0(String str) {
        getStoriesController().q(this.m1, str, new epa(this, (byte) 0));
    }

    public final ksa A1(int i) {
        msa z1;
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
        hpa hpaVar;
        float f;
        float f2;
        gra[] graVarArr = this.n0;
        int i = graVarArr[0].F;
        if (i == 13 && (hpaVar = this.a0) != null) {
            View currentView = hpaVar.n.getCurrentView();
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
                                        f = go4.w(2.0f, f3, 1.0f, 1.0f);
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
                        graVarArr[0].h.O0(false);
                        graVarArr[0].h.cancelLongPress();
                        graVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - graVarArr[0].getX());
                        int y3 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - graVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y3 - graVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < graVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = graVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                graVarArr[0].h.getClass();
                                this.s = RecyclerView.U(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.Y() && this.s == -1) {
                            this.s = (int) (((this.p1[m0(graVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / graVarArr[0].h.getMeasuredWidth(), 0.0f))) + graVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - graVarArr[0].getY() > this.i2) {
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
                            max = Math.max(0.0f, Math.min(1.0f, z5 ? go4.w(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            fg9 A1 = m0(this.s1) ? A1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (graVarArr[0].h.getMeasuredWidth() - ((int) (graVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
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
                        graVarArr[0].h.invalidate();
                        gra graVar = graVarArr[0];
                        if (graVar.G != null) {
                            graVar.invalidate();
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

    public final void B0(TL_stories.StoryItem storyItem, sfb sfbVar) {
        getStoriesController().b(sfbVar.a, this.m1, storyItem);
        bm.g3(new ty9((Object) this, (Object) sfbVar, (byte) 28), 100L);
    }

    public final ksa B1(int i) {
        msa z1;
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
                ((fva) t7Var).Y(z5 && s() && (t0(closestTab) || (closestTab == 11 && k0())), z);
            }
            fva fvaVar = this.J;
            if (fvaVar != null) {
                if (z5 && s() && !n0() && h0(closestTab)) {
                    z4 = true;
                }
                fvaVar.Y(z4, z3);
            }
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new qo9(this, storyItem, (byte) 9));
    }

    public final int C1(fg9 fg9Var) {
        if (fg9Var == this.f0) {
            return 8;
        }
        if (fg9Var == this.h0) {
            return 9;
        }
        for (msa msaVar : this.r2.values()) {
            if (msaVar.c == fg9Var) {
                return msaVar.a;
            }
        }
        return -1;
    }

    public final void D() {
        float abs;
        float measuredWidth;
        gra[] graVarArr = this.n0;
        gra graVar = graVarArr[0];
        if (graVar == null || graVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        mpa mpaVar = this.c0;
        if (mpaVar != null) {
            char c = (!m0(graVar.F) || graVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (graVarArr[1].getVisibility() == 0 ? (!m0(graVarArr[1].F) || graVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = graVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                mpaVar.setTranslationX(measuredWidth);
            } else {
                mpaVar.setTranslationX(graVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(mpaVar.getTranslationX()) / mpaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < graVarArr.length; i++) {
                if (graVarArr[i].getVisibility() == 0) {
                    qpa qpaVar = graVarArr[i].h;
                    View childAt = qpaVar.getChildCount() == 0 ? null : qpaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (graVarArr[i].getTranslationX() / graVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.T(childAt)) == 0 ? childAt.getY() - qpaVar.getPaddingTop() : qpaVar.getChildCount() == 0 ? 0.0f : -bm.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / bm.O(48.0f)));
            float U1 = bm.U1(0.9f, 1.0f, l);
            mpaVar.setAlpha(l);
            mpaVar.setScaleX(U1);
            mpaVar.setScaleY(U1);
            mpaVar.setTranslationY(this.Q1 + f2);
            f = abs;
        }
        qm3 qm3Var = this.S0;
        if (qm3Var != null) {
            qm3Var.setTranslationY(this.Q1);
        }
        if (this.a2 != f) {
            this.a2 = f;
            invalidate();
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, q06 q06Var, sfb sfbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(sfbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(sfbVar.a, j, storyItem);
            a0 = fi6.a0(null, null, 2131744291, sfbVar.b);
        } else {
            yfb storiesController = getStoriesController();
            int i = sfbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = fi6.a0(null, null, 2131744051, sfbVar.b);
        }
        m41.b0(this.y1).Q(R.raw.contact_check, 36, bm.V2(a0)).j();
        q06Var.v();
    }

    public final int D1(fg9 fg9Var) {
        if (fg9Var == this.g0) {
            return 8;
        }
        if (fg9Var == this.i0) {
            return 9;
        }
        for (msa msaVar : this.r2.values()) {
            if (msaVar.d == fg9Var) {
                return msaVar.a;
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
        gra[] graVarArr = this.n0;
        if (!z) {
            if (Math.abs(graVarArr[1].getTranslationX()) < 1.0f) {
                graVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                graVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            X0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(graVarArr[0].getTranslationX()) < 1.0f) {
            graVarArr[0].setTranslationX(0.0f);
            graVarArr[1].setTranslationX(graVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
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
        gra[] graVarArr;
        gra[] graVarArr2;
        t7 t7Var;
        tg9 tg9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        tg9 tg9Var2;
        int i;
        byte b;
        int i2;
        boolean z6;
        tg9 tg9Var3;
        int i3;
        int i4;
        boolean z7;
        tg9 tg9Var4;
        ipa ipaVar = this.b0;
        if (ipaVar != null) {
            ipaVar.j();
        }
        int i5 = 0;
        while (true) {
            graVarArr = this.n0;
            if (i5 >= graVarArr.length) {
                break;
            }
            graVarArr[i5].h.H0();
            i5++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) graVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = bm.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        fg9 adapter = graVarArr[z ? 1 : 0].h.getAdapter();
        fg9 fg9Var = this.f0;
        w06 w06Var = this.e0;
        if (adapter == fg9Var) {
            w06Var.h(null);
        }
        boolean z8 = this.Y0;
        yua yuaVar = this.I;
        ara araVar = this.G1;
        a aVar = this.H;
        wra wraVar = this.Q;
        t7 t7Var2 = this.q0;
        int i6 = 100;
        if (z8 && this.X0) {
            gra graVar = graVarArr[z ? 1 : 0];
            if (graVar.f == null) {
                graVar.f = new tg9();
            }
            gra graVar2 = graVarArr[z ? 1 : 0];
            tg9 tg9Var5 = graVar2.f;
            zra zraVar = this.V;
            era eraVar = this.m0;
            ira iraVar = this.k0;
            ira iraVar2 = this.l0;
            ira iraVar3 = this.j0;
            if (z) {
                int i7 = graVar2.F;
                if (i7 != 0) {
                    tg9Var4 = tg9Var5;
                    if (i7 != 2 && i7 != 5 && i7 != 6 && (i7 != 7 || araVar.Y())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i8 = graVarArr[z ? 1 : 0].F;
                        if (i8 == 1) {
                            if (iraVar3 != null) {
                                iraVar3.G(obj, false);
                                if (adapter != iraVar3) {
                                    h1(adapter);
                                    graVarArr[z ? 1 : 0].h.setAdapter(iraVar3);
                                }
                            }
                        } else if (i8 == 3) {
                            if (iraVar2 != null) {
                                iraVar2.G(obj, false);
                                if (adapter != iraVar2) {
                                    h1(adapter);
                                    graVarArr[z ? 1 : 0].h.setAdapter(iraVar2);
                                }
                            }
                        } else if (i8 == 4) {
                            if (iraVar != null) {
                                iraVar.G(obj, false);
                                if (adapter != iraVar) {
                                    h1(adapter);
                                    graVarArr[z ? 1 : 0].h.setAdapter(iraVar);
                                }
                            }
                        } else if (i8 == 7) {
                            if (eraVar != null) {
                                eraVar.F(obj, false);
                                if (adapter != eraVar) {
                                    h1(adapter);
                                    graVarArr[z ? 1 : 0].h.setAdapter(eraVar);
                                }
                            }
                        } else if (i8 == 11) {
                            if (zraVar != null) {
                                zraVar.E(this.Z0, obj);
                                if (adapter != zraVar) {
                                    h1(adapter);
                                    graVarArr[z ? 1 : 0].h.setAdapter(zraVar);
                                }
                            }
                        } else if (i8 == 15 && wraVar != null && adapter != wraVar) {
                            h1(adapter);
                            qpa qpaVar = graVarArr[z ? 1 : 0].h;
                            wraVar.r = qpaVar;
                            qpaVar.setAdapter(wraVar);
                        }
                    }
                }
                this.Y0 = false;
                fqa fqaVar = this.M0;
                if (fqaVar != null) {
                    fqaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            tg9Var4 = tg9Var5;
            if (graVar2.h != null) {
                int i9 = graVar2.F;
                if (i9 == 1) {
                    if (adapter != iraVar3) {
                        h1(adapter);
                        graVarArr[z ? 1 : 0].h.setAdapter(iraVar3);
                    }
                    iraVar3.f();
                } else if (i9 == 3) {
                    if (adapter != iraVar2) {
                        h1(adapter);
                        graVarArr[z ? 1 : 0].h.setAdapter(iraVar2);
                    }
                    iraVar2.f();
                } else if (i9 == 4) {
                    if (adapter != iraVar) {
                        h1(adapter);
                        graVarArr[z ? 1 : 0].h.setAdapter(iraVar);
                    }
                    iraVar.f();
                } else if (i9 == 7) {
                    if (adapter != eraVar) {
                        h1(adapter);
                        graVarArr[z ? 1 : 0].h.setAdapter(eraVar);
                    }
                    eraVar.f();
                } else if (i9 == 11) {
                    if (adapter != zraVar) {
                        h1(adapter);
                        graVarArr[z ? 1 : 0].h.setAdapter(zraVar);
                    }
                    zraVar.f();
                }
            }
            graVarArr2 = graVarArr;
            t7Var = t7Var2;
            tg9Var3 = tg9Var4;
            b = 4;
            z5 = false;
            z6 = false;
            i2 = 8;
        } else {
            gra graVar3 = graVarArr[z ? 1 : 0];
            if (graVar3.e == null) {
                graVar3.e = new tg9();
            }
            gra graVar4 = graVarArr[z ? 1 : 0];
            tg9 tg9Var6 = graVar4.e;
            graVar4.h.setPinnedHeaderShadowDrawable(null);
            int i10 = graVarArr[z ? 1 : 0].F;
            if (i10 == 8 || x0(i10)) {
                layoutParams.topMargin = bm.M(M0());
            }
            qpa qpaVar2 = graVarArr[z ? 1 : 0].h;
            int paddingLeft = qpaVar2.getPaddingLeft();
            gra graVar5 = graVarArr[z ? 1 : 0];
            graVarArr2 = graVarArr;
            qpa qpaVar3 = graVar5.h;
            int V = V(graVar5.F);
            qpaVar3.i3 = V;
            int paddingRight = graVarArr2[z ? 1 : 0].h.getPaddingRight();
            qpa qpaVar4 = graVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            qpaVar4.j3 = U;
            qpaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i11 = graVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            fg9 fg9Var2 = this.N;
            zqa zqaVar = this.S;
            yra yraVar = this.U;
            View view = this.a0;
            tqa tqaVar = this.W;
            t7Var = t7Var2;
            csa[] csaVarArr = this.w1;
            if (i11 == 0) {
                fg9 fg9Var3 = this.K;
                if (adapter != fg9Var3) {
                    h1(adapter);
                    graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var3);
                }
                int i12 = -bm.M(1.0f);
                layoutParams.rightMargin = i12;
                layoutParams.leftMargin = i12;
                csa csaVar = csaVarArr[0];
                boolean z9 = csaVar.h && !csaVar.e.isEmpty();
                i6 = iArr[0];
                graVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                tg9Var = csaVarArr[0].x;
                z5 = z9;
                z3 = false;
            } else {
                if (i11 == 1) {
                    csa csaVar2 = csaVarArr[1];
                    z4 = csaVar2.h && !csaVar2.e.isEmpty();
                    if (adapter != fg9Var2) {
                        h1(adapter);
                        graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var2);
                    }
                } else if (i11 == 2) {
                    csa csaVar3 = csaVarArr[2];
                    z4 = csaVar3.h && !csaVar3.e.isEmpty();
                    fg9 fg9Var4 = this.O;
                    if (adapter != fg9Var4) {
                        h1(adapter);
                        graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var4);
                    }
                } else {
                    if (i11 == 3) {
                        fg9 fg9Var5 = this.M;
                        if (adapter != fg9Var5) {
                            h1(adapter);
                            graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var5);
                        }
                    } else if (i11 == 4) {
                        csa csaVar4 = csaVarArr[4];
                        z4 = csaVar4.h && !csaVar4.e.isEmpty();
                        fg9 fg9Var6 = this.P;
                        if (adapter != fg9Var6) {
                            h1(adapter);
                            graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var6);
                        }
                    } else {
                        if (i11 == 5) {
                            fg9 fg9Var7 = this.R;
                            if (adapter != fg9Var7) {
                                h1(adapter);
                                graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var7);
                            }
                        } else if (i11 == 15) {
                            if (adapter != wraVar) {
                                h1(adapter);
                                qpa qpaVar5 = graVarArr2[z ? 1 : 0].h;
                                wraVar.r = qpaVar5;
                                qpaVar5.setAdapter(wraVar);
                            }
                        } else if (i11 == 6) {
                            if (adapter != zqaVar) {
                                h1(adapter);
                                graVarArr2[z ? 1 : 0].h.setAdapter(zqaVar);
                            }
                        } else if (i11 == 7) {
                            fg9 fg9Var8 = this.d0;
                            if (adapter != fg9Var8) {
                                h1(adapter);
                                graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var8);
                            }
                        } else if (m0(i11)) {
                            fg9 A1 = A1(graVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                graVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                graVarArr2[z ? 1 : 0].h.getClass();
                            }
                            gra graVar6 = graVarArr2[z ? 1 : 0];
                            if (graVar6.F != 9) {
                                w06Var.h(graVar6.h);
                            }
                            i6 = iArr[1];
                        } else {
                            int i13 = graVarArr2[z ? 1 : 0].F;
                            if (i13 == 10) {
                                fg9 fg9Var9 = this.T;
                                if (adapter != fg9Var9) {
                                    h1(adapter);
                                    graVarArr2[z ? 1 : 0].h.setAdapter(fg9Var9);
                                }
                            } else if (i13 == 11) {
                                if (adapter != yraVar) {
                                    h1(adapter);
                                    graVarArr2[z ? 1 : 0].h.setAdapter(yraVar);
                                    w06 w06Var2 = yraVar.w;
                                    qpa qpaVar6 = graVarArr2[z ? 1 : 0].h;
                                    yraVar.s = qpaVar6;
                                    w06Var2.h(qpaVar6);
                                }
                                tg9Var = yraVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i13 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    graVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (tqaVar.getParent() != graVarArr2[z ? 1 : 0]) {
                                    bm.E2(tqaVar);
                                    graVarArr2[z ? 1 : 0].addView(tqaVar, x2f.d(-1, -1.0f, ov7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(bm.M(56.0f) + this.i2, tqaVar);
                                }
                            } else if (i13 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    graVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != graVarArr2[z ? 1 : 0]) {
                                    bm.E2(view);
                                    graVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i13 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    graVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (ipaVar != null && ipaVar.getParent() != graVarArr2[z ? 1 : 0]) {
                                    bm.E2(ipaVar);
                                    graVarArr2[z ? 1 : 0].addView(ipaVar);
                                    graVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        tg9Var = tg9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    tg9Var = tg9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                tg9Var = tg9Var6;
                z3 = true;
            }
            N1(graVarArr2[z ? 1 : 0]);
            if (z3) {
                graVarArr2[z ? 1 : 0].h.setSections(false);
                tg9Var2 = tg9Var;
            } else {
                qpa qpaVar7 = graVarArr2[z ? 1 : 0].h;
                qpaVar7.getClass();
                tg9Var2 = tg9Var;
                xyb.l(qpaVar7, 20, vxb.c6, qpaVar7.o2);
                qpaVar7.U2 = false;
                qpaVar7.I2 = null;
                qpaVar7.J2 = null;
                qpaVar7.M2 = 0.0f;
                qpaVar7.N2 = null;
                qpaVar7.O2 = null;
                qpaVar7.K2 = null;
                mf9 mf9Var = qpaVar7.H2;
                if (mf9Var != null) {
                    qpaVar7.u0(mf9Var);
                    qpaVar7.H2 = null;
                }
                jl0 jl0Var = qpaVar7.S2;
                if (jl0Var != null) {
                    qpaVar7.u0(jl0Var);
                    qpaVar7.S2 = null;
                }
            }
            M1(graVarArr2[z ? 1 : 0]);
            gra graVar7 = graVarArr2[z ? 1 : 0];
            int i14 = graVar7.F;
            qpa qpaVar8 = graVar7.h;
            if (i14 == 11) {
                qpaVar8.setItemAnimator(graVar7.d);
            } else {
                qpaVar8.setItemAnimator(null);
                if (yraVar != null && graVarArr2[z ? 1 : 0].h == yraVar.s) {
                    w06 w06Var3 = yraVar.w;
                    yraVar.s = null;
                    w06Var3.h(null);
                }
            }
            if (tqaVar != null && graVarArr2[z ? 1 : 0].F != 12 && tqaVar.getParent() == graVarArr2[z ? 1 : 0]) {
                tqaVar.a.onRemoveFromParent();
                graVarArr2[z ? 1 : 0].removeView(tqaVar);
            }
            if (view != null && graVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                gra graVar8 = graVarArr2[z ? 1 : 0];
                if (parent == graVar8) {
                    graVar8.removeView(view);
                }
            }
            if (ipaVar != null && graVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = ipaVar.getParent();
                gra graVar9 = graVarArr2[z ? 1 : 0];
                if (parent2 == graVar9) {
                    graVar9.removeView(ipaVar);
                }
            }
            int i15 = graVarArr2[z ? 1 : 0].F;
            if (i15 != 0 && i15 != 11 && !m0(i15) && (i3 = graVarArr2[z ? 1 : 0].F) != 2 && i3 != 5 && i3 != 6 && ((i3 != 7 || araVar.Y()) && (i4 = graVarArr2[z ? 1 : 0].F) != 10 && i4 != 13 && i4 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (!(yuaVar != null ? yuaVar.N : aVar.o0)) {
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
            int i16 = graVarArr2[z ? 1 : 0].F;
            if (i16 == 6) {
                if (!zqaVar.e && !zqaVar.h && zqaVar.d.isEmpty()) {
                    zqaVar.E(0L);
                }
            } else if (i16 != 7) {
                if (m0(i16)) {
                    ksa A12 = A1(graVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        rfb rfbVar = A12.s;
                        A12.Q();
                        graVarArr2[z ? 1 : 0].w.e(rfbVar != null && (rfbVar.k() || (f0() && rfbVar.g() > 0)), z);
                        z5 = (rfbVar == null || rfbVar.g() <= 0 || u0()) ? false : true;
                    }
                } else {
                    int i17 = graVarArr2[z ? 1 : 0].F;
                    if (i17 != 10 && i17 != 11 && i17 != 12 && i17 != 13 && i17 != 14) {
                        if (i17 == 15) {
                            i17 = 8;
                        }
                        csa csaVar5 = csaVarArr[i17];
                        if (!csaVar5.g && !csaVar5.i[0] && csaVar5.a.isEmpty()) {
                            csaVarArr[i17].g = true;
                            fg9Var2.f();
                            if (i17 == 0) {
                                byte b2 = csaVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar.getClassGuid(), csaVarArr[i].p, null, null);
                            }
                            i = i17;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar2.getClassGuid(), csaVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i18 = graVarArr2[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                b = 4;
                gra graVar10 = graVarArr2[z ? 1 : 0];
                cqa cqaVar = graVar10.w;
                boolean x0 = x0(graVar10.F);
                int x1 = x1(graVarArr2[z ? 1 : 0].F);
                mf0 mf0Var = cqaVar.b;
                o61 o61Var = cqaVar.f;
                mf0Var.setVisibility((x0 || v0() || o0()) ? 8 : 0);
                if (x0) {
                    o61Var.setVisibility(0);
                    o61Var.h(fi6.M0(2131744365, null), false);
                    i2 = 8;
                } else if (v0()) {
                    i2 = 8;
                    o61Var.setVisibility(8);
                } else {
                    i2 = 8;
                    cqaVar.setStickerType(11);
                    o61Var.setVisibility(!u0() ? 0 : 8);
                    o61Var.h(g(), false);
                }
                hza hzaVar = cqaVar.d;
                if (x0) {
                    hzaVar.setText(fi6.M0(2131744343, null));
                    cqaVar.e.setText(fi6.M0(2131744344, null));
                } else {
                    hzaVar.setText(fi6.M0(!u0() ? w0() ? 2131747822 : 2131747793 : 2131747850, null));
                    cqaVar.e.setText(w0() ? fi6.M0(2131747794, null) : "");
                }
                o61Var.setOnClickListener(new n29(this, x0, x1, (byte) 1));
            } else {
                gra graVar11 = graVarArr2[z ? 1 : 0];
                if (graVar11.F == 9) {
                    if (v0()) {
                        graVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        graVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        graVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        graVarArr2[z ? 1 : 0].w.setStickerType(11);
                        graVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        graVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    graVarArr2[z ? 1 : 0].w.d.setText(fi6.M0(2131747892, null));
                    graVarArr2[z ? 1 : 0].w.e.setText(w0() ? fi6.M0(2131747893, null) : "");
                    b = 4;
                    graVarArr2[z ? 1 : 0].w.f.setOnClickListener(new moa(this, b));
                    i2 = 8;
                } else {
                    b = 4;
                    graVar11.w.b.setVisibility(0);
                    graVarArr2[z ? 1 : 0].w.setStickerType(1);
                    graVarArr2[z ? 1 : 0].w.d.setText(fi6.M0(2131747813, null));
                    graVarArr2[z ? 1 : 0].w.e.setText(fi6.M0(2131745447, null));
                    i2 = 8;
                    graVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z6 = false;
            graVarArr2[z ? 1 : 0].h.setVisibility(0);
            tg9Var3 = tg9Var2;
        }
        int i19 = i6;
        gra graVar12 = graVarArr2[z ? 1 : 0];
        graVar12.b = z5;
        I1(graVar12, z6);
        graVarArr2[z ? 1 : 0].x.x1(i19);
        graVarArr2[z ? 1 : 0].h.d0();
        if (tg9Var3 != null) {
            graVarArr2[z ? 1 : 0].h.setRecycledViewPool(tg9Var3);
            graVarArr2[z ? 1 : 0].n.setRecycledViewPool(tg9Var3);
        }
        if (this.A0 == 2) {
            if (yuaVar != null ? yuaVar.N : aVar.o0) {
                this.C0 = true;
                if (yuaVar != null) {
                    yuaVar.x(true);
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
        hpa hpaVar = this.a0;
        if (hpaVar != null) {
            hpaVar.h();
            hpaVar.j();
        }
        p1(false);
        O1(z);
        yra yraVar = this.U;
        if (yraVar != null) {
            yraVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        i09 i09Var = new i09((Object) this, i, (Object) storyItem, (byte) 10);
        yfb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        m41.b0(this.y1).K(R.raw.chats_archived, bm.V2(fi6.G(1, "StoryRemovedFromAlbumTitle", str)), fi6.M0(2131743443, null), i09Var).j();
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
        yua yuaVar = this.I;
        if (yuaVar != null) {
            t7Var = yuaVar.A().a(i, i2);
        } else {
            int i3 = vxb.t8;
            int e0 = e0(i3);
            int i4 = vxb.s8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
            this.Q0.add(t7Var2);
            db9 iconView = t7Var2.getIconView();
            rxb rxbVar = this.I1;
            if (iconView != null) {
                xyb.s(t7Var2.getIconView(), i4, rxbVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                tyb M = xyb.M(i3);
                t7Var2.setBackground(background);
                xyb.j(t7Var2, background, null, M, rxbVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final /* synthetic */ void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        m41.b0(this.y1).G(R.raw.chats_archived, 5000, fi6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(vxb.s8);
                int e02 = e0(vxb.t8);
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
                            vxb.F1(t7Var.getBackground(), e02, true);
                        }
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final /* synthetic */ void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new loa(this, (byte) 14));
            return;
        }
        sqa sqaVar = this.K;
        if (sqaVar != null) {
            sqaVar.f();
        }
        asa asaVar = this.N;
        if (asaVar != null) {
            asaVar.f();
        }
        asa asaVar2 = this.O;
        if (asaVar2 != null) {
            asaVar2.f();
        }
        bsa bsaVar = this.M;
        if (bsaVar != null) {
            bsaVar.X(false);
        }
        asa asaVar3 = this.P;
        if (asaVar3 != null) {
            asaVar3.f();
        }
        wra wraVar = this.Q;
        if (wraVar != null) {
            wraVar.f();
        }
        bra braVar = this.R;
        if (braVar != null) {
            braVar.f();
        }
        vqa vqaVar = this.f0;
        if (vqaVar != null) {
            vqaVar.f();
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            ((msa) it.next()).c.f();
        }
    }

    public boolean I() {
        return this instanceof yk5;
    }

    public final void I0(int i, long j) {
        nfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        sfb sfbVar = (sfb) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = ij7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = sfbVar.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(gra graVar, boolean z) {
        boolean z3 = graVar.b && this.d;
        hf9 fastScroll = graVar.h.getFastScroll();
        ObjectAnimator objectAnimator = graVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            graVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<hf9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new dj4(fastScroll));
                graVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<hf9, Float>) property, fastScroll.getAlpha(), 1.0f);
            graVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final void J() {
        ipa ipaVar = this.b0;
        if (ipaVar != null && ipaVar.h()) {
            c39 currentPage = ipaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            ipaVar.m(false, false);
        }
        mpa mpaVar = this.c0;
        if (mpaVar == null || !mpaVar.f) {
            return;
        }
        v1(false);
    }

    public final void J0(int i, String str, long j) {
        nfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((sfb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = ij7.s1(i2).j1(A.b);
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
                int i = vxb.t8;
                tv9 c0 = vxb.c0(e0(i), 5, -1);
                tyb M = xyb.M(i);
                t7Var.setBackground(c0);
                xyb.j(t7Var, c0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        gra[] graVarArr = this.n0;
        motionEvent.offsetLocation(x - graVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - graVarArr[0].getY()) - graVarArr[0].h.getFastScroll().getY());
        return graVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        if (j != 0 || u0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = y2[i];
            csa[] csaVarArr = this.w1;
            if (csaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (ri3.B(j2)) {
                return;
            }
            csaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = csaVarArr[i2].q;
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
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new vt6(this, csaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void K1() {
        ipa ipaVar = this.b0;
        if (ipaVar != null) {
            int M = bm.M(48.0f) + this.i2;
            qm3 qm3Var = this.S0;
            ipaVar.setPaddingTop(M + (qm3Var != null ? (int) qm3Var.c(bm.M(7.0f)) : 0));
        }
    }

    public final boolean L(int i) {
        csa[] csaVarArr = this.x1.n;
        if (csaVarArr == null) {
            return false;
        }
        csa[] csaVarArr2 = this.w1;
        if (i == 0) {
            csa csaVar = csaVarArr2[i];
            if (!csaVar.h) {
                int[] iArr = csaVar.f;
                int[] iArr2 = csaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = csaVarArr2[i].f;
            int[] iArr4 = csaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        csaVarArr2[i].a.addAll(csaVarArr[i].a);
        csaVarArr2[i].c.addAll(csaVarArr[i].c);
        for (Map.Entry entry : csaVarArr[i].d.entrySet()) {
            csaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            csaVarArr2[i].b[i2] = csaVarArr[i].b[i2].clone();
            csa csaVar2 = csaVarArr2[i];
            int[] iArr5 = csaVar2.j;
            csa csaVar3 = csaVarArr[i];
            iArr5[i2] = csaVar3.j[i2];
            csaVar2.i[i2] = csaVar3.i[i2];
        }
        csaVarArr2[i].e.addAll(csaVarArr[i].e);
        return !csaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        csa[] csaVarArr = this.w1;
        if (i == 0) {
            byte b = csaVarArr[0].q;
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
        csaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, csaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), csaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        ipa ipaVar;
        mpa mpaVar;
        C(true, true);
        db9 db9Var = this.v0;
        if (db9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((ipaVar = this.b0) == null || !ipaVar.h()) && ((mpaVar = this.c0) == null || !mpaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        db9Var.setAlpha(f);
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
    public final boolean M(int i, lra lraVar) {
        final ?? r14;
        lra lraVar2;
        lra lraVar3;
        rfb rfbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        hpa hpaVar;
        ?? r13;
        String str;
        c8 c8Var;
        boolean z;
        lra lraVar4;
        c8 c8Var2;
        c8 c8Var3;
        msa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        ij7 s1 = ij7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b = 3;
        byte b2 = 2;
        byte b3 = 0;
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i2 = z1.b;
            lraVar.e2(R.drawable.menu_add_stories, new qoa(this, i2, b3), fi6.M0(2131744358, null), false, true);
            h(lraVar, eVar, this.m1, i2);
            lraVar.e2(R.drawable.tabs_reorder, new qoa(this, i2, b2), fi6.M0(2131744350, null), false, true);
            lraVar.e2(R.drawable.msg_delete, new qoa(this, i2, b), fi6.M0(2131744356, null), true, true);
            lraVar.w0();
            i(lraVar);
            return true;
        }
        byte b4 = 13;
        byte b5 = 5;
        byte b6 = 8;
        if (i == 14) {
            ipa ipaVar = this.b0;
            if (ipaVar != null) {
                c39 currentPage = ipaVar.getCurrentPage();
                r6b r6bVar = currentPage == null ? null : currentPage.e;
                if (r6bVar != null) {
                    long j2 = ipaVar.c;
                    int i3 = ipaVar.b;
                    boolean w = j2 == wkc.h(i3).e() ? true : j2 >= 0 ? false : bf2.w(5, ij7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (r6bVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = lraVar.e2(R.drawable.menu_sort_value, new ty9((Object) r6bVar, (Object) runnableArr, (byte) 27), fi6.M0(2131750146, null), false, false);
                        z = true;
                    }
                    if (ipaVar.b()) {
                        lraVar.e2(R.drawable.menu_folder_add, new loa(this, (byte) 12), fi6.M0(2131750047, str), false, true);
                        z = true;
                    }
                    if (ipaVar.e.h()) {
                        if (!r6bVar.i().isEmpty() || currentPage.d) {
                            lraVar.e2(R.drawable.tabs_reorder, new loa(this, b4), fi6.M0(2131749981, str), false, true);
                            lraVar4 = lraVar;
                        } else {
                            lraVar4 = lraVar;
                        }
                        z = true;
                    } else {
                        lraVar4 = lraVar;
                    }
                    if (z) {
                        lraVar4.w0();
                    }
                    c8 B0 = lraVar4.B0(fi6.M0(2131750144, str));
                    c8 B02 = lraVar4.B0(fi6.M0(2131750148, str));
                    c8 B03 = lraVar4.B0(fi6.M0(2131750143, str));
                    c8 B04 = lraVar4.B0(fi6.M0(2131750145, str));
                    if (w) {
                        lraVar4.w0();
                        c8 B05 = lraVar4.B0(fi6.M0(2131750150, str));
                        c8Var3 = lraVar4.B0(fi6.M0(2131750149, str));
                        c8Var2 = B05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    r6b r6bVar2 = r6bVar;
                    aba abaVar = new aba(c8Var, r6bVar2, B0, B02, B03, B04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = abaVar;
                    abaVar.run();
                    g39.l(B0, r6bVar2, runnableArr[0], 1);
                    g39.l(B02, r6bVar2, runnableArr[0], 2);
                    g39.l(B03, r6bVar2, runnableArr[0], 4);
                    g39.l(B04, r6bVar2, runnableArr[0], 8);
                    if (w) {
                        g39.l(c8Var4, r6bVar2, runnableArr[0], 256);
                        g39.l(c8Var5, r6bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (hpaVar = this.a0) == null) {
            byte b7 = 11;
            if (i == 11) {
                lraVar.e2(R.drawable.msg_discussion, new loa(this, (byte) 9), fi6.M0(2131745504, null), false, true);
                lraVar.w0();
                lraVar.e2(R.drawable.msg_home, new loa(this, (byte) 10), fi6.M0(2131754383, null), false, true);
                lraVar.e2(R.drawable.msg_delete, new loa(this, b7), fi6.M0(2131751549, null), false, true);
                return true;
            }
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                lraVar2 = lraVar;
                lraVar2.e2(R.drawable.menu_album_add, new loa(this, (byte) 3), fi6.M0(2131744367, null), false, true);
                lraVar2.w0();
            } else {
                lraVar2 = lraVar;
                r14 = 1;
            }
            i(lraVar2);
            if (ri3.B(j)) {
                return r14;
            }
            if (X1 != null && X1.bot) {
                return r14;
            }
            lraVar2.e2(R.drawable.msg_calendar2, new qoa(this, i, r14), fi6.M0(2131752617, null), false, true);
            if (this.g1 == null || w0() || (M0 = ij7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                lraVar3 = lraVar;
            } else {
                lraVar3 = lraVar;
                lraVar3.e2(R.drawable.msg_archive, new loa(this, (byte) 4), fi6.M0(2131747452, null), false, true);
            }
            csa[] csaVarArr = this.w1;
            if (!m0) {
                csa csaVar = csaVarArr[0];
                if (!csaVar.w || !csaVar.v) {
                    boolean[] zArr = csaVar.i;
                    if (zArr[0] && zArr[r14] && csaVar.l) {
                        return r14;
                    }
                }
            }
            lraVar3.w0();
            final c8 B06 = lraVar3.B0(fi6.M0(2131748371, null));
            final c8 B07 = lraVar3.B0(fi6.M0(2131748370, null));
            if (!m0) {
                final byte b8 = 0;
                byte b9 = csaVarArr[0].q;
                B06.setChecked((b9 == 0 || b9 == r14) ? r14 : false);
                byte b10 = csaVarArr[0].q;
                B07.setChecked((b10 == 0 || b10 == 2) ? r14 : false);
                B06.setOnClickListener(new View.OnClickListener(this) { // from class: soa
                    public final /* synthetic */ nsa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b8;
                        final c8 c8Var6 = B07;
                        final c8 c8Var7 = B06;
                        final nsa nsaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                nsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: voa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b13 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        nsa nsaVar2 = nsaVar;
                                        switch (b13) {
                                            case 0:
                                                nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                nsaVar2.y();
                                                break;
                                            default:
                                                nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                nsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                nsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: voa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        nsa nsaVar2 = nsaVar;
                                        switch (b132) {
                                            case 0:
                                                nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                nsaVar2.y();
                                                break;
                                            default:
                                                nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                nsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                B07.setOnClickListener(new View.OnClickListener(this) { // from class: soa
                    public final /* synthetic */ nsa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = r14;
                        final c8 c8Var6 = B06;
                        final c8 c8Var7 = B07;
                        final nsa nsaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                nsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: voa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        nsa nsaVar2 = nsaVar;
                                        switch (b132) {
                                            case 0:
                                                nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                nsaVar2.y();
                                                break;
                                            default:
                                                nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                nsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                nsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: voa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        nsa nsaVar2 = nsaVar;
                                        switch (b132) {
                                            case 0:
                                                nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                nsaVar2.y();
                                                break;
                                            default:
                                                nsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                nsaVar2.y();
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
            final ksa A1 = A1(i);
            if (A1 != null && (rfbVar = A1.s) != null) {
                B06.setChecked(rfbVar.n);
                B07.setChecked(A1.s.o);
            }
            final byte b11 = 0;
            B06.setOnClickListener(new View.OnClickListener(this) { // from class: roa
                public final /* synthetic */ nsa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b12 = b11;
                    final ksa ksaVar = A1;
                    final c8 c8Var6 = B07;
                    final c8 c8Var7 = B06;
                    nsa nsaVar = this.b;
                    switch (b12) {
                        case 0:
                            final byte b13 = 0;
                            nsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: toa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rfb rfbVar2;
                                    rfb rfbVar3;
                                    byte b14 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    ksa ksaVar2 = ksaVar;
                                    switch (b14) {
                                        case 0:
                                            if (ksaVar2 != null && (rfbVar2 = ksaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                rfbVar2.n = z3;
                                                rfbVar2.o = z4;
                                                rfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (ksaVar2 != null && (rfbVar3 = ksaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                rfbVar3.n = z5;
                                                rfbVar3.o = z6;
                                                rfbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            nsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: toa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rfb rfbVar2;
                                    rfb rfbVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    ksa ksaVar2 = ksaVar;
                                    switch (b142) {
                                        case 0:
                                            if (ksaVar2 != null && (rfbVar2 = ksaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                rfbVar2.n = z3;
                                                rfbVar2.o = z4;
                                                rfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (ksaVar2 != null && (rfbVar3 = ksaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                rfbVar3.n = z5;
                                                rfbVar3.o = z6;
                                                rfbVar3.d(true);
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
            B07.setOnClickListener(new View.OnClickListener(this) { // from class: roa
                public final /* synthetic */ nsa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b122 = b12;
                    final ksa ksaVar = A1;
                    final c8 c8Var6 = B06;
                    final c8 c8Var7 = B07;
                    nsa nsaVar = this.b;
                    switch (b122) {
                        case 0:
                            final byte b13 = 0;
                            nsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: toa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rfb rfbVar2;
                                    rfb rfbVar3;
                                    byte b142 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    ksa ksaVar2 = ksaVar;
                                    switch (b142) {
                                        case 0:
                                            if (ksaVar2 != null && (rfbVar2 = ksaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                rfbVar2.n = z3;
                                                rfbVar2.o = z4;
                                                rfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (ksaVar2 != null && (rfbVar3 = ksaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                rfbVar3.n = z5;
                                                rfbVar3.o = z6;
                                                rfbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            nsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: toa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rfb rfbVar2;
                                    rfb rfbVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    ksa ksaVar2 = ksaVar;
                                    switch (b142) {
                                        case 0:
                                            if (ksaVar2 != null && (rfbVar2 = ksaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                rfbVar2.n = z3;
                                                rfbVar2.o = z4;
                                                rfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (ksaVar2 != null && (rfbVar3 = ksaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                rfbVar3.n = z5;
                                                rfbVar3.o = z6;
                                                rfbVar3.d(true);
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
        int itemsCount = hpaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().n4.B2.f()) {
            String M02 = fi6.M0(2131746359, null);
            loa loaVar = new loa(this, b5);
            r13 = 0;
            lraVar.e2(R.drawable.msg_addbot, loaVar, M02, false, true);
        } else {
            r13 = 0;
        }
        if (itemsCount > 1 && !hpaVar.d()) {
            lraVar.e2(R.drawable.tabs_reorder, new loa(this, (byte) 6), fi6.M0(2131746332, r13), false, true);
        }
        if (itemsCount > 0) {
            lraVar.e2(R.drawable.msg_select, new loa(this, (byte) 7), fi6.M0(hpaVar.d() ? 2131746330 : 2131746331, r13), false, true);
        }
        if (!TextUtils.isEmpty(hpaVar.getCurrentLang())) {
            lraVar.e2(R.drawable.msg_delete, new loa(this, b6), fi6.a0(r13, r13, 2131746333, qdc.F0(hpaVar.getCurrentLang(), r13, r13, false)), true, true);
            return true;
        }
        return true;
    }

    public int M0() {
        return 0;
    }

    public final void M1(gra graVar) {
        boolean g1 = graVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                graVar.h.setSectionsDrawBackground(false);
                qpa qpaVar = graVar.h;
                qpaVar.setSectionsBackgroundDrawer(new u0a(this, qpaVar, (byte) 6));
            }
            graVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                graVar.h.setSectionsDrawBackground(this.h2);
            }
            graVar.setDrawPageBackground((!this.h2 || g1 || graVar.F == 15) ? false : true);
        }
        if (graVar.F != 15) {
            graVar.setClipToOutline(false);
            graVar.setBackground(null);
            graVar.setWallpaper(null);
            return;
        }
        Drawable drawable = graVar.P;
        if (drawable == null) {
            drawable = graVar.getBackground();
        }
        Drawable d = gv8.d(drawable, this.y1.getCurrentAccount(), this.m1, vxb.I.o());
        if (this.h2) {
            graVar.setBackground(null);
            graVar.setClipToOutline(false);
            graVar.setWallpaper(d);
        } else {
            graVar.setWallpaper(null);
            graVar.setBackground(d);
            graVar.setOutlineProvider(new sj((byte) 17));
            graVar.setClipToOutline(true);
        }
    }

    public final void N(int i, ag9 ag9Var, boolean z) {
        nra nraVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((lb6) ag9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    nraVar = null;
                    break;
                } else {
                    if (K0 <= ((nra) arrayList.get(i2)).b) {
                        nraVar = (nra) arrayList.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (nraVar == null) {
                nraVar = (nra) o40.h(1, arrayList);
            }
            if (nraVar != null) {
                z0(i, nraVar.d, nraVar.b + 1, z);
            }
        }
    }

    public final void N1(gra graVar) {
        int i = graVar.F;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = x2f.d(-1, -1.0f, ov7.D1, f, f2, f3, f3);
        d.topMargin = Z(graVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = graVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        graVar.s.setLayoutParams(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        gra[] graVarArr;
        gra graVar;
        int i;
        fg9 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                graVarArr = this.n0;
                if (i2 >= graVarArr.length) {
                    graVar = null;
                    break;
                }
                graVar = graVarArr[i2];
                if (graVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (graVar != null) {
                boolean m0 = m0(graVar.F);
                float f = this.q1;
                csa[] csaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            csaVarArr[0].g(false);
                        }
                        graVar.n.setVisibility(8);
                        graVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new hqa(this, graVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new nr1(this, z, m0 ? 1 : 0, graVar));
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
                    doa.A(i3);
                } else if (Y(graVar.F) >= 5) {
                    doa.E(this.t1);
                }
                for (int i4 = 0; i4 < graVarArr.length; i4++) {
                    gra graVar2 = graVarArr[i4];
                    if (graVar2 != null && graVar2.h != null && (((i = graVar2.F) == 0 || m0(i)) && (adapter = graVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            csaVarArr[0].g(false);
                        }
                        graVarArr[i4].n.setVisibility(8);
                        graVarArr[i4].x.x1(iArr[m0 ? 1 : 0]);
                        graVarArr[i4].h.d0();
                        graVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            bm.Y3(graVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (int i5 = 0; i5 < graVarArr.length; i5++) {
                    gra graVar3 = graVarArr[i5];
                    if (graVar3.F == this.s1) {
                        View m = graVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        gra graVar4 = graVarArr[i5];
                        graVar4.x.g1(this.s, (-graVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            gra[] graVarArr = this.n0;
            if (i >= graVarArr.length) {
                return;
            }
            int childCount = graVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = graVarArr[i].h.getChildAt(i2);
                if (childAt instanceof foa) {
                    ((foa) childAt).b(false, z);
                } else if (childAt instanceof qsa) {
                    ((qsa) childAt).i(false, z);
                } else if (childAt instanceof ioa) {
                    ((ioa) childAt).f(false, z);
                } else if (childAt instanceof boa) {
                    ((boa) childAt).e(false, z);
                } else if (childAt instanceof mz2) {
                    ((mz2) childAt).c(false, z);
                } else if (childAt instanceof ji3) {
                    ((ji3) childAt).c0(false, z);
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
        rfb rfbVar;
        rfb rfbVar2;
        this.K1.a();
        vqa vqaVar = this.f0;
        if (vqaVar != null && (rfbVar2 = vqaVar.s) != null && rfbVar2 != null) {
            rfbVar2.z(vqaVar.w);
        }
        gpa gpaVar = this.h0;
        if (gpaVar != null && (rfbVar = gpaVar.s) != null && rfbVar != null) {
            rfbVar.z(gpaVar.w);
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            lsa lsaVar = ((msa) it.next()).c;
            rfb rfbVar3 = lsaVar.s;
            if (rfbVar3 != null && rfbVar3 != null) {
                rfbVar3.z(lsaVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        gra[] graVarArr = this.n0;
        gra graVar = graVarArr[1];
        float f2 = 0.0f;
        if (graVar != null && graVar.F == 11) {
            f2 = 0.0f + f;
        }
        gra graVar2 = graVarArr[0];
        if (graVar2 != null && graVar2.F == 11) {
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
        hpa hpaVar;
        if (!o0()) {
            return fi6.M0(2131752992, null);
        }
        if (z && (hpaVar = this.a0) != null) {
            return hpaVar.getBotPreviewsSubtitle();
        }
        vqa vqaVar = this.f0;
        if (vqaVar == null || vqaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < vqaVar.s.i.size(); i3++) {
                xa7 xa7Var = (xa7) vqaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = xa7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (xa7.M4(messageMedia.document)) {
                        i2++;
                    } else if (xa7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return fi6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(fi6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(fi6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, xa7 xa7Var, int i2) {
        String str;
        if (xa7Var == null || this.r1) {
            return;
        }
        mpa mpaVar = this.c0;
        if (mpaVar == null || !mpaVar.f) {
            int i3 = 0;
            i3 = 0;
            if (this.F1) {
                int i4 = 8;
                if (i2 == 8 && !q()) {
                    return;
                }
                char c = xa7.B0(xa7Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0) {
                    sparseArrayArr[c].remove(xa7Var.f1());
                    if (!xa7Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(xa7Var.f1(), xa7Var);
                    if (!xa7Var.s(null, false)) {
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
                if (view instanceof foa) {
                    ((foa) view).b(sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0, true);
                } else if (view instanceof rsa) {
                    ((rsa) view).b(0, sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0, true);
                } else if (view instanceof ioa) {
                    ((ioa) view).f(sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0, true);
                } else if (view instanceof boa) {
                    ((boa) view).e(sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0, true);
                } else if (view instanceof mz2) {
                    ((mz2) view).c(sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0, true);
                } else if (view instanceof qsa) {
                    ((qsa) view).i(sparseArrayArr[c].indexOfKey(xa7Var.f1()) >= 0, true);
                }
            } else {
                spa spaVar = this.u1;
                csa[] csaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    csa csaVar = csaVarArr[i2];
                    int i5 = i - csaVar.m;
                    if (i5 >= 0 && i5 < csaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(csaVarArr[i2].a, i5, this.m1, this.f1, this.G, spaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof boa) {
                        ((boa) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = csaVarArr[i2].a.indexOf(xa7Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(go4.t(xa7Var), 0, 0L, 0L, 0L, spaVar);
                    } else {
                        PhotoViewer.r0().n1(csaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, spaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof foa) {
                        foa foaVar = (foa) view;
                        TLRPC.Document F0 = xa7Var.F0();
                        if (foaVar.H) {
                            if (xa7Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = csaVarArr[i2].a.indexOf(xa7Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(go4.t(xa7Var), 0, 0L, 0L, 0L, spaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(csaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, spaVar);
                                    return;
                                }
                            }
                            bm.t2(xa7Var, eVar.getParentActivity(), eVar);
                        } else if (foaVar.G) {
                            eVar.getFileLoader().g(F0);
                            foaVar.f(true);
                        } else {
                            xa7 message = foaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Z(F0, message, 0, 0);
                            foaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = xa7.o1(xa7Var.k) != null ? xa7.o1(xa7Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.I1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(xa7Var) == null) {
                                    eVar.createArticleViewer(false).L(xa7Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                hy3.D0(eVar, xa7Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((ioa) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            c1(str);
                        }
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                } else if (m0(i2)) {
                    ksa A1 = A1(i2);
                    rfb rfbVar = A1 != null ? A1.s : null;
                    if (rfbVar == null) {
                        return;
                    }
                    gmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int f1 = xa7Var.f1();
                    ggb a = ggb.a(this.n0[0].h);
                    a.e = new qn9(rfbVar, (byte) 29);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = bm.M(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, f1, rfbVar, a);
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
        gra graVar = this.n0[1];
        byte b = 0;
        boolean z = graVar != null && graVar.F == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new woa(this, z, b)).setDuration(420L).setInterpolator(f73.h).start();
    }

    public final gra R(int i) {
        int i2 = 0;
        while (true) {
            gra[] graVarArr = this.n0;
            if (i2 >= graVarArr.length) {
                return null;
            }
            gra graVar = graVarArr[i2];
            if (graVar != null && graVar.F == i) {
                return graVar;
            }
            i2++;
        }
    }

    public final boolean R0(xa7 xa7Var, View view, int i, boolean z) {
        mpa mpaVar;
        final TL_stories.StoryItem storyItem;
        vqa vqaVar;
        rfb rfbVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && xa7Var != null && ((mpaVar = this.c0) == null || !mpaVar.f)) {
                bm.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(x0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = xa7.B0(xa7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(xa7Var.f1(), xa7Var);
                    if (!xa7Var.s(null, false)) {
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
                    if (view instanceof foa) {
                        ((foa) view).b(true, true);
                    } else if (view instanceof rsa) {
                        ((rsa) view).b(i, true, true);
                    } else if (view instanceof ioa) {
                        ((ioa) view).f(true, true);
                    } else if (view instanceof boa) {
                        ((boa) view).e(true, true);
                    } else if (view instanceof mz2) {
                        ((mz2) view).c(true, true);
                    } else if (view instanceof qsa) {
                        ((qsa) view).i(true, true);
                    }
                    if (!this.F1) {
                        p1(true);
                    }
                    N0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
                if (view instanceof qsa) {
                    qsa qsaVar = (qsa) view;
                    qsaVar.k(qsaVar.r, qsaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = xa7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean x0 = x0(getClosestTab());
                    q06 L = q06.L(eVar, view);
                    q06 M = L.M();
                    M.b(R.drawable.ic_ab_back, fi6.M0(2131753742, null), new uo1(L, b), false);
                    M.k();
                    q06.e(M, getStoriesController().A(j, true), hashSet, true, new aq9((Object) this, (Object) storyItem2, L, (byte) 24), new tv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, fi6.M0(2131744365, null), new j20(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, fi6.M0(2131744349, null), new mla((Object) this, (Object) xa7Var, (Object) view, i, (byte) 4), false);
                    final byte b3 = 3;
                    if (x0) {
                        int x1 = x1(getClosestTab());
                        String v = getStoriesController().v(x1, j);
                        L.b(R.drawable.tabs_reorder, fi6.M0(2131744350, null), new qoa(this, x1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, fi6.M0(2131744351, null), new mla((Object) this, x1, (Object) storyItem, (Object) v, (byte) 5), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (vqaVar = this.f0) != null && (rfbVar = vqaVar.s) != null) {
                            if (rfbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, fi6.M0(2131744347, null), new Runnable(this) { // from class: yoa
                                    public final /* synthetic */ nsa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        nsa nsaVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.I1, nsaVar.getContext());
                                                String M0 = fi6.M0(2131751446, null);
                                                de deVar = alertDialog$Builder.a;
                                                deVar.S = M0;
                                                deVar.U = fi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(fi6.M0(2131751557, null), new cpa(nsaVar, storyItem3));
                                                alertDialog$Builder.g(fi6.M0(2131752564, null), new gja((byte) 6));
                                                deVar.show();
                                                deVar.i();
                                                break;
                                            case 1:
                                                nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                nsaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, fi6.M0(2131744352, null), new Runnable(this) { // from class: yoa
                                    public final /* synthetic */ nsa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        nsa nsaVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.I1, nsaVar.getContext());
                                                String M0 = fi6.M0(2131751446, null);
                                                de deVar = alertDialog$Builder.a;
                                                deVar.S = M0;
                                                deVar.U = fi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(fi6.M0(2131751557, null), new cpa(nsaVar, storyItem3));
                                                alertDialog$Builder.g(fi6.M0(2131752564, null), new gja((byte) 6));
                                                deVar.show();
                                                deVar.i();
                                                break;
                                            case 1:
                                                nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                nsaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, fi6.M0(2131744357, null), new Runnable(this) { // from class: yoa
                            public final /* synthetic */ nsa b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                nsa nsaVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.I1, nsaVar.getContext());
                                        String M0 = fi6.M0(2131751446, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = fi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(fi6.M0(2131751557, null), new cpa(nsaVar, storyItem3));
                                        alertDialog$Builder.g(fi6.M0(2131752564, null), new gja((byte) 6));
                                        deVar.show();
                                        deVar.i();
                                        break;
                                    case 1:
                                        nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        nsaVar.G0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, fi6.M0(2131751557, null), new Runnable(this) { // from class: yoa
                        public final /* synthetic */ nsa b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            nsa nsaVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.I1, nsaVar.getContext());
                                    String M0 = fi6.M0(2131751446, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = fi6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(fi6.M0(2131751557, null), new cpa(nsaVar, storyItem3));
                                    alertDialog$Builder.g(fi6.M0(2131752564, null), new gja((byte) 6));
                                    deVar.show();
                                    deVar.i();
                                    break;
                                case 1:
                                    nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    nsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    nsaVar.G0(storyItem3);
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
        rfb rfbVar;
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
            xa7 xa7Var = (xa7) sparseArrayArr[0].valueAt(i);
            vqa vqaVar = this.f0;
            if (vqaVar != null && (rfbVar = vqaVar.s) != null && !rfbVar.m(xa7Var.f1())) {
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
        ipa ipaVar;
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
        fsa fsaVar;
        iqa iqaVar = this.L0;
        if (iqaVar == null) {
            return;
        }
        boolean z12 = !this.G1.t() ? false : z;
        boolean z13 = (this.W == null || (fsaVar = this.x1) == null || !fsaVar.f) ? false : true;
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
        int i14 = ((ri3.D(j) || ri3.y(j)) && !ri3.B(j) && (((userFull = this.h1) != null && userFull.stories_pinned_available) || (((chatFull = this.g1) != null && chatFull.stories_pinned_available) || w0())) && l0()) ? i : 0;
        ipa ipaVar2 = this.b0;
        int i15 = i13;
        boolean z15 = (ipaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z16 = z12;
                int i17 = this.W1 == iqaVar.p0 ? i : 0;
                boolean z17 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z17 == iqaVar.e(8) ? i18 + 1 : i18;
                if (z14 != iqaVar.e(13)) {
                    i2++;
                }
                if (u0() != iqaVar.e(8)) {
                    i2++;
                }
                if (z15 == iqaVar.e(14) || (ipaVar2 != null && z15 && this.V1 != ipaVar2.getLastEmojisHash())) {
                    i2++;
                }
                w0 = w0();
                int i19 = 14;
                yqa yqaVar = this.d0;
                int[] iArr2 = this.a1;
                if (w0) {
                    z3 = z15;
                    int i20 = i2;
                    int i21 = (yqaVar.d == null ? i : false) == iqaVar.e(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z10 = i;
                        i8 = 0;
                    } else {
                        z10 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z10 == iqaVar.e(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z11 = i;
                        i9 = z11;
                    } else {
                        i9 = i;
                        z11 = false;
                    }
                    int i24 = i23;
                    int i25 = z11 == iqaVar.e(i9) ? i24 + 1 : i24;
                    if (ri3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == iqaVar.e(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == iqaVar.e(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == iqaVar.e(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == iqaVar.e(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == iqaVar.e(6) ? i30 + 1 : i30;
                    boolean z18 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z18 != iqaVar.e(10) ? i32 + 1 : i32;
                    z4 = k0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z5 = z18;
                    if (z4 != iqaVar.e(11)) {
                        i2++;
                    }
                    if (z13 != iqaVar.e(12)) {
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
                        TransitionManager.beginDelayedTransition(iqaVar.getTabsContainer(), transitionSet);
                        iqaVar.V = iqaVar.w;
                        iqaVar.W = iqaVar.x;
                    } else {
                        iArr = iArr2;
                        z6 = z13;
                    }
                    SparseArray g = iqaVar.g();
                    if (i2 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (u0()) {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                        arrayList.add(new Pair(8, fi6.M0(2131746277, null)));
                        iqaVar.c0 = (short) 420;
                    } else {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, fi6.M0(2131746334, str)));
                    } else if ((ri3.D(j) || ri3.y(j)) && !ri3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || w0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, fi6.M0(2131746369, null)));
                            iqaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, fi6.M0(2131746277, null)));
                            if (w0()) {
                                arrayList.add(new Pair(9, fi6.M0(2131746369, null)));
                            }
                        }
                    }
                    if (z3) {
                        String M02 = fi6.M0(2131746318, null);
                        HashMap hashMap = g39.a0;
                        r6b r6bVar = ipaVar2.d;
                        Object obj2 = "";
                        if (r6bVar == null) {
                            ipaVar = ipaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = r6bVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = g;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(wkc.t0), Long.valueOf(ipaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (r6bVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                ipaVar = ipaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    ipaVar = ipaVar2;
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
                                    ipaVar2 = ipaVar;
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
                                    this.V1 = ipaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.V1 = ipaVar.getLastEmojisHash();
                            }
                        }
                        z9 = z6;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.V1 = ipaVar.getLastEmojisHash();
                    } else {
                        sparseArray = g;
                        num = 4;
                        i3 = i12;
                        z9 = z6;
                    }
                    if (z7) {
                        arrayList.add(new Pair(13, fi6.M0(2131746334, null)));
                    }
                    int i35 = 2131745047;
                    if (!w0()) {
                        if (z8) {
                            str3 = null;
                            arrayList.add(new Pair(11, fi6.M0(2131745547, null)));
                        } else {
                            str3 = null;
                        }
                        if (yqaVar.d != null) {
                            arrayList.add(new Pair(7, fi6.M0(2131749150, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && yqaVar.d == null) {
                                arrayList.add(new Pair(0, fi6.M0(2131745040, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, fi6.M0(2131745041, null)));
                                if (z9) {
                                    arrayList.add(new Pair(12, fi6.M0(2131745533, str4)));
                                    ij7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, fi6.M0(2131745048, null)));
                                } else {
                                    str5 = null;
                                }
                                if (ri3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, fi6.M0(2131745044, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, fi6.M0(2131745039, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, fi6.M0(2131745037, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, fi6.M0(2131745039, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, fi6.M0(2131745036, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, fi6.M0(2131745047, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, fi6.M0(2131745046, str5)));
                                }
                                if (z5) {
                                    arrayList.add(new Pair(10, fi6.M0(i3 > 0 ? 2131744952 : 2131744948, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z9) {
                        }
                        if (iArr[1] <= 0) {
                        }
                        if (ri3.B(j)) {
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
                    if (iqaVar.p0) {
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
                                        M0 = fi6.M0(2131745040, null);
                                    } else if (i36 == 1) {
                                        M0 = fi6.M0(2131745048, null);
                                    } else if (i36 == 2) {
                                        M0 = fi6.M0(2131745036, null);
                                    } else if (i36 == 3) {
                                        M0 = fi6.M0(2131745044, null);
                                    } else if (i36 == 4) {
                                        M0 = fi6.M0(2131745039, null);
                                    } else if (i36 == 5) {
                                        M0 = fi6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = fi6.M0(2131746277, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = fi6.M0(2131746318, null);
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
                                if (iqaVar.e(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    iqaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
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
                this.W1 = iqaVar.p0;
                iqaVar.c();
                W0();
                D();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z162 = z12;
        if (this.W1 == iqaVar.p0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z17 == iqaVar.e(8)) {
        }
        if (z14 != iqaVar.e(13)) {
        }
        if (u0() != iqaVar.e(8)) {
        }
        if (z15 == iqaVar.e(14)) {
        }
        i2++;
        w0 = w0();
        int i192 = 14;
        yqa yqaVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (w0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.W1 = iqaVar.p0;
        iqaVar.c();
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
        gra[] graVarArr = this.n0;
        if (f != 1.0f || graVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                graVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                graVarArr[1].setTranslationX(graVarArr[0].getMeasuredWidth() - (graVarArr[0].getMeasuredWidth() * f));
            } else {
                graVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                graVarArr[1].setTranslationX((graVarArr[0].getMeasuredWidth() * f) - graVarArr[0].getMeasuredWidth());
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
                gra graVar = graVarArr[0];
                graVarArr[0] = graVarArr[1];
                graVarArr[1] = graVar;
                graVar.setVisibility(8);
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
        gra[] graVarArr = this.n0;
        gra graVar = graVarArr[0];
        if (graVar == null) {
            return null;
        }
        int i = graVar.F;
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
                doa.A(T);
            } else if (Y(graVarArr[0].F) >= 5 || x0(graVarArr[0].F)) {
                doa.E(T);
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
        gra[] graVarArr = this.n0;
        gra graVar = graVarArr[0];
        if (graVar == null) {
            return null;
        }
        if (this.n1 && m0(graVar.F)) {
            return null;
        }
        int i = graVarArr[0].F;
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
                doa.A(T);
            } else if (Y(graVarArr[0].F) >= 5 || x0(graVarArr[0].F)) {
                doa.E(T);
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
        gra[] graVarArr = this.n0;
        gra graVar = graVarArr[1];
        if (graVar != null && h0(graVar.F)) {
            f2 = 0.0f + f;
        }
        gra graVar2 = graVarArr[0];
        return (graVar2 == null || !h0(graVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public void W0() {
        boolean z = w0() || n0();
        isa isaVar = this.h0.x;
        if (isaVar != null) {
            isaVar.b(z && getClosestTab() == 9);
        }
        isa isaVar2 = this.f0.x;
        if (isaVar2 != null) {
            isaVar2.b(z && getClosestTab() == 8);
        }
        for (msa msaVar : this.r2.values()) {
            lsa lsaVar = msaVar.c;
            if (lsaVar.s != null) {
                lsaVar.x.b(z && getClosestTab() == msaVar.a);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            fqa fqaVar = this.M0;
            t7Var.setSearchFieldHint(fi6.M0((fqaVar != null && fqaVar.a() && getSelectedTab() == 11) ? 2131745508 : 2131745476, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        gra[] graVarArr = this.n0;
        gra graVar = graVarArr[1];
        if (graVar != null && t0(graVar.F) && graVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        gra graVar2 = graVarArr[0];
        return (graVar2 == null || !t0(graVar2.F) || graVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        ksa A1;
        rfb rfbVar;
        if (!m0(i) || (A1 = A1(i)) == null || (rfbVar = A1.s) == null) {
            return 0;
        }
        return rfbVar.g();
    }

    public final void Y0(int i, long j, e eVar) {
        new fba(eVar, j, this.p1[1], new nt7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        mpa mpaVar = this.c0;
        return (int) ((mpaVar == null || !(x0(i) || i == 8)) ? 0.0f : mpaVar.getVisibilityFactor() * bm.M(40.0f));
    }

    public final void Z0(int i, long j, e eVar) {
        dk.s0(eVar, fi6.M0(2131751557, null), bm.V2(fi6.a0(null, null, 2131744355, getStoriesController().v(i, j))), fi6.M0(2131751557, null), true, new ld2((Object) this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        rxb resourceProvider = eVar.getResourceProvider();
        fg fgVar = new fg((Object) this, j, i, (byte) 6);
        Pattern pattern = dk.a;
        dk.O(context, eVar, fi6.M0(2131744342, null), fi6.M0(2131744341, null), fi6.M0(2131744340, null), v, 12, fi6.M0(2131745920, null), resourceProvider, fgVar);
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.ui));
        hashSet.add(Integer.valueOf(vxb.X5));
        hashSet.add(Integer.valueOf(vxb.si));
        hashSet.add(Integer.valueOf(vxb.ti));
        hashSet.add(Integer.valueOf(vxb.E6));
        hashSet.add(Integer.valueOf(vxb.D6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.kj));
        hashSet.add(Integer.valueOf(vxb.ri));
        hashSet.add(Integer.valueOf(vxb.u6));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.T8));
        hashSet.add(Integer.valueOf(vxb.R8));
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.g6));
        hashSet.add(Integer.valueOf(vxb.di));
        hashSet.add(Integer.valueOf(vxb.Y6));
        hashSet.add(Integer.valueOf(vxb.Z6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.r7));
        hashSet.add(Integer.valueOf(vxb.n7));
        hashSet.add(Integer.valueOf(vxb.q7));
        hashSet.add(Integer.valueOf(vxb.Vd));
        hashSet.add(Integer.valueOf(vxb.hd));
    }

    public final void b1(int i, boolean z) {
        gra[] graVarArr = this.n0;
        if (graVarArr[0].F == i) {
            return;
        }
        gra graVar = graVarArr[1];
        graVar.F = i;
        graVar.setVisibility(0);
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
            gra[] graVarArr = this.n0;
            if (i2 >= graVarArr.length) {
                break;
            }
            gra graVar = graVarArr[i2];
            if (graVar != null) {
                int i4 = graVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = graVarArr[i2].getTranslationX();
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
            gra[] graVarArr = this.n0;
            if (i2 >= graVarArr.length) {
                return f;
            }
            gra graVar = graVarArr[i2];
            if (graVar != null) {
                int i3 = graVar.F;
                if ((z && i == 8 && x0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(graVarArr[i2].getTranslationX() / getWidth())) + f;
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
    @Override // kv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qpa qpaVar;
        xa7 xa7Var;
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
        sqa sqaVar;
        qpa qpaVar2;
        int i7;
        int i8;
        qpa qpaVar3;
        int i9 = ov7.X;
        fg9 fg9Var = this.R;
        fg9 fg9Var2 = this.P;
        bsa bsaVar = this.M;
        fg9 fg9Var3 = this.O;
        fg9 fg9Var4 = this.N;
        e eVar = this.y1;
        wra wraVar = this.Q;
        sqa sqaVar2 = this.K;
        long j = this.m1;
        gra[] graVarArr = this.n0;
        csa[] csaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != csaVarArr[intValue3].p) {
                if (this.x1 == null || !csaVarArr[intValue3].a.isEmpty() || csaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    fg9Var = sqaVar2;
                } else if (intValue3 == 1) {
                    fg9Var = fg9Var4;
                } else if (intValue3 == 2) {
                    fg9Var = fg9Var3;
                } else if (intValue3 == 3) {
                    fg9Var = bsaVar;
                } else if (intValue3 == 4) {
                    fg9Var = fg9Var2;
                } else if (intValue3 != 5) {
                    fg9Var = intValue3 == 15 ? wraVar : null;
                }
                if (fg9Var != null) {
                    for (int i10 = 0; i10 < graVarArr.length; i10++) {
                        gra graVar = graVarArr[i10];
                        if (graVar != null && (qpaVar2 = graVar.h) != null && qpaVar2.getAdapter() == fg9Var) {
                            graVarArr[i10].h.H0();
                        }
                    }
                    fg9Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = ri3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                csaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                fg9Var = sqaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                fg9Var = fg9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                fg9Var = fg9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                fg9Var = bsaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                fg9Var = fg9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                fg9Var = wraVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                fg9Var = null;
            }
            int size2 = csaVarArr[i7].a.size();
            if (fg9Var != null) {
                i8 = fg9Var.b();
                if (fg9Var instanceof vf9) {
                    ((vf9) fg9Var).L();
                }
            } else {
                i8 = 0;
            }
            csaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    xa7 xa7Var2 = (xa7) arrayList.get(size3);
                    if (csaVarArr[i7].a(xa7Var2, i11, r13, B)) {
                        sparseBooleanArray.put(xa7Var2.f1(), r13);
                        csa csaVar = csaVarArr[i7];
                        int i12 = csaVar.m - r13;
                        csaVar.m = i12;
                        if (i12 < 0) {
                            csaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                csaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                csa csaVar2 = csaVarArr[i7];
                if (csaVar2.l) {
                    csaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    xa7 xa7Var3 = (xa7) arrayList.get(i13);
                    if (csaVarArr[i7].a(xa7Var3, i11, r12, B)) {
                        sparseBooleanArray.put(xa7Var3.f1(), true);
                        csa csaVar3 = csaVarArr[i7];
                        int i14 = csaVar3.n - 1;
                        csaVar3.n = i14;
                        if (i14 < 0) {
                            csaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                csa csaVar4 = csaVarArr[i7];
                if (csaVar4.o && csaVar4.a.size() > 0) {
                    csa csaVar5 = csaVarArr[i7];
                    csaVar5.k = ((xa7) csaVar5.a.get(0)).f1();
                }
                csaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                csa csaVar6 = csaVarArr[i7];
                if (csaVar6.i[i11]) {
                    int size4 = csaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += csaVarArr[i7].m;
                    }
                    csaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                csa csaVar7 = csaVarArr[i7];
                if (csaVar7.i[i11] && this.f1 != 0) {
                    csaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, csaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), csaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (fg9Var != null) {
                qpa qpaVar4 = null;
                for (int i16 = 0; i16 < graVarArr.length; i16++) {
                    gra graVar2 = graVarArr[i16];
                    if (graVar2 != null && (qpaVar3 = graVar2.h) != null && qpaVar3.getAdapter() == fg9Var) {
                        qpa qpaVar5 = graVarArr[i16].h;
                        qpaVar5.H0();
                        qpaVar4 = qpaVar5;
                    }
                }
                int b = fg9Var.b();
                if (fg9Var != sqaVar2) {
                    try {
                        fg9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (sqaVar2.b() == i8) {
                    bm.Y3(qpaVar4);
                } else {
                    sqaVar2.f();
                }
                if (!csaVarArr[i15].a.isEmpty() || csaVarArr[i15].g) {
                    if (qpaVar4 != null && (fg9Var == sqaVar2 || b >= i8)) {
                        j(qpaVar4, i8, sparseBooleanArray);
                    }
                } else if (qpaVar4 != null) {
                    j(qpaVar4, i8, sparseBooleanArray);
                }
                if (qpaVar4 != null && !csaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (graVarArr[i17].F == 0) {
                                ((lb6) qpaVar4.getLayoutManager()).g1(sqaVar2.L(0), 0);
                            }
                        }
                    } else {
                        i1();
                    }
                }
            }
            csa csaVar8 = csaVarArr[i15];
            if (csaVar8.o) {
                if (csaVar8.a.size() == 0) {
                    L0(i15);
                } else {
                    csaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == ov7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat M0 = ri3.y(j) ? eVar.getMessagesController().M0(Long.valueOf(-j)) : null;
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
                        sqaVar = sqaVar2;
                        if (i6 < size) {
                            break;
                        }
                        int i19 = 0;
                        while (i19 < csaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (csaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
                                i18 = i19;
                                z4 = true;
                            }
                            i19++;
                            arrayList2 = arrayList3;
                        }
                        i6++;
                        sqaVar2 = sqaVar;
                    }
                    if (z4) {
                        this.e1 = true;
                        if (sqaVar != null) {
                            sqaVar.f();
                        }
                        if (fg9Var4 != null) {
                            fg9Var4.f();
                        }
                        if (fg9Var3 != null) {
                            fg9Var3.f();
                        }
                        if (bsaVar != null) {
                            bsaVar.X(false);
                        }
                        if (fg9Var2 != null) {
                            fg9Var2.f();
                        }
                        if (wraVar != null) {
                            wraVar.f();
                        }
                        if (fg9Var != null) {
                            fg9Var.f();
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
                sqaVar = sqaVar2;
                if (i6 < size) {
                }
                i6++;
                sqaVar2 = sqaVar;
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
            boolean B3 = ri3.B(j);
            int i20 = 0;
            boolean z5 = false;
            while (i20 < arrayList4.size()) {
                xa7 xa7Var4 = (xa7) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (xa7.o1(xa7Var4.k) == null || xa7Var4.q5()) {
                    i4 = i20;
                } else {
                    int h0 = my6.h0(xa7Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    csa csaVar9 = csaVarArr[h0];
                    if (csaVar9.l) {
                        z = z5;
                        if (csaVar9.a(xa7Var4, xa7.B0(xa7Var4.k) == j ? 0 : 1, true, B3)) {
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
                while (i21 < graVarArr.length) {
                    int i22 = graVarArr[i21].F;
                    fg9 fg9Var5 = i22 == 0 ? sqaVar2 : i22 == z7 ? fg9Var4 : i22 == 2 ? fg9Var3 : i22 == 3 ? bsaVar : i22 == 4 ? fg9Var2 : i22 == 5 ? fg9Var : i22 == 15 ? wraVar : null;
                    if (fg9Var5 != null) {
                        fg9Var5.b();
                        sqaVar2.f();
                        fg9Var4.f();
                        fg9Var3.f();
                        bsaVar.X(false);
                        fg9Var2.f();
                        wraVar.f();
                        fg9Var.f();
                    }
                    i21++;
                    z7 = true;
                }
                S1(z7);
                return;
            }
            return;
        }
        if (i == ov7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (csa csaVar10 : csaVarArr) {
                    csaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = ov7.j2;
        int i25 = ov7.h2;
        int i26 = ov7.i2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((xa7) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < graVarArr.length; i27++) {
                        int childCount = graVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = graVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof boa) {
                                boa boaVar = (boa) childAt;
                                if (boaVar.getMessage() != null) {
                                    boaVar.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i29 = 0; i29 < graVarArr.length; i29++) {
                gra graVar3 = graVarArr[i29];
                if (graVar3 != null && (qpaVar = graVar3.h) != null) {
                    int childCount2 = qpaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = graVarArr[i29].h.getChildAt(i30);
                        if (childAt2 instanceof boa) {
                            boa boaVar2 = (boa) childAt2;
                            if (boaVar2.getMessage() != null) {
                                boaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == ov7.C5) {
            rfb rfbVar = (rfb) objArr[0];
            vqa vqaVar = this.f0;
            if (vqaVar == null || rfbVar != vqaVar.s) {
                gpa gpaVar = this.h0;
                if (gpaVar == null || rfbVar != gpaVar.s) {
                    Iterator it = this.r2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        msa msaVar = (msa) it.next();
                        if (msaVar.c.s == rfbVar) {
                            i3 = msaVar.a;
                            break;
                        }
                    }
                } else {
                    i3 = 9;
                }
            } else {
                i3 = 8;
            }
            gra R = R(i3);
            if (R != null) {
                if (R.b != (rfbVar.g() > 0)) {
                    R.b = rfbVar.g() > 0;
                    I1(R, true);
                }
            }
            if (R != null) {
                bm.s2(R.h);
                if (R.h.getLayoutManager() instanceof lb6) {
                    ag9 ag9Var = R.h;
                    A(R, ag9Var, (lb6) ag9Var.getLayoutManager());
                }
            }
            ara araVar = this.G1;
            if (araVar != null) {
                araVar.W();
                return;
            }
            return;
        }
        if (i == ov7.A5) {
            for (gra graVar4 : graVarArr) {
                if (graVar4 != null && graVar4.h != null && m0(graVar4.F)) {
                    if (!o0() || graVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < graVar4.h.getChildCount(); i31++) {
                            View childAt3 = graVar4.h.getChildAt(i31);
                            if (childAt3 instanceof qsa) {
                                qsa qsaVar = (qsa) childAt3;
                                io ioVar = qsaVar.O;
                                if (!qsaVar.e0 || (xa7Var = qsaVar.n) == null || (storyItem = xa7Var.l) == null || (storyViews = storyItem.views) == null) {
                                    qsaVar.M = false;
                                    ioVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    qsaVar.M = i32 > 0;
                                    ioVar.t(bm.p0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        bm.s2(graVar4.h);
                    }
                }
            }
            return;
        }
        if (i == ov7.i3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i33 = ov7.j3;
        yra yraVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                yraVar.F(true);
                S1(true);
                z();
                W0();
                return;
            }
            return;
        }
        if (i == ov7.r) {
            yraVar.F(true);
            return;
        }
        if (i == ov7.J3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == ov7.a4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                yqa yqaVar = this.d0;
                if (yqaVar != null) {
                    TLRPC.ChatFull chatFull = yqaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < yqaVar.d.participants.participants.size(); i34++) {
                            yqaVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (gra graVar5 : graVarArr) {
                        if (graVar5.F == 7) {
                            bm.Y3(graVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == ov7.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < graVarArr.length; i35++) {
                if (graVarArr[i35].h.getAdapter() == wraVar) {
                    qpa qpaVar6 = graVarArr[i35].h;
                    ArrayList arrayList6 = wraVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        xa7 xa7Var5 = (xa7) arrayList6.get(i36);
                        if (xa7Var5 != null && xa7Var5.E1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = xa7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                xa7.h6(tL_messageMediaPoll, pollResults);
                                wraVar.g(i36);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        iqa iqaVar = this.L0;
        if (iqaVar != null) {
            canvas.save();
            canvas.translate(iqaVar.getX(), iqaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        eqa eqaVar = this.U0;
        if (eqaVar != null) {
            int i = eqaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(eqaVar.getX(), eqaVar.getY());
                eqaVar.setDrawOverlay(true);
                eqaVar.draw(canvas);
                eqaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof gra) && this.l2 < this.j2) {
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
        gra[] graVarArr = this.n0;
        float top = graVarArr[0].getTop();
        mpa mpaVar = this.c0;
        if (mpaVar != null && ((i = graVarArr[0].F) == 8 || x0(i))) {
            top -= mpaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + bm.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final int e0(int i) {
        rxb rxbVar = this.I1;
        return rxbVar != null ? rxbVar.i(i) : vxb.v0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        vqa vqaVar = this.f0;
        if (vqaVar == null || vqaVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().n4.y2.f()) {
            o40.w(fi6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        rfb rfbVar = vqaVar.s;
        int i = rfbVar.c;
        ArrayList arrayList2 = rfbVar.g;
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
        boolean z4 = arrayList3.size() > ij7.s1(i).n4.y2.f();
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
                rfbVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = ij7.s1(i).j1(rfbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new eh2((byte) 11));
            }
            z3 = z4;
        }
        if (z3) {
            o40.w(fi6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            m41.b0(eVar).I(R.raw.ic_pin, bm.V2(fi6.G(arrayList.size(), "StoriesPinned", new Object[0])), fi6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            o40.w(fi6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), m41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final void f(View view) {
        gra[] graVarArr = this.n0;
        addView(view, Math.max(indexOfChild(graVarArr[0]), indexOfChild(graVarArr[1])) + 1, x2f.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final boolean f1(MotionEvent motionEvent, boolean z) {
        gra graVar;
        hpa hpaVar;
        int closestTab = getClosestTab();
        iqa iqaVar = this.L0;
        int i = -1;
        int i2 = iqaVar.P.get(iqaVar.n + (z ? 1 : -1), -1);
        mpa mpaVar = this.c0;
        if (mpaVar != null) {
            if (x0(closestTab) || closestTab == 8) {
                usc uscVar = mpaVar.b;
                i = uscVar.c0.get(uscVar.G + (z ? 1 : -1), -1);
            } else if (x0(i2) || i2 == 8) {
                i = mpaVar.getCurrentAlbumId();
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
                gra[] graVarArr = this.n0;
                gra graVar2 = graVarArr[0];
                if (graVar2 != null && graVar2.F == 13 && (hpaVar = this.a0) != null) {
                    ds0 ds0Var = hpaVar.n;
                    if (!z) {
                    }
                }
                gra graVar3 = graVarArr[0];
                ipa ipaVar = this.b0;
                if (graVar3 != null && graVar3.F == 14 && ipaVar != null) {
                    ds0 ds0Var2 = ipaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (graVar = graVarArr[0]) == null || graVar.F != 13) && ((ipaVar == null || !ipaVar.h()) && (mpaVar == null || !mpaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    iqaVar.setEnabled(false);
                    gra graVar4 = graVarArr[1];
                    graVar4.F = i2;
                    graVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        graVarArr[1].setTranslationX(graVarArr[0].getMeasuredWidth());
                    } else {
                        graVarArr[1].setTranslationX(-graVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) fi6.M0(2131746344, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new ip2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) fi6.M0(2131744369, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        xa7 xa7Var;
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
                if (num.intValue() > 0 && (xa7Var = (xa7) sparseArrayArr[i].get(num.intValue())) != null && (message = xa7Var.k) != null && message.noforwards) {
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

    public SparseArray<xa7> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        gra graVar;
        gra graVar2;
        rfb rfbVar;
        rfb rfbVar2;
        float f = 1.0f;
        gra[] graVarArr = this.n0;
        if (graVarArr != null && (graVar = graVarArr[0]) != null && (graVar2 = graVarArr[1]) != null && graVar.w != null && graVar2.w != null) {
            int i = graVar.F;
            int i2 = graVar2.F;
            boolean z = x0(i) || i == 8;
            boolean z3 = x0(i2) || i2 == 8;
            if (z || z3) {
                float visibilityFactor = 1.0f - graVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - graVarArr[1].w.getVisibilityFactor();
                ksa A1 = A1(graVarArr[0].F);
                if (i == 8 || (A1 != null && (rfbVar2 = A1.s) != null && rfbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                ksa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (rfbVar = A12.s) == null || rfbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return bm.U1(visibilityFactor, f, Math.abs(graVarArr[0].getTranslationX() / graVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        gra[] graVarArr = this.n0;
        gra graVar = graVarArr[1];
        if (graVar != null && graVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return graVarArr[1].F;
            }
            if (Math.abs(graVarArr[1].getTranslationX()) < graVarArr[1].getMeasuredWidth() / 2.0f) {
                return graVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public ag9 getCurrentListView() {
        tqa tqaVar;
        gra graVar = this.n0[0];
        int i = graVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (tqaVar = this.W) == null) ? graVar.h : tqaVar.a.A0;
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

    public db9 getSearchOptionsItem() {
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
        mpa mpaVar = this.c0;
        if (mpaVar != null && currentTabId == 8) {
            int currentAlbumId = mpaVar.getCurrentAlbumId();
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
            gra[] graVarArr = this.n0;
            if (i >= graVarArr.length) {
                return f;
            }
            gra graVar = graVarArr[i];
            if (graVar != null) {
                f = ((1.0f - Math.abs(graVar.getTranslationX() / getWidth())) * graVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<zyb> getThemeDescriptions() {
        ArrayList<zyb> arrayList = new ArrayList<>();
        arrayList.add(new zyb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.t6));
        int i = vxb.t8;
        arrayList.add(new zyb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new zyb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new zyb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = vxb.s8;
        ImageView imageView = this.F0;
        arrayList.add(new zyb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (yyb) null, i2));
        arrayList.add(new zyb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        arrayList.add(new zyb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (yyb) null, vxb.pi));
        iqa iqaVar = this.L0;
        arrayList.add(new zyb(iqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.oi));
        arrayList.add(new zyb(iqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.ni));
        arrayList.add(new zyb(iqaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.qi));
        eqa eqaVar = this.U0;
        if (eqaVar != null) {
            arrayList.add(new zyb(eqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (yyb) null, vxb.p7));
            arrayList.add(new zyb(eqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (yyb) null, vxb.o7));
            arrayList.add(new zyb(eqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (yyb) null, vxb.s7));
            arrayList.add(new zyb(eqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (yyb) null, vxb.u7));
        }
        final int i3 = 0;
        while (true) {
            gra[] graVarArr = this.n0;
            if (i3 >= graVarArr.length) {
                return arrayList;
            }
            yyb yybVar = new yyb() { // from class: bpa
                @Override // yyb
                public final void b() {
                    gra[] graVarArr2 = nsa.this.n0;
                    int i4 = i3;
                    qpa qpaVar = graVarArr2[i4].h;
                    if (qpaVar != null) {
                        int childCount = qpaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = graVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof rsa) {
                                rsa rsaVar = (rsa) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    rsaVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof d49) {
                                ((d49) childAt).A(0);
                            } else if (childAt instanceof tkc) {
                                ((tkc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // yyb
                public final void a(float f) {
                }
            };
            arrayList.add(new zyb(graVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.m8));
            arrayList.add(new zyb(graVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.c6));
            arrayList.add(new zyb(graVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.W6));
            int i4 = vxb.b6;
            arrayList.add(new zyb(graVarArr[i3].h, 0, new Class[]{kh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (yyb) null, i4));
            arrayList.add(new zyb(graVarArr[i3].h, 0, new Class[]{tkc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yybVar, vxb.h6));
            arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.I7));
            arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.J7));
            arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.K7));
            arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.L7));
            arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.M7));
            arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.N7));
            arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, vxb.O7));
            int i5 = vxb.c7;
            arrayList.add(new zyb(graVarArr[i3].h, TLObject.FLAG_13, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i5));
            int i6 = vxb.e7;
            arrayList.add(new zyb(graVarArr[i3].h, TLObject.FLAG_14, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i6));
            arrayList.add(new zyb(graVarArr[i3].h, 8, new Class[]{foa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (yyb) null, vxb.ij));
            arrayList.add(new zyb(graVarArr[i3].h, 0, new Class[]{kh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (yyb) null, i4));
            arrayList.add(new zyb(graVarArr[i3].h, TLObject.FLAG_13, new Class[]{boa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i5));
            arrayList.add(new zyb(graVarArr[i3].h, TLObject.FLAG_14, new Class[]{boa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i6));
            arrayList.add(new zyb(graVarArr[i3].h, TLObject.FLAG_13, new Class[]{ioa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i5));
            arrayList.add(new zyb(graVarArr[i3].h, TLObject.FLAG_14, new Class[]{ioa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i6));
            arrayList.add(new zyb(graVarArr[i3].h, TLObject.FLAG_13, new Class[]{rsa.class}, (Paint) null, (Drawable[]) null, yybVar, i5));
            arrayList.add(new zyb(graVarArr[i3].h, TLObject.FLAG_14, new Class[]{rsa.class}, (Paint) null, (Drawable[]) null, yybVar, i6));
            arrayList.add(new zyb(graVarArr[i3].h, 0, new Class[]{mz2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (yyb) null, vxb.ui));
            arrayList.add(new zyb(graVarArr[i3].h, TLObject.FLAG_13, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, yybVar, i5));
            arrayList.add(new zyb(graVarArr[i3].h, TLObject.FLAG_14, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, yybVar, i6));
            arrayList.add(new zyb(graVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (yyb) null, vxb.V6));
            arrayList.add(new zyb(graVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.A6));
            arrayList.add(new zyb(graVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.s6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(lra lraVar, e eVar, long j, int i) {
        String p = j > 0 ? klc.p(ij7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : bf2.K(ij7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        a37.u(sb, ij7.s1(eVar.getCurrentAccount()).P2, "/", p, "/a/");
        sb.append(i);
        lraVar.e2(R.drawable.media_share, new aq9((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 23), fi6.M0(2131744348, null), false, true);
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

    public final void h1(fg9 fg9Var) {
        if (fg9Var instanceof hsa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (fg9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        wra wraVar = this.Q;
        if (fg9Var == wraVar) {
            wraVar.r = null;
        }
    }

    public final void i(lra lraVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = lraVar.e2(R.drawable.msg_zoomin, new Runnable(this) { // from class: uoa
            public final /* synthetic */ nsa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                nsa nsaVar = this.b;
                switch (b2) {
                    case 0:
                        nsaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        nsaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, fi6.M0(2131748368, null), false, false);
        final byte b2 = 1;
        viewArr[1] = lraVar.e2(R.drawable.msg_zoomout, new Runnable(this) { // from class: uoa
            public final /* synthetic */ nsa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                nsa nsaVar = this.b;
                switch (b22) {
                    case 0:
                        nsaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        nsaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, fi6.M0(2131748367, null), false, false);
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
        ipa ipaVar = this.b0;
        if (ipaVar != null && ipaVar.h()) {
            return ipaVar.g();
        }
        mpa mpaVar = this.c0;
        if (mpaVar == null || !mpaVar.f) {
            return false;
        }
        if (mpaVar.a()) {
            return true;
        }
        ksa reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.N1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void i1() {
        int i;
        int i2 = 0;
        while (true) {
            gra[] graVarArr = this.n0;
            if (i2 >= graVarArr.length) {
                return;
            }
            qpa qpaVar = graVarArr[i2].h;
            if (qpaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < qpaVar.getChildCount(); i5++) {
                    View childAt = qpaVar.getChildAt(i5);
                    if (childAt instanceof qsa) {
                        qsa qsaVar = (qsa) childAt;
                        int messageId = qsaVar.getMessageId();
                        i4 = qsaVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof foa) {
                        foa foaVar = (foa) childAt;
                        int f1 = foaVar.getMessage().f1();
                        i4 = foaVar.getTop();
                        i3 = f1;
                    }
                    if (childAt instanceof boa) {
                        boa boaVar = (boa) childAt;
                        i3 = boaVar.getMessage().f1();
                        i4 = boaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = graVarArr[i2].F;
                    int i7 = -1;
                    if (m0(i6)) {
                        ksa A1 = A1(i6);
                        if (A1 != null && A1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= A1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((xa7) A1.s.i.get(i8)).f1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        csa[] csaVarArr = this.w1;
                        if (i6 < csaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= csaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((xa7) csaVarArr[i6].a.get(i9)).f1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = csaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((lb6) qpaVar.getLayoutManager()).g1(i, (-graVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            gra graVar = graVarArr[i2];
                            graVar.r.g1(i, (-graVar.h.getPaddingTop()) + i4);
                        }
                    }
                }
            }
            i2++;
        }
    }

    public final void j(qpa qpaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = qpaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = qpaVar.getChildAt(i2);
            if (childAt instanceof oo4) {
                view = childAt;
            }
        }
        if (view != null) {
            qpaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new nqa(this, qpaVar, sparseBooleanArray, (oo4) view, i));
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
        this.O0.addListener(new lqa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        iqa iqaVar;
        if (this.R1 || (iqaVar = this.L0) == null) {
            return;
        }
        iqaVar.h(null, i, iqaVar.Q.get(i));
    }

    @Override // fi3
    public final void k(ji3 ji3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(ji3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        gmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = ji3Var.getDialogId();
        ggb a = ggb.a((ag9) ji3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? bm.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    public final void k1(float f, int i) {
        iqa iqaVar = this.L0;
        if (iqaVar != null) {
            iqaVar.j(f, x0(i) ? 8 : i);
        }
        mpa mpaVar = this.c0;
        if (mpaVar != null) {
            usc uscVar = mpaVar.b;
            if (x0(i)) {
                uscVar.h(f, x1(i));
            } else if (i == 8) {
                uscVar.h(f, 0);
            }
        }
    }

    @Override // fi3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof yk5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            gra[] graVarArr = this.n0;
            if (i >= graVarArr.length) {
                if (this.G == 0) {
                    yqa yqaVar = this.d0;
                    yqaVar.d = chatFull;
                    yqaVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < graVarArr.length; i2++) {
                    gra graVar = graVarArr[i2];
                    if (graVar.F == 7 && graVar.h.getAdapter() != null) {
                        bm.s2(graVarArr[i2].h);
                    }
                }
                return;
            }
            gra graVar2 = graVarArr[i];
            if (graVar2.F == 7 && graVar2.h.getAdapter() != null && graVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void m(boolean z) {
        db9 db9Var = this.v0;
        if (db9Var == null || this.b2 == z) {
            return;
        }
        this.b2 = z;
        if (z || db9Var.getAnimatedDrawable().b0 >= 20) {
            db9Var.getAnimatedDrawable().L(this.b2 ? 50 : 100);
        } else {
            db9Var.getAnimatedDrawable().L(0);
        }
        db9Var.getAnimatedDrawable().start();
    }

    public final void m1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        ipa ipaVar = this.b0;
        if (ipaVar != null) {
            if (ipaVar.N != i2 || ipaVar.O != i3) {
                ipaVar.N = i2;
                ipaVar.O = i3;
                ipaVar.setClipChildren(i2 == 0 && i3 == 0);
                ipaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                ipaVar.q();
            }
            K1();
        }
        for (gra graVar : this.n0) {
            if (graVar != null) {
                graVar.setClipChildren(false);
                M1(graVar);
                setPageOverscan(graVar.h);
                setPageOverscan(graVar.n);
                int paddingTop = graVar.h.getPaddingTop();
                qpa qpaVar = graVar.h;
                int paddingLeft = qpaVar.getPaddingLeft();
                qpa qpaVar2 = graVar.h;
                int V = V(graVar.F);
                qpaVar2.i3 = V;
                int paddingRight = graVar.h.getPaddingRight();
                qpa qpaVar3 = graVar.h;
                int U = U(w0());
                qpaVar3.j3 = U;
                qpaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - graVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(graVar.h, new poa(graVar, paddingTop2, b));
                }
                graVar.w.setPadding(0, i, 0, i4);
                tqa tqaVar = this.W;
                if (tqaVar != null && tqaVar.getParent() == graVar) {
                    o1(bm.M(56.0f) + i, tqaVar);
                }
                hpa hpaVar = this.a0;
                if (hpaVar != null && hpaVar.getParent() == graVar) {
                    o1(i, hpaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        gra R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.H0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            fra fraVar = R.n;
            if (m0) {
                fraVar.setAdapter(B1(this.s1));
            } else {
                fraVar.setAdapter(this.L);
            }
            fra fraVar2 = R.n;
            int paddingLeft = fraVar2.getPaddingLeft();
            fra fraVar3 = R.n;
            int V = V(R.F);
            fraVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            fra fraVar4 = R.n;
            int U = U(w0());
            fraVar4.j3 = U;
            fraVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.d0();
            int i3 = 0;
            while (true) {
                gra[] graVarArr = this.n0;
                if (i3 >= graVarArr.length) {
                    break;
                }
                gra graVar = graVarArr[i3];
                if (graVar != null && ((i2 = graVar.F) == 0 || m0(i2))) {
                    bm.Y3(graVarArr[i3].h);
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
            ofFloat.addUpdateListener(new hqa(this, R, b));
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
        yua yuaVar = this.I;
        if (yuaVar != null) {
            yuaVar.Y(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        return j > 0 && (X1 = ij7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            gra[] graVarArr = this.n0;
            if (i >= graVarArr.length) {
                return;
            }
            qpa qpaVar = graVarArr[i].h;
            if (qpaVar != null) {
                qpaVar.getViewTreeObserver().addOnPreDrawListener(new oqa(this, i, b));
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
        nsa nsaVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        ara araVar = this.G1;
        int height = araVar.d() != null ? araVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt == null || childAt.getVisibility() == 8) {
                nsaVar = this;
                i3 = i;
            } else if (childAt instanceof gra) {
                nsaVar = this;
                i3 = i;
                nsaVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                qpa qpaVar = ((gra) childAt).h;
                qpaVar.setPadding(0, qpaVar.g3, 0, qpaVar.h3);
            } else {
                nsaVar = this;
                i3 = i;
                i4 = i2;
                nsaVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = nsaVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = nsaVar;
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
                    sm5 sm5Var = this.H1;
                    if (sm5Var != null) {
                        sm5Var.f(true);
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
                    gra[] graVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!f1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            graVarArr[0].setTranslationX(0.0f);
                            graVarArr[1].setTranslationX(this.k1 ? graVarArr[0].getMeasuredWidth() : -graVarArr[0].getMeasuredWidth());
                            k1(0.0f, graVarArr[1].F);
                            X0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= bm.c1(true, 0.3f) && Math.abs(x) > abs) {
                            f1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        graVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            graVarArr[1].setTranslationX(graVarArr[0].getMeasuredWidth() + x);
                        } else {
                            graVarArr[1].setTranslationX(x - graVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / graVarArr[0].getMeasuredWidth();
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
                        k1(abs2, graVarArr[1].F);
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
            yua yuaVar = this.I;
            if (yuaVar != null) {
                if (z) {
                    R1();
                    yuaVar.f0();
                } else {
                    yuaVar.L();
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
            this.T1.addListener(new eaa((byte) 2, this, z));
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
            TLRPC.User X1 = ij7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            gra[] graVarArr = this.n0;
            if (i >= graVarArr.length) {
                return false;
            }
            gra graVar = graVarArr[i];
            if (graVar != null) {
                qpa qpaVar = graVar.h;
                if (qpaVar != null && qpaVar.f0()) {
                    return true;
                }
                fra fraVar = graVarArr[i].n;
                if (fraVar != null && fraVar.f0()) {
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
        gra R;
        nra nraVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && m0(i) && Y(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        csa[] csaVarArr = this.w1;
        if (z && (R = R(0)) != null) {
            ArrayList arrayList = csaVarArr[0].e;
            int K0 = R.x.K0();
            if (K0 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        nraVar = null;
                        break;
                    } else {
                        if (K0 <= ((nra) arrayList.get(i3)).b) {
                            nraVar = (nra) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
                if (nraVar == null) {
                    nraVar = (nra) o40.h(1, arrayList);
                }
                if (nraVar != null) {
                    i2 = nraVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    y91 y91Var = new y91(csaVarArr[0].q, i2, bundle);
                    y91Var.N = new uz8(this, (byte) 12);
                    this.y1.presentFragment(y91Var);
                }
            }
        }
        i2 = 0;
        if (i != 9) {
        }
        y91 y91Var2 = new y91(csaVarArr[0].q, i2, bundle);
        y91Var2.N = new uz8(this, (byte) 12);
        this.y1.presentFragment(y91Var2);
    }

    public boolean s() {
        return !(this instanceof yk5);
    }

    public final boolean s0() {
        ipa ipaVar = this.b0;
        if (ipaVar != null && ipaVar.h()) {
            return true;
        }
        mpa mpaVar = this.c0;
        return mpaVar != null && mpaVar.f;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        mpa mpaVar = this.c0;
        if (x1 != i) {
            if (mpaVar != null) {
                mpaVar.b.f(i, mpaVar.d.i(i));
                return;
            }
            return;
        }
        mpaVar.setReorderingAlbums(true);
        msa y1 = y1(i);
        lsa lsaVar = y1.c;
        gra R = R(y1.a);
        if (R == null) {
            return;
        }
        qpa qpaVar = R.h;
        for (int i2 = 0; i2 < qpaVar.getChildCount(); i2++) {
            View childAt = qpaVar.getChildAt(i2);
            if (childAt instanceof qsa) {
                ((qsa) childAt).l(true, true);
            }
        }
        if (lsaVar != null) {
            if (!lsaVar.y) {
                lsaVar.y = true;
            }
            this.N1 = lsaVar.P();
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
                    csa[] csaVarArr = this.w1;
                    if (i >= csaVarArr.length) {
                        break;
                    }
                    if (csaVarArr[i].b[1].size() == 0) {
                        csa csaVar = csaVarArr[i];
                        csaVar.j[1] = this.g1.migrated_from_max_id;
                        csaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        iqa iqaVar = this.L0;
        if (iqaVar != null) {
            iqaVar.setInitialTabId(n0() ? 9 : 8);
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

    public void setForwardRestrictedHint(sm5 sm5Var) {
        this.H1 = sm5Var;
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
            gra[] graVarArr = this.n0;
            if (i5 >= graVarArr.length) {
                break;
            }
            graVarArr[i5].setTranslationY(this.Q1);
            i5++;
        }
        qm3 qm3Var = this.S0;
        if (qm3Var == null) {
            eqa eqaVar = this.U0;
            if (eqaVar != null) {
                eqaVar.setTranslationY(bm.M(48.0f) + i2);
            }
        } else if (qm3Var != null) {
            qm3Var.setTranslationY(this.Q1);
        }
        this.R0 = i2;
        lm1 lm1Var = this.N0;
        lm1Var.setTranslationY((lm1Var.getTag() == null ? -bm.M(48.0f) : 0) + this.R0);
    }

    public void setPagesBackground(mra mraVar) {
        this.e2 = mraVar;
        for (gra graVar : this.n0) {
            if (graVar != null) {
                M1(graVar);
                graVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(j45 j45Var) {
        this.m2 = j45Var;
        ipa ipaVar = this.b0;
        if (ipaVar != null) {
            ipaVar.setGlassEngine(j45Var);
        }
        for (gra graVar : this.n0) {
            if (graVar != null) {
                graVar.h.setCaptureSectionsDecoratorAllowed(true);
                j45Var.b(graVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            gra[] graVarArr = this.n0;
            if (graVarArr != null) {
                for (gra graVar : graVarArr) {
                    if (graVar != null) {
                        qpa qpaVar = graVar.h;
                        int paddingLeft = qpaVar.getPaddingLeft();
                        qpa qpaVar2 = graVar.h;
                        int i2 = qpaVar2.g3;
                        int paddingRight = qpaVar2.getPaddingRight();
                        qpa qpaVar3 = graVar.h;
                        int U = U(w0());
                        qpaVar3.j3 = U;
                        qpaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
            gra[] graVarArr = this.n0;
            if (i >= graVarArr.length) {
                return;
            }
            I1(graVarArr[i], true);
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
            gra[] graVarArr = this.n0;
            if (i2 >= graVarArr.length) {
                break;
            }
            cqa cqaVar = graVarArr[i2].w;
            int measuredHeight = getMeasuredHeight();
            gra graVar = graVarArr[i2];
            cqa cqaVar2 = graVar.w;
            int i3 = graVar.F;
            boolean z = i3 == 8 || x0(i3);
            int M2 = bm.M(12.0f) + bm.M(48.0f) + this.i2 + (z ? bm.M(42.0f) : 0);
            if (cqaVar2.a.getMeasuredHeight() > 0) {
                M = cqaVar2.a.getMeasuredHeight();
            } else {
                M = bm.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, bm.M(30.0f) + (((M2 << 1) + M) - (cqaVar2.getPaddingTop() - cqaVar2.getPaddingBottom()))))) / 2.0f;
            cqaVar.setTranslationY(f);
            graVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        hpa hpaVar = this.a0;
        if (hpaVar != null) {
            hpaVar.setVisibleHeight(i);
        }
        ipa ipaVar = this.b0;
        if (ipaVar != null) {
            ipaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        gra graVar;
        gra[] graVarArr = this.n0;
        if (graVarArr != null && (graVar = graVarArr[0]) != null) {
            boolean m0 = m0(graVar.F);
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
        gra[] graVarArr;
        gra graVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            graVarArr = this.n0;
            if (i >= graVarArr.length) {
                graVar = null;
                break;
            }
            int i2 = graVarArr[i].F;
            if (i2 == 0 || m0(i2)) {
                break;
            } else {
                i++;
            }
        }
        graVar = graVarArr[i];
        if (graVar != null) {
            int i3 = graVar.F;
            this.s1 = i3;
            boolean m0 = m0(i3);
            int[] iArr = this.p1;
            int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
            this.t1 = T;
            if (T != iArr[m0 ? 1 : 0]) {
                if (this.n1 && m0(this.s1)) {
                    return;
                }
                graVar.n.setVisibility(0);
                boolean m02 = m0(this.s1);
                fra fraVar = graVar.n;
                if (m02) {
                    fraVar.setAdapter(B1(this.s1));
                } else {
                    fraVar.setAdapter(this.L);
                }
                fra fraVar2 = graVar.n;
                fraVar2.setPadding(fraVar2.getPaddingLeft(), V(this.s1), graVar.n.getPaddingRight(), U(w0()));
                graVar.r.x1(T);
                graVar.n.d0();
                graVar.r.O = new gqa(this, graVar, objArr == true ? 1 : 0);
                bm.Y3(graVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (gra graVar2 : graVarArr) {
                    if (graVar2.F == this.s1) {
                        graVar2.r.g1(this.s, this.w - graVar2.n.getPaddingTop());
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
            gra[] graVarArr = this.n0;
            if (i >= graVarArr.length) {
                return;
            }
            int childCount = graVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = graVarArr[i].h.getChildAt(i2);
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

    @Override // oxb
    public final void updateColors() {
        try {
            this.J1.a(e0(vxb.X5));
            pe0 pe0Var = this.G0;
            if (pe0Var != null) {
                pe0Var.a(e0(vxb.s8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(vxb.s8));
            }
            G1();
            invalidate();
            for (gra graVar : this.n0) {
                if (graVar != null && graVar.M) {
                    graVar.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        msa y1 = y1(x1(getClosestTab()));
        lsa lsaVar = y1.c;
        if (lsaVar != null && lsaVar.s != null) {
            ArrayList P = lsaVar.P();
            ArrayList arrayList = this.N1;
            boolean z3 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.N1 == null || z3) {
                    lsaVar.s.C(P, true);
                }
            } else if (z3) {
                lsaVar.s.C(this.N1, false);
                lsaVar.f();
            }
        }
        this.N1 = null;
        mpa mpaVar = this.c0;
        if (z) {
            mpaVar.setReorderingAlbums(false);
        } else {
            mpaVar.d(false, false);
        }
        gra R = R(y1.a);
        if (R != null) {
            qpa qpaVar = R.h;
            for (int i = 0; i < qpaVar.getChildCount(); i++) {
                View childAt = qpaVar.getChildAt(i);
                if (childAt instanceof qsa) {
                    ((qsa) childAt).l(false, true);
                }
            }
        }
        if (lsaVar == null || !lsaVar.y) {
            return;
        }
        lsaVar.y = false;
    }

    public final boolean w() {
        gra graVar;
        gra[] graVarArr = this.n0;
        if (graVarArr != null && (graVar = graVarArr[0]) != null && (!this.n1 || !m0(graVar.F))) {
            boolean m0 = m0(graVarArr[0].F);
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
                gra[] graVarArr = this.n0;
                float x = graVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) graVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new aaa(this, (byte) 8));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z3) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(graVarArr[0], (Property<gra, Float>) property, 0.0f), ObjectAnimator.ofFloat(graVarArr[1], (Property<gra, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(graVarArr[0], (Property<gra, Float>) property, 0.0f), ObjectAnimator.ofFloat(graVarArr[1], (Property<gra, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = graVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z4) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(graVarArr[0], (Property<gra, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(graVarArr[1], (Property<gra, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(graVarArr[0], (Property<gra, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(graVarArr[1], (Property<gra, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(z2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(ov7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new lqa(this, b));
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
        hpa hpaVar;
        tqa tqaVar;
        ipa ipaVar;
        gra[] graVarArr = this.n0;
        int length = graVarArr.length;
        for (int i = 0; i < length; i++) {
            gra graVar = graVarArr[i];
            if (graVar != null && graVar.getVisibility() == 0) {
                if (graVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (ysc.c(graVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        graVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (graVar.F == 14 && (ipaVar = this.b0) != null && ipaVar.getParent() == graVar) {
                    for (View view : ipaVar.h.getViewPages()) {
                        if ((view instanceof c39) && view.getVisibility() == 0) {
                            za zaVar = ((c39) view).f;
                            em0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    ag9 currentListView = (graVar.F == 12 && (tqaVar = this.W) != null && tqaVar.getParent() == graVar) ? tqaVar.a.A0 : (graVar.F == 13 && (hpaVar = this.a0) != null && hpaVar.getParent() == graVar) ? hpaVar.getCurrentListView() : graVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        em0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        msa z1 = z1(i);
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
        nsa nsaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        gra R = R(0);
        if (R != null && R.getMeasuredHeight() > 0 && R.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(R.getMeasuredWidth(), R.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                zf4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                R.h.draw(new Canvas(bitmap2));
                View view = new View(R.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                R.addView(view);
                nsaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new g22(nsaVar, view, R, bitmap2, (byte) 5)).start();
                R.h.setAlpha(0.0f);
                R.h.animate().alpha(1.0f).setUpdateListener(new aaa(R, (byte) 9)).setDuration(200L).start();
                fsa fsaVar = nsaVar.x1;
                int[] iArr = fsaVar.c;
                arrayList = fsaVar.n[0].a;
                csa[] csaVarArr = nsaVar.w1;
                csa csaVar = csaVarArr[0];
                int[] iArr2 = csaVar.f;
                iArr2[1] = 0;
                b = csaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                csaVar.h = false;
                long j = nsaVar.m1;
                nsaVar.z0(0, !ri3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                nsaVar.K0(false);
                nsaVar.G1.W();
                boolean B = ri3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    xa7 xa7Var = (xa7) arrayList.get(i);
                    csa csaVar2 = csaVarArr[0];
                    byte b2 = csaVar2.q;
                    if (b2 == 0) {
                        csaVar2.a(xa7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (xa7.T3(xa7Var.k)) {
                            csaVarArr[0].a(xa7Var, 0, false, B);
                        }
                    } else if (!xa7.T3(xa7Var.k)) {
                        csaVarArr[0].a(xa7Var, 0, false, B);
                    }
                }
            }
        }
        nsaVar = this;
        fsa fsaVar2 = nsaVar.x1;
        int[] iArr3 = fsaVar2.c;
        arrayList = fsaVar2.n[0].a;
        csa[] csaVarArr2 = nsaVar.w1;
        csa csaVar3 = csaVarArr2[0];
        int[] iArr22 = csaVar3.f;
        iArr22[1] = 0;
        b = csaVar3.q;
        if (b != 0) {
        }
        csaVar3.h = false;
        long j2 = nsaVar.m1;
        nsaVar.z0(0, !ri3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        nsaVar.K0(false);
        nsaVar.G1.W();
        boolean B3 = ri3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final boolean y0() {
        if (q() && ((getClosestTab() == 8 || getClosestTab() == 13 || x0(getClosestTab())) && this.F1)) {
            return false;
        }
        ipa ipaVar = this.b0;
        if (ipaVar != null && ipaVar.h()) {
            return false;
        }
        mpa mpaVar = this.c0;
        return ((mpaVar != null && mpaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final msa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        msa msaVar = (msa) hashMap.get(valueOf);
        if (msaVar != null) {
            return msaVar;
        }
        msa msaVar2 = new msa(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), msaVar2);
        this.s2.put(Integer.valueOf(msaVar2.a), Integer.valueOf(i));
        return msaVar2;
    }

    public final void z() {
        iqa iqaVar = this.L0;
        if (iqaVar.e(iqaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = iqaVar.getFirstTabId();
        iqaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        E1(false);
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        csa[] csaVarArr = this.w1;
        csaVarArr[i].a.clear();
        csaVarArr[i].b[0].clear();
        csaVarArr[i].b[1].clear();
        csa csaVar = csaVarArr[i];
        csaVar.j[0] = i2;
        csaVar.i[0] = false;
        csaVar.l = false;
        csaVar.m = i3;
        csaVar.n = (csaVar.e() - i3) - 1;
        csa csaVar2 = csaVarArr[i];
        if (csaVar2.n < 0) {
            csaVar2.n = 0;
        }
        csaVar2.k = i2;
        csaVar2.o = true;
        csaVar2.g = false;
        csaVar2.p++;
        gra R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            gra[] graVarArr = this.n0;
            if (i4 >= graVarArr.length) {
                return;
            }
            gra graVar = graVarArr[i4];
            if (graVar.F == i) {
                graVar.x.g1(Math.min(csaVarArr[i].e() - 1, csaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final msa z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (msa) this.r2.get(num);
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

    @Override // fi3
    public final void o(ji3 ji3Var) {
    }

    @Override // fi3
    public final void r() {
    }

    @Override // fi3
    public final void u(ji3 ji3Var) {
    }

    @Override // fi3
    public final void v(ji3 ji3Var) {
    }
}
