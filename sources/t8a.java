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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class t8a extends sz0 implements ss7, qy4 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final fwc W1;
    public ny4 X1;
    public final y05 Y1;
    public final String Z1;
    public final Runnable a2;
    public final o8a b2;
    public final LinearLayout c2;
    public final long d2;
    public final ha2 e2;
    public final gac f2;
    public final z77 g2;
    public final LinearLayout h2;
    public final k61 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final p8a n2;
    public kgf o2;
    public int p2;
    public final fn2[] q2;
    public boolean r2;
    public final g45 s2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t8a(Context context, int i, final fwc fwcVar, final y05 y05Var, long j, Runnable runnable, final boolean z, final boolean z2) {
        super(context, null, true, false, 2, null);
        float f;
        long j2;
        Integer num;
        Integer num2;
        int u0;
        int i2;
        boolean z3;
        int i3;
        obc obcVar;
        int i4;
        this.l2 = false;
        this.m2 = false;
        this.p2 = -2;
        this.q2 = new fn2[1];
        this.r2 = false;
        boolean z4 = j == zhf.h(i).e();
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
        this.W1 = fwcVar;
        if (fwcVar == null || !fwcVar.auction) {
            f = 4.0f;
        } else {
            f = 4.0f;
            this.X1 = ry4.c(i).l(fwcVar.id, this);
        }
        this.Y1 = y05Var;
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
            this.Z1 = iif.l(gg7.w1(i).b2(Long.valueOf(j)));
        } else {
            j2 = 0;
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
            this.Z1 = O0 == null ? "" : O0.title;
        }
        ha2 ha2Var = new ha2(this.K0, context, false);
        this.e2 = ha2Var;
        ha2Var.setDelegate(new fk7((byte) 27));
        o8a o8aVar = new o8a(this, context);
        this.b2 = o8aVar;
        Drawable d = ur8.d(null, i, j, ave.I.o());
        o8aVar.O(d);
        g45 g45Var = new g45();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof vk7) {
                vk7 vk7Var = (vk7) d;
                if (vk7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = vk7Var.a;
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
            u0 = ave.u0(ave.b5, this.K0);
        }
        g45Var.a(u0);
        this.s2 = num2 == null ? g45Var : null;
        cn0 cn0Var = new cn0(g45Var, g45Var, g45Var);
        wue wueVar = this.K0;
        int i5 = ave.b5;
        cn0Var.q(new vm0(i5, wueVar));
        cn0Var.s(pm.M(20.0f));
        cn0Var.r(pm.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c2 = linearLayout;
        linearLayout.setOrientation(1);
        if (fwcVar == null) {
            boolean z5 = z4;
            i2 = 6;
            if (y05Var != null) {
                if (y05Var.b != null) {
                    mbc mbcVar = new mbc();
                    mbcVar.unclaimed = true;
                    mbcVar.via_giveaway = false;
                    mbcVar.days = y05Var.d() * 30;
                    mbcVar.flags |= 4;
                    mbcVar.currency = y05Var.a();
                    long e = y05Var.e();
                    mbcVar.amount = e;
                    z3 = z5;
                    if (y05Var.g != null) {
                        i3 = i5;
                        mbcVar.amount = (long) (Math.pow(10.0d, wj0.h().g(mbcVar.currency) - 6) * e);
                    } else {
                        i3 = i5;
                    }
                    mbcVar.flags |= 16;
                    mbcVar.message = new TLRPC.TL_textWithEntities();
                    this.f2 = mbcVar;
                    obcVar = mbcVar;
                } else {
                    z3 = z5;
                    i3 = i5;
                    if (y05Var.a != null) {
                        obc obcVar2 = new obc();
                        obcVar2.days = y05Var.d() * 30;
                        obcVar2.currency = y05Var.a();
                        long e2 = y05Var.e();
                        obcVar2.amount = e2;
                        if (y05Var.g != null) {
                            obcVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(obcVar2.currency) - 6) * e2);
                        }
                        obcVar2.flags |= 2;
                        obcVar2.message = new TLRPC.TL_textWithEntities();
                        this.f2 = obcVar2;
                        obcVar = obcVar2;
                    }
                }
            }
            tk4.h("SendGiftSheet with no star gift and no premium tier");
            throw null;
        }
        i2 = 6;
        hdc hdcVar = new hdc();
        hdcVar.gift = fwcVar;
        hdcVar.flags |= 2;
        hdcVar.message = new TLRPC.TL_textWithEntities();
        hdcVar.convert_stars = fwcVar.convert_stars;
        hdcVar.forceIn = true;
        this.f2 = hdcVar;
        z3 = z4;
        i3 = i5;
        obcVar = hdcVar;
        if (obcVar instanceof hdc) {
            hdc hdcVar2 = (hdc) obcVar;
            boolean z6 = this.l2;
            hdcVar2.can_upgrade = z6 || (z3 && fwcVar != null && fwcVar.can_upgrade);
            hdcVar2.upgrade_stars = (z3 || !z6) ? j2 : fwcVar.upgrade_stars;
            hdcVar2.convert_stars = z6 ? j2 : fwcVar.convert_stars;
        }
        whc whcVar = new whc();
        whcVar.id = 1;
        whcVar.dialog_id = j;
        whcVar.from_id = gg7.w1(i).C1(zhf.h(i).e());
        whcVar.peer_id = gg7.w1(i).C1(j);
        whcVar.action = obcVar;
        long Q1 = fwcVar != null ? gg7.w1(i).Q1(j) : j2;
        this.d2 = Q1;
        z77 z77Var = new z77(i, whcVar, false, false);
        this.g2 = z77Var;
        byte b = 1;
        ha2Var.c0(z77Var, true);
        linearLayout.addView(ha2Var, g2i.t(-1, -1, ws7.D1, 0, Q1 > j2 ? 0 : 8, 0, 8));
        o8aVar.addView(linearLayout, g2i.e(-1, -1, ws7.D1));
        p8a p8aVar = new p8a(this, context, (cqa) this.b, rf6.M0(fwcVar != null ? 2131749998 : 2131749997, null), gg7.w1(i).r4.W1.f(), this.K0, cn0Var, i);
        this.n2 = p8aVar;
        lv3 lv3Var = p8aVar.b;
        lv3Var.getEditText().addTextChangedListener(new tj());
        lv3Var.a0 = true;
        p8aVar.setShowLimitWhenNear(50);
        this.J1 = lv3Var;
        p8aVar.setShowLimitOnFocus(true);
        p8aVar.setDivider(false);
        qb3 qb3Var = new qb3(p8aVar, (byte) 21);
        lv3Var.getEditText().setImeOptions(i2);
        lv3Var.getEditText().setOnEditorActionListener(new wx1(qb3Var, b));
        int i6 = this.v0;
        p8aVar.setPadding(i6, 0, i6, 0);
        q8a q8aVar = new q8a();
        q8aVar.C = false;
        q8aVar.m = false;
        q8aVar.n(350L);
        q8aVar.o(t43.h);
        q8aVar.D = (byte) 40;
        this.m1.setItemAnimator(q8aVar);
        this.o2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(ave.u0(i7, this.K0));
        int i8 = this.v0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.v0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, g2i.e(-1, -2, 87));
        View view = new View(context);
        bwe.h(ave.E5, this.K0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g2i.z(-1.0f), g2i.z(1.0f / pm.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(fwcVar == null ? 0.0f : fwcVar.availability_remains / fwcVar.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pm.M(6.0f);
        int i11 = ave.U6;
        Drawable Z = ave.Z(M, ave.u0(i11, this.K0));
        xve M2 = bwe.M(i11);
        wue wueVar2 = this.K0;
        frameLayout.setBackground(Z);
        bwe.j(frameLayout, Z, M2, null, wueVar2);
        if (fwcVar != null) {
            if (fwcVar.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.j2 = frameLayout2;
                frameLayout2.addView(frameLayout, g2i.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                bwe.h(i7, this.K0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(pm.o());
                int i12 = ave.A6;
                bwe.X(textView, i12, this.K0);
                if (fwcVar != null) {
                    textView.setText(rf6.H(',', "Gift2AvailabilityLeft", fwcVar.availability_remains));
                }
                TextView m = qp8.m(frameLayout, textView, g2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m.setTextSize(1, 13.0f);
                m.setGravity(21);
                m.setTypeface(pm.o());
                bwe.X(m, i12, this.K0);
                if (fwcVar != null) {
                    m.setText(rf6.H(',', "Gift2AvailabilitySold", fwcVar.availability_total - fwcVar.availability_remains));
                }
                frameLayout.addView(m, g2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View r8aVar = new r8a(context, fwcVar, i10);
                int M3 = pm.M(6.0f);
                int i13 = ave.xi;
                Drawable Z2 = ave.Z(M3, ave.u0(i13, this.K0));
                xve M4 = bwe.M(i13);
                wue wueVar3 = this.K0;
                r8aVar.setBackground(Z2);
                bwe.j(r8aVar, Z2, M4, null, wueVar3);
                frameLayout.addView(r8aVar, g2i.e(-1, -1, ws7.D1));
                f10 f10Var = new f10(context, i10, (byte) 1);
                f10Var.setWillNotDraw(false);
                frameLayout.addView(f10Var, g2i.e(-1, -1, ws7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(pm.o());
                textView2.setTextColor(-1);
                if (fwcVar != null) {
                    textView2.setText(rf6.H(',', "Gift2AvailabilityLeft", fwcVar.availability_remains));
                }
                f10Var.addView(textView2, g2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(pm.o());
                textView3.setTextColor(-1);
                if (fwcVar != null) {
                    textView3.setText(rf6.H(',', "Gift2AvailabilitySold", fwcVar.availability_total - fwcVar.availability_remains));
                }
                f10Var.addView(textView3, g2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                k61 k61Var = new k61(this.K0, context, true);
                this.i2 = k61Var;
                k61Var.f();
                X0(false);
                linearLayout2.addView(k61Var, g2i.t(-1, 48, ws7.D1, 10, 10, 10, 10));
                k61Var.setOnClickListener(new q00(this, j, context, runnable, fwcVar, (byte) 3));
                nt ntVar = this.l1;
                this.I1 = true;
                ntVar.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), pm.M(200.0f));
                rb9 rb9Var = this.m1;
                int i14 = this.v0;
                rb9Var.setPadding(i14, 0, i14, pm.M(68 + ((fwcVar == null && fwcVar.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new s8a(this));
                this.m1.setOnItemClickListener(new fb9() { // from class: n8a
                    @Override // fb9
                    public final void f(int i15, View view2) {
                        fwc fwcVar2;
                        t8a t8aVar = t8a.this;
                        fwc fwcVar3 = t8aVar.W1;
                        boolean z7 = t8aVar.R1;
                        ha2 ha2Var2 = t8aVar.e2;
                        gac gacVar = t8aVar.f2;
                        z77 z77Var2 = t8aVar.g2;
                        kgf kgfVar = t8aVar.o2;
                        if (!t8aVar.I1) {
                            i15--;
                        }
                        aff G = kgfVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !t8aVar.k2;
                                t8aVar.k2 = z8;
                                if (gacVar instanceof hdc) {
                                    ((hdc) gacVar).name_hidden = z8;
                                }
                                z77Var2.q6();
                                ha2Var2.c0(z77Var2, true);
                                t8aVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -t8aVar.p2;
                                    t8aVar.p2 = i17;
                                    pm.F3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = t8aVar.l2;
                                t8aVar.l2 = !z9;
                                if (gacVar instanceof hdc) {
                                    hdc hdcVar3 = (hdc) gacVar;
                                    hdcVar3.can_upgrade = !z9 || (z7 && (fwcVar2 = fwcVar) != null && fwcVar2.can_upgrade);
                                    hdcVar3.upgrade_stars = (z7 || z9) ? 0L : fwcVar3.upgrade_stars;
                                    hdcVar3.convert_stars = z9 ? fwcVar3.convert_stars : 0L;
                                }
                                z77Var2.q6();
                                ha2Var2.c0(z77Var2, true);
                                t8aVar.o2.O(true);
                                t8aVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = t8aVar.m2;
                                t8aVar.m2 = !z10;
                                boolean z11 = gacVar instanceof obc;
                                y05 y05Var2 = y05Var;
                                if (z11) {
                                    obc obcVar3 = (obc) gacVar;
                                    if (z10) {
                                        obcVar3.currency = y05Var2.a();
                                        long e3 = y05Var2.e();
                                        obcVar3.amount = e3;
                                        if (y05Var2.g != null) {
                                            obcVar3.amount = (long) (Math.pow(10.0d, wj0.h().g(obcVar3.currency) - 6) * e3);
                                        }
                                    } else {
                                        obcVar3.currency = "XTR";
                                        obcVar3.amount = y05Var2.g();
                                    }
                                } else if (gacVar instanceof mbc) {
                                    mbc mbcVar2 = (mbc) gacVar;
                                    if (z10) {
                                        mbcVar2.currency = y05Var2.a();
                                        long e4 = y05Var2.e();
                                        mbcVar2.amount = e4;
                                        if (y05Var2.g != null) {
                                            mbcVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(mbcVar2.currency) - 6) * e4);
                                        }
                                    } else {
                                        mbcVar2.currency = "XTR";
                                        mbcVar2.amount = y05Var2.g();
                                    }
                                }
                                z77Var2.q6();
                                ha2Var2.c0(z77Var2, true);
                                t8aVar.o2.O(true);
                                t8aVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(E0());
            }
            if (fwcVar.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, g2i.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.j2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(pm.o());
                int i122 = ave.A6;
                bwe.X(textView4, i122, this.K0);
                if (fwcVar != null) {
                }
                TextView m2 = qp8.m(frameLayout, textView4, g2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m2.setTextSize(1, 13.0f);
                m2.setGravity(21);
                m2.setTypeface(pm.o());
                bwe.X(m2, i122, this.K0);
                if (fwcVar != null) {
                }
                frameLayout.addView(m2, g2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View r8aVar2 = new r8a(context, fwcVar, i10);
                int M32 = pm.M(6.0f);
                int i132 = ave.xi;
                Drawable Z22 = ave.Z(M32, ave.u0(i132, this.K0));
                xve M42 = bwe.M(i132);
                wue wueVar32 = this.K0;
                r8aVar2.setBackground(Z22);
                bwe.j(r8aVar2, Z22, M42, null, wueVar32);
                frameLayout.addView(r8aVar2, g2i.e(-1, -1, ws7.D1));
                f10 f10Var2 = new f10(context, i10, (byte) 1);
                f10Var2.setWillNotDraw(false);
                frameLayout.addView(f10Var2, g2i.e(-1, -1, ws7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(pm.o());
                textView22.setTextColor(-1);
                if (fwcVar != null) {
                }
                f10Var2.addView(textView22, g2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(pm.o());
                textView32.setTextColor(-1);
                if (fwcVar != null) {
                }
                f10Var2.addView(textView32, g2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                k61 k61Var2 = new k61(this.K0, context, true);
                this.i2 = k61Var2;
                k61Var2.f();
                X0(false);
                linearLayout2.addView(k61Var2, g2i.t(-1, 48, ws7.D1, 10, 10, 10, 10));
                k61Var2.setOnClickListener(new q00(this, j, context, runnable, fwcVar, (byte) 3));
                nt ntVar2 = this.l1;
                this.I1 = true;
                ntVar2.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), pm.M(200.0f));
                rb9 rb9Var2 = this.m1;
                int i142 = this.v0;
                rb9Var2.setPadding(i142, 0, i142, pm.M(68 + ((fwcVar == null && fwcVar.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new s8a(this));
                this.m1.setOnItemClickListener(new fb9() { // from class: n8a
                    @Override // fb9
                    public final void f(int i15, View view2) {
                        fwc fwcVar2;
                        t8a t8aVar = t8a.this;
                        fwc fwcVar3 = t8aVar.W1;
                        boolean z7 = t8aVar.R1;
                        ha2 ha2Var2 = t8aVar.e2;
                        gac gacVar = t8aVar.f2;
                        z77 z77Var2 = t8aVar.g2;
                        kgf kgfVar = t8aVar.o2;
                        if (!t8aVar.I1) {
                            i15--;
                        }
                        aff G = kgfVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !t8aVar.k2;
                                t8aVar.k2 = z8;
                                if (gacVar instanceof hdc) {
                                    ((hdc) gacVar).name_hidden = z8;
                                }
                                z77Var2.q6();
                                ha2Var2.c0(z77Var2, true);
                                t8aVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -t8aVar.p2;
                                    t8aVar.p2 = i17;
                                    pm.F3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = t8aVar.l2;
                                t8aVar.l2 = !z9;
                                if (gacVar instanceof hdc) {
                                    hdc hdcVar3 = (hdc) gacVar;
                                    hdcVar3.can_upgrade = !z9 || (z7 && (fwcVar2 = fwcVar) != null && fwcVar2.can_upgrade);
                                    hdcVar3.upgrade_stars = (z7 || z9) ? 0L : fwcVar3.upgrade_stars;
                                    hdcVar3.convert_stars = z9 ? fwcVar3.convert_stars : 0L;
                                }
                                z77Var2.q6();
                                ha2Var2.c0(z77Var2, true);
                                t8aVar.o2.O(true);
                                t8aVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = t8aVar.m2;
                                t8aVar.m2 = !z10;
                                boolean z11 = gacVar instanceof obc;
                                y05 y05Var2 = y05Var;
                                if (z11) {
                                    obc obcVar3 = (obc) gacVar;
                                    if (z10) {
                                        obcVar3.currency = y05Var2.a();
                                        long e3 = y05Var2.e();
                                        obcVar3.amount = e3;
                                        if (y05Var2.g != null) {
                                            obcVar3.amount = (long) (Math.pow(10.0d, wj0.h().g(obcVar3.currency) - 6) * e3);
                                        }
                                    } else {
                                        obcVar3.currency = "XTR";
                                        obcVar3.amount = y05Var2.g();
                                    }
                                } else if (gacVar instanceof mbc) {
                                    mbc mbcVar2 = (mbc) gacVar;
                                    if (z10) {
                                        mbcVar2.currency = y05Var2.a();
                                        long e4 = y05Var2.e();
                                        mbcVar2.amount = e4;
                                        if (y05Var2.g != null) {
                                            mbcVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(mbcVar2.currency) - 6) * e4);
                                        }
                                    } else {
                                        mbcVar2.currency = "XTR";
                                        mbcVar2.amount = y05Var2.g();
                                    }
                                }
                                z77Var2.q6();
                                ha2Var2.c0(z77Var2, true);
                                t8aVar.o2.O(true);
                                t8aVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(E0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, g2i.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.j2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(pm.o());
        int i1222 = ave.A6;
        bwe.X(textView42, i1222, this.K0);
        if (fwcVar != null) {
        }
        TextView m22 = qp8.m(frameLayout, textView42, g2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m22.setTextSize(1, 13.0f);
        m22.setGravity(21);
        m22.setTypeface(pm.o());
        bwe.X(m22, i1222, this.K0);
        if (fwcVar != null) {
        }
        frameLayout.addView(m22, g2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View r8aVar22 = new r8a(context, fwcVar, i10);
        int M322 = pm.M(6.0f);
        int i1322 = ave.xi;
        Drawable Z222 = ave.Z(M322, ave.u0(i1322, this.K0));
        xve M422 = bwe.M(i1322);
        wue wueVar322 = this.K0;
        r8aVar22.setBackground(Z222);
        bwe.j(r8aVar22, Z222, M422, null, wueVar322);
        frameLayout.addView(r8aVar22, g2i.e(-1, -1, ws7.D1));
        f10 f10Var22 = new f10(context, i10, (byte) 1);
        f10Var22.setWillNotDraw(false);
        frameLayout.addView(f10Var22, g2i.e(-1, -1, ws7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(pm.o());
        textView222.setTextColor(-1);
        if (fwcVar != null) {
        }
        f10Var22.addView(textView222, g2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(pm.o());
        textView322.setTextColor(-1);
        if (fwcVar != null) {
        }
        f10Var22.addView(textView322, g2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        k61 k61Var22 = new k61(this.K0, context, true);
        this.i2 = k61Var22;
        k61Var22.f();
        X0(false);
        linearLayout2.addView(k61Var22, g2i.t(-1, 48, ws7.D1, 10, 10, 10, 10));
        k61Var22.setOnClickListener(new q00(this, j, context, runnable, fwcVar, (byte) 3));
        nt ntVar22 = this.l1;
        this.I1 = true;
        ntVar22.j1(true);
        this.o2.O(false);
        this.l1.g1(this.o2.H.size(), pm.M(200.0f));
        rb9 rb9Var22 = this.m1;
        int i1422 = this.v0;
        rb9Var22.setPadding(i1422, 0, i1422, pm.M(68 + ((fwcVar == null && fwcVar.limited && this.j2 == null) ? 40 : 0)));
        this.m1.i(new s8a(this));
        this.m1.setOnItemClickListener(new fb9() { // from class: n8a
            @Override // fb9
            public final void f(int i15, View view2) {
                fwc fwcVar2;
                t8a t8aVar = t8a.this;
                fwc fwcVar3 = t8aVar.W1;
                boolean z7 = t8aVar.R1;
                ha2 ha2Var2 = t8aVar.e2;
                gac gacVar = t8aVar.f2;
                z77 z77Var2 = t8aVar.g2;
                kgf kgfVar = t8aVar.o2;
                if (!t8aVar.I1) {
                    i15--;
                }
                aff G = kgfVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !t8aVar.k2;
                        t8aVar.k2 = z8;
                        if (gacVar instanceof hdc) {
                            ((hdc) gacVar).name_hidden = z8;
                        }
                        z77Var2.q6();
                        ha2Var2.c0(z77Var2, true);
                        t8aVar.o2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -t8aVar.p2;
                            t8aVar.p2 = i17;
                            pm.F3(i17, view2, null);
                            return;
                        }
                        boolean z9 = t8aVar.l2;
                        t8aVar.l2 = !z9;
                        if (gacVar instanceof hdc) {
                            hdc hdcVar3 = (hdc) gacVar;
                            hdcVar3.can_upgrade = !z9 || (z7 && (fwcVar2 = fwcVar) != null && fwcVar2.can_upgrade);
                            hdcVar3.upgrade_stars = (z7 || z9) ? 0L : fwcVar3.upgrade_stars;
                            hdcVar3.convert_stars = z9 ? fwcVar3.convert_stars : 0L;
                        }
                        z77Var2.q6();
                        ha2Var2.c0(z77Var2, true);
                        t8aVar.o2.O(true);
                        t8aVar.X0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = t8aVar.m2;
                        t8aVar.m2 = !z10;
                        boolean z11 = gacVar instanceof obc;
                        y05 y05Var2 = y05Var;
                        if (z11) {
                            obc obcVar3 = (obc) gacVar;
                            if (z10) {
                                obcVar3.currency = y05Var2.a();
                                long e3 = y05Var2.e();
                                obcVar3.amount = e3;
                                if (y05Var2.g != null) {
                                    obcVar3.amount = (long) (Math.pow(10.0d, wj0.h().g(obcVar3.currency) - 6) * e3);
                                }
                            } else {
                                obcVar3.currency = "XTR";
                                obcVar3.amount = y05Var2.g();
                            }
                        } else if (gacVar instanceof mbc) {
                            mbc mbcVar2 = (mbc) gacVar;
                            if (z10) {
                                mbcVar2.currency = y05Var2.a();
                                long e4 = y05Var2.e();
                                mbcVar2.amount = e4;
                                if (y05Var2.g != null) {
                                    mbcVar2.amount = (long) (Math.pow(10.0d, wj0.h().g(mbcVar2.currency) - 6) * e4);
                                }
                            } else {
                                mbcVar2.currency = "XTR";
                                mbcVar2.amount = y05Var2.g();
                            }
                        }
                        z77Var2.q6();
                        ha2Var2.c0(z77Var2, true);
                        t8aVar.o2.O(true);
                        t8aVar.X0(true);
                    }
                }
            }
        });
        this.n1.setTitle(E0());
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.S1, 0, true, new k8a(this, (byte) 0), this.K0);
        this.o2 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override // sz0
    public final CharSequence E0() {
        return rf6.M0(this.R1 ? 2131749804 : 2131749810, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (gg7.w1(this.S1).Q1(this.T1) > 0) {
            return null;
        }
        gac gacVar = this.f2;
        if (gacVar instanceof hdc) {
            return ((hdc) gacVar).message;
        }
        if (gacVar instanceof mbc) {
            return ((mbc) gacVar).message;
        }
        if (gacVar instanceof obc) {
            return ((obc) gacVar).message;
        }
        return null;
    }

    public j41 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return j41.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.S1;
        gg7 w1 = gg7.w1(i);
        long j = this.T1;
        t8d c2 = w1.c2(j);
        TLObject f2 = gg7.w1(i).f2(j);
        int i2 = 0;
        if (c2 != null && (f2 instanceof s8d)) {
            s8d s8dVar = (s8d) f2;
            s8dVar.premium = true;
            gg7.w1(i).n4(s8dVar, true, false);
            ws7.f(i).k(ws7.G0, Long.valueOf(s8dVar.id), c2);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            fo5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            wu1 wu1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof wu1) {
                    wu1Var = (wu1) eVar2;
                    if (wu1Var.a() != j) {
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
            if (wu1Var == null || wu1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new wu1(dd8.i(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        ny4 ny4Var = this.X1;
        int i = this.S1;
        k61 k61Var = this.i2;
        if (ny4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            ny4 ny4Var2 = this.X1;
            if (g) {
                int i2 = ny4Var2.d.auction_start_date - currentTime;
                k61Var.i(rf6.M0(2131750220, null), z, true);
                k61Var.g(rf6.a0(null, null, 2131750215, rf6.c0(i2)), z);
                return;
            }
            fxc fxcVar = ny4Var2.f;
            if (fxcVar == null) {
                k61Var.i(rf6.M0(2131750225, null), z, true);
                k61Var.g(null, z);
                return;
            } else {
                int i3 = fxcVar.end_date - currentTime;
                k61Var.i(rf6.M0(2131750225, null), z, true);
                k61Var.g(rf6.a0(null, null, 2131750201, rf6.c0(i3)), z);
                return;
            }
        }
        fwc fwcVar = this.W1;
        fn2[] fn2VarArr = this.q2;
        if (fwcVar != null) {
            long j = l0b.v(i, false).m().amount;
            long j2 = fwcVar.stars + (this.l2 ? fwcVar.upgrade_stars : 0L) + (TextUtils.isEmpty(this.n2.getText()) ? 0L : this.d2);
            k61Var.i(n2b.h1(false, rf6.H(',', this.R1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), fn2VarArr), z, true);
            if (!l0b.v(i, false).e || j2 <= j) {
                k61Var.g(null, z);
                return;
            } else {
                k61Var.g(rf6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        y05 y05Var = this.Y1;
        if (y05Var != null) {
            if (this.m2) {
                k61Var.i(n2b.d1(rf6.a0(null, null, 2131749860, rf6.E(y05Var.g(), ',')), 1.0f, fn2VarArr), z, true);
                fn2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                k61Var.i(new SpannableStringBuilder(rf6.a0(null, null, 2131749861, y05Var.c())), z, true);
            }
            k61Var.g(charSequence, z);
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.E3) {
            X0(true);
            kgf kgfVar = this.o2;
            if (kgfVar == null || this.Y1 == null) {
                return;
            }
            kgfVar.O(true);
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        p8a p8aVar = this.n2;
        int emojiPadding = p8aVar.b.getEmojiPadding();
        lv3 lv3Var = p8aVar.b;
        if (emojiPadding > 0) {
            lv3Var.m(true);
            return;
        }
        if (lv3Var.w) {
            lv3Var.l();
            return;
        }
        lv3Var.u();
        if (this.X1 != null) {
            ry4.c(this.S1).n(this.X1.b, this);
        }
        this.r2 = true;
        super.dismiss();
    }

    @Override // sy0
    public final void i0() {
        this.m1.e0();
    }

    @Override // sy0
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.h2;
            if (linearLayout != null) {
                int u0 = ave.u0(ave.b5, this.K0);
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
            g45 g45Var = this.s2;
            if (g45Var != null) {
                g45Var.a(ave.u0(ave.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.S1).b(this, ws7.E3);
    }

    @Override // sy0, android.app.Dialog
    public final void onBackPressed() {
        p8a p8aVar = this.n2;
        int emojiPadding = p8aVar.b.getEmojiPadding();
        lv3 lv3Var = p8aVar.b;
        if (emojiPadding > 0) {
            lv3Var.m(true);
        } else if (lv3Var.w) {
            lv3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.S1).n(this, ws7.E3);
    }

    @Override // qy4
    public final void q(ny4 ny4Var) {
        this.X1 = ny4Var;
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        p8a p8aVar = this.n2;
        if (p8aVar != null) {
            p8aVar.b.v();
        }
        super.show();
    }
}
