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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class sla extends FrameLayout implements hqb, ap7, tf3, f99 {
    public static final int[] t2 = {0, 1, 2, 4};
    public static final hg3 u2 = new hg3((byte) 3);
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
    public final pl4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final gd0 G0;
    public final hka G1;
    public final a H;
    public final ArrayList H0;
    public jh5 H1;
    public final vna I;
    public final ArrayList I0;
    public final kqb I1;
    public final doa J;
    public final ArrayList J0;
    public final l05 J1;
    public final zja K;
    public final ArrayList K0;
    public final hba K1;
    public final mla L;
    public final pja L0;
    public boolean L1;
    public final gla M;
    public final mja M0;
    public final on M1;
    public final fla N;
    public final fl1 N0;
    public i59 N1;
    public final fla O;
    public AnimatorSet O0;
    public int O1;
    public final fla P;
    public final sha P0;
    public boolean P1;
    public final bla Q;
    public final ArrayList Q0;
    public int Q1;
    public final ika R;
    public float R0;
    public AnimatorSet R1;
    public final gka S;
    public final gk3 S0;
    public final SparseArray S1;
    public final eka T;
    public final FrameLayout T0;
    public long T1;
    public final dla U;
    public final lja U0;
    public boolean U1;
    public final ela V;
    public final int V0;
    public int V1;
    public final aka W;
    public final Paint W0;
    public final wja W1;
    public boolean X0;
    public l8b X1;
    public boolean Y0;
    public float Y1;
    public e79 Z0;
    public boolean Z1;
    public boolean a;
    public final oia a0;
    public final int[] a1;
    public SpannableStringBuilder a2;
    public boolean b;
    public final pia b0;
    public int b1;
    public int b2;
    public boolean c;
    public final tia c0;
    public final SparseArray[] c1;
    public boolean c2;
    public boolean d;
    public final fka d0;
    public int d1;
    public int d2;
    public int e;
    public final mv5 e0;
    public boolean e1;
    public int e2;
    public int f;
    public final cka f0;
    public long f1;
    public int f2;
    public final pla g0;
    public TLRPC.ChatFull g1;
    public int g2;
    public float h;
    public final nia h0;
    public TLRPC.UserFull h1;
    public sz4 h2;
    public final pla i0;
    public AnimatorSet i1;
    public float i2;
    public final pka j0;
    public boolean j1;
    public final RectF j2;
    public final pka k0;
    public boolean k1;
    public Runnable k2;
    public final pka l0;
    public boolean l1;
    public int l2;
    public final lka m0;
    public final long m1;
    public final HashMap m2;
    public float n;
    public final nka[] n0;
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
    public final zia u1;
    public final m49 v0;
    public float v1;
    public int w;
    public final r7 w0;
    public final hla[] w1;
    public int x;
    public final r7 x0;
    public final kla x1;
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
    public sla(Context context, long j, kla klaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, e eVar, hka hkaVar, int i4, kqb kqbVar, ll0 ll0Var) {
        super(context);
        float f;
        float f2;
        ll0 ll0Var2;
        int i5;
        boolean z;
        ll0 ll0Var3;
        ?? r14;
        sla slaVar;
        boolean z2;
        nka nkaVar;
        via viaVar;
        v89 v89Var;
        r7 a;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        TL_bots.BotInfo botInfo;
        sla slaVar2 = this;
        TLRPC.ChatFull chatFull2 = chatFull;
        kqb kqbVar2 = kqbVar;
        slaVar2.y = new Rect();
        slaVar2.n0 = new nka[2];
        slaVar2.H0 = new ArrayList(10);
        slaVar2.I0 = new ArrayList(10);
        slaVar2.J0 = new ArrayList(10);
        slaVar2.K0 = new ArrayList(10);
        slaVar2.P0 = new sha(slaVar2, (byte) 14);
        slaVar2.Q0 = new ArrayList();
        slaVar2.W0 = new Paint();
        slaVar2.c1 = new SparseArray[]{new SparseArray(), new SparseArray()};
        slaVar2.n1 = false;
        slaVar2.o1 = false;
        slaVar2.p1 = new int[]{3, 3};
        slaVar2.u1 = new zia(slaVar2);
        slaVar2.v1 = -5.0f;
        slaVar2.w1 = new hla[9];
        slaVar2.M1 = new on(null);
        slaVar2.S1 = new SparseArray();
        slaVar2.V1 = -1;
        slaVar2.W1 = new wja(slaVar2);
        slaVar2.Y1 = 0.0f;
        slaVar2.g2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        slaVar2.j2 = new RectF();
        slaVar2.l2 = -1;
        slaVar2.m2 = new HashMap();
        slaVar2.n2 = new HashMap();
        slaVar2.q2 = true;
        l05 l05Var = new l05();
        slaVar2.J1 = l05Var;
        l05Var.a(slaVar2.c0(pqb.d6));
        ll0 ll0Var4 = ll0Var == null ? new ll0(l05Var, l05Var, l05Var) : ll0Var;
        slaVar2.F = i4;
        slaVar2.I1 = kqbVar2;
        pl4 pl4Var = new pl4(context, null);
        slaVar2.E = pl4Var;
        pl4Var.setIsSingleCell(true);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(j));
        slaVar2.x1 = klaVar;
        slaVar2.G1 = hkaVar;
        int[] iArr = klaVar.c;
        long j2 = klaVar.s;
        slaVar2.G = j2;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j2 == 0 ? i : 0, iArr[7], iArr[8]};
        slaVar2.a1 = iArr2;
        TLRPC.ProfileTab profileTab = userFull != null ? userFull.main_tab : chatFull2 != null ? chatFull2.main_tab : null;
        if (i2 == 14 || i2 == 10 || i2 == 11 || i2 == 6) {
            slaVar2.b1 = i2;
        } else if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            slaVar2.b1 = 13;
        } else if (userFull != null && (botInfo = userFull.bot_info) != null && botInfo.has_preview_medias) {
            slaVar2.b1 = 8;
        } else if ((profileTab instanceof TLRPC.TL_profileTabPosts) && ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || slaVar2.s0()))) {
            slaVar2.b1 = 8;
        } else if (!(profileTab instanceof TLRPC.TL_profileTabGifts) || ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0))) {
            if (profileTab instanceof TLRPC.TL_profileTabFiles) {
                int i11 = iArr2[1];
                i6 = -1;
                if (i11 == -1 || i11 > 0) {
                    slaVar2.b1 = 1;
                }
            } else {
                i6 = -1;
            }
            if ((profileTab instanceof TLRPC.TL_profileTabGifs) && ((i10 = iArr2[5]) == i6 || i10 > 0)) {
                slaVar2.b1 = 5;
            } else if ((profileTab instanceof TLRPC.TL_profileTabLinks) && ((i9 = iArr2[3]) == i6 || i9 > 0)) {
                slaVar2.b1 = 3;
            } else if ((profileTab instanceof TLRPC.TL_profileTabMusic) && ((i8 = iArr2[4]) == i6 || i8 > 0)) {
                slaVar2.b1 = 4;
            } else if ((profileTab instanceof TLRPC.TL_profileTabVoice) && ((i7 = iArr2[2]) == i6 || i7 > 0)) {
                slaVar2.b1 = 2;
            } else if ((userFull != null && userFull.stories_pinned_available) || ((chatFull2 != null && chatFull2.stories_pinned_available) || slaVar2.s0())) {
                slaVar2.b1 = slaVar2.getInitialTab();
            } else if ((userFull == null || userFull.stargifts_count <= 0) && (chatFull2 == null || chatFull2.stargifts_count <= 0)) {
                int i12 = -1;
                if (i2 == -1 || j2 != 0) {
                    int i13 = 0;
                    while (true) {
                        int[] iArr3 = slaVar2.a1;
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
                    slaVar2.b1 = i13;
                } else {
                    slaVar2.b1 = i2;
                }
            } else {
                slaVar2.b1 = 14;
            }
        } else {
            slaVar2.b1 = 14;
        }
        slaVar2.T0(i2);
        slaVar2.g1 = chatFull2;
        slaVar2.h1 = userFull;
        if (chatFull2 != null) {
            slaVar2.f1 = -chatFull2.migrated_from_chat_id;
        }
        long j3 = j;
        slaVar2.m1 = j3;
        int i15 = 0;
        while (true) {
            hla[] hlaVarArr = slaVar2.w1;
            if (i15 >= hlaVarArr.length) {
                break;
            }
            hlaVarArr[i15] = new hla();
            slaVar2.w1[i15].j[0] = fg3.B(slaVar2.m1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            slaVar2.w1[i15].j[1] = Integer.MAX_VALUE;
            slaVar2.J(i15);
            if (slaVar2.f1 != 0 && slaVar2.g1 != null && slaVar2.w1[i15].b[1].size() == 0) {
                hla hlaVar = slaVar2.w1[i15];
                hlaVar.j[1] = slaVar2.g1.migrated_from_max_id;
                hlaVar.i[1] = false;
            }
            i15++;
        }
        slaVar2.y1 = eVar;
        slaVar2.H = eVar.getActionBar();
        slaVar2.I = eVar.getSimpleActionBar();
        slaVar2.p1[0] = slaVar2.Z0() <= 0 ? kha.p1 : slaVar2.Z0();
        slaVar2.p1[1] = slaVar2.Z0() <= 0 ? kha.q1 : slaVar2.Z0();
        ep7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        hba hbaVar = new hba(notificationCenter, slaVar2);
        hbaVar.b(ep7.V);
        hbaVar.b(ep7.v);
        hbaVar.b(1);
        hbaVar.b(ep7.J);
        hbaVar.b(ep7.f2);
        hbaVar.b(ep7.g2);
        hbaVar.b(ep7.h2);
        hbaVar.b(ep7.A5);
        hbaVar.b(ep7.y5);
        hbaVar.b(ep7.h3);
        hbaVar.b(ep7.i3);
        hbaVar.b(ep7.r);
        hbaVar.b(ep7.I3);
        hbaVar.b(ep7.Z3);
        hbaVar.b(ep7.f1);
        slaVar2.K1 = hbaVar;
        for (int i16 = 0; i16 < 10; i16++) {
            if (i2 == 4) {
                kja kjaVar = new kja(slaVar2, context);
                kjaVar.U.c();
                slaVar2.J0.add(kjaVar);
            }
        }
        slaVar2.V0 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        slaVar2.Y0 = false;
        slaVar2.Z0 = null;
        mja mjaVar = slaVar2.M0;
        if (mjaVar != null) {
            mjaVar.g(false);
        }
        slaVar2.X0 = false;
        Drawable drawable = context.getResources().getDrawable(R.drawable.photos_header_shadow);
        slaVar2.B0 = drawable;
        nrb.x(slaVar2, drawable, pqb.b7, kqbVar2, PorterDuff.Mode.MULTIPLY);
        pja pjaVar = slaVar2.L0;
        int currentTabId = pjaVar != null ? pjaVar.getCurrentTabId() : i2;
        pja pjaVar2 = new pja(slaVar2, context, slaVar2.I1);
        int i17 = slaVar2.b1;
        if (i17 != -1) {
            pjaVar2.setInitialTabId(i17);
            slaVar2.b1 = -1;
        }
        pjaVar2.c0 = (short) 320;
        int i18 = pqb.wi;
        int i19 = pqb.vi;
        pjaVar2.M = i18;
        pjaVar2.N = i19;
        pjaVar2.updateColors();
        pjaVar2.setUseMinimalWidth(true);
        pjaVar2.setDelegate(new rja(slaVar2));
        slaVar2.L0 = pjaVar2;
        for (int i20 = 1; i20 >= 0; i20--) {
            slaVar2.c1[i20].clear();
        }
        slaVar2.d1 = 0;
        slaVar2.Q0.clear();
        dla dlaVar = slaVar2.U;
        if (dlaVar != null) {
            dlaVar.x.clear();
        }
        if (slaVar2 instanceof pf5) {
            f = 10.0f;
        } else {
            vna vnaVar = slaVar2.I;
            if (vnaVar != null) {
                coa v = vnaVar.v();
                a = v.a(0, R.drawable.outline_header_search);
                if (slaVar2.k0() || slaVar2.q0()) {
                    f = 10.0f;
                } else {
                    doa a2 = v.a(0, R.drawable.ic_ab_other);
                    slaVar2.J = a2;
                    f = 10.0f;
                    a2.setContentDescription(sc6.M0(2131754834, null));
                    a2.Y(false, false);
                }
            } else {
                f = 10.0f;
                r6 u = slaVar2.H.u();
                u.addOnLayoutChangeListener(new qja(slaVar2));
                if (slaVar2.m1 == slaVar2.y1.getUserConfig().e() && (slaVar2.y1 instanceof jn6) && slaVar2.q()) {
                    slaVar2.p0 = u.a(11, R.drawable.outline_header_search);
                }
                a = u.a(0, 0);
            }
            r7 K = a.M().K(new xja(slaVar2));
            slaVar2.q0 = K;
            mja mjaVar2 = slaVar2.M0;
            K.setSearchFieldHint(sc6.M0((mjaVar2 != null && mjaVar2.a() && slaVar2.getSelectedTab() == 11) ? 2131745588 : 2131745556, null));
            K.setContentDescription(sc6.M0(2131745556, "Search"));
            if (slaVar2.I != null) {
                ((doa) K).Y(false, false);
            } else {
                K.setTranslationY(gl.M(f));
                slaVar2.setSearchItemVisibility(slaVar2.s0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context);
        slaVar2.u0 = imageView;
        imageView.setContentDescription(sc6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(gl.M(f));
        imageView.setVisibility(4);
        if (slaVar2.I != null || slaVar2.k0() || slaVar2.q0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            slaVar2.H.addView(imageView, que.e(48, 56, 85));
            m49 m49Var = new m49(context);
            slaVar2.v0 = m49Var;
            m49Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            m49Var.e(R.raw.options_to_search, 24, 24);
            m49Var.getAnimatedDrawable().G *= 2.0f;
            m49Var.getAnimatedDrawable().h = true;
            nrb.s(m49Var, pqb.y8, kqbVar2, PorterDuff.Mode.SRC_IN);
            m49Var.setVisibility(8);
            slaVar2.H.addView(m49Var, que.e(48, 56, 85));
        }
        imageView.setOnClickListener(new rha(slaVar2, (byte) 4));
        doa doaVar = slaVar2.J;
        if (doaVar != null) {
            doaVar.setOnClickListener(new rha(slaVar2, (byte) 0));
        }
        r7 r7Var = slaVar2.q0;
        if (r7Var != null && slaVar2.I == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i21 = pqb.G6;
            nrb.X(searchField, i21, kqbVar2);
            nrb.D(searchField, pqb.Jj, kqbVar2);
            nrb.v(searchField, i21, kqbVar2);
        }
        slaVar2.A0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context);
        slaVar2.E0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView2 = new ImageView(context);
        slaVar2.F0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        gd0 gd0Var = new gd0(true);
        slaVar2.G0 = gd0Var;
        imageView2.setImageDrawable(gd0Var);
        int i22 = pqb.y8;
        gd0Var.a(slaVar2.c0(i22));
        int i23 = pqb.z8;
        nrb.R(imageView2, pqb.e0(slaVar2.c0(i23), 1), null, nrb.M(i23), kqbVar2);
        imageView2.setContentDescription(sc6.M0(2131751998, "Close"));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
        slaVar2.Q0.add(imageView2);
        imageView2.setOnClickListener(new rha(slaVar2, (byte) 1));
        NumberTextView numberTextView = new NumberTextView(context);
        slaVar2.D0 = numberTextView;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(gl.o());
        numberTextView.setTextColor(slaVar2.c0(i22));
        linearLayout.addView(numberTextView, que.m(1.0f, 0, -1, 18, 0, 0));
        slaVar2.Q0.add(numberTextView);
        if (!fg3.B(slaVar2.m1)) {
            if (!slaVar2.s0()) {
                slaVar2.x0 = slaVar2.F(context, ep7.m1, R.drawable.msg_message, sc6.L0(2131754873));
                slaVar2.w0 = slaVar2.F(context, 100, R.drawable.msg_forward, sc6.L0(2131750539));
            }
            r7 F = slaVar2.F(context, ep7.n1, R.drawable.msg_pin, sc6.L0(2131746964));
            slaVar2.y0 = F;
            F.setVisibility(8);
            r7 F2 = slaVar2.F(context, ep7.o1, R.drawable.msg_unpin, sc6.L0(2131743491));
            slaVar2.z0 = F2;
            F2.setVisibility(8);
            slaVar2.E1();
        }
        slaVar2.o0 = slaVar2.F(context, 101, R.drawable.msg_delete, sc6.M0(2131751555, "Delete"));
        slaVar2.K = new zja(slaVar2, context);
        slaVar2.L = new mla(slaVar2, context);
        slaVar2.N = new fla(slaVar2, context, 1);
        slaVar2.O = new fla(slaVar2, context, 2);
        slaVar2.P = new fla(slaVar2, context, 4);
        slaVar2.Q = new bla(slaVar2, context, slaVar2.y1.getCurrentAccount(), slaVar2.y1.getResourceProvider());
        slaVar2.R = new ika(slaVar2, context);
        slaVar2.j0 = new pka(slaVar2, context, 1);
        slaVar2.k0 = new pka(slaVar2, context, 4);
        slaVar2.l0 = new pka(slaVar2, context, 3);
        slaVar2.m0 = new lka(slaVar2, context);
        slaVar2.S = new gka(slaVar2, context);
        slaVar2.T = new eka(slaVar2, context);
        slaVar2.U = new dla(slaVar2, context);
        slaVar2.V = new ela(slaVar2, context);
        if (!slaVar2.s0() && !slaVar2.h0() && slaVar2.G == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", slaVar2.y1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            aka akaVar = new aka(slaVar2, context, slaVar2.y1.getParentLayout(), bundle);
            slaVar2.W = akaVar;
            long j4 = slaVar2.m1;
            jv1 jv1Var = akaVar.a;
            jv1Var.s4 = j4;
            jv1Var.ob = true;
            akaVar.setClipToOutline(true);
            akaVar.setOutlineProvider(new bka());
        }
        fka fkaVar = new fka(slaVar2, context);
        slaVar2.d0 = fkaVar;
        if (slaVar2.G == 0) {
            fkaVar.e = arrayList;
            fkaVar.d = currentTabId != 7 ? null : chatFull2;
        }
        slaVar2.f0 = new cka(slaVar2, context);
        slaVar2.e0 = new mv5(new dka(slaVar2));
        slaVar2.g0 = new pla(slaVar2, context, false);
        slaVar2.h0 = new nia(slaVar2, context);
        slaVar2.i0 = new pla(slaVar2, context, true);
        slaVar2.M = new gla(slaVar2, context);
        boolean l0 = slaVar2.l0();
        e eVar2 = slaVar2.y1;
        if (l0) {
            slaVar2.a0 = new oia(slaVar2, context, eVar2, slaVar2.m1);
            ll0Var3 = ll0Var4;
            z = false;
            i5 = 1;
        } else {
            if (eVar2 instanceof ProfileActivity) {
                TextView textView = new TextView(context);
                slaVar2.t0 = textView;
                textView.setText(sc6.L0(2131745666).toUpperCase());
                textView.setTypeface(gl.o());
                int i24 = pqb.Fi;
                nrb.X(textView, i24, kqbVar2);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(17);
                nrb.R(textView, pqb.e0(pqb.p1(0.15f, slaVar2.c0(i24)), 3), null, nrb.K(0.15f, i24), kqbVar2);
                textView.setPadding(gl.M(19.0f), 0, gl.M(19.0f), 0);
                ViewGroup viewGroup = slaVar2.I;
                (viewGroup == null ? slaVar2.H : viewGroup).addView(textView, que.e(-2, 56, 85));
                textView.setOnClickListener(new rha(slaVar2, (byte) 2));
                textView.setVisibility(8);
                textView.setAlpha(0.0f);
                textView.setScaleX(0.4f);
                textView.setScaleY(0.4f);
                e eVar3 = slaVar2.y1;
                ll0 ll0Var5 = ll0Var4;
                i5 = 1;
                pia piaVar = new pia(slaVar2, eVar3, context, eVar3.getCurrentAccount(), ((ProfileActivity) slaVar2.y1).a(), kqbVar2, ll0Var5);
                kqbVar2 = kqbVar2;
                slaVar2.b0 = piaVar;
                slaVar2.F1();
                slaVar2.c0 = new tia(slaVar2, context, slaVar2.getStoriesController().A(slaVar2.m1, true), new sia(slaVar2, context, eVar, kqbVar2));
                ll0Var2 = ll0Var5;
            } else {
                ll0Var2 = ll0Var4;
                i5 = 1;
            }
            z = false;
            ll0Var3 = ll0Var2;
        }
        slaVar2.setWillNotDraw(z);
        int i25 = 0;
        int i26 = -1;
        int i27 = 0;
        while (true) {
            nka[] nkaVarArr = slaVar2.n0;
            if (i27 >= nkaVarArr.length) {
                break;
            }
            if (i27 == 0 && (nkaVar = nkaVarArr[i27]) != null && (viaVar = nkaVar.x) != null) {
                i26 = viaVar.K0();
                if (i26 == slaVar2.n0[i27].x.A() - i5 || (v89Var = (v89) slaVar2.n0[i27].h.L(i26)) == null) {
                    i26 = -1;
                } else {
                    i25 = v89Var.a.getTop();
                }
            }
            uia uiaVar = new uia(slaVar2, context);
            slaVar2.addView(uiaVar, que.d(-1, -1.0f, 51, 0.0f, slaVar2.I0(), 0.0f, 0.0f));
            if (i27 == i5) {
                uiaVar.setTranslationX(gl.q.x);
            }
            slaVar2.n0[i27] = uiaVar;
            uiaVar.O = kqbVar2;
            via viaVar2 = new via(slaVar2, uiaVar);
            uiaVar.x = viaVar2;
            viaVar2.O = new wia(slaVar2, uiaVar);
            slaVar2.n0[i27].d = new ic3();
            slaVar2.n0[i27].d.n(280L);
            slaVar2.n0[i27].d.o(t43.h);
            nka nkaVar2 = slaVar2.n0[i27];
            nkaVar2.d.m = false;
            xia xiaVar = new xia(slaVar2, context, kqbVar2, uiaVar, viaVar2);
            int i28 = i26;
            nkaVar2.h = xiaVar;
            slaVar2.n0[i27].h.setFastScrollEnabled(1);
            slaVar2.n0[i27].h.setScrollingTouchSlop(1);
            slaVar2.n0[i27].h.setPinnedSectionOffsetY(-gl.M(f2));
            slaVar2.n0[i27].h.setPadding(0, gl.M(54.0f), 0, 0);
            slaVar2.n0[i27].h.setItemAnimator(null);
            slaVar2.n0[i27].h.setClipToPadding(false);
            slaVar2.n0[i27].h.setSectionsType(2);
            slaVar2.n0[i27].h.setLayoutManager(viaVar2);
            nka nkaVar3 = slaVar2.n0[i27];
            int i29 = i25;
            nkaVar3.addView(nkaVar3.h, que.c(-1.0f, -1));
            slaVar2.n0[i27].n = new mka(context);
            nka nkaVar4 = slaVar2.n0[i27];
            mka mkaVar = nkaVar4.n;
            yia yiaVar = new yia(slaVar2);
            nkaVar4.r = yiaVar;
            mkaVar.setLayoutManager(yiaVar);
            nka nkaVar5 = slaVar2.n0[i27];
            nkaVar5.addView(nkaVar5.n, que.c(-1.0f, -1));
            slaVar2.n0[i27].n.setVisibility(8);
            slaVar2.n0[i27].n.i(new aja(uiaVar));
            slaVar2.n0[i27].h.i(new bja(slaVar2, uiaVar));
            slaVar2.n0[i27].h.setOnItemClickListener(new qo1(slaVar2, uiaVar, context, j3, kqbVar, (byte) 1));
            slaVar2.n0[i27].h.setOnScrollListener(new eja(slaVar2, uiaVar, viaVar2));
            slaVar2.n0[i27].h.setOnItemLongClickListener(new fja(slaVar2, uiaVar));
            if (i27 == 0 && i28 != -1) {
                viaVar2.g1(i28, i29);
            }
            nka nkaVar6 = slaVar2.n0[i27];
            nkaVar6.y = new gja(context, nkaVar6.h);
            slaVar2.n0[i27].y.setVisibility(8);
            nka nkaVar7 = slaVar2.n0[i27];
            xia xiaVar2 = nkaVar7.h;
            gja gjaVar = nkaVar7.y;
            FrameLayout.LayoutParams c = que.c(-1.0f, -1);
            f36 f36Var = xiaVar2.c1;
            if (f36Var == null) {
                f36Var = new f36((byte) 17, xiaVar2.getContext(), xiaVar2);
                xiaVar2.c1 = f36Var;
            }
            f36Var.addView(gjaVar, c);
            slaVar2.n0[i27].s = new hja(slaVar2, context, uiaVar);
            hja hjaVar = slaVar2.n0[i27].s;
            hjaVar.x = false;
            hjaVar.setClipToOutline(true);
            slaVar2.n0[i27].s.setOutlineProvider(new ija());
            if (i27 != 0) {
                slaVar2.n0[i27].setVisibility(8);
            }
            nka nkaVar8 = slaVar2.n0[i27];
            nkaVar8.w = new jja(slaVar2, context, nkaVar8.s);
            slaVar2.n0[i27].w.d(8, false);
            slaVar2.n0[i27].w.setAnimateLayoutChange(true);
            nka nkaVar9 = slaVar2.n0[i27];
            nkaVar9.addView(nkaVar9.w, que.c(-1.0f, -1));
            slaVar2.n0[i27].w.setOnTouchListener(new e02((byte) 25));
            slaVar2.n0[i27].w.e(true, false);
            slaVar2.n0[i27].w.d.setText(sc6.M0(2131747890, "NoResult"));
            slaVar2.n0[i27].w.f.setVisibility(8);
            slaVar2.n0[i27].w.e.setText(sc6.L0(2131745527));
            slaVar2.n0[i27].w.f.setVisibility(8);
            nka nkaVar10 = slaVar2.n0[i27];
            nkaVar10.w.addView(nkaVar10.s, que.d(-1, -1.0f, ep7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            nka nkaVar11 = slaVar2.n0[i27];
            nkaVar11.h.setEmptyView(nkaVar11.w);
            slaVar2.n0[i27].h.s1(0, true);
            nka[] nkaVarArr2 = slaVar2.n0;
            nka nkaVar12 = nkaVarArr2[i27];
            nkaVar12.E = new lx6(nkaVar12.h, nkaVarArr2[i27].x);
            i27++;
            kqbVar2 = kqbVar;
            i26 = i28;
            i25 = i29;
            i5 = 1;
            j3 = j;
        }
        View view = slaVar2.c0;
        if (view != null) {
            slaVar2.addView(view, que.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        fl1 fl1Var = new fl1(context);
        slaVar2.N0 = fl1Var;
        fl1Var.h0((int) (System.currentTimeMillis() / 1000), false, false);
        fl1Var.setAlpha(0.0f);
        int i30 = pqb.nd;
        int i31 = pqb.be;
        fl1Var.U0 = i30;
        fl1Var.V0 = i31;
        fl1Var.setTranslationY(-gl.M(48.0f));
        slaVar2.addView(fl1Var, que.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (nka nkaVar13 : slaVar2.n0) {
            s89 fastScroll = nkaVar13.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(ll0Var3, slaVar2.I != null ? awd.l(kqbVar) : awd.n(kqbVar));
            }
        }
        if (slaVar2.H()) {
            r14 = 0;
            slaVar = slaVar2;
        } else {
            ol0 l = slaVar2.I != null ? awd.l(kqbVar) : awd.n(kqbVar);
            gk3 gk3Var = new gk3(context);
            slaVar2.S0 = gk3Var;
            int M = gl.M(11.0f);
            int i32 = w2;
            gk3Var.setPadding(M, i32, gl.M(11.0f), i32);
            jl0 b = ll0Var3.b(gk3Var, l);
            b.s(gl.M(24.0f));
            b.r(gl.M(7.0f));
            gk3Var.setBlurredBackground(b);
            FrameLayout frameLayout = new FrameLayout(context);
            slaVar2.T0 = frameLayout;
            gk3Var.addView(frameLayout);
            gk3Var.j(frameLayout, true, false);
            gk3Var.setOnAnimatedHeightChangedListener(new sha(slaVar2, (byte) 0));
            lja ljaVar = new lja(slaVar2, context, eVar, this, kqbVar);
            slaVar2.U0 = ljaVar;
            frameLayout.addView(ljaVar);
            gk3Var.setCallFragmentContextView(ljaVar);
            slaVar2.addView(gk3Var, que.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            ljaVar.setDelegate(new tha(slaVar2));
            jl0 b2 = ll0Var3.b(slaVar2.L0, l);
            km8.r(b2, gl.M(18.0f), 6.666f);
            slaVar2.L0.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
            slaVar2.L0.setClipToPadding(false);
            slaVar2.L0.setBackground(null);
            slaVar2.L0.setBlurredBackground(b2);
            slaVar2.L0.setOpen(false);
            slaVar2.addView(slaVar2.L0, que.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context2 = slaVar2.getContext();
            e eVar4 = slaVar2.y1;
            mja mjaVar3 = new mja(slaVar2, context2, eVar4, eVar4.getCurrentAccount(), slaVar2.h0() ? 0L : slaVar2.m1, kqbVar);
            sla slaVar3 = slaVar2;
            slaVar3.M0 = mjaVar3;
            mjaVar3.d(ll0Var3, l);
            mjaVar3.setShown(0.0f);
            slaVar3.addView(mjaVar3, que.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (slaVar3.I == null) {
                jl0 b3 = ll0Var3.b(slaVar3.E0, l);
                km8.r(b3, gl.M(18.0f), 6.666f);
                slaVar3.E0.setBackground(b3);
                z2 = false;
                slaVar3.E0.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                slaVar3.addView(slaVar3.E0, que.e(-1, 50, 51));
            } else {
                z2 = false;
            }
            slaVar3.n();
            slaVar = slaVar3;
            r14 = z2;
        }
        slaVar.N1(r14);
        slaVar.z1(r14);
        slaVar.B(r14, r14);
        if (slaVar.a1[r14] >= 0) {
            slaVar.G0(r14);
        }
        tia tiaVar = slaVar.c0;
        if (tiaVar == null || i3 <= 0) {
            return;
        }
        tiaVar.setInitialTabId(i3);
    }

    public static bi G(int i, long j, kqb kqbVar, Context context) {
        bi biVar = new bi(context, kqbVar);
        ImageView imageView = (ImageView) biVar.d;
        TextView textView = (TextView) biVar.c;
        if (i == 0) {
            if (fg3.B(j)) {
                textView.setText(sc6.M0(2131747919, null));
                return biVar;
            }
            textView.setText(sc6.M0(2131747921, null));
            return biVar;
        }
        if (i == 1) {
            if (fg3.B(j)) {
                textView.setText(sc6.M0(2131747880, null));
                return biVar;
            }
            textView.setText(sc6.M0(2131747881, null));
            return biVar;
        }
        if (i == 2) {
            if (fg3.B(j)) {
                textView.setText(sc6.M0(2131747875, null));
                return biVar;
            }
            textView.setText(sc6.M0(2131747876, null));
            return biVar;
        }
        if (i == 3) {
            if (fg3.B(j)) {
                textView.setText(sc6.M0(2131747877, null));
                return biVar;
            }
            textView.setText(sc6.M0(2131747878, null));
            return biVar;
        }
        if (i == 4) {
            if (fg3.B(j)) {
                textView.setText(sc6.M0(2131747882, null));
                return biVar;
            }
            textView.setText(sc6.M0(2131747883, null));
            return biVar;
        }
        if (i == 5) {
            if (fg3.B(j)) {
                textView.setText(sc6.M0(2131747879, null));
                return biVar;
            }
            textView.setText(sc6.M0(2131747931, null));
            return biVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(sc6.M0(2131747929, null));
            return biVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return biVar;
    }

    public static int Q(View view) {
        if (view instanceof vla) {
            return ((vla) view).getMessageId();
        }
        if (view instanceof mha) {
            return ((mha) view).getMessage().e1();
        }
        if (view instanceof iha) {
            return ((iha) view).getMessage().e1();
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
        if (fd2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public s8b getStoriesController() {
        return ce7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void m1(nka nkaVar, hla[] hlaVarArr, boolean z) {
        x9a x9aVar;
        if (!z) {
            if (nkaVar.G == null || (x9aVar = nkaVar.H) == null) {
                return;
            }
            gl.r(x9aVar);
            nkaVar.H.run();
            nkaVar.H = null;
            nkaVar.G = null;
            return;
        }
        if (kha.r1 <= 0 || nkaVar.G != null || nkaVar.I || nkaVar.h.getFastScroll() == null || !nkaVar.h.getFastScroll().b0 || nkaVar.h.getFastScroll().getVisibility() != 0 || hlaVarArr[0].e() < 50) {
            return;
        }
        int i = kha.r1;
        int i2 = i - 1;
        if (i != i2) {
            kha.r1 = i2;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", kha.r1).apply();
        }
        nkaVar.I = true;
        Context context = nkaVar.getContext();
        ot8 ot8Var = new ot8(context, (byte) 7);
        TextView textView = new TextView(context);
        me4.u(14.0f, 2131745128, 1, textView, null);
        textView.setMaxLines(3);
        int i3 = pqb.gg;
        nrb.X(textView, i3, null);
        int M = gl.M(6.0f);
        int i4 = pqb.hg;
        ShapeDrawable b0 = pqb.b0(M, pqb.w0(null, i4, false));
        jrb M2 = nrb.M(i4);
        ot8Var.setBackground(b0);
        nrb.j(ot8Var, b0, M2, null, null);
        ot8Var.addView(textView, que.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        qha qhaVar = new qha(context);
        qhaVar.a = new Random();
        Paint paint = new Paint(1);
        qhaVar.b = paint;
        Paint paint2 = new Paint(1);
        qhaVar.c = paint2;
        qhaVar.f = 1.0f;
        qhaVar.h = 0.0f;
        paint.setColor(en2.o(pqb.w0(null, i3, false), 76));
        paint2.setColor(pqb.w0(null, i3, false));
        Paint paint3 = new Paint();
        qhaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, gl.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        qhaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        ot8Var.addView(qhaVar, que.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        nkaVar.G = ot8Var;
        nkaVar.addView(ot8Var, que.c(-2.0f, -2));
        nkaVar.G.setAlpha(0.0f);
        nkaVar.G.setScaleX(0.8f);
        nkaVar.G.setScaleY(0.8f);
        nkaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        nkaVar.invalidate();
        x9a x9aVar2 = new x9a((Object) nkaVar, (Object) ot8Var, (byte) 6);
        nkaVar.H = x9aVar2;
        gl.e3(x9aVar2, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        vna vnaVar = this.I;
        if (vnaVar != null) {
            vnaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(mka mkaVar) {
        if (!this.c2 || mkaVar == null) {
            return;
        }
        mkaVar.j3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mkaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i2 = -this.e2;
            if (i == i2 && marginLayoutParams.bottomMargin == (-this.f2)) {
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -this.f2;
            mkaVar.setLayoutParams(marginLayoutParams);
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
        oia oiaVar;
        float f;
        float f2;
        nka[] nkaVarArr = this.n0;
        int i = nkaVarArr[0].F;
        if (i == 13 && (oiaVar = this.a0) != null) {
            View currentView = oiaVar.n.getCurrentView();
            if (currentView instanceof gr0) {
                gr0 gr0Var = (gr0) currentView;
                br0 br0Var = gr0Var.w;
                yq0 yq0Var = gr0Var.f;
                if (gr0Var.a != null && gr0Var.getParent() != null) {
                    if (!gr0Var.b || gr0Var.L) {
                        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                            if (gr0Var.M && !gr0Var.L && motionEvent.getPointerCount() == 2) {
                                gr0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                gr0Var.R = 1.0f;
                                gr0Var.O = motionEvent.getPointerId(0);
                                gr0Var.P = motionEvent.getPointerId(1);
                                yq0Var.L0(false);
                                yq0Var.cancelLongPress();
                                yq0Var.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                View view = (View) gr0Var.getParent();
                                gr0Var.V = (int) ((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view.getX()) - gr0Var.getX());
                                int y = (int) ((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view.getY()) - gr0Var.getY());
                                int i2 = gr0Var.V;
                                Rect rect = gr0Var.W;
                                gr0Var.T = -1;
                                int top = y - yq0Var.getTop();
                                for (int i3 = 0; i3 < yq0Var.getChildCount(); i3++) {
                                    View childAt = yq0Var.getChildAt(i3);
                                    childAt.getHitRect(rect);
                                    if (rect.contains(i2, top)) {
                                        gr0Var.T = RecyclerView.T(childAt);
                                        gr0Var.U = childAt.getTop();
                                    }
                                }
                                gr0Var.N = true;
                            }
                            if (motionEvent.getActionMasked() == 0) {
                                if ((motionEvent.getY() - ((View) gr0Var.getParent()).getY()) - gr0Var.getY() > 0.0f) {
                                    gr0Var.M = true;
                                }
                            }
                        } else if (motionEvent.getActionMasked() == 2 && (gr0Var.L || gr0Var.N)) {
                            int i4 = -1;
                            int i5 = -1;
                            for (int i6 = 0; i6 < motionEvent.getPointerCount(); i6++) {
                                if (gr0Var.O == motionEvent.getPointerId(i6)) {
                                    i4 = i6;
                                }
                                if (gr0Var.P == motionEvent.getPointerId(i6)) {
                                    i5 = i6;
                                }
                            }
                            if (i4 == -1 || i5 == -1) {
                                gr0Var.M = false;
                                gr0Var.N = false;
                                gr0Var.L = false;
                                gr0Var.a();
                                return false;
                            }
                            float hypot = ((float) Math.hypot(motionEvent.getX(i5) - motionEvent.getX(i4), motionEvent.getY(i5) - motionEvent.getY(i4))) / gr0Var.Q;
                            gr0Var.R = hypot;
                            if (!gr0Var.L && (hypot > 1.01f || hypot < 0.99f)) {
                                gr0Var.L = true;
                                boolean z = hypot > 1.0f;
                                gr0Var.S = z;
                                gr0Var.b(z);
                            }
                            if (gr0Var.L) {
                                boolean z2 = gr0Var.S;
                                float f3 = gr0Var.R;
                                if (z2) {
                                    if (f3 >= 1.0f) {
                                        f = me4.x(2.0f, f3, 1.0f, 1.0f);
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        gr0Var.c = f2;
                                    }
                                    gr0Var.c = 0.0f;
                                    f2 = 0.0f;
                                } else {
                                    if (f3 <= 1.0f) {
                                        f = (1.0f - f3) / 0.5f;
                                        f2 = Math.max(0.0f, Math.min(1.0f, f));
                                        gr0Var.c = f2;
                                    }
                                    gr0Var.c = 0.0f;
                                    f2 = 0.0f;
                                }
                                if (f2 == 1.0f) {
                                    int i7 = gr0Var.e;
                                    int ceil = (((int) Math.ceil(gr0Var.T / gr0Var.e)) * i7) + ((int) ((gr0Var.a0.H.C1 / (yq0Var.getMeasuredWidth() - ((int) (yq0Var.getMeasuredWidth() / gr0Var.e)))) * (i7 - 1)));
                                    if (ceil >= br0Var.b()) {
                                        ceil = br0Var.b() - 1;
                                    }
                                    gr0Var.T = ceil;
                                }
                                gr0Var.a();
                                if (gr0Var.c == 0.0f) {
                                    gr0Var.S = !gr0Var.S;
                                }
                                gr0Var.b(gr0Var.S);
                                gr0Var.Q = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                yq0Var.invalidate();
                            }
                        } else if ((motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((gr0Var.O == motionEvent.getPointerId(0) && gr0Var.P == motionEvent.getPointerId(1)) || (gr0Var.O == motionEvent.getPointerId(1) && gr0Var.P == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) && gr0Var.L) {
                            gr0Var.N = false;
                            gr0Var.M = false;
                            gr0Var.L = false;
                            gr0Var.a();
                        }
                        return gr0Var.L;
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
                        nkaVarArr[0].h.L0(false);
                        nkaVarArr[0].h.cancelLongPress();
                        nkaVarArr[0].h.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                        View view2 = (View) getParent();
                        this.x = (int) (((((int) ((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f)) - view2.getX()) - getX()) - nkaVarArr[0].getX());
                        int y2 = (int) (((((int) ((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f)) - view2.getY()) - getY()) - nkaVarArr[0].getY());
                        int i8 = this.x;
                        this.s = -1;
                        int top2 = y2 - nkaVarArr[0].h.getTop();
                        if (getY() != 0.0f && this.F) {
                            top2 = 0;
                        }
                        for (int i9 = 0; i9 < nkaVarArr[0].h.getChildCount(); i9++) {
                            View childAt2 = nkaVarArr[0].h.getChildAt(i9);
                            Rect rect2 = this.y;
                            childAt2.getHitRect(rect2);
                            if (rect2.contains(i8, top2)) {
                                nkaVarArr[0].h.getClass();
                                this.s = RecyclerView.T(childAt2);
                                this.w = childAt2.getTop();
                            }
                        }
                        if (this.G1.W() && this.s == -1) {
                            this.s = (int) (((this.p1[j0(nkaVarArr[0].F) ? 1 : 0] - 1) * Math.min(1.0f, Math.max(i8 / nkaVarArr[0].h.getMeasuredWidth(), 0.0f))) + nkaVarArr[0].x.K0());
                            this.w = 0;
                        }
                        this.c = true;
                    }
                    if (motionEvent.getActionMasked() == 0) {
                        if (((motionEvent.getY() - ((View) getParent()).getY()) - getY()) - nkaVarArr[0].getY() > this.d2) {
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
                            max = Math.max(0.0f, Math.min(1.0f, z4 ? me4.x(2.0f, f4, 1.0f, 1.0f) : (1.0f - f4) / 0.5f));
                            this.q1 = max;
                        } else {
                            this.q1 = 0.0f;
                            max = 0.0f;
                        }
                        if (max == 1.0f || max == 0.0f) {
                            r99 v1 = j0(this.s1) ? v1(this.s1) : this.K;
                            if (this.q1 == 1.0f) {
                                int i13 = this.t1;
                                int ceil2 = (((int) Math.ceil(this.s / this.t1)) * i13) + ((int) ((this.C1 / (nkaVarArr[0].h.getMeasuredWidth() - ((int) (nkaVarArr[0].h.getMeasuredWidth() / this.t1)))) * (i13 - 1)));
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
                        nkaVarArr[0].h.invalidate();
                        nka nkaVar = nkaVarArr[0];
                        if (nkaVar.G != null) {
                            nkaVar.invalidate();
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
                ((doa) r7Var).Y(z4 && q() && (p0(closestTab) || (closestTab == 11 && h0())), z);
            }
            doa doaVar = this.J;
            if (doaVar != null) {
                if (z4 && q() && !k0() && f0(closestTab)) {
                    z3 = true;
                }
                doaVar.Y(z3, z2);
            }
        }
    }

    public final void B0(int i, TL_stories.StoryItem storyItem, String str) {
        i59 i59Var = new i59((Object) this, i, (Object) storyItem, (byte) 7);
        s8b storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        e31.b0(this.y1).K(R.raw.chats_archived, gl.T2(sc6.G(1, "StoryRemovedFromAlbumTitle", str)), sc6.M0(2131743532, null), i59Var).j();
    }

    public final void B1() {
        if (this.I == null) {
            try {
                int c0 = c0(pqb.y8);
                int c02 = c0(pqb.z8);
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
                            pqb.F1(r7Var.getBackground(), c02, true);
                        }
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    public final void C() {
        float abs;
        float measuredWidth;
        nka[] nkaVarArr = this.n0;
        nka nkaVar = nkaVarArr[0];
        if (nkaVar == null || nkaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        tia tiaVar = this.c0;
        if (tiaVar != null) {
            char c = (!j0(nkaVar.F) || nkaVarArr[0].F == 9) ? (char) 0 : (char) 1;
            if (c == (nkaVarArr[1].getVisibility() == 0 ? (!j0(nkaVarArr[1].F) || nkaVarArr[1].F == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = nkaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                tiaVar.setTranslationX(measuredWidth);
            } else {
                tiaVar.setTranslationX(nkaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(tiaVar.getTranslationX()) / tiaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < nkaVarArr.length; i++) {
                if (nkaVarArr[i].getVisibility() == 0) {
                    xia xiaVar = nkaVarArr[i].h;
                    View childAt = xiaVar.getChildCount() == 0 ? null : xiaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (nkaVarArr[i].getTranslationX() / nkaVarArr[i].getMeasuredWidth())) * ((childAt == null ? -1 : RecyclerView.S(childAt)) == 0 ? childAt.getY() - xiaVar.getPaddingTop() : xiaVar.getChildCount() == 0 ? 0.0f : -gl.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / gl.O(48.0f)));
            float S1 = gl.S1(0.9f, 1.0f, l);
            tiaVar.setAlpha(l);
            tiaVar.setScaleX(S1);
            tiaVar.setScaleY(S1);
            tiaVar.setTranslationY(this.O1 + f2);
            f = abs;
        }
        gk3 gk3Var = this.S0;
        if (gk3Var != null) {
            gk3Var.setTranslationY(this.O1);
        }
        if (this.Y1 != f) {
            this.Y1 = f;
            invalidate();
        }
    }

    public final /* synthetic */ void C0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        e31.b0(this.y1).G(R.raw.chats_archived, 5000, sc6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void C1() {
        if (n0()) {
            post(new sha(this, (byte) 12));
            return;
        }
        zja zjaVar = this.K;
        if (zjaVar != null) {
            zjaVar.f();
        }
        fla flaVar = this.N;
        if (flaVar != null) {
            flaVar.f();
        }
        fla flaVar2 = this.O;
        if (flaVar2 != null) {
            flaVar2.f();
        }
        gla glaVar = this.M;
        if (glaVar != null) {
            glaVar.X(false);
        }
        fla flaVar3 = this.P;
        if (flaVar3 != null) {
            flaVar3.f();
        }
        bla blaVar = this.Q;
        if (blaVar != null) {
            blaVar.f();
        }
        ika ikaVar = this.R;
        if (ikaVar != null) {
            ikaVar.f();
        }
        cka ckaVar = this.f0;
        if (ckaVar != null) {
            ckaVar.f();
        }
        Iterator it = this.m2.values().iterator();
        while (it.hasNext()) {
            ((rla) it.next()).c.f();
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
        nka[] nkaVarArr = this.n0;
        if (!z) {
            if (Math.abs(nkaVarArr[1].getTranslationX()) < 1.0f) {
                nkaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.k1 ? -1 : 1));
                nkaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.i1;
                if (animatorSet != null) {
                }
                this.j1 = false;
            }
            T0(getTabProgress());
            return this.j1;
        }
        if (Math.abs(nkaVarArr[0].getTranslationX()) < 1.0f) {
            nkaVarArr[0].setTranslationX(0.0f);
            nkaVarArr[1].setTranslationX(nkaVarArr[0].getMeasuredWidth() * (this.k1 ? 1 : -1));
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

    public final void D1(nka nkaVar, boolean z) {
        boolean z2 = nkaVar.b && this.d;
        s89 fastScroll = nkaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = nkaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            nkaVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<s89, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new dg4(fastScroll));
                nkaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<s89, Float>) property, fastScroll.getAlpha(), 1.0f);
            nkaVar.c = ofFloat2;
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
        oia oiaVar = this.a0;
        if (oiaVar != null) {
            oiaVar.h();
            oiaVar.j();
        }
        l1(false);
        J1(z);
        dla dlaVar = this.U;
        if (dlaVar != null) {
            dlaVar.x.clear();
        }
        return true;
    }

    public final void E0(int i, long j) {
        h8b A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        m8b m8bVar = (m8b) A.h.remove(c);
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = ce7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = m8bVar.a;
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
                int i = pqb.z8;
                hf0 f0 = pqb.f0(c0(i), 5, -1);
                jrb M = nrb.M(i);
                r7Var.setBackground(f0);
                nrb.j(r7Var, f0, null, M, this.I1);
            }
        }
    }

    public final r7 F(Context context, int i, int i2, String str) {
        r7 r7Var;
        vna vnaVar = this.I;
        if (vnaVar != null) {
            r7Var = vnaVar.r().a(i, i2);
        } else {
            int i3 = pqb.z8;
            int c0 = c0(i3);
            int i4 = pqb.y8;
            r7 r7Var2 = new r7(context, null, c0, c0(i4), false, null);
            r7Var2.setIcon(i2);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(r7Var2, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
            this.Q0.add(r7Var2);
            m49 iconView = r7Var2.getIconView();
            kqb kqbVar = this.I1;
            if (iconView != null) {
                nrb.s(r7Var2.getIconView(), i4, kqbVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                jrb M = nrb.M(i3);
                r7Var2.setBackground(background);
                nrb.j(r7Var2, background, null, M, kqbVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new hb(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(int i, String str, long j) {
        h8b A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((m8b) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = ce7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.f(true);
    }

    public final void F1() {
        pia piaVar = this.b0;
        if (piaVar != null) {
            int M = gl.M(48.0f) + this.d2;
            gk3 gk3Var = this.S0;
            piaVar.setPaddingTop(M + (gk3Var != null ? (int) gk3Var.c(gl.M(7.0f)) : 0));
        }
    }

    public final void G0(boolean z) {
        long j = this.G;
        if (j != 0 || q0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i2 = t2[i];
            hla[] hlaVarArr = this.w1;
            if (hlaVarArr[i2].h && !z) {
                return;
            }
            long j2 = this.m1;
            if (fg3.B(j2)) {
                return;
            }
            hlaVarArr[i2].h = false;
            TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
            byte b = 2;
            if (i2 == 0) {
                byte b2 = hlaVarArr[i2].q;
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
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new qo6(this, hlaVarArr[i2].p, i2, b)), eVar.getClassGuid());
        }
    }

    public final void G1(boolean z) {
        pia piaVar;
        tia tiaVar;
        B(true, true);
        m49 m49Var = this.v0;
        if (m49Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((piaVar = this.b0) == null || !piaVar.g()) && ((tiaVar = this.c0) == null || !tiaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        m49Var.setAlpha(f);
        if (z) {
            j(U(1.0f) > 0.5f);
        } else if (this.A0 == 2) {
            j(this.s0 > 0.1f);
        } else {
            j(this.r0 < 0.1f);
        }
    }

    public boolean H() {
        return this instanceof pf5;
    }

    public final void H0(int i) {
        int i2;
        int i3 = 2;
        hla[] hlaVarArr = this.w1;
        if (i == 0) {
            byte b = hlaVarArr[0].q;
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
        hlaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, hlaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), hlaVarArr[i].p, null, null);
    }

    public final void H1(nka nkaVar) {
        boolean f1 = nkaVar.h.f1();
        if (f1) {
            nkaVar.h.setSectionsDrawBackground(this.c2);
        }
        nkaVar.setDrawPageBackground((!this.c2 || f1 || nkaVar.F == 15) ? false : true);
        if (nkaVar.F != 15) {
            nkaVar.setClipToOutline(false);
            nkaVar.setBackground(null);
            nkaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = nkaVar.P;
        if (drawable == null) {
            drawable = nkaVar.getBackground();
        }
        Drawable d = ro8.d(drawable, this.y1.getCurrentAccount(), this.m1, pqb.I.o());
        if (this.c2) {
            nkaVar.setBackground(null);
            nkaVar.setClipToOutline(false);
            nkaVar.setWallpaper(d);
        } else {
            nkaVar.setWallpaper(null);
            nkaVar.setBackground(d);
            nkaVar.setOutlineProvider(new xi((byte) 17));
            nkaVar.setClipToOutline(true);
        }
    }

    public final boolean I(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        nka[] nkaVarArr = this.n0;
        motionEvent.offsetLocation(x - nkaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - nkaVarArr[0].getY()) - nkaVarArr[0].h.getFastScroll().getY());
        return nkaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public int I0() {
        return 0;
    }

    public final void I1(nka nkaVar) {
        int i = nkaVar.F;
        boolean z = i == 0 || j0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = que.d(-1, -1.0f, ep7.D1, f, f2, f3, f3);
        d.topMargin = X(nkaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = nkaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        nkaVar.s.setLayoutParams(d);
    }

    public final boolean J(int i) {
        hla[] hlaVarArr = this.x1.n;
        if (hlaVarArr == null) {
            return false;
        }
        hla[] hlaVarArr2 = this.w1;
        if (i == 0) {
            hla hlaVar = hlaVarArr2[i];
            if (!hlaVar.h) {
                int[] iArr = hlaVar.f;
                int[] iArr2 = hlaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = hlaVarArr2[i].f;
            int[] iArr4 = hlaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        hlaVarArr2[i].a.addAll(hlaVarArr[i].a);
        hlaVarArr2[i].c.addAll(hlaVarArr[i].c);
        for (Map.Entry entry : hlaVarArr[i].d.entrySet()) {
            hlaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            hlaVarArr2[i].b[i2] = hlaVarArr[i].b[i2].clone();
            hla hlaVar2 = hlaVarArr2[i];
            int[] iArr5 = hlaVar2.j;
            hla hlaVar3 = hlaVarArr[i];
            iArr5[i2] = hlaVar3.j[i2];
            hlaVar2.i[i2] = hlaVar3.i[i2];
        }
        hlaVarArr2[i].e.addAll(hlaVarArr[i].e);
        return !hlaVarArr[i].a.isEmpty();
    }

    public final void J1(boolean z) {
        int i = 0;
        while (true) {
            nka[] nkaVarArr = this.n0;
            if (i >= nkaVarArr.length) {
                return;
            }
            int childCount = nkaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = nkaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof mha) {
                    ((mha) childAt).b(false, z);
                } else if (childAt instanceof vla) {
                    ((vla) childAt).i(false, z);
                } else if (childAt instanceof pha) {
                    ((pha) childAt).f(false, z);
                } else if (childAt instanceof iha) {
                    ((iha) childAt).e(false, z);
                } else if (childAt instanceof ex2) {
                    ((ex2) childAt).c(false, z);
                } else if (childAt instanceof xf3) {
                    ((xf3) childAt).d0(false, z);
                }
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v4 */
    public final boolean K(int i, rka rkaVar) {
        final ?? r14;
        rka rkaVar2;
        rka rkaVar3;
        l8b l8bVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        oia oiaVar;
        oia oiaVar2;
        ?? r11;
        byte b;
        String str;
        a8 a8Var;
        boolean z;
        rka rkaVar4;
        a8 a8Var2;
        a8 a8Var3;
        rla u1;
        boolean j0 = j0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        ce7 s1 = ce7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b2 = 3;
        byte b3 = 2;
        final byte b4 = 0;
        byte b5 = 1;
        if (t0(i) && h && (u1 = u1(i)) != null) {
            int i2 = u1.b;
            rkaVar.Z(R.drawable.menu_add_stories, new wha(this, i2, b4), sc6.M0(2131744447, null), false, true);
            g(rkaVar, eVar, this.m1, i2);
            rkaVar.Z(R.drawable.tabs_reorder, new wha(this, i2, b3), sc6.M0(2131744439, null), false, true);
            rkaVar.Z(R.drawable.msg_delete, new wha(this, i2, b2), sc6.M0(2131744445, null), true, true);
            rkaVar.H();
            h(rkaVar);
            return true;
        }
        byte b6 = 11;
        byte b7 = 7;
        byte b8 = 8;
        if (i == 14) {
            pia piaVar = this.b0;
            if (piaVar != null) {
                gw8 currentPage = piaVar.getCurrentPage();
                nza nzaVar = currentPage == null ? null : currentPage.e;
                if (nzaVar != null) {
                    long j2 = piaVar.c;
                    int i3 = piaVar.b;
                    boolean w = j2 == pdc.h(i3).e() ? true : j2 >= 0 ? false : fd2.w(5, ce7.s1(i3).M0(Long.valueOf(-j2)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (nzaVar.c) {
                        str = 0;
                        a8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        a8Var = rkaVar.Z(R.drawable.menu_sort_value, new x9a(nzaVar, runnableArr, b7), sc6.M0(2131750148, null), false, false);
                        z = true;
                    }
                    if (piaVar.b()) {
                        rkaVar.Z(R.drawable.menu_folder_add, new sha(this, (byte) 10), sc6.M0(2131750049, str), false, true);
                        z = true;
                    }
                    if (piaVar.e.h()) {
                        if (!nzaVar.i().isEmpty() || currentPage.d) {
                            rkaVar.Z(R.drawable.tabs_reorder, new sha(this, b6), sc6.M0(2131749983, str), false, true);
                            rkaVar4 = rkaVar;
                        } else {
                            rkaVar4 = rkaVar;
                        }
                        z = true;
                    } else {
                        rkaVar4 = rkaVar;
                    }
                    if (z) {
                        rkaVar4.H();
                    }
                    a8 K = rkaVar4.K(sc6.M0(2131750146, str));
                    a8 K2 = rkaVar4.K(sc6.M0(2131750150, str));
                    a8 K3 = rkaVar4.K(sc6.M0(2131750145, str));
                    a8 K4 = rkaVar4.K(sc6.M0(2131750147, str));
                    if (w) {
                        rkaVar4.H();
                        a8 K5 = rkaVar4.K(sc6.M0(2131750152, str));
                        a8Var3 = rkaVar4.K(sc6.M0(2131750151, str));
                        a8Var2 = K5;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    nza nzaVar2 = nzaVar;
                    q4a q4aVar = new q4a(a8Var, nzaVar2, K, K2, K3, K4, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = q4aVar;
                    q4aVar.run();
                    kw8.j(K, nzaVar2, runnableArr[0], 1);
                    kw8.j(K2, nzaVar2, runnableArr[0], 2);
                    kw8.j(K3, nzaVar2, runnableArr[0], 4);
                    kw8.j(K4, nzaVar2, runnableArr[0], 8);
                    if (w) {
                        kw8.j(a8Var4, nzaVar2, runnableArr[0], 256);
                        kw8.j(a8Var5, nzaVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || X1 == null || !X1.bot || !X1.bot_has_main_app || !X1.bot_can_edit || (oiaVar = this.a0) == null) {
            if (i == 11) {
                rkaVar.Z(R.drawable.msg_discussion, new sha(this, b7), sc6.M0(2131745584, null), false, true);
                rkaVar.H();
                rkaVar.Z(R.drawable.msg_home, new sha(this, b8), sc6.M0(2131754383, null), false, true);
                rkaVar.Z(R.drawable.msg_delete, new sha(this, (byte) 9), sc6.M0(2131751547, null), false, true);
                return true;
            }
            if ((i == 8 || t0(i)) && h) {
                r14 = 1;
                rkaVar2 = rkaVar;
                rkaVar2.Z(R.drawable.menu_album_add, new sha(this, b5), sc6.M0(2131744456, null), false, true);
                rkaVar2.H();
            } else {
                rkaVar2 = rkaVar;
                r14 = 1;
            }
            h(rkaVar2);
            if (fg3.B(j)) {
                return r14;
            }
            if (X1 != null && X1.bot) {
                return r14;
            }
            rkaVar2.Z(R.drawable.msg_calendar2, new wha(this, i, r14), sc6.M0(2131752615, null), false, true);
            if (this.g1 == null || s0() || (M0 = ce7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) == null || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                rkaVar3 = rkaVar;
            } else {
                rkaVar3 = rkaVar;
                rkaVar3.Z(R.drawable.msg_archive, new sha(this, (byte) 2), sc6.M0(2131747529, null), false, true);
            }
            hla[] hlaVarArr = this.w1;
            if (!j0) {
                hla hlaVar = hlaVarArr[0];
                if (!hlaVar.w || !hlaVar.v) {
                    boolean[] zArr = hlaVar.i;
                    if (zArr[0] && zArr[r14] && hlaVar.l) {
                        return r14;
                    }
                }
            }
            rkaVar3.H();
            final a8 K6 = rkaVar3.K(sc6.M0(2131748399, null));
            final a8 K7 = rkaVar3.K(sc6.M0(2131748398, null));
            if (!j0) {
                byte b9 = hlaVarArr[0].q;
                K6.setChecked((b9 == 0 || b9 == r14) ? r14 : false);
                byte b10 = hlaVarArr[0].q;
                K7.setChecked((b10 == 0 || b10 == 2) ? r14 : false);
                K6.setOnClickListener(new View.OnClickListener(this) { // from class: yha
                    public final /* synthetic */ sla b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = b4;
                        final a8 a8Var6 = K7;
                        final a8 a8Var7 = K6;
                        final sla slaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                slaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: aia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b13 = b12;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        sla slaVar2 = slaVar;
                                        switch (b13) {
                                            case 0:
                                                slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                slaVar2.x();
                                                break;
                                            default:
                                                slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                slaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                slaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: aia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        sla slaVar2 = slaVar;
                                        switch (b132) {
                                            case 0:
                                                slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                slaVar2.x();
                                                break;
                                            default:
                                                slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                slaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                K7.setOnClickListener(new View.OnClickListener(this) { // from class: yha
                    public final /* synthetic */ sla b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b11 = r14;
                        final a8 a8Var6 = K6;
                        final a8 a8Var7 = K7;
                        final sla slaVar = this.b;
                        switch (b11) {
                            case 0:
                                final byte b12 = 1;
                                slaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: aia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b12;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        sla slaVar2 = slaVar;
                                        switch (b132) {
                                            case 0:
                                                slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                slaVar2.x();
                                                break;
                                            default:
                                                slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                slaVar2.x();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b13 = 0;
                                slaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: aia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b132 = b13;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        sla slaVar2 = slaVar;
                                        switch (b132) {
                                            case 0:
                                                slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                slaVar2.x();
                                                break;
                                            default:
                                                slaVar2.w1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                slaVar2.x();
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
            final pla v1 = v1(i);
            if (v1 != null && (l8bVar = v1.s) != null) {
                K6.setChecked(l8bVar.n);
                K7.setChecked(v1.s.o);
            }
            final byte b11 = 0;
            K6.setOnClickListener(new View.OnClickListener(this) { // from class: xha
                public final /* synthetic */ sla b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b12 = b11;
                    final pla plaVar = v1;
                    final a8 a8Var6 = K7;
                    final a8 a8Var7 = K6;
                    sla slaVar = this.b;
                    switch (b12) {
                        case 0:
                            final byte b13 = 1;
                            slaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: zha
                                @Override // java.lang.Runnable
                                public final void run() {
                                    l8b l8bVar2;
                                    l8b l8bVar3;
                                    byte b14 = b13;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    pla plaVar2 = plaVar;
                                    switch (b14) {
                                        case 0:
                                            if (plaVar2 != null && (l8bVar2 = plaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                l8bVar2.n = z2;
                                                l8bVar2.o = z3;
                                                l8bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (plaVar2 != null && (l8bVar3 = plaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                l8bVar3.n = z4;
                                                l8bVar3.o = z5;
                                                l8bVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 0;
                            slaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: zha
                                @Override // java.lang.Runnable
                                public final void run() {
                                    l8b l8bVar2;
                                    l8b l8bVar3;
                                    byte b142 = b14;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    pla plaVar2 = plaVar;
                                    switch (b142) {
                                        case 0:
                                            if (plaVar2 != null && (l8bVar2 = plaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                l8bVar2.n = z2;
                                                l8bVar2.o = z3;
                                                l8bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (plaVar2 != null && (l8bVar3 = plaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                l8bVar3.n = z4;
                                                l8bVar3.o = z5;
                                                l8bVar3.d(true);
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
            K7.setOnClickListener(new View.OnClickListener(this) { // from class: xha
                public final /* synthetic */ sla b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b122 = b12;
                    final pla plaVar = v1;
                    final a8 a8Var6 = K6;
                    final a8 a8Var7 = K7;
                    sla slaVar = this.b;
                    switch (b122) {
                        case 0:
                            final byte b13 = 1;
                            slaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: zha
                                @Override // java.lang.Runnable
                                public final void run() {
                                    l8b l8bVar2;
                                    l8b l8bVar3;
                                    byte b142 = b13;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    pla plaVar2 = plaVar;
                                    switch (b142) {
                                        case 0:
                                            if (plaVar2 != null && (l8bVar2 = plaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                l8bVar2.n = z2;
                                                l8bVar2.o = z3;
                                                l8bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (plaVar2 != null && (l8bVar3 = plaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                l8bVar3.n = z4;
                                                l8bVar3.o = z5;
                                                l8bVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b14 = 0;
                            slaVar.A1(a8Var7, a8Var6, new Runnable() { // from class: zha
                                @Override // java.lang.Runnable
                                public final void run() {
                                    l8b l8bVar2;
                                    l8b l8bVar3;
                                    byte b142 = b14;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    pla plaVar2 = plaVar;
                                    switch (b142) {
                                        case 0:
                                            if (plaVar2 != null && (l8bVar2 = plaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                l8bVar2.n = z2;
                                                l8bVar2.o = z3;
                                                l8bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (plaVar2 != null && (l8bVar3 = plaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                l8bVar3.n = z4;
                                                l8bVar3.o = z5;
                                                l8bVar3.d(true);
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
        int itemsCount = oiaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().l4.A2.f()) {
            r11 = 0;
            oiaVar2 = oiaVar;
            b = 5;
            rkaVar.Z(R.drawable.msg_addbot, new sha(this, (byte) 3), sc6.M0(2131746436, null), false, true);
        } else {
            oiaVar2 = oiaVar;
            r11 = 0;
            b = 5;
        }
        if (itemsCount > 1 && !oiaVar2.d()) {
            rkaVar.Z(R.drawable.tabs_reorder, new sha(this, (byte) 4), sc6.M0(2131746409, r11), false, true);
        }
        if (itemsCount > 0) {
            rkaVar.Z(R.drawable.msg_select, new sha(this, b), sc6.M0(oiaVar2.d() ? 2131746407 : 2131746408, r11), false, true);
        }
        if (!TextUtils.isEmpty(oiaVar2.getCurrentLang())) {
            rkaVar.Z(R.drawable.msg_delete, new sha(this, (byte) 6), sc6.a0(r11, r11, 2131746410, i6c.K0(oiaVar2.getCurrentLang(), r11, r11)), true, true);
            return true;
        }
        return true;
    }

    public final void K1(float f) {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        nka[] nkaVarArr = this.n0;
        nka nkaVar = nkaVarArr[1];
        float f2 = 0.0f;
        if (nkaVar != null && nkaVar.F == 11) {
            f2 = 0.0f + f;
        }
        nka nkaVar2 = nkaVarArr[0];
        if (nkaVar2 != null && nkaVar2.F == 11) {
            f2 += 1.0f - f;
        }
        r7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        r7Var.setScaleX(f3);
        r7Var.setScaleY(f3);
        r7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final void L(int i, l99 l99Var, boolean z) {
        ska skaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((a66) l99Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    skaVar = null;
                    break;
                } else {
                    if (K0 <= ((ska) arrayList.get(i2)).b) {
                        skaVar = (ska) arrayList.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (skaVar == null) {
                skaVar = (ska) b00.g(1, arrayList);
            }
            if (skaVar != null) {
                v0(i, skaVar.d, skaVar.b + 1, z);
            }
        }
    }

    public final void L0() {
        l8b l8bVar;
        l8b l8bVar2;
        this.K1.a();
        cka ckaVar = this.f0;
        if (ckaVar != null && (l8bVar2 = ckaVar.s) != null && l8bVar2 != null) {
            l8bVar2.z(ckaVar.w);
        }
        nia niaVar = this.h0;
        if (niaVar != null && (l8bVar = niaVar.s) != null && l8bVar != null) {
            l8bVar.z(niaVar.w);
        }
        Iterator it = this.m2.values().iterator();
        while (it.hasNext()) {
            qla qlaVar = ((rla) it.next()).c;
            l8b l8bVar3 = qlaVar.s;
            if (l8bVar3 != null && l8bVar3 != null) {
                l8bVar3.z(qlaVar.w);
            }
        }
    }

    public final void L1() {
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        nka nkaVar = this.n0[1];
        boolean z = nkaVar != null && nkaVar.F == 11;
        if (z) {
            r7Var.setVisibility(0);
        }
        r7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new q58((byte) 12, (Object) this, z)).setDuration(420L).setInterpolator(t43.h).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        nka[] nkaVarArr;
        nka nkaVar;
        int i;
        r99 adapter;
        if (this.r1) {
            Object[] objArr = 0;
            int i2 = 0;
            while (true) {
                nkaVarArr = this.n0;
                if (i2 >= nkaVarArr.length) {
                    nkaVar = null;
                    break;
                }
                nkaVar = nkaVarArr[i2];
                if (nkaVar.F == this.s1) {
                    break;
                } else {
                    i2++;
                }
            }
            if (nkaVar != null) {
                boolean j0 = j0(nkaVar.F);
                float f = this.q1;
                hla[] hlaVarArr = this.w1;
                if (f != 1.0f) {
                    if (f == 0.0f) {
                        this.r1 = false;
                        if (this.s1 == 0) {
                            hlaVarArr[0].g(false);
                        }
                        nkaVar.n.setVisibility(8);
                        nkaVar.h.invalidate();
                        return;
                    }
                    boolean z = f > 0.2f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                    ofFloat.addUpdateListener(new oja(this, nkaVar, objArr == true ? 1 : 0));
                    ofFloat.addListener(new hq1(this, z, j0 ? 1 : 0, nkaVar));
                    ofFloat.setInterpolator(t43.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                    return;
                }
                this.r1 = false;
                int i3 = this.t1;
                int[] iArr = this.p1;
                iArr[j0 ? 1 : 0] = i3;
                if (!j0) {
                    kha.A(i3);
                } else if (W(nkaVar.F) >= 5) {
                    kha.E(this.t1);
                }
                for (int i4 = 0; i4 < nkaVarArr.length; i4++) {
                    nka nkaVar2 = nkaVarArr[i4];
                    if (nkaVar2 != null && nkaVar2.h != null && (((i = nkaVar2.F) == 0 || j0(i)) && (adapter = nkaVarArr[i4].h.getAdapter()) != null)) {
                        int b = adapter.b();
                        if (i4 == 0) {
                            hlaVarArr[0].g(false);
                        }
                        nkaVarArr[i4].n.setVisibility(8);
                        nkaVarArr[i4].x.x1(iArr[j0 ? 1 : 0]);
                        nkaVarArr[i4].h.c0();
                        nkaVarArr[i4].h.invalidate();
                        if (adapter.b() == b) {
                            gl.W3(nkaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                    }
                }
                if (this.s < 0) {
                    e1();
                    return;
                }
                for (int i5 = 0; i5 < nkaVarArr.length; i5++) {
                    nka nkaVar3 = nkaVarArr[i5];
                    if (nkaVar3.F == this.s1) {
                        View m = nkaVar3.r.m(this.s);
                        if (m != null) {
                            this.w = m.getTop();
                        }
                        nka nkaVar4 = nkaVarArr[i5];
                        nkaVar4.x.g1(this.s, (-nkaVar4.h.getPaddingTop()) + this.w);
                    }
                }
            }
        }
    }

    public final void M0(int i, View view, y57 y57Var, int i2) {
        String str;
        if (y57Var == null || this.r1) {
            return;
        }
        tia tiaVar = this.c0;
        if (tiaVar == null || !tiaVar.f) {
            int i3 = 0;
            i3 = 0;
            if (this.F1) {
                int i4 = 8;
                if (i2 == 8 && !p()) {
                    return;
                }
                char c = y57.B0(y57Var.k) == this.m1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.c1;
                if (sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0) {
                    sparseArrayArr[c].remove(y57Var.e1());
                    if (!y57Var.s(null, false)) {
                        this.d1--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(y57Var.e1(), y57Var);
                    if (!y57Var.s(null, false)) {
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
                if (view instanceof mha) {
                    ((mha) view).b(sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0, true);
                } else if (view instanceof wla) {
                    ((wla) view).b(0, sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0, true);
                } else if (view instanceof pha) {
                    ((pha) view).f(sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0, true);
                } else if (view instanceof iha) {
                    ((iha) view).e(sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0, true);
                } else if (view instanceof ex2) {
                    ((ex2) view).c(sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0, true);
                } else if (view instanceof vla) {
                    ((vla) view).i(sparseArrayArr[c].indexOfKey(y57Var.e1()) >= 0, true);
                }
            } else {
                zia ziaVar = this.u1;
                hla[] hlaVarArr = this.w1;
                e eVar = this.y1;
                if (i2 == 0) {
                    hla hlaVar = hlaVarArr[i2];
                    int i5 = i - hlaVar.m;
                    if (i5 >= 0 && i5 < hlaVar.a.size()) {
                        PhotoViewer.q0().T1(null, eVar, null);
                        PhotoViewer.q0().n1(hlaVarArr[i2].a, i5, this.m1, this.f1, this.G, ziaVar);
                    }
                } else if (i2 == 2 || i2 == 4) {
                    if (view instanceof iha) {
                        ((iha) view).a();
                    }
                } else if (i2 == 5) {
                    PhotoViewer.q0().T1(null, eVar, null);
                    int indexOf = hlaVarArr[i2].a.indexOf(y57Var);
                    if (indexOf < 0) {
                        PhotoViewer.q0().n1(me4.t(y57Var), 0, 0L, 0L, 0L, ziaVar);
                    } else {
                        PhotoViewer.q0().n1(hlaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, ziaVar);
                    }
                } else if (i2 == 1) {
                    if (view instanceof mha) {
                        mha mhaVar = (mha) view;
                        TLRPC.Document F0 = y57Var.F0();
                        if (mhaVar.H) {
                            if (y57Var.x()) {
                                PhotoViewer.q0().T1(null, eVar, null);
                                int indexOf2 = hlaVarArr[i2].a.indexOf(y57Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.q0().n1(me4.t(y57Var), 0, 0L, 0L, 0L, ziaVar);
                                    return;
                                } else {
                                    PhotoViewer.q0().n1(hlaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, ziaVar);
                                    return;
                                }
                            }
                            gl.r2(y57Var, eVar.getParentActivity(), eVar);
                        } else if (mhaVar.G) {
                            eVar.getFileLoader().g(F0);
                            mhaVar.f(true);
                        } else {
                            y57 message = mhaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().Y(F0, message, 0, 0);
                            mhaVar.f(true);
                        }
                    }
                } else if (i2 == 3) {
                    try {
                        TLRPC.WebPage webPage = y57.n1(y57Var.k) != null ? y57.n1(y57Var.k).webpage : null;
                        if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            str = null;
                        } else {
                            if (webPage.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.H1;
                                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(y57Var) == null) {
                                    eVar.createArticleViewer(false).L(y57Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = webPage.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                rv3.J0(eVar, y57Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                return;
                            }
                            str = webPage.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((pha) view).F;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            Y0(str);
                        }
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                } else if (j0(i2)) {
                    pla v1 = v1(i2);
                    l8b l8bVar = v1 != null ? v1.s : null;
                    if (l8bVar == null) {
                        return;
                    }
                    cfb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int e1 = y57Var.e1();
                    a9b a = a9b.a(this.n0[0].h);
                    a.e = new ud9(l8bVar, (byte) 29);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i3 = gl.M(68.0f);
                    }
                    a.s += i3;
                    orCreateStoryViewer.G(context, e1, l8bVar, a);
                }
            }
            E1();
        }
    }

    public final void M1() {
        boolean z;
        l8b l8bVar;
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
            y57 y57Var = (y57) sparseArrayArr[0].valueAt(i);
            cka ckaVar = this.f0;
            if (ckaVar != null && (l8bVar = ckaVar.s) != null && !l8bVar.m(y57Var.e1())) {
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

    public final boolean N0(y57 y57Var, View view, int i, boolean z) {
        tia tiaVar;
        final TL_stories.StoryItem storyItem;
        cka ckaVar;
        l8b l8bVar;
        final byte b = 0;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && y57Var != null && ((tiaVar = this.c0) == null || !tiaVar.f)) {
                gl.u1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i2 = 8;
                final byte b2 = 1;
                if (!z || (!(t0(getClosestTab()) || getClosestTab() == 8) || this.F1)) {
                    char c = y57.B0(y57Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(y57Var.e1(), y57Var);
                    if (!y57Var.s(null, false)) {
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
                    if (view instanceof mha) {
                        ((mha) view).b(true, true);
                    } else if (view instanceof wla) {
                        ((wla) view).b(i, true, true);
                    } else if (view instanceof pha) {
                        ((pha) view).f(true, true);
                    } else if (view instanceof iha) {
                        ((iha) view).e(true, true);
                    } else if (view instanceof ex2) {
                        ((ex2) view).c(true, true);
                    } else if (view instanceof vla) {
                        ((vla) view).i(true, true);
                    }
                    if (!this.F1) {
                        l1(true);
                    }
                    J0(sparseArrayArr[0]);
                    E1();
                    return true;
                }
                if (view instanceof vla) {
                    vla vlaVar = (vla) view;
                    vlaVar.k(vlaVar.r, vlaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = y57Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean t0 = t0(getClosestTab());
                    gv5 L = gv5.L(eVar, view);
                    gv5 M = L.M();
                    M.b(R.drawable.ic_ab_back, sc6.M0(2131753741, null), new xn1(L, b), false);
                    M.k();
                    gv5.e(M, getStoriesController().A(j, true), hashSet, true, new hp9((Object) this, (Object) storyItem2, (Object) L, (byte) 20), new ku0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 21));
                    L.b(R.drawable.menu_album_add, sc6.M0(2131744454, null), new b10(L, M, (byte) 11), false);
                    L.k();
                    final sla slaVar = this;
                    L.b(R.drawable.msg_select, sc6.M0(2131744438, null), new fia((Object) slaVar, (Object) y57Var, (Object) view, i, (byte) 0), false);
                    final byte b3 = 3;
                    if (t0) {
                        int s1 = slaVar.s1(slaVar.getClosestTab());
                        String v = slaVar.getStoriesController().v(s1, j);
                        L.b(R.drawable.tabs_reorder, sc6.M0(2131744439, null), new wha(slaVar, s1, (byte) 4), false);
                        String M0 = sc6.M0(2131744440, null);
                        fia fiaVar = new fia((byte) 1, s1, (Serializable) v, (Object) this, (Object) storyItem2);
                        slaVar = this;
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, M0, fiaVar, false);
                    } else {
                        storyItem = storyItem2;
                        if (slaVar.getClosestTab() == 8 && (ckaVar = slaVar.f0) != null && (l8bVar = ckaVar.s) != null) {
                            if (l8bVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, sc6.M0(2131744436, null), new Runnable(slaVar) { // from class: eia
                                    public final /* synthetic */ sla b;

                                    {
                                        this.b = slaVar;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        sla slaVar2 = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, slaVar2.I1, slaVar2.getContext());
                                                String M02 = sc6.M0(2131751444, null);
                                                hd hdVar = alertDialog$Builder.a;
                                                hdVar.S = M02;
                                                hdVar.U = sc6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(sc6.M0(2131751555, null), new iia(slaVar2, storyItem3));
                                                alertDialog$Builder.g(sc6.M0(2131752562, null), new eu9((byte) 19));
                                                hdVar.show();
                                                hdVar.h();
                                                break;
                                            case 1:
                                                slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                slaVar2.C0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, sc6.M0(2131744441, null), new Runnable(slaVar) { // from class: eia
                                    public final /* synthetic */ sla b;

                                    {
                                        this.b = slaVar;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        sla slaVar2 = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, slaVar2.I1, slaVar2.getContext());
                                                String M02 = sc6.M0(2131751444, null);
                                                hd hdVar = alertDialog$Builder.a;
                                                hdVar.S = M02;
                                                hdVar.U = sc6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(sc6.M0(2131751555, null), new iia(slaVar2, storyItem3));
                                                alertDialog$Builder.g(sc6.M0(2131752562, null), new eu9((byte) 19));
                                                hdVar.show();
                                                hdVar.h();
                                                break;
                                            case 1:
                                                slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                slaVar2.C0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, sc6.M0(2131744446, null), new Runnable(slaVar) { // from class: eia
                            public final /* synthetic */ sla b;

                            {
                                this.b = slaVar;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                sla slaVar2 = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, slaVar2.I1, slaVar2.getContext());
                                        String M02 = sc6.M0(2131751444, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M02;
                                        hdVar.U = sc6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(sc6.M0(2131751555, null), new iia(slaVar2, storyItem3));
                                        alertDialog$Builder.g(sc6.M0(2131752562, null), new eu9((byte) 19));
                                        hdVar.show();
                                        hdVar.h();
                                        break;
                                    case 1:
                                        slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        slaVar2.C0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, sc6.M0(2131751555, null), new Runnable(slaVar) { // from class: eia
                        public final /* synthetic */ sla b;

                        {
                            this.b = slaVar;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            sla slaVar2 = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, slaVar2.I1, slaVar2.getContext());
                                    String M02 = sc6.M0(2131751444, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M02;
                                    hdVar.U = sc6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(sc6.M0(2131751555, null), new iia(slaVar2, storyItem3));
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), new eu9((byte) 19));
                                    hdVar.show();
                                    hdVar.h();
                                    break;
                                case 1:
                                    slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    slaVar2.a1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    slaVar2.C0(storyItem3);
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
        pia piaVar;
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
        kla klaVar;
        pja pjaVar = this.L0;
        if (pjaVar == null) {
            return;
        }
        boolean z11 = !this.G1.u() ? false : z;
        boolean z12 = (this.W == null || (klaVar = this.x1) == null || !klaVar.f) ? false : true;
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
        int i14 = ((fg3.D(j) || fg3.y(j)) && !fg3.B(j) && (((userFull = this.h1) != null && userFull.stories_pinned_available) || (((chatFull = this.g1) != null && chatFull.stories_pinned_available) || s0())) && i0()) ? i : 0;
        pia piaVar2 = this.b0;
        int i15 = i13;
        boolean z14 = (piaVar2 == null || (((userFull3 = this.h1) == null || userFull3.stargifts_count <= 0) && ((chatFull3 = this.g1) == null || chatFull3.stargifts_count <= 0))) ? false : i;
        int i16 = i14;
        TLRPC.ChatFull chatFull4 = this.g1;
        if (chatFull4 != null) {
            profileTab2 = chatFull4.main_tab;
        } else {
            TLRPC.UserFull userFull5 = this.h1;
            if (userFull5 == null) {
                profileTab = null;
                boolean z15 = z11;
                int i17 = this.U1 == pjaVar.o0 ? i : 0;
                boolean z16 = (i16 == 0 || i15 != 0) ? i : false;
                int i18 = i17;
                i2 = z16 == pjaVar.d(8) ? i18 + 1 : i18;
                if (z13 != pjaVar.d(13)) {
                    i2++;
                }
                if (q0() != pjaVar.d(8)) {
                    i2++;
                }
                if (z14 == pjaVar.d(14) || (piaVar2 != null && z14 && this.T1 != piaVar2.getLastEmojisHash())) {
                    i2++;
                }
                s0 = s0();
                int i19 = 14;
                fka fkaVar = this.d0;
                int[] iArr2 = this.a1;
                if (s0) {
                    z2 = z14;
                    int i20 = i2;
                    int i21 = (fkaVar.d == null ? i : false) == pjaVar.d(7) ? i20 + 1 : i20;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i8 = 0;
                    } else {
                        z9 = false;
                        i8 = 0;
                    }
                    int i22 = i21;
                    int i23 = z9 == pjaVar.d(i8) ? i22 + 1 : i22;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i9 = z10;
                    } else {
                        i9 = i;
                        z10 = false;
                    }
                    int i24 = i23;
                    int i25 = z10 == pjaVar.d(i9) ? i24 + 1 : i24;
                    if (fg3.B(j)) {
                        i10 = i25;
                    } else {
                        int i26 = i25;
                        int i27 = (iArr2[3] <= 0) == pjaVar.d(3) ? i26 + 1 : i26;
                        i10 = (iArr2[4] <= 0) == pjaVar.d(4) ? i27 + 1 : i27;
                    }
                    int i28 = i11;
                    int i29 = (iArr2[2] <= 0) == pjaVar.d(2) ? i28 + 1 : i28;
                    int i30 = (iArr2[5] <= 0) == pjaVar.d(5) ? i29 + 1 : i29;
                    int i31 = (iArr2[6] <= 0) == pjaVar.d(6) ? i30 + 1 : i30;
                    boolean z17 = !this.T.d.isEmpty();
                    int i32 = i31;
                    i2 = z17 != pjaVar.d(10) ? i32 + 1 : i32;
                    z3 = h0() && !eVar.getMessagesController().F1().b && eVar.getMessagesController().F1().e();
                    z4 = z17;
                    if (z3 != pjaVar.d(11)) {
                        i2++;
                    }
                    if (z12 != pjaVar.d(12)) {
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
                        TransitionManager.beginDelayedTransition(pjaVar.getTabsContainer(), transitionSet);
                        pjaVar.V = pjaVar.w;
                        pjaVar.W = pjaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray f = pjaVar.f();
                    if (i2 > 3) {
                        f = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (q0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, sc6.M0(2131746354, null)));
                        pjaVar.c0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i15 != 0) {
                        arrayList.add(new Pair(8, sc6.M0(2131746411, str)));
                    } else if ((fg3.D(j) || fg3.y(j)) && !fg3.B(j) && ((((userFull2 = this.h1) != null && userFull2.stories_pinned_available) || (((chatFull2 = this.g1) != null && chatFull2.stories_pinned_available) || s0())) && i0())) {
                        if (k0()) {
                            arrayList.add(new Pair(9, sc6.M0(2131746446, null)));
                            pjaVar.c0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, sc6.M0(2131746354, null)));
                            if (s0()) {
                                arrayList.add(new Pair(9, sc6.M0(2131746446, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M02 = sc6.M0(2131746395, null);
                        HashMap hashMap = kw8.V;
                        nza nzaVar = piaVar2.d;
                        Object obj2 = "";
                        if (nzaVar == null) {
                            piaVar = piaVar2;
                            sparseArray = f;
                            num = 4;
                            str6 = M02;
                            i3 = i12;
                        } else {
                            ArrayList arrayList2 = nzaVar.l;
                            str6 = M02;
                            i3 = i12;
                            sparseArray = f;
                            num = 4;
                            Pair pair = new Pair(Integer.valueOf(pdc.t0), Long.valueOf(piaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (nzaVar.i && (obj = (CharSequence) hashMap.get(pair)) != null) {
                                    obj2 = obj;
                                }
                                piaVar = piaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i33 = 0;
                                while (true) {
                                    piaVar = piaVar2;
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
                                    piaVar2 = piaVar;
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
                                    this.T1 = piaVar.getLastEmojisHash();
                                }
                                i6 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i6];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr2)));
                                this.T1 = piaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i6 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i6];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        arrayList.add(new Pair(14, TextUtils.concat(charSequenceArr22)));
                        this.T1 = piaVar.getLastEmojisHash();
                    } else {
                        sparseArray = f;
                        num = 4;
                        i3 = i12;
                        z8 = z5;
                    }
                    if (z6) {
                        arrayList.add(new Pair(13, sc6.M0(2131746411, null)));
                    }
                    int i35 = 2131745133;
                    if (!s0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, sc6.M0(2131745627, null)));
                        } else {
                            str3 = null;
                        }
                        if (fkaVar.d != null) {
                            arrayList.add(new Pair(7, sc6.M0(2131749175, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && fkaVar.d == null) {
                                arrayList.add(new Pair(0, sc6.M0(2131745126, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, sc6.M0(2131745127, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, sc6.M0(2131745613, str4)));
                                    ce7.e1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] <= 0) {
                                    str5 = null;
                                    arrayList.add(new Pair(1, sc6.M0(2131745134, null)));
                                } else {
                                    str5 = null;
                                }
                                if (fg3.B(j)) {
                                    if (iArr[3] > 0) {
                                        arrayList.add(new Pair(3, sc6.M0(2131745130, str5)));
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, sc6.M0(2131745125, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, sc6.M0(2131745123, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, sc6.M0(2131745125, str5)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, sc6.M0(2131745122, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, sc6.M0(2131745133, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, sc6.M0(2131745132, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, sc6.M0(i3 > 0 ? 2131745038 : 2131745034, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z8) {
                        }
                        if (iArr[1] <= 0) {
                        }
                        if (fg3.B(j)) {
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
                    if (pjaVar.o0) {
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
                                        M0 = sc6.M0(2131745126, null);
                                    } else if (i36 == 1) {
                                        M0 = sc6.M0(2131745134, null);
                                    } else if (i36 == 2) {
                                        M0 = sc6.M0(2131745122, null);
                                    } else if (i36 == 3) {
                                        M0 = sc6.M0(2131745130, null);
                                    } else if (i36 == 4) {
                                        M0 = sc6.M0(2131745125, null);
                                    } else if (i36 == 5) {
                                        M0 = sc6.M0(i35, null);
                                    } else if (i36 == 8) {
                                        M0 = sc6.M0(2131746354, null);
                                    } else if (i36 != i19) {
                                        str2 = null;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = sc6.M0(2131746395, null);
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
                                if (pjaVar.d(((Integer) pair2.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    pjaVar.a(((Integer) pair2.first).intValue(), (CharSequence) pair2.second, sparseArray2);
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
                this.U1 = pjaVar.o0;
                pjaVar.c();
                S0();
                C();
            }
            profileTab2 = userFull5.main_tab;
        }
        profileTab = profileTab2;
        boolean z152 = z11;
        if (this.U1 == pjaVar.o0) {
        }
        if (i16 == 0) {
        }
        int i182 = i17;
        if (z16 == pjaVar.d(8)) {
        }
        if (z13 != pjaVar.d(13)) {
        }
        if (q0() != pjaVar.d(8)) {
        }
        if (z14 == pjaVar.d(14)) {
        }
        i2++;
        s0 = s0();
        int i192 = 14;
        fka fkaVar2 = this.d0;
        int[] iArr22 = this.a1;
        if (s0) {
        }
        if (i2 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.U1 = pjaVar.o0;
        pjaVar.c();
        S0();
        C();
    }

    public final String O(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        oia oiaVar;
        if (!l0()) {
            return sc6.M0(2131752990, null);
        }
        if (z && (oiaVar = this.a0) != null) {
            return oiaVar.getBotPreviewsSubtitle();
        }
        cka ckaVar = this.f0;
        if (ckaVar == null || ckaVar.s == null) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < ckaVar.s.i.size(); i3++) {
                y57 y57Var = (y57) ckaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = y57Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (y57.J4(messageMedia.document)) {
                        i2++;
                    } else if (y57Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i2 == 0) {
            return sc6.M0(2131752990, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(sc6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(sc6.G(i2, "Videos", new Object[0]));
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
        nka[] nkaVarArr = this.n0;
        nka nkaVar = nkaVarArr[0];
        if (nkaVar == null) {
            return null;
        }
        int i = nkaVar.F;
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
                kha.A(R);
            } else if (W(nkaVarArr[0].F) >= 5 || t0(nkaVarArr[0].F)) {
                kha.E(R);
            }
            l(R);
        }
        return Boolean.valueOf(R != R(j0 ? 1 : 0, R, true));
    }

    public final nka P(int i) {
        int i2 = 0;
        while (true) {
            nka[] nkaVarArr = this.n0;
            if (i2 >= nkaVarArr.length) {
                return null;
            }
            nka nkaVar = nkaVarArr[i2];
            if (nkaVar != null && nkaVar.F == i) {
                return nkaVar;
            }
            i2++;
        }
    }

    public final void P0(float f) {
        nka[] nkaVarArr = this.n0;
        if (f != 1.0f || nkaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                nkaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                nkaVarArr[1].setTranslationX(nkaVarArr[0].getMeasuredWidth() - (nkaVarArr[0].getMeasuredWidth() * f));
            } else {
                nkaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                nkaVarArr[1].setTranslationX((nkaVarArr[0].getMeasuredWidth() * f) - nkaVarArr[0].getMeasuredWidth());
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
                nka nkaVar = nkaVarArr[0];
                nkaVarArr[0] = nkaVarArr[1];
                nkaVarArr[1] = nkaVar;
                nkaVar.setVisibility(8);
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
        nka[] nkaVarArr = this.n0;
        nka nkaVar = nkaVarArr[0];
        if (nkaVar == null) {
            return null;
        }
        if (this.n1 && j0(nkaVar.F)) {
            return null;
        }
        int i = nkaVarArr[0].F;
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
                kha.A(R);
            } else if (W(nkaVarArr[0].F) >= 5 || t0(nkaVarArr[0].F)) {
                kha.E(R);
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
        nla nlaVar = this.h0.x;
        if (nlaVar != null) {
            nlaVar.b(z && getClosestTab() == 9);
        }
        nla nlaVar2 = this.f0.x;
        if (nlaVar2 != null) {
            nlaVar2.b(z && getClosestTab() == 8);
        }
        for (rla rlaVar : this.m2.values()) {
            qla qlaVar = rlaVar.c;
            if (qlaVar.s != null) {
                qlaVar.x.b(z && getClosestTab() == rlaVar.a);
            }
        }
        r7 r7Var = this.q0;
        if (r7Var != null) {
            mja mjaVar = this.M0;
            r7Var.setSearchFieldHint(sc6.M0((mjaVar != null && mjaVar.a() && getSelectedTab() == 11) ? 2131745588 : 2131745556, null));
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
        nka[] nkaVarArr = this.n0;
        nka nkaVar = nkaVarArr[1];
        if (nkaVar != null && f0(nkaVar.F)) {
            f2 = 0.0f + f;
        }
        nka nkaVar2 = nkaVarArr[0];
        return (nkaVar2 == null || !f0(nkaVar2.F)) ? f2 : (1.0f - f) + f2;
    }

    public final void U0(int i, long j, e eVar) {
        new v4a(eVar, j, this.p1[1], new iv7(this, j, i, (byte) 1)).show();
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (k0()) {
            return 0.0f;
        }
        nka[] nkaVarArr = this.n0;
        nka nkaVar = nkaVarArr[1];
        if (nkaVar != null && p0(nkaVar.F) && nkaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        nka nkaVar2 = nkaVarArr[0];
        return (nkaVar2 == null || !p0(nkaVar2.F) || nkaVarArr[0].F == 11) ? f2 : (1.0f - f) + f2;
    }

    public final void V0(int i, long j, e eVar) {
        ij.s0(eVar, sc6.M0(2131751555, null), gl.T2(sc6.a0(null, null, 2131744444, getStoriesController().v(i, j))), sc6.M0(2131751555, null), true, new sb2((Object) this, j, i, (byte) 5));
    }

    public final int W(int i) {
        pla v1;
        l8b l8bVar;
        if (!j0(i) || (v1 = v1(i)) == null || (l8bVar = v1.s) == null) {
            return 0;
        }
        return l8bVar.g();
    }

    public final void W0(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        kqb resourceProvider = eVar.getResourceProvider();
        kf kfVar = new kf((Object) this, j, i, (byte) 6);
        Pattern pattern = ij.a;
        ij.O(context, eVar, sc6.M0(2131744431, null), sc6.M0(2131744430, null), sc6.M0(2131744429, null), v, 12, sc6.M0(2131745997, null), resourceProvider, kfVar);
    }

    public final int X(int i) {
        tia tiaVar = this.c0;
        return (int) ((tiaVar == null || !(t0(i) || i == 8)) ? 0.0f : tiaVar.getVisibilityFactor() * gl.M(40.0f));
    }

    public final void X0(int i, boolean z) {
        nka[] nkaVarArr = this.n0;
        if (nkaVarArr[0].F == i) {
            return;
        }
        nka nkaVar = nkaVarArr[1];
        nkaVar.F = i;
        nkaVar.setVisibility(0);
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
            n01.u(eVar.getParentActivity(), str);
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
            nka[] nkaVarArr = this.n0;
            if (i2 >= nkaVarArr.length) {
                break;
            }
            nka nkaVar = nkaVarArr[i2];
            if (nkaVar != null) {
                int i4 = nkaVar.F;
                if ((z && i == 8 && t0(i4)) || i4 == i) {
                    i3++;
                    width = nkaVarArr[i2].getTranslationX();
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
        cka ckaVar = this.f0;
        if (ckaVar == null || ckaVar.s == null) {
            return;
        }
        e eVar = this.y1;
        if (z && arrayList.size() > eVar.getMessagesController().l4.x2.f()) {
            b00.v(sc6.G(eVar.getMessagesController().l4.x2.f(), "StoriesPinLimit", new Object[0]), e31.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        l8b l8bVar = ckaVar.s;
        int i = l8bVar.c;
        ArrayList arrayList2 = l8bVar.g;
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
        boolean z3 = arrayList3.size() > ce7.s1(i).l4.x2.f();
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
                l8bVar.d(true);
                TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                tL_togglePinnedToTop.id.addAll(arrayList2);
                tL_togglePinnedToTop.peer = ce7.s1(i).j1(l8bVar.d);
                ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new gf2((byte) 11));
            }
            z2 = z3;
        }
        if (z2) {
            b00.v(sc6.G(eVar.getMessagesController().l4.x2.f(), "StoriesPinLimit", new Object[0]), e31.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            e31.b0(eVar).I(R.raw.ic_pin, gl.T2(sc6.G(arrayList.size(), "StoriesPinned", new Object[0])), sc6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            b00.v(sc6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), e31.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Ci));
        hashSet.add(Integer.valueOf(pqb.d6));
        hashSet.add(Integer.valueOf(pqb.Ai));
        hashSet.add(Integer.valueOf(pqb.Bi));
        hashSet.add(Integer.valueOf(pqb.K6));
        hashSet.add(Integer.valueOf(pqb.J6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.sj));
        hashSet.add(Integer.valueOf(pqb.zi));
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.Z8));
        hashSet.add(Integer.valueOf(pqb.X8));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.li));
        hashSet.add(Integer.valueOf(pqb.e7));
        hashSet.add(Integer.valueOf(pqb.f7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.x7));
        hashSet.add(Integer.valueOf(pqb.t7));
        hashSet.add(Integer.valueOf(pqb.w7));
        hashSet.add(Integer.valueOf(pqb.be));
        hashSet.add(Integer.valueOf(pqb.nd));
    }

    public final float b0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            nka[] nkaVarArr = this.n0;
            if (i2 >= nkaVarArr.length) {
                return f;
            }
            nka nkaVar = nkaVarArr[i2];
            if (nkaVar != null) {
                int i3 = nkaVar.F;
                if ((z && i == 8 && t0(i3)) || i3 == i) {
                    f = (1.0f - Math.abs(nkaVarArr[i2].getTranslationX() / getWidth())) + f;
                }
            }
            i2++;
        }
    }

    public final boolean b1(MotionEvent motionEvent, boolean z) {
        nka nkaVar;
        oia oiaVar;
        int closestTab = getClosestTab();
        pja pjaVar = this.L0;
        int i = -1;
        int i2 = pjaVar.P.get(pjaVar.n + (z ? 1 : -1), -1);
        tia tiaVar = this.c0;
        if (tiaVar != null) {
            if (t0(closestTab) || closestTab == 8) {
                llc llcVar = tiaVar.b;
                i = llcVar.c0.get(llcVar.G + (z ? 1 : -1), -1);
            } else if (t0(i2) || i2 == 8) {
                i = tiaVar.getCurrentAlbumId();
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
                nka[] nkaVarArr = this.n0;
                nka nkaVar2 = nkaVarArr[0];
                if (nkaVar2 != null && nkaVar2.F == 13 && (oiaVar = this.a0) != null) {
                    uq0 uq0Var = oiaVar.n;
                    if (!z) {
                    }
                }
                nka nkaVar3 = nkaVarArr[0];
                pia piaVar = this.b0;
                if (nkaVar3 != null && nkaVar3.F == 14 && piaVar != null) {
                    uq0 uq0Var2 = piaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (nkaVar = nkaVarArr[0]) == null || nkaVar.F != 13) && ((piaVar == null || !piaVar.g()) && (tiaVar == null || !tiaVar.f))) {
                    G1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    g0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    pjaVar.setEnabled(false);
                    nka nkaVar4 = nkaVarArr[1];
                    nkaVar4.F = i2;
                    nkaVar4.setVisibility(0);
                    this.k1 = z;
                    z1(true);
                    if (z) {
                        nkaVarArr[1].setTranslationX(nkaVarArr[0].getMeasuredWidth());
                    } else {
                        nkaVarArr[1].setTranslationX(-nkaVarArr[0].getMeasuredWidth());
                    }
                    T0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final int c0(int i) {
        kqb kqbVar = this.I1;
        return kqbVar != null ? kqbVar.h(i) : pqb.w0(null, i, false);
    }

    public final boolean d0() {
        return this.y1.getConnectionsManager().getConnectionState() == 3;
    }

    public final void d1(r99 r99Var) {
        if (r99Var instanceof mla) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (r99Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        bla blaVar = this.Q;
        if (r99Var == blaVar) {
            blaVar.r = null;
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
    @Override // ap7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xia xiaVar;
        y57 y57Var;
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
        zja zjaVar;
        xia xiaVar2;
        int i7;
        int i8;
        xia xiaVar3;
        int i9 = ep7.V;
        r99 r99Var = this.R;
        r99 r99Var2 = this.P;
        gla glaVar = this.M;
        r99 r99Var3 = this.O;
        r99 r99Var4 = this.N;
        e eVar = this.y1;
        bla blaVar = this.Q;
        zja zjaVar2 = this.K;
        long j = this.m1;
        nka[] nkaVarArr = this.n0;
        hla[] hlaVarArr = this.w1;
        if (i == i9) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != hlaVarArr[intValue3].p) {
                if (this.x1 == null || !hlaVarArr[intValue3].a.isEmpty() || hlaVarArr[intValue3].o || !J(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    r99Var = zjaVar2;
                } else if (intValue3 == 1) {
                    r99Var = r99Var4;
                } else if (intValue3 == 2) {
                    r99Var = r99Var3;
                } else if (intValue3 == 3) {
                    r99Var = glaVar;
                } else if (intValue3 == 4) {
                    r99Var = r99Var2;
                } else if (intValue3 != 5) {
                    r99Var = intValue3 == 15 ? blaVar : null;
                }
                if (r99Var != null) {
                    for (int i10 = 0; i10 < nkaVarArr.length; i10++) {
                        nka nkaVar = nkaVarArr[i10];
                        if (nkaVar != null && (xiaVar2 = nkaVar.h) != null && xiaVar2.getAdapter() == r99Var) {
                            nkaVarArr[i10].h.F0();
                        }
                    }
                    r99Var.f();
                }
                this.e1 = true;
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[2];
            boolean B = fg3.B(j);
            int i11 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                hlaVarArr[intValue3].f[i11] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                r99Var = zjaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                r99Var = r99Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                r99Var = r99Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                r99Var = glaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                r99Var = r99Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                r99Var = blaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                r99Var = null;
            }
            int size2 = hlaVarArr[i7].a.size();
            if (r99Var != null) {
                i8 = r99Var.b();
                if (r99Var instanceof g99) {
                    ((g99) r99Var).L();
                }
            } else {
                i8 = 0;
            }
            hlaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r13 = 1;
                int size3 = arrayList.size() - 1;
                while (size3 >= 0) {
                    y57 y57Var2 = (y57) arrayList.get(size3);
                    if (hlaVarArr[i7].a(y57Var2, i11, r13, B)) {
                        sparseBooleanArray.put(y57Var2.e1(), r13);
                        hla hlaVar = hlaVarArr[i7];
                        int i12 = hlaVar.m - r13;
                        hlaVar.m = i12;
                        if (i12 < 0) {
                            hlaVar.m = 0;
                        }
                    }
                    size3--;
                    r13 = 1;
                }
                hlaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                hla hlaVar2 = hlaVarArr[i7];
                if (hlaVar2.l) {
                    hlaVar2.m = 0;
                }
            } else {
                ?? r12 = 0;
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    y57 y57Var3 = (y57) arrayList.get(i13);
                    if (hlaVarArr[i7].a(y57Var3, i11, r12, B)) {
                        sparseBooleanArray.put(y57Var3.e1(), true);
                        hla hlaVar3 = hlaVarArr[i7];
                        int i14 = hlaVar3.n - 1;
                        hlaVar3.n = i14;
                        if (i14 < 0) {
                            hlaVar3.n = r12;
                        }
                    }
                    i13++;
                    r12 = 0;
                }
                hla hlaVar4 = hlaVarArr[i7];
                if (hlaVar4.o && hlaVar4.a.size() > 0) {
                    hla hlaVar5 = hlaVarArr[i7];
                    hlaVar5.k = ((y57) hlaVar5.a.get(0)).e1();
                }
                hlaVarArr[i7].i[i11] = ((Boolean) objArr[5]).booleanValue();
                hla hlaVar6 = hlaVarArr[i7];
                if (hlaVar6.i[i11]) {
                    int size4 = hlaVar6.b[i11].size();
                    if (i11 == 0) {
                        size4 += hlaVarArr[i7].m;
                    }
                    hlaVarArr[i7].f[i11] = size4;
                }
            }
            if (!booleanValue && i11 == 0) {
                hla hlaVar7 = hlaVarArr[i7];
                if (hlaVar7.i[i11] && this.f1 != 0) {
                    hlaVar7.g = true;
                    eVar.getMediaDataController().Q0(this.f1, 50, hlaVarArr[i7].j[1], 0, i7, this.G, 1, eVar.getClassGuid(), hlaVarArr[i7].p, null, null);
                }
            }
            int i15 = i7;
            if (r99Var != null) {
                xia xiaVar4 = null;
                for (int i16 = 0; i16 < nkaVarArr.length; i16++) {
                    nka nkaVar2 = nkaVarArr[i16];
                    if (nkaVar2 != null && (xiaVar3 = nkaVar2.h) != null && xiaVar3.getAdapter() == r99Var) {
                        xia xiaVar5 = nkaVarArr[i16].h;
                        xiaVar5.F0();
                        xiaVar4 = xiaVar5;
                    }
                }
                int b = r99Var.b();
                if (r99Var != zjaVar2) {
                    try {
                        r99Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (zjaVar2.b() == i8) {
                    gl.W3(xiaVar4);
                } else {
                    zjaVar2.f();
                }
                if (!hlaVarArr[i15].a.isEmpty() || hlaVarArr[i15].g) {
                    if (xiaVar4 != null && (r99Var == zjaVar2 || b >= i8)) {
                        i(xiaVar4, i8, sparseBooleanArray);
                    }
                } else if (xiaVar4 != null) {
                    i(xiaVar4, i8, sparseBooleanArray);
                }
                if (xiaVar4 != null && !hlaVarArr[i15].o) {
                    if (size2 == 0) {
                        for (int i17 = 0; i17 < 2; i17++) {
                            if (nkaVarArr[i17].F == 0) {
                                ((a66) xiaVar4.getLayoutManager()).g1(zjaVar2.L(0), 0);
                            }
                        }
                    } else {
                        e1();
                    }
                }
            }
            hla hlaVar8 = hlaVarArr[i15];
            if (hlaVar8.o) {
                if (hlaVar8.a.size() == 0) {
                    H0(i15);
                } else {
                    hlaVarArr[i15].o = false;
                }
            }
            this.e1 = true;
            return;
        }
        if (i == ep7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            TLRPC.Chat M0 = fg3.y(j) ? eVar.getMessagesController().M0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (fd2.T(M0)) {
                if (longValue2 == 0 && this.f1 != 0) {
                    i5 = 1;
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    size = arrayList2.size();
                    int i18 = -1;
                    i6 = 0;
                    z3 = false;
                    while (true) {
                        zjaVar = zjaVar2;
                        if (i6 < size) {
                            break;
                        }
                        int i19 = 0;
                        while (i19 < hlaVarArr.length) {
                            ArrayList arrayList3 = arrayList2;
                            if (hlaVarArr[i19].b(((Integer) arrayList2.get(i6)).intValue(), i5) != null) {
                                i18 = i19;
                                z3 = true;
                            }
                            i19++;
                            arrayList2 = arrayList3;
                        }
                        i6++;
                        zjaVar2 = zjaVar;
                    }
                    if (z3) {
                        this.e1 = true;
                        if (zjaVar != null) {
                            zjaVar.f();
                        }
                        if (r99Var4 != null) {
                            r99Var4.f();
                        }
                        if (r99Var3 != null) {
                            r99Var3.f();
                        }
                        if (glaVar != null) {
                            glaVar.X(false);
                        }
                        if (r99Var2 != null) {
                            r99Var2.f();
                        }
                        if (blaVar != null) {
                            blaVar.f();
                        }
                        if (r99Var != null) {
                            r99Var.f();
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
                zjaVar = zjaVar2;
                if (i6 < size) {
                }
                i6++;
                zjaVar2 = zjaVar;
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
            boolean B2 = fg3.B(j);
            int i20 = 0;
            boolean z4 = false;
            while (i20 < arrayList4.size()) {
                y57 y57Var4 = (y57) arrayList4.get(i20);
                ArrayList arrayList5 = arrayList4;
                if (y57.n1(y57Var4.k) == null || y57Var4.l5()) {
                    i4 = i20;
                } else {
                    int h0 = ot6.h0(y57Var4.k);
                    i4 = i20;
                    if (h0 == -1) {
                        return;
                    }
                    hla hlaVar9 = hlaVarArr[h0];
                    if (hlaVar9.l) {
                        z = z4;
                        if (hlaVar9.a(y57Var4, y57.B0(y57Var4.k) == j ? 0 : 1, true, B2)) {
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
                while (i21 < nkaVarArr.length) {
                    int i22 = nkaVarArr[i21].F;
                    r99 r99Var5 = i22 == 0 ? zjaVar2 : i22 == z6 ? r99Var4 : i22 == 2 ? r99Var3 : i22 == 3 ? glaVar : i22 == 4 ? r99Var2 : i22 == 5 ? r99Var : i22 == 15 ? blaVar : null;
                    if (r99Var5 != null) {
                        r99Var5.b();
                        zjaVar2.f();
                        r99Var4.f();
                        r99Var3.f();
                        glaVar.X(false);
                        r99Var2.f();
                        blaVar.f();
                        r99Var.f();
                    }
                    i21++;
                    z6 = true;
                }
                N1(z6);
                return;
            }
            return;
        }
        if (i == ep7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.f1) {
                int i23 = l.longValue() == j ? 0 : 1;
                for (hla hlaVar10 : hlaVarArr) {
                    hlaVar10.f(i23, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i24 = ep7.h2;
        int i25 = ep7.f2;
        int i26 = ep7.g2;
        if (i == i24 || i == i26 || i == i25) {
            if (i != i25 && i != i26) {
                if (((y57) objArr[0]).T == 0) {
                    for (int i27 = 0; i27 < nkaVarArr.length; i27++) {
                        int childCount = nkaVarArr[i27].h.getChildCount();
                        for (int i28 = 0; i28 < childCount; i28++) {
                            View childAt = nkaVarArr[i27].h.getChildAt(i28);
                            if (childAt instanceof iha) {
                                iha ihaVar = (iha) childAt;
                                if (ihaVar.getMessage() != null) {
                                    ihaVar.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i29 = 0; i29 < nkaVarArr.length; i29++) {
                nka nkaVar3 = nkaVarArr[i29];
                if (nkaVar3 != null && (xiaVar = nkaVar3.h) != null) {
                    int childCount2 = xiaVar.getChildCount();
                    for (int i30 = 0; i30 < childCount2; i30++) {
                        View childAt2 = nkaVarArr[i29].h.getChildAt(i30);
                        if (childAt2 instanceof iha) {
                            iha ihaVar2 = (iha) childAt2;
                            if (ihaVar2.getMessage() != null) {
                                ihaVar2.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == ep7.A5) {
            l8b l8bVar = (l8b) objArr[0];
            cka ckaVar = this.f0;
            if (ckaVar == null || l8bVar != ckaVar.s) {
                nia niaVar = this.h0;
                if (niaVar == null || l8bVar != niaVar.s) {
                    Iterator it = this.m2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        rla rlaVar = (rla) it.next();
                        if (rlaVar.c.s == l8bVar) {
                            i3 = rlaVar.a;
                            break;
                        }
                    }
                } else {
                    i3 = 9;
                }
            } else {
                i3 = 8;
            }
            nka P = P(i3);
            if (P != null) {
                if (P.b != (l8bVar.g() > 0)) {
                    P.b = l8bVar.g() > 0;
                    D1(P, true);
                }
            }
            if (P != null) {
                gl.q2(P.h);
                if (P.h.getLayoutManager() instanceof a66) {
                    l99 l99Var = P.h;
                    z(P, l99Var, (a66) l99Var.getLayoutManager());
                }
            }
            hka hkaVar = this.G1;
            if (hkaVar != null) {
                hkaVar.U();
                return;
            }
            return;
        }
        if (i == ep7.y5) {
            for (nka nkaVar4 : nkaVarArr) {
                if (nkaVar4 != null && nkaVar4.h != null && j0(nkaVar4.F)) {
                    if (!l0() || nkaVar4.h.getAdapter() == null) {
                        for (int i31 = 0; i31 < nkaVar4.h.getChildCount(); i31++) {
                            View childAt3 = nkaVar4.h.getChildAt(i31);
                            if (childAt3 instanceof vla) {
                                vla vlaVar = (vla) childAt3;
                                gn gnVar = vlaVar.O;
                                if (!vlaVar.e0 || (y57Var = vlaVar.n) == null || (storyItem = y57Var.l) == null || (storyViews = storyItem.views) == null) {
                                    vlaVar.M = false;
                                    gnVar.t("", false, true);
                                } else {
                                    int i32 = storyViews.views_count;
                                    vlaVar.M = i32 > 0;
                                    gnVar.t(gl.p0(i32, 0), true, true);
                                }
                            }
                        }
                    } else {
                        gl.q2(nkaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == ep7.h3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.T.E(true);
                N1(true);
                y();
                return;
            }
            return;
        }
        int i33 = ep7.i3;
        dla dlaVar = this.U;
        if (i == i33) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                dlaVar.F(true);
                N1(true);
                y();
                S0();
                return;
            }
            return;
        }
        if (i == ep7.r) {
            dlaVar.F(true);
            return;
        }
        if (i == ep7.I3) {
            if (((Long) objArr[0]).longValue() == j) {
                N1(true);
                return;
            }
            return;
        }
        if (i == ep7.Z3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                fka fkaVar = this.d0;
                if (fkaVar != null) {
                    TLRPC.ChatFull chatFull = fkaVar.d;
                    if (chatFull != null && chatFull.participants != null) {
                        for (int i34 = 0; i34 < fkaVar.d.participants.participants.size(); i34++) {
                            fkaVar.d.participants.participants.get(i34).setRank(longValue4, str);
                        }
                    }
                    for (nka nkaVar5 : nkaVarArr) {
                        if (nkaVar5.F == 7) {
                            gl.W3(nkaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == ep7.f1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            TLRPC.TL_poll tL_poll = (TLRPC.TL_poll) objArr[1];
            TLRPC.PollResults pollResults = (TLRPC.PollResults) objArr[2];
            for (int i35 = 0; i35 < nkaVarArr.length; i35++) {
                if (nkaVarArr[i35].h.getAdapter() == blaVar) {
                    xia xiaVar6 = nkaVarArr[i35].h;
                    ArrayList arrayList6 = blaVar.n;
                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                        y57 y57Var5 = (y57) arrayList6.get(i36);
                        if (y57Var5 != null && y57Var5.D1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = y57Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (tL_poll != null) {
                                    tL_messageMediaPoll.poll = tL_poll;
                                }
                                y57.c6(tL_messageMediaPoll, pollResults);
                                blaVar.g(i36);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pja pjaVar = this.L0;
        if (pjaVar != null) {
            canvas.save();
            canvas.translate(pjaVar.getX(), pjaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        lja ljaVar = this.U0;
        if (ljaVar != null) {
            int i = ljaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(ljaVar.getX(), ljaVar.getY());
                ljaVar.setDrawOverlay(true);
                ljaVar.draw(canvas);
                ljaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.c2 && (view instanceof nka) && this.g2 < this.e2) {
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
        nka[] nkaVarArr = this.n0;
        float top = nkaVarArr[0].getTop();
        tia tiaVar = this.c0;
        if (tiaVar != null && ((i = nkaVarArr[0].F) == 8 || t0(i))) {
            top -= tiaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + gl.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final void e(View view) {
        nka[] nkaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(nkaVarArr[0]), indexOfChild(nkaVarArr[1])) + 1, que.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean e0() {
        SparseArray[] sparseArrayArr;
        y57 y57Var;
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
                if (num.intValue() > 0 && (y57Var = (y57) sparseArrayArr[i].get(num.intValue())) != null && (message = y57Var.k) != null && message.noforwards) {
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
            nka[] nkaVarArr = this.n0;
            if (i2 >= nkaVarArr.length) {
                return;
            }
            xia xiaVar = nkaVarArr[i2].h;
            if (xiaVar != null) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < xiaVar.getChildCount(); i5++) {
                    View childAt = xiaVar.getChildAt(i5);
                    if (childAt instanceof vla) {
                        vla vlaVar = (vla) childAt;
                        int messageId = vlaVar.getMessageId();
                        i4 = vlaVar.getTop();
                        i3 = messageId;
                    }
                    if (childAt instanceof mha) {
                        mha mhaVar = (mha) childAt;
                        int e1 = mhaVar.getMessage().e1();
                        i4 = mhaVar.getTop();
                        i3 = e1;
                    }
                    if (childAt instanceof iha) {
                        iha ihaVar = (iha) childAt;
                        i3 = ihaVar.getMessage().e1();
                        i4 = ihaVar.getTop();
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                if (i3 != 0) {
                    int i6 = nkaVarArr[i2].F;
                    int i7 = -1;
                    if (j0(i6)) {
                        pla v1 = v1(i6);
                        if (v1 != null && v1.s != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= v1.s.i.size()) {
                                    break;
                                }
                                if (i3 == ((y57) v1.s.i.get(i8)).e1()) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            }
                        }
                        i = i7;
                    } else if (i6 >= 0) {
                        hla[] hlaVarArr = this.w1;
                        if (i6 < hlaVarArr.length) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= hlaVarArr[i6].a.size()) {
                                    break;
                                }
                                if (i3 == ((y57) hlaVarArr[i6].a.get(i9)).e1()) {
                                    i7 = i9;
                                    break;
                                }
                                i9++;
                            }
                            i = hlaVarArr[i6].m + i7;
                        }
                    }
                    if (i7 >= 0) {
                        ((a66) xiaVar.getLayoutManager()).g1(i, (-nkaVarArr[i2].h.getPaddingTop()) + i4);
                        if (this.r1) {
                            nka nkaVar = nkaVarArr[i2];
                            nkaVar.r.g1(i, (-nkaVar.h.getPaddingTop()) + i4);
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
                spannableStringBuilder.append((CharSequence) sc6.M0(2131746421, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.a2.setSpan(new fn2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.a2.append((CharSequence) "  ").append((CharSequence) sc6.M0(2131744458, null));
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
        pja pjaVar;
        if (this.P1 || (pjaVar = this.L0) == null) {
            return;
        }
        pjaVar.g(null, i, pjaVar.Q.get(i));
    }

    public final void g(rka rkaVar, e eVar, long j, int i) {
        String p = j > 0 ? cec.p(ce7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j))) : fd2.K(ce7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        uv6.u(sb, ce7.s1(eVar.getCurrentAccount()).N2, "/", p, "/a/");
        sb.append(i);
        rkaVar.Z(R.drawable.media_share, new hp9((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 19), sc6.M0(2131744437, null), false, true);
    }

    public final void g0() {
        gl.r(this.P0);
        fl1 fl1Var = this.N0;
        if (fl1Var.getTag() == null) {
            return;
        }
        fl1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(fl1Var, (Property<fl1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(fl1Var, (Property<fl1, Float>) View.TRANSLATION_Y, (-gl.M(48.0f)) + this.R0));
        this.O0.setInterpolator(t43.g);
        this.O0.addListener(new sja(this, (byte) 0));
        this.O0.start();
    }

    public final void g1(float f, int i) {
        pja pjaVar = this.L0;
        if (pjaVar != null) {
            pjaVar.i(f, t0(i) ? 8 : i);
        }
        tia tiaVar = this.c0;
        if (tiaVar != null) {
            llc llcVar = tiaVar.b;
            if (t0(i)) {
                llcVar.g(f, s1(i));
            } else if (i == 8) {
                llcVar.g(f, 0);
            }
        }
    }

    public SparseArray<y57> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        nka nkaVar;
        nka nkaVar2;
        l8b l8bVar;
        l8b l8bVar2;
        float f = 1.0f;
        nka[] nkaVarArr = this.n0;
        if (nkaVarArr != null && (nkaVar = nkaVarArr[0]) != null && (nkaVar2 = nkaVarArr[1]) != null && nkaVar.w != null && nkaVar2.w != null) {
            int i = nkaVar.F;
            int i2 = nkaVar2.F;
            boolean z = t0(i) || i == 8;
            boolean z2 = t0(i2) || i2 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - nkaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - nkaVarArr[1].w.getVisibilityFactor();
                pla v1 = v1(nkaVarArr[0].F);
                if (i == 8 || (v1 != null && (l8bVar2 = v1.s) != null && l8bVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                pla v12 = v1(i2);
                if (i2 != 8 && (v12 == null || (l8bVar = v12.s) == null || l8bVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return gl.S1(visibilityFactor, f, Math.abs(nkaVarArr[0].getTranslationX() / nkaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        nka[] nkaVarArr = this.n0;
        nka nkaVar = nkaVarArr[1];
        if (nkaVar != null && nkaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return nkaVarArr[1].F;
            }
            if (Math.abs(nkaVarArr[1].getTranslationX()) < nkaVarArr[1].getMeasuredWidth() / 2.0f) {
                return nkaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public l99 getCurrentListView() {
        aka akaVar;
        nka nkaVar = this.n0[0];
        int i = nkaVar.F;
        return i == 13 ? this.a0.getCurrentListView() : i == 14 ? this.b0.getCurrentListView() : (i != 12 || (akaVar = this.W) == null) ? nkaVar.h : akaVar.a.A0;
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

    public m49 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        tia tiaVar = this.c0;
        if (tiaVar != null && currentTabId == 8) {
            int currentAlbumId = tiaVar.getCurrentAlbumId();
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
            nka[] nkaVarArr = this.n0;
            if (i >= nkaVarArr.length) {
                return f;
            }
            nka nkaVar = nkaVarArr[i];
            if (nkaVar != null) {
                f = ((1.0f - Math.abs(nkaVar.getTranslationX() / getWidth())) * nkaVar.F) + f;
            }
            i++;
        }
    }

    public ArrayList<prb> getThemeDescriptions() {
        ArrayList<prb> arrayList = new ArrayList<>();
        arrayList.add(new prb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.z6));
        int i = pqb.z8;
        arrayList.add(new prb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        r7 r7Var = this.x0;
        if (r7Var != null) {
            arrayList.add(new prb(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        }
        r7 r7Var2 = this.w0;
        if (r7Var2 != null) {
            arrayList.add(new prb(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = pqb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new prb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (orb) null, i2));
        arrayList.add(new prb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        arrayList.add(new prb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (orb) null, pqb.xi));
        pja pjaVar = this.L0;
        arrayList.add(new prb(pjaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.wi));
        arrayList.add(new prb(pjaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.vi));
        arrayList.add(new prb(pjaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.yi));
        lja ljaVar = this.U0;
        if (ljaVar != null) {
            arrayList.add(new prb(ljaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (orb) null, pqb.v7));
            arrayList.add(new prb(ljaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (orb) null, pqb.u7));
            arrayList.add(new prb(ljaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (orb) null, pqb.y7));
            arrayList.add(new prb(ljaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (orb) null, pqb.A7));
        }
        final int i3 = 0;
        while (true) {
            nka[] nkaVarArr = this.n0;
            if (i3 >= nkaVarArr.length) {
                return arrayList;
            }
            orb orbVar = new orb() { // from class: dia
                @Override // orb
                public final void b() {
                    nka[] nkaVarArr2 = sla.this.n0;
                    int i4 = i3;
                    xia xiaVar = nkaVarArr2[i4].h;
                    if (xiaVar != null) {
                        int childCount = xiaVar.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = nkaVarArr2[i4].h.getChildAt(i5);
                            if (childAt instanceof wla) {
                                wla wlaVar = (wla) childAt;
                                for (int i6 = 0; i6 < 6; i6++) {
                                    wlaVar.a[i6].e.invalidate();
                                }
                            } else if (childAt instanceof hx8) {
                                ((hx8) childAt).D(0);
                            } else if (childAt instanceof mdc) {
                                ((mdc) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // orb
                public final void a(float f) {
                }
            };
            arrayList.add(new prb(nkaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.s8));
            arrayList.add(new prb(nkaVarArr[i3].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.i6));
            arrayList.add(new prb(nkaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
            int i4 = pqb.h6;
            arrayList.add(new prb(nkaVarArr[i3].h, 0, new Class[]{yb6.class}, new String[]{"progressBar"}, (Drawable[]) null, (orb) null, i4));
            arrayList.add(new prb(nkaVarArr[i3].h, 0, new Class[]{mdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, orbVar, pqb.n6));
            arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.O7));
            arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.P7));
            arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.Q7));
            arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.R7));
            arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.S7));
            arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.T7));
            arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, orbVar, pqb.U7));
            int i5 = pqb.i7;
            arrayList.add(new prb(nkaVarArr[i3].h, TLObject.FLAG_13, new Class[]{mha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i5));
            int i6 = pqb.k7;
            arrayList.add(new prb(nkaVarArr[i3].h, TLObject.FLAG_14, new Class[]{mha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i6));
            arrayList.add(new prb(nkaVarArr[i3].h, 8, new Class[]{mha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (orb) null, pqb.qj));
            arrayList.add(new prb(nkaVarArr[i3].h, 0, new Class[]{yb6.class}, new String[]{"progressBar"}, (Drawable[]) null, (orb) null, i4));
            arrayList.add(new prb(nkaVarArr[i3].h, TLObject.FLAG_13, new Class[]{iha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i5));
            arrayList.add(new prb(nkaVarArr[i3].h, TLObject.FLAG_14, new Class[]{iha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i6));
            arrayList.add(new prb(nkaVarArr[i3].h, TLObject.FLAG_13, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i5));
            arrayList.add(new prb(nkaVarArr[i3].h, TLObject.FLAG_14, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i6));
            arrayList.add(new prb(nkaVarArr[i3].h, TLObject.FLAG_13, new Class[]{wla.class}, (Paint) null, (Drawable[]) null, orbVar, i5));
            arrayList.add(new prb(nkaVarArr[i3].h, TLObject.FLAG_14, new Class[]{wla.class}, (Paint) null, (Drawable[]) null, orbVar, i6));
            arrayList.add(new prb(nkaVarArr[i3].h, 0, new Class[]{ex2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (orb) null, pqb.Ci));
            arrayList.add(new prb(nkaVarArr[i3].h, TLObject.FLAG_13, new Class[]{ex2.class}, (Paint) null, (Drawable[]) null, orbVar, i5));
            arrayList.add(new prb(nkaVarArr[i3].h, TLObject.FLAG_14, new Class[]{ex2.class}, (Paint) null, (Drawable[]) null, orbVar, i6));
            arrayList.add(new prb(nkaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (orb) null, pqb.b7));
            arrayList.add(new prb(nkaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G6));
            arrayList.add(new prb(nkaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.y6));
            i3++;
        }
    }

    public int getTopPanelShift() {
        return this.p2;
    }

    public final void h(rka rkaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = rkaVar.Z(R.drawable.msg_zoomin, new Runnable(this) { // from class: bia
            public final /* synthetic */ sla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                sla slaVar = this.b;
                switch (b2) {
                    case 0:
                        slaVar.O1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        slaVar.P1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, sc6.M0(2131748396, null), false, false);
        final byte b2 = 1;
        viewArr[1] = rkaVar.Z(R.drawable.msg_zoomout, new Runnable(this) { // from class: bia
            public final /* synthetic */ sla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                sla slaVar = this.b;
                switch (b22) {
                    case 0:
                        slaVar.O1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        slaVar.P1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, sc6.M0(2131748395, null), false, false);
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
            nka[] nkaVarArr = this.n0;
            if (i >= nkaVarArr.length) {
                if (this.G == 0) {
                    fka fkaVar = this.d0;
                    fkaVar.d = chatFull;
                    fkaVar.e = arrayList;
                }
                N1(true);
                for (int i2 = 0; i2 < nkaVarArr.length; i2++) {
                    nka nkaVar = nkaVarArr[i2];
                    if (nkaVar.F == 7 && nkaVar.h.getAdapter() != null) {
                        gl.q2(nkaVarArr[i2].h);
                    }
                }
                return;
            }
            nka nkaVar2 = nkaVarArr[i];
            if (nkaVar2.F == 7 && nkaVar2.h.getAdapter() != null && nkaVarArr[i].h.getAdapter().b() != 0 && this.y1.getMessagesController().O1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void i(xia xiaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = xiaVar.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = xiaVar.getChildAt(i2);
            if (childAt instanceof pl4) {
                view = childAt;
            }
        }
        if (view != null) {
            xiaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new uja(this, xiaVar, sparseBooleanArray, (pl4) view, i));
    }

    public boolean i0() {
        return !(this instanceof pf5);
    }

    public final void i1(int i, int i2, int i3, int i4) {
        byte b = 1;
        this.c2 = true;
        this.d2 = i;
        this.e2 = i2;
        this.f2 = i3;
        this.b2 = i4;
        n();
        pia piaVar = this.b0;
        if (piaVar != null) {
            if (piaVar.M != i2 || piaVar.N != i3) {
                piaVar.M = i2;
                piaVar.N = i3;
                piaVar.setClipChildren(i2 == 0 && i3 == 0);
                piaVar.h.setClipChildren(i2 == 0 && i3 == 0);
                piaVar.n();
            }
            F1();
        }
        for (nka nkaVar : this.n0) {
            if (nkaVar != null) {
                nkaVar.setClipChildren(false);
                H1(nkaVar);
                setPageOverscan(nkaVar.h);
                setPageOverscan(nkaVar.n);
                int paddingTop = nkaVar.h.getPaddingTop();
                xia xiaVar = nkaVar.h;
                int paddingLeft = xiaVar.getPaddingLeft();
                xia xiaVar2 = nkaVar.h;
                int T = T(nkaVar.F);
                xiaVar2.h3 = T;
                int paddingRight = nkaVar.h.getPaddingRight();
                xia xiaVar3 = nkaVar.h;
                int S = S(s0());
                xiaVar3.i3 = S;
                xiaVar.setPadding(paddingLeft, T, paddingRight, S);
                int paddingTop2 = paddingTop - nkaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    gl.K(nkaVar.h, new vha(nkaVar, paddingTop2, b));
                }
                nkaVar.w.setPadding(0, i, 0, i4);
                aka akaVar = this.W;
                if (akaVar != null && akaVar.getParent() == nkaVar) {
                    k1(gl.M(56.0f) + i, akaVar);
                }
                oia oiaVar = this.a0;
                if (oiaVar != null && oiaVar.getParent() == nkaVar) {
                    k1(i, oiaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void j(boolean z) {
        m49 m49Var = this.v0;
        if (m49Var == null || this.Z1 == z) {
            return;
        }
        this.Z1 = z;
        if (z || m49Var.getAnimatedDrawable().b0 >= 20) {
            m49Var.getAnimatedDrawable().K(this.Z1 ? 50 : 100);
        } else {
            m49Var.getAnimatedDrawable().K(0);
        }
        m49Var.getAnimatedDrawable().start();
    }

    public final void j1(int i, boolean z) {
        this.D0.a(i, z);
        vna vnaVar = this.I;
        if (vnaVar != null) {
            vnaVar.H(i, z);
        }
    }

    @Override // tf3
    public final void k(xf3 xf3Var) {
        e eVar = this.y1;
        if (eVar == null || !eVar.getMessagesController().O1().J(xf3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        cfb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = xf3Var.getDialogId();
        a9b a = a9b.a((l99) xf3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) ? gl.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public boolean k0() {
        return false;
    }

    public final void l(int i) {
        int i2;
        nka P = P(this.s1);
        this.s = -1;
        if (P != null) {
            P.h.F0();
            this.t1 = i;
            P.n.setVisibility(0);
            boolean j0 = j0(this.s1);
            mka mkaVar = P.n;
            if (j0) {
                mkaVar.setAdapter(w1(this.s1));
            } else {
                mkaVar.setAdapter(this.L);
            }
            mka mkaVar2 = P.n;
            int paddingLeft = mkaVar2.getPaddingLeft();
            mka mkaVar3 = P.n;
            int T = T(P.F);
            mkaVar3.h3 = T;
            int paddingRight = P.n.getPaddingRight();
            mka mkaVar4 = P.n;
            int S = S(s0());
            mkaVar4.i3 = S;
            mkaVar2.setPadding(paddingLeft, T, paddingRight, S);
            P.r.x1(i);
            P.n.c0();
            int i3 = 0;
            while (true) {
                nka[] nkaVarArr = this.n0;
                if (i3 >= nkaVarArr.length) {
                    break;
                }
                nka nkaVar = nkaVarArr[i3];
                if (nkaVar != null && ((i2 = nkaVar.F) == 0 || j0(i2))) {
                    gl.W3(nkaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new oja(this, P, b));
            ofFloat.addListener(new mw0(this, j0(P.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(t43.f);
            ofFloat.setStartDelay(100L);
            ofFloat.setDuration(350L);
            ofFloat.start();
        }
    }

    public final boolean l0() {
        TLRPC.User X1;
        long j = this.m1;
        return j > 0 && (X1 = ce7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot;
    }

    public void l1(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            vna vnaVar = this.I;
            if (vnaVar != null) {
                if (z) {
                    M1();
                    vnaVar.L();
                } else {
                    vnaVar.y();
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
            this.R1.addListener(new t3a((byte) 2, this, z));
            this.R1.start();
            if (z) {
                M1();
            }
        }
    }

    @Override // tf3
    public final boolean m() {
        return false;
    }

    public final boolean m0() {
        e eVar;
        if (this.g1 == null || (eVar = this.y1) == null) {
            return false;
        }
        return fd2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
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
            nka[] nkaVarArr = this.n0;
            if (i >= nkaVarArr.length) {
                return false;
            }
            nka nkaVar = nkaVarArr[i];
            if (nkaVar != null) {
                xia xiaVar = nkaVar.h;
                if (xiaVar != null && xiaVar.e0()) {
                    return true;
                }
                mka mkaVar = nkaVarArr[i].n;
                if (mkaVar != null && mkaVar.e0()) {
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
        nka P;
        ska skaVar;
        if (z && getY() != 0.0f && this.F) {
            return;
        }
        if (z && j0(i) && W(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.m1);
        bundle.putLong("topic_id", this.G);
        hla[] hlaVarArr = this.w1;
        if (z && (P = P(0)) != null) {
            ArrayList arrayList = hlaVarArr[0].e;
            int K0 = P.x.K0();
            if (K0 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        skaVar = null;
                        break;
                    } else {
                        if (K0 <= ((ska) arrayList.get(i3)).b) {
                            skaVar = (ska) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                }
                if (skaVar == null) {
                    skaVar = (ska) b00.g(1, arrayList);
                }
                if (skaVar != null) {
                    i2 = skaVar.c;
                    byte b = 9;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    l81 l81Var = new l81(hlaVarArr[0].q, i2, bundle);
                    l81Var.N = new t29(this, b);
                    this.y1.presentFragment(l81Var);
                }
            }
        }
        i2 = 0;
        byte b2 = 9;
        if (i != 9) {
        }
        l81 l81Var2 = new l81(hlaVarArr[0].q, i2, bundle);
        l81Var2.N = new t29(this, b2);
        this.y1.presentFragment(l81Var2);
    }

    public final boolean o0() {
        pia piaVar = this.b0;
        if (piaVar != null && piaVar.g()) {
            return true;
        }
        tia tiaVar = this.c0;
        return tiaVar != null && tiaVar.f;
    }

    public final void o1(int i) {
        int s1 = s1(getClosestTab());
        tia tiaVar = this.c0;
        if (s1 != i) {
            if (tiaVar != null) {
                tiaVar.b.e(i, tiaVar.d.i(i));
                return;
            }
            return;
        }
        tiaVar.setReorderingAlbums(true);
        rla t1 = t1(i);
        nka P = P(t1.a);
        if (P == null) {
            return;
        }
        xia xiaVar = P.h;
        for (int i2 = 0; i2 < xiaVar.getChildCount(); i2++) {
            View childAt = xiaVar.getChildAt(i2);
            if (childAt instanceof vla) {
                ((vla) childAt).l(true, true);
            }
        }
        qla qlaVar = t1.c;
        if (qlaVar != null && !qlaVar.y) {
            qlaVar.y = true;
        }
        G1(true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            nka[] nkaVarArr = this.n0;
            if (i >= nkaVarArr.length) {
                return;
            }
            xia xiaVar = nkaVarArr[i].h;
            if (xiaVar != null) {
                xiaVar.getViewTreeObserver().addOnPreDrawListener(new vja(this, i, b));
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
        sla slaVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        hka hkaVar = this.G1;
        int height = hkaVar.d() != null ? hkaVar.d().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt == null || childAt.getVisibility() == 8) {
                slaVar = this;
                i3 = i;
            } else if (childAt instanceof nka) {
                slaVar = this;
                i3 = i;
                slaVar.measureChildWithMargins(childAt, i3, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                xia xiaVar = ((nka) childAt).h;
                xiaVar.setPadding(0, xiaVar.f3, 0, xiaVar.g3);
            } else {
                slaVar = this;
                i3 = i;
                i4 = i2;
                slaVar.measureChildWithMargins(childAt, i3, 0, i4, 0);
                i5++;
                this = slaVar;
                i = i3;
                i2 = i4;
            }
            i4 = i2;
            i5++;
            this = slaVar;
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
                    jh5 jh5Var = this.H1;
                    if (jh5Var != null) {
                        jh5Var.f(true);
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
                    nka[] nkaVarArr = this.n0;
                    if (z && (!this.k1 ? x < 0 : x > 0)) {
                        if (!b1(motionEvent, x < 0)) {
                            this.B1 = true;
                            this.A1 = false;
                            nkaVarArr[0].setTranslationX(0.0f);
                            nkaVarArr[1].setTranslationX(this.k1 ? nkaVarArr[0].getMeasuredWidth() : -nkaVarArr[0].getMeasuredWidth());
                            g1(0.0f, nkaVarArr[1].F);
                            T0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= gl.a1(true, 0.3f) && Math.abs(x) > abs) {
                            b1(motionEvent, x < 0);
                        }
                    } else if (this.A1) {
                        nkaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            nkaVarArr[1].setTranslationX(nkaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            nkaVarArr[1].setTranslationX(x - nkaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / nkaVarArr[0].getMeasuredWidth();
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
                        g1(abs2, nkaVarArr[1].F);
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
            TLRPC.User X1 = ce7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
            return X1 != null && X1.bot && X1.bot_can_edit;
        }
        if (s0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().O1().g(j);
    }

    public final boolean p0(int i) {
        return i == 7 ? this.G1.W() : (q0() || i == 0 || j0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p1(boolean z) {
        nka[] nkaVarArr;
        nka nkaVar;
        if (this.r1) {
            return;
        }
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            nkaVarArr = this.n0;
            if (i >= nkaVarArr.length) {
                nkaVar = null;
                break;
            }
            int i2 = nkaVarArr[i].F;
            if (i2 == 0 || j0(i2)) {
                break;
            } else {
                i++;
            }
        }
        nkaVar = nkaVarArr[i];
        if (nkaVar != null) {
            int i3 = nkaVar.F;
            this.s1 = i3;
            boolean j0 = j0(i3);
            int[] iArr = this.p1;
            int R = R(j0 ? 1 : 0, iArr[j0 ? 1 : 0], z);
            this.t1 = R;
            if (R != iArr[j0 ? 1 : 0]) {
                if (this.n1 && j0(this.s1)) {
                    return;
                }
                nkaVar.n.setVisibility(0);
                boolean j02 = j0(this.s1);
                mka mkaVar = nkaVar.n;
                if (j02) {
                    mkaVar.setAdapter(w1(this.s1));
                } else {
                    mkaVar.setAdapter(this.L);
                }
                mka mkaVar2 = nkaVar.n;
                mkaVar2.setPadding(mkaVar2.getPaddingLeft(), T(this.s1), nkaVar.n.getPaddingRight(), S(s0()));
                nkaVar.r.x1(R);
                nkaVar.n.c0();
                nkaVar.r.O = new nja(this, nkaVar, objArr == true ? 1 : 0);
                gl.W3(nkaVar.h);
                this.r1 = true;
                if (this.s1 == 0) {
                    this.w1[0].g(true);
                }
                this.q1 = 0.0f;
                if (this.s < 0) {
                    e1();
                    return;
                }
                for (nka nkaVar2 : nkaVarArr) {
                    if (nkaVar2.F == this.s1) {
                        nkaVar2.r.g1(this.s, this.w - nkaVar2.n.getPaddingTop());
                    }
                }
            }
        }
    }

    public boolean q() {
        return !(this instanceof pf5);
    }

    public boolean q0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void q1() {
        int i = 0;
        while (true) {
            nka[] nkaVarArr = this.n0;
            if (i >= nkaVarArr.length) {
                return;
            }
            int childCount = nkaVarArr[i].h.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = nkaVarArr[i].h.getChildAt(i2);
                if (childAt instanceof ex2) {
                    ImageReceiver photoImage = ((ex2) childAt).getPhotoImage();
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
                nka[] nkaVarArr = this.n0;
                float x = nkaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                this.l1 = Math.abs(x) < ((float) nkaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new k69(this, (byte) 27));
                boolean z = this.l1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(nkaVarArr[0], (Property<nka, Float>) property, 0.0f), ObjectAnimator.ofFloat(nkaVarArr[1], (Property<nka, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(nkaVarArr[0], (Property<nka, Float>) property, 0.0f), ObjectAnimator.ofFloat(nkaVarArr[1], (Property<nka, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = nkaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nkaVarArr[0], (Property<nka, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(nkaVarArr[1], (Property<nka, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nkaVarArr[0], (Property<nka, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(nkaVarArr[1], (Property<nka, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(u2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (gl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.i1.setDuration(Math.max(ep7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.i1.addListener(new sja(this, b));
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
        nka nkaVar;
        nka[] nkaVarArr = this.n0;
        if (nkaVarArr != null && (nkaVar = nkaVarArr[0]) != null) {
            boolean j0 = j0(nkaVar.F);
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
        rla u1 = u1(i);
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
                    hla[] hlaVarArr = this.w1;
                    if (i >= hlaVarArr.length) {
                        break;
                    }
                    if (hlaVarArr[i].b[1].size() == 0) {
                        hla hlaVar = hlaVarArr[i];
                        hlaVar.j[1] = this.g1.migrated_from_max_id;
                        hlaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 == null || z == chatFull3.stories_pinned_available) {
            return;
        }
        pja pjaVar = this.L0;
        if (pjaVar != null) {
            pjaVar.setInitialTabId(k0() ? 9 : 8);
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

    public void setForwardRestrictedHint(jh5 jh5Var) {
        this.H1 = jh5Var;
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
            nka[] nkaVarArr = this.n0;
            if (i5 >= nkaVarArr.length) {
                break;
            }
            nkaVarArr[i5].setTranslationY(this.O1);
            i5++;
        }
        gk3 gk3Var = this.S0;
        if (gk3Var == null) {
            lja ljaVar = this.U0;
            if (ljaVar != null) {
                ljaVar.setTranslationY(gl.M(48.0f) + i2);
            }
        } else if (gk3Var != null) {
            gk3Var.setTranslationY(this.O1);
        }
        this.R0 = i2;
        fl1 fl1Var = this.N0;
        fl1Var.setTranslationY((fl1Var.getTag() == null ? -gl.M(48.0f) : 0) + this.R0);
    }

    public void setPagesGlassEngine(sz4 sz4Var) {
        this.h2 = sz4Var;
        pia piaVar = this.b0;
        if (piaVar != null) {
            piaVar.setGlassEngine(sz4Var);
        }
        for (nka nkaVar : this.n0) {
            if (nkaVar != null) {
                nkaVar.h.setCaptureSectionsDecoratorAllowed(true);
                sz4Var.b(nkaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.b2 != i) {
            this.b2 = i;
            nka[] nkaVarArr = this.n0;
            if (nkaVarArr != null) {
                for (nka nkaVar : nkaVarArr) {
                    if (nkaVar != null) {
                        xia xiaVar = nkaVar.h;
                        int paddingLeft = xiaVar.getPaddingLeft();
                        xia xiaVar2 = nkaVar.h;
                        int i2 = xiaVar2.f3;
                        int paddingRight = xiaVar2.getPaddingRight();
                        xia xiaVar3 = nkaVar.h;
                        int S = S(s0());
                        xiaVar3.i3 = S;
                        xiaVar.setPadding(paddingLeft, i2, paddingRight, S);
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
            nka[] nkaVarArr = this.n0;
            if (i >= nkaVarArr.length) {
                return;
            }
            D1(nkaVarArr[i], true);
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
            nka[] nkaVarArr = this.n0;
            if (i2 >= nkaVarArr.length) {
                break;
            }
            float f = (-(getMeasuredHeight() - Math.max(i, gl.M(nkaVarArr[i2].F == 8 ? 280.0f : 120.0f)))) / 2.0f;
            nkaVarArr[i2].w.setTranslationY(f);
            nkaVarArr[i2].s.setTranslationY(-f);
            i2++;
        }
        oia oiaVar = this.a0;
        if (oiaVar != null) {
            oiaVar.setVisibleHeight(i);
        }
        pia piaVar = this.b0;
        if (piaVar != null) {
            piaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        nka nkaVar;
        nka[] nkaVarArr = this.n0;
        if (nkaVarArr != null && (nkaVar = nkaVarArr[0]) != null && (!this.n1 || !j0(nkaVar.F))) {
            boolean j0 = j0(nkaVarArr[0].F);
            int i = this.p1[j0 ? 1 : 0];
            if (i != R(j0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final rla t1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.m2;
        rla rlaVar = (rla) hashMap.get(valueOf);
        if (rlaVar != null) {
            return rlaVar;
        }
        rla rlaVar2 = new rla(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), rlaVar2);
        this.n2.put(Integer.valueOf(rlaVar2.a), Integer.valueOf(i));
        return rlaVar2;
    }

    public final void u(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        oia oiaVar;
        aka akaVar;
        pia piaVar;
        nka[] nkaVarArr = this.n0;
        int length = nkaVarArr.length;
        for (int i = 0; i < length; i++) {
            nka nkaVar = nkaVarArr[i];
            if (nkaVar != null && nkaVar.getVisibility() == 0) {
                if (nkaVar.P != null) {
                    RectF rectF2 = this.j2;
                    if (plc.c(nkaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        nkaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (nkaVar.F == 14 && (piaVar = this.b0) != null && piaVar.getParent() == nkaVar) {
                    for (View view : piaVar.h.getViewPages()) {
                        if ((view instanceof gw8) && view.getVisibility() == 0) {
                            va vaVar = ((gw8) view).f;
                            uk0.a(vaVar, canvas, rectF, vaVar, viewGroup);
                        }
                    }
                } else {
                    l99 currentListView = (nkaVar.F == 12 && (akaVar = this.W) != null && akaVar.getParent() == nkaVar) ? akaVar.a.A0 : (nkaVar.F == 13 && (oiaVar = this.a0) != null && oiaVar.getParent() == nkaVar) ? oiaVar.getCurrentListView() : nkaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        uk0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public final boolean u0() {
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || t0(getClosestTab())) && this.F1)) {
            return false;
        }
        pia piaVar = this.b0;
        if (piaVar != null && piaVar.g()) {
            return false;
        }
        tia tiaVar = this.c0;
        return ((tiaVar != null && tiaVar.f) || this.r1 || this.j1) ? false : true;
    }

    public final rla u1(int i) {
        Integer num = (Integer) this.n2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (rla) this.m2.get(num);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            this.J1.a(c0(pqb.d6));
            gd0 gd0Var = this.G0;
            if (gd0Var != null) {
                gd0Var.a(c0(pqb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(pqb.y8));
            }
            B1();
            invalidate();
            for (nka nkaVar : this.n0) {
                if (nkaVar != null && nkaVar.M) {
                    nkaVar.invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void v0(int i, int i2, int i3, boolean z) {
        hla[] hlaVarArr = this.w1;
        hlaVarArr[i].a.clear();
        hlaVarArr[i].b[0].clear();
        hlaVarArr[i].b[1].clear();
        hla hlaVar = hlaVarArr[i];
        hlaVar.j[0] = i2;
        hlaVar.i[0] = false;
        hlaVar.l = false;
        hlaVar.m = i3;
        hlaVar.n = (hlaVar.e() - i3) - 1;
        hla hlaVar2 = hlaVarArr[i];
        if (hlaVar2.n < 0) {
            hlaVar2.n = 0;
        }
        hlaVar2.k = i2;
        hlaVar2.o = true;
        hlaVar2.g = false;
        hlaVar2.p++;
        nka P = P(i);
        if (P != null && P.h.getAdapter() != null) {
            P.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        int i4 = 0;
        while (true) {
            nka[] nkaVarArr = this.n0;
            if (i4 >= nkaVarArr.length) {
                return;
            }
            nka nkaVar = nkaVarArr[i4];
            if (nkaVar.F == i) {
                nkaVar.x.g1(Math.min(hlaVarArr[i].e() - 1, hlaVarArr[i].m), 0);
            }
            i4++;
        }
    }

    public final pla v1(int i) {
        rla u1;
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
        getStoriesController().q(this.m1, str, new lia(this, (byte) 0));
    }

    public final pla w1(int i) {
        rla u1;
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

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x() {
        sla slaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        nka P = P(0);
        if (P != null && P.getMeasuredHeight() > 0 && P.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(P.getMeasuredWidth(), P.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                yc4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.L1 = true;
                P.h.draw(new Canvas(bitmap2));
                View view = new View(P.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                P.addView(view);
                slaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new db2((Object) slaVar, (Object) view, (Object) P, (Object) bitmap2, (byte) 4)).start();
                P.h.setAlpha(0.0f);
                P.h.animate().alpha(1.0f).setUpdateListener(new k69(P, (byte) 28)).setDuration(200L).start();
                kla klaVar = slaVar.x1;
                int[] iArr = klaVar.c;
                arrayList = klaVar.n[0].a;
                hla[] hlaVarArr = slaVar.w1;
                hla hlaVar = hlaVarArr[0];
                int[] iArr2 = hlaVar.f;
                iArr2[1] = 0;
                b = hlaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                hlaVar.h = false;
                long j = slaVar.m1;
                slaVar.v0(0, !fg3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                slaVar.G0(false);
                slaVar.G1.U();
                boolean B = fg3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    y57 y57Var = (y57) arrayList.get(i);
                    hla hlaVar2 = hlaVarArr[0];
                    byte b2 = hlaVar2.q;
                    if (b2 == 0) {
                        hlaVar2.a(y57Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (y57.R3(y57Var.k)) {
                            hlaVarArr[0].a(y57Var, 0, false, B);
                        }
                    } else if (!y57.R3(y57Var.k)) {
                        hlaVarArr[0].a(y57Var, 0, false, B);
                    }
                }
            }
        }
        slaVar = this;
        kla klaVar2 = slaVar.x1;
        int[] iArr3 = klaVar2.c;
        arrayList = klaVar2.n[0].a;
        hla[] hlaVarArr2 = slaVar.w1;
        hla hlaVar3 = hlaVarArr2[0];
        int[] iArr22 = hlaVar3.f;
        iArr22[1] = 0;
        b = hlaVar3.q;
        if (b != 0) {
        }
        hlaVar3.h = false;
        long j2 = slaVar.m1;
        slaVar.v0(0, !fg3.B(j2) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        slaVar.G0(false);
        slaVar.G1.U();
        boolean B2 = fg3.B(j2);
        while (i < arrayList.size()) {
        }
    }

    public final void x0(TL_stories.StoryItem storyItem, m8b m8bVar) {
        getStoriesController().b(m8bVar.a, this.m1, storyItem);
        gl.e3(new x9a((Object) this, (Object) m8bVar, (byte) 8), 100L);
    }

    public final int x1(r99 r99Var) {
        if (r99Var == this.f0) {
            return 8;
        }
        if (r99Var == this.h0) {
            return 9;
        }
        for (rla rlaVar : this.m2.values()) {
            if (rlaVar.c == r99Var) {
                return rlaVar.a;
            }
        }
        return -1;
    }

    public final void y() {
        pja pjaVar = this.L0;
        if (pjaVar.d(pjaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = pjaVar.getFirstTabId();
        pjaVar.setInitialTabId(firstTabId);
        this.n0[0].F = firstTabId;
        z1(false);
    }

    public final /* synthetic */ void y0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new tw9(this, storyItem, (byte) 6));
    }

    public final int y1(r99 r99Var) {
        if (r99Var == this.g0) {
            return 8;
        }
        if (r99Var == this.i0) {
            return 9;
        }
        for (rla rlaVar : this.m2.values()) {
            if (rlaVar.d == r99Var) {
                return rlaVar.a;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, xia] */
    public final void z(nka nkaVar, l99 l99Var, a66 a66Var) {
        boolean z;
        int i;
        int i2;
        na9 L;
        boolean z2;
        y57 y57Var;
        ?? r4;
        l8b l8bVar;
        if (this.r1 || this.N1 != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (l99Var.getFastScroll() == null || !l99Var.getFastScroll().n || currentTimeMillis - nkaVar.a >= 300) {
            nkaVar.a = currentTimeMillis;
            if ((this.Y0 && this.X0 && nkaVar.F != 11) || nkaVar.F == 7) {
                return;
            }
            int K0 = a66Var.K0();
            int abs = K0 == -1 ? 0 : Math.abs(a66Var.M0() - K0) + 1;
            int b = l99Var.getAdapter() == null ? 0 : l99Var.getAdapter().b();
            int i3 = nkaVar.F;
            int[] iArr = this.p1;
            byte b2 = 6;
            hla[] hlaVarArr = this.w1;
            if (i3 == 0 || i3 == 1 || i3 == 2 || i3 == 4) {
                b = hlaVarArr[i3].d() + hlaVarArr[i3].a.size();
                hla hlaVar = hlaVarArr[i3];
                z = false;
                if (hlaVar.h && hlaVar.e.size() > 2 && nkaVar.F == 0 && hlaVarArr[i3].a.size() != 0) {
                    float f = i3 == 0 ? iArr[0] : 1;
                    int measuredHeight = (int) ((l99Var.getMeasuredHeight() / (l99Var.getMeasuredWidth() / f)) * f * 1.5f);
                    if (measuredHeight < 100) {
                        measuredHeight = 100;
                    }
                    if (measuredHeight < ((ska) hlaVarArr[i3].e.get(1)).b) {
                        measuredHeight = ((ska) hlaVarArr[i3].e.get(1)).b;
                    }
                    if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < hlaVarArr[i3].m && hlaVarArr[0].m - i > measuredHeight)) {
                        i59 i59Var = new i59(this, i3, l99Var, b2);
                        this.N1 = i59Var;
                        gl.d3(i59Var);
                        return;
                    }
                }
            } else {
                z = false;
            }
            int i4 = nkaVar.F;
            if (i4 != 7) {
                boolean j0 = j0(i4);
                int i5 = nkaVar.F;
                if (j0) {
                    pla v1 = v1(i5);
                    if (v1 == null || (l8bVar = v1.s) == null || K0 + abs <= l8bVar.i() - iArr[1]) {
                        return;
                    }
                    v1.P();
                    return;
                }
                if (i5 == 6) {
                    if (abs > 0) {
                        gka gkaVar = this.S;
                        boolean z3 = gkaVar.h;
                        ArrayList arrayList = gkaVar.d;
                        if (z3 || gkaVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                            return;
                        }
                        gkaVar.E(((TLRPC.Chat) b00.g(1, arrayList)).id);
                        return;
                    }
                    return;
                }
                e eVar = this.y1;
                if (i5 == 11) {
                    ?? r2 = z;
                    int i6 = -1;
                    while (true) {
                        int childCount = nkaVar.h.getChildCount();
                        r4 = nkaVar.h;
                        if (r2 >= childCount) {
                            break;
                        }
                        View childAt = r4.getChildAt(r2);
                        nkaVar.h.getClass();
                        i6 = Math.max(RecyclerView.S(childAt), i6);
                        r2++;
                    }
                    r99 adapter = r4.getAdapter();
                    ela elaVar = this.V;
                    int i7 = i6 + 1;
                    if (adapter != elaVar) {
                        if (i7 >= eVar.getMessagesController().F1().i.size()) {
                            eVar.getMessagesController().F1().g(z);
                            return;
                        }
                        return;
                    } else {
                        if (i7 < elaVar.h.size() + elaVar.e.size() || elaVar.s || elaVar.r) {
                            return;
                        }
                        elaVar.r = true;
                        elaVar.F();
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
                if (abs + K0 > b - i8 || hlaVarArr[i9].o) {
                    hla hlaVar2 = hlaVarArr[i9];
                    if (!hlaVar2.g) {
                        if (i5 == 0) {
                            byte b3 = hlaVarArr[0].q;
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
                        boolean[] zArr = hlaVar2.i;
                        if (!zArr[0]) {
                            hlaVar2.g = true;
                            eVar.getMediaDataController().Q0(this.m1, 50, hlaVarArr[i9].j[0], 0, i2, this.G, 1, eVar.getClassGuid(), hlaVarArr[i9].p, null, null);
                        } else if (this.f1 != 0 && !zArr[1]) {
                            hlaVar2.g = true;
                            eVar.getMediaDataController().Q0(this.f1, 50, hlaVarArr[i9].j[1], 0, i2, this.G, 1, eVar.getClassGuid(), hlaVarArr[i9].p, null, null);
                        }
                    }
                }
                int i11 = hlaVarArr[i9].m;
                if (i9 == 0) {
                    i11 = this.K.L(0);
                }
                if (K0 - i11 < i8 + 1) {
                    hla hlaVar3 = hlaVarArr[i9];
                    if (!hlaVar3.g && !hlaVar3.l && !hlaVar3.o) {
                        H0(nkaVar.F);
                    }
                }
                nka nkaVar2 = this.n0[0];
                if (nkaVar2.h == l99Var) {
                    int i12 = nkaVar2.F;
                    if ((i12 != 0 && i12 != 5) || K0 == -1 || (L = l99Var.L(K0)) == null) {
                        return;
                    }
                    int i13 = L.f;
                    if (i13 == 0 || i13 == 12) {
                        View view = L.a;
                        boolean z4 = view instanceof wla;
                        fl1 fl1Var = this.N0;
                        if (!z4) {
                            if (view instanceof ex2) {
                                fl1Var.h0(((ex2) view).getDate(), false, true);
                                return;
                            }
                            return;
                        }
                        wla wlaVar = (wla) view;
                        if (wlaVar.e <= 0) {
                            y57Var = null;
                            z2 = false;
                        } else {
                            z2 = false;
                            y57Var = wlaVar.b[0];
                        }
                        if (y57Var != null) {
                            fl1Var.h0(y57Var.k.date, z2, true);
                        }
                    }
                }
            }
        }
    }

    public final void z0(HashSet hashSet, TL_stories.StoryItem storyItem, gv5 gv5Var, m8b m8bVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(m8bVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(m8bVar.a, j, storyItem);
            a0 = sc6.a0(null, null, 2131744380, m8bVar.b);
        } else {
            s8b storiesController = getStoriesController();
            int i = m8bVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = sc6.a0(null, null, 2131744140, m8bVar.b);
        }
        e31.b0(this.y1).Q(R.raw.contact_check, 36, gl.T2(a0)).j();
        gv5Var.v();
    }

    public final void z1(boolean z) {
        nka[] nkaVarArr;
        nka[] nkaVarArr2;
        r7 r7Var;
        fa9 fa9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        fa9 fa9Var2;
        int i;
        int i2;
        int i3;
        boolean z5;
        fa9 fa9Var3;
        int i4;
        int i5;
        boolean z6;
        fa9 fa9Var4;
        pia piaVar = this.b0;
        if (piaVar != null) {
            piaVar.i();
        }
        int i6 = 0;
        while (true) {
            nkaVarArr = this.n0;
            if (i6 >= nkaVarArr.length) {
                break;
            }
            nkaVarArr[i6].h.F0();
            i6++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nkaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = gl.M(I0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        r99 adapter = nkaVarArr[z ? 1 : 0].h.getAdapter();
        r99 r99Var = this.f0;
        mv5 mv5Var = this.e0;
        if (adapter == r99Var) {
            mv5Var.h(null);
        }
        boolean z7 = this.Y0;
        vna vnaVar = this.I;
        hka hkaVar = this.G1;
        a aVar = this.H;
        bla blaVar = this.Q;
        r7 r7Var2 = this.q0;
        int i7 = 100;
        if (z7 && this.X0) {
            nka nkaVar = nkaVarArr[z ? 1 : 0];
            if (nkaVar.f == null) {
                nkaVar.f = new fa9();
            }
            nka nkaVar2 = nkaVarArr[z ? 1 : 0];
            fa9 fa9Var5 = nkaVar2.f;
            ela elaVar = this.V;
            lka lkaVar = this.m0;
            pka pkaVar = this.k0;
            pka pkaVar2 = this.l0;
            pka pkaVar3 = this.j0;
            if (z) {
                int i8 = nkaVar2.F;
                if (i8 != 0) {
                    fa9Var4 = fa9Var5;
                    if (i8 != 2 && i8 != 5 && i8 != 6 && (i8 != 7 || hkaVar.W())) {
                        String obj = r7Var2 != null ? r7Var2.getSearchField().getText().toString() : "";
                        int i9 = nkaVarArr[z ? 1 : 0].F;
                        if (i9 == 1) {
                            if (pkaVar3 != null) {
                                pkaVar3.G(obj, false);
                                if (adapter != pkaVar3) {
                                    d1(adapter);
                                    nkaVarArr[z ? 1 : 0].h.setAdapter(pkaVar3);
                                }
                            }
                        } else if (i9 == 3) {
                            if (pkaVar2 != null) {
                                pkaVar2.G(obj, false);
                                if (adapter != pkaVar2) {
                                    d1(adapter);
                                    nkaVarArr[z ? 1 : 0].h.setAdapter(pkaVar2);
                                }
                            }
                        } else if (i9 == 4) {
                            if (pkaVar != null) {
                                pkaVar.G(obj, false);
                                if (adapter != pkaVar) {
                                    d1(adapter);
                                    nkaVarArr[z ? 1 : 0].h.setAdapter(pkaVar);
                                }
                            }
                        } else if (i9 == 7) {
                            if (lkaVar != null) {
                                lkaVar.F(obj, false);
                                if (adapter != lkaVar) {
                                    d1(adapter);
                                    nkaVarArr[z ? 1 : 0].h.setAdapter(lkaVar);
                                }
                            }
                        } else if (i9 == 11) {
                            if (elaVar != null) {
                                elaVar.E(this.Z0, obj);
                                if (adapter != elaVar) {
                                    d1(adapter);
                                    nkaVarArr[z ? 1 : 0].h.setAdapter(elaVar);
                                }
                            }
                        } else if (i9 == 15 && blaVar != null && adapter != blaVar) {
                            d1(adapter);
                            xia xiaVar = nkaVarArr[z ? 1 : 0].h;
                            blaVar.r = xiaVar;
                            xiaVar.setAdapter(blaVar);
                        }
                    }
                }
                this.Y0 = false;
                mja mjaVar = this.M0;
                if (mjaVar != null) {
                    mjaVar.g(false);
                }
                this.X0 = false;
                z1(true);
                return;
            }
            fa9Var4 = fa9Var5;
            if (nkaVar2.h != null) {
                int i10 = nkaVar2.F;
                if (i10 == 1) {
                    if (adapter != pkaVar3) {
                        d1(adapter);
                        nkaVarArr[z ? 1 : 0].h.setAdapter(pkaVar3);
                    }
                    pkaVar3.f();
                } else if (i10 == 3) {
                    if (adapter != pkaVar2) {
                        d1(adapter);
                        nkaVarArr[z ? 1 : 0].h.setAdapter(pkaVar2);
                    }
                    pkaVar2.f();
                } else if (i10 == 4) {
                    if (adapter != pkaVar) {
                        d1(adapter);
                        nkaVarArr[z ? 1 : 0].h.setAdapter(pkaVar);
                    }
                    pkaVar.f();
                } else if (i10 == 7) {
                    if (adapter != lkaVar) {
                        d1(adapter);
                        nkaVarArr[z ? 1 : 0].h.setAdapter(lkaVar);
                    }
                    lkaVar.f();
                } else if (i10 == 11) {
                    if (adapter != elaVar) {
                        d1(adapter);
                        nkaVarArr[z ? 1 : 0].h.setAdapter(elaVar);
                    }
                    elaVar.f();
                }
            }
            nkaVarArr2 = nkaVarArr;
            r7Var = r7Var2;
            fa9Var3 = fa9Var4;
            i = 4;
            z4 = false;
            z5 = false;
            i3 = 8;
        } else {
            nka nkaVar3 = nkaVarArr[z ? 1 : 0];
            if (nkaVar3.e == null) {
                nkaVar3.e = new fa9();
            }
            nka nkaVar4 = nkaVarArr[z ? 1 : 0];
            fa9 fa9Var6 = nkaVar4.e;
            nkaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i11 = nkaVarArr[z ? 1 : 0].F;
            if (i11 == 8 || t0(i11)) {
                layoutParams.topMargin = gl.M(I0());
            }
            xia xiaVar2 = nkaVarArr[z ? 1 : 0].h;
            int paddingLeft = xiaVar2.getPaddingLeft();
            nka nkaVar5 = nkaVarArr[z ? 1 : 0];
            nkaVarArr2 = nkaVarArr;
            xia xiaVar3 = nkaVar5.h;
            int T = T(nkaVar5.F);
            xiaVar3.h3 = T;
            int paddingRight = nkaVarArr2[z ? 1 : 0].h.getPaddingRight();
            xia xiaVar4 = nkaVarArr2[z ? 1 : 0].h;
            int S = S(s0());
            xiaVar4.i3 = S;
            xiaVar2.setPadding(paddingLeft, T, paddingRight, S);
            int i12 = nkaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            r99 r99Var2 = this.N;
            gka gkaVar = this.S;
            dla dlaVar = this.U;
            View view = this.a0;
            aka akaVar = this.W;
            r7Var = r7Var2;
            hla[] hlaVarArr = this.w1;
            if (i12 == 0) {
                r99 r99Var3 = this.K;
                if (adapter != r99Var3) {
                    d1(adapter);
                    nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var3);
                }
                int i13 = -gl.M(1.0f);
                layoutParams.rightMargin = i13;
                layoutParams.leftMargin = i13;
                hla hlaVar = hlaVarArr[0];
                boolean z8 = hlaVar.h && !hlaVar.e.isEmpty();
                i7 = iArr[0];
                nkaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                fa9Var = hlaVarArr[0].x;
                z4 = z8;
                z2 = false;
            } else {
                if (i12 == 1) {
                    hla hlaVar2 = hlaVarArr[1];
                    z3 = hlaVar2.h && !hlaVar2.e.isEmpty();
                    if (adapter != r99Var2) {
                        d1(adapter);
                        nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var2);
                    }
                } else if (i12 == 2) {
                    hla hlaVar3 = hlaVarArr[2];
                    z3 = hlaVar3.h && !hlaVar3.e.isEmpty();
                    r99 r99Var4 = this.O;
                    if (adapter != r99Var4) {
                        d1(adapter);
                        nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var4);
                    }
                } else {
                    if (i12 == 3) {
                        r99 r99Var5 = this.M;
                        if (adapter != r99Var5) {
                            d1(adapter);
                            nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var5);
                        }
                    } else if (i12 == 4) {
                        hla hlaVar4 = hlaVarArr[4];
                        z3 = hlaVar4.h && !hlaVar4.e.isEmpty();
                        r99 r99Var6 = this.P;
                        if (adapter != r99Var6) {
                            d1(adapter);
                            nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var6);
                        }
                    } else {
                        if (i12 == 5) {
                            r99 r99Var7 = this.R;
                            if (adapter != r99Var7) {
                                d1(adapter);
                                nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var7);
                            }
                        } else if (i12 == 15) {
                            if (adapter != blaVar) {
                                d1(adapter);
                                xia xiaVar5 = nkaVarArr2[z ? 1 : 0].h;
                                blaVar.r = xiaVar5;
                                xiaVar5.setAdapter(blaVar);
                            }
                        } else if (i12 == 6) {
                            if (adapter != gkaVar) {
                                d1(adapter);
                                nkaVarArr2[z ? 1 : 0].h.setAdapter(gkaVar);
                            }
                        } else if (i12 == 7) {
                            r99 r99Var8 = this.d0;
                            if (adapter != r99Var8) {
                                d1(adapter);
                                nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var8);
                            }
                        } else if (j0(i12)) {
                            r99 v1 = v1(nkaVarArr2[z ? 1 : 0].F);
                            if (adapter != v1) {
                                d1(adapter);
                                nkaVarArr2[z ? 1 : 0].h.setAdapter(v1);
                                nkaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            nka nkaVar6 = nkaVarArr2[z ? 1 : 0];
                            if (nkaVar6.F != 9) {
                                mv5Var.h(nkaVar6.h);
                            }
                            i7 = iArr[1];
                        } else {
                            int i14 = nkaVarArr2[z ? 1 : 0].F;
                            if (i14 == 10) {
                                r99 r99Var9 = this.T;
                                if (adapter != r99Var9) {
                                    d1(adapter);
                                    nkaVarArr2[z ? 1 : 0].h.setAdapter(r99Var9);
                                }
                            } else if (i14 == 11) {
                                if (adapter != dlaVar) {
                                    d1(adapter);
                                    nkaVarArr2[z ? 1 : 0].h.setAdapter(dlaVar);
                                    mv5 mv5Var2 = dlaVar.w;
                                    xia xiaVar6 = nkaVarArr2[z ? 1 : 0].h;
                                    dlaVar.s = xiaVar6;
                                    mv5Var2.h(xiaVar6);
                                }
                                fa9Var = dlaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i14 == 12) {
                                if (adapter != null) {
                                    d1(adapter);
                                    nkaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (akaVar.getParent() != nkaVarArr2[z ? 1 : 0]) {
                                    gl.C2(akaVar);
                                    nkaVarArr2[z ? 1 : 0].addView(akaVar, que.d(-1, -1.0f, ep7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    k1(gl.M(56.0f) + this.d2, akaVar);
                                }
                            } else if (i14 == 13) {
                                if (adapter != null) {
                                    d1(adapter);
                                    nkaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != nkaVarArr2[z ? 1 : 0]) {
                                    gl.C2(view);
                                    nkaVarArr2[z ? 1 : 0].addView(view);
                                    k1(this.d2, view);
                                }
                            } else if (i14 == 14) {
                                if (adapter != null) {
                                    d1(adapter);
                                    nkaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (piaVar != null && piaVar.getParent() != nkaVarArr2[z ? 1 : 0]) {
                                    gl.C2(piaVar);
                                    nkaVarArr2[z ? 1 : 0].addView(piaVar);
                                    nkaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        fa9Var = fa9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    fa9Var = fa9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                fa9Var = fa9Var6;
                z2 = true;
            }
            I1(nkaVarArr2[z ? 1 : 0]);
            if (z2) {
                nkaVarArr2[z ? 1 : 0].h.setSections(false);
                fa9Var2 = fa9Var;
            } else {
                xia xiaVar7 = nkaVarArr2[z ? 1 : 0].h;
                xiaVar7.getClass();
                fa9Var2 = fa9Var;
                nrb.l(xiaVar7, 20, pqb.i6, xiaVar7.o2);
                xiaVar7.U2 = false;
                xiaVar7.I2 = null;
                xiaVar7.J2 = null;
                xiaVar7.M2 = 0.0f;
                xiaVar7.N2 = null;
                xiaVar7.O2 = null;
                xiaVar7.K2 = null;
                x89 x89Var = xiaVar7.H2;
                if (x89Var != null) {
                    xiaVar7.t0(x89Var);
                    xiaVar7.H2 = null;
                }
                zj0 zj0Var = xiaVar7.S2;
                if (zj0Var != null) {
                    xiaVar7.t0(zj0Var);
                    xiaVar7.S2 = null;
                }
            }
            H1(nkaVarArr2[z ? 1 : 0]);
            nka nkaVar7 = nkaVarArr2[z ? 1 : 0];
            int i15 = nkaVar7.F;
            xia xiaVar8 = nkaVar7.h;
            if (i15 == 11) {
                xiaVar8.setItemAnimator(nkaVar7.d);
            } else {
                xiaVar8.setItemAnimator(null);
                if (dlaVar != null && nkaVarArr2[z ? 1 : 0].h == dlaVar.s) {
                    mv5 mv5Var3 = dlaVar.w;
                    dlaVar.s = null;
                    mv5Var3.h(null);
                }
            }
            if (akaVar != null && nkaVarArr2[z ? 1 : 0].F != 12 && akaVar.getParent() == nkaVarArr2[z ? 1 : 0]) {
                akaVar.a.onRemoveFromParent();
                nkaVarArr2[z ? 1 : 0].removeView(akaVar);
            }
            if (view != null && nkaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                nka nkaVar8 = nkaVarArr2[z ? 1 : 0];
                if (parent == nkaVar8) {
                    nkaVar8.removeView(view);
                }
            }
            if (piaVar != null && nkaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = piaVar.getParent();
                nka nkaVar9 = nkaVarArr2[z ? 1 : 0];
                if (parent2 == nkaVar9) {
                    nkaVar9.removeView(piaVar);
                }
            }
            int i16 = nkaVarArr2[z ? 1 : 0].F;
            if (i16 == 0 || i16 == 11 || j0(i16) || (i4 = nkaVarArr2[z ? 1 : 0].F) == 2 || i4 == 5 || i4 == 6 || ((i4 == 7 && !hkaVar.W()) || (i5 = nkaVarArr2[z ? 1 : 0].F) == 10 || i5 == 13 || i5 == 14)) {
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
                    if (!(vnaVar != null ? vnaVar.L : aVar.o0)) {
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
            int i17 = nkaVarArr2[z ? 1 : 0].F;
            if (i17 == 6) {
                if (!gkaVar.e && !gkaVar.h && gkaVar.d.isEmpty()) {
                    gkaVar.E(0L);
                }
            } else if (i17 != 7) {
                if (j0(i17)) {
                    pla v12 = v1(nkaVarArr2[z ? 1 : 0].F);
                    if (v12 != null) {
                        l8b l8bVar = v12.s;
                        v12.P();
                        nkaVarArr2[z ? 1 : 0].w.e(l8bVar != null && (l8bVar.k() || (d0() && l8bVar.g() > 0)), z);
                        z4 = (l8bVar == null || l8bVar.g() <= 0 || q0()) ? false : true;
                    }
                } else {
                    int i18 = nkaVarArr2[z ? 1 : 0].F;
                    if (i18 != 10 && i18 != 11 && i18 != 12 && i18 != 13 && i18 != 14) {
                        if (i18 == 15) {
                            i18 = 8;
                        }
                        hla hlaVar5 = hlaVarArr[i18];
                        if (!hlaVar5.g && !hlaVar5.i[0] && hlaVar5.a.isEmpty()) {
                            hlaVarArr[i18].g = true;
                            r99Var2.f();
                            if (i18 == 0) {
                                byte b = hlaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), hlaVarArr[i2].p, null, null);
                            }
                            i2 = i18;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), hlaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i19 = nkaVarArr2[z ? 1 : 0].F;
            if (i19 == 8 || t0(i19)) {
                nka nkaVar10 = nkaVarArr2[z ? 1 : 0];
                jja jjaVar = nkaVar10.w;
                boolean t0 = t0(nkaVar10.F);
                int s1 = s1(nkaVarArr2[z ? 1 : 0].F);
                de0 de0Var = jjaVar.b;
                d51 d51Var = jjaVar.f;
                de0Var.setVisibility((t0 || r0() || l0()) ? 8 : 0);
                if (t0) {
                    d51Var.setVisibility(0);
                    d51Var.h(sc6.M0(2131744454, null), false);
                    i3 = 8;
                } else if (r0()) {
                    i3 = 8;
                    d51Var.setVisibility(8);
                } else {
                    i3 = 8;
                    jjaVar.setStickerType(11);
                    d51Var.setVisibility(!q0() ? 0 : 8);
                    d51Var.h(f(), false);
                }
                fsa fsaVar = jjaVar.d;
                if (t0) {
                    fsaVar.setText(sc6.M0(2131744432, null));
                    jjaVar.e.setText(sc6.M0(2131744433, null));
                } else {
                    fsaVar.setText(sc6.M0(!q0() ? s0() ? 2131747899 : 2131747870 : 2131747927, null));
                    jjaVar.e.setText(s0() ? sc6.M0(2131747871, null) : "");
                }
                d51Var.setOnClickListener(new qv8(this, t0, s1, (byte) 1));
            } else {
                nka nkaVar11 = nkaVarArr2[z ? 1 : 0];
                if (nkaVar11.F == 9) {
                    if (r0()) {
                        nkaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        nkaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        nkaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        nkaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        nkaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        nkaVarArr2[z ? 1 : 0].w.f.h(f(), false);
                    }
                    nkaVarArr2[z ? 1 : 0].w.d.setText(sc6.M0(2131747969, null));
                    nkaVarArr2[z ? 1 : 0].w.e.setText(s0() ? sc6.M0(2131747970, null) : "");
                    nkaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new rha(this, (byte) 3));
                    i3 = 8;
                } else {
                    nkaVar11.w.b.setVisibility(0);
                    nkaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    nkaVarArr2[z ? 1 : 0].w.d.setText(sc6.M0(2131747890, null));
                    nkaVarArr2[z ? 1 : 0].w.e.setText(sc6.M0(2131745527, null));
                    i3 = 8;
                    nkaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            }
            z5 = false;
            nkaVarArr2[z ? 1 : 0].h.setVisibility(0);
            fa9Var3 = fa9Var2;
        }
        int i20 = i7;
        nka nkaVar12 = nkaVarArr2[z ? 1 : 0];
        nkaVar12.b = z4;
        D1(nkaVar12, z5);
        nkaVarArr2[z ? 1 : 0].x.x1(i20);
        nkaVarArr2[z ? 1 : 0].h.c0();
        if (fa9Var3 != null) {
            nkaVarArr2[z ? 1 : 0].h.setRecycledViewPool(fa9Var3);
            nkaVarArr2[z ? 1 : 0].n.setRecycledViewPool(fa9Var3);
        }
        if (this.A0 == 2) {
            if (vnaVar != null ? vnaVar.L : aVar.o0) {
                this.C0 = true;
                if (vnaVar != null) {
                    vnaVar.o(true);
                } else {
                    aVar.o(true);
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

    @Override // tf3
    public final void r() {
    }

    public void J0(SparseArray sparseArray) {
    }

    public void R0(boolean z) {
    }

    public int c1(int i) {
        return i;
    }

    @Override // tf3
    public final void o(xf3 xf3Var) {
    }

    @Override // tf3
    public final void v(xf3 xf3Var) {
    }

    @Override // tf3
    public final void w(xf3 xf3Var) {
    }
}
