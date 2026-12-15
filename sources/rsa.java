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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class rsa extends FrameLayout implements xxb, ov7, gi3, yf9 {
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
    public final fra G1;
    public final a H;
    public final ArrayList H0;
    public vm5 H1;
    public final cva I;
    public final ArrayList I0;
    public final ayb I1;
    public final jva J;
    public final ArrayList J0;
    public final j55 J1;
    public final wqa K;
    public final ArrayList K0;
    public final q9d K1;
    public final lsa L;
    public final mqa L0;
    public boolean L1;
    public final fsa M;
    public final jqa M0;
    public final qo M1;
    public final esa N;
    public final lm1 N0;
    public ArrayList N1;
    public final esa O;
    public AnimatorSet O0;
    public jy8 O1;
    public final esa P;
    public final poa P0;
    public final fva P1;
    public final asa Q;
    public final ArrayList Q0;
    public int Q1;
    public final gra R;
    public float R0;
    public boolean R1;
    public final era S;
    public final rm3 S0;
    public int S1;
    public final cra T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final csa U;
    public final iqa U0;
    public final SparseArray U1;
    public final dsa V;
    public final int V0;
    public long V1;
    public final xqa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final tqa Y1;
    public yd9 Z0;
    public vfb Z1;
    public boolean a;
    public final lpa a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final mpa b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final qpa c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final dra d0;
    public int d1;
    public int d2;
    public int e;
    public final z06 e0;
    public boolean e1;
    public qra e2;
    public int f;
    public final zqa f0;
    public long f1;
    public tm0 f2;
    public final osa g0;
    public TLRPC.ChatFull g1;
    public rz8 g2;
    public float h;
    public final kpa h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final osa i0;
    public AnimatorSet i1;
    public int i2;
    public final mra j0;
    public boolean j1;
    public int j2;
    public final mra k0;
    public boolean k1;
    public int k2;
    public final mra l0;
    public boolean l1;
    public int l2;
    public final jra m0;
    public final long m1;
    public m45 m2;
    public float n;
    public final lra[] n0;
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
    public final wpa u1;
    public int u2;
    public final hb9 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final gsa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final jsa x1;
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
    public rsa(Context context, long j, jsa jsaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, fra fraVar, int i4, ayb aybVar, tm0 tm0Var) {
        super(context);
        int i5;
        TLRPC.ProfileTab profileTab;
        long j2;
        int i6;
        gsa[] gsaVarArr;
        int i7;
        jqa jqaVar;
        int i8;
        int i9;
        csa csaVar;
        float f;
        float f2;
        ayb aybVar2;
        jva jvaVar;
        t7 t7Var;
        boolean o0;
        cva cvaVar;
        ayb aybVar3;
        tm0 tm0Var2;
        int i10;
        int i11;
        int i12;
        lra[] lraVarArr;
        View view;
        ?? r9;
        rsa rsaVar;
        qpa qpaVar;
        boolean z;
        int i13;
        int i14;
        spa spaVar;
        lra lraVar;
        spa spaVar2;
        t7 a;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        TL_bots.BotInfo botInfo;
        rsa rsaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        rsaVar2.y = new Rect();
        rsaVar2.n0 = new lra[2];
        rsaVar2.H0 = new ArrayList(10);
        rsaVar2.I0 = new ArrayList(10);
        rsaVar2.J0 = new ArrayList(10);
        rsaVar2.K0 = new ArrayList(10);
        rsaVar2.P0 = new poa(rsaVar2, (byte) 0);
        rsaVar2.Q0 = new ArrayList();
        rsaVar2.W0 = new Paint();
        rsaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        rsaVar2.n1 = false;
        rsaVar2.o1 = false;
        rsaVar2.p1 = new int[]{3, 3};
        rsaVar2.u1 = new wpa(rsaVar2);
        rsaVar2.v1 = -5.0f;
        rsaVar2.w1 = new gsa[9];
        rsaVar2.M1 = new qo((byte) 0);
        rsaVar2.U1 = new SparseArray();
        rsaVar2.X1 = -1;
        rsaVar2.Y1 = new tqa(rsaVar2);
        rsaVar2.a2 = 0.0f;
        rsaVar2.l2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        rsaVar2.o2 = new RectF();
        rsaVar2.q2 = -1;
        rsaVar2.r2 = new HashMap();
        rsaVar2.s2 = new HashMap();
        rsaVar2.v2 = true;
        j55 j55Var = new j55();
        rsaVar2.J1 = j55Var;
        j55Var.a(rsaVar2.e0(eyb.X5));
        tm0 tm0Var3 = tm0Var == null ? new tm0(j55Var, j55Var, j55Var) : tm0Var;
        rsaVar2.F = i4;
        rsaVar2.I1 = aybVar;
        ro4 ro4Var = new ro4(context, aybVar);
        rsaVar2.E = ro4Var;
        ro4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        rsaVar2.x1 = jsaVar;
        rsaVar2.G1 = fraVar;
        int[] iArr = jsaVar.c;
        long j3 = jsaVar.s;
        rsaVar2.G = j3;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j3 == 0 ? i : 0, iArr[7], iArr[8]};
        rsaVar2.a1 = iArr2;
        if (userFull != null) {
            profileTab = userFull.main_tab;
        } else {
            if (chatFull2 == null) {
                i5 = 1;
                profileTab = null;
                if (i2 != 14 || i2 == 10 || i2 == 11 || i2 == 6) {
                    rsaVar2.b1 = i2;
                } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    rsaVar2.b1 = 13;
                } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
                    rsaVar2.b1 = 8;
                } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || rsaVar2.w0()))) {
                    rsaVar2.b1 = 8;
                } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
                    if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                        int i20 = iArr2[i5];
                        i15 = -1;
                        if (i20 == -1 || i20 > 0) {
                            rsaVar2.b1 = i5;
                        }
                    } else {
                        i15 = -1;
                    }
                    if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i19 = iArr2[5]) == i15 || i19 > 0)) {
                        rsaVar2.b1 = 5;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i18 = iArr2[3]) == i15 || i18 > 0)) {
                        rsaVar2.b1 = 3;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i17 = iArr2[4]) == i15 || i17 > 0)) {
                        rsaVar2.b1 = 4;
                    } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i16 = iArr2[2]) == i15 || i16 > 0)) {
                        rsaVar2.b1 = 2;
                    } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || rsaVar2.w0())) {
                        rsaVar2.b1 = rsaVar2.getInitialTab();
                    } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                        int i21 = -1;
                        if (i2 == -1 || j3 != 0) {
                            int i22 = 0;
                            while (true) {
                                int[] iArr3 = rsaVar2.a1;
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
                            rsaVar2.b1 = i22;
                        } else {
                            rsaVar2.b1 = i2;
                        }
                    } else {
                        rsaVar2.b1 = 14;
                    }
                } else {
                    rsaVar2.b1 = 14;
                }
                rsaVar2.X0(i2);
                rsaVar2.g1 = chatFull2;
                rsaVar2.h1 = userFull;
                if (chatFull2 != null) {
                    rsaVar2.f1 = -chatFull2.migrated_from_chat_id;
                }
                j2 = j;
                rsaVar2.m1 = j2;
                i6 = 0;
                while (true) {
                    gsaVarArr = rsaVar2.w1;
                    if (i6 < gsaVarArr.length) {
                        break;
                    }
                    gsaVarArr[i6] = new gsa();
                    rsaVar2.w1[i6].j[0] = si3.B(rsaVar2.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
                    rsaVar2.w1[i6].j[1] = Integer.MAX_VALUE;
                    rsaVar2.L(i6);
                    if (rsaVar2.f1 != 0 && rsaVar2.g1 != null && rsaVar2.w1[i6].b[1].size() == 0) {
                        gsa gsaVar = rsaVar2.w1[i6];
                        gsaVar.j[1] = rsaVar2.g1.migrated_from_max_id;
                        gsaVar.i[1] = false;
                    }
                    i6++;
                }
                rsaVar2.y1 = eVar;
                rsaVar2.H = eVar.getActionBar();
                rsaVar2.I = eVar.getSimpleActionBar();
                rsaVar2.p1[0] = rsaVar2.d1() > 0 ? hoa.p1 : rsaVar2.d1();
                rsaVar2.p1[1] = rsaVar2.d1() > 0 ? hoa.q1 : rsaVar2.d1();
                sv7 notificationCenter = eVar.getNotificationCenter();
                notificationCenter.getClass();
                q9d q9dVar = new q9d(notificationCenter, rsaVar2);
                q9dVar.b(sv7.X);
                q9dVar.b(sv7.v);
                q9dVar.b(1);
                q9dVar.b(sv7.J);
                q9dVar.b(sv7.h2);
                q9dVar.b(sv7.i2);
                q9dVar.b(sv7.j2);
                q9dVar.b(sv7.C5);
                q9dVar.b(sv7.A5);
                q9dVar.b(sv7.i3);
                q9dVar.b(sv7.j3);
                q9dVar.b(sv7.r);
                q9dVar.b(sv7.J3);
                q9dVar.b(sv7.a4);
                q9dVar.b(sv7.h1);
                rsaVar2.K1 = q9dVar;
                for (i7 = 0; i7 < 10; i7++) {
                    if (i2 == 4) {
                        hqa hqaVar = new hqa(rsaVar2, context, aybVar);
                        hqaVar.U.b();
                        rsaVar2.J0.add(hqaVar);
                    }
                }
                rsaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
                rsaVar2.Y0 = false;
                rsaVar2.Z0 = null;
                jqaVar = rsaVar2.M0;
                if (jqaVar != null) {
                    jqaVar.g(false);
                }
                rsaVar2.X0 = false;
                Drawable drawable = context.getResources().getDrawable(R.drawable.photos_header_shadow);
                rsaVar2.B0 = drawable;
                gzb.x(rsaVar2, drawable, eyb.V6, aybVar, PorterDuff.Mode.MULTIPLY);
                mqa mqaVar = rsaVar2.L0;
                int currentTabId = mqaVar == null ? mqaVar.getCurrentTabId() : i2;
                mqa mqaVar2 = new mqa(rsaVar2, context, rsaVar2.I1);
                i8 = rsaVar2.b1;
                if (i8 != -1) {
                    mqaVar2.setInitialTabId(i8);
                    rsaVar2.b1 = -1;
                }
                mqaVar2.c0 = (short) 320;
                int i24 = eyb.oi;
                int i25 = eyb.ni;
                mqaVar2.M = i24;
                mqaVar2.N = i25;
                mqaVar2.updateColors();
                mqaVar2.setUseMinimalWidth(true);
                mqaVar2.setDelegate(new oqa(rsaVar2));
                rsaVar2.L0 = mqaVar2;
                for (i9 = 1; i9 >= 0; i9--) {
                    rsaVar2.c1[i9].clear();
                }
                rsaVar2.d1 = 0;
                rsaVar2.Q0.clear();
                csaVar = rsaVar2.U;
                if (csaVar != null) {
                    csaVar.x.clear();
                }
                if (rsaVar2 instanceof bl5) {
                    cva cvaVar2 = rsaVar2.I;
                    if (cvaVar2 != null) {
                        iva D = cvaVar2.D();
                        a = D.a(0, R.drawable.outline_header_search);
                        if (!rsaVar2.n0() && !rsaVar2.u0()) {
                            jva a2 = D.a(0, R.drawable.ic_ab_other);
                            rsaVar2.J = a2;
                            a2.setContentDescription(ii6.L0(2131754834));
                            a2.Y(false, false);
                        }
                        f = 10.0f;
                    } else {
                        s6 x = rsaVar2.H.x();
                        x.addOnLayoutChangeListener(new nqa(rsaVar2));
                        f = 10.0f;
                        if (rsaVar2.m1 == rsaVar2.y1.getUserConfig().e() && (rsaVar2.y1 instanceof xs6) && rsaVar2.s()) {
                            rsaVar2.p0 = x.a(11, R.drawable.outline_header_search);
                        }
                        a = x.a(0, 0);
                    }
                    t7 K = a.M().K(new uqa(rsaVar2));
                    rsaVar2.q0 = K;
                    jqa jqaVar2 = rsaVar2.M0;
                    K.setSearchFieldHint(ii6.L0((jqaVar2 != null && jqaVar2.a() && rsaVar2.getSelectedTab() == 11) ? 2131745508 : 2131745476));
                    K.setContentDescription(ii6.M0(2131745476, "Search"));
                    if (rsaVar2.I != null) {
                        ((jva) K).Y(false, false);
                    } else {
                        K.setTranslationY(bm.M(f));
                        rsaVar2.setSearchItemVisibility(rsaVar2.w0() ? 8 : 4);
                    }
                } else {
                    f = 10.0f;
                }
                ImageView imageView = new ImageView(context);
                rsaVar2.u0 = imageView;
                imageView.setContentDescription(ii6.M0(2131754834, "AccDescrMoreOptions"));
                imageView.setTranslationY(bm.M(f));
                imageView.setVisibility(4);
                if (rsaVar2.I == null || rsaVar2.n0() || rsaVar2.u0()) {
                    f2 = 2.0f;
                    aybVar2 = aybVar;
                } else {
                    rsaVar2.H.addView(imageView, j3f.e(48, 56, 85));
                    hb9 hb9Var = new hb9(context);
                    rsaVar2.v0 = hb9Var;
                    hb9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    hb9Var.e(R.raw.options_to_search, 24, 24);
                    hb9Var.getAnimatedDrawable().G *= 2.0f;
                    hb9Var.getAnimatedDrawable().h = true;
                    f2 = 2.0f;
                    aybVar2 = aybVar;
                    gzb.s(hb9Var, eyb.s8, aybVar2, PorterDuff.Mode.SRC_IN);
                    hb9Var.setVisibility(8);
                    rsaVar2.H.addView(hb9Var, j3f.e(48, 56, 85));
                }
                imageView.setOnClickListener(new qoa(rsaVar2, (byte) 0));
                jvaVar = rsaVar2.J;
                if (jvaVar != null) {
                    jvaVar.setOnClickListener(new qoa(rsaVar2, (byte) 1));
                }
                t7Var = rsaVar2.q0;
                if (t7Var != null && rsaVar2.I == null) {
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    int i26 = eyb.A6;
                    gzb.X(searchField, i26, aybVar2);
                    gzb.D(searchField, eyb.Bj, aybVar2);
                    gzb.v(searchField, i26, aybVar2);
                }
                rsaVar2.A0 = (byte) 0;
                LinearLayout linearLayout = new LinearLayout(context);
                rsaVar2.E0 = linearLayout;
                linearLayout.setAlpha(0.0f);
                linearLayout.setClickable(true);
                linearLayout.setVisibility(4);
                ImageView imageView2 = new ImageView(context);
                rsaVar2.F0 = imageView2;
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                pe0 pe0Var = new pe0(true);
                rsaVar2.G0 = pe0Var;
                imageView2.setImageDrawable(pe0Var);
                int i27 = eyb.s8;
                pe0Var.a(rsaVar2.e0(i27));
                int i28 = eyb.t8;
                gzb.R(imageView2, eyb.b0(rsaVar2.e0(i28), 1), null, gzb.M(i28), aybVar2);
                imageView2.setContentDescription(ii6.M0(2131752000, "Close"));
                linearLayout.addView(imageView2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
                rsaVar2.Q0.add(imageView2);
                imageView2.setOnClickListener(new qoa(rsaVar2, (byte) 2));
                NumberTextView numberTextView = new NumberTextView(context);
                rsaVar2.D0 = numberTextView;
                numberTextView.setTextSize(18);
                numberTextView.setTypeface(bm.o());
                numberTextView.setTextColor(rsaVar2.e0(i27));
                linearLayout.addView(numberTextView, j3f.m(1.0f, 0, -1, 18, 0, 0));
                rsaVar2.Q0.add(numberTextView);
                if (!si3.B(rsaVar2.m1)) {
                    if (!rsaVar2.w0()) {
                        rsaVar2.x0 = rsaVar2.G(context, sv7.m1, R.drawable.msg_message, ii6.L0(2131754873));
                        rsaVar2.w0 = rsaVar2.G(context, 100, R.drawable.msg_forward, ii6.L0(2131750541));
                    }
                    t7 G = rsaVar2.G(context, sv7.n1, R.drawable.msg_pin, ii6.L0(2131746887));
                    rsaVar2.y0 = G;
                    G.setVisibility(8);
                    t7 G2 = rsaVar2.G(context, sv7.o1, R.drawable.msg_unpin, ii6.L0(2131743402));
                    rsaVar2.z0 = G2;
                    G2.setVisibility(8);
                    rsaVar2.J1();
                }
                rsaVar2.o0 = rsaVar2.G(context, 101, R.drawable.msg_delete, ii6.M0(2131751557, "Delete"));
                rsaVar2.K = new wqa(rsaVar2, context);
                rsaVar2.L = new lsa(rsaVar2, context);
                rsaVar2.N = new esa(rsaVar2, context, 1);
                rsaVar2.O = new esa(rsaVar2, context, 2);
                rsaVar2.P = new esa(rsaVar2, context, 4);
                rsaVar2.Q = new asa(rsaVar2, context, rsaVar2.y1.getCurrentAccount(), rsaVar2.y1.getResourceProvider());
                rsaVar2.R = new gra(rsaVar2, context);
                rsaVar2.j0 = new mra(rsaVar2, context, 1);
                rsaVar2.k0 = new mra(rsaVar2, context, 4);
                rsaVar2.l0 = new mra(rsaVar2, context, 3);
                rsaVar2.m0 = new jra(rsaVar2, context);
                rsaVar2.S = new era(rsaVar2, context);
                rsaVar2.T = new cra(rsaVar2, context);
                rsaVar2.U = new csa(rsaVar2, context);
                rsaVar2.V = new dsa(rsaVar2, context);
                if (!rsaVar2.w0() && !rsaVar2.k0() && rsaVar2.G == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", rsaVar2.y1.getUserConfig().e());
                    bundle.putInt("chatMode", 3);
                    xqa xqaVar = new xqa(rsaVar2, context, rsaVar2.y1.getParentLayout(), bundle);
                    rsaVar2.W = xqaVar;
                    long j4 = rsaVar2.m1;
                    ow1 ow1Var = xqaVar.a;
                    ow1Var.s4 = j4;
                    ow1Var.sb = true;
                    xqaVar.setClipToOutline(true);
                    xqaVar.setOutlineProvider(new yqa());
                }
                dra draVar = new dra(rsaVar2, context);
                rsaVar2.d0 = draVar;
                if (rsaVar2.G == 0) {
                    draVar.e = arrayList;
                    draVar.d = currentTabId != 7 ? null : chatFull2;
                }
                rsaVar2.f0 = new zqa(rsaVar2, context);
                rsaVar2.e0 = new z06(new ara(rsaVar2));
                rsaVar2.g0 = new osa(rsaVar2, context, false);
                rsaVar2.h0 = new kpa(rsaVar2, context);
                rsaVar2.i0 = new osa(rsaVar2, context, true);
                rsaVar2.M = new fsa(rsaVar2, context);
                o0 = rsaVar2.o0();
                e eVar2 = rsaVar2.y1;
                if (!o0) {
                    rsaVar2.a0 = new lpa(rsaVar2, context, eVar2, rsaVar2.m1);
                } else if ((eVar2 instanceof ProfileActivity) && (cvaVar = rsaVar2.I) != null) {
                    fva C = cvaVar.C(1592593678, ii6.L0(2131745586), null, null);
                    rsaVar2.P1 = C;
                    C.a(true, false);
                    C.c(false, false);
                }
                if ((rsaVar2.y1 instanceof ProfileActivity) && rsaVar2.t0 == null && rsaVar2.P1 == null && rsaVar2.H != null) {
                    TextView textView = new TextView(context);
                    rsaVar2.t0 = textView;
                    textView.setText(ii6.L0(2131745586).toUpperCase());
                    textView.setTypeface(bm.o());
                    int i29 = eyb.xi;
                    gzb.X(textView, i29, aybVar2);
                    textView.setTextSize(1, 15.0f);
                    textView.setGravity(17);
                    gzb.R(textView, eyb.b0(eyb.p1(0.15f, rsaVar2.e0(i29)), 3), null, gzb.K(0.15f, i29), aybVar2);
                    textView.setPadding(bm.M(19.0f), 0, bm.M(19.0f), 0);
                    rsaVar2.H.addView(textView, j3f.e(-2, 56, 85));
                    textView.setOnClickListener(new qoa(rsaVar2, (byte) 3));
                    textView.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setScaleX(0.4f);
                    textView.setScaleY(0.4f);
                }
                if (rsaVar2.y1 instanceof ProfileActivity) {
                    aybVar3 = aybVar2;
                    tm0Var2 = tm0Var3;
                } else {
                    e eVar3 = rsaVar2.y1;
                    ayb aybVar4 = aybVar2;
                    tm0 tm0Var4 = tm0Var3;
                    mpa mpaVar = new mpa(rsaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) rsaVar2.y1).a(), aybVar4, tm0Var4);
                    aybVar3 = aybVar4;
                    rsaVar2.b0 = mpaVar;
                    tm0 tm0Var5 = rsaVar2.f2;
                    if (tm0Var5 != null) {
                        mpaVar.k(tm0Var5, rsaVar2.g2);
                    }
                    rsaVar2.K1();
                    rsaVar2.c0 = new qpa(rsaVar2, context, rsaVar2.getStoriesController().A(rsaVar2.m1, true), new ppa(rsaVar2, context, eVar, aybVar3), aybVar3);
                    tm0Var2 = tm0Var4;
                }
                rsaVar2.setWillNotDraw(false);
                i10 = 0;
                i11 = -1;
                i12 = 0;
                while (true) {
                    lraVarArr = rsaVar2.n0;
                    if (i12 < lraVarArr.length) {
                        break;
                    }
                    if (i12 == 0 && (lraVar = lraVarArr[i12]) != null && (spaVar2 = lraVar.x) != null) {
                        i11 = spaVar2.K0();
                        if (i11 != rsaVar2.n0[i12].x.A() - 1) {
                            of9 of9Var = (of9) rsaVar2.n0[i12].h.M(i11);
                            if (of9Var != null) {
                                i10 = of9Var.a.getTop();
                            } else {
                                i11 = -1;
                            }
                        } else {
                            i13 = i10;
                            i14 = -1;
                            rpa rpaVar = new rpa(rsaVar2, context);
                            rsaVar2.addView(rpaVar, j3f.d(-1, -1.0f, 51, 0.0f, rsaVar2.M0(), 0.0f, 0.0f));
                            if (i12 == 1) {
                                rpaVar.setTranslationX(bm.q.x);
                            }
                            rsaVar2.n0[i12] = rpaVar;
                            rpaVar.O = aybVar3;
                            spaVar = new spa(rsaVar2, rpaVar);
                            rpaVar.x = spaVar;
                            spaVar.O = new tpa(rsaVar2, rpaVar);
                            rsaVar2.n0[i12].d = new ve3();
                            rsaVar2.n0[i12].d.n(280L);
                            rsaVar2.n0[i12].d.o(f73.h);
                            lra lraVar2 = rsaVar2.n0[i12];
                            lraVar2.d.m = false;
                            lraVar2.h = new upa(rsaVar2, context, aybVar3, rpaVar, spaVar);
                            rsaVar2.n0[i12].h.setFastScrollEnabled(1);
                            rsaVar2.n0[i12].h.setScrollingTouchSlop(1);
                            rsaVar2.n0[i12].h.setPinnedSectionOffsetY(-bm.M(f2));
                            rsaVar2.n0[i12].h.setPadding(0, bm.M(54.0f), 0, 0);
                            rsaVar2.n0[i12].h.setItemAnimator(null);
                            rsaVar2.n0[i12].h.setClipToPadding(false);
                            rsaVar2.n0[i12].h.setSectionsType(2);
                            rsaVar2.n0[i12].h.setLayoutManager(spaVar);
                            lra lraVar3 = rsaVar2.n0[i12];
                            lraVar3.addView(lraVar3.h, j3f.c(-1.0f, -1));
                            rsaVar2.n0[i12].n = new kra(context);
                            lra lraVar4 = rsaVar2.n0[i12];
                            kra kraVar = lraVar4.n;
                            vpa vpaVar = new vpa(rsaVar2);
                            lraVar4.r = vpaVar;
                            kraVar.setLayoutManager(vpaVar);
                            lra lraVar5 = rsaVar2.n0[i12];
                            lraVar5.addView(lraVar5.n, j3f.c(-1.0f, -1));
                            rsaVar2.n0[i12].n.setVisibility(8);
                            rsaVar2.n0[i12].n.i(new xpa(rpaVar));
                            rsaVar2.n0[i12].h.i(new ypa(rsaVar2, rpaVar));
                            aybVar3 = aybVar;
                            rsaVar2.n0[i12].h.setOnItemClickListener(new xp1(rsaVar2, rpaVar, context, j2, aybVar3, (byte) 2));
                            rsaVar2.n0[i12].h.setOnScrollListener(new bqa(rsaVar2, rpaVar, spaVar));
                            rsaVar2.n0[i12].h.setOnItemLongClickListener(new cqa(rsaVar2, rpaVar));
                            if (i12 == 0 && i14 != -1) {
                                spaVar.g1(i14, i13);
                            }
                            lra lraVar6 = rsaVar2.n0[i12];
                            lraVar6.y = new dqa(context, lraVar6.h);
                            rsaVar2.n0[i12].y.setVisibility(8);
                            lra lraVar7 = rsaVar2.n0[i12];
                            lraVar7.h.J0(lraVar7.y, j3f.c(-1.0f, -1));
                            rsaVar2.n0[i12].s = new eqa(rsaVar2, context, aybVar3, rpaVar);
                            eqa eqaVar = rsaVar2.n0[i12].s;
                            eqaVar.x = false;
                            eqaVar.setClipToOutline(true);
                            rsaVar2.n0[i12].s.setOutlineProvider(new fqa());
                            if (i12 == 0) {
                                rsaVar2.n0[i12].setVisibility(8);
                            }
                            lra lraVar8 = rsaVar2.n0[i12];
                            lraVar8.w = new gqa(rsaVar2, context, lraVar8.s, aybVar3);
                            rsaVar2.n0[i12].w.d(8, false);
                            rsaVar2.n0[i12].w.setAnimateLayoutChange(true);
                            rsaVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(rsaVar2, (byte) 11));
                            lra lraVar9 = rsaVar2.n0[i12];
                            lraVar9.addView(lraVar9.w, j3f.c(-1.0f, -1));
                            rsaVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
                            rsaVar2.n0[i12].w.e(true, false);
                            rsaVar2.n0[i12].w.d.setText(ii6.M0(2131747813, "NoResult"));
                            rsaVar2.n0[i12].w.f.setVisibility(8);
                            rsaVar2.n0[i12].w.e.setText(ii6.L0(2131745447));
                            rsaVar2.n0[i12].w.f.setVisibility(8);
                            lra lraVar10 = rsaVar2.n0[i12];
                            lraVar10.w.addView(lraVar10.s, j3f.d(-1, -1.0f, sv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                            lra lraVar11 = rsaVar2.n0[i12];
                            lraVar11.h.setEmptyView(lraVar11.w);
                            rsaVar2.n0[i12].h.w1(0, true);
                            lra lraVar12 = rsaVar2.n0[i12];
                            lraVar12.E = new l27(lraVar12.h, lraVar12.x);
                            i12++;
                            j2 = j;
                            i10 = i13;
                            i11 = i14;
                        }
                    }
                    i13 = i10;
                    i14 = i11;
                    rpa rpaVar2 = new rpa(rsaVar2, context);
                    rsaVar2.addView(rpaVar2, j3f.d(-1, -1.0f, 51, 0.0f, rsaVar2.M0(), 0.0f, 0.0f));
                    if (i12 == 1) {
                    }
                    rsaVar2.n0[i12] = rpaVar2;
                    rpaVar2.O = aybVar3;
                    spaVar = new spa(rsaVar2, rpaVar2);
                    rpaVar2.x = spaVar;
                    spaVar.O = new tpa(rsaVar2, rpaVar2);
                    rsaVar2.n0[i12].d = new ve3();
                    rsaVar2.n0[i12].d.n(280L);
                    rsaVar2.n0[i12].d.o(f73.h);
                    lra lraVar22 = rsaVar2.n0[i12];
                    lraVar22.d.m = false;
                    lraVar22.h = new upa(rsaVar2, context, aybVar3, rpaVar2, spaVar);
                    rsaVar2.n0[i12].h.setFastScrollEnabled(1);
                    rsaVar2.n0[i12].h.setScrollingTouchSlop(1);
                    rsaVar2.n0[i12].h.setPinnedSectionOffsetY(-bm.M(f2));
                    rsaVar2.n0[i12].h.setPadding(0, bm.M(54.0f), 0, 0);
                    rsaVar2.n0[i12].h.setItemAnimator(null);
                    rsaVar2.n0[i12].h.setClipToPadding(false);
                    rsaVar2.n0[i12].h.setSectionsType(2);
                    rsaVar2.n0[i12].h.setLayoutManager(spaVar);
                    lra lraVar32 = rsaVar2.n0[i12];
                    lraVar32.addView(lraVar32.h, j3f.c(-1.0f, -1));
                    rsaVar2.n0[i12].n = new kra(context);
                    lra lraVar42 = rsaVar2.n0[i12];
                    kra kraVar2 = lraVar42.n;
                    vpa vpaVar2 = new vpa(rsaVar2);
                    lraVar42.r = vpaVar2;
                    kraVar2.setLayoutManager(vpaVar2);
                    lra lraVar52 = rsaVar2.n0[i12];
                    lraVar52.addView(lraVar52.n, j3f.c(-1.0f, -1));
                    rsaVar2.n0[i12].n.setVisibility(8);
                    rsaVar2.n0[i12].n.i(new xpa(rpaVar2));
                    rsaVar2.n0[i12].h.i(new ypa(rsaVar2, rpaVar2));
                    aybVar3 = aybVar;
                    rsaVar2.n0[i12].h.setOnItemClickListener(new xp1(rsaVar2, rpaVar2, context, j2, aybVar3, (byte) 2));
                    rsaVar2.n0[i12].h.setOnScrollListener(new bqa(rsaVar2, rpaVar2, spaVar));
                    rsaVar2.n0[i12].h.setOnItemLongClickListener(new cqa(rsaVar2, rpaVar2));
                    if (i12 == 0) {
                        spaVar.g1(i14, i13);
                    }
                    lra lraVar62 = rsaVar2.n0[i12];
                    lraVar62.y = new dqa(context, lraVar62.h);
                    rsaVar2.n0[i12].y.setVisibility(8);
                    lra lraVar72 = rsaVar2.n0[i12];
                    lraVar72.h.J0(lraVar72.y, j3f.c(-1.0f, -1));
                    rsaVar2.n0[i12].s = new eqa(rsaVar2, context, aybVar3, rpaVar2);
                    eqa eqaVar2 = rsaVar2.n0[i12].s;
                    eqaVar2.x = false;
                    eqaVar2.setClipToOutline(true);
                    rsaVar2.n0[i12].s.setOutlineProvider(new fqa());
                    if (i12 == 0) {
                    }
                    lra lraVar82 = rsaVar2.n0[i12];
                    lraVar82.w = new gqa(rsaVar2, context, lraVar82.s, aybVar3);
                    rsaVar2.n0[i12].w.d(8, false);
                    rsaVar2.n0[i12].w.setAnimateLayoutChange(true);
                    rsaVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(rsaVar2, (byte) 11));
                    lra lraVar92 = rsaVar2.n0[i12];
                    lraVar92.addView(lraVar92.w, j3f.c(-1.0f, -1));
                    rsaVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
                    rsaVar2.n0[i12].w.e(true, false);
                    rsaVar2.n0[i12].w.d.setText(ii6.M0(2131747813, "NoResult"));
                    rsaVar2.n0[i12].w.f.setVisibility(8);
                    rsaVar2.n0[i12].w.e.setText(ii6.L0(2131745447));
                    rsaVar2.n0[i12].w.f.setVisibility(8);
                    lra lraVar102 = rsaVar2.n0[i12];
                    lraVar102.w.addView(lraVar102.s, j3f.d(-1, -1.0f, sv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    lra lraVar112 = rsaVar2.n0[i12];
                    lraVar112.h.setEmptyView(lraVar112.w);
                    rsaVar2.n0[i12].h.w1(0, true);
                    lra lraVar122 = rsaVar2.n0[i12];
                    lraVar122.E = new l27(lraVar122.h, lraVar122.x);
                    i12++;
                    j2 = j;
                    i10 = i13;
                    i11 = i14;
                }
                view = rsaVar2.c0;
                if (view != null) {
                    rsaVar2.addView(view, j3f.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
                }
                lm1 lm1Var = new lm1(context);
                rsaVar2.N0 = lm1Var;
                lm1Var.d0((int) (System.currentTimeMillis() / 1000), false, false);
                lm1Var.setAlpha(0.0f);
                lm1Var.setOverrideBackgroundColor(eyb.hd);
                lm1Var.setTranslationY(-bm.M(48.0f));
                rsaVar2.addView(lm1Var, j3f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
                for (lra lraVar13 : rsaVar2.n0) {
                    lf9 fastScroll = lraVar13.h.getFastScroll();
                    if (fastScroll != null) {
                        fastScroll.a(tm0Var2, rsaVar2.I != null ? s4e.l(aybVar3) : s4e.n(aybVar3));
                    }
                }
                if (rsaVar2.I()) {
                    xm0 l = rsaVar2.I != null ? s4e.l(aybVar3) : s4e.n(aybVar3);
                    rm3 rm3Var = new rm3(context);
                    rsaVar2.S0 = rm3Var;
                    int M = bm.M(11.0f);
                    int i30 = B2;
                    rm3Var.setPadding(M, i30, bm.M(11.0f), i30);
                    rm0 b = tm0Var2.b(rm3Var, l);
                    b.s(bm.M(24.0f));
                    b.r(bm.M(7.0f));
                    rm3Var.setBlurredBackground(b);
                    FrameLayout frameLayout = new FrameLayout(context);
                    rsaVar2.T0 = frameLayout;
                    rm3Var.addView(frameLayout);
                    rm3Var.j(frameLayout, true, false);
                    rm3Var.setOnAnimatedHeightChangedListener(new poa(rsaVar2, (byte) 1));
                    iqa iqaVar = new iqa(rsaVar2, context, eVar, this, aybVar3);
                    rsaVar2.U0 = iqaVar;
                    frameLayout.addView(iqaVar);
                    rm3Var.setCallFragmentContextView(iqaVar);
                    rsaVar2.addView(rm3Var, j3f.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
                    iqaVar.setDelegate(new roa(rsaVar2));
                    rm0 b2 = tm0Var2.b(rsaVar2.L0, l);
                    dt8.s(b2, bm.M(18.0f), 6.666f);
                    rsaVar2.L0.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
                    rsaVar2.L0.setClipToPadding(false);
                    rsaVar2.L0.setBackground(null);
                    rsaVar2.L0.setBlurredBackground(b2);
                    rsaVar2.L0.setOpen(false);
                    rsaVar2.addView(rsaVar2.L0, j3f.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
                    Context context2 = rsaVar2.getContext();
                    e eVar4 = rsaVar2.y1;
                    jqa jqaVar3 = new jqa(rsaVar2, context2, eVar4, eVar4.getCurrentAccount(), rsaVar2.k0() ? 0L : rsaVar2.m1, aybVar);
                    rsa rsaVar3 = rsaVar2;
                    rsaVar3.M0 = jqaVar3;
                    jqaVar3.d(tm0Var2, l);
                    jqaVar3.setShown(0.0f);
                    rsaVar3.addView(jqaVar3, j3f.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
                    if (rsaVar3.I == null) {
                        rm0 b3 = tm0Var2.b(rsaVar3.E0, l);
                        dt8.s(b3, bm.M(18.0f), 6.666f);
                        rsaVar3.E0.setBackground(b3);
                        z = false;
                        rsaVar3.E0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                        rsaVar3.addView(rsaVar3.E0, j3f.e(-1, 50, 51));
                    } else {
                        z = false;
                    }
                    rsaVar3.p();
                    rsaVar = rsaVar3;
                    r9 = z;
                } else {
                    r9 = 0;
                    rsaVar = rsaVar2;
                }
                rsaVar.S1(r9);
                rsaVar.E1(r9);
                rsaVar.C(r9, r9);
                if (rsaVar.a1[r9] >= 0) {
                    rsaVar.K0(r9);
                }
                qpaVar = rsaVar.c0;
                if (qpaVar != null || i3 <= 0) {
                }
                qpaVar.setInitialTabId(i3);
                return;
            }
            profileTab = chatFull2.main_tab;
        }
        i5 = 1;
        if (i2 != 14) {
        }
        rsaVar2.b1 = i2;
        rsaVar2.X0(i2);
        rsaVar2.g1 = chatFull2;
        rsaVar2.h1 = userFull;
        if (chatFull2 != null) {
        }
        j2 = j;
        rsaVar2.m1 = j2;
        i6 = 0;
        while (true) {
            gsaVarArr = rsaVar2.w1;
            if (i6 < gsaVarArr.length) {
            }
            i6++;
        }
        rsaVar2.y1 = eVar;
        rsaVar2.H = eVar.getActionBar();
        rsaVar2.I = eVar.getSimpleActionBar();
        rsaVar2.p1[0] = rsaVar2.d1() > 0 ? hoa.p1 : rsaVar2.d1();
        rsaVar2.p1[1] = rsaVar2.d1() > 0 ? hoa.q1 : rsaVar2.d1();
        sv7 notificationCenter2 = eVar.getNotificationCenter();
        notificationCenter2.getClass();
        q9d q9dVar2 = new q9d(notificationCenter2, rsaVar2);
        q9dVar2.b(sv7.X);
        q9dVar2.b(sv7.v);
        q9dVar2.b(1);
        q9dVar2.b(sv7.J);
        q9dVar2.b(sv7.h2);
        q9dVar2.b(sv7.i2);
        q9dVar2.b(sv7.j2);
        q9dVar2.b(sv7.C5);
        q9dVar2.b(sv7.A5);
        q9dVar2.b(sv7.i3);
        q9dVar2.b(sv7.j3);
        q9dVar2.b(sv7.r);
        q9dVar2.b(sv7.J3);
        q9dVar2.b(sv7.a4);
        q9dVar2.b(sv7.h1);
        rsaVar2.K1 = q9dVar2;
        while (i7 < 10) {
        }
        rsaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        rsaVar2.Y0 = false;
        rsaVar2.Z0 = null;
        jqaVar = rsaVar2.M0;
        if (jqaVar != null) {
        }
        rsaVar2.X0 = false;
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.photos_header_shadow);
        rsaVar2.B0 = drawable2;
        gzb.x(rsaVar2, drawable2, eyb.V6, aybVar, PorterDuff.Mode.MULTIPLY);
        mqa mqaVar3 = rsaVar2.L0;
        if (mqaVar3 == null) {
        }
        mqa mqaVar22 = new mqa(rsaVar2, context, rsaVar2.I1);
        i8 = rsaVar2.b1;
        if (i8 != -1) {
        }
        mqaVar22.c0 = (short) 320;
        int i242 = eyb.oi;
        int i252 = eyb.ni;
        mqaVar22.M = i242;
        mqaVar22.N = i252;
        mqaVar22.updateColors();
        mqaVar22.setUseMinimalWidth(true);
        mqaVar22.setDelegate(new oqa(rsaVar2));
        rsaVar2.L0 = mqaVar22;
        while (i9 >= 0) {
        }
        rsaVar2.d1 = 0;
        rsaVar2.Q0.clear();
        csaVar = rsaVar2.U;
        if (csaVar != null) {
        }
        if (rsaVar2 instanceof bl5) {
        }
        ImageView imageView3 = new ImageView(context);
        rsaVar2.u0 = imageView3;
        imageView3.setContentDescription(ii6.M0(2131754834, "AccDescrMoreOptions"));
        imageView3.setTranslationY(bm.M(f));
        imageView3.setVisibility(4);
        if (rsaVar2.I == null) {
        }
        f2 = 2.0f;
        aybVar2 = aybVar;
        imageView3.setOnClickListener(new qoa(rsaVar2, (byte) 0));
        jvaVar = rsaVar2.J;
        if (jvaVar != null) {
        }
        t7Var = rsaVar2.q0;
        if (t7Var != null) {
            EditTextBoldCursor searchField2 = t7Var.getSearchField();
            int i262 = eyb.A6;
            gzb.X(searchField2, i262, aybVar2);
            gzb.D(searchField2, eyb.Bj, aybVar2);
            gzb.v(searchField2, i262, aybVar2);
        }
        rsaVar2.A0 = (byte) 0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        rsaVar2.E0 = linearLayout2;
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setClickable(true);
        linearLayout2.setVisibility(4);
        ImageView imageView22 = new ImageView(context);
        rsaVar2.F0 = imageView22;
        imageView22.setScaleType(ImageView.ScaleType.CENTER);
        pe0 pe0Var2 = new pe0(true);
        rsaVar2.G0 = pe0Var2;
        imageView22.setImageDrawable(pe0Var2);
        int i272 = eyb.s8;
        pe0Var2.a(rsaVar2.e0(i272));
        int i282 = eyb.t8;
        gzb.R(imageView22, eyb.b0(rsaVar2.e0(i282), 1), null, gzb.M(i282), aybVar2);
        imageView22.setContentDescription(ii6.M0(2131752000, "Close"));
        linearLayout2.addView(imageView22, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
        rsaVar2.Q0.add(imageView22);
        imageView22.setOnClickListener(new qoa(rsaVar2, (byte) 2));
        NumberTextView numberTextView2 = new NumberTextView(context);
        rsaVar2.D0 = numberTextView2;
        numberTextView2.setTextSize(18);
        numberTextView2.setTypeface(bm.o());
        numberTextView2.setTextColor(rsaVar2.e0(i272));
        linearLayout2.addView(numberTextView2, j3f.m(1.0f, 0, -1, 18, 0, 0));
        rsaVar2.Q0.add(numberTextView2);
        if (!si3.B(rsaVar2.m1)) {
        }
        rsaVar2.o0 = rsaVar2.G(context, 101, R.drawable.msg_delete, ii6.M0(2131751557, "Delete"));
        rsaVar2.K = new wqa(rsaVar2, context);
        rsaVar2.L = new lsa(rsaVar2, context);
        rsaVar2.N = new esa(rsaVar2, context, 1);
        rsaVar2.O = new esa(rsaVar2, context, 2);
        rsaVar2.P = new esa(rsaVar2, context, 4);
        rsaVar2.Q = new asa(rsaVar2, context, rsaVar2.y1.getCurrentAccount(), rsaVar2.y1.getResourceProvider());
        rsaVar2.R = new gra(rsaVar2, context);
        rsaVar2.j0 = new mra(rsaVar2, context, 1);
        rsaVar2.k0 = new mra(rsaVar2, context, 4);
        rsaVar2.l0 = new mra(rsaVar2, context, 3);
        rsaVar2.m0 = new jra(rsaVar2, context);
        rsaVar2.S = new era(rsaVar2, context);
        rsaVar2.T = new cra(rsaVar2, context);
        rsaVar2.U = new csa(rsaVar2, context);
        rsaVar2.V = new dsa(rsaVar2, context);
        if (!rsaVar2.w0()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", rsaVar2.y1.getUserConfig().e());
            bundle2.putInt("chatMode", 3);
            xqa xqaVar2 = new xqa(rsaVar2, context, rsaVar2.y1.getParentLayout(), bundle2);
            rsaVar2.W = xqaVar2;
            long j42 = rsaVar2.m1;
            ow1 ow1Var2 = xqaVar2.a;
            ow1Var2.s4 = j42;
            ow1Var2.sb = true;
            xqaVar2.setClipToOutline(true);
            xqaVar2.setOutlineProvider(new yqa());
        }
        dra draVar2 = new dra(rsaVar2, context);
        rsaVar2.d0 = draVar2;
        if (rsaVar2.G == 0) {
        }
        rsaVar2.f0 = new zqa(rsaVar2, context);
        rsaVar2.e0 = new z06(new ara(rsaVar2));
        rsaVar2.g0 = new osa(rsaVar2, context, false);
        rsaVar2.h0 = new kpa(rsaVar2, context);
        rsaVar2.i0 = new osa(rsaVar2, context, true);
        rsaVar2.M = new fsa(rsaVar2, context);
        o0 = rsaVar2.o0();
        e eVar22 = rsaVar2.y1;
        if (!o0) {
        }
        if (rsaVar2.y1 instanceof ProfileActivity) {
            TextView textView2 = new TextView(context);
            rsaVar2.t0 = textView2;
            textView2.setText(ii6.L0(2131745586).toUpperCase());
            textView2.setTypeface(bm.o());
            int i292 = eyb.xi;
            gzb.X(textView2, i292, aybVar2);
            textView2.setTextSize(1, 15.0f);
            textView2.setGravity(17);
            gzb.R(textView2, eyb.b0(eyb.p1(0.15f, rsaVar2.e0(i292)), 3), null, gzb.K(0.15f, i292), aybVar2);
            textView2.setPadding(bm.M(19.0f), 0, bm.M(19.0f), 0);
            rsaVar2.H.addView(textView2, j3f.e(-2, 56, 85));
            textView2.setOnClickListener(new qoa(rsaVar2, (byte) 3));
            textView2.setVisibility(8);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.4f);
            textView2.setScaleY(0.4f);
        }
        if (rsaVar2.y1 instanceof ProfileActivity) {
        }
        rsaVar2.setWillNotDraw(false);
        i10 = 0;
        i11 = -1;
        i12 = 0;
        while (true) {
            lraVarArr = rsaVar2.n0;
            if (i12 < lraVarArr.length) {
            }
            lra lraVar822 = rsaVar2.n0[i12];
            lraVar822.w = new gqa(rsaVar2, context, lraVar822.s, aybVar3);
            rsaVar2.n0[i12].w.d(8, false);
            rsaVar2.n0[i12].w.setAnimateLayoutChange(true);
            rsaVar2.n0[i12].w.a.addOnLayoutChangeListener(new bm1(rsaVar2, (byte) 11));
            lra lraVar922 = rsaVar2.n0[i12];
            lraVar922.addView(lraVar922.w, j3f.c(-1.0f, -1));
            rsaVar2.n0[i12].w.setOnTouchListener(new y52((byte) 21));
            rsaVar2.n0[i12].w.e(true, false);
            rsaVar2.n0[i12].w.d.setText(ii6.M0(2131747813, "NoResult"));
            rsaVar2.n0[i12].w.f.setVisibility(8);
            rsaVar2.n0[i12].w.e.setText(ii6.L0(2131745447));
            rsaVar2.n0[i12].w.f.setVisibility(8);
            lra lraVar1022 = rsaVar2.n0[i12];
            lraVar1022.w.addView(lraVar1022.s, j3f.d(-1, -1.0f, sv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            lra lraVar1122 = rsaVar2.n0[i12];
            lraVar1122.h.setEmptyView(lraVar1122.w);
            rsaVar2.n0[i12].h.w1(0, true);
            lra lraVar1222 = rsaVar2.n0[i12];
            lraVar1222.E = new l27(lraVar1222.h, lraVar1222.x);
            i12++;
            j2 = j;
            i10 = i13;
            i11 = i14;
        }
        view = rsaVar2.c0;
        if (view != null) {
        }
        lm1 lm1Var2 = new lm1(context);
        rsaVar2.N0 = lm1Var2;
        lm1Var2.d0((int) (System.currentTimeMillis() / 1000), false, false);
        lm1Var2.setAlpha(0.0f);
        lm1Var2.setOverrideBackgroundColor(eyb.hd);
        lm1Var2.setTranslationY(-bm.M(48.0f));
        rsaVar2.addView(lm1Var2, j3f.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        while (r4 < r2) {
        }
        if (rsaVar2.I()) {
        }
        rsaVar.S1(r9);
        rsaVar.E1(r9);
        rsaVar.C(r9, r9);
        if (rsaVar.a1[r9] >= 0) {
        }
        qpaVar = rsaVar.c0;
        if (qpaVar != null) {
        }
    }

    public static wi H(int i, long j, ayb aybVar, Context context) {
        wi wiVar = new wi(context, aybVar);
        ImageView imageView = (ImageView) wiVar.d;
        TextView textView = (TextView) wiVar.c;
        if (i == 0) {
            if (si3.B(j)) {
                textView.setText(ii6.M0(2131747842, null));
                return wiVar;
            }
            textView.setText(ii6.M0(2131747844, null));
            return wiVar;
        }
        if (i == 1) {
            if (si3.B(j)) {
                textView.setText(ii6.M0(2131747803, null));
                return wiVar;
            }
            textView.setText(ii6.M0(2131747804, null));
            return wiVar;
        }
        if (i == 2) {
            if (si3.B(j)) {
                textView.setText(ii6.M0(2131747798, null));
                return wiVar;
            }
            textView.setText(ii6.M0(2131747799, null));
            return wiVar;
        }
        if (i == 3) {
            if (si3.B(j)) {
                textView.setText(ii6.M0(2131747800, null));
                return wiVar;
            }
            textView.setText(ii6.M0(2131747801, null));
            return wiVar;
        }
        if (i == 4) {
            if (si3.B(j)) {
                textView.setText(ii6.M0(2131747805, null));
                return wiVar;
            }
            textView.setText(ii6.M0(2131747806, null));
            return wiVar;
        }
        if (i == 5) {
            if (si3.B(j)) {
                textView.setText(ii6.M0(2131747802, null));
                return wiVar;
            }
            textView.setText(ii6.M0(2131747854, null));
            return wiVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(ii6.M0(2131747852, null));
            return wiVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return wiVar;
    }

    public static int S(View view) {
        if (view instanceof usa) {
            return ((usa) view).getMessageId();
        }
        if (view instanceof joa) {
            return ((joa) view).getMessage().f1();
        }
        if (view instanceof foa) {
            return ((foa) view).getMessage().f1();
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

    private osa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public cgb getStoriesController() {
        return mj7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(lra lraVar, gsa[] gsaVarArr, boolean z) {
        uy9 uy9Var;
        if (!z) {
            if (lraVar.G == null || (uy9Var = lraVar.H) == null) {
                return;
            }
            bm.r(uy9Var);
            lraVar.H.run();
            lraVar.H = null;
            lraVar.G = null;
            return;
        }
        if (hoa.r1 <= 0 || lraVar.G != null || lraVar.I || lraVar.h.getFastScroll() == null || !lraVar.h.getFastScroll().b0 || lraVar.h.getFastScroll().getVisibility() != 0 || gsaVarArr[0].e() < 50) {
            return;
        }
        int i = hoa.r1;
        int i2 = i - 1;
        if (i != i2) {
            hoa.r1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", hoa.r1).apply();
        }
        lraVar.I = true;
        Context context = lraVar.getContext();
        k09 k09Var = new k09(context, (byte) 7);
        TextView textView = new TextView(context);
        jo4.u(14.0f, 2131745042, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = eyb.ag;
        gzb.X(textView, i3, null);
        int M = bm.M(6.0f);
        int i4 = eyb.bg;
        ShapeDrawable Y = eyb.Y(M, eyb.v0(null, i4, false));
        czb M2 = gzb.M(i4);
        k09Var.setBackground(Y);
        gzb.j(k09Var, Y, M2, null, null);
        k09Var.addView(textView, j3f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        noa noaVar = new noa(context);
        noaVar.a = new Random();
        Paint paint = new Paint(1);
        noaVar.b = paint;
        Paint paint2 = new Paint(1);
        noaVar.c = paint2;
        noaVar.f = 1.0f;
        noaVar.h = 0.0f;
        paint.setColor(hp2.o(eyb.v0(null, i3, false), 76));
        paint2.setColor(eyb.v0(null, i3, false));
        Paint paint3 = new Paint();
        noaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, bm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        noaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        k09Var.addView(noaVar, j3f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        lraVar.G = k09Var;
        lraVar.addView(k09Var, j3f.c(-2.0f, -2));
        lraVar.G.setAlpha(0.0f);
        lraVar.G.setScaleX(0.8f);
        lraVar.G.setScaleY(0.8f);
        lraVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        lraVar.invalidate();
        uy9 uy9Var2 = new uy9((Object) lraVar, (Object) k09Var, (byte) 27);
        lraVar.H = uy9Var2;
        bm.g3(uy9Var2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        cva cvaVar = this.I;
        if (cvaVar != null) {
            cvaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(kra kraVar) {
        if (!this.h2 || kraVar == null) {
            return;
        }
        kraVar.k3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kraVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.j2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.k2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.k2;
            kraVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        fva fvaVar = this.P1;
        if (fvaVar != null) {
            fvaVar.c(z, true);
            return;
        }
        TextView textView = this.t0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new apa(this, z, b)).start();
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
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, upa] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(lra lraVar, eg9 eg9Var, ob6 ob6Var) {
        boolean z;
        int i;
        int i2;
        boolean[] zArr;
        fh9 M;
        boolean z3;
        bb7 bb7Var;
        ?? r4;
        vfb vfbVar;
        if (this.r1 || this.O1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (eg9Var.getFastScroll() == null || !eg9Var.getFastScroll().n || currentTimeMillis - lraVar.a >= 300) {
            lraVar.a = currentTimeMillis;
            if ((this.Y0 && this.X0 && lraVar.F != 11) || lraVar.F == 7) {
                return;
            }
            int K0 = ob6Var.K0();
            int abs = K0 == -1 ? 0 : Math.abs(ob6Var.M0() - K0) + 1;
            int b = eg9Var.getAdapter() == null ? 0 : eg9Var.getAdapter().b();
            int i3 = lraVar.F;
            byte b2 = 10;
            int[] iArr = this.p1;
            gsa[] gsaVarArr = this.w1;
            if (i3 == 0 || i3 == 1 || i3 == 2 || i3 == 4) {
                b = gsaVarArr[i3].d() + gsaVarArr[i3].a.size();
                gsa gsaVar = gsaVarArr[i3];
                z = false;
                if (gsaVar.h && gsaVar.e.size() > 2 && lraVar.F == 0 && gsaVarArr[i3].a.size() != 0) {
                    float f = i3 == 0 ? iArr[0] : 1;
                    int measuredHeight = (int) ((eg9Var.getMeasuredHeight() / (eg9Var.getMeasuredWidth() / f)) * f * 1.5f);
                    if (measuredHeight < 100) {
                        measuredHeight = 100;
                    }
                    if (measuredHeight < ((rra) gsaVarArr[i3].e.get(1)).b) {
                        measuredHeight = ((rra) gsaVarArr[i3].e.get(1)).b;
                    }
                    if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < gsaVarArr[i3].m && gsaVarArr[0].m - i > measuredHeight)) {
                        jy8 jy8Var = new jy8(this, i3, eg9Var, b2);
                        this.O1 = jy8Var;
                        bm.f3(jy8Var);
                        return;
                    }
                }
            } else {
                z = false;
            }
            int i4 = lraVar.F;
            if (i4 != 7) {
                boolean m0 = m0(i4);
                int i5 = lraVar.F;
                if (m0) {
                    osa A1 = A1(i5);
                    if (A1 == null || (vfbVar = A1.s) == null || K0 + abs <= vfbVar.i() - iArr[1]) {
                        return;
                    }
                    A1.Q();
                    return;
                }
                int i6 = 6;
                if (i5 == 6) {
                    if (abs > 0) {
                        era eraVar = this.S;
                        boolean z4 = eraVar.h;
                        ArrayList arrayList = eraVar.d;
                        if (z4 || eraVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                            return;
                        }
                        eraVar.E(((TLRPC.Chat) o40.h(1, arrayList)).id);
                        return;
                    }
                    return;
                }
                e eVar = this.y1;
                if (i5 == 11) {
                    ?? r2 = z;
                    int i7 = -1;
                    while (true) {
                        int childCount = lraVar.h.getChildCount();
                        r4 = lraVar.h;
                        if (r2 >= childCount) {
                            break;
                        }
                        View childAt = r4.getChildAt(r2);
                        lraVar.h.getClass();
                        i7 = Math.max(RecyclerView.T(childAt), i7);
                        r2++;
                    }
                    jg9 adapter = r4.getAdapter();
                    dsa dsaVar = this.V;
                    int i8 = i7 + 1;
                    if (adapter != dsaVar) {
                        if (i8 >= eVar.getMessagesController().F1().i.size()) {
                            eVar.getMessagesController().F1().g(z);
                            return;
                        }
                        return;
                    } else {
                        if (i8 < dsaVar.h.size() + dsaVar.e.size() || dsaVar.s || dsaVar.r) {
                            return;
                        }
                        dsaVar.r = true;
                        dsaVar.F();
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
                if (abs + K0 > b - b2 || gsaVarArr[i9].o) {
                    gsa gsaVar2 = gsaVarArr[i9];
                    if (!gsaVar2.g) {
                        if (i5 == 0) {
                            byte b3 = gsaVarArr[0].q;
                            if (b3 != 1) {
                                i2 = b3 == 2 ? 7 : 0;
                                zArr = gsaVar2.i;
                                if (!zArr[0]) {
                                    gsaVar2.g = true;
                                    eVar.getMediaDataController().Q0(this.m1, 50, gsaVarArr[i9].j[0], 0, i2, this.G, 1, eVar.getClassGuid(), gsaVarArr[i9].p, null, null);
                                } else if (this.f1 != 0 && !zArr[1]) {
                                    gsaVar2.g = true;
                                    eVar.getMediaDataController().Q0(this.f1, 50, gsaVarArr[i9].j[1], 0, i2, this.G, 1, eVar.getClassGuid(), gsaVarArr[i9].p, null, null);
                                }
                            }
                            i2 = i6;
                            zArr = gsaVar2.i;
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
                            zArr = gsaVar2.i;
                            if (!zArr[0]) {
                            }
                        }
                    }
                }
                int i10 = gsaVarArr[i9].m;
                if (i9 == 0) {
                    i10 = this.K.L(0);
                }
                if (K0 - i10 < b2 + 1) {
                    gsa gsaVar3 = gsaVarArr[i9];
                    if (!gsaVar3.g && !gsaVar3.l && !gsaVar3.o) {
                        L0(lraVar.F);
                    }
                }
                lra lraVar2 = this.n0[0];
                if (lraVar2.h == eg9Var) {
                    int i11 = lraVar2.F;
                    if ((i11 != 0 && i11 != 5) || K0 == -1 || (M = eg9Var.M(K0)) == null) {
                        return;
                    }
                    int i12 = M.f;
                    if (i12 == 0 || i12 == 12) {
                        View view = M.a;
                        boolean z5 = view instanceof vsa;
                        lm1 lm1Var = this.N0;
                        if (!z5) {
                            if (view instanceof mz2) {
                                lm1Var.d0(((mz2) view).getDate(), false, true);
                                return;
                            }
                            return;
                        }
                        vsa vsaVar = (vsa) view;
                        if (vsaVar.e <= 0) {
                            bb7Var = null;
                            z3 = false;
                        } else {
                            z3 = false;
                            bb7Var = vsaVar.b[0];
                        }
                        if (bb7Var != null) {
                            lm1Var.d0(bb7Var.k.date, z3, true);
                        }
                    }
                }
            }
        }
    }

    public final /* synthetic */ void A0(String str) {
        getStoriesController().q(this.m1, str, new ipa(this, (byte) 0));
    }

    public final osa A1(int i) {
        qsa z1;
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
        lpa lpaVar;
        float f;
        float f2;
        lra[] lraVarArr = this.n0;
        int i = lraVarArr[0].F;
        if (i == 13 && (lpaVar = this.a0) != null) {
            View currentView = lpaVar.n.getCurrentView();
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
                        lraVarArr[0].h.O0(false);
                        lraVarArr[0].h.cancelLongPress();
                        lraVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - lraVarArr[0].getX());
                        int y3 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - lraVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y3 - lraVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < lraVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = lraVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                lraVarArr[0].h.getClass();
                                this.s = RecyclerView.U(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.Y() && this.s == -1) {
                            this.s = (int) (((this.p1[m0(lraVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / lraVarArr[0].h.getMeasuredWidth(), 0.0f))) + lraVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - lraVarArr[0].getY() > this.i2) {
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
                            jg9 A1 = m0(this.s1) ? A1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (lraVarArr[0].h.getMeasuredWidth() - ((int) (lraVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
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
                        lraVarArr[0].h.invalidate();
                        lra lraVar = lraVarArr[0];
                        if (lraVar.G != null) {
                            lraVar.invalidate();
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

    public final void B0(TL_stories.StoryItem storyItem, wfb wfbVar) {
        getStoriesController().b(wfbVar.a, this.m1, storyItem);
        bm.g3(new uy9((Object) this, (Object) wfbVar, (byte) 29), 100L);
    }

    public final osa B1(int i) {
        qsa z1;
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
                ((jva) t7Var).Y(z5 && s() && (t0(closestTab) || (closestTab == 11 && k0())), z);
            }
            jva jvaVar = this.J;
            if (jvaVar != null) {
                if (z5 && s() && !n0() && h0(closestTab)) {
                    z4 = true;
                }
                jvaVar.Y(z4, z3);
            }
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new uo9(this, storyItem, (byte) 9));
    }

    public final int C1(jg9 jg9Var) {
        if (jg9Var == this.f0) {
            return 8;
        }
        if (jg9Var == this.h0) {
            return 9;
        }
        for (qsa qsaVar : this.r2.values()) {
            if (qsaVar.c == jg9Var) {
                return qsaVar.a;
            }
        }
        return -1;
    }

    public final void D() {
        float abs;
        float measuredWidth;
        lra[] lraVarArr = this.n0;
        lra lraVar = lraVarArr[0];
        if (lraVar == null || lraVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        qpa qpaVar = this.c0;
        if (qpaVar != null) {
            char c = (!m0(lraVar.F) || lraVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (lraVarArr[1].getVisibility() == 0 ? (!m0(lraVarArr[1].F) || lraVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = lraVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                qpaVar.setTranslationX(measuredWidth);
            } else {
                qpaVar.setTranslationX(lraVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(qpaVar.getTranslationX()) / qpaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < lraVarArr.length; i++) {
                if (lraVarArr[i].getVisibility() == 0) {
                    upa upaVar = lraVarArr[i].h;
                    View childAt = upaVar.getChildCount() == 0 ? null : upaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (lraVarArr[i].getTranslationX() / lraVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.T(childAt)) == 0 ? childAt.getY() - upaVar.getPaddingTop() : upaVar.getChildCount() == 0 ? 0.0f : -bm.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / bm.O(48.0f)));
            float U1 = bm.U1(0.9f, 1.0f, l);
            qpaVar.setAlpha(l);
            qpaVar.setScaleX(U1);
            qpaVar.setScaleY(U1);
            qpaVar.setTranslationY(this.Q1 + f2);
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

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, t06 t06Var, wfb wfbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(wfbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(wfbVar.a, j, storyItem);
            a0 = ii6.a0(null, null, 2131744291, wfbVar.b);
        } else {
            cgb storiesController = getStoriesController();
            int i = wfbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = ii6.a0(null, null, 2131744051, wfbVar.b);
        }
        m41.b0(this.y1).Q(R.raw.contact_check, 36, bm.V2(a0)).j();
        t06Var.v();
    }

    public final int D1(jg9 jg9Var) {
        if (jg9Var == this.g0) {
            return 8;
        }
        if (jg9Var == this.i0) {
            return 9;
        }
        for (qsa qsaVar : this.r2.values()) {
            if (qsaVar.d == jg9Var) {
                return qsaVar.a;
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
        lra[] lraVarArr = this.n0;
        if (!z) {
            if (Math.abs(lraVarArr[1].getTranslationX()) < 1.0f) {
                lraVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                lraVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            X0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(lraVarArr[0].getTranslationX()) < 1.0f) {
            lraVarArr[0].setTranslationX(0.0f);
            lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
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
        lra[] lraVarArr;
        lra[] lraVarArr2;
        t7 t7Var;
        xg9 xg9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        xg9 xg9Var2;
        int i;
        byte b;
        int i2;
        boolean z6;
        xg9 xg9Var3;
        int i3;
        int i4;
        boolean z7;
        xg9 xg9Var4;
        mpa mpaVar = this.b0;
        if (mpaVar != null) {
            mpaVar.j();
        }
        int i5 = 0;
        while (true) {
            lraVarArr = this.n0;
            if (i5 >= lraVarArr.length) {
                break;
            }
            lraVarArr[i5].h.H0();
            i5++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lraVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = bm.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        jg9 adapter = lraVarArr[z ? 1 : 0].h.getAdapter();
        jg9 jg9Var = this.f0;
        z06 z06Var = this.e0;
        if (adapter == jg9Var) {
            z06Var.h(null);
        }
        boolean z8 = this.Y0;
        cva cvaVar = this.I;
        fra fraVar = this.G1;
        a aVar = this.H;
        asa asaVar = this.Q;
        t7 t7Var2 = this.q0;
        int i6 = 100;
        if (z8 && this.X0) {
            lra lraVar = lraVarArr[z ? 1 : 0];
            if (lraVar.f == null) {
                lraVar.f = new xg9();
            }
            lra lraVar2 = lraVarArr[z ? 1 : 0];
            xg9 xg9Var5 = lraVar2.f;
            dsa dsaVar = this.V;
            jra jraVar = this.m0;
            mra mraVar = this.k0;
            mra mraVar2 = this.l0;
            mra mraVar3 = this.j0;
            if (z) {
                int i7 = lraVar2.F;
                if (i7 != 0) {
                    xg9Var4 = xg9Var5;
                    if (i7 != 2 && i7 != 5 && i7 != 6 && (i7 != 7 || fraVar.Y())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i8 = lraVarArr[z ? 1 : 0].F;
                        if (i8 == 1) {
                            if (mraVar3 != null) {
                                mraVar3.G(obj, false);
                                if (adapter != mraVar3) {
                                    h1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(mraVar3);
                                }
                            }
                        } else if (i8 == 3) {
                            if (mraVar2 != null) {
                                mraVar2.G(obj, false);
                                if (adapter != mraVar2) {
                                    h1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(mraVar2);
                                }
                            }
                        } else if (i8 == 4) {
                            if (mraVar != null) {
                                mraVar.G(obj, false);
                                if (adapter != mraVar) {
                                    h1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(mraVar);
                                }
                            }
                        } else if (i8 == 7) {
                            if (jraVar != null) {
                                jraVar.F(obj, false);
                                if (adapter != jraVar) {
                                    h1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(jraVar);
                                }
                            }
                        } else if (i8 == 11) {
                            if (dsaVar != null) {
                                dsaVar.E(this.Z0, obj);
                                if (adapter != dsaVar) {
                                    h1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(dsaVar);
                                }
                            }
                        } else if (i8 == 15 && asaVar != null && adapter != asaVar) {
                            h1(adapter);
                            upa upaVar = lraVarArr[z ? 1 : 0].h;
                            asaVar.r = upaVar;
                            upaVar.setAdapter(asaVar);
                        }
                    }
                }
                this.Y0 = false;
                jqa jqaVar = this.M0;
                if (jqaVar != null) {
                    jqaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            xg9Var4 = xg9Var5;
            if (lraVar2.h != null) {
                int i9 = lraVar2.F;
                if (i9 == 1) {
                    if (adapter != mraVar3) {
                        h1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(mraVar3);
                    }
                    mraVar3.f();
                } else if (i9 == 3) {
                    if (adapter != mraVar2) {
                        h1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(mraVar2);
                    }
                    mraVar2.f();
                } else if (i9 == 4) {
                    if (adapter != mraVar) {
                        h1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(mraVar);
                    }
                    mraVar.f();
                } else if (i9 == 7) {
                    if (adapter != jraVar) {
                        h1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(jraVar);
                    }
                    jraVar.f();
                } else if (i9 == 11) {
                    if (adapter != dsaVar) {
                        h1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(dsaVar);
                    }
                    dsaVar.f();
                }
            }
            lraVarArr2 = lraVarArr;
            t7Var = t7Var2;
            xg9Var3 = xg9Var4;
            b = 4;
            z5 = false;
            z6 = false;
            i2 = 8;
        } else {
            lra lraVar3 = lraVarArr[z ? 1 : 0];
            if (lraVar3.e == null) {
                lraVar3.e = new xg9();
            }
            lra lraVar4 = lraVarArr[z ? 1 : 0];
            xg9 xg9Var6 = lraVar4.e;
            lraVar4.h.setPinnedHeaderShadowDrawable(null);
            int i10 = lraVarArr[z ? 1 : 0].F;
            if (i10 == 8 || x0(i10)) {
                layoutParams.topMargin = bm.M(M0());
            }
            upa upaVar2 = lraVarArr[z ? 1 : 0].h;
            int paddingLeft = upaVar2.getPaddingLeft();
            lra lraVar5 = lraVarArr[z ? 1 : 0];
            lraVarArr2 = lraVarArr;
            upa upaVar3 = lraVar5.h;
            int V = V(lraVar5.F);
            upaVar3.i3 = V;
            int paddingRight = lraVarArr2[z ? 1 : 0].h.getPaddingRight();
            upa upaVar4 = lraVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            upaVar4.j3 = U;
            upaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i11 = lraVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            jg9 jg9Var2 = this.N;
            era eraVar = this.S;
            csa csaVar = this.U;
            View view = this.a0;
            xqa xqaVar = this.W;
            t7Var = t7Var2;
            gsa[] gsaVarArr = this.w1;
            if (i11 == 0) {
                jg9 jg9Var3 = this.K;
                if (adapter != jg9Var3) {
                    h1(adapter);
                    lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var3);
                }
                int i12 = -bm.M(1.0f);
                layoutParams.rightMargin = i12;
                layoutParams.leftMargin = i12;
                gsa gsaVar = gsaVarArr[0];
                boolean z9 = gsaVar.h && !gsaVar.e.isEmpty();
                i6 = iArr[0];
                lraVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                xg9Var = gsaVarArr[0].x;
                z5 = z9;
                z3 = false;
            } else {
                if (i11 == 1) {
                    gsa gsaVar2 = gsaVarArr[1];
                    z4 = gsaVar2.h && !gsaVar2.e.isEmpty();
                    if (adapter != jg9Var2) {
                        h1(adapter);
                        lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var2);
                    }
                } else if (i11 == 2) {
                    gsa gsaVar3 = gsaVarArr[2];
                    z4 = gsaVar3.h && !gsaVar3.e.isEmpty();
                    jg9 jg9Var4 = this.O;
                    if (adapter != jg9Var4) {
                        h1(adapter);
                        lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var4);
                    }
                } else {
                    if (i11 == 3) {
                        jg9 jg9Var5 = this.M;
                        if (adapter != jg9Var5) {
                            h1(adapter);
                            lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var5);
                        }
                    } else if (i11 == 4) {
                        gsa gsaVar4 = gsaVarArr[4];
                        z4 = gsaVar4.h && !gsaVar4.e.isEmpty();
                        jg9 jg9Var6 = this.P;
                        if (adapter != jg9Var6) {
                            h1(adapter);
                            lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var6);
                        }
                    } else {
                        if (i11 == 5) {
                            jg9 jg9Var7 = this.R;
                            if (adapter != jg9Var7) {
                                h1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var7);
                            }
                        } else if (i11 == 15) {
                            if (adapter != asaVar) {
                                h1(adapter);
                                upa upaVar5 = lraVarArr2[z ? 1 : 0].h;
                                asaVar.r = upaVar5;
                                upaVar5.setAdapter(asaVar);
                            }
                        } else if (i11 == 6) {
                            if (adapter != eraVar) {
                                h1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(eraVar);
                            }
                        } else if (i11 == 7) {
                            jg9 jg9Var8 = this.d0;
                            if (adapter != jg9Var8) {
                                h1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var8);
                            }
                        } else if (m0(i11)) {
                            jg9 A1 = A1(lraVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                lraVarArr2[z ? 1 : 0].h.getClass();
                            }
                            lra lraVar6 = lraVarArr2[z ? 1 : 0];
                            if (lraVar6.F != 9) {
                                z06Var.h(lraVar6.h);
                            }
                            i6 = iArr[1];
                        } else {
                            int i13 = lraVarArr2[z ? 1 : 0].F;
                            if (i13 == 10) {
                                jg9 jg9Var9 = this.T;
                                if (adapter != jg9Var9) {
                                    h1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(jg9Var9);
                                }
                            } else if (i13 == 11) {
                                if (adapter != csaVar) {
                                    h1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(csaVar);
                                    z06 z06Var2 = csaVar.w;
                                    upa upaVar6 = lraVarArr2[z ? 1 : 0].h;
                                    csaVar.s = upaVar6;
                                    z06Var2.h(upaVar6);
                                }
                                xg9Var = csaVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i13 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (xqaVar.getParent() != lraVarArr2[z ? 1 : 0]) {
                                    bm.E2(xqaVar);
                                    lraVarArr2[z ? 1 : 0].addView(xqaVar, j3f.d(-1, -1.0f, sv7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(bm.M(56.0f) + this.i2, xqaVar);
                                }
                            } else if (i13 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != lraVarArr2[z ? 1 : 0]) {
                                    bm.E2(view);
                                    lraVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i13 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (mpaVar != null && mpaVar.getParent() != lraVarArr2[z ? 1 : 0]) {
                                    bm.E2(mpaVar);
                                    lraVarArr2[z ? 1 : 0].addView(mpaVar);
                                    lraVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        xg9Var = xg9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    xg9Var = xg9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                xg9Var = xg9Var6;
                z3 = true;
            }
            N1(lraVarArr2[z ? 1 : 0]);
            if (z3) {
                lraVarArr2[z ? 1 : 0].h.setSections(false);
                xg9Var2 = xg9Var;
            } else {
                upa upaVar7 = lraVarArr2[z ? 1 : 0].h;
                upaVar7.getClass();
                xg9Var2 = xg9Var;
                gzb.l(upaVar7, 20, eyb.c6, upaVar7.o2);
                upaVar7.U2 = false;
                upaVar7.I2 = null;
                upaVar7.J2 = null;
                upaVar7.M2 = 0.0f;
                upaVar7.N2 = null;
                upaVar7.O2 = null;
                upaVar7.K2 = null;
                qf9 qf9Var = upaVar7.H2;
                if (qf9Var != null) {
                    upaVar7.u0(qf9Var);
                    upaVar7.H2 = null;
                }
                jl0 jl0Var = upaVar7.S2;
                if (jl0Var != null) {
                    upaVar7.u0(jl0Var);
                    upaVar7.S2 = null;
                }
            }
            M1(lraVarArr2[z ? 1 : 0]);
            lra lraVar7 = lraVarArr2[z ? 1 : 0];
            int i14 = lraVar7.F;
            upa upaVar8 = lraVar7.h;
            if (i14 == 11) {
                upaVar8.setItemAnimator(lraVar7.d);
            } else {
                upaVar8.setItemAnimator(null);
                if (csaVar != null && lraVarArr2[z ? 1 : 0].h == csaVar.s) {
                    z06 z06Var3 = csaVar.w;
                    csaVar.s = null;
                    z06Var3.h(null);
                }
            }
            if (xqaVar != null && lraVarArr2[z ? 1 : 0].F != 12 && xqaVar.getParent() == lraVarArr2[z ? 1 : 0]) {
                xqaVar.a.onRemoveFromParent();
                lraVarArr2[z ? 1 : 0].removeView(xqaVar);
            }
            if (view != null && lraVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                lra lraVar8 = lraVarArr2[z ? 1 : 0];
                if (parent == lraVar8) {
                    lraVar8.removeView(view);
                }
            }
            if (mpaVar != null && lraVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = mpaVar.getParent();
                lra lraVar9 = lraVarArr2[z ? 1 : 0];
                if (parent2 == lraVar9) {
                    lraVar9.removeView(mpaVar);
                }
            }
            int i15 = lraVarArr2[z ? 1 : 0].F;
            if (i15 != 0 && i15 != 11 && !m0(i15) && (i3 = lraVarArr2[z ? 1 : 0].F) != 2 && i3 != 5 && i3 != 6 && ((i3 != 7 || fraVar.Y()) && (i4 = lraVarArr2[z ? 1 : 0].F) != 10 && i4 != 13 && i4 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (!(cvaVar != null ? cvaVar.N : aVar.o0)) {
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
            int i16 = lraVarArr2[z ? 1 : 0].F;
            if (i16 == 6) {
                if (!eraVar.e && !eraVar.h && eraVar.d.isEmpty()) {
                    eraVar.E(0L);
                }
            } else if (i16 != 7) {
                if (m0(i16)) {
                    osa A12 = A1(lraVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        vfb vfbVar = A12.s;
                        A12.Q();
                        lraVarArr2[z ? 1 : 0].w.e(vfbVar != null && (vfbVar.k() || (f0() && vfbVar.g() > 0)), z);
                        z5 = (vfbVar == null || vfbVar.g() <= 0 || u0()) ? false : true;
                    }
                } else {
                    int i17 = lraVarArr2[z ? 1 : 0].F;
                    if (i17 != 10 && i17 != 11 && i17 != 12 && i17 != 13 && i17 != 14) {
                        if (i17 == 15) {
                            i17 = 8;
                        }
                        gsa gsaVar5 = gsaVarArr[i17];
                        if (!gsaVar5.g && !gsaVar5.i[0] && gsaVar5.a.isEmpty()) {
                            gsaVarArr[i17].g = true;
                            jg9Var2.f();
                            if (i17 == 0) {
                                byte b2 = gsaVarArr[0].q;
                                if (b2 == 1) {
                                    i = 6;
                                } else if (b2 == 2) {
                                    i = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar.getClassGuid(), gsaVarArr[i].p, null, null);
                            }
                            i = i17;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i, this.G, 1, eVar2.getClassGuid(), gsaVarArr[i].p, null, null);
                        }
                    }
                }
            }
            int i18 = lraVarArr2[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                b = 4;
                lra lraVar10 = lraVarArr2[z ? 1 : 0];
                gqa gqaVar = lraVar10.w;
                boolean x0 = x0(lraVar10.F);
                int x1 = x1(lraVarArr2[z ? 1 : 0].F);
                mf0 mf0Var = gqaVar.b;
                o61 o61Var = gqaVar.f;
                mf0Var.setVisibility((x0 || v0() || o0()) ? 8 : 0);
                if (x0) {
                    o61Var.setVisibility(0);
                    o61Var.h(ii6.M0(2131744365, null), false);
                    i2 = 8;
                } else if (v0()) {
                    i2 = 8;
                    o61Var.setVisibility(8);
                } else {
                    i2 = 8;
                    gqaVar.setStickerType(11);
                    o61Var.setVisibility(!u0() ? 0 : 8);
                    o61Var.h(g(), false);
                }
                lza lzaVar = gqaVar.d;
                if (x0) {
                    lzaVar.setText(ii6.M0(2131744343, null));
                    gqaVar.e.setText(ii6.M0(2131744344, null));
                } else {
                    lzaVar.setText(ii6.M0(!u0() ? w0() ? 2131747822 : 2131747793 : 2131747850, null));
                    gqaVar.e.setText(w0() ? ii6.M0(2131747794, null) : "");
                }
                o61Var.setOnClickListener(new r29(this, x0, x1, (byte) 1));
            } else {
                lra lraVar11 = lraVarArr2[z ? 1 : 0];
                if (lraVar11.F == 9) {
                    if (v0()) {
                        lraVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        lraVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        lraVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        lraVarArr2[z ? 1 : 0].w.setStickerType(11);
                        lraVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        lraVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    lraVarArr2[z ? 1 : 0].w.d.setText(ii6.M0(2131747892, null));
                    lraVarArr2[z ? 1 : 0].w.e.setText(w0() ? ii6.M0(2131747893, null) : "");
                    b = 4;
                    lraVarArr2[z ? 1 : 0].w.f.setOnClickListener(new qoa(this, b));
                    i2 = 8;
                } else {
                    b = 4;
                    lraVar11.w.b.setVisibility(0);
                    lraVarArr2[z ? 1 : 0].w.setStickerType(1);
                    lraVarArr2[z ? 1 : 0].w.d.setText(ii6.M0(2131747813, null));
                    lraVarArr2[z ? 1 : 0].w.e.setText(ii6.M0(2131745447, null));
                    i2 = 8;
                    lraVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z6 = false;
            lraVarArr2[z ? 1 : 0].h.setVisibility(0);
            xg9Var3 = xg9Var2;
        }
        int i19 = i6;
        lra lraVar12 = lraVarArr2[z ? 1 : 0];
        lraVar12.b = z5;
        I1(lraVar12, z6);
        lraVarArr2[z ? 1 : 0].x.x1(i19);
        lraVarArr2[z ? 1 : 0].h.d0();
        if (xg9Var3 != null) {
            lraVarArr2[z ? 1 : 0].h.setRecycledViewPool(xg9Var3);
            lraVarArr2[z ? 1 : 0].n.setRecycledViewPool(xg9Var3);
        }
        if (this.A0 == 2) {
            if (cvaVar != null ? cvaVar.N : aVar.o0) {
                this.C0 = true;
                if (cvaVar != null) {
                    cvaVar.x(true);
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
        lpa lpaVar = this.a0;
        if (lpaVar != null) {
            lpaVar.h();
            lpaVar.j();
        }
        p1(false);
        O1(z);
        csa csaVar = this.U;
        if (csaVar != null) {
            csaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        jy8 jy8Var = new jy8((Object) this, i, (Object) storyItem, (byte) 11);
        cgb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        m41.b0(this.y1).K(R.raw.chats_archived, bm.V2(ii6.G(1, "StoryRemovedFromAlbumTitle", str)), ii6.M0(2131743443, null), jy8Var).j();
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
        cva cvaVar = this.I;
        if (cvaVar != null) {
            t7Var = cvaVar.A().a(i, i2);
        } else {
            int i3 = eyb.t8;
            int e0 = e0(i3);
            int i4 = eyb.s8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
            this.Q0.add(t7Var2);
            hb9 iconView = t7Var2.getIconView();
            ayb aybVar = this.I1;
            if (iconView != null) {
                gzb.s(t7Var2.getIconView(), i4, aybVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                czb M = gzb.M(i3);
                t7Var2.setBackground(background);
                gzb.j(t7Var2, background, null, M, aybVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final /* synthetic */ void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        m41.b0(this.y1).G(R.raw.chats_archived, 5000, ii6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(eyb.s8);
                int e02 = e0(eyb.t8);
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
                            eyb.F1(t7Var.getBackground(), e02, true);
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
            post(new poa(this, (byte) 14));
            return;
        }
        wqa wqaVar = this.K;
        if (wqaVar != null) {
            wqaVar.f();
        }
        esa esaVar = this.N;
        if (esaVar != null) {
            esaVar.f();
        }
        esa esaVar2 = this.O;
        if (esaVar2 != null) {
            esaVar2.f();
        }
        fsa fsaVar = this.M;
        if (fsaVar != null) {
            fsaVar.X(false);
        }
        esa esaVar3 = this.P;
        if (esaVar3 != null) {
            esaVar3.f();
        }
        asa asaVar = this.Q;
        if (asaVar != null) {
            asaVar.f();
        }
        gra graVar = this.R;
        if (graVar != null) {
            graVar.f();
        }
        zqa zqaVar = this.f0;
        if (zqaVar != null) {
            zqaVar.f();
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            ((qsa) it.next()).c.f();
        }
    }

    public boolean I() {
        return this instanceof bl5;
    }

    public final void I0(int i, long j) {
        rfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        wfb wfbVar = (wfb) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = mj7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = wfbVar.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(lra lraVar, boolean z) {
        boolean z3 = lraVar.b && this.d;
        lf9 fastScroll = lraVar.h.getFastScroll();
        ObjectAnimator objectAnimator = lraVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            lraVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<lf9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new gj4(fastScroll));
                lraVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<lf9, Float>) property, fastScroll.getAlpha(), 1.0f);
            lraVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final void J() {
        mpa mpaVar = this.b0;
        if (mpaVar != null && mpaVar.h()) {
            g39 currentPage = mpaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            mpaVar.m(false, false);
        }
        qpa qpaVar = this.c0;
        if (qpaVar == null || !qpaVar.f) {
            return;
        }
        v1(false);
    }

    public final void J0(int i, String str, long j) {
        rfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((wfb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = mj7.s1(i2).j1(A.b);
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
                int i = eyb.t8;
                xv9 c0 = eyb.c0(e0(i), 5, -1);
                czb M = gzb.M(i);
                t7Var.setBackground(c0);
                gzb.j(t7Var, c0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        lra[] lraVarArr = this.n0;
        motionEvent.offsetLocation(x - lraVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - lraVarArr[0].getY()) - lraVarArr[0].h.getFastScroll().getY());
        return lraVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        if (j != 0 || u0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = y2[i];
            gsa[] gsaVarArr = this.w1;
            if (gsaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (si3.B(j2)) {
                return;
            }
            gsaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = gsaVarArr[i2].q;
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
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new au6(this, gsaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void K1() {
        mpa mpaVar = this.b0;
        if (mpaVar != null) {
            int M = bm.M(48.0f) + this.i2;
            rm3 rm3Var = this.S0;
            mpaVar.setPaddingTop(M + (rm3Var != null ? (int) rm3Var.c(bm.M(7.0f)) : 0));
        }
    }

    public final boolean L(int i) {
        gsa[] gsaVarArr = this.x1.n;
        if (gsaVarArr == null) {
            return false;
        }
        gsa[] gsaVarArr2 = this.w1;
        if (i == 0) {
            gsa gsaVar = gsaVarArr2[i];
            if (!gsaVar.h) {
                int[] iArr = gsaVar.f;
                int[] iArr2 = gsaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = gsaVarArr2[i].f;
            int[] iArr4 = gsaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        gsaVarArr2[i].a.addAll(gsaVarArr[i].a);
        gsaVarArr2[i].c.addAll(gsaVarArr[i].c);
        for (Map.Entry entry : gsaVarArr[i].d.entrySet()) {
            gsaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            gsaVarArr2[i].b[i2] = gsaVarArr[i].b[i2].clone();
            gsa gsaVar2 = gsaVarArr2[i];
            int[] iArr5 = gsaVar2.j;
            gsa gsaVar3 = gsaVarArr[i];
            iArr5[i2] = gsaVar3.j[i2];
            gsaVar2.i[i2] = gsaVar3.i[i2];
        }
        gsaVarArr2[i].e.addAll(gsaVarArr[i].e);
        return !gsaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        gsa[] gsaVarArr = this.w1;
        if (i == 0) {
            byte b = gsaVarArr[0].q;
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
        gsaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, gsaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), gsaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        mpa mpaVar;
        qpa qpaVar;
        C(true, true);
        hb9 hb9Var = this.v0;
        if (hb9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((mpaVar = this.b0) == null || !mpaVar.h()) && ((qpaVar = this.c0) == null || !qpaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        hb9Var.setAlpha(f);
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
    public final boolean M(int i, pra praVar) {
        final ?? r14;
        pra praVar2;
        pra praVar3;
        vfb vfbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        lpa lpaVar;
        ?? r13;
        String str;
        c8 c8Var;
        boolean z;
        pra praVar4;
        c8 c8Var2;
        c8 c8Var3;
        qsa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        mj7 s1 = mj7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b = 3;
        byte b2 = 2;
        byte b3 = 0;
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i2 = z1.b;
            praVar.e2(R.drawable.menu_add_stories, new uoa(this, i2, b3), ii6.M0(2131744358, null), false, true);
            h(praVar, eVar, this.m1, i2);
            praVar.e2(R.drawable.tabs_reorder, new uoa(this, i2, b2), ii6.M0(2131744350, null), false, true);
            praVar.e2(R.drawable.msg_delete, new uoa(this, i2, b), ii6.M0(2131744356, null), true, true);
            praVar.w0();
            i(praVar);
            return true;
        }
        byte b4 = 13;
        byte b5 = 5;
        byte b6 = 8;
        if (i == 14) {
            mpa mpaVar = this.b0;
            if (mpaVar != null) {
                g39 currentPage = mpaVar.getCurrentPage();
                v6b v6bVar = currentPage == null ? null : currentPage.e;
                if (v6bVar != null) {
                    long j2 = mpaVar.c;
                    int i3 = mpaVar.b;
                    boolean w = j2 == glc.h(i3).e() ? true : j2 >= 0 ? false : bf2.w(5, mj7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (v6bVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = praVar.e2(R.drawable.menu_sort_value, new uy9((Object) v6bVar, (Object) runnableArr, (byte) 28), ii6.M0(2131750146, null), false, false);
                        z = true;
                    }
                    if (mpaVar.b()) {
                        praVar.e2(R.drawable.menu_folder_add, new poa(this, (byte) 12), ii6.M0(2131750047, str), false, true);
                        z = true;
                    }
                    if (mpaVar.e.h()) {
                        if (!v6bVar.i().isEmpty() || currentPage.d) {
                            praVar.e2(R.drawable.tabs_reorder, new poa(this, b4), ii6.M0(2131749981, str), false, true);
                            praVar4 = praVar;
                        } else {
                            praVar4 = praVar;
                        }
                        z = true;
                    } else {
                        praVar4 = praVar;
                    }
                    if (z) {
                        praVar4.w0();
                    }
                    c8 B0 = praVar4.B0(ii6.M0(2131750144, str));
                    c8 B02 = praVar4.B0(ii6.M0(2131750148, str));
                    c8 B03 = praVar4.B0(ii6.M0(2131750143, str));
                    c8 B04 = praVar4.B0(ii6.M0(2131750145, str));
                    if (w) {
                        praVar4.w0();
                        c8 B05 = praVar4.B0(ii6.M0(2131750150, str));
                        c8Var3 = praVar4.B0(ii6.M0(2131750149, str));
                        c8Var2 = B05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    v6b v6bVar2 = v6bVar;
                    eba ebaVar = new eba(c8Var, v6bVar2, B0, B02, B03, B04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = ebaVar;
                    ebaVar.run();
                    k39.l(B0, v6bVar2, runnableArr[0], 1);
                    k39.l(B02, v6bVar2, runnableArr[0], 2);
                    k39.l(B03, v6bVar2, runnableArr[0], 4);
                    k39.l(B04, v6bVar2, runnableArr[0], 8);
                    if (w) {
                        k39.l(c8Var4, v6bVar2, runnableArr[0], 256);
                        k39.l(c8Var5, v6bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (lpaVar = this.a0) == null) {
            byte b7 = 11;
            if (i == 11) {
                praVar.e2(R.drawable.msg_discussion, new poa(this, (byte) 9), ii6.M0(2131745504, null), false, true);
                praVar.w0();
                praVar.e2(R.drawable.msg_home, new poa(this, (byte) 10), ii6.M0(2131754383, null), false, true);
                praVar.e2(R.drawable.msg_delete, new poa(this, b7), ii6.M0(2131751549, null), false, true);
                return true;
            }
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                praVar2 = praVar;
                praVar2.e2(R.drawable.menu_album_add, new poa(this, (byte) 3), ii6.M0(2131744367, null), false, true);
                praVar2.w0();
            } else {
                praVar2 = praVar;
                r14 = 1;
            }
            i(praVar2);
            if (si3.B(j)) {
                return r14;
            }
            if (X1 != null && X1.bot) {
                return r14;
            }
            praVar2.e2(R.drawable.msg_calendar2, new uoa(this, i, r14), ii6.M0(2131752617, null), false, true);
            if (this.g1 == null || w0() || (M0 = mj7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                praVar3 = praVar;
            } else {
                praVar3 = praVar;
                praVar3.e2(R.drawable.msg_archive, new poa(this, (byte) 4), ii6.M0(2131747452, null), false, true);
            }
            gsa[] gsaVarArr = this.w1;
            if (!m0) {
                gsa gsaVar = gsaVarArr[0];
                if (!gsaVar.w || !gsaVar.v) {
                    boolean[] zArr = gsaVar.i;
                    if (zArr[0] && zArr[r14] && gsaVar.l) {
                        return r14;
                    }
                }
            }
            praVar3.w0();
            final c8 B06 = praVar3.B0(ii6.M0(2131748371, null));
            final c8 B07 = praVar3.B0(ii6.M0(2131748370, null));
            if (!m0) {
                final byte b8 = 0;
                byte b9 = gsaVarArr[0].q;
                B06.setChecked((b9 == 0 || b9 == r14) ? r14 : false);
                byte b10 = gsaVarArr[0].q;
                B07.setChecked((b10 == 0 || b10 == 2) ? r14 : false);
                B06.setOnClickListener(new View.OnClickListener(this) { // from class: woa
                    public final /* synthetic */ rsa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b8;
                        final c8 c8Var6 = B07;
                        final c8 c8Var7 = B06;
                        final rsa rsaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                rsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: zoa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b13 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        rsa rsaVar2 = rsaVar;
                                        switch (b13) {
                                            case 0:
                                                rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                rsaVar2.y();
                                                break;
                                            default:
                                                rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                rsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                rsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: zoa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        rsa rsaVar2 = rsaVar;
                                        switch (b132) {
                                            case 0:
                                                rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                rsaVar2.y();
                                                break;
                                            default:
                                                rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                rsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                B07.setOnClickListener(new View.OnClickListener(this) { // from class: woa
                    public final /* synthetic */ rsa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = r14;
                        final c8 c8Var6 = B06;
                        final c8 c8Var7 = B07;
                        final rsa rsaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                rsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: zoa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b12;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        rsa rsaVar2 = rsaVar;
                                        switch (b132) {
                                            case 0:
                                                rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                rsaVar2.y();
                                                break;
                                            default:
                                                rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                rsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                rsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: zoa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        rsa rsaVar2 = rsaVar;
                                        switch (b132) {
                                            case 0:
                                                rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                rsaVar2.y();
                                                break;
                                            default:
                                                rsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                rsaVar2.y();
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
            final osa A1 = A1(i);
            if (A1 != null && (vfbVar = A1.s) != null) {
                B06.setChecked(vfbVar.n);
                B07.setChecked(A1.s.o);
            }
            final byte b11 = 0;
            B06.setOnClickListener(new View.OnClickListener(this) { // from class: voa
                public final /* synthetic */ rsa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b12 = b11;
                    final osa osaVar = A1;
                    final c8 c8Var6 = B07;
                    final c8 c8Var7 = B06;
                    rsa rsaVar = this.b;
                    switch (b12) {
                        case 0:
                            final byte b13 = 0;
                            rsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: xoa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    vfb vfbVar2;
                                    vfb vfbVar3;
                                    byte b14 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    osa osaVar2 = osaVar;
                                    switch (b14) {
                                        case 0:
                                            if (osaVar2 != null && (vfbVar2 = osaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                vfbVar2.n = z3;
                                                vfbVar2.o = z4;
                                                vfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (osaVar2 != null && (vfbVar3 = osaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                vfbVar3.n = z5;
                                                vfbVar3.o = z6;
                                                vfbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            rsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: xoa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    vfb vfbVar2;
                                    vfb vfbVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    osa osaVar2 = osaVar;
                                    switch (b142) {
                                        case 0:
                                            if (osaVar2 != null && (vfbVar2 = osaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                vfbVar2.n = z3;
                                                vfbVar2.o = z4;
                                                vfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (osaVar2 != null && (vfbVar3 = osaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                vfbVar3.n = z5;
                                                vfbVar3.o = z6;
                                                vfbVar3.d(true);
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
            B07.setOnClickListener(new View.OnClickListener(this) { // from class: voa
                public final /* synthetic */ rsa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b122 = b12;
                    final osa osaVar = A1;
                    final c8 c8Var6 = B06;
                    final c8 c8Var7 = B07;
                    rsa rsaVar = this.b;
                    switch (b122) {
                        case 0:
                            final byte b13 = 0;
                            rsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: xoa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    vfb vfbVar2;
                                    vfb vfbVar3;
                                    byte b142 = b13;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    osa osaVar2 = osaVar;
                                    switch (b142) {
                                        case 0:
                                            if (osaVar2 != null && (vfbVar2 = osaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                vfbVar2.n = z3;
                                                vfbVar2.o = z4;
                                                vfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (osaVar2 != null && (vfbVar3 = osaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                vfbVar3.n = z5;
                                                vfbVar3.o = z6;
                                                vfbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 1;
                            rsaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: xoa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    vfb vfbVar2;
                                    vfb vfbVar3;
                                    byte b142 = b14;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    osa osaVar2 = osaVar;
                                    switch (b142) {
                                        case 0:
                                            if (osaVar2 != null && (vfbVar2 = osaVar2.s) != null) {
                                                boolean z3 = c8Var9.getCheckView().a.q;
                                                boolean z4 = c8Var8.getCheckView().a.q;
                                                vfbVar2.n = z3;
                                                vfbVar2.o = z4;
                                                vfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (osaVar2 != null && (vfbVar3 = osaVar2.s) != null) {
                                                boolean z5 = c8Var9.getCheckView().a.q;
                                                boolean z6 = c8Var8.getCheckView().a.q;
                                                vfbVar3.n = z5;
                                                vfbVar3.o = z6;
                                                vfbVar3.d(true);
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
        int itemsCount = lpaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().n4.B2.f()) {
            String M02 = ii6.M0(2131746359, null);
            poa poaVar = new poa(this, b5);
            r13 = 0;
            praVar.e2(R.drawable.msg_addbot, poaVar, M02, false, true);
        } else {
            r13 = 0;
        }
        if (itemsCount > 1 && !lpaVar.d()) {
            praVar.e2(R.drawable.tabs_reorder, new poa(this, (byte) 6), ii6.M0(2131746332, r13), false, true);
        }
        if (itemsCount > 0) {
            praVar.e2(R.drawable.msg_select, new poa(this, (byte) 7), ii6.M0(lpaVar.d() ? 2131746330 : 2131746331, r13), false, true);
        }
        if (!TextUtils.isEmpty(lpaVar.getCurrentLang())) {
            praVar.e2(R.drawable.msg_delete, new poa(this, b6), ii6.a0(r13, r13, 2131746333, zdc.F0(lpaVar.getCurrentLang(), r13, r13, false)), true, true);
            return true;
        }
        return true;
    }

    public int M0() {
        return 0;
    }

    public final void M1(lra lraVar) {
        boolean g1 = lraVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                lraVar.h.setSectionsDrawBackground(false);
                upa upaVar = lraVar.h;
                upaVar.setSectionsBackgroundDrawer(new y0a(this, upaVar, (byte) 6));
            }
            lraVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                lraVar.h.setSectionsDrawBackground(this.h2);
            }
            lraVar.setDrawPageBackground((!this.h2 || g1 || lraVar.F == 15) ? false : true);
        }
        if (lraVar.F != 15) {
            lraVar.setClipToOutline(false);
            lraVar.setBackground(null);
            lraVar.setWallpaper(null);
            return;
        }
        Drawable drawable = lraVar.P;
        if (drawable == null) {
            drawable = lraVar.getBackground();
        }
        Drawable d = kv8.d(drawable, this.y1.getCurrentAccount(), this.m1, eyb.I.o());
        if (this.h2) {
            lraVar.setBackground(null);
            lraVar.setClipToOutline(false);
            lraVar.setWallpaper(d);
        } else {
            lraVar.setWallpaper(null);
            lraVar.setBackground(d);
            lraVar.setOutlineProvider(new sj((byte) 17));
            lraVar.setClipToOutline(true);
        }
    }

    public final void N(int i, eg9 eg9Var, boolean z) {
        rra rraVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((ob6) eg9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    rraVar = null;
                    break;
                } else {
                    if (K0 <= ((rra) arrayList.get(i2)).b) {
                        rraVar = (rra) arrayList.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (rraVar == null) {
                rraVar = (rra) o40.h(1, arrayList);
            }
            if (rraVar != null) {
                z0(i, rraVar.d, rraVar.b + 1, z);
            }
        }
    }

    public final void N1(lra lraVar) {
        int i = lraVar.F;
        boolean z = i == 0 || m0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = j3f.d(-1, -1.0f, sv7.D1, f, f2, f3, f3);
        d.topMargin = Z(lraVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = lraVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        lraVar.s.setLayoutParams(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        lra[] lraVarArr;
        lra lraVar;
        int i;
        jg9 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                lraVarArr = this.n0;
                if (i2 >= lraVarArr.length) {
                    lraVar = null;
                    break;
                }
                lraVar = lraVarArr[i2];
                if (lraVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (lraVar != null) {
                boolean m0 = m0(lraVar.F);
                float f = this.q1;
                gsa[] gsaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            gsaVarArr[0].g(false);
                        }
                        lraVar.n.setVisibility(8);
                        lraVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new lqa(this, lraVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new nr1(this, z, m0 ? 1 : 0, lraVar));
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
                    hoa.A(i3);
                } else if (Y(lraVar.F) >= 5) {
                    hoa.E(this.t1);
                }
                for (int i4 = 0; i4 < lraVarArr.length; i4++) {
                    lra lraVar2 = lraVarArr[i4];
                    if (lraVar2 != null && lraVar2.h != null && (((i = lraVar2.F) == 0 || m0(i)) && (adapter = lraVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            gsaVarArr[0].g(false);
                        }
                        lraVarArr[i4].n.setVisibility(8);
                        lraVarArr[i4].x.x1(iArr[m0 ? 1 : 0]);
                        lraVarArr[i4].h.d0();
                        lraVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            bm.Y3(lraVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (int i5 = 0; i5 < lraVarArr.length; i5++) {
                    lra lraVar3 = lraVarArr[i5];
                    if (lraVar3.F == this.s1) {
                        View m = lraVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        lra lraVar4 = lraVarArr[i5];
                        lraVar4.x.g1(this.s, (-lraVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.n0;
            if (i >= lraVarArr.length) {
                return;
            }
            int childCount = lraVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = lraVarArr[i].h.getChildAt(i2);
                if (childAt instanceof joa) {
                    ((joa) childAt).b(false, z);
                } else if (childAt instanceof usa) {
                    ((usa) childAt).i(false, z);
                } else if (childAt instanceof moa) {
                    ((moa) childAt).f(false, z);
                } else if (childAt instanceof foa) {
                    ((foa) childAt).e(false, z);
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
        vfb vfbVar;
        vfb vfbVar2;
        this.K1.a();
        zqa zqaVar = this.f0;
        if (zqaVar != null && (vfbVar2 = zqaVar.s) != null && vfbVar2 != null) {
            vfbVar2.z(zqaVar.w);
        }
        kpa kpaVar = this.h0;
        if (kpaVar != null && (vfbVar = kpaVar.s) != null && vfbVar != null) {
            vfbVar.z(kpaVar.w);
        }
        Iterator it = this.r2.values().iterator();
        while (it.hasNext()) {
            psa psaVar = ((qsa) it.next()).c;
            vfb vfbVar3 = psaVar.s;
            if (vfbVar3 != null && vfbVar3 != null) {
                vfbVar3.z(psaVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        lra[] lraVarArr = this.n0;
        lra lraVar = lraVarArr[1];
        float f2 = 0.0f;
        if (lraVar != null && lraVar.F == 11) {
            f2 = 0.0f + f;
        }
        lra lraVar2 = lraVarArr[0];
        if (lraVar2 != null && lraVar2.F == 11) {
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
        lpa lpaVar;
        if (!o0()) {
            return ii6.M0(2131752992, null);
        }
        if (z && (lpaVar = this.a0) != null) {
            return lpaVar.getBotPreviewsSubtitle();
        }
        zqa zqaVar = this.f0;
        if (zqaVar == null || zqaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < zqaVar.s.i.size(); i3++) {
                bb7 bb7Var = (bb7) zqaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = bb7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (bb7.M4(messageMedia.document)) {
                        i2++;
                    } else if (bb7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return ii6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(ii6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ii6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, bb7 bb7Var, int i2) {
        String str;
        if (bb7Var == null || this.r1) {
            return;
        }
        qpa qpaVar = this.c0;
        if (qpaVar == null || !qpaVar.f) {
            int i3 = 0;
            i3 = 0;
            if (this.F1) {
                int i4 = 8;
                if (i2 == 8 && !q()) {
                    return;
                }
                char c = bb7.B0(bb7Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0) {
                    sparseArrayArr[c].remove(bb7Var.f1());
                    if (!bb7Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(bb7Var.f1(), bb7Var);
                    if (!bb7Var.s(null, false)) {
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
                if (view instanceof joa) {
                    ((joa) view).b(sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0, true);
                } else if (view instanceof vsa) {
                    ((vsa) view).b(0, sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0, true);
                } else if (view instanceof moa) {
                    ((moa) view).f(sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0, true);
                } else if (view instanceof foa) {
                    ((foa) view).e(sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0, true);
                } else if (view instanceof mz2) {
                    ((mz2) view).c(sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0, true);
                } else if (view instanceof usa) {
                    ((usa) view).i(sparseArrayArr[c].indexOfKey(bb7Var.f1()) >= 0, true);
                }
            } else {
                wpa wpaVar = this.u1;
                gsa[] gsaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    gsa gsaVar = gsaVarArr[i2];
                    int i5 = i - gsaVar.m;
                    if (i5 >= 0 && i5 < gsaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(gsaVarArr[i2].a, i5, this.m1, this.f1, this.G, wpaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof foa) {
                        ((foa) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = gsaVarArr[i2].a.indexOf(bb7Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(jo4.t(bb7Var), 0, 0L, 0L, 0L, wpaVar);
                    } else {
                        PhotoViewer.r0().n1(gsaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, wpaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof joa) {
                        joa joaVar = (joa) view;
                        TLRPC.Document F0 = bb7Var.F0();
                        if (joaVar.H) {
                            if (bb7Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = gsaVarArr[i2].a.indexOf(bb7Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(jo4.t(bb7Var), 0, 0L, 0L, 0L, wpaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(gsaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, wpaVar);
                                    return;
                                }
                            }
                            bm.t2(bb7Var, eVar.getParentActivity(), eVar);
                        } else if (joaVar.G) {
                            eVar.getFileLoader().g(F0);
                            joaVar.f(true);
                        } else {
                            bb7 message = joaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Z(F0, message, 0, 0);
                            joaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = bb7.o1(bb7Var.k) != null ? bb7.o1(bb7Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.I1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(bb7Var) == null) {
                                    eVar.createArticleViewer(false).L(bb7Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                ky3.D0(eVar, bb7Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((moa) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            c1(str);
                        }
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                } else if (m0(i2)) {
                    osa A1 = A1(i2);
                    vfb vfbVar = A1 != null ? A1.s : null;
                    if (vfbVar == null) {
                        return;
                    }
                    qmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int f1 = bb7Var.f1();
                    kgb a = kgb.a(this.n0[0].h);
                    a.e = new un9(vfbVar, (byte) 29);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = bm.M(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, f1, vfbVar, a);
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
        lra lraVar = this.n0[1];
        byte b = 0;
        boolean z = lraVar != null && lraVar.F == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new apa(this, z, b)).setDuration(420L).setInterpolator(f73.h).start();
    }

    public final lra R(int i) {
        int i2 = 0;
        while (true) {
            lra[] lraVarArr = this.n0;
            if (i2 >= lraVarArr.length) {
                return null;
            }
            lra lraVar = lraVarArr[i2];
            if (lraVar != null && lraVar.F == i) {
                return lraVar;
            }
            i2++;
        }
    }

    public final boolean R0(bb7 bb7Var, View view, int i, boolean z) {
        qpa qpaVar;
        final TL_stories.StoryItem storyItem;
        zqa zqaVar;
        vfb vfbVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && bb7Var != null && ((qpaVar = this.c0) == null || !qpaVar.f)) {
                bm.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(x0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = bb7.B0(bb7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(bb7Var.f1(), bb7Var);
                    if (!bb7Var.s(null, false)) {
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
                    if (view instanceof joa) {
                        ((joa) view).b(true, true);
                    } else if (view instanceof vsa) {
                        ((vsa) view).b(i, true, true);
                    } else if (view instanceof moa) {
                        ((moa) view).f(true, true);
                    } else if (view instanceof foa) {
                        ((foa) view).e(true, true);
                    } else if (view instanceof mz2) {
                        ((mz2) view).c(true, true);
                    } else if (view instanceof usa) {
                        ((usa) view).i(true, true);
                    }
                    if (!this.F1) {
                        p1(true);
                    }
                    N0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
                if (view instanceof usa) {
                    usa usaVar = (usa) view;
                    usaVar.k(usaVar.r, usaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = bb7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean x0 = x0(getClosestTab());
                    t06 L = t06.L(eVar, view);
                    t06 M = L.M();
                    M.b(R.drawable.ic_ab_back, ii6.M0(2131753742, null), new uo1(L, b), false);
                    M.k();
                    t06.e(M, getStoriesController().A(j, true), hashSet, true, new fq9((Object) this, (Object) storyItem2, L, (byte) 24), new tv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, ii6.M0(2131744365, null), new j20(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, ii6.M0(2131744349, null), new qla((Object) this, (Object) bb7Var, (Object) view, i, (byte) 4), false);
                    final byte b3 = 3;
                    if (x0) {
                        int x1 = x1(getClosestTab());
                        String v = getStoriesController().v(x1, j);
                        L.b(R.drawable.tabs_reorder, ii6.M0(2131744350, null), new uoa(this, x1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, ii6.M0(2131744351, null), new qla((Object) this, x1, (Object) storyItem, (Object) v, (byte) 5), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (zqaVar = this.f0) != null && (vfbVar = zqaVar.s) != null) {
                            if (vfbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, ii6.M0(2131744347, null), new Runnable(this) { // from class: cpa
                                    public final /* synthetic */ rsa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        rsa rsaVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rsaVar.I1, rsaVar.getContext());
                                                String M0 = ii6.M0(2131751446, null);
                                                de deVar = alertDialog$Builder.a;
                                                deVar.S = M0;
                                                deVar.U = ii6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(ii6.M0(2131751557, null), new gpa(rsaVar, storyItem3));
                                                alertDialog$Builder.g(ii6.M0(2131752564, null), new kja((byte) 6));
                                                deVar.show();
                                                deVar.i();
                                                break;
                                            case 1:
                                                rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                rsaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, ii6.M0(2131744352, null), new Runnable(this) { // from class: cpa
                                    public final /* synthetic */ rsa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        rsa rsaVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rsaVar.I1, rsaVar.getContext());
                                                String M0 = ii6.M0(2131751446, null);
                                                de deVar = alertDialog$Builder.a;
                                                deVar.S = M0;
                                                deVar.U = ii6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(ii6.M0(2131751557, null), new gpa(rsaVar, storyItem3));
                                                alertDialog$Builder.g(ii6.M0(2131752564, null), new kja((byte) 6));
                                                deVar.show();
                                                deVar.i();
                                                break;
                                            case 1:
                                                rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                rsaVar.G0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, ii6.M0(2131744357, null), new Runnable(this) { // from class: cpa
                            public final /* synthetic */ rsa b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                rsa rsaVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rsaVar.I1, rsaVar.getContext());
                                        String M0 = ii6.M0(2131751446, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = ii6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(ii6.M0(2131751557, null), new gpa(rsaVar, storyItem3));
                                        alertDialog$Builder.g(ii6.M0(2131752564, null), new kja((byte) 6));
                                        deVar.show();
                                        deVar.i();
                                        break;
                                    case 1:
                                        rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        rsaVar.G0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, ii6.M0(2131751557, null), new Runnable(this) { // from class: cpa
                        public final /* synthetic */ rsa b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            rsa rsaVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rsaVar.I1, rsaVar.getContext());
                                    String M0 = ii6.M0(2131751446, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = ii6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(ii6.M0(2131751557, null), new gpa(rsaVar, storyItem3));
                                    alertDialog$Builder.g(ii6.M0(2131752564, null), new kja((byte) 6));
                                    deVar.show();
                                    deVar.i();
                                    break;
                                case 1:
                                    rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    rsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    rsaVar.G0(storyItem3);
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
        vfb vfbVar;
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
            bb7 bb7Var = (bb7) sparseArrayArr[0].valueAt(i);
            zqa zqaVar = this.f0;
            if (zqaVar != null && (vfbVar = zqaVar.s) != null && !vfbVar.m(bb7Var.f1())) {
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
        mpa mpaVar;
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
        jsa jsaVar;
        mqa mqaVar = this.L0;
        if (mqaVar == null) {
            return;
        }
        boolean z12 = !this.G1.t() ? false : z;
        boolean z13 = (this.W == null || (jsaVar = this.x1) == null || !jsaVar.f) ? false : true;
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
        mpa mpaVar2 = this.b0;
        int i15 = i13;
        boolean z15 = (mpaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z16 = z12;
                int i17 = this.W1 == mqaVar.p0 ? i : 0;
                boolean z17 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z17 == mqaVar.e(8) ? i18 + 1 : i18;
                if (z14 != mqaVar.e(13)) {
                    i2++;
                }
                if (u0() != mqaVar.e(8)) {
                    i2++;
                }
                if (z15 == mqaVar.e(14) || (mpaVar2 != null && z15 && this.V1 != mpaVar2.getLastEmojisHash())) {
                    i2++;
                }
                w0 = w0();
                int i19 = 14;
                dra draVar = this.d0;
                int[] iArr2 = this.a1;
                if (w0) {
                    z3 = z15;
                    int i20 = i2;
                    int i21 = (draVar.d == null ? i : false) == mqaVar.e(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z10 = i;
                        i8 = 0;
                    } else {
                        z10 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z10 == mqaVar.e(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z11 = i;
                        i9 = z11;
                    } else {
                        i9 = i;
                        z11 = false;
                    }
                    int i24 = i23;
                    int i25 = z11 == mqaVar.e(i9) ? i24 + 1 : i24;
                    if (si3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == mqaVar.e(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == mqaVar.e(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == mqaVar.e(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == mqaVar.e(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == mqaVar.e(6) ? i30 + 1 : i30;
                    boolean z18 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z18 != mqaVar.e(10) ? i32 + 1 : i32;
                    z4 = k0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z5 = z18;
                    if (z4 != mqaVar.e(11)) {
                        i2++;
                    }
                    if (z13 != mqaVar.e(12)) {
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
                        TransitionManager.beginDelayedTransition(mqaVar.getTabsContainer(), transitionSet);
                        mqaVar.V = mqaVar.w;
                        mqaVar.W = mqaVar.x;
                    } else {
                        iArr = iArr2;
                        z6 = z13;
                    }
                    SparseArray g = mqaVar.g();
                    if (i2 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (u0()) {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                        arrayList.add(new Pair(8, ii6.M0(2131746277, null)));
                        mqaVar.c0 = (short) 420;
                    } else {
                        z7 = z14;
                        z8 = z4;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, ii6.M0(2131746334, str)));
                    } else if ((si3.D(j) || si3.y(j)) && !si3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || w0())) && l0())) {
                        if (n0()) {
                            arrayList.add(new Pair(9, ii6.M0(2131746369, null)));
                            mqaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, ii6.M0(2131746277, null)));
                            if (w0()) {
                                arrayList.add(new Pair(9, ii6.M0(2131746369, null)));
                            }
                        }
                    }
                    if (z3) {
                        String M02 = ii6.M0(2131746318, null);
                        HashMap hashMap = k39.a0;
                        v6b v6bVar = mpaVar2.d;
                        Object obj2 = "";
                        if (v6bVar == null) {
                            mpaVar = mpaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = v6bVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = g;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(glc.t0), Long.valueOf(mpaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (v6bVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                mpaVar = mpaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    mpaVar = mpaVar2;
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
                                    mpaVar2 = mpaVar;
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
                                    this.V1 = mpaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.V1 = mpaVar.getLastEmojisHash();
                            }
                        }
                        z9 = z6;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.V1 = mpaVar.getLastEmojisHash();
                    } else {
                        sparseArray = g;
                        num = 4;
                        i3 = i12;
                        z9 = z6;
                    }
                    if (z7) {
                        arrayList.add(new Pair(13, ii6.M0(2131746334, null)));
                    }
                    int i35 = 2131745047;
                    if (!w0()) {
                        if (z8) {
                            str3 = null;
                            arrayList.add(new Pair(11, ii6.M0(2131745547, null)));
                        } else {
                            str3 = null;
                        }
                        if (draVar.d != null) {
                            arrayList.add(new Pair(7, ii6.M0(2131749150, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && draVar.d == null) {
                                arrayList.add(new Pair(0, ii6.M0(2131745040, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, ii6.M0(2131745041, null)));
                                if (z9) {
                                    arrayList.add(new Pair(12, ii6.M0(2131745533, str4)));
                                    mj7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, ii6.M0(2131745048, null)));
                                } else {
                                    str5 = null;
                                }
                                if (si3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, ii6.M0(2131745044, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, ii6.M0(2131745039, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, ii6.M0(2131745037, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, ii6.M0(2131745039, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, ii6.M0(2131745036, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, ii6.M0(2131745047, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, ii6.M0(2131745046, str5)));
                                }
                                if (z5) {
                                    arrayList.add(new Pair(10, ii6.M0(i3 > 0 ? 2131744952 : 2131744948, null)));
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
                    if (mqaVar.p0) {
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
                                        M0 = ii6.M0(2131745040, null);
                                    } else if (i36 == 1) {
                                        M0 = ii6.M0(2131745048, null);
                                    } else if (i36 == 2) {
                                        M0 = ii6.M0(2131745036, null);
                                    } else if (i36 == 3) {
                                        M0 = ii6.M0(2131745044, null);
                                    } else if (i36 == 4) {
                                        M0 = ii6.M0(2131745039, null);
                                    } else if (i36 == 5) {
                                        M0 = ii6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = ii6.M0(2131746277, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = ii6.M0(2131746318, null);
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
                                if (mqaVar.e(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    mqaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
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
                this.W1 = mqaVar.p0;
                mqaVar.c();
                W0();
                D();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z162 = z12;
        if (this.W1 == mqaVar.p0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z17 == mqaVar.e(8)) {
        }
        if (z14 != mqaVar.e(13)) {
        }
        if (u0() != mqaVar.e(8)) {
        }
        if (z15 == mqaVar.e(14)) {
        }
        i2++;
        w0 = w0();
        int i192 = 14;
        dra draVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (w0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.W1 = mqaVar.p0;
        mqaVar.c();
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
        lra[] lraVarArr = this.n0;
        if (f != 1.0f || lraVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                lraVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth() - (lraVarArr[0].getMeasuredWidth() * f));
            } else {
                lraVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                lraVarArr[1].setTranslationX((lraVarArr[0].getMeasuredWidth() * f) - lraVarArr[0].getMeasuredWidth());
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
                lra lraVar = lraVarArr[0];
                lraVarArr[0] = lraVarArr[1];
                lraVarArr[1] = lraVar;
                lraVar.setVisibility(8);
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
        lra[] lraVarArr = this.n0;
        lra lraVar = lraVarArr[0];
        if (lraVar == null) {
            return null;
        }
        int i = lraVar.F;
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
                hoa.A(T);
            } else if (Y(lraVarArr[0].F) >= 5 || x0(lraVarArr[0].F)) {
                hoa.E(T);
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
        lra[] lraVarArr = this.n0;
        lra lraVar = lraVarArr[0];
        if (lraVar == null) {
            return null;
        }
        if (this.n1 && m0(lraVar.F)) {
            return null;
        }
        int i = lraVarArr[0].F;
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
                hoa.A(T);
            } else if (Y(lraVarArr[0].F) >= 5 || x0(lraVarArr[0].F)) {
                hoa.E(T);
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
        lra[] lraVarArr = this.n0;
        lra lraVar = lraVarArr[1];
        if (lraVar != null && h0(lraVar.F)) {
            f2 = 0.0f + f;
        }
        lra lraVar2 = lraVarArr[0];
        return (lraVar2 == null || !h0(lraVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public void W0() {
        boolean z = w0() || n0();
        msa msaVar = this.h0.x;
        if (msaVar != null) {
            msaVar.b(z && getClosestTab() == 9);
        }
        msa msaVar2 = this.f0.x;
        if (msaVar2 != null) {
            msaVar2.b(z && getClosestTab() == 8);
        }
        for (qsa qsaVar : this.r2.values()) {
            psa psaVar = qsaVar.c;
            if (psaVar.s != null) {
                psaVar.x.b(z && getClosestTab() == qsaVar.a);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            jqa jqaVar = this.M0;
            t7Var.setSearchFieldHint(ii6.M0((jqaVar != null && jqaVar.a() && getSelectedTab() == 11) ? 2131745508 : 2131745476, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        lra[] lraVarArr = this.n0;
        lra lraVar = lraVarArr[1];
        if (lraVar != null && t0(lraVar.F) && lraVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        lra lraVar2 = lraVarArr[0];
        return (lraVar2 == null || !t0(lraVar2.F) || lraVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        osa A1;
        vfb vfbVar;
        if (!m0(i) || (A1 = A1(i)) == null || (vfbVar = A1.s) == null) {
            return 0;
        }
        return vfbVar.g();
    }

    public final void Y0(int i, long j, e eVar) {
        new jba(eVar, j, this.p1[1], new rt7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        qpa qpaVar = this.c0;
        return (int) ((qpaVar == null || !(x0(i) || i == 8)) ? 0.0f : qpaVar.getVisibilityFactor() * bm.M(40.0f));
    }

    public final void Z0(int i, long j, e eVar) {
        dk.s0(eVar, ii6.M0(2131751557, null), bm.V2(ii6.a0(null, null, 2131744355, getStoriesController().v(i, j))), ii6.M0(2131751557, null), true, new ld2((Object) this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        ayb resourceProvider = eVar.getResourceProvider();
        fg fgVar = new fg((Object) this, j, i, (byte) 6);
        Pattern pattern = dk.a;
        dk.O(context, eVar, ii6.M0(2131744342, null), ii6.M0(2131744341, null), ii6.M0(2131744340, null), v, 12, ii6.M0(2131745920, null), resourceProvider, fgVar);
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.ui));
        hashSet.add(Integer.valueOf(eyb.X5));
        hashSet.add(Integer.valueOf(eyb.si));
        hashSet.add(Integer.valueOf(eyb.ti));
        hashSet.add(Integer.valueOf(eyb.E6));
        hashSet.add(Integer.valueOf(eyb.D6));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.kj));
        hashSet.add(Integer.valueOf(eyb.ri));
        hashSet.add(Integer.valueOf(eyb.u6));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.T8));
        hashSet.add(Integer.valueOf(eyb.R8));
        hashSet.add(Integer.valueOf(eyb.s6));
        hashSet.add(Integer.valueOf(eyb.g6));
        hashSet.add(Integer.valueOf(eyb.di));
        hashSet.add(Integer.valueOf(eyb.Y6));
        hashSet.add(Integer.valueOf(eyb.Z6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.r7));
        hashSet.add(Integer.valueOf(eyb.n7));
        hashSet.add(Integer.valueOf(eyb.q7));
        hashSet.add(Integer.valueOf(eyb.Vd));
        hashSet.add(Integer.valueOf(eyb.hd));
    }

    public final void b1(int i, boolean z) {
        lra[] lraVarArr = this.n0;
        if (lraVarArr[0].F == i) {
            return;
        }
        lra lraVar = lraVarArr[1];
        lraVar.F = i;
        lraVar.setVisibility(0);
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
            lra[] lraVarArr = this.n0;
            if (i2 >= lraVarArr.length) {
                break;
            }
            lra lraVar = lraVarArr[i2];
            if (lraVar != null) {
                int i4 = lraVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = lraVarArr[i2].getTranslationX();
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
            lra[] lraVarArr = this.n0;
            if (i2 >= lraVarArr.length) {
                return f;
            }
            lra lraVar = lraVarArr[i2];
            if (lraVar != null) {
                int i3 = lraVar.F;
                if ((z && i == 8 && x0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(lraVarArr[i2].getTranslationX() / getWidth())) + f;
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
    @Override // ov7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        upa upaVar;
        bb7 bb7Var;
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
        wqa wqaVar;
        upa upaVar2;
        int i7;
        int i8;
        upa upaVar3;
        int i9 = sv7.X;
        dg9 dg9Var = this.R;
        dg9 dg9Var2 = this.P;
        fsa fsaVar = this.M;
        dg9 dg9Var3 = this.O;
        dg9 dg9Var4 = this.N;
        e eVar = this.y1;
        asa asaVar = this.Q;
        wqa wqaVar2 = this.K;
        long j = this.m1;
        lra[] lraVarArr = this.n0;
        gsa[] gsaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != gsaVarArr[intValue3].p) {
                if (this.x1 == null || !gsaVarArr[intValue3].a.isEmpty() || gsaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    dg9Var = wqaVar2;
                } else if (intValue3 == 1) {
                    dg9Var = dg9Var4;
                } else if (intValue3 == 2) {
                    dg9Var = dg9Var3;
                } else if (intValue3 == 3) {
                    dg9Var = fsaVar;
                } else if (intValue3 == 4) {
                    dg9Var = dg9Var2;
                } else if (intValue3 != 5) {
                    dg9Var = intValue3 == 15 ? asaVar : null;
                }
                if (dg9Var != null) {
                    for (int i10 = 0; i10 < lraVarArr.length; i10++) {
                        lra lraVar = lraVarArr[i10];
                        if (lraVar != null && (upaVar2 = lraVar.h) != null && upaVar2.getAdapter() == dg9Var) {
                            lraVarArr[i10].h.H0();
                        }
                    }
                    dg9Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = si3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                gsaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                dg9Var = wqaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                dg9Var = dg9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                dg9Var = dg9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                dg9Var = fsaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                dg9Var = dg9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                dg9Var = asaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                dg9Var = null;
            }
            int size2 = gsaVarArr[i7].a.size();
            if (dg9Var != null) {
                i8 = dg9Var.b();
                if (dg9Var instanceof zf9) {
                    ((zf9) dg9Var).L();
                }
            } else {
                i8 = 0;
            }
            gsaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    bb7 bb7Var2 = (bb7) arrayList.get(size3);
                    if (gsaVarArr[i7].a(bb7Var2, i11, r13, B)) {
                        sparseBooleanArray.put(bb7Var2.f1(), r13);
                        gsa gsaVar = gsaVarArr[i7];
                        int i12 = gsaVar.m - r13;
                        gsaVar.m = i12;
                        if (i12 < 0) {
                            gsaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                gsaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                gsa gsaVar2 = gsaVarArr[i7];
                if (gsaVar2.l) {
                    gsaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    bb7 bb7Var3 = (bb7) arrayList.get(i13);
                    if (gsaVarArr[i7].a(bb7Var3, i11, r12, B)) {
                        sparseBooleanArray.put(bb7Var3.f1(), true);
                        gsa gsaVar3 = gsaVarArr[i7];
                        int i14 = gsaVar3.n - 1;
                        gsaVar3.n = i14;
                        if (i14 < 0) {
                            gsaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                gsa gsaVar4 = gsaVarArr[i7];
                if (gsaVar4.o && gsaVar4.a.size() > 0) {
                    gsa gsaVar5 = gsaVarArr[i7];
                    gsaVar5.k = ((bb7) gsaVar5.a.get(0)).f1();
                }
                gsaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                gsa gsaVar6 = gsaVarArr[i7];
                if (gsaVar6.i[i11]) {
                    int size4 = gsaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += gsaVarArr[i7].m;
                    }
                    gsaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                gsa gsaVar7 = gsaVarArr[i7];
                if (gsaVar7.i[i11] && this.f1 != 0) {
                    gsaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, gsaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), gsaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (dg9Var != null) {
                upa upaVar4 = null;
                for (int i16 = 0; i16 < lraVarArr.length; i16++) {
                    lra lraVar2 = lraVarArr[i16];
                    if (lraVar2 != null && (upaVar3 = lraVar2.h) != null && upaVar3.getAdapter() == dg9Var) {
                        upa upaVar5 = lraVarArr[i16].h;
                        upaVar5.H0();
                        upaVar4 = upaVar5;
                    }
                }
                int b = dg9Var.b();
                if (dg9Var != wqaVar2) {
                    try {
                        dg9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (wqaVar2.b() == i8) {
                    bm.Y3(upaVar4);
                } else {
                    wqaVar2.f();
                }
                if (!gsaVarArr[i15].a.isEmpty() || gsaVarArr[i15].g) {
                    if (upaVar4 != null && (dg9Var == wqaVar2 || b >= i8)) {
                        j(upaVar4, i8, sparseBooleanArray);
                    }
                } else if (upaVar4 != null) {
                    j(upaVar4, i8, sparseBooleanArray);
                }
                if (upaVar4 != null && !gsaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (lraVarArr[i17].F == 0) {
                                ((ob6) upaVar4.getLayoutManager()).g1(wqaVar2.L(0), 0);
                            }
                        }
                    } else {
                        i1();
                    }
                }
            }
            gsa gsaVar8 = gsaVarArr[i15];
            if (gsaVar8.o) {
                if (gsaVar8.a.size() == 0) {
                    L0(i15);
                } else {
                    gsaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == sv7.v) {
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
                        wqaVar = wqaVar2;
                        if (i6 < size) {
                            break;
                        }
                        int i19 = 0;
                        while (i19 < gsaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (gsaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
                                i18 = i19;
                                z4 = true;
                            }
                            i19++;
                            arrayList2 = arrayList3;
                        }
                        i6++;
                        wqaVar2 = wqaVar;
                    }
                    if (z4) {
                        this.e1 = true;
                        if (wqaVar != null) {
                            wqaVar.f();
                        }
                        if (dg9Var4 != null) {
                            dg9Var4.f();
                        }
                        if (dg9Var3 != null) {
                            dg9Var3.f();
                        }
                        if (fsaVar != null) {
                            fsaVar.X(false);
                        }
                        if (dg9Var2 != null) {
                            dg9Var2.f();
                        }
                        if (asaVar != null) {
                            asaVar.f();
                        }
                        if (dg9Var != null) {
                            dg9Var.f();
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
                wqaVar = wqaVar2;
                if (i6 < size) {
                }
                i6++;
                wqaVar2 = wqaVar;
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
                bb7 bb7Var4 = (bb7) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (bb7.o1(bb7Var4.k) == null || bb7Var4.q5()) {
                    i4 = i20;
                } else {
                    int h0 = qy6.h0(bb7Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    gsa gsaVar9 = gsaVarArr[h0];
                    if (gsaVar9.l) {
                        z = z5;
                        if (gsaVar9.a(bb7Var4, bb7.B0(bb7Var4.k) == j ? 0 : 1, true, B3)) {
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
                while (i21 < lraVarArr.length) {
                    int i22 = lraVarArr[i21].F;
                    dg9 dg9Var5 = i22 == 0 ? wqaVar2 : i22 == z7 ? dg9Var4 : i22 == 2 ? dg9Var3 : i22 == 3 ? fsaVar : i22 == 4 ? dg9Var2 : i22 == 5 ? dg9Var : i22 == 15 ? asaVar : null;
                    if (dg9Var5 != null) {
                        dg9Var5.b();
                        wqaVar2.f();
                        dg9Var4.f();
                        dg9Var3.f();
                        fsaVar.X(false);
                        dg9Var2.f();
                        asaVar.f();
                        dg9Var.f();
                    }
                    i21++;
                    z7 = true;
                }
                S1(z7);
                return;
            }
            return;
        }
        if (i == sv7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (gsa gsaVar10 : gsaVarArr) {
                    gsaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = sv7.j2;
        int i25 = sv7.h2;
        int i26 = sv7.i2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((bb7) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < lraVarArr.length; i27++) {
                        int childCount = lraVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = lraVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof foa) {
                                foa foaVar = (foa) childAt;
                                if (foaVar.getMessage() != null) {
                                    foaVar.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i29 = 0; i29 < lraVarArr.length; i29++) {
                lra lraVar3 = lraVarArr[i29];
                if (lraVar3 != null && (upaVar = lraVar3.h) != null) {
                    int childCount2 = upaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = lraVarArr[i29].h.getChildAt(i30);
                        if (childAt2 instanceof foa) {
                            foa foaVar2 = (foa) childAt2;
                            if (foaVar2.getMessage() != null) {
                                foaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == sv7.C5) {
            vfb vfbVar = (vfb) objArr[0];
            zqa zqaVar = this.f0;
            if (zqaVar == null || vfbVar != zqaVar.s) {
                kpa kpaVar = this.h0;
                if (kpaVar == null || vfbVar != kpaVar.s) {
                    Iterator it = this.r2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        qsa qsaVar = (qsa) it.next();
                        if (qsaVar.c.s == vfbVar) {
                            i3 = qsaVar.a;
                            break;
                        }
                    }
                } else {
                    i3 = 9;
                }
            } else {
                i3 = 8;
            }
            lra R = R(i3);
            if (R != null) {
                if (R.b != (vfbVar.g() > 0)) {
                    R.b = vfbVar.g() > 0;
                    I1(R, true);
                }
            }
            if (R != null) {
                bm.s2(R.h);
                if (R.h.getLayoutManager() instanceof ob6) {
                    eg9 eg9Var = R.h;
                    A(R, eg9Var, (ob6) eg9Var.getLayoutManager());
                }
            }
            fra fraVar = this.G1;
            if (fraVar != null) {
                fraVar.W();
                return;
            }
            return;
        }
        if (i == sv7.A5) {
            for (lra lraVar4 : lraVarArr) {
                if (lraVar4 != null && lraVar4.h != null && m0(lraVar4.F)) {
                    if (!o0() || lraVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < lraVar4.h.getChildCount(); i31++) {
                            View childAt3 = lraVar4.h.getChildAt(i31);
                            if (childAt3 instanceof usa) {
                                usa usaVar = (usa) childAt3;
                                io ioVar = usaVar.O;
                                if (!usaVar.e0 || (bb7Var = usaVar.n) == null || (storyItem = bb7Var.l) == null || (storyViews = storyItem.views) == null) {
                                    usaVar.M = false;
                                    ioVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    usaVar.M = i32 > 0;
                                    ioVar.t(bm.p0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        bm.s2(lraVar4.h);
                    }
                }
            }
            return;
        }
        if (i == sv7.i3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                S1(true);
                z();
                return;
            }
            return;
        }
        int i33 = sv7.j3;
        csa csaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                csaVar.F(true);
                S1(true);
                z();
                W0();
                return;
            }
            return;
        }
        if (i == sv7.r) {
            csaVar.F(true);
            return;
        }
        if (i == sv7.J3) {
            if (((Long) objArr[0]).longValue() == j) {
                S1(true);
                return;
            }
            return;
        }
        if (i == sv7.a4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                dra draVar = this.d0;
                if (draVar != null) {
                    TLRPC.ChatFull chatFull = draVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < draVar.d.participants.participants.size(); i34++) {
                            draVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (lra lraVar5 : lraVarArr) {
                        if (lraVar5.F == 7) {
                            bm.Y3(lraVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == sv7.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < lraVarArr.length; i35++) {
                if (lraVarArr[i35].h.getAdapter() == asaVar) {
                    upa upaVar6 = lraVarArr[i35].h;
                    ArrayList arrayList6 = asaVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        bb7 bb7Var5 = (bb7) arrayList6.get(i36);
                        if (bb7Var5 != null && bb7Var5.E1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = bb7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                bb7.h6(tL_messageMediaPoll, pollResults);
                                asaVar.g(i36);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mqa mqaVar = this.L0;
        if (mqaVar != null) {
            canvas.save();
            canvas.translate(mqaVar.getX(), mqaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        iqa iqaVar = this.U0;
        if (iqaVar != null) {
            int i = iqaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(iqaVar.getX(), iqaVar.getY());
                iqaVar.setDrawOverlay(true);
                iqaVar.draw(canvas);
                iqaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof lra) && this.l2 < this.j2) {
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
        lra[] lraVarArr = this.n0;
        float top = lraVarArr[0].getTop();
        qpa qpaVar = this.c0;
        if (qpaVar != null && ((i = lraVarArr[0].F) == 8 || x0(i))) {
            top -= qpaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + bm.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final int e0(int i) {
        ayb aybVar = this.I1;
        return aybVar != null ? aybVar.i(i) : eyb.v0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        zqa zqaVar = this.f0;
        if (zqaVar == null || zqaVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().n4.y2.f()) {
            o40.w(ii6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        vfb vfbVar = zqaVar.s;
        int i = vfbVar.c;
        ArrayList arrayList2 = vfbVar.g;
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
        boolean z4 = arrayList3.size() > mj7.s1(i).n4.y2.f();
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
                vfbVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = mj7.s1(i).j1(vfbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new eh2((byte) 11));
            }
            z3 = z4;
        }
        if (z3) {
            o40.w(ii6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            m41.b0(eVar).I(R.raw.ic_pin, bm.V2(ii6.G(arrayList.size(), "StoriesPinned", new Object[0])), ii6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            o40.w(ii6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), m41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final void f(View view) {
        lra[] lraVarArr = this.n0;
        addView(view, Math.max(indexOfChild(lraVarArr[0]), indexOfChild(lraVarArr[1])) + 1, j3f.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final boolean f1(MotionEvent motionEvent, boolean z) {
        lra lraVar;
        lpa lpaVar;
        int closestTab = getClosestTab();
        mqa mqaVar = this.L0;
        int i = -1;
        int i2 = mqaVar.P.get(mqaVar.n + (z ? 1 : -1), -1);
        qpa qpaVar = this.c0;
        if (qpaVar != null) {
            if (x0(closestTab) || closestTab == 8) {
                etc etcVar = qpaVar.b;
                i = etcVar.c0.get(etcVar.G + (z ? 1 : -1), -1);
            } else if (x0(i2) || i2 == 8) {
                i = qpaVar.getCurrentAlbumId();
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
                lra[] lraVarArr = this.n0;
                lra lraVar2 = lraVarArr[0];
                if (lraVar2 != null && lraVar2.F == 13 && (lpaVar = this.a0) != null) {
                    ds0 ds0Var = lpaVar.n;
                    if (!z) {
                    }
                }
                lra lraVar3 = lraVarArr[0];
                mpa mpaVar = this.b0;
                if (lraVar3 != null && lraVar3.F == 14 && mpaVar != null) {
                    ds0 ds0Var2 = mpaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (lraVar = lraVarArr[0]) == null || lraVar.F != 13) && ((mpaVar == null || !mpaVar.h()) && (qpaVar == null || !qpaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    mqaVar.setEnabled(false);
                    lra lraVar4 = lraVarArr[1];
                    lraVar4.F = i2;
                    lraVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth());
                    } else {
                        lraVarArr[1].setTranslationX(-lraVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) ii6.M0(2131746344, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new ip2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) ii6.M0(2131744369, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        bb7 bb7Var;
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
                if (num.intValue() > 0 && (bb7Var = (bb7) sparseArrayArr[i].get(num.intValue())) != null && (message = bb7Var.k) != null && message.noforwards) {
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

    public SparseArray<bb7> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        lra lraVar;
        lra lraVar2;
        vfb vfbVar;
        vfb vfbVar2;
        float f = 1.0f;
        lra[] lraVarArr = this.n0;
        if (lraVarArr != null && (lraVar = lraVarArr[0]) != null && (lraVar2 = lraVarArr[1]) != null && lraVar.w != null && lraVar2.w != null) {
            int i = lraVar.F;
            int i2 = lraVar2.F;
            boolean z = x0(i) || i == 8;
            boolean z3 = x0(i2) || i2 == 8;
            if (z || z3) {
                float visibilityFactor = 1.0f - lraVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - lraVarArr[1].w.getVisibilityFactor();
                osa A1 = A1(lraVarArr[0].F);
                if (i == 8 || (A1 != null && (vfbVar2 = A1.s) != null && vfbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                osa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (vfbVar = A12.s) == null || vfbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return bm.U1(visibilityFactor, f, Math.abs(lraVarArr[0].getTranslationX() / lraVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        lra[] lraVarArr = this.n0;
        lra lraVar = lraVarArr[1];
        if (lraVar != null && lraVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return lraVarArr[1].F;
            }
            if (Math.abs(lraVarArr[1].getTranslationX()) < lraVarArr[1].getMeasuredWidth() / 2.0f) {
                return lraVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public eg9 getCurrentListView() {
        xqa xqaVar;
        lra lraVar = this.n0[0];
        int i = lraVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (xqaVar = this.W) == null) ? lraVar.h : xqaVar.a.A0;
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

    public hb9 getSearchOptionsItem() {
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
        qpa qpaVar = this.c0;
        if (qpaVar != null && currentTabId == 8) {
            int currentAlbumId = qpaVar.getCurrentAlbumId();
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
            lra[] lraVarArr = this.n0;
            if (i >= lraVarArr.length) {
                return f;
            }
            lra lraVar = lraVarArr[i];
            if (lraVar != null) {
                f = ((1.0f - Math.abs(lraVar.getTranslationX() / getWidth())) * lraVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<izb> getThemeDescriptions() {
        ArrayList<izb> arrayList = new ArrayList<>();
        arrayList.add(new izb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.t6));
        int i = eyb.t8;
        arrayList.add(new izb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new izb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new izb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = eyb.s8;
        ImageView imageView = this.F0;
        arrayList.add(new izb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (hzb) null, i2));
        arrayList.add(new izb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
        arrayList.add(new izb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (hzb) null, eyb.pi));
        mqa mqaVar = this.L0;
        arrayList.add(new izb(mqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.oi));
        arrayList.add(new izb(mqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.ni));
        arrayList.add(new izb(mqaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.qi));
        iqa iqaVar = this.U0;
        if (iqaVar != null) {
            arrayList.add(new izb(iqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (hzb) null, eyb.p7));
            arrayList.add(new izb(iqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (hzb) null, eyb.o7));
            arrayList.add(new izb(iqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (hzb) null, eyb.s7));
            arrayList.add(new izb(iqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (hzb) null, eyb.u7));
        }
        final int i3 = 0;
        while (true) {
            lra[] lraVarArr = this.n0;
            if (i3 >= lraVarArr.length) {
                return arrayList;
            }
            hzb hzbVar = new hzb() { // from class: fpa
                @Override // hzb
                public final void b() {
                    lra[] lraVarArr2 = rsa.this.n0;
                    int i4 = i3;
                    upa upaVar = lraVarArr2[i4].h;
                    if (upaVar != null) {
                        int childCount = upaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = lraVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof vsa) {
                                vsa vsaVar = (vsa) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    vsaVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof h49) {
                                ((h49) childAt).A(0);
                            } else if (childAt instanceof clc) {
                                ((clc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // hzb
                public final void a(float f) {
                }
            };
            arrayList.add(new izb(lraVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.m8));
            arrayList.add(new izb(lraVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.c6));
            arrayList.add(new izb(lraVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.W6));
            int i4 = eyb.b6;
            arrayList.add(new izb(lraVarArr[i3].h, 0, new Class[]{nh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (hzb) null, i4));
            arrayList.add(new izb(lraVarArr[i3].h, 0, new Class[]{clc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, hzbVar, eyb.h6));
            arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.I7));
            arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.J7));
            arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.K7));
            arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.L7));
            arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.M7));
            arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.N7));
            arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, hzbVar, eyb.O7));
            int i5 = eyb.c7;
            arrayList.add(new izb(lraVarArr[i3].h, TLObject.FLAG_13, new Class[]{joa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i5));
            int i6 = eyb.e7;
            arrayList.add(new izb(lraVarArr[i3].h, TLObject.FLAG_14, new Class[]{joa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i6));
            arrayList.add(new izb(lraVarArr[i3].h, 8, new Class[]{joa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (hzb) null, eyb.ij));
            arrayList.add(new izb(lraVarArr[i3].h, 0, new Class[]{nh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (hzb) null, i4));
            arrayList.add(new izb(lraVarArr[i3].h, TLObject.FLAG_13, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i5));
            arrayList.add(new izb(lraVarArr[i3].h, TLObject.FLAG_14, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i6));
            arrayList.add(new izb(lraVarArr[i3].h, TLObject.FLAG_13, new Class[]{moa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i5));
            arrayList.add(new izb(lraVarArr[i3].h, TLObject.FLAG_14, new Class[]{moa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i6));
            arrayList.add(new izb(lraVarArr[i3].h, TLObject.FLAG_13, new Class[]{vsa.class}, (Paint) null, (Drawable[]) null, hzbVar, i5));
            arrayList.add(new izb(lraVarArr[i3].h, TLObject.FLAG_14, new Class[]{vsa.class}, (Paint) null, (Drawable[]) null, hzbVar, i6));
            arrayList.add(new izb(lraVarArr[i3].h, 0, new Class[]{mz2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (hzb) null, eyb.ui));
            arrayList.add(new izb(lraVarArr[i3].h, TLObject.FLAG_13, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, hzbVar, i5));
            arrayList.add(new izb(lraVarArr[i3].h, TLObject.FLAG_14, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, hzbVar, i6));
            arrayList.add(new izb(lraVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (hzb) null, eyb.V6));
            arrayList.add(new izb(lraVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.A6));
            arrayList.add(new izb(lraVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.s6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(pra praVar, e eVar, long j, int i) {
        String p = j > 0 ? tlc.p(mj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : bf2.K(mj7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        e37.u(sb, mj7.s1(eVar.getCurrentAccount()).P2, "/", p, "/a/");
        sb.append(i);
        praVar.e2(R.drawable.media_share, new fq9((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 23), ii6.M0(2131744348, null), false, true);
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

    public final void h1(jg9 jg9Var) {
        if (jg9Var instanceof lsa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (jg9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        asa asaVar = this.Q;
        if (jg9Var == asaVar) {
            asaVar.r = null;
        }
    }

    public final void i(pra praVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = praVar.e2(R.drawable.msg_zoomin, new Runnable(this) { // from class: yoa
            public final /* synthetic */ rsa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                rsa rsaVar = this.b;
                switch (b2) {
                    case 0:
                        rsaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        rsaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, ii6.M0(2131748368, null), false, false);
        final byte b2 = 1;
        viewArr[1] = praVar.e2(R.drawable.msg_zoomout, new Runnable(this) { // from class: yoa
            public final /* synthetic */ rsa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                rsa rsaVar = this.b;
                switch (b22) {
                    case 0:
                        rsaVar.T1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        rsaVar.U1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, ii6.M0(2131748367, null), false, false);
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
        mpa mpaVar = this.b0;
        if (mpaVar != null && mpaVar.h()) {
            return mpaVar.g();
        }
        qpa qpaVar = this.c0;
        if (qpaVar == null || !qpaVar.f) {
            return false;
        }
        if (qpaVar.a()) {
            return true;
        }
        osa reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.N1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    public final void i1() {
        int i;
        int i2 = 0;
        while (true) {
            lra[] lraVarArr = this.n0;
            if (i2 >= lraVarArr.length) {
                return;
            }
            upa upaVar = lraVarArr[i2].h;
            if (upaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < upaVar.getChildCount(); i5++) {
                    View childAt = upaVar.getChildAt(i5);
                    if (childAt instanceof usa) {
                        usa usaVar = (usa) childAt;
                        int messageId = usaVar.getMessageId();
                        i4 = usaVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof joa) {
                        joa joaVar = (joa) childAt;
                        int f1 = joaVar.getMessage().f1();
                        i4 = joaVar.getTop();
                        i3 = f1;
                    }
                    if (childAt instanceof foa) {
                        foa foaVar = (foa) childAt;
                        i3 = foaVar.getMessage().f1();
                        i4 = foaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = lraVarArr[i2].F;
                    int i7 = -1;
                    if (m0(i6)) {
                        osa A1 = A1(i6);
                        if (A1 != null && A1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= A1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((bb7) A1.s.i.get(i8)).f1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        gsa[] gsaVarArr = this.w1;
                        if (i6 < gsaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= gsaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((bb7) gsaVarArr[i6].a.get(i9)).f1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = gsaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((ob6) upaVar.getLayoutManager()).g1(i, (-lraVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            lra lraVar = lraVarArr[i2];
                            lraVar.r.g1(i, (-lraVar.h.getPaddingTop()) + i4);
                        }
                    }
                }
            }
            i2++;
        }
    }

    public final void j(upa upaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = upaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = upaVar.getChildAt(i2);
            if (childAt instanceof ro4) {
                view = childAt;
            }
        }
        if (view != null) {
            upaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new rqa(this, upaVar, sparseBooleanArray, (ro4) view, i));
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
        this.O0.addListener(new pqa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        mqa mqaVar;
        if (this.R1 || (mqaVar = this.L0) == null) {
            return;
        }
        mqaVar.h(null, i, mqaVar.Q.get(i));
    }

    @Override // gi3
    public final void k(ki3 ki3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(ki3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        qmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = ki3Var.getDialogId();
        kgb a = kgb.a((eg9) ki3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? bm.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    public final void k1(float f, int i) {
        mqa mqaVar = this.L0;
        if (mqaVar != null) {
            mqaVar.j(f, x0(i) ? 8 : i);
        }
        qpa qpaVar = this.c0;
        if (qpaVar != null) {
            etc etcVar = qpaVar.b;
            if (x0(i)) {
                etcVar.h(f, x1(i));
            } else if (i == 8) {
                etcVar.h(f, 0);
            }
        }
    }

    @Override // gi3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof bl5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.n0;
            if (i >= lraVarArr.length) {
                if (this.G == 0) {
                    dra draVar = this.d0;
                    draVar.d = chatFull;
                    draVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < lraVarArr.length; i2++) {
                    lra lraVar = lraVarArr[i2];
                    if (lraVar.F == 7 && lraVar.h.getAdapter() != null) {
                        bm.s2(lraVarArr[i2].h);
                    }
                }
                return;
            }
            lra lraVar2 = lraVarArr[i];
            if (lraVar2.F == 7 && lraVar2.h.getAdapter() != null && lraVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void m(boolean z) {
        hb9 hb9Var = this.v0;
        if (hb9Var == null || this.b2 == z) {
            return;
        }
        this.b2 = z;
        if (z || hb9Var.getAnimatedDrawable().b0 >= 20) {
            hb9Var.getAnimatedDrawable().L(this.b2 ? 50 : 100);
        } else {
            hb9Var.getAnimatedDrawable().L(0);
        }
        hb9Var.getAnimatedDrawable().start();
    }

    public final void m1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        mpa mpaVar = this.b0;
        if (mpaVar != null) {
            if (mpaVar.N != i2 || mpaVar.O != i3) {
                mpaVar.N = i2;
                mpaVar.O = i3;
                mpaVar.setClipChildren(i2 == 0 && i3 == 0);
                mpaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                mpaVar.q();
            }
            K1();
        }
        for (lra lraVar : this.n0) {
            if (lraVar != null) {
                lraVar.setClipChildren(false);
                M1(lraVar);
                setPageOverscan(lraVar.h);
                setPageOverscan(lraVar.n);
                int paddingTop = lraVar.h.getPaddingTop();
                upa upaVar = lraVar.h;
                int paddingLeft = upaVar.getPaddingLeft();
                upa upaVar2 = lraVar.h;
                int V = V(lraVar.F);
                upaVar2.i3 = V;
                int paddingRight = lraVar.h.getPaddingRight();
                upa upaVar3 = lraVar.h;
                int U = U(w0());
                upaVar3.j3 = U;
                upaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - lraVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(lraVar.h, new toa(lraVar, paddingTop2, b));
                }
                lraVar.w.setPadding(0, i, 0, i4);
                xqa xqaVar = this.W;
                if (xqaVar != null && xqaVar.getParent() == lraVar) {
                    o1(bm.M(56.0f) + i, xqaVar);
                }
                lpa lpaVar = this.a0;
                if (lpaVar != null && lpaVar.getParent() == lraVar) {
                    o1(i, lpaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        lra R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.H0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            kra kraVar = R.n;
            if (m0) {
                kraVar.setAdapter(B1(this.s1));
            } else {
                kraVar.setAdapter(this.L);
            }
            kra kraVar2 = R.n;
            int paddingLeft = kraVar2.getPaddingLeft();
            kra kraVar3 = R.n;
            int V = V(R.F);
            kraVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            kra kraVar4 = R.n;
            int U = U(w0());
            kraVar4.j3 = U;
            kraVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.d0();
            int i3 = 0;
            while (true) {
                lra[] lraVarArr = this.n0;
                if (i3 >= lraVarArr.length) {
                    break;
                }
                lra lraVar = lraVarArr[i3];
                if (lraVar != null && ((i2 = lraVar.F) == 0 || m0(i2))) {
                    bm.Y3(lraVarArr[i3].h);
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
            ofFloat.addUpdateListener(new lqa(this, R, b));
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
        cva cvaVar = this.I;
        if (cvaVar != null) {
            cvaVar.Y(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        return j > 0 && (X1 = mj7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.n0;
            if (i >= lraVarArr.length) {
                return;
            }
            upa upaVar = lraVarArr[i].h;
            if (upaVar != null) {
                upaVar.getViewTreeObserver().addOnPreDrawListener(new sqa(this, i, b));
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
        rsa rsaVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        fra fraVar = this.G1;
        int height = fraVar.d() != null ? fraVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt == null || childAt.getVisibility() == 8) {
                rsaVar = this;
                i3 = i;
            } else if (childAt instanceof lra) {
                rsaVar = this;
                i3 = i;
                rsaVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                upa upaVar = ((lra) childAt).h;
                upaVar.setPadding(0, upaVar.g3, 0, upaVar.h3);
            } else {
                rsaVar = this;
                i3 = i;
                i4 = i2;
                rsaVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = rsaVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = rsaVar;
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
                    vm5 vm5Var = this.H1;
                    if (vm5Var != null) {
                        vm5Var.f(true);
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
                    lra[] lraVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!f1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            lraVarArr[0].setTranslationX(0.0f);
                            lraVarArr[1].setTranslationX(this.k1 ? lraVarArr[0].getMeasuredWidth() : -lraVarArr[0].getMeasuredWidth());
                            k1(0.0f, lraVarArr[1].F);
                            X0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= bm.c1(true, 0.3f) && Math.abs(x) > abs) {
                            f1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        lraVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth() + x);
                        } else {
                            lraVarArr[1].setTranslationX(x - lraVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / lraVarArr[0].getMeasuredWidth();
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
                        k1(abs2, lraVarArr[1].F);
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
            cva cvaVar = this.I;
            if (cvaVar != null) {
                if (z) {
                    R1();
                    cvaVar.f0();
                } else {
                    cvaVar.L();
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
            this.T1.addListener(new iaa((byte) 2, this, z));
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
            TLRPC.User X1 = mj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            lra[] lraVarArr = this.n0;
            if (i >= lraVarArr.length) {
                return false;
            }
            lra lraVar = lraVarArr[i];
            if (lraVar != null) {
                upa upaVar = lraVar.h;
                if (upaVar != null && upaVar.f0()) {
                    return true;
                }
                kra kraVar = lraVarArr[i].n;
                if (kraVar != null && kraVar.f0()) {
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
        lra R;
        rra rraVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && m0(i) && Y(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        gsa[] gsaVarArr = this.w1;
        if (z && (R = R(0)) != null) {
            ArrayList arrayList = gsaVarArr[0].e;
            int K0 = R.x.K0();
            if (K0 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        rraVar = null;
                        break;
                    } else {
                        if (K0 <= ((rra) arrayList.get(i3)).b) {
                            rraVar = (rra) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
                if (rraVar == null) {
                    rraVar = (rra) o40.h(1, arrayList);
                }
                if (rraVar != null) {
                    i2 = rraVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    y91 y91Var = new y91(gsaVarArr[0].q, i2, bundle);
                    y91Var.N = new a09(this, (byte) 12);
                    this.y1.presentFragment(y91Var);
                }
            }
        }
        i2 = 0;
        if (i != 9) {
        }
        y91 y91Var2 = new y91(gsaVarArr[0].q, i2, bundle);
        y91Var2.N = new a09(this, (byte) 12);
        this.y1.presentFragment(y91Var2);
    }

    public boolean s() {
        return !(this instanceof bl5);
    }

    public final boolean s0() {
        mpa mpaVar = this.b0;
        if (mpaVar != null && mpaVar.h()) {
            return true;
        }
        qpa qpaVar = this.c0;
        return qpaVar != null && qpaVar.f;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        qpa qpaVar = this.c0;
        if (x1 != i) {
            if (qpaVar != null) {
                qpaVar.b.f(i, qpaVar.d.i(i));
                return;
            }
            return;
        }
        qpaVar.setReorderingAlbums(true);
        qsa y1 = y1(i);
        psa psaVar = y1.c;
        lra R = R(y1.a);
        if (R == null) {
            return;
        }
        upa upaVar = R.h;
        for (int i2 = 0; i2 < upaVar.getChildCount(); i2++) {
            View childAt = upaVar.getChildAt(i2);
            if (childAt instanceof usa) {
                ((usa) childAt).l(true, true);
            }
        }
        if (psaVar != null) {
            if (!psaVar.y) {
                psaVar.y = true;
            }
            this.N1 = psaVar.P();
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
                    gsa[] gsaVarArr = this.w1;
                    if (i >= gsaVarArr.length) {
                        break;
                    }
                    if (gsaVarArr[i].b[1].size() == 0) {
                        gsa gsaVar = gsaVarArr[i];
                        gsaVar.j[1] = this.g1.migrated_from_max_id;
                        gsaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        mqa mqaVar = this.L0;
        if (mqaVar != null) {
            mqaVar.setInitialTabId(n0() ? 9 : 8);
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

    public void setForwardRestrictedHint(vm5 vm5Var) {
        this.H1 = vm5Var;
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
            lra[] lraVarArr = this.n0;
            if (i5 >= lraVarArr.length) {
                break;
            }
            lraVarArr[i5].setTranslationY(this.Q1);
            i5++;
        }
        rm3 rm3Var = this.S0;
        if (rm3Var == null) {
            iqa iqaVar = this.U0;
            if (iqaVar != null) {
                iqaVar.setTranslationY(bm.M(48.0f) + i2);
            }
        } else if (rm3Var != null) {
            rm3Var.setTranslationY(this.Q1);
        }
        this.R0 = i2;
        lm1 lm1Var = this.N0;
        lm1Var.setTranslationY((lm1Var.getTag() == null ? -bm.M(48.0f) : 0) + this.R0);
    }

    public void setPagesBackground(qra qraVar) {
        this.e2 = qraVar;
        for (lra lraVar : this.n0) {
            if (lraVar != null) {
                M1(lraVar);
                lraVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(m45 m45Var) {
        this.m2 = m45Var;
        mpa mpaVar = this.b0;
        if (mpaVar != null) {
            mpaVar.setGlassEngine(m45Var);
        }
        for (lra lraVar : this.n0) {
            if (lraVar != null) {
                lraVar.h.setCaptureSectionsDecoratorAllowed(true);
                m45Var.b(lraVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            lra[] lraVarArr = this.n0;
            if (lraVarArr != null) {
                for (lra lraVar : lraVarArr) {
                    if (lraVar != null) {
                        upa upaVar = lraVar.h;
                        int paddingLeft = upaVar.getPaddingLeft();
                        upa upaVar2 = lraVar.h;
                        int i2 = upaVar2.g3;
                        int paddingRight = upaVar2.getPaddingRight();
                        upa upaVar3 = lraVar.h;
                        int U = U(w0());
                        upaVar3.j3 = U;
                        upaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
            lra[] lraVarArr = this.n0;
            if (i >= lraVarArr.length) {
                return;
            }
            I1(lraVarArr[i], true);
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
            lra[] lraVarArr = this.n0;
            if (i2 >= lraVarArr.length) {
                break;
            }
            gqa gqaVar = lraVarArr[i2].w;
            int measuredHeight = getMeasuredHeight();
            lra lraVar = lraVarArr[i2];
            gqa gqaVar2 = lraVar.w;
            int i3 = lraVar.F;
            boolean z = i3 == 8 || x0(i3);
            int M2 = bm.M(12.0f) + bm.M(48.0f) + this.i2 + (z ? bm.M(42.0f) : 0);
            if (gqaVar2.a.getMeasuredHeight() > 0) {
                M = gqaVar2.a.getMeasuredHeight();
            } else {
                M = bm.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, bm.M(30.0f) + (((M2 << 1) + M) - (gqaVar2.getPaddingTop() - gqaVar2.getPaddingBottom()))))) / 2.0f;
            gqaVar.setTranslationY(f);
            lraVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        lpa lpaVar = this.a0;
        if (lpaVar != null) {
            lpaVar.setVisibleHeight(i);
        }
        mpa mpaVar = this.b0;
        if (mpaVar != null) {
            mpaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        lra lraVar;
        lra[] lraVarArr = this.n0;
        if (lraVarArr != null && (lraVar = lraVarArr[0]) != null) {
            boolean m0 = m0(lraVar.F);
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
        lra[] lraVarArr;
        lra lraVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            lraVarArr = this.n0;
            if (i >= lraVarArr.length) {
                lraVar = null;
                break;
            }
            int i2 = lraVarArr[i].F;
            if (i2 == 0 || m0(i2)) {
                break;
            } else {
                i++;
            }
        }
        lraVar = lraVarArr[i];
        if (lraVar != null) {
            int i3 = lraVar.F;
            this.s1 = i3;
            boolean m0 = m0(i3);
            int[] iArr = this.p1;
            int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
            this.t1 = T;
            if (T != iArr[m0 ? 1 : 0]) {
                if (this.n1 && m0(this.s1)) {
                    return;
                }
                lraVar.n.setVisibility(0);
                boolean m02 = m0(this.s1);
                kra kraVar = lraVar.n;
                if (m02) {
                    kraVar.setAdapter(B1(this.s1));
                } else {
                    kraVar.setAdapter(this.L);
                }
                kra kraVar2 = lraVar.n;
                kraVar2.setPadding(kraVar2.getPaddingLeft(), V(this.s1), lraVar.n.getPaddingRight(), U(w0()));
                lraVar.r.x1(T);
                lraVar.n.d0();
                lraVar.r.O = new kqa(this, lraVar, objArr == true ? 1 : 0);
                bm.Y3(lraVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    i1();
                    return;
                }
                for (lra lraVar2 : lraVarArr) {
                    if (lraVar2.F == this.s1) {
                        lraVar2.r.g1(this.s, this.w - lraVar2.n.getPaddingTop());
                    }
                }
            }
        }
    }

    public final boolean u() {
        lra lraVar;
        lra[] lraVarArr = this.n0;
        if (lraVarArr != null && (lraVar = lraVarArr[0]) != null && (!this.n1 || !m0(lraVar.F))) {
            boolean m0 = m0(lraVarArr[0].F);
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
            lra[] lraVarArr = this.n0;
            if (i >= lraVarArr.length) {
                return;
            }
            int childCount = lraVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = lraVarArr[i].h.getChildAt(i2);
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

    @Override // xxb
    public final void updateColors() {
        try {
            this.J1.a(e0(eyb.X5));
            pe0 pe0Var = this.G0;
            if (pe0Var != null) {
                pe0Var.a(e0(eyb.s8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(eyb.s8));
            }
            G1();
            invalidate();
            for (lra lraVar : this.n0) {
                if (lraVar != null && lraVar.M) {
                    lraVar.invalidate();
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
        qsa y1 = y1(x1(getClosestTab()));
        psa psaVar = y1.c;
        if (psaVar != null && psaVar.s != null) {
            ArrayList P = psaVar.P();
            ArrayList arrayList = this.N1;
            boolean z3 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.N1 == null || z3) {
                    psaVar.s.C(P, true);
                }
            } else if (z3) {
                psaVar.s.C(this.N1, false);
                psaVar.f();
            }
        }
        this.N1 = null;
        qpa qpaVar = this.c0;
        if (z) {
            qpaVar.setReorderingAlbums(false);
        } else {
            qpaVar.d(false, false);
        }
        lra R = R(y1.a);
        if (R != null) {
            upa upaVar = R.h;
            for (int i = 0; i < upaVar.getChildCount(); i++) {
                View childAt = upaVar.getChildAt(i);
                if (childAt instanceof usa) {
                    ((usa) childAt).l(false, true);
                }
            }
        }
        if (psaVar == null || !psaVar.y) {
            return;
        }
        psaVar.y = false;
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
                lra[] lraVarArr = this.n0;
                float x = lraVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) lraVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new eaa(this, (byte) 8));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z3) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], (Property<lra, Float>) property, 0.0f), ObjectAnimator.ofFloat(lraVarArr[1], (Property<lra, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], (Property<lra, Float>) property, 0.0f), ObjectAnimator.ofFloat(lraVarArr[1], (Property<lra, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = lraVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z4 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z4) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], (Property<lra, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(lraVarArr[1], (Property<lra, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], (Property<lra, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(lraVarArr[1], (Property<lra, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(z2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(sv7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new pqa(this, b));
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
        lpa lpaVar;
        xqa xqaVar;
        mpa mpaVar;
        lra[] lraVarArr = this.n0;
        int length = lraVarArr.length;
        for (int i = 0; i < length; i++) {
            lra lraVar = lraVarArr[i];
            if (lraVar != null && lraVar.getVisibility() == 0) {
                if (lraVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (itc.c(lraVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        lraVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (lraVar.F == 14 && (mpaVar = this.b0) != null && mpaVar.getParent() == lraVar) {
                    for (View view : mpaVar.h.getViewPages()) {
                        if ((view instanceof g39) && view.getVisibility() == 0) {
                            za zaVar = ((g39) view).f;
                            em0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    eg9 currentListView = (lraVar.F == 12 && (xqaVar = this.W) != null && xqaVar.getParent() == lraVar) ? xqaVar.a.A0 : (lraVar.F == 13 && (lpaVar = this.a0) != null && lpaVar.getParent() == lraVar) ? lpaVar.getCurrentListView() : lraVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        em0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        qsa z1 = z1(i);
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
        rsa rsaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        lra R = R(0);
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
                rsaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new g22(rsaVar, view, R, bitmap2, (byte) 5)).start();
                R.h.setAlpha(0.0f);
                R.h.animate().alpha(1.0f).setUpdateListener(new eaa(R, (byte) 9)).setDuration(200L).start();
                jsa jsaVar = rsaVar.x1;
                int[] iArr = jsaVar.c;
                arrayList = jsaVar.n[0].a;
                gsa[] gsaVarArr = rsaVar.w1;
                gsa gsaVar = gsaVarArr[0];
                int[] iArr2 = gsaVar.f;
                iArr2[1] = 0;
                b = gsaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                gsaVar.h = false;
                long j = rsaVar.m1;
                rsaVar.z0(0, !si3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                rsaVar.K0(false);
                rsaVar.G1.W();
                boolean B = si3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    bb7 bb7Var = (bb7) arrayList.get(i);
                    gsa gsaVar2 = gsaVarArr[0];
                    byte b2 = gsaVar2.q;
                    if (b2 == 0) {
                        gsaVar2.a(bb7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (bb7.T3(bb7Var.k)) {
                            gsaVarArr[0].a(bb7Var, 0, false, B);
                        }
                    } else if (!bb7.T3(bb7Var.k)) {
                        gsaVarArr[0].a(bb7Var, 0, false, B);
                    }
                }
            }
        }
        rsaVar = this;
        jsa jsaVar2 = rsaVar.x1;
        int[] iArr3 = jsaVar2.c;
        arrayList = jsaVar2.n[0].a;
        gsa[] gsaVarArr2 = rsaVar.w1;
        gsa gsaVar3 = gsaVarArr2[0];
        int[] iArr22 = gsaVar3.f;
        iArr22[1] = 0;
        b = gsaVar3.q;
        if (b != 0) {
        }
        gsaVar3.h = false;
        long j2 = rsaVar.m1;
        rsaVar.z0(0, !si3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        rsaVar.K0(false);
        rsaVar.G1.W();
        boolean B3 = si3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final boolean y0() {
        if (q() && ((getClosestTab() == 8 || getClosestTab() == 13 || x0(getClosestTab())) && this.F1)) {
            return false;
        }
        mpa mpaVar = this.b0;
        if (mpaVar != null && mpaVar.h()) {
            return false;
        }
        qpa qpaVar = this.c0;
        return ((qpaVar != null && qpaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final qsa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        qsa qsaVar = (qsa) hashMap.get(valueOf);
        if (qsaVar != null) {
            return qsaVar;
        }
        qsa qsaVar2 = new qsa(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), qsaVar2);
        this.s2.put(Integer.valueOf(qsaVar2.a), Integer.valueOf(i));
        return qsaVar2;
    }

    public final void z() {
        mqa mqaVar = this.L0;
        if (mqaVar.e(mqaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = mqaVar.getFirstTabId();
        mqaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        E1(false);
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        gsa[] gsaVarArr = this.w1;
        gsaVarArr[i].a.clear();
        gsaVarArr[i].b[0].clear();
        gsaVarArr[i].b[1].clear();
        gsa gsaVar = gsaVarArr[i];
        gsaVar.j[0] = i2;
        gsaVar.i[0] = false;
        gsaVar.l = false;
        gsaVar.m = i3;
        gsaVar.n = (gsaVar.e() - i3) - 1;
        gsa gsaVar2 = gsaVarArr[i];
        if (gsaVar2.n < 0) {
            gsaVar2.n = 0;
        }
        gsaVar2.k = i2;
        gsaVar2.o = true;
        gsaVar2.g = false;
        gsaVar2.p++;
        lra R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            lra[] lraVarArr = this.n0;
            if (i4 >= lraVarArr.length) {
                return;
            }
            lra lraVar = lraVarArr[i4];
            if (lraVar.F == i) {
                lraVar.x.g1(Math.min(gsaVarArr[i].e() - 1, gsaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final qsa z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (qsa) this.r2.get(num);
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
