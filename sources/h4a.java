// default package

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class h4a extends nz0 implements fq7, ww4 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final cwc W1;
    public tw4 X1;
    public final cz4 Y1;
    public final String Z1;
    public final Runnable a2;
    public final c4a b2;
    public final LinearLayout c2;
    public final long d2;
    public final n92 e2;
    public final b9c f2;
    public final n57 g2;
    public final LinearLayout h2;
    public final e61 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final d4a n2;
    public jgf o2;
    public int p2;
    public final jm2[] q2;
    public boolean r2;
    public final k25 s2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h4a(Context context, int i, final cwc cwcVar, final cz4 cz4Var, long j, Runnable runnable, final boolean z, final boolean z2) {
        super(context, null, true, false, 2, null);
        float f;
        long j2;
        Integer num;
        Integer num2;
        int u0;
        int i2;
        boolean z3;
        int i3;
        jac jacVar;
        int i4;
        this.l2 = false;
        this.m2 = false;
        this.p2 = -2;
        this.q2 = new jm2[1];
        this.r2 = false;
        boolean z4 = j == yhf.h(i).e();
        this.R1 = z4;
        this.O0 = (byte) 4;
        D();
        this.B1 = pm.M(4.0f);
        this.C1 = pm.M(-10.0f);
        if (z4) {
            this.k2 = true;
        }
        this.S1 = i;
        this.T1 = j;
        this.W1 = cwcVar;
        if (cwcVar == null || !cwcVar.auction) {
            f = 4.0f;
        } else {
            f = 4.0f;
            this.X1 = xw4.c(i).l(cwcVar.id, this);
        }
        this.Y1 = cz4Var;
        this.a2 = runnable;
        this.U1 = z;
        this.V1 = z2;
        if (z) {
            this.l2 = true;
        } else if (z2) {
            this.l2 = false;
        }
        this.t1 = 0.2f;
        if (j >= 0) {
            j2 = 0;
            this.Z1 = hif.l(rd7.w1(i).b2(Long.valueOf(j)));
        } else {
            j2 = 0;
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
            this.Z1 = O0 == null ? "" : O0.title;
        }
        n92 n92Var = new n92(this.K0, context, false);
        this.e2 = n92Var;
        n92Var.setDelegate(new qh7((byte) 27));
        c4a c4aVar = new c4a(this, context);
        this.b2 = c4aVar;
        Drawable d = ro8.d(null, i, j, eve.I.o());
        c4aVar.O(d);
        k25 k25Var = new k25();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof gi7) {
                gi7 gi7Var = (gi7) d;
                if (gi7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = gi7Var.a;
                    if (iArr != null && iArr.length > 0) {
                        num = Integer.valueOf(iArr[0]);
                    }
                }
            }
            num = null;
        }
        if (num != null) {
            u0 = num.intValue();
            num2 = num;
        } else {
            num2 = num;
            u0 = eve.u0(eve.b5, this.K0);
        }
        k25Var.a(u0);
        this.s2 = num2 == null ? k25Var : null;
        zm0 zm0Var = new zm0(k25Var, k25Var, k25Var);
        ave aveVar = this.K0;
        int i5 = eve.b5;
        zm0Var.q(new sm0(i5, aveVar));
        zm0Var.s(pm.M(20.0f));
        zm0Var.r(pm.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c2 = linearLayout;
        linearLayout.setOrientation(1);
        if (cwcVar == null) {
            boolean z5 = z4;
            i2 = 6;
            if (cz4Var != null) {
                if (cz4Var.b != null) {
                    hac hacVar = new hac();
                    hacVar.unclaimed = true;
                    hacVar.via_giveaway = false;
                    hacVar.days = cz4Var.d() * 30;
                    hacVar.flags |= 4;
                    hacVar.currency = cz4Var.a();
                    long e = cz4Var.e();
                    hacVar.amount = e;
                    z3 = z5;
                    if (cz4Var.g != null) {
                        i3 = i5;
                        hacVar.amount = (long) (Math.pow(10.0d, vj0.h().g(hacVar.currency) - 6) * e);
                    } else {
                        i3 = i5;
                    }
                    hacVar.message = new h1d();
                    this.f2 = hacVar;
                    jacVar = hacVar;
                } else {
                    z3 = z5;
                    i3 = i5;
                    if (cz4Var.a != null) {
                        jac jacVar2 = new jac();
                        jacVar2.days = cz4Var.d() * 30;
                        jacVar2.currency = cz4Var.a();
                        long e2 = cz4Var.e();
                        jacVar2.amount = e2;
                        if (cz4Var.g != null) {
                            jacVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(jacVar2.currency) - 6) * e2);
                        }
                        jacVar2.flags |= 2;
                        jacVar2.message = new h1d();
                        this.f2 = jacVar2;
                        jacVar = jacVar2;
                    }
                }
            }
            zi4.h("SendGiftSheet with no star gift and no premium tier");
            throw null;
        }
        i2 = 6;
        ccc cccVar = new ccc();
        cccVar.gift = cwcVar;
        cccVar.flags |= 2;
        cccVar.message = new h1d();
        cccVar.convert_stars = cwcVar.convert_stars;
        cccVar.forceIn = true;
        this.f2 = cccVar;
        z3 = z4;
        i3 = i5;
        jacVar = cccVar;
        if (jacVar instanceof ccc) {
            ccc cccVar2 = (ccc) jacVar;
            boolean z6 = this.l2;
            cccVar2.can_upgrade = z6 || (z3 && cwcVar != null && cwcVar.can_upgrade);
            cccVar2.upgrade_stars = (z3 || !z6) ? j2 : cwcVar.upgrade_stars;
            cccVar2.convert_stars = z6 ? j2 : cwcVar.convert_stars;
        }
        ogc ogcVar = new ogc();
        ogcVar.id = 1;
        ogcVar.dialog_id = j;
        ogcVar.from_id = rd7.w1(i).C1(yhf.h(i).e());
        ogcVar.peer_id = rd7.w1(i).C1(j);
        ogcVar.action = jacVar;
        long Q1 = cwcVar != null ? rd7.w1(i).Q1(j) : j2;
        this.d2 = Q1;
        n57 n57Var = new n57(i, ogcVar, false, false);
        this.g2 = n57Var;
        byte b = 1;
        n92Var.a0(n57Var, true);
        linearLayout.addView(n92Var, f2i.t(-1, -1, jq7.D1, 0, Q1 > j2 ? 0 : 8, 0, 8));
        c4aVar.addView(linearLayout, f2i.e(-1, -1, jq7.D1));
        d4a d4aVar = new d4a(this, context, (gla) this.b, md6.M0(cwcVar != null ? 2131749998 : 2131749997, null), rd7.w1(i).r4.W1.f(), this.K0, zm0Var, i);
        this.n2 = d4aVar;
        bu3 bu3Var = d4aVar.b;
        bu3Var.getEditText().addTextChangedListener(new tj());
        bu3Var.a0 = true;
        d4aVar.setShowLimitWhenNear(50);
        this.J1 = bu3Var;
        d4aVar.setShowLimitOnFocus(true);
        d4aVar.setDivider(false);
        la3 la3Var = new la3(d4aVar, (byte) 21);
        bu3Var.getEditText().setImeOptions(i2);
        bu3Var.getEditText().setOnEditorActionListener(new jx1(la3Var, b));
        int i6 = this.v0;
        d4aVar.setPadding(i6, 0, i6, 0);
        e4a e4aVar = new e4a();
        e4aVar.C = false;
        e4aVar.m = false;
        e4aVar.n(350L);
        e4aVar.o(q33.h);
        e4aVar.D = (byte) 40;
        this.m1.setItemAnimator(e4aVar);
        this.o2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(eve.u0(i7, this.K0));
        int i8 = this.v0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.v0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, f2i.e(-1, -2, 87));
        View view = new View(context);
        fwe.h(eve.E5, this.K0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(f2i.z(-1.0f), f2i.z(1.0f / pm.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(cwcVar == null ? 0.0f : cwcVar.availability_remains / cwcVar.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pm.M(6.0f);
        int i11 = eve.U6;
        Drawable Z = eve.Z(M, eve.u0(i11, this.K0));
        bwe M2 = fwe.M(i11);
        ave aveVar2 = this.K0;
        frameLayout.setBackground(Z);
        fwe.j(frameLayout, Z, M2, null, aveVar2);
        if (cwcVar != null) {
            if (cwcVar.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.j2 = frameLayout2;
                frameLayout2.addView(frameLayout, f2i.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                fwe.h(i7, this.K0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(pm.o());
                int i12 = eve.A6;
                fwe.X(textView, i12, this.K0);
                if (cwcVar != null) {
                    textView.setText(md6.H(',', "Gift2AvailabilityLeft", cwcVar.availability_remains));
                }
                TextView m = qm8.m(frameLayout, textView, f2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m.setTextSize(1, 13.0f);
                m.setGravity(21);
                m.setTypeface(pm.o());
                fwe.X(m, i12, this.K0);
                if (cwcVar != null) {
                    m.setText(md6.H(',', "Gift2AvailabilitySold", cwcVar.availability_total - cwcVar.availability_remains));
                }
                frameLayout.addView(m, f2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View f4aVar = new f4a(context, cwcVar, i10);
                int M3 = pm.M(6.0f);
                int i13 = eve.xi;
                Drawable Z2 = eve.Z(M3, eve.u0(i13, this.K0));
                bwe M4 = fwe.M(i13);
                ave aveVar3 = this.K0;
                f4aVar.setBackground(Z2);
                fwe.j(f4aVar, Z2, M4, null, aveVar3);
                frameLayout.addView(f4aVar, f2i.e(-1, -1, jq7.D1));
                e10 e10Var = new e10(context, i10, (byte) 1);
                e10Var.setWillNotDraw(false);
                frameLayout.addView(e10Var, f2i.e(-1, -1, jq7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(pm.o());
                textView2.setTextColor(-1);
                if (cwcVar != null) {
                    textView2.setText(md6.H(',', "Gift2AvailabilityLeft", cwcVar.availability_remains));
                }
                e10Var.addView(textView2, f2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(pm.o());
                textView3.setTextColor(-1);
                if (cwcVar != null) {
                    textView3.setText(md6.H(',', "Gift2AvailabilitySold", cwcVar.availability_total - cwcVar.availability_remains));
                }
                e10Var.addView(textView3, f2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                e61 e61Var = new e61(this.K0, context, true);
                this.i2 = e61Var;
                e61Var.f();
                X0(false);
                linearLayout2.addView(e61Var, f2i.t(-1, 48, jq7.D1, 10, 10, 10, 10));
                e61Var.setOnClickListener(new p00(this, j, context, runnable, cwcVar, (byte) 3));
                nt ntVar = this.l1;
                this.I1 = true;
                ntVar.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), pm.M(200.0f));
                a89 a89Var = this.m1;
                int i14 = this.v0;
                a89Var.setPadding(i14, 0, i14, pm.M(68 + ((cwcVar == null && cwcVar.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new g4a(this));
                this.m1.setOnItemClickListener(new o79() { // from class: b4a
                    @Override // o79
                    public final void f(int i15, View view2) {
                        cwc cwcVar2;
                        h4a h4aVar = h4a.this;
                        cwc cwcVar3 = h4aVar.W1;
                        boolean z7 = h4aVar.R1;
                        n92 n92Var2 = h4aVar.e2;
                        b9c b9cVar = h4aVar.f2;
                        n57 n57Var2 = h4aVar.g2;
                        jgf jgfVar = h4aVar.o2;
                        if (!h4aVar.I1) {
                            i15--;
                        }
                        zef G = jgfVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !h4aVar.k2;
                                h4aVar.k2 = z8;
                                if (b9cVar instanceof ccc) {
                                    ((ccc) b9cVar).name_hidden = z8;
                                }
                                n57Var2.q6();
                                n92Var2.a0(n57Var2, true);
                                h4aVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -h4aVar.p2;
                                    h4aVar.p2 = i17;
                                    pm.F3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = h4aVar.l2;
                                h4aVar.l2 = !z9;
                                if (b9cVar instanceof ccc) {
                                    ccc cccVar3 = (ccc) b9cVar;
                                    cccVar3.can_upgrade = !z9 || (z7 && (cwcVar2 = cwcVar) != null && cwcVar2.can_upgrade);
                                    cccVar3.upgrade_stars = (z7 || z9) ? 0L : cwcVar3.upgrade_stars;
                                    cccVar3.convert_stars = z9 ? cwcVar3.convert_stars : 0L;
                                }
                                n57Var2.q6();
                                n92Var2.a0(n57Var2, true);
                                h4aVar.o2.O(true);
                                h4aVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = h4aVar.m2;
                                h4aVar.m2 = !z10;
                                boolean z11 = b9cVar instanceof jac;
                                cz4 cz4Var2 = cz4Var;
                                if (z11) {
                                    jac jacVar3 = (jac) b9cVar;
                                    if (z10) {
                                        jacVar3.currency = cz4Var2.a();
                                        long e3 = cz4Var2.e();
                                        jacVar3.amount = e3;
                                        if (cz4Var2.g != null) {
                                            jacVar3.amount = (long) (Math.pow(10.0d, vj0.h().g(jacVar3.currency) - 6) * e3);
                                        }
                                    } else {
                                        jacVar3.currency = "XTR";
                                        jacVar3.amount = cz4Var2.g();
                                    }
                                } else if (b9cVar instanceof hac) {
                                    hac hacVar2 = (hac) b9cVar;
                                    if (z10) {
                                        hacVar2.currency = cz4Var2.a();
                                        long e4 = cz4Var2.e();
                                        hacVar2.amount = e4;
                                        if (cz4Var2.g != null) {
                                            hacVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(hacVar2.currency) - 6) * e4);
                                        }
                                    } else {
                                        hacVar2.currency = "XTR";
                                        hacVar2.amount = cz4Var2.g();
                                    }
                                }
                                n57Var2.q6();
                                n92Var2.a0(n57Var2, true);
                                h4aVar.o2.O(true);
                                h4aVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(F0());
            }
            if (cwcVar.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, f2i.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.j2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(pm.o());
                int i122 = eve.A6;
                fwe.X(textView4, i122, this.K0);
                if (cwcVar != null) {
                }
                TextView m2 = qm8.m(frameLayout, textView4, f2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m2.setTextSize(1, 13.0f);
                m2.setGravity(21);
                m2.setTypeface(pm.o());
                fwe.X(m2, i122, this.K0);
                if (cwcVar != null) {
                }
                frameLayout.addView(m2, f2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View f4aVar2 = new f4a(context, cwcVar, i10);
                int M32 = pm.M(6.0f);
                int i132 = eve.xi;
                Drawable Z22 = eve.Z(M32, eve.u0(i132, this.K0));
                bwe M42 = fwe.M(i132);
                ave aveVar32 = this.K0;
                f4aVar2.setBackground(Z22);
                fwe.j(f4aVar2, Z22, M42, null, aveVar32);
                frameLayout.addView(f4aVar2, f2i.e(-1, -1, jq7.D1));
                e10 e10Var2 = new e10(context, i10, (byte) 1);
                e10Var2.setWillNotDraw(false);
                frameLayout.addView(e10Var2, f2i.e(-1, -1, jq7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(pm.o());
                textView22.setTextColor(-1);
                if (cwcVar != null) {
                }
                e10Var2.addView(textView22, f2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(pm.o());
                textView32.setTextColor(-1);
                if (cwcVar != null) {
                }
                e10Var2.addView(textView32, f2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                e61 e61Var2 = new e61(this.K0, context, true);
                this.i2 = e61Var2;
                e61Var2.f();
                X0(false);
                linearLayout2.addView(e61Var2, f2i.t(-1, 48, jq7.D1, 10, 10, 10, 10));
                e61Var2.setOnClickListener(new p00(this, j, context, runnable, cwcVar, (byte) 3));
                nt ntVar2 = this.l1;
                this.I1 = true;
                ntVar2.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), pm.M(200.0f));
                a89 a89Var2 = this.m1;
                int i142 = this.v0;
                a89Var2.setPadding(i142, 0, i142, pm.M(68 + ((cwcVar == null && cwcVar.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new g4a(this));
                this.m1.setOnItemClickListener(new o79() { // from class: b4a
                    @Override // o79
                    public final void f(int i15, View view2) {
                        cwc cwcVar2;
                        h4a h4aVar = h4a.this;
                        cwc cwcVar3 = h4aVar.W1;
                        boolean z7 = h4aVar.R1;
                        n92 n92Var2 = h4aVar.e2;
                        b9c b9cVar = h4aVar.f2;
                        n57 n57Var2 = h4aVar.g2;
                        jgf jgfVar = h4aVar.o2;
                        if (!h4aVar.I1) {
                            i15--;
                        }
                        zef G = jgfVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !h4aVar.k2;
                                h4aVar.k2 = z8;
                                if (b9cVar instanceof ccc) {
                                    ((ccc) b9cVar).name_hidden = z8;
                                }
                                n57Var2.q6();
                                n92Var2.a0(n57Var2, true);
                                h4aVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -h4aVar.p2;
                                    h4aVar.p2 = i17;
                                    pm.F3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = h4aVar.l2;
                                h4aVar.l2 = !z9;
                                if (b9cVar instanceof ccc) {
                                    ccc cccVar3 = (ccc) b9cVar;
                                    cccVar3.can_upgrade = !z9 || (z7 && (cwcVar2 = cwcVar) != null && cwcVar2.can_upgrade);
                                    cccVar3.upgrade_stars = (z7 || z9) ? 0L : cwcVar3.upgrade_stars;
                                    cccVar3.convert_stars = z9 ? cwcVar3.convert_stars : 0L;
                                }
                                n57Var2.q6();
                                n92Var2.a0(n57Var2, true);
                                h4aVar.o2.O(true);
                                h4aVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = h4aVar.m2;
                                h4aVar.m2 = !z10;
                                boolean z11 = b9cVar instanceof jac;
                                cz4 cz4Var2 = cz4Var;
                                if (z11) {
                                    jac jacVar3 = (jac) b9cVar;
                                    if (z10) {
                                        jacVar3.currency = cz4Var2.a();
                                        long e3 = cz4Var2.e();
                                        jacVar3.amount = e3;
                                        if (cz4Var2.g != null) {
                                            jacVar3.amount = (long) (Math.pow(10.0d, vj0.h().g(jacVar3.currency) - 6) * e3);
                                        }
                                    } else {
                                        jacVar3.currency = "XTR";
                                        jacVar3.amount = cz4Var2.g();
                                    }
                                } else if (b9cVar instanceof hac) {
                                    hac hacVar2 = (hac) b9cVar;
                                    if (z10) {
                                        hacVar2.currency = cz4Var2.a();
                                        long e4 = cz4Var2.e();
                                        hacVar2.amount = e4;
                                        if (cz4Var2.g != null) {
                                            hacVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(hacVar2.currency) - 6) * e4);
                                        }
                                    } else {
                                        hacVar2.currency = "XTR";
                                        hacVar2.amount = cz4Var2.g();
                                    }
                                }
                                n57Var2.q6();
                                n92Var2.a0(n57Var2, true);
                                h4aVar.o2.O(true);
                                h4aVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(F0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, f2i.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.j2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(pm.o());
        int i1222 = eve.A6;
        fwe.X(textView42, i1222, this.K0);
        if (cwcVar != null) {
        }
        TextView m22 = qm8.m(frameLayout, textView42, f2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m22.setTextSize(1, 13.0f);
        m22.setGravity(21);
        m22.setTypeface(pm.o());
        fwe.X(m22, i1222, this.K0);
        if (cwcVar != null) {
        }
        frameLayout.addView(m22, f2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View f4aVar22 = new f4a(context, cwcVar, i10);
        int M322 = pm.M(6.0f);
        int i1322 = eve.xi;
        Drawable Z222 = eve.Z(M322, eve.u0(i1322, this.K0));
        bwe M422 = fwe.M(i1322);
        ave aveVar322 = this.K0;
        f4aVar22.setBackground(Z222);
        fwe.j(f4aVar22, Z222, M422, null, aveVar322);
        frameLayout.addView(f4aVar22, f2i.e(-1, -1, jq7.D1));
        e10 e10Var22 = new e10(context, i10, (byte) 1);
        e10Var22.setWillNotDraw(false);
        frameLayout.addView(e10Var22, f2i.e(-1, -1, jq7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(pm.o());
        textView222.setTextColor(-1);
        if (cwcVar != null) {
        }
        e10Var22.addView(textView222, f2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(pm.o());
        textView322.setTextColor(-1);
        if (cwcVar != null) {
        }
        e10Var22.addView(textView322, f2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        e61 e61Var22 = new e61(this.K0, context, true);
        this.i2 = e61Var22;
        e61Var22.f();
        X0(false);
        linearLayout2.addView(e61Var22, f2i.t(-1, 48, jq7.D1, 10, 10, 10, 10));
        e61Var22.setOnClickListener(new p00(this, j, context, runnable, cwcVar, (byte) 3));
        nt ntVar22 = this.l1;
        this.I1 = true;
        ntVar22.j1(true);
        this.o2.O(false);
        this.l1.g1(this.o2.H.size(), pm.M(200.0f));
        a89 a89Var22 = this.m1;
        int i1422 = this.v0;
        a89Var22.setPadding(i1422, 0, i1422, pm.M(68 + ((cwcVar == null && cwcVar.limited && this.j2 == null) ? 40 : 0)));
        this.m1.i(new g4a(this));
        this.m1.setOnItemClickListener(new o79() { // from class: b4a
            @Override // o79
            public final void f(int i15, View view2) {
                cwc cwcVar2;
                h4a h4aVar = h4a.this;
                cwc cwcVar3 = h4aVar.W1;
                boolean z7 = h4aVar.R1;
                n92 n92Var2 = h4aVar.e2;
                b9c b9cVar = h4aVar.f2;
                n57 n57Var2 = h4aVar.g2;
                jgf jgfVar = h4aVar.o2;
                if (!h4aVar.I1) {
                    i15--;
                }
                zef G = jgfVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !h4aVar.k2;
                        h4aVar.k2 = z8;
                        if (b9cVar instanceof ccc) {
                            ((ccc) b9cVar).name_hidden = z8;
                        }
                        n57Var2.q6();
                        n92Var2.a0(n57Var2, true);
                        h4aVar.o2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -h4aVar.p2;
                            h4aVar.p2 = i17;
                            pm.F3(i17, view2, null);
                            return;
                        }
                        boolean z9 = h4aVar.l2;
                        h4aVar.l2 = !z9;
                        if (b9cVar instanceof ccc) {
                            ccc cccVar3 = (ccc) b9cVar;
                            cccVar3.can_upgrade = !z9 || (z7 && (cwcVar2 = cwcVar) != null && cwcVar2.can_upgrade);
                            cccVar3.upgrade_stars = (z7 || z9) ? 0L : cwcVar3.upgrade_stars;
                            cccVar3.convert_stars = z9 ? cwcVar3.convert_stars : 0L;
                        }
                        n57Var2.q6();
                        n92Var2.a0(n57Var2, true);
                        h4aVar.o2.O(true);
                        h4aVar.X0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = h4aVar.m2;
                        h4aVar.m2 = !z10;
                        boolean z11 = b9cVar instanceof jac;
                        cz4 cz4Var2 = cz4Var;
                        if (z11) {
                            jac jacVar3 = (jac) b9cVar;
                            if (z10) {
                                jacVar3.currency = cz4Var2.a();
                                long e3 = cz4Var2.e();
                                jacVar3.amount = e3;
                                if (cz4Var2.g != null) {
                                    jacVar3.amount = (long) (Math.pow(10.0d, vj0.h().g(jacVar3.currency) - 6) * e3);
                                }
                            } else {
                                jacVar3.currency = "XTR";
                                jacVar3.amount = cz4Var2.g();
                            }
                        } else if (b9cVar instanceof hac) {
                            hac hacVar2 = (hac) b9cVar;
                            if (z10) {
                                hacVar2.currency = cz4Var2.a();
                                long e4 = cz4Var2.e();
                                hacVar2.amount = e4;
                                if (cz4Var2.g != null) {
                                    hacVar2.amount = (long) (Math.pow(10.0d, vj0.h().g(hacVar2.currency) - 6) * e4);
                                }
                            } else {
                                hacVar2.currency = "XTR";
                                hacVar2.amount = cz4Var2.g();
                            }
                        }
                        n57Var2.q6();
                        n92Var2.a0(n57Var2, true);
                        h4aVar.o2.O(true);
                        h4aVar.X0(true);
                    }
                }
            }
        });
        this.n1.setTitle(F0());
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(this.m1, getContext(), this.S1, 0, true, new y3a(this, (byte) 0), this.K0);
        this.o2 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(this.R1 ? 2131749804 : 2131749810, null);
    }

    public final h1d U0() {
        if (rd7.w1(this.S1).Q1(this.T1) > 0) {
            return null;
        }
        b9c b9cVar = this.f2;
        if (b9cVar instanceof ccc) {
            return ((ccc) b9cVar).message;
        }
        if (b9cVar instanceof hac) {
            return ((hac) b9cVar).message;
        }
        if (b9cVar instanceof jac) {
            return ((jac) b9cVar).message;
        }
        return null;
    }

    public d41 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return d41.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.S1;
        rd7 w1 = rd7.w1(i);
        long j = this.T1;
        x8d c2 = w1.c2(j);
        TLObject f2 = rd7.w1(i).f2(j);
        int i2 = 0;
        if (c2 != null && (f2 instanceof w8d)) {
            w8d w8dVar = (w8d) f2;
            w8dVar.premium = true;
            rd7.w1(i).n4(w8dVar, true, false);
            jq7.f(i).k(jq7.G0, Long.valueOf(w8dVar.id), c2);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            hm5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            ku1 ku1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof ku1) {
                    ku1Var = (ku1) eVar2;
                    if (ku1Var.a() != j) {
                        eVar2.removeSelfFromStack();
                    }
                } else if (eVar2 instanceof ProfileActivity) {
                    if (z && parentLayout.getLastFragment() == eVar2) {
                        eVar2.finishFragment();
                    } else {
                        eVar2.removeSelfFromStack();
                    }
                }
            }
            if (ku1Var == null || ku1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new ku1(s98.i(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        tw4 tw4Var = this.X1;
        int i = this.S1;
        e61 e61Var = this.i2;
        if (tw4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            tw4 tw4Var2 = this.X1;
            if (g) {
                int i2 = tw4Var2.d.auction_start_date - currentTime;
                e61Var.i(md6.M0(2131750220, null), z, true);
                e61Var.g(md6.a0(null, null, 2131750215, md6.c0(i2)), z);
                return;
            }
            cxc cxcVar = tw4Var2.f;
            if (cxcVar == null) {
                e61Var.i(md6.M0(2131750225, null), z, true);
                e61Var.g(null, z);
                return;
            } else {
                int i3 = cxcVar.end_date - currentTime;
                e61Var.i(md6.M0(2131750225, null), z, true);
                e61Var.g(md6.a0(null, null, 2131750201, md6.c0(i3)), z);
                return;
            }
        }
        cwc cwcVar = this.W1;
        jm2[] jm2VarArr = this.q2;
        if (cwcVar != null) {
            long j = nva.v(i, false).m().amount;
            long j2 = cwcVar.stars + (this.l2 ? cwcVar.upgrade_stars : 0L) + (TextUtils.isEmpty(this.n2.getText()) ? 0L : this.d2);
            e61Var.i(oxa.h1(false, md6.H(',', this.R1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), jm2VarArr), z, true);
            if (!nva.v(i, false).e || j2 <= j) {
                e61Var.g(null, z);
                return;
            } else {
                e61Var.g(md6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        cz4 cz4Var = this.Y1;
        if (cz4Var != null) {
            if (this.m2) {
                e61Var.i(oxa.d1(md6.a0(null, null, 2131749860, md6.E(cz4Var.g(), ',')), 1.0f, jm2VarArr), z, true);
                jm2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                e61Var.i(new SpannableStringBuilder(md6.a0(null, null, 2131749861, cz4Var.c())), z, true);
            }
            e61Var.g(charSequence, z);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.E3) {
            X0(true);
            jgf jgfVar = this.o2;
            if (jgfVar == null || this.Y1 == null) {
                return;
            }
            jgfVar.O(true);
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        d4a d4aVar = this.n2;
        int emojiPadding = d4aVar.b.getEmojiPadding();
        bu3 bu3Var = d4aVar.b;
        if (emojiPadding > 0) {
            bu3Var.m(true);
            return;
        }
        if (bu3Var.w) {
            bu3Var.l();
            return;
        }
        bu3Var.u();
        if (this.X1 != null) {
            xw4.c(this.S1).n(this.X1.b, this);
        }
        this.r2 = true;
        super.dismiss();
    }

    @Override // ny0
    public final void j0() {
        this.m1.e0();
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            LinearLayout linearLayout = this.h2;
            if (linearLayout != null) {
                int u0 = eve.u0(eve.b5, this.K0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != u0) {
                        colorDrawable.setColor(u0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(u0);
                    int i = this.v0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            k25 k25Var = this.s2;
            if (k25Var != null) {
                k25Var.a(eve.u0(eve.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.S1).b(this, jq7.E3);
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        d4a d4aVar = this.n2;
        int emojiPadding = d4aVar.b.getEmojiPadding();
        bu3 bu3Var = d4aVar.b;
        if (emojiPadding > 0) {
            bu3Var.m(true);
        } else if (bu3Var.w) {
            bu3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.S1).n(this, jq7.E3);
    }

    @Override // ww4
    public final void q(tw4 tw4Var) {
        this.X1 = tw4Var;
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        d4a d4aVar = this.n2;
        if (d4aVar != null) {
            d4aVar.b.v();
        }
        super.show();
    }
}
