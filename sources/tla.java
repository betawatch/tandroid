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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class tla extends FrameLayout implements tue, ss7, dh3, lb9 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final rh3 j2 = new rh3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = pm.M(7.0f);
    public static final int m2 = pm.M(7.0f) + pm.M(14.0f);
    public final gs1 A0;
    public final soa A1;
    public final wl1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final xia D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final ml3 G0;
    public long G1;
    public final rka H;
    public final FrameLayout H0;
    public boolean H1;
    public final pka I;
    public final ea1 I0;
    public int I1;
    public final mka J;
    public final int J0;
    public final m59 J1;
    public final gla K;
    public final Paint K0;
    public l8b K1;
    public final hla L;
    public boolean L0;
    public float L1;
    public final kka M;
    public boolean M0;
    public boolean M1;
    public final rja N;
    public p99 N0;
    public SpannableStringBuilder N1;
    public final sja O;
    public final int[] O0;
    public int O1;
    public final uja P;
    public int P0;
    public en0 P1;
    public final nka Q;
    public int Q0;
    public hn0 Q1;
    public final cy5 R;
    public boolean R0;
    public boolean R1;
    public final lka S;
    public final SparseArray[] S0;
    public int S1;
    public final lka T;
    public int T0;
    public int T1;
    public final xka U;
    public boolean U0;
    public int U1;
    public final xka V;
    public long V0;
    public int V1;
    public final xka W;
    public lqb W0;
    public j35 W1;
    public t8d X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final uka a0;
    public boolean a1;
    public int a2;
    public final zm4 b;
    public final wka[] b0;
    public boolean b1;
    public final HashMap b2;
    public final boolean c;
    public final t7 c0;
    public final long c1;
    public final HashMap c2;
    public final long d;
    public final t7 d0;
    public boolean d1;
    public int d2;
    public final a e;
    public final t7 e0;
    public boolean e1;
    public int e2;
    public final poa f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final aka g1;
    public int g2;
    public final woa h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final kla[] i1;
    public final d79 j0;
    public final nla j1;
    public final t7 k0;
    public final e k1;
    public final t7 l0;
    public int l1;
    public final t7 m0;
    public boolean m1;
    public final pla n;
    public final t7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final jla r;
    public final NumberTextView r0;
    public boolean r1;
    public final ila s;
    public final LinearLayout s0;
    public final qka s1;
    public final ImageView t0;
    public wj5 t1;
    public final ze0 u0;
    public final wue u1;
    public final ArrayList v0;
    public final g45 v1;
    public final ila w;
    public final ArrayList w0;
    public final r7g w1;
    public final ila x;
    public final ArrayList x0;
    public boolean x1;
    public final ela y;
    public final ArrayList y0;
    public ArrayList y1;
    public final eka z0;
    public lw8 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0258, code lost:
    
        r42.P0 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0901  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0a94  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0a9d A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v29, types: [int] */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v51 */
    /* JADX WARN: Type inference failed for: r13v91 */
    /* JADX WARN: Type inference failed for: r13v92 */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, android.view.ViewGroup, ml3, xn] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.view.View, gs1, n0a] */
    /* JADX WARN: Type inference failed for: r42v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object, ss7, tla] */
    /* JADX WARN: Type inference failed for: r4v26, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r55v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v33, types: [ya9] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [en0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tla(Context context, long j, nla nlaVar, int i, ArrayList arrayList, lqb lqbVar, t8d t8dVar, int i3, int i4, e eVar, qka qkaVar, int i5, wue wueVar, en0 en0Var) {
        super(context);
        float f;
        poa poaVar;
        boolean z;
        ?? r8;
        ?? r13;
        boolean z2;
        int i6;
        int i7;
        int i8;
        wka wkaVar;
        wja wjaVar;
        t7 a;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        qlb qlbVar;
        Context context2 = context;
        long j3 = j;
        lqb lqbVar2 = lqbVar;
        wue wueVar2 = wueVar;
        this.b0 = new wka[2];
        this.v0 = new ArrayList(10);
        this.w0 = new ArrayList(10);
        this.x0 = new ArrayList(10);
        this.y0 = new ArrayList(10);
        this.D0 = new xia(this, (byte) 15);
        this.E0 = new ArrayList();
        this.K0 = new Paint();
        this.Q0 = -1;
        this.S0 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.d1 = false;
        this.e1 = false;
        this.f1 = new int[]{3, 3};
        this.g1 = new aka(this);
        this.h1 = -5.0f;
        this.i1 = new kla[9];
        this.F1 = new SparseArray();
        this.I1 = -1;
        this.J1 = new m59(this, (byte) 13);
        this.L1 = 0.0f;
        this.V1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Y1 = new RectF();
        this.a2 = -1;
        this.b2 = new HashMap();
        this.c2 = new HashMap();
        this.f2 = true;
        g45 g45Var = new g45();
        this.v1 = g45Var;
        g45Var.a(e0(ave.X5));
        en0 en0Var2 = en0Var == null ? new en0(g45Var, g45Var, g45Var) : en0Var;
        this.c = i5;
        this.u1 = wueVar2;
        zm4 zm4Var = new zm4(context2, wueVar2);
        this.b = zm4Var;
        zm4Var.setIsSingleCell(true);
        s8d b2 = eVar.getMessagesController().b2(Long.valueOf(j3));
        this.j1 = nlaVar;
        this.s1 = qkaVar;
        int[] iArr = nlaVar.c;
        en0 en0Var3 = en0Var2;
        long j4 = nlaVar.s;
        this.d = j4;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j4 == 0 ? i : 0, iArr[7], iArr[8]};
        this.O0 = iArr2;
        lqc lqcVar = t8dVar != null ? t8dVar.main_tab : lqbVar2 != null ? lqbVar2.main_tab : null;
        if (i3 == 14 || i3 == 10 || i3 == 11 || i3 == 6) {
            this.P0 = i3;
        } else if (b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit) {
            this.P0 = 13;
        } else if (t8dVar != null && (qlbVar = t8dVar.bot_info) != null && qlbVar.has_preview_medias) {
            this.P0 = 8;
        } else if (lqcVar == lqc.h && ((t8dVar != null && t8dVar.stories_pinned_available) || ((lqbVar2 != null && lqbVar2.stories_pinned_available) || z0()))) {
            this.P0 = 8;
        } else if (lqcVar != lqc.c || ((t8dVar == null || t8dVar.stargifts_count <= 0) && (lqbVar2 == null || lqbVar2.stargifts_count <= 0))) {
            if (lqcVar == lqc.a) {
                int i14 = iArr2[1];
                i9 = -1;
                if (i14 == -1 || i14 > 0) {
                    this.P0 = 1;
                }
            } else {
                i9 = -1;
            }
            if (lqcVar == lqc.b && ((i13 = iArr2[5]) == i9 || i13 > 0)) {
                this.P0 = 5;
            } else if (lqcVar == lqc.d && ((i12 = iArr2[3]) == i9 || i12 > 0)) {
                this.P0 = 3;
            } else if (lqcVar == lqc.f && ((i11 = iArr2[4]) == i9 || i11 > 0)) {
                this.P0 = 4;
            } else if (lqcVar == lqc.n && ((i10 = iArr2[2]) == i9 || i10 > 0)) {
                this.P0 = 2;
            } else if ((t8dVar != null && t8dVar.stories_pinned_available) || ((lqbVar2 != null && lqbVar2.stories_pinned_available) || z0())) {
                this.P0 = getInitialTab();
            } else if ((t8dVar == null || t8dVar.stargifts_count <= 0) && (lqbVar2 == null || lqbVar2.stargifts_count <= 0)) {
                int i15 = -1;
                if (i3 == -1 || j4 != 0) {
                    int i16 = 0;
                    while (true) {
                        int[] iArr3 = this.O0;
                        if (i16 >= iArr3.length) {
                            break;
                        }
                        int i17 = iArr3[i16];
                        if (i17 == i15 || i17 > 0) {
                            break;
                        }
                        i16++;
                        i15 = -1;
                    }
                } else {
                    this.P0 = i3;
                }
            } else {
                this.P0 = Q(gd2.V(eVar.getMessagesController().O0(Long.valueOf(-j3))));
                int[] iArr4 = nlaVar.a;
                this.Q0 = (iArr4[0] < 0 || iArr4[1] < 0) ? this.P0 : -1;
            }
        } else {
            this.P0 = 14;
        }
        a1(i3);
        this.W0 = lqbVar2;
        this.X0 = t8dVar;
        if (lqbVar2 != null) {
            this.V0 = -lqbVar2.migrated_from_chat_id;
        }
        this.c1 = j3;
        int i18 = 0;
        while (true) {
            kla[] klaVarArr = this.i1;
            if (i18 >= klaVarArr.length) {
                break;
            }
            klaVarArr[i18] = new kla();
            this.i1[i18].j[0] = nth.B(this.c1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            this.i1[i18].j[1] = Integer.MAX_VALUE;
            L(i18);
            if (this.V0 != 0 && this.W0 != null && this.i1[i18].b[1].size() == 0) {
                kla klaVar = this.i1[i18];
                klaVar.j[1] = this.W0.migrated_from_max_id;
                klaVar.i[1] = false;
            }
            i18++;
        }
        this.k1 = eVar;
        this.e = eVar.getActionBar();
        this.f = eVar.getSimpleActionBar();
        int[] iArr5 = this.f1;
        int g1 = g1() <= 0 ? oia.p1 : g1();
        iArr5[0] = g1 <= 6 ? Math.max(1, g1) : g1 == 7 ? 6 : 9;
        int[] iArr6 = this.f1;
        int g12 = g1() <= 0 ? oia.q1 : g1();
        iArr6[1] = g12 <= 6 ? Math.max(1, g12) : g12 == 7 ? 6 : 9;
        ws7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        r7g r7gVar = new r7g(notificationCenter, (ss7) this);
        r7gVar.b(ws7.X);
        r7gVar.b(ws7.v);
        r7gVar.b(1);
        r7gVar.b(ws7.J);
        r7gVar.b(ws7.h2);
        r7gVar.b(ws7.i2);
        r7gVar.b(ws7.j2);
        r7gVar.b(ws7.G5);
        r7gVar.b(ws7.E5);
        r7gVar.b(ws7.l3);
        r7gVar.b(ws7.m3);
        r7gVar.b(ws7.r);
        r7gVar.b(ws7.M3);
        r7gVar.b(ws7.d4);
        r7gVar.b(ws7.h1);
        this.w1 = r7gVar;
        for (int i19 = 0; i19 < 10; i19++) {
            if (i3 == 4) {
                cj4 cj4Var = new cj4(this, context2, wueVar2, (byte) 1);
                cj4Var.a0.b();
                this.x0.add(cj4Var);
            }
        }
        this.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        this.M0 = false;
        this.N0 = null;
        gs1 gs1Var = this.A0;
        if (gs1Var != null) {
            gs1Var.g(false);
        }
        this.L0 = false;
        Drawable drawable = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
        this.p0 = drawable;
        bwe.x(this, drawable, ave.V6, wueVar2, PorterDuff.Mode.MULTIPLY);
        eka ekaVar = this.z0;
        int currentTabId = ekaVar != null ? ekaVar.getCurrentTabId() : i3;
        this.z0 = H(context);
        for (int i20 = 1; i20 >= 0; i20--) {
            this.S0[i20].clear();
        }
        this.T0 = 0;
        this.E0.clear();
        gla glaVar = this.K;
        if (glaVar != null) {
            glaVar.x.clear();
        }
        if (!(this instanceof ei5)) {
            poa poaVar2 = this.f;
            if (poaVar2 != null) {
                voa E = poaVar2.E();
                a = E.a(0, R.drawable.outline_header_search);
                if (!o0() && !x0()) {
                    woa a2 = E.a(0, R.drawable.ic_ab_other);
                    this.h = a2;
                    a2.setContentDescription(rf6.L0(2131754834));
                    a2.Z(false, false);
                }
            } else {
                t6 y = this.e.y();
                y.addOnLayoutChangeListener(new ox0(this, (byte) 4));
                if (this.c1 == this.k1.getUserConfig().e() && (this.k1 instanceof jq6) && q()) {
                    this.d0 = y.a(11, R.drawable.outline_header_search);
                }
                a = y.a(0, 0);
            }
            t7 L = a.N().L(new n30(this, (byte) 23));
            this.e0 = L;
            gs1 gs1Var2 = this.A0;
            L.setSearchFieldHint(rf6.L0((gs1Var2 != null && gs1Var2.a() && getSelectedTab() == 11) ? 2131745397 : 2131745365));
            L.setContentDescription(rf6.M0(2131745365, "Search"));
            if (this.f != null) {
                ((woa) L).Z(false, false);
            } else {
                L.setTranslationY(pm.M(10.0f));
                setSearchItemVisibility(z0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context2);
        this.i0 = imageView;
        imageView.setContentDescription(rf6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(pm.M(10.0f));
        imageView.setVisibility(4);
        if (this.f != null || o0() || x0()) {
            f = 2.0f;
        } else {
            this.e.addView(imageView, g2i.e(48, 56, 85));
            d79 d79Var = new d79(context2);
            this.j0 = d79Var;
            d79Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            f = 2.0f;
            d79Var.e(R.raw.options_to_search, 24, 24);
            d79Var.getAnimatedDrawable().J *= 2.0f;
            d79Var.getAnimatedDrawable().h = true;
            bwe.s(d79Var, ave.s8, wueVar2, PorterDuff.Mode.SRC_IN);
            d79Var.setVisibility(8);
            this.e.addView(d79Var, g2i.e(48, 56, 85));
        }
        imageView.setOnClickListener(new wia(this, (byte) 3));
        woa woaVar = this.h;
        if (woaVar != null) {
            woaVar.setOnClickListener(new wia(this, (byte) 4));
        }
        t7 t7Var = this.e0;
        if (t7Var != null && this.f == null) {
            EditTextBoldCursor searchField = t7Var.getSearchField();
            int i21 = ave.A6;
            bwe.X(searchField, i21, wueVar2);
            bwe.D(searchField, ave.Bj, wueVar2);
            bwe.v(searchField, i21, wueVar2);
        }
        this.o0 = (byte) 0;
        ?? linearLayout = new LinearLayout(context2);
        this.s0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView2 = new ImageView(context2);
        this.t0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        ze0 ze0Var = new ze0(true);
        this.u0 = ze0Var;
        imageView2.setImageDrawable(ze0Var);
        int i22 = ave.s8;
        ze0Var.a(e0(i22));
        int i23 = ave.t8;
        bwe.R(imageView2, ave.c0(e0(i23), 1), null, bwe.M(i23), wueVar2);
        imageView2.setContentDescription(rf6.M0(2131751964, "Close"));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(pm.M(54.0f), -1));
        this.E0.add(imageView2);
        imageView2.setOnClickListener(new wia(this, (byte) 0));
        NumberTextView numberTextView = new NumberTextView(context2);
        this.r0 = numberTextView;
        byte b = 18;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(pm.o());
        numberTextView.setTextColor(e0(i22));
        linearLayout.addView(numberTextView, g2i.m(1.0f, 0, -1, 18, 0, 0));
        this.E0.add(numberTextView);
        if (!nth.B(this.c1)) {
            if (!z0()) {
                this.l0 = F(context2, ws7.m1, R.drawable.msg_message, rf6.L0(2131754873));
                this.k0 = F(context2, 100, R.drawable.msg_forward, rf6.L0(2131750505));
            }
            t7 F = F(context2, ws7.n1, R.drawable.msg_pin, rf6.L0(2131746776));
            this.m0 = F;
            F.setVisibility(8);
            t7 F2 = F(context2, ws7.o1, R.drawable.msg_unpin, rf6.L0(2131743257));
            this.n0 = F2;
            F2.setVisibility(8);
            J1();
        }
        this.c0 = F(context2, 101, R.drawable.msg_delete, rf6.M0(2131751521, "Delete"));
        this.n = new pla(this, context2);
        this.s = new ila(this, context2, 1);
        this.w = new ila(this, context2, 2);
        this.x = new ila(this, context2, 4);
        this.y = new ela(this, context2, this.k1.getCurrentAccount(), this.k1.getResourceProvider());
        this.H = new rka(this, context2);
        this.U = new xka(this, context2, 1);
        this.V = new xka(this, context2, 4);
        this.W = new xka(this, context2, 3);
        this.a0 = new uka(this, context2);
        this.I = new pka(this, context2);
        this.J = new mka(this, context2);
        this.K = new gla(this, context2);
        this.L = new hla(this, context2);
        if (!z0() && !l0() && this.d == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.k1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            kka kkaVar = new kka(this, context2, this.k1.getParentLayout(), bundle);
            this.M = kkaVar;
            long j5 = this.c1;
            hh1 hh1Var = kkaVar.a;
            hh1Var.w4 = j5;
            hh1Var.zb = true;
            kkaVar.setClipToOutline(true);
            kkaVar.setOutlineProvider(new jk(b));
        }
        nka nkaVar = new nka(this, context2);
        this.Q = nkaVar;
        if (this.d == 0) {
            nkaVar.e = arrayList;
            nkaVar.d = currentTabId != 7 ? null : lqbVar2;
        }
        this.S = new lka((tla) this, context2, (byte) 0);
        this.R = new cy5(new pi4((tla) this));
        this.T = new lka((tla) this, context2, (byte) 1);
        this.r = new jla(this, context2);
        boolean p0 = p0();
        e eVar2 = this.k1;
        if (p0) {
            this.N = new rja(this, context2, eVar2, this.c1);
        } else if ((eVar2 instanceof ProfileActivity) && (poaVar = this.f) != null) {
            soa D = poaVar.D(1592593678, rf6.L0(2131745475), null, null);
            this.A1 = D;
            D.a(true, false);
            D.c(false, false);
        }
        if ((this.k1 instanceof ProfileActivity) && this.h0 == null && this.A1 == null && this.e != null) {
            TextView textView = new TextView(context2);
            this.h0 = textView;
            textView.setText(rf6.L0(2131745475).toUpperCase());
            textView.setTypeface(pm.o());
            int i24 = ave.xi;
            bwe.X(textView, i24, wueVar2);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            bwe.R(textView, ave.c0(ave.q1(0.15f, e0(i24)), 3), null, bwe.K(0.15f, i24), wueVar2);
            textView.setPadding(pm.M(19.0f), 0, pm.M(19.0f), 0);
            this.e.addView(textView, g2i.e(-2, 56, 85));
            z = true;
            textView.setOnClickListener(new wia(this, true ? 1 : 0));
            textView.setVisibility(8);
            textView.setAlpha(0.0f);
            textView.setScaleX(0.4f);
            textView.setScaleY(0.4f);
        } else {
            z = true;
        }
        if (this.k1 instanceof ProfileActivity) {
            e eVar3 = this.k1;
            en0 en0Var4 = en0Var3;
            sja sjaVar = new sja(this, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) this.k1).a(), wueVar2, en0Var4);
            this.O = sjaVar;
            en0 en0Var5 = this.P1;
            if (en0Var5 != null) {
                sjaVar.k(en0Var5, this.Q1);
            }
            K1();
            context2 = context;
            wueVar2 = wueVar;
            this.P = new uja(this, context, getStoriesController().A(this.c1, z), new sca(this, context, eVar, wueVar, false, (byte) 17), wueVar);
            r8 = en0Var4;
        } else {
            r8 = en0Var3;
        }
        setWillNotDraw(false);
        int i25 = 0;
        int i26 = -1;
        int i27 = 0;
        ?? r132 = z;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i27 >= wkaVarArr.length) {
                break;
            }
            if (i27 == 0 && (wkaVar = wkaVarArr[i27]) != null && (wjaVar = wkaVar.s) != null) {
                i26 = wjaVar.K0();
                if (i26 != this.b0[i27].s.A() - r132) {
                    bb9 bb9Var = (bb9) this.b0[i27].h.N(i26);
                    if (bb9Var != null) {
                        i25 = bb9Var.a.getTop();
                    } else {
                        i26 = -1;
                    }
                } else {
                    i6 = i25;
                    i7 = -1;
                    vja vjaVar = new vja(this, context2);
                    addView(vjaVar, g2i.d(-1, -1.0f, 51, 0.0f, P0(), 0.0f, 0.0f));
                    if (i27 == r132) {
                        vjaVar.setTranslationX(pm.q.x);
                    }
                    this.b0[i27] = vjaVar;
                    vjaVar.R = wueVar2;
                    wja wjaVar2 = new wja(this, vjaVar);
                    vjaVar.s = wjaVar2;
                    wjaVar2.O = new xja(this, vjaVar, (byte) 0);
                    this.b0[i27].d = new ad3();
                    i8 = i6;
                    this.b0[i27].d.n(280L);
                    this.b0[i27].d.o(t43.h);
                    wka wkaVar2 = this.b0[i27];
                    wkaVar2.d.m = false;
                    wkaVar2.h = new yja(this, context2, wueVar2, vjaVar, wjaVar2);
                    this.b0[i27].h.setFastScrollEnabled(1);
                    this.b0[i27].h.setScrollingTouchSlop(1);
                    this.b0[i27].h.setPinnedSectionOffsetY(-pm.M(f));
                    this.b0[i27].h.setPadding(0, pm.M(54.0f), 0, 0);
                    this.b0[i27].h.setItemAnimator(null);
                    this.b0[i27].h.setClipToPadding(false);
                    this.b0[i27].h.setSectionsType(2);
                    this.b0[i27].h.setLayoutManager(wjaVar2);
                    wka wkaVar3 = this.b0[i27];
                    wkaVar3.addView(wkaVar3.h, g2i.c(-1.0f, -1));
                    this.b0[i27].h.i(new s8a(this, vjaVar));
                    c27 c27Var = new c27((tla) this, vjaVar);
                    bb5 bb5Var = new bb5(vjaVar.h, c27Var, k2);
                    vjaVar.O = bb5Var;
                    yja yjaVar = vjaVar.h;
                    fb5 fb5Var = new fb5(yjaVar, bb5Var, c27Var);
                    yjaVar.s3 = bb5Var;
                    yjaVar.t3 = fb5Var;
                    vjaVar.h.k(vjaVar.O.d);
                    context2 = context;
                    this.b0[i27].h.setOnItemClickListener(new jp1(this, vjaVar, context2, j3, wueVar, (byte) 1));
                    this.b0[i27].h.setOnScrollListener(new cka(this, vjaVar, wjaVar2));
                    this.b0[i27].h.setOnItemLongClickListener(new k49(this, vjaVar, false, (byte) 9));
                    if (i27 == 0 || i7 == -1) {
                        i25 = i8;
                    } else {
                        i25 = i8;
                        wjaVar2.g1(i7, i25);
                    }
                    wka wkaVar4 = this.b0[i27];
                    wkaVar4.w = new dka(context2, wkaVar4.h);
                    this.b0[i27].w.setVisibility(8);
                    wka wkaVar5 = this.b0[i27];
                    wkaVar5.h.K0(wkaVar5.w, g2i.c(-1.0f, -1));
                    this.b0[i27].n = new ms0(this, context2, wueVar, vjaVar);
                    wka[] wkaVarArr2 = this.b0;
                    wkaVarArr2[i27].n.x = false;
                    wkaVarArr2[i27].n.setClipToOutline(true);
                    this.b0[i27].n.setOutlineProvider(new jk((byte) 16));
                    if (i27 == 0) {
                        this.b0[i27].setVisibility(8);
                    }
                    wka wkaVar6 = this.b0[i27];
                    wkaVar6.r = new l32(this, context2, wkaVar6.n, wueVar, (byte) 2);
                    this.b0[i27].r.d(8, false);
                    this.b0[i27].r.setAnimateLayoutChange(true);
                    this.b0[i27].r.a.addOnLayoutChangeListener(new ml1(this, (byte) 11));
                    wka wkaVar7 = this.b0[i27];
                    wkaVar7.addView(wkaVar7.r, g2i.c(-1.0f, -1));
                    this.b0[i27].r.setOnTouchListener(new n42((byte) 21));
                    this.b0[i27].r.e(true, false);
                    this.b0[i27].r.d.setText(rf6.M0(2131747703, "NoResult"));
                    this.b0[i27].r.f.setVisibility(8);
                    this.b0[i27].r.e.setText(rf6.L0(2131745336));
                    this.b0[i27].r.f.setVisibility(8);
                    wka wkaVar8 = this.b0[i27];
                    wkaVar8.r.addView(wkaVar8.n, g2i.d(-1, -1.0f, ws7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    wka wkaVar9 = this.b0[i27];
                    wkaVar9.h.setEmptyView(wkaVar9.r);
                    this.b0[i27].h.x1(0, true);
                    wka wkaVar10 = this.b0[i27];
                    wkaVar10.x = new vz6(wkaVar10.h, wkaVar10.s);
                    i27++;
                    j3 = j;
                    wueVar2 = wueVar;
                    i26 = i7;
                    r132 = 1;
                }
            }
            i6 = i25;
            i7 = i26;
            vja vjaVar2 = new vja(this, context2);
            addView(vjaVar2, g2i.d(-1, -1.0f, 51, 0.0f, P0(), 0.0f, 0.0f));
            if (i27 == r132) {
            }
            this.b0[i27] = vjaVar2;
            vjaVar2.R = wueVar2;
            wja wjaVar22 = new wja(this, vjaVar2);
            vjaVar2.s = wjaVar22;
            wjaVar22.O = new xja(this, vjaVar2, (byte) 0);
            this.b0[i27].d = new ad3();
            i8 = i6;
            this.b0[i27].d.n(280L);
            this.b0[i27].d.o(t43.h);
            wka wkaVar22 = this.b0[i27];
            wkaVar22.d.m = false;
            wkaVar22.h = new yja(this, context2, wueVar2, vjaVar2, wjaVar22);
            this.b0[i27].h.setFastScrollEnabled(1);
            this.b0[i27].h.setScrollingTouchSlop(1);
            this.b0[i27].h.setPinnedSectionOffsetY(-pm.M(f));
            this.b0[i27].h.setPadding(0, pm.M(54.0f), 0, 0);
            this.b0[i27].h.setItemAnimator(null);
            this.b0[i27].h.setClipToPadding(false);
            this.b0[i27].h.setSectionsType(2);
            this.b0[i27].h.setLayoutManager(wjaVar22);
            wka wkaVar32 = this.b0[i27];
            wkaVar32.addView(wkaVar32.h, g2i.c(-1.0f, -1));
            this.b0[i27].h.i(new s8a(this, vjaVar2));
            c27 c27Var2 = new c27((tla) this, vjaVar2);
            bb5 bb5Var2 = new bb5(vjaVar2.h, c27Var2, k2);
            vjaVar2.O = bb5Var2;
            yja yjaVar2 = vjaVar2.h;
            fb5 fb5Var2 = new fb5(yjaVar2, bb5Var2, c27Var2);
            yjaVar2.s3 = bb5Var2;
            yjaVar2.t3 = fb5Var2;
            vjaVar2.h.k(vjaVar2.O.d);
            context2 = context;
            this.b0[i27].h.setOnItemClickListener(new jp1(this, vjaVar2, context2, j3, wueVar, (byte) 1));
            this.b0[i27].h.setOnScrollListener(new cka(this, vjaVar2, wjaVar22));
            this.b0[i27].h.setOnItemLongClickListener(new k49(this, vjaVar2, false, (byte) 9));
            if (i27 == 0) {
            }
            i25 = i8;
            wka wkaVar42 = this.b0[i27];
            wkaVar42.w = new dka(context2, wkaVar42.h);
            this.b0[i27].w.setVisibility(8);
            wka wkaVar52 = this.b0[i27];
            wkaVar52.h.K0(wkaVar52.w, g2i.c(-1.0f, -1));
            this.b0[i27].n = new ms0(this, context2, wueVar, vjaVar2);
            wka[] wkaVarArr22 = this.b0;
            wkaVarArr22[i27].n.x = false;
            wkaVarArr22[i27].n.setClipToOutline(true);
            this.b0[i27].n.setOutlineProvider(new jk((byte) 16));
            if (i27 == 0) {
            }
            wka wkaVar62 = this.b0[i27];
            wkaVar62.r = new l32(this, context2, wkaVar62.n, wueVar, (byte) 2);
            this.b0[i27].r.d(8, false);
            this.b0[i27].r.setAnimateLayoutChange(true);
            this.b0[i27].r.a.addOnLayoutChangeListener(new ml1(this, (byte) 11));
            wka wkaVar72 = this.b0[i27];
            wkaVar72.addView(wkaVar72.r, g2i.c(-1.0f, -1));
            this.b0[i27].r.setOnTouchListener(new n42((byte) 21));
            this.b0[i27].r.e(true, false);
            this.b0[i27].r.d.setText(rf6.M0(2131747703, "NoResult"));
            this.b0[i27].r.f.setVisibility(8);
            this.b0[i27].r.e.setText(rf6.L0(2131745336));
            this.b0[i27].r.f.setVisibility(8);
            wka wkaVar82 = this.b0[i27];
            wkaVar82.r.addView(wkaVar82.n, g2i.d(-1, -1.0f, ws7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            wka wkaVar92 = this.b0[i27];
            wkaVar92.h.setEmptyView(wkaVar92.r);
            this.b0[i27].h.x1(0, true);
            wka wkaVar102 = this.b0[i27];
            wkaVar102.x = new vz6(wkaVar102.h, wkaVar102.s);
            i27++;
            j3 = j;
            wueVar2 = wueVar;
            i26 = i7;
            r132 = 1;
        }
        uja ujaVar = this.P;
        if (ujaVar != null) {
            addView(ujaVar, g2i.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        wl1 wl1Var = new wl1(context2);
        this.B0 = wl1Var;
        wl1Var.b0((int) (System.currentTimeMillis() / 1000), false, false);
        wl1Var.setAlpha(0.0f);
        wl1Var.setOverrideBackgroundColor(ave.hd);
        wl1Var.setTranslationY(-pm.M(48.0f));
        addView(wl1Var, g2i.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (wka wkaVar11 : this.b0) {
            ?? fastScroll = wkaVar11.h.getFastScroll();
            if (fastScroll != 0) {
                fastScroll.a(r8, this.f != null ? u3h.m(wueVar) : u3h.o(wueVar));
            }
        }
        if (I()) {
            r13 = 0;
        } else {
            hn0 m = this.f != null ? u3h.m(wueVar) : u3h.o(wueVar);
            ?? ml3Var = new ml3(context2);
            this.G0 = ml3Var;
            int M = pm.M(11.0f);
            int i28 = m2;
            ml3Var.setPadding(M, i28, pm.M(11.0f), i28);
            cn0 b3 = r8.b(ml3Var, m);
            b3.s(pm.M(24.0f));
            b3.r(pm.M(7.0f));
            ml3Var.setBlurredBackground(b3);
            FrameLayout frameLayout = new FrameLayout(context2);
            this.H0 = frameLayout;
            ml3Var.addView(frameLayout);
            ml3Var.j(frameLayout, true, false);
            ml3Var.setOnAnimatedHeightChangedListener(new xia(this, (byte) 0));
            ea1 ea1Var = new ea1(this, context2, eVar, this, wueVar, (byte) 1);
            this.I0 = ea1Var;
            frameLayout.addView(ea1Var);
            ml3Var.setCallFragmentContextView(ea1Var);
            addView(ml3Var, g2i.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            ea1Var.setDelegate(new yia(this));
            cn0 b4 = r8.b(this.z0, m);
            qp8.s(b4, pm.M(18.0f), 6.666f);
            this.z0.setPadding(0, pm.M(7.0f), 0, pm.M(7.0f));
            this.z0.setClipToPadding(false);
            this.z0.setBackground(null);
            this.z0.setBlurredBackground(b4);
            this.z0.setOpen(false);
            addView(this.z0, g2i.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context3 = getContext();
            e eVar4 = this.k1;
            ?? gs1Var3 = new gs1(this, context3, eVar4, eVar4.getCurrentAccount(), l0() ? 0L : this.c1, wueVar, (byte) 1);
            this.A0 = gs1Var3;
            gs1Var3.d(r8, m);
            gs1Var3.setShown(0.0f);
            addView(gs1Var3, g2i.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (this.f == null) {
                cn0 b5 = r8.b(this.s0, m);
                qp8.s(b5, pm.M(18.0f), 6.666f);
                this.s0.setBackground(b5);
                z2 = false;
                this.s0.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                addView(this.s0, g2i.e(-1, 50, 51));
            } else {
                z2 = false;
            }
            n();
            r13 = z2;
        }
        T1(r13);
        E1(r13);
        B(r13, r13);
        if (this.O0[r13] >= 0) {
            N0(r13);
        }
        uja ujaVar2 = this.P;
        if (ujaVar2 == null || i4 <= 0) {
            return;
        }
        ujaVar2.setInitialTabId(i4);
    }

    public static boolean A0(int i) {
        return (i & (-65536)) == 65536;
    }

    public static pj G(int i, long j, wue wueVar, Context context) {
        pj pjVar = new pj(context, wueVar);
        ImageView imageView = (ImageView) pjVar.d;
        TextView textView = (TextView) pjVar.c;
        if (i == 0) {
            if (nth.B(j)) {
                textView.setText(rf6.M0(2131747732, null));
                return pjVar;
            }
            textView.setText(rf6.M0(2131747734, null));
            return pjVar;
        }
        if (i == 1) {
            if (nth.B(j)) {
                textView.setText(rf6.M0(2131747693, null));
                return pjVar;
            }
            textView.setText(rf6.M0(2131747694, null));
            return pjVar;
        }
        if (i == 2) {
            if (nth.B(j)) {
                textView.setText(rf6.M0(2131747688, null));
                return pjVar;
            }
            textView.setText(rf6.M0(2131747689, null));
            return pjVar;
        }
        if (i == 3) {
            if (nth.B(j)) {
                textView.setText(rf6.M0(2131747690, null));
                return pjVar;
            }
            textView.setText(rf6.M0(2131747691, null));
            return pjVar;
        }
        if (i == 4) {
            if (nth.B(j)) {
                textView.setText(rf6.M0(2131747695, null));
                return pjVar;
            }
            textView.setText(rf6.M0(2131747696, null));
            return pjVar;
        }
        if (i == 5) {
            if (nth.B(j)) {
                textView.setText(rf6.M0(2131747692, null));
                return pjVar;
            }
            textView.setText(rf6.M0(2131747744, null));
            return pjVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(rf6.M0(2131747742, null));
            return pjVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return pjVar;
    }

    public static void L1(vja vjaVar, int i) {
        int i3;
        int i4;
        if (!s0(vjaVar) || i <= 0) {
            i3 = 0;
            i4 = 0;
        } else {
            wja wjaVar = vjaVar.s;
            o12 o12Var = vjaVar.N;
            int i5 = wjaVar.J;
            o12Var.b(i, f0(i5), i5, f0(i5));
            i3 = o12Var.d;
            i4 = o12Var.e;
        }
        if (vjaVar.h.getPaddingLeft() == i3 && vjaVar.h.getPaddingRight() == i4) {
            return;
        }
        yja yjaVar = vjaVar.h;
        yjaVar.setPadding(i3, yjaVar.getPaddingTop(), i4, vjaVar.h.getPaddingBottom());
    }

    public static int S(View view) {
        if (view instanceof wla) {
            return ((wla) view).getMessageId();
        }
        if (view instanceof qia) {
            return ((qia) view).getMessage().j1();
        }
        if (view instanceof mia) {
            return ((mia) view).getMessage().j1();
        }
        return 0;
    }

    public static lqc a0(int i, boolean z) {
        if (i != 8 && i != 14 && !z) {
            return null;
        }
        if (i == 0) {
            return lqc.e;
        }
        if (i == 1) {
            return lqc.a;
        }
        if (i == 2) {
            return lqc.n;
        }
        if (i == 3) {
            return lqc.d;
        }
        if (i == 4) {
            return lqc.f;
        }
        if (i == 5) {
            return lqc.b;
        }
        if (i == 8) {
            return lqc.h;
        }
        if (i != 14) {
            return null;
        }
        return lqc.c;
    }

    public static int b0(lqc lqcVar) {
        if (lqcVar == lqc.h) {
            return 8;
        }
        if (lqcVar == lqc.e) {
            return 0;
        }
        if (lqcVar == lqc.c) {
            return 14;
        }
        if (lqcVar == lqc.f) {
            return 4;
        }
        if (lqcVar == lqc.n) {
            return 2;
        }
        if (lqcVar == lqc.d) {
            return 3;
        }
        if (lqcVar == lqc.a) {
            return 1;
        }
        return lqcVar == lqc.b ? 5 : -1;
    }

    public static int f0(int i) {
        return pm.M(i >= 9 ? 1.0f : 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getPlaylistTopicId() {
        if (gd2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private rla getReorderingAlbumAdapter() {
        return A1(z1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public t8b getStoriesController() {
        return gg7.w1(this.k1.getCurrentAccount()).S1();
    }

    public static int l1(rb9 rb9Var) {
        int i = 0;
        if (rb9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = rb9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof wla) {
            rb9Var.getLayoutManager().getClass();
            i = ((dc9) childAt.getLayoutParams()).b.bottom;
        }
        return measuredHeight + i;
    }

    public static boolean n0(int i) {
        return i == 8 || i == 9 || A0(i);
    }

    public static void r1(int i, View view) {
        if (view == null || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.topMargin != i) {
            marginLayoutParams.topMargin = i;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static boolean s0(wka wkaVar) {
        yja yjaVar;
        return (wkaVar == null || (yjaVar = wkaVar.h) == null || !(yjaVar.getAdapter() instanceof pla)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        poa poaVar = this.f;
        if (poaVar != null) {
            poaVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(vka vkaVar) {
        if (!this.R1 || vkaVar == null) {
            return;
        }
        vkaVar.m3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vkaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i3 = -this.T1;
            if (i == i3 && marginLayoutParams.bottomMargin == (-this.U1)) {
                return;
            }
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = -this.U1;
            vkaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        soa soaVar = this.A1;
        if (soaVar != null) {
            soaVar.c(z, true);
            return;
        }
        TextView textView = this.h0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new hja(this, z, b)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSearchItemVisibility(int i) {
        t7 t7Var = this.e0;
        if (t7Var == null) {
            return;
        }
        if (this.f != null) {
            B(true, true);
        } else {
            t7Var.setVisibility(i);
        }
    }

    public static void t1(wka wkaVar, kla[] klaVarArr, boolean z) {
        s2a s2aVar;
        if (!z) {
            if (wkaVar.H == null || (s2aVar = wkaVar.I) == null) {
                return;
            }
            pm.r(s2aVar);
            wkaVar.I.run();
            wkaVar.I = null;
            wkaVar.H = null;
            return;
        }
        if (oia.r1 <= 0 || wkaVar.H != null || wkaVar.J || wkaVar.h.getFastScroll() == null || !wkaVar.h.getFastScroll().e0 || wkaVar.h.getFastScroll().getVisibility() != 0 || klaVarArr[0].c() < 50) {
            return;
        }
        int i = oia.r1;
        int i3 = i - 1;
        if (i != i3) {
            oia.r1 = i3;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", oia.r1).apply();
        }
        wkaVar.J = true;
        Context context = wkaVar.getContext();
        yi8 yi8Var = new yi8(context, (byte) 12);
        TextView textView = new TextView(context);
        of4.v(14.0f, 2131744931, 1, textView, null);
        textView.setMaxLines(3);
        int i4 = ave.ag;
        bwe.X(textView, i4, null);
        int M = pm.M(6.0f);
        int i5 = ave.bg;
        ShapeDrawable Z = ave.Z(M, ave.v0(null, i5, false));
        xve M2 = bwe.M(i5);
        yi8Var.setBackground(Z);
        bwe.j(yi8Var, Z, M2, null, null);
        yi8Var.addView(textView, g2i.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        uia uiaVar = new uia(context);
        uiaVar.a = new Random();
        Paint paint = new Paint(1);
        uiaVar.b = paint;
        Paint paint2 = new Paint(1);
        uiaVar.c = paint2;
        uiaVar.f = 1.0f;
        uiaVar.h = 0.0f;
        paint.setColor(en2.p(ave.v0(null, i4, false), 76));
        paint2.setColor(ave.v0(null, i4, false));
        Paint paint3 = new Paint();
        uiaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, pm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        uiaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        yi8Var.addView(uiaVar, g2i.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        wkaVar.H = yi8Var;
        wkaVar.addView(yi8Var, g2i.c(-2.0f, -2));
        wkaVar.H.setAlpha(0.0f);
        wkaVar.H.setScaleX(0.8f);
        wkaVar.H.setScaleY(0.8f);
        wkaVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        wkaVar.invalidate();
        s2a s2aVar2 = new s2a((Object) wkaVar, (Object) yi8Var, (byte) 15);
        wkaVar.I = s2aVar2;
        pm.i3(s2aVar2, 4000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(wka wkaVar, rb9 rb9Var, l86 l86Var) {
        int i;
        int i3;
        boolean[] zArr;
        rc9 N;
        yja yjaVar;
        l8b l8bVar;
        if (this.z1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (rb9Var.getFastScroll() == null || !rb9Var.getFastScroll().n || currentTimeMillis - wkaVar.a >= 300) {
                wkaVar.a = currentTimeMillis;
                if (this.M0 && this.L0 && wkaVar.y != 11) {
                    return;
                }
                int i4 = 7;
                if (wkaVar.y != 7) {
                    int K0 = l86Var.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(l86Var.M0() - K0) + 1;
                    int b = rb9Var.getAdapter() == null ? 0 : rb9Var.getAdapter().b();
                    int i5 = wkaVar.y;
                    int[] iArr = this.f1;
                    kla[] klaVarArr = this.i1;
                    if (i5 == 0 || i5 == 1 || i5 == 2 || i5 == 4) {
                        kla klaVar = klaVarArr[i5];
                        b = klaVar.a.size() + klaVar.m;
                        kla klaVar2 = klaVarArr[i5];
                        if (klaVar2.h && klaVar2.e.size() > 2 && wkaVar.y == 0 && klaVarArr[i5].a.size() != 0) {
                            float f = i5 == 0 ? iArr[0] : 1;
                            int measuredHeight = (int) ((rb9Var.getMeasuredHeight() / (rb9Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((ala) klaVarArr[i5].e.get(1)).b) {
                                measuredHeight = ((ala) klaVarArr[i5].e.get(1)).b;
                            }
                            if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < klaVarArr[i5].m && klaVarArr[0].m - i > measuredHeight)) {
                                lw8 lw8Var = new lw8((Object) this, i5, (Object) rb9Var, (byte) 9);
                                this.z1 = lw8Var;
                                pm.h3(lw8Var);
                                return;
                            }
                        }
                    }
                    int i6 = wkaVar.y;
                    if (i6 != 7) {
                        boolean n0 = n0(i6);
                        int i7 = wkaVar.y;
                        if (n0) {
                            rla C1 = C1(i7);
                            if (C1 == null || (l8bVar = C1.s) == null || K0 + abs <= l8bVar.i() - iArr[1]) {
                                return;
                            }
                            C1.Q();
                            return;
                        }
                        int i8 = 6;
                        if (i7 == 6) {
                            if (abs > 0) {
                                pka pkaVar = this.I;
                                boolean z = pkaVar.h;
                                ArrayList arrayList = pkaVar.d;
                                if (z || pkaVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                                    return;
                                }
                                pkaVar.E(((iqb) c50.g(1, arrayList)).id);
                                return;
                            }
                            return;
                        }
                        e eVar = this.k1;
                        if (i7 == 11) {
                            int i9 = 0;
                            int i10 = -1;
                            while (true) {
                                int childCount = wkaVar.h.getChildCount();
                                yjaVar = wkaVar.h;
                                if (i9 >= childCount) {
                                    break;
                                }
                                View childAt = yjaVar.getChildAt(i9);
                                wkaVar.h.getClass();
                                i10 = Math.max(RecyclerView.U(childAt), i10);
                                i9++;
                            }
                            vb9 adapter = yjaVar.getAdapter();
                            hla hlaVar = this.L;
                            int i11 = i10 + 1;
                            if (adapter != hlaVar) {
                                if (i11 >= eVar.getMessagesController().J1().i.size()) {
                                    eVar.getMessagesController().J1().g(false);
                                    return;
                                }
                                return;
                            } else {
                                if (i11 < hlaVar.h.size() + hlaVar.e.size() || hlaVar.s || hlaVar.r) {
                                    return;
                                }
                                hlaVar.r = true;
                                hlaVar.F();
                                return;
                            }
                        }
                        if (i7 == 10 || i7 == 12 || i7 == 13 || i7 == 14) {
                            return;
                        }
                        int i12 = i7 == 0 ? 3 : i7 == 5 ? 10 : 6;
                        int i13 = i7 == 15 ? 8 : i7;
                        if (abs + K0 > b - i12 || klaVarArr[i13].o) {
                            kla klaVar3 = klaVarArr[i13];
                            if (!klaVar3.g) {
                                if (i7 == 0) {
                                    byte b2 = klaVarArr[0].q;
                                    if (b2 != 1) {
                                        if (b2 != 2) {
                                            i3 = 0;
                                            zArr = klaVar3.i;
                                            if (zArr[0]) {
                                                klaVar3.g = true;
                                                eVar.getMediaDataController().R0(this.c1, 50, klaVarArr[i13].j[0], 0, i3, this.d, 1, eVar.getClassGuid(), klaVarArr[i13].p, null, null);
                                            } else if (this.V0 != 0 && !zArr[1]) {
                                                klaVar3.g = true;
                                                eVar.getMediaDataController().R0(this.V0, 50, klaVarArr[i13].j[1], 0, i3, this.d, 1, eVar.getClassGuid(), klaVarArr[i13].p, null, null);
                                            }
                                        }
                                        i3 = i4;
                                        zArr = klaVar3.i;
                                        if (zArr[0]) {
                                        }
                                    }
                                    i3 = i8;
                                    zArr = klaVar3.i;
                                    if (zArr[0]) {
                                    }
                                } else {
                                    i8 = 2;
                                    if (i7 == 1) {
                                        i3 = 1;
                                    } else {
                                        if (i7 != 2) {
                                            i4 = 4;
                                            if (i7 != 4) {
                                                i3 = i7 == 5 ? 5 : i7 == 15 ? 8 : 3;
                                            }
                                            i3 = i4;
                                        }
                                        i3 = i8;
                                    }
                                    zArr = klaVar3.i;
                                    if (zArr[0]) {
                                    }
                                }
                            }
                        }
                        int i14 = klaVarArr[i13].m;
                        if (i13 == 0) {
                            i14 = this.n.L(0);
                        }
                        if (K0 - i14 < i12 + 1) {
                            kla klaVar4 = klaVarArr[i13];
                            if (!klaVar4.g && !klaVar4.l && !klaVar4.o) {
                                O0(wkaVar.y);
                            }
                        }
                        wka wkaVar2 = this.b0[0];
                        if (wkaVar2.h == rb9Var) {
                            int i15 = wkaVar2.y;
                            if ((i15 != 0 && i15 != 5) || K0 == -1 || (N = rb9Var.N(K0)) == null) {
                                return;
                            }
                            int i16 = N.f;
                            if (i16 == 0 || i16 == 12) {
                                View view = N.a;
                                boolean z2 = view instanceof xla;
                                wl1 wl1Var = this.B0;
                                if (!z2) {
                                    if (view instanceof dx2) {
                                        wl1Var.b0(((dx2) view).getDate(), false, true);
                                    }
                                } else {
                                    xla xlaVar = (xla) view;
                                    z77 z77Var = xlaVar.e <= 0 ? null : xlaVar.b[0];
                                    if (z77Var != null) {
                                        wl1Var.b0(z77Var.k.date, false, true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final sla A1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        sla slaVar = (sla) hashMap.get(valueOf);
        if (slaVar != null) {
            return slaVar;
        }
        sla slaVar2 = new sla(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), slaVar2);
        this.c2.put(Integer.valueOf(slaVar2.a), Integer.valueOf(i));
        return slaVar2;
    }

    public final void B(boolean z, boolean z2) {
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.f2 && !v0();
            t7 t7Var = this.e0;
            if (t7Var != null) {
                ((woa) t7Var).Z(z4 && q() && (w0(closestTab) || (closestTab == 11 && l0())), z);
            }
            woa woaVar = this.h;
            if (woaVar != null) {
                if (z4 && q() && !o0() && i0(closestTab)) {
                    z3 = true;
                }
                woaVar.Z(z3, z2);
            }
        }
    }

    public final boolean B0() {
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || A0(getClosestTab())) && this.r1)) {
            return false;
        }
        sja sjaVar = this.O;
        if (sjaVar != null && sjaVar.h()) {
            return false;
        }
        uja ujaVar = this.P;
        return ((ujaVar != null && ujaVar.f) || t0() || this.Z0) ? false : true;
    }

    public final sla B1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (sla) this.b2.get(num);
    }

    public final void C() {
        float abs;
        float measuredWidth;
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[0];
        if (wkaVar == null || wkaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        uja ujaVar = this.P;
        if (ujaVar != null) {
            char c = (!n0(wkaVar.y) || wkaVarArr[0].y == 9) ? (char) 0 : (char) 1;
            if (c == (wkaVarArr[1].getVisibility() == 0 ? (!n0(wkaVarArr[1].y) || wkaVarArr[1].y == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = wkaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                ujaVar.setTranslationX(measuredWidth);
            } else {
                ujaVar.setTranslationX(wkaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(ujaVar.getTranslationX()) / ujaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < wkaVarArr.length; i++) {
                if (wkaVarArr[i].getVisibility() == 0) {
                    yja yjaVar = wkaVarArr[i].h;
                    View childAt = yjaVar.getChildCount() == 0 ? null : yjaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (wkaVarArr[i].getTranslationX() / wkaVarArr[i].getMeasuredWidth())) * (wkaVarArr[i].e() ? Math.max(-pm.M(48.0f), wkaVarArr[i].d() - yjaVar.getPaddingTop()) : (childAt == null ? -1 : RecyclerView.U(childAt)) == 0 ? childAt.getY() - yjaVar.getPaddingTop() : yjaVar.getChildCount() == 0 ? 0.0f : -pm.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / pm.O(48.0f)));
            float V1 = pm.V1(0.9f, 1.0f, l);
            ujaVar.setAlpha(l);
            ujaVar.setScaleX(V1);
            ujaVar.setScaleY(V1);
            ujaVar.setTranslationY(this.B1 + f2);
            f = abs;
        }
        ml3 ml3Var = this.G0;
        if (ml3Var != null) {
            ml3Var.setTranslationY(this.B1);
        }
        if (this.L1 != f) {
            this.L1 = f;
            invalidate();
        }
    }

    public final void C0(int i, int i3, int i4, boolean z) {
        w();
        kla[] klaVarArr = this.i1;
        klaVarArr[i].a.clear();
        klaVarArr[i].b[0].clear();
        klaVarArr[i].b[1].clear();
        kla klaVar = klaVarArr[i];
        klaVar.j[0] = i3;
        klaVar.i[0] = false;
        klaVar.l = false;
        klaVar.m = i4;
        klaVar.n = (klaVar.c() - i4) - 1;
        kla klaVar2 = klaVarArr[i];
        if (klaVar2.n < 0) {
            klaVar2.n = 0;
        }
        klaVar2.k = i3;
        klaVar2.o = true;
        klaVar2.g = false;
        klaVar2.p++;
        wka R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        w();
        int i5 = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i5 >= wkaVarArr.length) {
                return;
            }
            wka wkaVar = wkaVarArr[i5];
            if (wkaVar.y == i) {
                wkaVar.s.g1(Math.min(klaVarArr[i].c() - 1, klaVarArr[i].m), 0);
            }
            i5++;
        }
    }

    public final rla C1(int i) {
        sla B1;
        if (i == 8) {
            return this.S;
        }
        if (i == 9) {
            return this.T;
        }
        if (!A0(i) || (B1 = B1(i)) == null) {
            return null;
        }
        return B1.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D() {
        AnimatorSet animatorSet;
        if (!this.Z0) {
            return false;
        }
        boolean z = this.b1;
        wka[] wkaVarArr = this.b0;
        if (!z) {
            if (Math.abs(wkaVarArr[1].getTranslationX()) < 1.0f) {
                wkaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.a1 ? -1 : 1));
                wkaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.Y0;
                if (animatorSet != null) {
                }
                this.Z0 = false;
            }
            a1(getTabProgress());
            return this.Z0;
        }
        if (Math.abs(wkaVarArr[0].getTranslationX()) < 1.0f) {
            wkaVarArr[0].setTranslationX(0.0f);
            wkaVarArr[1].setTranslationX(wkaVarArr[0].getMeasuredWidth() * (this.a1 ? 1 : -1));
            animatorSet = this.Y0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Y0 = null;
            }
            this.Z0 = false;
        }
        a1(getTabProgress());
        return this.Z0;
    }

    public final /* synthetic */ void D0(String str) {
        getStoriesController().q(this.c1, str, new nja(this, (byte) 0));
    }

    public final int D1(vb9 vb9Var) {
        if (vb9Var == this.S) {
            return 8;
        }
        if (vb9Var == this.T) {
            return 9;
        }
        for (sla slaVar : this.b2.values()) {
            if (slaVar.c == vb9Var) {
                return slaVar.a;
            }
        }
        return -1;
    }

    public final boolean E(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.r1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.S0;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.T0 = 0;
        Q0(sparseArrayArr[0]);
        rja rjaVar = this.N;
        if (rjaVar != null) {
            rjaVar.h();
            rjaVar.j();
        }
        s1(false);
        P1(z);
        gla glaVar = this.K;
        if (glaVar != null) {
            glaVar.x.clear();
        }
        return true;
    }

    public final void E0(e0d e0dVar, m8b m8bVar) {
        getStoriesController().b(m8bVar.a, this.c1, e0dVar);
        pm.i3(new s2a((Object) this, (Object) m8bVar, (byte) 17), 100L);
    }

    public final void E1(boolean z) {
        wka[] wkaVarArr;
        wka[] wkaVarArr2;
        t7 t7Var;
        jc9 jc9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        jc9 jc9Var2;
        int i;
        int i3;
        int i4;
        boolean z5;
        jc9 jc9Var3;
        int i5;
        int i6;
        boolean z6;
        jc9 jc9Var4;
        w();
        sja sjaVar = this.O;
        if (sjaVar != null) {
            sjaVar.j();
        }
        int i7 = 0;
        while (true) {
            wkaVarArr = this.b0;
            if (i7 >= wkaVarArr.length) {
                break;
            }
            wkaVarArr[i7].h.I0();
            i7++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wkaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = pm.M(P0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        vb9 adapter = wkaVarArr[z ? 1 : 0].h.getAdapter();
        vb9 vb9Var = this.S;
        cy5 cy5Var = this.R;
        if (adapter == vb9Var) {
            cy5Var.h(null);
        }
        boolean z7 = this.M0;
        poa poaVar = this.f;
        qka qkaVar = this.s1;
        a aVar = this.e;
        ela elaVar = this.y;
        t7 t7Var2 = this.e0;
        int i8 = 100;
        if (z7 && this.L0) {
            wka wkaVar = wkaVarArr[z ? 1 : 0];
            if (wkaVar.f == null) {
                wkaVar.f = new jc9();
            }
            wka wkaVar2 = wkaVarArr[z ? 1 : 0];
            jc9 jc9Var5 = wkaVar2.f;
            hla hlaVar = this.L;
            uka ukaVar = this.a0;
            xka xkaVar = this.V;
            xka xkaVar2 = this.W;
            xka xkaVar3 = this.U;
            if (z) {
                int i9 = wkaVar2.y;
                if (i9 != 0) {
                    jc9Var4 = jc9Var5;
                    if (i9 != 2 && i9 != 5 && i9 != 6 && (i9 != 7 || qkaVar.h0())) {
                        String obj = t7Var2 != null ? t7Var2.getSearchField().getText().toString() : "";
                        int i10 = wkaVarArr[z ? 1 : 0].y;
                        if (i10 == 1) {
                            if (xkaVar3 != null) {
                                xkaVar3.G(obj, false);
                                if (adapter != xkaVar3) {
                                    k1(adapter);
                                    wkaVarArr[z ? 1 : 0].h.setAdapter(xkaVar3);
                                }
                            }
                        } else if (i10 == 3) {
                            if (xkaVar2 != null) {
                                xkaVar2.G(obj, false);
                                if (adapter != xkaVar2) {
                                    k1(adapter);
                                    wkaVarArr[z ? 1 : 0].h.setAdapter(xkaVar2);
                                }
                            }
                        } else if (i10 == 4) {
                            if (xkaVar != null) {
                                xkaVar.G(obj, false);
                                if (adapter != xkaVar) {
                                    k1(adapter);
                                    wkaVarArr[z ? 1 : 0].h.setAdapter(xkaVar);
                                }
                            }
                        } else if (i10 == 7) {
                            if (ukaVar != null) {
                                ukaVar.F(obj, false);
                                if (adapter != ukaVar) {
                                    k1(adapter);
                                    wkaVarArr[z ? 1 : 0].h.setAdapter(ukaVar);
                                }
                            }
                        } else if (i10 == 11) {
                            if (hlaVar != null) {
                                hlaVar.E(this.N0, obj);
                                if (adapter != hlaVar) {
                                    k1(adapter);
                                    wkaVarArr[z ? 1 : 0].h.setAdapter(hlaVar);
                                }
                            }
                        } else if (i10 == 15 && elaVar != null && adapter != elaVar) {
                            k1(adapter);
                            yja yjaVar = wkaVarArr[z ? 1 : 0].h;
                            elaVar.r = yjaVar;
                            yjaVar.setAdapter(elaVar);
                        }
                    }
                }
                this.M0 = false;
                gs1 gs1Var = this.A0;
                if (gs1Var != null) {
                    gs1Var.g(false);
                }
                this.L0 = false;
                E1(true);
                return;
            }
            jc9Var4 = jc9Var5;
            if (wkaVar2.h != null) {
                int i11 = wkaVar2.y;
                if (i11 == 1) {
                    if (adapter != xkaVar3) {
                        k1(adapter);
                        wkaVarArr[z ? 1 : 0].h.setAdapter(xkaVar3);
                    }
                    xkaVar3.f();
                } else if (i11 == 3) {
                    if (adapter != xkaVar2) {
                        k1(adapter);
                        wkaVarArr[z ? 1 : 0].h.setAdapter(xkaVar2);
                    }
                    xkaVar2.f();
                } else if (i11 == 4) {
                    if (adapter != xkaVar) {
                        k1(adapter);
                        wkaVarArr[z ? 1 : 0].h.setAdapter(xkaVar);
                    }
                    xkaVar.f();
                } else if (i11 == 7) {
                    if (adapter != ukaVar) {
                        k1(adapter);
                        wkaVarArr[z ? 1 : 0].h.setAdapter(ukaVar);
                    }
                    ukaVar.f();
                } else if (i11 == 11) {
                    if (adapter != hlaVar) {
                        k1(adapter);
                        wkaVarArr[z ? 1 : 0].h.setAdapter(hlaVar);
                    }
                    hlaVar.f();
                }
            }
            wkaVarArr2 = wkaVarArr;
            t7Var = t7Var2;
            jc9Var3 = jc9Var4;
            i = 4;
            z4 = false;
            z5 = false;
            i4 = 8;
        } else {
            wka wkaVar3 = wkaVarArr[z ? 1 : 0];
            if (wkaVar3.e == null) {
                wkaVar3.e = new jc9();
            }
            wka wkaVar4 = wkaVarArr[z ? 1 : 0];
            jc9 jc9Var6 = wkaVar4.e;
            wkaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i12 = wkaVarArr[z ? 1 : 0].y;
            if (i12 == 8 || A0(i12)) {
                layoutParams.topMargin = pm.M(P0());
            }
            yja yjaVar2 = wkaVarArr[z ? 1 : 0].h;
            int paddingLeft = yjaVar2.getPaddingLeft();
            wka wkaVar5 = wkaVarArr[z ? 1 : 0];
            wkaVarArr2 = wkaVarArr;
            yja yjaVar3 = wkaVar5.h;
            int V = V(wkaVar5.y);
            yjaVar3.k3 = V;
            int paddingRight = wkaVarArr2[z ? 1 : 0].h.getPaddingRight();
            yja yjaVar4 = wkaVarArr2[z ? 1 : 0].h;
            int U = U(z0());
            yjaVar4.l3 = U;
            yjaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i13 = wkaVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            vb9 vb9Var2 = this.s;
            pka pkaVar = this.I;
            gla glaVar = this.K;
            View view = this.N;
            kka kkaVar = this.M;
            t7Var = t7Var2;
            kla[] klaVarArr = this.i1;
            if (i13 == 0) {
                vb9 vb9Var3 = this.n;
                if (adapter != vb9Var3) {
                    k1(adapter);
                    wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var3);
                }
                int i14 = -pm.M(1.0f);
                layoutParams.rightMargin = i14;
                layoutParams.leftMargin = i14;
                kla klaVar = klaVarArr[0];
                boolean z8 = klaVar.h && !klaVar.e.isEmpty();
                i8 = iArr[0];
                wkaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                jc9Var = klaVarArr[0].t;
                z4 = z8;
                z2 = false;
            } else {
                if (i13 == 1) {
                    kla klaVar2 = klaVarArr[1];
                    z3 = klaVar2.h && !klaVar2.e.isEmpty();
                    if (adapter != vb9Var2) {
                        k1(adapter);
                        wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var2);
                    }
                } else if (i13 == 2) {
                    kla klaVar3 = klaVarArr[2];
                    z3 = klaVar3.h && !klaVar3.e.isEmpty();
                    vb9 vb9Var4 = this.w;
                    if (adapter != vb9Var4) {
                        k1(adapter);
                        wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var4);
                    }
                } else {
                    if (i13 == 3) {
                        vb9 vb9Var5 = this.r;
                        if (adapter != vb9Var5) {
                            k1(adapter);
                            wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var5);
                        }
                    } else if (i13 == 4) {
                        kla klaVar4 = klaVarArr[4];
                        z3 = klaVar4.h && !klaVar4.e.isEmpty();
                        vb9 vb9Var6 = this.x;
                        if (adapter != vb9Var6) {
                            k1(adapter);
                            wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var6);
                        }
                    } else {
                        if (i13 == 5) {
                            vb9 vb9Var7 = this.H;
                            if (adapter != vb9Var7) {
                                k1(adapter);
                                wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var7);
                            }
                        } else if (i13 == 15) {
                            if (adapter != elaVar) {
                                k1(adapter);
                                yja yjaVar5 = wkaVarArr2[z ? 1 : 0].h;
                                elaVar.r = yjaVar5;
                                yjaVar5.setAdapter(elaVar);
                            }
                        } else if (i13 == 6) {
                            if (adapter != pkaVar) {
                                k1(adapter);
                                wkaVarArr2[z ? 1 : 0].h.setAdapter(pkaVar);
                            }
                        } else if (i13 == 7) {
                            vb9 vb9Var8 = this.Q;
                            if (adapter != vb9Var8) {
                                k1(adapter);
                                wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var8);
                            }
                        } else if (n0(i13)) {
                            vb9 C1 = C1(wkaVarArr2[z ? 1 : 0].y);
                            if (adapter != C1) {
                                k1(adapter);
                                wkaVarArr2[z ? 1 : 0].h.setAdapter(C1);
                                wkaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            wka wkaVar6 = wkaVarArr2[z ? 1 : 0];
                            if (wkaVar6.y != 9) {
                                cy5Var.h(wkaVar6.h);
                            }
                            i8 = iArr[1];
                        } else {
                            int i15 = wkaVarArr2[z ? 1 : 0].y;
                            if (i15 == 10) {
                                vb9 vb9Var9 = this.J;
                                if (adapter != vb9Var9) {
                                    k1(adapter);
                                    wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var9);
                                }
                            } else if (i15 == 11) {
                                if (adapter != glaVar) {
                                    k1(adapter);
                                    wkaVarArr2[z ? 1 : 0].h.setAdapter(glaVar);
                                    cy5 cy5Var2 = glaVar.w;
                                    yja yjaVar6 = wkaVarArr2[z ? 1 : 0].h;
                                    glaVar.s = yjaVar6;
                                    cy5Var2.h(yjaVar6);
                                }
                                jc9Var = glaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i15 == 12) {
                                if (adapter != null) {
                                    k1(adapter);
                                    wkaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (kkaVar.getParent() != wkaVarArr2[z ? 1 : 0]) {
                                    pm.F2(kkaVar);
                                    wkaVarArr2[z ? 1 : 0].addView(kkaVar, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    r1(pm.M(56.0f) + this.S1, kkaVar);
                                }
                            } else if (i15 == 13) {
                                if (adapter != null) {
                                    k1(adapter);
                                    wkaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != wkaVarArr2[z ? 1 : 0]) {
                                    pm.F2(view);
                                    wkaVarArr2[z ? 1 : 0].addView(view);
                                    r1(this.S1, view);
                                }
                            } else if (i15 == 14) {
                                if (adapter != null) {
                                    k1(adapter);
                                    wkaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (sjaVar != null && sjaVar.getParent() != wkaVarArr2[z ? 1 : 0]) {
                                    pm.F2(sjaVar);
                                    wkaVarArr2[z ? 1 : 0].addView(sjaVar);
                                    wkaVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        jc9Var = jc9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    jc9Var = jc9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                jc9Var = jc9Var6;
                z2 = true;
            }
            O1(wkaVarArr2[z ? 1 : 0]);
            if (z2) {
                wkaVarArr2[z ? 1 : 0].h.setSections(false);
                jc9Var2 = jc9Var;
            } else {
                yja yjaVar7 = wkaVarArr2[z ? 1 : 0].h;
                yjaVar7.getClass();
                jc9Var2 = jc9Var;
                bwe.l(yjaVar7, 20, ave.c6, yjaVar7.r2);
                yjaVar7.X2 = false;
                yjaVar7.L2 = null;
                yjaVar7.M2 = null;
                yjaVar7.P2 = 0.0f;
                yjaVar7.Q2 = null;
                yjaVar7.R2 = null;
                yjaVar7.N2 = null;
                db9 db9Var = yjaVar7.K2;
                if (db9Var != null) {
                    yjaVar7.v0(db9Var);
                    yjaVar7.K2 = null;
                }
                pl0 pl0Var = yjaVar7.V2;
                if (pl0Var != null) {
                    yjaVar7.v0(pl0Var);
                    yjaVar7.V2 = null;
                }
            }
            N1(wkaVarArr2[z ? 1 : 0]);
            wka wkaVar7 = wkaVarArr2[z ? 1 : 0];
            int i16 = wkaVar7.y;
            yja yjaVar8 = wkaVar7.h;
            if (i16 == 11) {
                yjaVar8.setItemAnimator(wkaVar7.d);
            } else {
                yjaVar8.setItemAnimator(null);
                if (glaVar != null && wkaVarArr2[z ? 1 : 0].h == glaVar.s) {
                    cy5 cy5Var3 = glaVar.w;
                    glaVar.s = null;
                    cy5Var3.h(null);
                }
            }
            if (kkaVar != null && wkaVarArr2[z ? 1 : 0].y != 12 && kkaVar.getParent() == wkaVarArr2[z ? 1 : 0]) {
                kkaVar.a.onRemoveFromParent();
                wkaVarArr2[z ? 1 : 0].removeView(kkaVar);
            }
            if (view != null && wkaVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                wka wkaVar8 = wkaVarArr2[z ? 1 : 0];
                if (parent == wkaVar8) {
                    wkaVar8.removeView(view);
                }
            }
            if (sjaVar != null && wkaVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = sjaVar.getParent();
                wka wkaVar9 = wkaVarArr2[z ? 1 : 0];
                if (parent2 == wkaVar9) {
                    wkaVar9.removeView(sjaVar);
                }
            }
            int i17 = wkaVarArr2[z ? 1 : 0].y;
            if (i17 == 0 || i17 == 11 || n0(i17) || (i5 = wkaVarArr2[z ? 1 : 0].y) == 2 || i5 == 5 || i5 == 6 || ((i5 == 7 && !qkaVar.h0()) || (i6 = wkaVarArr2[z ? 1 : 0].y) == 10 || i6 == 13 || i6 == 14)) {
                i = 4;
                if (z) {
                    this.o0 = (byte) 2;
                } else {
                    this.o0 = (byte) 0;
                    if (t7Var != null) {
                        setSearchItemVisibility((z0() || this.M0) ? 8 : 4);
                    }
                }
            } else if (z) {
                if (t7Var != null && t7Var.getVisibility() == 4) {
                    if (!(poaVar != null ? poaVar.Q : aVar.r0)) {
                        if (q()) {
                            this.o0 = (byte) 1;
                            setSearchItemVisibility(0);
                        } else {
                            setSearchItemVisibility(z0() ? 8 : 4);
                        }
                        float f = z ? 1.0f : 0.0f;
                        this.f0 = X(f);
                        Q1(1.0f - f);
                        i = 4;
                        z6 = false;
                        M1(z6);
                    }
                }
                z6 = false;
                this.o0 = (byte) 0;
                this.f0 = 1.0f;
                i = 4;
                M1(z6);
            } else {
                z6 = false;
                if (t7Var != null) {
                    i = 4;
                    if (t7Var.getVisibility() == 4) {
                        if (q()) {
                            this.o0 = (byte) 0;
                            this.f0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            setSearchItemVisibility(z0() ? 8 : 4);
                            this.f0 = 0.0f;
                        }
                    }
                    M1(z6);
                }
                i = 4;
                M1(z6);
            }
            int i18 = wkaVarArr2[z ? 1 : 0].y;
            if (i18 == 6) {
                if (!pkaVar.e && !pkaVar.h && pkaVar.d.isEmpty()) {
                    pkaVar.E(0L);
                }
            } else if (i18 != 7) {
                if (n0(i18)) {
                    rla C12 = C1(wkaVarArr2[z ? 1 : 0].y);
                    if (C12 != null) {
                        l8b l8bVar = C12.s;
                        C12.Q();
                        wkaVarArr2[z ? 1 : 0].r.e(l8bVar != null && (l8bVar.k() || (g0() && l8bVar.g() > 0)), z);
                        z4 = (l8bVar == null || l8bVar.g() <= 0 || x0()) ? false : true;
                    }
                } else {
                    int i19 = wkaVarArr2[z ? 1 : 0].y;
                    if (i19 != 10 && i19 != 11 && i19 != 12 && i19 != 13 && i19 != 14) {
                        if (i19 == 15) {
                            i19 = 8;
                        }
                        kla klaVar5 = klaVarArr[i19];
                        if (!klaVar5.g && !klaVar5.i[0] && klaVar5.a.isEmpty()) {
                            klaVarArr[i19].g = true;
                            vb9Var2.f();
                            if (i19 == 0) {
                                byte b = klaVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar.getClassGuid(), klaVarArr[i3].p, null, null);
                            }
                            i3 = i19;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar2.getClassGuid(), klaVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i20 = wkaVarArr2[z ? 1 : 0].y;
            if (i20 == 8 || A0(i20)) {
                wka wkaVar10 = wkaVarArr2[z ? 1 : 0];
                l32 l32Var = wkaVar10.r;
                boolean A0 = A0(wkaVar10.y);
                int z1 = z1(wkaVarArr2[z ? 1 : 0].y);
                wf0 wf0Var = l32Var.b;
                k61 k61Var = l32Var.f;
                wf0Var.setVisibility((A0 || y0() || p0()) ? 8 : 0);
                if (A0) {
                    k61Var.setVisibility(0);
                    k61Var.h(rf6.M0(2131744223, null), false);
                    i4 = 8;
                } else if (y0()) {
                    i4 = 8;
                    k61Var.setVisibility(8);
                } else {
                    i4 = 8;
                    l32Var.setStickerType(11);
                    k61Var.setVisibility(!x0() ? 0 : 8);
                    k61Var.h(g(), false);
                }
                ysa ysaVar = l32Var.d;
                if (A0) {
                    ysaVar.setText(rf6.M0(2131744201, null));
                    l32Var.e.setText(rf6.M0(2131744202, null));
                } else {
                    ysaVar.setText(rf6.M0(!x0() ? z0() ? 2131747712 : 2131747683 : 2131747740, null));
                    l32Var.e.setText(z0() ? rf6.M0(2131747684, null) : "");
                }
                k61Var.setOnClickListener(new oy8(this, A0, z1, (byte) 1));
            } else {
                wka wkaVar11 = wkaVarArr2[z ? 1 : 0];
                if (wkaVar11.y == 9) {
                    if (y0()) {
                        wkaVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        wkaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        wkaVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        wkaVarArr2[z ? 1 : 0].r.setStickerType(11);
                        wkaVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        wkaVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    wkaVarArr2[z ? 1 : 0].r.d.setText(rf6.M0(2131747782, null));
                    wkaVarArr2[z ? 1 : 0].r.e.setText(z0() ? rf6.M0(2131747783, null) : "");
                    wkaVarArr2[z ? 1 : 0].r.f.setOnClickListener(new wia(this, (byte) 2));
                    i4 = 8;
                } else {
                    wkaVar11.r.b.setVisibility(0);
                    wkaVarArr2[z ? 1 : 0].r.setStickerType(1);
                    wkaVarArr2[z ? 1 : 0].r.d.setText(rf6.M0(2131747703, null));
                    wkaVarArr2[z ? 1 : 0].r.e.setText(rf6.M0(2131745336, null));
                    i4 = 8;
                    wkaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            }
            z5 = false;
            wkaVarArr2[z ? 1 : 0].h.setVisibility(0);
            jc9Var3 = jc9Var2;
        }
        int i21 = i8;
        wka wkaVar12 = wkaVarArr2[z ? 1 : 0];
        wkaVar12.b = z4;
        I1(wkaVar12, z5);
        wkaVarArr2[z ? 1 : 0].s.x1(i21);
        wkaVarArr2[z ? 1 : 0].h.e0();
        if (jc9Var3 != null) {
            wkaVarArr2[z ? 1 : 0].h.setRecycledViewPool(jc9Var3);
        }
        if (this.o0 == 2) {
            if (poaVar != null ? poaVar.Q : aVar.r0) {
                this.q0 = true;
                if (poaVar != null) {
                    poaVar.y(true);
                } else {
                    aVar.t(true);
                }
                this.o0 = (byte) 0;
                this.f0 = 0.0f;
                if (t7Var != null) {
                    setSearchItemVisibility(z0() ? i4 : i);
                }
                M1(false);
            }
        }
    }

    public final t7 F(Context context, int i, int i3, String str) {
        t7 t7Var;
        poa poaVar = this.f;
        if (poaVar != null) {
            t7Var = poaVar.B().a(i, i3);
        } else {
            int i4 = ave.t8;
            int e0 = e0(i4);
            int i5 = ave.s8;
            t7 t7Var2 = new t7(context, null, e0, e0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(t7Var2, new LinearLayout.LayoutParams(pm.M(54.0f), -1));
            this.E0.add(t7Var2);
            d79 iconView = t7Var2.getIconView();
            wue wueVar = this.u1;
            if (iconView != null) {
                bwe.s(t7Var2.getIconView(), i5, wueVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                xve M = bwe.M(i4);
                t7Var2.setBackground(background);
                bwe.j(t7Var2, background, null, M, wueVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final /* synthetic */ void F0(e0d e0dVar, String str) {
        getStoriesController().q(this.c1, str, new li9(this, e0dVar, (byte) 10));
    }

    public final void F1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.x1) {
            return;
        }
        if (c8Var2.getCheckView().a.q || !c8Var.getCheckView().a.q) {
            c8Var.setChecked(!c8Var.getCheckView().a.q);
            runnable.run();
        } else {
            float f = -this.h1;
            this.h1 = f;
            pm.F3(f, c8Var, null);
        }
    }

    public final void G0(HashSet hashSet, e0d e0dVar, wx5 wx5Var, m8b m8bVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(m8bVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(m8bVar.a, j, e0dVar);
            a0 = rf6.a0(null, null, 2131744149, m8bVar.b);
        } else {
            t8b storiesController = getStoriesController();
            int i = m8bVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(e0dVar);
            storiesController.e0(i, j, arrayList);
            a0 = rf6.a0(null, null, 2131743908, m8bVar.b);
        }
        j41.b0(this.k1).Q(R.raw.contact_check, 36, pm.X2(a0)).j();
        wx5Var.v();
    }

    public final void G1() {
        if (this.f == null) {
            try {
                int e0 = e0(ave.s8);
                int e02 = e0(ave.t8);
                if (e0 == this.g2 && e02 == this.h2) {
                    return;
                }
                this.g2 = e0;
                this.h2 = e02;
                t7[] t7VarArr = {this.l0, this.k0, this.m0, this.n0, this.c0};
                for (int i = 0; i < 5; i++) {
                    t7 t7Var = t7VarArr[i];
                    if (t7Var != null) {
                        t7Var.setIconColor(e0);
                        if (t7Var.getBackground() != null) {
                            ave.G1(t7Var.getBackground(), e02, true);
                        }
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final eka H(Context context) {
        eka ekaVar = new eka(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            ekaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        ekaVar.f0 = (short) 320;
        int i3 = ave.oi;
        int i4 = ave.ni;
        ekaVar.P = i3;
        ekaVar.Q = i4;
        ekaVar.updateColors();
        ekaVar.setUseMinimalWidth(true);
        ekaVar.setDelegate(new fx6((Object) this, (byte) 29));
        return ekaVar;
    }

    public final /* synthetic */ void H0(int i, e0d e0dVar) {
        getStoriesController().b(i, this.c1, e0dVar);
    }

    public final void H1() {
        yja yjaVar;
        int i = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i >= wkaVarArr.length) {
                pla plaVar = this.n;
                if (plaVar != null) {
                    plaVar.f();
                }
                ila ilaVar = this.s;
                if (ilaVar != null) {
                    ilaVar.f();
                }
                ila ilaVar2 = this.w;
                if (ilaVar2 != null) {
                    ilaVar2.f();
                }
                jla jlaVar = this.r;
                if (jlaVar != null) {
                    jlaVar.X(false);
                }
                ila ilaVar3 = this.x;
                if (ilaVar3 != null) {
                    ilaVar3.f();
                }
                ela elaVar = this.y;
                if (elaVar != null) {
                    elaVar.f();
                }
                rka rkaVar = this.H;
                if (rkaVar != null) {
                    rkaVar.f();
                }
                lka lkaVar = this.S;
                if (lkaVar != null) {
                    lkaVar.f();
                }
                Iterator it = this.b2.values().iterator();
                while (it.hasNext()) {
                    ((sla) it.next()).c.f();
                }
                return;
            }
            wka wkaVar = wkaVarArr[i];
            if (wkaVar != null && (yjaVar = wkaVar.h) != null && yjaVar.g0()) {
                post(new xia(this, (byte) 13));
                return;
            }
            i++;
        }
    }

    public boolean I() {
        return this instanceof ei5;
    }

    public final void I0(int i, e0d e0dVar, String str) {
        lw8 lw8Var = new lw8((Object) this, i, (Object) e0dVar, (byte) 10);
        t8b storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(e0dVar);
        storiesController.e0(i, this.c1, arrayList);
        j41.b0(this.k1).K(R.raw.chats_archived, pm.X2(rf6.G(1, "StoryRemovedFromAlbumTitle", str)), rf6.M0(2131743298, null), lw8Var).j();
    }

    public final void I1(wka wkaVar, boolean z) {
        boolean z2 = wkaVar.b && this.a && !wkaVar.e();
        ya9 fastScroll = wkaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = wkaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            wkaVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<ya9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new ij4(fastScroll));
                wkaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<ya9, Float>) property, fastScroll.getAlpha(), 1.0f);
            wkaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final void J() {
        sja sjaVar = this.O;
        if (sjaVar != null && sjaVar.h()) {
            cz8 currentPage = sjaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            sjaVar.m(false, false);
        }
        uja ujaVar = this.P;
        if (ujaVar == null || !ujaVar.f) {
            return;
        }
        x1(false);
    }

    public final /* synthetic */ void J0(e0d e0dVar) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(e0dVar)), false, null);
        j41.b0(this.k1).G(R.raw.chats_archived, 5000, rf6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void J1() {
        t7 t7Var = this.k0;
        if (t7Var != null) {
            boolean z = this.k1.getMessagesController().I2(this.c1) || h0();
            t7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (t7Var.getBackground() != null) {
                    t7Var.setBackground(null);
                }
            } else if (t7Var.getBackground() == null) {
                int i = ave.t8;
                rq9 d0 = ave.d0(e0(i), 5, -1);
                xve M = bwe.M(i);
                t7Var.setBackground(d0);
                bwe.j(t7Var, d0, null, M, this.u1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        wka[] wkaVarArr = this.b0;
        motionEvent.offsetLocation(x - wkaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - wkaVarArr[0].getY()) - wkaVarArr[0].h.getFastScroll().getY());
        return wkaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final /* synthetic */ void K0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void K1() {
        sja sjaVar = this.O;
        if (sjaVar != null) {
            int M = pm.M(48.0f) + this.S1;
            ml3 ml3Var = this.G0;
            sjaVar.setPaddingTop(M + (ml3Var != null ? (int) ml3Var.c(pm.M(7.0f)) : 0));
        }
    }

    public final boolean L(int i) {
        kla[] klaVarArr = this.j1.n;
        if (klaVarArr == null) {
            return false;
        }
        kla[] klaVarArr2 = this.i1;
        if (i == 0) {
            kla klaVar = klaVarArr2[i];
            if (!klaVar.h) {
                int[] iArr = klaVar.f;
                int[] iArr2 = klaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = klaVarArr2[i].f;
            int[] iArr4 = klaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        klaVarArr2[i].a.addAll(klaVarArr[i].a);
        klaVarArr2[i].c.addAll(klaVarArr[i].c);
        for (Map.Entry entry : klaVarArr[i].d.entrySet()) {
            klaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            klaVarArr2[i].b[i3] = klaVarArr[i].b[i3].clone();
            kla klaVar2 = klaVarArr2[i];
            int[] iArr5 = klaVar2.j;
            kla klaVar3 = klaVarArr[i];
            iArr5[i3] = klaVar3.j[i3];
            klaVar2.i[i3] = klaVar3.i[i3];
        }
        klaVarArr2[i].e.addAll(klaVarArr[i].e);
        return !klaVarArr[i].a.isEmpty();
    }

    public final void L0(int i, long j) {
        h8b A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        m8b m8bVar = (m8b) A.h.remove(c);
        ame ameVar = new ame();
        ameVar.peer = gg7.w1(i3).n1(A.b);
        ameVar.album_id = m8bVar.a;
        ConnectionsManager.getInstance(i3).sendRequest(ameVar, null);
        A.g(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final boolean M(int i, zka zkaVar) {
        final ?? r15;
        zka zkaVar2;
        zka zkaVar3;
        l8b l8bVar;
        iqb O0;
        jqb jqbVar;
        rja rjaVar;
        rja rjaVar2;
        ?? r11;
        byte b;
        String str;
        c8 c8Var;
        boolean z;
        zka zkaVar4;
        c8 c8Var2;
        c8 c8Var3;
        sla B1;
        boolean n0 = n0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        gg7 w1 = gg7.w1(currentAccount);
        long j = this.c1;
        s8d b2 = w1.b2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b3 = 3;
        byte b4 = 2;
        final byte b5 = 0;
        if (A0(i) && h && (B1 = B1(i)) != null) {
            int i3 = B1.b;
            zkaVar.p0(R.drawable.menu_add_stories, new bja(this, i3, b5), rf6.M0(2131744216, null), false, true);
            h(zkaVar, eVar, this.c1, i3);
            zkaVar.p0(R.drawable.tabs_reorder, new bja(this, i3, b4), rf6.M0(2131744208, null), false, true);
            zkaVar.p0(R.drawable.msg_delete, new bja(this, i3, b3), rf6.M0(2131744214, null), true, true);
            zkaVar.t();
            i(zkaVar);
            return true;
        }
        byte b6 = 11;
        byte b7 = 8;
        if (i == 14) {
            sja sjaVar = this.O;
            if (sjaVar != null) {
                cz8 currentPage = sjaVar.getCurrentPage();
                c0b c0bVar = currentPage == null ? null : currentPage.e;
                if (c0bVar != null) {
                    long j3 = sjaVar.c;
                    int i4 = sjaVar.b;
                    boolean w = j3 == zhf.h(i4).e() ? true : j3 >= 0 ? false : gd2.w(5, gg7.w1(i4).O0(Long.valueOf(-j3)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (c0bVar.c) {
                        str = 0;
                        c8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        c8Var = zkaVar.p0(R.drawable.menu_sort_value, new s2a((Object) c0bVar, (Object) runnableArr, (byte) 16), rf6.M0(2131750075, null), false, false);
                        z = true;
                    }
                    if (sjaVar.b()) {
                        zkaVar.p0(R.drawable.menu_folder_add, new xia(this, b6), rf6.M0(2131749976, str), false, true);
                        z = true;
                    }
                    if (sjaVar.e.h()) {
                        if (!c0bVar.i().isEmpty() || currentPage.d) {
                            zkaVar.p0(R.drawable.tabs_reorder, new xia(this, (byte) 12), rf6.M0(2131749910, str), false, true);
                            zkaVar4 = zkaVar;
                        } else {
                            zkaVar4 = zkaVar;
                        }
                        z = true;
                    } else {
                        zkaVar4 = zkaVar;
                    }
                    if (z) {
                        zkaVar4.t();
                    }
                    c8 A = zkaVar4.A(rf6.M0(2131750073, str));
                    c8 A2 = zkaVar4.A(rf6.M0(2131750077, str));
                    c8 A3 = zkaVar4.A(rf6.M0(2131750072, str));
                    c8 A4 = zkaVar4.A(rf6.M0(2131750074, str));
                    if (w) {
                        zkaVar4.t();
                        c8 A5 = zkaVar4.A(rf6.M0(2131750079, str));
                        c8Var3 = zkaVar4.A(rf6.M0(2131750078, str));
                        c8Var2 = A5;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    c0b c0bVar2 = c0bVar;
                    b6a b6aVar = new b6a(c8Var, c0bVar2, A, A2, A3, A4, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = b6aVar;
                    b6aVar.run();
                    fz8.l(A, c0bVar2, runnableArr[0], 1);
                    fz8.l(A2, c0bVar2, runnableArr[0], 2);
                    fz8.l(A3, c0bVar2, runnableArr[0], 4);
                    fz8.l(A4, c0bVar2, runnableArr[0], 8);
                    if (w) {
                        fz8.l(c8Var4, c0bVar2, runnableArr[0], 256);
                        fz8.l(c8Var5, c0bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || b2 == null || !b2.bot || !b2.bot_has_main_app || !b2.bot_can_edit || (rjaVar = this.N) == null) {
            if (i == 11) {
                zkaVar.p0(R.drawable.msg_discussion, new xia(this, b7), rf6.M0(2131745393, null), false, true);
                zkaVar.t();
                zkaVar.p0(R.drawable.msg_home, new xia(this, (byte) 9), rf6.M0(2131754383, null), false, true);
                zkaVar.p0(R.drawable.msg_delete, new xia(this, (byte) 10), rf6.M0(2131751513, null), false, true);
                return true;
            }
            if ((i == 8 || A0(i)) && h) {
                r15 = 1;
                zkaVar2 = zkaVar;
                zkaVar2.p0(R.drawable.menu_album_add, new xia(this, b4), rf6.M0(2131744225, null), false, true);
                zkaVar2.t();
            } else {
                zkaVar2 = zkaVar;
                r15 = 1;
            }
            i(zkaVar2);
            if (nth.B(j)) {
                return r15;
            }
            if (b2 != null && b2.bot) {
                return r15;
            }
            zkaVar2.p0(R.drawable.msg_calendar2, new bja(this, i, r15), rf6.M0(2131752585, null), false, true);
            if (this.W0 == null || z0() || (O0 = gg7.w1(currentAccount).O0(Long.valueOf(this.W0.id))) == null || (jqbVar = O0.admin_rights) == null || !jqbVar.edit_stories) {
                zkaVar3 = zkaVar;
            } else {
                zkaVar3 = zkaVar;
                zkaVar3.p0(R.drawable.msg_archive, new xia(this, (byte) 3), rf6.M0(2131747342, null), false, true);
            }
            kla[] klaVarArr = this.i1;
            if (!n0) {
                kla klaVar = klaVarArr[0];
                if (!klaVar.s || !klaVar.r) {
                    boolean[] zArr = klaVar.i;
                    if (zArr[0] && zArr[r15] && klaVar.l) {
                        return r15;
                    }
                }
            }
            zkaVar3.t();
            final c8 A6 = zkaVar3.A(rf6.M0(2131748259, null));
            final c8 A7 = zkaVar3.A(rf6.M0(2131748258, null));
            if (!n0) {
                byte b8 = klaVarArr[0].q;
                A6.setChecked((b8 == 0 || b8 == r15) ? r15 : false);
                byte b9 = klaVarArr[0].q;
                A7.setChecked((b9 == 0 || b9 == 2) ? r15 : false);
                A6.setOnClickListener(new View.OnClickListener(this) { // from class: dja
                    public final /* synthetic */ tla b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = b5;
                        final c8 c8Var6 = A7;
                        final c8 c8Var7 = A6;
                        final tla tlaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                tlaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: gja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b12 = b11;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        tla tlaVar2 = tlaVar;
                                        switch (b12) {
                                            case 0:
                                                tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                tlaVar2.y();
                                                break;
                                            default:
                                                tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                tlaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                tlaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: gja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        tla tlaVar2 = tlaVar;
                                        switch (b122) {
                                            case 0:
                                                tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                tlaVar2.y();
                                                break;
                                            default:
                                                tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                tlaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                A7.setOnClickListener(new View.OnClickListener(this) { // from class: dja
                    public final /* synthetic */ tla b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = r15;
                        final c8 c8Var6 = A6;
                        final c8 c8Var7 = A7;
                        final tla tlaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                tlaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: gja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b11;
                                        c8 c8Var8 = c8Var6;
                                        c8 c8Var9 = c8Var7;
                                        tla tlaVar2 = tlaVar;
                                        switch (b122) {
                                            case 0:
                                                tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                tlaVar2.y();
                                                break;
                                            default:
                                                tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                tlaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                tlaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: gja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        c8 c8Var8 = c8Var7;
                                        c8 c8Var9 = c8Var6;
                                        tla tlaVar2 = tlaVar;
                                        switch (b122) {
                                            case 0:
                                                tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                tlaVar2.y();
                                                break;
                                            default:
                                                tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                tlaVar2.y();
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
            final rla C1 = C1(i);
            if (C1 != null && (l8bVar = C1.s) != null) {
                A6.setChecked(l8bVar.n);
                A7.setChecked(C1.s.o);
            }
            final byte b10 = 0;
            A6.setOnClickListener(new View.OnClickListener(this) { // from class: cja
                public final /* synthetic */ tla b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b11 = b10;
                    final rla rlaVar = C1;
                    final c8 c8Var6 = A7;
                    final c8 c8Var7 = A6;
                    tla tlaVar = this.b;
                    switch (b11) {
                        case 0:
                            final byte b12 = 0;
                            tlaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: eja
                                @Override // java.lang.Runnable
                                public final void run() {
                                    l8b l8bVar2;
                                    l8b l8bVar3;
                                    byte b13 = b12;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    rla rlaVar2 = rlaVar;
                                    switch (b13) {
                                        case 0:
                                            if (rlaVar2 != null && (l8bVar2 = rlaVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                l8bVar2.n = z2;
                                                l8bVar2.o = z3;
                                                l8bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (rlaVar2 != null && (l8bVar3 = rlaVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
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
                            final byte b13 = 1;
                            tlaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: eja
                                @Override // java.lang.Runnable
                                public final void run() {
                                    l8b l8bVar2;
                                    l8b l8bVar3;
                                    byte b132 = b13;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    rla rlaVar2 = rlaVar;
                                    switch (b132) {
                                        case 0:
                                            if (rlaVar2 != null && (l8bVar2 = rlaVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                l8bVar2.n = z2;
                                                l8bVar2.o = z3;
                                                l8bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (rlaVar2 != null && (l8bVar3 = rlaVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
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
            final byte b11 = 1;
            A7.setOnClickListener(new View.OnClickListener(this) { // from class: cja
                public final /* synthetic */ tla b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b112 = b11;
                    final rla rlaVar = C1;
                    final c8 c8Var6 = A6;
                    final c8 c8Var7 = A7;
                    tla tlaVar = this.b;
                    switch (b112) {
                        case 0:
                            final byte b12 = 0;
                            tlaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: eja
                                @Override // java.lang.Runnable
                                public final void run() {
                                    l8b l8bVar2;
                                    l8b l8bVar3;
                                    byte b132 = b12;
                                    c8 c8Var8 = c8Var6;
                                    c8 c8Var9 = c8Var7;
                                    rla rlaVar2 = rlaVar;
                                    switch (b132) {
                                        case 0:
                                            if (rlaVar2 != null && (l8bVar2 = rlaVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                l8bVar2.n = z2;
                                                l8bVar2.o = z3;
                                                l8bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (rlaVar2 != null && (l8bVar3 = rlaVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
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
                            final byte b13 = 1;
                            tlaVar.F1(c8Var7, c8Var6, new Runnable() { // from class: eja
                                @Override // java.lang.Runnable
                                public final void run() {
                                    l8b l8bVar2;
                                    l8b l8bVar3;
                                    byte b132 = b13;
                                    c8 c8Var8 = c8Var7;
                                    c8 c8Var9 = c8Var6;
                                    rla rlaVar2 = rlaVar;
                                    switch (b132) {
                                        case 0:
                                            if (rlaVar2 != null && (l8bVar2 = rlaVar2.s) != null) {
                                                boolean z2 = c8Var9.getCheckView().a.q;
                                                boolean z3 = c8Var8.getCheckView().a.q;
                                                l8bVar2.n = z2;
                                                l8bVar2.o = z3;
                                                l8bVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (rlaVar2 != null && (l8bVar3 = rlaVar2.s) != null) {
                                                boolean z4 = c8Var9.getCheckView().a.q;
                                                boolean z5 = c8Var8.getCheckView().a.q;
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
            return r15;
        }
        int itemsCount = rjaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().r4.K2.f()) {
            r11 = 0;
            rjaVar2 = rjaVar;
            b = 5;
            zkaVar.p0(R.drawable.msg_addbot, new xia(this, (byte) 4), rf6.M0(2131746248, null), false, true);
        } else {
            rjaVar2 = rjaVar;
            r11 = 0;
            b = 5;
        }
        if (itemsCount > 1 && !rjaVar2.d()) {
            zkaVar.p0(R.drawable.tabs_reorder, new xia(this, b), rf6.M0(2131746221, r11), false, true);
        }
        if (itemsCount > 0) {
            zkaVar.p0(R.drawable.msg_select, new xia(this, (byte) 6), rf6.M0(rjaVar2.d() ? 2131746219 : 2131746220, r11), false, true);
        }
        if (!TextUtils.isEmpty(rjaVar2.getCurrentLang())) {
            zkaVar.p0(R.drawable.msg_delete, new xia(this, (byte) 7), rf6.a0(r11, r11, 2131746222, paf.H0(rjaVar2.getCurrentLang(), r11, r11)), true, true);
            return true;
        }
        return true;
    }

    public final void M0(int i, String str, long j) {
        h8b A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((m8b) A.h.get(c)).b = str;
        ane aneVar = new ane();
        aneVar.peer = gg7.w1(i3).n1(A.b);
        aneVar.album_id = i;
        aneVar.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(aneVar, null);
        A.g(true);
    }

    public final void M1(boolean z) {
        sja sjaVar;
        uja ujaVar;
        B(true, true);
        d79 d79Var = this.j0;
        if (d79Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((sjaVar = this.O) == null || !sjaVar.h()) && ((ujaVar = this.P) == null || !ujaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        d79Var.setAlpha(f);
        if (z) {
            m(W(1.0f) > 0.5f);
        } else if (this.o0 == 2) {
            m(this.g0 > 0.1f);
        } else {
            m(this.f0 < 0.1f);
        }
    }

    public final void N(int i, rb9 rb9Var, boolean z) {
        ala alaVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((l86) rb9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    alaVar = null;
                    break;
                } else {
                    if (K0 <= ((ala) arrayList.get(i3)).b) {
                        alaVar = (ala) arrayList.get(i3);
                        break;
                    }
                    i3++;
                }
            }
            if (alaVar == null) {
                alaVar = (ala) c50.g(1, arrayList);
            }
            if (alaVar != null) {
                C0(i, alaVar.d, alaVar.b + 1, z);
            }
        }
    }

    public final void N0(boolean z) {
        long j = this.d;
        if (j != 0 || x0()) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            int i3 = i2[i];
            kla[] klaVarArr = this.i1;
            if (klaVarArr[i3].h && !z) {
                return;
            }
            long j3 = this.c1;
            if (nth.B(j3)) {
                return;
            }
            klaVarArr[i3].h = false;
            cce cceVar = new cce();
            byte b = 2;
            if (i3 == 0) {
                byte b2 = klaVarArr[i3].q;
                if (b2 == 1) {
                    cceVar.filter = new xic();
                } else if (b2 == 2) {
                    cceVar.filter = new bjc();
                } else {
                    cceVar.filter = new wic();
                }
            } else if (i3 == 1) {
                cceVar.filter = new sic();
            } else if (i3 == 2) {
                cceVar.filter = new zic();
            } else {
                cceVar.filter = new uic();
            }
            cceVar.limit = 100;
            e eVar = this.k1;
            cceVar.peer = eVar.getMessagesController().n1(j3);
            if (j != 0 && eVar.getUserConfig().e() == j3) {
                cceVar.saved_peer_id = eVar.getMessagesController().n1(j);
            }
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(cceVar, new mr6(this, klaVarArr[i3].p, i3, b)), eVar.getClassGuid());
        }
    }

    public final void N1(wka wkaVar) {
        boolean h1 = wkaVar.h.h1();
        if (h1) {
            wkaVar.h.setSectionsDrawBackground(this.R1);
        }
        wkaVar.setDrawPageBackground((!this.R1 || h1 || wkaVar.y == 15) ? false : true);
        if (wkaVar.y != 15) {
            wkaVar.setClipToOutline(false);
            wkaVar.setBackground(null);
            wkaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = wkaVar.S;
        if (drawable == null) {
            drawable = wkaVar.getBackground();
        }
        Drawable d = ur8.d(drawable, this.k1.getCurrentAccount(), this.c1, ave.I.o());
        if (this.R1) {
            wkaVar.setBackground(null);
            wkaVar.setClipToOutline(false);
            wkaVar.setWallpaper(d);
        } else {
            wkaVar.setWallpaper(null);
            wkaVar.setBackground(d);
            wkaVar.setOutlineProvider(new jk((byte) 17));
            wkaVar.setClipToOutline(true);
        }
    }

    public final void O(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (pm.S1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
                this.r0.setTextSize(20);
            } else {
                this.r0.setTextSize(18);
            }
        }
        if (i == 0) {
            this.n.f();
        }
    }

    public final void O0(int i) {
        int i3;
        int i4 = 2;
        kla[] klaVarArr = this.i1;
        if (i == 0) {
            byte b = klaVarArr[0].q;
            if (b == 1) {
                i4 = 6;
            } else if (b == 2) {
                i4 = 7;
            } else {
                i3 = 0;
            }
            i3 = i4;
        } else if (i == 1) {
            i3 = 1;
        } else {
            if (i != 2) {
                i4 = 4;
                if (i != 4) {
                    i4 = 5;
                    if (i != 5) {
                        i4 = 3;
                    }
                }
            }
            i3 = i4;
        }
        klaVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, klaVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), klaVarArr[i].p, null, null);
    }

    public final void O1(wka wkaVar) {
        int i = wkaVar.y;
        boolean z = i == 0 || n0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = g2i.d(-1, -1.0f, ws7.D1, f, f2, f3, f3);
        d.topMargin = Z(wkaVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = wkaVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        wkaVar.n.setLayoutParams(d);
    }

    public final String P(boolean z) {
        int i;
        int i3;
        mfc mfcVar;
        rja rjaVar;
        if (!p0()) {
            return rf6.M0(2131752960, null);
        }
        if (z && (rjaVar = this.N) != null) {
            return rjaVar.getBotPreviewsSubtitle();
        }
        lka lkaVar = this.S;
        if (lkaVar == null || lkaVar.s == null) {
            i = 0;
            i3 = 0;
        } else {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < lkaVar.s.i.size(); i4++) {
                z77 z77Var = (z77) lkaVar.s.i.get(i4);
                e0d e0dVar = z77Var.l;
                if (e0dVar != null && (mfcVar = e0dVar.media) != null) {
                    if (z77.Y4(mfcVar.document)) {
                        i3++;
                    } else if (z77Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i3 == 0) {
            return rf6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(rf6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(rf6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public int P0() {
        return 0;
    }

    public final void P1(boolean z) {
        int i = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i >= wkaVarArr.length) {
                return;
            }
            int childCount = wkaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = wkaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof qia) {
                    ((qia) childAt).b(false, z);
                } else if (childAt instanceof wla) {
                    ((wla) childAt).j(false, z);
                } else if (childAt instanceof tia) {
                    ((tia) childAt).f(false, z);
                } else if (childAt instanceof mia) {
                    ((mia) childAt).e(false, z);
                } else if (childAt instanceof dx2) {
                    ((dx2) childAt).c(false, z);
                } else if (childAt instanceof hh3) {
                    ((hh3) childAt).a0(false, z);
                }
            }
            i++;
        }
    }

    public final int Q(boolean z) {
        if (!z) {
            return 14;
        }
        int[] iArr = this.O0;
        if (iArr[0] != 0) {
            return 0;
        }
        if (this.j1.f) {
            return 12;
        }
        return iArr[1] != 0 ? 1 : 14;
    }

    public final void Q1(float f) {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[1];
        float f2 = 0.0f;
        if (wkaVar != null && wkaVar.y == 11) {
            f2 = 0.0f + f;
        }
        wka wkaVar2 = wkaVarArr[0];
        if (wkaVar2 != null && wkaVar2.y == 11) {
            f2 += 1.0f - f;
        }
        t7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        t7Var.setScaleX(f3);
        t7Var.setScaleY(f3);
        t7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final wka R(int i) {
        int i3 = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i3 >= wkaVarArr.length) {
                return null;
            }
            wka wkaVar = wkaVarArr[i3];
            if (wkaVar != null && wkaVar.y == i) {
                return wkaVar;
            }
            i3++;
        }
    }

    public final void R1() {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        wka wkaVar = this.b0[1];
        byte b = 0;
        boolean z = wkaVar != null && wkaVar.y == 11;
        if (z) {
            t7Var.setVisibility(0);
        }
        t7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new hja(this, z, b)).setDuration(420L).setInterpolator(t43.h).start();
    }

    public final void S0() {
        l8b l8bVar;
        l8b l8bVar2;
        this.w1.a();
        lka lkaVar = this.S;
        if (lkaVar != null && (l8bVar2 = lkaVar.s) != null && l8bVar2 != null) {
            l8bVar2.z(lkaVar.w);
        }
        lka lkaVar2 = this.T;
        if (lkaVar2 != null && (l8bVar = lkaVar2.s) != null && l8bVar != null) {
            l8bVar.z(lkaVar2.w);
        }
        Iterator it = this.b2.values().iterator();
        while (it.hasNext()) {
            lka lkaVar3 = ((sla) it.next()).c;
            l8b l8bVar3 = lkaVar3.s;
            if (l8bVar3 != null && l8bVar3 != null) {
                l8bVar3.z(lkaVar3.w);
            }
        }
    }

    public final void S1() {
        boolean z;
        l8b l8bVar;
        boolean p0 = p0();
        t7 t7Var = this.n0;
        t7 t7Var2 = this.m0;
        if (p0) {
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
            if (A0(getClosestTab())) {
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
            SparseArray[] sparseArrayArr = this.S0;
            if (i >= sparseArrayArr[0].size()) {
                z = false;
                break;
            }
            z77 z77Var = (z77) sparseArrayArr[0].valueAt(i);
            lka lkaVar = this.S;
            if (lkaVar != null && (l8bVar = lkaVar.s) != null && !l8bVar.m(z77Var.j1())) {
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

    public final int T(int i, int i3, boolean z) {
        int i4 = i3 + (!z ? 1 : -1);
        if (i4 > 6) {
            i4 = !z ? 9 : 6;
        }
        return Utilities.j(i4, 9, (this.d1 && i == 1) ? 1 : 2);
    }

    public final void T0(int i, View view, z77 z77Var, int i3) {
        String str;
        if (z77Var == null || t0()) {
            return;
        }
        uja ujaVar = this.P;
        if (ujaVar == null || !ujaVar.f) {
            int i4 = 0;
            i4 = 0;
            if (this.r1) {
                int i5 = 8;
                if (i3 == 8 && !p()) {
                    return;
                }
                char c = z77.E0(z77Var.k) == this.c1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.S0;
                if (sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0) {
                    sparseArrayArr[c].remove(z77Var.j1());
                    if (!z77Var.s(false, null)) {
                        this.T0--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(z77Var.j1(), z77Var);
                    if (!z77Var.s(false, null)) {
                        this.T0++;
                    }
                }
                Q0(sparseArrayArr[0]);
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    s1(false);
                } else {
                    q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    this.c0.setVisibility(this.T0 == 0 ? 0 : 8);
                    t7 t7Var = this.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14 || sparseArrayArr[0].size() != 1) ? 8 : 0);
                    }
                    t7 t7Var2 = this.k0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i5 = 0;
                        }
                        t7Var2.setVisibility(i5);
                    }
                    S1();
                }
                this.U0 = false;
                if (view instanceof qia) {
                    ((qia) view).b(sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0, true);
                } else if (view instanceof xla) {
                    ((xla) view).b(0, sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0, true);
                } else if (view instanceof tia) {
                    ((tia) view).f(sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0, true);
                } else if (view instanceof mia) {
                    ((mia) view).e(sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0, true);
                } else if (view instanceof dx2) {
                    ((dx2) view).c(sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0, true);
                } else if (view instanceof wla) {
                    ((wla) view).j(sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0, true);
                }
            } else {
                aka akaVar = this.g1;
                kla[] klaVarArr = this.i1;
                e eVar = this.k1;
                if (i3 == 0) {
                    kla klaVar = klaVarArr[i3];
                    int i6 = i - klaVar.m;
                    if (i6 >= 0 && i6 < klaVar.a.size()) {
                        PhotoViewer.q0().U1(null, eVar, null);
                        PhotoViewer.q0().o1(klaVarArr[i3].a, i6, this.c1, this.V0, this.d, akaVar);
                    }
                } else if (i3 == 2 || i3 == 4) {
                    if (view instanceof mia) {
                        ((mia) view).a();
                    }
                } else if (i3 == 5) {
                    PhotoViewer.q0().U1(null, eVar, null);
                    int indexOf = klaVarArr[i3].a.indexOf(z77Var);
                    if (indexOf < 0) {
                        PhotoViewer.q0().o1(zo6.t(z77Var), 0, 0L, 0L, 0L, akaVar);
                    } else {
                        PhotoViewer.q0().o1(klaVarArr[i3].a, indexOf, this.c1, this.V0, this.d, akaVar);
                    }
                } else if (i3 == 1) {
                    if (view instanceof qia) {
                        qia qiaVar = (qia) view;
                        TLRPC.Document I0 = z77Var.I0();
                        if (qiaVar.K) {
                            if (z77Var.x()) {
                                PhotoViewer.q0().U1(null, eVar, null);
                                int indexOf2 = klaVarArr[i3].a.indexOf(z77Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.q0().o1(zo6.t(z77Var), 0, 0L, 0L, 0L, akaVar);
                                    return;
                                } else {
                                    PhotoViewer.q0().o1(klaVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, akaVar);
                                    return;
                                }
                            }
                            pm.u2(z77Var, eVar.getParentActivity(), eVar);
                        } else if (qiaVar.J) {
                            eVar.getFileLoader().g(I0);
                            qiaVar.f(true);
                        } else {
                            z77 message = qiaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().a0(I0, message, 0, 0);
                            qiaVar.f(true);
                        }
                    }
                } else if (i3 == 3) {
                    try {
                        tcd tcdVar = z77.s1(z77Var.k) != null ? z77.s1(z77Var.k).webpage : null;
                        if (tcdVar == null || (tcdVar instanceof fdd)) {
                            str = null;
                        } else {
                            if (tcdVar.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.N1;
                                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(z77Var) == null) {
                                    eVar.createArticleViewer(false).L(z77Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = tcdVar.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                px3.D0(eVar, z77Var, this.g1, tcdVar.site_name, tcdVar.description, tcdVar.url, tcdVar.embed_url, tcdVar.embed_width, tcdVar.embed_height, -1, false);
                                return;
                            }
                            str = tcdVar.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((tia) view).I;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            f1(str);
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                } else if (n0(i3)) {
                    rla C1 = C1(i3);
                    l8b l8bVar = C1 != null ? C1.s : null;
                    if (l8bVar == null) {
                        return;
                    }
                    efb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int j1 = z77Var.j1();
                    b9b a = b9b.a(this.b0[0].h);
                    a.e = new uv9(l8bVar, (byte) 9);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                        i4 = pm.M(68.0f);
                    }
                    a.s += i4;
                    orCreateStoryViewer.G(context, j1, l8bVar, a);
                }
            }
            J1();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01ee, code lost:
    
        if ((r9[8] <= 0) == r8.e(15)) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0205, code lost:
    
        r6 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0202, code lost:
    
        r6 = r37 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x0200, code lost:
    
        if ((r9[4] <= 0) == r8.e(4)) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void T1(boolean z) {
        int i;
        s8d s8dVar;
        t8d t8dVar;
        lqb lqbVar;
        lqc lqcVar;
        lqc lqcVar2;
        int i3;
        boolean z0;
        boolean z2;
        boolean z3;
        boolean z4;
        int selectedTab;
        int[] iArr;
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        t8d t8dVar2;
        lqb lqbVar2;
        SparseArray sparseArray;
        Integer num;
        int i4;
        boolean z8;
        Pair pair;
        int i5;
        int size;
        int i6;
        SparseArray sparseArray2;
        Boolean bool;
        String M0;
        String str2;
        String M02;
        String str3;
        String str4;
        String str5;
        String str6;
        sja sjaVar;
        char c;
        int i7;
        int i8;
        Object obj;
        boolean z9;
        int i9;
        int i10;
        boolean z10;
        int i11;
        int i12;
        t8d t8dVar3;
        lqb lqbVar3;
        t8d t8dVar4;
        qlb qlbVar;
        nla nlaVar;
        eka ekaVar = this.z0;
        if (ekaVar == null) {
            return;
        }
        boolean z11 = !this.s1.x() ? false : z;
        boolean z12 = (this.M == null || (nlaVar = this.j1) == null || !nlaVar.f) ? false : true;
        long j = this.c1;
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e eVar = this.k1;
        if (i13 <= 0 || eVar == null) {
            i = 1;
            s8dVar = null;
        } else {
            i = 1;
            s8dVar = eVar.getMessagesController().b2(Long.valueOf(j));
        }
        boolean z13 = (s8dVar != null && s8dVar.bot && s8dVar.bot_has_main_app && s8dVar.bot_can_edit) ? i : false;
        int i14 = (s8dVar == null || !s8dVar.bot || s8dVar.bot_can_edit || (t8dVar4 = this.X0) == null || (qlbVar = t8dVar4.bot_info) == null || !qlbVar.has_preview_medias || z13) ? 0 : i;
        int i15 = ((nth.D(j) || nth.y(j)) && !nth.B(j) && (((t8dVar = this.X0) != null && t8dVar.stories_pinned_available) || (((lqbVar = this.W0) != null && lqbVar.stories_pinned_available) || z0())) && m0()) ? i : 0;
        sja sjaVar2 = this.O;
        int i16 = i14;
        boolean z14 = (sjaVar2 == null || (((t8dVar3 = this.X0) == null || t8dVar3.stargifts_count <= 0) && ((lqbVar3 = this.W0) == null || lqbVar3.stargifts_count <= 0))) ? false : i;
        int i17 = i15;
        lqb lqbVar4 = this.W0;
        if (lqbVar4 != null) {
            lqcVar2 = lqbVar4.main_tab;
        } else {
            t8d t8dVar5 = this.X0;
            if (t8dVar5 == null) {
                lqcVar = null;
                boolean z15 = z11;
                int i18 = this.H1 == ekaVar.s0 ? i : 0;
                boolean z16 = (i17 == 0 || i16 != 0) ? i : false;
                int i19 = i18;
                i3 = z16 == ekaVar.e(8) ? i19 + 1 : i19;
                if (z13 != ekaVar.e(13)) {
                    i3++;
                }
                if (x0() != ekaVar.e(8)) {
                    i3++;
                }
                if (z14 == ekaVar.e(14) || (sjaVar2 != null && z14 && this.G1 != sjaVar2.getLastEmojisHash())) {
                    i3++;
                }
                z0 = z0();
                int i20 = 14;
                nka nkaVar = this.Q;
                int[] iArr2 = this.O0;
                if (z0) {
                    z2 = z14;
                    int i21 = i3;
                    int i22 = (nkaVar.d == null ? i : false) == ekaVar.e(7) ? i21 + 1 : i21;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i9 = 0;
                    } else {
                        z9 = false;
                        i9 = 0;
                    }
                    int i23 = i22;
                    int i24 = z9 == ekaVar.e(i9) ? i23 + 1 : i23;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i10 = z10;
                    } else {
                        i10 = i;
                        z10 = false;
                    }
                    int i25 = i24;
                    int i26 = z10 == ekaVar.e(i10) ? i25 + 1 : i25;
                    if (nth.B(j)) {
                        i11 = i26;
                    } else {
                        int i27 = i26;
                        int i28 = (iArr2[3] <= 0) == ekaVar.e(3) ? i27 + 1 : i27;
                        i11 = (iArr2[4] <= 0) == ekaVar.e(4) ? i28 + 1 : i28;
                    }
                    int i29 = i12;
                    int i30 = (iArr2[2] <= 0) == ekaVar.e(2) ? i29 + 1 : i29;
                    int i31 = (iArr2[5] <= 0) == ekaVar.e(5) ? i30 + 1 : i30;
                    int i32 = (iArr2[6] <= 0) == ekaVar.e(6) ? i31 + 1 : i31;
                    boolean z17 = !this.J.d.isEmpty();
                    int i33 = i32;
                    i3 = z17 != ekaVar.e(10) ? i33 + 1 : i33;
                    z3 = l0() && !eVar.getMessagesController().J1().b && eVar.getMessagesController().J1().e();
                    z4 = z17;
                    if (z3 != ekaVar.e(11)) {
                        i3++;
                    }
                    if (z12 != ekaVar.e(12)) {
                        i3++;
                    }
                } else {
                    z2 = z14;
                    z3 = false;
                    z4 = false;
                }
                if (i3 > 0) {
                    if (z15) {
                        TransitionSet transitionSet = new TransitionSet();
                        transitionSet.setOrdering(0);
                        iArr = iArr2;
                        transitionSet.addTransition(new j7((byte) 3));
                        z5 = z12;
                        transitionSet.setDuration(200L);
                        TransitionManager.beginDelayedTransition(ekaVar.getTabsContainer(), transitionSet);
                        ekaVar.b0 = ekaVar.w;
                        ekaVar.c0 = ekaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray g = ekaVar.g();
                    if (i3 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (x0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, rf6.M0(2131746166, null)));
                        ekaVar.f0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i16 != 0) {
                        arrayList.add(new Pair(8, rf6.M0(2131746223, str)));
                    } else if ((nth.D(j) || nth.y(j)) && !nth.B(j) && ((((t8dVar2 = this.X0) != null && t8dVar2.stories_pinned_available) || (((lqbVar2 = this.W0) != null && lqbVar2.stories_pinned_available) || z0())) && m0())) {
                        if (o0()) {
                            arrayList.add(new Pair(9, rf6.M0(2131746258, null)));
                            ekaVar.f0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, rf6.M0(2131746166, null)));
                            if (z0()) {
                                arrayList.add(new Pair(9, rf6.M0(2131746258, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M03 = rf6.M0(2131746207, null);
                        HashMap hashMap = fz8.d0;
                        c0b c0bVar = sjaVar2.d;
                        Object obj2 = "";
                        if (c0bVar == null) {
                            sjaVar = sjaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M03;
                            i4 = i13;
                        } else {
                            ArrayList arrayList2 = c0bVar.l;
                            str6 = M03;
                            i4 = i13;
                            sparseArray = g;
                            num = 4;
                            Pair pair2 = new Pair(Integer.valueOf(zhf.w0), Long.valueOf(sjaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (c0bVar.i && (obj = (CharSequence) hashMap.get(pair2)) != null) {
                                    obj2 = obj;
                                }
                                sjaVar = sjaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i34 = 0;
                                while (true) {
                                    sjaVar = sjaVar2;
                                    if (arrayList3.size() >= 3 || i34 >= arrayList2.size()) {
                                        break;
                                    }
                                    TLRPC.Document b = roe.b(((etc) arrayList2.get(i34)).gift);
                                    boolean z18 = z5;
                                    if (b != null && !hashSet.contains(Long.valueOf(b.id))) {
                                        hashSet.add(Long.valueOf(b.id));
                                        arrayList3.add(b);
                                    }
                                    i34++;
                                    sjaVar2 = sjaVar;
                                    z5 = z18;
                                }
                                z8 = z5;
                                if (!arrayList3.isEmpty()) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                                    int i35 = 0;
                                    while (i35 < arrayList3.size()) {
                                        TLRPC.Document document = (TLRPC.Document) arrayList3.get(i35);
                                        String str7 = "😀";
                                        if (document == null) {
                                            i8 = i35;
                                        } else {
                                            i8 = i35;
                                            lvb lvbVar = (lvb) pm.W(lvb.class, document.attributes);
                                            if (lvbVar == null || TextUtils.isEmpty(lvbVar.alt)) {
                                                pvb pvbVar = (pvb) pm.W(pvb.class, document.attributes);
                                                if (pvbVar != null && !TextUtils.isEmpty(pvbVar.alt)) {
                                                    str7 = pvbVar.alt;
                                                }
                                            } else {
                                                str7 = lvbVar.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new pn(document, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
                                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                                        i35 = i8 + 1;
                                    }
                                    c = 0;
                                    hashMap.put(pair2, spannableStringBuilder);
                                    obj2 = spannableStringBuilder;
                                    i7 = 2;
                                    CharSequence[] charSequenceArr = new CharSequence[i7];
                                    charSequenceArr[c] = str6;
                                    charSequenceArr[1] = obj2;
                                    pair = new Pair(14, TextUtils.concat(charSequenceArr));
                                    this.G1 = sjaVar.getLastEmojisHash();
                                }
                                i7 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i7];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                pair = new Pair(14, TextUtils.concat(charSequenceArr2));
                                this.G1 = sjaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i7 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i7];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        pair = new Pair(14, TextUtils.concat(charSequenceArr22));
                        this.G1 = sjaVar.getLastEmojisHash();
                    } else {
                        sparseArray = g;
                        num = 4;
                        i4 = i13;
                        z8 = z5;
                        pair = null;
                    }
                    boolean z19 = !z0() && q0();
                    if (pair != null && !z19) {
                        arrayList.add(pair);
                    }
                    if (z6) {
                        arrayList.add(new Pair(13, rf6.M0(2131746223, null)));
                    }
                    if (!z0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, rf6.M0(2131745436, null)));
                        } else {
                            str3 = null;
                        }
                        if (nkaVar.d != null) {
                            arrayList.add(new Pair(7, rf6.M0(2131749071, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && nkaVar.d == null) {
                                arrayList.add(new Pair(0, rf6.M0(2131744929, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, rf6.M0(2131744930, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, rf6.M0(2131745422, str4)));
                                    gg7.g1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] > 0) {
                                    arrayList.add(new Pair(1, rf6.M0(2131744937, null)));
                                }
                                if (pair != null && z19) {
                                    arrayList.add(pair);
                                }
                                if (nth.B(j)) {
                                    if (iArr[3] > 0) {
                                        str5 = null;
                                        arrayList.add(new Pair(3, rf6.M0(2131744933, null)));
                                    } else {
                                        str5 = null;
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, rf6.M0(2131744928, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, rf6.M0(2131744926, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    str5 = null;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, rf6.M0(2131744928, null)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, rf6.M0(2131744925, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, rf6.M0(2131744936, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, rf6.M0(2131744935, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, rf6.M0(i4 > 0 ? 2131744810 : 2131744806, null)));
                                }
                            }
                        }
                        str4 = null;
                        if (z8) {
                        }
                        if (iArr[1] > 0) {
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                        if (nth.B(j)) {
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
                    if (ekaVar.s0) {
                        boolean q0 = q0();
                        int i36 = 0;
                        while (i36 < 15) {
                            if (a0(i36, q0) != null) {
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
                                        M0 = rf6.M0(2131744929, null);
                                    } else if (i36 == 1) {
                                        M0 = rf6.M0(2131744937, null);
                                    } else if (i36 == 2) {
                                        M0 = rf6.M0(2131744925, null);
                                    } else if (i36 == 3) {
                                        M0 = rf6.M0(2131744933, null);
                                    } else if (i36 == 4) {
                                        M0 = rf6.M0(2131744928, null);
                                    } else if (i36 != 5) {
                                        if (i36 == 8) {
                                            M02 = rf6.M0(2131746166, null);
                                        } else if (i36 != i20) {
                                            str2 = null;
                                            arrayList.add(new Pair(valueOf2, str2));
                                        } else {
                                            M02 = rf6.M0(2131746207, null);
                                        }
                                        str2 = M02;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = rf6.M0(2131744936, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i20 = 14;
                        }
                    }
                    if (lqcVar != null) {
                        int b0 = b0(lqcVar);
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
                            i5 = 0;
                            arrayList.add(0, (Pair) arrayList.remove(i38));
                            if (!arrayList.isEmpty()) {
                                this.I1 = ((Integer) ((Pair) arrayList.get(i5)).first).intValue();
                            }
                            size = arrayList.size();
                            i6 = 0;
                            while (i6 < size) {
                                Object obj3 = arrayList.get(i6);
                                i6++;
                                Pair pair3 = (Pair) obj3;
                                if (ekaVar.e(((Integer) pair3.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    ekaVar.a(((Integer) pair3.first).intValue(), (CharSequence) pair3.second, sparseArray2);
                                }
                                sparseArray = sparseArray2;
                            }
                        }
                    }
                    i5 = 0;
                    if (!arrayList.isEmpty()) {
                    }
                    size = arrayList.size();
                    i6 = 0;
                    while (i6 < size) {
                    }
                }
                selectedTab = getSelectedTab();
                if (selectedTab >= 0) {
                    this.b0[0].y = selectedTab;
                }
                this.H1 = ekaVar.s0;
                ekaVar.c();
                Z0();
                C();
            }
            lqcVar2 = t8dVar5.main_tab;
        }
        lqcVar = lqcVar2;
        boolean z152 = z11;
        if (this.H1 == ekaVar.s0) {
        }
        if (i17 == 0) {
        }
        int i192 = i18;
        if (z16 == ekaVar.e(8)) {
        }
        if (z13 != ekaVar.e(13)) {
        }
        if (x0() != ekaVar.e(8)) {
        }
        if (z14 == ekaVar.e(14)) {
        }
        i3++;
        z0 = z0();
        int i202 = 14;
        nka nkaVar2 = this.Q;
        int[] iArr22 = this.O0;
        if (z0) {
        }
        if (i3 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.H1 = ekaVar.s0;
        ekaVar.c();
        Z0();
        C();
    }

    public final int U(boolean z) {
        return this.O1 + this.U1 + (z ? pm.M(52.0f) : 0);
    }

    public final boolean U0(z77 z77Var, View view, int i, boolean z) {
        uja ujaVar;
        final e0d e0dVar;
        final byte b;
        lka lkaVar;
        l8b l8bVar;
        final byte b2 = 0;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && z77Var != null && ((ujaVar = this.P) == null || !ujaVar.f)) {
                pm.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.c1;
                int i3 = 8;
                final byte b3 = 1;
                if (!z || (!(A0(getClosestTab()) || getClosestTab() == 8) || this.r1)) {
                    char c = z77.E0(z77Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(z77Var.j1(), z77Var);
                    if (!z77Var.s(false, null)) {
                        this.T0++;
                    }
                    this.c0.setVisibility(this.T0 == 0 ? 0 : 8);
                    t7 t7Var = this.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    t7 t7Var2 = this.k0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i3 = 0;
                        }
                        t7Var2.setVisibility(i3);
                    }
                    q1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.E0;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        View view2 = (View) arrayList2.get(i4);
                        pm.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i4++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.U0 = false;
                    if (view instanceof qia) {
                        ((qia) view).b(true, true);
                    } else if (view instanceof xla) {
                        ((xla) view).b(i, true, true);
                    } else if (view instanceof tia) {
                        ((tia) view).f(true, true);
                    } else if (view instanceof mia) {
                        ((mia) view).e(true, true);
                    } else if (view instanceof dx2) {
                        ((dx2) view).c(true, true);
                    } else if (view instanceof wla) {
                        ((wla) view).j(true, true);
                    }
                    if (!this.r1) {
                        s1(true);
                    }
                    Q0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
                if (view instanceof wla) {
                    wla wlaVar = (wla) view;
                    wlaVar.k(wlaVar.r, wlaVar.n, true);
                }
                e0d e0dVar2 = z77Var.l;
                if (e0dVar2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = e0dVar2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean A0 = A0(getClosestTab());
                    wx5 L = wx5.L(eVar, view);
                    wx5 M = L.M();
                    M.b(R.drawable.ic_ab_back, rf6.M0(2131753710, null), new po1(L, b2), false);
                    M.k();
                    wx5.e(M, getStoriesController().A(j, true), hashSet, true, new lea((Object) this, (Object) e0dVar2, (Object) L, (byte) 3), new qv0((Object) this, (Object) hashSet, (Object) e0dVar2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, rf6.M0(2131744223, null), new y20(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, rf6.M0(2131744207, null), new mga((Object) this, (Object) z77Var, (Object) view, i, (byte) 3), false);
                    if (A0) {
                        int z1 = z1(getClosestTab());
                        String v = getStoriesController().v(z1, j);
                        L.b(R.drawable.tabs_reorder, rf6.M0(2131744208, null), new bja(this, z1, (byte) 4), false);
                        e0dVar = e0dVar2;
                        L.b(R.drawable.msg_removefolder, rf6.M0(2131744209, null), new mga((Object) this, z1, (Object) e0dVar, (Object) v, (byte) 4), false);
                        b = 3;
                    } else {
                        e0dVar = e0dVar2;
                        if (getClosestTab() == 8 && (lkaVar = this.S) != null && (l8bVar = lkaVar.s) != null) {
                            if (l8bVar.m(e0dVar.id)) {
                                L.b(R.drawable.chats_unpin, rf6.M0(2131744205, null), new Runnable(this) { // from class: jja
                                    public final /* synthetic */ tla b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        e0d e0dVar3 = e0dVar;
                                        tla tlaVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tlaVar.u1, tlaVar.getContext());
                                                String M0 = rf6.M0(2131751410, null);
                                                bf bfVar = alertDialog$Builder.a;
                                                bfVar.V = M0;
                                                bfVar.X = rf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(rf6.M0(2131751521, null), new oja(tlaVar, e0dVar3));
                                                alertDialog$Builder.g(rf6.M0(2131752532, null), new qba((byte) 10));
                                                bfVar.show();
                                                bfVar.i();
                                                break;
                                            case 1:
                                                tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), false);
                                                break;
                                            case 2:
                                                tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), true);
                                                break;
                                            default:
                                                tlaVar.J0(e0dVar3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, rf6.M0(2131744210, null), new Runnable(this) { // from class: jja
                                    public final /* synthetic */ tla b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        e0d e0dVar3 = e0dVar;
                                        tla tlaVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tlaVar.u1, tlaVar.getContext());
                                                String M0 = rf6.M0(2131751410, null);
                                                bf bfVar = alertDialog$Builder.a;
                                                bfVar.V = M0;
                                                bfVar.X = rf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(rf6.M0(2131751521, null), new oja(tlaVar, e0dVar3));
                                                alertDialog$Builder.g(rf6.M0(2131752532, null), new qba((byte) 10));
                                                bfVar.show();
                                                bfVar.i();
                                                break;
                                            case 1:
                                                tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), false);
                                                break;
                                            case 2:
                                                tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), true);
                                                break;
                                            default:
                                                tlaVar.J0(e0dVar3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        b = 3;
                        L.b(R.drawable.msg_archive, rf6.M0(2131744215, null), new Runnable(this) { // from class: jja
                            public final /* synthetic */ tla b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b;
                                e0d e0dVar3 = e0dVar;
                                tla tlaVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tlaVar.u1, tlaVar.getContext());
                                        String M0 = rf6.M0(2131751410, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.V = M0;
                                        bfVar.X = rf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(rf6.M0(2131751521, null), new oja(tlaVar, e0dVar3));
                                        alertDialog$Builder.g(rf6.M0(2131752532, null), new qba((byte) 10));
                                        bfVar.show();
                                        bfVar.i();
                                        break;
                                    case 1:
                                        tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), false);
                                        break;
                                    case 2:
                                        tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), true);
                                        break;
                                    default:
                                        tlaVar.J0(e0dVar3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, rf6.M0(2131751521, null), new Runnable(this) { // from class: jja
                        public final /* synthetic */ tla b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b2;
                            e0d e0dVar3 = e0dVar;
                            tla tlaVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tlaVar.u1, tlaVar.getContext());
                                    String M0 = rf6.M0(2131751410, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = rf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(rf6.M0(2131751521, null), new oja(tlaVar, e0dVar3));
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), new qba((byte) 10));
                                    bfVar.show();
                                    bfVar.i();
                                    break;
                                case 1:
                                    tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), false);
                                    break;
                                case 2:
                                    tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), true);
                                    break;
                                default:
                                    tlaVar.J0(e0dVar3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = b;
                    L.u = true;
                    L.v = true;
                    L.S = true;
                    L.T = b;
                    Point point = pm.q;
                    int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                    L.U = min;
                    L.V = (min << 2) / b;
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

    public final void U1(int i, int i3) {
        wka wkaVar = this.b0[0];
        if (s0(wkaVar)) {
            bb5 bb5Var = wkaVar.O;
            ab5 ab5Var = bb5Var.b;
            rb9 rb9Var = bb5Var.a;
            if (bb5Var.e == 0 && bb5Var.c.g(i3) >= 0 && rb9Var.getWidth() > 0 && rb9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(rb9Var.getHeight(), ab5Var.W1()));
                float height = rb9Var.getHeight() - rb9Var.getPaddingBottom();
                float width = rb9Var.getWidth() / 2.0f;
                float height2 = height > max ? (max + height) / 2.0f : rb9Var.getHeight() / 2.0f;
                if (ab5Var.t0(height2)) {
                    cb5 cb5Var = bb5Var.d;
                    if (cb5Var.e == 2) {
                        cb5Var.e = (byte) 3;
                        cb5Var.g = -1;
                        cb5Var.f = -1;
                    }
                    if (bb5Var.b(width, height2)) {
                        bb5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (s0(wkaVar)) {
            wkaVar.s.x1(i3);
            wkaVar.h.e0();
            pm.a4(wkaVar.h);
        }
    }

    public final int V(int i) {
        return Z(i) + pm.M(54.0f) + this.S1 + this.T1 + this.e2 + (i == 9 ? pm.M(64.0f) : 0) + ((i == 0 || n0(i)) ? pm.M(2.0f) : 0);
    }

    public boolean V0(ksb ksbVar, boolean z, View view) {
        return false;
    }

    public final Boolean V1(View view, View view2) {
        if (t0()) {
            return null;
        }
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[0];
        if (wkaVar == null) {
            return null;
        }
        boolean n0 = n0(wkaVar.y);
        int[] iArr = this.f1;
        int T = T(n0 ? 1 : 0, iArr[n0 ? 1 : 0], true);
        if (view != null && T == T(n0 ? 1 : 0, T, true)) {
            view.setEnabled(false);
            view.animate().alpha(0.5f).start();
        }
        if (iArr[n0 ? 1 : 0] != T) {
            if (view2 != null && !view2.isEnabled()) {
                view2.setEnabled(true);
                view2.animate().alpha(1.0f).start();
            }
            if (!n0) {
                oia.C(T);
            } else if (Y(wkaVarArr[0].y) >= 5 || A0(wkaVarArr[0].y)) {
                oia.G(T);
            }
            U1(n0 ? 1 : 0, T);
        }
        return Boolean.valueOf(T != T(n0 ? 1 : 0, T, true));
    }

    public final float W(float f) {
        float f2 = 0.0f;
        if (o0()) {
            return 0.0f;
        }
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[1];
        if (wkaVar != null && i0(wkaVar.y)) {
            f2 = 0.0f + f;
        }
        wka wkaVar2 = wkaVarArr[0];
        return (wkaVar2 == null || !i0(wkaVar2.y)) ? f2 : (1.0f - f) + f2;
    }

    public final void W0(float f) {
        wka[] wkaVarArr = this.b0;
        if (f != 1.0f || wkaVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                wkaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                wkaVarArr[1].setTranslationX(wkaVarArr[0].getMeasuredWidth() - (wkaVarArr[0].getMeasuredWidth() * f));
            } else {
                wkaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                wkaVarArr[1].setTranslationX((wkaVarArr[0].getMeasuredWidth() * f) - wkaVarArr[0].getMeasuredWidth());
            }
            a1(getTabProgress());
            float W = W(f);
            this.g0 = W;
            this.i0.setVisibility((W == 0.0f || !q() || o0()) ? 4 : 0);
            t7 t7Var = this.e0;
            if (t7Var == null || q()) {
                this.f0 = X(f);
                R1();
            } else {
                setSearchItemVisibility(z0() ? 8 : 4);
                this.f0 = 0.0f;
            }
            M1(false);
            if (f == 1.0f) {
                wka wkaVar = wkaVarArr[0];
                wkaVarArr[0] = wkaVarArr[1];
                wkaVarArr[1] = wkaVar;
                wkaVar.setVisibility(8);
                if (t7Var != null && this.o0 == 2) {
                    setSearchItemVisibility(z0() ? 8 : 4);
                }
                this.o0 = (byte) 0;
                w1();
            }
        }
    }

    public final Boolean W1(View view, View view2) {
        if (t0()) {
            return null;
        }
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[0];
        if (wkaVar == null) {
            return null;
        }
        if (this.d1 && n0(wkaVar.y)) {
            return null;
        }
        boolean n0 = n0(wkaVarArr[0].y);
        int[] iArr = this.f1;
        int T = T(n0 ? 1 : 0, iArr[n0 ? 1 : 0], false);
        if (view2 != null && T == T(n0 ? 1 : 0, T, false)) {
            view2.setEnabled(false);
            view2.animate().alpha(0.5f).start();
        }
        if (iArr[n0 ? 1 : 0] != T) {
            if (view != null && !view.isEnabled()) {
                view.setEnabled(true);
                view.animate().alpha(1.0f).start();
            }
            if (!n0) {
                oia.C(T);
            } else if (Y(wkaVarArr[0].y) >= 5 || A0(wkaVarArr[0].y)) {
                oia.G(T);
            }
            U1(n0 ? 1 : 0, T);
        }
        return Boolean.valueOf(T != T(n0 ? 1 : 0, T, false));
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (o0()) {
            return 0.0f;
        }
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[1];
        if (wkaVar != null && w0(wkaVar.y) && wkaVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        wka wkaVar2 = wkaVarArr[0];
        return (wkaVar2 == null || !w0(wkaVar2.y) || wkaVarArr[0].y == 11) ? f2 : (1.0f - f) + f2;
    }

    public final int Y(int i) {
        rla C1;
        l8b l8bVar;
        if (!n0(i) || (C1 = C1(i)) == null || (l8bVar = C1.s) == null) {
            return 0;
        }
        return l8bVar.g();
    }

    public final int Z(int i) {
        uja ujaVar = this.P;
        return (int) ((ujaVar == null || !(A0(i) || i == 8)) ? 0.0f : ujaVar.getVisibilityFactor() * pm.M(40.0f));
    }

    public void Z0() {
        boolean z = z0() || o0();
        qla qlaVar = this.T.x;
        if (qlaVar != null) {
            qlaVar.b(z && getClosestTab() == 9);
        }
        qla qlaVar2 = this.S.x;
        if (qlaVar2 != null) {
            qlaVar2.b(z && getClosestTab() == 8);
        }
        for (sla slaVar : this.b2.values()) {
            lka lkaVar = slaVar.c;
            if (lkaVar.s != null) {
                lkaVar.x.b(z && getClosestTab() == slaVar.a);
            }
        }
        t7 t7Var = this.e0;
        if (t7Var != null) {
            gs1 gs1Var = this.A0;
            t7Var.setSearchFieldHint(rf6.M0((gs1Var != null && gs1Var.a() && getSelectedTab() == 11) ? 2131745397 : 2131745365, null));
        }
        C();
        B(true, true);
    }

    public void a1(float f) {
        R0();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.ui));
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.si));
        hashSet.add(Integer.valueOf(ave.ti));
        hashSet.add(Integer.valueOf(ave.E6));
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.kj));
        hashSet.add(Integer.valueOf(ave.ri));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.di));
        hashSet.add(Integer.valueOf(ave.Y6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.r7));
        hashSet.add(Integer.valueOf(ave.n7));
        hashSet.add(Integer.valueOf(ave.q7));
        hashSet.add(Integer.valueOf(ave.Vd));
        hashSet.add(Integer.valueOf(ave.hd));
    }

    public final void b1(int i, long j, e eVar) {
        new g6a(eVar, j, this.f1[1], new uq7(this, j, i, (byte) 2)).show();
    }

    public final float c0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i3 >= wkaVarArr.length) {
                break;
            }
            wka wkaVar = wkaVarArr[i3];
            if (wkaVar != null) {
                int i5 = wkaVar.y;
                if ((z && i == 8 && A0(i5)) || i5 == i) {
                    i4++;
                    width = wkaVarArr[i3].getTranslationX();
                }
            }
            i3++;
        }
        if (i4 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void c1(int i, long j, e eVar) {
        sk.s0(eVar, rf6.M0(2131751521, null), pm.X2(rf6.a0(null, null, 2131744213, getStoriesController().v(i, j))), rf6.M0(2131751521, null), true, new gy1((Object) this, j, i, (byte) 6));
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i3 >= wkaVarArr.length) {
                return f;
            }
            wka wkaVar = wkaVarArr[i3];
            if (wkaVar != null) {
                int i4 = wkaVar.y;
                if ((z && i == 8 && A0(i4)) || i4 == i) {
                    f = (1.0f - Math.abs(wkaVarArr[i3].getTranslationX() / getWidth())) + f;
                }
            }
            i3++;
        }
    }

    public final void d1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        wue resourceProvider = eVar.getResourceProvider();
        eh ehVar = new eh((Object) this, j, i, (byte) 6);
        Pattern pattern = sk.a;
        sk.O(context, eVar, rf6.M0(2131744200, null), rf6.M0(2131744199, null), rf6.M0(2131744198, null), v, 12, rf6.M0(2131745809, null), resourceProvider, ehVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x045c  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v8 */
    @Override // ss7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i3, Object... objArr) {
        yja yjaVar;
        z77 z77Var;
        e0d e0dVar;
        x0d x0dVar;
        int i4;
        ArrayList arrayList;
        pla plaVar;
        int i5;
        int size;
        int i6;
        boolean z;
        yja yjaVar2;
        int i7;
        int i8;
        yja yjaVar3;
        int i9;
        int i10;
        yja yjaVar4;
        int i11 = ws7.X;
        qb9 qb9Var = this.H;
        qb9 qb9Var2 = this.x;
        jla jlaVar = this.r;
        qb9 qb9Var3 = this.w;
        qb9 qb9Var4 = this.s;
        e eVar = this.k1;
        ela elaVar = this.y;
        pla plaVar2 = this.n;
        long j = this.c1;
        wka[] wkaVarArr = this.b0;
        kla[] klaVarArr = this.i1;
        if (i == i11) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != klaVarArr[intValue3].p) {
                if (this.j1 == null || !klaVarArr[intValue3].a.isEmpty() || klaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    qb9Var = plaVar2;
                } else if (intValue3 == 1) {
                    qb9Var = qb9Var4;
                } else if (intValue3 == 2) {
                    qb9Var = qb9Var3;
                } else if (intValue3 == 3) {
                    qb9Var = jlaVar;
                } else if (intValue3 == 4) {
                    qb9Var = qb9Var2;
                } else if (intValue3 != 5) {
                    qb9Var = intValue3 == 15 ? elaVar : null;
                }
                if (qb9Var != null) {
                    for (int i12 = 0; i12 < wkaVarArr.length; i12++) {
                        wka wkaVar = wkaVarArr[i12];
                        if (wkaVar != null && (yjaVar2 = wkaVar.h) != null && yjaVar2.getAdapter() == qb9Var) {
                            wkaVarArr[i12].h.I0();
                        }
                    }
                    qb9Var.f();
                }
                this.U0 = true;
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[2];
            boolean B = nth.B(j);
            int i13 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                klaVarArr[intValue3].f[i13] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                qb9Var = plaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                qb9Var = qb9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                qb9Var = qb9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                qb9Var = jlaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                qb9Var = qb9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                qb9Var = elaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                qb9Var = null;
            }
            int size2 = klaVarArr[i7].a.size();
            if (qb9Var != null) {
                i8 = qb9Var.b();
                if (qb9Var instanceof mb9) {
                    ((mb9) qb9Var).L();
                }
            } else {
                i8 = 0;
            }
            klaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r11 = 1;
                int size3 = arrayList2.size() - 1;
                while (size3 >= 0) {
                    z77 z77Var2 = (z77) arrayList2.get(size3);
                    if (klaVarArr[i7].a(z77Var2, i13, r11, B)) {
                        sparseBooleanArray.put(z77Var2.j1(), r11);
                        kla klaVar = klaVarArr[i7];
                        int i14 = klaVar.m - r11;
                        klaVar.m = i14;
                        if (i14 < 0) {
                            klaVar.m = 0;
                        }
                    }
                    size3--;
                    r11 = 1;
                }
                klaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                kla klaVar2 = klaVarArr[i7];
                if (klaVar2.l) {
                    klaVar2.m = 0;
                }
            } else {
                ?? r10 = 0;
                int i15 = 0;
                while (i15 < arrayList2.size()) {
                    z77 z77Var3 = (z77) arrayList2.get(i15);
                    if (klaVarArr[i7].a(z77Var3, i13, r10, B)) {
                        sparseBooleanArray.put(z77Var3.j1(), true);
                        kla klaVar3 = klaVarArr[i7];
                        int i16 = klaVar3.n - 1;
                        klaVar3.n = i16;
                        if (i16 < 0) {
                            klaVar3.n = r10;
                        }
                    }
                    i15++;
                    r10 = 0;
                }
                kla klaVar4 = klaVarArr[i7];
                if (klaVar4.o && klaVar4.a.size() > 0) {
                    kla klaVar5 = klaVarArr[i7];
                    klaVar5.k = ((z77) klaVar5.a.get(0)).j1();
                }
                klaVarArr[i7].i[i13] = ((Boolean) objArr[5]).booleanValue();
                kla klaVar6 = klaVarArr[i7];
                if (klaVar6.i[i13]) {
                    int size4 = klaVar6.b[i13].size();
                    if (i13 == 0) {
                        size4 += klaVarArr[i7].m;
                    }
                    klaVarArr[i7].f[i13] = size4;
                }
            }
            if (!booleanValue && i13 == 0) {
                kla klaVar7 = klaVarArr[i7];
                if (klaVar7.i[i13] && this.V0 != 0) {
                    klaVar7.g = true;
                    eVar.getMediaDataController().R0(this.V0, 50, klaVarArr[i7].j[1], 0, i7, this.d, 1, eVar.getClassGuid(), klaVarArr[i7].p, null, null);
                }
            }
            int i17 = i7;
            if (qb9Var != null) {
                yja yjaVar5 = null;
                for (int i18 = 0; i18 < wkaVarArr.length; i18++) {
                    wka wkaVar2 = wkaVarArr[i18];
                    if (wkaVar2 != null && (yjaVar4 = wkaVar2.h) != null && yjaVar4.getAdapter() == qb9Var) {
                        yja yjaVar6 = wkaVarArr[i18].h;
                        yjaVar6.I0();
                        yjaVar5 = yjaVar6;
                    }
                }
                int b = qb9Var.b();
                if (qb9Var != plaVar2) {
                    try {
                        qb9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (plaVar2.b() == i8) {
                    pm.a4(yjaVar5);
                } else {
                    plaVar2.f();
                }
                if (!klaVarArr[i17].a.isEmpty() || klaVarArr[i17].g) {
                    if (yjaVar5 != null && (qb9Var == plaVar2 || b >= i8)) {
                        j(yjaVar5, i8, sparseBooleanArray);
                    }
                } else if (yjaVar5 != null) {
                    j(yjaVar5, i8, sparseBooleanArray);
                }
                if (yjaVar5 != null && !klaVarArr[i17].o) {
                    if (size2 == 0) {
                        for (int i19 = 0; i19 < 2; i19++) {
                            if (wkaVarArr[i19].y == 0) {
                                int L = plaVar2.L(0);
                                w();
                                ((l86) yjaVar5.getLayoutManager()).g1(L, 0);
                            }
                        }
                    } else {
                        for (int i20 = 0; i20 < wkaVarArr.length; i20++) {
                            if (!wkaVarArr[i20].e() && (yjaVar3 = wkaVarArr[i20].h) != null) {
                                int i21 = 0;
                                int i22 = 0;
                                for (int i23 = 0; i23 < yjaVar3.getChildCount(); i23++) {
                                    View childAt = yjaVar3.getChildAt(i23);
                                    if (childAt instanceof wla) {
                                        wla wlaVar = (wla) childAt;
                                        int messageId = wlaVar.getMessageId();
                                        i22 = wlaVar.getTop();
                                        i21 = messageId;
                                    }
                                    if (childAt instanceof qia) {
                                        qia qiaVar = (qia) childAt;
                                        int j1 = qiaVar.getMessage().j1();
                                        i22 = qiaVar.getTop();
                                        i21 = j1;
                                    }
                                    if (childAt instanceof mia) {
                                        mia miaVar = (mia) childAt;
                                        i21 = miaVar.getMessage().j1();
                                        i22 = miaVar.getTop();
                                    }
                                    if (i21 != 0) {
                                        break;
                                    }
                                }
                                if (i21 != 0) {
                                    int i24 = wkaVarArr[i20].y;
                                    if (n0(i24)) {
                                        rla C1 = C1(i24);
                                        if (C1 != null && C1.s != null) {
                                            i9 = 0;
                                            while (i9 < C1.s.i.size()) {
                                                if (i21 == ((z77) C1.s.i.get(i9)).j1()) {
                                                    break;
                                                } else {
                                                    i9++;
                                                }
                                            }
                                        }
                                        i9 = -1;
                                        i10 = i9;
                                    } else if (i24 >= 0 && i24 < klaVarArr.length) {
                                        i9 = 0;
                                        while (true) {
                                            if (i9 >= klaVarArr[i24].a.size()) {
                                                i9 = -1;
                                                break;
                                            } else if (i21 == ((z77) klaVarArr[i24].a.get(i9)).j1()) {
                                                break;
                                            } else {
                                                i9++;
                                            }
                                        }
                                        i10 = klaVarArr[i24].m + i9;
                                    }
                                    if (i9 >= 0) {
                                        w();
                                        ((l86) yjaVar3.getLayoutManager()).g1(i10, (-wkaVarArr[i20].h.getPaddingTop()) + i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            kla klaVar8 = klaVarArr[i17];
            if (klaVar8.o) {
                if (klaVar8.a.size() == 0) {
                    O0(i17);
                } else {
                    klaVarArr[i17].o = false;
                }
            }
            this.U0 = true;
            return;
        }
        pla plaVar3 = plaVar2;
        if (i == ws7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            iqb O0 = nth.y(j) ? eVar.getMessagesController().O0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (gd2.T(O0)) {
                if (longValue2 == 0 && this.V0 != 0) {
                    i5 = 1;
                    ArrayList arrayList3 = (ArrayList) objArr[0];
                    size = arrayList3.size();
                    i6 = 0;
                    z = false;
                    int i25 = -1;
                    while (i6 < size) {
                        int i26 = size;
                        int i27 = 0;
                        while (i27 < klaVarArr.length) {
                            ArrayList arrayList4 = arrayList3;
                            if (klaVarArr[i27].b(((Integer) arrayList3.get(i6)).intValue(), i5) != null) {
                                i25 = i27;
                                z = true;
                            }
                            i27++;
                            arrayList3 = arrayList4;
                        }
                        i6++;
                        size = i26;
                    }
                    if (z) {
                        this.U0 = true;
                        if (plaVar3 != null) {
                            plaVar3.f();
                        }
                        if (qb9Var4 != null) {
                            qb9Var4.f();
                        }
                        if (qb9Var3 != null) {
                            qb9Var3.f();
                        }
                        if (jlaVar != null) {
                            jlaVar.X(false);
                        }
                        if (qb9Var2 != null) {
                            qb9Var2.f();
                        }
                        if (elaVar != null) {
                            elaVar.f();
                        }
                        if (qb9Var != null) {
                            qb9Var.f();
                        }
                        if (i25 == 0 || i25 == 1 || i25 == 2 || i25 == 4) {
                            N0(true);
                        }
                    }
                    R(i25);
                    return;
                }
                if (longValue2 != O0.id) {
                    return;
                }
            } else if (longValue2 != 0) {
                return;
            }
            i5 = 0;
            ArrayList arrayList32 = (ArrayList) objArr[0];
            size = arrayList32.size();
            i6 = 0;
            z = false;
            int i252 = -1;
            while (i6 < size) {
            }
            if (z) {
            }
            R(i252);
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != j) {
                return;
            }
            ArrayList arrayList5 = (ArrayList) objArr[1];
            boolean B2 = nth.B(j);
            int i28 = 0;
            boolean z2 = false;
            while (i28 < arrayList5.size()) {
                z77 z77Var4 = (z77) arrayList5.get(i28);
                if (z77.s1(z77Var4.k) == null || z77Var4.C5()) {
                    arrayList = arrayList5;
                    plaVar = plaVar3;
                } else {
                    int i0 = cw6.i0(z77Var4.k);
                    plaVar = plaVar3;
                    if (i0 == -1) {
                        return;
                    }
                    kla klaVar9 = klaVarArr[i0];
                    arrayList = arrayList5;
                    if (klaVar9.l) {
                        if (klaVar9.a(z77Var4, z77.E0(z77Var4.k) == j ? 0 : 1, true, B2)) {
                            this.O0[i0] = 1;
                            z2 = true;
                        }
                    }
                }
                i28++;
                arrayList5 = arrayList;
                plaVar3 = plaVar;
            }
            pla plaVar4 = plaVar3;
            boolean z3 = true;
            if (z2) {
                this.U0 = true;
                int i29 = 0;
                while (i29 < wkaVarArr.length) {
                    int i30 = wkaVarArr[i29].y;
                    qb9 qb9Var5 = i30 == 0 ? plaVar4 : i30 == z3 ? qb9Var4 : i30 == 2 ? qb9Var3 : i30 == 3 ? jlaVar : i30 == 4 ? qb9Var2 : i30 == 5 ? qb9Var : i30 == 15 ? elaVar : null;
                    if (qb9Var5 != null) {
                        qb9Var5.b();
                        plaVar4.f();
                        qb9Var4.f();
                        qb9Var3.f();
                        jlaVar.X(false);
                        qb9Var2.f();
                        elaVar.f();
                        qb9Var.f();
                    }
                    i29++;
                    z3 = true;
                }
                T1(z3);
                return;
            }
            return;
        }
        if (i == ws7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.V0) {
                int i31 = l.longValue() == j ? 0 : 1;
                for (kla klaVar10 : klaVarArr) {
                    klaVar10.d(i31, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i32 = ws7.j2;
        int i33 = ws7.h2;
        int i34 = ws7.i2;
        if (i == i32 || i == i34 || i == i33) {
            if (i != i33 && i != i34) {
                if (((z77) objArr[0]).T == 0) {
                    for (int i35 = 0; i35 < wkaVarArr.length; i35++) {
                        int childCount = wkaVarArr[i35].h.getChildCount();
                        for (int i36 = 0; i36 < childCount; i36++) {
                            View childAt2 = wkaVarArr[i35].h.getChildAt(i36);
                            if (childAt2 instanceof mia) {
                                mia miaVar2 = (mia) childAt2;
                                if (miaVar2.getMessage() != null) {
                                    miaVar2.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i37 = 0; i37 < wkaVarArr.length; i37++) {
                wka wkaVar3 = wkaVarArr[i37];
                if (wkaVar3 != null && (yjaVar = wkaVar3.h) != null) {
                    int childCount2 = yjaVar.getChildCount();
                    for (int i38 = 0; i38 < childCount2; i38++) {
                        View childAt3 = wkaVarArr[i37].h.getChildAt(i38);
                        if (childAt3 instanceof mia) {
                            mia miaVar3 = (mia) childAt3;
                            if (miaVar3.getMessage() != null) {
                                miaVar3.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == ws7.G5) {
            l8b l8bVar = (l8b) objArr[0];
            lka lkaVar = this.S;
            if (lkaVar == null || l8bVar != lkaVar.s) {
                lka lkaVar2 = this.T;
                if (lkaVar2 == null || l8bVar != lkaVar2.s) {
                    Iterator it = this.b2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        sla slaVar = (sla) it.next();
                        if (slaVar.c.s == l8bVar) {
                            i4 = slaVar.a;
                            break;
                        }
                    }
                } else {
                    i4 = 9;
                }
            } else {
                i4 = 8;
            }
            wka R = R(i4);
            if (R != null) {
                if (R.b != (l8bVar.g() > 0)) {
                    R.b = l8bVar.g() > 0;
                    I1(R, true);
                }
            }
            if (R != null) {
                pm.t2(R.h);
                if (R.h.getLayoutManager() instanceof l86) {
                    rb9 rb9Var = R.h;
                    A(R, rb9Var, (l86) rb9Var.getLayoutManager());
                }
            }
            qka qkaVar = this.s1;
            if (qkaVar != null) {
                qkaVar.g0();
                return;
            }
            return;
        }
        if (i == ws7.E5) {
            for (wka wkaVar4 : wkaVarArr) {
                if (wkaVar4 != null && wkaVar4.h != null && n0(wkaVar4.y)) {
                    if (!p0() || wkaVar4.h.getAdapter() == null) {
                        for (int i39 = 0; i39 < wkaVar4.h.getChildCount(); i39++) {
                            View childAt4 = wkaVar4.h.getChildAt(i39);
                            if (childAt4 instanceof wla) {
                                wla wlaVar2 = (wla) childAt4;
                                wo woVar = wlaVar2.T;
                                if (!wlaVar2.h0 || (z77Var = wlaVar2.n) == null || (e0dVar = z77Var.l) == null || (x0dVar = e0dVar.views) == null) {
                                    wlaVar2.R = false;
                                    woVar.t("", false, true);
                                } else {
                                    int i40 = x0dVar.views_count;
                                    wlaVar2.R = i40 > 0;
                                    woVar.t(pm.p0(i40, 0), true, true);
                                }
                            }
                        }
                    } else {
                        pm.t2(wkaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == ws7.l3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.J.E(true);
                T1(true);
                z();
                return;
            }
            return;
        }
        int i41 = ws7.m3;
        gla glaVar = this.K;
        if (i == i41) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                glaVar.F(true);
                T1(true);
                z();
                Z0();
                return;
            }
            return;
        }
        if (i == ws7.r) {
            glaVar.F(true);
            return;
        }
        if (i == ws7.M3) {
            if (((Long) objArr[0]).longValue() == j) {
                T1(true);
                return;
            }
            return;
        }
        if (i == ws7.d4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                nka nkaVar = this.Q;
                if (nkaVar != null) {
                    lqb lqbVar = nkaVar.d;
                    if (lqbVar != null && lqbVar.participants != null) {
                        for (int i42 = 0; i42 < nkaVar.d.participants.participants.size(); i42++) {
                            gkb.a(nkaVar.d.participants.participants.get(i42), longValue4, str);
                        }
                    }
                    for (wka wkaVar5 : wkaVarArr) {
                        if (wkaVar5.y == 7) {
                            pm.a4(wkaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == ws7.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            soc socVar = (soc) objArr[1];
            apc apcVar = (apc) objArr[2];
            for (int i43 = 0; i43 < wkaVarArr.length; i43++) {
                if (wkaVarArr[i43].h.getAdapter() == elaVar) {
                    yja yjaVar7 = wkaVarArr[i43].h;
                    ArrayList arrayList6 = elaVar.n;
                    for (int i44 = 0; i44 < arrayList6.size(); i44++) {
                        z77 z77Var5 = (z77) arrayList6.get(i44);
                        if (z77Var5 != null && z77Var5.I1() == longValue5) {
                            mfc mfcVar = z77Var5.k.media;
                            if (mfcVar instanceof hgc) {
                                hgc hgcVar = (hgc) mfcVar;
                                if (socVar != null) {
                                    hgcVar.poll = socVar;
                                }
                                z77.t6(hgcVar, apcVar);
                                elaVar.g(i44);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        eka ekaVar = this.z0;
        if (ekaVar != null) {
            canvas.save();
            canvas.translate(ekaVar.getX(), ekaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        ea1 ea1Var = this.I0;
        if (ea1Var != null) {
            int i = ea1Var.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(ea1Var.getX(), ea1Var.getY());
                ea1Var.setDrawOverlay(true);
                ea1Var.draw(canvas);
                ea1Var.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof wka) && this.V1 < this.T1) {
            canvas.save();
            canvas.clipRect(0, -this.V1, getWidth(), getHeight() + this.U1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != this.I0 || this.G0 != null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        wka[] wkaVarArr = this.b0;
        float top = wkaVarArr[0].getTop();
        uja ujaVar = this.P;
        if (ujaVar != null && ((i = wkaVarArr[0].y) == 8 || A0(i))) {
            top -= ujaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + pm.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final int e0(int i) {
        wue wueVar = this.u1;
        return wueVar != null ? wueVar.h(i) : ave.v0(null, i, false);
    }

    public final void e1(int i, boolean z) {
        wka[] wkaVarArr = this.b0;
        if (wkaVarArr[0].y == i) {
            return;
        }
        wka wkaVar = wkaVarArr[1];
        wkaVar.y = i;
        wkaVar.setVisibility(0);
        k0();
        E1(true);
        this.a1 = z;
        Z0();
        m(!w0(i));
        M1(true);
    }

    public final void f(View view) {
        wka[] wkaVarArr = this.b0;
        addView(view, Math.max(indexOfChild(wkaVarArr[0]), indexOfChild(wkaVarArr[1])) + 1, g2i.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final void f1(String str) {
        boolean I3 = pm.I3(str);
        e eVar = this.k1;
        if (I3) {
            sk.n0(eVar, str, true, true);
        } else {
            j4h.u(eVar.getParentActivity(), str);
        }
    }

    public final SpannableStringBuilder g() {
        if (this.N1 == null) {
            this.N1 = new SpannableStringBuilder();
            boolean p0 = p0();
            SpannableStringBuilder spannableStringBuilder = this.N1;
            if (p0) {
                spannableStringBuilder.append((CharSequence) rf6.M0(2131746233, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new fn2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) rf6.M0(2131744227, null));
            }
        }
        return this.N1;
    }

    public final boolean g0() {
        return this.k1.getConnectionsManager().getConnectionState() == 3;
    }

    public int g1() {
        return -1;
    }

    public SparseArray<z77> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        wka wkaVar;
        wka wkaVar2;
        l8b l8bVar;
        l8b l8bVar2;
        float f = 1.0f;
        wka[] wkaVarArr = this.b0;
        if (wkaVarArr != null && (wkaVar = wkaVarArr[0]) != null && (wkaVar2 = wkaVarArr[1]) != null && wkaVar.r != null && wkaVar2.r != null) {
            int i = wkaVar.y;
            int i3 = wkaVar2.y;
            boolean z = A0(i) || i == 8;
            boolean z2 = A0(i3) || i3 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - wkaVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - wkaVarArr[1].r.getVisibilityFactor();
                rla C1 = C1(wkaVarArr[0].y);
                if (i == 8 || (C1 != null && (l8bVar2 = C1.s) != null && l8bVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                rla C12 = C1(i3);
                if (i3 != 8 && (C12 == null || (l8bVar = C12.s) == null || l8bVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return pm.V1(visibilityFactor, f, Math.abs(wkaVarArr[0].getTranslationX() / wkaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[1];
        if (wkaVar != null && wkaVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return wkaVarArr[1].y;
            }
            if (Math.abs(wkaVarArr[1].getTranslationX()) < wkaVarArr[1].getMeasuredWidth() / 2.0f) {
                return wkaVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public rb9 getCurrentListView() {
        kka kkaVar;
        wka wkaVar = this.b0[0];
        int i = wkaVar.y;
        return i == 13 ? this.N.getCurrentListView() : i == 14 ? this.O.getCurrentListView() : (i != 12 || (kkaVar = this.M) == null) ? wkaVar.h : kkaVar.a.E0;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.i1[0].q;
    }

    public TextView getSaveItem() {
        return this.h0;
    }

    public t7 getSearchItem() {
        return this.e0;
    }

    public d79 getSearchOptionsItem() {
        return this.j0;
    }

    public int getSectionContentAboveTop() {
        if (this.R1) {
            return Math.min(this.V1, this.T1);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.z0.getCurrentTabId();
        uja ujaVar = this.P;
        if (ujaVar != null && currentTabId == 8) {
            int currentAlbumId = ujaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return A1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public r9c getStoriesArea() {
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
            wka[] wkaVarArr = this.b0;
            if (i >= wkaVarArr.length) {
                return f;
            }
            wka wkaVar = wkaVarArr[i];
            if (wkaVar != null) {
                f = ((1.0f - Math.abs(wkaVar.getTranslationX() / getWidth())) * wkaVar.y) + f;
            }
            i++;
        }
    }

    public ArrayList<dwe> getThemeDescriptions() {
        ArrayList<dwe> arrayList = new ArrayList<>();
        arrayList.add(new dwe(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.t6));
        int i = ave.t8;
        arrayList.add(new dwe(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        t7 t7Var = this.l0;
        if (t7Var != null) {
            arrayList.add(new dwe(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        }
        t7 t7Var2 = this.k0;
        if (t7Var2 != null) {
            arrayList.add(new dwe(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = ave.s8;
        ImageView imageView = this.t0;
        arrayList.add(new dwe(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (cwe) null, i3));
        arrayList.add(new dwe(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (cwe) null, ave.pi));
        eka ekaVar = this.z0;
        arrayList.add(new dwe(ekaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.oi));
        arrayList.add(new dwe(ekaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.ni));
        arrayList.add(new dwe(ekaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.qi));
        ea1 ea1Var = this.I0;
        if (ea1Var != null) {
            arrayList.add(new dwe(ea1Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (cwe) null, ave.p7));
            arrayList.add(new dwe(ea1Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (cwe) null, ave.o7));
            arrayList.add(new dwe(ea1Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (cwe) null, ave.s7));
            arrayList.add(new dwe(ea1Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (cwe) null, ave.u7));
        }
        final int i4 = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i4 >= wkaVarArr.length) {
                return arrayList;
            }
            cwe cweVar = new cwe() { // from class: kja
                @Override // cwe
                public final void b() {
                    wka[] wkaVarArr2 = tla.this.b0;
                    int i5 = i4;
                    yja yjaVar = wkaVarArr2[i5].h;
                    if (yjaVar != null) {
                        int childCount = yjaVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = wkaVarArr2[i5].h.getChildAt(i6);
                            if (childAt instanceof xla) {
                                xla xlaVar = (xla) childAt;
                                for (int i7 = 0; i7 < 6; i7++) {
                                    xlaVar.a[i7].e.invalidate();
                                }
                            } else if (childAt instanceof f09) {
                                ((f09) childAt).w(0);
                            } else if (childAt instanceof whf) {
                                ((whf) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // cwe
                public final void a(float f) {
                }
            };
            arrayList.add(new dwe(wkaVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
            arrayList.add(new dwe(wkaVarArr[i4].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.c6));
            arrayList.add(new dwe(wkaVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
            int i5 = ave.b6;
            arrayList.add(new dwe(wkaVarArr[i4].h, 0, new Class[]{fe6.class}, new String[]{"progressBar"}, (Drawable[]) null, (cwe) null, i5));
            arrayList.add(new dwe(wkaVarArr[i4].h, 0, new Class[]{whf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, cweVar, ave.h6));
            arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.I7));
            arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.J7));
            arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.K7));
            arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.L7));
            arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.M7));
            arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.N7));
            arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.O7));
            int i6 = ave.c7;
            arrayList.add(new dwe(wkaVarArr[i4].h, TLObject.FLAG_13, new Class[]{qia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i6));
            int i7 = ave.e7;
            arrayList.add(new dwe(wkaVarArr[i4].h, TLObject.FLAG_14, new Class[]{qia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i7));
            arrayList.add(new dwe(wkaVarArr[i4].h, 8, new Class[]{qia.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (cwe) null, ave.ij));
            arrayList.add(new dwe(wkaVarArr[i4].h, 0, new Class[]{fe6.class}, new String[]{"progressBar"}, (Drawable[]) null, (cwe) null, i5));
            arrayList.add(new dwe(wkaVarArr[i4].h, TLObject.FLAG_13, new Class[]{mia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i6));
            arrayList.add(new dwe(wkaVarArr[i4].h, TLObject.FLAG_14, new Class[]{mia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i7));
            arrayList.add(new dwe(wkaVarArr[i4].h, TLObject.FLAG_13, new Class[]{tia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i6));
            arrayList.add(new dwe(wkaVarArr[i4].h, TLObject.FLAG_14, new Class[]{tia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i7));
            arrayList.add(new dwe(wkaVarArr[i4].h, TLObject.FLAG_13, new Class[]{xla.class}, (Paint) null, (Drawable[]) null, cweVar, i6));
            arrayList.add(new dwe(wkaVarArr[i4].h, TLObject.FLAG_14, new Class[]{xla.class}, (Paint) null, (Drawable[]) null, cweVar, i7));
            arrayList.add(new dwe(wkaVarArr[i4].h, 0, new Class[]{dx2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (cwe) null, ave.ui));
            arrayList.add(new dwe(wkaVarArr[i4].h, TLObject.FLAG_13, new Class[]{dx2.class}, (Paint) null, (Drawable[]) null, cweVar, i6));
            arrayList.add(new dwe(wkaVarArr[i4].h, TLObject.FLAG_14, new Class[]{dx2.class}, (Paint) null, (Drawable[]) null, cweVar, i7));
            arrayList.add(new dwe(wkaVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (cwe) null, ave.V6));
            arrayList.add(new dwe(wkaVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A6));
            arrayList.add(new dwe(wkaVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.s6));
            i4++;
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(zka zkaVar, e eVar, long j, int i) {
        String p = j > 0 ? iif.p(gg7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j))) : gd2.K(false, gg7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j)));
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        dd8.r(sb, gg7.w1(eVar.getCurrentAccount()).S2, "/", p, "/a/");
        sb.append(i);
        zkaVar.p0(R.drawable.media_share, new lea((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 2), rf6.M0(2131744206, null), false, true);
    }

    public final boolean h0() {
        SparseArray[] sparseArrayArr;
        z77 z77Var;
        fac facVar;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (true) {
                sparseArrayArr = this.S0;
                if (i3 >= sparseArrayArr[i].size()) {
                    break;
                }
                arrayList.add(Integer.valueOf(sparseArrayArr[i].keyAt(i3)));
                i3++;
            }
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                Object obj = arrayList.get(i4);
                i4++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0 && (z77Var = (z77) sparseArrayArr[i].get(num.intValue())) != null && (facVar = z77Var.k) != null && facVar.noforwards) {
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

    public final void h1(ArrayList arrayList, boolean z) {
        lka lkaVar = this.S;
        if (lkaVar == null || lkaVar.s == null) {
            return;
        }
        e eVar = this.k1;
        if (z && arrayList.size() > eVar.getMessagesController().r4.H2.f()) {
            c50.w(rf6.G(eVar.getMessagesController().r4.H2.f(), "StoriesPinLimit", new Object[0]), j41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        l8b l8bVar = lkaVar.s;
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
        boolean z3 = arrayList3.size() > gg7.w1(i).r4.H2.f();
        if (!z3) {
            boolean z4 = arrayList2.size() != arrayList3.size();
            if (!z4) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList2.size()) {
                        break;
                    }
                    if (arrayList2.get(i3) != arrayList3.get(i3)) {
                        z4 = true;
                        break;
                    }
                    i3++;
                }
            }
            if (z4) {
                arrayList2.clear();
                arrayList2.addAll(arrayList3);
                l8bVar.d(true);
                zme zmeVar = new zme();
                zmeVar.id.addAll(arrayList2);
                zmeVar.peer = gg7.w1(i).n1(l8bVar.d);
                ConnectionsManager.getInstance(i).sendRequest(zmeVar, new mf1((byte) 13));
            }
            z2 = z3;
        }
        if (z2) {
            c50.w(rf6.G(eVar.getMessagesController().r4.H2.f(), "StoriesPinLimit", new Object[0]), j41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            j41.b0(eVar).I(R.raw.ic_pin, pm.X2(rf6.G(arrayList.size(), "StoriesPinned", new Object[0])), rf6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            c50.w(rf6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), j41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final void i(zka zkaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = zkaVar.p0(R.drawable.msg_zoomin, new Runnable(this) { // from class: fja
            public final /* synthetic */ tla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                tla tlaVar = this.b;
                switch (b2) {
                    case 0:
                        tlaVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        tlaVar.W1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, rf6.M0(2131748256, null), false, false);
        final byte b2 = 1;
        viewArr[1] = zkaVar.p0(R.drawable.msg_zoomout, new Runnable(this) { // from class: fja
            public final /* synthetic */ tla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                tla tlaVar = this.b;
                switch (b22) {
                    case 0:
                        tlaVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        tlaVar.W1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, rf6.M0(2131748255, null), false, false);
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

    public final boolean i0(int i) {
        if (i == 0) {
            return true;
        }
        if (((i == 8 || A0(i)) && TextUtils.isEmpty(getStoriesHashtag())) || i == 9 || i == 11 || i == 13) {
            return true;
        }
        return i == 14 && this.O != null;
    }

    public final boolean i1(MotionEvent motionEvent, boolean z) {
        wka wkaVar;
        rja rjaVar;
        int closestTab = getClosestTab();
        eka ekaVar = this.z0;
        int i = -1;
        int i3 = ekaVar.S.get(ekaVar.n + (z ? 1 : -1), -1);
        uja ujaVar = this.P;
        if (ujaVar != null) {
            if (A0(closestTab) || closestTab == 8) {
                trf trfVar = ujaVar.b;
                i = trfVar.f0.get(trfVar.J + (z ? 1 : -1), -1);
            } else if (A0(i3) || i3 == 8) {
                i = ujaVar.getCurrentAlbumId();
            }
            if (i == 0) {
                i3 = 8;
            } else if (i > 0) {
                i3 = A1(i).a;
            }
        }
        if (i3 >= 0) {
            if (this.e0 == null || q()) {
                this.f0 = X(0.0f);
                Q1(0.0f);
            } else {
                setSearchItemVisibility(z0() ? 8 : 4);
                this.f0 = 0.0f;
            }
            if ((!this.M0 || getSelectedTab() != 11) && (!p() || !this.r1 || (getClosestTab() != 8 && !A0(getClosestTab())))) {
                wka[] wkaVarArr = this.b0;
                wka wkaVar2 = wkaVarArr[0];
                if (wkaVar2 != null && wkaVar2.y == 13 && (rjaVar = this.N) != null) {
                    hs0 hs0Var = rjaVar.n;
                    if (!z) {
                    }
                }
                wka wkaVar3 = wkaVarArr[0];
                sja sjaVar = this.O;
                if (wkaVar3 != null && wkaVar3.y == 14 && sjaVar != null) {
                    hs0 hs0Var2 = sjaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (wkaVar = wkaVarArr[0]) == null || wkaVar.y != 13) && ((sjaVar == null || !sjaVar.h()) && (ujaVar == null || !ujaVar.f))) {
                    M1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    k0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    ekaVar.setEnabled(false);
                    wka wkaVar4 = wkaVarArr[1];
                    wkaVar4.y = i3;
                    wkaVar4.setVisibility(0);
                    this.a1 = z;
                    E1(true);
                    if (z) {
                        wkaVarArr[1].setTranslationX(wkaVarArr[0].getMeasuredWidth());
                    } else {
                        wkaVarArr[1].setTranslationX(-wkaVarArr[0].getMeasuredWidth());
                    }
                    a1(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void j(yja yjaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = yjaVar.getChildCount();
        View view = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = yjaVar.getChildAt(i3);
            if (childAt instanceof zm4) {
                view = childAt;
            }
        }
        if (view != null) {
            yjaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new ika(this, yjaVar, sparseBooleanArray, (zm4) view, i));
    }

    public final boolean j0() {
        ArrayList arrayList;
        sja sjaVar = this.O;
        if (sjaVar != null && sjaVar.h()) {
            return sjaVar.g();
        }
        uja ujaVar = this.P;
        if (ujaVar == null || !ujaVar.f) {
            return false;
        }
        if (ujaVar.a()) {
            return true;
        }
        rla reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.y1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    @Override // dh3
    public final void k(hh3 hh3Var) {
        e eVar = this.k1;
        if (eVar == null || !eVar.getMessagesController().S1().J(hh3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        efb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = hh3Var.getDialogId();
        b9b a = b9b.a((rb9) hh3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) ? pm.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public final void k0() {
        pm.r(this.D0);
        wl1 wl1Var = this.B0;
        if (wl1Var.getTag() == null) {
            return;
        }
        wl1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(wl1Var, (Property<wl1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(wl1Var, (Property<wl1, Float>) View.TRANSLATION_Y, (-pm.M(48.0f)) + this.F0));
        this.C0.setInterpolator(t43.g);
        this.C0.addListener(new fka(this, (byte) 0));
        this.C0.start();
    }

    public final void k1(vb9 vb9Var) {
        if (vb9Var instanceof pla) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (vb9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        ela elaVar = this.y;
        if (vb9Var == elaVar) {
            elaVar.r = null;
        }
    }

    @Override // dh3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return false;
    }

    public final void m(boolean z) {
        d79 d79Var = this.j0;
        if (d79Var == null || this.M1 == z) {
            return;
        }
        this.M1 = z;
        if (z || d79Var.getAnimatedDrawable().e0 >= 20) {
            d79Var.getAnimatedDrawable().L(this.M1 ? 50 : 100);
        } else {
            d79Var.getAnimatedDrawable().L(0);
        }
        d79Var.getAnimatedDrawable().start();
    }

    public boolean m0() {
        return !(this instanceof ei5);
    }

    public final void m1(int i) {
        eka ekaVar;
        if (this.C1 || (ekaVar = this.z0) == null) {
            return;
        }
        this.R0 = true;
        ekaVar.h(null, i, ekaVar.T.get(i));
    }

    public final void n() {
        int i = this.S1;
        int i3 = this.e2;
        r1((pm.M(6.666f) + i) - m2, this.G0);
        int i4 = i + i3;
        r1(i4, this.z0);
        r1(i4, this.s0);
        r1(pm.M(52.0f) + i + i3, this.B0);
        r1(pm.M(4.0f) + i + i3, this.A0);
        r1(pm.M(48.0f) + i + i3, this.P);
        if (this.a2 != i3) {
            this.a2 = i3;
            Runnable runnable = this.Z1;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void n1(float f, int i) {
        eka ekaVar = this.z0;
        if (ekaVar != null) {
            ekaVar.j(f, A0(i) ? 8 : i);
        }
        uja ujaVar = this.P;
        if (ujaVar != null) {
            trf trfVar = ujaVar.b;
            if (A0(i)) {
                trfVar.h(f, z1(i));
            } else if (i == 8) {
                trfVar.h(f, 0);
            }
        }
    }

    public boolean o0() {
        return false;
    }

    public final void o1(ArrayList arrayList, lqb lqbVar) {
        int i = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i >= wkaVarArr.length) {
                if (this.d == 0) {
                    nka nkaVar = this.Q;
                    nkaVar.d = lqbVar;
                    nkaVar.e = arrayList;
                }
                T1(true);
                for (int i3 = 0; i3 < wkaVarArr.length; i3++) {
                    wka wkaVar = wkaVarArr[i3];
                    if (wkaVar.y == 7 && wkaVar.h.getAdapter() != null) {
                        pm.t2(wkaVarArr[i3].h);
                    }
                }
                return;
            }
            wka wkaVar2 = wkaVarArr[i];
            if (wkaVar2.y == 7 && wkaVar2.h.getAdapter() != null && wkaVarArr[i].h.getAdapter().b() != 0 && this.k1.getMessagesController().S1().j.size() > 0) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        byte b = 0;
        int i = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i >= wkaVarArr.length) {
                return;
            }
            yja yjaVar = wkaVarArr[i].h;
            if (yjaVar != null) {
                yjaVar.getViewTreeObserver().addOnPreDrawListener(new jka(this, i, b));
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return D() || this.z0.L || onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        tla tlaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        qka qkaVar = this.s1;
        int i6 = 0;
        int height = qkaVar.f() != null ? qkaVar.f().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i3);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt == null || childAt.getVisibility() == 8) {
                tlaVar = this;
                i4 = i;
            } else if (childAt instanceof wka) {
                tlaVar = this;
                i4 = i;
                tlaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                yja yjaVar = ((wka) childAt).h;
                yjaVar.setPadding(yjaVar.getPaddingLeft(), yjaVar.i3, yjaVar.getPaddingRight(), yjaVar.j3);
            } else {
                tlaVar = this;
                i4 = i;
                i5 = i3;
                tlaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                i6++;
                this = tlaVar;
                i = i4;
                i3 = i5;
            }
            i5 = i3;
            i6++;
            this = tlaVar;
            i = i4;
            i3 = i5;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.C1) {
            e eVar = this.k1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).i() && !D() && !t0()) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.q1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.q1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    wj5 wj5Var = this.t1;
                    if (wj5Var != null) {
                        wj5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.m1 && !this.n1) {
                    if (motionEvent.getY() >= pm.M(90.0f) + this.S1) {
                        this.l1 = motionEvent.getPointerId(0);
                        this.n1 = true;
                        this.o1 = (int) motionEvent.getX();
                        this.p1 = (int) motionEvent.getY();
                        this.q1.clear();
                        return this.m1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.l1) {
                    int x = (int) (motionEvent.getX() - this.o1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.p1);
                    boolean z = this.m1;
                    wka[] wkaVarArr = this.b0;
                    if (z && (!this.a1 ? x < 0 : x > 0)) {
                        if (!i1(motionEvent, x < 0)) {
                            this.n1 = true;
                            this.m1 = false;
                            wkaVarArr[0].setTranslationX(0.0f);
                            wkaVarArr[1].setTranslationX(this.a1 ? wkaVarArr[0].getMeasuredWidth() : -wkaVarArr[0].getMeasuredWidth());
                            n1(0.0f, wkaVarArr[1].y);
                            a1(getTabProgress());
                        }
                    }
                    if (this.n1 && !this.m1) {
                        if (Math.abs(x) >= pm.d1(true, 0.3f) && Math.abs(x) > abs) {
                            i1(motionEvent, x < 0);
                        }
                    } else if (this.m1) {
                        wkaVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            wkaVarArr[1].setTranslationX(wkaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            wkaVarArr[1].setTranslationX(x - wkaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / wkaVarArr[0].getMeasuredWidth();
                        if (q()) {
                            this.f0 = X(abs2);
                            Q1(abs2);
                            float W = W(abs2);
                            this.g0 = W;
                            this.i0.setVisibility((W == 0.0f || !q() || o0()) ? 4 : 0);
                        } else {
                            this.f0 = 0.0f;
                        }
                        M1(false);
                        n1(abs2, wkaVarArr[1].y);
                        a1(getTabProgress());
                        Z0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.l1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    y1(motionEvent);
                }
                return this.m1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean p0 = p0();
        long j = this.c1;
        e eVar = this.k1;
        if (p0) {
            s8d b2 = gg7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j));
            return b2 != null && b2.bot && b2.bot_can_edit;
        }
        if (z0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().S1().g(j);
    }

    public final boolean p0() {
        s8d b2;
        long j = this.c1;
        return j > 0 && (b2 = gg7.w1(this.k1.getCurrentAccount()).b2(Long.valueOf(j))) != null && b2.bot;
    }

    public final void p1(int i, int i3, int i4, int i5) {
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        n();
        byte b = 0;
        sja sjaVar = this.O;
        if (sjaVar != null) {
            if (sjaVar.Q != i3 || sjaVar.R != i4) {
                sjaVar.Q = i3;
                sjaVar.R = i4;
                sjaVar.setClipChildren(i3 == 0 && i4 == 0);
                sjaVar.h.setClipChildren(i3 == 0 && i4 == 0);
                sjaVar.q();
            }
            K1();
        }
        for (wka wkaVar : this.b0) {
            if (wkaVar != null) {
                wkaVar.setClipChildren(false);
                N1(wkaVar);
                setPageOverscan(wkaVar.h);
                int paddingTop = wkaVar.h.getPaddingTop();
                yja yjaVar = wkaVar.h;
                int paddingLeft = yjaVar.getPaddingLeft();
                yja yjaVar2 = wkaVar.h;
                int V = V(wkaVar.y);
                yjaVar2.k3 = V;
                int paddingRight = wkaVar.h.getPaddingRight();
                yja yjaVar3 = wkaVar.h;
                int U = U(z0());
                yjaVar3.l3 = U;
                yjaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - wkaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    pm.K(wkaVar.h, new zia(wkaVar, paddingTop2, b));
                }
                wkaVar.r.setPadding(0, i, 0, i5);
                kka kkaVar = this.M;
                if (kkaVar != null && kkaVar.getParent() == wkaVar) {
                    r1(pm.M(56.0f) + i, kkaVar);
                }
                rja rjaVar = this.N;
                if (rjaVar != null && rjaVar.getParent() == wkaVar) {
                    r1(i, rjaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public boolean q() {
        return !(this instanceof ei5);
    }

    public final boolean q0() {
        e eVar;
        if (this.W0 == null || (eVar = this.k1) == null) {
            return false;
        }
        return gd2.V(eVar.getMessagesController().O0(Long.valueOf(this.W0.id)));
    }

    public final void q1(int i, boolean z) {
        this.r0.a(i, z);
        poa poaVar = this.f;
        if (poaVar != null) {
            poaVar.Z(i, z);
        }
    }

    public final boolean r0() {
        if (v0()) {
            return true;
        }
        int closestTab = getClosestTab();
        if (p() && this.r1) {
            return closestTab == 8 || closestTab == 13 || A0(closestTab);
        }
        return false;
    }

    public final boolean s() {
        wka wkaVar;
        wka[] wkaVarArr = this.b0;
        if (wkaVarArr != null && (wkaVar = wkaVarArr[0]) != null) {
            boolean n0 = n0(wkaVar.y);
            int i = this.f1[n0 ? 1 : 0];
            if (i != T(n0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public void s1(boolean z) {
        if (this.r1 != z) {
            this.r1 = z;
            X0();
            poa poaVar = this.f;
            if (poaVar != null) {
                if (z) {
                    S1();
                    poaVar.g0();
                } else {
                    poaVar.L();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.E1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            byte b = 0;
            LinearLayout linearLayout = this.s0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.E1 = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.E1.setDuration(180L);
            this.E1.addListener(new gka(this, z, b));
            this.E1.start();
            if (z) {
                S1();
            }
        }
    }

    public void setChatInfo(lqb lqbVar) {
        lqb lqbVar2 = this.W0;
        boolean z = lqbVar2 != null && lqbVar2.stories_pinned_available;
        this.W0 = lqbVar;
        if (lqbVar != null) {
            long j = lqbVar.migrated_from_chat_id;
            if (j != 0 && this.V0 == 0) {
                this.V0 = -j;
                int i = 0;
                while (true) {
                    kla[] klaVarArr = this.i1;
                    if (i >= klaVarArr.length) {
                        break;
                    }
                    if (klaVarArr[i].b[1].size() == 0) {
                        kla klaVar = klaVarArr[i];
                        klaVar.j[1] = this.W0.migrated_from_max_id;
                        klaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        lqb lqbVar3 = this.W0;
        if (lqbVar3 == null || z == lqbVar3.stories_pinned_available) {
            return;
        }
        eka ekaVar = this.z0;
        if (ekaVar != null) {
            ekaVar.setInitialTabId(o0() ? 9 : 8);
        }
        T1(true);
        E1(false);
    }

    public void setCommonGroupsCount(int i) {
        if (this.d == 0) {
            this.O0[6] = i;
        }
        T1(true);
        z();
    }

    public void setForwardRestrictedHint(wj5 wj5Var) {
        this.t1 = wj5Var;
    }

    public void setMergeDialogId(long j) {
        this.V0 = j;
    }

    public void setNewMediaCounts(int[] iArr) {
        int[] iArr2;
        int i = 0;
        while (true) {
            iArr2 = this.O0;
            if (i > 6 || iArr2[i] >= 0) {
                break;
            } else {
                i++;
            }
        }
        System.arraycopy(iArr, 0, iArr2, 0, 6);
        T1(true);
        z();
        if (this.Q0 != -1) {
            int[] iArr3 = this.j1.a;
            if (iArr3[0] >= 0 && iArr3[1] >= 0) {
                eka ekaVar = this.z0;
                int currentTabId = ekaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && q0() && currentTabId != ekaVar.getFirstTabId()) {
                    int firstTabId = ekaVar.getFirstTabId();
                    ekaVar.setInitialTabId(firstTabId);
                    this.b0[0].y = firstTabId;
                    E1(false);
                }
                this.Q0 = -1;
            }
        }
        if (iArr2[0] >= 0) {
            N0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.Z1 = runnable;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i3, int i4, int i5) {
        this.B1 = i3;
        int i6 = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i6 >= wkaVarArr.length) {
                break;
            }
            wkaVarArr[i6].setTranslationY(this.B1);
            i6++;
        }
        ml3 ml3Var = this.G0;
        if (ml3Var == null) {
            ea1 ea1Var = this.I0;
            if (ea1Var != null) {
                ea1Var.setTranslationY(pm.M(48.0f) + i3);
            }
        } else if (ml3Var != null) {
            ml3Var.setTranslationY(this.B1);
        }
        this.F0 = i3;
        wl1 wl1Var = this.B0;
        wl1Var.setTranslationY((wl1Var.getTag() == null ? -pm.M(48.0f) : 0) + this.F0);
    }

    public void setPagesGlassEngine(j35 j35Var) {
        this.W1 = j35Var;
        sja sjaVar = this.O;
        if (sjaVar != null) {
            sjaVar.setGlassEngine(j35Var);
        }
        for (wka wkaVar : this.b0) {
            if (wkaVar != null) {
                wkaVar.h.setCaptureSectionsDecoratorAllowed(true);
                j35Var.b(wkaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            wka[] wkaVarArr = this.b0;
            if (wkaVarArr != null) {
                for (wka wkaVar : wkaVarArr) {
                    if (wkaVar != null) {
                        yja yjaVar = wkaVar.h;
                        int paddingLeft = yjaVar.getPaddingLeft();
                        yja yjaVar2 = wkaVar.h;
                        int i3 = yjaVar2.i3;
                        int paddingRight = yjaVar2.getPaddingRight();
                        yja yjaVar3 = wkaVar.h;
                        int U = U(z0());
                        yjaVar3.l3 = U;
                        yjaVar.setPadding(paddingLeft, i3, paddingRight, U);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.V1 != i) {
            this.V1 = i;
            invalidate();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setPinnedToTop(boolean z) {
        if (this.a == z) {
            return;
        }
        w();
        this.a = z;
        int i = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i >= wkaVarArr.length) {
                return;
            }
            I1(wkaVarArr[i], true);
            i++;
        }
    }

    public void setUserInfo(t8d t8dVar) {
        t8d t8dVar2 = this.X0;
        boolean z = t8dVar2 != null && t8dVar2.stories_pinned_available;
        this.X0 = t8dVar;
        T1(true);
        if (t8dVar == null || z == t8dVar.stories_pinned_available) {
            return;
        }
        m1(8);
    }

    public void setVisibleHeight(int i) {
        int M;
        this.D1 = i;
        int i3 = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i3 >= wkaVarArr.length) {
                break;
            }
            l32 l32Var = wkaVarArr[i3].r;
            int measuredHeight = getMeasuredHeight();
            wka wkaVar = wkaVarArr[i3];
            l32 l32Var2 = wkaVar.r;
            int i4 = wkaVar.y;
            boolean z = i4 == 8 || A0(i4);
            int M2 = pm.M(12.0f) + pm.M(48.0f) + this.S1 + (z ? pm.M(42.0f) : 0);
            if (l32Var2.a.getMeasuredHeight() > 0) {
                M = l32Var2.a.getMeasuredHeight();
            } else {
                M = pm.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, pm.M(30.0f) + (((M2 << 1) + M) - (l32Var2.getPaddingTop() - l32Var2.getPaddingBottom()))))) / 2.0f;
            l32Var.setTranslationY(f);
            wkaVarArr[i3].n.setTranslationY(-f);
            i3++;
        }
        rja rjaVar = this.N;
        if (rjaVar != null) {
            rjaVar.setVisibleHeight(i);
        }
        sja sjaVar = this.O;
        if (sjaVar != null) {
            sjaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        wka wkaVar;
        wka[] wkaVarArr = this.b0;
        if (wkaVarArr != null && (wkaVar = wkaVarArr[0]) != null && (!this.d1 || !n0(wkaVar.y))) {
            boolean n0 = n0(wkaVarArr[0].y);
            int i = this.f1[n0 ? 1 : 0];
            if (i != T(n0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        wka[] wkaVarArr = this.b0;
        if (wkaVarArr == null) {
            return false;
        }
        for (wka wkaVar : wkaVarArr) {
            if (wkaVar != null && wkaVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final boolean u0() {
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[0];
        return (wkaVar == null || wkaVar.h.getFastScroll() == null || !wkaVarArr[0].h.getFastScroll().n) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u1(int i, boolean z) {
        int i3;
        wka R;
        ala alaVar;
        if (z && getY() != 0.0f && this.c) {
            return;
        }
        if (z && n0(i) && Y(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.c1);
        bundle.putLong("topic_id", this.d);
        kla[] klaVarArr = this.i1;
        if (z && (R = R(0)) != null) {
            ArrayList arrayList = klaVarArr[0].e;
            int K0 = R.s.K0();
            if (K0 >= 0) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        alaVar = null;
                        break;
                    } else {
                        if (K0 <= ((ala) arrayList.get(i4)).b) {
                            alaVar = (ala) arrayList.get(i4);
                            break;
                        }
                        i4++;
                    }
                }
                if (alaVar == null) {
                    alaVar = (ala) c50.g(1, arrayList);
                }
                if (alaVar != null) {
                    i3 = alaVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    q91 q91Var = new q91(klaVarArr[0].q, i3, bundle);
                    q91Var.Q = new g88(this, (byte) 25);
                    this.k1.presentFragment(q91Var);
                }
            }
        }
        i3 = 0;
        if (i != 9) {
        }
        q91 q91Var2 = new q91(klaVarArr[0].q, i3, bundle);
        q91Var2.Q = new g88(this, (byte) 25);
        this.k1.presentFragment(q91Var2);
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.v1.a(e0(ave.X5));
            ze0 ze0Var = this.u0;
            if (ze0Var != null) {
                ze0Var.a(e0(ave.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(ave.s8));
            }
            G1();
            invalidate();
            for (wka wkaVar : this.b0) {
                if (wkaVar != null && wkaVar.P) {
                    wkaVar.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final boolean v0() {
        sja sjaVar = this.O;
        if (sjaVar != null && sjaVar.h()) {
            return true;
        }
        uja ujaVar = this.P;
        return ujaVar != null && ujaVar.f;
    }

    public final void v1(int i) {
        int z1 = z1(getClosestTab());
        uja ujaVar = this.P;
        if (z1 != i) {
            if (ujaVar != null) {
                ujaVar.b.f(i, ujaVar.d.i(i));
                return;
            }
            return;
        }
        ujaVar.setReorderingAlbums(true);
        sla A1 = A1(i);
        lka lkaVar = A1.c;
        wka R = R(A1.a);
        if (R == null) {
            return;
        }
        yja yjaVar = R.h;
        for (int i3 = 0; i3 < yjaVar.getChildCount(); i3++) {
            View childAt = yjaVar.getChildAt(i3);
            if (childAt instanceof wla) {
                ((wla) childAt).l(true, true);
            }
        }
        if (lkaVar != null) {
            if (!lkaVar.y) {
                lkaVar.y = true;
            }
            this.y1 = lkaVar.P();
        }
        M1(true);
    }

    public final void w() {
        bb5 bb5Var;
        View[] viewPages;
        rja rjaVar = this.N;
        if (rjaVar != null && (viewPages = rjaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof qs0) {
                    ((qs0) view).h.c();
                }
            }
        }
        wka[] wkaVarArr = this.b0;
        if (wkaVarArr != null) {
            for (wka wkaVar : wkaVarArr) {
                if (wkaVar != null && (bb5Var = wkaVar.O) != null) {
                    bb5Var.c();
                }
            }
        }
    }

    public final boolean w0(int i) {
        return i == 7 ? this.s1.h0() : (x0() || i == 0 || n0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    public final void w1() {
        int i = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i >= wkaVarArr.length) {
                return;
            }
            int childCount = wkaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = wkaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof dx2) {
                    ImageReceiver photoImage = ((dx2) childAt).getPhotoImage();
                    if (i == 0) {
                        photoImage.x0 = true;
                        photoImage.u0(false);
                    } else {
                        photoImage.x0 = false;
                        photoImage.v0();
                    }
                }
            }
            i++;
        }
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        rja rjaVar;
        kka kkaVar;
        sja sjaVar;
        wka[] wkaVarArr = this.b0;
        int length = wkaVarArr.length;
        for (int i = 0; i < length; i++) {
            wka wkaVar = wkaVarArr[i];
            if (wkaVar != null && wkaVar.getVisibility() == 0) {
                if (wkaVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (xrf.c(wkaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        wkaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (wkaVar.y == 14 && (sjaVar = this.O) != null && sjaVar.getParent() == wkaVar) {
                    for (View view : sjaVar.h.getViewPages()) {
                        if ((view instanceof cz8) && view.getVisibility() == 0) {
                            za zaVar = ((cz8) view).f;
                            pm0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    rb9 currentListView = (wkaVar.y == 12 && (kkaVar = this.M) != null && kkaVar.getParent() == wkaVar) ? kkaVar.a.E0 : (wkaVar.y == 13 && (rjaVar = this.N) != null && rjaVar.getParent() == wkaVar) ? rjaVar.getCurrentListView() : wkaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        pm0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public boolean x0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void x1(boolean z) {
        sla A1 = A1(z1(getClosestTab()));
        lka lkaVar = A1.c;
        if (lkaVar != null && lkaVar.s != null) {
            ArrayList P = lkaVar.P();
            ArrayList arrayList = this.y1;
            boolean z2 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.y1 == null || z2) {
                    lkaVar.s.C(P, true);
                }
            } else if (z2) {
                lkaVar.s.C(this.y1, false);
                lkaVar.f();
            }
        }
        this.y1 = null;
        uja ujaVar = this.P;
        if (z) {
            ujaVar.setReorderingAlbums(false);
        } else {
            ujaVar.d(false, false);
        }
        wka R = R(A1.a);
        if (R != null) {
            yja yjaVar = R.h;
            for (int i = 0; i < yjaVar.getChildCount(); i++) {
                View childAt = yjaVar.getChildAt(i);
                if (childAt instanceof wla) {
                    ((wla) childAt).l(false, true);
                }
            }
        }
        if (lkaVar == null || !lkaVar.y) {
            return;
        }
        lkaVar.y = false;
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
        tla tlaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        wka R = R(0);
        if (R != null && R.getMeasuredHeight() > 0 && R.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(R.getMeasuredWidth(), R.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                qe4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.x1 = true;
                R.h.draw(new Canvas(bitmap2));
                View view = new View(R.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                R.addView(view);
                tlaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new z02(tlaVar, view, R, bitmap2, (byte) 5)).start();
                R.h.setAlpha(0.0f);
                R.h.animate().alpha(1.0f).setUpdateListener(new f2a(R, (byte) 12)).setDuration(200L).start();
                nla nlaVar = tlaVar.j1;
                int[] iArr = nlaVar.c;
                arrayList = nlaVar.n[0].a;
                kla[] klaVarArr = tlaVar.i1;
                kla klaVar = klaVarArr[0];
                int[] iArr2 = klaVar.f;
                iArr2[1] = 0;
                b = klaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                klaVar.h = false;
                long j = tlaVar.c1;
                tlaVar.C0(0, !nth.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                tlaVar.N0(false);
                tlaVar.s1.g0();
                boolean B = nth.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    z77 z77Var = (z77) arrayList.get(i);
                    kla klaVar2 = klaVarArr[0];
                    byte b2 = klaVar2.q;
                    if (b2 == 0) {
                        klaVar2.a(z77Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (z77.f4(z77Var.k)) {
                            klaVarArr[0].a(z77Var, 0, false, B);
                        }
                    } else if (!z77.f4(z77Var.k)) {
                        klaVarArr[0].a(z77Var, 0, false, B);
                    }
                }
            }
        }
        tlaVar = this;
        nla nlaVar2 = tlaVar.j1;
        int[] iArr3 = nlaVar2.c;
        arrayList = nlaVar2.n[0].a;
        kla[] klaVarArr2 = tlaVar.i1;
        kla klaVar3 = klaVarArr2[0];
        int[] iArr22 = klaVar3.f;
        iArr22[1] = 0;
        b = klaVar3.q;
        if (b != 0) {
        }
        klaVar3.h = false;
        long j3 = tlaVar.c1;
        tlaVar.C0(0, !nth.B(j3) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        tlaVar.N0(false);
        tlaVar.s1.g0();
        boolean B2 = nth.B(j3);
        while (i < arrayList.size()) {
        }
    }

    public boolean y0() {
        return false;
    }

    public final void y1(MotionEvent motionEvent) {
        float f;
        float f2;
        float measuredWidth;
        VelocityTracker velocityTracker = this.q1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.J0);
            byte b = 1;
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.q1.getXVelocity();
                f2 = this.q1.getYVelocity();
                if (!this.m1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    i1(motionEvent, f < 0.0f);
                }
            }
            if (this.m1) {
                wka[] wkaVarArr = this.b0;
                float x = wkaVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                this.b1 = Math.abs(x) < ((float) wkaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f2a(this, (byte) 11));
                boolean z = this.b1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(wkaVarArr[0], (Property<wka, Float>) property, 0.0f), ObjectAnimator.ofFloat(wkaVarArr[1], (Property<wka, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(wkaVarArr[0], (Property<wka, Float>) property, 0.0f), ObjectAnimator.ofFloat(wkaVarArr[1], (Property<wka, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = wkaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(wkaVarArr[0], (Property<wka, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(wkaVarArr[1], (Property<wka, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(wkaVarArr[0], (Property<wka, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(wkaVarArr[1], (Property<wka, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.Y0.setInterpolator(j2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (pm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.Y0.setDuration(Math.max(ws7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.Y0.addListener(new fka(this, b));
                this.Y0.start();
                this.Z0 = true;
                this.m1 = false;
                Z0();
            } else {
                this.n1 = false;
                setHeaderEnabled(true);
                this.z0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.q1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.q1 = null;
            }
        }
    }

    public final void z() {
        eka ekaVar = this.z0;
        if (ekaVar.e(ekaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = ekaVar.getFirstTabId();
        ekaVar.setInitialTabId(firstTabId);
        this.b0[0].y = firstTabId;
        E1(false);
        int[] iArr = this.j1.a;
        this.Q0 = (iArr[0] < 0 || iArr[1] < 0) ? ekaVar.getCurrentTabId() : -1;
    }

    public boolean z0() {
        return false;
    }

    public final int z1(int i) {
        sla B1 = B1(i);
        if (B1 == null) {
            return -1;
        }
        return B1.b;
    }

    public void R0() {
    }

    public void X0() {
    }

    @Override // dh3
    public final void r() {
    }

    public void Q0(SparseArray sparseArray) {
    }

    public void Y0(boolean z) {
    }

    public int j1(int i) {
        return i;
    }

    @Override // dh3
    public final void o(hh3 hh3Var) {
    }

    @Override // dh3
    public final void u(hh3 hh3Var) {
    }

    @Override // dh3
    public final void v(hh3 hh3Var) {
    }
}
