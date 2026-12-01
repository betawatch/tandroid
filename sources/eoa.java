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
import java.io.Serializable;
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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class eoa extends FrameLayout implements vsb, jr7, pg3, nb9 {
    public static final int[] t2 = {0, 1, 2, 4};
    public static final dh3 u2 = new dh3((byte) 3);
    public static final int v2 = gl.M(7.0f);
    public static final int w2 = gl.M(7.0f) + gl.M(14.0f);
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final sm4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final qd0 G0;
    public final tma G1;
    public final a H;
    public final ArrayList H0;
    public lj5 H1;
    public final kqa I;
    public final ArrayList I0;
    public final ysb I1;
    public final rqa J;
    public final ArrayList J0;
    public final e25 J1;
    public final lma K;
    public final ArrayList K0;
    public final rda K1;
    public final yna L;
    public final bma L0;
    public boolean L1;
    public final sna M;
    public final yla M0;
    public final on M1;
    public final rna N;
    public final rl1 N0;
    public q79 N1;
    public final rna O;
    public AnimatorSet O0;
    public int O1;
    public final rna P;
    public final dka P0;
    public boolean P1;
    public final nna Q;
    public final ArrayList Q0;
    public int Q1;
    public final uma R;
    public float R0;
    public AnimatorSet R1;
    public final sma S;
    public final bl3 S0;
    public final SparseArray S1;
    public final qma T;
    public final FrameLayout T0;
    public long T1;
    public final pna U;
    public final xla U0;
    public boolean U1;
    public final qna V;
    public final int V0;
    public int V1;
    public final mma W;
    public final Paint W0;
    public final ima W1;
    public boolean X0;
    public wab X1;
    public boolean Y0;
    public float Y1;
    public m99 Z0;
    public boolean Z1;
    public boolean a;
    public final ala a0;
    public final int[] a1;
    public SpannableStringBuilder a2;
    public boolean b;
    public final bla b0;
    public int b1;
    public int b2;
    public boolean c;
    public final fla c0;
    public final SparseArray[] c1;
    public boolean c2;
    public boolean d;
    public final rma d0;
    public int d1;
    public int d2;
    public int e;
    public final ox5 e0;
    public boolean e1;
    public int e2;
    public int f;
    public final oma f0;
    public long f1;
    public int f2;
    public final boa g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final zka h0;
    public TLRPC.UserFull h1;
    public k15 h2;
    public final boa i0;
    public AnimatorSet i1;
    public float i2;
    public final bna j0;
    public boolean j1;
    public final RectF j2;
    public final bna k0;
    public boolean k1;
    public Runnable k2;
    public final bna l0;
    public boolean l1;
    public int l2;
    public final xma m0;
    public final long m1;
    public final HashMap m2;
    public float n;
    public final zma[] n0;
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
    public final lla u1;
    public final u69 v0;
    public float v1;
    public int w;
    public final r7 w0;
    public final tna[] w1;
    public int x;
    public final r7 x0;
    public final wna x1;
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
    public eoa(Context context, long j, wna wnaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, tma tmaVar, int i4, ysb ysbVar, wl0 wl0Var) {
        super(context);
        float f;
        float f2;
        wl0 wl0Var2;
        int i5;
        boolean z;
        wl0 wl0Var3;
        ?? r14;
        eoa eoaVar;
        boolean z2;
        zma zmaVar;
        hla hlaVar;
        db9 db9Var;
        r7 a;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TL_bots.BotInfo botInfo;
        eoa eoaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        ysb ysbVar2 = ysbVar;
        eoaVar2.y = new Rect();
        eoaVar2.n0 = new zma[2];
        eoaVar2.H0 = new ArrayList(10);
        eoaVar2.I0 = new ArrayList(10);
        eoaVar2.J0 = new ArrayList(10);
        eoaVar2.K0 = new ArrayList(10);
        eoaVar2.P0 = new dka(eoaVar2, (byte) 14);
        eoaVar2.Q0 = new ArrayList();
        eoaVar2.W0 = new Paint();
        eoaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        eoaVar2.n1 = false;
        eoaVar2.o1 = false;
        eoaVar2.p1 = new int[]{3, 3};
        eoaVar2.u1 = new lla(eoaVar2);
        eoaVar2.v1 = -5.0f;
        eoaVar2.w1 = new tna[9];
        eoaVar2.M1 = new on((int[]) null);
        eoaVar2.S1 = new SparseArray();
        eoaVar2.V1 = -1;
        eoaVar2.W1 = new ima(eoaVar2);
        eoaVar2.Y1 = 0.0f;
        eoaVar2.g2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        eoaVar2.j2 = new RectF();
        eoaVar2.l2 = -1;
        eoaVar2.m2 = new HashMap();
        eoaVar2.n2 = new HashMap();
        eoaVar2.q2 = true;
        e25 e25Var = new e25();
        eoaVar2.J1 = e25Var;
        e25Var.a(eoaVar2.c0(ctb.d6));
        wl0 wl0Var4 = wl0Var == null ? new wl0(e25Var, e25Var, e25Var) : wl0Var;
        eoaVar2.F = i4;
        eoaVar2.I1 = ysbVar2;
        sm4 sm4Var = new sm4(context, null);
        eoaVar2.E = sm4Var;
        sm4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        eoaVar2.x1 = wnaVar;
        eoaVar2.G1 = tmaVar;
        int[] iArr = wnaVar.c;
        long j2 = wnaVar.s;
        eoaVar2.G = j2;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j2 == 0 ? i : 0, iArr[7], iArr[8]};
        eoaVar2.a1 = iArr2;
        TLRPC.ProfileTab profileTab = userFull != null ? userFull.main_tab : chatFull2 != null ? chatFull2.main_tab : null;
        if (i2 == 14 || i2 == 10 || i2 == 11 || i2 == 6) {
            eoaVar2.b1 = i2;
        } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            eoaVar2.b1 = 13;
        } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
            eoaVar2.b1 = 8;
        } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || eoaVar2.s0()))) {
            eoaVar2.b1 = 8;
        } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
            if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                int i11 = iArr2[1];
                i6 = -1;
                if (i11 == -1 || i11 > 0) {
                    eoaVar2.b1 = 1;
                }
            } else {
                i6 = -1;
            }
            if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i10 = iArr2[5]) == i6 || i10 > 0)) {
                eoaVar2.b1 = 5;
            } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i9 = iArr2[3]) == i6 || i9 > 0)) {
                eoaVar2.b1 = 3;
            } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i8 = iArr2[4]) == i6 || i8 > 0)) {
                eoaVar2.b1 = 4;
            } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i7 = iArr2[2]) == i6 || i7 > 0)) {
                eoaVar2.b1 = 2;
            } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || eoaVar2.s0())) {
                eoaVar2.b1 = eoaVar2.getInitialTab();
            } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                int i12 = -1;
                if (i2 == -1 || j2 != 0) {
                    int i13 = 0;
                    while (true) {
                        int[] iArr3 = eoaVar2.a1;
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
                    eoaVar2.b1 = i13;
                } else {
                    eoaVar2.b1 = i2;
                }
            } else {
                eoaVar2.b1 = 14;
            }
        } else {
            eoaVar2.b1 = 14;
        }
        eoaVar2.T0(i2);
        eoaVar2.g1 = chatFull2;
        eoaVar2.h1 = userFull;
        if (chatFull2 != null) {
            eoaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        eoaVar2.m1 = j3;
        int i15 = 0;
        while (true) {
            tna[] tnaVarArr = eoaVar2.w1;
            if (i15 >= tnaVarArr.length) {
                break;
            }
            tnaVarArr[i15] = new tna();
            eoaVar2.w1[i15].j[0] = bh3.B(eoaVar2.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            eoaVar2.w1[i15].j[1] = Integer.MAX_VALUE;
            eoaVar2.J(i15);
            if (eoaVar2.f1 != 0 && eoaVar2.g1 != null && eoaVar2.w1[i15].b[1].size() == 0) {
                tna tnaVar = eoaVar2.w1[i15];
                tnaVar.j[1] = eoaVar2.g1.migrated_from_max_id;
                tnaVar.i[1] = false;
            }
            i15++;
        }
        eoaVar2.y1 = eVar;
        eoaVar2.H = eVar.getActionBar();
        eoaVar2.I = eVar.getSimpleActionBar();
        eoaVar2.p1[0] = eoaVar2.Z0() <= 0 ? vja.p1 : eoaVar2.Z0();
        eoaVar2.p1[1] = eoaVar2.Z0() <= 0 ? vja.q1 : eoaVar2.Z0();
        nr7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        rda rdaVar = new rda(notificationCenter, eoaVar2);
        rdaVar.b(nr7.V);
        rdaVar.b(nr7.v);
        rdaVar.b(1);
        rdaVar.b(nr7.J);
        rdaVar.b(nr7.f2);
        rdaVar.b(nr7.g2);
        rdaVar.b(nr7.h2);
        rdaVar.b(nr7.A5);
        rdaVar.b(nr7.y5);
        rdaVar.b(nr7.g3);
        rdaVar.b(nr7.h3);
        rdaVar.b(nr7.r);
        rdaVar.b(nr7.H3);
        rdaVar.b(nr7.Y3);
        rdaVar.b(nr7.f1);
        eoaVar2.K1 = rdaVar;
        for (int i16 = 0; i16 < 10; i16++) {
            if (i2 == 4) {
                wla wlaVar = new wla(eoaVar2, context);
                wlaVar.U.c();
                eoaVar2.J0.add(wlaVar);
            }
        }
        eoaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        eoaVar2.Y0 = false;
        eoaVar2.Z0 = null;
        yla ylaVar = eoaVar2.M0;
        if (ylaVar != null) {
            ylaVar.g(false);
        }
        eoaVar2.X0 = false;
        Drawable drawable = context.getResources().getDrawable(R.drawable.photos_header_shadow);
        eoaVar2.B0 = drawable;
        aub.x(eoaVar2, drawable, ctb.b7, ysbVar2, PorterDuff.Mode.MULTIPLY);
        bma bmaVar = eoaVar2.L0;
        int currentTabId = bmaVar != null ? bmaVar.getCurrentTabId() : i2;
        bma bmaVar2 = new bma(eoaVar2, context, eoaVar2.I1);
        int i17 = eoaVar2.b1;
        if (i17 != -1) {
            bmaVar2.setInitialTabId(i17);
            eoaVar2.b1 = -1;
        }
        bmaVar2.c0 = (short) 320;
        int i18 = ctb.wi;
        int i19 = ctb.vi;
        bmaVar2.M = i18;
        bmaVar2.N = i19;
        bmaVar2.updateColors();
        bmaVar2.setUseMinimalWidth(true);
        bmaVar2.setDelegate(new dma(eoaVar2));
        eoaVar2.L0 = bmaVar2;
        for (int i20 = 1; i20 >= 0; i20--) {
            eoaVar2.c1[i20].clear();
        }
        eoaVar2.d1 = 0;
        eoaVar2.Q0.clear();
        pna pnaVar = eoaVar2.U;
        if (pnaVar != null) {
            pnaVar.x.clear();
        }
        if (eoaVar2 instanceof rh5) {
            f = 10.0f;
        } else {
            kqa kqaVar = eoaVar2.I;
            if (kqaVar != null) {
                qqa F = kqaVar.F();
                a = F.a(0, R.drawable.outline_header_search);
                if (eoaVar2.k0() || eoaVar2.q0()) {
                    f = 10.0f;
                } else {
                    rqa a2 = F.a(0, R.drawable.ic_ab_other);
                    eoaVar2.J = a2;
                    f = 10.0f;
                    a2.setContentDescription(ve6.M0(2131754834, null));
                    a2.Y(false, false);
                }
            } else {
                f = 10.0f;
                r6 x = eoaVar2.H.x();
                x.addOnLayoutChangeListener(new cma(eoaVar2));
                if (eoaVar2.m1 == eoaVar2.y1.getUserConfig().e() && (eoaVar2.y1 instanceof kp6) && eoaVar2.q()) {
                    eoaVar2.p0 = x.a(11, R.drawable.outline_header_search);
                }
                a = x.a(0, 0);
            }
            r7 K = a.M().K(new jma(eoaVar2));
            eoaVar2.q0 = K;
            yla ylaVar2 = eoaVar2.M0;
            K.setSearchFieldHint(ve6.M0((ylaVar2 != null && ylaVar2.a() && eoaVar2.getSelectedTab() == 11) ? 2131745588 : 2131745556, null));
            K.setContentDescription(ve6.M0(2131745556, "Search"));
            if (eoaVar2.I != null) {
                ((rqa) K).Y(false, false);
            } else {
                K.setTranslationY(gl.M(f));
                eoaVar2.setSearchItemVisibility(eoaVar2.s0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context);
        eoaVar2.u0 = imageView;
        imageView.setContentDescription(ve6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(gl.M(f));
        imageView.setVisibility(4);
        if (eoaVar2.I != null || eoaVar2.k0() || eoaVar2.q0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            eoaVar2.H.addView(imageView, uxe.e(48, 56, 85));
            u69 u69Var = new u69(context);
            eoaVar2.v0 = u69Var;
            u69Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            u69Var.e(R.raw.options_to_search, 24, 24);
            u69Var.getAnimatedDrawable().G *= 2.0f;
            u69Var.getAnimatedDrawable().h = true;
            aub.s(u69Var, ctb.y8, ysbVar2, PorterDuff.Mode.SRC_IN);
            u69Var.setVisibility(8);
            eoaVar2.H.addView(u69Var, uxe.e(48, 56, 85));
        }
        imageView.setOnClickListener(new cka(eoaVar2, (byte) 4));
        rqa rqaVar = eoaVar2.J;
        if (rqaVar != null) {
            rqaVar.setOnClickListener(new cka(eoaVar2, (byte) 0));
        }
        r7 r7Var = eoaVar2.q0;
        if (r7Var != null && eoaVar2.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i21 = ctb.G6;
            aub.X(searchField, i21, ysbVar2);
            aub.D(searchField, ctb.Jj, ysbVar2);
            aub.v(searchField, i21, ysbVar2);
        }
        eoaVar2.A0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context);
        eoaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView2 = new ImageView(context);
        eoaVar2.F0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        qd0 qd0Var = new qd0(true);
        eoaVar2.G0 = qd0Var;
        imageView2.setImageDrawable(qd0Var);
        int i22 = ctb.y8;
        qd0Var.a(eoaVar2.c0(i22));
        int i23 = ctb.z8;
        aub.R(imageView2, ctb.e0(eoaVar2.c0(i23), 1), null, aub.M(i23), ysbVar2);
        imageView2.setContentDescription(ve6.M0(2131751998, "Close"));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
        eoaVar2.Q0.add(imageView2);
        imageView2.setOnClickListener(new cka(eoaVar2, (byte) 1));
        NumberTextView numberTextView = new NumberTextView(context);
        eoaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(gl.o());
        numberTextView.setTextColor(eoaVar2.c0(i22));
        linearLayout.addView(numberTextView, uxe.m(1.0f, 0, -1, 18, 0, 0));
        eoaVar2.Q0.add(numberTextView);
        if (!bh3.B(eoaVar2.m1)) {
            if (!eoaVar2.s0()) {
                eoaVar2.x0 = eoaVar2.F(context, nr7.m1, R.drawable.msg_message, ve6.L0(2131754873));
                eoaVar2.w0 = eoaVar2.F(context, 100, R.drawable.msg_forward, ve6.L0(2131750539));
            }
            r7 F2 = eoaVar2.F(context, nr7.n1, R.drawable.msg_pin, ve6.L0(2131746964));
            eoaVar2.y0 = F2;
            F2.setVisibility(8);
            r7 F3 = eoaVar2.F(context, nr7.o1, R.drawable.msg_unpin, ve6.L0(2131743491));
            eoaVar2.z0 = F3;
            F3.setVisibility(8);
            eoaVar2.E1();
        }
        eoaVar2.o0 = eoaVar2.F(context, 101, R.drawable.msg_delete, ve6.M0(2131751555, "Delete"));
        eoaVar2.K = new lma(eoaVar2, context);
        eoaVar2.L = new yna(eoaVar2, context);
        eoaVar2.N = new rna(eoaVar2, context, 1);
        eoaVar2.O = new rna(eoaVar2, context, 2);
        eoaVar2.P = new rna(eoaVar2, context, 4);
        eoaVar2.Q = new nna(eoaVar2, context, eoaVar2.y1.getCurrentAccount(), eoaVar2.y1.getResourceProvider());
        eoaVar2.R = new uma(eoaVar2, context);
        eoaVar2.j0 = new bna(eoaVar2, context, 1);
        eoaVar2.k0 = new bna(eoaVar2, context, 4);
        eoaVar2.l0 = new bna(eoaVar2, context, 3);
        eoaVar2.m0 = new xma(eoaVar2, context);
        eoaVar2.S = new sma(eoaVar2, context);
        eoaVar2.T = new qma(eoaVar2, context);
        eoaVar2.U = new pna(eoaVar2, context);
        eoaVar2.V = new qna(eoaVar2, context);
        if (!eoaVar2.s0() && !eoaVar2.h0() && eoaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", eoaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            mma mmaVar = new mma(eoaVar2, context, eoaVar2.y1.getParentLayout(), bundle);
            eoaVar2.W = mmaVar;
            long j4 = eoaVar2.m1;
            vv1 vv1Var = mmaVar.a;
            vv1Var.s4 = j4;
            vv1Var.pb = true;
            mmaVar.setClipToOutline(true);
            mmaVar.setOutlineProvider(new nma());
        }
        rma rmaVar = new rma(eoaVar2, context);
        eoaVar2.d0 = rmaVar;
        if (eoaVar2.G == 0) {
            rmaVar.e = arrayList;
            rmaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        eoaVar2.f0 = new oma(eoaVar2, context);
        eoaVar2.e0 = new ox5(new pma(eoaVar2));
        eoaVar2.g0 = new boa(eoaVar2, context, false);
        eoaVar2.h0 = new zka(eoaVar2, context);
        eoaVar2.i0 = new boa(eoaVar2, context, true);
        eoaVar2.M = new sna(eoaVar2, context);
        boolean l0 = eoaVar2.l0();
        e eVar2 = eoaVar2.y1;
        if (l0) {
            eoaVar2.a0 = new ala(eoaVar2, context, eVar2, eoaVar2.m1);
            wl0Var3 = wl0Var4;
            z = false;
            i5 = 1;
        } else {
            if (eVar2 instanceof ProfileActivity) {
                TextView textView = new TextView(context);
                eoaVar2.t0 = textView;
                textView.setText(ve6.L0(2131745666).toUpperCase());
                textView.setTypeface(gl.o());
                int i24 = ctb.Fi;
                aub.X(textView, i24, ysbVar2);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(17);
                aub.R(textView, ctb.e0(ctb.p1(0.15f, eoaVar2.c0(i24)), 3), null, aub.K(0.15f, i24), ysbVar2);
                textView.setPadding(gl.M(19.0f), 0, gl.M(19.0f), 0);
                ViewGroup viewGroup = eoaVar2.I;
                (viewGroup == null ? eoaVar2.H : viewGroup).addView(textView, uxe.e(-2, 56, 85));
                textView.setOnClickListener(new cka(eoaVar2, (byte) 2));
                textView.setVisibility(8);
                textView.setAlpha(0.0f);
                textView.setScaleX(0.4f);
                textView.setScaleY(0.4f);
                e eVar3 = eoaVar2.y1;
                wl0 wl0Var5 = wl0Var4;
                i5 = 1;
                bla blaVar = new bla(eoaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) eoaVar2.y1).a(), ysbVar2, wl0Var5);
                ysbVar2 = ysbVar2;
                eoaVar2.b0 = blaVar;
                eoaVar2.F1();
                eoaVar2.c0 = new fla(eoaVar2, context, eoaVar2.getStoriesController().A(eoaVar2.m1, true), new ela(eoaVar2, context, eVar, ysbVar2));
                wl0Var2 = wl0Var5;
            } else {
                wl0Var2 = wl0Var4;
                i5 = 1;
            }
            z = false;
            wl0Var3 = wl0Var2;
        }
        eoaVar2.setWillNotDraw(z);
        int i25 = 0;
        int i26 = -1;
        int i27 = 0;
        while (true) {
            zma[] zmaVarArr = eoaVar2.n0;
            if (i27 >= zmaVarArr.length) {
                break;
            }
            if (i27 == 0 && (zmaVar = zmaVarArr[i27]) != null && (hlaVar = zmaVar.x) != null) {
                i26 = hlaVar.K0();
                if (i26 == eoaVar2.n0[i27].x.A() - i5 || (db9Var = (db9) eoaVar2.n0[i27].h.L(i26)) == null) {
                    i26 = -1;
                } else {
                    i25 = db9Var.a.getTop();
                }
            }
            gla glaVar = new gla(eoaVar2, context);
            eoaVar2.addView(glaVar, uxe.d(-1, -1.0f, 51, 0.0f, eoaVar2.I0(), 0.0f, 0.0f));
            if (i27 == i5) {
                glaVar.setTranslationX(gl.q.x);
            }
            eoaVar2.n0[i27] = glaVar;
            glaVar.O = ysbVar2;
            hla hlaVar2 = new hla(eoaVar2, glaVar);
            glaVar.x = hlaVar2;
            hlaVar2.O = new ila(eoaVar2, glaVar);
            eoaVar2.n0[i27].d = new fd3();
            eoaVar2.n0[i27].d.n(280L);
            eoaVar2.n0[i27].d.o(q53.h);
            zma zmaVar2 = eoaVar2.n0[i27];
            zmaVar2.d.m = false;
            jla jlaVar = new jla(eoaVar2, context, ysbVar2, glaVar, hlaVar2);
            int i28 = i26;
            zmaVar2.h = jlaVar;
            eoaVar2.n0[i27].h.setFastScrollEnabled(1);
            eoaVar2.n0[i27].h.setScrollingTouchSlop(1);
            eoaVar2.n0[i27].h.setPinnedSectionOffsetY(-gl.M(f2));
            eoaVar2.n0[i27].h.setPadding(0, gl.M(54.0f), 0, 0);
            eoaVar2.n0[i27].h.setItemAnimator(null);
            eoaVar2.n0[i27].h.setClipToPadding(false);
            eoaVar2.n0[i27].h.setSectionsType(2);
            eoaVar2.n0[i27].h.setLayoutManager(hlaVar2);
            zma zmaVar3 = eoaVar2.n0[i27];
            int i29 = i25;
            zmaVar3.addView(zmaVar3.h, uxe.c(-1.0f, -1));
            eoaVar2.n0[i27].n = new yma(context);
            zma zmaVar4 = eoaVar2.n0[i27];
            yma ymaVar = zmaVar4.n;
            kla klaVar = new kla(eoaVar2);
            zmaVar4.r = klaVar;
            ymaVar.setLayoutManager(klaVar);
            zma zmaVar5 = eoaVar2.n0[i27];
            zmaVar5.addView(zmaVar5.n, uxe.c(-1.0f, -1));
            eoaVar2.n0[i27].n.setVisibility(8);
            eoaVar2.n0[i27].n.i(new mla(glaVar));
            eoaVar2.n0[i27].h.i(new nla(eoaVar2, glaVar));
            eoaVar2.n0[i27].h.setOnItemClickListener(new cp1(eoaVar2, glaVar, context, j3, ysbVar, (byte) 1));
            eoaVar2.n0[i27].h.setOnScrollListener(new qla(eoaVar2, glaVar, hlaVar2));
            eoaVar2.n0[i27].h.setOnItemLongClickListener(new rla(eoaVar2, glaVar));
            if (i27 == 0 && i28 != -1) {
                hlaVar2.g1(i28, i29);
            }
            zma zmaVar6 = eoaVar2.n0[i27];
            zmaVar6.y = new sla(context, zmaVar6.h);
            eoaVar2.n0[i27].y.setVisibility(8);
            zma zmaVar7 = eoaVar2.n0[i27];
            jla jlaVar2 = zmaVar7.h;
            sla slaVar = zmaVar7.y;
            FrameLayout.LayoutParams c = uxe.c(-1.0f, -1);
            g56 g56Var = jlaVar2.c1;
            if (g56Var == null) {
                g56Var = new g56((byte) 17, jlaVar2.getContext(), jlaVar2);
                jlaVar2.c1 = g56Var;
            }
            g56Var.addView(slaVar, c);
            eoaVar2.n0[i27].s = new tla(eoaVar2, context, glaVar);
            tla tlaVar = eoaVar2.n0[i27].s;
            tlaVar.x = false;
            tlaVar.setClipToOutline(true);
            eoaVar2.n0[i27].s.setOutlineProvider(new ula());
            if (i27 != 0) {
                eoaVar2.n0[i27].setVisibility(8);
            }
            zma zmaVar8 = eoaVar2.n0[i27];
            zmaVar8.w = new vla(eoaVar2, context, zmaVar8.s);
            eoaVar2.n0[i27].w.d(8, false);
            eoaVar2.n0[i27].w.setAnimateLayoutChange(true);
            zma zmaVar9 = eoaVar2.n0[i27];
            zmaVar9.addView(zmaVar9.w, uxe.c(-1.0f, -1));
            eoaVar2.n0[i27].w.setOnTouchListener(new q02((byte) 25));
            eoaVar2.n0[i27].w.e(true, false);
            eoaVar2.n0[i27].w.d.setText(ve6.M0(2131747890, "NoResult"));
            eoaVar2.n0[i27].w.f.setVisibility(8);
            eoaVar2.n0[i27].w.e.setText(ve6.L0(2131745527));
            eoaVar2.n0[i27].w.f.setVisibility(8);
            zma zmaVar10 = eoaVar2.n0[i27];
            zmaVar10.w.addView(zmaVar10.s, uxe.d(-1, -1.0f, nr7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            zma zmaVar11 = eoaVar2.n0[i27];
            zmaVar11.h.setEmptyView(zmaVar11.w);
            eoaVar2.n0[i27].h.v1(0, true);
            zma[] zmaVarArr2 = eoaVar2.n0;
            zma zmaVar12 = zmaVarArr2[i27];
            zmaVar12.E = new lz6(zmaVar12.h, zmaVarArr2[i27].x);
            i27++;
            ysbVar2 = ysbVar;
            i26 = i28;
            i25 = i29;
            i5 = 1;
            j3 = j;
        }
        View view = eoaVar2.c0;
        if (view != null) {
            eoaVar2.addView(view, uxe.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        rl1 rl1Var = new rl1(context);
        eoaVar2.N0 = rl1Var;
        rl1Var.h0((int) (System.currentTimeMillis() / 1000), false, false);
        rl1Var.setAlpha(0.0f);
        int i30 = ctb.nd;
        int i31 = ctb.be;
        rl1Var.U0 = i30;
        rl1Var.V0 = i31;
        rl1Var.setTranslationY(-gl.M(48.0f));
        eoaVar2.addView(rl1Var, uxe.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (zma zmaVar13 : eoaVar2.n0) {
            ab9 fastScroll = zmaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(wl0Var3, eoaVar2.I != null ? hzd.l(ysbVar) : hzd.n(ysbVar));
            }
        }
        if (eoaVar2.H()) {
            r14 = 0;
            eoaVar = eoaVar2;
        } else {
            zl0 l = eoaVar2.I != null ? hzd.l(ysbVar) : hzd.n(ysbVar);
            bl3 bl3Var = new bl3(context);
            eoaVar2.S0 = bl3Var;
            int M = gl.M(11.0f);
            int i32 = w2;
            bl3Var.setPadding(M, i32, gl.M(11.0f), i32);
            ul0 b = wl0Var3.b(bl3Var, l);
            b.s(gl.M(24.0f));
            b.r(gl.M(7.0f));
            bl3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context);
            eoaVar2.T0 = frameLayout;
            bl3Var.addView(frameLayout);
            bl3Var.j(frameLayout, true, false);
            bl3Var.setOnAnimatedHeightChangedListener(new dka(eoaVar2, (byte) 0));
            xla xlaVar = new xla(eoaVar2, context, eVar, this, ysbVar);
            eoaVar2.U0 = xlaVar;
            frameLayout.addView(xlaVar);
            bl3Var.setCallFragmentContextView(xlaVar);
            eoaVar2.addView(bl3Var, uxe.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            xlaVar.setDelegate(new eka(eoaVar2));
            ul0 b2 = wl0Var3.b(eoaVar2.L0, l);
            yo8.r(b2, gl.M(18.0f), 6.666f);
            eoaVar2.L0.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
            eoaVar2.L0.setClipToPadding(false);
            eoaVar2.L0.setBackground(null);
            eoaVar2.L0.setBlurredBackground(b2);
            eoaVar2.L0.setOpen(false);
            eoaVar2.addView(eoaVar2.L0, uxe.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context2 = eoaVar2.getContext();
            e eVar4 = eoaVar2.y1;
            yla ylaVar3 = new yla(eoaVar2, context2, eVar4, eVar4.getCurrentAccount(), eoaVar2.h0() ? 0L : eoaVar2.m1, ysbVar);
            eoa eoaVar3 = eoaVar2;
            eoaVar3.M0 = ylaVar3;
            ylaVar3.d(wl0Var3, l);
            ylaVar3.setShown(0.0f);
            eoaVar3.addView(ylaVar3, uxe.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (eoaVar3.I == null) {
                ul0 b3 = wl0Var3.b(eoaVar3.E0, l);
                yo8.r(b3, gl.M(18.0f), 6.666f);
                eoaVar3.E0.setBackground(b3);
                z2 = false;
                eoaVar3.E0.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                eoaVar3.addView(eoaVar3.E0, uxe.e(-1, 50, 51));
            } else {
                z2 = false;
            }
            eoaVar3.n();
            eoaVar = eoaVar3;
            r14 = z2;
        }
        eoaVar.N1(r14);
        eoaVar.z1(r14);
        eoaVar.B(r14, r14);
        if (eoaVar.a1[r14] >= 0) {
            eoaVar.G0(r14);
        }
        fla flaVar = eoaVar.c0;
        if (flaVar == null || i3 <= 0) {
            return;
        }
        flaVar.setInitialTabId(i3);
    }

    public static bi G(int i, long j, ysb ysbVar, Context context) {
        bi biVar = new bi(context, ysbVar);
        ImageView imageView = (ImageView) biVar.d;
        TextView textView = (TextView) biVar.c;
        if (i == 0) {
            if (bh3.B(j)) {
                textView.setText(ve6.M0(2131747919, null));
                return biVar;
            }
            textView.setText(ve6.M0(2131747921, null));
            return biVar;
        }
        if (i == 1) {
            if (bh3.B(j)) {
                textView.setText(ve6.M0(2131747880, null));
                return biVar;
            }
            textView.setText(ve6.M0(2131747881, null));
            return biVar;
        }
        if (i == 2) {
            if (bh3.B(j)) {
                textView.setText(ve6.M0(2131747875, null));
                return biVar;
            }
            textView.setText(ve6.M0(2131747876, null));
            return biVar;
        }
        if (i == 3) {
            if (bh3.B(j)) {
                textView.setText(ve6.M0(2131747877, null));
                return biVar;
            }
            textView.setText(ve6.M0(2131747878, null));
            return biVar;
        }
        if (i == 4) {
            if (bh3.B(j)) {
                textView.setText(ve6.M0(2131747882, null));
                return biVar;
            }
            textView.setText(ve6.M0(2131747883, null));
            return biVar;
        }
        if (i == 5) {
            if (bh3.B(j)) {
                textView.setText(ve6.M0(2131747879, null));
                return biVar;
            }
            textView.setText(ve6.M0(2131747931, null));
            return biVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(ve6.M0(2131747929, null));
            return biVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return biVar;
    }

    public static int Q(View view) {
        if (view instanceof ioa) {
            return ((ioa) view).getMessageId();
        }
        if (view instanceof xja) {
            return ((xja) view).getMessage().e1();
        }
        if (view instanceof tja) {
            return ((tja) view).getMessage().e1();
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
        if (ae2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public dbb getStoriesController() {
        return fg7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void m1(zma zmaVar, tna[] tnaVarArr, boolean z) {
        bca bcaVar;
        if (!z) {
            if (zmaVar.G == null || (bcaVar = zmaVar.H) == null) {
                return;
            }
            gl.r(bcaVar);
            zmaVar.H.run();
            zmaVar.H = null;
            zmaVar.G = null;
            return;
        }
        if (vja.r1 <= 0 || zmaVar.G != null || zmaVar.I || zmaVar.h.getFastScroll() == null || !zmaVar.h.getFastScroll().b0 || zmaVar.h.getFastScroll().getVisibility() != 0 || tnaVarArr[0].e() < 50) {
            return;
        }
        int i = vja.r1;
        int i2 = i - 1;
        if (i != i2) {
            vja.r1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", vja.r1).apply();
        }
        zmaVar.I = true;
        Context context = zmaVar.getContext();
        byte b = 7;
        aw8 aw8Var = new aw8(context, b);
        TextView textView = new TextView(context);
        of4.v(14.0f, 2131745128, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = ctb.gg;
        aub.X(textView, i3, null);
        int M = gl.M(6.0f);
        int i4 = ctb.hg;
        ShapeDrawable b0 = ctb.b0(M, ctb.w0(null, i4, false));
        wtb M2 = aub.M(i4);
        aw8Var.setBackground(b0);
        aub.j(aw8Var, b0, M2, null, null);
        aw8Var.addView(textView, uxe.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        bka bkaVar = new bka(context);
        bkaVar.a = new Random();
        Paint paint = new Paint(1);
        bkaVar.b = paint;
        Paint paint2 = new Paint(1);
        bkaVar.c = paint2;
        bkaVar.f = 1.0f;
        bkaVar.h = 0.0f;
        paint.setColor(yn2.o(ctb.w0(null, i3, false), 76));
        paint2.setColor(ctb.w0(null, i3, false));
        Paint paint3 = new Paint();
        bkaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, gl.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        bkaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        aw8Var.addView(bkaVar, uxe.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        zmaVar.G = aw8Var;
        zmaVar.addView(aw8Var, uxe.c(-2.0f, -2));
        zmaVar.G.setAlpha(0.0f);
        zmaVar.G.setScaleX(0.8f);
        zmaVar.G.setScaleY(0.8f);
        zmaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        zmaVar.invalidate();
        bca bcaVar2 = new bca(zmaVar, aw8Var, b);
        zmaVar.H = bcaVar2;
        gl.e3(bcaVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        kqa kqaVar = this.I;
        if (kqaVar != null) {
            kqaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(yma ymaVar) {
        if (!this.c2 || ymaVar == null) {
            return;
        }
        ymaVar.j3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ymaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.e2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.f2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.f2;
            ymaVar.setLayoutParams(marginLayoutParams);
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
        ala alaVar;
        float f;
        float f2;
        zma[] zmaVarArr = this.n0;
        int i = zmaVarArr[0].F;
        if (i == 13 && (alaVar = this.a0) != null) {
            View currentView = alaVar.n.getCurrentView();
            if (currentView instanceof rr0) {
                rr0 rr0Var = (rr0) currentView;
                mr0 mr0Var = rr0Var.w;
                jr0 jr0Var = rr0Var.f;
                if (rr0Var.a != null && rr0Var.getParent() != null) {
                    if (!rr0Var.b || rr0Var.L) {
                        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                            if (rr0Var.M && !rr0Var.L && motionEvent.getPointerCount() == 2) {
                                rr0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                rr0Var.R = 1.0f;
                                rr0Var.O = motionEvent.getPointerId(0);
                                rr0Var.P = motionEvent.getPointerId(1);
                                jr0Var.M0(false);
                                jr0Var.cancelLongPress();
                                jr0Var.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                View view = (View) rr0Var.getParent();
                                rr0Var.V = (int) ((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view.getX()) - rr0Var.getX());
                                int y = (int) ((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view.getY()) - rr0Var.getY());
                                int i2 = rr0Var.V;
                                Rect rect = rr0Var.W;
                                rr0Var.T = -1;
                                int top = y - jr0Var.getTop();
                                for (int i3 = 0; i3 < jr0Var.getChildCount(); i3++) {
                                    View childAt = jr0Var.getChildAt(i3);
                                    childAt.getHitRect(rect);
                                    if (rect.contains(i2, top)) {
                                        rr0Var.T = RecyclerView.T(childAt);
                                        rr0Var.U = childAt.getTop();
                                    }
                                }
                                rr0Var.N = true;
                            }
                            if (motionEvent.getActionMasked() == 0) {
                                if ((motionEvent.getY() - ((View) rr0Var.getParent()).getY()) - rr0Var.getY() > 0.0f) {
                                    rr0Var.M = true;
                                }
                            }
                        } else if (motionEvent.getActionMasked() == 2 && (rr0Var.L || rr0Var.N)) {
                            int i4 = -1;
                            int i5 = -1;
                            for (int i6 = 0; i6 < motionEvent.getPointerCount(); i6++) {
                                if (rr0Var.O == motionEvent.getPointerId(i6)) {
                                    i4 = i6;
                                }
                                if (rr0Var.P == motionEvent.getPointerId(i6)) {
                                    i5 = i6;
                                }
                            }
                            if (i4 == -1 || i5 == -1) {
                                rr0Var.M = false;
                                rr0Var.N = false;
                                rr0Var.L = false;
                                rr0Var.a();
                                return false;
                            }
                            float hypot = ((float) Math.hypot(motionEvent.getX(i5) - motionEvent.getX(i4), motionEvent.getY(i5) - motionEvent.getY(i4))) / rr0Var.Q;
                            rr0Var.R = hypot;
                            if (!rr0Var.L && (hypot > 1.01f || hypot < 0.99f)) {
                                rr0Var.L = true;
                                boolean z = hypot > 1.0f;
                                rr0Var.S = z;
                                rr0Var.b(z);
                            }
                            if (rr0Var.L) {
                                boolean z2 = rr0Var.S;
                                float f3 = rr0Var.R;
                                if (z2) {
                                    if (f3 >= 1.0f) {
                                        f = of4.y(2.0f, f3, 1.0f, 1.0f);
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        rr0Var.c = f2;
                                    }
                                    rr0Var.c = 0.0f;
                                    f2 = 0.0f;
                                } else {
                                    if (f3 <= 1.0f) {
                                        f = (1.0f - f3) / 0.5f;
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        rr0Var.c = f2;
                                    }
                                    rr0Var.c = 0.0f;
                                    f2 = 0.0f;
                                }
                                if (f2 == 1.0f) {
                                    int i7 = rr0Var.e;
                                    int ceil = (((int) Math.ceil(rr0Var.T / rr0Var.e)) * i7) + ((int) ((rr0Var.a0.H.C1 / (jr0Var.getMeasuredWidth() - ((int) (jr0Var.getMeasuredWidth() / rr0Var.e)))) * (i7 - 1)));
                                    if (ceil >= mr0Var.b()) {
                                        ceil = mr0Var.b() - 1;
                                    }
                                    rr0Var.T = ceil;
                                }
                                rr0Var.a();
                                if (rr0Var.c == 0.0f) {
                                    rr0Var.S = !rr0Var.S;
                                }
                                rr0Var.b(rr0Var.S);
                                rr0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                jr0Var.invalidate();
                            }
                        } else if ((motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((rr0Var.O == motionEvent.getPointerId(0) && rr0Var.P == motionEvent.getPointerId(1)) || (rr0Var.O == motionEvent.getPointerId(1) && rr0Var.P == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) && rr0Var.L) {
                            rr0Var.N = false;
                            rr0Var.M = false;
                            rr0Var.L = false;
                            rr0Var.a();
                        }
                        return rr0Var.L;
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
                        zmaVarArr[0].h.M0(false);
                        zmaVarArr[0].h.cancelLongPress();
                        zmaVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - zmaVarArr[0].getX());
                        int y2 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - zmaVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y2 - zmaVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < zmaVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = zmaVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                zmaVarArr[0].h.getClass();
                                this.s = RecyclerView.T(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.X() && this.s == -1) {
                            this.s = (int) (((this.p1[j0(zmaVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / zmaVarArr[0].h.getMeasuredWidth(), 0.0f))) + zmaVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - zmaVarArr[0].getY() > this.d2) {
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
                            max = Math.max(0.0f, Math.min(1.0f, z4 ? of4.y(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            bc9 v1 = j0(this.s1) ? v1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (zmaVarArr[0].h.getMeasuredWidth() - ((int) (zmaVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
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
                        zmaVarArr[0].h.invalidate();
                        zma zmaVar = zmaVarArr[0];
                        if (zmaVar.G != null) {
                            zmaVar.invalidate();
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
            gl.B3(f, a8Var, null);
        }
    }

    public final void B(boolean z, boolean z2) {
        if (this.I != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.q2 && !o0();
            r7 r7Var = this.q0;
            if (r7Var != null) {
                ((rqa) r7Var).Y(z4 && q() && (p0(closestTab) || (closestTab == 11 && h0())), z);
            }
            rqa rqaVar = this.J;
            if (rqaVar != null) {
                if (z4 && q() && !k0() && f0(closestTab)) {
                    z3 = true;
                }
                rqaVar.Y(z3, z2);
            }
        }
    }

    public final void B0(int i, TL_stories.StoryItem storyItem, String str) {
        q79 q79Var = new q79((Object) this, i, (Object) storyItem, (byte) 7);
        dbb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        p31.b0(this.y1).K(R.raw.chats_archived, gl.T2(ve6.G(1, "StoryRemovedFromAlbumTitle", str)), ve6.M0(2131743532, null), q79Var).j();
    }

    public final void B1() {
        if (this.I == null) {
            try {
                int c0 = c0(ctb.y8);
                int c02 = c0(ctb.z8);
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
                            ctb.F1(r7Var.getBackground(), c02, true);
                        }
                    }
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    public final void C() {
        float abs;
        float measuredWidth;
        zma[] zmaVarArr = this.n0;
        zma zmaVar = zmaVarArr[0];
        if (zmaVar == null || zmaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        fla flaVar = this.c0;
        if (flaVar != null) {
            char c = (!j0(zmaVar.F) || zmaVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (zmaVarArr[1].getVisibility() == 0 ? (!j0(zmaVarArr[1].F) || zmaVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = zmaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                flaVar.setTranslationX(measuredWidth);
            } else {
                flaVar.setTranslationX(zmaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(flaVar.getTranslationX()) / flaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < zmaVarArr.length; i++) {
                if (zmaVarArr[i].getVisibility() == 0) {
                    jla jlaVar = zmaVarArr[i].h;
                    View childAt = jlaVar.getChildCount() == 0 ? null : jlaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (zmaVarArr[i].getTranslationX() / zmaVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.S(childAt)) == 0 ? childAt.getY() - jlaVar.getPaddingTop() : jlaVar.getChildCount() == 0 ? 0.0f : -gl.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / gl.O(48.0f)));
            float S1 = gl.S1(0.9f, 1.0f, l);
            flaVar.setAlpha(l);
            flaVar.setScaleX(S1);
            flaVar.setScaleY(S1);
            flaVar.setTranslationY(this.O1 + f2);
            f = abs;
        }
        bl3 bl3Var = this.S0;
        if (bl3Var != null) {
            bl3Var.setTranslationY(this.O1);
        }
        if (this.Y1 != f) {
            this.Y1 = f;
            invalidate();
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        p31.b0(this.y1).G(R.raw.chats_archived, 5000, ve6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void C1() {
        if (n0()) {
            post(new dka(this, (byte) 12));
            return;
        }
        lma lmaVar = this.K;
        if (lmaVar != null) {
            lmaVar.f();
        }
        rna rnaVar = this.N;
        if (rnaVar != null) {
            rnaVar.f();
        }
        rna rnaVar2 = this.O;
        if (rnaVar2 != null) {
            rnaVar2.f();
        }
        sna snaVar = this.M;
        if (snaVar != null) {
            snaVar.X(false);
        }
        rna rnaVar3 = this.P;
        if (rnaVar3 != null) {
            rnaVar3.f();
        }
        nna nnaVar = this.Q;
        if (nnaVar != null) {
            nnaVar.f();
        }
        uma umaVar = this.R;
        if (umaVar != null) {
            umaVar.f();
        }
        oma omaVar = this.f0;
        if (omaVar != null) {
            omaVar.f();
        }
        Iterator it = this.m2.values().iterator();
        while (it.hasNext()) {
            ((doa) it.next()).c.f();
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
        zma[] zmaVarArr = this.n0;
        if (!z) {
            if (Math.abs(zmaVarArr[1].getTranslationX()) < 1.0f) {
                zmaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                zmaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            T0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(zmaVarArr[0].getTranslationX()) < 1.0f) {
            zmaVarArr[0].setTranslationX(0.0f);
            zmaVarArr[1].setTranslationX(zmaVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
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

    public final void D1(zma zmaVar, boolean z) {
        boolean z2 = zmaVar.b && this.d;
        ab9 fastScroll = zmaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = zmaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            zmaVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<ab9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new fh4(fastScroll));
                zmaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<ab9, Float>) property, fastScroll.getAlpha(), 1.0f);
            zmaVar.c = ofFloat2;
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
        ala alaVar = this.a0;
        if (alaVar != null) {
            alaVar.h();
            alaVar.j();
        }
        l1(false);
        J1(z);
        pna pnaVar = this.U;
        if (pnaVar != null) {
            pnaVar.x.clear();
        }
        return true;
    }

    public final void E0(int i, long j) {
        sab A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        xab xabVar = (xab) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = fg7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = xabVar.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.f(true);
    }

    public final void E1() {
        r7 r7Var = this.w0;
        if (r7Var != null) {
            boolean z = this.y1.getMessagesController().E2(this.m1) || e0();
            r7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (r7Var.getBackground() != null) {
                    r7Var.setBackground(null);
                }
            } else if (r7Var.getBackground() == null) {
                int i = ctb.z8;
                rf0 f0 = ctb.f0(c0(i), 5, -1);
                wtb M = aub.M(i);
                r7Var.setBackground(f0);
                aub.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final r7 F(Context context, int i, int i2, String str) {
        r7 r7Var;
        kqa kqaVar = this.I;
        if (kqaVar != null) {
            r7Var = kqaVar.A().a(i, i2);
        } else {
            int i3 = ctb.z8;
            int c0 = c0(i3);
            int i4 = ctb.y8;
            r7 r7Var2 = new r7(context, null, c0, c0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
            this.Q0.add(r7Var2);
            u69 iconView = r7Var2.getIconView();
            ysb ysbVar = this.I1;
            if (iconView != null) {
                aub.s(r7Var2.getIconView(), i4, ysbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                wtb M = aub.M(i3);
                r7Var2.setBackground(background);
                aub.j(r7Var2, background, null, M, ysbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new hb(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(int i, String str, long j) {
        sab A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((xab) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = fg7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.f(true);
    }

    public final void F1() {
        bla blaVar = this.b0;
        if (blaVar != null) {
            int M = gl.M(48.0f) + this.d2;
            bl3 bl3Var = this.S0;
            blaVar.setPaddingTop(M + (bl3Var != null ? (int) bl3Var.c(gl.M(7.0f)) : 0));
        }
    }

    public final void G0(boolean z) {
        long j = this.G;
        if (j != 0 || q0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = t2[i];
            tna[] tnaVarArr = this.w1;
            if (tnaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (bh3.B(j2)) {
                return;
            }
            tnaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = tnaVarArr[i2].q;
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
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new rq6(this, tnaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void G1(boolean z) {
        bla blaVar;
        fla flaVar;
        B(true, true);
        u69 u69Var = this.v0;
        if (u69Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((blaVar = this.b0) == null || !blaVar.g()) && ((flaVar = this.c0) == null || !flaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        u69Var.setAlpha(f);
        if (z) {
            j(U(1.0f) > 0.5f);
        } else if (this.A0 == 2) {
            j(this.s0 > 0.1f);
        } else {
            j(this.r0 < 0.1f);
        }
    }

    public boolean H() {
        return this instanceof rh5;
    }

    public final void H0(int i) {
        int i2;
        int i3 = 2;
        tna[] tnaVarArr = this.w1;
        if (i == 0) {
            byte b = tnaVarArr[0].q;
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
        tnaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, tnaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), tnaVarArr[i].p, null, null);
    }

    public final void H1(zma zmaVar) {
        boolean g1 = zmaVar.h.g1();
        if (g1) {
            zmaVar.h.setSectionsDrawBackground(this.c2);
        }
        zmaVar.setDrawPageBackground((!this.c2 || g1 || zmaVar.F == 15) ? false : true);
        if (zmaVar.F != 15) {
            zmaVar.setClipToOutline(false);
            zmaVar.setBackground(null);
            zmaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = zmaVar.P;
        if (drawable == null) {
            drawable = zmaVar.getBackground();
        }
        Drawable d = dr8.d(drawable, this.y1.getCurrentAccount(), this.m1, ctb.I.o());
        if (this.c2) {
            zmaVar.setBackground(null);
            zmaVar.setClipToOutline(false);
            zmaVar.setWallpaper(d);
        } else {
            zmaVar.setWallpaper(null);
            zmaVar.setBackground(d);
            zmaVar.setOutlineProvider(new xi((byte) 17));
            zmaVar.setClipToOutline(true);
        }
    }

    public final boolean I(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        zma[] zmaVarArr = this.n0;
        motionEvent.offsetLocation(x - zmaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - zmaVarArr[0].getY()) - zmaVarArr[0].h.getFastScroll().getY());
        return zmaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public int I0() {
        return 0;
    }

    public final void I1(zma zmaVar) {
        int i = zmaVar.F;
        boolean z = i == 0 || j0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = uxe.d(-1, -1.0f, nr7.D1, f, f2, f3, f3);
        d.topMargin = X(zmaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = zmaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        zmaVar.s.setLayoutParams(d);
    }

    public final boolean J(int i) {
        tna[] tnaVarArr = this.x1.n;
        if (tnaVarArr == null) {
            return false;
        }
        tna[] tnaVarArr2 = this.w1;
        if (i == 0) {
            tna tnaVar = tnaVarArr2[i];
            if (!tnaVar.h) {
                int[] iArr = tnaVar.f;
                int[] iArr2 = tnaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = tnaVarArr2[i].f;
            int[] iArr4 = tnaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        tnaVarArr2[i].a.addAll(tnaVarArr[i].a);
        tnaVarArr2[i].c.addAll(tnaVarArr[i].c);
        for (Map.Entry entry : tnaVarArr[i].d.entrySet()) {
            tnaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            tnaVarArr2[i].b[i2] = tnaVarArr[i].b[i2].clone();
            tna tnaVar2 = tnaVarArr2[i];
            int[] iArr5 = tnaVar2.j;
            tna tnaVar3 = tnaVarArr[i];
            iArr5[i2] = tnaVar3.j[i2];
            tnaVar2.i[i2] = tnaVar3.i[i2];
        }
        tnaVarArr2[i].e.addAll(tnaVarArr[i].e);
        return !tnaVarArr[i].a.isEmpty();
    }

    public final void J1(boolean z) {
        int i = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i >= zmaVarArr.length) {
                return;
            }
            int childCount = zmaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = zmaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof xja) {
                    ((xja) childAt).b(false, z);
                } else if (childAt instanceof ioa) {
                    ((ioa) childAt).i(false, z);
                } else if (childAt instanceof aka) {
                    ((aka) childAt).f(false, z);
                } else if (childAt instanceof tja) {
                    ((tja) childAt).e(false, z);
                } else if (childAt instanceof zx2) {
                    ((zx2) childAt).c(false, z);
                } else if (childAt instanceof tg3) {
                    ((tg3) childAt).d0(false, z);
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
    public final boolean K(int i, dna dnaVar) {
        final ?? r15;
        dna dnaVar2;
        dna dnaVar3;
        wab wabVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ala alaVar;
        ala alaVar2;
        ?? r11;
        byte b;
        String str;
        a8 a8Var;
        boolean z;
        dna dnaVar4;
        a8 a8Var2;
        a8 a8Var3;
        doa u1;
        boolean j0 = j0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        fg7 s1 = fg7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b2 = 3;
        byte b3 = 2;
        final byte b4 = 0;
        byte b5 = 1;
        if (t0(i) && h && (u1 = u1(i)) != null) {
            int i2 = u1.b;
            dnaVar.e0(R.drawable.menu_add_stories, new hka(this, i2, b4), ve6.M0(2131744447, null), false, true);
            g(dnaVar, eVar, this.m1, i2);
            dnaVar.e0(R.drawable.tabs_reorder, new hka(this, i2, b3), ve6.M0(2131744439, null), false, true);
            dnaVar.e0(R.drawable.msg_delete, new hka(this, i2, b2), ve6.M0(2131744445, null), true, true);
            dnaVar.J();
            h(dnaVar);
            return true;
        }
        byte b6 = 11;
        byte b7 = 8;
        if (i == 14) {
            bla blaVar = this.b0;
            if (blaVar != null) {
                sy8 currentPage = blaVar.getCurrentPage();
                z1b z1bVar = currentPage == null ? null : currentPage.e;
                if (z1bVar != null) {
                    long j2 = blaVar.c;
                    int i3 = blaVar.b;
                    boolean w = j2 == bgc.h(i3).e() ? true : j2 >= 0 ? false : ae2.w(5, fg7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (z1bVar.c) {
                        str = 0;
                        a8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        a8Var = dnaVar.e0(R.drawable.menu_sort_value, new bca(z1bVar, runnableArr, b7), ve6.M0(2131750148, null), false, false);
                        z = true;
                    }
                    if (blaVar.b()) {
                        dnaVar.e0(R.drawable.menu_folder_add, new dka(this, (byte) 10), ve6.M0(2131750049, str), false, true);
                        z = true;
                    }
                    if (blaVar.e.h()) {
                        if (!z1bVar.i().isEmpty() || currentPage.d) {
                            dnaVar.e0(R.drawable.tabs_reorder, new dka(this, b6), ve6.M0(2131749983, str), false, true);
                            dnaVar4 = dnaVar;
                        } else {
                            dnaVar4 = dnaVar;
                        }
                        z = true;
                    } else {
                        dnaVar4 = dnaVar;
                    }
                    if (z) {
                        dnaVar4.J();
                    }
                    a8 M = dnaVar4.M(ve6.M0(2131750146, str));
                    a8 M2 = dnaVar4.M(ve6.M0(2131750150, str));
                    a8 M3 = dnaVar4.M(ve6.M0(2131750145, str));
                    a8 M4 = dnaVar4.M(ve6.M0(2131750147, str));
                    if (w) {
                        dnaVar4.J();
                        a8 M5 = dnaVar4.M(ve6.M0(2131750152, str));
                        a8Var3 = dnaVar4.M(ve6.M0(2131750151, str));
                        a8Var2 = M5;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    z1b z1bVar2 = z1bVar;
                    a7a a7aVar = new a7a(a8Var, z1bVar2, M, M2, M3, M4, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = a7aVar;
                    a7aVar.run();
                    wy8.j(M, z1bVar2, runnableArr[0], 1);
                    wy8.j(M2, z1bVar2, runnableArr[0], 2);
                    wy8.j(M3, z1bVar2, runnableArr[0], 4);
                    wy8.j(M4, z1bVar2, runnableArr[0], 8);
                    if (w) {
                        wy8.j(a8Var4, z1bVar2, runnableArr[0], 256);
                        wy8.j(a8Var5, z1bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (alaVar = this.a0) == null) {
            if (i == 11) {
                dnaVar.e0(R.drawable.msg_discussion, new dka(this, (byte) 7), ve6.M0(2131745584, null), false, true);
                dnaVar.J();
                dnaVar.e0(R.drawable.msg_home, new dka(this, b7), ve6.M0(2131754383, null), false, true);
                dnaVar.e0(R.drawable.msg_delete, new dka(this, (byte) 9), ve6.M0(2131751547, null), false, true);
                return true;
            }
            if ((i == 8 || t0(i)) && h) {
                r15 = 1;
                dnaVar2 = dnaVar;
                dnaVar2.e0(R.drawable.menu_album_add, new dka(this, b5), ve6.M0(2131744456, null), false, true);
                dnaVar2.J();
            } else {
                dnaVar2 = dnaVar;
                r15 = 1;
            }
            h(dnaVar2);
            if (bh3.B(j)) {
                return r15;
            }
            if (X1 != null && X1.bot) {
                return r15;
            }
            dnaVar2.e0(R.drawable.msg_calendar2, new hka(this, i, r15), ve6.M0(2131752615, null), false, true);
            if (this.g1 == null || s0() || (M0 = fg7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                dnaVar3 = dnaVar;
            } else {
                dnaVar3 = dnaVar;
                dnaVar3.e0(R.drawable.msg_archive, new dka(this, b3), ve6.M0(2131747529, null), false, true);
            }
            tna[] tnaVarArr = this.w1;
            if (!j0) {
                tna tnaVar = tnaVarArr[0];
                if (!tnaVar.w || !tnaVar.v) {
                    boolean[] zArr = tnaVar.i;
                    if (zArr[0] && zArr[r15] && tnaVar.l) {
                        return r15;
                    }
                }
            }
            dnaVar3.J();
            final a8 M6 = dnaVar3.M(ve6.M0(2131748399, null));
            final a8 M7 = dnaVar3.M(ve6.M0(2131748398, null));
            if (!j0) {
                byte b8 = tnaVarArr[0].q;
                M6.setChecked((b8 == 0 || b8 == r15) ? r15 : false);
                byte b9 = tnaVarArr[0].q;
                M7.setChecked((b9 == 0 || b9 == 2) ? r15 : false);
                M6.setOnClickListener(new View.OnClickListener(this) { // from class: jka
                    public final /* synthetic */ eoa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = b4;
                        final a8 a8Var6 = M7;
                        final a8 a8Var7 = M6;
                        final eoa eoaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 1;
                                eoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: lka
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b12 = b11;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        eoa eoaVar2 = eoaVar;
                                        switch (b12) {
                                            case 0:
                                                eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                eoaVar2.x();
                                                break;
                                            default:
                                                eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                eoaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 0;
                                eoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: lka
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        eoa eoaVar2 = eoaVar;
                                        switch (b122) {
                                            case 0:
                                                eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                eoaVar2.x();
                                                break;
                                            default:
                                                eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                eoaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                M7.setOnClickListener(new View.OnClickListener(this) { // from class: jka
                    public final /* synthetic */ eoa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = r15;
                        final a8 a8Var6 = M6;
                        final a8 a8Var7 = M7;
                        final eoa eoaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 1;
                                eoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: lka
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b11;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        eoa eoaVar2 = eoaVar;
                                        switch (b122) {
                                            case 0:
                                                eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                eoaVar2.x();
                                                break;
                                            default:
                                                eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                eoaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 0;
                                eoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: lka
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        eoa eoaVar2 = eoaVar;
                                        switch (b122) {
                                            case 0:
                                                eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                eoaVar2.x();
                                                break;
                                            default:
                                                eoaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                eoaVar2.x();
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
            final boa v1 = v1(i);
            if (v1 != null && (wabVar = v1.s) != null) {
                M6.setChecked(wabVar.n);
                M7.setChecked(v1.s.o);
            }
            final byte b10 = 0;
            M6.setOnClickListener(new View.OnClickListener(this) { // from class: ika
                public final /* synthetic */ eoa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b11 = b10;
                    final boa boaVar = v1;
                    final a8 a8Var6 = M7;
                    final a8 a8Var7 = M6;
                    eoa eoaVar = this.b;
                    switch (b11) {
                        case 0:
                            final byte b12 = 1;
                            eoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: kka
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wab wabVar2;
                                    wab wabVar3;
                                    byte b13 = b12;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    boa boaVar2 = boaVar;
                                    switch (b13) {
                                        case 0:
                                            if (boaVar2 != null && (wabVar2 = boaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                wabVar2.n = z2;
                                                wabVar2.o = z3;
                                                wabVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (boaVar2 != null && (wabVar3 = boaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                wabVar3.n = z4;
                                                wabVar3.o = z5;
                                                wabVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 0;
                            eoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: kka
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wab wabVar2;
                                    wab wabVar3;
                                    byte b132 = b13;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    boa boaVar2 = boaVar;
                                    switch (b132) {
                                        case 0:
                                            if (boaVar2 != null && (wabVar2 = boaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                wabVar2.n = z2;
                                                wabVar2.o = z3;
                                                wabVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (boaVar2 != null && (wabVar3 = boaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                wabVar3.n = z4;
                                                wabVar3.o = z5;
                                                wabVar3.d(true);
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
            M7.setOnClickListener(new View.OnClickListener(this) { // from class: ika
                public final /* synthetic */ eoa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b112 = b11;
                    final boa boaVar = v1;
                    final a8 a8Var6 = M6;
                    final a8 a8Var7 = M7;
                    eoa eoaVar = this.b;
                    switch (b112) {
                        case 0:
                            final byte b12 = 1;
                            eoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: kka
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wab wabVar2;
                                    wab wabVar3;
                                    byte b132 = b12;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    boa boaVar2 = boaVar;
                                    switch (b132) {
                                        case 0:
                                            if (boaVar2 != null && (wabVar2 = boaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                wabVar2.n = z2;
                                                wabVar2.o = z3;
                                                wabVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (boaVar2 != null && (wabVar3 = boaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                wabVar3.n = z4;
                                                wabVar3.o = z5;
                                                wabVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 0;
                            eoaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: kka
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wab wabVar2;
                                    wab wabVar3;
                                    byte b132 = b13;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    boa boaVar2 = boaVar;
                                    switch (b132) {
                                        case 0:
                                            if (boaVar2 != null && (wabVar2 = boaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                wabVar2.n = z2;
                                                wabVar2.o = z3;
                                                wabVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (boaVar2 != null && (wabVar3 = boaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                wabVar3.n = z4;
                                                wabVar3.o = z5;
                                                wabVar3.d(true);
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
        int itemsCount = alaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().l4.B2.f()) {
            r11 = 0;
            alaVar2 = alaVar;
            b = 5;
            dnaVar.e0(R.drawable.msg_addbot, new dka(this, (byte) 3), ve6.M0(2131746436, null), false, true);
        } else {
            alaVar2 = alaVar;
            r11 = 0;
            b = 5;
        }
        if (itemsCount > 1 && !alaVar2.d()) {
            dnaVar.e0(R.drawable.tabs_reorder, new dka(this, (byte) 4), ve6.M0(2131746409, r11), false, true);
        }
        if (itemsCount > 0) {
            dnaVar.e0(R.drawable.msg_select, new dka(this, b), ve6.M0(alaVar2.d() ? 2131746407 : 2131746408, r11), false, true);
        }
        if (!TextUtils.isEmpty(alaVar2.getCurrentLang())) {
            dnaVar.e0(R.drawable.msg_delete, new dka(this, (byte) 6), ve6.a0(r11, r11, 2131746410, u8c.E0(alaVar2.getCurrentLang(), r11, r11)), true, true);
            return true;
        }
        return true;
    }

    public final void K1(float f) {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        zma[] zmaVarArr = this.n0;
        zma zmaVar = zmaVarArr[1];
        float f2 = 0.0f;
        if (zmaVar != null && zmaVar.F == 11) {
            f2 = 0.0f + f;
        }
        zma zmaVar2 = zmaVarArr[0];
        if (zmaVar2 != null && zmaVar2.F == 11) {
            f2 += 1.0f - f;
        }
        r7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        r7Var.setScaleX(f3);
        r7Var.setScaleY(f3);
        r7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final void L(int i, tb9 tb9Var, boolean z) {
        ena enaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((b86) tb9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    enaVar = null;
                    break;
                } else {
                    if (K0 <= ((ena) arrayList.get(i2)).b) {
                        enaVar = (ena) arrayList.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (enaVar == null) {
                enaVar = (ena) m00.g(1, arrayList);
            }
            if (enaVar != null) {
                v0(i, enaVar.d, enaVar.b + 1, z);
            }
        }
    }

    public final void L0() {
        wab wabVar;
        wab wabVar2;
        this.K1.a();
        oma omaVar = this.f0;
        if (omaVar != null && (wabVar2 = omaVar.s) != null && wabVar2 != null) {
            wabVar2.z(omaVar.w);
        }
        zka zkaVar = this.h0;
        if (zkaVar != null && (wabVar = zkaVar.s) != null && wabVar != null) {
            wabVar.z(zkaVar.w);
        }
        Iterator it = this.m2.values().iterator();
        while (it.hasNext()) {
            coa coaVar = ((doa) it.next()).c;
            wab wabVar3 = coaVar.s;
            if (wabVar3 != null && wabVar3 != null) {
                wabVar3.z(coaVar.w);
            }
        }
    }

    public final void L1() {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        zma zmaVar = this.n0[1];
        boolean z = zmaVar != null && zmaVar.F == 11;
        if (z) {
            r7Var.setVisibility(0);
        }
        r7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new a88((byte) 12, (Object) this, z)).setDuration(420L).setInterpolator(q53.h).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        zma[] zmaVarArr;
        zma zmaVar;
        int i;
        bc9 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                zmaVarArr = this.n0;
                if (i2 >= zmaVarArr.length) {
                    zmaVar = null;
                    break;
                }
                zmaVar = zmaVarArr[i2];
                if (zmaVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (zmaVar != null) {
                boolean j0 = j0(zmaVar.F);
                float f = this.q1;
                tna[] tnaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            tnaVarArr[0].g(false);
                        }
                        zmaVar.n.setVisibility(8);
                        zmaVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new ama(this, zmaVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new tq1(this, z, j0 ? 1 : 0, zmaVar));
                    ofFloat.setInterpolator(q53.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                    return;
                }
                this.r1 = false;
                int i3 = this.t1;
                int[] iArr = this.p1;
                iArr[j0 ? 1 : 0] = i3;
                if (!j0) {
                    vja.A(i3);
                } else if (W(zmaVar.F) >= 5) {
                    vja.E(this.t1);
                }
                for (int i4 = 0; i4 < zmaVarArr.length; i4++) {
                    zma zmaVar2 = zmaVarArr[i4];
                    if (zmaVar2 != null && zmaVar2.h != null && (((i = zmaVar2.F) == 0 || j0(i)) && (adapter = zmaVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            tnaVarArr[0].g(false);
                        }
                        zmaVarArr[i4].n.setVisibility(8);
                        zmaVarArr[i4].x.x1(iArr[j0 ? 1 : 0]);
                        zmaVarArr[i4].h.c0();
                        zmaVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            gl.W3(zmaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    e1();
                    return;
                }
                for (int i5 = 0; i5 < zmaVarArr.length; i5++) {
                    zma zmaVar3 = zmaVarArr[i5];
                    if (zmaVar3.F == this.s1) {
                        View m = zmaVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        zma zmaVar4 = zmaVarArr[i5];
                        zmaVar4.x.g1(this.s, (-zmaVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void M0(int i, View view, a87 a87Var, int i2) {
        String str;
        if (a87Var == null || this.r1) {
            return;
        }
        fla flaVar = this.c0;
        if (flaVar == null || !flaVar.f) {
            int i3 = 0;
            i3 = 0;
            if (this.F1) {
                int i4 = 8;
                if (i2 == 8 && !p()) {
                    return;
                }
                char c = a87.B0(a87Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0) {
                    sparseArrayArr[c].remove(a87Var.e1());
                    if (!a87Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(a87Var.e1(), a87Var);
                    if (!a87Var.s(null, false)) {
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
                if (view instanceof xja) {
                    ((xja) view).b(sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0, true);
                } else if (view instanceof joa) {
                    ((joa) view).b(0, sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0, true);
                } else if (view instanceof aka) {
                    ((aka) view).f(sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0, true);
                } else if (view instanceof tja) {
                    ((tja) view).e(sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0, true);
                } else if (view instanceof zx2) {
                    ((zx2) view).c(sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0, true);
                } else if (view instanceof ioa) {
                    ((ioa) view).i(sparseArrayArr[c].indexOfKey(a87Var.e1()) >= 0, true);
                }
            } else {
                lla llaVar = this.u1;
                tna[] tnaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    tna tnaVar = tnaVarArr[i2];
                    int i5 = i - tnaVar.m;
                    if (i5 >= 0 && i5 < tnaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(tnaVarArr[i2].a, i5, this.m1, this.f1, this.G, llaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof tja) {
                        ((tja) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = tnaVarArr[i2].a.indexOf(a87Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(of4.u(a87Var), 0, 0L, 0L, 0L, llaVar);
                    } else {
                        PhotoViewer.r0().n1(tnaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, llaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof xja) {
                        xja xjaVar = (xja) view;
                        TLRPC.Document F0 = a87Var.F0();
                        if (xjaVar.H) {
                            if (a87Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = tnaVarArr[i2].a.indexOf(a87Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(of4.u(a87Var), 0, 0L, 0L, 0L, llaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(tnaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, llaVar);
                                    return;
                                }
                            }
                            gl.r2(a87Var, eVar.getParentActivity(), eVar);
                        } else if (xjaVar.G) {
                            eVar.getFileLoader().g(F0);
                            xjaVar.f(true);
                        } else {
                            a87 message = xjaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Z(F0, message, 0, 0);
                            xjaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = a87.n1(a87Var.k) != null ? a87.n1(a87Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(a87Var) == null) {
                                    eVar.createArticleViewer(false).L(a87Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                sw3.D0(eVar, a87Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((aka) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            Y0(str);
                        }
                    } catch (Exception e) {
                        ae4.g(e, true);
                    }
                } else if (j0(i2)) {
                    boa v1 = v1(i2);
                    wab wabVar = v1 != null ? v1.s : null;
                    if (wabVar == null) {
                        return;
                    }
                    nhb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int e1 = a87Var.e1();
                    lbb a = lbb.a(this.n0[0].h);
                    a.e = new fg9(wabVar, (byte) 29);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = gl.M(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, e1, wabVar, a);
                }
            }
            E1();
        }
    }

    public final void M1() {
        boolean z;
        wab wabVar;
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
            a87 a87Var = (a87) sparseArrayArr[0].valueAt(i);
            oma omaVar = this.f0;
            if (omaVar != null && (wabVar = omaVar.s) != null && !wabVar.m(a87Var.e1())) {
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
            if (gl.P1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
                this.D0.setTextSize(20);
            } else {
                this.D0.setTextSize(18);
            }
        }
        if (i == 0) {
            this.K.f();
        }
    }

    public final boolean N0(a87 a87Var, View view, int i, boolean z) {
        fla flaVar;
        final TL_stories.StoryItem storyItem;
        oma omaVar;
        wab wabVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && a87Var != null && ((flaVar = this.c0) == null || !flaVar.f)) {
                gl.u1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(t0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = a87.B0(a87Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(a87Var.e1(), a87Var);
                    if (!a87Var.s(null, false)) {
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
                        gl.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i3++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof xja) {
                        ((xja) view).b(true, true);
                    } else if (view instanceof joa) {
                        ((joa) view).b(i, true, true);
                    } else if (view instanceof aka) {
                        ((aka) view).f(true, true);
                    } else if (view instanceof tja) {
                        ((tja) view).e(true, true);
                    } else if (view instanceof zx2) {
                        ((zx2) view).c(true, true);
                    } else if (view instanceof ioa) {
                        ((ioa) view).i(true, true);
                    }
                    if (!this.F1) {
                        l1(true);
                    }
                    J0(sparseArrayArr[0]);
                    E1();
                    return true;
                }
                if (view instanceof ioa) {
                    ioa ioaVar = (ioa) view;
                    ioaVar.k(ioaVar.r, ioaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = a87Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean t0 = t0(getClosestTab());
                    ix5 L = ix5.L(eVar, view);
                    ix5 M = L.M();
                    M.b(R.drawable.ic_ab_back, ve6.M0(2131753741, null), new jo1(L, b), false);
                    M.k();
                    ix5.e(M, getStoriesController().A(j, true), hashSet, true, new os9((Object) this, (Object) storyItem2, (Object) L, (byte) 19), new wu0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 21));
                    L.b(R.drawable.menu_album_add, ve6.M0(2131744454, null), new m10(L, M, (byte) 12), false);
                    L.k();
                    final eoa eoaVar = this;
                    L.b(R.drawable.msg_select, ve6.M0(2131744438, null), new qka((Object) eoaVar, (Object) a87Var, (Object) view, i, (byte) 0), false);
                    final byte b3 = 3;
                    if (t0) {
                        int s1 = eoaVar.s1(eoaVar.getClosestTab());
                        String v = eoaVar.getStoriesController().v(s1, j);
                        L.b(R.drawable.tabs_reorder, ve6.M0(2131744439, null), new hka(eoaVar, s1, (byte) 4), false);
                        String M0 = ve6.M0(2131744440, null);
                        qka qkaVar = new qka((byte) 1, s1, (Serializable) v, (Object) this, (Object) storyItem2);
                        eoaVar = this;
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, M0, qkaVar, false);
                    } else {
                        storyItem = storyItem2;
                        if (eoaVar.getClosestTab() == 8 && (omaVar = eoaVar.f0) != null && (wabVar = omaVar.s) != null) {
                            if (wabVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, ve6.M0(2131744436, null), new Runnable(eoaVar) { // from class: pka
                                    public final /* synthetic */ eoa b;

                                    {
                                        this.b = eoaVar;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        eoa eoaVar2 = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eoaVar2.I1, eoaVar2.getContext());
                                                String M02 = ve6.M0(2131751444, null);
                                                hd hdVar = alertDialog$Builder.a;
                                                hdVar.S = M02;
                                                hdVar.U = ve6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(ve6.M0(2131751555, null), new tka(eoaVar2, storyItem3));
                                                alertDialog$Builder.g(ve6.M0(2131752562, null), new vka((byte) 0));
                                                hdVar.show();
                                                hdVar.h();
                                                break;
                                            case 1:
                                                eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                eoaVar2.C0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, ve6.M0(2131744441, null), new Runnable(eoaVar) { // from class: pka
                                    public final /* synthetic */ eoa b;

                                    {
                                        this.b = eoaVar;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        eoa eoaVar2 = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eoaVar2.I1, eoaVar2.getContext());
                                                String M02 = ve6.M0(2131751444, null);
                                                hd hdVar = alertDialog$Builder.a;
                                                hdVar.S = M02;
                                                hdVar.U = ve6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(ve6.M0(2131751555, null), new tka(eoaVar2, storyItem3));
                                                alertDialog$Builder.g(ve6.M0(2131752562, null), new vka((byte) 0));
                                                hdVar.show();
                                                hdVar.h();
                                                break;
                                            case 1:
                                                eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                eoaVar2.C0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, ve6.M0(2131744446, null), new Runnable(eoaVar) { // from class: pka
                            public final /* synthetic */ eoa b;

                            {
                                this.b = eoaVar;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                eoa eoaVar2 = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eoaVar2.I1, eoaVar2.getContext());
                                        String M02 = ve6.M0(2131751444, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M02;
                                        hdVar.U = ve6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(ve6.M0(2131751555, null), new tka(eoaVar2, storyItem3));
                                        alertDialog$Builder.g(ve6.M0(2131752562, null), new vka((byte) 0));
                                        hdVar.show();
                                        hdVar.h();
                                        break;
                                    case 1:
                                        eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        eoaVar2.C0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, ve6.M0(2131751555, null), new Runnable(eoaVar) { // from class: pka
                        public final /* synthetic */ eoa b;

                        {
                            this.b = eoaVar;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            eoa eoaVar2 = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eoaVar2.I1, eoaVar2.getContext());
                                    String M02 = ve6.M0(2131751444, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M02;
                                    hdVar.U = ve6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(ve6.M0(2131751555, null), new tka(eoaVar2, storyItem3));
                                    alertDialog$Builder.g(ve6.M0(2131752562, null), new vka((byte) 0));
                                    hdVar.show();
                                    hdVar.h();
                                    break;
                                case 1:
                                    eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    eoaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    eoaVar2.C0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = (byte) 3;
                    L.u = true;
                    L.v = true;
                    L.Q = true;
                    L.R = (byte) 3;
                    Point point = gl.q;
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
        bla blaVar;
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
        wna wnaVar;
        bma bmaVar = this.L0;
        if (bmaVar == null) {
            return;
        }
        boolean z11 = !this.G1.t() ? false : z;
        boolean z12 = (this.W == null || (wnaVar = this.x1) == null || !wnaVar.f) ? false : true;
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
        int i14 = ((bh3.D(j) || bh3.y(j)) && !bh3.B(j) && (((userFull = this.h1) != null && userFull.stories_pinned_available) || (((chatFull = this.g1) != null && chatFull.stories_pinned_available) || s0())) && i0()) ? i : 0;
        bla blaVar2 = this.b0;
        int i15 = i13;
        boolean z14 = (blaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z15 = z11;
                int i17 = this.U1 == bmaVar.o0 ? i : 0;
                boolean z16 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z16 == bmaVar.d(8) ? i18 + 1 : i18;
                if (z13 != bmaVar.d(13)) {
                    i2++;
                }
                if (q0() != bmaVar.d(8)) {
                    i2++;
                }
                if (z14 == bmaVar.d(14) || (blaVar2 != null && z14 && this.T1 != blaVar2.getLastEmojisHash())) {
                    i2++;
                }
                s0 = s0();
                int i19 = 14;
                rma rmaVar = this.d0;
                int[] iArr2 = this.a1;
                if (s0) {
                    z2 = z14;
                    int i20 = i2;
                    int i21 = (rmaVar.d == null ? i : false) == bmaVar.d(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i8 = 0;
                    } else {
                        z9 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z9 == bmaVar.d(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i9 = z10;
                    } else {
                        i9 = i;
                        z10 = false;
                    }
                    int i24 = i23;
                    int i25 = z10 == bmaVar.d(i9) ? i24 + 1 : i24;
                    if (bh3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == bmaVar.d(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == bmaVar.d(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == bmaVar.d(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == bmaVar.d(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == bmaVar.d(6) ? i30 + 1 : i30;
                    boolean z17 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z17 != bmaVar.d(10) ? i32 + 1 : i32;
                    z3 = h0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z4 = z17;
                    if (z3 != bmaVar.d(11)) {
                        i2++;
                    }
                    if (z12 != bmaVar.d(12)) {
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
                        TransitionManager.beginDelayedTransition(bmaVar.getTabsContainer(), transitionSet);
                        bmaVar.V = bmaVar.w;
                        bmaVar.W = bmaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray f = bmaVar.f();
                    if (i2 > 3) {
                        f = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (q0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, ve6.M0(2131746354, null)));
                        bmaVar.c0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, ve6.M0(2131746411, str)));
                    } else if ((bh3.D(j) || bh3.y(j)) && !bh3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || s0())) && i0())) {
                        if (k0()) {
                            arrayList.add(new Pair(9, ve6.M0(2131746446, null)));
                            bmaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, ve6.M0(2131746354, null)));
                            if (s0()) {
                                arrayList.add(new Pair(9, ve6.M0(2131746446, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M02 = ve6.M0(2131746395, null);
                        HashMap hashMap = wy8.V;
                        z1b z1bVar = blaVar2.d;
                        Object obj2 = "";
                        if (z1bVar == null) {
                            blaVar = blaVar2;
                            sparseArray = f;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = z1bVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = f;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(bgc.t0), Long.valueOf(blaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (z1bVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                blaVar = blaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    blaVar = blaVar2;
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
                                    blaVar2 = blaVar;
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
                                            TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) gl.W(TLRPC.TL_documentAttributeCustomEmoji.class, document2.attributes);
                                            if (tL_documentAttributeCustomEmoji == null || TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt)) {
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = (TLRPC.TL_documentAttributeSticker) gl.W(TLRPC.TL_documentAttributeSticker.class, document2.attributes);
                                                if (tL_documentAttributeSticker != null && !TextUtils.isEmpty(tL_documentAttributeSticker.alt)) {
                                                    str7 = tL_documentAttributeSticker.alt;
                                                }
                                            } else {
                                                str7 = tL_documentAttributeCustomEmoji.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new gm(document2, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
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
                                    this.T1 = blaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.T1 = blaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.T1 = blaVar.getLastEmojisHash();
                    } else {
                        sparseArray = f;
                        num = 4;
                        i3 = i12;
                        z8 = z5;
                    }
                    if (z6) {
                        arrayList.add(new Pair(13, ve6.M0(2131746411, null)));
                    }
                    int i35 = 2131745133;
                    if (!s0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, ve6.M0(2131745627, null)));
                        } else {
                            str3 = null;
                        }
                        if (rmaVar.d != null) {
                            arrayList.add(new Pair(7, ve6.M0(2131749175, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && rmaVar.d == null) {
                                arrayList.add(new Pair(0, ve6.M0(2131745126, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, ve6.M0(2131745127, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, ve6.M0(2131745613, str4)));
                                    fg7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, ve6.M0(2131745134, null)));
                                } else {
                                    str5 = null;
                                }
                                if (bh3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, ve6.M0(2131745130, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, ve6.M0(2131745125, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, ve6.M0(2131745123, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, ve6.M0(2131745125, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, ve6.M0(2131745122, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, ve6.M0(2131745133, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, ve6.M0(2131745132, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, ve6.M0(i3 > 0 ? 2131745038 : 2131745034, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z8) {
                        }
                        if (iArr[1] <= 0) {
                        }
                        if (bh3.B(j)) {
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
                    if (bmaVar.o0) {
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
                                        M0 = ve6.M0(2131745126, null);
                                    } else if (i36 == 1) {
                                        M0 = ve6.M0(2131745134, null);
                                    } else if (i36 == 2) {
                                        M0 = ve6.M0(2131745122, null);
                                    } else if (i36 == 3) {
                                        M0 = ve6.M0(2131745130, null);
                                    } else if (i36 == 4) {
                                        M0 = ve6.M0(2131745125, null);
                                    } else if (i36 == 5) {
                                        M0 = ve6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = ve6.M0(2131746354, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = ve6.M0(2131746395, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i35 = 2131745133;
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
                                if (bmaVar.d(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    bmaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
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
                this.U1 = bmaVar.o0;
                bmaVar.c();
                S0();
                C();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z152 = z11;
        if (this.U1 == bmaVar.o0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z16 == bmaVar.d(8)) {
        }
        if (z13 != bmaVar.d(13)) {
        }
        if (q0() != bmaVar.d(8)) {
        }
        if (z14 == bmaVar.d(14)) {
        }
        i2++;
        s0 = s0();
        int i192 = 14;
        rma rmaVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (s0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.U1 = bmaVar.o0;
        bmaVar.c();
        S0();
        C();
    }

    public final String O(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        ala alaVar;
        if (!l0()) {
            return ve6.M0(2131752990, null);
        }
        if (z && (alaVar = this.a0) != null) {
            return alaVar.getBotPreviewsSubtitle();
        }
        oma omaVar = this.f0;
        if (omaVar == null || omaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < omaVar.s.i.size(); i3++) {
                a87 a87Var = (a87) omaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = a87Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (a87.J4(messageMedia.document)) {
                        i2++;
                    } else if (a87Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return ve6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(ve6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ve6.G(i2, "Videos", new Object[0]));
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
        zma[] zmaVarArr = this.n0;
        zma zmaVar = zmaVarArr[0];
        if (zmaVar == null) {
            return null;
        }
        int i = zmaVar.F;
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
                vja.A(R);
            } else if (W(zmaVarArr[0].F) >= 5 || t0(zmaVarArr[0].F)) {
                vja.E(R);
            }
            l(R);
        }
        return Boolean.valueOf(R != R(j0 ? 1 : 0, R, true));
    }

    public final zma P(int i) {
        int i2 = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i2 >= zmaVarArr.length) {
                return null;
            }
            zma zmaVar = zmaVarArr[i2];
            if (zmaVar != null && zmaVar.F == i) {
                return zmaVar;
            }
            i2++;
        }
    }

    public final void P0(float f) {
        zma[] zmaVarArr = this.n0;
        if (f != 1.0f || zmaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                zmaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                zmaVarArr[1].setTranslationX(zmaVarArr[0].getMeasuredWidth() - (zmaVarArr[0].getMeasuredWidth() * f));
            } else {
                zmaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                zmaVarArr[1].setTranslationX((zmaVarArr[0].getMeasuredWidth() * f) - zmaVarArr[0].getMeasuredWidth());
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
                zma zmaVar = zmaVarArr[0];
                zmaVarArr[0] = zmaVarArr[1];
                zmaVarArr[1] = zmaVar;
                zmaVar.setVisibility(8);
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
        zma[] zmaVarArr = this.n0;
        zma zmaVar = zmaVarArr[0];
        if (zmaVar == null) {
            return null;
        }
        if (this.n1 && j0(zmaVar.F)) {
            return null;
        }
        int i = zmaVarArr[0].F;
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
                vja.A(R);
            } else if (W(zmaVarArr[0].F) >= 5 || t0(zmaVarArr[0].F)) {
                vja.E(R);
            }
            l(R);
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
        return this.b2 + this.f2 + (z ? gl.M(52.0f) : 0);
    }

    public void S0() {
        boolean z = s0() || k0();
        zna znaVar = this.h0.x;
        if (znaVar != null) {
            znaVar.b(z && getClosestTab() == 9);
        }
        zna znaVar2 = this.f0.x;
        if (znaVar2 != null) {
            znaVar2.b(z && getClosestTab() == 8);
        }
        for (doa doaVar : this.m2.values()) {
            coa coaVar = doaVar.c;
            if (coaVar.s != null) {
                coaVar.x.b(z && getClosestTab() == doaVar.a);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            yla ylaVar = this.M0;
            r7Var.setSearchFieldHint(ve6.M0((ylaVar != null && ylaVar.a() && getSelectedTab() == 11) ? 2131745588 : 2131745556, null));
        }
        C();
        B(true, true);
    }

    public final int T(int i) {
        return X(i) + gl.M(54.0f) + this.d2 + this.e2 + this.p2 + (i == 9 ? gl.M(64.0f) : 0);
    }

    public void T0(float f) {
        K0();
    }

    public final float U(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        zma[] zmaVarArr = this.n0;
        zma zmaVar = zmaVarArr[1];
        if (zmaVar != null && f0(zmaVar.F)) {
            f2 = 0.0f + f;
        }
        zma zmaVar2 = zmaVarArr[0];
        return (zmaVar2 == null || !f0(zmaVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public final void U0(int i, long j, e eVar) {
        new f7a(eVar, j, this.p1[1], new tx7(this, j, i, (byte) 1)).show();
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        zma[] zmaVarArr = this.n0;
        zma zmaVar = zmaVarArr[1];
        if (zmaVar != null && p0(zmaVar.F) && zmaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        zma zmaVar2 = zmaVarArr[0];
        return (zmaVar2 == null || !p0(zmaVar2.F) || zmaVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public final void V0(int i, long j, e eVar) {
        ij.s0(eVar, ve6.M0(2131751555, null), gl.T2(ve6.a0(null, null, 2131744444, getStoriesController().v(i, j))), ve6.M0(2131751555, null), true, new mc2((Object) this, j, i, (byte) 5));
    }

    public final int W(int i) {
        boa v1;
        wab wabVar;
        if (!j0(i) || (v1 = v1(i)) == null || (wabVar = v1.s) == null) {
            return 0;
        }
        return wabVar.g();
    }

    public final void W0(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        ysb resourceProvider = eVar.getResourceProvider();
        kf kfVar = new kf((Object) this, j, i, (byte) 6);
        Pattern pattern = ij.a;
        ij.O(context, eVar, ve6.M0(2131744431, null), ve6.M0(2131744430, null), ve6.M0(2131744429, null), v, 12, ve6.M0(2131745997, null), resourceProvider, kfVar);
    }

    public final int X(int i) {
        fla flaVar = this.c0;
        return (int) ((flaVar == null || !(t0(i) || i == 8)) ? 0.0f : flaVar.getVisibilityFactor() * gl.M(40.0f));
    }

    public final void X0(int i, boolean z) {
        zma[] zmaVarArr = this.n0;
        if (zmaVarArr[0].F == i) {
            return;
        }
        zma zmaVar = zmaVarArr[1];
        zmaVar.F = i;
        zmaVar.setVisibility(0);
        g0();
        z1(true);
        this.k1 = z;
        S0();
        j(!p0(i));
        G1(true);
    }

    public final void Y0(String str) {
        boolean E3 = gl.E3(str);
        e eVar = this.y1;
        if (E3) {
            ij.n0(eVar, str, true, true);
        } else {
            y01.u(eVar.getParentActivity(), str);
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
            zma[] zmaVarArr = this.n0;
            if (i2 >= zmaVarArr.length) {
                break;
            }
            zma zmaVar = zmaVarArr[i2];
            if (zmaVar != null) {
                int i4 = zmaVar.F;
                if ((z && i == 8 && t0(i4)) || i4 == i) {
                    i3++;
                    width = zmaVarArr[i2].getTranslationX();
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
        oma omaVar = this.f0;
        if (omaVar == null || omaVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().l4.y2.f()) {
            m00.v(ve6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), p31.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        wab wabVar = omaVar.s;
        int i = wabVar.c;
        ArrayList arrayList2 = wabVar.g;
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
        boolean z3 = arrayList3.size() > fg7.s1(i).l4.y2.f();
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
                wabVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = fg7.s1(i).j1(wabVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new ag2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            m00.v(ve6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), p31.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            p31.b0(eVar).I(R.raw.ic_pin, gl.T2(ve6.G(arrayList.size(), "StoriesPinned", new Object[0])), ve6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            m00.v(ve6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), p31.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Ci));
        hashSet.add(Integer.valueOf(ctb.d6));
        hashSet.add(Integer.valueOf(ctb.Ai));
        hashSet.add(Integer.valueOf(ctb.Bi));
        hashSet.add(Integer.valueOf(ctb.K6));
        hashSet.add(Integer.valueOf(ctb.J6));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.sj));
        hashSet.add(Integer.valueOf(ctb.zi));
        hashSet.add(Integer.valueOf(ctb.A6));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.Z8));
        hashSet.add(Integer.valueOf(ctb.X8));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.m6));
        hashSet.add(Integer.valueOf(ctb.li));
        hashSet.add(Integer.valueOf(ctb.e7));
        hashSet.add(Integer.valueOf(ctb.f7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.x7));
        hashSet.add(Integer.valueOf(ctb.t7));
        hashSet.add(Integer.valueOf(ctb.w7));
        hashSet.add(Integer.valueOf(ctb.be));
        hashSet.add(Integer.valueOf(ctb.nd));
    }

    public final float b0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i2 >= zmaVarArr.length) {
                return f;
            }
            zma zmaVar = zmaVarArr[i2];
            if (zmaVar != null) {
                int i3 = zmaVar.F;
                if ((z && i == 8 && t0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(zmaVarArr[i2].getTranslationX() / getWidth())) + f;
                }
            }
            i2++;
        }
    }

    public final boolean b1(MotionEvent motionEvent, boolean z) {
        zma zmaVar;
        ala alaVar;
        int closestTab = getClosestTab();
        bma bmaVar = this.L0;
        int i = -1;
        int i2 = bmaVar.P.get(bmaVar.n + (z ? 1 : -1), -1);
        fla flaVar = this.c0;
        if (flaVar != null) {
            if (t0(closestTab) || closestTab == 8) {
                wnc wncVar = flaVar.b;
                i = wncVar.c0.get(wncVar.G + (z ? 1 : -1), -1);
            } else if (t0(i2) || i2 == 8) {
                i = flaVar.getCurrentAlbumId();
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
                zma[] zmaVarArr = this.n0;
                zma zmaVar2 = zmaVarArr[0];
                if (zmaVar2 != null && zmaVar2.F == 13 && (alaVar = this.a0) != null) {
                    fr0 fr0Var = alaVar.n;
                    if (!z) {
                    }
                }
                zma zmaVar3 = zmaVarArr[0];
                bla blaVar = this.b0;
                if (zmaVar3 != null && zmaVar3.F == 14 && blaVar != null) {
                    fr0 fr0Var2 = blaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (zmaVar = zmaVarArr[0]) == null || zmaVar.F != 13) && ((blaVar == null || !blaVar.g()) && (flaVar == null || !flaVar.f))) {
                    G1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    g0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    bmaVar.setEnabled(false);
                    zma zmaVar4 = zmaVarArr[1];
                    zmaVar4.F = i2;
                    zmaVar4.setVisibility(0);
                    this.k1 = z;
                    z1(true);
                    if (z) {
                        zmaVarArr[1].setTranslationX(zmaVarArr[0].getMeasuredWidth());
                    } else {
                        zmaVarArr[1].setTranslationX(-zmaVarArr[0].getMeasuredWidth());
                    }
                    T0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final int c0(int i) {
        ysb ysbVar = this.I1;
        return ysbVar != null ? ysbVar.i(i) : ctb.w0(null, i, false);
    }

    public final boolean d0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final void d1(bc9 bc9Var) {
        if (bc9Var instanceof yna) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (bc9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        nna nnaVar = this.Q;
        if (bc9Var == nnaVar) {
            nnaVar.r = null;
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
    @Override // jr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jla jlaVar;
        a87 a87Var;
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
        lma lmaVar;
        jla jlaVar2;
        int i7;
        int i8;
        jla jlaVar3;
        int i9 = nr7.V;
        bc9 bc9Var = this.R;
        bc9 bc9Var2 = this.P;
        sna snaVar = this.M;
        bc9 bc9Var3 = this.O;
        bc9 bc9Var4 = this.N;
        e eVar = this.y1;
        nna nnaVar = this.Q;
        lma lmaVar2 = this.K;
        long j = this.m1;
        zma[] zmaVarArr = this.n0;
        tna[] tnaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != tnaVarArr[intValue3].p) {
                if (this.x1 == null || !tnaVarArr[intValue3].a.isEmpty() || tnaVarArr[intValue3].o || !J(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    bc9Var = lmaVar2;
                } else if (intValue3 == 1) {
                    bc9Var = bc9Var4;
                } else if (intValue3 == 2) {
                    bc9Var = bc9Var3;
                } else if (intValue3 == 3) {
                    bc9Var = snaVar;
                } else if (intValue3 == 4) {
                    bc9Var = bc9Var2;
                } else if (intValue3 != 5) {
                    bc9Var = intValue3 == 15 ? nnaVar : null;
                }
                if (bc9Var != null) {
                    for (int i10 = 0; i10 < zmaVarArr.length; i10++) {
                        zma zmaVar = zmaVarArr[i10];
                        if (zmaVar != null && (jlaVar2 = zmaVar.h) != null && jlaVar2.getAdapter() == bc9Var) {
                            zmaVarArr[i10].h.G0();
                        }
                    }
                    bc9Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = bh3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                tnaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                bc9Var = lmaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                bc9Var = bc9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                bc9Var = bc9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                bc9Var = snaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                bc9Var = bc9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                bc9Var = nnaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                bc9Var = null;
            }
            int size2 = tnaVarArr[i7].a.size();
            if (bc9Var != null) {
                i8 = bc9Var.b();
                if (bc9Var instanceof ob9) {
                    ((ob9) bc9Var).L();
                }
            } else {
                i8 = 0;
            }
            tnaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    a87 a87Var2 = (a87) arrayList.get(size3);
                    if (tnaVarArr[i7].a(a87Var2, i11, r13, B)) {
                        sparseBooleanArray.put(a87Var2.e1(), r13);
                        tna tnaVar = tnaVarArr[i7];
                        int i12 = tnaVar.m - r13;
                        tnaVar.m = i12;
                        if (i12 < 0) {
                            tnaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                tnaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                tna tnaVar2 = tnaVarArr[i7];
                if (tnaVar2.l) {
                    tnaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    a87 a87Var3 = (a87) arrayList.get(i13);
                    if (tnaVarArr[i7].a(a87Var3, i11, r12, B)) {
                        sparseBooleanArray.put(a87Var3.e1(), true);
                        tna tnaVar3 = tnaVarArr[i7];
                        int i14 = tnaVar3.n - 1;
                        tnaVar3.n = i14;
                        if (i14 < 0) {
                            tnaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                tna tnaVar4 = tnaVarArr[i7];
                if (tnaVar4.o && tnaVar4.a.size() > 0) {
                    tna tnaVar5 = tnaVarArr[i7];
                    tnaVar5.k = ((a87) tnaVar5.a.get(0)).e1();
                }
                tnaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                tna tnaVar6 = tnaVarArr[i7];
                if (tnaVar6.i[i11]) {
                    int size4 = tnaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += tnaVarArr[i7].m;
                    }
                    tnaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                tna tnaVar7 = tnaVarArr[i7];
                if (tnaVar7.i[i11] && this.f1 != 0) {
                    tnaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, tnaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), tnaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (bc9Var != null) {
                jla jlaVar4 = null;
                for (int i16 = 0; i16 < zmaVarArr.length; i16++) {
                    zma zmaVar2 = zmaVarArr[i16];
                    if (zmaVar2 != null && (jlaVar3 = zmaVar2.h) != null && jlaVar3.getAdapter() == bc9Var) {
                        jla jlaVar5 = zmaVarArr[i16].h;
                        jlaVar5.G0();
                        jlaVar4 = jlaVar5;
                    }
                }
                int b = bc9Var.b();
                if (bc9Var != lmaVar2) {
                    try {
                        bc9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (lmaVar2.b() == i8) {
                    gl.W3(jlaVar4);
                } else {
                    lmaVar2.f();
                }
                if (!tnaVarArr[i15].a.isEmpty() || tnaVarArr[i15].g) {
                    if (jlaVar4 != null && (bc9Var == lmaVar2 || b >= i8)) {
                        i(jlaVar4, i8, sparseBooleanArray);
                    }
                } else if (jlaVar4 != null) {
                    i(jlaVar4, i8, sparseBooleanArray);
                }
                if (jlaVar4 != null && !tnaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (zmaVarArr[i17].F == 0) {
                                ((b86) jlaVar4.getLayoutManager()).g1(lmaVar2.L(0), 0);
                            }
                        }
                    } else {
                        e1();
                    }
                }
            }
            tna tnaVar8 = tnaVarArr[i15];
            if (tnaVar8.o) {
                if (tnaVar8.a.size() == 0) {
                    H0(i15);
                } else {
                    tnaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == nr7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat M0 = bh3.y(j) ? eVar.getMessagesController().M0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (ae2.T(M0)) {
                if (longValue2 == 0 && this.f1 != 0) {
                    i5 = 1;
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    size = arrayList2.size();
                    int i18 = -1;
                    i6 = 0;
                    z3 = false;
                    while (true) {
                        lmaVar = lmaVar2;
                        if (i6 < size) {
                            break;
                        }
                        int i19 = 0;
                        while (i19 < tnaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (tnaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
                                i18 = i19;
                                z3 = true;
                            }
                            i19++;
                            arrayList2 = arrayList3;
                        }
                        i6++;
                        lmaVar2 = lmaVar;
                    }
                    if (z3) {
                        this.e1 = true;
                        if (lmaVar != null) {
                            lmaVar.f();
                        }
                        if (bc9Var4 != null) {
                            bc9Var4.f();
                        }
                        if (bc9Var3 != null) {
                            bc9Var3.f();
                        }
                        if (snaVar != null) {
                            snaVar.X(false);
                        }
                        if (bc9Var2 != null) {
                            bc9Var2.f();
                        }
                        if (nnaVar != null) {
                            nnaVar.f();
                        }
                        if (bc9Var != null) {
                            bc9Var.f();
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
                lmaVar = lmaVar2;
                if (i6 < size) {
                }
                i6++;
                lmaVar2 = lmaVar;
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
            boolean B2 = bh3.B(j);
            int i20 = 0;
            boolean z4 = false;
            while (i20 < arrayList4.size()) {
                a87 a87Var4 = (a87) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (a87.n1(a87Var4.k) == null || a87Var4.l5()) {
                    i4 = i20;
                } else {
                    int h0 = ov6.h0(a87Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    tna tnaVar9 = tnaVarArr[h0];
                    if (tnaVar9.l) {
                        z = z4;
                        if (tnaVar9.a(a87Var4, a87.B0(a87Var4.k) == j ? 0 : 1, true, B2)) {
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
                while (i21 < zmaVarArr.length) {
                    int i22 = zmaVarArr[i21].F;
                    bc9 bc9Var5 = i22 == 0 ? lmaVar2 : i22 == z6 ? bc9Var4 : i22 == 2 ? bc9Var3 : i22 == 3 ? snaVar : i22 == 4 ? bc9Var2 : i22 == 5 ? bc9Var : i22 == 15 ? nnaVar : null;
                    if (bc9Var5 != null) {
                        bc9Var5.b();
                        lmaVar2.f();
                        bc9Var4.f();
                        bc9Var3.f();
                        snaVar.X(false);
                        bc9Var2.f();
                        nnaVar.f();
                        bc9Var.f();
                    }
                    i21++;
                    z6 = true;
                }
                N1(z6);
                return;
            }
            return;
        }
        if (i == nr7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (tna tnaVar10 : tnaVarArr) {
                    tnaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = nr7.h2;
        int i25 = nr7.f2;
        int i26 = nr7.g2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((a87) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < zmaVarArr.length; i27++) {
                        int childCount = zmaVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = zmaVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof tja) {
                                tja tjaVar = (tja) childAt;
                                if (tjaVar.getMessage() != null) {
                                    tjaVar.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i29 = 0; i29 < zmaVarArr.length; i29++) {
                zma zmaVar3 = zmaVarArr[i29];
                if (zmaVar3 != null && (jlaVar = zmaVar3.h) != null) {
                    int childCount2 = jlaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = zmaVarArr[i29].h.getChildAt(i30);
                        if (childAt2 instanceof tja) {
                            tja tjaVar2 = (tja) childAt2;
                            if (tjaVar2.getMessage() != null) {
                                tjaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == nr7.A5) {
            wab wabVar = (wab) objArr[0];
            oma omaVar = this.f0;
            if (omaVar == null || wabVar != omaVar.s) {
                zka zkaVar = this.h0;
                if (zkaVar == null || wabVar != zkaVar.s) {
                    Iterator it = this.m2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        doa doaVar = (doa) it.next();
                        if (doaVar.c.s == wabVar) {
                            i3 = doaVar.a;
                            break;
                        }
                    }
                } else {
                    i3 = 9;
                }
            } else {
                i3 = 8;
            }
            zma P = P(i3);
            if (P != null) {
                if (P.b != (wabVar.g() > 0)) {
                    P.b = wabVar.g() > 0;
                    D1(P, true);
                }
            }
            if (P != null) {
                gl.q2(P.h);
                if (P.h.getLayoutManager() instanceof b86) {
                    tb9 tb9Var = P.h;
                    z(P, tb9Var, (b86) tb9Var.getLayoutManager());
                }
            }
            tma tmaVar = this.G1;
            if (tmaVar != null) {
                tmaVar.V();
                return;
            }
            return;
        }
        if (i == nr7.y5) {
            for (zma zmaVar4 : zmaVarArr) {
                if (zmaVar4 != null && zmaVar4.h != null && j0(zmaVar4.F)) {
                    if (!l0() || zmaVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < zmaVar4.h.getChildCount(); i31++) {
                            View childAt3 = zmaVar4.h.getChildAt(i31);
                            if (childAt3 instanceof ioa) {
                                ioa ioaVar = (ioa) childAt3;
                                gn gnVar = ioaVar.O;
                                if (!ioaVar.e0 || (a87Var = ioaVar.n) == null || (storyItem = a87Var.l) == null || (storyViews = storyItem.views) == null) {
                                    ioaVar.M = false;
                                    gnVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    ioaVar.M = i32 > 0;
                                    gnVar.t(gl.p0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        gl.q2(zmaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == nr7.g3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                N1(true);
                y();
                return;
            }
            return;
        }
        int i33 = nr7.h3;
        pna pnaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                pnaVar.F(true);
                N1(true);
                y();
                S0();
                return;
            }
            return;
        }
        if (i == nr7.r) {
            pnaVar.F(true);
            return;
        }
        if (i == nr7.H3) {
            if (((Long) objArr[0]).longValue() == j) {
                N1(true);
                return;
            }
            return;
        }
        if (i == nr7.Y3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                rma rmaVar = this.d0;
                if (rmaVar != null) {
                    TLRPC.ChatFull chatFull = rmaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < rmaVar.d.participants.participants.size(); i34++) {
                            rmaVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (zma zmaVar5 : zmaVarArr) {
                        if (zmaVar5.F == 7) {
                            gl.W3(zmaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == nr7.f1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < zmaVarArr.length; i35++) {
                if (zmaVarArr[i35].h.getAdapter() == nnaVar) {
                    jla jlaVar6 = zmaVarArr[i35].h;
                    ArrayList arrayList6 = nnaVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        a87 a87Var5 = (a87) arrayList6.get(i36);
                        if (a87Var5 != null && a87Var5.D1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = a87Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                a87.c6(tL_messageMediaPoll, pollResults);
                                nnaVar.g(i36);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        bma bmaVar = this.L0;
        if (bmaVar != null) {
            canvas.save();
            canvas.translate(bmaVar.getX(), bmaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        xla xlaVar = this.U0;
        if (xlaVar != null) {
            int i = xlaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(xlaVar.getX(), xlaVar.getY());
                xlaVar.setDrawOverlay(true);
                xlaVar.draw(canvas);
                xlaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.c2 && (view instanceof zma) && this.g2 < this.e2) {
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
        zma[] zmaVarArr = this.n0;
        float top = zmaVarArr[0].getTop();
        fla flaVar = this.c0;
        if (flaVar != null && ((i = zmaVarArr[0].F) == 8 || t0(i))) {
            top -= flaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + gl.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final void e(View view) {
        zma[] zmaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(zmaVarArr[0]), indexOfChild(zmaVarArr[1])) + 1, uxe.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean e0() {
        SparseArray[] sparseArrayArr;
        a87 a87Var;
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
                if (num.intValue() > 0 && (a87Var = (a87) sparseArrayArr[i].get(num.intValue())) != null && (message = a87Var.k) != null && message.noforwards) {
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
            zma[] zmaVarArr = this.n0;
            if (i2 >= zmaVarArr.length) {
                return;
            }
            jla jlaVar = zmaVarArr[i2].h;
            if (jlaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < jlaVar.getChildCount(); i5++) {
                    View childAt = jlaVar.getChildAt(i5);
                    if (childAt instanceof ioa) {
                        ioa ioaVar = (ioa) childAt;
                        int messageId = ioaVar.getMessageId();
                        i4 = ioaVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof xja) {
                        xja xjaVar = (xja) childAt;
                        int e1 = xjaVar.getMessage().e1();
                        i4 = xjaVar.getTop();
                        i3 = e1;
                    }
                    if (childAt instanceof tja) {
                        tja tjaVar = (tja) childAt;
                        i3 = tjaVar.getMessage().e1();
                        i4 = tjaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = zmaVarArr[i2].F;
                    int i7 = -1;
                    if (j0(i6)) {
                        boa v1 = v1(i6);
                        if (v1 != null && v1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= v1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((a87) v1.s.i.get(i8)).e1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        tna[] tnaVarArr = this.w1;
                        if (i6 < tnaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= tnaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((a87) tnaVarArr[i6].a.get(i9)).e1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = tnaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((b86) jlaVar.getLayoutManager()).g1(i, (-zmaVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            zma zmaVar = zmaVarArr[i2];
                            zmaVar.r.g1(i, (-zmaVar.h.getPaddingTop()) + i4);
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
                spannableStringBuilder.append((CharSequence) ve6.M0(2131746421, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.a2.setSpan(new zn2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.a2.append((CharSequence) "  ").append((CharSequence) ve6.M0(2131744458, null));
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
        bma bmaVar;
        if (this.P1 || (bmaVar = this.L0) == null) {
            return;
        }
        bmaVar.g(null, i, bmaVar.Q.get(i));
    }

    public final void g(dna dnaVar, e eVar, long j, int i) {
        String p = j > 0 ? ogc.p(fg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : ae2.K(fg7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        sw6.v(sb, fg7.s1(eVar.getCurrentAccount()).N2, "/", p, "/a/");
        sb.append(i);
        dnaVar.e0(R.drawable.media_share, new os9((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 18), ve6.M0(2131744437, null), false, true);
    }

    public final void g0() {
        gl.r(this.P0);
        rl1 rl1Var = this.N0;
        if (rl1Var.getTag() == null) {
            return;
        }
        rl1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(rl1Var, (Property<rl1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(rl1Var, (Property<rl1, Float>) View.TRANSLATION_Y, (-gl.M(48.0f)) + this.R0));
        this.O0.setInterpolator(q53.g);
        this.O0.addListener(new ema(this, (byte) 0));
        this.O0.start();
    }

    public final void g1(float f, int i) {
        bma bmaVar = this.L0;
        if (bmaVar != null) {
            bmaVar.i(f, t0(i) ? 8 : i);
        }
        fla flaVar = this.c0;
        if (flaVar != null) {
            wnc wncVar = flaVar.b;
            if (t0(i)) {
                wncVar.g(f, s1(i));
            } else if (i == 8) {
                wncVar.g(f, 0);
            }
        }
    }

    public SparseArray<a87> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        zma zmaVar;
        zma zmaVar2;
        wab wabVar;
        wab wabVar2;
        float f = 1.0f;
        zma[] zmaVarArr = this.n0;
        if (zmaVarArr != null && (zmaVar = zmaVarArr[0]) != null && (zmaVar2 = zmaVarArr[1]) != null && zmaVar.w != null && zmaVar2.w != null) {
            int i = zmaVar.F;
            int i2 = zmaVar2.F;
            boolean z = t0(i) || i == 8;
            boolean z2 = t0(i2) || i2 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - zmaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - zmaVarArr[1].w.getVisibilityFactor();
                boa v1 = v1(zmaVarArr[0].F);
                if (i == 8 || (v1 != null && (wabVar2 = v1.s) != null && wabVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                boa v12 = v1(i2);
                if (i2 != 8 && (v12 == null || (wabVar = v12.s) == null || wabVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return gl.S1(visibilityFactor, f, Math.abs(zmaVarArr[0].getTranslationX() / zmaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        zma[] zmaVarArr = this.n0;
        zma zmaVar = zmaVarArr[1];
        if (zmaVar != null && zmaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return zmaVarArr[1].F;
            }
            if (Math.abs(zmaVarArr[1].getTranslationX()) < zmaVarArr[1].getMeasuredWidth() / 2.0f) {
                return zmaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public tb9 getCurrentListView() {
        mma mmaVar;
        zma zmaVar = this.n0[0];
        int i = zmaVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (mmaVar = this.W) == null) ? zmaVar.h : mmaVar.a.A0;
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

    public u69 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        fla flaVar = this.c0;
        if (flaVar != null && currentTabId == 8) {
            int currentAlbumId = flaVar.getCurrentAlbumId();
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
            zma[] zmaVarArr = this.n0;
            if (i >= zmaVarArr.length) {
                return f;
            }
            zma zmaVar = zmaVarArr[i];
            if (zmaVar != null) {
                f = ((1.0f - Math.abs(zmaVar.getTranslationX() / getWidth())) * zmaVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<cub> getThemeDescriptions() {
        ArrayList<cub> arrayList = new ArrayList<>();
        arrayList.add(new cub(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.z6));
        int i = ctb.z8;
        arrayList.add(new cub(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        r7 r7Var = this.x0;
        if (r7Var != null) {
            arrayList.add(new cub(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        }
        r7 r7Var2 = this.w0;
        if (r7Var2 != null) {
            arrayList.add(new cub(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = ctb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new cub(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (bub) null, i2));
        arrayList.add(new cub(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        arrayList.add(new cub(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (bub) null, ctb.xi));
        bma bmaVar = this.L0;
        arrayList.add(new cub(bmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.wi));
        arrayList.add(new cub(bmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.vi));
        arrayList.add(new cub(bmaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.yi));
        xla xlaVar = this.U0;
        if (xlaVar != null) {
            arrayList.add(new cub(xlaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bub) null, ctb.v7));
            arrayList.add(new cub(xlaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bub) null, ctb.u7));
            arrayList.add(new cub(xlaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bub) null, ctb.y7));
            arrayList.add(new cub(xlaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bub) null, ctb.A7));
        }
        final int i3 = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i3 >= zmaVarArr.length) {
                return arrayList;
            }
            bub bubVar = new bub() { // from class: oka
                @Override // bub
                public final void b() {
                    zma[] zmaVarArr2 = eoa.this.n0;
                    int i4 = i3;
                    jla jlaVar = zmaVarArr2[i4].h;
                    if (jlaVar != null) {
                        int childCount = jlaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = zmaVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof joa) {
                                joa joaVar = (joa) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    joaVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof tz8) {
                                ((tz8) childAt).z(0);
                            } else if (childAt instanceof yfc) {
                                ((yfc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // bub
                public final void a(float f) {
                }
            };
            arrayList.add(new cub(zmaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.s8));
            arrayList.add(new cub(zmaVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.i6));
            arrayList.add(new cub(zmaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.c7));
            int i4 = ctb.h6;
            arrayList.add(new cub(zmaVarArr[i3].h, 0, new Class[]{ae6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bub) null, i4));
            arrayList.add(new cub(zmaVarArr[i3].h, 0, new Class[]{yfc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, bubVar, ctb.n6));
            arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.O7));
            arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.P7));
            arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.Q7));
            arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.R7));
            arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.S7));
            arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.T7));
            arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bubVar, ctb.U7));
            int i5 = ctb.i7;
            arrayList.add(new cub(zmaVarArr[i3].h, TLObject.FLAG_13, new Class[]{xja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i5));
            int i6 = ctb.k7;
            arrayList.add(new cub(zmaVarArr[i3].h, TLObject.FLAG_14, new Class[]{xja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i6));
            arrayList.add(new cub(zmaVarArr[i3].h, 8, new Class[]{xja.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bub) null, ctb.qj));
            arrayList.add(new cub(zmaVarArr[i3].h, 0, new Class[]{ae6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bub) null, i4));
            arrayList.add(new cub(zmaVarArr[i3].h, TLObject.FLAG_13, new Class[]{tja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i5));
            arrayList.add(new cub(zmaVarArr[i3].h, TLObject.FLAG_14, new Class[]{tja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i6));
            arrayList.add(new cub(zmaVarArr[i3].h, TLObject.FLAG_13, new Class[]{aka.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i5));
            arrayList.add(new cub(zmaVarArr[i3].h, TLObject.FLAG_14, new Class[]{aka.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i6));
            arrayList.add(new cub(zmaVarArr[i3].h, TLObject.FLAG_13, new Class[]{joa.class}, (Paint) null, (Drawable[]) null, bubVar, i5));
            arrayList.add(new cub(zmaVarArr[i3].h, TLObject.FLAG_14, new Class[]{joa.class}, (Paint) null, (Drawable[]) null, bubVar, i6));
            arrayList.add(new cub(zmaVarArr[i3].h, 0, new Class[]{zx2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (bub) null, ctb.Ci));
            arrayList.add(new cub(zmaVarArr[i3].h, TLObject.FLAG_13, new Class[]{zx2.class}, (Paint) null, (Drawable[]) null, bubVar, i5));
            arrayList.add(new cub(zmaVarArr[i3].h, TLObject.FLAG_14, new Class[]{zx2.class}, (Paint) null, (Drawable[]) null, bubVar, i6));
            arrayList.add(new cub(zmaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (bub) null, ctb.b7));
            arrayList.add(new cub(zmaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.G6));
            arrayList.add(new cub(zmaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.y6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.p2;
    }

    public final void h(dna dnaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = dnaVar.e0(R.drawable.msg_zoomin, new Runnable(this) { // from class: mka
            public final /* synthetic */ eoa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                eoa eoaVar = this.b;
                switch (b2) {
                    case 0:
                        eoaVar.O1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        eoaVar.P1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, ve6.M0(2131748396, null), false, false);
        final byte b2 = 1;
        viewArr[1] = dnaVar.e0(R.drawable.msg_zoomout, new Runnable(this) { // from class: mka
            public final /* synthetic */ eoa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                eoa eoaVar = this.b;
                switch (b22) {
                    case 0:
                        eoaVar.O1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        eoaVar.P1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, ve6.M0(2131748395, null), false, false);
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
            zma[] zmaVarArr = this.n0;
            if (i >= zmaVarArr.length) {
                if (this.G == 0) {
                    rma rmaVar = this.d0;
                    rmaVar.d = chatFull;
                    rmaVar.e = arrayList;
                }
                N1(true);
                for (int i2 = 0; i2 < zmaVarArr.length; i2++) {
                    zma zmaVar = zmaVarArr[i2];
                    if (zmaVar.F == 7 && zmaVar.h.getAdapter() != null) {
                        gl.q2(zmaVarArr[i2].h);
                    }
                }
                return;
            }
            zma zmaVar2 = zmaVarArr[i];
            if (zmaVar2.F == 7 && zmaVar2.h.getAdapter() != null && zmaVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void i(jla jlaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = jlaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = jlaVar.getChildAt(i2);
            if (childAt instanceof sm4) {
                view = childAt;
            }
        }
        if (view != null) {
            jlaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new gma(this, jlaVar, sparseBooleanArray, (sm4) view, i));
    }

    public boolean i0() {
        return !(this instanceof rh5);
    }

    public final void i1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.c2 = true;
        this.d2 = i;
        this.e2 = i2;
        this.f2 = i3;
        this.b2 = i4;
        n();
        bla blaVar = this.b0;
        if (blaVar != null) {
            if (blaVar.M != i2 || blaVar.N != i3) {
                blaVar.M = i2;
                blaVar.N = i3;
                blaVar.setClipChildren(i2 == 0 && i3 == 0);
                blaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                blaVar.n();
            }
            F1();
        }
        for (zma zmaVar : this.n0) {
            if (zmaVar != null) {
                zmaVar.setClipChildren(false);
                H1(zmaVar);
                setPageOverscan(zmaVar.h);
                setPageOverscan(zmaVar.n);
                int paddingTop = zmaVar.h.getPaddingTop();
                jla jlaVar = zmaVar.h;
                int paddingLeft = jlaVar.getPaddingLeft();
                jla jlaVar2 = zmaVar.h;
                int T = T(zmaVar.F);
                jlaVar2.h3 = T;
                int paddingRight = zmaVar.h.getPaddingRight();
                jla jlaVar3 = zmaVar.h;
                int S = S(s0());
                jlaVar3.i3 = S;
                jlaVar.setPadding(paddingLeft, T, paddingRight, S);
                int paddingTop2 = paddingTop - zmaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    gl.K(zmaVar.h, new gka(zmaVar, paddingTop2, b));
                }
                zmaVar.w.setPadding(0, i, 0, i4);
                mma mmaVar = this.W;
                if (mmaVar != null && mmaVar.getParent() == zmaVar) {
                    k1(gl.M(56.0f) + i, mmaVar);
                }
                ala alaVar = this.a0;
                if (alaVar != null && alaVar.getParent() == zmaVar) {
                    k1(i, alaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void j(boolean z) {
        u69 u69Var = this.v0;
        if (u69Var == null || this.Z1 == z) {
            return;
        }
        this.Z1 = z;
        if (z || u69Var.getAnimatedDrawable().b0 >= 20) {
            u69Var.getAnimatedDrawable().K(this.Z1 ? 50 : 100);
        } else {
            u69Var.getAnimatedDrawable().K(0);
        }
        u69Var.getAnimatedDrawable().start();
    }

    public final void j1(int i, boolean z) {
        this.D0.a(i, z);
        kqa kqaVar = this.I;
        if (kqaVar != null) {
            kqaVar.Z(i, z);
        }
    }

    @Override // pg3
    public final void k(tg3 tg3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(tg3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        nhb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = tg3Var.getDialogId();
        lbb a = lbb.a((tb9) tg3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? gl.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    public final void l(int i) {
        int i2;
        zma P = P(this.s1);
        this.s = -1;
        if (P != null) {
            P.h.G0();
            this.t1 = i;
            P.n.setVisibility(0);
            boolean j0 = j0(this.s1);
            yma ymaVar = P.n;
            if (j0) {
                ymaVar.setAdapter(w1(this.s1));
            } else {
                ymaVar.setAdapter(this.L);
            }
            yma ymaVar2 = P.n;
            int paddingLeft = ymaVar2.getPaddingLeft();
            yma ymaVar3 = P.n;
            int T = T(P.F);
            ymaVar3.h3 = T;
            int paddingRight = P.n.getPaddingRight();
            yma ymaVar4 = P.n;
            int S = S(s0());
            ymaVar4.i3 = S;
            ymaVar2.setPadding(paddingLeft, T, paddingRight, S);
            P.r.x1(i);
            P.n.c0();
            int i3 = 0;
            while (true) {
                zma[] zmaVarArr = this.n0;
                if (i3 >= zmaVarArr.length) {
                    break;
                }
                zma zmaVar = zmaVarArr[i3];
                if (zmaVar != null && ((i2 = zmaVar.F) == 0 || j0(i2))) {
                    gl.W3(zmaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new ama(this, P, b));
            ofFloat.addListener(new xw0(this, j0(P.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(q53.f);
            ofFloat.setStartDelay(100L);
            ofFloat.setDuration(350L);
            ofFloat.start();
        }
    }

    public final boolean l0() {
        TLRPC.User X1;
        long j = this.m1;
        return j > 0 && (X1 = fg7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    public void l1(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            kqa kqaVar = this.I;
            if (kqaVar != null) {
                if (z) {
                    M1();
                    kqaVar.g0();
                } else {
                    kqaVar.M();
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
            this.R1.addListener(new c6a((byte) 2, this, z));
            this.R1.start();
            if (z) {
                M1();
            }
        }
    }

    @Override // pg3
    public final boolean m() {
        return false;
    }

    public final boolean m0() {
        e eVar;
        if (this.g1 == null || (eVar = this.y1) == null) {
            return false;
        }
        return ae2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
    }

    public final void n() {
        int i = this.d2;
        int i2 = this.p2;
        k1((gl.M(6.666f) + i) - w2, this.S0);
        int i3 = i + i2;
        k1(i3, this.L0);
        k1(i3, this.E0);
        k1(gl.M(52.0f) + i + i2, this.N0);
        k1(gl.M(4.0f) + i + i2, this.M0);
        k1(gl.M(48.0f) + i + i2, this.c0);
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
            zma[] zmaVarArr = this.n0;
            if (i >= zmaVarArr.length) {
                return false;
            }
            zma zmaVar = zmaVarArr[i];
            if (zmaVar != null) {
                jla jlaVar = zmaVar.h;
                if (jlaVar != null && jlaVar.e0()) {
                    return true;
                }
                yma ymaVar = zmaVarArr[i].n;
                if (ymaVar != null && ymaVar.e0()) {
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
        zma P;
        ena enaVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && j0(i) && W(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        tna[] tnaVarArr = this.w1;
        if (z && (P = P(0)) != null) {
            ArrayList arrayList = tnaVarArr[0].e;
            int K0 = P.x.K0();
            if (K0 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        enaVar = null;
                        break;
                    } else {
                        if (K0 <= ((ena) arrayList.get(i3)).b) {
                            enaVar = (ena) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
                if (enaVar == null) {
                    enaVar = (ena) m00.g(1, arrayList);
                }
                if (enaVar != null) {
                    i2 = enaVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    x81 x81Var = new x81(tnaVarArr[0].q, i2, bundle);
                    x81Var.N = new qu8(this, (byte) 12);
                    this.y1.presentFragment(x81Var);
                }
            }
        }
        i2 = 0;
        if (i != 9) {
        }
        x81 x81Var2 = new x81(tnaVarArr[0].q, i2, bundle);
        x81Var2.N = new qu8(this, (byte) 12);
        this.y1.presentFragment(x81Var2);
    }

    public final boolean o0() {
        bla blaVar = this.b0;
        if (blaVar != null && blaVar.g()) {
            return true;
        }
        fla flaVar = this.c0;
        return flaVar != null && flaVar.f;
    }

    public final void o1(int i) {
        int s1 = s1(getClosestTab());
        fla flaVar = this.c0;
        if (s1 != i) {
            if (flaVar != null) {
                flaVar.b.e(i, flaVar.d.i(i));
                return;
            }
            return;
        }
        flaVar.setReorderingAlbums(true);
        doa t1 = t1(i);
        zma P = P(t1.a);
        if (P == null) {
            return;
        }
        jla jlaVar = P.h;
        for (int i2 = 0; i2 < jlaVar.getChildCount(); i2++) {
            View childAt = jlaVar.getChildAt(i2);
            if (childAt instanceof ioa) {
                ((ioa) childAt).l(true, true);
            }
        }
        coa coaVar = t1.c;
        if (coaVar != null && !coaVar.y) {
            coaVar.y = true;
        }
        G1(true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i >= zmaVarArr.length) {
                return;
            }
            jla jlaVar = zmaVarArr[i].h;
            if (jlaVar != null) {
                jlaVar.getViewTreeObserver().addOnPreDrawListener(new hma(this, i, b));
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
        eoa eoaVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        tma tmaVar = this.G1;
        int height = tmaVar.e() != null ? tmaVar.e().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt == null || childAt.getVisibility() == 8) {
                eoaVar = this;
                i3 = i;
            } else if (childAt instanceof zma) {
                eoaVar = this;
                i3 = i;
                eoaVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                jla jlaVar = ((zma) childAt).h;
                jlaVar.setPadding(0, jlaVar.f3, 0, jlaVar.g3);
            } else {
                eoaVar = this;
                i3 = i;
                i4 = i2;
                eoaVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = eoaVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = eoaVar;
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
                    lj5 lj5Var = this.H1;
                    if (lj5Var != null) {
                        lj5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= gl.M(90.0f) + this.d2) {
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
                    zma[] zmaVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!b1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            zmaVarArr[0].setTranslationX(0.0f);
                            zmaVarArr[1].setTranslationX(this.k1 ? zmaVarArr[0].getMeasuredWidth() : -zmaVarArr[0].getMeasuredWidth());
                            g1(0.0f, zmaVarArr[1].F);
                            T0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= gl.a1(true, 0.3f) && Math.abs(x) > abs) {
                            b1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        zmaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            zmaVarArr[1].setTranslationX(zmaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            zmaVarArr[1].setTranslationX(x - zmaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / zmaVarArr[0].getMeasuredWidth();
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
                        g1(abs2, zmaVarArr[1].F);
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
            TLRPC.User X1 = fg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
            return X1 != null && X1.bot && X1.bot_can_edit;
        }
        if (s0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().O1().g(j);
    }

    public final boolean p0(int i) {
        return i == 7 ? this.G1.X() : (q0() || i == 0 || j0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p1(boolean z) {
        zma[] zmaVarArr;
        zma zmaVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            zmaVarArr = this.n0;
            if (i >= zmaVarArr.length) {
                zmaVar = null;
                break;
            }
            int i2 = zmaVarArr[i].F;
            if (i2 == 0 || j0(i2)) {
                break;
            } else {
                i++;
            }
        }
        zmaVar = zmaVarArr[i];
        if (zmaVar != null) {
            int i3 = zmaVar.F;
            this.s1 = i3;
            boolean j0 = j0(i3);
            int[] iArr = this.p1;
            int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], z);
            this.t1 = R;
            if (R != iArr[j0 ? 1 : 0]) {
                if (this.n1 && j0(this.s1)) {
                    return;
                }
                zmaVar.n.setVisibility(0);
                boolean j02 = j0(this.s1);
                yma ymaVar = zmaVar.n;
                if (j02) {
                    ymaVar.setAdapter(w1(this.s1));
                } else {
                    ymaVar.setAdapter(this.L);
                }
                yma ymaVar2 = zmaVar.n;
                ymaVar2.setPadding(ymaVar2.getPaddingLeft(), T(this.s1), zmaVar.n.getPaddingRight(), S(s0()));
                zmaVar.r.x1(R);
                zmaVar.n.c0();
                zmaVar.r.O = new zla(this, zmaVar, objArr == true ? 1 : 0);
                gl.W3(zmaVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    e1();
                    return;
                }
                for (zma zmaVar2 : zmaVarArr) {
                    if (zmaVar2.F == this.s1) {
                        zmaVar2.r.g1(this.s, this.w - zmaVar2.n.getPaddingTop());
                    }
                }
            }
        }
    }

    public boolean q() {
        return !(this instanceof rh5);
    }

    public boolean q0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void q1() {
        int i = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i >= zmaVarArr.length) {
                return;
            }
            int childCount = zmaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = zmaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof zx2) {
                    ImageReceiver photoImage = ((zx2) childAt).getPhotoImage();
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
                zma[] zmaVarArr = this.n0;
                float x = zmaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) zmaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new mia(this, b));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zmaVarArr[0], (Property<zma, Float>) property, 0.0f), ObjectAnimator.ofFloat(zmaVarArr[1], (Property<zma, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zmaVarArr[0], (Property<zma, Float>) property, 0.0f), ObjectAnimator.ofFloat(zmaVarArr[1], (Property<zma, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = zmaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zmaVarArr[0], (Property<zma, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(zmaVarArr[1], (Property<zma, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zmaVarArr[0], (Property<zma, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(zmaVarArr[1], (Property<zma, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(u2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (gl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(nr7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new ema(this, b));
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
        zma zmaVar;
        zma[] zmaVarArr = this.n0;
        if (zmaVarArr != null && (zmaVar = zmaVarArr[0]) != null) {
            boolean j0 = j0(zmaVar.F);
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
        doa u1 = u1(i);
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
                    tna[] tnaVarArr = this.w1;
                    if (i >= tnaVarArr.length) {
                        break;
                    }
                    if (tnaVarArr[i].b[1].size() == 0) {
                        tna tnaVar = tnaVarArr[i];
                        tnaVar.j[1] = this.g1.migrated_from_max_id;
                        tnaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        bma bmaVar = this.L0;
        if (bmaVar != null) {
            bmaVar.setInitialTabId(k0() ? 9 : 8);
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

    public void setForwardRestrictedHint(lj5 lj5Var) {
        this.H1 = lj5Var;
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
            zma[] zmaVarArr = this.n0;
            if (i5 >= zmaVarArr.length) {
                break;
            }
            zmaVarArr[i5].setTranslationY(this.O1);
            i5++;
        }
        bl3 bl3Var = this.S0;
        if (bl3Var == null) {
            xla xlaVar = this.U0;
            if (xlaVar != null) {
                xlaVar.setTranslationY(gl.M(48.0f) + i2);
            }
        } else if (bl3Var != null) {
            bl3Var.setTranslationY(this.O1);
        }
        this.R0 = i2;
        rl1 rl1Var = this.N0;
        rl1Var.setTranslationY((rl1Var.getTag() == null ? -gl.M(48.0f) : 0) + this.R0);
    }

    public void setPagesGlassEngine(k15 k15Var) {
        this.h2 = k15Var;
        bla blaVar = this.b0;
        if (blaVar != null) {
            blaVar.setGlassEngine(k15Var);
        }
        for (zma zmaVar : this.n0) {
            if (zmaVar != null) {
                zmaVar.h.setCaptureSectionsDecoratorAllowed(true);
                k15Var.b(zmaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.b2 != i) {
            this.b2 = i;
            zma[] zmaVarArr = this.n0;
            if (zmaVarArr != null) {
                for (zma zmaVar : zmaVarArr) {
                    if (zmaVar != null) {
                        jla jlaVar = zmaVar.h;
                        int paddingLeft = jlaVar.getPaddingLeft();
                        jla jlaVar2 = zmaVar.h;
                        int i2 = jlaVar2.f3;
                        int paddingRight = jlaVar2.getPaddingRight();
                        jla jlaVar3 = zmaVar.h;
                        int S = S(s0());
                        jlaVar3.i3 = S;
                        jlaVar.setPadding(paddingLeft, i2, paddingRight, S);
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
            zma[] zmaVarArr = this.n0;
            if (i >= zmaVarArr.length) {
                return;
            }
            D1(zmaVarArr[i], true);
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
            zma[] zmaVarArr = this.n0;
            if (i2 >= zmaVarArr.length) {
                break;
            }
            float f = (-(getMeasuredHeight() - Math.max(i, gl.M(zmaVarArr[i2].F == 8 ? 280.0f : 120.0f)))) / 2.0f;
            zmaVarArr[i2].w.setTranslationY(f);
            zmaVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        ala alaVar = this.a0;
        if (alaVar != null) {
            alaVar.setVisibleHeight(i);
        }
        bla blaVar = this.b0;
        if (blaVar != null) {
            blaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        zma zmaVar;
        zma[] zmaVarArr = this.n0;
        if (zmaVarArr != null && (zmaVar = zmaVarArr[0]) != null && (!this.n1 || !j0(zmaVar.F))) {
            boolean j0 = j0(zmaVarArr[0].F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final doa t1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.m2;
        doa doaVar = (doa) hashMap.get(valueOf);
        if (doaVar != null) {
            return doaVar;
        }
        doa doaVar2 = new doa(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), doaVar2);
        this.n2.put(Integer.valueOf(doaVar2.a), Integer.valueOf(i));
        return doaVar2;
    }

    public final boolean u0() {
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || t0(getClosestTab())) && this.F1)) {
            return false;
        }
        bla blaVar = this.b0;
        if (blaVar != null && blaVar.g()) {
            return false;
        }
        fla flaVar = this.c0;
        return ((flaVar != null && flaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final doa u1(int i) {
        Integer num = (Integer) this.n2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (doa) this.m2.get(num);
    }

    @Override // vsb
    public final void updateColors() {
        try {
            this.J1.a(c0(ctb.d6));
            qd0 qd0Var = this.G0;
            if (qd0Var != null) {
                qd0Var.a(c0(ctb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(ctb.y8));
            }
            B1();
            invalidate();
            for (zma zmaVar : this.n0) {
                if (zmaVar != null && zmaVar.M) {
                    zmaVar.invalidate();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void v(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        ala alaVar;
        mma mmaVar;
        bla blaVar;
        zma[] zmaVarArr = this.n0;
        int length = zmaVarArr.length;
        for (int i = 0; i < length; i++) {
            zma zmaVar = zmaVarArr[i];
            if (zmaVar != null && zmaVar.getVisibility() == 0) {
                if (zmaVar.P != null) {
                    RectF rectF2 = this.j2;
                    if (aoc.c(zmaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        zmaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (zmaVar.F == 14 && (blaVar = this.b0) != null && blaVar.getParent() == zmaVar) {
                    for (View view : blaVar.h.getViewPages()) {
                        if ((view instanceof sy8) && view.getVisibility() == 0) {
                            va vaVar = ((sy8) view).f;
                            fl0.a(vaVar, canvas, rectF, vaVar, viewGroup);
                        }
                    }
                } else {
                    tb9 currentListView = (zmaVar.F == 12 && (mmaVar = this.W) != null && mmaVar.getParent() == zmaVar) ? mmaVar.a.A0 : (zmaVar.F == 13 && (alaVar = this.a0) != null && alaVar.getParent() == zmaVar) ? alaVar.getCurrentListView() : zmaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        fl0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final void v0(int i, int i2, int i3, boolean z) {
        tna[] tnaVarArr = this.w1;
        tnaVarArr[i].a.clear();
        tnaVarArr[i].b[0].clear();
        tnaVarArr[i].b[1].clear();
        tna tnaVar = tnaVarArr[i];
        tnaVar.j[0] = i2;
        tnaVar.i[0] = false;
        tnaVar.l = false;
        tnaVar.m = i3;
        tnaVar.n = (tnaVar.e() - i3) - 1;
        tna tnaVar2 = tnaVarArr[i];
        if (tnaVar2.n < 0) {
            tnaVar2.n = 0;
        }
        tnaVar2.k = i2;
        tnaVar2.o = true;
        tnaVar2.g = false;
        tnaVar2.p++;
        zma P = P(i);
        if (P != null && P.h.getAdapter() != null) {
            P.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i4 >= zmaVarArr.length) {
                return;
            }
            zma zmaVar = zmaVarArr[i4];
            if (zmaVar.F == i) {
                zmaVar.x.g1(Math.min(tnaVarArr[i].e() - 1, tnaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final boa v1(int i) {
        doa u1;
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

    public final /* synthetic */ void w0(String str) {
        getStoriesController().q(this.m1, str, new xka(this, (byte) 0));
    }

    public final boa w1(int i) {
        doa u1;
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
        eoa eoaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        zma P = P(0);
        if (P != null && P.getMeasuredHeight() > 0 && P.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(P.getMeasuredWidth(), P.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                ae4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                P.h.draw(new Canvas(bitmap2));
                View view = new View(P.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                P.addView(view);
                eoaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new o12(eoaVar, view, P, bitmap2, (byte) 5)).start();
                P.h.setAlpha(0.0f);
                P.h.animate().alpha(1.0f).setUpdateListener(new mia(P, (byte) 2)).setDuration(200L).start();
                wna wnaVar = eoaVar.x1;
                int[] iArr = wnaVar.c;
                arrayList = wnaVar.n[0].a;
                tna[] tnaVarArr = eoaVar.w1;
                tna tnaVar = tnaVarArr[0];
                int[] iArr2 = tnaVar.f;
                iArr2[1] = 0;
                b = tnaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                tnaVar.h = false;
                long j = eoaVar.m1;
                eoaVar.v0(0, !bh3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                eoaVar.G0(false);
                eoaVar.G1.V();
                boolean B = bh3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    a87 a87Var = (a87) arrayList.get(i);
                    tna tnaVar2 = tnaVarArr[0];
                    byte b2 = tnaVar2.q;
                    if (b2 == 0) {
                        tnaVar2.a(a87Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (a87.R3(a87Var.k)) {
                            tnaVarArr[0].a(a87Var, 0, false, B);
                        }
                    } else if (!a87.R3(a87Var.k)) {
                        tnaVarArr[0].a(a87Var, 0, false, B);
                    }
                }
            }
        }
        eoaVar = this;
        wna wnaVar2 = eoaVar.x1;
        int[] iArr3 = wnaVar2.c;
        arrayList = wnaVar2.n[0].a;
        tna[] tnaVarArr2 = eoaVar.w1;
        tna tnaVar3 = tnaVarArr2[0];
        int[] iArr22 = tnaVar3.f;
        iArr22[1] = 0;
        b = tnaVar3.q;
        if (b != 0) {
        }
        tnaVar3.h = false;
        long j2 = eoaVar.m1;
        eoaVar.v0(0, !bh3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        eoaVar.G0(false);
        eoaVar.G1.V();
        boolean B2 = bh3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final void x0(TL_stories.StoryItem storyItem, xab xabVar) {
        getStoriesController().b(xabVar.a, this.m1, storyItem);
        gl.e3(new bca((Object) this, (Object) xabVar, (byte) 9), 100L);
    }

    public final int x1(bc9 bc9Var) {
        if (bc9Var == this.f0) {
            return 8;
        }
        if (bc9Var == this.h0) {
            return 9;
        }
        for (doa doaVar : this.m2.values()) {
            if (doaVar.c == bc9Var) {
                return doaVar.a;
            }
        }
        return -1;
    }

    public final void y() {
        bma bmaVar = this.L0;
        if (bmaVar.d(bmaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = bmaVar.getFirstTabId();
        bmaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        z1(false);
    }

    public final /* synthetic */ void y0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new yv9(this, storyItem, (byte) 7));
    }

    public final int y1(bc9 bc9Var) {
        if (bc9Var == this.g0) {
            return 8;
        }
        if (bc9Var == this.i0) {
            return 9;
        }
        for (doa doaVar : this.m2.values()) {
            if (doaVar.d == bc9Var) {
                return doaVar.a;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, jla] */
    public final void z(zma zmaVar, tb9 tb9Var, b86 b86Var) {
        boolean z;
        int i;
        int i2;
        yc9 L;
        boolean z2;
        a87 a87Var;
        ?? r4;
        wab wabVar;
        if (this.r1 || this.N1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (tb9Var.getFastScroll() == null || !tb9Var.getFastScroll().n || currentTimeMillis - zmaVar.a >= 300) {
            zmaVar.a = currentTimeMillis;
            if ((this.Y0 && this.X0 && zmaVar.F != 11) || zmaVar.F == 7) {
                return;
            }
            int K0 = b86Var.K0();
            int abs = K0 == -1 ? 0 : Math.abs(b86Var.M0() - K0) + 1;
            int b = tb9Var.getAdapter() == null ? 0 : tb9Var.getAdapter().b();
            int i3 = zmaVar.F;
            int[] iArr = this.p1;
            byte b2 = 6;
            tna[] tnaVarArr = this.w1;
            if (i3 == 0 || i3 == 1 || i3 == 2 || i3 == 4) {
                b = tnaVarArr[i3].d() + tnaVarArr[i3].a.size();
                tna tnaVar = tnaVarArr[i3];
                z = false;
                if (tnaVar.h && tnaVar.e.size() > 2 && zmaVar.F == 0 && tnaVarArr[i3].a.size() != 0) {
                    float f = i3 == 0 ? iArr[0] : 1;
                    int measuredHeight = (int) ((tb9Var.getMeasuredHeight() / (tb9Var.getMeasuredWidth() / f)) * f * 1.5f);
                    if (measuredHeight < 100) {
                        measuredHeight = 100;
                    }
                    if (measuredHeight < ((ena) tnaVarArr[i3].e.get(1)).b) {
                        measuredHeight = ((ena) tnaVarArr[i3].e.get(1)).b;
                    }
                    if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < tnaVarArr[i3].m && tnaVarArr[0].m - i > measuredHeight)) {
                        q79 q79Var = new q79(this, i3, tb9Var, b2);
                        this.N1 = q79Var;
                        gl.d3(q79Var);
                        return;
                    }
                }
            } else {
                z = false;
            }
            int i4 = zmaVar.F;
            if (i4 != 7) {
                boolean j0 = j0(i4);
                int i5 = zmaVar.F;
                if (j0) {
                    boa v1 = v1(i5);
                    if (v1 == null || (wabVar = v1.s) == null || K0 + abs <= wabVar.i() - iArr[1]) {
                        return;
                    }
                    v1.P();
                    return;
                }
                if (i5 == 6) {
                    if (abs > 0) {
                        sma smaVar = this.S;
                        boolean z3 = smaVar.h;
                        ArrayList arrayList = smaVar.d;
                        if (z3 || smaVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                            return;
                        }
                        smaVar.E(((TLRPC.Chat) m00.g(1, arrayList)).id);
                        return;
                    }
                    return;
                }
                e eVar = this.y1;
                if (i5 == 11) {
                    ?? r2 = z;
                    int i6 = -1;
                    while (true) {
                        int childCount = zmaVar.h.getChildCount();
                        r4 = zmaVar.h;
                        if (r2 >= childCount) {
                            break;
                        }
                        View childAt = r4.getChildAt(r2);
                        zmaVar.h.getClass();
                        i6 = Math.max(RecyclerView.S(childAt), i6);
                        r2++;
                    }
                    bc9 adapter = r4.getAdapter();
                    qna qnaVar = this.V;
                    int i7 = i6 + 1;
                    if (adapter != qnaVar) {
                        if (i7 >= eVar.getMessagesController().F1().i.size()) {
                            eVar.getMessagesController().F1().g(z);
                            return;
                        }
                        return;
                    } else {
                        if (i7 < qnaVar.h.size() + qnaVar.e.size() || qnaVar.s || qnaVar.r) {
                            return;
                        }
                        qnaVar.r = true;
                        qnaVar.F();
                        return;
                    }
                }
                int i8 = 10;
                if (i5 == 10 || i5 == 12 || i5 == 13 || i5 == 14) {
                    return;
                }
                if (i5 == 0) {
                    i8 = 3;
                } else if (i5 != 5) {
                    i8 = 6;
                }
                int i9 = i5 == 15 ? 8 : i5;
                if (abs + K0 > b - i8 || tnaVarArr[i9].o) {
                    tna tnaVar2 = tnaVarArr[i9];
                    if (!tnaVar2.g) {
                        if (i5 == 0) {
                            byte b3 = tnaVarArr[0].q;
                            i2 = b3 == 1 ? 6 : b3 == 2 ? 7 : 0;
                        } else {
                            int i10 = 2;
                            if (i5 == 1) {
                                i2 = 1;
                            } else {
                                if (i5 != 2) {
                                    i10 = 4;
                                    if (i5 != 4) {
                                        i2 = i5 == 5 ? 5 : i5 == 15 ? 8 : 3;
                                    }
                                }
                                i2 = i10;
                            }
                        }
                        boolean[] zArr = tnaVar2.i;
                        if (!zArr[0]) {
                            tnaVar2.g = true;
                            eVar.getMediaDataController().Q0(this.m1, 50, tnaVarArr[i9].j[0], 0, i2, this.G, 1, eVar.getClassGuid(), tnaVarArr[i9].p, null, null);
                        } else if (this.f1 != 0 && !zArr[1]) {
                            tnaVar2.g = true;
                            eVar.getMediaDataController().Q0(this.f1, 50, tnaVarArr[i9].j[1], 0, i2, this.G, 1, eVar.getClassGuid(), tnaVarArr[i9].p, null, null);
                        }
                    }
                }
                int i11 = tnaVarArr[i9].m;
                if (i9 == 0) {
                    i11 = this.K.L(0);
                }
                if (K0 - i11 < i8 + 1) {
                    tna tnaVar3 = tnaVarArr[i9];
                    if (!tnaVar3.g && !tnaVar3.l && !tnaVar3.o) {
                        H0(zmaVar.F);
                    }
                }
                zma zmaVar2 = this.n0[0];
                if (zmaVar2.h == tb9Var) {
                    int i12 = zmaVar2.F;
                    if ((i12 != 0 && i12 != 5) || K0 == -1 || (L = tb9Var.L(K0)) == null) {
                        return;
                    }
                    int i13 = L.f;
                    if (i13 == 0 || i13 == 12) {
                        View view = L.a;
                        boolean z4 = view instanceof joa;
                        rl1 rl1Var = this.N0;
                        if (!z4) {
                            if (view instanceof zx2) {
                                rl1Var.h0(((zx2) view).getDate(), false, true);
                                return;
                            }
                            return;
                        }
                        joa joaVar = (joa) view;
                        if (joaVar.e <= 0) {
                            a87Var = null;
                            z2 = false;
                        } else {
                            z2 = false;
                            a87Var = joaVar.b[0];
                        }
                        if (a87Var != null) {
                            rl1Var.h0(a87Var.k.date, z2, true);
                        }
                    }
                }
            }
        }
    }

    public final void z0(HashSet hashSet, TL_stories.StoryItem storyItem, ix5 ix5Var, xab xabVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(xabVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(xabVar.a, j, storyItem);
            a0 = ve6.a0(null, null, 2131744380, xabVar.b);
        } else {
            dbb storiesController = getStoriesController();
            int i = xabVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = ve6.a0(null, null, 2131744140, xabVar.b);
        }
        p31.b0(this.y1).Q(R.raw.contact_check, 36, gl.T2(a0)).j();
        ix5Var.v();
    }

    public final void z1(boolean z) {
        zma[] zmaVarArr;
        zma[] zmaVarArr2;
        r7 r7Var;
        qc9 qc9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        qc9 qc9Var2;
        int i;
        int i2;
        int i3;
        boolean z5;
        qc9 qc9Var3;
        int i4;
        int i5;
        boolean z6;
        qc9 qc9Var4;
        bla blaVar = this.b0;
        if (blaVar != null) {
            blaVar.i();
        }
        int i6 = 0;
        while (true) {
            zmaVarArr = this.n0;
            if (i6 >= zmaVarArr.length) {
                break;
            }
            zmaVarArr[i6].h.G0();
            i6++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zmaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = gl.M(I0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        bc9 adapter = zmaVarArr[z ? 1 : 0].h.getAdapter();
        bc9 bc9Var = this.f0;
        ox5 ox5Var = this.e0;
        if (adapter == bc9Var) {
            ox5Var.h(null);
        }
        boolean z7 = this.Y0;
        kqa kqaVar = this.I;
        tma tmaVar = this.G1;
        a aVar = this.H;
        nna nnaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i7 = 100;
        if (z7 && this.X0) {
            zma zmaVar = zmaVarArr[z ? 1 : 0];
            if (zmaVar.f == null) {
                zmaVar.f = new qc9();
            }
            zma zmaVar2 = zmaVarArr[z ? 1 : 0];
            qc9 qc9Var5 = zmaVar2.f;
            qna qnaVar = this.V;
            xma xmaVar = this.m0;
            bna bnaVar = this.k0;
            bna bnaVar2 = this.l0;
            bna bnaVar3 = this.j0;
            if (z) {
                int i8 = zmaVar2.F;
                if (i8 != 0) {
                    qc9Var4 = qc9Var5;
                    if (i8 != 2 && i8 != 5 && i8 != 6 && (i8 != 7 || tmaVar.X())) {
                        String obj = r7Var2 != null ? r7Var2.getSearchField().getText().toString() : "";
                        int i9 = zmaVarArr[z ? 1 : 0].F;
                        if (i9 == 1) {
                            if (bnaVar3 != null) {
                                bnaVar3.G(obj, false);
                                if (adapter != bnaVar3) {
                                    d1(adapter);
                                    zmaVarArr[z ? 1 : 0].h.setAdapter(bnaVar3);
                                }
                            }
                        } else if (i9 == 3) {
                            if (bnaVar2 != null) {
                                bnaVar2.G(obj, false);
                                if (adapter != bnaVar2) {
                                    d1(adapter);
                                    zmaVarArr[z ? 1 : 0].h.setAdapter(bnaVar2);
                                }
                            }
                        } else if (i9 == 4) {
                            if (bnaVar != null) {
                                bnaVar.G(obj, false);
                                if (adapter != bnaVar) {
                                    d1(adapter);
                                    zmaVarArr[z ? 1 : 0].h.setAdapter(bnaVar);
                                }
                            }
                        } else if (i9 == 7) {
                            if (xmaVar != null) {
                                xmaVar.F(obj, false);
                                if (adapter != xmaVar) {
                                    d1(adapter);
                                    zmaVarArr[z ? 1 : 0].h.setAdapter(xmaVar);
                                }
                            }
                        } else if (i9 == 11) {
                            if (qnaVar != null) {
                                qnaVar.E(this.Z0, obj);
                                if (adapter != qnaVar) {
                                    d1(adapter);
                                    zmaVarArr[z ? 1 : 0].h.setAdapter(qnaVar);
                                }
                            }
                        } else if (i9 == 15 && nnaVar != null && adapter != nnaVar) {
                            d1(adapter);
                            jla jlaVar = zmaVarArr[z ? 1 : 0].h;
                            nnaVar.r = jlaVar;
                            jlaVar.setAdapter(nnaVar);
                        }
                    }
                }
                this.Y0 = false;
                yla ylaVar = this.M0;
                if (ylaVar != null) {
                    ylaVar.g(false);
                }
                this.X0 = false;
                z1(true);
                return;
            }
            qc9Var4 = qc9Var5;
            if (zmaVar2.h != null) {
                int i10 = zmaVar2.F;
                if (i10 == 1) {
                    if (adapter != bnaVar3) {
                        d1(adapter);
                        zmaVarArr[z ? 1 : 0].h.setAdapter(bnaVar3);
                    }
                    bnaVar3.f();
                } else if (i10 == 3) {
                    if (adapter != bnaVar2) {
                        d1(adapter);
                        zmaVarArr[z ? 1 : 0].h.setAdapter(bnaVar2);
                    }
                    bnaVar2.f();
                } else if (i10 == 4) {
                    if (adapter != bnaVar) {
                        d1(adapter);
                        zmaVarArr[z ? 1 : 0].h.setAdapter(bnaVar);
                    }
                    bnaVar.f();
                } else if (i10 == 7) {
                    if (adapter != xmaVar) {
                        d1(adapter);
                        zmaVarArr[z ? 1 : 0].h.setAdapter(xmaVar);
                    }
                    xmaVar.f();
                } else if (i10 == 11) {
                    if (adapter != qnaVar) {
                        d1(adapter);
                        zmaVarArr[z ? 1 : 0].h.setAdapter(qnaVar);
                    }
                    qnaVar.f();
                }
            }
            zmaVarArr2 = zmaVarArr;
            r7Var = r7Var2;
            qc9Var3 = qc9Var4;
            i = 4;
            z4 = false;
            z5 = false;
            i3 = 8;
        } else {
            zma zmaVar3 = zmaVarArr[z ? 1 : 0];
            if (zmaVar3.e == null) {
                zmaVar3.e = new qc9();
            }
            zma zmaVar4 = zmaVarArr[z ? 1 : 0];
            qc9 qc9Var6 = zmaVar4.e;
            zmaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i11 = zmaVarArr[z ? 1 : 0].F;
            if (i11 == 8 || t0(i11)) {
                layoutParams.topMargin = gl.M(I0());
            }
            jla jlaVar2 = zmaVarArr[z ? 1 : 0].h;
            int paddingLeft = jlaVar2.getPaddingLeft();
            zma zmaVar5 = zmaVarArr[z ? 1 : 0];
            zmaVarArr2 = zmaVarArr;
            jla jlaVar3 = zmaVar5.h;
            int T = T(zmaVar5.F);
            jlaVar3.h3 = T;
            int paddingRight = zmaVarArr2[z ? 1 : 0].h.getPaddingRight();
            jla jlaVar4 = zmaVarArr2[z ? 1 : 0].h;
            int S = S(s0());
            jlaVar4.i3 = S;
            jlaVar2.setPadding(paddingLeft, T, paddingRight, S);
            int i12 = zmaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            bc9 bc9Var2 = this.N;
            sma smaVar = this.S;
            pna pnaVar = this.U;
            View view = this.a0;
            mma mmaVar = this.W;
            r7Var = r7Var2;
            tna[] tnaVarArr = this.w1;
            if (i12 == 0) {
                bc9 bc9Var3 = this.K;
                if (adapter != bc9Var3) {
                    d1(adapter);
                    zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var3);
                }
                int i13 = -gl.M(1.0f);
                layoutParams.rightMargin = i13;
                layoutParams.leftMargin = i13;
                tna tnaVar = tnaVarArr[0];
                boolean z8 = tnaVar.h && !tnaVar.e.isEmpty();
                i7 = iArr[0];
                zmaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                qc9Var = tnaVarArr[0].x;
                z4 = z8;
                z2 = false;
            } else {
                if (i12 == 1) {
                    tna tnaVar2 = tnaVarArr[1];
                    z3 = tnaVar2.h && !tnaVar2.e.isEmpty();
                    if (adapter != bc9Var2) {
                        d1(adapter);
                        zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var2);
                    }
                } else if (i12 == 2) {
                    tna tnaVar3 = tnaVarArr[2];
                    z3 = tnaVar3.h && !tnaVar3.e.isEmpty();
                    bc9 bc9Var4 = this.O;
                    if (adapter != bc9Var4) {
                        d1(adapter);
                        zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var4);
                    }
                } else {
                    if (i12 == 3) {
                        bc9 bc9Var5 = this.M;
                        if (adapter != bc9Var5) {
                            d1(adapter);
                            zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var5);
                        }
                    } else if (i12 == 4) {
                        tna tnaVar4 = tnaVarArr[4];
                        z3 = tnaVar4.h && !tnaVar4.e.isEmpty();
                        bc9 bc9Var6 = this.P;
                        if (adapter != bc9Var6) {
                            d1(adapter);
                            zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var6);
                        }
                    } else {
                        if (i12 == 5) {
                            bc9 bc9Var7 = this.R;
                            if (adapter != bc9Var7) {
                                d1(adapter);
                                zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var7);
                            }
                        } else if (i12 == 15) {
                            if (adapter != nnaVar) {
                                d1(adapter);
                                jla jlaVar5 = zmaVarArr2[z ? 1 : 0].h;
                                nnaVar.r = jlaVar5;
                                jlaVar5.setAdapter(nnaVar);
                            }
                        } else if (i12 == 6) {
                            if (adapter != smaVar) {
                                d1(adapter);
                                zmaVarArr2[z ? 1 : 0].h.setAdapter(smaVar);
                            }
                        } else if (i12 == 7) {
                            bc9 bc9Var8 = this.d0;
                            if (adapter != bc9Var8) {
                                d1(adapter);
                                zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var8);
                            }
                        } else if (j0(i12)) {
                            bc9 v1 = v1(zmaVarArr2[z ? 1 : 0].F);
                            if (adapter != v1) {
                                d1(adapter);
                                zmaVarArr2[z ? 1 : 0].h.setAdapter(v1);
                                zmaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            zma zmaVar6 = zmaVarArr2[z ? 1 : 0];
                            if (zmaVar6.F != 9) {
                                ox5Var.h(zmaVar6.h);
                            }
                            i7 = iArr[1];
                        } else {
                            int i14 = zmaVarArr2[z ? 1 : 0].F;
                            if (i14 == 10) {
                                bc9 bc9Var9 = this.T;
                                if (adapter != bc9Var9) {
                                    d1(adapter);
                                    zmaVarArr2[z ? 1 : 0].h.setAdapter(bc9Var9);
                                }
                            } else if (i14 == 11) {
                                if (adapter != pnaVar) {
                                    d1(adapter);
                                    zmaVarArr2[z ? 1 : 0].h.setAdapter(pnaVar);
                                    ox5 ox5Var2 = pnaVar.w;
                                    jla jlaVar6 = zmaVarArr2[z ? 1 : 0].h;
                                    pnaVar.s = jlaVar6;
                                    ox5Var2.h(jlaVar6);
                                }
                                qc9Var = pnaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i14 == 12) {
                                if (adapter != null) {
                                    d1(adapter);
                                    zmaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (mmaVar.getParent() != zmaVarArr2[z ? 1 : 0]) {
                                    gl.C2(mmaVar);
                                    zmaVarArr2[z ? 1 : 0].addView(mmaVar, uxe.d(-1, -1.0f, nr7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    k1(gl.M(56.0f) + this.d2, mmaVar);
                                }
                            } else if (i14 == 13) {
                                if (adapter != null) {
                                    d1(adapter);
                                    zmaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != zmaVarArr2[z ? 1 : 0]) {
                                    gl.C2(view);
                                    zmaVarArr2[z ? 1 : 0].addView(view);
                                    k1(this.d2, view);
                                }
                            } else if (i14 == 14) {
                                if (adapter != null) {
                                    d1(adapter);
                                    zmaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (blaVar != null && blaVar.getParent() != zmaVarArr2[z ? 1 : 0]) {
                                    gl.C2(blaVar);
                                    zmaVarArr2[z ? 1 : 0].addView(blaVar);
                                    zmaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        qc9Var = qc9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    qc9Var = qc9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                qc9Var = qc9Var6;
                z2 = true;
            }
            I1(zmaVarArr2[z ? 1 : 0]);
            if (z2) {
                zmaVarArr2[z ? 1 : 0].h.setSections(false);
                qc9Var2 = qc9Var;
            } else {
                jla jlaVar7 = zmaVarArr2[z ? 1 : 0].h;
                jlaVar7.getClass();
                qc9Var2 = qc9Var;
                aub.l(jlaVar7, 20, ctb.i6, jlaVar7.o2);
                jlaVar7.U2 = false;
                jlaVar7.I2 = null;
                jlaVar7.J2 = null;
                jlaVar7.M2 = 0.0f;
                jlaVar7.N2 = null;
                jlaVar7.O2 = null;
                jlaVar7.K2 = null;
                fb9 fb9Var = jlaVar7.H2;
                if (fb9Var != null) {
                    jlaVar7.t0(fb9Var);
                    jlaVar7.H2 = null;
                }
                kk0 kk0Var = jlaVar7.S2;
                if (kk0Var != null) {
                    jlaVar7.t0(kk0Var);
                    jlaVar7.S2 = null;
                }
            }
            H1(zmaVarArr2[z ? 1 : 0]);
            zma zmaVar7 = zmaVarArr2[z ? 1 : 0];
            int i15 = zmaVar7.F;
            jla jlaVar8 = zmaVar7.h;
            if (i15 == 11) {
                jlaVar8.setItemAnimator(zmaVar7.d);
            } else {
                jlaVar8.setItemAnimator(null);
                if (pnaVar != null && zmaVarArr2[z ? 1 : 0].h == pnaVar.s) {
                    ox5 ox5Var3 = pnaVar.w;
                    pnaVar.s = null;
                    ox5Var3.h(null);
                }
            }
            if (mmaVar != null && zmaVarArr2[z ? 1 : 0].F != 12 && mmaVar.getParent() == zmaVarArr2[z ? 1 : 0]) {
                mmaVar.a.onRemoveFromParent();
                zmaVarArr2[z ? 1 : 0].removeView(mmaVar);
            }
            if (view != null && zmaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                zma zmaVar8 = zmaVarArr2[z ? 1 : 0];
                if (parent == zmaVar8) {
                    zmaVar8.removeView(view);
                }
            }
            if (blaVar != null && zmaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = blaVar.getParent();
                zma zmaVar9 = zmaVarArr2[z ? 1 : 0];
                if (parent2 == zmaVar9) {
                    zmaVar9.removeView(blaVar);
                }
            }
            int i16 = zmaVarArr2[z ? 1 : 0].F;
            if (i16 == 0 || i16 == 11 || j0(i16) || (i4 = zmaVarArr2[z ? 1 : 0].F) == 2 || i4 == 5 || i4 == 6 || ((i4 == 7 && !tmaVar.X()) || (i5 = zmaVarArr2[z ? 1 : 0].F) == 10 || i5 == 13 || i5 == 14)) {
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
                    if (!(kqaVar != null ? kqaVar.N : aVar.o0)) {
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
            int i17 = zmaVarArr2[z ? 1 : 0].F;
            if (i17 == 6) {
                if (!smaVar.e && !smaVar.h && smaVar.d.isEmpty()) {
                    smaVar.E(0L);
                }
            } else if (i17 != 7) {
                if (j0(i17)) {
                    boa v12 = v1(zmaVarArr2[z ? 1 : 0].F);
                    if (v12 != null) {
                        wab wabVar = v12.s;
                        v12.P();
                        zmaVarArr2[z ? 1 : 0].w.e(wabVar != null && (wabVar.k() || (d0() && wabVar.g() > 0)), z);
                        z4 = (wabVar == null || wabVar.g() <= 0 || q0()) ? false : true;
                    }
                } else {
                    int i18 = zmaVarArr2[z ? 1 : 0].F;
                    if (i18 != 10 && i18 != 11 && i18 != 12 && i18 != 13 && i18 != 14) {
                        if (i18 == 15) {
                            i18 = 8;
                        }
                        tna tnaVar5 = tnaVarArr[i18];
                        if (!tnaVar5.g && !tnaVar5.i[0] && tnaVar5.a.isEmpty()) {
                            tnaVarArr[i18].g = true;
                            bc9Var2.f();
                            if (i18 == 0) {
                                byte b = tnaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), tnaVarArr[i2].p, null, null);
                            }
                            i2 = i18;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), tnaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i19 = zmaVarArr2[z ? 1 : 0].F;
            if (i19 == 8 || t0(i19)) {
                zma zmaVar10 = zmaVarArr2[z ? 1 : 0];
                vla vlaVar = zmaVar10.w;
                boolean t0 = t0(zmaVar10.F);
                int s1 = s1(zmaVarArr2[z ? 1 : 0].F);
                ne0 ne0Var = vlaVar.b;
                o51 o51Var = vlaVar.f;
                ne0Var.setVisibility((t0 || r0() || l0()) ? 8 : 0);
                if (t0) {
                    o51Var.setVisibility(0);
                    o51Var.h(ve6.M0(2131744454, null), false);
                    i3 = 8;
                } else if (r0()) {
                    i3 = 8;
                    o51Var.setVisibility(8);
                } else {
                    i3 = 8;
                    vlaVar.setStickerType(11);
                    o51Var.setVisibility(!q0() ? 0 : 8);
                    o51Var.h(f(), false);
                }
                rua ruaVar = vlaVar.d;
                if (t0) {
                    ruaVar.setText(ve6.M0(2131744432, null));
                    vlaVar.e.setText(ve6.M0(2131744433, null));
                } else {
                    ruaVar.setText(ve6.M0(!q0() ? s0() ? 2131747899 : 2131747870 : 2131747927, null));
                    vlaVar.e.setText(s0() ? ve6.M0(2131747871, null) : "");
                }
                o51Var.setOnClickListener(new cy8(this, t0, s1, (byte) 1));
            } else {
                zma zmaVar11 = zmaVarArr2[z ? 1 : 0];
                if (zmaVar11.F == 9) {
                    if (r0()) {
                        zmaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        zmaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        zmaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        zmaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        zmaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        zmaVarArr2[z ? 1 : 0].w.f.h(f(), false);
                    }
                    zmaVarArr2[z ? 1 : 0].w.d.setText(ve6.M0(2131747969, null));
                    zmaVarArr2[z ? 1 : 0].w.e.setText(s0() ? ve6.M0(2131747970, null) : "");
                    zmaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new cka(this, (byte) 3));
                    i3 = 8;
                } else {
                    zmaVar11.w.b.setVisibility(0);
                    zmaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    zmaVarArr2[z ? 1 : 0].w.d.setText(ve6.M0(2131747890, null));
                    zmaVarArr2[z ? 1 : 0].w.e.setText(ve6.M0(2131745527, null));
                    i3 = 8;
                    zmaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z5 = false;
            zmaVarArr2[z ? 1 : 0].h.setVisibility(0);
            qc9Var3 = qc9Var2;
        }
        int i20 = i7;
        zma zmaVar12 = zmaVarArr2[z ? 1 : 0];
        zmaVar12.b = z4;
        D1(zmaVar12, z5);
        zmaVarArr2[z ? 1 : 0].x.x1(i20);
        zmaVarArr2[z ? 1 : 0].h.c0();
        if (qc9Var3 != null) {
            zmaVarArr2[z ? 1 : 0].h.setRecycledViewPool(qc9Var3);
            zmaVarArr2[z ? 1 : 0].n.setRecycledViewPool(qc9Var3);
        }
        if (this.A0 == 2) {
            if (kqaVar != null ? kqaVar.N : aVar.o0) {
                this.C0 = true;
                if (kqaVar != null) {
                    kqaVar.x(true);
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

    @Override // pg3
    public final void o(tg3 tg3Var) {
    }

    @Override // pg3
    public final void r() {
    }

    @Override // pg3
    public final void u(tg3 tg3Var) {
    }

    @Override // pg3
    public final void w(tg3 tg3Var) {
    }
}
