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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class nsa extends FrameLayout implements rle, ax7, ui3, wg9 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final ij3 j2 = new ij3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = nm.M(7.0f);
    public static final int m2 = nm.M(7.0f) + nm.M(14.0f);
    public final dt1 A0;
    public final jva A1;
    public final pm1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final jpa D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final dn3 G0;
    public long G1;
    public final gra H;
    public final FrameLayout H0;
    public boolean H1;
    public final era I;
    public final sa1 I0;
    public int I1;
    public final bra J;
    public final int J0;
    public final xa8 J1;
    public final zra K;
    public final Paint K0;
    public pfb K1;
    public final asa L;
    public boolean L0;
    public float L1;
    public final zqa M;
    public boolean M0;
    public boolean M1;
    public final dqa N;
    public af9 N0;
    public SpannableStringBuilder N1;
    public final eqa O;
    public final int[] O0;
    public int O1;
    public final gqa P;
    public int P0;
    public kn0 P1;
    public final cra Q;
    public int Q0;
    public nn0 Q1;
    public final n16 R;
    public boolean R0;
    public boolean R1;
    public final ara S;
    public final SparseArray[] S0;
    public int S1;
    public final ara T;
    public int T0;
    public int T1;
    public final mra U;
    public boolean U0;
    public int U1;
    public final mra V;
    public long V0;
    public int V1;
    public final mra W;
    public dxb W0;
    public d65 W1;
    public l2d X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final jra a0;
    public boolean a1;
    public int a2;
    public final lp4 b;
    public final lra[] b0;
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
    public final gva f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final nqa g1;
    public int g2;
    public final nva h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final dsa[] i1;
    public final lc9 j0;
    public final gsa j1;
    public final r7 k0;
    public final e k1;
    public final r7 l0;
    public int l1;
    public final r7 m0;
    public boolean m1;
    public final isa n;
    public final r7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final csa r;
    public final NumberTextView r0;
    public boolean r1;
    public final bsa s;
    public final LinearLayout s0;
    public final fra s1;
    public final ImageView t0;
    public an5 t1;
    public final ff0 u0;
    public final ule u1;
    public final ArrayList v0;
    public final a75 v1;
    public final bsa w;
    public final ArrayList w0;
    public final zia w1;
    public final bsa x;
    public final ArrayList x0;
    public boolean x1;
    public final xra y;
    public final ArrayList y0;
    public ArrayList y1;
    public final sqa z0;
    public n19 z1;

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
    public nsa(Context context, long j, gsa gsaVar, int i, ArrayList arrayList, dxb dxbVar, l2d l2dVar, int i3, int i4, e eVar, fra fraVar, int i5, ule uleVar, kn0 kn0Var) {
        super(context);
        float f;
        float f2;
        gva gvaVar;
        byte b;
        byte b2;
        kn0 kn0Var2;
        ?? r13;
        boolean z;
        int i6;
        int i7;
        int i8;
        lra lraVar;
        iqa iqaVar;
        r7 a;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        wsb wsbVar;
        Context context2 = context;
        long j3 = j;
        dxb dxbVar2 = dxbVar;
        ule uleVar2 = uleVar;
        this.b0 = new lra[2];
        this.v0 = new ArrayList(10);
        this.w0 = new ArrayList(10);
        this.x0 = new ArrayList(10);
        this.y0 = new ArrayList(10);
        this.D0 = new jpa(this, (byte) 15);
        this.E0 = new ArrayList();
        this.K0 = new Paint();
        this.Q0 = -1;
        this.S0 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.d1 = false;
        this.e1 = false;
        this.f1 = new int[]{3, 3};
        this.g1 = new nqa(this);
        this.h1 = -5.0f;
        this.i1 = new dsa[9];
        this.F1 = new SparseArray();
        this.I1 = -1;
        this.J1 = new xa8((Object) this, (byte) 24);
        this.L1 = 0.0f;
        this.V1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Y1 = new RectF();
        this.a2 = -1;
        this.b2 = new HashMap();
        this.c2 = new HashMap();
        this.f2 = true;
        a75 a75Var = new a75();
        this.v1 = a75Var;
        a75Var.a(e0(yle.X5));
        kn0 kn0Var3 = kn0Var == null ? new kn0(a75Var, a75Var, a75Var) : kn0Var;
        this.c = i5;
        this.u1 = uleVar2;
        lp4 lp4Var = new lp4(context2, uleVar2);
        this.b = lp4Var;
        lp4Var.setIsSingleCell(true);
        k2d b22 = eVar.getMessagesController().b2(Long.valueOf(j3));
        this.j1 = gsaVar;
        this.s1 = fraVar;
        int[] iArr = gsaVar.c;
        long j4 = gsaVar.s;
        this.d = j4;
        int[] iArr2 = {iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], j4 == 0 ? i : 0, iArr[7], iArr[8]};
        this.O0 = iArr2;
        pnc pncVar = l2dVar != null ? l2dVar.main_tab : dxbVar2 != null ? dxbVar2.main_tab : null;
        if (i3 == 14 || i3 == 10 || i3 == 11 || i3 == 6) {
            this.P0 = i3;
        } else if (b22 != null && b22.bot && b22.bot_has_main_app && b22.bot_can_edit) {
            this.P0 = 13;
        } else if (l2dVar != null && (wsbVar = l2dVar.bot_info) != null && wsbVar.has_preview_medias) {
            this.P0 = 8;
        } else if (pncVar == pnc.h && ((l2dVar != null && l2dVar.stories_pinned_available) || ((dxbVar2 != null && dxbVar2.stories_pinned_available) || z0()))) {
            this.P0 = 8;
        } else if (pncVar != pnc.c || ((l2dVar == null || l2dVar.stargifts_count <= 0) && (dxbVar2 == null || dxbVar2.stargifts_count <= 0))) {
            if (pncVar == pnc.a) {
                int i14 = iArr2[1];
                i9 = -1;
                if (i14 == -1 || i14 > 0) {
                    this.P0 = 1;
                }
            } else {
                i9 = -1;
            }
            if (pncVar == pnc.b && ((i13 = iArr2[5]) == i9 || i13 > 0)) {
                this.P0 = 5;
            } else if (pncVar == pnc.d && ((i12 = iArr2[3]) == i9 || i12 > 0)) {
                this.P0 = 3;
            } else if (pncVar == pnc.f && ((i11 = iArr2[4]) == i9 || i11 > 0)) {
                this.P0 = 4;
            } else if (pncVar == pnc.n && ((i10 = iArr2[2]) == i9 || i10 > 0)) {
                this.P0 = 2;
            } else if ((l2dVar != null && l2dVar.stories_pinned_available) || ((dxbVar2 != null && dxbVar2.stories_pinned_available) || z0())) {
                this.P0 = getInitialTab();
            } else if ((l2dVar == null || l2dVar.stargifts_count <= 0) && (dxbVar2 == null || dxbVar2.stargifts_count <= 0)) {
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
                this.P0 = Q(qe2.V(eVar.getMessagesController().O0(Long.valueOf(-j3))));
                int[] iArr4 = gsaVar.a;
                this.Q0 = (iArr4[0] < 0 || iArr4[1] < 0) ? this.P0 : -1;
            }
        } else {
            this.P0 = 14;
        }
        a1(i3);
        this.W0 = dxbVar2;
        this.X0 = l2dVar;
        if (dxbVar2 != null) {
            this.V0 = -dxbVar2.migrated_from_chat_id;
        }
        this.c1 = j3;
        int i18 = 0;
        while (true) {
            dsa[] dsaVarArr = this.i1;
            if (i18 >= dsaVarArr.length) {
                break;
            }
            dsaVarArr[i18] = new dsa();
            this.i1[i18].j[0] = gj3.B(this.c1) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            this.i1[i18].j[1] = Integer.MAX_VALUE;
            L(i18);
            if (this.V0 != 0 && this.W0 != null && this.i1[i18].b[1].size() == 0) {
                dsa dsaVar = this.i1[i18];
                dsaVar.j[1] = this.W0.migrated_from_max_id;
                dsaVar.i[1] = false;
            }
            i18++;
        }
        this.k1 = eVar;
        this.e = eVar.getActionBar();
        this.f = eVar.getSimpleActionBar();
        int[] iArr5 = this.f1;
        int g1 = g1() <= 0 ? apa.p1 : g1();
        iArr5[0] = g1 <= 6 ? Math.max(1, g1) : g1 == 7 ? 6 : 9;
        int[] iArr6 = this.f1;
        int g12 = g1() <= 0 ? apa.q1 : g1();
        iArr6[1] = g12 <= 6 ? Math.max(1, g12) : g12 == 7 ? 6 : 9;
        ex7 notificationCenter = eVar.getNotificationCenter();
        notificationCenter.getClass();
        zia ziaVar = new zia(notificationCenter, this);
        ziaVar.b(ex7.X);
        ziaVar.b(ex7.v);
        ziaVar.b(1);
        ziaVar.b(ex7.J);
        ziaVar.b(ex7.h2);
        ziaVar.b(ex7.i2);
        ziaVar.b(ex7.j2);
        ziaVar.b(ex7.G5);
        ziaVar.b(ex7.E5);
        ziaVar.b(ex7.l3);
        ziaVar.b(ex7.m3);
        ziaVar.b(ex7.r);
        ziaVar.b(ex7.M3);
        ziaVar.b(ex7.d4);
        ziaVar.b(ex7.h1);
        this.w1 = ziaVar;
        for (int i19 = 0; i19 < 10; i19++) {
            if (i3 == 4) {
                ql4 ql4Var = new ql4(this, context2, uleVar2, (byte) 1);
                ql4Var.a0.b();
                this.x0.add(ql4Var);
            }
        }
        this.J0 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        this.M0 = false;
        this.N0 = null;
        dt1 dt1Var = this.A0;
        if (dt1Var != null) {
            dt1Var.g(false);
        }
        this.L0 = false;
        Drawable drawable = context2.getResources().getDrawable(R.drawable.photos_header_shadow);
        this.p0 = drawable;
        ane.x(this, drawable, yle.V6, uleVar2, PorterDuff.Mode.MULTIPLY);
        sqa sqaVar = this.z0;
        int currentTabId = sqaVar != null ? sqaVar.getCurrentTabId() : i3;
        this.z0 = H(context);
        for (int i20 = 1; i20 >= 0; i20--) {
            this.S0[i20].clear();
        }
        this.T0 = 0;
        this.E0.clear();
        zra zraVar = this.K;
        if (zraVar != null) {
            zraVar.x.clear();
        }
        if (this instanceof hl5) {
            f = 10.0f;
        } else {
            gva gvaVar2 = this.f;
            if (gvaVar2 != null) {
                mva E = gvaVar2.E();
                a = E.a(0, R.drawable.outline_header_search);
                if (!o0() && !x0()) {
                    nva a2 = E.a(0, R.drawable.ic_ab_other);
                    this.h = a2;
                    a2.setContentDescription(fj6.L0(2131754834));
                    a2.Z(false, false);
                }
                f = 10.0f;
            } else {
                r6 y = this.e.y();
                y.addOnLayoutChangeListener(new zx0(this, (byte) 4));
                f = 10.0f;
                if (this.c1 == this.k1.getUserConfig().e() && (this.k1 instanceof gu6) && q()) {
                    this.d0 = y.a(11, R.drawable.outline_header_search);
                }
                a = y.a(0, 0);
            }
            r7 L = a.N().L(new s30(this, (byte) 23));
            this.e0 = L;
            dt1 dt1Var2 = this.A0;
            L.setSearchFieldHint(fj6.L0((dt1Var2 != null && dt1Var2.a() && getSelectedTab() == 11) ? 2131745397 : 2131745365));
            L.setContentDescription(fj6.M0(2131745365, "Search"));
            if (this.f != null) {
                ((nva) L).Z(false, false);
            } else {
                L.setTranslationY(nm.M(f));
                setSearchItemVisibility(z0() ? 8 : 4);
            }
        }
        ImageView imageView = new ImageView(context2);
        this.i0 = imageView;
        imageView.setContentDescription(fj6.M0(2131754834, "AccDescrMoreOptions"));
        imageView.setTranslationY(nm.M(f));
        imageView.setVisibility(4);
        if (this.f != null || o0() || x0()) {
            f2 = 2.0f;
        } else {
            f2 = 2.0f;
            this.e.addView(imageView, euh.e(48, 56, 85));
            lc9 lc9Var = new lc9(context2);
            this.j0 = lc9Var;
            lc9Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            lc9Var.e(R.raw.options_to_search, 24, 24);
            lc9Var.getAnimatedDrawable().J *= 2.0f;
            lc9Var.getAnimatedDrawable().h = true;
            ane.s(lc9Var, yle.s8, uleVar2, PorterDuff.Mode.SRC_IN);
            lc9Var.setVisibility(8);
            this.e.addView(lc9Var, euh.e(48, 56, 85));
        }
        imageView.setOnClickListener(new ipa(this, (byte) 3));
        nva nvaVar = this.h;
        if (nvaVar != null) {
            nvaVar.setOnClickListener(new ipa(this, (byte) 4));
        }
        r7 r7Var = this.e0;
        if (r7Var != null && this.f == null) {
            EditTextBoldCursor searchField = r7Var.getSearchField();
            int i21 = yle.A6;
            ane.X(searchField, i21, uleVar2);
            ane.D(searchField, yle.Bj, uleVar2);
            ane.v(searchField, i21, uleVar2);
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
        int i22 = yle.s8;
        ff0Var.a(e0(i22));
        int i23 = yle.t8;
        ane.R(imageView2, yle.c0(e0(i23), 1), null, ane.M(i23), uleVar2);
        imageView2.setContentDescription(fj6.M0(2131751964, "Close"));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
        this.E0.add(imageView2);
        imageView2.setOnClickListener(new ipa(this, (byte) 0));
        NumberTextView numberTextView = new NumberTextView(context2);
        this.r0 = numberTextView;
        byte b3 = 18;
        numberTextView.setTextSize(18);
        numberTextView.setTypeface(nm.o());
        numberTextView.setTextColor(e0(i22));
        linearLayout.addView(numberTextView, euh.m(1.0f, 0, -1, 18, 0, 0));
        this.E0.add(numberTextView);
        if (!gj3.B(this.c1)) {
            if (!z0()) {
                this.l0 = F(context2, ex7.m1, R.drawable.msg_message, fj6.L0(2131754873));
                this.k0 = F(context2, 100, R.drawable.msg_forward, fj6.L0(2131750505));
            }
            r7 F = F(context2, ex7.n1, R.drawable.msg_pin, fj6.L0(2131746776));
            this.m0 = F;
            F.setVisibility(8);
            r7 F2 = F(context2, ex7.o1, R.drawable.msg_unpin, fj6.L0(2131743259));
            this.n0 = F2;
            F2.setVisibility(8);
            J1();
        }
        this.c0 = F(context2, 101, R.drawable.msg_delete, fj6.M0(2131751521, "Delete"));
        this.n = new isa(this, context2);
        this.s = new bsa(this, context2, 1);
        this.w = new bsa(this, context2, 2);
        this.x = new bsa(this, context2, 4);
        this.y = new xra(this, context2, this.k1.getCurrentAccount(), this.k1.getResourceProvider());
        this.H = new gra(this, context2);
        this.U = new mra(this, context2, 1);
        this.V = new mra(this, context2, 4);
        this.W = new mra(this, context2, 3);
        this.a0 = new jra(this, context2);
        this.I = new era(this, context2);
        this.J = new bra(this, context2);
        this.K = new zra(this, context2);
        this.L = new asa(this, context2);
        if (!z0() && !l0() && this.d == 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.k1.getUserConfig().e());
            bundle.putInt("chatMode", 3);
            zqa zqaVar = new zqa(this, context2, this.k1.getParentLayout(), bundle);
            this.M = zqaVar;
            long j5 = this.c1;
            wh1 wh1Var = zqaVar.a;
            wh1Var.w4 = j5;
            wh1Var.zb = true;
            zqaVar.setClipToOutline(true);
            zqaVar.setOutlineProvider(new hk(b3));
        }
        cra craVar = new cra(this, context2);
        this.Q = craVar;
        if (this.d == 0) {
            craVar.e = arrayList;
            craVar.d = currentTabId != 7 ? null : dxbVar2;
        }
        this.S = new ara(this, context2, (byte) 0);
        this.R = new n16(new bl4(this));
        this.T = new ara(this, context2, (byte) 1);
        this.r = new csa(this, context2);
        boolean p0 = p0();
        e eVar2 = this.k1;
        if (p0) {
            this.N = new dqa(this, context2, eVar2, this.c1);
        } else if ((eVar2 instanceof ProfileActivity) && (gvaVar = this.f) != null) {
            jva D = gvaVar.D(1592593678, fj6.L0(2131745475), null, null);
            this.A1 = D;
            D.a(true, false);
            D.c(false, false);
        }
        if ((this.k1 instanceof ProfileActivity) && this.h0 == null && this.A1 == null && this.e != null) {
            TextView textView = new TextView(context2);
            this.h0 = textView;
            textView.setText(fj6.L0(2131745475).toUpperCase());
            textView.setTypeface(nm.o());
            int i24 = yle.xi;
            ane.X(textView, i24, uleVar2);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            ane.R(textView, yle.c0(yle.q1(0.15f, e0(i24)), 3), null, ane.K(0.15f, i24), uleVar2);
            textView.setPadding(nm.M(19.0f), 0, nm.M(19.0f), 0);
            this.e.addView(textView, euh.e(-2, 56, 85));
            b = 1;
            textView.setOnClickListener(new ipa(this, b));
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
            eqa eqaVar = new eqa(this, eVar3, context2, eVar3.getCurrentAccount(), ((ProfileActivity) this.k1).a(), uleVar2, kn0Var4);
            this.O = eqaVar;
            kn0 kn0Var5 = this.P1;
            if (kn0Var5 != null) {
                eqaVar.k(kn0Var5, this.Q1);
            }
            K1();
            context2 = context;
            uleVar2 = uleVar;
            this.P = new gqa(this, context, getStoriesController().A(this.c1, z2), new zzf(this, context, eVar, uleVar, (byte) 16), uleVar);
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
            lra[] lraVarArr = this.b0;
            if (i27 >= lraVarArr.length) {
                break;
            }
            if (i27 == 0 && (lraVar = lraVarArr[i27]) != null && (iqaVar = lraVar.s) != null) {
                i26 = iqaVar.K0();
                if (i26 != this.b0[i27].s.A() - b4) {
                    mg9 mg9Var = (mg9) this.b0[i27].h.N(i26);
                    if (mg9Var != null) {
                        i25 = mg9Var.a.getTop();
                    } else {
                        i26 = -1;
                    }
                } else {
                    i6 = i25;
                    i7 = -1;
                    hqa hqaVar = new hqa(this, context2);
                    addView(hqaVar, euh.d(-1, -1.0f, 51, 0.0f, P0(), 0.0f, 0.0f));
                    if (i27 == b4) {
                        hqaVar.setTranslationX(nm.q.x);
                    }
                    this.b0[i27] = hqaVar;
                    hqaVar.R = uleVar2;
                    iqa iqaVar2 = new iqa(this, hqaVar);
                    hqaVar.s = iqaVar2;
                    iqaVar2.O = new jqa(this, hqaVar, (byte) 0);
                    this.b0[i27].d = new re3();
                    i8 = i6;
                    this.b0[i27].d.n(280L);
                    this.b0[i27].d.o(i63.h);
                    lra lraVar2 = this.b0[i27];
                    lraVar2.d.m = false;
                    lraVar2.h = new kqa(this, context2, uleVar2, hqaVar, iqaVar2);
                    this.b0[i27].h.setFastScrollEnabled(1);
                    this.b0[i27].h.setScrollingTouchSlop(1);
                    this.b0[i27].h.setPinnedSectionOffsetY(-nm.M(f2));
                    this.b0[i27].h.setPadding(0, nm.M(54.0f), 0, 0);
                    this.b0[i27].h.setItemAnimator(null);
                    this.b0[i27].h.setClipToPadding(false);
                    this.b0[i27].h.setSectionsType(2);
                    this.b0[i27].h.setLayoutManager(iqaVar2);
                    lra lraVar3 = this.b0[i27];
                    lraVar3.addView(lraVar3.h, euh.c(-1.0f, -1));
                    this.b0[i27].h.i(new lqa(this, hqaVar));
                    cc7 cc7Var = new cc7(this, hqaVar);
                    vd5 vd5Var = new vd5(hqaVar.h, cc7Var, k2);
                    hqaVar.O = vd5Var;
                    kqa kqaVar = hqaVar.h;
                    zd5 zd5Var = new zd5(kqaVar, vd5Var, cc7Var);
                    kqaVar.s3 = vd5Var;
                    kqaVar.t3 = zd5Var;
                    hqaVar.h.k(hqaVar.O.d);
                    context2 = context;
                    this.b0[i27].h.setOnItemClickListener(new cq1(this, hqaVar, context2, j3, uleVar, (byte) 1));
                    this.b0[i27].h.setOnScrollListener(new pqa(this, hqaVar, iqaVar2));
                    this.b0[i27].h.setOnItemLongClickListener(new qqa(this, hqaVar));
                    if (i27 == 0 || i7 == -1) {
                        i25 = i8;
                    } else {
                        i25 = i8;
                        iqaVar2.g1(i7, i25);
                    }
                    lra lraVar4 = this.b0[i27];
                    lraVar4.w = new rqa(context2, lraVar4.h);
                    this.b0[i27].w.setVisibility(8);
                    lra lraVar5 = this.b0[i27];
                    lraVar5.h.K0(lraVar5.w, euh.c(-1.0f, -1));
                    this.b0[i27].n = new ws0(this, context2, uleVar, hqaVar);
                    lra[] lraVarArr2 = this.b0;
                    lraVarArr2[i27].n.x = false;
                    lraVarArr2[i27].n.setClipToOutline(true);
                    this.b0[i27].n.setOutlineProvider(new hk((byte) 16));
                    if (i27 == 0) {
                        this.b0[i27].setVisibility(8);
                    }
                    lra lraVar6 = this.b0[i27];
                    lraVar6.r = new p42(this, context2, lraVar6.n, uleVar, (byte) 2);
                    this.b0[i27].r.d(8, false);
                    this.b0[i27].r.setAnimateLayoutChange(true);
                    this.b0[i27].r.a.addOnLayoutChangeListener(new fm1(this, (byte) 11));
                    lra lraVar7 = this.b0[i27];
                    lraVar7.addView(lraVar7.r, euh.c(-1.0f, -1));
                    this.b0[i27].r.setOnTouchListener(new r52((byte) 21));
                    this.b0[i27].r.e(true, false);
                    this.b0[i27].r.d.setText(fj6.M0(2131747703, "NoResult"));
                    this.b0[i27].r.f.setVisibility(8);
                    this.b0[i27].r.e.setText(fj6.L0(2131745336));
                    this.b0[i27].r.f.setVisibility(8);
                    lra lraVar8 = this.b0[i27];
                    lraVar8.r.addView(lraVar8.n, euh.d(-1, -1.0f, ex7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
                    lra lraVar9 = this.b0[i27];
                    lraVar9.h.setEmptyView(lraVar9.r);
                    this.b0[i27].h.x1(0, true);
                    lra lraVar10 = this.b0[i27];
                    lraVar10.x = new t37(lraVar10.h, lraVar10.s);
                    i27++;
                    j3 = j;
                    uleVar2 = uleVar;
                    i26 = i7;
                    b4 = 1;
                }
            }
            i6 = i25;
            i7 = i26;
            hqa hqaVar2 = new hqa(this, context2);
            addView(hqaVar2, euh.d(-1, -1.0f, 51, 0.0f, P0(), 0.0f, 0.0f));
            if (i27 == b4) {
            }
            this.b0[i27] = hqaVar2;
            hqaVar2.R = uleVar2;
            iqa iqaVar22 = new iqa(this, hqaVar2);
            hqaVar2.s = iqaVar22;
            iqaVar22.O = new jqa(this, hqaVar2, (byte) 0);
            this.b0[i27].d = new re3();
            i8 = i6;
            this.b0[i27].d.n(280L);
            this.b0[i27].d.o(i63.h);
            lra lraVar22 = this.b0[i27];
            lraVar22.d.m = false;
            lraVar22.h = new kqa(this, context2, uleVar2, hqaVar2, iqaVar22);
            this.b0[i27].h.setFastScrollEnabled(1);
            this.b0[i27].h.setScrollingTouchSlop(1);
            this.b0[i27].h.setPinnedSectionOffsetY(-nm.M(f2));
            this.b0[i27].h.setPadding(0, nm.M(54.0f), 0, 0);
            this.b0[i27].h.setItemAnimator(null);
            this.b0[i27].h.setClipToPadding(false);
            this.b0[i27].h.setSectionsType(2);
            this.b0[i27].h.setLayoutManager(iqaVar22);
            lra lraVar32 = this.b0[i27];
            lraVar32.addView(lraVar32.h, euh.c(-1.0f, -1));
            this.b0[i27].h.i(new lqa(this, hqaVar2));
            cc7 cc7Var2 = new cc7(this, hqaVar2);
            vd5 vd5Var2 = new vd5(hqaVar2.h, cc7Var2, k2);
            hqaVar2.O = vd5Var2;
            kqa kqaVar2 = hqaVar2.h;
            zd5 zd5Var2 = new zd5(kqaVar2, vd5Var2, cc7Var2);
            kqaVar2.s3 = vd5Var2;
            kqaVar2.t3 = zd5Var2;
            hqaVar2.h.k(hqaVar2.O.d);
            context2 = context;
            this.b0[i27].h.setOnItemClickListener(new cq1(this, hqaVar2, context2, j3, uleVar, (byte) 1));
            this.b0[i27].h.setOnScrollListener(new pqa(this, hqaVar2, iqaVar22));
            this.b0[i27].h.setOnItemLongClickListener(new qqa(this, hqaVar2));
            if (i27 == 0) {
            }
            i25 = i8;
            lra lraVar42 = this.b0[i27];
            lraVar42.w = new rqa(context2, lraVar42.h);
            this.b0[i27].w.setVisibility(8);
            lra lraVar52 = this.b0[i27];
            lraVar52.h.K0(lraVar52.w, euh.c(-1.0f, -1));
            this.b0[i27].n = new ws0(this, context2, uleVar, hqaVar2);
            lra[] lraVarArr22 = this.b0;
            lraVarArr22[i27].n.x = false;
            lraVarArr22[i27].n.setClipToOutline(true);
            this.b0[i27].n.setOutlineProvider(new hk((byte) 16));
            if (i27 == 0) {
            }
            lra lraVar62 = this.b0[i27];
            lraVar62.r = new p42(this, context2, lraVar62.n, uleVar, (byte) 2);
            this.b0[i27].r.d(8, false);
            this.b0[i27].r.setAnimateLayoutChange(true);
            this.b0[i27].r.a.addOnLayoutChangeListener(new fm1(this, (byte) 11));
            lra lraVar72 = this.b0[i27];
            lraVar72.addView(lraVar72.r, euh.c(-1.0f, -1));
            this.b0[i27].r.setOnTouchListener(new r52((byte) 21));
            this.b0[i27].r.e(true, false);
            this.b0[i27].r.d.setText(fj6.M0(2131747703, "NoResult"));
            this.b0[i27].r.f.setVisibility(8);
            this.b0[i27].r.e.setText(fj6.L0(2131745336));
            this.b0[i27].r.f.setVisibility(8);
            lra lraVar82 = this.b0[i27];
            lraVar82.r.addView(lraVar82.n, euh.d(-1, -1.0f, ex7.D1, 12.0f, 60.0f, 12.0f, 12.0f));
            lra lraVar92 = this.b0[i27];
            lraVar92.h.setEmptyView(lraVar92.r);
            this.b0[i27].h.x1(0, true);
            lra lraVar102 = this.b0[i27];
            lraVar102.x = new t37(lraVar102.h, lraVar102.s);
            i27++;
            j3 = j;
            uleVar2 = uleVar;
            i26 = i7;
            b4 = 1;
        }
        gqa gqaVar = this.P;
        if (gqaVar != null) {
            addView(gqaVar, euh.d(-1, 42.0f, 48, 0.0f, 48.0f, 0.0f, 0.0f));
        }
        pm1 pm1Var = new pm1(context2);
        this.B0 = pm1Var;
        pm1Var.d0((int) (System.currentTimeMillis() / 1000), false, false);
        pm1Var.setAlpha(0.0f);
        pm1Var.setOverrideBackgroundColor(yle.hd);
        pm1Var.setTranslationY(-nm.M(48.0f));
        addView(pm1Var, euh.d(-2, -2.0f, 49, 0.0f, 52.0f, 0.0f, 0.0f));
        for (lra lraVar11 : this.b0) {
            jg9 fastScroll = lraVar11.h.getFastScroll();
            if (fastScroll != null) {
                fastScroll.a(kn0Var2, this.f != null ? awg.m(uleVar) : awg.o(uleVar));
            }
        }
        if (I()) {
            r13 = 0;
        } else {
            nn0 m = this.f != null ? awg.m(uleVar) : awg.o(uleVar);
            dn3 dn3Var = new dn3(context2);
            this.G0 = dn3Var;
            int M = nm.M(11.0f);
            int i28 = m2;
            dn3Var.setPadding(M, i28, nm.M(11.0f), i28);
            in0 b5 = kn0Var2.b(dn3Var, m);
            b5.s(nm.M(24.0f));
            b5.r(nm.M(7.0f));
            dn3Var.setBlurredBackground(b5);
            FrameLayout frameLayout = new FrameLayout(context2);
            this.H0 = frameLayout;
            dn3Var.addView(frameLayout);
            dn3Var.j(frameLayout, true, false);
            dn3Var.setOnAnimatedHeightChangedListener(new jpa(this, (byte) 0));
            sa1 sa1Var = new sa1(this, context2, eVar, this, uleVar, (byte) 1);
            this.I0 = sa1Var;
            frameLayout.addView(sa1Var);
            dn3Var.setCallFragmentContextView(sa1Var);
            addView(dn3Var, euh.d(-1, -2.0f, 48, -5.0f, 0.0f, -5.0f, 0.0f));
            sa1Var.setDelegate(new kpa(this));
            in0 b6 = kn0Var2.b(this.z0, m);
            nu8.s(b6, nm.M(18.0f), 6.666f);
            this.z0.setPadding(0, nm.M(7.0f), 0, nm.M(7.0f));
            this.z0.setClipToPadding(false);
            this.z0.setBackground(null);
            this.z0.setBlurredBackground(b6);
            this.z0.setOpen(false);
            addView(this.z0, euh.d(-2, 50.0f, 49, -0.6659999f, 0.0f, -0.6659999f, 0.0f));
            Context context3 = getContext();
            e eVar4 = this.k1;
            dt1 dt1Var3 = new dt1(this, context3, eVar4, eVar4.getCurrentAccount(), l0() ? 0L : this.c1, uleVar, (byte) 1);
            this.A0 = dt1Var3;
            dt1Var3.d(kn0Var2, m);
            dt1Var3.setShown(0.0f);
            addView(dt1Var3, euh.d(-1, 38.0f, 51, 0.0f, 4.0f, 0.0f, 0.0f));
            if (this.f == null) {
                in0 b7 = kn0Var2.b(this.s0, m);
                nu8.s(b7, nm.M(18.0f), 6.666f);
                this.s0.setBackground(b7);
                z = false;
                this.s0.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                addView(this.s0, euh.e(-1, 50, 51));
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
        gqa gqaVar2 = this.P;
        if (gqaVar2 == null || i4 <= 0) {
            return;
        }
        gqaVar2.setInitialTabId(i4);
    }

    public static boolean A0(int i) {
        return (i & (-65536)) == 65536;
    }

    public static nj G(int i, long j, ule uleVar, Context context) {
        nj njVar = new nj(context, uleVar);
        ImageView imageView = (ImageView) njVar.d;
        TextView textView = (TextView) njVar.c;
        if (i == 0) {
            if (gj3.B(j)) {
                textView.setText(fj6.M0(2131747732, null));
                return njVar;
            }
            textView.setText(fj6.M0(2131747734, null));
            return njVar;
        }
        if (i == 1) {
            if (gj3.B(j)) {
                textView.setText(fj6.M0(2131747693, null));
                return njVar;
            }
            textView.setText(fj6.M0(2131747694, null));
            return njVar;
        }
        if (i == 2) {
            if (gj3.B(j)) {
                textView.setText(fj6.M0(2131747688, null));
                return njVar;
            }
            textView.setText(fj6.M0(2131747689, null));
            return njVar;
        }
        if (i == 3) {
            if (gj3.B(j)) {
                textView.setText(fj6.M0(2131747690, null));
                return njVar;
            }
            textView.setText(fj6.M0(2131747691, null));
            return njVar;
        }
        if (i == 4) {
            if (gj3.B(j)) {
                textView.setText(fj6.M0(2131747695, null));
                return njVar;
            }
            textView.setText(fj6.M0(2131747696, null));
            return njVar;
        }
        if (i == 5) {
            if (gj3.B(j)) {
                textView.setText(fj6.M0(2131747692, null));
                return njVar;
            }
            textView.setText(fj6.M0(2131747744, null));
            return njVar;
        }
        if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(fj6.M0(2131747742, null));
            return njVar;
        }
        if (i == 7) {
            imageView.setImageDrawable(null);
            textView.setText("");
        }
        return njVar;
    }

    public static void L1(hqa hqaVar, int i) {
        int i3;
        int i4;
        if (!s0(hqaVar) || i <= 0) {
            i3 = 0;
            i4 = 0;
        } else {
            iqa iqaVar = hqaVar.s;
            s22 s22Var = hqaVar.N;
            int i5 = iqaVar.J;
            s22Var.b(i, f0(i5), i5, f0(i5));
            i3 = s22Var.d;
            i4 = s22Var.e;
        }
        if (hqaVar.h.getPaddingLeft() == i3 && hqaVar.h.getPaddingRight() == i4) {
            return;
        }
        kqa kqaVar = hqaVar.h;
        kqaVar.setPadding(i3, kqaVar.getPaddingTop(), i4, hqaVar.h.getPaddingBottom());
    }

    public static int S(View view) {
        if (view instanceof qsa) {
            return ((qsa) view).getMessageId();
        }
        if (view instanceof cpa) {
            return ((cpa) view).getMessage().j1();
        }
        if (view instanceof yoa) {
            return ((yoa) view).getMessage().j1();
        }
        return 0;
    }

    public static pnc a0(int i, boolean z) {
        if (i != 8 && i != 14 && !z) {
            return null;
        }
        if (i == 0) {
            return pnc.e;
        }
        if (i == 1) {
            return pnc.a;
        }
        if (i == 2) {
            return pnc.n;
        }
        if (i == 3) {
            return pnc.d;
        }
        if (i == 4) {
            return pnc.f;
        }
        if (i == 5) {
            return pnc.b;
        }
        if (i == 8) {
            return pnc.h;
        }
        if (i != 14) {
            return null;
        }
        return pnc.c;
    }

    public static int b0(pnc pncVar) {
        if (pncVar == pnc.h) {
            return 8;
        }
        if (pncVar == pnc.e) {
            return 0;
        }
        if (pncVar == pnc.c) {
            return 14;
        }
        if (pncVar == pnc.f) {
            return 4;
        }
        if (pncVar == pnc.n) {
            return 2;
        }
        if (pncVar == pnc.d) {
            return 3;
        }
        if (pncVar == pnc.a) {
            return 1;
        }
        return pncVar == pnc.b ? 5 : -1;
    }

    public static int f0(int i) {
        return nm.M(i >= 9 ? 1.0f : 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getPlaylistTopicId() {
        if (qe2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private lsa getReorderingAlbumAdapter() {
        return A1(z1(getClosestTab())).c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public xfb getStoriesController() {
        return mk7.w1(this.k1.getCurrentAccount()).S1();
    }

    public static int l1(ch9 ch9Var) {
        int i = 0;
        if (ch9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = ch9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof qsa) {
            ch9Var.getLayoutManager().getClass();
            i = ((oh9) childAt.getLayoutParams()).b.bottom;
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

    public static boolean s0(lra lraVar) {
        kqa kqaVar;
        return (lraVar == null || (kqaVar = lraVar.h) == null || !(kqaVar.getAdapter() instanceof isa)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderEnabled(boolean z) {
        gva gvaVar = this.f;
        if (gvaVar != null) {
            gvaVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(kra kraVar) {
        if (!this.R1 || kraVar == null) {
            return;
        }
        kraVar.m3 = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kraVar.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = marginLayoutParams.topMargin;
            int i3 = -this.T1;
            if (i == i3 && marginLayoutParams.bottomMargin == (-this.U1)) {
                return;
            }
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = -this.U1;
            kraVar.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReorderSaveShown(boolean z) {
        byte b = 1;
        jva jvaVar = this.A1;
        if (jvaVar != null) {
            jvaVar.c(z, true);
            return;
        }
        TextView textView = this.h0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new tpa(this, z, b)).start();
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

    public static void t1(lra lraVar, dsa[] dsaVarArr, boolean z) {
        t8a t8aVar;
        if (!z) {
            if (lraVar.H == null || (t8aVar = lraVar.I) == null) {
                return;
            }
            nm.r(t8aVar);
            lraVar.I.run();
            lraVar.I = null;
            lraVar.H = null;
            return;
        }
        if (apa.r1 <= 0 || lraVar.H != null || lraVar.J || lraVar.h.getFastScroll() == null || !lraVar.h.getFastScroll().e0 || lraVar.h.getFastScroll().getVisibility() != 0 || dsaVarArr[0].c() < 50) {
            return;
        }
        int i = apa.r1;
        int i3 = i - 1;
        if (i != i3) {
            apa.r1 = i3;
            org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", apa.r1).apply();
        }
        lraVar.J = true;
        Context context = lraVar.getContext();
        sn8 sn8Var = new sn8(context, (byte) 12);
        TextView textView = new TextView(context);
        sh4.u(14.0f, 2131744931, 1, textView, null);
        textView.setMaxLines(3);
        int i4 = yle.ag;
        ane.X(textView, i4, null);
        int M = nm.M(6.0f);
        int i5 = yle.bg;
        ShapeDrawable Z = yle.Z(M, yle.v0(null, i5, false));
        wme M2 = ane.M(i5);
        sn8Var.setBackground(Z);
        ane.j(sn8Var, Z, M2, null, null);
        sn8Var.addView(textView, euh.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
        gpa gpaVar = new gpa(context);
        gpaVar.a = new Random();
        Paint paint = new Paint(1);
        gpaVar.b = paint;
        Paint paint2 = new Paint(1);
        gpaVar.c = paint2;
        gpaVar.f = 1.0f;
        gpaVar.h = 0.0f;
        paint.setColor(so2.p(yle.v0(null, i4, false), 76));
        paint2.setColor(yle.v0(null, i4, false));
        Paint paint3 = new Paint();
        gpaVar.d = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, nm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        gpaVar.e = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        sn8Var.addView(gpaVar, euh.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
        lraVar.H = sn8Var;
        lraVar.addView(sn8Var, euh.c(-2.0f, -2));
        lraVar.H.setAlpha(0.0f);
        lraVar.H.setScaleX(0.8f);
        lraVar.H.setScaleY(0.8f);
        lraVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        lraVar.invalidate();
        t8a t8aVar2 = new t8a((Object) lraVar, (Object) sn8Var, (byte) 15);
        lraVar.I = t8aVar2;
        nm.i3(t8aVar2, 4000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(lra lraVar, ch9 ch9Var, xb6 xb6Var) {
        int i;
        int i3;
        boolean[] zArr;
        ci9 N;
        kqa kqaVar;
        pfb pfbVar;
        if (this.z1 == null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (ch9Var.getFastScroll() == null || !ch9Var.getFastScroll().n || currentTimeMillis - lraVar.a >= 300) {
                lraVar.a = currentTimeMillis;
                if (this.M0 && this.L0 && lraVar.y != 11) {
                    return;
                }
                int i4 = 7;
                if (lraVar.y != 7) {
                    int K0 = xb6Var.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(xb6Var.M0() - K0) + 1;
                    int b = ch9Var.getAdapter() == null ? 0 : ch9Var.getAdapter().b();
                    int i5 = lraVar.y;
                    int[] iArr = this.f1;
                    dsa[] dsaVarArr = this.i1;
                    if (i5 == 0 || i5 == 1 || i5 == 2 || i5 == 4) {
                        dsa dsaVar = dsaVarArr[i5];
                        b = dsaVar.a.size() + dsaVar.m;
                        dsa dsaVar2 = dsaVarArr[i5];
                        if (dsaVar2.h && dsaVar2.e.size() > 2 && lraVar.y == 0 && dsaVarArr[i5].a.size() != 0) {
                            float f = i5 == 0 ? iArr[0] : 1;
                            int measuredHeight = (int) ((ch9Var.getMeasuredHeight() / (ch9Var.getMeasuredWidth() / f)) * f * 1.5f);
                            if (measuredHeight < 100) {
                                measuredHeight = 100;
                            }
                            if (measuredHeight < ((pra) dsaVarArr[i5].e.get(1)).b) {
                                measuredHeight = ((pra) dsaVarArr[i5].e.get(1)).b;
                            }
                            if ((K0 > b && K0 - b > measuredHeight) || ((i = K0 + abs) < dsaVarArr[i5].m && dsaVarArr[0].m - i > measuredHeight)) {
                                n19 n19Var = new n19((Object) this, i5, (Object) ch9Var, (byte) 9);
                                this.z1 = n19Var;
                                nm.h3(n19Var);
                                return;
                            }
                        }
                    }
                    int i6 = lraVar.y;
                    if (i6 != 7) {
                        boolean n0 = n0(i6);
                        int i7 = lraVar.y;
                        if (n0) {
                            lsa C1 = C1(i7);
                            if (C1 == null || (pfbVar = C1.s) == null || K0 + abs <= pfbVar.i() - iArr[1]) {
                                return;
                            }
                            C1.Q();
                            return;
                        }
                        int i8 = 6;
                        if (i7 == 6) {
                            if (abs > 0) {
                                era eraVar = this.I;
                                boolean z = eraVar.h;
                                ArrayList arrayList = eraVar.d;
                                if (z || eraVar.e || arrayList.isEmpty() || K0 + abs < b - 5) {
                                    return;
                                }
                                eraVar.E(((bxb) h50.g(1, arrayList)).id);
                                return;
                            }
                            return;
                        }
                        e eVar = this.k1;
                        if (i7 == 11) {
                            int i9 = 0;
                            int i10 = -1;
                            while (true) {
                                int childCount = lraVar.h.getChildCount();
                                kqaVar = lraVar.h;
                                if (i9 >= childCount) {
                                    break;
                                }
                                View childAt = kqaVar.getChildAt(i9);
                                lraVar.h.getClass();
                                i10 = Math.max(RecyclerView.U(childAt), i10);
                                i9++;
                            }
                            gh9 adapter = kqaVar.getAdapter();
                            asa asaVar = this.L;
                            int i11 = i10 + 1;
                            if (adapter != asaVar) {
                                if (i11 >= eVar.getMessagesController().J1().i.size()) {
                                    eVar.getMessagesController().J1().g(false);
                                    return;
                                }
                                return;
                            } else {
                                if (i11 < asaVar.h.size() + asaVar.e.size() || asaVar.s || asaVar.r) {
                                    return;
                                }
                                asaVar.r = true;
                                asaVar.F();
                                return;
                            }
                        }
                        if (i7 == 10 || i7 == 12 || i7 == 13 || i7 == 14) {
                            return;
                        }
                        int i12 = i7 == 0 ? 3 : i7 == 5 ? 10 : 6;
                        int i13 = i7 == 15 ? 8 : i7;
                        if (abs + K0 > b - i12 || dsaVarArr[i13].o) {
                            dsa dsaVar3 = dsaVarArr[i13];
                            if (!dsaVar3.g) {
                                if (i7 == 0) {
                                    byte b2 = dsaVarArr[0].q;
                                    if (b2 != 1) {
                                        if (b2 != 2) {
                                            i3 = 0;
                                            zArr = dsaVar3.i;
                                            if (zArr[0]) {
                                                dsaVar3.g = true;
                                                eVar.getMediaDataController().R0(this.c1, 50, dsaVarArr[i13].j[0], 0, i3, this.d, 1, eVar.getClassGuid(), dsaVarArr[i13].p, null, null);
                                            } else if (this.V0 != 0 && !zArr[1]) {
                                                dsaVar3.g = true;
                                                eVar.getMediaDataController().R0(this.V0, 50, dsaVarArr[i13].j[1], 0, i3, this.d, 1, eVar.getClassGuid(), dsaVarArr[i13].p, null, null);
                                            }
                                        }
                                        i3 = i4;
                                        zArr = dsaVar3.i;
                                        if (zArr[0]) {
                                        }
                                    }
                                    i3 = i8;
                                    zArr = dsaVar3.i;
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
                                    zArr = dsaVar3.i;
                                    if (zArr[0]) {
                                    }
                                }
                            }
                        }
                        int i14 = dsaVarArr[i13].m;
                        if (i13 == 0) {
                            i14 = this.n.L(0);
                        }
                        if (K0 - i14 < i12 + 1) {
                            dsa dsaVar4 = dsaVarArr[i13];
                            if (!dsaVar4.g && !dsaVar4.l && !dsaVar4.o) {
                                O0(lraVar.y);
                            }
                        }
                        lra lraVar2 = this.b0[0];
                        if (lraVar2.h == ch9Var) {
                            int i15 = lraVar2.y;
                            if ((i15 != 0 && i15 != 5) || K0 == -1 || (N = ch9Var.N(K0)) == null) {
                                return;
                            }
                            int i16 = N.f;
                            if (i16 == 0 || i16 == 12) {
                                View view = N.a;
                                boolean z2 = view instanceof rsa;
                                pm1 pm1Var = this.B0;
                                if (!z2) {
                                    if (view instanceof sy2) {
                                        pm1Var.d0(((sy2) view).getDate(), false, true);
                                    }
                                } else {
                                    rsa rsaVar = (rsa) view;
                                    dc7 dc7Var = rsaVar.e <= 0 ? null : rsaVar.b[0];
                                    if (dc7Var != null) {
                                        pm1Var.d0(dc7Var.k.date, false, true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final msa A1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        msa msaVar = (msa) hashMap.get(valueOf);
        if (msaVar != null) {
            return msaVar;
        }
        msa msaVar2 = new msa(this, getContext(), i);
        hashMap.put(Integer.valueOf(i), msaVar2);
        this.c2.put(Integer.valueOf(msaVar2.a), Integer.valueOf(i));
        return msaVar2;
    }

    public final void B(boolean z, boolean z2) {
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z3 = false;
            boolean z4 = this.f2 && !v0();
            r7 r7Var = this.e0;
            if (r7Var != null) {
                ((nva) r7Var).Z(z4 && q() && (w0(closestTab) || (closestTab == 11 && l0())), z);
            }
            nva nvaVar = this.h;
            if (nvaVar != null) {
                if (z4 && q() && !o0() && i0(closestTab)) {
                    z3 = true;
                }
                nvaVar.Z(z3, z2);
            }
        }
    }

    public final boolean B0() {
        if (p() && ((getClosestTab() == 8 || getClosestTab() == 13 || A0(getClosestTab())) && this.r1)) {
            return false;
        }
        eqa eqaVar = this.O;
        if (eqaVar != null && eqaVar.h()) {
            return false;
        }
        gqa gqaVar = this.P;
        return ((gqaVar != null && gqaVar.f) || t0() || this.Z0) ? false : true;
    }

    public final msa B1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (msa) this.b2.get(num);
    }

    public final void C() {
        float abs;
        float measuredWidth;
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[0];
        if (lraVar == null || lraVarArr[1] == null) {
            return;
        }
        float f = 0.0f;
        gqa gqaVar = this.P;
        if (gqaVar != null) {
            char c = (!n0(lraVar.y) || lraVarArr[0].y == 9) ? (char) 0 : (char) 1;
            if (c == (lraVarArr[1].getVisibility() == 0 ? (!n0(lraVarArr[1].y) || lraVarArr[1].y == 9) ? (char) 0 : (char) 1 : c)) {
                if (c != 0) {
                    measuredWidth = 0.0f;
                    abs = 1.0f;
                } else {
                    measuredWidth = lraVarArr[0].getMeasuredWidth();
                    abs = 0.0f;
                }
                gqaVar.setTranslationX(measuredWidth);
            } else {
                gqaVar.setTranslationX(lraVarArr[c ^ 1].getTranslationX());
                abs = 1.0f - (Math.abs(gqaVar.getTranslationX()) / gqaVar.getMeasuredWidth());
            }
            float f2 = 0.0f;
            for (int i = 0; i < lraVarArr.length; i++) {
                if (lraVarArr[i].getVisibility() == 0) {
                    kqa kqaVar = lraVarArr[i].h;
                    View childAt = kqaVar.getChildCount() == 0 ? null : kqaVar.getChildAt(0);
                    f2 += Utilities.l(1.0f - (lraVarArr[i].getTranslationX() / lraVarArr[i].getMeasuredWidth())) * (lraVarArr[i].e() ? Math.max(-nm.M(48.0f), lraVarArr[i].d() - kqaVar.getPaddingTop()) : (childAt == null ? -1 : RecyclerView.U(childAt)) == 0 ? childAt.getY() - kqaVar.getPaddingTop() : kqaVar.getChildCount() == 0 ? 0.0f : -nm.M(48.0f));
                }
            }
            float l = Utilities.l(1.0f - ((-f2) / nm.O(48.0f)));
            float V1 = nm.V1(0.9f, 1.0f, l);
            gqaVar.setAlpha(l);
            gqaVar.setScaleX(V1);
            gqaVar.setScaleY(V1);
            gqaVar.setTranslationY(this.B1 + f2);
            f = abs;
        }
        dn3 dn3Var = this.G0;
        if (dn3Var != null) {
            dn3Var.setTranslationY(this.B1);
        }
        if (this.L1 != f) {
            this.L1 = f;
            invalidate();
        }
    }

    public final void C0(int i, int i3, int i4, boolean z) {
        w();
        dsa[] dsaVarArr = this.i1;
        dsaVarArr[i].a.clear();
        dsaVarArr[i].b[0].clear();
        dsaVarArr[i].b[1].clear();
        dsa dsaVar = dsaVarArr[i];
        dsaVar.j[0] = i3;
        dsaVar.i[0] = false;
        dsaVar.l = false;
        dsaVar.m = i4;
        dsaVar.n = (dsaVar.c() - i4) - 1;
        dsa dsaVar2 = dsaVarArr[i];
        if (dsaVar2.n < 0) {
            dsaVar2.n = 0;
        }
        dsaVar2.k = i3;
        dsaVar2.o = true;
        dsaVar2.g = false;
        dsaVar2.p++;
        lra R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (!z) {
            return;
        }
        w();
        int i5 = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i5 >= lraVarArr.length) {
                return;
            }
            lra lraVar = lraVarArr[i5];
            if (lraVar.y == i) {
                lraVar.s.g1(Math.min(dsaVarArr[i].c() - 1, dsaVarArr[i].m), 0);
            }
            i5++;
        }
    }

    public final lsa C1(int i) {
        msa B1;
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
        lra[] lraVarArr = this.b0;
        if (!z) {
            if (Math.abs(lraVarArr[1].getTranslationX()) < 1.0f) {
                lraVarArr[0].setTranslationX(r0.getMeasuredWidth() * (this.a1 ? -1 : 1));
                lraVarArr[1].setTranslationX(0.0f);
                animatorSet = this.Y0;
                if (animatorSet != null) {
                }
                this.Z0 = false;
            }
            a1(getTabProgress());
            return this.Z0;
        }
        if (Math.abs(lraVarArr[0].getTranslationX()) < 1.0f) {
            lraVarArr[0].setTranslationX(0.0f);
            lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth() * (this.a1 ? 1 : -1));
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
        getStoriesController().q(this.c1, str, new aqa(this, (byte) 0));
    }

    public final int D1(gh9 gh9Var) {
        if (gh9Var == this.S) {
            return 8;
        }
        if (gh9Var == this.T) {
            return 9;
        }
        for (msa msaVar : this.b2.values()) {
            if (msaVar.c == gh9Var) {
                return msaVar.a;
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
        dqa dqaVar = this.N;
        if (dqaVar != null) {
            dqaVar.h();
            dqaVar.j();
        }
        s1(false);
        P1(z);
        zra zraVar = this.K;
        if (zraVar != null) {
            zraVar.x.clear();
        }
        return true;
    }

    public final void E0(TL_stories.StoryItem storyItem, qfb qfbVar) {
        getStoriesController().b(qfbVar.a, this.c1, storyItem);
        nm.i3(new t8a((Object) this, (Object) qfbVar, (byte) 17), 100L);
    }

    public final void E1(boolean z) {
        lra[] lraVarArr;
        lra[] lraVarArr2;
        r7 r7Var;
        uh9 uh9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        uh9 uh9Var2;
        int i;
        int i3;
        int i4;
        boolean z5;
        uh9 uh9Var3;
        int i5;
        int i6;
        boolean z6;
        uh9 uh9Var4;
        w();
        eqa eqaVar = this.O;
        if (eqaVar != null) {
            eqaVar.j();
        }
        int i7 = 0;
        while (true) {
            lraVarArr = this.b0;
            if (i7 >= lraVarArr.length) {
                break;
            }
            lraVarArr[i7].h.I0();
            i7++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lraVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = nm.M(P0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        gh9 adapter = lraVarArr[z ? 1 : 0].h.getAdapter();
        gh9 gh9Var = this.S;
        n16 n16Var = this.R;
        if (adapter == gh9Var) {
            n16Var.h(null);
        }
        boolean z7 = this.M0;
        gva gvaVar = this.f;
        fra fraVar = this.s1;
        a aVar = this.e;
        xra xraVar = this.y;
        r7 r7Var2 = this.e0;
        int i8 = 100;
        if (z7 && this.L0) {
            lra lraVar = lraVarArr[z ? 1 : 0];
            if (lraVar.f == null) {
                lraVar.f = new uh9();
            }
            lra lraVar2 = lraVarArr[z ? 1 : 0];
            uh9 uh9Var5 = lraVar2.f;
            asa asaVar = this.L;
            jra jraVar = this.a0;
            mra mraVar = this.V;
            mra mraVar2 = this.W;
            mra mraVar3 = this.U;
            if (z) {
                int i9 = lraVar2.y;
                if (i9 != 0) {
                    uh9Var4 = uh9Var5;
                    if (i9 != 2 && i9 != 5 && i9 != 6 && (i9 != 7 || fraVar.f0())) {
                        String obj = r7Var2 != null ? r7Var2.getSearchField().getText().toString() : "";
                        int i10 = lraVarArr[z ? 1 : 0].y;
                        if (i10 == 1) {
                            if (mraVar3 != null) {
                                mraVar3.G(obj, false);
                                if (adapter != mraVar3) {
                                    k1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(mraVar3);
                                }
                            }
                        } else if (i10 == 3) {
                            if (mraVar2 != null) {
                                mraVar2.G(obj, false);
                                if (adapter != mraVar2) {
                                    k1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(mraVar2);
                                }
                            }
                        } else if (i10 == 4) {
                            if (mraVar != null) {
                                mraVar.G(obj, false);
                                if (adapter != mraVar) {
                                    k1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(mraVar);
                                }
                            }
                        } else if (i10 == 7) {
                            if (jraVar != null) {
                                jraVar.F(obj, false);
                                if (adapter != jraVar) {
                                    k1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(jraVar);
                                }
                            }
                        } else if (i10 == 11) {
                            if (asaVar != null) {
                                asaVar.E(this.N0, obj);
                                if (adapter != asaVar) {
                                    k1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(asaVar);
                                }
                            }
                        } else if (i10 == 15 && xraVar != null && adapter != xraVar) {
                            k1(adapter);
                            kqa kqaVar = lraVarArr[z ? 1 : 0].h;
                            xraVar.r = kqaVar;
                            kqaVar.setAdapter(xraVar);
                        }
                    }
                }
                this.M0 = false;
                dt1 dt1Var = this.A0;
                if (dt1Var != null) {
                    dt1Var.g(false);
                }
                this.L0 = false;
                E1(true);
                return;
            }
            uh9Var4 = uh9Var5;
            if (lraVar2.h != null) {
                int i11 = lraVar2.y;
                if (i11 == 1) {
                    if (adapter != mraVar3) {
                        k1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(mraVar3);
                    }
                    mraVar3.f();
                } else if (i11 == 3) {
                    if (adapter != mraVar2) {
                        k1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(mraVar2);
                    }
                    mraVar2.f();
                } else if (i11 == 4) {
                    if (adapter != mraVar) {
                        k1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(mraVar);
                    }
                    mraVar.f();
                } else if (i11 == 7) {
                    if (adapter != jraVar) {
                        k1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(jraVar);
                    }
                    jraVar.f();
                } else if (i11 == 11) {
                    if (adapter != asaVar) {
                        k1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(asaVar);
                    }
                    asaVar.f();
                }
            }
            lraVarArr2 = lraVarArr;
            r7Var = r7Var2;
            uh9Var3 = uh9Var4;
            i = 4;
            z4 = false;
            z5 = false;
            i4 = 8;
        } else {
            lra lraVar3 = lraVarArr[z ? 1 : 0];
            if (lraVar3.e == null) {
                lraVar3.e = new uh9();
            }
            lra lraVar4 = lraVarArr[z ? 1 : 0];
            uh9 uh9Var6 = lraVar4.e;
            lraVar4.h.setPinnedHeaderShadowDrawable(null);
            int i12 = lraVarArr[z ? 1 : 0].y;
            if (i12 == 8 || A0(i12)) {
                layoutParams.topMargin = nm.M(P0());
            }
            kqa kqaVar2 = lraVarArr[z ? 1 : 0].h;
            int paddingLeft = kqaVar2.getPaddingLeft();
            lra lraVar5 = lraVarArr[z ? 1 : 0];
            lraVarArr2 = lraVarArr;
            kqa kqaVar3 = lraVar5.h;
            int V = V(lraVar5.y);
            kqaVar3.k3 = V;
            int paddingRight = lraVarArr2[z ? 1 : 0].h.getPaddingRight();
            kqa kqaVar4 = lraVarArr2[z ? 1 : 0].h;
            int U = U(z0());
            kqaVar4.l3 = U;
            kqaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i13 = lraVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            gh9 gh9Var2 = this.s;
            era eraVar = this.I;
            zra zraVar = this.K;
            View view = this.N;
            zqa zqaVar = this.M;
            r7Var = r7Var2;
            dsa[] dsaVarArr = this.i1;
            if (i13 == 0) {
                gh9 gh9Var3 = this.n;
                if (adapter != gh9Var3) {
                    k1(adapter);
                    lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var3);
                }
                int i14 = -nm.M(1.0f);
                layoutParams.rightMargin = i14;
                layoutParams.leftMargin = i14;
                dsa dsaVar = dsaVarArr[0];
                boolean z8 = dsaVar.h && !dsaVar.e.isEmpty();
                i8 = iArr[0];
                lraVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                uh9Var = dsaVarArr[0].t;
                z4 = z8;
                z2 = false;
            } else {
                if (i13 == 1) {
                    dsa dsaVar2 = dsaVarArr[1];
                    z3 = dsaVar2.h && !dsaVar2.e.isEmpty();
                    if (adapter != gh9Var2) {
                        k1(adapter);
                        lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var2);
                    }
                } else if (i13 == 2) {
                    dsa dsaVar3 = dsaVarArr[2];
                    z3 = dsaVar3.h && !dsaVar3.e.isEmpty();
                    gh9 gh9Var4 = this.w;
                    if (adapter != gh9Var4) {
                        k1(adapter);
                        lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var4);
                    }
                } else {
                    if (i13 == 3) {
                        gh9 gh9Var5 = this.r;
                        if (adapter != gh9Var5) {
                            k1(adapter);
                            lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var5);
                        }
                    } else if (i13 == 4) {
                        dsa dsaVar4 = dsaVarArr[4];
                        z3 = dsaVar4.h && !dsaVar4.e.isEmpty();
                        gh9 gh9Var6 = this.x;
                        if (adapter != gh9Var6) {
                            k1(adapter);
                            lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var6);
                        }
                    } else {
                        if (i13 == 5) {
                            gh9 gh9Var7 = this.H;
                            if (adapter != gh9Var7) {
                                k1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var7);
                            }
                        } else if (i13 == 15) {
                            if (adapter != xraVar) {
                                k1(adapter);
                                kqa kqaVar5 = lraVarArr2[z ? 1 : 0].h;
                                xraVar.r = kqaVar5;
                                kqaVar5.setAdapter(xraVar);
                            }
                        } else if (i13 == 6) {
                            if (adapter != eraVar) {
                                k1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(eraVar);
                            }
                        } else if (i13 == 7) {
                            gh9 gh9Var8 = this.Q;
                            if (adapter != gh9Var8) {
                                k1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var8);
                            }
                        } else if (n0(i13)) {
                            gh9 C1 = C1(lraVarArr2[z ? 1 : 0].y);
                            if (adapter != C1) {
                                k1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(C1);
                                lraVarArr2[z ? 1 : 0].h.getClass();
                            }
                            lra lraVar6 = lraVarArr2[z ? 1 : 0];
                            if (lraVar6.y != 9) {
                                n16Var.h(lraVar6.h);
                            }
                            i8 = iArr[1];
                        } else {
                            int i15 = lraVarArr2[z ? 1 : 0].y;
                            if (i15 == 10) {
                                gh9 gh9Var9 = this.J;
                                if (adapter != gh9Var9) {
                                    k1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var9);
                                }
                            } else if (i15 == 11) {
                                if (adapter != zraVar) {
                                    k1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(zraVar);
                                    n16 n16Var2 = zraVar.w;
                                    kqa kqaVar6 = lraVarArr2[z ? 1 : 0].h;
                                    zraVar.s = kqaVar6;
                                    n16Var2.h(kqaVar6);
                                }
                                uh9Var = zraVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i15 == 12) {
                                if (adapter != null) {
                                    k1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (zqaVar.getParent() != lraVarArr2[z ? 1 : 0]) {
                                    nm.F2(zqaVar);
                                    lraVarArr2[z ? 1 : 0].addView(zqaVar, euh.d(-1, -1.0f, ex7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
                                    r1(nm.M(56.0f) + this.S1, zqaVar);
                                }
                            } else if (i15 == 13) {
                                if (adapter != null) {
                                    k1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != lraVarArr2[z ? 1 : 0]) {
                                    nm.F2(view);
                                    lraVarArr2[z ? 1 : 0].addView(view);
                                    r1(this.S1, view);
                                }
                            } else if (i15 == 14) {
                                if (adapter != null) {
                                    k1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (eqaVar != null && eqaVar.getParent() != lraVarArr2[z ? 1 : 0]) {
                                    nm.F2(eqaVar);
                                    lraVarArr2[z ? 1 : 0].addView(eqaVar);
                                    lraVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        uh9Var = uh9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    uh9Var = uh9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                uh9Var = uh9Var6;
                z2 = true;
            }
            O1(lraVarArr2[z ? 1 : 0]);
            if (z2) {
                lraVarArr2[z ? 1 : 0].h.setSections(false);
                uh9Var2 = uh9Var;
            } else {
                kqa kqaVar7 = lraVarArr2[z ? 1 : 0].h;
                kqaVar7.getClass();
                uh9Var2 = uh9Var;
                ane.l(kqaVar7, 20, yle.c6, kqaVar7.r2);
                kqaVar7.X2 = false;
                kqaVar7.L2 = null;
                kqaVar7.M2 = null;
                kqaVar7.P2 = 0.0f;
                kqaVar7.Q2 = null;
                kqaVar7.R2 = null;
                kqaVar7.N2 = null;
                og9 og9Var = kqaVar7.K2;
                if (og9Var != null) {
                    kqaVar7.v0(og9Var);
                    kqaVar7.K2 = null;
                }
                vl0 vl0Var = kqaVar7.V2;
                if (vl0Var != null) {
                    kqaVar7.v0(vl0Var);
                    kqaVar7.V2 = null;
                }
            }
            N1(lraVarArr2[z ? 1 : 0]);
            lra lraVar7 = lraVarArr2[z ? 1 : 0];
            int i16 = lraVar7.y;
            kqa kqaVar8 = lraVar7.h;
            if (i16 == 11) {
                kqaVar8.setItemAnimator(lraVar7.d);
            } else {
                kqaVar8.setItemAnimator(null);
                if (zraVar != null && lraVarArr2[z ? 1 : 0].h == zraVar.s) {
                    n16 n16Var3 = zraVar.w;
                    zraVar.s = null;
                    n16Var3.h(null);
                }
            }
            if (zqaVar != null && lraVarArr2[z ? 1 : 0].y != 12 && zqaVar.getParent() == lraVarArr2[z ? 1 : 0]) {
                zqaVar.a.onRemoveFromParent();
                lraVarArr2[z ? 1 : 0].removeView(zqaVar);
            }
            if (view != null && lraVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                lra lraVar8 = lraVarArr2[z ? 1 : 0];
                if (parent == lraVar8) {
                    lraVar8.removeView(view);
                }
            }
            if (eqaVar != null && lraVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = eqaVar.getParent();
                lra lraVar9 = lraVarArr2[z ? 1 : 0];
                if (parent2 == lraVar9) {
                    lraVar9.removeView(eqaVar);
                }
            }
            int i17 = lraVarArr2[z ? 1 : 0].y;
            if (i17 == 0 || i17 == 11 || n0(i17) || (i5 = lraVarArr2[z ? 1 : 0].y) == 2 || i5 == 5 || i5 == 6 || ((i5 == 7 && !fraVar.f0()) || (i6 = lraVarArr2[z ? 1 : 0].y) == 10 || i6 == 13 || i6 == 14)) {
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
                    if (!(gvaVar != null ? gvaVar.Q : aVar.r0)) {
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
            int i18 = lraVarArr2[z ? 1 : 0].y;
            if (i18 == 6) {
                if (!eraVar.e && !eraVar.h && eraVar.d.isEmpty()) {
                    eraVar.E(0L);
                }
            } else if (i18 != 7) {
                if (n0(i18)) {
                    lsa C12 = C1(lraVarArr2[z ? 1 : 0].y);
                    if (C12 != null) {
                        pfb pfbVar = C12.s;
                        C12.Q();
                        lraVarArr2[z ? 1 : 0].r.e(pfbVar != null && (pfbVar.k() || (g0() && pfbVar.g() > 0)), z);
                        z4 = (pfbVar == null || pfbVar.g() <= 0 || x0()) ? false : true;
                    }
                } else {
                    int i19 = lraVarArr2[z ? 1 : 0].y;
                    if (i19 != 10 && i19 != 11 && i19 != 12 && i19 != 13 && i19 != 14) {
                        if (i19 == 15) {
                            i19 = 8;
                        }
                        dsa dsaVar5 = dsaVarArr[i19];
                        if (!dsaVar5.g && !dsaVar5.i[0] && dsaVar5.a.isEmpty()) {
                            dsaVarArr[i19].g = true;
                            gh9Var2.f();
                            if (i19 == 0) {
                                byte b = dsaVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar.getClassGuid(), dsaVarArr[i3].p, null, null);
                            }
                            i3 = i19;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar2.getClassGuid(), dsaVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i20 = lraVarArr2[z ? 1 : 0].y;
            if (i20 == 8 || A0(i20)) {
                lra lraVar10 = lraVarArr2[z ? 1 : 0];
                p42 p42Var = lraVar10.r;
                boolean A0 = A0(lraVar10.y);
                int z1 = z1(lraVarArr2[z ? 1 : 0].y);
                cg0 cg0Var = p42Var.b;
                w61 w61Var = p42Var.f;
                cg0Var.setVisibility((A0 || y0() || p0()) ? 8 : 0);
                if (A0) {
                    w61Var.setVisibility(0);
                    w61Var.h(fj6.M0(2131744225, null), false);
                    i4 = 8;
                } else if (y0()) {
                    i4 = 8;
                    w61Var.setVisibility(8);
                } else {
                    i4 = 8;
                    p42Var.setStickerType(11);
                    w61Var.setVisibility(!x0() ? 0 : 8);
                    w61Var.h(g(), false);
                }
                qza qzaVar = p42Var.d;
                if (A0) {
                    qzaVar.setText(fj6.M0(2131744203, null));
                    p42Var.e.setText(fj6.M0(2131744204, null));
                } else {
                    qzaVar.setText(fj6.M0(!x0() ? z0() ? 2131747712 : 2131747683 : 2131747740, null));
                    p42Var.e.setText(z0() ? fj6.M0(2131747684, null) : "");
                }
                w61Var.setOnClickListener(new t39(this, A0, z1, (byte) 1));
            } else {
                lra lraVar11 = lraVarArr2[z ? 1 : 0];
                if (lraVar11.y == 9) {
                    if (y0()) {
                        lraVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        lraVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        lraVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        lraVarArr2[z ? 1 : 0].r.setStickerType(11);
                        lraVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        lraVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    lraVarArr2[z ? 1 : 0].r.d.setText(fj6.M0(2131747782, null));
                    lraVarArr2[z ? 1 : 0].r.e.setText(z0() ? fj6.M0(2131747783, null) : "");
                    lraVarArr2[z ? 1 : 0].r.f.setOnClickListener(new ipa(this, (byte) 2));
                    i4 = 8;
                } else {
                    lraVar11.r.b.setVisibility(0);
                    lraVarArr2[z ? 1 : 0].r.setStickerType(1);
                    lraVarArr2[z ? 1 : 0].r.d.setText(fj6.M0(2131747703, null));
                    lraVarArr2[z ? 1 : 0].r.e.setText(fj6.M0(2131745336, null));
                    i4 = 8;
                    lraVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            }
            z5 = false;
            lraVarArr2[z ? 1 : 0].h.setVisibility(0);
            uh9Var3 = uh9Var2;
        }
        int i21 = i8;
        lra lraVar12 = lraVarArr2[z ? 1 : 0];
        lraVar12.b = z4;
        I1(lraVar12, z5);
        lraVarArr2[z ? 1 : 0].s.x1(i21);
        lraVarArr2[z ? 1 : 0].h.e0();
        if (uh9Var3 != null) {
            lraVarArr2[z ? 1 : 0].h.setRecycledViewPool(uh9Var3);
        }
        if (this.o0 == 2) {
            if (gvaVar != null ? gvaVar.Q : aVar.r0) {
                this.q0 = true;
                if (gvaVar != null) {
                    gvaVar.y(true);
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
        gva gvaVar = this.f;
        if (gvaVar != null) {
            r7Var = gvaVar.B().a(i, i3);
        } else {
            int i4 = yle.t8;
            int e0 = e0(i4);
            int i5 = yle.s8;
            r7 r7Var2 = new r7(context, null, e0, e0(i5), false, null);
            r7Var2.setIcon(i3);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(r7Var2, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
            this.E0.add(r7Var2);
            lc9 iconView = r7Var2.getIconView();
            ule uleVar = this.u1;
            if (iconView != null) {
                ane.s(r7Var2.getIconView(), i5, uleVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                wme M = ane.M(i4);
                r7Var2.setBackground(background);
                ane.j(r7Var2, background, null, M, uleVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new jb(this, i, (byte) 7));
        return r7Var;
    }

    public final /* synthetic */ void F0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.c1, str, new yn9(this, storyItem, (byte) 10));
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

    public final void G0(HashSet hashSet, TL_stories.StoryItem storyItem, h16 h16Var, qfb qfbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(qfbVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(qfbVar.a, j, storyItem);
            a0 = fj6.a0(null, null, 2131744151, qfbVar.b);
        } else {
            xfb storiesController = getStoriesController();
            int i = qfbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = fj6.a0(null, null, 2131743910, qfbVar.b);
        }
        v41.b0(this.k1).Q(R.raw.contact_check, 36, nm.X2(a0)).j();
        h16Var.v();
    }

    public final void G1() {
        if (this.f == null) {
            try {
                int e0 = e0(yle.s8);
                int e02 = e0(yle.t8);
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
                            yle.G1(r7Var.getBackground(), e02, true);
                        }
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final sqa H(Context context) {
        sqa sqaVar = new sqa(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            sqaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        sqaVar.f0 = (short) 320;
        int i3 = yle.oi;
        int i4 = yle.ni;
        sqaVar.P = i3;
        sqaVar.Q = i4;
        sqaVar.updateColors();
        sqaVar.setUseMinimalWidth(true);
        sqaVar.setDelegate(new v87((Object) this, (byte) 26));
        return sqaVar;
    }

    public final /* synthetic */ void H0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.c1, storyItem);
    }

    public final void H1() {
        kqa kqaVar;
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i >= lraVarArr.length) {
                isa isaVar = this.n;
                if (isaVar != null) {
                    isaVar.f();
                }
                bsa bsaVar = this.s;
                if (bsaVar != null) {
                    bsaVar.f();
                }
                bsa bsaVar2 = this.w;
                if (bsaVar2 != null) {
                    bsaVar2.f();
                }
                csa csaVar = this.r;
                if (csaVar != null) {
                    csaVar.X(false);
                }
                bsa bsaVar3 = this.x;
                if (bsaVar3 != null) {
                    bsaVar3.f();
                }
                xra xraVar = this.y;
                if (xraVar != null) {
                    xraVar.f();
                }
                gra graVar = this.H;
                if (graVar != null) {
                    graVar.f();
                }
                ara araVar = this.S;
                if (araVar != null) {
                    araVar.f();
                }
                Iterator it = this.b2.values().iterator();
                while (it.hasNext()) {
                    ((msa) it.next()).c.f();
                }
                return;
            }
            lra lraVar = lraVarArr[i];
            if (lraVar != null && (kqaVar = lraVar.h) != null && kqaVar.g0()) {
                post(new jpa(this, (byte) 13));
                return;
            }
            i++;
        }
    }

    public boolean I() {
        return this instanceof hl5;
    }

    public final void I0(int i, TL_stories.StoryItem storyItem, String str) {
        n19 n19Var = new n19((Object) this, i, (Object) storyItem, (byte) 10);
        xfb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.c1, arrayList);
        v41.b0(this.k1).K(R.raw.chats_archived, nm.X2(fj6.G(1, "StoryRemovedFromAlbumTitle", str)), fj6.M0(2131743300, null), n19Var).j();
    }

    public final void I1(lra lraVar, boolean z) {
        boolean z2 = lraVar.b && this.a && !lraVar.e();
        jg9 fastScroll = lraVar.h.getFastScroll();
        ObjectAnimator objectAnimator = lraVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            lraVar.c.cancel();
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, (Property<jg9, Float>) property, fastScroll.getAlpha(), 0.0f);
                ofFloat.addListener(new wl4(fastScroll));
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
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, (Property<jg9, Float>) property, fastScroll.getAlpha(), 1.0f);
            lraVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.setTag(r1);
        }
    }

    public final void J() {
        eqa eqaVar = this.O;
        if (eqaVar != null && eqaVar.h()) {
            i49 currentPage = eqaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            eqaVar.m(false, false);
        }
        gqa gqaVar = this.P;
        if (gqaVar == null || !gqaVar.f) {
            return;
        }
        x1(false);
    }

    public final /* synthetic */ void J0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        v41.b0(this.k1).G(R.raw.chats_archived, 5000, fj6.G(1, "StoryArchived", new Object[0])).j();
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
                int i = yle.t8;
                qw9 d0 = yle.d0(e0(i), 5, -1);
                wme M = ane.M(i);
                r7Var.setBackground(d0);
                ane.j(r7Var, d0, null, M, this.u1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        lra[] lraVarArr = this.b0;
        motionEvent.offsetLocation(x - lraVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - lraVarArr[0].getY()) - lraVarArr[0].h.getFastScroll().getY());
        return lraVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final /* synthetic */ void K0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void K1() {
        eqa eqaVar = this.O;
        if (eqaVar != null) {
            int M = nm.M(48.0f) + this.S1;
            dn3 dn3Var = this.G0;
            eqaVar.setPaddingTop(M + (dn3Var != null ? (int) dn3Var.c(nm.M(7.0f)) : 0));
        }
    }

    public final boolean L(int i) {
        dsa[] dsaVarArr = this.j1.n;
        if (dsaVarArr == null) {
            return false;
        }
        dsa[] dsaVarArr2 = this.i1;
        if (i == 0) {
            dsa dsaVar = dsaVarArr2[i];
            if (!dsaVar.h) {
                int[] iArr = dsaVar.f;
                int[] iArr2 = dsaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = dsaVarArr2[i].f;
            int[] iArr4 = dsaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        dsaVarArr2[i].a.addAll(dsaVarArr[i].a);
        dsaVarArr2[i].c.addAll(dsaVarArr[i].c);
        for (Map.Entry entry : dsaVarArr[i].d.entrySet()) {
            dsaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            dsaVarArr2[i].b[i3] = dsaVarArr[i].b[i3].clone();
            dsa dsaVar2 = dsaVarArr2[i];
            int[] iArr5 = dsaVar2.j;
            dsa dsaVar3 = dsaVarArr[i];
            iArr5[i3] = dsaVar3.j[i3];
            dsaVar2.i[i3] = dsaVar3.i[i3];
        }
        dsaVarArr2[i].e.addAll(dsaVarArr[i].e);
        return !dsaVarArr[i].a.isEmpty();
    }

    public final void L0(int i, long j) {
        lfb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        qfb qfbVar = (qfb) A.h.remove(c);
        zce zceVar = new zce();
        zceVar.peer = mk7.w1(i3).n1(A.b);
        zceVar.album_id = qfbVar.a;
        ConnectionsManager.getInstance(i3).sendRequest(zceVar, null);
        A.g(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final boolean M(int i, ora oraVar) {
        final ?? r15;
        ora oraVar2;
        ora oraVar3;
        pfb pfbVar;
        bxb O0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        dqa dqaVar;
        dqa dqaVar2;
        ?? r11;
        byte b;
        String str;
        a8 a8Var;
        boolean z;
        ora oraVar4;
        a8 a8Var2;
        a8 a8Var3;
        msa B1;
        boolean n0 = n0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        mk7 w1 = mk7.w1(currentAccount);
        long j = this.c1;
        k2d b2 = w1.b2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        byte b3 = 3;
        byte b4 = 2;
        final byte b5 = 0;
        if (A0(i) && h && (B1 = B1(i)) != null) {
            int i3 = B1.b;
            oraVar.X0(R.drawable.menu_add_stories, new npa(this, i3, b5), fj6.M0(2131744218, null), false, true);
            h(oraVar, eVar, this.c1, i3);
            oraVar.X0(R.drawable.tabs_reorder, new npa(this, i3, b4), fj6.M0(2131744210, null), false, true);
            oraVar.X0(R.drawable.msg_delete, new npa(this, i3, b3), fj6.M0(2131744216, null), true, true);
            oraVar.o0();
            i(oraVar);
            return true;
        }
        byte b6 = 11;
        byte b7 = 8;
        if (i == 14) {
            eqa eqaVar = this.O;
            if (eqaVar != null) {
                i49 currentPage = eqaVar.getCurrentPage();
                y6b y6bVar = currentPage == null ? null : currentPage.e;
                if (y6bVar != null) {
                    long j3 = eqaVar.c;
                    int i4 = eqaVar.b;
                    boolean w = j3 == t9f.h(i4).e() ? true : j3 >= 0 ? false : qe2.w(5, mk7.w1(i4).O0(Long.valueOf(-j3)));
                    Runnable[] runnableArr = new Runnable[1];
                    if (y6bVar.c) {
                        str = 0;
                        a8Var = null;
                        z = false;
                    } else {
                        str = 0;
                        a8Var = oraVar.X0(R.drawable.menu_sort_value, new t8a((Object) y6bVar, (Object) runnableArr, (byte) 16), fj6.M0(2131750075, null), false, false);
                        z = true;
                    }
                    if (eqaVar.b()) {
                        oraVar.X0(R.drawable.menu_folder_add, new jpa(this, b6), fj6.M0(2131749976, str), false, true);
                        z = true;
                    }
                    if (eqaVar.e.h()) {
                        if (!y6bVar.i().isEmpty() || currentPage.d) {
                            oraVar.X0(R.drawable.tabs_reorder, new jpa(this, (byte) 12), fj6.M0(2131749910, str), false, true);
                            oraVar4 = oraVar;
                        } else {
                            oraVar4 = oraVar;
                        }
                        z = true;
                    } else {
                        oraVar4 = oraVar;
                    }
                    if (z) {
                        oraVar4.o0();
                    }
                    a8 q0 = oraVar4.q0(fj6.M0(2131750073, str));
                    a8 q02 = oraVar4.q0(fj6.M0(2131750077, str));
                    a8 q03 = oraVar4.q0(fj6.M0(2131750072, str));
                    a8 q04 = oraVar4.q0(fj6.M0(2131750074, str));
                    if (w) {
                        oraVar4.o0();
                        a8 q05 = oraVar4.q0(fj6.M0(2131750079, str));
                        a8Var3 = oraVar4.q0(fj6.M0(2131750078, str));
                        a8Var2 = q05;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    y6b y6bVar2 = y6bVar;
                    bca bcaVar = new bca(a8Var, y6bVar2, q0, q02, q03, q04, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = bcaVar;
                    bcaVar.run();
                    l49.l(q0, y6bVar2, runnableArr[0], 1);
                    l49.l(q02, y6bVar2, runnableArr[0], 2);
                    l49.l(q03, y6bVar2, runnableArr[0], 4);
                    l49.l(q04, y6bVar2, runnableArr[0], 8);
                    if (w) {
                        l49.l(a8Var4, y6bVar2, runnableArr[0], 256);
                        l49.l(a8Var5, y6bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        }
        if (i != 13 || b2 == null || !b2.bot || !b2.bot_has_main_app || !b2.bot_can_edit || (dqaVar = this.N) == null) {
            if (i == 11) {
                oraVar.X0(R.drawable.msg_discussion, new jpa(this, b7), fj6.M0(2131745393, null), false, true);
                oraVar.o0();
                oraVar.X0(R.drawable.msg_home, new jpa(this, (byte) 9), fj6.M0(2131754383, null), false, true);
                oraVar.X0(R.drawable.msg_delete, new jpa(this, (byte) 10), fj6.M0(2131751513, null), false, true);
                return true;
            }
            if ((i == 8 || A0(i)) && h) {
                r15 = 1;
                oraVar2 = oraVar;
                oraVar2.X0(R.drawable.menu_album_add, new jpa(this, b4), fj6.M0(2131744227, null), false, true);
                oraVar2.o0();
            } else {
                oraVar2 = oraVar;
                r15 = 1;
            }
            i(oraVar2);
            if (gj3.B(j)) {
                return r15;
            }
            if (b2 != null && b2.bot) {
                return r15;
            }
            oraVar2.X0(R.drawable.msg_calendar2, new npa(this, i, r15), fj6.M0(2131752585, null), false, true);
            if (this.W0 == null || z0() || (O0 = mk7.w1(currentAccount).O0(Long.valueOf(this.W0.id))) == null || (tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.edit_stories) {
                oraVar3 = oraVar;
            } else {
                oraVar3 = oraVar;
                oraVar3.X0(R.drawable.msg_archive, new jpa(this, (byte) 3), fj6.M0(2131747342, null), false, true);
            }
            dsa[] dsaVarArr = this.i1;
            if (!n0) {
                dsa dsaVar = dsaVarArr[0];
                if (!dsaVar.s || !dsaVar.r) {
                    boolean[] zArr = dsaVar.i;
                    if (zArr[0] && zArr[r15] && dsaVar.l) {
                        return r15;
                    }
                }
            }
            oraVar3.o0();
            final a8 q06 = oraVar3.q0(fj6.M0(2131748259, null));
            final a8 q07 = oraVar3.q0(fj6.M0(2131748258, null));
            if (!n0) {
                byte b8 = dsaVarArr[0].q;
                q06.setChecked((b8 == 0 || b8 == r15) ? r15 : false);
                byte b9 = dsaVarArr[0].q;
                q07.setChecked((b9 == 0 || b9 == 2) ? r15 : false);
                q06.setOnClickListener(new View.OnClickListener(this) { // from class: ppa
                    public final /* synthetic */ nsa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = b5;
                        final a8 a8Var6 = q07;
                        final a8 a8Var7 = q06;
                        final nsa nsaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                nsaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: spa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b12 = b11;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        nsa nsaVar2 = nsaVar;
                                        switch (b12) {
                                            case 0:
                                                nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                nsaVar2.y();
                                                break;
                                            default:
                                                nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                nsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                nsaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: spa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        nsa nsaVar2 = nsaVar;
                                        switch (b122) {
                                            case 0:
                                                nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                nsaVar2.y();
                                                break;
                                            default:
                                                nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                nsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                q07.setOnClickListener(new View.OnClickListener(this) { // from class: ppa
                    public final /* synthetic */ nsa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b10 = r15;
                        final a8 a8Var6 = q06;
                        final a8 a8Var7 = q07;
                        final nsa nsaVar = this.b;
                        switch (b10) {
                            case 0:
                                final byte b11 = 0;
                                nsaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: spa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b11;
                                        a8 a8Var8 = a8Var6;
                                        a8 a8Var9 = a8Var7;
                                        nsa nsaVar2 = nsaVar;
                                        switch (b122) {
                                            case 0:
                                                nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                nsaVar2.y();
                                                break;
                                            default:
                                                nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                nsaVar2.y();
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b12 = 1;
                                nsaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: spa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b12;
                                        a8 a8Var8 = a8Var7;
                                        a8 a8Var9 = a8Var6;
                                        nsa nsaVar2 = nsaVar;
                                        switch (b122) {
                                            case 0:
                                                nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 2;
                                                nsaVar2.y();
                                                break;
                                            default:
                                                nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 0 : (byte) 1;
                                                nsaVar2.y();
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
            final lsa C1 = C1(i);
            if (C1 != null && (pfbVar = C1.s) != null) {
                q06.setChecked(pfbVar.n);
                q07.setChecked(C1.s.o);
            }
            final byte b10 = 0;
            q06.setOnClickListener(new View.OnClickListener(this) { // from class: opa
                public final /* synthetic */ nsa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b11 = b10;
                    final lsa lsaVar = C1;
                    final a8 a8Var6 = q07;
                    final a8 a8Var7 = q06;
                    nsa nsaVar = this.b;
                    switch (b11) {
                        case 0:
                            final byte b12 = 0;
                            nsaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: qpa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    pfb pfbVar2;
                                    pfb pfbVar3;
                                    byte b13 = b12;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    lsa lsaVar2 = lsaVar;
                                    switch (b13) {
                                        case 0:
                                            if (lsaVar2 != null && (pfbVar2 = lsaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                pfbVar2.n = z2;
                                                pfbVar2.o = z3;
                                                pfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (lsaVar2 != null && (pfbVar3 = lsaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                pfbVar3.n = z4;
                                                pfbVar3.o = z5;
                                                pfbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 1;
                            nsaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: qpa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    pfb pfbVar2;
                                    pfb pfbVar3;
                                    byte b132 = b13;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    lsa lsaVar2 = lsaVar;
                                    switch (b132) {
                                        case 0:
                                            if (lsaVar2 != null && (pfbVar2 = lsaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                pfbVar2.n = z2;
                                                pfbVar2.o = z3;
                                                pfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (lsaVar2 != null && (pfbVar3 = lsaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                pfbVar3.n = z4;
                                                pfbVar3.o = z5;
                                                pfbVar3.d(true);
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
            q07.setOnClickListener(new View.OnClickListener(this) { // from class: opa
                public final /* synthetic */ nsa b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b112 = b11;
                    final lsa lsaVar = C1;
                    final a8 a8Var6 = q06;
                    final a8 a8Var7 = q07;
                    nsa nsaVar = this.b;
                    switch (b112) {
                        case 0:
                            final byte b12 = 0;
                            nsaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: qpa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    pfb pfbVar2;
                                    pfb pfbVar3;
                                    byte b132 = b12;
                                    a8 a8Var8 = a8Var6;
                                    a8 a8Var9 = a8Var7;
                                    lsa lsaVar2 = lsaVar;
                                    switch (b132) {
                                        case 0:
                                            if (lsaVar2 != null && (pfbVar2 = lsaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                pfbVar2.n = z2;
                                                pfbVar2.o = z3;
                                                pfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (lsaVar2 != null && (pfbVar3 = lsaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                pfbVar3.n = z4;
                                                pfbVar3.o = z5;
                                                pfbVar3.d(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b13 = 1;
                            nsaVar.F1(a8Var7, a8Var6, new Runnable() { // from class: qpa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    pfb pfbVar2;
                                    pfb pfbVar3;
                                    byte b132 = b13;
                                    a8 a8Var8 = a8Var7;
                                    a8 a8Var9 = a8Var6;
                                    lsa lsaVar2 = lsaVar;
                                    switch (b132) {
                                        case 0:
                                            if (lsaVar2 != null && (pfbVar2 = lsaVar2.s) != null) {
                                                boolean z2 = a8Var9.getCheckView().a.q;
                                                boolean z3 = a8Var8.getCheckView().a.q;
                                                pfbVar2.n = z2;
                                                pfbVar2.o = z3;
                                                pfbVar2.d(true);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (lsaVar2 != null && (pfbVar3 = lsaVar2.s) != null) {
                                                boolean z4 = a8Var9.getCheckView().a.q;
                                                boolean z5 = a8Var8.getCheckView().a.q;
                                                pfbVar3.n = z4;
                                                pfbVar3.o = z5;
                                                pfbVar3.d(true);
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
        int itemsCount = dqaVar.getItemsCount();
        if (itemsCount < eVar.getMessagesController().r4.K2.f()) {
            r11 = 0;
            dqaVar2 = dqaVar;
            b = 5;
            oraVar.X0(R.drawable.msg_addbot, new jpa(this, (byte) 4), fj6.M0(2131746248, null), false, true);
        } else {
            dqaVar2 = dqaVar;
            r11 = 0;
            b = 5;
        }
        if (itemsCount > 1 && !dqaVar2.d()) {
            oraVar.X0(R.drawable.tabs_reorder, new jpa(this, b), fj6.M0(2131746221, r11), false, true);
        }
        if (itemsCount > 0) {
            oraVar.X0(R.drawable.msg_select, new jpa(this, (byte) 6), fj6.M0(dqaVar2.d() ? 2131746219 : 2131746220, r11), false, true);
        }
        if (!TextUtils.isEmpty(dqaVar2.getCurrentLang())) {
            oraVar.X0(R.drawable.msg_delete, new jpa(this, (byte) 7), fj6.a0(r11, r11, 2131746222, h2f.H0(dqaVar2.getCurrentLang(), r11, r11)), true, true);
            return true;
        }
        return true;
    }

    public final void M0(int i, String str, long j) {
        lfb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((qfb) A.h.get(c)).b = str;
        zde zdeVar = new zde();
        zdeVar.peer = mk7.w1(i3).n1(A.b);
        zdeVar.album_id = i;
        zdeVar.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(zdeVar, null);
        A.g(true);
    }

    public final void M1(boolean z) {
        eqa eqaVar;
        gqa gqaVar;
        B(true, true);
        lc9 lc9Var = this.j0;
        if (lc9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((eqaVar = this.O) == null || !eqaVar.h()) && ((gqaVar = this.P) == null || !gqaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        lc9Var.setAlpha(f);
        if (z) {
            m(W(1.0f) > 0.5f);
        } else if (this.o0 == 2) {
            m(this.g0 > 0.1f);
        } else {
            m(this.f0 < 0.1f);
        }
    }

    public final void N(int i, ch9 ch9Var, boolean z) {
        pra praVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((xb6) ch9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    praVar = null;
                    break;
                } else {
                    if (K0 <= ((pra) arrayList.get(i3)).b) {
                        praVar = (pra) arrayList.get(i3);
                        break;
                    }
                    i3++;
                }
            }
            if (praVar == null) {
                praVar = (pra) h50.g(1, arrayList);
            }
            if (praVar != null) {
                C0(i, praVar.d, praVar.b + 1, z);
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
            dsa[] dsaVarArr = this.i1;
            if (dsaVarArr[i3].h && !z) {
                return;
            }
            long j3 = this.c1;
            if (gj3.B(j3)) {
                return;
            }
            dsaVarArr[i3].h = false;
            b3e b3eVar = new b3e();
            byte b = 2;
            if (i3 == 0) {
                byte b2 = dsaVarArr[i3].q;
                if (b2 == 1) {
                    b3eVar.filter = new zic();
                } else if (b2 == 2) {
                    b3eVar.filter = new djc();
                } else {
                    b3eVar.filter = new yic();
                }
            } else if (i3 == 1) {
                b3eVar.filter = new uic();
            } else if (i3 == 2) {
                b3eVar.filter = new bjc();
            } else {
                b3eVar.filter = new wic();
            }
            b3eVar.limit = 100;
            e eVar = this.k1;
            b3eVar.peer = eVar.getMessagesController().n1(j3);
            if (j != 0 && eVar.getUserConfig().e() == j3) {
                b3eVar.saved_peer_id = eVar.getMessagesController().n1(j);
            }
            ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(b3eVar, new jv6(this, dsaVarArr[i3].p, i3, b)), eVar.getClassGuid());
        }
    }

    public final void N1(lra lraVar) {
        boolean h1 = lraVar.h.h1();
        if (h1) {
            lraVar.h.setSectionsDrawBackground(this.R1);
        }
        lraVar.setDrawPageBackground((!this.R1 || h1 || lraVar.y == 15) ? false : true);
        if (lraVar.y != 15) {
            lraVar.setClipToOutline(false);
            lraVar.setBackground(null);
            lraVar.setWallpaper(null);
            return;
        }
        Drawable drawable = lraVar.S;
        if (drawable == null) {
            drawable = lraVar.getBackground();
        }
        Drawable d = tw8.d(drawable, this.k1.getCurrentAccount(), this.c1, yle.I.o());
        if (this.R1) {
            lraVar.setBackground(null);
            lraVar.setClipToOutline(false);
            lraVar.setWallpaper(d);
        } else {
            lraVar.setWallpaper(null);
            lraVar.setBackground(d);
            lraVar.setOutlineProvider(new hk((byte) 17));
            lraVar.setClipToOutline(true);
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
        dsa[] dsaVarArr = this.i1;
        if (i == 0) {
            byte b = dsaVarArr[0].q;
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
        dsaVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, dsaVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), dsaVarArr[i].p, null, null);
    }

    public final void O1(lra lraVar) {
        int i = lraVar.y;
        boolean z = i == 0 || n0(i);
        float f = z ? 0.0f : 12.0f;
        float f2 = (z ? 8 : 12) + 48;
        float f3 = z ? 0.0f : 12.0f;
        FrameLayout.LayoutParams d = euh.d(-1, -1.0f, ex7.D1, f, f2, f3, f3);
        d.topMargin = Z(lraVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = lraVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        lraVar.n.setLayoutParams(d);
    }

    public final String P(boolean z) {
        int i;
        int i3;
        TLRPC.MessageMedia messageMedia;
        dqa dqaVar;
        if (!p0()) {
            return fj6.M0(2131752960, null);
        }
        if (z && (dqaVar = this.N) != null) {
            return dqaVar.getBotPreviewsSubtitle();
        }
        ara araVar = this.S;
        if (araVar == null || araVar.s == null) {
            i = 0;
            i3 = 0;
        } else {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < araVar.s.i.size(); i4++) {
                dc7 dc7Var = (dc7) araVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = dc7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (dc7.Y4(messageMedia.document)) {
                        i3++;
                    } else if (dc7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        }
        if (i == 0 && i3 == 0) {
            return fj6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(fj6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(fj6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public int P0() {
        return 0;
    }

    public final void P1(boolean z) {
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i >= lraVarArr.length) {
                return;
            }
            int childCount = lraVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = lraVarArr[i].h.getChildAt(i3);
                if (childAt instanceof cpa) {
                    ((cpa) childAt).b(false, z);
                } else if (childAt instanceof qsa) {
                    ((qsa) childAt).j(false, z);
                } else if (childAt instanceof fpa) {
                    ((fpa) childAt).f(false, z);
                } else if (childAt instanceof yoa) {
                    ((yoa) childAt).e(false, z);
                } else if (childAt instanceof sy2) {
                    ((sy2) childAt).c(false, z);
                } else if (childAt instanceof yi3) {
                    ((yi3) childAt).c0(false, z);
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
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[1];
        float f2 = 0.0f;
        if (lraVar != null && lraVar.y == 11) {
            f2 = 0.0f + f;
        }
        lra lraVar2 = lraVarArr[0];
        if (lraVar2 != null && lraVar2.y == 11) {
            f2 += 1.0f - f;
        }
        r7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        r7Var.setScaleX(f3);
        r7Var.setScaleY(f3);
        r7Var.setVisibility(f2 <= 0.01f ? 8 : 0);
    }

    public final lra R(int i) {
        int i3 = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i3 >= lraVarArr.length) {
                return null;
            }
            lra lraVar = lraVarArr[i3];
            if (lraVar != null && lraVar.y == i) {
                return lraVar;
            }
            i3++;
        }
    }

    public final void R1() {
        r7 r7Var = this.d0;
        if (r7Var == null) {
            return;
        }
        lra lraVar = this.b0[1];
        byte b = 0;
        boolean z = lraVar != null && lraVar.y == 11;
        if (z) {
            r7Var.setVisibility(0);
        }
        r7Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.85f).scaleY(z ? 1.0f : 0.85f).withEndAction(new tpa(this, z, b)).setDuration(420L).setInterpolator(i63.h).start();
    }

    public final void S0() {
        pfb pfbVar;
        pfb pfbVar2;
        this.w1.a();
        ara araVar = this.S;
        if (araVar != null && (pfbVar2 = araVar.s) != null && pfbVar2 != null) {
            pfbVar2.z(araVar.w);
        }
        ara araVar2 = this.T;
        if (araVar2 != null && (pfbVar = araVar2.s) != null && pfbVar != null) {
            pfbVar.z(araVar2.w);
        }
        Iterator it = this.b2.values().iterator();
        while (it.hasNext()) {
            ara araVar3 = ((msa) it.next()).c;
            pfb pfbVar3 = araVar3.s;
            if (pfbVar3 != null && pfbVar3 != null) {
                pfbVar3.z(araVar3.w);
            }
        }
    }

    public final void S1() {
        boolean z;
        pfb pfbVar;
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
            dc7 dc7Var = (dc7) sparseArrayArr[0].valueAt(i);
            ara araVar = this.S;
            if (araVar != null && (pfbVar = araVar.s) != null && !pfbVar.m(dc7Var.j1())) {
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

    public final void T0(int i, View view, dc7 dc7Var, int i3) {
        String str;
        if (dc7Var == null || t0()) {
            return;
        }
        gqa gqaVar = this.P;
        if (gqaVar == null || !gqaVar.f) {
            int i4 = 0;
            i4 = 0;
            if (this.r1) {
                int i5 = 8;
                if (i3 == 8 && !p()) {
                    return;
                }
                char c = dc7.E0(dc7Var.k) == this.c1 ? (char) 0 : (char) 1;
                SparseArray[] sparseArrayArr = this.S0;
                if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0) {
                    sparseArrayArr[c].remove(dc7Var.j1());
                    if (!dc7Var.s(null, false)) {
                        this.T0--;
                    }
                } else {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                        return;
                    }
                    sparseArrayArr[c].put(dc7Var.j1(), dc7Var);
                    if (!dc7Var.s(null, false)) {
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
                if (view instanceof cpa) {
                    ((cpa) view).b(sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0, true);
                } else if (view instanceof rsa) {
                    ((rsa) view).b(0, sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0, true);
                } else if (view instanceof fpa) {
                    ((fpa) view).f(sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0, true);
                } else if (view instanceof yoa) {
                    ((yoa) view).e(sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0, true);
                } else if (view instanceof sy2) {
                    ((sy2) view).c(sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0, true);
                } else if (view instanceof qsa) {
                    ((qsa) view).j(sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0, true);
                }
            } else {
                nqa nqaVar = this.g1;
                dsa[] dsaVarArr = this.i1;
                e eVar = this.k1;
                if (i3 == 0) {
                    dsa dsaVar = dsaVarArr[i3];
                    int i6 = i - dsaVar.m;
                    if (i6 >= 0 && i6 < dsaVar.a.size()) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(dsaVarArr[i3].a, i6, this.c1, this.V0, this.d, nqaVar);
                    }
                } else if (i3 == 2 || i3 == 4) {
                    if (view instanceof yoa) {
                        ((yoa) view).a();
                    }
                } else if (i3 == 5) {
                    PhotoViewer.s0().U1(null, eVar, null);
                    int indexOf = dsaVarArr[i3].a.indexOf(dc7Var);
                    if (indexOf < 0) {
                        PhotoViewer.s0().o1(zt6.t(dc7Var), 0, 0L, 0L, 0L, nqaVar);
                    } else {
                        PhotoViewer.s0().o1(dsaVarArr[i3].a, indexOf, this.c1, this.V0, this.d, nqaVar);
                    }
                } else if (i3 == 1) {
                    if (view instanceof cpa) {
                        cpa cpaVar = (cpa) view;
                        TLRPC.Document I0 = dc7Var.I0();
                        if (cpaVar.K) {
                            if (dc7Var.x()) {
                                PhotoViewer.s0().U1(null, eVar, null);
                                int indexOf2 = dsaVarArr[i3].a.indexOf(dc7Var);
                                if (indexOf2 < 0) {
                                    PhotoViewer.s0().o1(zt6.t(dc7Var), 0, 0L, 0L, 0L, nqaVar);
                                    return;
                                } else {
                                    PhotoViewer.s0().o1(dsaVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, nqaVar);
                                    return;
                                }
                            }
                            nm.u2(dc7Var, eVar.getParentActivity(), eVar);
                        } else if (cpaVar.J) {
                            eVar.getFileLoader().g(I0);
                            cpaVar.f(true);
                        } else {
                            dc7 message = cpaVar.getMessage();
                            message.P = true;
                            eVar.getFileLoader().a0(I0, message, 0, 0);
                            cpaVar.f(true);
                        }
                    }
                } else if (i3 == 3) {
                    try {
                        d5d d5dVar = dc7.s1(dc7Var.k) != null ? dc7.s1(dc7Var.k).webpage : null;
                        if (d5dVar == null || (d5dVar instanceof f5d)) {
                            str = null;
                        } else {
                            if (d5dVar.cached_page != null) {
                                LaunchActivity launchActivity = LaunchActivity.N1;
                                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(dc7Var) == null) {
                                    eVar.createArticleViewer(false).L(dc7Var, null, null, null);
                                    return;
                                }
                                return;
                            }
                            String str2 = d5dVar.embed_url;
                            if (str2 != null && str2.length() != 0) {
                                hz3.E0(eVar, dc7Var, this.g1, d5dVar.site_name, d5dVar.description, d5dVar.url, d5dVar.embed_url, d5dVar.embed_width, d5dVar.embed_height, -1, false);
                                return;
                            }
                            str = d5dVar.url;
                        }
                        if (str == null) {
                            ArrayList arrayList = ((fpa) view).I;
                            str = arrayList.size() > 0 ? ((CharSequence) arrayList.get(0)).toString() : null;
                        }
                        if (str != null) {
                            f1(str);
                        }
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                } else if (n0(i3)) {
                    lsa C1 = C1(i3);
                    pfb pfbVar = C1 != null ? C1.s : null;
                    if (pfbVar == null) {
                        return;
                    }
                    lmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = getContext();
                    int j1 = dc7Var.j1();
                    fgb a = fgb.a(this.b0[0].h);
                    a.e = new w6a(pfbVar, (byte) 7);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                        i4 = nm.M(68.0f);
                    }
                    a.s += i4;
                    orCreateStoryViewer.G(context, j1, pfbVar, a);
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
        k2d k2dVar;
        l2d l2dVar;
        dxb dxbVar;
        pnc pncVar;
        pnc pncVar2;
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
        l2d l2dVar2;
        dxb dxbVar2;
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
        eqa eqaVar;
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
        l2d l2dVar3;
        dxb dxbVar3;
        l2d l2dVar4;
        wsb wsbVar;
        gsa gsaVar;
        sqa sqaVar = this.z0;
        if (sqaVar == null) {
            return;
        }
        boolean z11 = !this.s1.x() ? false : z;
        boolean z12 = (this.M == null || (gsaVar = this.j1) == null || !gsaVar.f) ? false : true;
        long j = this.c1;
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e eVar = this.k1;
        if (i13 <= 0 || eVar == null) {
            i = 1;
            k2dVar = null;
        } else {
            i = 1;
            k2dVar = eVar.getMessagesController().b2(Long.valueOf(j));
        }
        boolean z13 = (k2dVar != null && k2dVar.bot && k2dVar.bot_has_main_app && k2dVar.bot_can_edit) ? i : false;
        int i14 = (k2dVar == null || !k2dVar.bot || k2dVar.bot_can_edit || (l2dVar4 = this.X0) == null || (wsbVar = l2dVar4.bot_info) == null || !wsbVar.has_preview_medias || z13) ? 0 : i;
        int i15 = ((gj3.D(j) || gj3.y(j)) && !gj3.B(j) && (((l2dVar = this.X0) != null && l2dVar.stories_pinned_available) || (((dxbVar = this.W0) != null && dxbVar.stories_pinned_available) || z0())) && m0()) ? i : 0;
        eqa eqaVar2 = this.O;
        int i16 = i14;
        boolean z14 = (eqaVar2 == null || (((l2dVar3 = this.X0) == null || l2dVar3.stargifts_count <= 0) && ((dxbVar3 = this.W0) == null || dxbVar3.stargifts_count <= 0))) ? false : i;
        int i17 = i15;
        dxb dxbVar4 = this.W0;
        if (dxbVar4 != null) {
            pncVar2 = dxbVar4.main_tab;
        } else {
            l2d l2dVar5 = this.X0;
            if (l2dVar5 == null) {
                pncVar = null;
                boolean z15 = z11;
                int i18 = this.H1 == sqaVar.s0 ? i : 0;
                boolean z16 = (i17 == 0 || i16 != 0) ? i : false;
                int i19 = i18;
                i3 = z16 == sqaVar.e(8) ? i19 + 1 : i19;
                if (z13 != sqaVar.e(13)) {
                    i3++;
                }
                if (x0() != sqaVar.e(8)) {
                    i3++;
                }
                if (z14 == sqaVar.e(14) || (eqaVar2 != null && z14 && this.G1 != eqaVar2.getLastEmojisHash())) {
                    i3++;
                }
                z0 = z0();
                int i20 = 14;
                cra craVar = this.Q;
                int[] iArr2 = this.O0;
                if (z0) {
                    z2 = z14;
                    int i21 = i3;
                    int i22 = (craVar.d == null ? i : false) == sqaVar.e(7) ? i21 + 1 : i21;
                    if (iArr2[0] <= 0) {
                        z9 = i;
                        i9 = 0;
                    } else {
                        z9 = false;
                        i9 = 0;
                    }
                    int i23 = i22;
                    int i24 = z9 == sqaVar.e(i9) ? i23 + 1 : i23;
                    if (iArr2[i] <= 0) {
                        z10 = i;
                        i10 = z10;
                    } else {
                        i10 = i;
                        z10 = false;
                    }
                    int i25 = i24;
                    int i26 = z10 == sqaVar.e(i10) ? i25 + 1 : i25;
                    if (gj3.B(j)) {
                        i11 = i26;
                    } else {
                        int i27 = i26;
                        int i28 = (iArr2[3] <= 0) == sqaVar.e(3) ? i27 + 1 : i27;
                        i11 = (iArr2[4] <= 0) == sqaVar.e(4) ? i28 + 1 : i28;
                    }
                    int i29 = i12;
                    int i30 = (iArr2[2] <= 0) == sqaVar.e(2) ? i29 + 1 : i29;
                    int i31 = (iArr2[5] <= 0) == sqaVar.e(5) ? i30 + 1 : i30;
                    int i32 = (iArr2[6] <= 0) == sqaVar.e(6) ? i31 + 1 : i31;
                    boolean z17 = !this.J.d.isEmpty();
                    int i33 = i32;
                    i3 = z17 != sqaVar.e(10) ? i33 + 1 : i33;
                    z3 = l0() && !eVar.getMessagesController().J1().b && eVar.getMessagesController().J1().e();
                    z4 = z17;
                    if (z3 != sqaVar.e(11)) {
                        i3++;
                    }
                    if (z12 != sqaVar.e(12)) {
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
                        TransitionManager.beginDelayedTransition(sqaVar.getTabsContainer(), transitionSet);
                        sqaVar.b0 = sqaVar.w;
                        sqaVar.c0 = sqaVar.x;
                    } else {
                        iArr = iArr2;
                        z5 = z12;
                    }
                    SparseArray g = sqaVar.g();
                    if (i3 > 3) {
                        g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (x0()) {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                        arrayList.add(new Pair(8, fj6.M0(2131746166, null)));
                        sqaVar.f0 = (short) 420;
                    } else {
                        z6 = z13;
                        z7 = z3;
                        str = null;
                    }
                    if (i16 != 0) {
                        arrayList.add(new Pair(8, fj6.M0(2131746223, str)));
                    } else if ((gj3.D(j) || gj3.y(j)) && !gj3.B(j) && ((((l2dVar2 = this.X0) != null && l2dVar2.stories_pinned_available) || (((dxbVar2 = this.W0) != null && dxbVar2.stories_pinned_available) || z0())) && m0())) {
                        if (o0()) {
                            arrayList.add(new Pair(9, fj6.M0(2131746258, null)));
                            sqaVar.f0 = (short) 420;
                        } else {
                            arrayList.add(new Pair(8, fj6.M0(2131746166, null)));
                            if (z0()) {
                                arrayList.add(new Pair(9, fj6.M0(2131746258, null)));
                            }
                        }
                    }
                    if (z2) {
                        String M03 = fj6.M0(2131746207, null);
                        HashMap hashMap = l49.d0;
                        y6b y6bVar = eqaVar2.d;
                        Object obj2 = "";
                        if (y6bVar == null) {
                            eqaVar = eqaVar2;
                            sparseArray = g;
                            num = 4;
                            str6 = M03;
                            i4 = i13;
                        } else {
                            ArrayList arrayList2 = y6bVar.l;
                            str6 = M03;
                            i4 = i13;
                            sparseArray = g;
                            num = 4;
                            Pair pair2 = new Pair(Integer.valueOf(t9f.w0), Long.valueOf(eqaVar2.c));
                            if (arrayList2.isEmpty()) {
                                if (y6bVar.i && (obj = (CharSequence) hashMap.get(pair2)) != null) {
                                    obj2 = obj;
                                }
                                eqaVar = eqaVar2;
                            } else {
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int i34 = 0;
                                while (true) {
                                    eqaVar = eqaVar2;
                                    if (arrayList3.size() >= 3 || i34 >= arrayList2.size()) {
                                        break;
                                    }
                                    TLRPC.Document document = ((voc) arrayList2.get(i34)).gift.getDocument();
                                    boolean z18 = z5;
                                    if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                        hashSet.add(Long.valueOf(document.id));
                                        arrayList3.add(document);
                                    }
                                    i34++;
                                    eqaVar2 = eqaVar;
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
                                            w0c w0cVar = (w0c) nm.W(w0c.class, document2.attributes);
                                            if (w0cVar == null || TextUtils.isEmpty(w0cVar.alt)) {
                                                a1c a1cVar = (a1c) nm.W(a1c.class, document2.attributes);
                                                if (a1cVar != null && !TextUtils.isEmpty(a1cVar.alt)) {
                                                    str7 = a1cVar.alt;
                                                }
                                            } else {
                                                str7 = w0cVar.alt;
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
                                    this.G1 = eqaVar.getLastEmojisHash();
                                }
                                i7 = 2;
                                c = 0;
                                CharSequence[] charSequenceArr2 = new CharSequence[i7];
                                charSequenceArr2[c] = str6;
                                charSequenceArr2[1] = obj2;
                                pair = new Pair(14, TextUtils.concat(charSequenceArr2));
                                this.G1 = eqaVar.getLastEmojisHash();
                            }
                        }
                        z8 = z5;
                        i7 = 2;
                        c = 0;
                        CharSequence[] charSequenceArr22 = new CharSequence[i7];
                        charSequenceArr22[c] = str6;
                        charSequenceArr22[1] = obj2;
                        pair = new Pair(14, TextUtils.concat(charSequenceArr22));
                        this.G1 = eqaVar.getLastEmojisHash();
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
                        arrayList.add(new Pair(13, fj6.M0(2131746223, null)));
                    }
                    if (!z0()) {
                        if (z7) {
                            str3 = null;
                            arrayList.add(new Pair(11, fj6.M0(2131745436, null)));
                        } else {
                            str3 = null;
                        }
                        if (craVar.d != null) {
                            arrayList.add(new Pair(7, fj6.M0(2131749071, str3)));
                        }
                        if (iArr[0] > 0) {
                            if (iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0 && iArr[4] == 0 && iArr[5] == 0 && iArr[6] == 0 && craVar.d == null) {
                                arrayList.add(new Pair(0, fj6.M0(2131744929, null)));
                            } else {
                                str4 = null;
                                arrayList.add(new Pair(0, fj6.M0(2131744930, null)));
                                if (z8) {
                                    arrayList.add(new Pair(12, fj6.M0(2131745422, str4)));
                                    mk7.g1().edit().putInt("savedhint", 3).apply();
                                }
                                if (iArr[1] > 0) {
                                    arrayList.add(new Pair(1, fj6.M0(2131744937, null)));
                                }
                                if (pair != null && z19) {
                                    arrayList.add(pair);
                                }
                                if (gj3.B(j)) {
                                    if (iArr[3] > 0) {
                                        str5 = null;
                                        arrayList.add(new Pair(3, fj6.M0(2131744933, null)));
                                    } else {
                                        str5 = null;
                                    }
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num, fj6.M0(2131744928, str5)));
                                    }
                                    if (iArr[8] > 0) {
                                        arrayList.add(new Pair(15, fj6.M0(2131744926, str5)));
                                    }
                                } else {
                                    Integer num2 = num;
                                    str5 = null;
                                    if (iArr[4] > 0) {
                                        arrayList.add(new Pair(num2, fj6.M0(2131744928, null)));
                                    }
                                }
                                if (iArr[2] > 0) {
                                    arrayList.add(new Pair(2, fj6.M0(2131744925, str5)));
                                }
                                if (iArr[5] > 0) {
                                    arrayList.add(new Pair(5, fj6.M0(2131744936, str5)));
                                }
                                if (iArr[6] > 0) {
                                    arrayList.add(new Pair(6, fj6.M0(2131744935, str5)));
                                }
                                if (z4) {
                                    arrayList.add(new Pair(10, fj6.M0(i4 > 0 ? 2131744812 : 2131744808, null)));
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
                        if (gj3.B(j)) {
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
                    if (sqaVar.s0) {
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
                                        M0 = fj6.M0(2131744929, null);
                                    } else if (i36 == 1) {
                                        M0 = fj6.M0(2131744937, null);
                                    } else if (i36 == 2) {
                                        M0 = fj6.M0(2131744925, null);
                                    } else if (i36 == 3) {
                                        M0 = fj6.M0(2131744933, null);
                                    } else if (i36 == 4) {
                                        M0 = fj6.M0(2131744928, null);
                                    } else if (i36 != 5) {
                                        if (i36 == 8) {
                                            M02 = fj6.M0(2131746166, null);
                                        } else if (i36 != i20) {
                                            str2 = null;
                                            arrayList.add(new Pair(valueOf2, str2));
                                        } else {
                                            M02 = fj6.M0(2131746207, null);
                                        }
                                        str2 = M02;
                                        arrayList.add(new Pair(valueOf2, str2));
                                    } else {
                                        M0 = fj6.M0(2131744936, null);
                                    }
                                    str2 = M0;
                                    arrayList.add(new Pair(valueOf2, str2));
                                }
                            }
                            i36++;
                            i20 = 14;
                        }
                    }
                    if (pncVar != null) {
                        int b0 = b0(pncVar);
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
                                if (sqaVar.e(((Integer) pair3.first).intValue())) {
                                    sparseArray2 = sparseArray;
                                } else {
                                    sparseArray2 = sparseArray;
                                    sqaVar.a(((Integer) pair3.first).intValue(), (CharSequence) pair3.second, sparseArray2);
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
                this.H1 = sqaVar.s0;
                sqaVar.c();
                Z0();
                C();
            }
            pncVar2 = l2dVar5.main_tab;
        }
        pncVar = pncVar2;
        boolean z152 = z11;
        if (this.H1 == sqaVar.s0) {
        }
        if (i17 == 0) {
        }
        int i192 = i18;
        if (z16 == sqaVar.e(8)) {
        }
        if (z13 != sqaVar.e(13)) {
        }
        if (x0() != sqaVar.e(8)) {
        }
        if (z14 == sqaVar.e(14)) {
        }
        i3++;
        z0 = z0();
        int i202 = 14;
        cra craVar2 = this.Q;
        int[] iArr22 = this.O0;
        if (z0) {
        }
        if (i3 > 0) {
        }
        selectedTab = getSelectedTab();
        if (selectedTab >= 0) {
        }
        this.H1 = sqaVar.s0;
        sqaVar.c();
        Z0();
        C();
    }

    public final int U(boolean z) {
        return this.O1 + this.U1 + (z ? nm.M(52.0f) : 0);
    }

    public final boolean U0(dc7 dc7Var, View view, int i, boolean z) {
        gqa gqaVar;
        final TL_stories.StoryItem storyItem;
        final byte b;
        ara araVar;
        pfb pfbVar;
        final byte b2 = 0;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && dc7Var != null && ((gqaVar = this.P) == null || !gqaVar.f)) {
                nm.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.c1;
                int i3 = 8;
                final byte b3 = 1;
                if (!z || (!(A0(getClosestTab()) || getClosestTab() == 8) || this.r1)) {
                    char c = dc7.E0(dc7Var.k) == j ? (char) 0 : (char) 1;
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(dc7Var.j1(), dc7Var);
                    if (!dc7Var.s(null, false)) {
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
                    if (view instanceof cpa) {
                        ((cpa) view).b(true, true);
                    } else if (view instanceof rsa) {
                        ((rsa) view).b(i, true, true);
                    } else if (view instanceof fpa) {
                        ((fpa) view).f(true, true);
                    } else if (view instanceof yoa) {
                        ((yoa) view).e(true, true);
                    } else if (view instanceof sy2) {
                        ((sy2) view).c(true, true);
                    } else if (view instanceof qsa) {
                        ((qsa) view).j(true, true);
                    }
                    if (!this.r1) {
                        s1(true);
                    }
                    Q0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
                if (view instanceof qsa) {
                    qsa qsaVar = (qsa) view;
                    qsaVar.k(qsaVar.r, qsaVar.n, true);
                }
                TL_stories.StoryItem storyItem2 = dc7Var.l;
                if (storyItem2 != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList<Integer> arrayList3 = storyItem2.albums;
                    if (arrayList3 != null) {
                        hashSet.addAll(arrayList3);
                    }
                    boolean A0 = A0(getClosestTab());
                    h16 L = h16.L(eVar, view);
                    h16 M = L.M();
                    M.b(R.drawable.ic_ab_back, fj6.M0(2131753710, null), new hp1(L, b2), false);
                    M.k();
                    h16.e(M, getStoriesController().A(j, true), hashSet, true, new uka((Object) this, (Object) storyItem2, (Object) L, (byte) 3), new bw0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) L, (byte) 22));
                    L.b(R.drawable.menu_album_add, fj6.M0(2131744225, null), new d30(L, M, (byte) 12), false);
                    L.k();
                    L.b(R.drawable.msg_select, fj6.M0(2131744209, null), new xma((Object) this, (Object) dc7Var, (Object) view, i, (byte) 3), false);
                    if (A0) {
                        int z1 = z1(getClosestTab());
                        String v = getStoriesController().v(z1, j);
                        L.b(R.drawable.tabs_reorder, fj6.M0(2131744210, null), new npa(this, z1, (byte) 4), false);
                        storyItem = storyItem2;
                        L.b(R.drawable.msg_removefolder, fj6.M0(2131744211, null), new xma((Object) this, z1, (Object) storyItem, (Object) v, (byte) 4), false);
                        b = 3;
                    } else {
                        storyItem = storyItem2;
                        if (getClosestTab() == 8 && (araVar = this.S) != null && (pfbVar = araVar.s) != null) {
                            if (pfbVar.m(storyItem.id)) {
                                L.b(R.drawable.chats_unpin, fj6.M0(2131744207, null), new Runnable(this) { // from class: vpa
                                    public final /* synthetic */ nsa b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        TL_stories.StoryItem storyItem3 = storyItem;
                                        nsa nsaVar = this.b;
                                        switch (b4) {
                                            case 0:
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.u1, nsaVar.getContext());
                                                String M0 = fj6.M0(2131751410, null);
                                                ze zeVar = alertDialog$Builder.a;
                                                zeVar.V = M0;
                                                zeVar.X = fj6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(fj6.M0(2131751521, null), new zpa(nsaVar, storyItem3));
                                                alertDialog$Builder.g(fj6.M0(2131752532, null), new xha((byte) 10));
                                                zeVar.show();
                                                zeVar.i();
                                                break;
                                            case 1:
                                                nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                nsaVar.J0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            } else {
                                final byte b4 = 2;
                                L.b(R.drawable.chats_pin, fj6.M0(2131744212, null), new Runnable(this) { // from class: vpa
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
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.u1, nsaVar.getContext());
                                                String M0 = fj6.M0(2131751410, null);
                                                ze zeVar = alertDialog$Builder.a;
                                                zeVar.V = M0;
                                                zeVar.X = fj6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                alertDialog$Builder.j(fj6.M0(2131751521, null), new zpa(nsaVar, storyItem3));
                                                alertDialog$Builder.g(fj6.M0(2131752532, null), new xha((byte) 10));
                                                zeVar.show();
                                                zeVar.i();
                                                break;
                                            case 1:
                                                nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                break;
                                            case 2:
                                                nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                break;
                                            default:
                                                nsaVar.J0(storyItem3);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        b = 3;
                        L.b(R.drawable.msg_archive, fj6.M0(2131744217, null), new Runnable(this) { // from class: vpa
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
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.u1, nsaVar.getContext());
                                        String M0 = fj6.M0(2131751410, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M0;
                                        zeVar.X = fj6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(fj6.M0(2131751521, null), new zpa(nsaVar, storyItem3));
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), new xha((byte) 10));
                                        zeVar.show();
                                        zeVar.i();
                                        break;
                                    case 1:
                                        nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        break;
                                    case 2:
                                        nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        break;
                                    default:
                                        nsaVar.J0(storyItem3);
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_delete, fj6.M0(2131751521, null), new Runnable(this) { // from class: vpa
                        public final /* synthetic */ nsa b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b2;
                            TL_stories.StoryItem storyItem3 = storyItem;
                            nsa nsaVar = this.b;
                            switch (b42) {
                                case 0:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.u1, nsaVar.getContext());
                                    String M0 = fj6.M0(2131751410, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    zeVar.X = fj6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                    alertDialog$Builder.j(fj6.M0(2131751521, null), new zpa(nsaVar, storyItem3));
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), new xha((byte) 10));
                                    zeVar.show();
                                    zeVar.i();
                                    break;
                                case 1:
                                    nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                    break;
                                case 2:
                                    nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                    break;
                                default:
                                    nsaVar.J0(storyItem3);
                                    break;
                            }
                        }
                    }, true);
                    L.i = b;
                    L.u = true;
                    L.v = true;
                    L.S = true;
                    L.T = b;
                    Point point = nm.q;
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
        lra lraVar = this.b0[0];
        if (s0(lraVar)) {
            vd5 vd5Var = lraVar.O;
            ud5 ud5Var = vd5Var.b;
            ch9 ch9Var = vd5Var.a;
            if (vd5Var.e == 0 && vd5Var.c.g(i3) >= 0 && ch9Var.getWidth() > 0 && ch9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(ch9Var.getHeight(), ud5Var.r0()));
                float height = ch9Var.getHeight() - ch9Var.getPaddingBottom();
                float width = ch9Var.getWidth() / 2.0f;
                float height2 = height > max ? (max + height) / 2.0f : ch9Var.getHeight() / 2.0f;
                if (ud5Var.K(height2)) {
                    wd5 wd5Var = vd5Var.d;
                    if (wd5Var.e == 2) {
                        wd5Var.e = (byte) 3;
                        wd5Var.g = -1;
                        wd5Var.f = -1;
                    }
                    if (vd5Var.b(width, height2)) {
                        vd5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (s0(lraVar)) {
            lraVar.s.x1(i3);
            lraVar.h.e0();
            nm.a4(lraVar.h);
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
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[0];
        if (lraVar == null) {
            return null;
        }
        boolean n0 = n0(lraVar.y);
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
                apa.C(T);
            } else if (Y(lraVarArr[0].y) >= 5 || A0(lraVarArr[0].y)) {
                apa.G(T);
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
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[1];
        if (lraVar != null && i0(lraVar.y)) {
            f2 = 0.0f + f;
        }
        lra lraVar2 = lraVarArr[0];
        return (lraVar2 == null || !i0(lraVar2.y)) ? f2 : (1.0f - f) + f2;
    }

    public final void W0(float f) {
        lra[] lraVarArr = this.b0;
        if (f != 1.0f || lraVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                lraVarArr[0].setTranslationX((-f) * r3.getMeasuredWidth());
                lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth() - (lraVarArr[0].getMeasuredWidth() * f));
            } else {
                lraVarArr[0].setTranslationX(r3.getMeasuredWidth() * f);
                lraVarArr[1].setTranslationX((lraVarArr[0].getMeasuredWidth() * f) - lraVarArr[0].getMeasuredWidth());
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
                lra lraVar = lraVarArr[0];
                lraVarArr[0] = lraVarArr[1];
                lraVarArr[1] = lraVar;
                lraVar.setVisibility(8);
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
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[0];
        if (lraVar == null) {
            return null;
        }
        if (this.d1 && n0(lraVar.y)) {
            return null;
        }
        boolean n0 = n0(lraVarArr[0].y);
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
                apa.C(T);
            } else if (Y(lraVarArr[0].y) >= 5 || A0(lraVarArr[0].y)) {
                apa.G(T);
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
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[1];
        if (lraVar != null && w0(lraVar.y) && lraVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        lra lraVar2 = lraVarArr[0];
        return (lraVar2 == null || !w0(lraVar2.y) || lraVarArr[0].y == 11) ? f2 : (1.0f - f) + f2;
    }

    public final int Y(int i) {
        lsa C1;
        pfb pfbVar;
        if (!n0(i) || (C1 = C1(i)) == null || (pfbVar = C1.s) == null) {
            return 0;
        }
        return pfbVar.g();
    }

    public final int Z(int i) {
        gqa gqaVar = this.P;
        return (int) ((gqaVar == null || !(A0(i) || i == 8)) ? 0.0f : gqaVar.getVisibilityFactor() * nm.M(40.0f));
    }

    public void Z0() {
        boolean z = z0() || o0();
        jsa jsaVar = this.T.x;
        if (jsaVar != null) {
            jsaVar.b(z && getClosestTab() == 9);
        }
        jsa jsaVar2 = this.S.x;
        if (jsaVar2 != null) {
            jsaVar2.b(z && getClosestTab() == 8);
        }
        for (msa msaVar : this.b2.values()) {
            ara araVar = msaVar.c;
            if (araVar.s != null) {
                araVar.x.b(z && getClosestTab() == msaVar.a);
            }
        }
        r7 r7Var = this.e0;
        if (r7Var != null) {
            dt1 dt1Var = this.A0;
            r7Var.setSearchFieldHint(fj6.M0((dt1Var != null && dt1Var.a() && getSelectedTab() == 11) ? 2131745397 : 2131745365, null));
        }
        C();
        B(true, true);
    }

    public void a1(float f) {
        R0();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.ui));
        hashSet.add(Integer.valueOf(yle.X5));
        hashSet.add(Integer.valueOf(yle.si));
        hashSet.add(Integer.valueOf(yle.ti));
        hashSet.add(Integer.valueOf(yle.E6));
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.kj));
        hashSet.add(Integer.valueOf(yle.ri));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.di));
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.r7));
        hashSet.add(Integer.valueOf(yle.n7));
        hashSet.add(Integer.valueOf(yle.q7));
        hashSet.add(Integer.valueOf(yle.Vd));
        hashSet.add(Integer.valueOf(yle.hd));
    }

    public final void b1(int i, long j, e eVar) {
        new gca(eVar, j, this.f1[1], new bv7(this, j, i, (byte) 2)).show();
    }

    public final float c0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i3 >= lraVarArr.length) {
                break;
            }
            lra lraVar = lraVarArr[i3];
            if (lraVar != null) {
                int i5 = lraVar.y;
                if ((z && i == 8 && A0(i5)) || i5 == i) {
                    i4++;
                    width = lraVarArr[i3].getTranslationX();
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
        qk.s0(eVar, fj6.M0(2131751521, null), nm.X2(fj6.a0(null, null, 2131744215, getStoriesController().v(i, j))), fj6.M0(2131751521, null), true, new hz1((Object) this, j, i, (byte) 6));
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i3 >= lraVarArr.length) {
                return f;
            }
            lra lraVar = lraVarArr[i3];
            if (lraVar != null) {
                int i4 = lraVar.y;
                if ((z && i == 8 && A0(i4)) || i4 == i) {
                    f = (1.0f - Math.abs(lraVarArr[i3].getTranslationX() / getWidth())) + f;
                }
            }
            i3++;
        }
    }

    public final void d1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        ule resourceProvider = eVar.getResourceProvider();
        ch chVar = new ch((Object) this, j, i, (byte) 6);
        Pattern pattern = qk.a;
        qk.O(context, eVar, fj6.M0(2131744202, null), fj6.M0(2131744201, null), fj6.M0(2131744200, null), v, 12, fj6.M0(2131745809, null), resourceProvider, chVar);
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
    @Override // ax7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i3, Object... objArr) {
        kqa kqaVar;
        dc7 dc7Var;
        TL_stories.StoryItem storyItem;
        vuc vucVar;
        int i4;
        ArrayList arrayList;
        isa isaVar;
        int i5;
        int size;
        int i6;
        boolean z;
        kqa kqaVar2;
        int i7;
        int i8;
        kqa kqaVar3;
        int i9;
        int i10;
        kqa kqaVar4;
        int i11 = ex7.X;
        bh9 bh9Var = this.H;
        bh9 bh9Var2 = this.x;
        csa csaVar = this.r;
        bh9 bh9Var3 = this.w;
        bh9 bh9Var4 = this.s;
        e eVar = this.k1;
        xra xraVar = this.y;
        isa isaVar2 = this.n;
        long j = this.c1;
        lra[] lraVarArr = this.b0;
        dsa[] dsaVarArr = this.i1;
        if (i == i11) {
            long longValue = ((Long) objArr[0]).longValue();
            int intValue = ((Integer) objArr[3]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            int intValue3 = ((Integer) objArr[4]).intValue();
            boolean booleanValue = ((Boolean) objArr[6]).booleanValue();
            if (intValue3 == 6 || intValue3 == 7) {
                intValue3 = 0;
            }
            if (intValue != eVar.getClassGuid() || intValue2 != dsaVarArr[intValue3].p) {
                if (this.j1 == null || !dsaVarArr[intValue3].a.isEmpty() || dsaVarArr[intValue3].o || !L(intValue3)) {
                    return;
                }
                if (intValue3 == 0) {
                    bh9Var = isaVar2;
                } else if (intValue3 == 1) {
                    bh9Var = bh9Var4;
                } else if (intValue3 == 2) {
                    bh9Var = bh9Var3;
                } else if (intValue3 == 3) {
                    bh9Var = csaVar;
                } else if (intValue3 == 4) {
                    bh9Var = bh9Var2;
                } else if (intValue3 != 5) {
                    bh9Var = intValue3 == 15 ? xraVar : null;
                }
                if (bh9Var != null) {
                    for (int i12 = 0; i12 < lraVarArr.length; i12++) {
                        lra lraVar = lraVarArr[i12];
                        if (lraVar != null && (kqaVar2 = lraVar.h) != null && kqaVar2.getAdapter() == bh9Var) {
                            lraVarArr[i12].h.I0();
                        }
                    }
                    bh9Var.f();
                }
                this.U0 = true;
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[2];
            boolean B = gj3.B(j);
            int i13 = longValue == j ? 0 : 1;
            if (intValue3 != 0 && intValue3 != 1 && intValue3 != 2 && intValue3 != 4) {
                dsaVarArr[intValue3].f[i13] = ((Integer) objArr[1]).intValue();
            }
            if (intValue3 == 0) {
                i7 = intValue3;
                bh9Var = isaVar2;
            } else if (intValue3 == 1) {
                i7 = intValue3;
                bh9Var = bh9Var4;
            } else if (intValue3 == 2) {
                i7 = intValue3;
                bh9Var = bh9Var3;
            } else if (intValue3 == 3) {
                i7 = intValue3;
                bh9Var = csaVar;
            } else if (intValue3 == 4) {
                i7 = intValue3;
                bh9Var = bh9Var2;
            } else if (intValue3 == 5) {
                i7 = intValue3;
            } else if (intValue3 == 15) {
                bh9Var = xraVar;
                i7 = 8;
            } else {
                i7 = intValue3;
                bh9Var = null;
            }
            int size2 = dsaVarArr[i7].a.size();
            if (bh9Var != null) {
                i8 = bh9Var.b();
                if (bh9Var instanceof xg9) {
                    ((xg9) bh9Var).L();
                }
            } else {
                i8 = 0;
            }
            dsaVarArr[i7].g = false;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            if (booleanValue) {
                ?? r11 = 1;
                int size3 = arrayList2.size() - 1;
                while (size3 >= 0) {
                    dc7 dc7Var2 = (dc7) arrayList2.get(size3);
                    if (dsaVarArr[i7].a(dc7Var2, i13, r11, B)) {
                        sparseBooleanArray.put(dc7Var2.j1(), r11);
                        dsa dsaVar = dsaVarArr[i7];
                        int i14 = dsaVar.m - r11;
                        dsaVar.m = i14;
                        if (i14 < 0) {
                            dsaVar.m = 0;
                        }
                    }
                    size3--;
                    r11 = 1;
                }
                dsaVarArr[i7].l = ((Boolean) objArr[5]).booleanValue();
                dsa dsaVar2 = dsaVarArr[i7];
                if (dsaVar2.l) {
                    dsaVar2.m = 0;
                }
            } else {
                ?? r10 = 0;
                int i15 = 0;
                while (i15 < arrayList2.size()) {
                    dc7 dc7Var3 = (dc7) arrayList2.get(i15);
                    if (dsaVarArr[i7].a(dc7Var3, i13, r10, B)) {
                        sparseBooleanArray.put(dc7Var3.j1(), true);
                        dsa dsaVar3 = dsaVarArr[i7];
                        int i16 = dsaVar3.n - 1;
                        dsaVar3.n = i16;
                        if (i16 < 0) {
                            dsaVar3.n = r10;
                        }
                    }
                    i15++;
                    r10 = 0;
                }
                dsa dsaVar4 = dsaVarArr[i7];
                if (dsaVar4.o && dsaVar4.a.size() > 0) {
                    dsa dsaVar5 = dsaVarArr[i7];
                    dsaVar5.k = ((dc7) dsaVar5.a.get(0)).j1();
                }
                dsaVarArr[i7].i[i13] = ((Boolean) objArr[5]).booleanValue();
                dsa dsaVar6 = dsaVarArr[i7];
                if (dsaVar6.i[i13]) {
                    int size4 = dsaVar6.b[i13].size();
                    if (i13 == 0) {
                        size4 += dsaVarArr[i7].m;
                    }
                    dsaVarArr[i7].f[i13] = size4;
                }
            }
            if (!booleanValue && i13 == 0) {
                dsa dsaVar7 = dsaVarArr[i7];
                if (dsaVar7.i[i13] && this.V0 != 0) {
                    dsaVar7.g = true;
                    eVar.getMediaDataController().R0(this.V0, 50, dsaVarArr[i7].j[1], 0, i7, this.d, 1, eVar.getClassGuid(), dsaVarArr[i7].p, null, null);
                }
            }
            int i17 = i7;
            if (bh9Var != null) {
                kqa kqaVar5 = null;
                for (int i18 = 0; i18 < lraVarArr.length; i18++) {
                    lra lraVar2 = lraVarArr[i18];
                    if (lraVar2 != null && (kqaVar4 = lraVar2.h) != null && kqaVar4.getAdapter() == bh9Var) {
                        kqa kqaVar6 = lraVarArr[i18].h;
                        kqaVar6.I0();
                        kqaVar5 = kqaVar6;
                    }
                }
                int b = bh9Var.b();
                if (bh9Var != isaVar2) {
                    try {
                        bh9Var.f();
                    } catch (Throwable unused) {
                    }
                } else if (isaVar2.b() == i8) {
                    nm.a4(kqaVar5);
                } else {
                    isaVar2.f();
                }
                if (!dsaVarArr[i17].a.isEmpty() || dsaVarArr[i17].g) {
                    if (kqaVar5 != null && (bh9Var == isaVar2 || b >= i8)) {
                        j(kqaVar5, i8, sparseBooleanArray);
                    }
                } else if (kqaVar5 != null) {
                    j(kqaVar5, i8, sparseBooleanArray);
                }
                if (kqaVar5 != null && !dsaVarArr[i17].o) {
                    if (size2 == 0) {
                        for (int i19 = 0; i19 < 2; i19++) {
                            if (lraVarArr[i19].y == 0) {
                                int L = isaVar2.L(0);
                                w();
                                ((xb6) kqaVar5.getLayoutManager()).g1(L, 0);
                            }
                        }
                    } else {
                        for (int i20 = 0; i20 < lraVarArr.length; i20++) {
                            if (!lraVarArr[i20].e() && (kqaVar3 = lraVarArr[i20].h) != null) {
                                int i21 = 0;
                                int i22 = 0;
                                for (int i23 = 0; i23 < kqaVar3.getChildCount(); i23++) {
                                    View childAt = kqaVar3.getChildAt(i23);
                                    if (childAt instanceof qsa) {
                                        qsa qsaVar = (qsa) childAt;
                                        int messageId = qsaVar.getMessageId();
                                        i22 = qsaVar.getTop();
                                        i21 = messageId;
                                    }
                                    if (childAt instanceof cpa) {
                                        cpa cpaVar = (cpa) childAt;
                                        int j1 = cpaVar.getMessage().j1();
                                        i22 = cpaVar.getTop();
                                        i21 = j1;
                                    }
                                    if (childAt instanceof yoa) {
                                        yoa yoaVar = (yoa) childAt;
                                        i21 = yoaVar.getMessage().j1();
                                        i22 = yoaVar.getTop();
                                    }
                                    if (i21 != 0) {
                                        break;
                                    }
                                }
                                if (i21 != 0) {
                                    int i24 = lraVarArr[i20].y;
                                    if (n0(i24)) {
                                        lsa C1 = C1(i24);
                                        if (C1 != null && C1.s != null) {
                                            i9 = 0;
                                            while (i9 < C1.s.i.size()) {
                                                if (i21 == ((dc7) C1.s.i.get(i9)).j1()) {
                                                    break;
                                                } else {
                                                    i9++;
                                                }
                                            }
                                        }
                                        i9 = -1;
                                        i10 = i9;
                                    } else if (i24 >= 0 && i24 < dsaVarArr.length) {
                                        i9 = 0;
                                        while (true) {
                                            if (i9 >= dsaVarArr[i24].a.size()) {
                                                i9 = -1;
                                                break;
                                            } else if (i21 == ((dc7) dsaVarArr[i24].a.get(i9)).j1()) {
                                                break;
                                            } else {
                                                i9++;
                                            }
                                        }
                                        i10 = dsaVarArr[i24].m + i9;
                                    }
                                    if (i9 >= 0) {
                                        w();
                                        ((xb6) kqaVar3.getLayoutManager()).g1(i10, (-lraVarArr[i20].h.getPaddingTop()) + i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            dsa dsaVar8 = dsaVarArr[i17];
            if (dsaVar8.o) {
                if (dsaVar8.a.size() == 0) {
                    O0(i17);
                } else {
                    dsaVarArr[i17].o = false;
                }
            }
            this.U0 = true;
            return;
        }
        isa isaVar3 = isaVar2;
        if (i == ex7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            bxb O0 = gj3.y(j) ? eVar.getMessagesController().O0(Long.valueOf(-j)) : null;
            long longValue2 = ((Long) objArr[1]).longValue();
            if (qe2.T(O0)) {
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
                        while (i27 < dsaVarArr.length) {
                            ArrayList arrayList4 = arrayList3;
                            if (dsaVarArr[i27].b(((Integer) arrayList3.get(i6)).intValue(), i5) != null) {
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
                        if (isaVar3 != null) {
                            isaVar3.f();
                        }
                        if (bh9Var4 != null) {
                            bh9Var4.f();
                        }
                        if (bh9Var3 != null) {
                            bh9Var3.f();
                        }
                        if (csaVar != null) {
                            csaVar.X(false);
                        }
                        if (bh9Var2 != null) {
                            bh9Var2.f();
                        }
                        if (xraVar != null) {
                            xraVar.f();
                        }
                        if (bh9Var != null) {
                            bh9Var.f();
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
            boolean B2 = gj3.B(j);
            int i28 = 0;
            boolean z2 = false;
            while (i28 < arrayList5.size()) {
                dc7 dc7Var4 = (dc7) arrayList5.get(i28);
                if (dc7.s1(dc7Var4.k) == null || dc7Var4.C5()) {
                    arrayList = arrayList5;
                    isaVar = isaVar3;
                } else {
                    int i0 = zz6.i0(dc7Var4.k);
                    isaVar = isaVar3;
                    if (i0 == -1) {
                        return;
                    }
                    dsa dsaVar9 = dsaVarArr[i0];
                    arrayList = arrayList5;
                    if (dsaVar9.l) {
                        if (dsaVar9.a(dc7Var4, dc7.E0(dc7Var4.k) == j ? 0 : 1, true, B2)) {
                            this.O0[i0] = 1;
                            z2 = true;
                        }
                    }
                }
                i28++;
                arrayList5 = arrayList;
                isaVar3 = isaVar;
            }
            isa isaVar4 = isaVar3;
            boolean z3 = true;
            if (z2) {
                this.U0 = true;
                int i29 = 0;
                while (i29 < lraVarArr.length) {
                    int i30 = lraVarArr[i29].y;
                    bh9 bh9Var5 = i30 == 0 ? isaVar4 : i30 == z3 ? bh9Var4 : i30 == 2 ? bh9Var3 : i30 == 3 ? csaVar : i30 == 4 ? bh9Var2 : i30 == 5 ? bh9Var : i30 == 15 ? xraVar : null;
                    if (bh9Var5 != null) {
                        bh9Var5.b();
                        isaVar4.f();
                        bh9Var4.f();
                        bh9Var3.f();
                        csaVar.X(false);
                        bh9Var2.f();
                        xraVar.f();
                        bh9Var.f();
                    }
                    i29++;
                    z3 = true;
                }
                T1(z3);
                return;
            }
            return;
        }
        if (i == ex7.J) {
            if (((Boolean) objArr[6]).booleanValue()) {
                return;
            }
            Integer num = (Integer) objArr[0];
            Integer num2 = (Integer) objArr[1];
            Long l = (Long) objArr[3];
            if (l.longValue() == j || l.longValue() == this.V0) {
                int i31 = l.longValue() == j ? 0 : 1;
                for (dsa dsaVar10 : dsaVarArr) {
                    dsaVar10.d(i31, num.intValue(), num2.intValue());
                }
                return;
            }
            return;
        }
        int i32 = ex7.j2;
        int i33 = ex7.h2;
        int i34 = ex7.i2;
        if (i == i32 || i == i34 || i == i33) {
            if (i != i33 && i != i34) {
                if (((dc7) objArr[0]).T == 0) {
                    for (int i35 = 0; i35 < lraVarArr.length; i35++) {
                        int childCount = lraVarArr[i35].h.getChildCount();
                        for (int i36 = 0; i36 < childCount; i36++) {
                            View childAt2 = lraVarArr[i35].h.getChildAt(i36);
                            if (childAt2 instanceof yoa) {
                                yoa yoaVar2 = (yoa) childAt2;
                                if (yoaVar2.getMessage() != null) {
                                    yoaVar2.g(false, true);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            for (int i37 = 0; i37 < lraVarArr.length; i37++) {
                lra lraVar3 = lraVarArr[i37];
                if (lraVar3 != null && (kqaVar = lraVar3.h) != null) {
                    int childCount2 = kqaVar.getChildCount();
                    for (int i38 = 0; i38 < childCount2; i38++) {
                        View childAt3 = lraVarArr[i37].h.getChildAt(i38);
                        if (childAt3 instanceof yoa) {
                            yoa yoaVar3 = (yoa) childAt3;
                            if (yoaVar3.getMessage() != null) {
                                yoaVar3.g(false, true);
                            }
                        }
                    }
                }
            }
            return;
        }
        if (i == ex7.G5) {
            pfb pfbVar = (pfb) objArr[0];
            ara araVar = this.S;
            if (araVar == null || pfbVar != araVar.s) {
                ara araVar2 = this.T;
                if (araVar2 == null || pfbVar != araVar2.s) {
                    Iterator it = this.b2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        msa msaVar = (msa) it.next();
                        if (msaVar.c.s == pfbVar) {
                            i4 = msaVar.a;
                            break;
                        }
                    }
                } else {
                    i4 = 9;
                }
            } else {
                i4 = 8;
            }
            lra R = R(i4);
            if (R != null) {
                if (R.b != (pfbVar.g() > 0)) {
                    R.b = pfbVar.g() > 0;
                    I1(R, true);
                }
            }
            if (R != null) {
                nm.t2(R.h);
                if (R.h.getLayoutManager() instanceof xb6) {
                    ch9 ch9Var = R.h;
                    A(R, ch9Var, (xb6) ch9Var.getLayoutManager());
                }
            }
            fra fraVar = this.s1;
            if (fraVar != null) {
                fraVar.d0();
                return;
            }
            return;
        }
        if (i == ex7.E5) {
            for (lra lraVar4 : lraVarArr) {
                if (lraVar4 != null && lraVar4.h != null && n0(lraVar4.y)) {
                    if (!p0() || lraVar4.h.getAdapter() == null) {
                        for (int i39 = 0; i39 < lraVar4.h.getChildCount(); i39++) {
                            View childAt4 = lraVar4.h.getChildAt(i39);
                            if (childAt4 instanceof qsa) {
                                qsa qsaVar2 = (qsa) childAt4;
                                uo uoVar = qsaVar2.T;
                                if (!qsaVar2.h0 || (dc7Var = qsaVar2.n) == null || (storyItem = dc7Var.l) == null || (vucVar = storyItem.views) == null) {
                                    qsaVar2.R = false;
                                    uoVar.t("", false, true);
                                } else {
                                    int i40 = vucVar.views_count;
                                    qsaVar2.R = i40 > 0;
                                    uoVar.t(nm.p0(i40, 0), true, true);
                                }
                            }
                        }
                    } else {
                        nm.t2(lraVar4.h);
                    }
                }
            }
            return;
        }
        if (i == ex7.l3) {
            if (((Long) objArr[0]).longValue() == j) {
                this.J.E(true);
                T1(true);
                z();
                return;
            }
            return;
        }
        int i41 = ex7.m3;
        zra zraVar = this.K;
        if (i == i41) {
            if (j == 0 || j == eVar.getUserConfig().e()) {
                zraVar.F(true);
                T1(true);
                z();
                Z0();
                return;
            }
            return;
        }
        if (i == ex7.r) {
            zraVar.F(true);
            return;
        }
        if (i == ex7.M3) {
            if (((Long) objArr[0]).longValue() == j) {
                T1(true);
                return;
            }
            return;
        }
        if (i == ex7.d4) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if (j == (-longValue3)) {
                String str = (String) objArr[2];
                cra craVar = this.Q;
                if (craVar != null) {
                    dxb dxbVar = craVar.d;
                    if (dxbVar != null && dxbVar.participants != null) {
                        for (int i42 = 0; i42 < craVar.d.participants.participants.size(); i42++) {
                            craVar.d.participants.participants.get(i42).setRank(longValue4, str);
                        }
                    }
                    for (lra lraVar5 : lraVarArr) {
                        if (lraVar5.y == 7) {
                            nm.a4(lraVar5.h);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == ex7.h1) {
            long longValue5 = ((Long) objArr[0]).longValue();
            gmc gmcVar = (gmc) objArr[1];
            jmc jmcVar = (jmc) objArr[2];
            for (int i43 = 0; i43 < lraVarArr.length; i43++) {
                if (lraVarArr[i43].h.getAdapter() == xraVar) {
                    kqa kqaVar7 = lraVarArr[i43].h;
                    ArrayList arrayList6 = xraVar.n;
                    for (int i44 = 0; i44 < arrayList6.size(); i44++) {
                        dc7 dc7Var5 = (dc7) arrayList6.get(i44);
                        if (dc7Var5 != null && dc7Var5.I1() == longValue5) {
                            TLRPC.MessageMedia messageMedia = dc7Var5.k.media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                if (gmcVar != null) {
                                    tL_messageMediaPoll.poll = gmcVar;
                                }
                                dc7.t6(tL_messageMediaPoll, jmcVar);
                                xraVar.g(i44);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sqa sqaVar = this.z0;
        if (sqaVar != null) {
            canvas.save();
            canvas.translate(sqaVar.getX(), sqaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        sa1 sa1Var = this.I0;
        if (sa1Var != null) {
            int i = sa1Var.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(sa1Var.getX(), sa1Var.getY());
                sa1Var.setDrawOverlay(true);
                sa1Var.draw(canvas);
                sa1Var.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof lra) && this.V1 < this.T1) {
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
        lra[] lraVarArr = this.b0;
        float top = lraVarArr[0].getTop();
        gqa gqaVar = this.P;
        if (gqaVar != null && ((i = lraVarArr[0].y) == 8 || A0(i))) {
            top -= gqaVar.getVisualHeight();
        }
        canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + nm.M(12.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    public final int e0(int i) {
        ule uleVar = this.u1;
        return uleVar != null ? uleVar.h(i) : yle.v0(null, i, false);
    }

    public final void e1(int i, boolean z) {
        lra[] lraVarArr = this.b0;
        if (lraVarArr[0].y == i) {
            return;
        }
        lra lraVar = lraVarArr[1];
        lraVar.y = i;
        lraVar.setVisibility(0);
        k0();
        E1(true);
        this.a1 = z;
        Z0();
        m(!w0(i));
        M1(true);
    }

    public final void f(View view) {
        lra[] lraVarArr = this.b0;
        addView(view, Math.max(indexOfChild(lraVarArr[0]), indexOfChild(lraVarArr[1])) + 1, euh.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final void f1(String str) {
        boolean I3 = nm.I3(str);
        e eVar = this.k1;
        if (I3) {
            qk.n0(eVar, str, true, true);
        } else {
            f21.u(eVar.getParentActivity(), str);
        }
    }

    public final SpannableStringBuilder g() {
        if (this.N1 == null) {
            this.N1 = new SpannableStringBuilder();
            boolean p0 = p0();
            SpannableStringBuilder spannableStringBuilder = this.N1;
            if (p0) {
                spannableStringBuilder.append((CharSequence) fj6.M0(2131746233, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new to2(R.drawable.filled_premium_camera, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) fj6.M0(2131744229, null));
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

    public SparseArray<dc7> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        lra lraVar;
        lra lraVar2;
        pfb pfbVar;
        pfb pfbVar2;
        float f = 1.0f;
        lra[] lraVarArr = this.b0;
        if (lraVarArr != null && (lraVar = lraVarArr[0]) != null && (lraVar2 = lraVarArr[1]) != null && lraVar.r != null && lraVar2.r != null) {
            int i = lraVar.y;
            int i3 = lraVar2.y;
            boolean z = A0(i) || i == 8;
            boolean z2 = A0(i3) || i3 == 8;
            if (z || z2) {
                float visibilityFactor = 1.0f - lraVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - lraVarArr[1].r.getVisibilityFactor();
                lsa C1 = C1(lraVarArr[0].y);
                if (i == 8 || (C1 != null && (pfbVar2 = C1.s) != null && pfbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                lsa C12 = C1(i3);
                if (i3 != 8 && (C12 == null || (pfbVar = C12.s) == null || pfbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return nm.V1(visibilityFactor, f, Math.abs(lraVarArr[0].getTranslationX() / lraVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[1];
        if (lraVar != null && lraVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return lraVarArr[1].y;
            }
            if (Math.abs(lraVarArr[1].getTranslationX()) < lraVarArr[1].getMeasuredWidth() / 2.0f) {
                return lraVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public ch9 getCurrentListView() {
        zqa zqaVar;
        lra lraVar = this.b0[0];
        int i = lraVar.y;
        return i == 13 ? this.N.getCurrentListView() : i == 14 ? this.O.getCurrentListView() : (i != 12 || (zqaVar = this.M) == null) ? lraVar.h : zqaVar.a.E0;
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

    public lc9 getSearchOptionsItem() {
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
        gqa gqaVar = this.P;
        if (gqaVar != null && currentTabId == 8) {
            int currentAlbumId = gqaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return A1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public mdc getStoriesArea() {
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
            lra[] lraVarArr = this.b0;
            if (i >= lraVarArr.length) {
                return f;
            }
            lra lraVar = lraVarArr[i];
            if (lraVar != null) {
                f = ((1.0f - Math.abs(lraVar.getTranslationX() / getWidth())) * lraVar.y) + f;
            }
            i++;
        }
    }

    public ArrayList<cne> getThemeDescriptions() {
        ArrayList<cne> arrayList = new ArrayList<>();
        arrayList.add(new cne(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.t6));
        int i = yle.t8;
        arrayList.add(new cne(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        r7 r7Var = this.l0;
        if (r7Var != null) {
            arrayList.add(new cne(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        }
        r7 r7Var2 = this.k0;
        if (r7Var2 != null) {
            arrayList.add(new cne(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = yle.s8;
        ImageView imageView = this.t0;
        arrayList.add(new cne(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (bne) null, i3));
        arrayList.add(new cne(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (bne) null, yle.pi));
        sqa sqaVar = this.z0;
        arrayList.add(new cne(sqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.oi));
        arrayList.add(new cne(sqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.ni));
        arrayList.add(new cne(sqaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.qi));
        sa1 sa1Var = this.I0;
        if (sa1Var != null) {
            arrayList.add(new cne(sa1Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bne) null, yle.p7));
            arrayList.add(new cne(sa1Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bne) null, yle.o7));
            arrayList.add(new cne(sa1Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bne) null, yle.s7));
            arrayList.add(new cne(sa1Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bne) null, yle.u7));
        }
        final int i4 = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i4 >= lraVarArr.length) {
                return arrayList;
            }
            bne bneVar = new bne() { // from class: wpa
                @Override // bne
                public final void b() {
                    lra[] lraVarArr2 = nsa.this.b0;
                    int i5 = i4;
                    kqa kqaVar = lraVarArr2[i5].h;
                    if (kqaVar != null) {
                        int childCount = kqaVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = lraVarArr2[i5].h.getChildAt(i6);
                            if (childAt instanceof rsa) {
                                rsa rsaVar = (rsa) childAt;
                                for (int i7 = 0; i7 < 6; i7++) {
                                    rsaVar.a[i7].e.invalidate();
                                }
                            } else if (childAt instanceof l59) {
                                ((l59) childAt).x(0);
                            } else if (childAt instanceof q9f) {
                                ((q9f) childAt).i(0);
                            }
                        }
                    }
                }

                @Override // bne
                public final void a(float f) {
                }
            };
            arrayList.add(new cne(lraVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m8));
            arrayList.add(new cne(lraVarArr[i4].h, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.c6));
            arrayList.add(new cne(lraVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
            int i5 = yle.b6;
            arrayList.add(new cne(lraVarArr[i4].h, 0, new Class[]{th6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bne) null, i5));
            arrayList.add(new cne(lraVarArr[i4].h, 0, new Class[]{q9f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, bneVar, yle.h6));
            arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.I7));
            arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.J7));
            arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.K7));
            arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.L7));
            arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.M7));
            arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.N7));
            arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.O7));
            int i6 = yle.c7;
            arrayList.add(new cne(lraVarArr[i4].h, TLObject.FLAG_13, new Class[]{cpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i6));
            int i7 = yle.e7;
            arrayList.add(new cne(lraVarArr[i4].h, TLObject.FLAG_14, new Class[]{cpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i7));
            arrayList.add(new cne(lraVarArr[i4].h, 8, new Class[]{cpa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bne) null, yle.ij));
            arrayList.add(new cne(lraVarArr[i4].h, 0, new Class[]{th6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bne) null, i5));
            arrayList.add(new cne(lraVarArr[i4].h, TLObject.FLAG_13, new Class[]{yoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i6));
            arrayList.add(new cne(lraVarArr[i4].h, TLObject.FLAG_14, new Class[]{yoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i7));
            arrayList.add(new cne(lraVarArr[i4].h, TLObject.FLAG_13, new Class[]{fpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i6));
            arrayList.add(new cne(lraVarArr[i4].h, TLObject.FLAG_14, new Class[]{fpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i7));
            arrayList.add(new cne(lraVarArr[i4].h, TLObject.FLAG_13, new Class[]{rsa.class}, (Paint) null, (Drawable[]) null, bneVar, i6));
            arrayList.add(new cne(lraVarArr[i4].h, TLObject.FLAG_14, new Class[]{rsa.class}, (Paint) null, (Drawable[]) null, bneVar, i7));
            arrayList.add(new cne(lraVarArr[i4].h, 0, new Class[]{sy2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (bne) null, yle.ui));
            arrayList.add(new cne(lraVarArr[i4].h, TLObject.FLAG_13, new Class[]{sy2.class}, (Paint) null, (Drawable[]) null, bneVar, i6));
            arrayList.add(new cne(lraVarArr[i4].h, TLObject.FLAG_14, new Class[]{sy2.class}, (Paint) null, (Drawable[]) null, bneVar, i7));
            arrayList.add(new cne(lraVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (bne) null, yle.V6));
            arrayList.add(new cne(lraVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
            arrayList.add(new cne(lraVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.s6));
            i4++;
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(ora oraVar, e eVar, long j, int i) {
        String p = j > 0 ? faf.p(mk7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j))) : qe2.K(mk7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j)), false);
        if (p == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        zt6.x(sb, mk7.w1(eVar.getCurrentAccount()).S2, "/", p, "/a/");
        sb.append(i);
        oraVar.X0(R.drawable.media_share, new uka((Object) this, (Object) sb.toString(), (Object) eVar, (byte) 2), fj6.M0(2131744208, null), false, true);
    }

    public final boolean h0() {
        SparseArray[] sparseArrayArr;
        dc7 dc7Var;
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
                if (num.intValue() > 0 && (dc7Var = (dc7) sparseArrayArr[i].get(num.intValue())) != null && (message = dc7Var.k) != null && message.noforwards) {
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
        ara araVar = this.S;
        if (araVar == null || araVar.s == null) {
            return;
        }
        e eVar = this.k1;
        if (z && arrayList.size() > eVar.getMessagesController().r4.H2.f()) {
            h50.w(fj6.G(eVar.getMessagesController().r4.H2.f(), "StoriesPinLimit", new Object[0]), v41.b0(eVar), R.raw.chats_infotip, 36);
            return;
        }
        pfb pfbVar = araVar.s;
        int i = pfbVar.c;
        ArrayList arrayList2 = pfbVar.g;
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
        boolean z3 = arrayList3.size() > mk7.w1(i).r4.H2.f();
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
                pfbVar.d(true);
                yde ydeVar = new yde();
                ydeVar.id.addAll(arrayList2);
                ydeVar.peer = mk7.w1(i).n1(pfbVar.d);
                ConnectionsManager.getInstance(i).sendRequest(ydeVar, new bg1((byte) 13));
            }
            z2 = z3;
        }
        if (z2) {
            h50.w(fj6.G(eVar.getMessagesController().r4.H2.f(), "StoriesPinLimit", new Object[0]), v41.b0(eVar), R.raw.chats_infotip, 36);
        } else if (z) {
            v41.b0(eVar).I(R.raw.ic_pin, nm.X2(fj6.G(arrayList.size(), "StoriesPinned", new Object[0])), fj6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
        } else {
            h50.w(fj6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), v41.b0(eVar), R.raw.ic_unpin, 36);
        }
    }

    public final void i(ora oraVar) {
        final View[] viewArr = new View[2];
        final byte b = 0;
        viewArr[0] = oraVar.X0(R.drawable.msg_zoomin, new Runnable(this) { // from class: rpa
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
                        nsaVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        nsaVar.W1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, fj6.M0(2131748256, null), false, false);
        final byte b2 = 1;
        viewArr[1] = oraVar.X0(R.drawable.msg_zoomout, new Runnable(this) { // from class: rpa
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
                        nsaVar.V1(viewArr2[0], viewArr2[1]);
                        break;
                    default:
                        nsaVar.W1(viewArr2[0], viewArr2[1]);
                        break;
                }
            }
        }, fj6.M0(2131748255, null), false, false);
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
        lra lraVar;
        dqa dqaVar;
        int closestTab = getClosestTab();
        sqa sqaVar = this.z0;
        int i = -1;
        int i3 = sqaVar.S.get(sqaVar.n + (z ? 1 : -1), -1);
        gqa gqaVar = this.P;
        if (gqaVar != null) {
            if (A0(closestTab) || closestTab == 8) {
                pjf pjfVar = gqaVar.b;
                i = pjfVar.f0.get(pjfVar.J + (z ? 1 : -1), -1);
            } else if (A0(i3) || i3 == 8) {
                i = gqaVar.getCurrentAlbumId();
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
                lra[] lraVarArr = this.b0;
                lra lraVar2 = lraVarArr[0];
                if (lraVar2 != null && lraVar2.y == 13 && (dqaVar = this.N) != null) {
                    qs0 qs0Var = dqaVar.n;
                    if (!z) {
                    }
                }
                lra lraVar3 = lraVarArr[0];
                eqa eqaVar = this.O;
                if (lraVar3 != null && lraVar3.y == 14 && eqaVar != null) {
                    qs0 qs0Var2 = eqaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (lraVar = lraVarArr[0]) == null || lraVar.y != 13) && ((eqaVar == null || !eqaVar.h()) && (gqaVar == null || !gqaVar.f))) {
                    M1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    k0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    sqaVar.setEnabled(false);
                    lra lraVar4 = lraVarArr[1];
                    lraVar4.y = i3;
                    lraVar4.setVisibility(0);
                    this.a1 = z;
                    E1(true);
                    if (z) {
                        lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth());
                    } else {
                        lraVarArr[1].setTranslationX(-lraVarArr[0].getMeasuredWidth());
                    }
                    a1(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void j(kqa kqaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = kqaVar.getChildCount();
        View view = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = kqaVar.getChildAt(i3);
            if (childAt instanceof lp4) {
                view = childAt;
            }
        }
        if (view != null) {
            kqaVar.removeView(view);
        }
        getViewTreeObserver().addOnPreDrawListener(new wqa(this, kqaVar, sparseBooleanArray, (lp4) view, i));
    }

    public final boolean j0() {
        ArrayList arrayList;
        eqa eqaVar = this.O;
        if (eqaVar != null && eqaVar.h()) {
            return eqaVar.g();
        }
        gqa gqaVar = this.P;
        if (gqaVar == null || !gqaVar.f) {
            return false;
        }
        if (gqaVar.a()) {
            return true;
        }
        lsa reorderingAlbumAdapter = getReorderingAlbumAdapter();
        return (reorderingAlbumAdapter == null || (arrayList = this.y1) == null || arrayList.equals(reorderingAlbumAdapter.P())) ? false : true;
    }

    @Override // ui3
    public final void k(yi3 yi3Var) {
        e eVar = this.k1;
        if (eVar == null || !eVar.getMessagesController().S1().J(yi3Var.getDialogId())) {
            return;
        }
        eVar.getOrCreateStoryViewer().getClass();
        lmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
        Context context = eVar.getContext();
        long dialogId = yi3Var.getDialogId();
        fgb a = fgb.a((ch9) yi3Var.getParent());
        a.s += ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) ? nm.M(68.0f) : 0;
        orCreateStoryViewer.H(context, dialogId, a);
    }

    public final void k0() {
        nm.r(this.D0);
        pm1 pm1Var = this.B0;
        if (pm1Var.getTag() == null) {
            return;
        }
        pm1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(pm1Var, (Property<pm1, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(pm1Var, (Property<pm1, Float>) View.TRANSLATION_Y, (-nm.M(48.0f)) + this.F0));
        this.C0.setInterpolator(i63.g);
        this.C0.addListener(new tqa(this, (byte) 0));
        this.C0.start();
    }

    public final void k1(gh9 gh9Var) {
        if (gh9Var instanceof isa) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            return;
        }
        if (gh9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
            return;
        }
        xra xraVar = this.y;
        if (gh9Var == xraVar) {
            xraVar.r = null;
        }
    }

    @Override // ui3
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return false;
    }

    public final void m(boolean z) {
        lc9 lc9Var = this.j0;
        if (lc9Var == null || this.M1 == z) {
            return;
        }
        this.M1 = z;
        if (z || lc9Var.getAnimatedDrawable().e0 >= 20) {
            lc9Var.getAnimatedDrawable().L(this.M1 ? 50 : 100);
        } else {
            lc9Var.getAnimatedDrawable().L(0);
        }
        lc9Var.getAnimatedDrawable().start();
    }

    public boolean m0() {
        return !(this instanceof hl5);
    }

    public final void m1(int i) {
        sqa sqaVar;
        if (this.C1 || (sqaVar = this.z0) == null) {
            return;
        }
        this.R0 = true;
        sqaVar.h(null, i, sqaVar.T.get(i));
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
        sqa sqaVar = this.z0;
        if (sqaVar != null) {
            sqaVar.j(f, A0(i) ? 8 : i);
        }
        gqa gqaVar = this.P;
        if (gqaVar != null) {
            pjf pjfVar = gqaVar.b;
            if (A0(i)) {
                pjfVar.h(f, z1(i));
            } else if (i == 8) {
                pjfVar.h(f, 0);
            }
        }
    }

    public boolean o0() {
        return false;
    }

    public final void o1(ArrayList arrayList, dxb dxbVar) {
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i >= lraVarArr.length) {
                if (this.d == 0) {
                    cra craVar = this.Q;
                    craVar.d = dxbVar;
                    craVar.e = arrayList;
                }
                T1(true);
                for (int i3 = 0; i3 < lraVarArr.length; i3++) {
                    lra lraVar = lraVarArr[i3];
                    if (lraVar.y == 7 && lraVar.h.getAdapter() != null) {
                        nm.t2(lraVarArr[i3].h);
                    }
                }
                return;
            }
            lra lraVar2 = lraVarArr[i];
            if (lraVar2.y == 7 && lraVar2.h.getAdapter() != null && lraVarArr[i].h.getAdapter().b() != 0 && this.k1.getMessagesController().S1().j.size() > 0) {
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
            lra[] lraVarArr = this.b0;
            if (i >= lraVarArr.length) {
                return;
            }
            kqa kqaVar = lraVarArr[i].h;
            if (kqaVar != null) {
                kqaVar.getViewTreeObserver().addOnPreDrawListener(new xqa(this, i, b));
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
        nsa nsaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        fra fraVar = this.s1;
        int i6 = 0;
        int height = fraVar.f() != null ? fraVar.f().getHeight() : 0;
        if (height == 0) {
            height = View.MeasureSpec.getSize(i3);
        }
        setMeasuredDimension(size, height);
        int childCount = getChildCount();
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt == null || childAt.getVisibility() == 8) {
                nsaVar = this;
                i4 = i;
            } else if (childAt instanceof lra) {
                nsaVar = this;
                i4 = i;
                nsaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(height, TLObject.FLAG_30), 0);
                kqa kqaVar = ((lra) childAt).h;
                kqaVar.setPadding(kqaVar.getPaddingLeft(), kqaVar.i3, kqaVar.getPaddingRight(), kqaVar.j3);
            } else {
                nsaVar = this;
                i4 = i;
                i5 = i3;
                nsaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                i6++;
                this = nsaVar;
                i = i4;
                i3 = i5;
            }
            i5 = i3;
            i6++;
            this = nsaVar;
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
                    an5 an5Var = this.t1;
                    if (an5Var != null) {
                        an5Var.f(true);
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
                    lra[] lraVarArr = this.b0;
                    if (z && (!this.a1 ? x < 0 : x > 0)) {
                        if (!i1(motionEvent, x < 0)) {
                            this.n1 = true;
                            this.m1 = false;
                            lraVarArr[0].setTranslationX(0.0f);
                            lraVarArr[1].setTranslationX(this.a1 ? lraVarArr[0].getMeasuredWidth() : -lraVarArr[0].getMeasuredWidth());
                            n1(0.0f, lraVarArr[1].y);
                            a1(getTabProgress());
                        }
                    }
                    if (this.n1 && !this.m1) {
                        if (Math.abs(x) >= nm.d1(true, 0.3f) && Math.abs(x) > abs) {
                            i1(motionEvent, x < 0);
                        }
                    } else if (this.m1) {
                        lraVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth() + x);
                        } else {
                            lraVarArr[1].setTranslationX(x - lraVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / lraVarArr[0].getMeasuredWidth();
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
                        n1(abs2, lraVarArr[1].y);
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
            k2d b2 = mk7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j));
            return b2 != null && b2.bot && b2.bot_can_edit;
        }
        if (z0()) {
            return true;
        }
        return eVar != null && eVar.getMessagesController().S1().g(j);
    }

    public final boolean p0() {
        k2d b2;
        long j = this.c1;
        return j > 0 && (b2 = mk7.w1(this.k1.getCurrentAccount()).b2(Long.valueOf(j))) != null && b2.bot;
    }

    public final void p1(int i, int i3, int i4, int i5) {
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        n();
        byte b = 0;
        eqa eqaVar = this.O;
        if (eqaVar != null) {
            if (eqaVar.Q != i3 || eqaVar.R != i4) {
                eqaVar.Q = i3;
                eqaVar.R = i4;
                eqaVar.setClipChildren(i3 == 0 && i4 == 0);
                eqaVar.h.setClipChildren(i3 == 0 && i4 == 0);
                eqaVar.q();
            }
            K1();
        }
        for (lra lraVar : this.b0) {
            if (lraVar != null) {
                lraVar.setClipChildren(false);
                N1(lraVar);
                setPageOverscan(lraVar.h);
                int paddingTop = lraVar.h.getPaddingTop();
                kqa kqaVar = lraVar.h;
                int paddingLeft = kqaVar.getPaddingLeft();
                kqa kqaVar2 = lraVar.h;
                int V = V(lraVar.y);
                kqaVar2.k3 = V;
                int paddingRight = lraVar.h.getPaddingRight();
                kqa kqaVar3 = lraVar.h;
                int U = U(z0());
                kqaVar3.l3 = U;
                kqaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - lraVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    nm.K(lraVar.h, new lpa(lraVar, paddingTop2, b));
                }
                lraVar.r.setPadding(0, i, 0, i5);
                zqa zqaVar = this.M;
                if (zqaVar != null && zqaVar.getParent() == lraVar) {
                    r1(nm.M(56.0f) + i, zqaVar);
                }
                dqa dqaVar = this.N;
                if (dqaVar != null && dqaVar.getParent() == lraVar) {
                    r1(i, dqaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public boolean q() {
        return !(this instanceof hl5);
    }

    public final boolean q0() {
        e eVar;
        if (this.W0 == null || (eVar = this.k1) == null) {
            return false;
        }
        return qe2.V(eVar.getMessagesController().O0(Long.valueOf(this.W0.id)));
    }

    public final void q1(int i, boolean z) {
        this.r0.a(i, z);
        gva gvaVar = this.f;
        if (gvaVar != null) {
            gvaVar.a0(i, z);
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
        lra lraVar;
        lra[] lraVarArr = this.b0;
        if (lraVarArr != null && (lraVar = lraVarArr[0]) != null) {
            boolean n0 = n0(lraVar.y);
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
            gva gvaVar = this.f;
            if (gvaVar != null) {
                if (z) {
                    S1();
                    gvaVar.h0();
                } else {
                    gvaVar.M();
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
            this.E1.addListener(new uqa(this, z, b));
            this.E1.start();
            if (z) {
                S1();
            }
        }
    }

    public void setChatInfo(dxb dxbVar) {
        dxb dxbVar2 = this.W0;
        boolean z = dxbVar2 != null && dxbVar2.stories_pinned_available;
        this.W0 = dxbVar;
        if (dxbVar != null) {
            long j = dxbVar.migrated_from_chat_id;
            if (j != 0 && this.V0 == 0) {
                this.V0 = -j;
                int i = 0;
                while (true) {
                    dsa[] dsaVarArr = this.i1;
                    if (i >= dsaVarArr.length) {
                        break;
                    }
                    if (dsaVarArr[i].b[1].size() == 0) {
                        dsa dsaVar = dsaVarArr[i];
                        dsaVar.j[1] = this.W0.migrated_from_max_id;
                        dsaVar.i[1] = false;
                    }
                    i++;
                }
            }
        }
        dxb dxbVar3 = this.W0;
        if (dxbVar3 == null || z == dxbVar3.stories_pinned_available) {
            return;
        }
        sqa sqaVar = this.z0;
        if (sqaVar != null) {
            sqaVar.setInitialTabId(o0() ? 9 : 8);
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

    public void setForwardRestrictedHint(an5 an5Var) {
        this.t1 = an5Var;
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
                sqa sqaVar = this.z0;
                int currentTabId = sqaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && q0() && currentTabId != sqaVar.getFirstTabId()) {
                    int firstTabId = sqaVar.getFirstTabId();
                    sqaVar.setInitialTabId(firstTabId);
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
            lra[] lraVarArr = this.b0;
            if (i6 >= lraVarArr.length) {
                break;
            }
            lraVarArr[i6].setTranslationY(this.B1);
            i6++;
        }
        dn3 dn3Var = this.G0;
        if (dn3Var == null) {
            sa1 sa1Var = this.I0;
            if (sa1Var != null) {
                sa1Var.setTranslationY(nm.M(48.0f) + i3);
            }
        } else if (dn3Var != null) {
            dn3Var.setTranslationY(this.B1);
        }
        this.F0 = i3;
        pm1 pm1Var = this.B0;
        pm1Var.setTranslationY((pm1Var.getTag() == null ? -nm.M(48.0f) : 0) + this.F0);
    }

    public void setPagesGlassEngine(d65 d65Var) {
        this.W1 = d65Var;
        eqa eqaVar = this.O;
        if (eqaVar != null) {
            eqaVar.setGlassEngine(d65Var);
        }
        for (lra lraVar : this.b0) {
            if (lraVar != null) {
                lraVar.h.setCaptureSectionsDecoratorAllowed(true);
                d65Var.b(lraVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            lra[] lraVarArr = this.b0;
            if (lraVarArr != null) {
                for (lra lraVar : lraVarArr) {
                    if (lraVar != null) {
                        kqa kqaVar = lraVar.h;
                        int paddingLeft = kqaVar.getPaddingLeft();
                        kqa kqaVar2 = lraVar.h;
                        int i3 = kqaVar2.i3;
                        int paddingRight = kqaVar2.getPaddingRight();
                        kqa kqaVar3 = lraVar.h;
                        int U = U(z0());
                        kqaVar3.l3 = U;
                        kqaVar.setPadding(paddingLeft, i3, paddingRight, U);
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
            lra[] lraVarArr = this.b0;
            if (i >= lraVarArr.length) {
                return;
            }
            I1(lraVarArr[i], true);
            i++;
        }
    }

    public void setUserInfo(l2d l2dVar) {
        l2d l2dVar2 = this.X0;
        boolean z = l2dVar2 != null && l2dVar2.stories_pinned_available;
        this.X0 = l2dVar;
        T1(true);
        if (l2dVar == null || z == l2dVar.stories_pinned_available) {
            return;
        }
        m1(8);
    }

    public void setVisibleHeight(int i) {
        int M;
        this.D1 = i;
        int i3 = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i3 >= lraVarArr.length) {
                break;
            }
            p42 p42Var = lraVarArr[i3].r;
            int measuredHeight = getMeasuredHeight();
            lra lraVar = lraVarArr[i3];
            p42 p42Var2 = lraVar.r;
            int i4 = lraVar.y;
            boolean z = i4 == 8 || A0(i4);
            int M2 = nm.M(12.0f) + nm.M(48.0f) + this.S1 + (z ? nm.M(42.0f) : 0);
            if (p42Var2.a.getMeasuredHeight() > 0) {
                M = p42Var2.a.getMeasuredHeight();
            } else {
                M = nm.M(z ? 160.0f : 96.0f);
            }
            float f = (-(measuredHeight - Math.max(i, nm.M(30.0f) + (((M2 << 1) + M) - (p42Var2.getPaddingTop() - p42Var2.getPaddingBottom()))))) / 2.0f;
            p42Var.setTranslationY(f);
            lraVarArr[i3].n.setTranslationY(-f);
            i3++;
        }
        dqa dqaVar = this.N;
        if (dqaVar != null) {
            dqaVar.setVisibleHeight(i);
        }
        eqa eqaVar = this.O;
        if (eqaVar != null) {
            eqaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        lra lraVar;
        lra[] lraVarArr = this.b0;
        if (lraVarArr != null && (lraVar = lraVarArr[0]) != null && (!this.d1 || !n0(lraVar.y))) {
            boolean n0 = n0(lraVarArr[0].y);
            int i = this.f1[n0 ? 1 : 0];
            if (i != T(n0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        lra[] lraVarArr = this.b0;
        if (lraVarArr == null) {
            return false;
        }
        for (lra lraVar : lraVarArr) {
            if (lraVar != null && lraVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final boolean u0() {
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[0];
        return (lraVar == null || lraVar.h.getFastScroll() == null || !lraVarArr[0].h.getFastScroll().n) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u1(int i, boolean z) {
        int i3;
        lra R;
        pra praVar;
        if (z && getY() != 0.0f && this.c) {
            return;
        }
        if (z && n0(i) && Y(i) <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.c1);
        bundle.putLong("topic_id", this.d);
        dsa[] dsaVarArr = this.i1;
        if (z && (R = R(0)) != null) {
            ArrayList arrayList = dsaVarArr[0].e;
            int K0 = R.s.K0();
            if (K0 >= 0) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        praVar = null;
                        break;
                    } else {
                        if (K0 <= ((pra) arrayList.get(i4)).b) {
                            praVar = (pra) arrayList.get(i4);
                            break;
                        }
                        i4++;
                    }
                }
                if (praVar == null) {
                    praVar = (pra) h50.g(1, arrayList);
                }
                if (praVar != null) {
                    i3 = praVar.c;
                    if (i != 9) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                    } else if (i == 8) {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                    } else {
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                    }
                    ea1 ea1Var = new ea1(dsaVarArr[0].q, i3, bundle);
                    ea1Var.Q = new hj8((Object) this, (byte) 17);
                    this.k1.presentFragment(ea1Var);
                }
            }
        }
        i3 = 0;
        if (i != 9) {
        }
        ea1 ea1Var2 = new ea1(dsaVarArr[0].q, i3, bundle);
        ea1Var2.Q = new hj8((Object) this, (byte) 17);
        this.k1.presentFragment(ea1Var2);
    }

    @Override // rle
    public final void updateColors() {
        try {
            this.v1.a(e0(yle.X5));
            ff0 ff0Var = this.u0;
            if (ff0Var != null) {
                ff0Var.a(e0(yle.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(yle.s8));
            }
            G1();
            invalidate();
            for (lra lraVar : this.b0) {
                if (lraVar != null && lraVar.P) {
                    lraVar.invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final boolean v0() {
        eqa eqaVar = this.O;
        if (eqaVar != null && eqaVar.h()) {
            return true;
        }
        gqa gqaVar = this.P;
        return gqaVar != null && gqaVar.f;
    }

    public final void v1(int i) {
        int z1 = z1(getClosestTab());
        gqa gqaVar = this.P;
        if (z1 != i) {
            if (gqaVar != null) {
                gqaVar.b.f(i, gqaVar.d.i(i));
                return;
            }
            return;
        }
        gqaVar.setReorderingAlbums(true);
        msa A1 = A1(i);
        ara araVar = A1.c;
        lra R = R(A1.a);
        if (R == null) {
            return;
        }
        kqa kqaVar = R.h;
        for (int i3 = 0; i3 < kqaVar.getChildCount(); i3++) {
            View childAt = kqaVar.getChildAt(i3);
            if (childAt instanceof qsa) {
                ((qsa) childAt).l(true, true);
            }
        }
        if (araVar != null) {
            if (!araVar.y) {
                araVar.y = true;
            }
            this.y1 = araVar.P();
        }
        M1(true);
    }

    public final void w() {
        vd5 vd5Var;
        View[] viewPages;
        dqa dqaVar = this.N;
        if (dqaVar != null && (viewPages = dqaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof bt0) {
                    ((bt0) view).h.c();
                }
            }
        }
        lra[] lraVarArr = this.b0;
        if (lraVarArr != null) {
            for (lra lraVar : lraVarArr) {
                if (lraVar != null && (vd5Var = lraVar.O) != null) {
                    vd5Var.c();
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
            lra[] lraVarArr = this.b0;
            if (i >= lraVarArr.length) {
                return;
            }
            int childCount = lraVarArr[i].h.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = lraVarArr[i].h.getChildAt(i3);
                if (childAt instanceof sy2) {
                    ImageReceiver photoImage = ((sy2) childAt).getPhotoImage();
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
        dqa dqaVar;
        zqa zqaVar;
        eqa eqaVar;
        lra[] lraVarArr = this.b0;
        int length = lraVarArr.length;
        for (int i = 0; i < length; i++) {
            lra lraVar = lraVarArr[i];
            if (lraVar != null && lraVar.getVisibility() == 0) {
                if (lraVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (tjf.c(lraVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        lraVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (lraVar.y == 14 && (eqaVar = this.O) != null && eqaVar.getParent() == lraVar) {
                    for (View view : eqaVar.h.getViewPages()) {
                        if ((view instanceof i49) && view.getVisibility() == 0) {
                            xa xaVar = ((i49) view).f;
                            vm0.a(xaVar, canvas, rectF, xaVar, viewGroup);
                        }
                    }
                } else {
                    ch9 currentListView = (lraVar.y == 12 && (zqaVar = this.M) != null && zqaVar.getParent() == lraVar) ? zqaVar.a.E0 : (lraVar.y == 13 && (dqaVar = this.N) != null && dqaVar.getParent() == lraVar) ? dqaVar.getCurrentListView() : lraVar.h;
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
        msa A1 = A1(z1(getClosestTab()));
        ara araVar = A1.c;
        if (araVar != null && araVar.s != null) {
            ArrayList P = araVar.P();
            ArrayList arrayList = this.y1;
            boolean z2 = (arrayList == null || arrayList.equals(P)) ? false : true;
            if (z) {
                if (this.y1 == null || z2) {
                    araVar.s.C(P, true);
                }
            } else if (z2) {
                araVar.s.C(this.y1, false);
                araVar.f();
            }
        }
        this.y1 = null;
        gqa gqaVar = this.P;
        if (z) {
            gqaVar.setReorderingAlbums(false);
        } else {
            gqaVar.d(false, false);
        }
        lra R = R(A1.a);
        if (R != null) {
            kqa kqaVar = R.h;
            for (int i = 0; i < kqaVar.getChildCount(); i++) {
                View childAt = kqaVar.getChildAt(i);
                if (childAt instanceof qsa) {
                    ((qsa) childAt).l(false, true);
                }
            }
        }
        if (araVar == null || !araVar.y) {
            return;
        }
        araVar.y = false;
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
        lra R = R(0);
        if (R != null && R.getMeasuredHeight() > 0 && R.getMeasuredWidth() > 0) {
            try {
                bitmap = Bitmap.createBitmap(R.getMeasuredWidth(), R.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            } catch (Exception e) {
                ug4.g(e, true);
                bitmap = null;
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                this.x1 = true;
                R.h.draw(new Canvas(bitmap2));
                View view = new View(R.getContext());
                view.setBackground(new BitmapDrawable(bitmap2));
                R.addView(view);
                nsaVar = this;
                view.animate().alpha(0.0f).setDuration(200L).setListener(new d22(nsaVar, view, R, bitmap2, (byte) 5)).start();
                R.h.setAlpha(0.0f);
                R.h.animate().alpha(1.0f).setUpdateListener(new f8a(R, (byte) 12)).setDuration(200L).start();
                gsa gsaVar = nsaVar.j1;
                int[] iArr = gsaVar.c;
                arrayList = gsaVar.n[0].a;
                dsa[] dsaVarArr = nsaVar.i1;
                dsa dsaVar = dsaVarArr[0];
                int[] iArr2 = dsaVar.f;
                iArr2[1] = 0;
                b = dsaVar.q;
                if (b != 0) {
                    iArr2[0] = iArr[0];
                } else if (b == 1) {
                    iArr2[0] = iArr[6];
                } else {
                    iArr2[0] = iArr[7];
                }
                dsaVar.h = false;
                long j = nsaVar.c1;
                nsaVar.C0(0, !gj3.B(j) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
                nsaVar.N0(false);
                nsaVar.s1.d0();
                boolean B = gj3.B(j);
                for (i = 0; i < arrayList.size(); i++) {
                    dc7 dc7Var = (dc7) arrayList.get(i);
                    dsa dsaVar2 = dsaVarArr[0];
                    byte b2 = dsaVar2.q;
                    if (b2 == 0) {
                        dsaVar2.a(dc7Var, 0, false, B);
                    } else if (b2 == 1) {
                        if (dc7.f4(dc7Var.k)) {
                            dsaVarArr[0].a(dc7Var, 0, false, B);
                        }
                    } else if (!dc7.f4(dc7Var.k)) {
                        dsaVarArr[0].a(dc7Var, 0, false, B);
                    }
                }
            }
        }
        nsaVar = this;
        gsa gsaVar2 = nsaVar.j1;
        int[] iArr3 = gsaVar2.c;
        arrayList = gsaVar2.n[0].a;
        dsa[] dsaVarArr2 = nsaVar.i1;
        dsa dsaVar3 = dsaVarArr2[0];
        int[] iArr22 = dsaVar3.f;
        iArr22[1] = 0;
        b = dsaVar3.q;
        if (b != 0) {
        }
        dsaVar3.h = false;
        long j3 = nsaVar.c1;
        nsaVar.C0(0, !gj3.B(j3) ? TLObject.FLAG_31 : ConnectionsManager.DEFAULT_DATACENTER_ID, 0, true);
        nsaVar.N0(false);
        nsaVar.s1.d0();
        boolean B2 = gj3.B(j3);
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
                lra[] lraVarArr = this.b0;
                float x = lraVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                this.b1 = Math.abs(x) < ((float) lraVarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f8a(this, (byte) 11));
                boolean z = this.b1;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x);
                    boolean z2 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], (Property<lra, Float>) property, 0.0f), ObjectAnimator.ofFloat(lraVarArr[1], (Property<lra, Float>) property, r14.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], (Property<lra, Float>) property, 0.0f), ObjectAnimator.ofFloat(lraVarArr[1], (Property<lra, Float>) property, -r14.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = lraVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z3 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], (Property<lra, Float>) property, -r8.getMeasuredWidth()), ObjectAnimator.ofFloat(lraVarArr[1], (Property<lra, Float>) property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], (Property<lra, Float>) property, r8.getMeasuredWidth()), ObjectAnimator.ofFloat(lraVarArr[1], (Property<lra, Float>) property, 0.0f), ofFloat);
                    }
                }
                this.Y0.setInterpolator(j2);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (nm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                this.Y0.setDuration(Math.max(ex7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r0) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                this.Y0.addListener(new tqa(this, b));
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
        sqa sqaVar = this.z0;
        if (sqaVar.e(sqaVar.getCurrentTabId())) {
            return;
        }
        int firstTabId = sqaVar.getFirstTabId();
        sqaVar.setInitialTabId(firstTabId);
        this.b0[0].y = firstTabId;
        E1(false);
        int[] iArr = this.j1.a;
        this.Q0 = (iArr[0] < 0 || iArr[1] < 0) ? sqaVar.getCurrentTabId() : -1;
    }

    public boolean z0() {
        return false;
    }

    public final int z1(int i) {
        msa B1 = B1(i);
        if (B1 == null) {
            return -1;
        }
        return B1.b;
    }

    public void R0() {
    }

    public void X0() {
    }

    @Override // ui3
    public final void r() {
    }

    public void Q0(SparseArray sparseArray) {
    }

    public void Y0(boolean z) {
    }

    public int j1(int i) {
        return i;
    }

    @Override // ui3
    public final void o(yi3 yi3Var) {
    }

    @Override // ui3
    public final void u(yi3 yi3Var) {
    }

    @Override // ui3
    public final void v(yi3 yi3Var) {
    }
}
