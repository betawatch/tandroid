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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class foa extends FrameLayout implements xsb, kr7, pg3, ob9 {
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
    public final rm4 E;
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
    public kj5 H1;
    public final lqa I;
    public final ArrayList I0;
    public final atb I1;
    public final sqa J;
    public final ArrayList J0;
    public final d25 J1;
    public final lma K;
    public final ArrayList K0;
    public final sda K1;
    public final zna L;
    public final bma L0;
    public boolean L1;
    public final tna M;
    public final yla M0;
    public final on M1;
    public final sna N;
    public final rl1 N0;
    public z39 N1;
    public final sna O;
    public AnimatorSet O0;
    public int O1;
    public final sna P;
    public final fka P0;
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
    public final qna U;
    public final xla U0;
    public boolean U1;
    public final rna V;
    public final int V0;
    public int V1;
    public final mma W;
    public final Paint W0;
    public final ima W1;
    public boolean X0;
    public xab X1;
    public boolean Y0;
    public float Y1;
    public o99 Z0;
    public boolean Z1;
    public boolean a;
    public final bla a0;
    public final int[] a1;
    public SpannableStringBuilder a2;
    public boolean b;
    public final cla b0;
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
    public final nx5 e0;
    public boolean e1;
    public int e2;
    public int f;
    public final oma f0;
    public long f1;
    public int f2;
    public final coa g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final ala h0;
    public TLRPC.UserFull h1;
    public j15 h2;
    public final coa i0;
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
    public final w69 v0;
    public float v1;
    public int w;
    public final r7 w0;
    public final una[] w1;
    public int x;
    public final r7 x0;
    public final xna x1;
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
    public foa(Context context, long j, xna xnaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, tma tmaVar, int i4, atb atbVar, wl0 wl0Var) {
        super(context);
        float f;
        float f2;
        wl0 wl0Var2;
        int i5;
        boolean z;
        wl0 wl0Var3;
        ?? r14;
        foa foaVar;
        boolean z2;
        zma zmaVar;
        hla hlaVar;
        eb9 eb9Var;
        r7 a;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TL_bots.BotInfo botInfo;
        foa foaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        atb atbVar2 = atbVar;
        foaVar2.y = new Rect();
        foaVar2.n0 = new zma[2];
        foaVar2.H0 = new ArrayList(10);
        foaVar2.I0 = new ArrayList(10);
        foaVar2.J0 = new ArrayList(10);
        foaVar2.K0 = new ArrayList(10);
        foaVar2.P0 = new fka(foaVar2, (byte) 14);
        foaVar2.Q0 = new ArrayList();
        foaVar2.W0 = new Paint();
        foaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        foaVar2.n1 = false;
        foaVar2.o1 = false;
        foaVar2.p1 = new int[]{3, 3};
        foaVar2.u1 = new lla(foaVar2);
        foaVar2.v1 = -5.0f;
        foaVar2.w1 = new una[9];
        foaVar2.M1 = new on((int[]) null);
        foaVar2.S1 = new SparseArray();
        foaVar2.V1 = -1;
        foaVar2.W1 = new ima(foaVar2);
        foaVar2.Y1 = 0.0f;
        foaVar2.g2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        foaVar2.j2 = new RectF();
        foaVar2.l2 = -1;
        foaVar2.m2 = new HashMap();
        foaVar2.n2 = new HashMap();
        foaVar2.q2 = true;
        d25 d25Var = new d25();
        foaVar2.J1 = d25Var;
        d25Var.a(foaVar2.c0(etb.d6));
        wl0 wl0Var4 = wl0Var == null ? new wl0(d25Var, d25Var, d25Var) : wl0Var;
        foaVar2.F = i4;
        foaVar2.I1 = atbVar2;
        rm4 rm4Var = new rm4(context, null);
        foaVar2.E = rm4Var;
        rm4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        foaVar2.x1 = xnaVar;
        foaVar2.G1 = tmaVar;
        int[] iArr = xnaVar.c;
        long j2 = xnaVar.s;
        foaVar2.G = j2;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j2 == 0 ? i : 0, iArr[7], iArr[8]};
        foaVar2.a1 = iArr2;
        TLRPC.ProfileTab profileTab = userFull != null ? userFull.main_tab : chatFull2 != null ? chatFull2.main_tab : null;
        if (i2 == 14 || i2 == 10 || i2 == 11 || i2 == 6) {
            foaVar2.b1 = i2;
        } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            foaVar2.b1 = 13;
        } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
            foaVar2.b1 = 8;
        } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || foaVar2.s0()))) {
            foaVar2.b1 = 8;
        } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
            if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                int i11 = iArr2[1];
                i6 = -1;
                if (i11 == -1 || i11 > 0) {
                    foaVar2.b1 = 1;
                }
            } else {
                i6 = -1;
            }
            if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i10 = iArr2[5]) == i6 || i10 > 0)) {
                foaVar2.b1 = 5;
            } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i9 = iArr2[3]) == i6 || i9 > 0)) {
                foaVar2.b1 = 3;
            } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i8 = iArr2[4]) == i6 || i8 > 0)) {
                foaVar2.b1 = 4;
            } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i7 = iArr2[2]) == i6 || i7 > 0)) {
                foaVar2.b1 = 2;
            } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || foaVar2.s0())) {
                foaVar2.b1 = foaVar2.getInitialTab();
            } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                int i12 = -1;
                if (i2 == -1 || j2 != 0) {
                    int i13 = 0;
                    while (true) {
                        int[] iArr3 = foaVar2.a1;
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
                    foaVar2.b1 = i13;
                } else {
                    foaVar2.b1 = i2;
                }
            } else {
                foaVar2.b1 = 14;
            }
        } else {
            foaVar2.b1 = 14;
        }
        foaVar2.T0(i2);
        foaVar2.g1 = chatFull2;
        foaVar2.h1 = userFull;
        if (chatFull2 != null) {
            foaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        foaVar2.m1 = j3;
        int i15 = 0;
        while (true) {
            una[] unaVarArr = foaVar2.w1;
            if (i15 >= unaVarArr.length) {
                break;
            }
            unaVarArr[i15] = new una();
            foaVar2.w1[i15].j[0] = bh3.B(foaVar2.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            foaVar2.w1[i15].j[1] = Integer.MAX_VALUE;
            foaVar2.J(i15);
            if (foaVar2.f1 != 0 && foaVar2.g1 != null && foaVar2.w1[i15].b[1].size() == 0) {
                una unaVar = foaVar2.w1[i15];
                unaVar.j[1] = foaVar2.g1.migrated_from_max_id;
                unaVar.i[1] = false;
            }
            i15++;
        }
        foaVar2.y1 = eVar;
        foaVar2.H = eVar.getActionBar();
        foaVar2.I = eVar.getSimpleActionBar();
        foaVar2.p1[0] = foaVar2.Z0() <= 0 ? wja.p1 : foaVar2.Z0();
        foaVar2.p1[1] = foaVar2.Z0() <= 0 ? wja.q1 : foaVar2.Z0();
        or7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        sda sdaVar = new sda(notificationCenter, foaVar2);
        sdaVar.b(or7.V);
        sdaVar.b(or7.v);
        sdaVar.b(1);
        sdaVar.b(or7.J);
        sdaVar.b(or7.f2);
        sdaVar.b(or7.g2);
        sdaVar.b(or7.h2);
        sdaVar.b(or7.A5);
        sdaVar.b(or7.y5);
        sdaVar.b(or7.g3);
        sdaVar.b(or7.h3);
        sdaVar.b(or7.r);
        sdaVar.b(or7.H3);
        sdaVar.b(or7.Y3);
        sdaVar.b(or7.f1);
        foaVar2.K1 = sdaVar;
        for (int i16 = 0; i16 < 10; i16++) {
            if (i2 == 4) {
                wla wlaVar = new wla(foaVar2, context);
                wlaVar.U.c();
                foaVar2.J0.add(wlaVar);
            }
        }
        foaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        foaVar2.Y0 = false;
        foaVar2.Z0 = null;
        yla ylaVar = foaVar2.M0;
        if (ylaVar != null) {
            ylaVar.g(false);
        }
        foaVar2.X0 = false;
        Drawable drawable = context.getResources().getDrawable(R.drawable.photos_header_shadow);
        foaVar2.B0 = drawable;
        cub.x(foaVar2, drawable, etb.b7, atbVar2, PorterDuff.Mode.MULTIPLY);
        bma bmaVar = foaVar2.L0;
        int currentTabId = bmaVar != null ? bmaVar.getCurrentTabId() : i2;
        bma bmaVar2 = new bma(foaVar2, context, foaVar2.I1);
        int i17 = foaVar2.b1;
        if (i17 != -1) {
            bmaVar2.setInitialTabId(i17);
            foaVar2.b1 = -1;
        }
        bmaVar2.c0 = (short) 320;
        int i18 = etb.wi;
        int i19 = etb.vi;
        bmaVar2.M = i18;
        bmaVar2.N = i19;
        bmaVar2.updateColors();
        bmaVar2.setUseMinimalWidth(true);
        bmaVar2.setDelegate(new dma(foaVar2));
        foaVar2.L0 = bmaVar2;
        for (int i20 = 1; i20 >= 0; i20--) {
            foaVar2.c1[i20].clear();
        }
        foaVar2.d1 = 0;
        foaVar2.Q0.clear();
        qna qnaVar = foaVar2.U;
        if (qnaVar != null) {
            qnaVar.x.clear();
        }
        if (foaVar2 instanceof qh5) {
            f = 10.0f;
        } else {
            lqa lqaVar = foaVar2.I;
            if (lqaVar != null) {
                rqa F = lqaVar.F();
                a = F.a(0, R.drawable.outline_header_search);
                if (foaVar2.k0() || foaVar2.q0()) {
                    f = 10.0f;
                } else {
                    sqa a2 = F.a(0, R.drawable.ic_ab_other);
                    foaVar2.J = a2;
                    f = 10.0f;
                    a2.setContentDescription(ue6.M0(2131754834, null));
                    a2.Y(false, false);
                }
            } else {
                f = 10.0f;
                r6 x = foaVar2.H.x();
                x.addOnLayoutChangeListener(new cma(foaVar2));
                if (foaVar2.m1 == foaVar2.y1.getUserConfig().e() && (foaVar2.y1 instanceof jp6) && foaVar2.q()) {
                    foaVar2.p0 = x.a(11, R.drawable.outline_header_search);
                }
                a = x.a(0, 0);
            }
            r7 K = a.M().K(new jma(foaVar2));
            foaVar2.q0 = K;
            yla ylaVar2 = foaVar2.M0;
            K.setSearchFieldHint(ue6.M0((ylaVar2 != null && ylaVar2.a() && foaVar2.getSelectedTab() == 11) ? 2131745586 : 2131745554, null));
            K.setContentDescription(ue6.M0(2131745554, "Search"));
            if (foaVar2.I != null) {
                ((sqa) K).Y(false, false);
            } else {
                K.setTranslationY(gl.M(f));
                foaVar2.setSearchItemVisibility(foaVar2.s0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context);
        foaVar2.u0 = imageView;
        imageView.setContentDescription(ue6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(gl.M(f));
        imageView.setVisibility(4);
        if (foaVar2.I != null || foaVar2.k0() || foaVar2.q0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            foaVar2.H.addView(imageView, vxe.e(48, 56, 85));
            w69 w69Var = new w69(context);
            foaVar2.v0 = w69Var;
            w69Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            w69Var.e(R.raw.options_to_search, 24, 24);
            w69Var.getAnimatedDrawable().G *= 2.0f;
            w69Var.getAnimatedDrawable().h = true;
            cub.s(w69Var, etb.y8, atbVar2, PorterDuff.Mode.SRC_IN);
            w69Var.setVisibility(8);
            foaVar2.H.addView(w69Var, vxe.e(48, 56, 85));
        }
        imageView.setOnClickListener(new eka(foaVar2, (byte) 4));
        sqa sqaVar = foaVar2.J;
        if (sqaVar != null) {
            sqaVar.setOnClickListener(new eka(foaVar2, (byte) 0));
        }
        r7 r7Var = foaVar2.q0;
        if (r7Var != null && foaVar2.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i21 = etb.G6;
            cub.X(searchField, i21, atbVar2);
            cub.D(searchField, etb.Jj, atbVar2);
            cub.v(searchField, i21, atbVar2);
        }
        foaVar2.A0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context);
        foaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView2 = new ImageView(context);
        foaVar2.F0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        qd0 qd0Var = new qd0(true);
        foaVar2.G0 = qd0Var;
        imageView2.setImageDrawable(qd0Var);
        int i22 = etb.y8;
        qd0Var.a(foaVar2.c0(i22));
        int i23 = etb.z8;
        cub.R(imageView2, etb.e0(foaVar2.c0(i23), 1), null, cub.M(i23), atbVar2);
        imageView2.setContentDescription(ue6.M0(2131751998, "Close"));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
        foaVar2.Q0.add(imageView2);
        imageView2.setOnClickListener(new eka(foaVar2, (byte) 1));
        NumberTextView numberTextView = new NumberTextView(context);
        foaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(gl.o());
        numberTextView.setTextColor(foaVar2.c0(i22));
        linearLayout.addView(numberTextView, vxe.m(1.0f, 0, -1, 18, 0, 0));
        foaVar2.Q0.add(numberTextView);
        if (!bh3.B(foaVar2.m1)) {
            if (!foaVar2.s0()) {
                foaVar2.x0 = foaVar2.F(context, or7.m1, R.drawable.msg_message, ue6.L0(2131754873));
                foaVar2.w0 = foaVar2.F(context, 100, R.drawable.msg_forward, ue6.L0(2131750539));
            }
            r7 F2 = foaVar2.F(context, or7.n1, R.drawable.msg_pin, ue6.L0(2131746962));
            foaVar2.y0 = F2;
            F2.setVisibility(8);
            r7 F3 = foaVar2.F(context, or7.o1, R.drawable.msg_unpin, ue6.L0(2131743489));
            foaVar2.z0 = F3;
            F3.setVisibility(8);
            foaVar2.E1();
        }
        foaVar2.o0 = foaVar2.F(context, 101, R.drawable.msg_delete, ue6.M0(2131751555, "Delete"));
        foaVar2.K = new lma(foaVar2, context);
        foaVar2.L = new zna(foaVar2, context);
        foaVar2.N = new sna(foaVar2, context, 1);
        foaVar2.O = new sna(foaVar2, context, 2);
        foaVar2.P = new sna(foaVar2, context, 4);
        foaVar2.Q = new nna(foaVar2, context, foaVar2.y1.getCurrentAccount(), foaVar2.y1.getResourceProvider());
        foaVar2.R = new uma(foaVar2, context);
        foaVar2.j0 = new bna(foaVar2, context, 1);
        foaVar2.k0 = new bna(foaVar2, context, 4);
        foaVar2.l0 = new bna(foaVar2, context, 3);
        foaVar2.m0 = new xma(foaVar2, context);
        foaVar2.S = new sma(foaVar2, context);
        foaVar2.T = new qma(foaVar2, context);
        foaVar2.U = new qna(foaVar2, context);
        foaVar2.V = new rna(foaVar2, context);
        if (!foaVar2.s0() && !foaVar2.h0() && foaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", foaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            mma mmaVar = new mma(foaVar2, context, foaVar2.y1.getParentLayout(), bundle);
            foaVar2.W = mmaVar;
            long j4 = foaVar2.m1;
            vv1 vv1Var = mmaVar.a;
            vv1Var.s4 = j4;
            vv1Var.pb = true;
            mmaVar.setClipToOutline(true);
            mmaVar.setOutlineProvider(new nma());
        }
        rma rmaVar = new rma(foaVar2, context);
        foaVar2.d0 = rmaVar;
        if (foaVar2.G == 0) {
            rmaVar.e = arrayList;
            rmaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        foaVar2.f0 = new oma(foaVar2, context);
        foaVar2.e0 = new nx5(new pma(foaVar2));
        foaVar2.g0 = new coa(foaVar2, context, false);
        foaVar2.h0 = new ala(foaVar2, context);
        foaVar2.i0 = new coa(foaVar2, context, true);
        foaVar2.M = new tna(foaVar2, context);
        boolean l0 = foaVar2.l0();
        e eVar2 = foaVar2.y1;
        if (l0) {
            foaVar2.a0 = new bla(foaVar2, context, eVar2, foaVar2.m1);
            wl0Var3 = wl0Var4;
            z = false;
            i5 = 1;
        } else {
            if (eVar2 instanceof ProfileActivity) {
                TextView textView = new TextView(context);
                foaVar2.t0 = textView;
                textView.setText(ue6.L0(2131745664).toUpperCase());
                textView.setTypeface(gl.o());
                int i24 = etb.Fi;
                cub.X(textView, i24, atbVar2);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(17);
                cub.R(textView, etb.e0(etb.p1(0.15f, foaVar2.c0(i24)), 3), null, cub.K(0.15f, i24), atbVar2);
                textView.setPadding(gl.M(19.0f), 0, gl.M(19.0f), 0);
                ViewGroup viewGroup = foaVar2.I;
                (viewGroup == null ? foaVar2.H : viewGroup).addView(textView, vxe.e(-2, 56, 85));
                textView.setOnClickListener(new eka(foaVar2, (byte) 2));
                textView.setVisibility(8);
                textView.setAlpha(0.0f);
                textView.setScaleX(0.4f);
                textView.setScaleY(0.4f);
                e eVar3 = foaVar2.y1;
                wl0 wl0Var5 = wl0Var4;
                i5 = 1;
                cla claVar = new cla(foaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) foaVar2.y1).a(), atbVar2, wl0Var5);
                atbVar2 = atbVar2;
                foaVar2.b0 = claVar;
                foaVar2.F1();
                foaVar2.c0 = new fla(foaVar2, context, foaVar2.getStoriesController().A(foaVar2.m1, true), new ela(foaVar2, context, eVar, atbVar2));
                wl0Var2 = wl0Var5;
            } else {
                wl0Var2 = wl0Var4;
                i5 = 1;
            }
            z = false;
            wl0Var3 = wl0Var2;
        }
        foaVar2.setWillNotDraw(z);
        int i25 = 0;
        int i26 = -1;
        int i27 = 0;
        while (true) {
            zma[] zmaVarArr = foaVar2.n0;
            if (i27 >= zmaVarArr.length) {
                break;
            }
            if (i27 == 0 && (zmaVar = zmaVarArr[i27]) != null && (hlaVar = zmaVar.x) != null) {
                i26 = hlaVar.K0();
                if (i26 == foaVar2.n0[i27].x.A() - i5 || (eb9Var = (eb9) foaVar2.n0[i27].h.L(i26)) == null) {
                    i26 = -1;
                } else {
                    i25 = eb9Var.a.getTop();
                }
            }
            gla glaVar = new gla(foaVar2, context);
            foaVar2.addView(glaVar, vxe.d(-1, -1.0f, 51, 0.0f, foaVar2.I0(), 0.0f, 0.0f));
            if (i27 == i5) {
                glaVar.setTranslationX(gl.q.x);
            }
            foaVar2.n0[i27] = glaVar;
            glaVar.O = atbVar2;
            hla hlaVar2 = new hla(foaVar2, glaVar);
            glaVar.x = hlaVar2;
            hlaVar2.O = new ila(foaVar2, glaVar);
            foaVar2.n0[i27].d = new fd3();
            foaVar2.n0[i27].d.n(280L);
            foaVar2.n0[i27].d.o(q53.h);
            zma zmaVar2 = foaVar2.n0[i27];
            zmaVar2.d.m = false;
            jla jlaVar = new jla(foaVar2, context, atbVar2, glaVar, hlaVar2);
            int i28 = i26;
            zmaVar2.h = jlaVar;
            foaVar2.n0[i27].h.setFastScrollEnabled(1);
            foaVar2.n0[i27].h.setScrollingTouchSlop(1);
            foaVar2.n0[i27].h.setPinnedSectionOffsetY(-gl.M(f2));
            foaVar2.n0[i27].h.setPadding(0, gl.M(54.0f), 0, 0);
            foaVar2.n0[i27].h.setItemAnimator(null);
            foaVar2.n0[i27].h.setClipToPadding(false);
            foaVar2.n0[i27].h.setSectionsType(2);
            foaVar2.n0[i27].h.setLayoutManager(hlaVar2);
            zma zmaVar3 = foaVar2.n0[i27];
            int i29 = i25;
            zmaVar3.addView(zmaVar3.h, vxe.c(-1.0f, -1));
            foaVar2.n0[i27].n = new yma(context);
            zma zmaVar4 = foaVar2.n0[i27];
            yma ymaVar = zmaVar4.n;
            kla klaVar = new kla(foaVar2);
            zmaVar4.r = klaVar;
            ymaVar.setLayoutManager(klaVar);
            zma zmaVar5 = foaVar2.n0[i27];
            zmaVar5.addView(zmaVar5.n, vxe.c(-1.0f, -1));
            foaVar2.n0[i27].n.setVisibility(8);
            foaVar2.n0[i27].n.i(new mla(glaVar));
            foaVar2.n0[i27].h.i(new nla(foaVar2, glaVar));
            foaVar2.n0[i27].h.setOnItemClickListener(new cp1(foaVar2, glaVar, context, j3, atbVar, (byte) 1));
            foaVar2.n0[i27].h.setOnScrollListener(new qla(foaVar2, glaVar, hlaVar2));
            foaVar2.n0[i27].h.setOnItemLongClickListener(new rla(foaVar2, glaVar));
            if (i27 == 0 && i28 != -1) {
                hlaVar2.g1(i28, i29);
            }
            zma zmaVar6 = foaVar2.n0[i27];
            zmaVar6.y = new sla(context, zmaVar6.h);
            foaVar2.n0[i27].y.setVisibility(8);
            zma zmaVar7 = foaVar2.n0[i27];
            jla jlaVar2 = zmaVar7.h;
            sla slaVar = zmaVar7.y;
            FrameLayout.LayoutParams c = vxe.c(-1.0f, -1);
            f56 f56Var = jlaVar2.c1;
            if (f56Var == null) {
                f56Var = new f56((byte) 17, jlaVar2.getContext(), jlaVar2);
                jlaVar2.c1 = f56Var;
            }
            f56Var.addView(slaVar, c);
            foaVar2.n0[i27].s = new tla(foaVar2, context, glaVar);
            tla tlaVar = foaVar2.n0[i27].s;
            tlaVar.x = false;
            tlaVar.setClipToOutline(true);
            foaVar2.n0[i27].s.setOutlineProvider(new ula());
            if (i27 != 0) {
                foaVar2.n0[i27].setVisibility(8);
            }
            zma zmaVar8 = foaVar2.n0[i27];
            zmaVar8.w = new vla(foaVar2, context, zmaVar8.s);
            foaVar2.n0[i27].w.d(8, false);
            foaVar2.n0[i27].w.setAnimateLayoutChange(true);
            zma zmaVar9 = foaVar2.n0[i27];
            zmaVar9.addView(zmaVar9.w, vxe.c(-1.0f, -1));
            foaVar2.n0[i27].w.setOnTouchListener(new q02((byte) 25));
            foaVar2.n0[i27].w.e(true, false);
            foaVar2.n0[i27].w.d.setText(ue6.M0(2131747888, "NoResult"));
            foaVar2.n0[i27].w.f.setVisibility(8);
            foaVar2.n0[i27].w.e.setText(ue6.L0(2131745525));
            foaVar2.n0[i27].w.f.setVisibility(8);
            zma zmaVar10 = foaVar2.n0[i27];
            zmaVar10.w.addView(zmaVar10.s, vxe.d(-1, -1.0f, or7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            zma zmaVar11 = foaVar2.n0[i27];
            zmaVar11.h.setEmptyView(zmaVar11.w);
            foaVar2.n0[i27].h.v1(0, true);
            zma[] zmaVarArr2 = foaVar2.n0;
            zma zmaVar12 = zmaVarArr2[i27];
            zmaVar12.E = new kz6(zmaVar12.h, zmaVarArr2[i27].x);
            i27++;
            atbVar2 = atbVar;
            i26 = i28;
            i25 = i29;
            i5 = 1;
            j3 = j;
        }
        View view = foaVar2.c0;
        if (view != null) {
            foaVar2.addView(view, vxe.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        rl1 rl1Var = new rl1(context);
        foaVar2.N0 = rl1Var;
        rl1Var.h0((int) (System.currentTimeMillis() / 1000), false, false);
        rl1Var.setAlpha(0.0f);
        int i30 = etb.nd;
        int i31 = etb.be;
        rl1Var.U0 = i30;
        rl1Var.V0 = i31;
        rl1Var.setTranslationY(-gl.M(48.0f));
        foaVar2.addView(rl1Var, vxe.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (zma zmaVar13 : foaVar2.n0) {
            bb9 fastScroll = zmaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(wl0Var3, foaVar2.I != null ? izd.l(atbVar) : izd.n(atbVar));
            }
        }
        if (foaVar2.H()) {
            r14 = 0;
            foaVar = foaVar2;
        } else {
            zl0 l = foaVar2.I != null ? izd.l(atbVar) : izd.n(atbVar);
            bl3 bl3Var = new bl3(context);
            foaVar2.S0 = bl3Var;
            int M = gl.M(11.0f);
            int i32 = w2;
            bl3Var.setPadding(M, i32, gl.M(11.0f), i32);
            ul0 b = wl0Var3.b(bl3Var, l);
            b.s(gl.M(24.0f));
            b.r(gl.M(7.0f));
            bl3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context);
            foaVar2.T0 = frameLayout;
            bl3Var.addView(frameLayout);
            bl3Var.j(frameLayout, true, false);
            bl3Var.setOnAnimatedHeightChangedListener(new fka(foaVar2, (byte) 0));
            xla xlaVar = new xla(foaVar2, context, eVar, this, atbVar);
            foaVar2.U0 = xlaVar;
            frameLayout.addView(xlaVar);
            bl3Var.setCallFragmentContextView(xlaVar);
            foaVar2.addView(bl3Var, vxe.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            xlaVar.setDelegate(new gka(foaVar2));
            ul0 b2 = wl0Var3.b(foaVar2.L0, l);
            zo8.r(b2, gl.M(18.0f), 6.666f);
            foaVar2.L0.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
            foaVar2.L0.setClipToPadding(false);
            foaVar2.L0.setBackground(null);
            foaVar2.L0.setBlurredBackground(b2);
            foaVar2.L0.setOpen(false);
            foaVar2.addView(foaVar2.L0, vxe.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context2 = foaVar2.getContext();
            e eVar4 = foaVar2.y1;
            yla ylaVar3 = new yla(foaVar2, context2, eVar4, eVar4.getCurrentAccount(), foaVar2.h0() ? 0L : foaVar2.m1, atbVar);
            foa foaVar3 = foaVar2;
            foaVar3.M0 = ylaVar3;
            ylaVar3.d(wl0Var3, l);
            ylaVar3.setShown(0.0f);
            foaVar3.addView(ylaVar3, vxe.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (foaVar3.I == null) {
                ul0 b3 = wl0Var3.b(foaVar3.E0, l);
                zo8.r(b3, gl.M(18.0f), 6.666f);
                foaVar3.E0.setBackground(b3);
                z2 = false;
                foaVar3.E0.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                foaVar3.addView(foaVar3.E0, vxe.e(-1, 50, 51));
            } else {
                z2 = false;
            }
            foaVar3.n();
            foaVar = foaVar3;
            r14 = z2;
        }
        foaVar.N1(r14);
        foaVar.z1(r14);
        foaVar.B(r14, r14);
        if (foaVar.a1[r14] >= 0) {
            foaVar.G0(r14);
        }
        fla flaVar = foaVar.c0;
        if (flaVar == null || i3 <= 0) {
            return;
        }
        flaVar.setInitialTabId(i3);
    }

    public static bi G(int i, long j, atb atbVar, Context context) {
        bi biVar = new bi(context, atbVar);
        ImageView imageView = (ImageView) biVar.d;
        TextView textView = (TextView) biVar.c;
        if (i == 0) {
            if (bh3.B(j)) {
                textView.setText(ue6.M0(2131747917, null));
                return biVar;
            }
            textView.setText(ue6.M0(2131747919, null));
            return biVar;
        }
        if (i == 1) {
            if (bh3.B(j)) {
                textView.setText(ue6.M0(2131747878, null));
                return biVar;
            }
            textView.setText(ue6.M0(2131747879, null));
            return biVar;
        }
        if (i == 2) {
            if (bh3.B(j)) {
                textView.setText(ue6.M0(2131747873, null));
                return biVar;
            }
            textView.setText(ue6.M0(2131747874, null));
            return biVar;
        }
        if (i == 3) {
            if (bh3.B(j)) {
                textView.setText(ue6.M0(2131747875, null));
                return biVar;
            }
            textView.setText(ue6.M0(2131747876, null));
            return biVar;
        }
        if (i == 4) {
            if (bh3.B(j)) {
                textView.setText(ue6.M0(2131747880, null));
                return biVar;
            }
            textView.setText(ue6.M0(2131747881, null));
            return biVar;
        }
        if (i == 5) {
            if (bh3.B(j)) {
                textView.setText(ue6.M0(2131747877, null));
                return biVar;
            }
            textView.setText(ue6.M0(2131747929, null));
            return biVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(ue6.M0(2131747927, null));
            return biVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return biVar;
    }

    public static int Q(View view) {
        if (view instanceof joa) {
            return ((joa) view).getMessageId();
        }
        if (view instanceof yja) {
            return ((yja) view).getMessage().e1();
        }
        if (view instanceof uja) {
            return ((uja) view).getMessage().e1();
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
    public ebb getStoriesController() {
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

    public static void m1(zma zmaVar, una[] unaVarArr, boolean z) {
        vba vbaVar;
        if (!z) {
            if (zmaVar.G == null || (vbaVar = zmaVar.H) == null) {
                return;
            }
            gl.r(vbaVar);
            zmaVar.H.run();
            zmaVar.H = null;
            zmaVar.G = null;
            return;
        }
        if (wja.r1 <= 0 || zmaVar.G != null || zmaVar.I || zmaVar.h.getFastScroll() == null || !zmaVar.h.getFastScroll().b0 || zmaVar.h.getFastScroll().getVisibility() != 0 || unaVarArr[0].e() < 50) {
            return;
        }
        int i = wja.r1;
        int i2 = i - 1;
        if (i != i2) {
            wja.r1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", wja.r1).apply();
        }
        zmaVar.I = true;
        Context context = zmaVar.getContext();
        bw8 bw8Var = new bw8(context, (byte) 7);
        TextView textView = new TextView(context);
        nf4.v(14.0f, 2131745126, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = etb.gg;
        cub.X(textView, i3, null);
        int M = gl.M(6.0f);
        int i4 = etb.hg;
        ShapeDrawable b0 = etb.b0(M, etb.w0(null, i4, false));
        ytb M2 = cub.M(i4);
        bw8Var.setBackground(b0);
        cub.j(bw8Var, b0, M2, null, null);
        bw8Var.addView(textView, vxe.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        cka ckaVar = new cka(context);
        ckaVar.a = new Random();
        Paint paint = new Paint(1);
        ckaVar.b = paint;
        Paint paint2 = new Paint(1);
        ckaVar.c = paint2;
        ckaVar.f = 1.0f;
        ckaVar.h = 0.0f;
        paint.setColor(yn2.o(etb.w0(null, i3, false), 76));
        paint2.setColor(etb.w0(null, i3, false));
        Paint paint3 = new Paint();
        ckaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, gl.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        ckaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        bw8Var.addView(ckaVar, vxe.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        zmaVar.G = bw8Var;
        zmaVar.addView(bw8Var, vxe.c(-2.0f, -2));
        zmaVar.G.setAlpha(0.0f);
        zmaVar.G.setScaleX(0.8f);
        zmaVar.G.setScaleY(0.8f);
        zmaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        zmaVar.invalidate();
        vba vbaVar2 = new vba((Object) zmaVar, (Object) bw8Var, (byte) 8);
        zmaVar.H = vbaVar2;
        gl.e3(vbaVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        lqa lqaVar = this.I;
        if (lqaVar != null) {
            lqaVar.setEnabled(z);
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
        bla blaVar;
        float f;
        float f2;
        zma[] zmaVarArr = this.n0;
        int i = zmaVarArr[0].F;
        if (i == 13 && (blaVar = this.a0) != null) {
            View currentView = blaVar.n.getCurrentView();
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
                                        f = nf4.y(2.0f, f3, 1.0f, 1.0f);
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
                        if (this.G1.Y() && this.s == -1) {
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
                            max = Math.max(0.0f, Math.min(1.0f, z4 ? nf4.y(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            cc9 v1 = j0(this.s1) ? v1(this.s1) : this.K;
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
                ((sqa) r7Var).Y(z4 && q() && (p0(closestTab) || (closestTab == 11 && h0())), z);
            }
            sqa sqaVar = this.J;
            if (sqaVar != null) {
                if (z4 && q() && !k0() && f0(closestTab)) {
                    z3 = true;
                }
                sqaVar.Y(z3, z2);
            }
        }
    }

    public final void B0(int i, TL_stories.StoryItem storyItem, String str) {
        z39 z39Var = new z39((Object) this, i, (Object) storyItem, (byte) 8);
        ebb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        p31.b0(this.y1).K(R.raw.chats_archived, gl.T2(ue6.G(1, "StoryRemovedFromAlbumTitle", str)), ue6.M0(2131743530, null), z39Var).j();
    }

    public final void B1() {
        if (this.I == null) {
            try {
                int c0 = c0(etb.y8);
                int c02 = c0(etb.z8);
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
                            etb.F1(r7Var.getBackground(), c02, true);
                        }
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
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
        p31.b0(this.y1).G(R.raw.chats_archived, 5000, ue6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void C1() {
        if (n0()) {
            post(new fka(this, (byte) 12));
            return;
        }
        lma lmaVar = this.K;
        if (lmaVar != null) {
            lmaVar.f();
        }
        sna snaVar = this.N;
        if (snaVar != null) {
            snaVar.f();
        }
        sna snaVar2 = this.O;
        if (snaVar2 != null) {
            snaVar2.f();
        }
        tna tnaVar = this.M;
        if (tnaVar != null) {
            tnaVar.X(false);
        }
        sna snaVar3 = this.P;
        if (snaVar3 != null) {
            snaVar3.f();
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
            ((eoa) it.next()).c.f();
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
        bb9 fastScroll = zmaVar.h.getFastScroll();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<bb9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new eh4(fastScroll));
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<bb9, Float>) property, fastScroll.getAlpha(), 1.0f);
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
        bla blaVar = this.a0;
        if (blaVar != null) {
            blaVar.h();
            blaVar.j();
        }
        l1(false);
        J1(z);
        qna qnaVar = this.U;
        if (qnaVar != null) {
            qnaVar.x.clear();
        }
        return true;
    }

    public final void E0(int i, long j) {
        tab A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        yab yabVar = (yab) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = fg7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = yabVar.a;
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
                int i = etb.z8;
                rf0 f0 = etb.f0(c0(i), 5, -1);
                ytb M = cub.M(i);
                r7Var.setBackground(f0);
                cub.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final r7 F(Context context, int i, int i2, String str) {
        r7 r7Var;
        lqa lqaVar = this.I;
        if (lqaVar != null) {
            r7Var = lqaVar.A().a(i, i2);
        } else {
            int i3 = etb.z8;
            int c0 = c0(i3);
            int i4 = etb.y8;
            r7 r7Var2 = new r7(context, null, c0, c0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
            this.Q0.add(r7Var2);
            w69 iconView = r7Var2.getIconView();
            atb atbVar = this.I1;
            if (iconView != null) {
                cub.s(r7Var2.getIconView(), i4, atbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                ytb M = cub.M(i3);
                r7Var2.setBackground(background);
                cub.j(r7Var2, background, null, M, atbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new hb(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(int i, String str, long j) {
        tab A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((yab) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = fg7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.f(true);
    }

    public final void F1() {
        cla claVar = this.b0;
        if (claVar != null) {
            int M = gl.M(48.0f) + this.d2;
            bl3 bl3Var = this.S0;
            claVar.setPaddingTop(M + (bl3Var != null ? (int) bl3Var.c(gl.M(7.0f)) : 0));
        }
    }

    public final void G0(boolean z) {
        long j = this.G;
        if (j != 0 || q0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = t2[i];
            una[] unaVarArr = this.w1;
            if (unaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (bh3.B(j2)) {
                return;
            }
            unaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = unaVarArr[i2].q;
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
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new qq6(this, unaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void G1(boolean z) {
        cla claVar;
        fla flaVar;
        B(true, true);
        w69 w69Var = this.v0;
        if (w69Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((claVar = this.b0) == null || !claVar.g()) && ((flaVar = this.c0) == null || !flaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        w69Var.setAlpha(f);
        if (z) {
            j(U(1.0f) > 0.5f);
        } else if (this.A0 == 2) {
            j(this.s0 > 0.1f);
        } else {
            j(this.r0 < 0.1f);
        }
    }

    public boolean H() {
        return this instanceof qh5;
    }

    public final void H0(int i) {
        int i2;
        int i3 = 2;
        una[] unaVarArr = this.w1;
        if (i == 0) {
            byte b = unaVarArr[0].q;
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
        unaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, unaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), unaVarArr[i].p, null, null);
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
        Drawable d = er8.d(drawable, this.y1.getCurrentAccount(), this.m1, etb.I.o());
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
        FrameLayout.LayoutParams d = vxe.d(-1, -1.0f, or7.D1, f, f2, f3, f3);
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
        una[] unaVarArr = this.x1.n;
        if (unaVarArr == null) {
            return false;
        }
        una[] unaVarArr2 = this.w1;
        if (i == 0) {
            una unaVar = unaVarArr2[i];
            if (!unaVar.h) {
                int[] iArr = unaVar.f;
                int[] iArr2 = unaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = unaVarArr2[i].f;
            int[] iArr4 = unaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        unaVarArr2[i].a.addAll(unaVarArr[i].a);
        unaVarArr2[i].c.addAll(unaVarArr[i].c);
        for (Map.Entry entry : unaVarArr[i].d.entrySet()) {
            unaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            unaVarArr2[i].b[i2] = unaVarArr[i].b[i2].clone();
            una unaVar2 = unaVarArr2[i];
            int[] iArr5 = unaVar2.j;
            una unaVar3 = unaVarArr[i];
            iArr5[i2] = unaVar3.j[i2];
            unaVar2.i[i2] = unaVar3.i[i2];
        }
        unaVarArr2[i].e.addAll(unaVarArr[i].e);
        return !unaVarArr[i].a.isEmpty();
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
                if (childAt instanceof yja) {
                    ((yja) childAt).b(false, z);
                } else if (childAt instanceof joa) {
                    ((joa) childAt).i(false, z);
                } else if (childAt instanceof bka) {
                    ((bka) childAt).f(false, z);
                } else if (childAt instanceof uja) {
                    ((uja) childAt).e(false, z);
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
        xab xabVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        bla blaVar;
        bla blaVar2;
        byte b;
        ?? r11;
        String str;
        a8 a8Var;
        boolean z;
        dna dnaVar4;
        a8 a8Var2;
        a8 a8Var3;
        eoa u1;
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
            dnaVar.e0(R.drawable.menu_add_stories, new jka(this, i2, b4), ue6.M0(2131744445, null), false, true);
            g(dnaVar, eVar, this.m1, i2);
            dnaVar.e0(R.drawable.tabs_reorder, new jka(this, i2, b3), ue6.M0(2131744437, null), false, true);
            dnaVar.e0(R.drawable.msg_delete, new jka(this, i2, b2), ue6.M0(2131744443, null), true, true);
            dnaVar.J();
            h(dnaVar);
            return true;
        }
        byte b6 = 11;
        byte b7 = 9;
        byte b8 = 8;
        if (i == 14) {
            cla claVar = this.b0;
            if (claVar != null) {
                ty8 currentPage = claVar.getCurrentPage();
                a2b a2bVar = currentPage == null ? null : currentPage.e;
                if (a2bVar != null) {
                    long j2 = claVar.c;
                    int i3 = claVar.b;
                    boolean w = j2 == dgc.h(i3).e() ? true : j2 >= 0 ? false : ae2.w(5, fg7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (a2bVar.c) {
                        str = 0;
                        a8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        a8Var = dnaVar.e0(R.drawable.menu_sort_value, new vba(a2bVar, runnableArr, b7), ue6.M0(2131750148, null), false, false);
                        z = true;
                    }
                    if (claVar.b()) {
                        dnaVar.e0(R.drawable.menu_folder_add, new fka(this, (byte) 10), ue6.M0(2131750049, str), false, true);
                        z = true;
                    }
                    if (claVar.e.h()) {
                        if (!a2bVar.i().isEmpty() || currentPage.d) {
                            dnaVar.e0(R.drawable.tabs_reorder, new fka(this, b6), ue6.M0(2131749983, str), false, true);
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
                    a8 M = dnaVar4.M(ue6.M0(2131750146, str));
                    a8 M2 = dnaVar4.M(ue6.M0(2131750150, str));
                    a8 M3 = dnaVar4.M(ue6.M0(2131750145, str));
                    a8 M4 = dnaVar4.M(ue6.M0(2131750147, str));
                    if (w) {
                        dnaVar4.J();
                        a8 M5 = dnaVar4.M(ue6.M0(2131750152, str));
                        a8Var3 = dnaVar4.M(ue6.M0(2131750151, str));
                        a8Var2 = M5;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    a2b a2bVar2 = a2bVar;
                    b7a b7aVar = new b7a(a8Var, a2bVar2, M, M2, M3, M4, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = b7aVar;
                    b7aVar.run();
                    xy8.j(M, a2bVar2, runnableArr[0], 1);
                    xy8.j(M2, a2bVar2, runnableArr[0], 2);
                    xy8.j(M3, a2bVar2, runnableArr[0], 4);
                    xy8.j(M4, a2bVar2, runnableArr[0], 8);
                    if (w) {
                        xy8.j(a8Var4, a2bVar2, runnableArr[0], 256);
                        xy8.j(a8Var5, a2bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (blaVar = this.a0) == null) {
            if (i == 11) {
                dnaVar.e0(R.drawable.msg_discussion, new fka(this, (byte) 7), ue6.M0(2131745582, null), false, true);
                dnaVar.J();
                dnaVar.e0(R.drawable.msg_home, new fka(this, b8), ue6.M0(2131754383, null), false, true);
                dnaVar.e0(R.drawable.msg_delete, new fka(this, (byte) 9), ue6.M0(2131751547, null), false, true);
                return true;
            }
            if ((i == 8 || t0(i)) && h) {
                r15 = 1;
                dnaVar2 = dnaVar;
                dnaVar2.e0(R.drawable.menu_album_add, new fka(this, b5), ue6.M0(2131744454, null), false, true);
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
            dnaVar2.e0(R.drawable.msg_calendar2, new jka(this, i, r15), ue6.M0(2131752615, null), false, true);
            if (this.g1 == null || s0() || (M0 = fg7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                dnaVar3 = dnaVar;
            } else {
                dnaVar3 = dnaVar;
                dnaVar3.e0(R.drawable.msg_archive, new fka(this, b3), ue6.M0(2131747527, null), false, true);
            }
            una[] unaVarArr = this.w1;
            if (!j0) {
                una unaVar = unaVarArr[0];
                if (!unaVar.w || !unaVar.v) {
                    boolean[] zArr = unaVar.i;
                    if (zArr[0] && zArr[r15] && unaVar.l) {
                        return r15;
                    }
                }
            }
            dnaVar3.J();
            final a8 M6 = dnaVar3.M(ue6.M0(2131748399, null));
            final a8 M7 = dnaVar3.M(ue6.M0(2131748398, null));
            if (!j0) {
                byte b9 = unaVarArr[0].q;
                M6.setChecked((b9 == 0 || b9 == r15) ? r15 : false);
                byte b10 = unaVarArr[0].q;
                M7.setChecked((b10 == 0 || b10 == 2) ? r15 : false);
                M6.setOnClickListener(new View.OnClickListener(this) { // from class: lka
                    public final /* synthetic */ foa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b4;
                        final a8 a8Var6 = M7;
                        final a8 a8Var7 = M6;
                        final foa foaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                foaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: nka
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b13 = b12;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        foa foaVar2 = foaVar;
                                        switch (b13) {
                                            case 0:
                                                foaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                foaVar2.x();
                                                break;
                                            default:
                                                foaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                foaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                foaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: nka
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        foa foaVar2 = foaVar;
                                        switch (b132) {
                                            case 0:
                                                foaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                foaVar2.x();
                                                break;
                                            default:
                                                foaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                foaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                M7.setOnClickListener(new View.OnClickListener(this) { // from class: lka
                    public final /* synthetic */ foa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = r15;
                        final a8 a8Var6 = M6;
                        final a8 a8Var7 = M7;
                        final foa foaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                foaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: nka
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b12;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        foa foaVar2 = foaVar;
                                        switch (b132) {
                                            case 0:
                                                foaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                foaVar2.x();
                                                break;
                                            default:
                                                foaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                foaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                foaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: nka
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        foa foaVar2 = foaVar;
                                        switch (b132) {
                                            case 0:
                                                foaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                foaVar2.x();
                                                break;
                                            default:
                                                foaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                foaVar2.x();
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
            final coa v1 = v1(i);
            if (v1 != null && (xabVar = v1.s) != null) {
                M6.setChecked(xabVar.n);
                M7.setChecked(v1.s.o);
            }
            final byte b11 = 0;
            M6.setOnClickListener(new View.OnClickListener(this) { // from class: kka
                public final /* synthetic */ foa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b12 = b11;
                    final coa coaVar = v1;
                    final a8 a8Var6 = M7;
                    final a8 a8Var7 = M6;
                    foa foaVar = this.b;
                    switch (b12) {
                        case 0:
                            final byte b13 = 1;
                            foaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: mka
                                @Override // java.lang.Runnable
                                public final void run() {
                                    xab xabVar2;
                                    xab xabVar3;
                                    byte b14 = b13;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    coa coaVar2 = coaVar;
                                    switch (b14) {
                                        case 0:
                                            if (coaVar2 != null && (xabVar2 = coaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                xabVar2.n = z2;
                                                xabVar2.o = z3;
                                                xabVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (coaVar2 != null && (xabVar3 = coaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                xabVar3.n = z4;
                                                xabVar3.o = z5;
                                                xabVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 0;
                            foaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: mka
                                @Override // java.lang.Runnable
                                public final void run() {
                                    xab xabVar2;
                                    xab xabVar3;
                                    byte b142 = b14;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    coa coaVar2 = coaVar;
                                    switch (b142) {
                                        case 0:
                                            if (coaVar2 != null && (xabVar2 = coaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                xabVar2.n = z2;
                                                xabVar2.o = z3;
                                                xabVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (coaVar2 != null && (xabVar3 = coaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                xabVar3.n = z4;
                                                xabVar3.o = z5;
                                                xabVar3.d(true);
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
            M7.setOnClickListener(new View.OnClickListener(this) { // from class: kka
                public final /* synthetic */ foa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b122 = b12;
                    final coa coaVar = v1;
                    final a8 a8Var6 = M6;
                    final a8 a8Var7 = M7;
                    foa foaVar = this.b;
                    switch (b122) {
                        case 0:
                            final byte b13 = 1;
                            foaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: mka
                                @Override // java.lang.Runnable
                                public final void run() {
                                    xab xabVar2;
                                    xab xabVar3;
                                    byte b142 = b13;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    coa coaVar2 = coaVar;
                                    switch (b142) {
                                        case 0:
                                            if (coaVar2 != null && (xabVar2 = coaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                xabVar2.n = z2;
                                                xabVar2.o = z3;
                                                xabVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (coaVar2 != null && (xabVar3 = coaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                xabVar3.n = z4;
                                                xabVar3.o = z5;
                                                xabVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 0;
                            foaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: mka
                                @Override // java.lang.Runnable
                                public final void run() {
                                    xab xabVar2;
                                    xab xabVar3;
                                    byte b142 = b14;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    coa coaVar2 = coaVar;
                                    switch (b142) {
                                        case 0:
                                            if (coaVar2 != null && (xabVar2 = coaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                xabVar2.n = z2;
                                                xabVar2.o = z3;
                                                xabVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (coaVar2 != null && (xabVar3 = coaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                xabVar3.n = z4;
                                                xabVar3.o = z5;
                                                xabVar3.d(true);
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
        int itemsCount = blaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().l4.B2.f()) {
            blaVar2 = blaVar;
            b = 5;
            r11 = 0;
            dnaVar.e0(R.drawable.msg_addbot, new fka(this, (byte) 3), ue6.M0(2131746434, null), false, true);
        } else {
            blaVar2 = blaVar;
            b = 5;
            r11 = 0;
        }
        if (itemsCount > 1 && !blaVar2.d()) {
            dnaVar.e0(R.drawable.tabs_reorder, new fka(this, (byte) 4), ue6.M0(2131746407, r11), false, true);
        }
        if (itemsCount > 0) {
            dnaVar.e0(R.drawable.msg_select, new fka(this, b), ue6.M0(blaVar2.d() ? 2131746405 : 2131746406, r11), false, true);
        }
        if (!TextUtils.isEmpty(blaVar2.getCurrentLang())) {
            dnaVar.e0(R.drawable.msg_delete, new fka(this, (byte) 6), ue6.a0(r11, r11, 2131746408, w8c.E0(blaVar2.getCurrentLang(), r11, r11)), true, true);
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

    public final void L(int i, ub9 ub9Var, boolean z) {
        ena enaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((a86) ub9Var.getLayoutManager()).K0();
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
        xab xabVar;
        xab xabVar2;
        this.K1.a();
        oma omaVar = this.f0;
        if (omaVar != null && (xabVar2 = omaVar.s) != null && xabVar2 != null) {
            xabVar2.z(omaVar.w);
        }
        ala alaVar = this.h0;
        if (alaVar != null && (xabVar = alaVar.s) != null && xabVar != null) {
            xabVar.z(alaVar.w);
        }
        Iterator it = this.m2.values().iterator();
        while (it.hasNext()) {
            doa doaVar = ((eoa) it.next()).c;
            xab xabVar3 = doaVar.s;
            if (xabVar3 != null && xabVar3 != null) {
                xabVar3.z(doaVar.w);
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
        r7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new b88((byte) 12, (Object) this, z)).setDuration(420L).setInterpolator(q53.h).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        zma[] zmaVarArr;
        zma zmaVar;
        int i;
        cc9 adapter;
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
                una[] unaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            unaVarArr[0].g(false);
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
                    wja.A(i3);
                } else if (W(zmaVar.F) >= 5) {
                    wja.E(this.t1);
                }
                for (int i4 = 0; i4 < zmaVarArr.length; i4++) {
                    zma zmaVar2 = zmaVarArr[i4];
                    if (zmaVar2 != null && zmaVar2.h != null && (((i = zmaVar2.F) == 0 || j0(i)) && (adapter = zmaVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            unaVarArr[0].g(false);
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

    public final void M0(int i, View view, z77 z77Var, int i2) {
        String str;
        if (z77Var == null || this.r1) {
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
                char c = z77.B0(z77Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0) {
                    sparseArrayArr[c].remove(z77Var.e1());
                    if (!z77Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(z77Var.e1(), z77Var);
                    if (!z77Var.s(null, false)) {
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
                if (view instanceof yja) {
                    ((yja) view).b(sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0, true);
                } else if (view instanceof koa) {
                    ((koa) view).b(0, sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0, true);
                } else if (view instanceof bka) {
                    ((bka) view).f(sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0, true);
                } else if (view instanceof uja) {
                    ((uja) view).e(sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0, true);
                } else if (view instanceof zx2) {
                    ((zx2) view).c(sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0, true);
                } else if (view instanceof joa) {
                    ((joa) view).i(sparseArrayArr[c].indexOfKey(z77Var.e1()) >= 0, true);
                }
            } else {
                lla llaVar = this.u1;
                una[] unaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    una unaVar = unaVarArr[i2];
                    int i5 = i - unaVar.m;
                    if (i5 >= 0 && i5 < unaVar.a.size()) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(unaVarArr[i2].a, i5, this.m1, this.f1, this.G, llaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof uja) {
                        ((uja) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = unaVarArr[i2].a.indexOf(z77Var);
                    if (indexOf < 0) {
                        PhotoViewer.r0().n1(nf4.u(z77Var), 0, 0L, 0L, 0L, llaVar);
                    } else {
                        PhotoViewer.r0().n1(unaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, llaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof yja) {
                        yja yjaVar = (yja) view;
                        TLRPC.Document F0 = z77Var.F0();
                        if (yjaVar.H) {
                            if (z77Var.x()) {
                                PhotoViewer.r0().T1(null, eVar, null);
                                int indexOf2 = unaVarArr[i2].a.indexOf(z77Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.r0().n1(nf4.u(z77Var), 0, 0L, 0L, 0L, llaVar);
                                    return;
                                } else {
                                    PhotoViewer.r0().n1(unaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, llaVar);
                                    return;
                                }
                            }
                            gl.r2(z77Var, eVar.getParentActivity(), eVar);
                        } else if (yjaVar.G) {
                            eVar.getFileLoader().g(F0);
                            yjaVar.f(true);
                        } else {
                            z77 message = yjaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Z(F0, message, 0, 0);
                            yjaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = z77.n1(z77Var.k) != null ? z77.n1(z77Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(z77Var) == null) {
                                    eVar.createArticleViewer(false).L(z77Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                rw3.D0(eVar, z77Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((bka) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            Y0(str);
                        }
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                } else if (j0(i2)) {
                    coa v1 = v1(i2);
                    xab xabVar = v1 != null ? v1.s : null;
                    if (xabVar == null) {
                        return;
                    }
                    ohb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int e1 = z77Var.e1();
                    mbb a = mbb.a(this.n0[0].h);
                    a.e = new tj9(xabVar, (byte) 28);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = gl.M(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, e1, xabVar, a);
                }
            }
            E1();
        }
    }

    public final void M1() {
        boolean z;
        xab xabVar;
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
            z77 z77Var = (z77) sparseArrayArr[0].valueAt(i);
            oma omaVar = this.f0;
            if (omaVar != null && (xabVar = omaVar.s) != null && !xabVar.m(z77Var.e1())) {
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

    public final boolean N0(z77 z77Var, View view, int i, boolean z) {
        fla flaVar;
        final TL_stories.StoryItem storyItem;
        oma omaVar;
        xab xabVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && z77Var != null && ((flaVar = this.c0) == null || !flaVar.f)) {
                gl.u1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(t0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = z77.B0(z77Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(z77Var.e1(), z77Var);
                    if (!z77Var.s(null, false)) {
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
                    if (view instanceof yja) {
                        ((yja) view).b(true, true);
                    } else if (view instanceof koa) {
                        ((koa) view).b(i, true, true);
                    } else if (view instanceof bka) {
                        ((bka) view).f(true, true);
                    } else if (view instanceof uja) {
                        ((uja) view).e(true, true);
                    } else if (view instanceof zx2) {
                        ((zx2) view).c(true, true);
                    } else if (view instanceof joa) {
                        ((joa) view).i(true, true);
                    }
                    if (!this.F1) {
                        l1(true);
                    }
                    J0(sparseArrayArr[0]);
                    E1();
                    return true;
                }
                if (view instanceof joa) {
                    joa joaVar = (joa) view;
                    joaVar.k(joaVar.r, joaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = z77Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean t0 = t0(getClosestTab());
                    hx5 L = hx5.L(eVar, view);
                    hx5 M = L.M();
                    M.b(R.drawable.ic_ab_back, ue6.M0(2131753741, null), new jo1(L, b), false);
                    M.k();
                    hx5.e(M, getStoriesController().A(j, true), hashSet, true, new sr9((Object) this, (Object) storyItem2, (Object) L, (byte) 20), new wu0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 21));
                    L.b(R.drawable.menu_album_add, ue6.M0(2131744452, null), new m10(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, ue6.M0(2131744436, null), new dka((Object) this, (Object) z77Var, (Object) view, i, (byte) 1), false);
                    final byte b3 = 3;
                    if (t0) {
                        int s1 = s1(getClosestTab());
                        String v = getStoriesController().v(s1, j);
                        L.b(R.drawable.tabs_reorder, ue6.M0(2131744437, null), new jka(this, s1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, ue6.M0(2131744438, null), new dka((Object) this, s1, (Object) storyItem, (Object) v, (byte) 2), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (omaVar = this.f0) != null && (xabVar = omaVar.s) != null) {
                            if (xabVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, ue6.M0(2131744434, null), new Runnable(this) { // from class: rka
                                    public final /* synthetic */ foa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        foa foaVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, foaVar.I1, foaVar.getContext());
                                                String M0 = ue6.M0(2131751444, null);
                                                hd hdVar = alertDialog$Builder.a;
                                                hdVar.S = M0;
                                                hdVar.U = ue6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(ue6.M0(2131751555, null), new uka(foaVar, storyItem3));
                                                alertDialog$Builder.g(ue6.M0(2131752562, null), new wka((byte) 0));
                                                hdVar.show();
                                                hdVar.h();
                                                break;
                                            case 1:
                                                foaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                foaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                foaVar.C0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, ue6.M0(2131744439, null), new Runnable(this) { // from class: rka
                                    public final /* synthetic */ foa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        foa foaVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, foaVar.I1, foaVar.getContext());
                                                String M0 = ue6.M0(2131751444, null);
                                                hd hdVar = alertDialog$Builder.a;
                                                hdVar.S = M0;
                                                hdVar.U = ue6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(ue6.M0(2131751555, null), new uka(foaVar, storyItem3));
                                                alertDialog$Builder.g(ue6.M0(2131752562, null), new wka((byte) 0));
                                                hdVar.show();
                                                hdVar.h();
                                                break;
                                            case 1:
                                                foaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                foaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                foaVar.C0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, ue6.M0(2131744444, null), new Runnable(this) { // from class: rka
                            public final /* synthetic */ foa b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                foa foaVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, foaVar.I1, foaVar.getContext());
                                        String M0 = ue6.M0(2131751444, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M0;
                                        hdVar.U = ue6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(ue6.M0(2131751555, null), new uka(foaVar, storyItem3));
                                        alertDialog$Builder.g(ue6.M0(2131752562, null), new wka((byte) 0));
                                        hdVar.show();
                                        hdVar.h();
                                        break;
                                    case 1:
                                        foaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        foaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        foaVar.C0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, ue6.M0(2131751555, null), new Runnable(this) { // from class: rka
                        public final /* synthetic */ foa b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            foa foaVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, foaVar.I1, foaVar.getContext());
                                    String M0 = ue6.M0(2131751444, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    hdVar.U = ue6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(ue6.M0(2131751555, null), new uka(foaVar, storyItem3));
                                    alertDialog$Builder.g(ue6.M0(2131752562, null), new wka((byte) 0));
                                    hdVar.show();
                                    hdVar.h();
                                    break;
                                case 1:
                                    foaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    foaVar.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    foaVar.C0(storyItem3);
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
        cla claVar;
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
        xna xnaVar;
        bma bmaVar = this.L0;
        if (bmaVar == null) {
            return;
        }
        boolean z11 = !this.G1.t() ? false : z;
        boolean z12 = (this.W == null || (xnaVar = this.x1) == null || !xnaVar.f) ? false : true;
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
        cla claVar2 = this.b0;
        int i15 = i13;
        boolean z14 = (claVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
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
                if (z14 == bmaVar.d(14) || (claVar2 != null && z14 && this.T1 != claVar2.getLastEmojisHash())) {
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
                        arrayList.add(new Pair(8, ue6.M0(2131746352, null)));
                        bmaVar.c0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, ue6.M0(2131746409, str)));
                    } else if ((bh3.D(j) || bh3.y(j)) && !bh3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || s0())) && i0())) {
                        if (k0()) {
                            arrayList.add(new Pair(9, ue6.M0(2131746444, null)));
                            bmaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, ue6.M0(2131746352, null)));
                            if (s0()) {
                                arrayList.add(new Pair(9, ue6.M0(2131746444, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M02 = ue6.M0(2131746393, null);
                        HashMap hashMap = xy8.V;
                        a2b a2bVar = claVar2.d;
                        Object obj2 = "";
                        if (a2bVar == null) {
                            claVar = claVar2;
                            sparseArray = f;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = a2bVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = f;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(dgc.t0), Long.valueOf(claVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (a2bVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                claVar = claVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    claVar = claVar2;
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
                                    claVar2 = claVar;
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
                                    this.T1 = claVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.T1 = claVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.T1 = claVar.getLastEmojisHash();
                    } else {
                        sparseArray = f;
                        num = 4;
                        i3 = i12;
                        z8 = z5;
                    }
                    if (z6) {
                        arrayList.add(new Pair(13, ue6.M0(2131746409, null)));
                    }
                    int i35 = 2131745131;
                    if (!s0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, ue6.M0(2131745625, null)));
                        } else {
                            str3 = null;
                        }
                        if (rmaVar.d != null) {
                            arrayList.add(new Pair(7, ue6.M0(2131749175, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && rmaVar.d == null) {
                                arrayList.add(new Pair(0, ue6.M0(2131745124, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, ue6.M0(2131745125, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, ue6.M0(2131745611, str4)));
                                    fg7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, ue6.M0(2131745132, null)));
                                } else {
                                    str5 = null;
                                }
                                if (bh3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, ue6.M0(2131745128, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, ue6.M0(2131745123, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, ue6.M0(2131745121, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, ue6.M0(2131745123, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, ue6.M0(2131745120, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, ue6.M0(2131745131, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, ue6.M0(2131745130, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, ue6.M0(i3 > 0 ? 2131745036 : 2131745032, null)));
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
                                        M0 = ue6.M0(2131745124, null);
                                    } else if (i36 == 1) {
                                        M0 = ue6.M0(2131745132, null);
                                    } else if (i36 == 2) {
                                        M0 = ue6.M0(2131745120, null);
                                    } else if (i36 == 3) {
                                        M0 = ue6.M0(2131745128, null);
                                    } else if (i36 == 4) {
                                        M0 = ue6.M0(2131745123, null);
                                    } else if (i36 == 5) {
                                        M0 = ue6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = ue6.M0(2131746352, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = ue6.M0(2131746393, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i35 = 2131745131;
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
        bla blaVar;
        if (!l0()) {
            return ue6.M0(2131752990, null);
        }
        if (z && (blaVar = this.a0) != null) {
            return blaVar.getBotPreviewsSubtitle();
        }
        oma omaVar = this.f0;
        if (omaVar == null || omaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < omaVar.s.i.size(); i3++) {
                z77 z77Var = (z77) omaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = z77Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (z77.J4(messageMedia.document)) {
                        i2++;
                    } else if (z77Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return ue6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(ue6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ue6.G(i2, "Videos", new Object[0]));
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
                wja.A(R);
            } else if (W(zmaVarArr[0].F) >= 5 || t0(zmaVarArr[0].F)) {
                wja.E(R);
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
                wja.A(R);
            } else if (W(zmaVarArr[0].F) >= 5 || t0(zmaVarArr[0].F)) {
                wja.E(R);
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
        aoa aoaVar = this.h0.x;
        if (aoaVar != null) {
            aoaVar.b(z && getClosestTab() == 9);
        }
        aoa aoaVar2 = this.f0.x;
        if (aoaVar2 != null) {
            aoaVar2.b(z && getClosestTab() == 8);
        }
        for (eoa eoaVar : this.m2.values()) {
            doa doaVar = eoaVar.c;
            if (doaVar.s != null) {
                doaVar.x.b(z && getClosestTab() == eoaVar.a);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            yla ylaVar = this.M0;
            r7Var.setSearchFieldHint(ue6.M0((ylaVar != null && ylaVar.a() && getSelectedTab() == 11) ? 2131745586 : 2131745554, null));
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
        new g7a(eVar, j, this.p1[1], new ux7(this, j, i, (byte) 1)).show();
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
        ij.s0(eVar, ue6.M0(2131751555, null), gl.T2(ue6.a0(null, null, 2131744442, getStoriesController().v(i, j))), ue6.M0(2131751555, null), true, new mc2((Object) this, j, i, (byte) 5));
    }

    public final int W(int i) {
        coa v1;
        xab xabVar;
        if (!j0(i) || (v1 = v1(i)) == null || (xabVar = v1.s) == null) {
            return 0;
        }
        return xabVar.g();
    }

    public final void W0(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        atb resourceProvider = eVar.getResourceProvider();
        kf kfVar = new kf((Object) this, j, i, (byte) 6);
        Pattern pattern = ij.a;
        ij.O(context, eVar, ue6.M0(2131744429, null), ue6.M0(2131744428, null), ue6.M0(2131744427, null), v, 12, ue6.M0(2131745995, null), resourceProvider, kfVar);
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
            m00.v(ue6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), p31.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        xab xabVar = omaVar.s;
        int i = xabVar.c;
        ArrayList arrayList2 = xabVar.g;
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
                xabVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = fg7.s1(i).j1(xabVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new ag2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            m00.v(ue6.G(eVar.getMessagesController().l4.y2.f(), "StoriesPinLimit", new Object[0]), p31.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            p31.b0(eVar).I(R.raw.ic_pin, gl.T2(ue6.G(arrayList.size(), "StoriesPinned", new Object[0])), ue6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            m00.v(ue6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), p31.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.Ci));
        hashSet.add(Integer.valueOf(etb.d6));
        hashSet.add(Integer.valueOf(etb.Ai));
        hashSet.add(Integer.valueOf(etb.Bi));
        hashSet.add(Integer.valueOf(etb.K6));
        hashSet.add(Integer.valueOf(etb.J6));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.sj));
        hashSet.add(Integer.valueOf(etb.zi));
        hashSet.add(Integer.valueOf(etb.A6));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.Z8));
        hashSet.add(Integer.valueOf(etb.X8));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.m6));
        hashSet.add(Integer.valueOf(etb.li));
        hashSet.add(Integer.valueOf(etb.e7));
        hashSet.add(Integer.valueOf(etb.f7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.x7));
        hashSet.add(Integer.valueOf(etb.t7));
        hashSet.add(Integer.valueOf(etb.w7));
        hashSet.add(Integer.valueOf(etb.be));
        hashSet.add(Integer.valueOf(etb.nd));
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
        bla blaVar;
        int closestTab = getClosestTab();
        bma bmaVar = this.L0;
        int i = -1;
        int i2 = bmaVar.P.get(bmaVar.n + (z ? 1 : -1), -1);
        fla flaVar = this.c0;
        if (flaVar != null) {
            if (t0(closestTab) || closestTab == 8) {
                aoc aocVar = flaVar.b;
                i = aocVar.c0.get(aocVar.G + (z ? 1 : -1), -1);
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
                if (zmaVar2 != null && zmaVar2.F == 13 && (blaVar = this.a0) != null) {
                    fr0 fr0Var = blaVar.n;
                    if (!z) {
                    }
                }
                zma zmaVar3 = zmaVarArr[0];
                cla claVar = this.b0;
                if (zmaVar3 != null && zmaVar3.F == 14 && claVar != null) {
                    fr0 fr0Var2 = claVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (zmaVar = zmaVarArr[0]) == null || zmaVar.F != 13) && ((claVar == null || !claVar.g()) && (flaVar == null || !flaVar.f))) {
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
        atb atbVar = this.I1;
        return atbVar != null ? atbVar.i(i) : etb.w0(null, i, false);
    }

    public final boolean d0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final void d1(cc9 cc9Var) {
        if (cc9Var instanceof zna) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (cc9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        nna nnaVar = this.Q;
        if (cc9Var == nnaVar) {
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
    @Override // kr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jla jlaVar;
        z77 z77Var;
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
        int i9 = or7.V;
        cc9 cc9Var = this.R;
        cc9 cc9Var2 = this.P;
        tna tnaVar = this.M;
        cc9 cc9Var3 = this.O;
        cc9 cc9Var4 = this.N;
        e eVar = this.y1;
        nna nnaVar = this.Q;
        lma lmaVar2 = this.K;
        long j = this.m1;
        zma[] zmaVarArr = this.n0;
        una[] unaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != unaVarArr[intValue3].p) {
                if (this.x1 == null || !unaVarArr[intValue3].a.isEmpty() || unaVarArr[intValue3].o || !J(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    cc9Var = lmaVar2;
                } else if (intValue3 == 1) {
                    cc9Var = cc9Var4;
                } else if (intValue3 == 2) {
                    cc9Var = cc9Var3;
                } else if (intValue3 == 3) {
                    cc9Var = tnaVar;
                } else if (intValue3 == 4) {
                    cc9Var = cc9Var2;
                } else if (intValue3 != 5) {
                    cc9Var = intValue3 == 15 ? nnaVar : null;
                }
                if (cc9Var != null) {
                    for (int i10 = 0; i10 < zmaVarArr.length; i10++) {
                        zma zmaVar = zmaVarArr[i10];
                        if (zmaVar != null && (jlaVar2 = zmaVar.h) != null && jlaVar2.getAdapter() == cc9Var) {
                            zmaVarArr[i10].h.G0();
                        }
                    }
                    cc9Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = bh3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                unaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                cc9Var = lmaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                cc9Var = cc9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                cc9Var = cc9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                cc9Var = tnaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                cc9Var = cc9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                cc9Var = nnaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                cc9Var = null;
            }
            int size2 = unaVarArr[i7].a.size();
            if (cc9Var != null) {
                i8 = cc9Var.b();
                if (cc9Var instanceof pb9) {
                    ((pb9) cc9Var).L();
                }
            } else {
                i8 = 0;
            }
            unaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    z77 z77Var2 = (z77) arrayList.get(size3);
                    if (unaVarArr[i7].a(z77Var2, i11, r13, B)) {
                        sparseBooleanArray.put(z77Var2.e1(), r13);
                        una unaVar = unaVarArr[i7];
                        int i12 = unaVar.m - r13;
                        unaVar.m = i12;
                        if (i12 < 0) {
                            unaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                unaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                una unaVar2 = unaVarArr[i7];
                if (unaVar2.l) {
                    unaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    z77 z77Var3 = (z77) arrayList.get(i13);
                    if (unaVarArr[i7].a(z77Var3, i11, r12, B)) {
                        sparseBooleanArray.put(z77Var3.e1(), true);
                        una unaVar3 = unaVarArr[i7];
                        int i14 = unaVar3.n - 1;
                        unaVar3.n = i14;
                        if (i14 < 0) {
                            unaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                una unaVar4 = unaVarArr[i7];
                if (unaVar4.o && unaVar4.a.size() > 0) {
                    una unaVar5 = unaVarArr[i7];
                    unaVar5.k = ((z77) unaVar5.a.get(0)).e1();
                }
                unaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                una unaVar6 = unaVarArr[i7];
                if (unaVar6.i[i11]) {
                    int size4 = unaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += unaVarArr[i7].m;
                    }
                    unaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                una unaVar7 = unaVarArr[i7];
                if (unaVar7.i[i11] && this.f1 != 0) {
                    unaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, unaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), unaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (cc9Var != null) {
                jla jlaVar4 = null;
                for (int i16 = 0; i16 < zmaVarArr.length; i16++) {
                    zma zmaVar2 = zmaVarArr[i16];
                    if (zmaVar2 != null && (jlaVar3 = zmaVar2.h) != null && jlaVar3.getAdapter() == cc9Var) {
                        jla jlaVar5 = zmaVarArr[i16].h;
                        jlaVar5.G0();
                        jlaVar4 = jlaVar5;
                    }
                }
                int b = cc9Var.b();
                if (cc9Var != lmaVar2) {
                    try {
                        cc9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (lmaVar2.b() == i8) {
                    gl.W3(jlaVar4);
                } else {
                    lmaVar2.f();
                }
                if (!unaVarArr[i15].a.isEmpty() || unaVarArr[i15].g) {
                    if (jlaVar4 != null && (cc9Var == lmaVar2 || b >= i8)) {
                        i(jlaVar4, i8, sparseBooleanArray);
                    }
                } else if (jlaVar4 != null) {
                    i(jlaVar4, i8, sparseBooleanArray);
                }
                if (jlaVar4 != null && !unaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (zmaVarArr[i17].F == 0) {
                                ((a86) jlaVar4.getLayoutManager()).g1(lmaVar2.L(0), 0);
                            }
                        }
                    } else {
                        e1();
                    }
                }
            }
            una unaVar8 = unaVarArr[i15];
            if (unaVar8.o) {
                if (unaVar8.a.size() == 0) {
                    H0(i15);
                } else {
                    unaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == or7.v) {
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
                        while (i19 < unaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (unaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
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
                        if (cc9Var4 != null) {
                            cc9Var4.f();
                        }
                        if (cc9Var3 != null) {
                            cc9Var3.f();
                        }
                        if (tnaVar != null) {
                            tnaVar.X(false);
                        }
                        if (cc9Var2 != null) {
                            cc9Var2.f();
                        }
                        if (nnaVar != null) {
                            nnaVar.f();
                        }
                        if (cc9Var != null) {
                            cc9Var.f();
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
                z77 z77Var4 = (z77) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (z77.n1(z77Var4.k) == null || z77Var4.l5()) {
                    i4 = i20;
                } else {
                    int h0 = nv6.h0(z77Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    una unaVar9 = unaVarArr[h0];
                    if (unaVar9.l) {
                        z = z4;
                        if (unaVar9.a(z77Var4, z77.B0(z77Var4.k) == j ? 0 : 1, true, B2)) {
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
                    cc9 cc9Var5 = i22 == 0 ? lmaVar2 : i22 == z6 ? cc9Var4 : i22 == 2 ? cc9Var3 : i22 == 3 ? tnaVar : i22 == 4 ? cc9Var2 : i22 == 5 ? cc9Var : i22 == 15 ? nnaVar : null;
                    if (cc9Var5 != null) {
                        cc9Var5.b();
                        lmaVar2.f();
                        cc9Var4.f();
                        cc9Var3.f();
                        tnaVar.X(false);
                        cc9Var2.f();
                        nnaVar.f();
                        cc9Var.f();
                    }
                    i21++;
                    z6 = true;
                }
                N1(z6);
                return;
            }
            return;
        }
        if (i == or7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (una unaVar10 : unaVarArr) {
                    unaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = or7.h2;
        int i25 = or7.f2;
        int i26 = or7.g2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((z77) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < zmaVarArr.length; i27++) {
                        int childCount = zmaVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = zmaVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof uja) {
                                uja ujaVar = (uja) childAt;
                                if (ujaVar.getMessage() != null) {
                                    ujaVar.g(false, true);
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
                        if (childAt2 instanceof uja) {
                            uja ujaVar2 = (uja) childAt2;
                            if (ujaVar2.getMessage() != null) {
                                ujaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == or7.A5) {
            xab xabVar = (xab) objArr[0];
            oma omaVar = this.f0;
            if (omaVar == null || xabVar != omaVar.s) {
                ala alaVar = this.h0;
                if (alaVar == null || xabVar != alaVar.s) {
                    Iterator it = this.m2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        eoa eoaVar = (eoa) it.next();
                        if (eoaVar.c.s == xabVar) {
                            i3 = eoaVar.a;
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
                if (P.b != (xabVar.g() > 0)) {
                    P.b = xabVar.g() > 0;
                    D1(P, true);
                }
            }
            if (P != null) {
                gl.q2(P.h);
                if (P.h.getLayoutManager() instanceof a86) {
                    ub9 ub9Var = P.h;
                    z(P, ub9Var, (a86) ub9Var.getLayoutManager());
                }
            }
            tma tmaVar = this.G1;
            if (tmaVar != null) {
                tmaVar.W();
                return;
            }
            return;
        }
        if (i == or7.y5) {
            for (zma zmaVar4 : zmaVarArr) {
                if (zmaVar4 != null && zmaVar4.h != null && j0(zmaVar4.F)) {
                    if (!l0() || zmaVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < zmaVar4.h.getChildCount(); i31++) {
                            View childAt3 = zmaVar4.h.getChildAt(i31);
                            if (childAt3 instanceof joa) {
                                joa joaVar = (joa) childAt3;
                                gn gnVar = joaVar.O;
                                if (!joaVar.e0 || (z77Var = joaVar.n) == null || (storyItem = z77Var.l) == null || (storyViews = storyItem.views) == null) {
                                    joaVar.M = false;
                                    gnVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    joaVar.M = i32 > 0;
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
        if (i == or7.g3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                N1(true);
                y();
                return;
            }
            return;
        }
        int i33 = or7.h3;
        qna qnaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                qnaVar.F(true);
                N1(true);
                y();
                S0();
                return;
            }
            return;
        }
        if (i == or7.r) {
            qnaVar.F(true);
            return;
        }
        if (i == or7.H3) {
            if (((Long) objArr[0]).longValue() == j) {
                N1(true);
                return;
            }
            return;
        }
        if (i == or7.Y3) {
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
        if (i == or7.f1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < zmaVarArr.length; i35++) {
                if (zmaVarArr[i35].h.getAdapter() == nnaVar) {
                    jla jlaVar6 = zmaVarArr[i35].h;
                    ArrayList arrayList6 = nnaVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        z77 z77Var5 = (z77) arrayList6.get(i36);
                        if (z77Var5 != null && z77Var5.D1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = z77Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                z77.c6(tL_messageMediaPoll, pollResults);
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
        addView(view, Math.max(indexOfChild(zmaVarArr[0]), indexOfChild(zmaVarArr[1])) + 1, vxe.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean e0() {
        SparseArray[] sparseArrayArr;
        z77 z77Var;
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
                if (num.intValue() > 0 && (z77Var = (z77) sparseArrayArr[i].get(num.intValue())) != null && (message = z77Var.k) != null && message.noforwards) {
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
                    if (childAt instanceof joa) {
                        joa joaVar = (joa) childAt;
                        int messageId = joaVar.getMessageId();
                        i4 = joaVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof yja) {
                        yja yjaVar = (yja) childAt;
                        int e1 = yjaVar.getMessage().e1();
                        i4 = yjaVar.getTop();
                        i3 = e1;
                    }
                    if (childAt instanceof uja) {
                        uja ujaVar = (uja) childAt;
                        i3 = ujaVar.getMessage().e1();
                        i4 = ujaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = zmaVarArr[i2].F;
                    int i7 = -1;
                    if (j0(i6)) {
                        coa v1 = v1(i6);
                        if (v1 != null && v1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= v1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((z77) v1.s.i.get(i8)).e1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        una[] unaVarArr = this.w1;
                        if (i6 < unaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= unaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((z77) unaVarArr[i6].a.get(i9)).e1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = unaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((a86) jlaVar.getLayoutManager()).g1(i, (-zmaVarArr[i2].h.getPaddingTop()) + i4);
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
                spannableStringBuilder.append((CharSequence) ue6.M0(2131746419, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.a2.setSpan(new zn2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.a2.append((CharSequence) "  ").append((CharSequence) ue6.M0(2131744456, null));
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
        String p = j > 0 ? rgc.p(fg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : ae2.K(fg7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        rw6.v(sb, fg7.s1(eVar.getCurrentAccount()).N2, "/", p, "/a/");
        sb.append(i);
        dnaVar.e0(R.drawable.media_share, new sr9((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 19), ue6.M0(2131744435, null), false, true);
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
            aoc aocVar = flaVar.b;
            if (t0(i)) {
                aocVar.g(f, s1(i));
            } else if (i == 8) {
                aocVar.g(f, 0);
            }
        }
    }

    public SparseArray<z77> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        zma zmaVar;
        zma zmaVar2;
        xab xabVar;
        xab xabVar2;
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
                coa v1 = v1(zmaVarArr[0].F);
                if (i == 8 || (v1 != null && (xabVar2 = v1.s) != null && xabVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                coa v12 = v1(i2);
                if (i2 != 8 && (v12 == null || (xabVar = v12.s) == null || xabVar.g() <= 0)) {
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

    public ub9 getCurrentListView() {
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

    public w69 getSearchOptionsItem() {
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

    public ArrayList<eub> getThemeDescriptions() {
        ArrayList<eub> arrayList = new ArrayList<>();
        arrayList.add(new eub(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.z6));
        int i = etb.z8;
        arrayList.add(new eub(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        r7 r7Var = this.x0;
        if (r7Var != null) {
            arrayList.add(new eub(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        }
        r7 r7Var2 = this.w0;
        if (r7Var2 != null) {
            arrayList.add(new eub(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = etb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new eub(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (dub) null, i2));
        arrayList.add(new eub(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        arrayList.add(new eub(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (dub) null, etb.xi));
        bma bmaVar = this.L0;
        arrayList.add(new eub(bmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.wi));
        arrayList.add(new eub(bmaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.vi));
        arrayList.add(new eub(bmaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.yi));
        xla xlaVar = this.U0;
        if (xlaVar != null) {
            arrayList.add(new eub(xlaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (dub) null, etb.v7));
            arrayList.add(new eub(xlaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (dub) null, etb.u7));
            arrayList.add(new eub(xlaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (dub) null, etb.y7));
            arrayList.add(new eub(xlaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (dub) null, etb.A7));
        }
        final int i3 = 0;
        while (true) {
            zma[] zmaVarArr = this.n0;
            if (i3 >= zmaVarArr.length) {
                return arrayList;
            }
            dub dubVar = new dub() { // from class: qka
                @Override // dub
                public final void b() {
                    zma[] zmaVarArr2 = foa.this.n0;
                    int i4 = i3;
                    jla jlaVar = zmaVarArr2[i4].h;
                    if (jlaVar != null) {
                        int childCount = jlaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = zmaVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof koa) {
                                koa koaVar = (koa) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    koaVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof uz8) {
                                ((uz8) childAt).z(0);
                            } else if (childAt instanceof agc) {
                                ((agc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // dub
                public final void a(float f) {
                }
            };
            arrayList.add(new eub(zmaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.s8));
            arrayList.add(new eub(zmaVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.i6));
            arrayList.add(new eub(zmaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.c7));
            int i4 = etb.h6;
            arrayList.add(new eub(zmaVarArr[i3].h, 0, new Class[]{zd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dub) null, i4));
            arrayList.add(new eub(zmaVarArr[i3].h, 0, new Class[]{agc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, dubVar, etb.n6));
            arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dubVar, etb.O7));
            arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dubVar, etb.P7));
            arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dubVar, etb.Q7));
            arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dubVar, etb.R7));
            arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dubVar, etb.S7));
            arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dubVar, etb.T7));
            arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dubVar, etb.U7));
            int i5 = etb.i7;
            arrayList.add(new eub(zmaVarArr[i3].h, TLObject.FLAG_13, new Class[]{yja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i5));
            int i6 = etb.k7;
            arrayList.add(new eub(zmaVarArr[i3].h, TLObject.FLAG_14, new Class[]{yja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i6));
            arrayList.add(new eub(zmaVarArr[i3].h, 8, new Class[]{yja.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (dub) null, etb.qj));
            arrayList.add(new eub(zmaVarArr[i3].h, 0, new Class[]{zd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dub) null, i4));
            arrayList.add(new eub(zmaVarArr[i3].h, TLObject.FLAG_13, new Class[]{uja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i5));
            arrayList.add(new eub(zmaVarArr[i3].h, TLObject.FLAG_14, new Class[]{uja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i6));
            arrayList.add(new eub(zmaVarArr[i3].h, TLObject.FLAG_13, new Class[]{bka.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i5));
            arrayList.add(new eub(zmaVarArr[i3].h, TLObject.FLAG_14, new Class[]{bka.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i6));
            arrayList.add(new eub(zmaVarArr[i3].h, TLObject.FLAG_13, new Class[]{koa.class}, (Paint) null, (Drawable[]) null, dubVar, i5));
            arrayList.add(new eub(zmaVarArr[i3].h, TLObject.FLAG_14, new Class[]{koa.class}, (Paint) null, (Drawable[]) null, dubVar, i6));
            arrayList.add(new eub(zmaVarArr[i3].h, 0, new Class[]{zx2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (dub) null, etb.Ci));
            arrayList.add(new eub(zmaVarArr[i3].h, TLObject.FLAG_13, new Class[]{zx2.class}, (Paint) null, (Drawable[]) null, dubVar, i5));
            arrayList.add(new eub(zmaVarArr[i3].h, TLObject.FLAG_14, new Class[]{zx2.class}, (Paint) null, (Drawable[]) null, dubVar, i6));
            arrayList.add(new eub(zmaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (dub) null, etb.b7));
            arrayList.add(new eub(zmaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.G6));
            arrayList.add(new eub(zmaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.y6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.p2;
    }

    public final void h(dna dnaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = dnaVar.e0(R.drawable.msg_zoomin, new Runnable(this) { // from class: oka
            public final /* synthetic */ foa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                foa foaVar = this.b;
                switch (b2) {
                    case 0:
                        foaVar.O1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        foaVar.P1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, ue6.M0(2131748396, null), false, false);
        final byte b2 = 1;
        viewArr[1] = dnaVar.e0(R.drawable.msg_zoomout, new Runnable(this) { // from class: oka
            public final /* synthetic */ foa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                foa foaVar = this.b;
                switch (b22) {
                    case 0:
                        foaVar.O1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        foaVar.P1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, ue6.M0(2131748395, null), false, false);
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
            if (childAt instanceof rm4) {
                view = childAt;
            }
        }
        if (view != null) {
            jlaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new gma(this, jlaVar, sparseBooleanArray, (rm4) view, i));
    }

    public boolean i0() {
        return !(this instanceof qh5);
    }

    public final void i1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.c2 = true;
        this.d2 = i;
        this.e2 = i2;
        this.f2 = i3;
        this.b2 = i4;
        n();
        cla claVar = this.b0;
        if (claVar != null) {
            if (claVar.M != i2 || claVar.N != i3) {
                claVar.M = i2;
                claVar.N = i3;
                claVar.setClipChildren(i2 == 0 && i3 == 0);
                claVar.h.setClipChildren(i2 == 0 && i3 == 0);
                claVar.n();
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
                    gl.K(zmaVar.h, new ika(zmaVar, paddingTop2, b));
                }
                zmaVar.w.setPadding(0, i, 0, i4);
                mma mmaVar = this.W;
                if (mmaVar != null && mmaVar.getParent() == zmaVar) {
                    k1(gl.M(56.0f) + i, mmaVar);
                }
                bla blaVar = this.a0;
                if (blaVar != null && blaVar.getParent() == zmaVar) {
                    k1(i, blaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void j(boolean z) {
        w69 w69Var = this.v0;
        if (w69Var == null || this.Z1 == z) {
            return;
        }
        this.Z1 = z;
        if (z || w69Var.getAnimatedDrawable().b0 >= 20) {
            w69Var.getAnimatedDrawable().K(this.Z1 ? 50 : 100);
        } else {
            w69Var.getAnimatedDrawable().K(0);
        }
        w69Var.getAnimatedDrawable().start();
    }

    public final void j1(int i, boolean z) {
        this.D0.a(i, z);
        lqa lqaVar = this.I;
        if (lqaVar != null) {
            lqaVar.Z(i, z);
        }
    }

    @Override // pg3
    public final void k(tg3 tg3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(tg3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        ohb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = tg3Var.getDialogId();
        mbb a = mbb.a((ub9) tg3Var.getParent());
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
            lqa lqaVar = this.I;
            if (lqaVar != null) {
                if (z) {
                    M1();
                    lqaVar.g0();
                } else {
                    lqaVar.M();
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
            this.R1.addListener(new d6a((byte) 2, this, z));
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
        una[] unaVarArr = this.w1;
        if (z && (P = P(0)) != null) {
            ArrayList arrayList = unaVarArr[0].e;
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
                    x81 x81Var = new x81(unaVarArr[0].q, i2, bundle);
                    x81Var.N = new ru8(this, (byte) 12);
                    this.y1.presentFragment(x81Var);
                }
            }
        }
        i2 = 0;
        if (i != 9) {
        }
        x81 x81Var2 = new x81(unaVarArr[0].q, i2, bundle);
        x81Var2.N = new ru8(this, (byte) 12);
        this.y1.presentFragment(x81Var2);
    }

    public final boolean o0() {
        cla claVar = this.b0;
        if (claVar != null && claVar.g()) {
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
        eoa t1 = t1(i);
        zma P = P(t1.a);
        if (P == null) {
            return;
        }
        jla jlaVar = P.h;
        for (int i2 = 0; i2 < jlaVar.getChildCount(); i2++) {
            View childAt = jlaVar.getChildAt(i2);
            if (childAt instanceof joa) {
                ((joa) childAt).l(true, true);
            }
        }
        doa doaVar = t1.c;
        if (doaVar != null && !doaVar.y) {
            doaVar.y = true;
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
        foa foaVar;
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
                foaVar = this;
                i3 = i;
            } else if (childAt instanceof zma) {
                foaVar = this;
                i3 = i;
                foaVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                jla jlaVar = ((zma) childAt).h;
                jlaVar.setPadding(0, jlaVar.f3, 0, jlaVar.g3);
            } else {
                foaVar = this;
                i3 = i;
                i4 = i2;
                foaVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = foaVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = foaVar;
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
                    kj5 kj5Var = this.H1;
                    if (kj5Var != null) {
                        kj5Var.f(true);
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
        return i == 7 ? this.G1.Y() : (q0() || i == 0 || j0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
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
        return !(this instanceof qh5);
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
                ofFloat.addUpdateListener(new nia(this, b));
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
                this.i1.setDuration(Math.max(or7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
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
        eoa u1 = u1(i);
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
                    una[] unaVarArr = this.w1;
                    if (i >= unaVarArr.length) {
                        break;
                    }
                    if (unaVarArr[i].b[1].size() == 0) {
                        una unaVar = unaVarArr[i];
                        unaVar.j[1] = this.g1.migrated_from_max_id;
                        unaVar.i[1] = false;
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

    public void setForwardRestrictedHint(kj5 kj5Var) {
        this.H1 = kj5Var;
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

    public void setPagesGlassEngine(j15 j15Var) {
        this.h2 = j15Var;
        cla claVar = this.b0;
        if (claVar != null) {
            claVar.setGlassEngine(j15Var);
        }
        for (zma zmaVar : this.n0) {
            if (zmaVar != null) {
                zmaVar.h.setCaptureSectionsDecoratorAllowed(true);
                j15Var.b(zmaVar.h);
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
        bla blaVar = this.a0;
        if (blaVar != null) {
            blaVar.setVisibleHeight(i);
        }
        cla claVar = this.b0;
        if (claVar != null) {
            claVar.setVisibleHeight(i);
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

    public final eoa t1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.m2;
        eoa eoaVar = (eoa) hashMap.get(valueOf);
        if (eoaVar != null) {
            return eoaVar;
        }
        eoa eoaVar2 = new eoa(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), eoaVar2);
        this.n2.put(Integer.valueOf(eoaVar2.a), Integer.valueOf(i));
        return eoaVar2;
    }

    public final boolean u0() {
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || t0(getClosestTab())) && this.F1)) {
            return false;
        }
        cla claVar = this.b0;
        if (claVar != null && claVar.g()) {
            return false;
        }
        fla flaVar = this.c0;
        return ((flaVar != null && flaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final eoa u1(int i) {
        Integer num = (Integer) this.n2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (eoa) this.m2.get(num);
    }

    @Override // xsb
    public final void updateColors() {
        try {
            this.J1.a(c0(etb.d6));
            qd0 qd0Var = this.G0;
            if (qd0Var != null) {
                qd0Var.a(c0(etb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(etb.y8));
            }
            B1();
            invalidate();
            for (zma zmaVar : this.n0) {
                if (zmaVar != null && zmaVar.M) {
                    zmaVar.invalidate();
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void v(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        bla blaVar;
        mma mmaVar;
        cla claVar;
        zma[] zmaVarArr = this.n0;
        int length = zmaVarArr.length;
        for (int i = 0; i < length; i++) {
            zma zmaVar = zmaVarArr[i];
            if (zmaVar != null && zmaVar.getVisibility() == 0) {
                if (zmaVar.P != null) {
                    RectF rectF2 = this.j2;
                    if (eoc.c(zmaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        zmaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (zmaVar.F == 14 && (claVar = this.b0) != null && claVar.getParent() == zmaVar) {
                    for (View view : claVar.h.getViewPages()) {
                        if ((view instanceof ty8) && view.getVisibility() == 0) {
                            va vaVar = ((ty8) view).f;
                            fl0.a(vaVar, canvas, rectF, vaVar, viewGroup);
                        }
                    }
                } else {
                    ub9 currentListView = (zmaVar.F == 12 && (mmaVar = this.W) != null && mmaVar.getParent() == zmaVar) ? mmaVar.a.A0 : (zmaVar.F == 13 && (blaVar = this.a0) != null && blaVar.getParent() == zmaVar) ? blaVar.getCurrentListView() : zmaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        fl0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final void v0(int i, int i2, int i3, boolean z) {
        una[] unaVarArr = this.w1;
        unaVarArr[i].a.clear();
        unaVarArr[i].b[0].clear();
        unaVarArr[i].b[1].clear();
        una unaVar = unaVarArr[i];
        unaVar.j[0] = i2;
        unaVar.i[0] = false;
        unaVar.l = false;
        unaVar.m = i3;
        unaVar.n = (unaVar.e() - i3) - 1;
        una unaVar2 = unaVarArr[i];
        if (unaVar2.n < 0) {
            unaVar2.n = 0;
        }
        unaVar2.k = i2;
        unaVar2.o = true;
        unaVar2.g = false;
        unaVar2.p++;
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
                zmaVar.x.g1(Math.min(unaVarArr[i].e() - 1, unaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final coa v1(int i) {
        eoa u1;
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
        getStoriesController().q(this.m1, str, new yka(this, (byte) 0));
    }

    public final coa w1(int i) {
        eoa u1;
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
        foa foaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        zma P = P(0);
        if (P != null && P.getMeasuredHeight() > 0 && P.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(P.getMeasuredWidth(), P.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                zd4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                P.h.draw(new Canvas(bitmap2));
                View view = new View(P.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                P.addView(view);
                foaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new o12(foaVar, view, P, bitmap2, (byte) 5)).start();
                P.h.setAlpha(0.0f);
                P.h.animate().alpha(1.0f).setUpdateListener(new nia(P, (byte) 2)).setDuration(200L).start();
                xna xnaVar = foaVar.x1;
                int[] iArr = xnaVar.c;
                arrayList = xnaVar.n[0].a;
                una[] unaVarArr = foaVar.w1;
                una unaVar = unaVarArr[0];
                int[] iArr2 = unaVar.f;
                iArr2[1] = 0;
                b = unaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                unaVar.h = false;
                long j = foaVar.m1;
                foaVar.v0(0, !bh3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                foaVar.G0(false);
                foaVar.G1.W();
                boolean B = bh3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    z77 z77Var = (z77) arrayList.get(i);
                    una unaVar2 = unaVarArr[0];
                    byte b2 = unaVar2.q;
                    if (b2 == 0) {
                        unaVar2.a(z77Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (z77.R3(z77Var.k)) {
                            unaVarArr[0].a(z77Var, 0, false, B);
                        }
                    } else if (!z77.R3(z77Var.k)) {
                        unaVarArr[0].a(z77Var, 0, false, B);
                    }
                }
            }
        }
        foaVar = this;
        xna xnaVar2 = foaVar.x1;
        int[] iArr3 = xnaVar2.c;
        arrayList = xnaVar2.n[0].a;
        una[] unaVarArr2 = foaVar.w1;
        una unaVar3 = unaVarArr2[0];
        int[] iArr22 = unaVar3.f;
        iArr22[1] = 0;
        b = unaVar3.q;
        if (b != 0) {
        }
        unaVar3.h = false;
        long j2 = foaVar.m1;
        foaVar.v0(0, !bh3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        foaVar.G0(false);
        foaVar.G1.W();
        boolean B2 = bh3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final void x0(TL_stories.StoryItem storyItem, yab yabVar) {
        getStoriesController().b(yabVar.a, this.m1, storyItem);
        gl.e3(new vba((Object) this, (Object) yabVar, (byte) 10), 100L);
    }

    public final int x1(cc9 cc9Var) {
        if (cc9Var == this.f0) {
            return 8;
        }
        if (cc9Var == this.h0) {
            return 9;
        }
        for (eoa eoaVar : this.m2.values()) {
            if (eoaVar.c == cc9Var) {
                return eoaVar.a;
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
        getStoriesController().q(this.m1, str, new zv9(this, storyItem, (byte) 7));
    }

    public final int y1(cc9 cc9Var) {
        if (cc9Var == this.g0) {
            return 8;
        }
        if (cc9Var == this.i0) {
            return 9;
        }
        for (eoa eoaVar : this.m2.values()) {
            if (eoaVar.d == cc9Var) {
                return eoaVar.a;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(zma zmaVar, ub9 ub9Var, a86 a86Var) {
        int i;
        byte b;
        boolean[] zArr;
        zc9 L;
        jla jlaVar;
        xab xabVar;
        if (this.r1 || this.N1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (ub9Var.getFastScroll() == null || !ub9Var.getFastScroll().n || currentTimeMillis - zmaVar.a >= 300) {
            zmaVar.a = currentTimeMillis;
            if (this.Y0 && this.X0 && zmaVar.F != 11) {
                return;
            }
            byte b2 = 7;
            if (zmaVar.F != 7) {
                int K0 = a86Var.K0();
                int abs = K0 == -1 ? 0 : Math.abs(a86Var.M0() - K0) + 1;
                int b3 = ub9Var.getAdapter() == null ? 0 : ub9Var.getAdapter().b();
                int i2 = zmaVar.F;
                int[] iArr = this.p1;
                una[] unaVarArr = this.w1;
                if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 4) {
                    b3 = unaVarArr[i2].d() + unaVarArr[i2].a.size();
                    una unaVar = unaVarArr[i2];
                    if (unaVar.h && unaVar.e.size() > 2 && zmaVar.F == 0 && unaVarArr[i2].a.size() != 0) {
                        float f = i2 == 0 ? iArr[0] : 1;
                        int measuredHeight = (int) ((ub9Var.getMeasuredHeight() / (ub9Var.getMeasuredWidth() / f)) * f * 1.5f);
                        if (measuredHeight < 100) {
                            measuredHeight = 100;
                        }
                        if (measuredHeight < ((ena) unaVarArr[i2].e.get(1)).b) {
                            measuredHeight = ((ena) unaVarArr[i2].e.get(1)).b;
                        }
                        if ((K0 > b3 && K0 - b3 > measuredHeight) || ((i = K0 + abs) < unaVarArr[i2].m && unaVarArr[0].m - i > measuredHeight)) {
                            z39 z39Var = new z39(this, i2, ub9Var, b2);
                            this.N1 = z39Var;
                            gl.d3(z39Var);
                            return;
                        }
                    }
                }
                int i3 = zmaVar.F;
                if (i3 != 7) {
                    boolean j0 = j0(i3);
                    int i4 = zmaVar.F;
                    if (j0) {
                        coa v1 = v1(i4);
                        if (v1 == null || (xabVar = v1.s) == null || K0 + abs <= xabVar.i() - iArr[1]) {
                            return;
                        }
                        v1.P();
                        return;
                    }
                    byte b4 = 6;
                    if (i4 == 6) {
                        if (abs > 0) {
                            sma smaVar = this.S;
                            boolean z = smaVar.h;
                            ArrayList arrayList = smaVar.d;
                            if (z || smaVar.e || arrayList.isEmpty() || K0 + abs < b3 - 5) {
                                return;
                            }
                            smaVar.E(((TLRPC.Chat) m00.g(1, arrayList)).id);
                            return;
                        }
                        return;
                    }
                    e eVar = this.y1;
                    if (i4 == 11) {
                        int i5 = 0;
                        int i6 = -1;
                        while (true) {
                            int childCount = zmaVar.h.getChildCount();
                            jlaVar = zmaVar.h;
                            if (i5 >= childCount) {
                                break;
                            }
                            View childAt = jlaVar.getChildAt(i5);
                            zmaVar.h.getClass();
                            i6 = Math.max(RecyclerView.S(childAt), i6);
                            i5++;
                        }
                        cc9 adapter = jlaVar.getAdapter();
                        rna rnaVar = this.V;
                        int i7 = i6 + 1;
                        if (adapter != rnaVar) {
                            if (i7 >= eVar.getMessagesController().F1().i.size()) {
                                eVar.getMessagesController().F1().g(false);
                                return;
                            }
                            return;
                        } else {
                            if (i7 < rnaVar.h.size() + rnaVar.e.size() || rnaVar.s || rnaVar.r) {
                                return;
                            }
                            rnaVar.r = true;
                            rnaVar.F();
                            return;
                        }
                    }
                    if (i4 == 10 || i4 == 12 || i4 == 13 || i4 == 14) {
                        return;
                    }
                    int i8 = i4 == 0 ? 3 : i4 == 5 ? 10 : 6;
                    int i9 = i4 == 15 ? 8 : i4;
                    if (abs + K0 > b3 - i8 || unaVarArr[i9].o) {
                        una unaVar2 = unaVarArr[i9];
                        if (!unaVar2.g) {
                            if (i4 == 0) {
                                byte b5 = unaVarArr[0].q;
                                if (b5 != 1) {
                                    if (b5 != 2) {
                                        b = 0;
                                        zArr = unaVar2.i;
                                        if (zArr[0]) {
                                            unaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.m1, 50, unaVarArr[i9].j[0], 0, b, this.G, 1, eVar.getClassGuid(), unaVarArr[i9].p, null, null);
                                        } else if (this.f1 != 0 && !zArr[1]) {
                                            unaVar2.g = true;
                                            eVar.getMediaDataController().Q0(this.f1, 50, unaVarArr[i9].j[1], 0, b, this.G, 1, eVar.getClassGuid(), unaVarArr[i9].p, null, null);
                                        }
                                    }
                                    b = b2;
                                    zArr = unaVar2.i;
                                    if (zArr[0]) {
                                    }
                                }
                                b = b4;
                                zArr = unaVar2.i;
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
                                zArr = unaVar2.i;
                                if (zArr[0]) {
                                }
                            }
                        }
                    }
                    int i10 = unaVarArr[i9].m;
                    if (i9 == 0) {
                        i10 = this.K.L(0);
                    }
                    if (K0 - i10 < i8 + 1) {
                        una unaVar3 = unaVarArr[i9];
                        if (!unaVar3.g && !unaVar3.l && !unaVar3.o) {
                            H0(zmaVar.F);
                        }
                    }
                    zma zmaVar2 = this.n0[0];
                    if (zmaVar2.h == ub9Var) {
                        int i11 = zmaVar2.F;
                        if ((i11 != 0 && i11 != 5) || K0 == -1 || (L = ub9Var.L(K0)) == null) {
                            return;
                        }
                        int i12 = L.f;
                        if (i12 == 0 || i12 == 12) {
                            View view = L.a;
                            boolean z2 = view instanceof koa;
                            rl1 rl1Var = this.N0;
                            if (!z2) {
                                if (view instanceof zx2) {
                                    rl1Var.h0(((zx2) view).getDate(), false, true);
                                }
                            } else {
                                koa koaVar = (koa) view;
                                z77 z77Var = koaVar.e <= 0 ? null : koaVar.b[0];
                                if (z77Var != null) {
                                    rl1Var.h0(z77Var.k.date, false, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void z0(HashSet hashSet, TL_stories.StoryItem storyItem, hx5 hx5Var, yab yabVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(yabVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(yabVar.a, j, storyItem);
            a0 = ue6.a0(null, null, 2131744378, yabVar.b);
        } else {
            ebb storiesController = getStoriesController();
            int i = yabVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = ue6.a0(null, null, 2131744138, yabVar.b);
        }
        p31.b0(this.y1).Q(R.raw.contact_check, 36, gl.T2(a0)).j();
        hx5Var.v();
    }

    public final void z1(boolean z) {
        zma[] zmaVarArr;
        zma[] zmaVarArr2;
        r7 r7Var;
        rc9 rc9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        rc9 rc9Var2;
        int i;
        int i2;
        int i3;
        boolean z5;
        rc9 rc9Var3;
        int i4;
        int i5;
        boolean z6;
        rc9 rc9Var4;
        cla claVar = this.b0;
        if (claVar != null) {
            claVar.i();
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
        cc9 adapter = zmaVarArr[z ? 1 : 0].h.getAdapter();
        cc9 cc9Var = this.f0;
        nx5 nx5Var = this.e0;
        if (adapter == cc9Var) {
            nx5Var.h(null);
        }
        boolean z7 = this.Y0;
        lqa lqaVar = this.I;
        tma tmaVar = this.G1;
        a aVar = this.H;
        nna nnaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i7 = 100;
        if (z7 && this.X0) {
            zma zmaVar = zmaVarArr[z ? 1 : 0];
            if (zmaVar.f == null) {
                zmaVar.f = new rc9();
            }
            zma zmaVar2 = zmaVarArr[z ? 1 : 0];
            rc9 rc9Var5 = zmaVar2.f;
            rna rnaVar = this.V;
            xma xmaVar = this.m0;
            bna bnaVar = this.k0;
            bna bnaVar2 = this.l0;
            bna bnaVar3 = this.j0;
            if (z) {
                int i8 = zmaVar2.F;
                if (i8 != 0) {
                    rc9Var4 = rc9Var5;
                    if (i8 != 2 && i8 != 5 && i8 != 6 && (i8 != 7 || tmaVar.Y())) {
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
                            if (rnaVar != null) {
                                rnaVar.E(this.Z0, obj);
                                if (adapter != rnaVar) {
                                    d1(adapter);
                                    zmaVarArr[z ? 1 : 0].h.setAdapter(rnaVar);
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
            rc9Var4 = rc9Var5;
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
                    if (adapter != rnaVar) {
                        d1(adapter);
                        zmaVarArr[z ? 1 : 0].h.setAdapter(rnaVar);
                    }
                    rnaVar.f();
                }
            }
            zmaVarArr2 = zmaVarArr;
            r7Var = r7Var2;
            rc9Var3 = rc9Var4;
            i = 4;
            z4 = false;
            z5 = false;
            i3 = 8;
        } else {
            zma zmaVar3 = zmaVarArr[z ? 1 : 0];
            if (zmaVar3.e == null) {
                zmaVar3.e = new rc9();
            }
            zma zmaVar4 = zmaVarArr[z ? 1 : 0];
            rc9 rc9Var6 = zmaVar4.e;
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
            cc9 cc9Var2 = this.N;
            sma smaVar = this.S;
            qna qnaVar = this.U;
            View view = this.a0;
            mma mmaVar = this.W;
            r7Var = r7Var2;
            una[] unaVarArr = this.w1;
            if (i12 == 0) {
                cc9 cc9Var3 = this.K;
                if (adapter != cc9Var3) {
                    d1(adapter);
                    zmaVarArr2[z ? 1 : 0].h.setAdapter(cc9Var3);
                }
                int i13 = -gl.M(1.0f);
                layoutParams.rightMargin = i13;
                layoutParams.leftMargin = i13;
                una unaVar = unaVarArr[0];
                boolean z8 = unaVar.h && !unaVar.e.isEmpty();
                i7 = iArr[0];
                zmaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                rc9Var = unaVarArr[0].x;
                z4 = z8;
                z2 = false;
            } else {
                if (i12 == 1) {
                    una unaVar2 = unaVarArr[1];
                    z3 = unaVar2.h && !unaVar2.e.isEmpty();
                    if (adapter != cc9Var2) {
                        d1(adapter);
                        zmaVarArr2[z ? 1 : 0].h.setAdapter(cc9Var2);
                    }
                } else if (i12 == 2) {
                    una unaVar3 = unaVarArr[2];
                    z3 = unaVar3.h && !unaVar3.e.isEmpty();
                    cc9 cc9Var4 = this.O;
                    if (adapter != cc9Var4) {
                        d1(adapter);
                        zmaVarArr2[z ? 1 : 0].h.setAdapter(cc9Var4);
                    }
                } else {
                    if (i12 == 3) {
                        cc9 cc9Var5 = this.M;
                        if (adapter != cc9Var5) {
                            d1(adapter);
                            zmaVarArr2[z ? 1 : 0].h.setAdapter(cc9Var5);
                        }
                    } else if (i12 == 4) {
                        una unaVar4 = unaVarArr[4];
                        z3 = unaVar4.h && !unaVar4.e.isEmpty();
                        cc9 cc9Var6 = this.P;
                        if (adapter != cc9Var6) {
                            d1(adapter);
                            zmaVarArr2[z ? 1 : 0].h.setAdapter(cc9Var6);
                        }
                    } else {
                        if (i12 == 5) {
                            cc9 cc9Var7 = this.R;
                            if (adapter != cc9Var7) {
                                d1(adapter);
                                zmaVarArr2[z ? 1 : 0].h.setAdapter(cc9Var7);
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
                            cc9 cc9Var8 = this.d0;
                            if (adapter != cc9Var8) {
                                d1(adapter);
                                zmaVarArr2[z ? 1 : 0].h.setAdapter(cc9Var8);
                            }
                        } else if (j0(i12)) {
                            cc9 v1 = v1(zmaVarArr2[z ? 1 : 0].F);
                            if (adapter != v1) {
                                d1(adapter);
                                zmaVarArr2[z ? 1 : 0].h.setAdapter(v1);
                                zmaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            zma zmaVar6 = zmaVarArr2[z ? 1 : 0];
                            if (zmaVar6.F != 9) {
                                nx5Var.h(zmaVar6.h);
                            }
                            i7 = iArr[1];
                        } else {
                            int i14 = zmaVarArr2[z ? 1 : 0].F;
                            if (i14 == 10) {
                                cc9 cc9Var9 = this.T;
                                if (adapter != cc9Var9) {
                                    d1(adapter);
                                    zmaVarArr2[z ? 1 : 0].h.setAdapter(cc9Var9);
                                }
                            } else if (i14 == 11) {
                                if (adapter != qnaVar) {
                                    d1(adapter);
                                    zmaVarArr2[z ? 1 : 0].h.setAdapter(qnaVar);
                                    nx5 nx5Var2 = qnaVar.w;
                                    jla jlaVar6 = zmaVarArr2[z ? 1 : 0].h;
                                    qnaVar.s = jlaVar6;
                                    nx5Var2.h(jlaVar6);
                                }
                                rc9Var = qnaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i14 == 12) {
                                if (adapter != null) {
                                    d1(adapter);
                                    zmaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (mmaVar.getParent() != zmaVarArr2[z ? 1 : 0]) {
                                    gl.C2(mmaVar);
                                    zmaVarArr2[z ? 1 : 0].addView(mmaVar, vxe.d(-1, -1.0f, or7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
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
                                if (claVar != null && claVar.getParent() != zmaVarArr2[z ? 1 : 0]) {
                                    gl.C2(claVar);
                                    zmaVarArr2[z ? 1 : 0].addView(claVar);
                                    zmaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        rc9Var = rc9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    rc9Var = rc9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                rc9Var = rc9Var6;
                z2 = true;
            }
            I1(zmaVarArr2[z ? 1 : 0]);
            if (z2) {
                zmaVarArr2[z ? 1 : 0].h.setSections(false);
                rc9Var2 = rc9Var;
            } else {
                jla jlaVar7 = zmaVarArr2[z ? 1 : 0].h;
                jlaVar7.getClass();
                rc9Var2 = rc9Var;
                cub.l(jlaVar7, 20, etb.i6, jlaVar7.o2);
                jlaVar7.U2 = false;
                jlaVar7.I2 = null;
                jlaVar7.J2 = null;
                jlaVar7.M2 = 0.0f;
                jlaVar7.N2 = null;
                jlaVar7.O2 = null;
                jlaVar7.K2 = null;
                gb9 gb9Var = jlaVar7.H2;
                if (gb9Var != null) {
                    jlaVar7.t0(gb9Var);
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
                if (qnaVar != null && zmaVarArr2[z ? 1 : 0].h == qnaVar.s) {
                    nx5 nx5Var3 = qnaVar.w;
                    qnaVar.s = null;
                    nx5Var3.h(null);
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
            if (claVar != null && zmaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = claVar.getParent();
                zma zmaVar9 = zmaVarArr2[z ? 1 : 0];
                if (parent2 == zmaVar9) {
                    zmaVar9.removeView(claVar);
                }
            }
            int i16 = zmaVarArr2[z ? 1 : 0].F;
            if (i16 == 0 || i16 == 11 || j0(i16) || (i4 = zmaVarArr2[z ? 1 : 0].F) == 2 || i4 == 5 || i4 == 6 || ((i4 == 7 && !tmaVar.Y()) || (i5 = zmaVarArr2[z ? 1 : 0].F) == 10 || i5 == 13 || i5 == 14)) {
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
                    if (!(lqaVar != null ? lqaVar.N : aVar.o0)) {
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
                    coa v12 = v1(zmaVarArr2[z ? 1 : 0].F);
                    if (v12 != null) {
                        xab xabVar = v12.s;
                        v12.P();
                        zmaVarArr2[z ? 1 : 0].w.e(xabVar != null && (xabVar.k() || (d0() && xabVar.g() > 0)), z);
                        z4 = (xabVar == null || xabVar.g() <= 0 || q0()) ? false : true;
                    }
                } else {
                    int i18 = zmaVarArr2[z ? 1 : 0].F;
                    if (i18 != 10 && i18 != 11 && i18 != 12 && i18 != 13 && i18 != 14) {
                        if (i18 == 15) {
                            i18 = 8;
                        }
                        una unaVar5 = unaVarArr[i18];
                        if (!unaVar5.g && !unaVar5.i[0] && unaVar5.a.isEmpty()) {
                            unaVarArr[i18].g = true;
                            cc9Var2.f();
                            if (i18 == 0) {
                                byte b = unaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), unaVarArr[i2].p, null, null);
                            }
                            i2 = i18;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), unaVarArr[i2].p, null, null);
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
                    o51Var.h(ue6.M0(2131744452, null), false);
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
                sua suaVar = vlaVar.d;
                if (t0) {
                    suaVar.setText(ue6.M0(2131744430, null));
                    vlaVar.e.setText(ue6.M0(2131744431, null));
                } else {
                    suaVar.setText(ue6.M0(!q0() ? s0() ? 2131747897 : 2131747868 : 2131747925, null));
                    vlaVar.e.setText(s0() ? ue6.M0(2131747869, null) : "");
                }
                o51Var.setOnClickListener(new dy8(this, t0, s1, (byte) 1));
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
                    zmaVarArr2[z ? 1 : 0].w.d.setText(ue6.M0(2131747967, null));
                    zmaVarArr2[z ? 1 : 0].w.e.setText(s0() ? ue6.M0(2131747968, null) : "");
                    zmaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new eka(this, (byte) 3));
                    i3 = 8;
                } else {
                    zmaVar11.w.b.setVisibility(0);
                    zmaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    zmaVarArr2[z ? 1 : 0].w.d.setText(ue6.M0(2131747888, null));
                    zmaVarArr2[z ? 1 : 0].w.e.setText(ue6.M0(2131745525, null));
                    i3 = 8;
                    zmaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z5 = false;
            zmaVarArr2[z ? 1 : 0].h.setVisibility(0);
            rc9Var3 = rc9Var2;
        }
        int i20 = i7;
        zma zmaVar12 = zmaVarArr2[z ? 1 : 0];
        zmaVar12.b = z4;
        D1(zmaVar12, z5);
        zmaVarArr2[z ? 1 : 0].x.x1(i20);
        zmaVarArr2[z ? 1 : 0].h.c0();
        if (rc9Var3 != null) {
            zmaVarArr2[z ? 1 : 0].h.setRecycledViewPool(rc9Var3);
            zmaVarArr2[z ? 1 : 0].n.setRecycledViewPool(rc9Var3);
        }
        if (this.A0 == 2) {
            if (lqaVar != null ? lqaVar.N : aVar.o0) {
                this.C0 = true;
                if (lqaVar != null) {
                    lqaVar.x(true);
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

    public void K0() {
    }

    public void Q0() {
    }

    @Override // pg3
    public final void r() {
    }

    public void J0(SparseArray sparseArray) {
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
    public final void u(tg3 tg3Var) {
    }

    @Override // pg3
    public final void w(tg3 tg3Var) {
    }
}
