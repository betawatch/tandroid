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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class tsa extends FrameLayout implements zxb, qv7, gi3, ag9 {
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final ro4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final pe0 G0;
    public final hra G1;
    public final a H;
    public final ArrayList H0;
    public xm5 H1;
    public final eva I;
    public final ArrayList I0;
    public final cyb I1;
    public final lva J;
    public final ArrayList J0;
    public final l55 J1;
    public final yqa K;
    public final ArrayList K0;
    public final s9d K1;
    public final nsa L;
    public final oqa L0;
    public boolean L1;
    public final hsa M;
    public final lqa M0;
    public final qo M1;
    public final gsa N;
    public final lm1 N0;
    public ArrayList N1;
    public final gsa O;
    public AnimatorSet O0;
    public ly8 O1;
    public final gsa P;
    public final roa P0;
    public final hva P1;
    public final csa Q;
    public final ArrayList Q0;
    public int Q1;
    public final ira R;
    public float R0;
    public boolean R1;
    public final gra S;
    public final rm3 S0;
    public int S1;
    public final era T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final esa U;
    public final kqa U0;
    public final SparseArray U1;
    public final fsa V;
    public final int V0;
    public long V1;
    public final zqa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final vqa Y1;
    public ae9 Z0;
    public xfb Z1;
    public boolean a;
    public final npa a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final opa b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final spa c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final fra d0;
    public int d1;
    public int d2;
    public int e;
    public final b16 e0;
    public boolean e1;
    public sra e2;
    public int f;
    public final bra f0;
    public long f1;
    public tm0 f2;
    public final qsa g0;
    public TLRPC.ChatFull g1;
    public tz8 g2;
    public float h;
    public final mpa h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final qsa i0;
    public AnimatorSet i1;
    public int i2;
    public final ora j0;
    public boolean j1;
    public int j2;
    public final ora k0;
    public boolean k1;
    public int k2;
    public final ora l0;
    public boolean l1;
    public int l2;
    public final lra m0;
    public final long m1;
    public o45 m2;
    public float n;
    public final nra[] n0;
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
    public final ypa u1;
    public int u2;
    public final jb9 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final isa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final lsa x1;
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
    public tsa(Context context, long j, lsa lsaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, hra hraVar, int i4, cyb cybVar, tm0 tm0Var) {
        super(context);
        int i5;
        TLRPC.ProfileTab profileTab;
        long j2;
        int i6;
        isa[] isaVarArr;
        int i7;
        lqa lqaVar;
        int i8;
        int i9;
        esa esaVar;
        float f;
        float f2;
        cyb cybVar2;
        lva lvaVar;
        t7 t7Var;
        boolean o0;
        eva evaVar;
        cyb cybVar3;
        tm0 tm0Var2;
        int i10;
        int i11;
        int i12;
        nra[] nraVarArr;
        View view;
        ?? r9;
        tsa tsaVar;
        spa spaVar;
        boolean z;
        int i13;
        int i14;
        upa upaVar;
        nra nraVar;
        upa upaVar2;
        t7 a;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        TL_bots.BotInfo botInfo;
        tsa tsaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        tsaVar2.y = new Rect();
        tsaVar2.n0 = new nra[2];
        tsaVar2.H0 = new ArrayList(10);
        tsaVar2.I0 = new ArrayList(10);
        tsaVar2.J0 = new ArrayList(10);
        tsaVar2.K0 = new ArrayList(10);
        tsaVar2.P0 = new roa(tsaVar2, (byte) 0);
        tsaVar2.Q0 = new ArrayList();
        tsaVar2.W0 = new Paint();
        tsaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        tsaVar2.n1 = false;
        tsaVar2.o1 = false;
        tsaVar2.p1 = new int[]{3, 3};
        tsaVar2.u1 = new ypa(tsaVar2);
        tsaVar2.v1 = -5.0f;
        tsaVar2.w1 = new isa[9];
        tsaVar2.M1 = new qo((byte) 0);
        tsaVar2.U1 = new SparseArray();
        tsaVar2.X1 = -1;
        tsaVar2.Y1 = new vqa(tsaVar2);
        tsaVar2.a2 = 0.0f;
        tsaVar2.l2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        tsaVar2.o2 = new RectF();
        tsaVar2.q2 = -1;
        tsaVar2.r2 = new HashMap();
        tsaVar2.s2 = new HashMap();
        tsaVar2.v2 = true;
        l55 l55Var = new l55();
        tsaVar2.J1 = l55Var;
        l55Var.a(tsaVar2.e0(gyb.X5));
        tm0 tm0Var3 = tm0Var == null ? new tm0(l55Var, l55Var, l55Var) : tm0Var;
        tsaVar2.F = i4;
        tsaVar2.I1 = cybVar;
        ro4 ro4Var = new ro4(context, cybVar);
        tsaVar2.E = ro4Var;
        ro4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        tsaVar2.x1 = lsaVar;
        tsaVar2.G1 = hraVar;
        int[] iArr = lsaVar.c;
        long j3 = lsaVar.s;
        tsaVar2.G = j3;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j3 == 0 ? i : 0, iArr[7], iArr[8]};
        tsaVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            if (chatFull2 == null) {
                i5 = 1;
                profileTab = null;
                if (i2 != 14 || i2 == 10 || i2 == 11 || i2 == 6) {
                    tsaVar2.b1 = i2;
                } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    tsaVar2.b1 = 13;
                } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                    tsaVar2.b1 = 8;
                } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || tsaVar2.w0()))) {
                    tsaVar2.b1 = 8;
                } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
                    if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                        int i20 = iArr2[i5];
                        i15 = -1;
                        if (i20 == -1 || i20 > 0) {
                            tsaVar2.b1 = i5;
                        }
                    } else {
                        i15 = -1;
                    }
                    if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i19 = iArr2[5]) == i15 || i19 > 0)) {
                        tsaVar2.b1 = 5;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i18 = iArr2[3]) == i15 || i18 > 0)) {
                        tsaVar2.b1 = 3;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i17 = iArr2[4]) == i15 || i17 > 0)) {
                        tsaVar2.b1 = 4;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i16 = iArr2[2]) == i15 || i16 > 0)) {
                        tsaVar2.b1 = 2;
                    } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || tsaVar2.w0())) {
                        tsaVar2.b1 = tsaVar2.getInitialTab();
                    } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                        int i21 = -1;
                        if (i2 == -1 || j3 != 0) {
                            int i22 = 0;
                            while (true) {
                                int[] iArr3 = tsaVar2.a1;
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
                            tsaVar2.b1 = i22;
                        } else {
                            tsaVar2.b1 = i2;
                        }
                    } else {
                        tsaVar2.b1 = 14;
                    }
                } else {
                    tsaVar2.b1 = 14;
                }
                tsaVar2.X0(i2);
                tsaVar2.g1 = chatFull2;
                tsaVar2.h1 = userFull;
                if (chatFull2 != null) {
                    tsaVar2.f1 = -chatFull2.migrated_from_chat_id;
                }
                j2 = j;
                tsaVar2.m1 = j2;
                i6 = 0;
                while (true) {
                    isaVarArr = tsaVar2.w1;
                    if (i6 < isaVarArr.length) {
                        break;
                    }
                    isaVarArr[i6] = new isa();
                    tsaVar2.w1[i6].j[0] = si3.B(tsaVar2.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
                    tsaVar2.w1[i6].j[1] = Integer.MAX_VALUE;
                    tsaVar2.L(i6);
                    if (tsaVar2.f1 != 0 && tsaVar2.g1 != null && tsaVar2.w1[i6].b[1].size() == 0) {
                        isa isaVar = tsaVar2.w1[i6];
                        isaVar.j[1] = tsaVar2.g1.migrated_from_max_id;
                        isaVar.i[1] = false;
                    }
                    i6++;
                }
                tsaVar2.y1 = eVar;
                tsaVar2.H = eVar.getActionBar();
                tsaVar2.I = eVar.getSimpleActionBar();
                tsaVar2.p1[0] = tsaVar2.d1() > 0 ? joa.p1 : tsaVar2.d1();
                tsaVar2.p1[1] = tsaVar2.d1() > 0 ? joa.q1 : tsaVar2.d1();
                uv7 notificationCenter = eVar.getNotificationCenter();
                notificationCenter.getClass();
                s9d s9dVar = new s9d(notificationCenter, tsaVar2);
                s9dVar.b(uv7.X);
                s9dVar.b(uv7.v);
                s9dVar.b(1);
                s9dVar.b(uv7.J);
                s9dVar.b(uv7.h2);
                s9dVar.b(uv7.i2);
                s9dVar.b(uv7.j2);
                s9dVar.b(uv7.C5);
                s9dVar.b(uv7.A5);
                s9dVar.b(uv7.i3);
                s9dVar.b(uv7.j3);
                s9dVar.b(uv7.r);
                s9dVar.b(uv7.J3);
                s9dVar.b(uv7.a4);
                s9dVar.b(uv7.h1);
                tsaVar2.K1 = s9dVar;
                for (i7 = 0; i7 < 10; i7++) {
                    if (i2 == 4) {
                        jqa jqaVar = new jqa(tsaVar2, context, cybVar);
                        jqaVar.U.b();
                        tsaVar2.J0.add(jqaVar);
                    }
                }
                tsaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
                tsaVar2.Y0 = false;
                tsaVar2.Z0 = null;
                lqaVar = tsaVar2.M0;
                if (lqaVar != null) {
                    lqaVar.g(false);
                }
                tsaVar2.X0 = false;
                Drawable drawable = context.getResources().getDrawable(R.drawable.photos_header_shadow);
                tsaVar2.B0 = drawable;
                izb.x(tsaVar2, drawable, gyb.V6, cybVar, PorterDuff.Mode.MULTIPLY);
                oqa oqaVar = tsaVar2.L0;
                int currentTabId = oqaVar == null ? oqaVar.getCurrentTabId() : i2;
                oqa oqaVar2 = new oqa(tsaVar2, context, tsaVar2.I1);
                i8 = tsaVar2.b1;
                if (i8 != -1) {
                    oqaVar2.setInitialTabId(i8);
                    tsaVar2.b1 = -1;
                }
                oqaVar2.c0 = (short) 320;
                int i24 = gyb.oi;
                int i25 = gyb.ni;
                oqaVar2.M = i24;
                oqaVar2.N = i25;
                oqaVar2.updateColors();
                oqaVar2.setUseMinimalWidth(true);
                oqaVar2.setDelegate(new qqa(tsaVar2));
                tsaVar2.L0 = oqaVar2;
                for (i9 = 1; i9 >= 0; i9--) {
                    tsaVar2.c1[i9].clear();
                }
                tsaVar2.d1 = 0;
                tsaVar2.Q0.clear();
                esaVar = tsaVar2.U;
                if (esaVar != null) {
                    esaVar.x.clear();
                }
                if (tsaVar2 instanceof dl5) {
                    eva evaVar2 = tsaVar2.I;
                    if (evaVar2 != null) {
                        kva D = evaVar2.D();
                        a = D.a(0, R.drawable.outline_header_search);
                        if (!tsaVar2.n0() && !tsaVar2.u0()) {
                            lva a2 = D.a(0, R.drawable.ic_ab_other);
                            tsaVar2.J = a2;
                            a2.setContentDescription(ki6.L0(2131754834));
                            a2.Y(false, false);
                        }
                        f = 10.0f;
                    } else {
                        s6 x = tsaVar2.H.x();
                        x.addOnLayoutChangeListener(new pqa(tsaVar2));
                        f = 10.0f;
                        if (tsaVar2.m1 == tsaVar2.y1.getUserConfig().e() && (tsaVar2.y1 instanceof zs6) && tsaVar2.s()) {
                            tsaVar2.p0 = x.a(11, R.drawable.outline_header_search);
                        }
                        a = x.a(0, 0);
                    }
                    t7 K = a.M().K(new wqa(tsaVar2));
                    tsaVar2.q0 = K;
                    lqa lqaVar2 = tsaVar2.M0;
                    K.setSearchFieldHint(ki6.L0((lqaVar2 != null && lqaVar2.a() && tsaVar2.getSelectedTab() == 11) ? 2131745508 : 2131745476));
                    K.setContentDescription(ki6.M0(2131745476, "Search"));
                    if (tsaVar2.I != null) {
                        ((lva) K).Y(false, false);
                    } else {
                        K.setTranslationY(bm.M(f));
                        tsaVar2.setSearchItemVisibility(tsaVar2.w0() ? 8 : 4);
                    }
                } else {
                    f = 10.0f;
                }
                ImageView imageView = new ImageView(context);
                tsaVar2.u0 = imageView;
                imageView.setContentDescription(ki6.M0(2131754834, "AccDescrMoreOptions"));
                imageView.setTranslationY(bm.M(f));
                imageView.setVisibility(4);
                if (tsaVar2.I == null || tsaVar2.n0() || tsaVar2.u0()) {
                    f2 = 2.0f;
                    cybVar2 = cybVar;
                } else {
                    tsaVar2.H.addView(imageView, l3f.e(48, 56, 85));
                    jb9 jb9Var = new jb9(context);
                    tsaVar2.v0 = jb9Var;
                    jb9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    jb9Var.e(R.raw.options_to_search, 24, 24);
                    jb9Var.getAnimatedDrawable().G *= 2.0f;
                    jb9Var.getAnimatedDrawable().h = true;
                    f2 = 2.0f;
                    cybVar2 = cybVar;
                    izb.s(jb9Var, gyb.s8, cybVar2, PorterDuff.Mode.SRC_IN);
                    jb9Var.setVisibility(8);
                    tsaVar2.H.addView(jb9Var, l3f.e(48, 56, 85));
                }
                imageView.setOnClickListener(new soa(tsaVar2, (byte) 0));
                lvaVar = tsaVar2.J;
                if (lvaVar != null) {
                    lvaVar.setOnClickListener(new soa(tsaVar2, (byte) 1));
                }
                t7Var = tsaVar2.q0;
                if (t7Var != null && tsaVar2.I == null) {
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    int i26 = gyb.A6;
                    izb.X(searchField, i26, cybVar2);
                    izb.D(searchField, gyb.Bj, cybVar2);
                    izb.v(searchField, i26, cybVar2);
                }
                tsaVar2.A0 = (byte) 0;
                LinearLayout linearLayout = new LinearLayout(context);
                tsaVar2.E0 = linearLayout;
                linearLayout.setAlpha(0.0f);
                linearLayout.setClickable(true);
                linearLayout.setVisibility(4);
                ImageView imageView2 = new ImageView(context);
                tsaVar2.F0 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                pe0 pe0Var = new pe0(true);
                tsaVar2.G0 = pe0Var;
                imageView2.setImageDrawable(pe0Var);
                int i27 = gyb.s8;
                pe0Var.a(tsaVar2.e0(i27));
                int i28 = gyb.t8;
                izb.R(imageView2, gyb.b0(tsaVar2.e0(i28), 1), null, izb.M(i28), cybVar2);
                imageView2.setContentDescription(ki6.M0(2131752000, "Close"));
                linearLayout.addView(imageView2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
                tsaVar2.Q0.add(imageView2);
                imageView2.setOnClickListener(new soa(tsaVar2, (byte) 2));
                NumberTextView numberTextView = new NumberTextView(context);
                tsaVar2.D0 = numberTextView;
                numberTextView.setTextSize(18);
                numberTextView.setTypeface(bm.o());
                numberTextView.setTextColor(tsaVar2.e0(i27));
                linearLayout.addView(numberTextView, l3f.m(1.0f, 0, -1, 18, 0, 0));
                tsaVar2.Q0.add(numberTextView);
                if (!si3.B(tsaVar2.m1)) {
                    if (!tsaVar2.w0()) {
                        tsaVar2.x0 = tsaVar2.G(context, uv7.m1, R.drawable.msg_message, ki6.L0(2131754873));
                        tsaVar2.w0 = tsaVar2.G(context, 100, R.drawable.msg_forward, ki6.L0(2131750541));
                    }
                    t7 G = tsaVar2.G(context, uv7.n1, R.drawable.msg_pin, ki6.L0(2131746887));
                    tsaVar2.y0 = G;
                    G.setVisibility(8);
                    t7 G2 = tsaVar2.G(context, uv7.o1, R.drawable.msg_unpin, ki6.L0(2131743402));
                    tsaVar2.z0 = G2;
                    G2.setVisibility(8);
                    tsaVar2.J1();
                }
                tsaVar2.o0 = tsaVar2.G(context, 101, R.drawable.msg_delete, ki6.M0(2131751557, "Delete"));
                tsaVar2.K = new yqa(tsaVar2, context);
                tsaVar2.L = new nsa(tsaVar2, context);
                tsaVar2.N = new gsa(tsaVar2, context, 1);
                tsaVar2.O = new gsa(tsaVar2, context, 2);
                tsaVar2.P = new gsa(tsaVar2, context, 4);
                tsaVar2.Q = new csa(tsaVar2, context, tsaVar2.y1.getCurrentAccount(), tsaVar2.y1.getResourceProvider());
                tsaVar2.R = new ira(tsaVar2, context);
                tsaVar2.j0 = new ora(tsaVar2, context, 1);
                tsaVar2.k0 = new ora(tsaVar2, context, 4);
                tsaVar2.l0 = new ora(tsaVar2, context, 3);
                tsaVar2.m0 = new lra(tsaVar2, context);
                tsaVar2.S = new gra(tsaVar2, context);
                tsaVar2.T = new era(tsaVar2, context);
                tsaVar2.U = new esa(tsaVar2, context);
                tsaVar2.V = new fsa(tsaVar2, context);
                if (!tsaVar2.w0() && !tsaVar2.k0() && tsaVar2.G == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", tsaVar2.y1.getUserConfig().e());
                    bundle.putInt("chatMode", 3);
                    zqa zqaVar = new zqa(tsaVar2, context, tsaVar2.y1.getParentLayout(), bundle);
                    tsaVar2.W = zqaVar;
                    long j4 = tsaVar2.m1;
                    ow1 ow1Var = zqaVar.a;
                    ow1Var.s4 = j4;
                    ow1Var.sb = true;
                    zqaVar.setClipToOutline(true);
                    zqaVar.setOutlineProvider(new ara());
                }
                fra fraVar = new fra(tsaVar2, context);
                tsaVar2.d0 = fraVar;
                if (tsaVar2.G == 0) {
                    fraVar.e = arrayList;
                    fraVar.d = currentTabId != 7 ? null : chatFull2;
                }
                tsaVar2.f0 = new bra(tsaVar2, context);
                tsaVar2.e0 = new b16(new cra(tsaVar2));
                tsaVar2.g0 = new qsa(tsaVar2, context, false);
                tsaVar2.h0 = new mpa(tsaVar2, context);
                tsaVar2.i0 = new qsa(tsaVar2, context, true);
                tsaVar2.M = new hsa(tsaVar2, context);
                o0 = tsaVar2.o0();
                e eVar2 = tsaVar2.y1;
                if (!o0) {
                    tsaVar2.a0 = new npa(tsaVar2, context, eVar2, tsaVar2.m1);
                } else if ((eVar2 instanceof ProfileActivity) && (evaVar = tsaVar2.I) != null) {
                    hva C = evaVar.C(1592593678, ki6.L0(2131745586), null, null);
                    tsaVar2.P1 = C;
                    C.a(true, false);
                    C.c(false, false);
                }
                if ((tsaVar2.y1 instanceof ProfileActivity) && tsaVar2.t0 == null && tsaVar2.P1 == null && tsaVar2.H != null) {
                    TextView textView = new TextView(context);
                    tsaVar2.t0 = textView;
                    textView.setText(ki6.L0(2131745586).toUpperCase());
                    textView.setTypeface(bm.o());
                    int i29 = gyb.xi;
                    izb.X(textView, i29, cybVar2);
                    textView.setTextSize(1, 15.0f);
                    textView.setGravity(17);
                    izb.R(textView, gyb.b0(gyb.p1(0.15f, tsaVar2.e0(i29)), 3), null, izb.K(0.15f, i29), cybVar2);
                    textView.setPadding(bm.M(19.0f), 0, bm.M(19.0f), 0);
                    tsaVar2.H.addView(textView, l3f.e(-2, 56, 85));
                    textView.setOnClickListener(new soa(tsaVar2, (byte) 3));
                    textView.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setScaleX(0.4f);
                    textView.setScaleY(0.4f);
                }
                if (tsaVar2.y1 instanceof ProfileActivity) {
                    cybVar3 = cybVar2;
                    tm0Var2 = tm0Var3;
                } else {
                    e eVar3 = tsaVar2.y1;
                    cyb cybVar4 = cybVar2;
                    tm0 tm0Var4 = tm0Var3;
                    opa opaVar = new opa(tsaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) tsaVar2.y1).a(), cybVar4, tm0Var4);
                    cybVar3 = cybVar4;
                    tsaVar2.b0 = opaVar;
                    tm0 tm0Var5 = tsaVar2.f2;
                    if (tm0Var5 != null) {
                        opaVar.k(tm0Var5, tsaVar2.g2);
                    }
                    tsaVar2.K1();
                    tsaVar2.c0 = new spa(tsaVar2, context, tsaVar2.getStoriesController().A(tsaVar2.m1, true), new rpa(tsaVar2, context, eVar, cybVar3), cybVar3);
                    tm0Var2 = tm0Var4;
                }
                tsaVar2.setWillNotDraw(false);
                i10 = 0;
                i11 = -1;
                i12 = 0;
                while (true) {
                    nraVarArr = tsaVar2.n0;
                    if (i12 < nraVarArr.length) {
                        break;
                    }
                    if (i12 == 0 && (nraVar = nraVarArr[i12]) != null && (upaVar2 = nraVar.x) != null) {
                        i11 = upaVar2.K0();
                        if (i11 != tsaVar2.n0[i12].x.A() - 1) {
                            qf9 qf9Var = (qf9) tsaVar2.n0[i12].h.M(i11);
                            if (qf9Var != null) {
                                i10 = qf9Var.a.getTop();
                            } else {
                                i11 = -1;
                            }
                        } else {
                            i13 = i10;
                            i14 = -1;
                            tpa tpaVar = new tpa(tsaVar2, context);
                            tsaVar2.addView(tpaVar, l3f.d(-1, -1.0f, 51, 0.0f, tsaVar2.M0(), 0.0f, 0.0f));
                            if (i12 == 1) {
                                tpaVar.setTranslationX(bm.q.x);
                            }
                            tsaVar2.n0[i12] = tpaVar;
                            tpaVar.O = cybVar3;
                            upaVar = new upa(tsaVar2, tpaVar);
                            tpaVar.x = upaVar;
                            upaVar.O = new vpa(tsaVar2, tpaVar);
                            tsaVar2.n0[i12].d = new ve3();
                            tsaVar2.n0[i12].d.n(280L);
                            tsaVar2.n0[i12].d.o(f73.h);
                            nra nraVar2 = tsaVar2.n0[i12];
                            nraVar2.d.m = false;
                            nraVar2.h = new wpa(tsaVar2, context, cybVar3, tpaVar, upaVar);
                            tsaVar2.n0[i12].h.setFastScrollEnabled(1);
                            tsaVar2.n0[i12].h.setScrollingTouchSlop(1);
                            tsaVar2.n0[i12].h.setPinnedSectionOffsetY(-bm.M(f2));
                            tsaVar2.n0[i12].h.setPadding(0, bm.M(54.0f), 0, 0);
                            tsaVar2.n0[i12].h.setItemAnimator(null);
                            tsaVar2.n0[i12].h.setClipToPadding(false);
                            tsaVar2.n0[i12].h.setSectionsType(2);
                            tsaVar2.n0[i12].h.setLayoutManager(upaVar);
                            nra nraVar3 = tsaVar2.n0[i12];
                            nraVar3.addView(nraVar3.h, l3f.c(-1.0f, -1));
                            tsaVar2.n0[i12].n = new mra(context);
                            nra nraVar4 = tsaVar2.n0[i12];
                            mra mraVar = nraVar4.n;
                            xpa xpaVar = new xpa(tsaVar2);
                            nraVar4.r = xpaVar;
                            mraVar.setLayoutManager(xpaVar);
                            nra nraVar5 = tsaVar2.n0[i12];
                            nraVar5.addView(nraVar5.n, l3f.c(-1.0f, -1));
                            tsaVar2.n0[i12].n.setVisibility(8);
                            tsaVar2.n0[i12].n.i(new zpa(tpaVar));
                            tsaVar2.n0[i12].h.i(new aqa(tsaVar2, tpaVar));
                            cybVar3 = cybVar;
                            tsaVar2.n0[i12].h.setOnItemClickListener(new xp1(tsaVar2, tpaVar, context, j2, cybVar3, (byte) 2));
                            tsaVar2.n0[i12].h.setOnScrollListener(new dqa(tsaVar2, tpaVar, upaVar));
                            tsaVar2.n0[i12].h.setOnItemLongClickListener(new eqa(tsaVar2, tpaVar));
                            if (i12 == 0 && i14 != -1) {
                                upaVar.g1(i14, i13);
                            }
                            nra nraVar6 = tsaVar2.n0[i12];
                            nraVar6.y = new fqa(context, nraVar6.h);
                            tsaVar2.n0[i12].y.setVisibility(8);
                            nra nraVar7 = tsaVar2.n0[i12];
                            nraVar7.h.J0(nraVar7.y, l3f.c(-1.0f, -1));
                            tsaVar2.n0[i12].s = new gqa(tsaVar2, context, cybVar3, tpaVar);
                            gqa gqaVar = tsaVar2.n0[i12].s;
                            gqaVar.x = false;
                            gqaVar.setClipToOutline(true);
                            tsaVar2.n0[i12].s.setOutlineProvider(new hqa());
                            if (i12 == 0) {
                                tsaVar2.n0[i12].setVisibility(8);
                            }
                            nra nraVar8 = tsaVar2.n0[i12];
                            nraVar8.w = new iqa(tsaVar2, context, nraVar8.s, cybVar3);
                            tsaVar2.n0[i12].w.d(8, false);
                            tsaVar2.n0[i12].w.setAnimateLayoutChange(true);
                            tsaVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(tsaVar2, (byte) 11));
                            nra nraVar9 = tsaVar2.n0[i12];
                            nraVar9.addView(nraVar9.w, l3f.c(-1.0f, -1));
                            tsaVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
                            tsaVar2.n0[i12].w.e(true, false);
                            tsaVar2.n0[i12].w.d.setText(ki6.M0(2131747813, "NoResult"));
                            tsaVar2.n0[i12].w.f.setVisibility(8);
                            tsaVar2.n0[i12].w.e.setText(ki6.L0(2131745447));
                            tsaVar2.n0[i12].w.f.setVisibility(8);
                            nra nraVar10 = tsaVar2.n0[i12];
                            nraVar10.w.addView(nraVar10.s, l3f.d(-1, -1.0f, uv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                            nra nraVar11 = tsaVar2.n0[i12];
                            nraVar11.h.setEmptyView(nraVar11.w);
                            tsaVar2.n0[i12].h.w1(0, true);
                            nra nraVar12 = tsaVar2.n0[i12];
                            nraVar12.E = new n27(nraVar12.h, nraVar12.x);
                            i12++;
                            j2 = j;
                            i10 = i13;
                            i11 = i14;
                        }
                    }
                    i13 = i10;
                    i14 = i11;
                    tpa tpaVar2 = new tpa(tsaVar2, context);
                    tsaVar2.addView(tpaVar2, l3f.d(-1, -1.0f, 51, 0.0f, tsaVar2.M0(), 0.0f, 0.0f));
                    if (i12 == 1) {
                    }
                    tsaVar2.n0[i12] = tpaVar2;
                    tpaVar2.O = cybVar3;
                    upaVar = new upa(tsaVar2, tpaVar2);
                    tpaVar2.x = upaVar;
                    upaVar.O = new vpa(tsaVar2, tpaVar2);
                    tsaVar2.n0[i12].d = new ve3();
                    tsaVar2.n0[i12].d.n(280L);
                    tsaVar2.n0[i12].d.o(f73.h);
                    nra nraVar22 = tsaVar2.n0[i12];
                    nraVar22.d.m = false;
                    nraVar22.h = new wpa(tsaVar2, context, cybVar3, tpaVar2, upaVar);
                    tsaVar2.n0[i12].h.setFastScrollEnabled(1);
                    tsaVar2.n0[i12].h.setScrollingTouchSlop(1);
                    tsaVar2.n0[i12].h.setPinnedSectionOffsetY(-bm.M(f2));
                    tsaVar2.n0[i12].h.setPadding(0, bm.M(54.0f), 0, 0);
                    tsaVar2.n0[i12].h.setItemAnimator(null);
                    tsaVar2.n0[i12].h.setClipToPadding(false);
                    tsaVar2.n0[i12].h.setSectionsType(2);
                    tsaVar2.n0[i12].h.setLayoutManager(upaVar);
                    nra nraVar32 = tsaVar2.n0[i12];
                    nraVar32.addView(nraVar32.h, l3f.c(-1.0f, -1));
                    tsaVar2.n0[i12].n = new mra(context);
                    nra nraVar42 = tsaVar2.n0[i12];
                    mra mraVar2 = nraVar42.n;
                    xpa xpaVar2 = new xpa(tsaVar2);
                    nraVar42.r = xpaVar2;
                    mraVar2.setLayoutManager(xpaVar2);
                    nra nraVar52 = tsaVar2.n0[i12];
                    nraVar52.addView(nraVar52.n, l3f.c(-1.0f, -1));
                    tsaVar2.n0[i12].n.setVisibility(8);
                    tsaVar2.n0[i12].n.i(new zpa(tpaVar2));
                    tsaVar2.n0[i12].h.i(new aqa(tsaVar2, tpaVar2));
                    cybVar3 = cybVar;
                    tsaVar2.n0[i12].h.setOnItemClickListener(new xp1(tsaVar2, tpaVar2, context, j2, cybVar3, (byte) 2));
                    tsaVar2.n0[i12].h.setOnScrollListener(new dqa(tsaVar2, tpaVar2, upaVar));
                    tsaVar2.n0[i12].h.setOnItemLongClickListener(new eqa(tsaVar2, tpaVar2));
                    if (i12 == 0) {
                        upaVar.g1(i14, i13);
                    }
                    nra nraVar62 = tsaVar2.n0[i12];
                    nraVar62.y = new fqa(context, nraVar62.h);
                    tsaVar2.n0[i12].y.setVisibility(8);
                    nra nraVar72 = tsaVar2.n0[i12];
                    nraVar72.h.J0(nraVar72.y, l3f.c(-1.0f, -1));
                    tsaVar2.n0[i12].s = new gqa(tsaVar2, context, cybVar3, tpaVar2);
                    gqa gqaVar2 = tsaVar2.n0[i12].s;
                    gqaVar2.x = false;
                    gqaVar2.setClipToOutline(true);
                    tsaVar2.n0[i12].s.setOutlineProvider(new hqa());
                    if (i12 == 0) {
                    }
                    nra nraVar82 = tsaVar2.n0[i12];
                    nraVar82.w = new iqa(tsaVar2, context, nraVar82.s, cybVar3);
                    tsaVar2.n0[i12].w.d(8, false);
                    tsaVar2.n0[i12].w.setAnimateLayoutChange(true);
                    tsaVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(tsaVar2, (byte) 11));
                    nra nraVar92 = tsaVar2.n0[i12];
                    nraVar92.addView(nraVar92.w, l3f.c(-1.0f, -1));
                    tsaVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
                    tsaVar2.n0[i12].w.e(true, false);
                    tsaVar2.n0[i12].w.d.setText(ki6.M0(2131747813, "NoResult"));
                    tsaVar2.n0[i12].w.f.setVisibility(8);
                    tsaVar2.n0[i12].w.e.setText(ki6.L0(2131745447));
                    tsaVar2.n0[i12].w.f.setVisibility(8);
                    nra nraVar102 = tsaVar2.n0[i12];
                    nraVar102.w.addView(nraVar102.s, l3f.d(-1, -1.0f, uv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    nra nraVar112 = tsaVar2.n0[i12];
                    nraVar112.h.setEmptyView(nraVar112.w);
                    tsaVar2.n0[i12].h.w1(0, true);
                    nra nraVar122 = tsaVar2.n0[i12];
                    nraVar122.E = new n27(nraVar122.h, nraVar122.x);
                    i12++;
                    j2 = j;
                    i10 = i13;
                    i11 = i14;
                }
                view = tsaVar2.c0;
                if (view != null) {
                    tsaVar2.addView(view, l3f.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
                }
                lm1 lm1Var = new lm1(context);
                tsaVar2.N0 = lm1Var;
                lm1Var.d0((int) (System.currentTimeMillis() / 1000), false, false);
                lm1Var.setAlpha(0.0f);
                lm1Var.setOverrideBackgroundColor(gyb.hd);
                lm1Var.setTranslationY(-bm.M(48.0f));
                tsaVar2.addView(lm1Var, l3f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
                for (nra nraVar13 : tsaVar2.n0) {
                    nf9 fastScroll = nraVar13.h.getFastScroll();
                    if (fastScroll != null) {
                        fastScroll.a(tm0Var2, tsaVar2.I != null ? u4e.l(cybVar3) : u4e.n(cybVar3));
                    }
                }
                if (tsaVar2.I()) {
                    xm0 l = tsaVar2.I != null ? u4e.l(cybVar3) : u4e.n(cybVar3);
                    rm3 rm3Var = new rm3(context);
                    tsaVar2.S0 = rm3Var;
                    int M = bm.M(11.0f);
                    int i30 = B2;
                    rm3Var.setPadding(M, i30, bm.M(11.0f), i30);
                    rm0 b = tm0Var2.b(rm3Var, l);
                    b.s(bm.M(24.0f));
                    b.r(bm.M(7.0f));
                    rm3Var.setBlurredBackground(b);
                    FrameLayout frameLayout = new FrameLayout(context);
                    tsaVar2.T0 = frameLayout;
                    rm3Var.addView(frameLayout);
                    rm3Var.j(frameLayout, true, false);
                    rm3Var.setOnAnimatedHeightChangedListener(new roa(tsaVar2, (byte) 1));
                    kqa kqaVar = new kqa(tsaVar2, context, eVar, this, cybVar3);
                    tsaVar2.U0 = kqaVar;
                    frameLayout.addView(kqaVar);
                    rm3Var.setCallFragmentContextView(kqaVar);
                    tsaVar2.addView(rm3Var, l3f.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
                    kqaVar.setDelegate(new toa(tsaVar2));
                    rm0 b2 = tm0Var2.b(tsaVar2.L0, l);
                    ft8.s(b2, bm.M(18.0f), 6.666f);
                    tsaVar2.L0.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
                    tsaVar2.L0.setClipToPadding(false);
                    tsaVar2.L0.setBackground(null);
                    tsaVar2.L0.setBlurredBackground(b2);
                    tsaVar2.L0.setOpen(false);
                    tsaVar2.addView(tsaVar2.L0, l3f.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
                    Context context2 = tsaVar2.getContext();
                    e eVar4 = tsaVar2.y1;
                    lqa lqaVar3 = new lqa(tsaVar2, context2, eVar4, eVar4.getCurrentAccount(), tsaVar2.k0() ? 0L : tsaVar2.m1, cybVar);
                    tsa tsaVar3 = tsaVar2;
                    tsaVar3.M0 = lqaVar3;
                    lqaVar3.d(tm0Var2, l);
                    lqaVar3.setShown(0.0f);
                    tsaVar3.addView(lqaVar3, l3f.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
                    if (tsaVar3.I == null) {
                        rm0 b3 = tm0Var2.b(tsaVar3.E0, l);
                        ft8.s(b3, bm.M(18.0f), 6.666f);
                        tsaVar3.E0.setBackground(b3);
                        z = false;
                        tsaVar3.E0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                        tsaVar3.addView(tsaVar3.E0, l3f.e(-1, 50, 51));
                    } else {
                        z = false;
                    }
                    tsaVar3.p();
                    tsaVar = tsaVar3;
                    r9 = z;
                } else {
                    r9 = 0;
                    tsaVar = tsaVar2;
                }
                tsaVar.S1(r9);
                tsaVar.E1(r9);
                tsaVar.C(r9, r9);
                if (tsaVar.a1[r9] >= 0) {
                    tsaVar.K0(r9);
                }
                spaVar = tsaVar.c0;
                if (spaVar != null || i3 <= 0) {
                }
                spaVar.setInitialTabId(i3);
                return;
            }
            profileTab = chatFull2.main_tab;
        }
        i5 = 1;
        if (i2 != 14) {
        }
        tsaVar2.b1 = i2;
        tsaVar2.X0(i2);
        tsaVar2.g1 = chatFull2;
        tsaVar2.h1 = userFull;
        if (chatFull2 != null) {
        }
        j2 = j;
        tsaVar2.m1 = j2;
        i6 = 0;
        while (true) {
            isaVarArr = tsaVar2.w1;
            if (i6 < isaVarArr.length) {
            }
            i6++;
        }
        tsaVar2.y1 = eVar;
        tsaVar2.H = eVar.getActionBar();
        tsaVar2.I = eVar.getSimpleActionBar();
        tsaVar2.p1[0] = tsaVar2.d1() > 0 ? joa.p1 : tsaVar2.d1();
        tsaVar2.p1[1] = tsaVar2.d1() > 0 ? joa.q1 : tsaVar2.d1();
        uv7 notificationCenter2 = eVar.getNotificationCenter();
        notificationCenter2.getClass();
        s9d s9dVar2 = new s9d(notificationCenter2, tsaVar2);
        s9dVar2.b(uv7.X);
        s9dVar2.b(uv7.v);
        s9dVar2.b(1);
        s9dVar2.b(uv7.J);
        s9dVar2.b(uv7.h2);
        s9dVar2.b(uv7.i2);
        s9dVar2.b(uv7.j2);
        s9dVar2.b(uv7.C5);
        s9dVar2.b(uv7.A5);
        s9dVar2.b(uv7.i3);
        s9dVar2.b(uv7.j3);
        s9dVar2.b(uv7.r);
        s9dVar2.b(uv7.J3);
        s9dVar2.b(uv7.a4);
        s9dVar2.b(uv7.h1);
        tsaVar2.K1 = s9dVar2;
        while (i7 < 10) {
        }
        tsaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        tsaVar2.Y0 = false;
        tsaVar2.Z0 = null;
        lqaVar = tsaVar2.M0;
        if (lqaVar != null) {
        }
        tsaVar2.X0 = false;
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.photos_header_shadow);
        tsaVar2.B0 = drawable2;
        izb.x(tsaVar2, drawable2, gyb.V6, cybVar, PorterDuff.Mode.MULTIPLY);
        oqa oqaVar3 = tsaVar2.L0;
        if (oqaVar3 == null) {
        }
        oqa oqaVar22 = new oqa(tsaVar2, context, tsaVar2.I1);
        i8 = tsaVar2.b1;
        if (i8 != -1) {
        }
        oqaVar22.c0 = (short) 320;
        int i242 = gyb.oi;
        int i252 = gyb.ni;
        oqaVar22.M = i242;
        oqaVar22.N = i252;
        oqaVar22.updateColors();
        oqaVar22.setUseMinimalWidth(true);
        oqaVar22.setDelegate(new qqa(tsaVar2));
        tsaVar2.L0 = oqaVar22;
        while (i9 >= 0) {
        }
        tsaVar2.d1 = 0;
        tsaVar2.Q0.clear();
        esaVar = tsaVar2.U;
        if (esaVar != null) {
        }
        if (tsaVar2 instanceof dl5) {
        }
        ImageView imageView3 = new ImageView(context);
        tsaVar2.u0 = imageView3;
        imageView3.setContentDescription(ki6.M0(2131754834, "AccDescrMoreOptions"));
        imageView3.setTranslationY(bm.M(f));
        imageView3.setVisibility(4);
        if (tsaVar2.I == null) {
        }
        f2 = 2.0f;
        cybVar2 = cybVar;
        imageView3.setOnClickListener(new soa(tsaVar2, (byte) 0));
        lvaVar = tsaVar2.J;
        if (lvaVar != null) {
        }
        t7Var = tsaVar2.q0;
        if (t7Var != null) {
            EditTextBoldCursor searchField2 = t7Var.getSearchField();
            int i262 = gyb.A6;
            izb.X(searchField2, i262, cybVar2);
            izb.D(searchField2, gyb.Bj, cybVar2);
            izb.v(searchField2, i262, cybVar2);
        }
        tsaVar2.A0 = (byte) 0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        tsaVar2.E0 = linearLayout2;
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setClickable(true);
        linearLayout2.setVisibility(4);
        ImageView imageView22 = new ImageView(context);
        tsaVar2.F0 = imageView22;
        imageView22.setScaleType(ImageView.ScaleType.CENTER);
        pe0 pe0Var2 = new pe0(true);
        tsaVar2.G0 = pe0Var2;
        imageView22.setImageDrawable(pe0Var2);
        int i272 = gyb.s8;
        pe0Var2.a(tsaVar2.e0(i272));
        int i282 = gyb.t8;
        izb.R(imageView22, gyb.b0(tsaVar2.e0(i282), 1), null, izb.M(i282), cybVar2);
        imageView22.setContentDescription(ki6.M0(2131752000, "Close"));
        linearLayout2.addView(imageView22, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
        tsaVar2.Q0.add(imageView22);
        imageView22.setOnClickListener(new soa(tsaVar2, (byte) 2));
        NumberTextView numberTextView2 = new NumberTextView(context);
        tsaVar2.D0 = numberTextView2;
        numberTextView2.setTextSize(18);
        numberTextView2.setTypeface(bm.o());
        numberTextView2.setTextColor(tsaVar2.e0(i272));
        linearLayout2.addView(numberTextView2, l3f.m(1.0f, 0, -1, 18, 0, 0));
        tsaVar2.Q0.add(numberTextView2);
        if (!si3.B(tsaVar2.m1)) {
        }
        tsaVar2.o0 = tsaVar2.G(context, 101, R.drawable.msg_delete, ki6.M0(2131751557, "Delete"));
        tsaVar2.K = new yqa(tsaVar2, context);
        tsaVar2.L = new nsa(tsaVar2, context);
        tsaVar2.N = new gsa(tsaVar2, context, 1);
        tsaVar2.O = new gsa(tsaVar2, context, 2);
        tsaVar2.P = new gsa(tsaVar2, context, 4);
        tsaVar2.Q = new csa(tsaVar2, context, tsaVar2.y1.getCurrentAccount(), tsaVar2.y1.getResourceProvider());
        tsaVar2.R = new ira(tsaVar2, context);
        tsaVar2.j0 = new ora(tsaVar2, context, 1);
        tsaVar2.k0 = new ora(tsaVar2, context, 4);
        tsaVar2.l0 = new ora(tsaVar2, context, 3);
        tsaVar2.m0 = new lra(tsaVar2, context);
        tsaVar2.S = new gra(tsaVar2, context);
        tsaVar2.T = new era(tsaVar2, context);
        tsaVar2.U = new esa(tsaVar2, context);
        tsaVar2.V = new fsa(tsaVar2, context);
        if (!tsaVar2.w0()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", tsaVar2.y1.getUserConfig().e());
            bundle2.putInt("chatMode", 3);
            zqa zqaVar2 = new zqa(tsaVar2, context, tsaVar2.y1.getParentLayout(), bundle2);
            tsaVar2.W = zqaVar2;
            long j42 = tsaVar2.m1;
            ow1 ow1Var2 = zqaVar2.a;
            ow1Var2.s4 = j42;
            ow1Var2.sb = true;
            zqaVar2.setClipToOutline(true);
            zqaVar2.setOutlineProvider(new ara());
        }
        fra fraVar2 = new fra(tsaVar2, context);
        tsaVar2.d0 = fraVar2;
        if (tsaVar2.G == 0) {
        }
        tsaVar2.f0 = new bra(tsaVar2, context);
        tsaVar2.e0 = new b16(new cra(tsaVar2));
        tsaVar2.g0 = new qsa(tsaVar2, context, false);
        tsaVar2.h0 = new mpa(tsaVar2, context);
        tsaVar2.i0 = new qsa(tsaVar2, context, true);
        tsaVar2.M = new hsa(tsaVar2, context);
        o0 = tsaVar2.o0();
        e eVar22 = tsaVar2.y1;
        if (!o0) {
        }
        if (tsaVar2.y1 instanceof ProfileActivity) {
            TextView textView2 = new TextView(context);
            tsaVar2.t0 = textView2;
            textView2.setText(ki6.L0(2131745586).toUpperCase());
            textView2.setTypeface(bm.o());
            int i292 = gyb.xi;
            izb.X(textView2, i292, cybVar2);
            textView2.setTextSize(1, 15.0f);
            textView2.setGravity(17);
            izb.R(textView2, gyb.b0(gyb.p1(0.15f, tsaVar2.e0(i292)), 3), null, izb.K(0.15f, i292), cybVar2);
            textView2.setPadding(bm.M(19.0f), 0, bm.M(19.0f), 0);
            tsaVar2.H.addView(textView2, l3f.e(-2, 56, 85));
            textView2.setOnClickListener(new soa(tsaVar2, (byte) 3));
            textView2.setVisibility(8);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.4f);
            textView2.setScaleY(0.4f);
        }
        if (tsaVar2.y1 instanceof ProfileActivity) {
        }
        tsaVar2.setWillNotDraw(false);
        i10 = 0;
        i11 = -1;
        i12 = 0;
        while (true) {
            nraVarArr = tsaVar2.n0;
            if (i12 < nraVarArr.length) {
            }
            nra nraVar822 = tsaVar2.n0[i12];
            nraVar822.w = new iqa(tsaVar2, context, nraVar822.s, cybVar3);
            tsaVar2.n0[i12].w.d(8, false);
            tsaVar2.n0[i12].w.setAnimateLayoutChange(true);
            tsaVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(tsaVar2, (byte) 11));
            nra nraVar922 = tsaVar2.n0[i12];
            nraVar922.addView(nraVar922.w, l3f.c(-1.0f, -1));
            tsaVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
            tsaVar2.n0[i12].w.e(true, false);
            tsaVar2.n0[i12].w.d.setText(ki6.M0(2131747813, "NoResult"));
            tsaVar2.n0[i12].w.f.setVisibility(8);
            tsaVar2.n0[i12].w.e.setText(ki6.L0(2131745447));
            tsaVar2.n0[i12].w.f.setVisibility(8);
            nra nraVar1022 = tsaVar2.n0[i12];
            nraVar1022.w.addView(nraVar1022.s, l3f.d(-1, -1.0f, uv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            nra nraVar1122 = tsaVar2.n0[i12];
            nraVar1122.h.setEmptyView(nraVar1122.w);
            tsaVar2.n0[i12].h.w1(0, true);
            nra nraVar1222 = tsaVar2.n0[i12];
            nraVar1222.E = new n27(nraVar1222.h, nraVar1222.x);
            i12++;
            j2 = j;
            i10 = i13;
            i11 = i14;
        }
        view = tsaVar2.c0;
        if (view != null) {
        }
        lm1 lm1Var2 = new lm1(context);
        tsaVar2.N0 = lm1Var2;
        lm1Var2.d0((int) (System.currentTimeMillis() / 1000), false, false);
        lm1Var2.setAlpha(0.0f);
        lm1Var2.setOverrideBackgroundColor(gyb.hd);
        lm1Var2.setTranslationY(-bm.M(48.0f));
        tsaVar2.addView(lm1Var2, l3f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        while (r4 < r2) {
        }
        if (tsaVar2.I()) {
        }
        tsaVar.S1(r9);
        tsaVar.E1(r9);
        tsaVar.C(r9, r9);
        if (tsaVar.a1[r9] >= 0) {
        }
        spaVar = tsaVar.c0;
        if (spaVar != null) {
        }
    }

    public static wi H(int i, long j, cyb cybVar, Context context) {
        wi wiVar = new wi(context, cybVar);
        ImageView imageView = (ImageView) wiVar.d;
        TextView textView = (TextView) wiVar.c;
        if (i == 0) {
            if (si3.B(j)) {
                textView.setText(ki6.M0(2131747842, null));
                return wiVar;
            }
            textView.setText(ki6.M0(2131747844, null));
            return wiVar;
        }
        if (i == 1) {
            if (si3.B(j)) {
                textView.setText(ki6.M0(2131747803, null));
                return wiVar;
            }
            textView.setText(ki6.M0(2131747804, null));
            return wiVar;
        }
        if (i == 2) {
            if (si3.B(j)) {
                textView.setText(ki6.M0(2131747798, null));
                return wiVar;
            }
            textView.setText(ki6.M0(2131747799, null));
            return wiVar;
        }
        if (i == 3) {
            if (si3.B(j)) {
                textView.setText(ki6.M0(2131747800, null));
                return wiVar;
            }
            textView.setText(ki6.M0(2131747801, null));
            return wiVar;
        }
        if (i == 4) {
            if (si3.B(j)) {
                textView.setText(ki6.M0(2131747805, null));
                return wiVar;
            }
            textView.setText(ki6.M0(2131747806, null));
            return wiVar;
        }
        if (i == 5) {
            if (si3.B(j)) {
                textView.setText(ki6.M0(2131747802, null));
                return wiVar;
            }
            textView.setText(ki6.M0(2131747854, null));
            return wiVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(ki6.M0(2131747852, null));
            return wiVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return wiVar;
    }

    public static int S(View view) {
        if (view instanceof wsa) {
            return ((wsa) view).getMessageId();
        }
        if (view instanceof loa) {
            return ((loa) view).getMessage().f1();
        }
        if (view instanceof hoa) {
            return ((hoa) view).getMessage().f1();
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

    private qsa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public egb getStoriesController() {
        return oj7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(nra nraVar, isa[] isaVarArr, boolean z) {
        wy9 wy9Var;
        if (!z) {
            if (nraVar.G == null || (wy9Var = nraVar.H) == null) {
                return;
            }
            bm.r(wy9Var);
            nraVar.H.run();
            nraVar.H = null;
            nraVar.G = null;
            return;
        }
        if (joa.r1 <= 0 || nraVar.G != null || nraVar.I || nraVar.h.getFastScroll() == null || !nraVar.h.getFastScroll().b0 || nraVar.h.getFastScroll().getVisibility() != 0 || isaVarArr[0].e() < 50) {
            return;
        }
        int i = joa.r1;
        int i2 = i - 1;
        if (i != i2) {
            joa.r1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", joa.r1).apply();
        }
        nraVar.I = true;
        Context context = nraVar.getContext();
        m09 m09Var = new m09(context, (byte) 7);
        TextView textView = new TextView(context);
        jo4.u(14.0f, 2131745042, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = gyb.ag;
        izb.X(textView, i3, null);
        int M = bm.M(6.0f);
        int i4 = gyb.bg;
        ShapeDrawable Y = gyb.Y(M, gyb.v0(null, i4, false));
        ezb M2 = izb.M(i4);
        m09Var.setBackground(Y);
        izb.j(m09Var, Y, M2, null, null);
        m09Var.addView(textView, l3f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        poa poaVar = new poa(context);
        poaVar.a = new Random();
        Paint paint = new Paint(1);
        poaVar.b = paint;
        Paint paint2 = new Paint(1);
        poaVar.c = paint2;
        poaVar.f = 1.0f;
        poaVar.h = 0.0f;
        paint.setColor(hp2.o(gyb.v0(null, i3, false), 76));
        paint2.setColor(gyb.v0(null, i3, false));
        Paint paint3 = new Paint();
        poaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, bm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        poaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        m09Var.addView(poaVar, l3f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        nraVar.G = m09Var;
        nraVar.addView(m09Var, l3f.c(-2.0f, -2));
        nraVar.G.setAlpha(0.0f);
        nraVar.G.setScaleX(0.8f);
        nraVar.G.setScaleY(0.8f);
        nraVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        nraVar.invalidate();
        wy9 wy9Var2 = new wy9((Object) nraVar, (Object) m09Var, (byte) 27);
        nraVar.H = wy9Var2;
        bm.g3(wy9Var2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        eva evaVar = this.I;
        if (evaVar != null) {
            evaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(mra mraVar) {
        if (!this.h2 || mraVar == null) {
            return;
        }
        mraVar.k3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mraVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.j2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.k2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.k2;
            mraVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        hva hvaVar = this.P1;
        if (hvaVar != null) {
            hvaVar.c(z, true);
            return;
        }
        TextView textView = this.t0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new cpa(this, z, b)).start();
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
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, wpa] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(nra nraVar, gg9 gg9Var, qb6 qb6Var) {
        boolean z;
        int i;
        int i2;
        boolean[] zArr;
        hh9 M;
        boolean z3;
        db7 db7Var;
        ?? r4;
        xfb xfbVar;
        if (this.r1 || this.O1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (gg9Var.getFastScroll() == null || !gg9Var.getFastScroll().n || currentTimeMillis - nraVar.a >= 300) {
            nraVar.a = currentTimeMillis;
            if ((this.Y0 && this.X0 && nraVar.F != 11) || nraVar.F == 7) {
                return;
            }
            int K0 = qb6Var.K0();
            int abs = K0 == -1 ? 0 : Math.abs(qb6Var.M0() - K0) + 1;
            int b = gg9Var.getAdapter() == null ? 0 : gg9Var.getAdapter().b();
            int i3 = nraVar.F;
            byte b2 = 10;
            int[] iArr = this.p1;
            isa[] isaVarArr = this.w1;
            if (i3 == 0 || i3 == 1 || i3 == 2 || i3 == 4) {
                b = isaVarArr[i3].d() + isaVarArr[i3].a.size();
                isa isaVar = isaVarArr[i3];
                z = false;
                if (isaVar.h && isaVar.e.size() > 2 && nraVar.F == 0 && isaVarArr[i3].a.size() != 0) {
                    float f = i3 == 0 ? iArr[0] : 1;
                    int measuredHeight = (int) ((gg9Var.getMeasuredHeight() / (gg9Var.getMeasuredWidth() / f)) * f * 1.5f);
                    if (measuredHeight < 100) {
                        measuredHeight = 100;
                    }
                    if (measuredHeight < ((tra) isaVarArr[i3].e.get(1)).b) {
                        measuredHeight = ((tra) isaVarArr[i3].e.get(1)).b;
                    }
                    if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < isaVarArr[i3].m && isaVarArr[0].m - i > measuredHeight)) {
                        ly8 ly8Var = new ly8(this, i3, gg9Var, b2);
                        this.O1 = ly8Var;
                        bm.f3(ly8Var);
                        return;
                    }
                }
            } else {
                z = false;
            }
            int i4 = nraVar.F;
            if (i4 != 7) {
                boolean m0 = m0(i4);
                int i5 = nraVar.F;
                if (m0) {
                    qsa A1 = A1(i5);
                    if (A1 == null || (xfbVar = A1.s) == null || K0 + abs <= xfbVar.i() - iArr[1]) {
                        return;
                    }
                    A1.Q();
                    return;
                }
                int i6 = 6;
                if (i5 == 6) {
                    if (abs > 0) {
                        gra graVar = this.S;
                        boolean z4 = graVar.h;
                        ArrayList arrayList = graVar.d;
                        if (z4 || graVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                            return;
                        }
                        graVar.E(((TLRPC.Chat) o40.h(1, arrayList)).id);
                        return;
                    }
                    return;
                }
                e eVar = this.y1;
                if (i5 == 11) {
                    ?? r2 = z;
                    int i7 = -1;
                    while (true) {
                        int childCount = nraVar.h.getChildCount();
                        r4 = nraVar.h;
                        if (r2 >= childCount) {
                            break;
                        }
                        View childAt = r4.getChildAt(r2);
                        nraVar.h.getClass();
                        i7 = Math.max(RecyclerView.T(childAt), i7);
                        r2++;
                    }
                    lg9 adapter = r4.getAdapter();
                    fsa fsaVar = this.V;
                    int i8 = i7 + 1;
                    if (adapter != fsaVar) {
                        if (i8 >= eVar.getMessagesController().F1().i.size()) {
                            eVar.getMessagesController().F1().g(z);
                            return;
                        }
                        return;
                    } else {
                        if (i8 < fsaVar.h.size() + fsaVar.e.size() || fsaVar.s || fsaVar.r) {
                            return;
                        }
                        fsaVar.r = true;
                        fsaVar.F();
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
                if (abs + K0 > b - b2 || isaVarArr[i9].o) {
                    isa isaVar2 = isaVarArr[i9];
                    if (!isaVar2.g) {
                        if (i5 == 0) {
                            byte b3 = isaVarArr[0].q;
                            if (b3 != 1) {
                                i2 = b3 == 2 ? 7 : 0;
                                zArr = isaVar2.i;
                                if (!zArr[0]) {
                                    isaVar2.g = true;
                                    eVar.getMediaDataController().Q0(this.m1, 50, isaVarArr[i9].j[0], 0, i2, this.G, 1, eVar.getClassGuid(), isaVarArr[i9].p, null, null);
                                } else if (this.f1 != 0 && !zArr[1]) {
                                    isaVar2.g = true;
                                    eVar.getMediaDataController().Q0(this.f1, 50, isaVarArr[i9].j[1], 0, i2, this.G, 1, eVar.getClassGuid(), isaVarArr[i9].p, null, null);
                                }
                            }
                            i2 = i6;
                            zArr = isaVar2.i;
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
                            zArr = isaVar2.i;
                            if (!zArr[0]) {
                            }
                        }
                    }
                }
                int i10 = isaVarArr[i9].m;
                if (i9 == 0) {
                    i10 = this.K.L(0);
                }
                if (K0 - i10 < b2 + 1) {
                    isa isaVar3 = isaVarArr[i9];
                    if (!isaVar3.g && !isaVar3.l && !isaVar3.o) {
                        L0(nraVar.F);
                    }
                }
                nra nraVar2 = this.n0[0];
                if (nraVar2.h == gg9Var) {
                    int i11 = nraVar2.F;
                    if ((i11 != 0 && i11 != 5) || K0 == -1 || (M = gg9Var.M(K0)) == null) {
                        return;
                    }
                    int i12 = M.f;
                    if (i12 == 0 || i12 == 12) {
                        View view = M.a;
                        boolean z5 = view instanceof xsa;
                        lm1 lm1Var = this.N0;
                        if (!z5) {
                            if (view instanceof mz2) {
                                lm1Var.d0(((mz2) view).getDate(), false, true);
                                return;
                            }
                            return;
                        }
                        xsa xsaVar = (xsa) view;
                        if (xsaVar.e <= 0) {
                            db7Var = null;
                            z3 = false;
                        } else {
                            z3 = false;
                            db7Var = xsaVar.b[0];
                        }
                        if (db7Var != null) {
                            lm1Var.d0(db7Var.k.date, z3, true);
                        }
                    }
                }
            }
        }
    }

    public final /* synthetic */ void A0(String str) {
        getStoriesController().q(this.m1, str, new kpa(this, (byte) 0));
    }

    public final qsa A1(int i) {
        ssa z1;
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
        npa npaVar;
        float f;
        float f2;
        nra[] nraVarArr = this.n0;
        int i = nraVarArr[0].F;
        if (i == 13 && (npaVar = this.a0) != null) {
            View currentView = npaVar.n.getCurrentView();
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
                                        f = jo4.w(2.0f, f3, 1.0f, 1.0f);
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
                        nraVarArr[0].h.O0(false);
                        nraVarArr[0].h.cancelLongPress();
                        nraVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - nraVarArr[0].getX());
                        int y3 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - nraVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y3 - nraVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < nraVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = nraVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                nraVarArr[0].h.getClass();
                                this.s = RecyclerView.U(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.Y() && this.s == -1) {
                            this.s = (int) (((this.p1[m0(nraVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / nraVarArr[0].h.getMeasuredWidth(), 0.0f))) + nraVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - nraVarArr[0].getY() > this.i2) {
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
                            max = Math.max(0.0f, Math.min(1.0f, z5 ? jo4.w(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            lg9 A1 = m0(this.s1) ? A1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (nraVarArr[0].h.getMeasuredWidth() - ((int) (nraVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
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
                        nraVarArr[0].h.invalidate();
                        nra nraVar = nraVarArr[0];
                        if (nraVar.G != null) {
                            nraVar.invalidate();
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

    public final void B0(TL_stories.StoryItem storyItem, yfb yfbVar) {
        getStoriesController().b(yfbVar.a, this.m1, storyItem);
        bm.g3(new wy9((Object) this, (Object) yfbVar, (byte) 29), 100L);
    }

    public final qsa B1(int i) {
        ssa z1;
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
                ((lva) t7Var).Y(z5 && s() && (t0(closestTab) || (closestTab == 11 && k0())), z);
            }
            lva lvaVar = this.J;
            if (lvaVar != null) {
                if (z5 && s() && !n0() && h0(closestTab)) {
                    z4 = true;
                }
                lvaVar.Y(z4, z3);
            }
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new wo9(this, storyItem, (byte) 9));
    }

    public final int C1(lg9 lg9Var) {
        if (lg9Var == this.f0) {
            return 8;
        }
        if (lg9Var == this.h0) {
            return 9;
        }
        for (ssa ssaVar : this.r2.values()) {
            if (ssaVar.c == lg9Var) {
                return ssaVar.a;
            }
        }
        return -1;
    }

    public final void D() {
        float abs;
        float measuredWidth;
        nra[] nraVarArr = this.n0;
        nra nraVar = nraVarArr[0];
        if (nraVar == null || nraVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        spa spaVar = this.c0;
        if (spaVar != null) {
            char c = (!m0(nraVar.F) || nraVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (nraVarArr[1].getVisibility() == 0 ? (!m0(nraVarArr[1].F) || nraVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = nraVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                spaVar.setTranslationX(measuredWidth);
            } else {
                spaVar.setTranslationX(nraVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(spaVar.getTranslationX()) / spaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < nraVarArr.length; i++) {
                if (nraVarArr[i].getVisibility() == 0) {
                    wpa wpaVar = nraVarArr[i].h;
                    View childAt = wpaVar.getChildCount() == 0 ? null : wpaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (nraVarArr[i].getTranslationX() / nraVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.T(childAt)) == 0 ? childAt.getY() - wpaVar.getPaddingTop() : wpaVar.getChildCount() == 0 ? 0.0f : -bm.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / bm.O(48.0f)));
            float U1 = bm.U1(0.9f, 1.0f, l);
            spaVar.setAlpha(l);
            spaVar.setScaleX(U1);
            spaVar.setScaleY(U1);
            spaVar.setTranslationY(this.Q1 + f2);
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

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, v06 v06Var, yfb yfbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(yfbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(yfbVar.a, j, storyItem);
            a0 = ki6.a0(null, null, 2131744291, yfbVar.b);
        } else {
            egb storiesController = getStoriesController();
            int i = yfbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = ki6.a0(null, null, 2131744051, yfbVar.b);
        }
        m41.b0(this.y1).Q(R.raw.contact_check, 36, bm.V2(a0)).j();
        v06Var.v();
    }

    public final int D1(lg9 lg9Var) {
        if (lg9Var == this.g0) {
            return 8;
        }
        if (lg9Var == this.i0) {
            return 9;
        }
        for (ssa ssaVar : this.r2.values()) {
            if (ssaVar.d == lg9Var) {
                return ssaVar.a;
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
        nra[] nraVarArr = this.n0;
        if (!z) {
            if (Math.abs(nraVarArr[1].getTranslationX()) < 1.0f) {
                nraVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                nraVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            X0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(nraVarArr[0].getTranslationX()) < 1.0f) {
            nraVarArr[0].setTranslationX(0.0f);
            nraVarArr[1].setTranslationX(nraVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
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
        nra[] nraVarArr;
        nra[] nraVarArr2;
        t7 t7Var;
        zg9 zg9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        zg9 zg9Var2;
        int i;
        byte b;
        int i2;
        boolean z6;
        zg9 zg9Var3;
        int i3;
        int i4;
        boolean z7;
        zg9 zg9Var4;
        opa opaVar = this.b0;
        if (opaVar != null) {
            opaVar.j();
        }
        int i5 = 0;
        while (true) {
            nraVarArr = this.n0;
            if (i5 >= nraVarArr.length) {
                break;
            }
            nraVarArr[i5].h.H0();
            i5++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nraVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = bm.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        lg9 adapter = nraVarArr[z ? 1 : 0].h.getAdapter();
        lg9 lg9Var = this.f0;
        b16 b16Var = this.e0;
        if (adapter == lg9Var) {
            b16Var.h(null);
        }
        boolean z8 = this.Y0;
        eva evaVar = this.I;
        hra hraVar = this.G1;
        a aVar = this.H;
        csa csaVar = this.Q;
        t7 t7Var2 = this.q0;
        int i6 = 100;
        if (z8 && this.X0) {
            nra nraVar = nraVarArr[z ? 1 : 0];
            if (nraVar.f == null) {
                nraVar.f = new zg9();
            }
            nra nraVar2 = nraVarArr[z ? 1 : 0];
            zg9 zg9Var5 = nraVar2.f;
            fsa fsaVar = this.V;
            lra lraVar = this.m0;
            ora oraVar = this.k0;
            ora oraVar2 = this.l0;
            ora oraVar3 = this.j0;
            if (z) {
                int i7 = nraVar2.F;
                if (i7 != 0) {
                    zg9Var4 = zg9Var5;
                    if (i7 != 2 && i7 != 5 && i7 != 6 && (i7 != 7 || hraVar.Y())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i8 = nraVarArr[z ? 1 : 0].F;
                        if (i8 == 1) {
                            if (oraVar3 != null) {
                                oraVar3.G(obj, false);
                                if (adapter != oraVar3) {
                                    h1(adapter);
                                    nraVarArr[z ? 1 : 0].h.setAdapter(oraVar3);
                                }
                            }
                        } else if (i8 == 3) {
                            if (oraVar2 != null) {
                                oraVar2.G(obj, false);
                                if (adapter != oraVar2) {
                                    h1(adapter);
                                    nraVarArr[z ? 1 : 0].h.setAdapter(oraVar2);
                                }
                            }
                        } else if (i8 == 4) {
                            if (oraVar != null) {
                                oraVar.G(obj, false);
                                if (adapter != oraVar) {
                                    h1(adapter);
                                    nraVarArr[z ? 1 : 0].h.setAdapter(oraVar);
                                }
                            }
                        } else if (i8 == 7) {
                            if (lraVar != null) {
                                lraVar.F(obj, false);
                                if (adapter != lraVar) {
                                    h1(adapter);
                                    nraVarArr[z ? 1 : 0].h.setAdapter(lraVar);
                                }
                            }
                        } else if (i8 == 11) {
                            if (fsaVar != null) {
                                fsaVar.E(this.Z0, obj);
                                if (adapter != fsaVar) {
                                    h1(adapter);
                                    nraVarArr[z ? 1 : 0].h.setAdapter(fsaVar);
                                }
                            }
                        } else if (i8 == 15 && csaVar != null && adapter != csaVar) {
                            h1(adapter);
                            wpa wpaVar = nraVarArr[z ? 1 : 0].h;
                            csaVar.r = wpaVar;
                            wpaVar.setAdapter(csaVar);
                        }
                    }
                }
                this.Y0 = false;
                lqa lqaVar = this.M0;
                if (lqaVar != null) {
                    lqaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            zg9Var4 = zg9Var5;
            if (nraVar2.h != null) {
                int i9 = nraVar2.F;
                if (i9 == 1) {
                    if (adapter != oraVar3) {
                        h1(adapter);
                        nraVarArr[z ? 1 : 0].h.setAdapter(oraVar3);
                    }
                    oraVar3.f();
                } else if (i9 == 3) {
                    if (adapter != oraVar2) {
                        h1(adapter);
                        nraVarArr[z ? 1 : 0].h.setAdapter(oraVar2);
                    }
                    oraVar2.f();
                } else if (i9 == 4) {
                    if (adapter != oraVar) {
                        h1(adapter);
                        nraVarArr[z ? 1 : 0].h.setAdapter(oraVar);
                    }
                    oraVar.f();
                } else if (i9 == 7) {
                    if (adapter != lraVar) {
                        h1(adapter);
                        nraVarArr[z ? 1 : 0].h.setAdapter(lraVar);
                    }
                    lraVar.f();
                } else if (i9 == 11) {
                    if (adapter != fsaVar) {
                        h1(adapter);
                        nraVarArr[z ? 1 : 0].h.setAdapter(fsaVar);
                    }
                    fsaVar.f();
                }
            }
            nraVarArr2 = nraVarArr;
            t7Var = t7Var2;
            zg9Var3 = zg9Var4;
            b = 4;
            z5 = false;
            z6 = false;
            i2 = 8;
        } else {
            nra nraVar3 = nraVarArr[z ? 1 : 0];
            if (nraVar3.e == null) {
                nraVar3.e = new zg9();
            }
            nra nraVar4 = nraVarArr[z ? 1 : 0];
            zg9 zg9Var6 = nraVar4.e;
            nraVar4.h.setPinnedHeaderShadowDrawable(null);
            int i10 = nraVarArr[z ? 1 : 0].F;
            if (i10 == 8 || x0(i10)) {
                layoutParams.topMargin = bm.M(M0());
            }
            wpa wpaVar2 = nraVarArr[z ? 1 : 0].h;
            int paddingLeft = wpaVar2.getPaddingLeft();
            nra nraVar5 = nraVarArr[z ? 1 : 0];
            nraVarArr2 = nraVarArr;
            wpa wpaVar3 = nraVar5.h;
            int V = V(nraVar5.F);
            wpaVar3.i3 = V;
            int paddingRight = nraVarArr2[z ? 1 : 0].h.getPaddingRight();
            wpa wpaVar4 = nraVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            wpaVar4.j3 = U;
            wpaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i11 = nraVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            lg9 lg9Var2 = this.N;
            gra graVar = this.S;
            esa esaVar = this.U;
            View view = this.a0;
            zqa zqaVar = this.W;
            t7Var = t7Var2;
            isa[] isaVarArr = this.w1;
            if (i11 == 0) {
                lg9 lg9Var3 = this.K;
                if (adapter != lg9Var3) {
                    h1(adapter);
                    nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var3);
                }
                int i12 = -bm.M(1.0f);
                layoutParams.rightMargin = i12;
                layoutParams.leftMargin = i12;
                isa isaVar = isaVarArr[0];
                boolean z9 = isaVar.h && !isaVar.e.isEmpty();
                i6 = iArr[0];
                nraVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                zg9Var = isaVarArr[0].x;
                z5 = z9;
                z3 = false;
            } else {
                if (i11 == 1) {
                    isa isaVar2 = isaVarArr[1];
                    z4 = isaVar2.h && !isaVar2.e.isEmpty();
                    if (adapter != lg9Var2) {
                        h1(adapter);
                        nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var2);
                    }
                } else if (i11 == 2) {
                    isa isaVar3 = isaVarArr[2];
                    z4 = isaVar3.h && !isaVar3.e.isEmpty();
                    lg9 lg9Var4 = this.O;
                    if (adapter != lg9Var4) {
                        h1(adapter);
                        nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var4);
                    }
                } else {
                    if (i11 == 3) {
                        lg9 lg9Var5 = this.M;
                        if (adapter != lg9Var5) {
                            h1(adapter);
                            nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var5);
                        }
                    } else if (i11 == 4) {
                        isa isaVar4 = isaVarArr[4];
                        z4 = isaVar4.h && !isaVar4.e.isEmpty();
                        lg9 lg9Var6 = this.P;
                        if (adapter != lg9Var6) {
                            h1(adapter);
                            nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var6);
                        }
                    } else {
                        if (i11 == 5) {
                            lg9 lg9Var7 = this.R;
                            if (adapter != lg9Var7) {
                                h1(adapter);
                                nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var7);
                            }
                        } else if (i11 == 15) {
                            if (adapter != csaVar) {
                                h1(adapter);
                                wpa wpaVar5 = nraVarArr2[z ? 1 : 0].h;
                                csaVar.r = wpaVar5;
                                wpaVar5.setAdapter(csaVar);
                            }
                        } else if (i11 == 6) {
                            if (adapter != graVar) {
                                h1(adapter);
                                nraVarArr2[z ? 1 : 0].h.setAdapter(graVar);
                            }
                        } else if (i11 == 7) {
                            lg9 lg9Var8 = this.d0;
                            if (adapter != lg9Var8) {
                                h1(adapter);
                                nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var8);
                            }
                        } else if (m0(i11)) {
                            lg9 A1 = A1(nraVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                nraVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                nraVarArr2[z ? 1 : 0].h.getClass();
                            }
                            nra nraVar6 = nraVarArr2[z ? 1 : 0];
                            if (nraVar6.F != 9) {
                                b16Var.h(nraVar6.h);
                            }
                            i6 = iArr[1];
                        } else {
                            int i13 = nraVarArr2[z ? 1 : 0].F;
                            if (i13 == 10) {
                                lg9 lg9Var9 = this.T;
                                if (adapter != lg9Var9) {
                                    h1(adapter);
                                    nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var9);
                                }
                            } else if (i13 == 11) {
                                if (adapter != esaVar) {
                                    h1(adapter);
                                    nraVarArr2[z ? 1 : 0].h.setAdapter(esaVar);
                                    b16 b16Var2 = esaVar.w;
                                    wpa wpaVar6 = nraVarArr2[z ? 1 : 0].h;
                                    esaVar.s = wpaVar6;
                                    b16Var2.h(wpaVar6);
                                }
                                zg9Var = esaVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i13 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    nraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (zqaVar.getParent() != nraVarArr2[z ? 1 : 0]) {
                                    bm.E2(zqaVar);
                                    nraVarArr2[z ? 1 : 0].addView(zqaVar, l3f.d(-1, -1.0f, uv7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(bm.M(56.0f) + this.i2, zqaVar);
                                }
                            } else if (i13 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    nraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != nraVarArr2[z ? 1 : 0]) {
                                    bm.E2(view);
                                    nraVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i13 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    nraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (opaVar != null && opaVar.getParent() != nraVarArr2[z ? 1 : 0]) {
                                    bm.E2(opaVar);
                                    nraVarArr2[z ? 1 : 0].addView(opaVar);
                                    nraVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        zg9Var = zg9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    zg9Var = zg9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                zg9Var = zg9Var6;
                z3 = true;
            }
            N1(nraVarArr2[z ? 1 : 0]);
            if (z3) {
                nraVarArr2[z ? 1 : 0].h.setSections(false);
                zg9Var2 = zg9Var;
            } else {
                wpa wpaVar7 = nraVarArr2[z ? 1 : 0].h;
                wpaVar7.getClass();
                zg9Var2 = zg9Var;
                izb.l(wpaVar7, 20, gyb.c6, wpaVar7.o2);
                wpaVar7.U2 = false;
                wpaVar7.I2 = null;
                wpaVar7.J2 = null;
                wpaVar7.M2 = 0.0f;
                wpaVar7.N2 = null;
                wpaVar7.O2 = null;
                wpaVar7.K2 = null;
                sf9 sf9Var = wpaVar7.H2;
                if (sf9Var != null) {
                    wpaVar7.u0(sf9Var);
                    wpaVar7.H2 = null;
                }
                jl0 jl0Var = wpaVar7.S2;
                if (jl0Var != null) {
                    wpaVar7.u0(jl0Var);
                    wpaVar7.S2 = null;
                }
            }
            M1(nraVarArr2[z ? 1 : 0]);
            nra nraVar7 = nraVarArr2[z ? 1 : 0];
            int i14 = nraVar7.F;
            wpa wpaVar8 = nraVar7.h;
            if (i14 == 11) {
                wpaVar8.setItemAnimator(nraVar7.d);
            } else {
                wpaVar8.setItemAnimator(null);
                if (esaVar != null && nraVarArr2[z ? 1 : 0].h == esaVar.s) {
                    b16 b16Var3 = esaVar.w;
                    esaVar.s = null;
                    b16Var3.h(null);
                }
            }
            if (zqaVar != null && nraVarArr2[z ? 1 : 0].F != 12 && zqaVar.getParent() == nraVarArr2[z ? 1 : 0]) {
                zqaVar.a.onRemoveFromParent();
                nraVarArr2[z ? 1 : 0].removeView(zqaVar);
            }
            if (view != null && nraVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                nra nraVar8 = nraVarArr2[z ? 1 : 0];
                if (parent == nraVar8) {
                    nraVar8.removeView(view);
                }
            }
            if (opaVar != null && nraVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = opaVar.getParent();
                nra nraVar9 = nraVarArr2[z ? 1 : 0];
                if (parent2 == nraVar9) {
                    nraVar9.removeView(opaVar);
                }
            }
            int i15 = nraVarArr2[z ? 1 : 0].F;
            if (i15 != 0 && i15 != 11 && !m0(i15) && (i3 = nraVarArr2[z ? 1 : 0].F) != 2 && i3 != 5 && i3 != 6 && ((i3 != 7 || hraVar.Y()) && (i4 = nraVarArr2[z ? 1 : 0].F) != 10 && i4 != 13 && i4 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (!(evaVar != null ? evaVar.N : aVar.o0)) {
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
            int i16 = nraVarArr2[z ? 1 : 0].F;
            if (i16 == 6) {
                if (!graVar.e && !graVar.h && graVar.d.isEmpty()) {
                    graVar.E(0L);
                }
            } else if (i16 != 7) {
                if (m0(i16)) {
                    qsa A12 = A1(nraVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        xfb xfbVar = A12.s;
                        A12.Q();
                        nraVarArr2[z ? 1 : 0].w.e(xfbVar != null && (xfbVar.k() || (f0() && xfbVar.g() > 0)), z);
                        z5 = (xfbVar == null || xfbVar.g() <= 0 || u0()) ? false : true;
                    }
                } else {
                    int i17 = nraVarArr2[z ? 1 : 0].F;
                    if (i17 != 10 && i17 != 11 && i17 != 12 && i17 != 13 && i17 != 14) {
                        if (i17 == 15) {
                            i17 = 8;
                        }
                        isa isaVar5 = isaVarArr[i17];
                        if (!isaVar5.g && !isaVar5.i[0] && isaVar5.a.isEmpty()) {
                            isaVarArr[i17].g = true;
                            lg9Var2.f();
                            if (i17 == 0) {
                                byte b2 = isaVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar.getClassGuid(), isaVarArr[i].p, null, null);
                            }
                            i = i17;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar2.getClassGuid(), isaVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i18 = nraVarArr2[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                b = 4;
                nra nraVar10 = nraVarArr2[z ? 1 : 0];
                iqa iqaVar = nraVar10.w;
                boolean x0 = x0(nraVar10.F);
                int x1 = x1(nraVarArr2[z ? 1 : 0].F);
                mf0 mf0Var = iqaVar.b;
                o61 o61Var = iqaVar.f;
                mf0Var.setVisibility((x0 || v0() || o0()) ? 8 : 0);
                if (x0) {
                    o61Var.setVisibility(0);
                    o61Var.h(ki6.M0(2131744365, null), false);
                    i2 = 8;
                } else if (v0()) {
                    i2 = 8;
                    o61Var.setVisibility(8);
                } else {
                    i2 = 8;
                    iqaVar.setStickerType(11);
                    o61Var.setVisibility(!u0() ? 0 : 8);
                    o61Var.h(g(), false);
                }
                nza nzaVar = iqaVar.d;
                if (x0) {
                    nzaVar.setText(ki6.M0(2131744343, null));
                    iqaVar.e.setText(ki6.M0(2131744344, null));
                } else {
                    nzaVar.setText(ki6.M0(!u0() ? w0() ? 2131747822 : 2131747793 : 2131747850, null));
                    iqaVar.e.setText(w0() ? ki6.M0(2131747794, null) : "");
                }
                o61Var.setOnClickListener(new t29(this, x0, x1, (byte) 1));
            } else {
                nra nraVar11 = nraVarArr2[z ? 1 : 0];
                if (nraVar11.F == 9) {
                    if (v0()) {
                        nraVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        nraVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        nraVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        nraVarArr2[z ? 1 : 0].w.setStickerType(11);
                        nraVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        nraVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    nraVarArr2[z ? 1 : 0].w.d.setText(ki6.M0(2131747892, null));
                    nraVarArr2[z ? 1 : 0].w.e.setText(w0() ? ki6.M0(2131747893, null) : "");
                    b = 4;
                    nraVarArr2[z ? 1 : 0].w.f.setOnClickListener(new soa(this, b));
                    i2 = 8;
                } else {
                    b = 4;
                    nraVar11.w.b.setVisibility(0);
                    nraVarArr2[z ? 1 : 0].w.setStickerType(1);
                    nraVarArr2[z ? 1 : 0].w.d.setText(ki6.M0(2131747813, null));
                    nraVarArr2[z ? 1 : 0].w.e.setText(ki6.M0(2131745447, null));
                    i2 = 8;
                    nraVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z6 = false;
            nraVarArr2[z ? 1 : 0].h.setVisibility(0);
            zg9Var3 = zg9Var2;
        }
        int i19 = i6;
        nra nraVar12 = nraVarArr2[z ? 1 : 0];
        nraVar12.b = z5;
        I1(nraVar12, z6);
        nraVarArr2[z ? 1 : 0].x.x1(i19);
        nraVarArr2[z ? 1 : 0].h.d0();
        if (zg9Var3 != null) {
            nraVarArr2[z ? 1 : 0].h.setRecycledViewPool(zg9Var3);
            nraVarArr2[z ? 1 : 0].n.setRecycledViewPool(zg9Var3);
        }
        if (this.A0 == 2) {
            if (evaVar != null ? evaVar.N : aVar.o0) {
                this.C0 = true;
                if (evaVar != null) {
                    evaVar.x(true);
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
        npa npaVar = this.a0;
        if (npaVar != null) {
            npaVar.h();
            npaVar.j();
        }
        p1(false);
        O1(z);
        esa esaVar = this.U;
        if (esaVar != null) {
            esaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        ly8 ly8Var = new ly8((Object) this, i, (Object) storyItem, (byte) 11);
        egb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        m41.b0(this.y1).K(R.raw.chats_archived, bm.V2(ki6.G(1, "StoryRemovedFromAlbumTitle", str)), ki6.M0(2131743443, null), ly8Var).j();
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
        eva evaVar = this.I;
        if (evaVar != null) {
            t7Var = evaVar.A().a(i, i2);
        } else {
            int i3 = gyb.t8;
            int e0 = e0(i3);
            int i4 = gyb.s8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
            this.Q0.add(t7Var2);
            jb9 iconView = t7Var2.getIconView();
            cyb cybVar = this.I1;
            if (iconView != null) {
                izb.s(t7Var2.getIconView(), i4, cybVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                ezb M = izb.M(i3);
                t7Var2.setBackground(background);
                izb.j(t7Var2, background, null, M, cybVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final /* synthetic */ void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        m41.b0(this.y1).G(R.raw.chats_archived, 5000, ki6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(gyb.s8);
                int e02 = e0(gyb.t8);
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
                            gyb.F1(t7Var.getBackground(), e02, true);
                        }
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    public final /* synthetic */ void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new roa(this, (byte) 14));
            return;
        }
        yqa yqaVar = this.K;
        if (yqaVar != null) {
            yqaVar.f();
        }
        gsa gsaVar = this.N;
        if (gsaVar != null) {
            gsaVar.f();
        }
        gsa gsaVar2 = this.O;
        if (gsaVar2 != null) {
            gsaVar2.f();
        }
        hsa hsaVar = this.M;
        if (hsaVar != null) {
            hsaVar.X(false);
        }
        gsa gsaVar3 = this.P;
        if (gsaVar3 != null) {
            gsaVar3.f();
        }
        csa csaVar = this.Q;
        if (csaVar != null) {
            csaVar.f();
        }
        ira iraVar = this.R;
        if (iraVar != null) {
            iraVar.f();
        }
        bra braVar = this.f0;
        if (braVar != null) {
            braVar.f();
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            ((ssa) it.next()).c.f();
        }
    }

    public boolean I() {
        return this instanceof dl5;
    }

    public final void I0(int i, long j) {
        tfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        yfb yfbVar = (yfb) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = oj7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = yfbVar.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(nra nraVar, boolean z) {
        boolean z3 = nraVar.b && this.d;
        nf9 fastScroll = nraVar.h.getFastScroll();
        ObjectAnimator objectAnimator = nraVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            nraVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<nf9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new gj4(fastScroll));
                nraVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<nf9, Float>) property, fastScroll.getAlpha(), 1.0f);
            nraVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final void J() {
        opa opaVar = this.b0;
        if (opaVar != null && opaVar.h()) {
            i39 currentPage = opaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            opaVar.m(false, false);
        }
        spa spaVar = this.c0;
        if (spaVar == null || !spaVar.f) {
            return;
        }
        v1(false);
    }

    public final void J0(int i, String str, long j) {
        tfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((yfb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = oj7.s1(i2).j1(A.b);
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
                int i = gyb.t8;
                zv9 c0 = gyb.c0(e0(i), 5, -1);
                ezb M = izb.M(i);
                t7Var.setBackground(c0);
                izb.j(t7Var, c0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        nra[] nraVarArr = this.n0;
        motionEvent.offsetLocation(x - nraVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - nraVarArr[0].getY()) - nraVarArr[0].h.getFastScroll().getY());
        return nraVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        if (j != 0 || u0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = y2[i];
            isa[] isaVarArr = this.w1;
            if (isaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (si3.B(j2)) {
                return;
            }
            isaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = isaVarArr[i2].q;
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
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new cu6(this, isaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void K1() {
        opa opaVar = this.b0;
        if (opaVar != null) {
            int M = bm.M(48.0f) + this.i2;
            rm3 rm3Var = this.S0;
            opaVar.setPaddingTop(M + (rm3Var != null ? (int) rm3Var.c(bm.M(7.0f)) : 0));
        }
    }

    public final boolean L(int i) {
        isa[] isaVarArr = this.x1.n;
        if (isaVarArr == null) {
            return false;
        }
        isa[] isaVarArr2 = this.w1;
        if (i == 0) {
            isa isaVar = isaVarArr2[i];
            if (!isaVar.h) {
                int[] iArr = isaVar.f;
                int[] iArr2 = isaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = isaVarArr2[i].f;
            int[] iArr4 = isaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        isaVarArr2[i].a.addAll(isaVarArr[i].a);
        isaVarArr2[i].c.addAll(isaVarArr[i].c);
        for (Map.Entry entry : isaVarArr[i].d.entrySet()) {
            isaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            isaVarArr2[i].b[i2] = isaVarArr[i].b[i2].clone();
            isa isaVar2 = isaVarArr2[i];
            int[] iArr5 = isaVar2.j;
            isa isaVar3 = isaVarArr[i];
            iArr5[i2] = isaVar3.j[i2];
            isaVar2.i[i2] = isaVar3.i[i2];
        }
        isaVarArr2[i].e.addAll(isaVarArr[i].e);
        return !isaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        isa[] isaVarArr = this.w1;
        if (i == 0) {
            byte b = isaVarArr[0].q;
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
        isaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, isaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), isaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        opa opaVar;
        spa spaVar;
        C(true, true);
        jb9 jb9Var = this.v0;
        if (jb9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((opaVar = this.b0) == null || !opaVar.h()) && ((spaVar = this.c0) == null || !spaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        jb9Var.setAlpha(f);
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
    public final boolean M(int i, rra rraVar) {
        final ?? r14;
        rra rraVar2;
        rra rraVar3;
        xfb xfbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        npa npaVar;
        ?? r13;
        String str;
        c8 c8Var;
        boolean z;
        rra rraVar4;
        c8 c8Var2;
        c8 c8Var3;
        ssa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        oj7 s1 = oj7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b = 3;
        byte b2 = 2;
        byte b3 = 0;
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i2 = z1.b;
            rraVar.e2(R.drawable.menu_add_stories, new woa(this, i2, b3), ki6.M0(2131744358, null), false, true);
            h(rraVar, eVar, this.m1, i2);
            rraVar.e2(R.drawable.tabs_reorder, new woa(this, i2, b2), ki6.M0(2131744350, null), false, true);
            rraVar.e2(R.drawable.msg_delete, new woa(this, i2, b), ki6.M0(2131744356, null), true, true);
            rraVar.w0();
            i(rraVar);
            return true;
        }
        byte b4 = 13;
        byte b5 = 5;
        byte b6 = 8;
        if (i == 14) {
            opa opaVar = this.b0;
            if (opaVar != null) {
                i39 currentPage = opaVar.getCurrentPage();
                x6b x6bVar = currentPage == null ? null : currentPage.e;
                if (x6bVar != null) {
                    long j2 = opaVar.c;
                    int i3 = opaVar.b;
                    boolean w = j2 == ilc.h(i3).e() ? true : j2 >= 0 ? false : bf2.w(5, oj7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (x6bVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = rraVar.e2(R.drawable.menu_sort_value, new wy9((Object) x6bVar, (Object) runnableArr, (byte) 28), ki6.M0(2131750146, null), false, false);
                        z = true;
                    }
                    if (opaVar.b()) {
                        rraVar.e2(R.drawable.menu_folder_add, new roa(this, (byte) 12), ki6.M0(2131750047, str), false, true);
                        z = true;
                    }
                    if (opaVar.e.h()) {
                        if (!x6bVar.i().isEmpty() || currentPage.d) {
                            rraVar.e2(R.drawable.tabs_reorder, new roa(this, b4), ki6.M0(2131749981, str), false, true);
                            rraVar4 = rraVar;
                        } else {
                            rraVar4 = rraVar;
                        }
                        z = true;
                    } else {
                        rraVar4 = rraVar;
                    }
                    if (z) {
                        rraVar4.w0();
                    }
                    c8 B0 = rraVar4.B0(ki6.M0(2131750144, str));
                    c8 B02 = rraVar4.B0(ki6.M0(2131750148, str));
                    c8 B03 = rraVar4.B0(ki6.M0(2131750143, str));
                    c8 B04 = rraVar4.B0(ki6.M0(2131750145, str));
                    if (w) {
                        rraVar4.w0();
                        c8 B05 = rraVar4.B0(ki6.M0(2131750150, str));
                        c8Var3 = rraVar4.B0(ki6.M0(2131750149, str));
                        c8Var2 = B05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    x6b x6bVar2 = x6bVar;
                    gba gbaVar = new gba(c8Var, x6bVar2, B0, B02, B03, B04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = gbaVar;
                    gbaVar.run();
                    m39.l(B0, x6bVar2, runnableArr[0], 1);
                    m39.l(B02, x6bVar2, runnableArr[0], 2);
                    m39.l(B03, x6bVar2, runnableArr[0], 4);
                    m39.l(B04, x6bVar2, runnableArr[0], 8);
                    if (w) {
                        m39.l(c8Var4, x6bVar2, runnableArr[0], 256);
                        m39.l(c8Var5, x6bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (npaVar = this.a0) == null) {
            byte b7 = 11;
            if (i == 11) {
                rraVar.e2(R.drawable.msg_discussion, new roa(this, (byte) 9), ki6.M0(2131745504, null), false, true);
                rraVar.w0();
                rraVar.e2(R.drawable.msg_home, new roa(this, (byte) 10), ki6.M0(2131754383, null), false, true);
                rraVar.e2(R.drawable.msg_delete, new roa(this, b7), ki6.M0(2131751549, null), false, true);
                return true;
            }
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                rraVar2 = rraVar;
                rraVar2.e2(R.drawable.menu_album_add, new roa(this, (byte) 3), ki6.M0(2131744367, null), false, true);
                rraVar2.w0();
            } else {
                rraVar2 = rraVar;
                r14 = 1;
            }
            i(rraVar2);
            if (si3.B(j)) {
                return r14;
            }
            if (X1 != null && X1.bot) {
                return r14;
            }
            rraVar2.e2(R.drawable.msg_calendar2, new woa(this, i, r14), ki6.M0(2131752617, null), false, true);
            if (this.g1 == null || w0() || (M0 = oj7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                rraVar3 = rraVar;
            } else {
                rraVar3 = rraVar;
                rraVar3.e2(R.drawable.msg_archive, new roa(this, (byte) 4), ki6.M0(2131747452, null), false, true);
            }
            isa[] isaVarArr = this.w1;
            if (!m0) {
                isa isaVar = isaVarArr[0];
                if (!isaVar.w || !isaVar.v) {
                    boolean[] zArr = isaVar.i;
                    if (zArr[0] && zArr[r14] && isaVar.l) {
                        return r14;
                    }
                }
            }
            rraVar3.w0();
            final c8 B06 = rraVar3.B0(ki6.M0(2131748371, null));
            final c8 B07 = rraVar3.B0(ki6.M0(2131748370, null));
            if (!m0) {
                final byte b8 = 0;
                byte b9 = isaVarArr[0].q;
                B06.setChecked((b9 == 0 || b9 == r14) ? r14 : false);
                byte b10 = isaVarArr[0].q;
                B07.setChecked((b10 == 0 || b10 == 2) ? r14 : false);
                B06.setOnClickListener(new View.OnClickListener(this) { // from class: yoa
                    public final /* synthetic */ tsa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b8;
                        final c8 c8Var6 = B07;
                        final c8 c8Var7 = B06;
                        final tsa tsaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                tsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: bpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b13 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        tsa tsaVar2 = tsaVar;
                                        switch (b13) {
                                            case 0:
                                                tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                tsaVar2.y();
                                                break;
                                            default:
                                                tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                tsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                tsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: bpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        tsa tsaVar2 = tsaVar;
                                        switch (b132) {
                                            case 0:
                                                tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                tsaVar2.y();
                                                break;
                                            default:
                                                tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                tsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                B07.setOnClickListener(new View.OnClickListener(this) { // from class: yoa
                    public final /* synthetic */ tsa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = r14;
                        final c8 c8Var6 = B06;
                        final c8 c8Var7 = B07;
                        final tsa tsaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                tsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: bpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        tsa tsaVar2 = tsaVar;
                                        switch (b132) {
                                            case 0:
                                                tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                tsaVar2.y();
                                                break;
                                            default:
                                                tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                tsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                tsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: bpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        tsa tsaVar2 = tsaVar;
                                        switch (b132) {
                                            case 0:
                                                tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                tsaVar2.y();
                                                break;
                                            default:
                                                tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                tsaVar2.y();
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
            final qsa A1 = A1(i);
            if (A1 != null && (xfbVar = A1.s) != null) {
                B06.setChecked(xfbVar.n);
                B07.setChecked(A1.s.o);
            }
            final byte b11 = 0;
            B06.setOnClickListener(new View.OnClickListener(this) { // from class: xoa
                public final /* synthetic */ tsa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b12 = b11;
                    final qsa qsaVar = A1;
                    final c8 c8Var6 = B07;
                    final c8 c8Var7 = B06;
                    tsa tsaVar = this.b;
                    switch (b12) {
                        case 0:
                            final byte b13 = 0;
                            tsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: zoa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    xfb xfbVar2;
                                    xfb xfbVar3;
                                    byte b14 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    qsa qsaVar2 = qsaVar;
                                    switch (b14) {
                                        case 0:
                                            if (qsaVar2 != null && (xfbVar2 = qsaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                xfbVar2.n = z3;
                                                xfbVar2.o = z4;
                                                xfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (qsaVar2 != null && (xfbVar3 = qsaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                xfbVar3.n = z5;
                                                xfbVar3.o = z6;
                                                xfbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            tsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: zoa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    xfb xfbVar2;
                                    xfb xfbVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    qsa qsaVar2 = qsaVar;
                                    switch (b142) {
                                        case 0:
                                            if (qsaVar2 != null && (xfbVar2 = qsaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                xfbVar2.n = z3;
                                                xfbVar2.o = z4;
                                                xfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (qsaVar2 != null && (xfbVar3 = qsaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                xfbVar3.n = z5;
                                                xfbVar3.o = z6;
                                                xfbVar3.d(true);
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
            B07.setOnClickListener(new View.OnClickListener(this) { // from class: xoa
                public final /* synthetic */ tsa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b122 = b12;
                    final qsa qsaVar = A1;
                    final c8 c8Var6 = B06;
                    final c8 c8Var7 = B07;
                    tsa tsaVar = this.b;
                    switch (b122) {
                        case 0:
                            final byte b13 = 0;
                            tsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: zoa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    xfb xfbVar2;
                                    xfb xfbVar3;
                                    byte b142 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    qsa qsaVar2 = qsaVar;
                                    switch (b142) {
                                        case 0:
                                            if (qsaVar2 != null && (xfbVar2 = qsaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                xfbVar2.n = z3;
                                                xfbVar2.o = z4;
                                                xfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (qsaVar2 != null && (xfbVar3 = qsaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                xfbVar3.n = z5;
                                                xfbVar3.o = z6;
                                                xfbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            tsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: zoa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    xfb xfbVar2;
                                    xfb xfbVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    qsa qsaVar2 = qsaVar;
                                    switch (b142) {
                                        case 0:
                                            if (qsaVar2 != null && (xfbVar2 = qsaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                xfbVar2.n = z3;
                                                xfbVar2.o = z4;
                                                xfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (qsaVar2 != null && (xfbVar3 = qsaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                xfbVar3.n = z5;
                                                xfbVar3.o = z6;
                                                xfbVar3.d(true);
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
        int itemsCount = npaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().n4.B2.f()) {
            String M02 = ki6.M0(2131746359, null);
            roa roaVar = new roa(this, b5);
            r13 = 0;
            rraVar.e2(R.drawable.msg_addbot, roaVar, M02, false, true);
        } else {
            r13 = 0;
        }
        if (itemsCount > 1 && !npaVar.d()) {
            rraVar.e2(R.drawable.tabs_reorder, new roa(this, (byte) 6), ki6.M0(2131746332, r13), false, true);
        }
        if (itemsCount > 0) {
            rraVar.e2(R.drawable.msg_select, new roa(this, (byte) 7), ki6.M0(npaVar.d() ? 2131746330 : 2131746331, r13), false, true);
        }
        if (!TextUtils.isEmpty(npaVar.getCurrentLang())) {
            rraVar.e2(R.drawable.msg_delete, new roa(this, b6), ki6.a0(r13, r13, 2131746333, bec.F0(npaVar.getCurrentLang(), r13, r13, false)), true, true);
            return true;
        }
        return true;
    }

    public int M0() {
        return 0;
    }

    public final void M1(nra nraVar) {
        boolean g1 = nraVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                nraVar.h.setSectionsDrawBackground(false);
                wpa wpaVar = nraVar.h;
                wpaVar.setSectionsBackgroundDrawer(new a1a(this, wpaVar, (byte) 6));
            }
            nraVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                nraVar.h.setSectionsDrawBackground(this.h2);
            }
            nraVar.setDrawPageBackground((!this.h2 || g1 || nraVar.F == 15) ? false : true);
        }
        if (nraVar.F != 15) {
            nraVar.setClipToOutline(false);
            nraVar.setBackground(null);
            nraVar.setWallpaper(null);
            return;
        }
        Drawable drawable = nraVar.P;
        if (drawable == null) {
            drawable = nraVar.getBackground();
        }
        Drawable d = mv8.d(drawable, this.y1.getCurrentAccount(), this.m1, gyb.I.o());
        if (this.h2) {
            nraVar.setBackground(null);
            nraVar.setClipToOutline(false);
            nraVar.setWallpaper(d);
        } else {
            nraVar.setWallpaper(null);
            nraVar.setBackground(d);
            nraVar.setOutlineProvider(new sj((byte) 17));
            nraVar.setClipToOutline(true);
        }
    }

    public final void N(int i, gg9 gg9Var, boolean z) {
        tra traVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((qb6) gg9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    traVar = null;
                    break;
                } else {
                    if (K0 <= ((tra) arrayList.get(i2)).b) {
                        traVar = (tra) arrayList.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (traVar == null) {
                traVar = (tra) o40.h(1, arrayList);
            }
            if (traVar != null) {
                z0(i, traVar.d, traVar.b + 1, z);
            }
        }
    }

    public final void N1(nra nraVar) {
        int i = nraVar.F;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = l3f.d(-1, -1.0f, uv7.D1, f, f2, f3, f3);
        d.topMargin = Z(nraVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = nraVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        nraVar.s.setLayoutParams(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        nra[] nraVarArr;
        nra nraVar;
        int i;
        lg9 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                nraVarArr = this.n0;
                if (i2 >= nraVarArr.length) {
                    nraVar = null;
                    break;
                }
                nraVar = nraVarArr[i2];
                if (nraVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (nraVar != null) {
                boolean m0 = m0(nraVar.F);
                float f = this.q1;
                isa[] isaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            isaVarArr[0].g(false);
                        }
                        nraVar.n.setVisibility(8);
                        nraVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new nqa(this, nraVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new nr1(this, z, m0 ? 1 : 0, nraVar));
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
                    joa.A(i3);
                } else if (Y(nraVar.F) >= 5) {
                    joa.E(this.t1);
                }
                for (int i4 = 0; i4 < nraVarArr.length; i4++) {
                    nra nraVar2 = nraVarArr[i4];
                    if (nraVar2 != null && nraVar2.h != null && (((i = nraVar2.F) == 0 || m0(i)) && (adapter = nraVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            isaVarArr[0].g(false);
                        }
                        nraVarArr[i4].n.setVisibility(8);
                        nraVarArr[i4].x.x1(iArr[m0 ? 1 : 0]);
                        nraVarArr[i4].h.d0();
                        nraVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            bm.Y3(nraVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (int i5 = 0; i5 < nraVarArr.length; i5++) {
                    nra nraVar3 = nraVarArr[i5];
                    if (nraVar3.F == this.s1) {
                        View m = nraVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        nra nraVar4 = nraVarArr[i5];
                        nraVar4.x.g1(this.s, (-nraVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            nra[] nraVarArr = this.n0;
            if (i >= nraVarArr.length) {
                return;
            }
            int childCount = nraVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = nraVarArr[i].h.getChildAt(i2);
                if (childAt instanceof loa) {
                    ((loa) childAt).b(false, z);
                } else if (childAt instanceof wsa) {
                    ((wsa) childAt).i(false, z);
                } else if (childAt instanceof ooa) {
                    ((ooa) childAt).f(false, z);
                } else if (childAt instanceof hoa) {
                    ((hoa) childAt).e(false, z);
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
        xfb xfbVar;
        xfb xfbVar2;
        this.K1.a();
        bra braVar = this.f0;
        if (braVar != null && (xfbVar2 = braVar.s) != null && xfbVar2 != null) {
            xfbVar2.z(braVar.w);
        }
        mpa mpaVar = this.h0;
        if (mpaVar != null && (xfbVar = mpaVar.s) != null && xfbVar != null) {
            xfbVar.z(mpaVar.w);
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            rsa rsaVar = ((ssa) it.next()).c;
            xfb xfbVar3 = rsaVar.s;
            if (xfbVar3 != null && xfbVar3 != null) {
                xfbVar3.z(rsaVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        nra[] nraVarArr = this.n0;
        nra nraVar = nraVarArr[1];
        float f2 = 0.0f;
        if (nraVar != null && nraVar.F == 11) {
            f2 = 0.0f + f;
        }
        nra nraVar2 = nraVarArr[0];
        if (nraVar2 != null && nraVar2.F == 11) {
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
        npa npaVar;
        if (!o0()) {
            return ki6.M0(2131752992, null);
        }
        if (z && (npaVar = this.a0) != null) {
            return npaVar.getBotPreviewsSubtitle();
        }
        bra braVar = this.f0;
        if (braVar == null || braVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < braVar.s.i.size(); i3++) {
                db7 db7Var = (db7) braVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = db7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (db7.M4(messageMedia.document)) {
                        i2++;
                    } else if (db7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return ki6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(ki6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ki6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, db7 db7Var, int i2) {
        String str;
        if (db7Var == null || this.r1) {
            return;
        }
        spa spaVar = this.c0;
        if (spaVar == null || !spaVar.f) {
            int i3 = 0;
            i3 = 0;
            if (this.F1) {
                int i4 = 8;
                if (i2 == 8 && !q()) {
                    return;
                }
                char c = db7.B0(db7Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0) {
                    sparseArrayArr[c].remove(db7Var.f1());
                    if (!db7Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(db7Var.f1(), db7Var);
                    if (!db7Var.s(null, false)) {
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
                if (view instanceof loa) {
                    ((loa) view).b(sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0, true);
                } else if (view instanceof xsa) {
                    ((xsa) view).b(0, sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0, true);
                } else if (view instanceof ooa) {
                    ((ooa) view).f(sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0, true);
                } else if (view instanceof hoa) {
                    ((hoa) view).e(sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0, true);
                } else if (view instanceof mz2) {
                    ((mz2) view).c(sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0, true);
                } else if (view instanceof wsa) {
                    ((wsa) view).i(sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0, true);
                }
            } else {
                ypa ypaVar = this.u1;
                isa[] isaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    isa isaVar = isaVarArr[i2];
                    int i5 = i - isaVar.m;
                    if (i5 >= 0 && i5 < isaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(isaVarArr[i2].a, i5, this.m1, this.f1, this.G, ypaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof hoa) {
                        ((hoa) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = isaVarArr[i2].a.indexOf(db7Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(jo4.t(db7Var), 0, 0L, 0L, 0L, ypaVar);
                    } else {
                        PhotoViewer.r0().n1(isaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, ypaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof loa) {
                        loa loaVar = (loa) view;
                        TLRPC.Document F0 = db7Var.F0();
                        if (loaVar.H) {
                            if (db7Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = isaVarArr[i2].a.indexOf(db7Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(jo4.t(db7Var), 0, 0L, 0L, 0L, ypaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(isaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, ypaVar);
                                    return;
                                }
                            }
                            bm.t2(db7Var, eVar.getParentActivity(), eVar);
                        } else if (loaVar.G) {
                            eVar.getFileLoader().g(F0);
                            loaVar.f(true);
                        } else {
                            db7 message = loaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Z(F0, message, 0, 0);
                            loaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = db7.o1(db7Var.k) != null ? db7.o1(db7Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.I1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(db7Var) == null) {
                                    eVar.createArticleViewer(false).L(db7Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                ky3.D0(eVar, db7Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((ooa) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            c1(str);
                        }
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                } else if (m0(i2)) {
                    qsa A1 = A1(i2);
                    xfb xfbVar = A1 != null ? A1.s : null;
                    if (xfbVar == null) {
                        return;
                    }
                    smb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int f1 = db7Var.f1();
                    mgb a = mgb.a(this.n0[0].h);
                    a.e = new wn9(xfbVar, (byte) 29);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = bm.M(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, f1, xfbVar, a);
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
        nra nraVar = this.n0[1];
        byte b = 0;
        boolean z = nraVar != null && nraVar.F == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new cpa(this, z, b)).setDuration(420L).setInterpolator(f73.h).start();
    }

    public final nra R(int i) {
        int i2 = 0;
        while (true) {
            nra[] nraVarArr = this.n0;
            if (i2 >= nraVarArr.length) {
                return null;
            }
            nra nraVar = nraVarArr[i2];
            if (nraVar != null && nraVar.F == i) {
                return nraVar;
            }
            i2++;
        }
    }

    public final boolean R0(db7 db7Var, View view, int i, boolean z) {
        spa spaVar;
        final TL_stories.StoryItem storyItem;
        bra braVar;
        xfb xfbVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && db7Var != null && ((spaVar = this.c0) == null || !spaVar.f)) {
                bm.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(x0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = db7.B0(db7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(db7Var.f1(), db7Var);
                    if (!db7Var.s(null, false)) {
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
                    if (view instanceof loa) {
                        ((loa) view).b(true, true);
                    } else if (view instanceof xsa) {
                        ((xsa) view).b(i, true, true);
                    } else if (view instanceof ooa) {
                        ((ooa) view).f(true, true);
                    } else if (view instanceof hoa) {
                        ((hoa) view).e(true, true);
                    } else if (view instanceof mz2) {
                        ((mz2) view).c(true, true);
                    } else if (view instanceof wsa) {
                        ((wsa) view).i(true, true);
                    }
                    if (!this.F1) {
                        p1(true);
                    }
                    N0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
                if (view instanceof wsa) {
                    wsa wsaVar = (wsa) view;
                    wsaVar.k(wsaVar.r, wsaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = db7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean x0 = x0(getClosestTab());
                    v06 L = v06.L(eVar, view);
                    v06 M = L.M();
                    M.b(R.drawable.ic_ab_back, ki6.M0(2131753742, null), new uo1(L, b), false);
                    M.k();
                    v06.e(M, getStoriesController().A(j, true), hashSet, true, new hq9((Object) this, (Object) storyItem2, L, (byte) 24), new tv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, ki6.M0(2131744365, null), new j20(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, ki6.M0(2131744349, null), new sla((Object) this, (Object) db7Var, (Object) view, i, (byte) 4), false);
                    final byte b3 = 3;
                    if (x0) {
                        int x1 = x1(getClosestTab());
                        String v = getStoriesController().v(x1, j);
                        L.b(R.drawable.tabs_reorder, ki6.M0(2131744350, null), new woa(this, x1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, ki6.M0(2131744351, null), new sla((Object) this, x1, (Object) storyItem, (Object) v, (byte) 5), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (braVar = this.f0) != null && (xfbVar = braVar.s) != null) {
                            if (xfbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, ki6.M0(2131744347, null), new Runnable(this) { // from class: epa
                                    public final /* synthetic */ tsa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        tsa tsaVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tsaVar.I1, tsaVar.getContext());
                                                String M0 = ki6.M0(2131751446, null);
                                                de deVar = alertDialog$Builder.a;
                                                deVar.S = M0;
                                                deVar.U = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(ki6.M0(2131751557, null), new ipa(tsaVar, storyItem3));
                                                alertDialog$Builder.g(ki6.M0(2131752564, null), new mja((byte) 6));
                                                deVar.show();
                                                deVar.i();
                                                break;
                                            case 1:
                                                tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                tsaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, ki6.M0(2131744352, null), new Runnable(this) { // from class: epa
                                    public final /* synthetic */ tsa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        tsa tsaVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tsaVar.I1, tsaVar.getContext());
                                                String M0 = ki6.M0(2131751446, null);
                                                de deVar = alertDialog$Builder.a;
                                                deVar.S = M0;
                                                deVar.U = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(ki6.M0(2131751557, null), new ipa(tsaVar, storyItem3));
                                                alertDialog$Builder.g(ki6.M0(2131752564, null), new mja((byte) 6));
                                                deVar.show();
                                                deVar.i();
                                                break;
                                            case 1:
                                                tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                tsaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, ki6.M0(2131744357, null), new Runnable(this) { // from class: epa
                            public final /* synthetic */ tsa b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                tsa tsaVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tsaVar.I1, tsaVar.getContext());
                                        String M0 = ki6.M0(2131751446, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(ki6.M0(2131751557, null), new ipa(tsaVar, storyItem3));
                                        alertDialog$Builder.g(ki6.M0(2131752564, null), new mja((byte) 6));
                                        deVar.show();
                                        deVar.i();
                                        break;
                                    case 1:
                                        tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        tsaVar.G0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, ki6.M0(2131751557, null), new Runnable(this) { // from class: epa
                        public final /* synthetic */ tsa b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            tsa tsaVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tsaVar.I1, tsaVar.getContext());
                                    String M0 = ki6.M0(2131751446, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(ki6.M0(2131751557, null), new ipa(tsaVar, storyItem3));
                                    alertDialog$Builder.g(ki6.M0(2131752564, null), new mja((byte) 6));
                                    deVar.show();
                                    deVar.i();
                                    break;
                                case 1:
                                    tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    tsaVar.G0(storyItem3);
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
        xfb xfbVar;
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
            db7 db7Var = (db7) sparseArrayArr[0].valueAt(i);
            bra braVar = this.f0;
            if (braVar != null && (xfbVar = braVar.s) != null && !xfbVar.m(db7Var.f1())) {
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
        opa opaVar;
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
        lsa lsaVar;
        oqa oqaVar = this.L0;
        if (oqaVar == null) {
            return;
        }
        boolean z12 = !this.G1.t() ? false : z;
        boolean z13 = (this.W == null || (lsaVar = this.x1) == null || !lsaVar.f) ? false : true;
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
        opa opaVar2 = this.b0;
        int i15 = i13;
        boolean z15 = (opaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z16 = z12;
                int i17 = this.W1 == oqaVar.p0 ? i : 0;
                boolean z17 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z17 == oqaVar.e(8) ? i18 + 1 : i18;
                if (z14 != oqaVar.e(13)) {
                    i2++;
                }
                if (u0() != oqaVar.e(8)) {
                    i2++;
                }
                if (z15 == oqaVar.e(14) || (opaVar2 != null && z15 && this.V1 != opaVar2.getLastEmojisHash())) {
                    i2++;
                }
                w0 = w0();
                int i19 = 14;
                fra fraVar = this.d0;
                int[] iArr2 = this.a1;
                if (w0) {
                    z3 = z15;
                    int i20 = i2;
                    int i21 = (fraVar.d == null ? i : false) == oqaVar.e(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z10 = i;
                        i8 = 0;
                    } else {
                        z10 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z10 == oqaVar.e(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z11 = i;
                        i9 = z11;
                    } else {
                        i9 = i;
                        z11 = false;
                    }
                    int i24 = i23;
                    int i25 = z11 == oqaVar.e(i9) ? i24 + 1 : i24;
                    if (si3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == oqaVar.e(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == oqaVar.e(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == oqaVar.e(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == oqaVar.e(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == oqaVar.e(6) ? i30 + 1 : i30;
                    boolean z18 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z18 != oqaVar.e(10) ? i32 + 1 : i32;
                    z4 = k0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z5 = z18;
                    if (z4 != oqaVar.e(11)) {
                        i2++;
                    }
                    if (z13 != oqaVar.e(12)) {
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
                        TransitionManager.beginDelayedTransition(oqaVar.getTabsContainer(), transitionSet);
                        oqaVar.V = oqaVar.w;
                        oqaVar.W = oqaVar.x;
                    } else {
                        iArr = iArr2;
                        z6 = z13;
                    }
                    SparseArray g = oqaVar.g();
                    if (i2 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (u0()) {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                        arrayList.add(new Pair(8, ki6.M0(2131746277, null)));
                        oqaVar.c0 = (short) 420;
                    } else {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, ki6.M0(2131746334, str)));
                    } else if ((si3.D(j) || si3.y(j)) && !si3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || w0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, ki6.M0(2131746369, null)));
                            oqaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, ki6.M0(2131746277, null)));
                            if (w0()) {
                                arrayList.add(new Pair(9, ki6.M0(2131746369, null)));
                            }
                        }
                    }
                    if (z3) {
                        String M02 = ki6.M0(2131746318, null);
                        HashMap hashMap = m39.a0;
                        x6b x6bVar = opaVar2.d;
                        Object obj2 = "";
                        if (x6bVar == null) {
                            opaVar = opaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = x6bVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = g;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(ilc.t0), Long.valueOf(opaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (x6bVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                opaVar = opaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    opaVar = opaVar2;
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
                                    opaVar2 = opaVar;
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
                                    this.V1 = opaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.V1 = opaVar.getLastEmojisHash();
                            }
                        }
                        z9 = z6;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.V1 = opaVar.getLastEmojisHash();
                    } else {
                        sparseArray = g;
                        num = 4;
                        i3 = i12;
                        z9 = z6;
                    }
                    if (z7) {
                        arrayList.add(new Pair(13, ki6.M0(2131746334, null)));
                    }
                    int i35 = 2131745047;
                    if (!w0()) {
                        if (z8) {
                            str3 = null;
                            arrayList.add(new Pair(11, ki6.M0(2131745547, null)));
                        } else {
                            str3 = null;
                        }
                        if (fraVar.d != null) {
                            arrayList.add(new Pair(7, ki6.M0(2131749150, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && fraVar.d == null) {
                                arrayList.add(new Pair(0, ki6.M0(2131745040, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, ki6.M0(2131745041, null)));
                                if (z9) {
                                    arrayList.add(new Pair(12, ki6.M0(2131745533, str4)));
                                    oj7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, ki6.M0(2131745048, null)));
                                } else {
                                    str5 = null;
                                }
                                if (si3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, ki6.M0(2131745044, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, ki6.M0(2131745039, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, ki6.M0(2131745037, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, ki6.M0(2131745039, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, ki6.M0(2131745036, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, ki6.M0(2131745047, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, ki6.M0(2131745046, str5)));
                                }
                                if (z5) {
                                    arrayList.add(new Pair(10, ki6.M0(i3 > 0 ? 2131744952 : 2131744948, null)));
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
                    if (oqaVar.p0) {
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
                                        M0 = ki6.M0(2131745040, null);
                                    } else if (i36 == 1) {
                                        M0 = ki6.M0(2131745048, null);
                                    } else if (i36 == 2) {
                                        M0 = ki6.M0(2131745036, null);
                                    } else if (i36 == 3) {
                                        M0 = ki6.M0(2131745044, null);
                                    } else if (i36 == 4) {
                                        M0 = ki6.M0(2131745039, null);
                                    } else if (i36 == 5) {
                                        M0 = ki6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = ki6.M0(2131746277, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = ki6.M0(2131746318, null);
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
                                if (oqaVar.e(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    oqaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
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
                this.W1 = oqaVar.p0;
                oqaVar.c();
                W0();
                D();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z162 = z12;
        if (this.W1 == oqaVar.p0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z17 == oqaVar.e(8)) {
        }
        if (z14 != oqaVar.e(13)) {
        }
        if (u0() != oqaVar.e(8)) {
        }
        if (z15 == oqaVar.e(14)) {
        }
        i2++;
        w0 = w0();
        int i192 = 14;
        fra fraVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (w0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.W1 = oqaVar.p0;
        oqaVar.c();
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
        nra[] nraVarArr = this.n0;
        if (f != 1.0f || nraVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                nraVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                nraVarArr[1].setTranslationX(nraVarArr[0].getMeasuredWidth() - (nraVarArr[0].getMeasuredWidth() * f));
            } else {
                nraVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                nraVarArr[1].setTranslationX((nraVarArr[0].getMeasuredWidth() * f) - nraVarArr[0].getMeasuredWidth());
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
                nra nraVar = nraVarArr[0];
                nraVarArr[0] = nraVarArr[1];
                nraVarArr[1] = nraVar;
                nraVar.setVisibility(8);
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
        nra[] nraVarArr = this.n0;
        nra nraVar = nraVarArr[0];
        if (nraVar == null) {
            return null;
        }
        int i = nraVar.F;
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
                joa.A(T);
            } else if (Y(nraVarArr[0].F) >= 5 || x0(nraVarArr[0].F)) {
                joa.E(T);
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
        nra[] nraVarArr = this.n0;
        nra nraVar = nraVarArr[0];
        if (nraVar == null) {
            return null;
        }
        if (this.n1 && m0(nraVar.F)) {
            return null;
        }
        int i = nraVarArr[0].F;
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
                joa.A(T);
            } else if (Y(nraVarArr[0].F) >= 5 || x0(nraVarArr[0].F)) {
                joa.E(T);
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
        nra[] nraVarArr = this.n0;
        nra nraVar = nraVarArr[1];
        if (nraVar != null && h0(nraVar.F)) {
            f2 = 0.0f + f;
        }
        nra nraVar2 = nraVarArr[0];
        return (nraVar2 == null || !h0(nraVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public void W0() {
        boolean z = w0() || n0();
        osa osaVar = this.h0.x;
        if (osaVar != null) {
            osaVar.b(z && getClosestTab() == 9);
        }
        osa osaVar2 = this.f0.x;
        if (osaVar2 != null) {
            osaVar2.b(z && getClosestTab() == 8);
        }
        for (ssa ssaVar : this.r2.values()) {
            rsa rsaVar = ssaVar.c;
            if (rsaVar.s != null) {
                rsaVar.x.b(z && getClosestTab() == ssaVar.a);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            lqa lqaVar = this.M0;
            t7Var.setSearchFieldHint(ki6.M0((lqaVar != null && lqaVar.a() && getSelectedTab() == 11) ? 2131745508 : 2131745476, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        nra[] nraVarArr = this.n0;
        nra nraVar = nraVarArr[1];
        if (nraVar != null && t0(nraVar.F) && nraVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        nra nraVar2 = nraVarArr[0];
        return (nraVar2 == null || !t0(nraVar2.F) || nraVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        qsa A1;
        xfb xfbVar;
        if (!m0(i) || (A1 = A1(i)) == null || (xfbVar = A1.s) == null) {
            return 0;
        }
        return xfbVar.g();
    }

    public final void Y0(int i, long j, e eVar) {
        new lba(eVar, j, this.p1[1], new tt7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        spa spaVar = this.c0;
        return (int) ((spaVar == null || !(x0(i) || i == 8)) ? 0.0f : spaVar.getVisibilityFactor() * bm.M(40.0f));
    }

    public final void Z0(int i, long j, e eVar) {
        dk.s0(eVar, ki6.M0(2131751557, null), bm.V2(ki6.a0(null, null, 2131744355, getStoriesController().v(i, j))), ki6.M0(2131751557, null), true, new ld2((Object) this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        cyb resourceProvider = eVar.getResourceProvider();
        fg fgVar = new fg((Object) this, j, i, (byte) 6);
        Pattern pattern = dk.a;
        dk.O(context, eVar, ki6.M0(2131744342, null), ki6.M0(2131744341, null), ki6.M0(2131744340, null), v, 12, ki6.M0(2131745920, null), resourceProvider, fgVar);
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.ui));
        hashSet.add(Integer.valueOf(gyb.X5));
        hashSet.add(Integer.valueOf(gyb.si));
        hashSet.add(Integer.valueOf(gyb.ti));
        hashSet.add(Integer.valueOf(gyb.E6));
        hashSet.add(Integer.valueOf(gyb.D6));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.kj));
        hashSet.add(Integer.valueOf(gyb.ri));
        hashSet.add(Integer.valueOf(gyb.u6));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.T8));
        hashSet.add(Integer.valueOf(gyb.R8));
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.g6));
        hashSet.add(Integer.valueOf(gyb.di));
        hashSet.add(Integer.valueOf(gyb.Y6));
        hashSet.add(Integer.valueOf(gyb.Z6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.r7));
        hashSet.add(Integer.valueOf(gyb.n7));
        hashSet.add(Integer.valueOf(gyb.q7));
        hashSet.add(Integer.valueOf(gyb.Vd));
        hashSet.add(Integer.valueOf(gyb.hd));
    }

    public final void b1(int i, boolean z) {
        nra[] nraVarArr = this.n0;
        if (nraVarArr[0].F == i) {
            return;
        }
        nra nraVar = nraVarArr[1];
        nraVar.F = i;
        nraVar.setVisibility(0);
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
            nra[] nraVarArr = this.n0;
            if (i2 >= nraVarArr.length) {
                break;
            }
            nra nraVar = nraVarArr[i2];
            if (nraVar != null) {
                int i4 = nraVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = nraVarArr[i2].getTranslationX();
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
            nra[] nraVarArr = this.n0;
            if (i2 >= nraVarArr.length) {
                return f;
            }
            nra nraVar = nraVarArr[i2];
            if (nraVar != null) {
                int i3 = nraVar.F;
                if ((z && i == 8 && x0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(nraVarArr[i2].getTranslationX() / getWidth())) + f;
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
    @Override // qv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wpa wpaVar;
        db7 db7Var;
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
        yqa yqaVar;
        wpa wpaVar2;
        int i7;
        int i8;
        wpa wpaVar3;
        int i9 = uv7.X;
        fg9 fg9Var = this.R;
        fg9 fg9Var2 = this.P;
        hsa hsaVar = this.M;
        fg9 fg9Var3 = this.O;
        fg9 fg9Var4 = this.N;
        e eVar = this.y1;
        csa csaVar = this.Q;
        yqa yqaVar2 = this.K;
        long j = this.m1;
        nra[] nraVarArr = this.n0;
        isa[] isaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != isaVarArr[intValue3].p) {
                if (this.x1 == null || !isaVarArr[intValue3].a.isEmpty() || isaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    fg9Var = yqaVar2;
                } else if (intValue3 == 1) {
                    fg9Var = fg9Var4;
                } else if (intValue3 == 2) {
                    fg9Var = fg9Var3;
                } else if (intValue3 == 3) {
                    fg9Var = hsaVar;
                } else if (intValue3 == 4) {
                    fg9Var = fg9Var2;
                } else if (intValue3 != 5) {
                    fg9Var = intValue3 == 15 ? csaVar : null;
                }
                if (fg9Var != null) {
                    for (int i10 = 0; i10 < nraVarArr.length; i10++) {
                        nra nraVar = nraVarArr[i10];
                        if (nraVar != null && (wpaVar2 = nraVar.h) != null && wpaVar2.getAdapter() == fg9Var) {
                            nraVarArr[i10].h.H0();
                        }
                    }
                    fg9Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = si3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                isaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                fg9Var = yqaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                fg9Var = fg9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                fg9Var = fg9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                fg9Var = hsaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                fg9Var = fg9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                fg9Var = csaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                fg9Var = null;
            }
            int size2 = isaVarArr[i7].a.size();
            if (fg9Var != null) {
                i8 = fg9Var.b();
                if (fg9Var instanceof bg9) {
                    ((bg9) fg9Var).L();
                }
            } else {
                i8 = 0;
            }
            isaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    db7 db7Var2 = (db7) arrayList.get(size3);
                    if (isaVarArr[i7].a(db7Var2, i11, r13, B)) {
                        sparseBooleanArray.put(db7Var2.f1(), r13);
                        isa isaVar = isaVarArr[i7];
                        int i12 = isaVar.m - r13;
                        isaVar.m = i12;
                        if (i12 < 0) {
                            isaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                isaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                isa isaVar2 = isaVarArr[i7];
                if (isaVar2.l) {
                    isaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    db7 db7Var3 = (db7) arrayList.get(i13);
                    if (isaVarArr[i7].a(db7Var3, i11, r12, B)) {
                        sparseBooleanArray.put(db7Var3.f1(), true);
                        isa isaVar3 = isaVarArr[i7];
                        int i14 = isaVar3.n - 1;
                        isaVar3.n = i14;
                        if (i14 < 0) {
                            isaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                isa isaVar4 = isaVarArr[i7];
                if (isaVar4.o && isaVar4.a.size() > 0) {
                    isa isaVar5 = isaVarArr[i7];
                    isaVar5.k = ((db7) isaVar5.a.get(0)).f1();
                }
                isaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                isa isaVar6 = isaVarArr[i7];
                if (isaVar6.i[i11]) {
                    int size4 = isaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += isaVarArr[i7].m;
                    }
                    isaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                isa isaVar7 = isaVarArr[i7];
                if (isaVar7.i[i11] && this.f1 != 0) {
                    isaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, isaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), isaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (fg9Var != null) {
                wpa wpaVar4 = null;
                for (int i16 = 0; i16 < nraVarArr.length; i16++) {
                    nra nraVar2 = nraVarArr[i16];
                    if (nraVar2 != null && (wpaVar3 = nraVar2.h) != null && wpaVar3.getAdapter() == fg9Var) {
                        wpa wpaVar5 = nraVarArr[i16].h;
                        wpaVar5.H0();
                        wpaVar4 = wpaVar5;
                    }
                }
                int b = fg9Var.b();
                if (fg9Var != yqaVar2) {
                    try {
                        fg9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (yqaVar2.b() == i8) {
                    bm.Y3(wpaVar4);
                } else {
                    yqaVar2.f();
                }
                if (!isaVarArr[i15].a.isEmpty() || isaVarArr[i15].g) {
                    if (wpaVar4 != null && (fg9Var == yqaVar2 || b >= i8)) {
                        j(wpaVar4, i8, sparseBooleanArray);
                    }
                } else if (wpaVar4 != null) {
                    j(wpaVar4, i8, sparseBooleanArray);
                }
                if (wpaVar4 != null && !isaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (nraVarArr[i17].F == 0) {
                                ((qb6) wpaVar4.getLayoutManager()).g1(yqaVar2.L(0), 0);
                            }
                        }
                    } else {
                        i1();
                    }
                }
            }
            isa isaVar8 = isaVarArr[i15];
            if (isaVar8.o) {
                if (isaVar8.a.size() == 0) {
                    L0(i15);
                } else {
                    isaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == uv7.v) {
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
                        yqaVar = yqaVar2;
                        if (i6 < size) {
                            break;
                        }
                        int i19 = 0;
                        while (i19 < isaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (isaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
                                i18 = i19;
                                z4 = true;
                            }
                            i19++;
                            arrayList2 = arrayList3;
                        }
                        i6++;
                        yqaVar2 = yqaVar;
                    }
                    if (z4) {
                        this.e1 = true;
                        if (yqaVar != null) {
                            yqaVar.f();
                        }
                        if (fg9Var4 != null) {
                            fg9Var4.f();
                        }
                        if (fg9Var3 != null) {
                            fg9Var3.f();
                        }
                        if (hsaVar != null) {
                            hsaVar.X(false);
                        }
                        if (fg9Var2 != null) {
                            fg9Var2.f();
                        }
                        if (csaVar != null) {
                            csaVar.f();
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
                yqaVar = yqaVar2;
                if (i6 < size) {
                }
                i6++;
                yqaVar2 = yqaVar;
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
                db7 db7Var4 = (db7) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (db7.o1(db7Var4.k) == null || db7Var4.q5()) {
                    i4 = i20;
                } else {
                    int h0 = sy6.h0(db7Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    isa isaVar9 = isaVarArr[h0];
                    if (isaVar9.l) {
                        z = z5;
                        if (isaVar9.a(db7Var4, db7.B0(db7Var4.k) == j ? 0 : 1, true, B3)) {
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
                while (i21 < nraVarArr.length) {
                    int i22 = nraVarArr[i21].F;
                    fg9 fg9Var5 = i22 == 0 ? yqaVar2 : i22 == z7 ? fg9Var4 : i22 == 2 ? fg9Var3 : i22 == 3 ? hsaVar : i22 == 4 ? fg9Var2 : i22 == 5 ? fg9Var : i22 == 15 ? csaVar : null;
                    if (fg9Var5 != null) {
                        fg9Var5.b();
                        yqaVar2.f();
                        fg9Var4.f();
                        fg9Var3.f();
                        hsaVar.X(false);
                        fg9Var2.f();
                        csaVar.f();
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
        if (i == uv7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (isa isaVar10 : isaVarArr) {
                    isaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = uv7.j2;
        int i25 = uv7.h2;
        int i26 = uv7.i2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((db7) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < nraVarArr.length; i27++) {
                        int childCount = nraVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = nraVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof hoa) {
                                hoa hoaVar = (hoa) childAt;
                                if (hoaVar.getMessage() != null) {
                                    hoaVar.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i29 = 0; i29 < nraVarArr.length; i29++) {
                nra nraVar3 = nraVarArr[i29];
                if (nraVar3 != null && (wpaVar = nraVar3.h) != null) {
                    int childCount2 = wpaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = nraVarArr[i29].h.getChildAt(i30);
                        if (childAt2 instanceof hoa) {
                            hoa hoaVar2 = (hoa) childAt2;
                            if (hoaVar2.getMessage() != null) {
                                hoaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == uv7.C5) {
            xfb xfbVar = (xfb) objArr[0];
            bra braVar = this.f0;
            if (braVar == null || xfbVar != braVar.s) {
                mpa mpaVar = this.h0;
                if (mpaVar == null || xfbVar != mpaVar.s) {
                    Iterator it = this.r2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        ssa ssaVar = (ssa) it.next();
                        if (ssaVar.c.s == xfbVar) {
                            i3 = ssaVar.a;
                            break;
                        }
                    }
                } else {
                    i3 = 9;
                }
            } else {
                i3 = 8;
            }
            nra R = R(i3);
            if (R != null) {
                if (R.b != (xfbVar.g() > 0)) {
                    R.b = xfbVar.g() > 0;
                    I1(R, true);
                }
            }
            if (R != null) {
                bm.s2(R.h);
                if (R.h.getLayoutManager() instanceof qb6) {
                    gg9 gg9Var = R.h;
                    A(R, gg9Var, (qb6) gg9Var.getLayoutManager());
                }
            }
            hra hraVar = this.G1;
            if (hraVar != null) {
                hraVar.W();
                return;
            }
            return;
        }
        if (i == uv7.A5) {
            for (nra nraVar4 : nraVarArr) {
                if (nraVar4 != null && nraVar4.h != null && m0(nraVar4.F)) {
                    if (!o0() || nraVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < nraVar4.h.getChildCount(); i31++) {
                            View childAt3 = nraVar4.h.getChildAt(i31);
                            if (childAt3 instanceof wsa) {
                                wsa wsaVar = (wsa) childAt3;
                                io ioVar = wsaVar.O;
                                if (!wsaVar.e0 || (db7Var = wsaVar.n) == null || (storyItem = db7Var.l) == null || (storyViews = storyItem.views) == null) {
                                    wsaVar.M = false;
                                    ioVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    wsaVar.M = i32 > 0;
                                    ioVar.t(bm.p0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        bm.s2(nraVar4.h);
                    }
                }
            }
            return;
        }
        if (i == uv7.i3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i33 = uv7.j3;
        esa esaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                esaVar.F(true);
                S1(true);
                z();
                W0();
                return;
            }
            return;
        }
        if (i == uv7.r) {
            esaVar.F(true);
            return;
        }
        if (i == uv7.J3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == uv7.a4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                fra fraVar = this.d0;
                if (fraVar != null) {
                    TLRPC.ChatFull chatFull = fraVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < fraVar.d.participants.participants.size(); i34++) {
                            fraVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (nra nraVar5 : nraVarArr) {
                        if (nraVar5.F == 7) {
                            bm.Y3(nraVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == uv7.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < nraVarArr.length; i35++) {
                if (nraVarArr[i35].h.getAdapter() == csaVar) {
                    wpa wpaVar6 = nraVarArr[i35].h;
                    ArrayList arrayList6 = csaVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        db7 db7Var5 = (db7) arrayList6.get(i36);
                        if (db7Var5 != null && db7Var5.E1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = db7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                db7.h6(tL_messageMediaPoll, pollResults);
                                csaVar.g(i36);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        oqa oqaVar = this.L0;
        if (oqaVar != null) {
            canvas.save();
            canvas.translate(oqaVar.getX(), oqaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        kqa kqaVar = this.U0;
        if (kqaVar != null) {
            int i = kqaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(kqaVar.getX(), kqaVar.getY());
                kqaVar.setDrawOverlay(true);
                kqaVar.draw(canvas);
                kqaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof nra) && this.l2 < this.j2) {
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
        nra[] nraVarArr = this.n0;
        float top = nraVarArr[0].getTop();
        spa spaVar = this.c0;
        if (spaVar != null && ((i = nraVarArr[0].F) == 8 || x0(i))) {
            top -= spaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + bm.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final int e0(int i) {
        cyb cybVar = this.I1;
        return cybVar != null ? cybVar.i(i) : gyb.v0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        bra braVar = this.f0;
        if (braVar == null || braVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().n4.y2.f()) {
            o40.w(ki6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        xfb xfbVar = braVar.s;
        int i = xfbVar.c;
        ArrayList arrayList2 = xfbVar.g;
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
        boolean z4 = arrayList3.size() > oj7.s1(i).n4.y2.f();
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
                xfbVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = oj7.s1(i).j1(xfbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new eh2((byte) 11));
            }
            z3 = z4;
        }
        if (z3) {
            o40.w(ki6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            m41.b0(eVar).I(R.raw.ic_pin, bm.V2(ki6.G(arrayList.size(), "StoriesPinned", new Object[0])), ki6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            o40.w(ki6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), m41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final void f(View view) {
        nra[] nraVarArr = this.n0;
        addView(view, Math.max(indexOfChild(nraVarArr[0]), indexOfChild(nraVarArr[1])) + 1, l3f.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final boolean f1(MotionEvent motionEvent, boolean z) {
        nra nraVar;
        npa npaVar;
        int closestTab = getClosestTab();
        oqa oqaVar = this.L0;
        int i = -1;
        int i2 = oqaVar.P.get(oqaVar.n + (z ? 1 : -1), -1);
        spa spaVar = this.c0;
        if (spaVar != null) {
            if (x0(closestTab) || closestTab == 8) {
                gtc gtcVar = spaVar.b;
                i = gtcVar.c0.get(gtcVar.G + (z ? 1 : -1), -1);
            } else if (x0(i2) || i2 == 8) {
                i = spaVar.getCurrentAlbumId();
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
                nra[] nraVarArr = this.n0;
                nra nraVar2 = nraVarArr[0];
                if (nraVar2 != null && nraVar2.F == 13 && (npaVar = this.a0) != null) {
                    ds0 ds0Var = npaVar.n;
                    if (!z) {
                    }
                }
                nra nraVar3 = nraVarArr[0];
                opa opaVar = this.b0;
                if (nraVar3 != null && nraVar3.F == 14 && opaVar != null) {
                    ds0 ds0Var2 = opaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (nraVar = nraVarArr[0]) == null || nraVar.F != 13) && ((opaVar == null || !opaVar.h()) && (spaVar == null || !spaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    oqaVar.setEnabled(false);
                    nra nraVar4 = nraVarArr[1];
                    nraVar4.F = i2;
                    nraVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        nraVarArr[1].setTranslationX(nraVarArr[0].getMeasuredWidth());
                    } else {
                        nraVarArr[1].setTranslationX(-nraVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) ki6.M0(2131746344, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new ip2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) ki6.M0(2131744369, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        db7 db7Var;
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
                if (num.intValue() > 0 && (db7Var = (db7) sparseArrayArr[i].get(num.intValue())) != null && (message = db7Var.k) != null && message.noforwards) {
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

    public SparseArray<db7> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        nra nraVar;
        nra nraVar2;
        xfb xfbVar;
        xfb xfbVar2;
        float f = 1.0f;
        nra[] nraVarArr = this.n0;
        if (nraVarArr != null && (nraVar = nraVarArr[0]) != null && (nraVar2 = nraVarArr[1]) != null && nraVar.w != null && nraVar2.w != null) {
            int i = nraVar.F;
            int i2 = nraVar2.F;
            boolean z = x0(i) || i == 8;
            boolean z3 = x0(i2) || i2 == 8;
            if (z || z3) {
                float visibilityFactor = 1.0f - nraVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - nraVarArr[1].w.getVisibilityFactor();
                qsa A1 = A1(nraVarArr[0].F);
                if (i == 8 || (A1 != null && (xfbVar2 = A1.s) != null && xfbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                qsa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (xfbVar = A12.s) == null || xfbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return bm.U1(visibilityFactor, f, Math.abs(nraVarArr[0].getTranslationX() / nraVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        nra[] nraVarArr = this.n0;
        nra nraVar = nraVarArr[1];
        if (nraVar != null && nraVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return nraVarArr[1].F;
            }
            if (Math.abs(nraVarArr[1].getTranslationX()) < nraVarArr[1].getMeasuredWidth() / 2.0f) {
                return nraVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public gg9 getCurrentListView() {
        zqa zqaVar;
        nra nraVar = this.n0[0];
        int i = nraVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (zqaVar = this.W) == null) ? nraVar.h : zqaVar.a.A0;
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

    public jb9 getSearchOptionsItem() {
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
        spa spaVar = this.c0;
        if (spaVar != null && currentTabId == 8) {
            int currentAlbumId = spaVar.getCurrentAlbumId();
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
            nra[] nraVarArr = this.n0;
            if (i >= nraVarArr.length) {
                return f;
            }
            nra nraVar = nraVarArr[i];
            if (nraVar != null) {
                f = ((1.0f - Math.abs(nraVar.getTranslationX() / getWidth())) * nraVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<kzb> getThemeDescriptions() {
        ArrayList<kzb> arrayList = new ArrayList<>();
        arrayList.add(new kzb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.t6));
        int i = gyb.t8;
        arrayList.add(new kzb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new kzb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new kzb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = gyb.s8;
        ImageView imageView = this.F0;
        arrayList.add(new kzb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (jzb) null, i2));
        arrayList.add(new kzb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        arrayList.add(new kzb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (jzb) null, gyb.pi));
        oqa oqaVar = this.L0;
        arrayList.add(new kzb(oqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.oi));
        arrayList.add(new kzb(oqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.ni));
        arrayList.add(new kzb(oqaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.qi));
        kqa kqaVar = this.U0;
        if (kqaVar != null) {
            arrayList.add(new kzb(kqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (jzb) null, gyb.p7));
            arrayList.add(new kzb(kqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (jzb) null, gyb.o7));
            arrayList.add(new kzb(kqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (jzb) null, gyb.s7));
            arrayList.add(new kzb(kqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (jzb) null, gyb.u7));
        }
        final int i3 = 0;
        while (true) {
            nra[] nraVarArr = this.n0;
            if (i3 >= nraVarArr.length) {
                return arrayList;
            }
            jzb jzbVar = new jzb() { // from class: hpa
                @Override // jzb
                public final void b() {
                    nra[] nraVarArr2 = tsa.this.n0;
                    int i4 = i3;
                    wpa wpaVar = nraVarArr2[i4].h;
                    if (wpaVar != null) {
                        int childCount = wpaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = nraVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof xsa) {
                                xsa xsaVar = (xsa) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    xsaVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof k49) {
                                ((k49) childAt).A(0);
                            } else if (childAt instanceof elc) {
                                ((elc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // jzb
                public final void a(float f) {
                }
            };
            arrayList.add(new kzb(nraVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.m8));
            arrayList.add(new kzb(nraVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.c6));
            arrayList.add(new kzb(nraVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
            int i4 = gyb.b6;
            arrayList.add(new kzb(nraVarArr[i3].h, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (jzb) null, i4));
            arrayList.add(new kzb(nraVarArr[i3].h, 0, new Class[]{elc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, jzbVar, gyb.h6));
            arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.I7));
            arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.J7));
            arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.K7));
            arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.L7));
            arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.M7));
            arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.N7));
            arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.O7));
            int i5 = gyb.c7;
            arrayList.add(new kzb(nraVarArr[i3].h, TLObject.FLAG_13, new Class[]{loa.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i5));
            int i6 = gyb.e7;
            arrayList.add(new kzb(nraVarArr[i3].h, TLObject.FLAG_14, new Class[]{loa.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i6));
            arrayList.add(new kzb(nraVarArr[i3].h, 8, new Class[]{loa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (jzb) null, gyb.ij));
            arrayList.add(new kzb(nraVarArr[i3].h, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (jzb) null, i4));
            arrayList.add(new kzb(nraVarArr[i3].h, TLObject.FLAG_13, new Class[]{hoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i5));
            arrayList.add(new kzb(nraVarArr[i3].h, TLObject.FLAG_14, new Class[]{hoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i6));
            arrayList.add(new kzb(nraVarArr[i3].h, TLObject.FLAG_13, new Class[]{ooa.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i5));
            arrayList.add(new kzb(nraVarArr[i3].h, TLObject.FLAG_14, new Class[]{ooa.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i6));
            arrayList.add(new kzb(nraVarArr[i3].h, TLObject.FLAG_13, new Class[]{xsa.class}, (Paint) null, (Drawable[]) null, jzbVar, i5));
            arrayList.add(new kzb(nraVarArr[i3].h, TLObject.FLAG_14, new Class[]{xsa.class}, (Paint) null, (Drawable[]) null, jzbVar, i6));
            arrayList.add(new kzb(nraVarArr[i3].h, 0, new Class[]{mz2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (jzb) null, gyb.ui));
            arrayList.add(new kzb(nraVarArr[i3].h, TLObject.FLAG_13, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, jzbVar, i5));
            arrayList.add(new kzb(nraVarArr[i3].h, TLObject.FLAG_14, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, jzbVar, i6));
            arrayList.add(new kzb(nraVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (jzb) null, gyb.V6));
            arrayList.add(new kzb(nraVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.A6));
            arrayList.add(new kzb(nraVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.s6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(rra rraVar, e eVar, long j, int i) {
        String p = j > 0 ? wlc.p(oj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : bf2.K(oj7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        g37.u(sb, oj7.s1(eVar.getCurrentAccount()).P2, "/", p, "/a/");
        sb.append(i);
        rraVar.e2(R.drawable.media_share, new hq9((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 23), ki6.M0(2131744348, null), false, true);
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

    public final void h1(lg9 lg9Var) {
        if (lg9Var instanceof nsa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (lg9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        csa csaVar = this.Q;
        if (lg9Var == csaVar) {
            csaVar.r = null;
        }
    }

    public final void i(rra rraVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = rraVar.e2(R.drawable.msg_zoomin, new Runnable(this) { // from class: apa
            public final /* synthetic */ tsa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                tsa tsaVar = this.b;
                switch (b2) {
                    case 0:
                        tsaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        tsaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, ki6.M0(2131748368, null), false, false);
        final byte b2 = 1;
        viewArr[1] = rraVar.e2(R.drawable.msg_zoomout, new Runnable(this) { // from class: apa
            public final /* synthetic */ tsa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                tsa tsaVar = this.b;
                switch (b22) {
                    case 0:
                        tsaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        tsaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, ki6.M0(2131748367, null), false, false);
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
        opa opaVar = this.b0;
        if (opaVar != null && opaVar.h()) {
            return opaVar.g();
        }
        spa spaVar = this.c0;
        if (spaVar == null || !spaVar.f) {
            return false;
        }
        if (spaVar.a()) {
            return true;
        }
        qsa reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.N1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void i1() {
        int i;
        int i2 = 0;
        while (true) {
            nra[] nraVarArr = this.n0;
            if (i2 >= nraVarArr.length) {
                return;
            }
            wpa wpaVar = nraVarArr[i2].h;
            if (wpaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < wpaVar.getChildCount(); i5++) {
                    View childAt = wpaVar.getChildAt(i5);
                    if (childAt instanceof wsa) {
                        wsa wsaVar = (wsa) childAt;
                        int messageId = wsaVar.getMessageId();
                        i4 = wsaVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof loa) {
                        loa loaVar = (loa) childAt;
                        int f1 = loaVar.getMessage().f1();
                        i4 = loaVar.getTop();
                        i3 = f1;
                    }
                    if (childAt instanceof hoa) {
                        hoa hoaVar = (hoa) childAt;
                        i3 = hoaVar.getMessage().f1();
                        i4 = hoaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = nraVarArr[i2].F;
                    int i7 = -1;
                    if (m0(i6)) {
                        qsa A1 = A1(i6);
                        if (A1 != null && A1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= A1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((db7) A1.s.i.get(i8)).f1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        isa[] isaVarArr = this.w1;
                        if (i6 < isaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= isaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((db7) isaVarArr[i6].a.get(i9)).f1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = isaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((qb6) wpaVar.getLayoutManager()).g1(i, (-nraVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            nra nraVar = nraVarArr[i2];
                            nraVar.r.g1(i, (-nraVar.h.getPaddingTop()) + i4);
                        }
                    }
                }
            }
            i2++;
        }
    }

    public final void j(wpa wpaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = wpaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = wpaVar.getChildAt(i2);
            if (childAt instanceof ro4) {
                view = childAt;
            }
        }
        if (view != null) {
            wpaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new tqa(this, wpaVar, sparseBooleanArray, (ro4) view, i));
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
        this.O0.addListener(new rqa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        oqa oqaVar;
        if (this.R1 || (oqaVar = this.L0) == null) {
            return;
        }
        oqaVar.h(null, i, oqaVar.Q.get(i));
    }

    @Override // gi3
    public final void k(ki3 ki3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(ki3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        smb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = ki3Var.getDialogId();
        mgb a = mgb.a((gg9) ki3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? bm.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    public final void k1(float f, int i) {
        oqa oqaVar = this.L0;
        if (oqaVar != null) {
            oqaVar.j(f, x0(i) ? 8 : i);
        }
        spa spaVar = this.c0;
        if (spaVar != null) {
            gtc gtcVar = spaVar.b;
            if (x0(i)) {
                gtcVar.h(f, x1(i));
            } else if (i == 8) {
                gtcVar.h(f, 0);
            }
        }
    }

    @Override // gi3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof dl5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            nra[] nraVarArr = this.n0;
            if (i >= nraVarArr.length) {
                if (this.G == 0) {
                    fra fraVar = this.d0;
                    fraVar.d = chatFull;
                    fraVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < nraVarArr.length; i2++) {
                    nra nraVar = nraVarArr[i2];
                    if (nraVar.F == 7 && nraVar.h.getAdapter() != null) {
                        bm.s2(nraVarArr[i2].h);
                    }
                }
                return;
            }
            nra nraVar2 = nraVarArr[i];
            if (nraVar2.F == 7 && nraVar2.h.getAdapter() != null && nraVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void m(boolean z) {
        jb9 jb9Var = this.v0;
        if (jb9Var == null || this.b2 == z) {
            return;
        }
        this.b2 = z;
        if (z || jb9Var.getAnimatedDrawable().b0 >= 20) {
            jb9Var.getAnimatedDrawable().L(this.b2 ? 50 : 100);
        } else {
            jb9Var.getAnimatedDrawable().L(0);
        }
        jb9Var.getAnimatedDrawable().start();
    }

    public final void m1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        opa opaVar = this.b0;
        if (opaVar != null) {
            if (opaVar.N != i2 || opaVar.O != i3) {
                opaVar.N = i2;
                opaVar.O = i3;
                opaVar.setClipChildren(i2 == 0 && i3 == 0);
                opaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                opaVar.q();
            }
            K1();
        }
        for (nra nraVar : this.n0) {
            if (nraVar != null) {
                nraVar.setClipChildren(false);
                M1(nraVar);
                setPageOverscan(nraVar.h);
                setPageOverscan(nraVar.n);
                int paddingTop = nraVar.h.getPaddingTop();
                wpa wpaVar = nraVar.h;
                int paddingLeft = wpaVar.getPaddingLeft();
                wpa wpaVar2 = nraVar.h;
                int V = V(nraVar.F);
                wpaVar2.i3 = V;
                int paddingRight = nraVar.h.getPaddingRight();
                wpa wpaVar3 = nraVar.h;
                int U = U(w0());
                wpaVar3.j3 = U;
                wpaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - nraVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(nraVar.h, new voa(nraVar, paddingTop2, b));
                }
                nraVar.w.setPadding(0, i, 0, i4);
                zqa zqaVar = this.W;
                if (zqaVar != null && zqaVar.getParent() == nraVar) {
                    o1(bm.M(56.0f) + i, zqaVar);
                }
                npa npaVar = this.a0;
                if (npaVar != null && npaVar.getParent() == nraVar) {
                    o1(i, npaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        nra R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.H0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            mra mraVar = R.n;
            if (m0) {
                mraVar.setAdapter(B1(this.s1));
            } else {
                mraVar.setAdapter(this.L);
            }
            mra mraVar2 = R.n;
            int paddingLeft = mraVar2.getPaddingLeft();
            mra mraVar3 = R.n;
            int V = V(R.F);
            mraVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            mra mraVar4 = R.n;
            int U = U(w0());
            mraVar4.j3 = U;
            mraVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.d0();
            int i3 = 0;
            while (true) {
                nra[] nraVarArr = this.n0;
                if (i3 >= nraVarArr.length) {
                    break;
                }
                nra nraVar = nraVarArr[i3];
                if (nraVar != null && ((i2 = nraVar.F) == 0 || m0(i2))) {
                    bm.Y3(nraVarArr[i3].h);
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
            ofFloat.addUpdateListener(new nqa(this, R, b));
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
        eva evaVar = this.I;
        if (evaVar != null) {
            evaVar.Y(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        return j > 0 && (X1 = oj7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            nra[] nraVarArr = this.n0;
            if (i >= nraVarArr.length) {
                return;
            }
            wpa wpaVar = nraVarArr[i].h;
            if (wpaVar != null) {
                wpaVar.getViewTreeObserver().addOnPreDrawListener(new uqa(this, i, b));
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
        tsa tsaVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        hra hraVar = this.G1;
        int height = hraVar.d() != null ? hraVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt == null || childAt.getVisibility() == 8) {
                tsaVar = this;
                i3 = i;
            } else if (childAt instanceof nra) {
                tsaVar = this;
                i3 = i;
                tsaVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                wpa wpaVar = ((nra) childAt).h;
                wpaVar.setPadding(0, wpaVar.g3, 0, wpaVar.h3);
            } else {
                tsaVar = this;
                i3 = i;
                i4 = i2;
                tsaVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = tsaVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = tsaVar;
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
                    xm5 xm5Var = this.H1;
                    if (xm5Var != null) {
                        xm5Var.f(true);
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
                    nra[] nraVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!f1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            nraVarArr[0].setTranslationX(0.0f);
                            nraVarArr[1].setTranslationX(this.k1 ? nraVarArr[0].getMeasuredWidth() : -nraVarArr[0].getMeasuredWidth());
                            k1(0.0f, nraVarArr[1].F);
                            X0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= bm.c1(true, 0.3f) && Math.abs(x) > abs) {
                            f1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        nraVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            nraVarArr[1].setTranslationX(nraVarArr[0].getMeasuredWidth() + x);
                        } else {
                            nraVarArr[1].setTranslationX(x - nraVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / nraVarArr[0].getMeasuredWidth();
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
                        k1(abs2, nraVarArr[1].F);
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
            eva evaVar = this.I;
            if (evaVar != null) {
                if (z) {
                    R1();
                    evaVar.f0();
                } else {
                    evaVar.L();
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
            this.T1.addListener(new kaa((byte) 2, this, z));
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
            TLRPC.User X1 = oj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            nra[] nraVarArr = this.n0;
            if (i >= nraVarArr.length) {
                return false;
            }
            nra nraVar = nraVarArr[i];
            if (nraVar != null) {
                wpa wpaVar = nraVar.h;
                if (wpaVar != null && wpaVar.f0()) {
                    return true;
                }
                mra mraVar = nraVarArr[i].n;
                if (mraVar != null && mraVar.f0()) {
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
        nra R;
        tra traVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && m0(i) && Y(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        isa[] isaVarArr = this.w1;
        if (z && (R = R(0)) != null) {
            ArrayList arrayList = isaVarArr[0].e;
            int K0 = R.x.K0();
            if (K0 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        traVar = null;
                        break;
                    } else {
                        if (K0 <= ((tra) arrayList.get(i3)).b) {
                            traVar = (tra) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
                if (traVar == null) {
                    traVar = (tra) o40.h(1, arrayList);
                }
                if (traVar != null) {
                    i2 = traVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    y91 y91Var = new y91(isaVarArr[0].q, i2, bundle);
                    y91Var.N = new c09(this, (byte) 12);
                    this.y1.presentFragment(y91Var);
                }
            }
        }
        i2 = 0;
        if (i != 9) {
        }
        y91 y91Var2 = new y91(isaVarArr[0].q, i2, bundle);
        y91Var2.N = new c09(this, (byte) 12);
        this.y1.presentFragment(y91Var2);
    }

    public boolean s() {
        return !(this instanceof dl5);
    }

    public final boolean s0() {
        opa opaVar = this.b0;
        if (opaVar != null && opaVar.h()) {
            return true;
        }
        spa spaVar = this.c0;
        return spaVar != null && spaVar.f;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        spa spaVar = this.c0;
        if (x1 != i) {
            if (spaVar != null) {
                spaVar.b.f(i, spaVar.d.i(i));
                return;
            }
            return;
        }
        spaVar.setReorderingAlbums(true);
        ssa y1 = y1(i);
        rsa rsaVar = y1.c;
        nra R = R(y1.a);
        if (R == null) {
            return;
        }
        wpa wpaVar = R.h;
        for (int i2 = 0; i2 < wpaVar.getChildCount(); i2++) {
            View childAt = wpaVar.getChildAt(i2);
            if (childAt instanceof wsa) {
                ((wsa) childAt).l(true, true);
            }
        }
        if (rsaVar != null) {
            if (!rsaVar.y) {
                rsaVar.y = true;
            }
            this.N1 = rsaVar.P();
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
                    isa[] isaVarArr = this.w1;
                    if (i >= isaVarArr.length) {
                        break;
                    }
                    if (isaVarArr[i].b[1].size() == 0) {
                        isa isaVar = isaVarArr[i];
                        isaVar.j[1] = this.g1.migrated_from_max_id;
                        isaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        oqa oqaVar = this.L0;
        if (oqaVar != null) {
            oqaVar.setInitialTabId(n0() ? 9 : 8);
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

    public void setForwardRestrictedHint(xm5 xm5Var) {
        this.H1 = xm5Var;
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
            nra[] nraVarArr = this.n0;
            if (i5 >= nraVarArr.length) {
                break;
            }
            nraVarArr[i5].setTranslationY(this.Q1);
            i5++;
        }
        rm3 rm3Var = this.S0;
        if (rm3Var == null) {
            kqa kqaVar = this.U0;
            if (kqaVar != null) {
                kqaVar.setTranslationY(bm.M(48.0f) + i2);
            }
        } else if (rm3Var != null) {
            rm3Var.setTranslationY(this.Q1);
        }
        this.R0 = i2;
        lm1 lm1Var = this.N0;
        lm1Var.setTranslationY((lm1Var.getTag() == null ? -bm.M(48.0f) : 0) + this.R0);
    }

    public void setPagesBackground(sra sraVar) {
        this.e2 = sraVar;
        for (nra nraVar : this.n0) {
            if (nraVar != null) {
                M1(nraVar);
                nraVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(o45 o45Var) {
        this.m2 = o45Var;
        opa opaVar = this.b0;
        if (opaVar != null) {
            opaVar.setGlassEngine(o45Var);
        }
        for (nra nraVar : this.n0) {
            if (nraVar != null) {
                nraVar.h.setCaptureSectionsDecoratorAllowed(true);
                o45Var.b(nraVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            nra[] nraVarArr = this.n0;
            if (nraVarArr != null) {
                for (nra nraVar : nraVarArr) {
                    if (nraVar != null) {
                        wpa wpaVar = nraVar.h;
                        int paddingLeft = wpaVar.getPaddingLeft();
                        wpa wpaVar2 = nraVar.h;
                        int i2 = wpaVar2.g3;
                        int paddingRight = wpaVar2.getPaddingRight();
                        wpa wpaVar3 = nraVar.h;
                        int U = U(w0());
                        wpaVar3.j3 = U;
                        wpaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
            nra[] nraVarArr = this.n0;
            if (i >= nraVarArr.length) {
                return;
            }
            I1(nraVarArr[i], true);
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
            nra[] nraVarArr = this.n0;
            if (i2 >= nraVarArr.length) {
                break;
            }
            iqa iqaVar = nraVarArr[i2].w;
            int measuredHeight = getMeasuredHeight();
            nra nraVar = nraVarArr[i2];
            iqa iqaVar2 = nraVar.w;
            int i3 = nraVar.F;
            boolean z = i3 == 8 || x0(i3);
            int M2 = bm.M(12.0f) + bm.M(48.0f) + this.i2 + (z ? bm.M(42.0f) : 0);
            if (iqaVar2.a.getMeasuredHeight() > 0) {
                M = iqaVar2.a.getMeasuredHeight();
            } else {
                M = bm.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, bm.M(30.0f) + (((M2 << 1) + M) - (iqaVar2.getPaddingTop() - iqaVar2.getPaddingBottom()))))) / 2.0f;
            iqaVar.setTranslationY(f);
            nraVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        npa npaVar = this.a0;
        if (npaVar != null) {
            npaVar.setVisibleHeight(i);
        }
        opa opaVar = this.b0;
        if (opaVar != null) {
            opaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        nra nraVar;
        nra[] nraVarArr = this.n0;
        if (nraVarArr != null && (nraVar = nraVarArr[0]) != null) {
            boolean m0 = m0(nraVar.F);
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
        nra[] nraVarArr;
        nra nraVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            nraVarArr = this.n0;
            if (i >= nraVarArr.length) {
                nraVar = null;
                break;
            }
            int i2 = nraVarArr[i].F;
            if (i2 == 0 || m0(i2)) {
                break;
            } else {
                i++;
            }
        }
        nraVar = nraVarArr[i];
        if (nraVar != null) {
            int i3 = nraVar.F;
            this.s1 = i3;
            boolean m0 = m0(i3);
            int[] iArr = this.p1;
            int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
            this.t1 = T;
            if (T != iArr[m0 ? 1 : 0]) {
                if (this.n1 && m0(this.s1)) {
                    return;
                }
                nraVar.n.setVisibility(0);
                boolean m02 = m0(this.s1);
                mra mraVar = nraVar.n;
                if (m02) {
                    mraVar.setAdapter(B1(this.s1));
                } else {
                    mraVar.setAdapter(this.L);
                }
                mra mraVar2 = nraVar.n;
                mraVar2.setPadding(mraVar2.getPaddingLeft(), V(this.s1), nraVar.n.getPaddingRight(), U(w0()));
                nraVar.r.x1(T);
                nraVar.n.d0();
                nraVar.r.O = new mqa(this, nraVar, objArr == true ? 1 : 0);
                bm.Y3(nraVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (nra nraVar2 : nraVarArr) {
                    if (nraVar2.F == this.s1) {
                        nraVar2.r.g1(this.s, this.w - nraVar2.n.getPaddingTop());
                    }
                }
            }
        }
    }

    public final boolean u() {
        nra nraVar;
        nra[] nraVarArr = this.n0;
        if (nraVarArr != null && (nraVar = nraVarArr[0]) != null && (!this.n1 || !m0(nraVar.F))) {
            boolean m0 = m0(nraVarArr[0].F);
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
            nra[] nraVarArr = this.n0;
            if (i >= nraVarArr.length) {
                return;
            }
            int childCount = nraVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = nraVarArr[i].h.getChildAt(i2);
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

    @Override // zxb
    public final void updateColors() {
        try {
            this.J1.a(e0(gyb.X5));
            pe0 pe0Var = this.G0;
            if (pe0Var != null) {
                pe0Var.a(e0(gyb.s8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(gyb.s8));
            }
            G1();
            invalidate();
            for (nra nraVar : this.n0) {
                if (nraVar != null && nraVar.M) {
                    nraVar.invalidate();
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        ssa y1 = y1(x1(getClosestTab()));
        rsa rsaVar = y1.c;
        if (rsaVar != null && rsaVar.s != null) {
            ArrayList P = rsaVar.P();
            ArrayList arrayList = this.N1;
            boolean z3 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.N1 == null || z3) {
                    rsaVar.s.C(P, true);
                }
            } else if (z3) {
                rsaVar.s.C(this.N1, false);
                rsaVar.f();
            }
        }
        this.N1 = null;
        spa spaVar = this.c0;
        if (z) {
            spaVar.setReorderingAlbums(false);
        } else {
            spaVar.d(false, false);
        }
        nra R = R(y1.a);
        if (R != null) {
            wpa wpaVar = R.h;
            for (int i = 0; i < wpaVar.getChildCount(); i++) {
                View childAt = wpaVar.getChildAt(i);
                if (childAt instanceof wsa) {
                    ((wsa) childAt).l(false, true);
                }
            }
        }
        if (rsaVar == null || !rsaVar.y) {
            return;
        }
        rsaVar.y = false;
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
                nra[] nraVarArr = this.n0;
                float x = nraVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) nraVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new gaa(this, (byte) 8));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z3) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(nraVarArr[0], (Property<nra, Float>) property, 0.0f), ObjectAnimator.ofFloat(nraVarArr[1], (Property<nra, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(nraVarArr[0], (Property<nra, Float>) property, 0.0f), ObjectAnimator.ofFloat(nraVarArr[1], (Property<nra, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = nraVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z4) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nraVarArr[0], (Property<nra, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(nraVarArr[1], (Property<nra, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nraVarArr[0], (Property<nra, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(nraVarArr[1], (Property<nra, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(z2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(uv7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new rqa(this, b));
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
        npa npaVar;
        zqa zqaVar;
        opa opaVar;
        nra[] nraVarArr = this.n0;
        int length = nraVarArr.length;
        for (int i = 0; i < length; i++) {
            nra nraVar = nraVarArr[i];
            if (nraVar != null && nraVar.getVisibility() == 0) {
                if (nraVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (ktc.c(nraVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        nraVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (nraVar.F == 14 && (opaVar = this.b0) != null && opaVar.getParent() == nraVar) {
                    for (View view : opaVar.h.getViewPages()) {
                        if ((view instanceof i39) && view.getVisibility() == 0) {
                            za zaVar = ((i39) view).f;
                            em0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    gg9 currentListView = (nraVar.F == 12 && (zqaVar = this.W) != null && zqaVar.getParent() == nraVar) ? zqaVar.a.A0 : (nraVar.F == 13 && (npaVar = this.a0) != null && npaVar.getParent() == nraVar) ? npaVar.getCurrentListView() : nraVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        em0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        ssa z1 = z1(i);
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
        tsa tsaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        nra R = R(0);
        if (R != null && R.getMeasuredHeight() > 0 && R.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(R.getMeasuredWidth(), R.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                cg4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                R.h.draw(new Canvas(bitmap2));
                View view = new View(R.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                R.addView(view);
                tsaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new g22(tsaVar, view, R, bitmap2, (byte) 5)).start();
                R.h.setAlpha(0.0f);
                R.h.animate().alpha(1.0f).setUpdateListener(new gaa(R, (byte) 9)).setDuration(200L).start();
                lsa lsaVar = tsaVar.x1;
                int[] iArr = lsaVar.c;
                arrayList = lsaVar.n[0].a;
                isa[] isaVarArr = tsaVar.w1;
                isa isaVar = isaVarArr[0];
                int[] iArr2 = isaVar.f;
                iArr2[1] = 0;
                b = isaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                isaVar.h = false;
                long j = tsaVar.m1;
                tsaVar.z0(0, !si3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                tsaVar.K0(false);
                tsaVar.G1.W();
                boolean B = si3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    db7 db7Var = (db7) arrayList.get(i);
                    isa isaVar2 = isaVarArr[0];
                    byte b2 = isaVar2.q;
                    if (b2 == 0) {
                        isaVar2.a(db7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (db7.T3(db7Var.k)) {
                            isaVarArr[0].a(db7Var, 0, false, B);
                        }
                    } else if (!db7.T3(db7Var.k)) {
                        isaVarArr[0].a(db7Var, 0, false, B);
                    }
                }
            }
        }
        tsaVar = this;
        lsa lsaVar2 = tsaVar.x1;
        int[] iArr3 = lsaVar2.c;
        arrayList = lsaVar2.n[0].a;
        isa[] isaVarArr2 = tsaVar.w1;
        isa isaVar3 = isaVarArr2[0];
        int[] iArr22 = isaVar3.f;
        iArr22[1] = 0;
        b = isaVar3.q;
        if (b != 0) {
        }
        isaVar3.h = false;
        long j2 = tsaVar.m1;
        tsaVar.z0(0, !si3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        tsaVar.K0(false);
        tsaVar.G1.W();
        boolean B3 = si3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final boolean y0() {
        if (q() && ((getClosestTab() == 8 || getClosestTab() == 13 || x0(getClosestTab())) && this.F1)) {
            return false;
        }
        opa opaVar = this.b0;
        if (opaVar != null && opaVar.h()) {
            return false;
        }
        spa spaVar = this.c0;
        return ((spaVar != null && spaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final ssa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        ssa ssaVar = (ssa) hashMap.get(valueOf);
        if (ssaVar != null) {
            return ssaVar;
        }
        ssa ssaVar2 = new ssa(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), ssaVar2);
        this.s2.put(Integer.valueOf(ssaVar2.a), Integer.valueOf(i));
        return ssaVar2;
    }

    public final void z() {
        oqa oqaVar = this.L0;
        if (oqaVar.e(oqaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = oqaVar.getFirstTabId();
        oqaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        E1(false);
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        isa[] isaVarArr = this.w1;
        isaVarArr[i].a.clear();
        isaVarArr[i].b[0].clear();
        isaVarArr[i].b[1].clear();
        isa isaVar = isaVarArr[i];
        isaVar.j[0] = i2;
        isaVar.i[0] = false;
        isaVar.l = false;
        isaVar.m = i3;
        isaVar.n = (isaVar.e() - i3) - 1;
        isa isaVar2 = isaVarArr[i];
        if (isaVar2.n < 0) {
            isaVar2.n = 0;
        }
        isaVar2.k = i2;
        isaVar2.o = true;
        isaVar2.g = false;
        isaVar2.p++;
        nra R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            nra[] nraVarArr = this.n0;
            if (i4 >= nraVarArr.length) {
                return;
            }
            nra nraVar = nraVarArr[i4];
            if (nraVar.F == i) {
                nraVar.x.g1(Math.min(isaVarArr[i].e() - 1, isaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final ssa z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (ssa) this.r2.get(num);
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
