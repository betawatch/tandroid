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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class uqa extends FrameLayout implements tie, uv7, ti3, ef9 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final hj3 j2 = new hj3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = nm.M(7.0f);
    public static final int m2 = nm.M(7.0f) + nm.M(14.0f);
    public final bt1 A0;
    public final pta A1;
    public final om1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final ona D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final cn3 G0;
    public long G1;
    public final npa H;
    public final FrameLayout H0;
    public boolean H1;
    public final lpa I;
    public final ra1 I0;
    public int I1;
    public final ipa J;
    public final int J0;
    public final f98 J1;
    public final gqa K;
    public final Paint K0;
    public wdb K1;
    public final hqa L;
    public boolean L0;
    public float L1;
    public final gpa M;
    public boolean M0;
    public boolean M1;
    public final koa N;
    public id9 N0;
    public SpannableStringBuilder N1;
    public final loa O;
    public final int[] O0;
    public int O1;
    public final noa P;
    public int P0;
    public kn0 P1;
    public final jpa Q;
    public int Q0;
    public nn0 Q1;
    public final m16 R;
    public boolean R0;
    public boolean R1;
    public final hpa S;
    public final SparseArray[] S0;
    public int S1;
    public final hpa T;
    public int T0;
    public int T1;
    public final tpa U;
    public boolean U0;
    public int U1;
    public final tpa V;
    public long V0;
    public int V1;
    public final tpa W;
    public vub W0;
    public c65 W1;
    public rzc X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final qpa a0;
    public boolean a1;
    public int a2;
    public final kp4 b;
    public final spa[] b0;
    public boolean b1;
    public final HashMap b2;
    public final boolean c;
    public final r7 c0;
    public final long c1;
    public final HashMap c2;
    public final long d;
    public final r7 d0;
    public boolean d1;
    public int d2;
    public final a e;
    public final r7 e0;
    public boolean e1;
    public int e2;
    public final mta f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final uoa g1;
    public int g2;
    public final tta h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final kqa[] i1;
    public final sa9 j0;
    public final nqa j1;
    public final r7 k0;
    public final e k1;
    public final r7 l0;
    public int l1;
    public final r7 m0;
    public boolean m1;
    public final pqa n;
    public final r7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final jqa r;
    public final NumberTextView r0;
    public boolean r1;
    public final iqa s;
    public final LinearLayout s0;
    public final mpa s1;
    public final ImageView t0;
    public ym5 t1;
    public final ff0 u0;
    public final wie u1;
    public final ArrayList v0;
    public final z65 v1;
    public final iqa w;
    public final ArrayList w0;
    public final fha w1;
    public final iqa x;
    public final ArrayList x0;
    public boolean x1;
    public final eqa y;
    public final ArrayList y0;
    public ArrayList y1;
    public final zoa z0;
    public wz8 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0911  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0aa1  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0aaa A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v67 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uqa(Context context, long j, nqa nqaVar, int i, ArrayList arrayList, vub vubVar, rzc rzcVar, int i3, int i4, e eVar, mpa mpaVar, int i5, wie wieVar, kn0 kn0Var) {
        super(context);
        float f;
        float f2;
        mta mtaVar;
        byte b;
        byte b2;
        kn0 kn0Var2;
        ?? r13;
        boolean z;
        int i6;
        int i7;
        int i8;
        spa spaVar;
        poa poaVar;
        r7 a;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        oqb oqbVar;
        Context context2 = context;
        long j3 = j;
        vub vubVar2 = vubVar;
        wie wieVar2 = wieVar;
        this.b0 = new spa[2];
        this.v0 = new ArrayList(10);
        this.w0 = new ArrayList(10);
        this.x0 = new ArrayList(10);
        this.y0 = new ArrayList(10);
        this.D0 = new ona(this, (byte) 15);
        this.E0 = new ArrayList();
        this.K0 = new Paint();
        this.Q0 = -1;
        this.S0 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.d1 = false;
        this.e1 = false;
        this.f1 = new int[]{3, 3};
        this.g1 = new uoa(this);
        this.h1 = -5.0f;
        this.i1 = new kqa[9];
        this.F1 = new SparseArray();
        this.I1 = -1;
        this.J1 = new f98((Object) this, (byte) 24);
        this.L1 = 0.0f;
        this.V1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Y1 = new RectF();
        this.a2 = -1;
        this.b2 = new HashMap();
        this.c2 = new HashMap();
        this.f2 = true;
        z65 z65Var = new z65();
        this.v1 = z65Var;
        z65Var.a(e0(aje.X5));
        kn0 kn0Var3 = kn0Var == null ? new kn0(z65Var, z65Var, z65Var) : kn0Var;
        this.c = i5;
        this.u1 = wieVar2;
        kp4 kp4Var = new kp4(context2, wieVar2);
        this.b = kp4Var;
        kp4Var.setIsSingleCell(true);
        qzc b22 = eVar.getMessagesController().b2(Long.valueOf(j3));
        this.j1 = nqaVar;
        this.s1 = mpaVar;
        int[] iArr = nqaVar.c;
        long j4 = nqaVar.s;
        this.d = j4;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j4 == 0 ? i : 0, iArr[7], iArr[8]};
        this.O0 = iArr2;
        xkc xkcVar = rzcVar != null ? rzcVar.main_tab : vubVar2 != null ? vubVar2.main_tab : null;
        if (i3 == 14 || i3 == 10 || i3 == 11 || i3 == 6) {
            this.P0 = i3;
        } else if (b22 != null && b22.bot && b22.bot_has_main_app && b22.bot_can_edit) {
            this.P0 = 13;
        } else if (rzcVar != null && (oqbVar = rzcVar.bot_info) != null && oqbVar.has_preview_medias) {
            this.P0 = 8;
        } else if (xkcVar == xkc.h && ((rzcVar != null && rzcVar.stories_pinned_available) || ((vubVar2 != null && vubVar2.stories_pinned_available) || z0()))) {
            this.P0 = 8;
        } else if (xkcVar != xkc.c || ((rzcVar == null || rzcVar.stargifts_count <= 0) && (vubVar2 == null || vubVar2.stargifts_count <= 0))) {
            if (xkcVar == xkc.a) {
                int i14 = iArr2[1];
                i9 = -1;
                if (i14 == -1 || i14 > 0) {
                    this.P0 = 1;
                }
            } else {
                i9 = -1;
            }
            if (xkcVar == xkc.b && ((i13 = iArr2[5]) == i9 || i13 > 0)) {
                this.P0 = 5;
            } else if (xkcVar == xkc.d && ((i12 = iArr2[3]) == i9 || i12 > 0)) {
                this.P0 = 3;
            } else if (xkcVar == xkc.f && ((i11 = iArr2[4]) == i9 || i11 > 0)) {
                this.P0 = 4;
            } else if (xkcVar == xkc.n && ((i10 = iArr2[2]) == i9 || i10 > 0)) {
                this.P0 = 2;
            } else if ((rzcVar != null && rzcVar.stories_pinned_available) || ((vubVar2 != null && vubVar2.stories_pinned_available) || z0())) {
                this.P0 = getInitialTab();
            } else if ((rzcVar == null || rzcVar.stargifts_count <= 0) && (vubVar2 == null || vubVar2.stargifts_count <= 0)) {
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
                    this.P0 = i16;
                } else {
                    this.P0 = i3;
                }
            } else {
                this.P0 = Q(pe2.V(eVar.getMessagesController().O0(Long.valueOf(-j3))));
                int[] iArr4 = nqaVar.a;
                this.Q0 = (iArr4[0] < 0 || iArr4[1] < 0) ? this.P0 : -1;
            }
        } else {
            this.P0 = 14;
        }
        a1(i3);
        this.W0 = vubVar2;
        this.X0 = rzcVar;
        if (vubVar2 != null) {
            this.V0 = -vubVar2.migrated_from_chat_id;
        }
        this.c1 = j3;
        int i18 = 0;
        while (true) {
            kqa[] kqaVarArr = this.i1;
            if (i18 >= kqaVarArr.length) {
                break;
            }
            kqaVarArr[i18] = new kqa();
            this.i1[i18].j[0] = fj3.B(this.c1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            this.i1[i18].j[1] = Integer.MAX_VALUE;
            L(i18);
            if (this.V0 != 0 && this.W0 != null && this.i1[i18].b[1].size() == 0) {
                kqa kqaVar = this.i1[i18];
                kqaVar.j[1] = this.W0.migrated_from_max_id;
                kqaVar.i[1] = false;
            }
            i18++;
        }
        this.k1 = eVar;
        this.e = eVar.getActionBar();
        this.f = eVar.getSimpleActionBar();
        int[] iArr5 = this.f1;
        int g1 = g1() <= 0 ? fna.p1 : g1();
        iArr5[0] = g1 <= 6 ? Math.max(1, g1) : g1 == 7 ? 6 : 9;
        int[] iArr6 = this.f1;
        int g12 = g1() <= 0 ? fna.q1 : g1();
        iArr6[1] = g12 <= 6 ? Math.max(1, g12) : g12 == 7 ? 6 : 9;
        yv7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        fha fhaVar = new fha(notificationCenter, this);
        fhaVar.b(yv7.X);
        fhaVar.b(yv7.v);
        fhaVar.b(1);
        fhaVar.b(yv7.J);
        fhaVar.b(yv7.h2);
        fhaVar.b(yv7.i2);
        fhaVar.b(yv7.j2);
        fhaVar.b(yv7.G5);
        fhaVar.b(yv7.E5);
        fhaVar.b(yv7.l3);
        fhaVar.b(yv7.m3);
        fhaVar.b(yv7.r);
        fhaVar.b(yv7.M3);
        fhaVar.b(yv7.d4);
        fhaVar.b(yv7.h1);
        this.w1 = fhaVar;
        for (int i19 = 0; i19 < 10; i19++) {
            if (i3 == 4) {
                pl4 pl4Var = new pl4(this, context2, wieVar2, (byte) 1);
                pl4Var.a0.b();
                this.x0.add(pl4Var);
            }
        }
        this.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        this.M0 = false;
        this.N0 = null;
        bt1 bt1Var = this.A0;
        if (bt1Var != null) {
            bt1Var.g(false);
        }
        this.L0 = false;
        Drawable drawable = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
        this.p0 = drawable;
        cke.x(this, drawable, aje.V6, wieVar2, PorterDuff.Mode.MULTIPLY);
        zoa zoaVar = this.z0;
        int currentTabId = zoaVar != null ? zoaVar.getCurrentTabId() : i3;
        this.z0 = H(context);
        for (int i20 = 1; i20 >= 0; i20--) {
            this.S0[i20].clear();
        }
        this.T0 = 0;
        this.E0.clear();
        gqa gqaVar = this.K;
        if (gqaVar != null) {
            gqaVar.x.clear();
        }
        if (this instanceof fl5) {
            f = 10.0f;
        } else {
            mta mtaVar2 = this.f;
            if (mtaVar2 != null) {
                sta E = mtaVar2.E();
                a = E.a(0, R.drawable.outline_header_search);
                if (!o0() && !x0()) {
                    tta a2 = E.a(0, R.drawable.ic_ab_other);
                    this.h = a2;
                    a2.setContentDescription(ki6.L0(2131754834));
                    a2.Y(false, false);
                }
                f = 10.0f;
            } else {
                r6 y = this.e.y();
                y.addOnLayoutChangeListener(new zx0(this, (byte) 4));
                f = 10.0f;
                if (this.c1 == this.k1.getUserConfig().e() && (this.k1 instanceof zs6) && q()) {
                    this.d0 = y.a(11, R.drawable.outline_header_search);
                }
                a = y.a(0, 0);
            }
            r7 K = a.M().K(new s30(this, (byte) 23));
            this.e0 = K;
            bt1 bt1Var2 = this.A0;
            K.setSearchFieldHint(ki6.L0((bt1Var2 != null && bt1Var2.a() && getSelectedTab() == 11) ? 2131745430 : 2131745398));
            K.setContentDescription(ki6.M0(2131745398, "Search"));
            if (this.f != null) {
                ((tta) K).Y(false, false);
            } else {
                K.setTranslationY(nm.M(f));
                setSearchItemVisibility(z0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context2);
        this.i0 = imageView;
        imageView.setContentDescription(ki6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(nm.M(f));
        imageView.setVisibility(4);
        if (this.f != null || o0() || x0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            this.e.addView(imageView, nqh.e(48, 56, 85));
            sa9 sa9Var = new sa9(context2);
            this.j0 = sa9Var;
            sa9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            sa9Var.e(R.raw.options_to_search, 24, 24);
            sa9Var.getAnimatedDrawable().J *= 2.0f;
            sa9Var.getAnimatedDrawable().h = true;
            cke.s(sa9Var, aje.s8, wieVar2, PorterDuff.Mode.SRC_IN);
            sa9Var.setVisibility(8);
            this.e.addView(sa9Var, nqh.e(48, 56, 85));
        }
        imageView.setOnClickListener(new nna(this, (byte) 3));
        tta ttaVar = this.h;
        if (ttaVar != null) {
            ttaVar.setOnClickListener(new nna(this, (byte) 4));
        }
        r7 r7Var = this.e0;
        if (r7Var != null && this.f == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i21 = aje.A6;
            cke.X(searchField, i21, wieVar2);
            cke.D(searchField, aje.Bj, wieVar2);
            cke.v(searchField, i21, wieVar2);
        }
        this.o0 = (byte) 0;
        LinearLayout linearLayout = new LinearLayout(context2);
        this.s0 = linearLayout;
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        linearLayout.setVisibility(4);
        ImageView imageView2 = new ImageView(context2);
        this.t0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        ff0 ff0Var = new ff0(true);
        this.u0 = ff0Var;
        imageView2.setImageDrawable(ff0Var);
        int i22 = aje.s8;
        ff0Var.a(e0(i22));
        int i23 = aje.t8;
        cke.R(imageView2, aje.c0(e0(i23), 1), null, cke.M(i23), wieVar2);
        imageView2.setContentDescription(ki6.M0(2131751964, "Close"));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
        this.E0.add(imageView2);
        imageView2.setOnClickListener(new nna(this, (byte) 0));
        NumberTextView numberTextView = new NumberTextView(context2);
        this.r0 = numberTextView;
        byte b3 = 18;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(nm.o());
        numberTextView.setTextColor(e0(i22));
        linearLayout.addView(numberTextView, nqh.m(1.0f, 0, -1, 18, 0, 0));
        this.E0.add(numberTextView);
        if (!fj3.B(this.c1)) {
            if (!z0()) {
                this.l0 = F(context2, yv7.m1, R.drawable.msg_message, ki6.L0(2131754873));
                this.k0 = F(context2, 100, R.drawable.msg_forward, ki6.L0(2131750505));
            }
            r7 F = F(context2, yv7.n1, R.drawable.msg_pin, ki6.L0(2131746809));
            this.m0 = F;
            F.setVisibility(8);
            r7 F2 = F(context2, yv7.o1, R.drawable.msg_unpin, ki6.L0(2131743293));
            this.n0 = F2;
            F2.setVisibility(8);
            J1();
        }
        this.c0 = F(context2, 101, R.drawable.msg_delete, ki6.M0(2131751521, "Delete"));
        this.n = new pqa(this, context2);
        this.s = new iqa(this, context2, 1);
        this.w = new iqa(this, context2, 2);
        this.x = new iqa(this, context2, 4);
        this.y = new eqa(this, context2, this.k1.getCurrentAccount(), this.k1.getResourceProvider());
        this.H = new npa(this, context2);
        this.U = new tpa(this, context2, 1);
        this.V = new tpa(this, context2, 4);
        this.W = new tpa(this, context2, 3);
        this.a0 = new qpa(this, context2);
        this.I = new lpa(this, context2);
        this.J = new ipa(this, context2);
        this.K = new gqa(this, context2);
        this.L = new hqa(this, context2);
        if (!z0() && !l0() && this.d == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.k1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            gpa gpaVar = new gpa(this, context2, this.k1.getParentLayout(), bundle);
            this.M = gpaVar;
            long j5 = this.c1;
            vh1 vh1Var = gpaVar.a;
            vh1Var.w4 = j5;
            vh1Var.zb = true;
            gpaVar.setClipToOutline(true);
            gpaVar.setOutlineProvider(new hk(b3));
        }
        jpa jpaVar = new jpa(this, context2);
        this.Q = jpaVar;
        if (this.d == 0) {
            jpaVar.e = arrayList;
            jpaVar.d = currentTabId != 7 ? null : vubVar2;
        }
        this.S = new hpa(this, context2, (byte) 0);
        this.R = new m16(new al4(this));
        this.T = new hpa(this, context2, (byte) 1);
        this.r = new jqa(this, context2);
        boolean p0 = p0();
        e eVar2 = this.k1;
        if (p0) {
            this.N = new koa(this, context2, eVar2, this.c1);
        } else if ((eVar2 instanceof ProfileActivity) && (mtaVar = this.f) != null) {
            pta D = mtaVar.D(1592593678, ki6.L0(2131745508), null, null);
            this.A1 = D;
            D.a(true, false);
            D.c(false, false);
        }
        if ((this.k1 instanceof ProfileActivity) && this.h0 == null && this.A1 == null && this.e != null) {
            TextView textView = new TextView(context2);
            this.h0 = textView;
            textView.setText(ki6.L0(2131745508).toUpperCase());
            textView.setTypeface(nm.o());
            int i24 = aje.xi;
            cke.X(textView, i24, wieVar2);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            cke.R(textView, aje.c0(aje.q1(0.15f, e0(i24)), 3), null, cke.K(0.15f, i24), wieVar2);
            textView.setPadding(nm.M(19.0f), 0, nm.M(19.0f), 0);
            this.e.addView(textView, nqh.e(-2, 56, 85));
            b = 1;
            textView.setOnClickListener(new nna(this, b));
            textView.setVisibility(8);
            textView.setAlpha(0.0f);
            textView.setScaleX(0.4f);
            textView.setScaleY(0.4f);
        } else {
            b = 1;
        }
        if (this.k1 instanceof ProfileActivity) {
            e eVar3 = this.k1;
            boolean z2 = b;
            kn0 kn0Var4 = kn0Var3;
            loa loaVar = new loa(this, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) this.k1).a(), wieVar2, kn0Var4);
            this.O = loaVar;
            kn0 kn0Var5 = this.P1;
            if (kn0Var5 != null) {
                loaVar.k(kn0Var5, this.Q1);
            }
            K1();
            context2 = context;
            wieVar2 = wieVar;
            this.P = new noa(this, context, getStoriesController().A(this.c1, z2), new ewf(this, context, eVar, wieVar, (byte) 16), wieVar);
            kn0Var2 = kn0Var4;
            b2 = z2;
        } else {
            b2 = b;
            kn0Var2 = kn0Var3;
        }
        setWillNotDraw(false);
        int i25 = 0;
        int i26 = -1;
        int i27 = 0;
        byte b4 = b2;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i27 >= spaVarArr.length) {
                break;
            }
            if (i27 == 0 && (spaVar = spaVarArr[i27]) != null && (poaVar = spaVar.s) != null) {
                i26 = poaVar.K0();
                if (i26 != this.b0[i27].s.A() - b4) {
                    ue9 ue9Var = (ue9) this.b0[i27].h.N(i26);
                    if (ue9Var != null) {
                        i25 = ue9Var.a.getTop();
                    } else {
                        i26 = -1;
                    }
                } else {
                    i6 = i25;
                    i7 = -1;
                    ooa ooaVar = new ooa(this, context2);
                    addView(ooaVar, nqh.d(-1, -1.0f, 51, 0.0f, P0(), 0.0f, 0.0f));
                    if (i27 == b4) {
                        ooaVar.setTranslationX(nm.q.x);
                    }
                    this.b0[i27] = ooaVar;
                    ooaVar.R = wieVar2;
                    poa poaVar2 = new poa(this, ooaVar);
                    ooaVar.s = poaVar2;
                    poaVar2.O = new qoa(this, ooaVar, (byte) 0);
                    this.b0[i27].d = new qe3();
                    i8 = i6;
                    this.b0[i27].d.n(280L);
                    this.b0[i27].d.o(h63.h);
                    spa spaVar2 = this.b0[i27];
                    spaVar2.d.m = false;
                    spaVar2.h = new roa(this, context2, wieVar2, ooaVar, poaVar2);
                    this.b0[i27].h.setFastScrollEnabled(1);
                    this.b0[i27].h.setScrollingTouchSlop(1);
                    this.b0[i27].h.setPinnedSectionOffsetY(-nm.M(f2));
                    this.b0[i27].h.setPadding(0, nm.M(54.0f), 0, 0);
                    this.b0[i27].h.setItemAnimator(null);
                    this.b0[i27].h.setClipToPadding(false);
                    this.b0[i27].h.setSectionsType(2);
                    this.b0[i27].h.setLayoutManager(poaVar2);
                    spa spaVar3 = this.b0[i27];
                    spaVar3.addView(spaVar3.h, nqh.c(-1.0f, -1));
                    this.b0[i27].h.i(new soa(this, ooaVar));
                    wa7 wa7Var = new wa7(this, ooaVar);
                    td5 td5Var = new td5(ooaVar.h, wa7Var, k2);
                    ooaVar.O = td5Var;
                    roa roaVar = ooaVar.h;
                    xd5 xd5Var = new xd5(roaVar, td5Var, wa7Var);
                    roaVar.s3 = td5Var;
                    roaVar.t3 = xd5Var;
                    ooaVar.h.k(ooaVar.O.d);
                    context2 = context;
                    this.b0[i27].h.setOnItemClickListener(new aq1(this, ooaVar, context2, j3, wieVar, (byte) 1));
                    this.b0[i27].h.setOnScrollListener(new woa(this, ooaVar, poaVar2));
                    this.b0[i27].h.setOnItemLongClickListener(new xoa(this, ooaVar));
                    if (i27 == 0 || i7 == -1) {
                        i25 = i8;
                    } else {
                        i25 = i8;
                        poaVar2.g1(i7, i25);
                    }
                    spa spaVar4 = this.b0[i27];
                    spaVar4.w = new yoa(context2, spaVar4.h);
                    this.b0[i27].w.setVisibility(8);
                    spa spaVar5 = this.b0[i27];
                    spaVar5.h.K0(spaVar5.w, nqh.c(-1.0f, -1));
                    this.b0[i27].n = new ws0(this, context2, wieVar, ooaVar);
                    spa[] spaVarArr2 = this.b0;
                    spaVarArr2[i27].n.x = false;
                    spaVarArr2[i27].n.setClipToOutline(true);
                    this.b0[i27].n.setOutlineProvider(new hk((byte) 16));
                    if (i27 == 0) {
                        this.b0[i27].setVisibility(8);
                    }
                    spa spaVar6 = this.b0[i27];
                    spaVar6.r = new o42(this, context2, spaVar6.n, wieVar, (byte) 2);
                    this.b0[i27].r.d(8, false);
                    this.b0[i27].r.setAnimateLayoutChange(true);
                    this.b0[i27].r.a.addOnLayoutChangeListener(new em1(this, (byte) 11));
                    spa spaVar7 = this.b0[i27];
                    spaVar7.addView(spaVar7.r, nqh.c(-1.0f, -1));
                    this.b0[i27].r.setOnTouchListener(new q52((byte) 21));
                    this.b0[i27].r.e(true, false);
                    this.b0[i27].r.d.setText(ki6.M0(2131747736, "NoResult"));
                    this.b0[i27].r.f.setVisibility(8);
                    this.b0[i27].r.e.setText(ki6.L0(2131745369));
                    this.b0[i27].r.f.setVisibility(8);
                    spa spaVar8 = this.b0[i27];
                    spaVar8.r.addView(spaVar8.n, nqh.d(-1, -1.0f, yv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    spa spaVar9 = this.b0[i27];
                    spaVar9.h.setEmptyView(spaVar9.r);
                    this.b0[i27].h.x1(0, true);
                    spa spaVar10 = this.b0[i27];
                    spaVar10.x = new m27(spaVar10.h, spaVar10.s);
                    i27++;
                    j3 = j;
                    wieVar2 = wieVar;
                    i26 = i7;
                    b4 = 1;
                }
            }
            i6 = i25;
            i7 = i26;
            ooa ooaVar2 = new ooa(this, context2);
            addView(ooaVar2, nqh.d(-1, -1.0f, 51, 0.0f, P0(), 0.0f, 0.0f));
            if (i27 == b4) {
            }
            this.b0[i27] = ooaVar2;
            ooaVar2.R = wieVar2;
            poa poaVar22 = new poa(this, ooaVar2);
            ooaVar2.s = poaVar22;
            poaVar22.O = new qoa(this, ooaVar2, (byte) 0);
            this.b0[i27].d = new qe3();
            i8 = i6;
            this.b0[i27].d.n(280L);
            this.b0[i27].d.o(h63.h);
            spa spaVar22 = this.b0[i27];
            spaVar22.d.m = false;
            spaVar22.h = new roa(this, context2, wieVar2, ooaVar2, poaVar22);
            this.b0[i27].h.setFastScrollEnabled(1);
            this.b0[i27].h.setScrollingTouchSlop(1);
            this.b0[i27].h.setPinnedSectionOffsetY(-nm.M(f2));
            this.b0[i27].h.setPadding(0, nm.M(54.0f), 0, 0);
            this.b0[i27].h.setItemAnimator(null);
            this.b0[i27].h.setClipToPadding(false);
            this.b0[i27].h.setSectionsType(2);
            this.b0[i27].h.setLayoutManager(poaVar22);
            spa spaVar32 = this.b0[i27];
            spaVar32.addView(spaVar32.h, nqh.c(-1.0f, -1));
            this.b0[i27].h.i(new soa(this, ooaVar2));
            wa7 wa7Var2 = new wa7(this, ooaVar2);
            td5 td5Var2 = new td5(ooaVar2.h, wa7Var2, k2);
            ooaVar2.O = td5Var2;
            roa roaVar2 = ooaVar2.h;
            xd5 xd5Var2 = new xd5(roaVar2, td5Var2, wa7Var2);
            roaVar2.s3 = td5Var2;
            roaVar2.t3 = xd5Var2;
            ooaVar2.h.k(ooaVar2.O.d);
            context2 = context;
            this.b0[i27].h.setOnItemClickListener(new aq1(this, ooaVar2, context2, j3, wieVar, (byte) 1));
            this.b0[i27].h.setOnScrollListener(new woa(this, ooaVar2, poaVar22));
            this.b0[i27].h.setOnItemLongClickListener(new xoa(this, ooaVar2));
            if (i27 == 0) {
            }
            i25 = i8;
            spa spaVar42 = this.b0[i27];
            spaVar42.w = new yoa(context2, spaVar42.h);
            this.b0[i27].w.setVisibility(8);
            spa spaVar52 = this.b0[i27];
            spaVar52.h.K0(spaVar52.w, nqh.c(-1.0f, -1));
            this.b0[i27].n = new ws0(this, context2, wieVar, ooaVar2);
            spa[] spaVarArr22 = this.b0;
            spaVarArr22[i27].n.x = false;
            spaVarArr22[i27].n.setClipToOutline(true);
            this.b0[i27].n.setOutlineProvider(new hk((byte) 16));
            if (i27 == 0) {
            }
            spa spaVar62 = this.b0[i27];
            spaVar62.r = new o42(this, context2, spaVar62.n, wieVar, (byte) 2);
            this.b0[i27].r.d(8, false);
            this.b0[i27].r.setAnimateLayoutChange(true);
            this.b0[i27].r.a.addOnLayoutChangeListener(new em1(this, (byte) 11));
            spa spaVar72 = this.b0[i27];
            spaVar72.addView(spaVar72.r, nqh.c(-1.0f, -1));
            this.b0[i27].r.setOnTouchListener(new q52((byte) 21));
            this.b0[i27].r.e(true, false);
            this.b0[i27].r.d.setText(ki6.M0(2131747736, "NoResult"));
            this.b0[i27].r.f.setVisibility(8);
            this.b0[i27].r.e.setText(ki6.L0(2131745369));
            this.b0[i27].r.f.setVisibility(8);
            spa spaVar82 = this.b0[i27];
            spaVar82.r.addView(spaVar82.n, nqh.d(-1, -1.0f, yv7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            spa spaVar92 = this.b0[i27];
            spaVar92.h.setEmptyView(spaVar92.r);
            this.b0[i27].h.x1(0, true);
            spa spaVar102 = this.b0[i27];
            spaVar102.x = new m27(spaVar102.h, spaVar102.s);
            i27++;
            j3 = j;
            wieVar2 = wieVar;
            i26 = i7;
            b4 = 1;
        }
        noa noaVar = this.P;
        if (noaVar != null) {
            addView(noaVar, nqh.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        om1 om1Var = new om1(context2);
        this.B0 = om1Var;
        om1Var.d0((int) (System.currentTimeMillis() / 1000), false, false);
        om1Var.setAlpha(0.0f);
        om1Var.setOverrideBackgroundColor(aje.hd);
        om1Var.setTranslationY(-nm.M(48.0f));
        addView(om1Var, nqh.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (spa spaVar11 : this.b0) {
            re9 fastScroll = spaVar11.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(kn0Var2, this.f != null ? ksg.m(wieVar) : ksg.o(wieVar));
            }
        }
        if (I()) {
            r13 = 0;
        } else {
            nn0 m = this.f != null ? ksg.m(wieVar) : ksg.o(wieVar);
            cn3 cn3Var = new cn3(context2);
            this.G0 = cn3Var;
            int M = nm.M(11.0f);
            int i28 = m2;
            cn3Var.setPadding(M, i28, nm.M(11.0f), i28);
            in0 b5 = kn0Var2.b(cn3Var, m);
            b5.s(nm.M(24.0f));
            b5.r(nm.M(7.0f));
            cn3Var.setBlurredBackground(b5);
            FrameLayout frameLayout = new FrameLayout(context2);
            this.H0 = frameLayout;
            cn3Var.addView(frameLayout);
            cn3Var.j(frameLayout, true, false);
            cn3Var.setOnAnimatedHeightChangedListener(new ona(this, (byte) 0));
            ra1 ra1Var = new ra1(this, context2, eVar, this, wieVar, (byte) 1);
            this.I0 = ra1Var;
            frameLayout.addView(ra1Var);
            cn3Var.setCallFragmentContextView(ra1Var);
            addView(cn3Var, nqh.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            ra1Var.setDelegate(new pna(this));
            in0 b6 = kn0Var2.b(this.z0, m);
            vs8.s(b6, nm.M(18.0f), 6.666f);
            this.z0.setPadding(0, nm.M(7.0f), 0, nm.M(7.0f));
            this.z0.setClipToPadding(false);
            this.z0.setBackground(null);
            this.z0.setBlurredBackground(b6);
            this.z0.setOpen(false);
            addView(this.z0, nqh.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context3 = getContext();
            e eVar4 = this.k1;
            bt1 bt1Var3 = new bt1(this, context3, eVar4, eVar4.getCurrentAccount(), l0() ? 0L : this.c1, wieVar, (byte) 1);
            this.A0 = bt1Var3;
            bt1Var3.d(kn0Var2, m);
            bt1Var3.setShown(0.0f);
            addView(bt1Var3, nqh.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (this.f == null) {
                in0 b7 = kn0Var2.b(this.s0, m);
                vs8.s(b7, nm.M(18.0f), 6.666f);
                this.s0.setBackground(b7);
                z = false;
                this.s0.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                addView(this.s0, nqh.e(-1, 50, 51));
            } else {
                z = false;
            }
            n();
            r13 = z;
        }
        T1(r13);
        E1(r13);
        B(r13, r13);
        if (this.O0[r13] >= 0) {
            N0(r13);
        }
        noa noaVar2 = this.P;
        if (noaVar2 == null || i4 <= 0) {
            return;
        }
        noaVar2.setInitialTabId(i4);
    }

    public static boolean A0(int i) {
        return (i & (-65536)) == 65536;
    }

    public static nj G(int i, long j, wie wieVar, Context context) {
        nj njVar = new nj(context, wieVar);
        ImageView imageView = (ImageView) njVar.d;
        TextView textView = (TextView) njVar.c;
        if (i == 0) {
            if (fj3.B(j)) {
                textView.setText(ki6.M0(2131747765, null));
                return njVar;
            }
            textView.setText(ki6.M0(2131747767, null));
            return njVar;
        }
        if (i == 1) {
            if (fj3.B(j)) {
                textView.setText(ki6.M0(2131747726, null));
                return njVar;
            }
            textView.setText(ki6.M0(2131747727, null));
            return njVar;
        }
        if (i == 2) {
            if (fj3.B(j)) {
                textView.setText(ki6.M0(2131747721, null));
                return njVar;
            }
            textView.setText(ki6.M0(2131747722, null));
            return njVar;
        }
        if (i == 3) {
            if (fj3.B(j)) {
                textView.setText(ki6.M0(2131747723, null));
                return njVar;
            }
            textView.setText(ki6.M0(2131747724, null));
            return njVar;
        }
        if (i == 4) {
            if (fj3.B(j)) {
                textView.setText(ki6.M0(2131747728, null));
                return njVar;
            }
            textView.setText(ki6.M0(2131747729, null));
            return njVar;
        }
        if (i == 5) {
            if (fj3.B(j)) {
                textView.setText(ki6.M0(2131747725, null));
                return njVar;
            }
            textView.setText(ki6.M0(2131747777, null));
            return njVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(ki6.M0(2131747775, null));
            return njVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return njVar;
    }

    public static void L1(ooa ooaVar, int i) {
        int i3;
        int i4;
        if (!s0(ooaVar) || i <= 0) {
            i3 = 0;
            i4 = 0;
        } else {
            poa poaVar = ooaVar.s;
            r22 r22Var = ooaVar.N;
            int i5 = poaVar.J;
            r22Var.b(i, f0(i5), i5, f0(i5));
            i3 = r22Var.d;
            i4 = r22Var.e;
        }
        if (ooaVar.h.getPaddingLeft() == i3 && ooaVar.h.getPaddingRight() == i4) {
            return;
        }
        roa roaVar = ooaVar.h;
        roaVar.setPadding(i3, roaVar.getPaddingTop(), i4, ooaVar.h.getPaddingBottom());
    }

    public static int S(View view) {
        if (view instanceof xqa) {
            return ((xqa) view).getMessageId();
        }
        if (view instanceof hna) {
            return ((hna) view).getMessage().j1();
        }
        if (view instanceof dna) {
            return ((dna) view).getMessage().j1();
        }
        return 0;
    }

    public static xkc a0(int i, boolean z) {
        if (i != 8 && i != 14 && !z) {
            return null;
        }
        if (i == 0) {
            return xkc.e;
        }
        if (i == 1) {
            return xkc.a;
        }
        if (i == 2) {
            return xkc.n;
        }
        if (i == 3) {
            return xkc.d;
        }
        if (i == 4) {
            return xkc.f;
        }
        if (i == 5) {
            return xkc.b;
        }
        if (i == 8) {
            return xkc.h;
        }
        if (i != 14) {
            return null;
        }
        return xkc.c;
    }

    public static int b0(xkc xkcVar) {
        if (xkcVar == xkc.h) {
            return 8;
        }
        if (xkcVar == xkc.e) {
            return 0;
        }
        if (xkcVar == xkc.c) {
            return 14;
        }
        if (xkcVar == xkc.f) {
            return 4;
        }
        if (xkcVar == xkc.n) {
            return 2;
        }
        if (xkcVar == xkc.d) {
            return 3;
        }
        if (xkcVar == xkc.a) {
            return 1;
        }
        return xkcVar == xkc.b ? 5 : -1;
    }

    public static int f0(int i) {
        return nm.M(i >= 9 ? 1.0f : 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getPlaylistTopicId() {
        if (pe2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private sqa getReorderingAlbumAdapter() {
        return A1(z1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public deb getStoriesController() {
        return gj7.w1(this.k1.getCurrentAccount()).S1();
    }

    public static int l1(kf9 kf9Var) {
        int i = 0;
        if (kf9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = kf9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof xqa) {
            kf9Var.getLayoutManager().getClass();
            i = ((wf9) childAt.getLayoutParams()).b.bottom;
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

    public static boolean s0(spa spaVar) {
        roa roaVar;
        return (spaVar == null || (roaVar = spaVar.h) == null || !(roaVar.getAdapter() instanceof pqa)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        mta mtaVar = this.f;
        if (mtaVar != null) {
            mtaVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(rpa rpaVar) {
        if (!this.R1 || rpaVar == null) {
            return;
        }
        rpaVar.m3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rpaVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i3 = -this.T1;
            if (i == i3 && marginLayoutParams.bottomMargin == (-this.U1)) {
                return;
            }
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = -this.U1;
            rpaVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        pta ptaVar = this.A1;
        if (ptaVar != null) {
            ptaVar.c(z, true);
            return;
        }
        TextView textView = this.h0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new zna(this, z, b)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSearchItemVisibility(int i) {
        r7 r7Var = this.e0;
        if (r7Var == null) {
            return;
        }
        if (this.f != null) {
            B(true, true);
        } else {
            r7Var.setVisibility(i);
        }
    }

    public static void t1(spa spaVar, kqa[] kqaVarArr, boolean z) {
        mda mdaVar;
        if (!z) {
            if (spaVar.H == null || (mdaVar = spaVar.I) == null) {
                return;
            }
            nm.r(mdaVar);
            spaVar.I.run();
            spaVar.I = null;
            spaVar.H = null;
            return;
        }
        if (fna.r1 <= 0 || spaVar.H != null || spaVar.J || spaVar.h.getFastScroll() == null || !spaVar.h.getFastScroll().e0 || spaVar.h.getFastScroll().getVisibility() != 0 || kqaVarArr[0].c() < 50) {
            return;
        }
        int i = fna.r1;
        int i3 = i - 1;
        if (i != i3) {
            fna.r1 = i3;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", fna.r1).apply();
        }
        spaVar.J = true;
        Context context = spaVar.getContext();
        am8 am8Var = new am8(context, (byte) 12);
        TextView textView = new TextView(context);
        rh4.u(14.0f, 2131744964, 1, textView, null);
        textView.setMaxLines(3);
        int i4 = aje.ag;
        cke.X(textView, i4, null);
        int M = nm.M(6.0f);
        int i5 = aje.bg;
        ShapeDrawable Z = aje.Z(M, aje.v0(null, i5, false));
        yje M2 = cke.M(i5);
        am8Var.setBackground(Z);
        cke.j(am8Var, Z, M2, null, null);
        am8Var.addView(textView, nqh.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        lna lnaVar = new lna(context);
        lnaVar.a = new Random();
        Paint paint = new Paint(1);
        lnaVar.b = paint;
        Paint paint2 = new Paint(1);
        lnaVar.c = paint2;
        lnaVar.f = 1.0f;
        lnaVar.h = 0.0f;
        paint.setColor(ro2.p(aje.v0(null, i4, false), 76));
        paint2.setColor(aje.v0(null, i4, false));
        Paint paint3 = new Paint();
        lnaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, nm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        lnaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        am8Var.addView(lnaVar, nqh.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        spaVar.H = am8Var;
        spaVar.addView(am8Var, nqh.c(-2.0f, -2));
        spaVar.H.setAlpha(0.0f);
        spaVar.H.setScaleX(0.8f);
        spaVar.H.setScaleY(0.8f);
        spaVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        spaVar.invalidate();
        mda mdaVar2 = new mda((Object) spaVar, (Object) am8Var, (byte) 10);
        spaVar.I = mdaVar2;
        nm.i3(mdaVar2, 4000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0235  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(spa spaVar, kf9 kf9Var, tb6 tb6Var) {
        int i;
        int i3;
        boolean[] zArr;
        kg9 N;
        roa roaVar;
        wdb wdbVar;
        if (this.z1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (kf9Var.getFastScroll() == null || !kf9Var.getFastScroll().n || currentTimeMillis - spaVar.a >= 300) {
                spaVar.a = currentTimeMillis;
                byte b = 11;
                if (this.M0 && this.L0 && spaVar.y != 11) {
                    return;
                }
                int i4 = 7;
                if (spaVar.y != 7) {
                    int K0 = tb6Var.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(tb6Var.M0() - K0) + 1;
                    int b2 = kf9Var.getAdapter() == null ? 0 : kf9Var.getAdapter().b();
                    int i5 = spaVar.y;
                    int[] iArr = this.f1;
                    kqa[] kqaVarArr = this.i1;
                    if (i5 == 0 || i5 == 1 || i5 == 2 || i5 == 4) {
                        kqa kqaVar = kqaVarArr[i5];
                        b2 = kqaVar.a.size() + kqaVar.m;
                        kqa kqaVar2 = kqaVarArr[i5];
                        if (kqaVar2.h && kqaVar2.e.size() > 2 && spaVar.y == 0 && kqaVarArr[i5].a.size() != 0) {
                            float f = i5 == 0 ? iArr[0] : 1;
                            int measuredHeight = (int) ((kf9Var.getMeasuredHeight() / (kf9Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((wpa) kqaVarArr[i5].e.get(1)).b) {
                                measuredHeight = ((wpa) kqaVarArr[i5].e.get(1)).b;
                            }
                            if ((K0 > b2 && K0 - b2 > measuredHeight) || ((i = K0 + abs) < kqaVarArr[i5].m && kqaVarArr[0].m - i > measuredHeight)) {
                                wz8 wz8Var = new wz8(this, i5, kf9Var, b);
                                this.z1 = wz8Var;
                                nm.h3(wz8Var);
                                return;
                            }
                        }
                    }
                    int i6 = spaVar.y;
                    if (i6 != 7) {
                        boolean n0 = n0(i6);
                        int i7 = spaVar.y;
                        if (n0) {
                            sqa C1 = C1(i7);
                            if (C1 == null || (wdbVar = C1.s) == null || K0 + abs <= wdbVar.i() - iArr[1]) {
                                return;
                            }
                            C1.Q();
                            return;
                        }
                        int i8 = 6;
                        if (i7 == 6) {
                            if (abs > 0) {
                                lpa lpaVar = this.I;
                                boolean z = lpaVar.h;
                                ArrayList arrayList = lpaVar.d;
                                if (z || lpaVar.e || arrayList.isEmpty() || K0 + abs < b2 - 5) {
                                    return;
                                }
                                lpaVar.E(((tub) h50.g(1, arrayList)).id);
                                return;
                            }
                            return;
                        }
                        e eVar = this.k1;
                        if (i7 == 11) {
                            int i9 = 0;
                            int i10 = -1;
                            while (true) {
                                int childCount = spaVar.h.getChildCount();
                                roaVar = spaVar.h;
                                if (i9 >= childCount) {
                                    break;
                                }
                                View childAt = roaVar.getChildAt(i9);
                                spaVar.h.getClass();
                                i10 = Math.max(RecyclerView.U(childAt), i10);
                                i9++;
                            }
                            of9 adapter = roaVar.getAdapter();
                            hqa hqaVar = this.L;
                            int i11 = i10 + 1;
                            if (adapter != hqaVar) {
                                if (i11 >= eVar.getMessagesController().J1().i.size()) {
                                    eVar.getMessagesController().J1().g(false);
                                    return;
                                }
                                return;
                            } else {
                                if (i11 < hqaVar.h.size() + hqaVar.e.size() || hqaVar.s || hqaVar.r) {
                                    return;
                                }
                                hqaVar.r = true;
                                hqaVar.F();
                                return;
                            }
                        }
                        if (i7 == 10 || i7 == 12 || i7 == 13 || i7 == 14) {
                            return;
                        }
                        int i12 = i7 == 0 ? 3 : i7 == 5 ? 10 : 6;
                        int i13 = i7 == 15 ? 8 : i7;
                        if (abs + K0 > b2 - i12 || kqaVarArr[i13].o) {
                            kqa kqaVar3 = kqaVarArr[i13];
                            if (!kqaVar3.g) {
                                if (i7 == 0) {
                                    byte b3 = kqaVarArr[0].q;
                                    if (b3 != 1) {
                                        if (b3 != 2) {
                                            i3 = 0;
                                            zArr = kqaVar3.i;
                                            if (zArr[0]) {
                                                kqaVar3.g = true;
                                                eVar.getMediaDataController().R0(this.c1, 50, kqaVarArr[i13].j[0], 0, i3, this.d, 1, eVar.getClassGuid(), kqaVarArr[i13].p, null, null);
                                            } else if (this.V0 != 0 && !zArr[1]) {
                                                kqaVar3.g = true;
                                                eVar.getMediaDataController().R0(this.V0, 50, kqaVarArr[i13].j[1], 0, i3, this.d, 1, eVar.getClassGuid(), kqaVarArr[i13].p, null, null);
                                            }
                                        }
                                        i3 = i4;
                                        zArr = kqaVar3.i;
                                        if (zArr[0]) {
                                        }
                                    }
                                    i3 = i8;
                                    zArr = kqaVar3.i;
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
                                    zArr = kqaVar3.i;
                                    if (zArr[0]) {
                                    }
                                }
                            }
                        }
                        int i14 = kqaVarArr[i13].m;
                        if (i13 == 0) {
                            i14 = this.n.L(0);
                        }
                        if (K0 - i14 < i12 + 1) {
                            kqa kqaVar4 = kqaVarArr[i13];
                            if (!kqaVar4.g && !kqaVar4.l && !kqaVar4.o) {
                                O0(spaVar.y);
                            }
                        }
                        spa spaVar2 = this.b0[0];
                        if (spaVar2.h == kf9Var) {
                            int i15 = spaVar2.y;
                            if ((i15 != 0 && i15 != 5) || K0 == -1 || (N = kf9Var.N(K0)) == null) {
                                return;
                            }
                            int i16 = N.f;
                            if (i16 == 0 || i16 == 12) {
                                View view = N.a;
                                boolean z2 = view instanceof yqa;
                                om1 om1Var = this.B0;
                                if (!z2) {
                                    if (view instanceof qy2) {
                                        om1Var.d0(((qy2) view).getDate(), false, true);
                                    }
                                } else {
                                    yqa yqaVar = (yqa) view;
                                    xa7 xa7Var = yqaVar.e <= 0 ? null : yqaVar.b[0];
                                    if (xa7Var != null) {
                                        om1Var.d0(xa7Var.k.date, false, true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final tqa A1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        tqa tqaVar = (tqa) hashMap.get(valueOf);
        if (tqaVar != null) {
            return tqaVar;
        }
        tqa tqaVar2 = new tqa(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), tqaVar2);
        this.c2.put(Integer.valueOf(tqaVar2.a), Integer.valueOf(i));
        return tqaVar2;
    }

    public final void B(boolean z, boolean z2) {
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.f2 && !v0();
            r7 r7Var = this.e0;
            if (r7Var != null) {
                ((tta) r7Var).Y(z4 && q() && (w0(closestTab) || (closestTab == 11 && l0())), z);
            }
            tta ttaVar = this.h;
            if (ttaVar != null) {
                if (z4 && q() && !o0() && i0(closestTab)) {
                    z3 = true;
                }
                ttaVar.Y(z3, z2);
            }
        }
    }

    public final boolean B0() {
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || A0(getClosestTab())) && this.r1)) {
            return false;
        }
        loa loaVar = this.O;
        if (loaVar != null && loaVar.h()) {
            return false;
        }
        noa noaVar = this.P;
        return ((noaVar != null && noaVar.f) || t0() || this.Z0) ? false : true;
    }

    public final tqa B1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (tqa) this.b2.get(num);
    }

    public final void C() {
        float abs;
        float measuredWidth;
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[0];
        if (spaVar == null || spaVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        noa noaVar = this.P;
        if (noaVar != null) {
            char c = (!n0(spaVar.y) || spaVarArr[0].y == 9) ? (char) 0 : (char) 1;
            if (c == (spaVarArr[1].getVisibility() == 0 ? (!n0(spaVarArr[1].y) || spaVarArr[1].y == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = spaVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                noaVar.setTranslationX(measuredWidth);
            } else {
                noaVar.setTranslationX(spaVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(noaVar.getTranslationX()) / noaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < spaVarArr.length; i++) {
                if (spaVarArr[i].getVisibility() == 0) {
                    roa roaVar = spaVarArr[i].h;
                    View childAt = roaVar.getChildCount() == 0 ? null : roaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (spaVarArr[i].getTranslationX() / spaVarArr[i].getMeasuredWidth())) * (spaVarArr[i].e() ? Math.max(-nm.M(48.0f), spaVarArr[i].d() - roaVar.getPaddingTop()) : (childAt == null ? -1 : RecyclerView.U(childAt)) == 0 ? childAt.getY() - roaVar.getPaddingTop() : roaVar.getChildCount() == 0 ? 0.0f : -nm.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / nm.O(48.0f)));
            float V1 = nm.V1(0.9f, 1.0f, l);
            noaVar.setAlpha(l);
            noaVar.setScaleX(V1);
            noaVar.setScaleY(V1);
            noaVar.setTranslationY(this.B1 + f2);
            f = abs;
        }
        cn3 cn3Var = this.G0;
        if (cn3Var != null) {
            cn3Var.setTranslationY(this.B1);
        }
        if (this.L1 != f) {
            this.L1 = f;
            invalidate();
        }
    }

    public final void C0(int i, int i3, int i4, boolean z) {
        w();
        kqa[] kqaVarArr = this.i1;
        kqaVarArr[i].a.clear();
        kqaVarArr[i].b[0].clear();
        kqaVarArr[i].b[1].clear();
        kqa kqaVar = kqaVarArr[i];
        kqaVar.j[0] = i3;
        kqaVar.i[0] = false;
        kqaVar.l = false;
        kqaVar.m = i4;
        kqaVar.n = (kqaVar.c() - i4) - 1;
        kqa kqaVar2 = kqaVarArr[i];
        if (kqaVar2.n < 0) {
            kqaVar2.n = 0;
        }
        kqaVar2.k = i3;
        kqaVar2.o = true;
        kqaVar2.g = false;
        kqaVar2.p++;
        spa R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        w();
        int i5 = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i5 >= spaVarArr.length) {
                return;
            }
            spa spaVar = spaVarArr[i5];
            if (spaVar.y == i) {
                spaVar.s.g1(Math.min(kqaVarArr[i].c() - 1, kqaVarArr[i].m), 0);
            }
            i5++;
        }
    }

    public final sqa C1(int i) {
        tqa B1;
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
        spa[] spaVarArr = this.b0;
        if (!z) {
            if (Math.abs(spaVarArr[1].getTranslationX()) < 1.0f) {
                spaVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.a1 ? -1 : 1));
                spaVarArr[1].setTranslationX(0.0f);
                animatorSet = this.Y0;
                if (animatorSet != null) {
                }
                this.Z0 = false;
            }
            a1(getTabProgress());
            return this.Z0;
        }
        if (Math.abs(spaVarArr[0].getTranslationX()) < 1.0f) {
            spaVarArr[0].setTranslationX(0.0f);
            spaVarArr[1].setTranslationX(spaVarArr[0].getMeasuredWidth() * (this.a1 ? 1 : -1));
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
        getStoriesController().q(this.c1, str, new hoa(this, (byte) 0));
    }

    public final int D1(of9 of9Var) {
        if (of9Var == this.S) {
            return 8;
        }
        if (of9Var == this.T) {
            return 9;
        }
        for (tqa tqaVar : this.b2.values()) {
            if (tqaVar.c == of9Var) {
                return tqaVar.a;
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
        koa koaVar = this.N;
        if (koaVar != null) {
            koaVar.h();
            koaVar.j();
        }
        s1(false);
        P1(z);
        gqa gqaVar = this.K;
        if (gqaVar != null) {
            gqaVar.x.clear();
        }
        return true;
    }

    public final void E0(TL_stories.StoryItem storyItem, xdb xdbVar) {
        getStoriesController().b(xdbVar.a, this.c1, storyItem);
        nm.i3(new mda((Object) this, (Object) xdbVar, (byte) 12), 100L);
    }

    public final void E1(boolean z) {
        spa[] spaVarArr;
        spa[] spaVarArr2;
        r7 r7Var;
        cg9 cg9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        cg9 cg9Var2;
        int i;
        int i3;
        int i4;
        boolean z5;
        cg9 cg9Var3;
        int i5;
        int i6;
        boolean z6;
        cg9 cg9Var4;
        w();
        loa loaVar = this.O;
        if (loaVar != null) {
            loaVar.j();
        }
        int i7 = 0;
        while (true) {
            spaVarArr = this.b0;
            if (i7 >= spaVarArr.length) {
                break;
            }
            spaVarArr[i7].h.I0();
            i7++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) spaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = nm.M(P0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        of9 adapter = spaVarArr[z ? 1 : 0].h.getAdapter();
        of9 of9Var = this.S;
        m16 m16Var = this.R;
        if (adapter == of9Var) {
            m16Var.h(null);
        }
        boolean z7 = this.M0;
        mta mtaVar = this.f;
        mpa mpaVar = this.s1;
        a aVar = this.e;
        eqa eqaVar = this.y;
        r7 r7Var2 = this.e0;
        int i8 = 100;
        if (z7 && this.L0) {
            spa spaVar = spaVarArr[z ? 1 : 0];
            if (spaVar.f == null) {
                spaVar.f = new cg9();
            }
            spa spaVar2 = spaVarArr[z ? 1 : 0];
            cg9 cg9Var5 = spaVar2.f;
            hqa hqaVar = this.L;
            qpa qpaVar = this.a0;
            tpa tpaVar = this.V;
            tpa tpaVar2 = this.W;
            tpa tpaVar3 = this.U;
            if (z) {
                int i9 = spaVar2.y;
                if (i9 != 0) {
                    cg9Var4 = cg9Var5;
                    if (i9 != 2 && i9 != 5 && i9 != 6 && (i9 != 7 || mpaVar.f0())) {
                        String obj = r7Var2 != null ? r7Var2.getSearchField().getText().toString() : "";
                        int i10 = spaVarArr[z ? 1 : 0].y;
                        if (i10 == 1) {
                            if (tpaVar3 != null) {
                                tpaVar3.G(obj, false);
                                if (adapter != tpaVar3) {
                                    k1(adapter);
                                    spaVarArr[z ? 1 : 0].h.setAdapter(tpaVar3);
                                }
                            }
                        } else if (i10 == 3) {
                            if (tpaVar2 != null) {
                                tpaVar2.G(obj, false);
                                if (adapter != tpaVar2) {
                                    k1(adapter);
                                    spaVarArr[z ? 1 : 0].h.setAdapter(tpaVar2);
                                }
                            }
                        } else if (i10 == 4) {
                            if (tpaVar != null) {
                                tpaVar.G(obj, false);
                                if (adapter != tpaVar) {
                                    k1(adapter);
                                    spaVarArr[z ? 1 : 0].h.setAdapter(tpaVar);
                                }
                            }
                        } else if (i10 == 7) {
                            if (qpaVar != null) {
                                qpaVar.F(obj, false);
                                if (adapter != qpaVar) {
                                    k1(adapter);
                                    spaVarArr[z ? 1 : 0].h.setAdapter(qpaVar);
                                }
                            }
                        } else if (i10 == 11) {
                            if (hqaVar != null) {
                                hqaVar.E(this.N0, obj);
                                if (adapter != hqaVar) {
                                    k1(adapter);
                                    spaVarArr[z ? 1 : 0].h.setAdapter(hqaVar);
                                }
                            }
                        } else if (i10 == 15 && eqaVar != null && adapter != eqaVar) {
                            k1(adapter);
                            roa roaVar = spaVarArr[z ? 1 : 0].h;
                            eqaVar.r = roaVar;
                            roaVar.setAdapter(eqaVar);
                        }
                    }
                }
                this.M0 = false;
                bt1 bt1Var = this.A0;
                if (bt1Var != null) {
                    bt1Var.g(false);
                }
                this.L0 = false;
                E1(true);
                return;
            }
            cg9Var4 = cg9Var5;
            if (spaVar2.h != null) {
                int i11 = spaVar2.y;
                if (i11 == 1) {
                    if (adapter != tpaVar3) {
                        k1(adapter);
                        spaVarArr[z ? 1 : 0].h.setAdapter(tpaVar3);
                    }
                    tpaVar3.f();
                } else if (i11 == 3) {
                    if (adapter != tpaVar2) {
                        k1(adapter);
                        spaVarArr[z ? 1 : 0].h.setAdapter(tpaVar2);
                    }
                    tpaVar2.f();
                } else if (i11 == 4) {
                    if (adapter != tpaVar) {
                        k1(adapter);
                        spaVarArr[z ? 1 : 0].h.setAdapter(tpaVar);
                    }
                    tpaVar.f();
                } else if (i11 == 7) {
                    if (adapter != qpaVar) {
                        k1(adapter);
                        spaVarArr[z ? 1 : 0].h.setAdapter(qpaVar);
                    }
                    qpaVar.f();
                } else if (i11 == 11) {
                    if (adapter != hqaVar) {
                        k1(adapter);
                        spaVarArr[z ? 1 : 0].h.setAdapter(hqaVar);
                    }
                    hqaVar.f();
                }
            }
            spaVarArr2 = spaVarArr;
            r7Var = r7Var2;
            cg9Var3 = cg9Var4;
            i = 4;
            z4 = false;
            z5 = false;
            i4 = 8;
        } else {
            spa spaVar3 = spaVarArr[z ? 1 : 0];
            if (spaVar3.e == null) {
                spaVar3.e = new cg9();
            }
            spa spaVar4 = spaVarArr[z ? 1 : 0];
            cg9 cg9Var6 = spaVar4.e;
            spaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i12 = spaVarArr[z ? 1 : 0].y;
            if (i12 == 8 || A0(i12)) {
                layoutParams.topMargin = nm.M(P0());
            }
            roa roaVar2 = spaVarArr[z ? 1 : 0].h;
            int paddingLeft = roaVar2.getPaddingLeft();
            spa spaVar5 = spaVarArr[z ? 1 : 0];
            spaVarArr2 = spaVarArr;
            roa roaVar3 = spaVar5.h;
            int V = V(spaVar5.y);
            roaVar3.k3 = V;
            int paddingRight = spaVarArr2[z ? 1 : 0].h.getPaddingRight();
            roa roaVar4 = spaVarArr2[z ? 1 : 0].h;
            int U = U(z0());
            roaVar4.l3 = U;
            roaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i13 = spaVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            of9 of9Var2 = this.s;
            lpa lpaVar = this.I;
            gqa gqaVar = this.K;
            View view = this.N;
            gpa gpaVar = this.M;
            r7Var = r7Var2;
            kqa[] kqaVarArr = this.i1;
            if (i13 == 0) {
                of9 of9Var3 = this.n;
                if (adapter != of9Var3) {
                    k1(adapter);
                    spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var3);
                }
                int i14 = -nm.M(1.0f);
                layoutParams.rightMargin = i14;
                layoutParams.leftMargin = i14;
                kqa kqaVar = kqaVarArr[0];
                boolean z8 = kqaVar.h && !kqaVar.e.isEmpty();
                i8 = iArr[0];
                spaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                cg9Var = kqaVarArr[0].t;
                z4 = z8;
                z2 = false;
            } else {
                if (i13 == 1) {
                    kqa kqaVar2 = kqaVarArr[1];
                    z3 = kqaVar2.h && !kqaVar2.e.isEmpty();
                    if (adapter != of9Var2) {
                        k1(adapter);
                        spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var2);
                    }
                } else if (i13 == 2) {
                    kqa kqaVar3 = kqaVarArr[2];
                    z3 = kqaVar3.h && !kqaVar3.e.isEmpty();
                    of9 of9Var4 = this.w;
                    if (adapter != of9Var4) {
                        k1(adapter);
                        spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var4);
                    }
                } else {
                    if (i13 == 3) {
                        of9 of9Var5 = this.r;
                        if (adapter != of9Var5) {
                            k1(adapter);
                            spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var5);
                        }
                    } else if (i13 == 4) {
                        kqa kqaVar4 = kqaVarArr[4];
                        z3 = kqaVar4.h && !kqaVar4.e.isEmpty();
                        of9 of9Var6 = this.x;
                        if (adapter != of9Var6) {
                            k1(adapter);
                            spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var6);
                        }
                    } else {
                        if (i13 == 5) {
                            of9 of9Var7 = this.H;
                            if (adapter != of9Var7) {
                                k1(adapter);
                                spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var7);
                            }
                        } else if (i13 == 15) {
                            if (adapter != eqaVar) {
                                k1(adapter);
                                roa roaVar5 = spaVarArr2[z ? 1 : 0].h;
                                eqaVar.r = roaVar5;
                                roaVar5.setAdapter(eqaVar);
                            }
                        } else if (i13 == 6) {
                            if (adapter != lpaVar) {
                                k1(adapter);
                                spaVarArr2[z ? 1 : 0].h.setAdapter(lpaVar);
                            }
                        } else if (i13 == 7) {
                            of9 of9Var8 = this.Q;
                            if (adapter != of9Var8) {
                                k1(adapter);
                                spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var8);
                            }
                        } else if (n0(i13)) {
                            of9 C1 = C1(spaVarArr2[z ? 1 : 0].y);
                            if (adapter != C1) {
                                k1(adapter);
                                spaVarArr2[z ? 1 : 0].h.setAdapter(C1);
                                spaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            spa spaVar6 = spaVarArr2[z ? 1 : 0];
                            if (spaVar6.y != 9) {
                                m16Var.h(spaVar6.h);
                            }
                            i8 = iArr[1];
                        } else {
                            int i15 = spaVarArr2[z ? 1 : 0].y;
                            if (i15 == 10) {
                                of9 of9Var9 = this.J;
                                if (adapter != of9Var9) {
                                    k1(adapter);
                                    spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var9);
                                }
                            } else if (i15 == 11) {
                                if (adapter != gqaVar) {
                                    k1(adapter);
                                    spaVarArr2[z ? 1 : 0].h.setAdapter(gqaVar);
                                    m16 m16Var2 = gqaVar.w;
                                    roa roaVar6 = spaVarArr2[z ? 1 : 0].h;
                                    gqaVar.s = roaVar6;
                                    m16Var2.h(roaVar6);
                                }
                                cg9Var = gqaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i15 == 12) {
                                if (adapter != null) {
                                    k1(adapter);
                                    spaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (gpaVar.getParent() != spaVarArr2[z ? 1 : 0]) {
                                    nm.F2(gpaVar);
                                    spaVarArr2[z ? 1 : 0].addView(gpaVar, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    r1(nm.M(56.0f) + this.S1, gpaVar);
                                }
                            } else if (i15 == 13) {
                                if (adapter != null) {
                                    k1(adapter);
                                    spaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != spaVarArr2[z ? 1 : 0]) {
                                    nm.F2(view);
                                    spaVarArr2[z ? 1 : 0].addView(view);
                                    r1(this.S1, view);
                                }
                            } else if (i15 == 14) {
                                if (adapter != null) {
                                    k1(adapter);
                                    spaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (loaVar != null && loaVar.getParent() != spaVarArr2[z ? 1 : 0]) {
                                    nm.F2(loaVar);
                                    spaVarArr2[z ? 1 : 0].addView(loaVar);
                                    spaVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        cg9Var = cg9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    cg9Var = cg9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                cg9Var = cg9Var6;
                z2 = true;
            }
            O1(spaVarArr2[z ? 1 : 0]);
            if (z2) {
                spaVarArr2[z ? 1 : 0].h.setSections(false);
                cg9Var2 = cg9Var;
            } else {
                roa roaVar7 = spaVarArr2[z ? 1 : 0].h;
                roaVar7.getClass();
                cg9Var2 = cg9Var;
                cke.l(roaVar7, 20, aje.c6, roaVar7.r2);
                roaVar7.X2 = false;
                roaVar7.L2 = null;
                roaVar7.M2 = null;
                roaVar7.P2 = 0.0f;
                roaVar7.Q2 = null;
                roaVar7.R2 = null;
                roaVar7.N2 = null;
                we9 we9Var = roaVar7.K2;
                if (we9Var != null) {
                    roaVar7.v0(we9Var);
                    roaVar7.K2 = null;
                }
                vl0 vl0Var = roaVar7.V2;
                if (vl0Var != null) {
                    roaVar7.v0(vl0Var);
                    roaVar7.V2 = null;
                }
            }
            N1(spaVarArr2[z ? 1 : 0]);
            spa spaVar7 = spaVarArr2[z ? 1 : 0];
            int i16 = spaVar7.y;
            roa roaVar8 = spaVar7.h;
            if (i16 == 11) {
                roaVar8.setItemAnimator(spaVar7.d);
            } else {
                roaVar8.setItemAnimator(null);
                if (gqaVar != null && spaVarArr2[z ? 1 : 0].h == gqaVar.s) {
                    m16 m16Var3 = gqaVar.w;
                    gqaVar.s = null;
                    m16Var3.h(null);
                }
            }
            if (gpaVar != null && spaVarArr2[z ? 1 : 0].y != 12 && gpaVar.getParent() == spaVarArr2[z ? 1 : 0]) {
                gpaVar.a.onRemoveFromParent();
                spaVarArr2[z ? 1 : 0].removeView(gpaVar);
            }
            if (view != null && spaVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                spa spaVar8 = spaVarArr2[z ? 1 : 0];
                if (parent == spaVar8) {
                    spaVar8.removeView(view);
                }
            }
            if (loaVar != null && spaVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = loaVar.getParent();
                spa spaVar9 = spaVarArr2[z ? 1 : 0];
                if (parent2 == spaVar9) {
                    spaVar9.removeView(loaVar);
                }
            }
            int i17 = spaVarArr2[z ? 1 : 0].y;
            if (i17 == 0 || i17 == 11 || n0(i17) || (i5 = spaVarArr2[z ? 1 : 0].y) == 2 || i5 == 5 || i5 == 6 || ((i5 == 7 && !mpaVar.f0()) || (i6 = spaVarArr2[z ? 1 : 0].y) == 10 || i6 == 13 || i6 == 14)) {
                i = 4;
                if (z) {
                    this.o0 = (byte) 2;
                } else {
                    this.o0 = (byte) 0;
                    if (r7Var != null) {
                        setSearchItemVisibility((z0() || this.M0) ? 8 : 4);
                    }
                }
            } else if (z) {
                if (r7Var != null && r7Var.getVisibility() == 4) {
                    if (!(mtaVar != null ? mtaVar.Q : aVar.r0)) {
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
                if (r7Var != null) {
                    i = 4;
                    if (r7Var.getVisibility() == 4) {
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
            int i18 = spaVarArr2[z ? 1 : 0].y;
            if (i18 == 6) {
                if (!lpaVar.e && !lpaVar.h && lpaVar.d.isEmpty()) {
                    lpaVar.E(0L);
                }
            } else if (i18 != 7) {
                if (n0(i18)) {
                    sqa C12 = C1(spaVarArr2[z ? 1 : 0].y);
                    if (C12 != null) {
                        wdb wdbVar = C12.s;
                        C12.Q();
                        spaVarArr2[z ? 1 : 0].r.e(wdbVar != null && (wdbVar.k() || (g0() && wdbVar.g() > 0)), z);
                        z4 = (wdbVar == null || wdbVar.g() <= 0 || x0()) ? false : true;
                    }
                } else {
                    int i19 = spaVarArr2[z ? 1 : 0].y;
                    if (i19 != 10 && i19 != 11 && i19 != 12 && i19 != 13 && i19 != 14) {
                        if (i19 == 15) {
                            i19 = 8;
                        }
                        kqa kqaVar5 = kqaVarArr[i19];
                        if (!kqaVar5.g && !kqaVar5.i[0] && kqaVar5.a.isEmpty()) {
                            kqaVarArr[i19].g = true;
                            of9Var2.f();
                            if (i19 == 0) {
                                byte b = kqaVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar.getClassGuid(), kqaVarArr[i3].p, null, null);
                            }
                            i3 = i19;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar2.getClassGuid(), kqaVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i20 = spaVarArr2[z ? 1 : 0].y;
            if (i20 == 8 || A0(i20)) {
                spa spaVar10 = spaVarArr2[z ? 1 : 0];
                o42 o42Var = spaVar10.r;
                boolean A0 = A0(spaVar10.y);
                int z1 = z1(spaVarArr2[z ? 1 : 0].y);
                cg0 cg0Var = o42Var.b;
                v61 v61Var = o42Var.f;
                cg0Var.setVisibility((A0 || y0() || p0()) ? 8 : 0);
                if (A0) {
                    v61Var.setVisibility(0);
                    v61Var.h(ki6.M0(2131744258, null), false);
                    i4 = 8;
                } else if (y0()) {
                    i4 = 8;
                    v61Var.setVisibility(8);
                } else {
                    i4 = 8;
                    o42Var.setStickerType(11);
                    v61Var.setVisibility(!x0() ? 0 : 8);
                    v61Var.h(g(), false);
                }
                vxa vxaVar = o42Var.d;
                if (A0) {
                    vxaVar.setText(ki6.M0(2131744236, null));
                    o42Var.e.setText(ki6.M0(2131744237, null));
                } else {
                    vxaVar.setText(ki6.M0(!x0() ? z0() ? 2131747745 : 2131747716 : 2131747773, null));
                    o42Var.e.setText(z0() ? ki6.M0(2131747717, null) : "");
                }
                v61Var.setOnClickListener(new c29(this, A0, z1, (byte) 1));
            } else {
                spa spaVar11 = spaVarArr2[z ? 1 : 0];
                if (spaVar11.y == 9) {
                    if (y0()) {
                        spaVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        spaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        spaVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        spaVarArr2[z ? 1 : 0].r.setStickerType(11);
                        spaVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        spaVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    spaVarArr2[z ? 1 : 0].r.d.setText(ki6.M0(2131747815, null));
                    spaVarArr2[z ? 1 : 0].r.e.setText(z0() ? ki6.M0(2131747816, null) : "");
                    spaVarArr2[z ? 1 : 0].r.f.setOnClickListener(new nna(this, (byte) 2));
                    i4 = 8;
                } else {
                    spaVar11.r.b.setVisibility(0);
                    spaVarArr2[z ? 1 : 0].r.setStickerType(1);
                    spaVarArr2[z ? 1 : 0].r.d.setText(ki6.M0(2131747736, null));
                    spaVarArr2[z ? 1 : 0].r.e.setText(ki6.M0(2131745369, null));
                    i4 = 8;
                    spaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            }
            z5 = false;
            spaVarArr2[z ? 1 : 0].h.setVisibility(0);
            cg9Var3 = cg9Var2;
        }
        int i21 = i8;
        spa spaVar12 = spaVarArr2[z ? 1 : 0];
        spaVar12.b = z4;
        I1(spaVar12, z5);
        spaVarArr2[z ? 1 : 0].s.x1(i21);
        spaVarArr2[z ? 1 : 0].h.e0();
        if (cg9Var3 != null) {
            spaVarArr2[z ? 1 : 0].h.setRecycledViewPool(cg9Var3);
        }
        if (this.o0 == 2) {
            if (mtaVar != null ? mtaVar.Q : aVar.r0) {
                this.q0 = true;
                if (mtaVar != null) {
                    mtaVar.y(true);
                } else {
                    aVar.t(true);
                }
                this.o0 = (byte) 0;
                this.f0 = 0.0f;
                if (r7Var != null) {
                    setSearchItemVisibility(z0() ? i4 : i);
                }
                M1(false);
            }
        }
    }

    public final r7 F(Context context, int i, int i3, String str) {
        r7 r7Var;
        mta mtaVar = this.f;
        if (mtaVar != null) {
            r7Var = mtaVar.B().a(i, i3);
        } else {
            int i4 = aje.t8;
            int e0 = e0(i4);
            int i5 = aje.s8;
            r7 r7Var2 = new r7(context, null, e0, e0(i5), false, null);
            r7Var2.setIcon(i3);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(r7Var2, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
            this.E0.add(r7Var2);
            sa9 iconView = r7Var2.getIconView();
            wie wieVar = this.u1;
            if (iconView != null) {
                cke.s(r7Var2.getIconView(), i5, wieVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                yje M = cke.M(i4);
                r7Var2.setBackground(background);
                cke.j(r7Var2, background, null, M, wieVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new jb(this, i, (byte) 7));
        return r7Var;
    }

    public final /* synthetic */ void F0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.c1, str, new jl9(this, storyItem, (byte) 11));
    }

    public final void F1(a8 a8Var, a8 a8Var2, Runnable runnable) {
        if (this.x1) {
            return;
        }
        if (a8Var2.getCheckView().a.q || !a8Var.getCheckView().a.q) {
            a8Var.setChecked(!a8Var.getCheckView().a.q);
            runnable.run();
        } else {
            float f = -this.h1;
            this.h1 = f;
            nm.F3(f, a8Var, null);
        }
    }

    public final void G0(HashSet hashSet, TL_stories.StoryItem storyItem, g16 g16Var, xdb xdbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(xdbVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(xdbVar.a, j, storyItem);
            a0 = ki6.a0(null, null, 2131744184, xdbVar.b);
        } else {
            deb storiesController = getStoriesController();
            int i = xdbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = ki6.a0(null, null, 2131743944, xdbVar.b);
        }
        u41.b0(this.k1).Q(R.raw.contact_check, 36, nm.X2(a0)).j();
        g16Var.v();
    }

    public final void G1() {
        if (this.f == null) {
            try {
                int e0 = e0(aje.s8);
                int e02 = e0(aje.t8);
                if (e0 == this.g2 && e02 == this.h2) {
                    return;
                }
                this.g2 = e0;
                this.h2 = e02;
                r7[] r7VarArr = {this.l0, this.k0, this.m0, this.n0, this.c0};
                for (int i = 0; i < 5; i++) {
                    r7 r7Var = r7VarArr[i];
                    if (r7Var != null) {
                        r7Var.setIconColor(e0);
                        if (r7Var.getBackground() != null) {
                            aje.G1(r7Var.getBackground(), e02, true);
                        }
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public final zoa H(Context context) {
        zoa zoaVar = new zoa(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            zoaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        zoaVar.f0 = (short) 320;
        int i3 = aje.oi;
        int i4 = aje.ni;
        zoaVar.P = i3;
        zoaVar.Q = i4;
        zoaVar.updateColors();
        zoaVar.setUseMinimalWidth(true);
        zoaVar.setDelegate(new p77((Object) this, (byte) 26));
        return zoaVar;
    }

    public final /* synthetic */ void H0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.c1, storyItem);
    }

    public final void H1() {
        roa roaVar;
        int i = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i >= spaVarArr.length) {
                pqa pqaVar = this.n;
                if (pqaVar != null) {
                    pqaVar.f();
                }
                iqa iqaVar = this.s;
                if (iqaVar != null) {
                    iqaVar.f();
                }
                iqa iqaVar2 = this.w;
                if (iqaVar2 != null) {
                    iqaVar2.f();
                }
                jqa jqaVar = this.r;
                if (jqaVar != null) {
                    jqaVar.X(false);
                }
                iqa iqaVar3 = this.x;
                if (iqaVar3 != null) {
                    iqaVar3.f();
                }
                eqa eqaVar = this.y;
                if (eqaVar != null) {
                    eqaVar.f();
                }
                npa npaVar = this.H;
                if (npaVar != null) {
                    npaVar.f();
                }
                hpa hpaVar = this.S;
                if (hpaVar != null) {
                    hpaVar.f();
                }
                Iterator it = this.b2.values().iterator();
                while (it.hasNext()) {
                    ((tqa) it.next()).c.f();
                }
                return;
            }
            spa spaVar = spaVarArr[i];
            if (spaVar != null && (roaVar = spaVar.h) != null && roaVar.g0()) {
                post(new ona(this, (byte) 13));
                return;
            }
            i++;
        }
    }

    public boolean I() {
        return this instanceof fl5;
    }

    public final void I0(int i, TL_stories.StoryItem storyItem, String str) {
        wz8 wz8Var = new wz8((Object) this, i, (Object) storyItem, (byte) 12);
        deb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.c1, arrayList);
        u41.b0(this.k1).K(R.raw.chats_archived, nm.X2(ki6.G(1, "StoryRemovedFromAlbumTitle", str)), ki6.M0(2131743334, null), wz8Var).j();
    }

    public final void I1(spa spaVar, boolean z) {
        boolean z2 = spaVar.b && this.a && !spaVar.e();
        re9 fastScroll = spaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = spaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            spaVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<re9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new vl4(fastScroll));
                spaVar.c = ofFloat;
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<re9, Float>) property, fastScroll.getAlpha(), 1.0f);
            spaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final void J() {
        loa loaVar = this.O;
        if (loaVar != null && loaVar.h()) {
            q29 currentPage = loaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            loaVar.m(false, false);
        }
        noa noaVar = this.P;
        if (noaVar == null || !noaVar.f) {
            return;
        }
        x1(false);
    }

    public final /* synthetic */ void J0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        u41.b0(this.k1).G(R.raw.chats_archived, 5000, ki6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void J1() {
        r7 r7Var = this.k0;
        if (r7Var != null) {
            boolean z = this.k1.getMessagesController().I2(this.c1) || h0();
            r7Var.setAlpha(z ? 0.5f : 1.0f);
            if (z) {
                if (r7Var.getBackground() != null) {
                    r7Var.setBackground(null);
                }
            } else if (r7Var.getBackground() == null) {
                int i = aje.t8;
                wu9 d0 = aje.d0(e0(i), 5, -1);
                yje M = cke.M(i);
                r7Var.setBackground(d0);
                cke.j(r7Var, d0, null, M, this.u1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        spa[] spaVarArr = this.b0;
        motionEvent.offsetLocation(x - spaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - spaVarArr[0].getY()) - spaVarArr[0].h.getFastScroll().getY());
        return spaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final /* synthetic */ void K0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void K1() {
        loa loaVar = this.O;
        if (loaVar != null) {
            int M = nm.M(48.0f) + this.S1;
            cn3 cn3Var = this.G0;
            loaVar.setPaddingTop(M + (cn3Var != null ? (int) cn3Var.c(nm.M(7.0f)) : 0));
        }
    }

    public final boolean L(int i) {
        kqa[] kqaVarArr = this.j1.n;
        if (kqaVarArr == null) {
            return false;
        }
        kqa[] kqaVarArr2 = this.i1;
        if (i == 0) {
            kqa kqaVar = kqaVarArr2[i];
            if (!kqaVar.h) {
                int[] iArr = kqaVar.f;
                int[] iArr2 = kqaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = kqaVarArr2[i].f;
            int[] iArr4 = kqaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        kqaVarArr2[i].a.addAll(kqaVarArr[i].a);
        kqaVarArr2[i].c.addAll(kqaVarArr[i].c);
        for (Map.Entry entry : kqaVarArr[i].d.entrySet()) {
            kqaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            kqaVarArr2[i].b[i3] = kqaVarArr[i].b[i3].clone();
            kqa kqaVar2 = kqaVarArr2[i];
            int[] iArr5 = kqaVar2.j;
            kqa kqaVar3 = kqaVarArr[i];
            iArr5[i3] = kqaVar3.j[i3];
            kqaVar2.i[i3] = kqaVar3.i[i3];
        }
        kqaVarArr2[i].e.addAll(kqaVarArr[i].e);
        return !kqaVarArr[i].a.isEmpty();
    }

    public final void L0(int i, long j) {
        sdb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        xdb xdbVar = (xdb) A.h.remove(c);
        cae caeVar = new cae();
        caeVar.peer = gj7.w1(i3).n1(A.b);
        caeVar.album_id = xdbVar.a;
        ConnectionsManager.getInstance(i3).sendRequest(caeVar, null);
        A.g(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v4 */
    public final boolean M(int i, vpa vpaVar) {
        final ?? r14;
        vpa vpaVar2;
        vpa vpaVar3;
        wdb wdbVar;
        tub O0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        koa koaVar;
        ?? r10;
        koa koaVar2;
        String str;
        a8 a8Var;
        boolean z;
        vpa vpaVar4;
        a8 a8Var2;
        a8 a8Var3;
        tqa B1;
        boolean n0 = n0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        gj7 w1 = gj7.w1(currentAccount);
        long j = this.c1;
        qzc b2 = w1.b2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b = 3;
        byte b3 = 2;
        final byte b4 = 0;
        if (A0(i) && h && (B1 = B1(i)) != null) {
            int i3 = B1.b;
            vpaVar.N0(R.drawable.menu_add_stories, new sna(this, i3, b4), ki6.M0(2131744251, null), false, true);
            h(vpaVar, eVar, this.c1, i3);
            vpaVar.N0(R.drawable.tabs_reorder, new sna(this, i3, b3), ki6.M0(2131744243, null), false, true);
            vpaVar.N0(R.drawable.msg_delete, new sna(this, i3, b), ki6.M0(2131744249, null), true, true);
            vpaVar.U();
            i(vpaVar);
            return true;
        }
        byte b5 = 5;
        byte b6 = 11;
        byte b7 = 8;
        if (i == 14) {
            loa loaVar = this.O;
            if (loaVar != null) {
                q29 currentPage = loaVar.getCurrentPage();
                f5b f5bVar = currentPage == null ? null : currentPage.e;
                if (f5bVar != null) {
                    long j3 = loaVar.c;
                    int i4 = loaVar.b;
                    boolean w = j3 == b6f.h(i4).e() ? true : j3 >= 0 ? false : pe2.w(5, gj7.w1(i4).O0(Long.valueOf(-j3)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (f5bVar.c) {
                        str = 0;
                        a8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        a8Var = vpaVar.N0(R.drawable.menu_sort_value, new mda(f5bVar, runnableArr, b6), ki6.M0(2131750075, null), false, false);
                        z = true;
                    }
                    if (loaVar.b()) {
                        vpaVar.N0(R.drawable.menu_folder_add, new ona(this, b6), ki6.M0(2131749976, str), false, true);
                        z = true;
                    }
                    if (loaVar.e.h()) {
                        if (!f5bVar.i().isEmpty() || currentPage.d) {
                            vpaVar.N0(R.drawable.tabs_reorder, new ona(this, (byte) 12), ki6.M0(2131749910, str), false, true);
                            vpaVar4 = vpaVar;
                        } else {
                            vpaVar4 = vpaVar;
                        }
                        z = true;
                    } else {
                        vpaVar4 = vpaVar;
                    }
                    if (z) {
                        vpaVar4.U();
                    }
                    a8 q0 = vpaVar4.q0(ki6.M0(2131750073, str));
                    a8 q02 = vpaVar4.q0(ki6.M0(2131750077, str));
                    a8 q03 = vpaVar4.q0(ki6.M0(2131750072, str));
                    a8 q04 = vpaVar4.q0(ki6.M0(2131750074, str));
                    if (w) {
                        vpaVar4.U();
                        a8 q05 = vpaVar4.q0(ki6.M0(2131750079, str));
                        a8Var3 = vpaVar4.q0(ki6.M0(2131750078, str));
                        a8Var2 = q05;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    f5b f5bVar2 = f5bVar;
                    gaa gaaVar = new gaa(a8Var, f5bVar2, q0, q02, q03, q04, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = gaaVar;
                    gaaVar.run();
                    t29.l(q0, f5bVar2, runnableArr[0], 1);
                    t29.l(q02, f5bVar2, runnableArr[0], 2);
                    t29.l(q03, f5bVar2, runnableArr[0], 4);
                    t29.l(q04, f5bVar2, runnableArr[0], 8);
                    if (w) {
                        t29.l(a8Var4, f5bVar2, runnableArr[0], 256);
                        t29.l(a8Var5, f5bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || b2 == null || !b2.bot || !b2.bot_has_main_app || !b2.bot_can_edit || (koaVar = this.N) == null) {
            if (i == 11) {
                vpaVar.N0(R.drawable.msg_discussion, new ona(this, b7), ki6.M0(2131745426, null), false, true);
                vpaVar.U();
                vpaVar.N0(R.drawable.msg_home, new ona(this, (byte) 9), ki6.M0(2131754383, null), false, true);
                vpaVar.N0(R.drawable.msg_delete, new ona(this, (byte) 10), ki6.M0(2131751513, null), false, true);
                return true;
            }
            if ((i == 8 || A0(i)) && h) {
                r14 = 1;
                vpaVar2 = vpaVar;
                vpaVar2.N0(R.drawable.menu_album_add, new ona(this, (byte) 2), ki6.M0(2131744260, null), false, true);
                vpaVar2.U();
            } else {
                vpaVar2 = vpaVar;
                r14 = 1;
            }
            i(vpaVar2);
            if (fj3.B(j)) {
                return r14;
            }
            if (b2 != null && b2.bot) {
                return r14;
            }
            vpaVar2.N0(R.drawable.msg_calendar2, new sna(this, i, r14), ki6.M0(2131752585, null), false, true);
            if (this.W0 == null || z0() || (O0 = gj7.w1(currentAccount).O0(Long.valueOf(this.W0.id))) == null || (tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                vpaVar3 = vpaVar;
            } else {
                vpaVar3 = vpaVar;
                vpaVar3.N0(R.drawable.msg_archive, new ona(this, (byte) 3), ki6.M0(2131747375, null), false, true);
            }
            kqa[] kqaVarArr = this.i1;
            if (!n0) {
                kqa kqaVar = kqaVarArr[0];
                if (!kqaVar.s || !kqaVar.r) {
                    boolean[] zArr = kqaVar.i;
                    if (zArr[0] && zArr[r14] && kqaVar.l) {
                        return r14;
                    }
                }
            }
            vpaVar3.U();
            final a8 q06 = vpaVar3.q0(ki6.M0(2131748292, null));
            final a8 q07 = vpaVar3.q0(ki6.M0(2131748291, null));
            if (!n0) {
                byte b8 = kqaVarArr[0].q;
                q06.setChecked((b8 == 0 || b8 == r14) ? r14 : false);
                byte b9 = kqaVarArr[0].q;
                q07.setChecked((b9 == 0 || b9 == 2) ? r14 : false);
                q06.setOnClickListener(new View.OnClickListener(this) { // from class: una
                    public final /* synthetic */ uqa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = b4;
                        final a8 a8Var6 = q07;
                        final a8 a8Var7 = q06;
                        final uqa uqaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                uqaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: yna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b12 = b11;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        uqa uqaVar2 = uqaVar;
                                        switch (b12) {
                                            case 0:
                                                uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                uqaVar2.y();
                                                break;
                                            default:
                                                uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                uqaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                uqaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: yna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        uqa uqaVar2 = uqaVar;
                                        switch (b122) {
                                            case 0:
                                                uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                uqaVar2.y();
                                                break;
                                            default:
                                                uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                uqaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                q07.setOnClickListener(new View.OnClickListener(this) { // from class: una
                    public final /* synthetic */ uqa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = r14;
                        final a8 a8Var6 = q06;
                        final a8 a8Var7 = q07;
                        final uqa uqaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                uqaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: yna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b11;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        uqa uqaVar2 = uqaVar;
                                        switch (b122) {
                                            case 0:
                                                uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                uqaVar2.y();
                                                break;
                                            default:
                                                uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                uqaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                uqaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: yna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        uqa uqaVar2 = uqaVar;
                                        switch (b122) {
                                            case 0:
                                                uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                uqaVar2.y();
                                                break;
                                            default:
                                                uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                uqaVar2.y();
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
            final sqa C1 = C1(i);
            if (C1 != null && (wdbVar = C1.s) != null) {
                q06.setChecked(wdbVar.n);
                q07.setChecked(C1.s.o);
            }
            final byte b10 = 0;
            q06.setOnClickListener(new View.OnClickListener(this) { // from class: tna
                public final /* synthetic */ uqa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b11 = b10;
                    final sqa sqaVar = C1;
                    final a8 a8Var6 = q07;
                    final a8 a8Var7 = q06;
                    uqa uqaVar = this.b;
                    switch (b11) {
                        case 0:
                            final byte b12 = 0;
                            uqaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: vna
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wdb wdbVar2;
                                    wdb wdbVar3;
                                    byte b13 = b12;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    sqa sqaVar2 = sqaVar;
                                    switch (b13) {
                                        case 0:
                                            if (sqaVar2 != null && (wdbVar2 = sqaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                wdbVar2.n = z2;
                                                wdbVar2.o = z3;
                                                wdbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (sqaVar2 != null && (wdbVar3 = sqaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                wdbVar3.n = z4;
                                                wdbVar3.o = z5;
                                                wdbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 1;
                            uqaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: vna
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wdb wdbVar2;
                                    wdb wdbVar3;
                                    byte b132 = b13;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    sqa sqaVar2 = sqaVar;
                                    switch (b132) {
                                        case 0:
                                            if (sqaVar2 != null && (wdbVar2 = sqaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                wdbVar2.n = z2;
                                                wdbVar2.o = z3;
                                                wdbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (sqaVar2 != null && (wdbVar3 = sqaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                wdbVar3.n = z4;
                                                wdbVar3.o = z5;
                                                wdbVar3.d(true);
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
            q07.setOnClickListener(new View.OnClickListener(this) { // from class: tna
                public final /* synthetic */ uqa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b112 = b11;
                    final sqa sqaVar = C1;
                    final a8 a8Var6 = q06;
                    final a8 a8Var7 = q07;
                    uqa uqaVar = this.b;
                    switch (b112) {
                        case 0:
                            final byte b12 = 0;
                            uqaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: vna
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wdb wdbVar2;
                                    wdb wdbVar3;
                                    byte b132 = b12;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    sqa sqaVar2 = sqaVar;
                                    switch (b132) {
                                        case 0:
                                            if (sqaVar2 != null && (wdbVar2 = sqaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                wdbVar2.n = z2;
                                                wdbVar2.o = z3;
                                                wdbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (sqaVar2 != null && (wdbVar3 = sqaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                wdbVar3.n = z4;
                                                wdbVar3.o = z5;
                                                wdbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 1;
                            uqaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: vna
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wdb wdbVar2;
                                    wdb wdbVar3;
                                    byte b132 = b13;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    sqa sqaVar2 = sqaVar;
                                    switch (b132) {
                                        case 0:
                                            if (sqaVar2 != null && (wdbVar2 = sqaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                wdbVar2.n = z2;
                                                wdbVar2.o = z3;
                                                wdbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (sqaVar2 != null && (wdbVar3 = sqaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                wdbVar3.n = z4;
                                                wdbVar3.o = z5;
                                                wdbVar3.d(true);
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
        int itemsCount = koaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().r4.I2.f()) {
            koaVar2 = koaVar;
            r10 = 0;
            vpaVar.N0(R.drawable.msg_addbot, new ona(this, (byte) 4), ki6.M0(2131746281, null), false, true);
        } else {
            r10 = 0;
            koaVar2 = koaVar;
        }
        if (itemsCount > 1 && !koaVar2.d()) {
            vpaVar.N0(R.drawable.tabs_reorder, new ona(this, b5), ki6.M0(2131746254, r10), false, true);
        }
        if (itemsCount > 0) {
            vpaVar.N0(R.drawable.msg_select, new ona(this, (byte) 6), ki6.M0(koaVar2.d() ? 2131746252 : 2131746253, r10), false, true);
        }
        if (!TextUtils.isEmpty(koaVar2.getCurrentLang())) {
            vpaVar.N0(R.drawable.msg_delete, new ona(this, (byte) 7), ki6.a0(r10, r10, 2131746255, yye.G0(koaVar2.getCurrentLang(), r10, r10)), true, true);
            return true;
        }
        return true;
    }

    public final void M0(int i, String str, long j) {
        sdb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((xdb) A.h.get(c)).b = str;
        cbe cbeVar = new cbe();
        cbeVar.peer = gj7.w1(i3).n1(A.b);
        cbeVar.album_id = i;
        cbeVar.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(cbeVar, null);
        A.g(true);
    }

    public final void M1(boolean z) {
        loa loaVar;
        noa noaVar;
        B(true, true);
        sa9 sa9Var = this.j0;
        if (sa9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((loaVar = this.O) == null || !loaVar.h()) && ((noaVar = this.P) == null || !noaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        sa9Var.setAlpha(f);
        if (z) {
            m(W(1.0f) > 0.5f);
        } else if (this.o0 == 2) {
            m(this.g0 > 0.1f);
        } else {
            m(this.f0 < 0.1f);
        }
    }

    public final void N(int i, kf9 kf9Var, boolean z) {
        wpa wpaVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((tb6) kf9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    wpaVar = null;
                    break;
                } else {
                    if (K0 <= ((wpa) arrayList.get(i3)).b) {
                        wpaVar = (wpa) arrayList.get(i3);
                        break;
                    }
                    i3++;
                }
            }
            if (wpaVar == null) {
                wpaVar = (wpa) h50.g(1, arrayList);
            }
            if (wpaVar != null) {
                C0(i, wpaVar.d, wpaVar.b + 1, z);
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
            kqa[] kqaVarArr = this.i1;
            if (kqaVarArr[i3].h && !z) {
                return;
            }
            long j3 = this.c1;
            if (fj3.B(j3)) {
                return;
            }
            kqaVarArr[i3].h = false;
            e0e e0eVar = new e0e();
            byte b = 2;
            if (i3 == 0) {
                byte b2 = kqaVarArr[i3].q;
                if (b2 == 1) {
                    e0eVar.filter = new hgc();
                } else if (b2 == 2) {
                    e0eVar.filter = new lgc();
                } else {
                    e0eVar.filter = new ggc();
                }
            } else if (i3 == 1) {
                e0eVar.filter = new cgc();
            } else if (i3 == 2) {
                e0eVar.filter = new jgc();
            } else {
                e0eVar.filter = new egc();
            }
            e0eVar.limit = 100;
            e eVar = this.k1;
            e0eVar.peer = eVar.getMessagesController().n1(j3);
            if (j != 0 && eVar.getUserConfig().e() == j3) {
                e0eVar.saved_peer_id = eVar.getMessagesController().n1(j);
            }
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(e0eVar, new du6(this, kqaVarArr[i3].p, i3, b)), eVar.getClassGuid());
        }
    }

    public final void N1(spa spaVar) {
        boolean h1 = spaVar.h.h1();
        if (h1) {
            spaVar.h.setSectionsDrawBackground(this.R1);
        }
        spaVar.setDrawPageBackground((!this.R1 || h1 || spaVar.y == 15) ? false : true);
        if (spaVar.y != 15) {
            spaVar.setClipToOutline(false);
            spaVar.setBackground(null);
            spaVar.setWallpaper(null);
            return;
        }
        Drawable drawable = spaVar.S;
        if (drawable == null) {
            drawable = spaVar.getBackground();
        }
        Drawable d = av8.d(drawable, this.k1.getCurrentAccount(), this.c1, aje.I.o());
        if (this.R1) {
            spaVar.setBackground(null);
            spaVar.setClipToOutline(false);
            spaVar.setWallpaper(d);
        } else {
            spaVar.setWallpaper(null);
            spaVar.setBackground(d);
            spaVar.setOutlineProvider(new hk((byte) 17));
            spaVar.setClipToOutline(true);
        }
    }

    public final void O(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (nm.S1() || org.telegram.messenger.a.b.getResources().getConfiguration().orientation != 2) {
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
        kqa[] kqaVarArr = this.i1;
        if (i == 0) {
            byte b = kqaVarArr[0].q;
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
        kqaVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, kqaVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), kqaVarArr[i].p, null, null);
    }

    public final void O1(spa spaVar) {
        int i = spaVar.y;
        boolean z = i == 0 || n0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = nqh.d(-1, -1.0f, yv7.D1, f, f2, f3, f3);
        d.topMargin = Z(spaVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = spaVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        spaVar.n.setLayoutParams(d);
    }

    public final String P(boolean z) {
        int i;
        int i3;
        TLRPC.MessageMedia messageMedia;
        koa koaVar;
        if (!p0()) {
            return ki6.M0(2131752960, null);
        }
        if (z && (koaVar = this.N) != null) {
            return koaVar.getBotPreviewsSubtitle();
        }
        hpa hpaVar = this.S;
        if (hpaVar == null || hpaVar.s == null) {
            i = 0;
            i3 = 0;
        } else {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < hpaVar.s.i.size(); i4++) {
                xa7 xa7Var = (xa7) hpaVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = xa7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (xa7.X4(messageMedia.document)) {
                        i3++;
                    } else if (xa7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i3 == 0) {
            return ki6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(ki6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ki6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public int P0() {
        return 0;
    }

    public final void P1(boolean z) {
        int i = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i >= spaVarArr.length) {
                return;
            }
            int childCount = spaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = spaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof hna) {
                    ((hna) childAt).b(false, z);
                } else if (childAt instanceof xqa) {
                    ((xqa) childAt).j(false, z);
                } else if (childAt instanceof kna) {
                    ((kna) childAt).f(false, z);
                } else if (childAt instanceof dna) {
                    ((dna) childAt).e(false, z);
                } else if (childAt instanceof qy2) {
                    ((qy2) childAt).c(false, z);
                } else if (childAt instanceof xi3) {
                    ((xi3) childAt).c0(false, z);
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
        r7 r7Var = this.d0;
        if (r7Var == null) {
            return;
        }
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[1];
        float f2 = 0.0f;
        if (spaVar != null && spaVar.y == 11) {
            f2 = 0.0f + f;
        }
        spa spaVar2 = spaVarArr[0];
        if (spaVar2 != null && spaVar2.y == 11) {
            f2 += 1.0f - f;
        }
        r7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        r7Var.setScaleX(f3);
        r7Var.setScaleY(f3);
        r7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final spa R(int i) {
        int i3 = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i3 >= spaVarArr.length) {
                return null;
            }
            spa spaVar = spaVarArr[i3];
            if (spaVar != null && spaVar.y == i) {
                return spaVar;
            }
            i3++;
        }
    }

    public final void R1() {
        r7 r7Var = this.d0;
        if (r7Var == null) {
            return;
        }
        spa spaVar = this.b0[1];
        byte b = 0;
        boolean z = spaVar != null && spaVar.y == 11;
        if (z) {
            r7Var.setVisibility(0);
        }
        r7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new zna(this, z, b)).setDuration(420L).setInterpolator(h63.h).start();
    }

    public final void S0() {
        wdb wdbVar;
        wdb wdbVar2;
        this.w1.a();
        hpa hpaVar = this.S;
        if (hpaVar != null && (wdbVar2 = hpaVar.s) != null && wdbVar2 != null) {
            wdbVar2.z(hpaVar.w);
        }
        hpa hpaVar2 = this.T;
        if (hpaVar2 != null && (wdbVar = hpaVar2.s) != null && wdbVar != null) {
            wdbVar.z(hpaVar2.w);
        }
        Iterator it = this.b2.values().iterator();
        while (it.hasNext()) {
            hpa hpaVar3 = ((tqa) it.next()).c;
            wdb wdbVar3 = hpaVar3.s;
            if (wdbVar3 != null && wdbVar3 != null) {
                wdbVar3.z(hpaVar3.w);
            }
        }
    }

    public final void S1() {
        boolean z;
        wdb wdbVar;
        boolean p0 = p0();
        r7 r7Var = this.n0;
        r7 r7Var2 = this.m0;
        if (p0) {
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
            if (A0(getClosestTab())) {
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
            SparseArray[] sparseArrayArr = this.S0;
            if (i >= sparseArrayArr[0].size()) {
                z = false;
                break;
            }
            xa7 xa7Var = (xa7) sparseArrayArr[0].valueAt(i);
            hpa hpaVar = this.S;
            if (hpaVar != null && (wdbVar = hpaVar.s) != null && !wdbVar.m(xa7Var.j1())) {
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

    public final int T(int i, int i3, boolean z) {
        int i4 = i3 + (!z ? 1 : -1);
        if (i4 > 6) {
            i4 = !z ? 9 : 6;
        }
        return Utilities.j(i4, 9, (this.d1 && i == 1) ? 1 : 2);
    }

    public final void T0(int i, View view, xa7 xa7Var, int i3) {
        String str;
        if (xa7Var == null || t0()) {
            return;
        }
        noa noaVar = this.P;
        if (noaVar == null || !noaVar.f) {
            int i4 = 0;
            i4 = 0;
            if (this.r1) {
                int i5 = 8;
                if (i3 == 8 && !p()) {
                    return;
                }
                char c = xa7.E0(xa7Var.k) == this.c1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.S0;
                if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0) {
                    sparseArrayArr[c].remove(xa7Var.j1());
                    if (!xa7Var.s(null, false)) {
                        this.T0--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(xa7Var.j1(), xa7Var);
                    if (!xa7Var.s(null, false)) {
                        this.T0++;
                    }
                }
                Q0(sparseArrayArr[0]);
                if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                    s1(false);
                } else {
                    q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                    this.c0.setVisibility(this.T0 == 0 ? 0 : 8);
                    r7 r7Var = this.l0;
                    if (r7Var != null) {
                        r7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14 || sparseArrayArr[0].size() != 1) ? 8 : 0);
                    }
                    r7 r7Var2 = this.k0;
                    if (r7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i5 = 0;
                        }
                        r7Var2.setVisibility(i5);
                    }
                    S1();
                }
                this.U0 = false;
                if (view instanceof hna) {
                    ((hna) view).b(sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0, true);
                } else if (view instanceof yqa) {
                    ((yqa) view).b(0, sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0, true);
                } else if (view instanceof kna) {
                    ((kna) view).f(sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0, true);
                } else if (view instanceof dna) {
                    ((dna) view).e(sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0, true);
                } else if (view instanceof qy2) {
                    ((qy2) view).c(sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0, true);
                } else if (view instanceof xqa) {
                    ((xqa) view).j(sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0, true);
                }
            } else {
                uoa uoaVar = this.g1;
                kqa[] kqaVarArr = this.i1;
                e eVar = this.k1;
                if (i3 == 0) {
                    kqa kqaVar = kqaVarArr[i3];
                    int i6 = i - kqaVar.m;
                    if (i6 >= 0 && i6 < kqaVar.a.size()) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(kqaVarArr[i3].a, i6, this.c1, this.V0, this.d, uoaVar);
                    }
                } else if (i3 == 2 || i3 == 4) {
                    if (view instanceof dna) {
                        ((dna) view).a();
                    }
                } else if (i3 == 5) {
                    PhotoViewer.s0().U1(null, eVar, null);
                    int indexOf = kqaVarArr[i3].a.indexOf(xa7Var);
                    if (indexOf < 0) {
                        PhotoViewer.s0().o1(ss6.t(xa7Var), 0, 0L, 0L, 0L, uoaVar);
                    } else {
                        PhotoViewer.s0().o1(kqaVarArr[i3].a, indexOf, this.c1, this.V0, this.d, uoaVar);
                    }
                } else if (i3 != 1) {
                    byte b = 3;
                    if (i3 == 3) {
                        try {
                            j2d j2dVar = xa7.s1(xa7Var.k) != null ? xa7.s1(xa7Var.k).webpage : null;
                            if (j2dVar == null || (j2dVar instanceof l2d)) {
                                str = null;
                            } else {
                                if (j2dVar.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(xa7Var) == null) {
                                        eVar.createArticleViewer(false).L(xa7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str2 = j2dVar.embed_url;
                                if (str2 != null && str2.length() != 0) {
                                    gz3.E0(eVar, xa7Var, this.g1, j2dVar.site_name, j2dVar.description, j2dVar.url, j2dVar.embed_url, j2dVar.embed_width, j2dVar.embed_height, -1, false);
                                    return;
                                }
                                str = j2dVar.url;
                            }
                            if (str == null) {
                                ArrayList arrayList = ((kna) view).I;
                                str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                            }
                            if (str != null) {
                                f1(str);
                            }
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    } else if (n0(i3)) {
                        sqa C1 = C1(i3);
                        wdb wdbVar = C1 != null ? C1.s : null;
                        if (wdbVar == null) {
                            return;
                        }
                        qkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = getContext();
                        int j1 = xa7Var.j1();
                        leb a = leb.a(this.b0[0].h);
                        a.e = new saa(wdbVar, b);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                            i4 = nm.M(68.0f);
                        }
                        a.s += i4;
                        orCreateStoryViewer.G(context, j1, wdbVar, a);
                    }
                } else if (view instanceof hna) {
                    hna hnaVar = (hna) view;
                    TLRPC.Document I0 = xa7Var.I0();
                    if (hnaVar.K) {
                        if (xa7Var.x()) {
                            PhotoViewer.s0().U1(null, eVar, null);
                            int indexOf2 = kqaVarArr[i3].a.indexOf(xa7Var);
                            if (indexOf2 < 0) {
                                PhotoViewer.s0().o1(ss6.t(xa7Var), 0, 0L, 0L, 0L, uoaVar);
                                return;
                            } else {
                                PhotoViewer.s0().o1(kqaVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, uoaVar);
                                return;
                            }
                        }
                        nm.u2(xa7Var, eVar.getParentActivity(), eVar);
                    } else if (hnaVar.J) {
                        eVar.getFileLoader().g(I0);
                        hnaVar.f(true);
                    } else {
                        xa7 message = hnaVar.getMessage();
                        message.P = true;
                        eVar.getFileLoader().a0(I0, message, 0, 0);
                        hnaVar.f(true);
                    }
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
        qzc qzcVar;
        rzc rzcVar;
        vub vubVar;
        xkc xkcVar;
        xkc xkcVar2;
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
        rzc rzcVar2;
        vub vubVar2;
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
        loa loaVar;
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
        rzc rzcVar3;
        vub vubVar3;
        rzc rzcVar4;
        oqb oqbVar;
        nqa nqaVar;
        zoa zoaVar = this.z0;
        if (zoaVar == null) {
            return;
        }
        boolean z11 = !this.s1.x() ? false : z;
        boolean z12 = (this.M == null || (nqaVar = this.j1) == null || !nqaVar.f) ? false : true;
        long j = this.c1;
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e eVar = this.k1;
        if (i13 <= 0 || eVar == null) {
            i = 1;
            qzcVar = null;
        } else {
            i = 1;
            qzcVar = eVar.getMessagesController().b2(Long.valueOf(j));
        }
        boolean z13 = (qzcVar != null && qzcVar.bot && qzcVar.bot_has_main_app && qzcVar.bot_can_edit) ? i : false;
        int i14 = (qzcVar == null || !qzcVar.bot || qzcVar.bot_can_edit || (rzcVar4 = this.X0) == null || (oqbVar = rzcVar4.bot_info) == null || !oqbVar.has_preview_medias || z13) ? 0 : i;
        int i15 = ((fj3.D(j) || fj3.y(j)) && !fj3.B(j) && (((rzcVar = this.X0) != null && rzcVar.stories_pinned_available) || (((vubVar = this.W0) != null && vubVar.stories_pinned_available) || z0())) && m0()) ? i : 0;
        loa loaVar2 = this.O;
        int i16 = i14;
        boolean z14 = (loaVar2 == null || (((rzcVar3 = this.X0) == null || rzcVar3.stargifts_count <= 0) && ((vubVar3 = this.W0) == null || vubVar3.stargifts_count <= 0))) ? false : i;
        int i17 = i15;
        vub vubVar4 = this.W0;
        if (vubVar4 != null) {
            xkcVar2 = vubVar4.main_tab;
        } else {
            rzc rzcVar5 = this.X0;
            if (rzcVar5 == null) {
                xkcVar = null;
                boolean z15 = z11;
                int i18 = this.H1 == zoaVar.s0 ? i : 0;
                boolean z16 = (i17 == 0 || i16 != 0) ? i : false;
                int i19 = i18;
                i3 = z16 == zoaVar.e(8) ? i19 + 1 : i19;
                if (z13 != zoaVar.e(13)) {
                    i3++;
                }
                if (x0() != zoaVar.e(8)) {
                    i3++;
                }
                if (z14 == zoaVar.e(14) || (loaVar2 != null && z14 && this.G1 != loaVar2.getLastEmojisHash())) {
                    i3++;
                }
                z0 = z0();
                int i20 = 14;
                jpa jpaVar = this.Q;
                int[] iArr2 = this.O0;
                if (z0) {
                    z2 = z14;
                    int i21 = i3;
                    int i22 = (jpaVar.d == null ? i : false) == zoaVar.e(7) ? i21 + 1 : i21;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i9 = 0;
                    } else {
                        z9 = false;
                        i9 = 0;
                    }
                    int i23 = i22;
                    int i24 = z9 == zoaVar.e(i9) ? i23 + 1 : i23;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i10 = z10;
                    } else {
                        i10 = i;
                        z10 = false;
                    }
                    int i25 = i24;
                    int i26 = z10 == zoaVar.e(i10) ? i25 + 1 : i25;
                    if (fj3.B(j)) {
                        i11 = i26;
                    } else {
                        int i27 = i26;
                        int i28 = (iArr2[3] <= 0) == zoaVar.e(3) ? i27 + 1 : i27;
                        i11 = (iArr2[4] <= 0) == zoaVar.e(4) ? i28 + 1 : i28;
                    }
                    int i29 = i12;
                    int i30 = (iArr2[2] <= 0) == zoaVar.e(2) ? i29 + 1 : i29;
                    int i31 = (iArr2[5] <= 0) == zoaVar.e(5) ? i30 + 1 : i30;
                    int i32 = (iArr2[6] <= 0) == zoaVar.e(6) ? i31 + 1 : i31;
                    boolean z17 = !this.J.d.isEmpty();
                    int i33 = i32;
                    i3 = z17 != zoaVar.e(10) ? i33 + 1 : i33;
                    z3 = l0() && !eVar.getMessagesController().J1().b && eVar.getMessagesController().J1().e();
                    z4 = z17;
                    if (z3 != zoaVar.e(11)) {
                        i3++;
                    }
                    if (z12 != zoaVar.e(12)) {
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
                        transitionSet.addTransition(new h7((byte) 3));
                        z5 = z12;
                        transitionSet.setDuration(200L);
                        TransitionManager.beginDelayedTransition(zoaVar.getTabsContainer(), transitionSet);
                        zoaVar.b0 = zoaVar.w;
                        zoaVar.c0 = zoaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray g = zoaVar.g();
                    if (i3 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (x0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, ki6.M0(2131746199, null)));
                        zoaVar.f0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i16 != 0) {
                        arrayList.add(new Pair(8, ki6.M0(2131746256, str)));
                    } else if ((fj3.D(j) || fj3.y(j)) && !fj3.B(j) && ((((rzcVar2 = this.X0) != null && rzcVar2.stories_pinned_available) || (((vubVar2 = this.W0) != null && vubVar2.stories_pinned_available) || z0())) && m0())) {
                        if (o0()) {
                            arrayList.add(new Pair(9, ki6.M0(2131746291, null)));
                            zoaVar.f0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, ki6.M0(2131746199, null)));
                            if (z0()) {
                                arrayList.add(new Pair(9, ki6.M0(2131746291, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M03 = ki6.M0(2131746240, null);
                        HashMap hashMap = t29.d0;
                        f5b f5bVar = loaVar2.d;
                        Object obj2 = "";
                        if (f5bVar == null) {
                            loaVar = loaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M03;
                            i4 = i13;
                        } else {
                            ArrayList arrayList2 = f5bVar.l;
                            str6 = M03;
                            i4 = i13;
                            sparseArray = g;
                            num = 4;
                            Pair pair2 = new Pair(Integer.valueOf(b6f.w0), Long.valueOf(loaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (f5bVar.i && (obj = (CharSequence) hashMap.get(pair2)) != null) {
                                    obj2 = obj;
                                }
                                loaVar = loaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i34 = 0;
                                while (true) {
                                    loaVar = loaVar2;
                                    if (arrayList3.size() >= 3 || i34 >= arrayList2.size()) {
                                        break;
                                    }
                                    TLRPC.Document document = ((dmc) arrayList2.get(i34)).gift.getDocument();
                                    boolean z18 = z5;
                                    if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                        hashSet.add(Long.valueOf(document.id));
                                        arrayList3.add(document);
                                    }
                                    i34++;
                                    loaVar2 = loaVar;
                                    z5 = z18;
                                }
                                z8 = z5;
                                if (!arrayList3.isEmpty()) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                                    int i35 = 0;
                                    while (i35 < arrayList3.size()) {
                                        TLRPC.Document document2 = (TLRPC.Document) arrayList3.get(i35);
                                        String str7 = "😀";
                                        if (document2 == null) {
                                            i8 = i35;
                                        } else {
                                            i8 = i35;
                                            TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) nm.W(TLRPC.TL_documentAttributeCustomEmoji.class, document2.attributes);
                                            if (tL_documentAttributeCustomEmoji == null || TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt)) {
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = (TLRPC.TL_documentAttributeSticker) nm.W(TLRPC.TL_documentAttributeSticker.class, document2.attributes);
                                                if (tL_documentAttributeSticker != null && !TextUtils.isEmpty(tL_documentAttributeSticker.alt)) {
                                                    str7 = tL_documentAttributeSticker.alt;
                                                }
                                            } else {
                                                str7 = tL_documentAttributeCustomEmoji.alt;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                                        spannableStringBuilder2.setSpan(new nn(document2, 0.9f, (Paint.FontMetricsInt) null), 0, spannableStringBuilder2.length(), 33);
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
                                    this.G1 = loaVar.getLastEmojisHash();
                                }
                                i7 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i7];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                pair = new Pair(14, TextUtils.concat(charSequenceArr2));
                                this.G1 = loaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i7 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i7];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        pair = new Pair(14, TextUtils.concat(charSequenceArr22));
                        this.G1 = loaVar.getLastEmojisHash();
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
                        arrayList.add(new Pair(13, ki6.M0(2131746256, null)));
                    }
                    if (!z0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, ki6.M0(2131745469, null)));
                        } else {
                            str3 = null;
                        }
                        if (jpaVar.d != null) {
                            arrayList.add(new Pair(7, ki6.M0(2131749071, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && jpaVar.d == null) {
                                arrayList.add(new Pair(0, ki6.M0(2131744962, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, ki6.M0(2131744963, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, ki6.M0(2131745455, str4)));
                                    gj7.g1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] > 0) {
                                    arrayList.add(new Pair(1, ki6.M0(2131744970, null)));
                                }
                                if (pair != null && z19) {
                                    arrayList.add(pair);
                                }
                                if (fj3.B(j)) {
                                    if (iArr[3] > 0) {
                                        str5 = null;
                                        arrayList.add(new Pair(3, ki6.M0(2131744966, null)));
                                    } else {
                                        str5 = null;
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, ki6.M0(2131744961, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, ki6.M0(2131744959, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    str5 = null;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, ki6.M0(2131744961, null)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, ki6.M0(2131744958, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, ki6.M0(2131744969, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, ki6.M0(2131744968, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, ki6.M0(i4 > 0 ? 2131744845 : 2131744841, null)));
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
                        if (fj3.B(j)) {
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
                    if (zoaVar.s0) {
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
                                        M0 = ki6.M0(2131744962, null);
                                    } else if (i36 == 1) {
                                        M0 = ki6.M0(2131744970, null);
                                    } else if (i36 == 2) {
                                        M0 = ki6.M0(2131744958, null);
                                    } else if (i36 == 3) {
                                        M0 = ki6.M0(2131744966, null);
                                    } else if (i36 == 4) {
                                        M0 = ki6.M0(2131744961, null);
                                    } else if (i36 != 5) {
                                        if (i36 == 8) {
                                            M02 = ki6.M0(2131746199, null);
                                        } else if (i36 != i20) {
                                            str2 = null;
                                            arrayList.add(new Pair(valueOf2, str2));
                                        } else {
                                            M02 = ki6.M0(2131746240, null);
                                        }
                                        str2 = M02;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = ki6.M0(2131744969, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i20 = 14;
                        }
                    }
                    if (xkcVar != null) {
                        int b0 = b0(xkcVar);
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
                                if (zoaVar.e(((Integer) pair3.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    zoaVar.a(((Integer) pair3.first).intValue(), (CharSequence) pair3.second, sparseArray2);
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
                this.H1 = zoaVar.s0;
                zoaVar.c();
                Z0();
                C();
            }
            xkcVar2 = rzcVar5.main_tab;
        }
        xkcVar = xkcVar2;
        boolean z152 = z11;
        if (this.H1 == zoaVar.s0) {
        }
        if (i17 == 0) {
        }
        int i192 = i18;
        if (z16 == zoaVar.e(8)) {
        }
        if (z13 != zoaVar.e(13)) {
        }
        if (x0() != zoaVar.e(8)) {
        }
        if (z14 == zoaVar.e(14)) {
        }
        i3++;
        z0 = z0();
        int i202 = 14;
        jpa jpaVar2 = this.Q;
        int[] iArr22 = this.O0;
        if (z0) {
        }
        if (i3 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.H1 = zoaVar.s0;
        zoaVar.c();
        Z0();
        C();
    }

    public final int U(boolean z) {
        return this.O1 + this.U1 + (z ? nm.M(52.0f) : 0);
    }

    public final boolean U0(xa7 xa7Var, View view, int i, boolean z) {
        noa noaVar;
        final TL_stories.StoryItem storyItem;
        hpa hpaVar;
        wdb wdbVar;
        final byte b = 0;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && xa7Var != null && ((noaVar = this.P) == null || !noaVar.f)) {
                nm.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.c1;
                int i3 = 8;
                final byte b2 = 1;
                if (!z || (!(A0(getClosestTab()) || getClosestTab() == 8) || this.r1)) {
                    char c = xa7.E0(xa7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(xa7Var.j1(), xa7Var);
                    if (!xa7Var.s(null, false)) {
                        this.T0++;
                    }
                    this.c0.setVisibility(this.T0 == 0 ? 0 : 8);
                    r7 r7Var = this.l0;
                    if (r7Var != null) {
                        r7Var.setVisibility((getClosestTab() == 8 || getClosestTab() == 13 || getClosestTab() == 14) ? 8 : 0);
                    }
                    r7 r7Var2 = this.k0;
                    if (r7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i3 = 0;
                        }
                        r7Var2.setVisibility(i3);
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
                        nm.y(view2);
                        arrayList.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i4++;
                    }
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.U0 = false;
                    if (view instanceof hna) {
                        ((hna) view).b(true, true);
                    } else if (view instanceof yqa) {
                        ((yqa) view).b(i, true, true);
                    } else if (view instanceof kna) {
                        ((kna) view).f(true, true);
                    } else if (view instanceof dna) {
                        ((dna) view).e(true, true);
                    } else if (view instanceof qy2) {
                        ((qy2) view).c(true, true);
                    } else if (view instanceof xqa) {
                        ((xqa) view).j(true, true);
                    }
                    if (!this.r1) {
                        s1(true);
                    }
                    Q0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
                if (view instanceof xqa) {
                    xqa xqaVar = (xqa) view;
                    xqaVar.k(xqaVar.r, xqaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = xa7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean A0 = A0(getClosestTab());
                    g16 L = g16.L(eVar, view);
                    g16 M = L.M();
                    M.b(R.drawable.ic_ab_back, ki6.M0(2131753710, null), new dp1(L, b), false);
                    M.k();
                    g16.e(M, getStoriesController().A(j, true), hashSet, true, new xna(this, storyItem2, L, b2), new bw0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, ki6.M0(2131744258, null), new d30(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, ki6.M0(2131744242, null), new yma((Object) this, (Object) xa7Var, (Object) view, i, (byte) 2), false);
                    final byte b3 = 3;
                    if (A0) {
                        int z1 = z1(getClosestTab());
                        String v = getStoriesController().v(z1, j);
                        L.b(R.drawable.tabs_reorder, ki6.M0(2131744243, null), new sna(this, z1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, ki6.M0(2131744244, null), new yma((Object) this, z1, (Object) storyItem, (Object) v, (byte) 3), false);
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (hpaVar = this.S) != null && (wdbVar = hpaVar.s) != null) {
                            if (wdbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, ki6.M0(2131744240, null), new Runnable(this) { // from class: boa
                                    public final /* synthetic */ uqa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        uqa uqaVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uqaVar.u1, uqaVar.getContext());
                                                String M0 = ki6.M0(2131751410, null);
                                                ze zeVar = alertDialog$Builder.a;
                                                zeVar.V = M0;
                                                zeVar.X = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(ki6.M0(2131751521, null), new goa(uqaVar, storyItem3));
                                                alertDialog$Builder.g(ki6.M0(2131752532, null), new t6a((byte) 11));
                                                zeVar.show();
                                                zeVar.i();
                                                break;
                                            case 1:
                                                uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                uqaVar.J0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, ki6.M0(2131744245, null), new Runnable(this) { // from class: boa
                                    public final /* synthetic */ uqa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        uqa uqaVar = this.b;
                                        switch (b42) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uqaVar.u1, uqaVar.getContext());
                                                String M0 = ki6.M0(2131751410, null);
                                                ze zeVar = alertDialog$Builder.a;
                                                zeVar.V = M0;
                                                zeVar.X = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(ki6.M0(2131751521, null), new goa(uqaVar, storyItem3));
                                                alertDialog$Builder.g(ki6.M0(2131752532, null), new t6a((byte) 11));
                                                zeVar.show();
                                                zeVar.i();
                                                break;
                                            case 1:
                                                uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                uqaVar.J0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        L.b(R.drawable.msg_archive, ki6.M0(2131744250, null), new Runnable(this) { // from class: boa
                            public final /* synthetic */ uqa b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                uqa uqaVar = this.b;
                                switch (b42) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uqaVar.u1, uqaVar.getContext());
                                        String M0 = ki6.M0(2131751410, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M0;
                                        zeVar.X = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(ki6.M0(2131751521, null), new goa(uqaVar, storyItem3));
                                        alertDialog$Builder.g(ki6.M0(2131752532, null), new t6a((byte) 11));
                                        zeVar.show();
                                        zeVar.i();
                                        break;
                                    case 1:
                                        uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        uqaVar.J0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, ki6.M0(2131751521, null), new Runnable(this) { // from class: boa
                        public final /* synthetic */ uqa b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            uqa uqaVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uqaVar.u1, uqaVar.getContext());
                                    String M0 = ki6.M0(2131751410, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    zeVar.X = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(ki6.M0(2131751521, null), new goa(uqaVar, storyItem3));
                                    alertDialog$Builder.g(ki6.M0(2131752532, null), new t6a((byte) 11));
                                    zeVar.show();
                                    zeVar.i();
                                    break;
                                case 1:
                                    uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    uqaVar.J0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = (byte) 3;
                    L.u = true;
                    L.v = true;
                    L.S = true;
                    L.T = (byte) 3;
                    Point point = nm.q;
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

    public final void U1(int i, int i3) {
        spa spaVar = this.b0[0];
        if (s0(spaVar)) {
            td5 td5Var = spaVar.O;
            sd5 sd5Var = td5Var.b;
            kf9 kf9Var = td5Var.a;
            if (td5Var.e == 0 && td5Var.c.g(i3) >= 0 && kf9Var.getWidth() > 0 && kf9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(kf9Var.getHeight(), sd5Var.s0()));
                float height = kf9Var.getHeight() - kf9Var.getPaddingBottom();
                float width = kf9Var.getWidth() / 2.0f;
                float height2 = height > max ? (max + height) / 2.0f : kf9Var.getHeight() / 2.0f;
                if (sd5Var.K(height2)) {
                    ud5 ud5Var = td5Var.d;
                    if (ud5Var.e == 2) {
                        ud5Var.e = (byte) 3;
                        ud5Var.g = -1;
                        ud5Var.f = -1;
                    }
                    if (td5Var.b(width, height2)) {
                        td5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (s0(spaVar)) {
            spaVar.s.x1(i3);
            spaVar.h.e0();
            nm.a4(spaVar.h);
        }
    }

    public final int V(int i) {
        return Z(i) + nm.M(54.0f) + this.S1 + this.T1 + this.e2 + (i == 9 ? nm.M(64.0f) : 0) + ((i == 0 || n0(i)) ? nm.M(2.0f) : 0);
    }

    public boolean V0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean V1(View view, View view2) {
        if (t0()) {
            return null;
        }
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[0];
        if (spaVar == null) {
            return null;
        }
        boolean n0 = n0(spaVar.y);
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
                fna.C(T);
            } else if (Y(spaVarArr[0].y) >= 5 || A0(spaVarArr[0].y)) {
                fna.G(T);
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
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[1];
        if (spaVar != null && i0(spaVar.y)) {
            f2 = 0.0f + f;
        }
        spa spaVar2 = spaVarArr[0];
        return (spaVar2 == null || !i0(spaVar2.y)) ? f2 : (1.0f - f) + f2;
    }

    public final void W0(float f) {
        spa[] spaVarArr = this.b0;
        if (f != 1.0f || spaVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                spaVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                spaVarArr[1].setTranslationX(spaVarArr[0].getMeasuredWidth() - (spaVarArr[0].getMeasuredWidth() * f));
            } else {
                spaVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                spaVarArr[1].setTranslationX((spaVarArr[0].getMeasuredWidth() * f) - spaVarArr[0].getMeasuredWidth());
            }
            a1(getTabProgress());
            float W = W(f);
            this.g0 = W;
            this.i0.setVisibility((W == 0.0f || !q() || o0()) ? 4 : 0);
            r7 r7Var = this.e0;
            if (r7Var == null || q()) {
                this.f0 = X(f);
                R1();
            } else {
                setSearchItemVisibility(z0() ? 8 : 4);
                this.f0 = 0.0f;
            }
            M1(false);
            if (f == 1.0f) {
                spa spaVar = spaVarArr[0];
                spaVarArr[0] = spaVarArr[1];
                spaVarArr[1] = spaVar;
                spaVar.setVisibility(8);
                if (r7Var != null && this.o0 == 2) {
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
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[0];
        if (spaVar == null) {
            return null;
        }
        if (this.d1 && n0(spaVar.y)) {
            return null;
        }
        boolean n0 = n0(spaVarArr[0].y);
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
                fna.C(T);
            } else if (Y(spaVarArr[0].y) >= 5 || A0(spaVarArr[0].y)) {
                fna.G(T);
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
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[1];
        if (spaVar != null && w0(spaVar.y) && spaVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        spa spaVar2 = spaVarArr[0];
        return (spaVar2 == null || !w0(spaVar2.y) || spaVarArr[0].y == 11) ? f2 : (1.0f - f) + f2;
    }

    public final int Y(int i) {
        sqa C1;
        wdb wdbVar;
        if (!n0(i) || (C1 = C1(i)) == null || (wdbVar = C1.s) == null) {
            return 0;
        }
        return wdbVar.g();
    }

    public final int Z(int i) {
        noa noaVar = this.P;
        return (int) ((noaVar == null || !(A0(i) || i == 8)) ? 0.0f : noaVar.getVisibilityFactor() * nm.M(40.0f));
    }

    public void Z0() {
        boolean z = z0() || o0();
        qqa qqaVar = this.T.x;
        if (qqaVar != null) {
            qqaVar.b(z && getClosestTab() == 9);
        }
        qqa qqaVar2 = this.S.x;
        if (qqaVar2 != null) {
            qqaVar2.b(z && getClosestTab() == 8);
        }
        for (tqa tqaVar : this.b2.values()) {
            hpa hpaVar = tqaVar.c;
            if (hpaVar.s != null) {
                hpaVar.x.b(z && getClosestTab() == tqaVar.a);
            }
        }
        r7 r7Var = this.e0;
        if (r7Var != null) {
            bt1 bt1Var = this.A0;
            r7Var.setSearchFieldHint(ki6.M0((bt1Var != null && bt1Var.a() && getSelectedTab() == 11) ? 2131745430 : 2131745398, null));
        }
        C();
        B(true, true);
    }

    public void a1(float f) {
        R0();
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.ui));
        hashSet.add(Integer.valueOf(aje.X5));
        hashSet.add(Integer.valueOf(aje.si));
        hashSet.add(Integer.valueOf(aje.ti));
        hashSet.add(Integer.valueOf(aje.E6));
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.kj));
        hashSet.add(Integer.valueOf(aje.ri));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.T8));
        hashSet.add(Integer.valueOf(aje.R8));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.di));
        hashSet.add(Integer.valueOf(aje.Y6));
        hashSet.add(Integer.valueOf(aje.Z6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.r7));
        hashSet.add(Integer.valueOf(aje.n7));
        hashSet.add(Integer.valueOf(aje.q7));
        hashSet.add(Integer.valueOf(aje.Vd));
        hashSet.add(Integer.valueOf(aje.hd));
    }

    public final void b1(int i, long j, e eVar) {
        new laa(eVar, j, this.f1[1], new wt7(this, j, i, (byte) 2)).show();
    }

    public final float c0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i3 >= spaVarArr.length) {
                break;
            }
            spa spaVar = spaVarArr[i3];
            if (spaVar != null) {
                int i5 = spaVar.y;
                if ((z && i == 8 && A0(i5)) || i5 == i) {
                    i4++;
                    width = spaVarArr[i3].getTranslationX();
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
        qk.s0(eVar, ki6.M0(2131751521, null), nm.X2(ki6.a0(null, null, 2131744248, getStoriesController().v(i, j))), ki6.M0(2131751521, null), true, new gz1((Object) this, j, i, (byte) 6));
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i3 >= spaVarArr.length) {
                return f;
            }
            spa spaVar = spaVarArr[i3];
            if (spaVar != null) {
                int i4 = spaVar.y;
                if ((z && i == 8 && A0(i4)) || i4 == i) {
                    f = (1.0f - Math.abs(spaVarArr[i3].getTranslationX() / getWidth())) + f;
                }
            }
            i3++;
        }
    }

    public final void d1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        wie resourceProvider = eVar.getResourceProvider();
        ch chVar = new ch((Object) this, j, i, (byte) 6);
        Pattern pattern = qk.a;
        qk.O(context, eVar, ki6.M0(2131744235, null), ki6.M0(2131744234, null), ki6.M0(2131744233, null), v, 12, ki6.M0(2131745842, null), resourceProvider, chVar);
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
    @Override // uv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i3, Object... objArr) {
        roa roaVar;
        xa7 xa7Var;
        TL_stories.StoryItem storyItem;
        dsc dscVar;
        int i4;
        ArrayList arrayList;
        pqa pqaVar;
        int i5;
        int size;
        int i6;
        boolean z;
        roa roaVar2;
        int i7;
        int i8;
        roa roaVar3;
        int i9;
        int i10;
        roa roaVar4;
        int i11 = yv7.X;
        of9 of9Var = this.H;
        of9 of9Var2 = this.x;
        jqa jqaVar = this.r;
        of9 of9Var3 = this.w;
        of9 of9Var4 = this.s;
        e eVar = this.k1;
        eqa eqaVar = this.y;
        pqa pqaVar2 = this.n;
        long j = this.c1;
        spa[] spaVarArr = this.b0;
        kqa[] kqaVarArr = this.i1;
        if (i == i11) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != kqaVarArr[intValue3].p) {
                if (this.j1 == null || !kqaVarArr[intValue3].a.isEmpty() || kqaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    of9Var = pqaVar2;
                } else if (intValue3 == 1) {
                    of9Var = of9Var4;
                } else if (intValue3 == 2) {
                    of9Var = of9Var3;
                } else if (intValue3 == 3) {
                    of9Var = jqaVar;
                } else if (intValue3 == 4) {
                    of9Var = of9Var2;
                } else if (intValue3 != 5) {
                    of9Var = intValue3 == 15 ? eqaVar : null;
                }
                if (of9Var != null) {
                    for (int i12 = 0; i12 < spaVarArr.length; i12++) {
                        spa spaVar = spaVarArr[i12];
                        if (spaVar != null && (roaVar2 = spaVar.h) != null && roaVar2.getAdapter() == of9Var) {
                            spaVarArr[i12].h.I0();
                        }
                    }
                    of9Var.f();
                }
                this.U0 = true;
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[2];
            boolean B = fj3.B(j);
            int i13 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                kqaVarArr[intValue3].f[i13] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                of9Var = pqaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                of9Var = of9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                of9Var = of9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                of9Var = jqaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                of9Var = of9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                of9Var = eqaVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                of9Var = null;
            }
            int size2 = kqaVarArr[i7].a.size();
            if (of9Var != null) {
                i8 = of9Var.b();
                if (of9Var instanceof ff9) {
                    ((ff9) of9Var).L();
                }
            } else {
                i8 = 0;
            }
            kqaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r11 = 1;
                int size3 = arrayList2.size() - 1;
                while (size3 >= 0) {
                    xa7 xa7Var2 = (xa7) arrayList2.get(size3);
                    if (kqaVarArr[i7].a(xa7Var2, i13, r11, B)) {
                        sparseBooleanArray.put(xa7Var2.j1(), r11);
                        kqa kqaVar = kqaVarArr[i7];
                        int i14 = kqaVar.m - r11;
                        kqaVar.m = i14;
                        if (i14 < 0) {
                            kqaVar.m = 0;
                        }
                    }
                    size3--;
                    r11 = 1;
                }
                kqaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                kqa kqaVar2 = kqaVarArr[i7];
                if (kqaVar2.l) {
                    kqaVar2.m = 0;
                }
            } else {
                ?? r10 = 0;
                int i15 = 0;
                while (i15 < arrayList2.size()) {
                    xa7 xa7Var3 = (xa7) arrayList2.get(i15);
                    if (kqaVarArr[i7].a(xa7Var3, i13, r10, B)) {
                        sparseBooleanArray.put(xa7Var3.j1(), true);
                        kqa kqaVar3 = kqaVarArr[i7];
                        int i16 = kqaVar3.n - 1;
                        kqaVar3.n = i16;
                        if (i16 < 0) {
                            kqaVar3.n = r10;
                        }
                    }
                    i15++;
                    r10 = 0;
                }
                kqa kqaVar4 = kqaVarArr[i7];
                if (kqaVar4.o && kqaVar4.a.size() > 0) {
                    kqa kqaVar5 = kqaVarArr[i7];
                    kqaVar5.k = ((xa7) kqaVar5.a.get(0)).j1();
                }
                kqaVarArr[i7].i[i13] = ((Boolean) objArr[5]).booleanValue();
                kqa kqaVar6 = kqaVarArr[i7];
                if (kqaVar6.i[i13]) {
                    int size4 = kqaVar6.b[i13].size();
                    if (i13 == 0) {
                        size4 += kqaVarArr[i7].m;
                    }
                    kqaVarArr[i7].f[i13] = size4;
                }
            }
            if (!booleanValue && i13 == 0) {
                kqa kqaVar7 = kqaVarArr[i7];
                if (kqaVar7.i[i13] && this.V0 != 0) {
                    kqaVar7.g = true;
                    eVar.getMediaDataController().R0(this.V0, 50, kqaVarArr[i7].j[1], 0, i7, this.d, 1, eVar.getClassGuid(), kqaVarArr[i7].p, null, null);
                }
            }
            int i17 = i7;
            if (of9Var != null) {
                roa roaVar5 = null;
                for (int i18 = 0; i18 < spaVarArr.length; i18++) {
                    spa spaVar2 = spaVarArr[i18];
                    if (spaVar2 != null && (roaVar4 = spaVar2.h) != null && roaVar4.getAdapter() == of9Var) {
                        roa roaVar6 = spaVarArr[i18].h;
                        roaVar6.I0();
                        roaVar5 = roaVar6;
                    }
                }
                int b = of9Var.b();
                if (of9Var != pqaVar2) {
                    try {
                        of9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (pqaVar2.b() == i8) {
                    nm.a4(roaVar5);
                } else {
                    pqaVar2.f();
                }
                if (!kqaVarArr[i17].a.isEmpty() || kqaVarArr[i17].g) {
                    if (roaVar5 != null && (of9Var == pqaVar2 || b >= i8)) {
                        j(roaVar5, i8, sparseBooleanArray);
                    }
                } else if (roaVar5 != null) {
                    j(roaVar5, i8, sparseBooleanArray);
                }
                if (roaVar5 != null && !kqaVarArr[i17].o) {
                    if (size2 == 0) {
                        for (int i19 = 0; i19 < 2; i19++) {
                            if (spaVarArr[i19].y == 0) {
                                int L = pqaVar2.L(0);
                                w();
                                ((tb6) roaVar5.getLayoutManager()).g1(L, 0);
                            }
                        }
                    } else {
                        for (int i20 = 0; i20 < spaVarArr.length; i20++) {
                            if (!spaVarArr[i20].e() && (roaVar3 = spaVarArr[i20].h) != null) {
                                int i21 = 0;
                                int i22 = 0;
                                for (int i23 = 0; i23 < roaVar3.getChildCount(); i23++) {
                                    View childAt = roaVar3.getChildAt(i23);
                                    if (childAt instanceof xqa) {
                                        xqa xqaVar = (xqa) childAt;
                                        int messageId = xqaVar.getMessageId();
                                        i22 = xqaVar.getTop();
                                        i21 = messageId;
                                    }
                                    if (childAt instanceof hna) {
                                        hna hnaVar = (hna) childAt;
                                        int j1 = hnaVar.getMessage().j1();
                                        i22 = hnaVar.getTop();
                                        i21 = j1;
                                    }
                                    if (childAt instanceof dna) {
                                        dna dnaVar = (dna) childAt;
                                        i21 = dnaVar.getMessage().j1();
                                        i22 = dnaVar.getTop();
                                    }
                                    if (i21 != 0) {
                                        break;
                                    }
                                }
                                if (i21 != 0) {
                                    int i24 = spaVarArr[i20].y;
                                    if (n0(i24)) {
                                        sqa C1 = C1(i24);
                                        if (C1 != null && C1.s != null) {
                                            i9 = 0;
                                            while (i9 < C1.s.i.size()) {
                                                if (i21 == ((xa7) C1.s.i.get(i9)).j1()) {
                                                    break;
                                                } else {
                                                    i9++;
                                                }
                                            }
                                        }
                                        i9 = -1;
                                        i10 = i9;
                                    } else if (i24 >= 0 && i24 < kqaVarArr.length) {
                                        i9 = 0;
                                        while (true) {
                                            if (i9 >= kqaVarArr[i24].a.size()) {
                                                i9 = -1;
                                                break;
                                            } else if (i21 == ((xa7) kqaVarArr[i24].a.get(i9)).j1()) {
                                                break;
                                            } else {
                                                i9++;
                                            }
                                        }
                                        i10 = kqaVarArr[i24].m + i9;
                                    }
                                    if (i9 >= 0) {
                                        w();
                                        ((tb6) roaVar3.getLayoutManager()).g1(i10, (-spaVarArr[i20].h.getPaddingTop()) + i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            kqa kqaVar8 = kqaVarArr[i17];
            if (kqaVar8.o) {
                if (kqaVar8.a.size() == 0) {
                    O0(i17);
                } else {
                    kqaVarArr[i17].o = false;
                }
            }
            this.U0 = true;
            return;
        }
        pqa pqaVar3 = pqaVar2;
        if (i == yv7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            tub O0 = fj3.y(j) ? eVar.getMessagesController().O0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (pe2.T(O0)) {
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
                        while (i27 < kqaVarArr.length) {
                            ArrayList arrayList4 = arrayList3;
                            if (kqaVarArr[i27].b(((Integer) arrayList3.get(i6)).intValue(), i5) != null) {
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
                        if (pqaVar3 != null) {
                            pqaVar3.f();
                        }
                        if (of9Var4 != null) {
                            of9Var4.f();
                        }
                        if (of9Var3 != null) {
                            of9Var3.f();
                        }
                        if (jqaVar != null) {
                            jqaVar.X(false);
                        }
                        if (of9Var2 != null) {
                            of9Var2.f();
                        }
                        if (eqaVar != null) {
                            eqaVar.f();
                        }
                        if (of9Var != null) {
                            of9Var.f();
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
            boolean B2 = fj3.B(j);
            int i28 = 0;
            boolean z2 = false;
            while (i28 < arrayList5.size()) {
                xa7 xa7Var4 = (xa7) arrayList5.get(i28);
                if (xa7.s1(xa7Var4.k) == null || xa7Var4.B5()) {
                    arrayList = arrayList5;
                    pqaVar = pqaVar3;
                } else {
                    int i0 = sy6.i0(xa7Var4.k);
                    pqaVar = pqaVar3;
                    if (i0 == -1) {
                        return;
                    }
                    kqa kqaVar9 = kqaVarArr[i0];
                    arrayList = arrayList5;
                    if (kqaVar9.l) {
                        if (kqaVar9.a(xa7Var4, xa7.E0(xa7Var4.k) == j ? 0 : 1, true, B2)) {
                            this.O0[i0] = 1;
                            z2 = true;
                        }
                    }
                }
                i28++;
                arrayList5 = arrayList;
                pqaVar3 = pqaVar;
            }
            pqa pqaVar4 = pqaVar3;
            boolean z3 = true;
            if (z2) {
                this.U0 = true;
                int i29 = 0;
                while (i29 < spaVarArr.length) {
                    int i30 = spaVarArr[i29].y;
                    of9 of9Var5 = i30 == 0 ? pqaVar4 : i30 == z3 ? of9Var4 : i30 == 2 ? of9Var3 : i30 == 3 ? jqaVar : i30 == 4 ? of9Var2 : i30 == 5 ? of9Var : i30 == 15 ? eqaVar : null;
                    if (of9Var5 != null) {
                        of9Var5.b();
                        pqaVar4.f();
                        of9Var4.f();
                        of9Var3.f();
                        jqaVar.X(false);
                        of9Var2.f();
                        eqaVar.f();
                        of9Var.f();
                    }
                    i29++;
                    z3 = true;
                }
                T1(z3);
                return;
            }
            return;
        }
        if (i == yv7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.V0) {
                int i31 = l.longValue() == j ? 0 : 1;
                for (kqa kqaVar10 : kqaVarArr) {
                    kqaVar10.d(i31, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i32 = yv7.j2;
        int i33 = yv7.h2;
        int i34 = yv7.i2;
        if (i == i32 || i == i34 || i == i33) {
            if (i != i33 && i != i34) {
                if (((xa7) objArr[0]).T == 0) {
                    for (int i35 = 0; i35 < spaVarArr.length; i35++) {
                        int childCount = spaVarArr[i35].h.getChildCount();
                        for (int i36 = 0; i36 < childCount; i36++) {
                            View childAt2 = spaVarArr[i35].h.getChildAt(i36);
                            if (childAt2 instanceof dna) {
                                dna dnaVar2 = (dna) childAt2;
                                if (dnaVar2.getMessage() != null) {
                                    dnaVar2.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i37 = 0; i37 < spaVarArr.length; i37++) {
                spa spaVar3 = spaVarArr[i37];
                if (spaVar3 != null && (roaVar = spaVar3.h) != null) {
                    int childCount2 = roaVar.getChildCount();
                    for (int i38 = 0; i38 < childCount2; i38++) {
                        View childAt3 = spaVarArr[i37].h.getChildAt(i38);
                        if (childAt3 instanceof dna) {
                            dna dnaVar3 = (dna) childAt3;
                            if (dnaVar3.getMessage() != null) {
                                dnaVar3.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == yv7.G5) {
            wdb wdbVar = (wdb) objArr[0];
            hpa hpaVar = this.S;
            if (hpaVar == null || wdbVar != hpaVar.s) {
                hpa hpaVar2 = this.T;
                if (hpaVar2 == null || wdbVar != hpaVar2.s) {
                    Iterator it = this.b2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        tqa tqaVar = (tqa) it.next();
                        if (tqaVar.c.s == wdbVar) {
                            i4 = tqaVar.a;
                            break;
                        }
                    }
                } else {
                    i4 = 9;
                }
            } else {
                i4 = 8;
            }
            spa R = R(i4);
            if (R != null) {
                if (R.b != (wdbVar.g() > 0)) {
                    R.b = wdbVar.g() > 0;
                    I1(R, true);
                }
            }
            if (R != null) {
                nm.t2(R.h);
                if (R.h.getLayoutManager() instanceof tb6) {
                    kf9 kf9Var = R.h;
                    A(R, kf9Var, (tb6) kf9Var.getLayoutManager());
                }
            }
            mpa mpaVar = this.s1;
            if (mpaVar != null) {
                mpaVar.d0();
                return;
            }
            return;
        }
        if (i == yv7.E5) {
            for (spa spaVar4 : spaVarArr) {
                if (spaVar4 != null && spaVar4.h != null && n0(spaVar4.y)) {
                    if (!p0() || spaVar4.h.getAdapter() == null) {
                        for (int i39 = 0; i39 < spaVar4.h.getChildCount(); i39++) {
                            View childAt4 = spaVar4.h.getChildAt(i39);
                            if (childAt4 instanceof xqa) {
                                xqa xqaVar2 = (xqa) childAt4;
                                uo uoVar = xqaVar2.T;
                                if (!xqaVar2.h0 || (xa7Var = xqaVar2.n) == null || (storyItem = xa7Var.l) == null || (dscVar = storyItem.views) == null) {
                                    xqaVar2.R = false;
                                    uoVar.t("", false, true);
                                } else {
                                    int i40 = dscVar.views_count;
                                    xqaVar2.R = i40 > 0;
                                    uoVar.t(nm.p0(i40, 0), true, true);
                                }
                            }
                        }
                    } else {
                        nm.t2(spaVar4.h);
                    }
                }
            }
            return;
        }
        if (i == yv7.l3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.J.E(true);
                T1(true);
                z();
                return;
            }
            return;
        }
        int i41 = yv7.m3;
        gqa gqaVar = this.K;
        if (i == i41) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                gqaVar.F(true);
                T1(true);
                z();
                Z0();
                return;
            }
            return;
        }
        if (i == yv7.r) {
            gqaVar.F(true);
            return;
        }
        if (i == yv7.M3) {
            if (((Long) objArr[0]).longValue() == j) {
                T1(true);
                return;
            }
            return;
        }
        if (i == yv7.d4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                jpa jpaVar = this.Q;
                if (jpaVar != null) {
                    vub vubVar = jpaVar.d;
                    if (vubVar != null && vubVar.participants != null) {
                        for (int i42 = 0; i42 < jpaVar.d.participants.participants.size(); i42++) {
                            jpaVar.d.participants.participants.get(i42).setRank(longValue4, str);
                        }
                    }
                    for (spa spaVar5 : spaVarArr) {
                        if (spaVar5.y == 7) {
                            nm.a4(spaVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == yv7.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            ojc ojcVar = (ojc) objArr[1];
            rjc rjcVar = (rjc) objArr[2];
            for (int i43 = 0; i43 < spaVarArr.length; i43++) {
                if (spaVarArr[i43].h.getAdapter() == eqaVar) {
                    roa roaVar7 = spaVarArr[i43].h;
                    ArrayList arrayList6 = eqaVar.n;
                    for (int i44 = 0; i44 < arrayList6.size(); i44++) {
                        xa7 xa7Var5 = (xa7) arrayList6.get(i44);
                        if (xa7Var5 != null && xa7Var5.I1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = xa7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (ojcVar != null) {
                                    tL_messageMediaPoll.poll = ojcVar;
                                }
                                xa7.s6(tL_messageMediaPoll, rjcVar);
                                eqaVar.g(i44);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zoa zoaVar = this.z0;
        if (zoaVar != null) {
            canvas.save();
            canvas.translate(zoaVar.getX(), zoaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        ra1 ra1Var = this.I0;
        if (ra1Var != null) {
            int i = ra1Var.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(ra1Var.getX(), ra1Var.getY());
                ra1Var.setDrawOverlay(true);
                ra1Var.draw(canvas);
                ra1Var.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof spa) && this.V1 < this.T1) {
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
        spa[] spaVarArr = this.b0;
        float top = spaVarArr[0].getTop();
        noa noaVar = this.P;
        if (noaVar != null && ((i = spaVarArr[0].y) == 8 || A0(i))) {
            top -= noaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + nm.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final int e0(int i) {
        wie wieVar = this.u1;
        return wieVar != null ? wieVar.h(i) : aje.v0(null, i, false);
    }

    public final void e1(int i, boolean z) {
        spa[] spaVarArr = this.b0;
        if (spaVarArr[0].y == i) {
            return;
        }
        spa spaVar = spaVarArr[1];
        spaVar.y = i;
        spaVar.setVisibility(0);
        k0();
        E1(true);
        this.a1 = z;
        Z0();
        m(!w0(i));
        M1(true);
    }

    public final void f(View view) {
        spa[] spaVarArr = this.b0;
        addView(view, Math.max(indexOfChild(spaVarArr[0]), indexOfChild(spaVarArr[1])) + 1, nqh.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final void f1(String str) {
        boolean I3 = nm.I3(str);
        e eVar = this.k1;
        if (I3) {
            qk.n0(eVar, str, true, true);
        } else {
            e21.u(eVar.getParentActivity(), str);
        }
    }

    public final SpannableStringBuilder g() {
        if (this.N1 == null) {
            this.N1 = new SpannableStringBuilder();
            boolean p0 = p0();
            SpannableStringBuilder spannableStringBuilder = this.N1;
            if (p0) {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131746266, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new so2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) ki6.M0(2131744262, null));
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

    public SparseArray<xa7> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        spa spaVar;
        spa spaVar2;
        wdb wdbVar;
        wdb wdbVar2;
        float f = 1.0f;
        spa[] spaVarArr = this.b0;
        if (spaVarArr != null && (spaVar = spaVarArr[0]) != null && (spaVar2 = spaVarArr[1]) != null && spaVar.r != null && spaVar2.r != null) {
            int i = spaVar.y;
            int i3 = spaVar2.y;
            boolean z = A0(i) || i == 8;
            boolean z2 = A0(i3) || i3 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - spaVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - spaVarArr[1].r.getVisibilityFactor();
                sqa C1 = C1(spaVarArr[0].y);
                if (i == 8 || (C1 != null && (wdbVar2 = C1.s) != null && wdbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                sqa C12 = C1(i3);
                if (i3 != 8 && (C12 == null || (wdbVar = C12.s) == null || wdbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return nm.V1(visibilityFactor, f, Math.abs(spaVarArr[0].getTranslationX() / spaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[1];
        if (spaVar != null && spaVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return spaVarArr[1].y;
            }
            if (Math.abs(spaVarArr[1].getTranslationX()) < spaVarArr[1].getMeasuredWidth() / 2.0f) {
                return spaVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public kf9 getCurrentListView() {
        gpa gpaVar;
        spa spaVar = this.b0[0];
        int i = spaVar.y;
        return i == 13 ? this.N.getCurrentListView() : i == 14 ? this.O.getCurrentListView() : (i != 12 || (gpaVar = this.M) == null) ? spaVar.h : gpaVar.a.E0;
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

    public r7 getSearchItem() {
        return this.e0;
    }

    public sa9 getSearchOptionsItem() {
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
        noa noaVar = this.P;
        if (noaVar != null && currentTabId == 8) {
            int currentAlbumId = noaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return A1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public uac getStoriesArea() {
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
            spa[] spaVarArr = this.b0;
            if (i >= spaVarArr.length) {
                return f;
            }
            spa spaVar = spaVarArr[i];
            if (spaVar != null) {
                f = ((1.0f - Math.abs(spaVar.getTranslationX() / getWidth())) * spaVar.y) + f;
            }
            i++;
        }
    }

    public ArrayList<eke> getThemeDescriptions() {
        ArrayList<eke> arrayList = new ArrayList<>();
        arrayList.add(new eke(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.t6));
        int i = aje.t8;
        arrayList.add(new eke(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        r7 r7Var = this.l0;
        if (r7Var != null) {
            arrayList.add(new eke(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        }
        r7 r7Var2 = this.k0;
        if (r7Var2 != null) {
            arrayList.add(new eke(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = aje.s8;
        ImageView imageView = this.t0;
        arrayList.add(new eke(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (dke) null, i3));
        arrayList.add(new eke(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (dke) null, aje.pi));
        zoa zoaVar = this.z0;
        arrayList.add(new eke(zoaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.oi));
        arrayList.add(new eke(zoaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.ni));
        arrayList.add(new eke(zoaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.qi));
        ra1 ra1Var = this.I0;
        if (ra1Var != null) {
            arrayList.add(new eke(ra1Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (dke) null, aje.p7));
            arrayList.add(new eke(ra1Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (dke) null, aje.o7));
            arrayList.add(new eke(ra1Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (dke) null, aje.s7));
            arrayList.add(new eke(ra1Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (dke) null, aje.u7));
        }
        final int i4 = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i4 >= spaVarArr.length) {
                return arrayList;
            }
            dke dkeVar = new dke() { // from class: coa
                @Override // dke
                public final void b() {
                    spa[] spaVarArr2 = uqa.this.b0;
                    int i5 = i4;
                    roa roaVar = spaVarArr2[i5].h;
                    if (roaVar != null) {
                        int childCount = roaVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = spaVarArr2[i5].h.getChildAt(i6);
                            if (childAt instanceof yqa) {
                                yqa yqaVar = (yqa) childAt;
                                for (int i7 = 0; i7 < 6; i7++) {
                                    yqaVar.a[i7].e.invalidate();
                                }
                            } else if (childAt instanceof t39) {
                                ((t39) childAt).x(0);
                            } else if (childAt instanceof y5f) {
                                ((y5f) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // dke
                public final void a(float f) {
                }
            };
            arrayList.add(new eke(spaVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
            arrayList.add(new eke(spaVarArr[i4].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.c6));
            arrayList.add(new eke(spaVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
            int i5 = aje.b6;
            arrayList.add(new eke(spaVarArr[i4].h, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dke) null, i5));
            arrayList.add(new eke(spaVarArr[i4].h, 0, new Class[]{y5f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, dkeVar, aje.h6));
            arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.I7));
            arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.J7));
            arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.K7));
            arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.L7));
            arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.M7));
            arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.N7));
            arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.O7));
            int i6 = aje.c7;
            arrayList.add(new eke(spaVarArr[i4].h, TLObject.FLAG_13, new Class[]{hna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i6));
            int i7 = aje.e7;
            arrayList.add(new eke(spaVarArr[i4].h, TLObject.FLAG_14, new Class[]{hna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i7));
            arrayList.add(new eke(spaVarArr[i4].h, 8, new Class[]{hna.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (dke) null, aje.ij));
            arrayList.add(new eke(spaVarArr[i4].h, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dke) null, i5));
            arrayList.add(new eke(spaVarArr[i4].h, TLObject.FLAG_13, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i6));
            arrayList.add(new eke(spaVarArr[i4].h, TLObject.FLAG_14, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i7));
            arrayList.add(new eke(spaVarArr[i4].h, TLObject.FLAG_13, new Class[]{kna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i6));
            arrayList.add(new eke(spaVarArr[i4].h, TLObject.FLAG_14, new Class[]{kna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i7));
            arrayList.add(new eke(spaVarArr[i4].h, TLObject.FLAG_13, new Class[]{yqa.class}, (Paint) null, (Drawable[]) null, dkeVar, i6));
            arrayList.add(new eke(spaVarArr[i4].h, TLObject.FLAG_14, new Class[]{yqa.class}, (Paint) null, (Drawable[]) null, dkeVar, i7));
            arrayList.add(new eke(spaVarArr[i4].h, 0, new Class[]{qy2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (dke) null, aje.ui));
            arrayList.add(new eke(spaVarArr[i4].h, TLObject.FLAG_13, new Class[]{qy2.class}, (Paint) null, (Drawable[]) null, dkeVar, i6));
            arrayList.add(new eke(spaVarArr[i4].h, TLObject.FLAG_14, new Class[]{qy2.class}, (Paint) null, (Drawable[]) null, dkeVar, i7));
            arrayList.add(new eke(spaVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (dke) null, aje.V6));
            arrayList.add(new eke(spaVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A6));
            arrayList.add(new eke(spaVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.s6));
            i4++;
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(vpa vpaVar, e eVar, long j, int i) {
        byte b = 0;
        String p = j > 0 ? n6f.p(gj7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j))) : pe2.K(gj7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        ss6.x(sb, gj7.w1(eVar.getCurrentAccount()).S2, "/", p, "/a/");
        sb.append(i);
        vpaVar.N0(R.drawable.media_share, new xna(this, sb.toString(), eVar, b), ki6.M0(2131744241, null), false, true);
    }

    public final boolean h0() {
        SparseArray[] sparseArrayArr;
        xa7 xa7Var;
        TLRPC.Message message;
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

    public final void h1(ArrayList arrayList, boolean z) {
        hpa hpaVar = this.S;
        if (hpaVar == null || hpaVar.s == null) {
            return;
        }
        e eVar = this.k1;
        if (z && arrayList.size() > eVar.getMessagesController().r4.F2.f()) {
            h50.w(ki6.G(eVar.getMessagesController().r4.F2.f(), "StoriesPinLimit", new Object[0]), u41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        wdb wdbVar = hpaVar.s;
        int i = wdbVar.c;
        ArrayList arrayList2 = wdbVar.g;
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
        boolean z3 = arrayList3.size() > gj7.w1(i).r4.F2.f();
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
                wdbVar.d(true);
                bbe bbeVar = new bbe();
                bbeVar.id.addAll(arrayList2);
                bbeVar.peer = gj7.w1(i).n1(wdbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(bbeVar, new ag1((byte) 13));
            }
            z2 = z3;
        }
        if (z2) {
            h50.w(ki6.G(eVar.getMessagesController().r4.F2.f(), "StoriesPinLimit", new Object[0]), u41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            u41.b0(eVar).I(R.raw.ic_pin, nm.X2(ki6.G(arrayList.size(), "StoriesPinned", new Object[0])), ki6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            h50.w(ki6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), u41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final void i(vpa vpaVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = vpaVar.N0(R.drawable.msg_zoomin, new Runnable(this) { // from class: wna
            public final /* synthetic */ uqa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                View[] viewArr2 = viewArr;
                uqa uqaVar = this.b;
                switch (b2) {
                    case 0:
                        uqaVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        uqaVar.W1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, ki6.M0(2131748289, null), false, false);
        final byte b2 = 1;
        viewArr[1] = vpaVar.N0(R.drawable.msg_zoomout, new Runnable(this) { // from class: wna
            public final /* synthetic */ uqa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                View[] viewArr2 = viewArr;
                uqa uqaVar = this.b;
                switch (b22) {
                    case 0:
                        uqaVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        uqaVar.W1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, ki6.M0(2131748288, null), false, false);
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
        spa spaVar;
        koa koaVar;
        int closestTab = getClosestTab();
        zoa zoaVar = this.z0;
        int i = -1;
        int i3 = zoaVar.S.get(zoaVar.n + (z ? 1 : -1), -1);
        noa noaVar = this.P;
        if (noaVar != null) {
            if (A0(closestTab) || closestTab == 8) {
                sff sffVar = noaVar.b;
                i = sffVar.f0.get(sffVar.J + (z ? 1 : -1), -1);
            } else if (A0(i3) || i3 == 8) {
                i = noaVar.getCurrentAlbumId();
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
                spa[] spaVarArr = this.b0;
                spa spaVar2 = spaVarArr[0];
                if (spaVar2 != null && spaVar2.y == 13 && (koaVar = this.N) != null) {
                    qs0 qs0Var = koaVar.n;
                    if (!z) {
                    }
                }
                spa spaVar3 = spaVarArr[0];
                loa loaVar = this.O;
                if (spaVar3 != null && spaVar3.y == 14 && loaVar != null) {
                    qs0 qs0Var2 = loaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (spaVar = spaVarArr[0]) == null || spaVar.y != 13) && ((loaVar == null || !loaVar.h()) && (noaVar == null || !noaVar.f))) {
                    M1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    k0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    zoaVar.setEnabled(false);
                    spa spaVar4 = spaVarArr[1];
                    spaVar4.y = i3;
                    spaVar4.setVisibility(0);
                    this.a1 = z;
                    E1(true);
                    if (z) {
                        spaVarArr[1].setTranslationX(spaVarArr[0].getMeasuredWidth());
                    } else {
                        spaVarArr[1].setTranslationX(-spaVarArr[0].getMeasuredWidth());
                    }
                    a1(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void j(roa roaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = roaVar.getChildCount();
        View view = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = roaVar.getChildAt(i3);
            if (childAt instanceof kp4) {
                view = childAt;
            }
        }
        if (view != null) {
            roaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new dpa(this, roaVar, sparseBooleanArray, (kp4) view, i));
    }

    public final boolean j0() {
        ArrayList arrayList;
        loa loaVar = this.O;
        if (loaVar != null && loaVar.h()) {
            return loaVar.g();
        }
        noa noaVar = this.P;
        if (noaVar == null || !noaVar.f) {
            return false;
        }
        if (noaVar.a()) {
            return true;
        }
        sqa reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.y1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    @Override // ti3
    public final void k(xi3 xi3Var) {
        e eVar = this.k1;
        if (eVar == null || !eVar.getMessagesController().S1().J(xi3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        qkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = xi3Var.getDialogId();
        leb a = leb.a((kf9) xi3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) ? nm.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public final void k0() {
        nm.r(this.D0);
        om1 om1Var = this.B0;
        if (om1Var.getTag() == null) {
            return;
        }
        om1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(om1Var, (Property<om1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(om1Var, (Property<om1, Float>) View.TRANSLATION_Y, (-nm.M(48.0f)) + this.F0));
        this.C0.setInterpolator(h63.g);
        this.C0.addListener(new apa(this, (byte) 0));
        this.C0.start();
    }

    public final void k1(of9 of9Var) {
        if (of9Var instanceof pqa) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (of9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        eqa eqaVar = this.y;
        if (of9Var == eqaVar) {
            eqaVar.r = null;
        }
    }

    @Override // ti3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return false;
    }

    public final void m(boolean z) {
        sa9 sa9Var = this.j0;
        if (sa9Var == null || this.M1 == z) {
            return;
        }
        this.M1 = z;
        if (z || sa9Var.getAnimatedDrawable().e0 >= 20) {
            sa9Var.getAnimatedDrawable().L(this.M1 ? 50 : 100);
        } else {
            sa9Var.getAnimatedDrawable().L(0);
        }
        sa9Var.getAnimatedDrawable().start();
    }

    public boolean m0() {
        return !(this instanceof fl5);
    }

    public final void m1(int i) {
        zoa zoaVar;
        if (this.C1 || (zoaVar = this.z0) == null) {
            return;
        }
        this.R0 = true;
        zoaVar.h(null, i, zoaVar.T.get(i));
    }

    public final void n() {
        int i = this.S1;
        int i3 = this.e2;
        r1((nm.M(6.666f) + i) - m2, this.G0);
        int i4 = i + i3;
        r1(i4, this.z0);
        r1(i4, this.s0);
        r1(nm.M(52.0f) + i + i3, this.B0);
        r1(nm.M(4.0f) + i + i3, this.A0);
        r1(nm.M(48.0f) + i + i3, this.P);
        if (this.a2 != i3) {
            this.a2 = i3;
            Runnable runnable = this.Z1;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void n1(float f, int i) {
        zoa zoaVar = this.z0;
        if (zoaVar != null) {
            zoaVar.j(f, A0(i) ? 8 : i);
        }
        noa noaVar = this.P;
        if (noaVar != null) {
            sff sffVar = noaVar.b;
            if (A0(i)) {
                sffVar.h(f, z1(i));
            } else if (i == 8) {
                sffVar.h(f, 0);
            }
        }
    }

    public boolean o0() {
        return false;
    }

    public final void o1(ArrayList arrayList, vub vubVar) {
        int i = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i >= spaVarArr.length) {
                if (this.d == 0) {
                    jpa jpaVar = this.Q;
                    jpaVar.d = vubVar;
                    jpaVar.e = arrayList;
                }
                T1(true);
                for (int i3 = 0; i3 < spaVarArr.length; i3++) {
                    spa spaVar = spaVarArr[i3];
                    if (spaVar.y == 7 && spaVar.h.getAdapter() != null) {
                        nm.t2(spaVarArr[i3].h);
                    }
                }
                return;
            }
            spa spaVar2 = spaVarArr[i];
            if (spaVar2.y == 7 && spaVar2.h.getAdapter() != null && spaVarArr[i].h.getAdapter().b() != 0 && this.k1.getMessagesController().S1().j.size() > 0) {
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
            spa[] spaVarArr = this.b0;
            if (i >= spaVarArr.length) {
                return;
            }
            roa roaVar = spaVarArr[i].h;
            if (roaVar != null) {
                roaVar.getViewTreeObserver().addOnPreDrawListener(new epa(this, i, b));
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
        uqa uqaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        mpa mpaVar = this.s1;
        int i6 = 0;
        int height = mpaVar.f() != null ? mpaVar.f().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i3);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt == null || childAt.getVisibility() == 8) {
                uqaVar = this;
                i4 = i;
            } else if (childAt instanceof spa) {
                uqaVar = this;
                i4 = i;
                uqaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                roa roaVar = ((spa) childAt).h;
                roaVar.setPadding(roaVar.getPaddingLeft(), roaVar.i3, roaVar.getPaddingRight(), roaVar.j3);
            } else {
                uqaVar = this;
                i4 = i;
                i5 = i3;
                uqaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                i6++;
                this = uqaVar;
                i = i4;
                i3 = i5;
            }
            i5 = i3;
            i6++;
            this = uqaVar;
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
                    ym5 ym5Var = this.t1;
                    if (ym5Var != null) {
                        ym5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.m1 && !this.n1) {
                    if (motionEvent.getY() >= nm.M(90.0f) + this.S1) {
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
                    spa[] spaVarArr = this.b0;
                    if (z && (!this.a1 ? x < 0 : x > 0)) {
                        if (!i1(motionEvent, x < 0)) {
                            this.n1 = true;
                            this.m1 = false;
                            spaVarArr[0].setTranslationX(0.0f);
                            spaVarArr[1].setTranslationX(this.a1 ? spaVarArr[0].getMeasuredWidth() : -spaVarArr[0].getMeasuredWidth());
                            n1(0.0f, spaVarArr[1].y);
                            a1(getTabProgress());
                        }
                    }
                    if (this.n1 && !this.m1) {
                        if (Math.abs(x) >= nm.d1(true, 0.3f) && Math.abs(x) > abs) {
                            i1(motionEvent, x < 0);
                        }
                    } else if (this.m1) {
                        spaVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            spaVarArr[1].setTranslationX(spaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            spaVarArr[1].setTranslationX(x - spaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / spaVarArr[0].getMeasuredWidth();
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
                        n1(abs2, spaVarArr[1].y);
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
            qzc b2 = gj7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j));
            return b2 != null && b2.bot && b2.bot_can_edit;
        }
        if (z0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().S1().g(j);
    }

    public final boolean p0() {
        qzc b2;
        long j = this.c1;
        return j > 0 && (b2 = gj7.w1(this.k1.getCurrentAccount()).b2(Long.valueOf(j))) != null && b2.bot;
    }

    public final void p1(int i, int i3, int i4, int i5) {
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        n();
        byte b = 0;
        loa loaVar = this.O;
        if (loaVar != null) {
            if (loaVar.Q != i3 || loaVar.R != i4) {
                loaVar.Q = i3;
                loaVar.R = i4;
                loaVar.setClipChildren(i3 == 0 && i4 == 0);
                loaVar.h.setClipChildren(i3 == 0 && i4 == 0);
                loaVar.q();
            }
            K1();
        }
        for (spa spaVar : this.b0) {
            if (spaVar != null) {
                spaVar.setClipChildren(false);
                N1(spaVar);
                setPageOverscan(spaVar.h);
                int paddingTop = spaVar.h.getPaddingTop();
                roa roaVar = spaVar.h;
                int paddingLeft = roaVar.getPaddingLeft();
                roa roaVar2 = spaVar.h;
                int V = V(spaVar.y);
                roaVar2.k3 = V;
                int paddingRight = spaVar.h.getPaddingRight();
                roa roaVar3 = spaVar.h;
                int U = U(z0());
                roaVar3.l3 = U;
                roaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - spaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    nm.K(spaVar.h, new qna(spaVar, paddingTop2, b));
                }
                spaVar.r.setPadding(0, i, 0, i5);
                gpa gpaVar = this.M;
                if (gpaVar != null && gpaVar.getParent() == spaVar) {
                    r1(nm.M(56.0f) + i, gpaVar);
                }
                koa koaVar = this.N;
                if (koaVar != null && koaVar.getParent() == spaVar) {
                    r1(i, koaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public boolean q() {
        return !(this instanceof fl5);
    }

    public final boolean q0() {
        e eVar;
        if (this.W0 == null || (eVar = this.k1) == null) {
            return false;
        }
        return pe2.V(eVar.getMessagesController().O0(Long.valueOf(this.W0.id)));
    }

    public final void q1(int i, boolean z) {
        this.r0.a(i, z);
        mta mtaVar = this.f;
        if (mtaVar != null) {
            mtaVar.Z(i, z);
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
        spa spaVar;
        spa[] spaVarArr = this.b0;
        if (spaVarArr != null && (spaVar = spaVarArr[0]) != null) {
            boolean n0 = n0(spaVar.y);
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
            mta mtaVar = this.f;
            if (mtaVar != null) {
                if (z) {
                    S1();
                    mtaVar.h0();
                } else {
                    mtaVar.M();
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
            this.E1.addListener(new bpa(this, z, b));
            this.E1.start();
            if (z) {
                S1();
            }
        }
    }

    public void setChatInfo(vub vubVar) {
        vub vubVar2 = this.W0;
        boolean z = vubVar2 != null && vubVar2.stories_pinned_available;
        this.W0 = vubVar;
        if (vubVar != null) {
            long j = vubVar.migrated_from_chat_id;
            if (j != 0 && this.V0 == 0) {
                this.V0 = -j;
                int i = 0;
                while (true) {
                    kqa[] kqaVarArr = this.i1;
                    if (i >= kqaVarArr.length) {
                        break;
                    }
                    if (kqaVarArr[i].b[1].size() == 0) {
                        kqa kqaVar = kqaVarArr[i];
                        kqaVar.j[1] = this.W0.migrated_from_max_id;
                        kqaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        vub vubVar3 = this.W0;
        if (vubVar3 == null || z == vubVar3.stories_pinned_available) {
            return;
        }
        zoa zoaVar = this.z0;
        if (zoaVar != null) {
            zoaVar.setInitialTabId(o0() ? 9 : 8);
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

    public void setForwardRestrictedHint(ym5 ym5Var) {
        this.t1 = ym5Var;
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
                zoa zoaVar = this.z0;
                int currentTabId = zoaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && q0() && currentTabId != zoaVar.getFirstTabId()) {
                    int firstTabId = zoaVar.getFirstTabId();
                    zoaVar.setInitialTabId(firstTabId);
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
            spa[] spaVarArr = this.b0;
            if (i6 >= spaVarArr.length) {
                break;
            }
            spaVarArr[i6].setTranslationY(this.B1);
            i6++;
        }
        cn3 cn3Var = this.G0;
        if (cn3Var == null) {
            ra1 ra1Var = this.I0;
            if (ra1Var != null) {
                ra1Var.setTranslationY(nm.M(48.0f) + i3);
            }
        } else if (cn3Var != null) {
            cn3Var.setTranslationY(this.B1);
        }
        this.F0 = i3;
        om1 om1Var = this.B0;
        om1Var.setTranslationY((om1Var.getTag() == null ? -nm.M(48.0f) : 0) + this.F0);
    }

    public void setPagesGlassEngine(c65 c65Var) {
        this.W1 = c65Var;
        loa loaVar = this.O;
        if (loaVar != null) {
            loaVar.setGlassEngine(c65Var);
        }
        for (spa spaVar : this.b0) {
            if (spaVar != null) {
                spaVar.h.setCaptureSectionsDecoratorAllowed(true);
                c65Var.b(spaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            spa[] spaVarArr = this.b0;
            if (spaVarArr != null) {
                for (spa spaVar : spaVarArr) {
                    if (spaVar != null) {
                        roa roaVar = spaVar.h;
                        int paddingLeft = roaVar.getPaddingLeft();
                        roa roaVar2 = spaVar.h;
                        int i3 = roaVar2.i3;
                        int paddingRight = roaVar2.getPaddingRight();
                        roa roaVar3 = spaVar.h;
                        int U = U(z0());
                        roaVar3.l3 = U;
                        roaVar.setPadding(paddingLeft, i3, paddingRight, U);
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
            spa[] spaVarArr = this.b0;
            if (i >= spaVarArr.length) {
                return;
            }
            I1(spaVarArr[i], true);
            i++;
        }
    }

    public void setUserInfo(rzc rzcVar) {
        rzc rzcVar2 = this.X0;
        boolean z = rzcVar2 != null && rzcVar2.stories_pinned_available;
        this.X0 = rzcVar;
        T1(true);
        if (rzcVar == null || z == rzcVar.stories_pinned_available) {
            return;
        }
        m1(8);
    }

    public void setVisibleHeight(int i) {
        int M;
        this.D1 = i;
        int i3 = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i3 >= spaVarArr.length) {
                break;
            }
            o42 o42Var = spaVarArr[i3].r;
            int measuredHeight = getMeasuredHeight();
            spa spaVar = spaVarArr[i3];
            o42 o42Var2 = spaVar.r;
            int i4 = spaVar.y;
            boolean z = i4 == 8 || A0(i4);
            int M2 = nm.M(12.0f) + nm.M(48.0f) + this.S1 + (z ? nm.M(42.0f) : 0);
            if (o42Var2.a.getMeasuredHeight() > 0) {
                M = o42Var2.a.getMeasuredHeight();
            } else {
                M = nm.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, nm.M(30.0f) + (((M2 << 1) + M) - (o42Var2.getPaddingTop() - o42Var2.getPaddingBottom()))))) / 2.0f;
            o42Var.setTranslationY(f);
            spaVarArr[i3].n.setTranslationY(-f);
            i3++;
        }
        koa koaVar = this.N;
        if (koaVar != null) {
            koaVar.setVisibleHeight(i);
        }
        loa loaVar = this.O;
        if (loaVar != null) {
            loaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        spa spaVar;
        spa[] spaVarArr = this.b0;
        if (spaVarArr != null && (spaVar = spaVarArr[0]) != null && (!this.d1 || !n0(spaVar.y))) {
            boolean n0 = n0(spaVarArr[0].y);
            int i = this.f1[n0 ? 1 : 0];
            if (i != T(n0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        spa[] spaVarArr = this.b0;
        if (spaVarArr == null) {
            return false;
        }
        for (spa spaVar : spaVarArr) {
            if (spaVar != null && spaVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final boolean u0() {
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[0];
        return (spaVar == null || spaVar.h.getFastScroll() == null || !spaVarArr[0].h.getFastScroll().n) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u1(int i, boolean z) {
        int i3;
        spa R;
        wpa wpaVar;
        if (z && getY() != 0.0f && this.c) {
            return;
        }
        if (z && n0(i) && Y(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.c1);
        bundle.putLong("topic_id", this.d);
        kqa[] kqaVarArr = this.i1;
        if (z && (R = R(0)) != null) {
            ArrayList arrayList = kqaVarArr[0].e;
            int K0 = R.s.K0();
            if (K0 >= 0) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        wpaVar = null;
                        break;
                    } else {
                        if (K0 <= ((wpa) arrayList.get(i4)).b) {
                            wpaVar = (wpa) arrayList.get(i4);
                            break;
                        }
                        i4++;
                    }
                }
                if (wpaVar == null) {
                    wpaVar = (wpa) h50.g(1, arrayList);
                }
                if (wpaVar != null) {
                    i3 = wpaVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    da1 da1Var = new da1(kqaVarArr[0].q, i3, bundle);
                    da1Var.Q = new ph8((Object) this, (byte) 17);
                    this.k1.presentFragment(da1Var);
                }
            }
        }
        i3 = 0;
        if (i != 9) {
        }
        da1 da1Var2 = new da1(kqaVarArr[0].q, i3, bundle);
        da1Var2.Q = new ph8((Object) this, (byte) 17);
        this.k1.presentFragment(da1Var2);
    }

    @Override // tie
    public final void updateColors() {
        try {
            this.v1.a(e0(aje.X5));
            ff0 ff0Var = this.u0;
            if (ff0Var != null) {
                ff0Var.a(e0(aje.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(aje.s8));
            }
            G1();
            invalidate();
            for (spa spaVar : this.b0) {
                if (spaVar != null && spaVar.P) {
                    spaVar.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final boolean v0() {
        loa loaVar = this.O;
        if (loaVar != null && loaVar.h()) {
            return true;
        }
        noa noaVar = this.P;
        return noaVar != null && noaVar.f;
    }

    public final void v1(int i) {
        int z1 = z1(getClosestTab());
        noa noaVar = this.P;
        if (z1 != i) {
            if (noaVar != null) {
                noaVar.b.f(i, noaVar.d.i(i));
                return;
            }
            return;
        }
        noaVar.setReorderingAlbums(true);
        tqa A1 = A1(i);
        hpa hpaVar = A1.c;
        spa R = R(A1.a);
        if (R == null) {
            return;
        }
        roa roaVar = R.h;
        for (int i3 = 0; i3 < roaVar.getChildCount(); i3++) {
            View childAt = roaVar.getChildAt(i3);
            if (childAt instanceof xqa) {
                ((xqa) childAt).l(true, true);
            }
        }
        if (hpaVar != null) {
            if (!hpaVar.y) {
                hpaVar.y = true;
            }
            this.y1 = hpaVar.P();
        }
        M1(true);
    }

    public final void w() {
        td5 td5Var;
        View[] viewPages;
        koa koaVar = this.N;
        if (koaVar != null && (viewPages = koaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof bt0) {
                    ((bt0) view).h.c();
                }
            }
        }
        spa[] spaVarArr = this.b0;
        if (spaVarArr != null) {
            for (spa spaVar : spaVarArr) {
                if (spaVar != null && (td5Var = spaVar.O) != null) {
                    td5Var.c();
                }
            }
        }
    }

    public final boolean w0(int i) {
        return i == 7 ? this.s1.f0() : (x0() || i == 0 || n0(i) || i == 2 || i == 5 || i == 6 || i == 11 || i == 10 || i == 13 || i == 14 || i == 15) ? false : true;
    }

    public final void w1() {
        int i = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i >= spaVarArr.length) {
                return;
            }
            int childCount = spaVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = spaVarArr[i].h.getChildAt(i3);
                if (childAt instanceof qy2) {
                    ImageReceiver photoImage = ((qy2) childAt).getPhotoImage();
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
        koa koaVar;
        gpa gpaVar;
        loa loaVar;
        spa[] spaVarArr = this.b0;
        int length = spaVarArr.length;
        for (int i = 0; i < length; i++) {
            spa spaVar = spaVarArr[i];
            if (spaVar != null && spaVar.getVisibility() == 0) {
                if (spaVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (wff.c(spaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        spaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (spaVar.y == 14 && (loaVar = this.O) != null && loaVar.getParent() == spaVar) {
                    for (View view : loaVar.h.getViewPages()) {
                        if ((view instanceof q29) && view.getVisibility() == 0) {
                            xa xaVar = ((q29) view).f;
                            vm0.a(xaVar, canvas, rectF, xaVar, viewGroup);
                        }
                    }
                } else {
                    kf9 currentListView = (spaVar.y == 12 && (gpaVar = this.M) != null && gpaVar.getParent() == spaVar) ? gpaVar.a.E0 : (spaVar.y == 13 && (koaVar = this.N) != null && koaVar.getParent() == spaVar) ? koaVar.getCurrentListView() : spaVar.h;
                    if (currentListView != null && currentListView.getVisibility() == 0) {
                        vm0.a(currentListView, canvas, rectF, currentListView, viewGroup);
                    }
                }
            }
        }
    }

    public boolean x0() {
        return (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) ? false : true;
    }

    public final void x1(boolean z) {
        tqa A1 = A1(z1(getClosestTab()));
        hpa hpaVar = A1.c;
        if (hpaVar != null && hpaVar.s != null) {
            ArrayList P = hpaVar.P();
            ArrayList arrayList = this.y1;
            boolean z2 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.y1 == null || z2) {
                    hpaVar.s.C(P, true);
                }
            } else if (z2) {
                hpaVar.s.C(this.y1, false);
                hpaVar.f();
            }
        }
        this.y1 = null;
        noa noaVar = this.P;
        if (z) {
            noaVar.setReorderingAlbums(false);
        } else {
            noaVar.d(false, false);
        }
        spa R = R(A1.a);
        if (R != null) {
            roa roaVar = R.h;
            for (int i = 0; i < roaVar.getChildCount(); i++) {
                View childAt = roaVar.getChildAt(i);
                if (childAt instanceof xqa) {
                    ((xqa) childAt).l(false, true);
                }
            }
        }
        if (hpaVar == null || !hpaVar.y) {
            return;
        }
        hpaVar.y = false;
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
        uqa uqaVar;
        ArrayList arrayList;
        byte b;
        int i;
        Bitmap bitmap;
        spa R = R(0);
        if (R != null && R.getMeasuredHeight() > 0 && R.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(R.getMeasuredWidth(), R.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                tg4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.x1 = true;
                R.h.draw(new Canvas(bitmap2));
                View view = new View(R.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                R.addView(view);
                uqaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new c22(uqaVar, view, R, bitmap2, (byte) 5)).start();
                R.h.setAlpha(0.0f);
                R.h.animate().alpha(1.0f).setUpdateListener(new k6a(R, (byte) 12)).setDuration(200L).start();
                nqa nqaVar = uqaVar.j1;
                int[] iArr = nqaVar.c;
                arrayList = nqaVar.n[0].a;
                kqa[] kqaVarArr = uqaVar.i1;
                kqa kqaVar = kqaVarArr[0];
                int[] iArr2 = kqaVar.f;
                iArr2[1] = 0;
                b = kqaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                kqaVar.h = false;
                long j = uqaVar.c1;
                uqaVar.C0(0, !fj3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                uqaVar.N0(false);
                uqaVar.s1.d0();
                boolean B = fj3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    xa7 xa7Var = (xa7) arrayList.get(i);
                    kqa kqaVar2 = kqaVarArr[0];
                    byte b2 = kqaVar2.q;
                    if (b2 == 0) {
                        kqaVar2.a(xa7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (xa7.e4(xa7Var.k)) {
                            kqaVarArr[0].a(xa7Var, 0, false, B);
                        }
                    } else if (!xa7.e4(xa7Var.k)) {
                        kqaVarArr[0].a(xa7Var, 0, false, B);
                    }
                }
            }
        }
        uqaVar = this;
        nqa nqaVar2 = uqaVar.j1;
        int[] iArr3 = nqaVar2.c;
        arrayList = nqaVar2.n[0].a;
        kqa[] kqaVarArr2 = uqaVar.i1;
        kqa kqaVar3 = kqaVarArr2[0];
        int[] iArr22 = kqaVar3.f;
        iArr22[1] = 0;
        b = kqaVar3.q;
        if (b != 0) {
        }
        kqaVar3.h = false;
        long j3 = uqaVar.c1;
        uqaVar.C0(0, !fj3.B(j3) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        uqaVar.N0(false);
        uqaVar.s1.d0();
        boolean B2 = fj3.B(j3);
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
                spa[] spaVarArr = this.b0;
                float x = spaVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                this.b1 = Math.abs(x) < ((float) spaVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new k6a(this, (byte) 11));
                boolean z = this.b1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(spaVarArr[0], (Property<spa, Float>) property, 0.0f), ObjectAnimator.ofFloat(spaVarArr[1], (Property<spa, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(spaVarArr[0], (Property<spa, Float>) property, 0.0f), ObjectAnimator.ofFloat(spaVarArr[1], (Property<spa, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = spaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(spaVarArr[0], (Property<spa, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(spaVarArr[1], (Property<spa, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(spaVarArr[0], (Property<spa, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(spaVarArr[1], (Property<spa, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.Y0.setInterpolator(j2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (nm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.Y0.setDuration(Math.max(yv7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.Y0.addListener(new apa(this, b));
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
        zoa zoaVar = this.z0;
        if (zoaVar.e(zoaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = zoaVar.getFirstTabId();
        zoaVar.setInitialTabId(firstTabId);
        this.b0[0].y = firstTabId;
        E1(false);
        int[] iArr = this.j1.a;
        this.Q0 = (iArr[0] < 0 || iArr[1] < 0) ? zoaVar.getCurrentTabId() : -1;
    }

    public boolean z0() {
        return false;
    }

    public final int z1(int i) {
        tqa B1 = B1(i);
        if (B1 == null) {
            return -1;
        }
        return B1.b;
    }

    public void R0() {
    }

    public void X0() {
    }

    @Override // ti3
    public final void r() {
    }

    public void Q0(SparseArray sparseArray) {
    }

    public void Y0(boolean z) {
    }

    public int j1(int i) {
        return i;
    }

    @Override // ti3
    public final void o(xi3 xi3Var) {
    }

    @Override // ti3
    public final void u(xi3 xi3Var) {
    }

    @Override // ti3
    public final void v(xi3 xi3Var) {
    }
}
