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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class dda extends d01 implements uv7, f15 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final TL_stars.StarGift W1;
    public c15 X1;
    public final o35 Y1;
    public final String Z1;
    public final Runnable a2;
    public final xca b2;
    public final LinearLayout c2;
    public final long d2;
    public final ob2 e2;
    public final ibc f2;
    public final xa7 g2;
    public final LinearLayout h2;
    public final v61 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final yca n2;
    public o4f o2;
    public int p2;
    public final so2[] q2;
    public boolean r2;
    public final z65 s2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dda(Context context, int i, final TL_stars.StarGift starGift, final o35 o35Var, long j, Runnable runnable, final boolean z, final boolean z2) {
        super(context, null, true, false, 2, null);
        float f;
        long j2;
        Integer num;
        Integer num2;
        int u0;
        int i2;
        boolean z3;
        int i3;
        ncc nccVar;
        int i4;
        this.l2 = false;
        this.m2 = false;
        this.p2 = -2;
        this.q2 = new so2[1];
        this.r2 = false;
        boolean z4 = j == b6f.h(i).e();
        this.R1 = z4;
        this.O0 = (byte) 4;
        D();
        this.B1 = nm.M(4.0f);
        this.C1 = nm.M(-10.0f);
        if (z4) {
            this.k2 = true;
        }
        this.S1 = i;
        this.T1 = j;
        this.W1 = starGift;
        if (starGift == null || !starGift.auction) {
            f = 4.0f;
        } else {
            f = 4.0f;
            this.X1 = g15.c(i).l(starGift.id, this);
        }
        this.Y1 = o35Var;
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
            this.Z1 = n6f.l(gj7.w1(i).b2(Long.valueOf(j)));
        } else {
            j2 = 0;
            tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
            this.Z1 = O0 == null ? "" : O0.title;
        }
        ob2 ob2Var = new ob2(this.K0, context, false);
        this.e2 = ob2Var;
        ob2Var.setDelegate(new wca());
        xca xcaVar = new xca(this, context);
        this.b2 = xcaVar;
        Drawable d = av8.d(null, i, j, aje.I.o());
        xcaVar.O(d);
        z65 z65Var = new z65();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof wn7) {
                wn7 wn7Var = (wn7) d;
                if (wn7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = wn7Var.a;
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
            u0 = aje.u0(aje.b5, this.K0);
        }
        z65Var.a(u0);
        this.s2 = num2 == null ? z65Var : null;
        in0 in0Var = new in0(z65Var, z65Var, z65Var);
        wie wieVar = this.K0;
        int i5 = aje.b5;
        in0Var.q(new bn0(i5, wieVar));
        in0Var.s(nm.M(20.0f));
        in0Var.r(nm.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c2 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (o35Var != null) {
                if (o35Var.b != null) {
                    mcc mccVar = new mcc();
                    mccVar.unclaimed = true;
                    mccVar.via_giveaway = false;
                    mccVar.days = o35Var.d() * 30;
                    mccVar.flags |= 4;
                    mccVar.currency = o35Var.a();
                    long e = o35Var.e();
                    mccVar.amount = e;
                    z3 = z5;
                    if (o35Var.g != null) {
                        i3 = i5;
                        mccVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mccVar.currency) - 6) * e);
                    } else {
                        i3 = i5;
                    }
                    mccVar.flags |= 16;
                    mccVar.message = new TLRPC.TL_textWithEntities();
                    this.f2 = mccVar;
                    nccVar = mccVar;
                } else {
                    z3 = z5;
                    i3 = i5;
                    if (o35Var.a != null) {
                        ncc nccVar2 = new ncc();
                        nccVar2.days = o35Var.d() * 30;
                        nccVar2.currency = o35Var.a();
                        long e2 = o35Var.e();
                        nccVar2.amount = e2;
                        if (o35Var.g != null) {
                            nccVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(nccVar2.currency) - 6) * e2);
                        }
                        nccVar2.flags |= 2;
                        nccVar2.message = new TLRPC.TL_textWithEntities();
                        this.f2 = nccVar2;
                        nccVar = nccVar2;
                    }
                }
            }
            fn4.g("SendGiftSheet with no star gift and no premium tier");
            throw null;
        }
        i2 = 6;
        cec cecVar = new cec();
        cecVar.gift = starGift;
        cecVar.flags |= 2;
        cecVar.message = new TLRPC.TL_textWithEntities();
        cecVar.convert_stars = starGift.convert_stars;
        cecVar.forceIn = true;
        this.f2 = cecVar;
        z3 = z4;
        i3 = i5;
        nccVar = cecVar;
        if (nccVar instanceof cec) {
            cec cecVar2 = (cec) nccVar;
            boolean z6 = this.l2;
            cecVar2.can_upgrade = z6 || (z3 && starGift != null && starGift.can_upgrade);
            cecVar2.upgrade_stars = (z3 || !z6) ? j2 : starGift.upgrade_stars;
            cecVar2.convert_stars = z6 ? j2 : starGift.convert_stars;
        }
        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
        tL_messageService.id = 1;
        tL_messageService.dialog_id = j;
        tL_messageService.from_id = gj7.w1(i).C1(b6f.h(i).e());
        tL_messageService.peer_id = gj7.w1(i).C1(j);
        tL_messageService.action = nccVar;
        long Q1 = starGift != null ? gj7.w1(i).Q1(j) : j2;
        this.d2 = Q1;
        xa7 xa7Var = new xa7(i, tL_messageService, false, false);
        this.g2 = xa7Var;
        byte b = 1;
        ob2Var.e0(xa7Var, true);
        linearLayout.addView(ob2Var, nqh.t(-1, -1, yv7.D1, 0, Q1 > j2 ? 0 : 8, 0, 8));
        xcaVar.addView(linearLayout, nqh.e(-1, -1, yv7.D1));
        yca ycaVar = new yca(this, context, (zua) this.b, ki6.M0(starGift != null ? 2131749998 : 2131749997, null), gj7.w1(i).r4.U1.f(), this.K0, in0Var, i);
        this.n2 = ycaVar;
        ax3 ax3Var = ycaVar.b;
        ax3Var.getEditText().addTextChangedListener(new rj());
        ax3Var.a0 = true;
        ycaVar.setShowLimitWhenNear(50);
        this.J1 = ax3Var;
        ycaVar.setShowLimitOnFocus(true);
        ycaVar.setDivider(false);
        ed3 ed3Var = new ed3(ycaVar, (byte) 24);
        ax3Var.getEditText().setImeOptions(i2);
        ax3Var.getEditText().setOnEditorActionListener(new wy1(ed3Var, b));
        int i6 = this.v0;
        ycaVar.setPadding(i6, 0, i6, 0);
        zca zcaVar = new zca();
        zcaVar.C = false;
        zcaVar.m = false;
        zcaVar.n(350L);
        zcaVar.o(h63.h);
        zcaVar.D = (byte) 40;
        this.m1.setItemAnimator(zcaVar);
        this.o2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(aje.u0(i7, this.K0));
        int i8 = this.v0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.v0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, nqh.e(-1, -2, 87));
        View view = new View(context);
        cke.h(aje.E5, this.K0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(nqh.z(-1.0f), nqh.z(1.0f / nm.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = nm.M(6.0f);
        int i11 = aje.U6;
        Drawable Z = aje.Z(M, aje.u0(i11, this.K0));
        yje M2 = cke.M(i11);
        wie wieVar2 = this.K0;
        frameLayout.setBackground(Z);
        cke.j(frameLayout, Z, M2, null, wieVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.j2 = frameLayout2;
                frameLayout2.addView(frameLayout, nqh.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                cke.h(i7, this.K0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(nm.o());
                int i12 = aje.A6;
                cke.X(textView, i12, this.K0);
                if (starGift != null) {
                    textView.setText(ki6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView m = vs8.m(frameLayout, textView, nqh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m.setTextSize(1, 13.0f);
                m.setGravity(21);
                m.setTypeface(nm.o());
                cke.X(m, i12, this.K0);
                if (starGift != null) {
                    m.setText(ki6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(m, nqh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View adaVar = new ada(context, starGift, i10);
                int M3 = nm.M(6.0f);
                int i13 = aje.xi;
                Drawable Z2 = aje.Z(M3, aje.u0(i13, this.K0));
                yje M4 = cke.M(i13);
                wie wieVar3 = this.K0;
                adaVar.setBackground(Z2);
                cke.j(adaVar, Z2, M4, null, wieVar3);
                frameLayout.addView(adaVar, nqh.e(-1, -1, yv7.D1));
                bda bdaVar = new bda(context, i10);
                bdaVar.setWillNotDraw(false);
                frameLayout.addView(bdaVar, nqh.e(-1, -1, yv7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(nm.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(ki6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                bdaVar.addView(textView2, nqh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(nm.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(ki6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                bdaVar.addView(textView3, nqh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                v61 v61Var = new v61(this.K0, context, true);
                this.i2 = v61Var;
                v61Var.f();
                X0(false);
                linearLayout2.addView(v61Var, nqh.t(-1, 48, yv7.D1, 10, 10, 10, 10));
                v61Var.setOnClickListener(new z00(this, j, context, runnable, starGift, (byte) 3));
                lt ltVar = this.l1;
                this.I1 = true;
                ltVar.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), nm.M(200.0f));
                kf9 kf9Var = this.m1;
                int i14 = this.v0;
                kf9Var.setPadding(i14, 0, i14, nm.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new cda(this));
                this.m1.setOnItemClickListener(new ye9() { // from class: vca
                    @Override // ye9
                    public final void f(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        dda ddaVar = dda.this;
                        TL_stars.StarGift starGift3 = ddaVar.W1;
                        boolean z7 = ddaVar.R1;
                        ob2 ob2Var2 = ddaVar.e2;
                        ibc ibcVar = ddaVar.f2;
                        xa7 xa7Var2 = ddaVar.g2;
                        o4f o4fVar = ddaVar.o2;
                        if (!ddaVar.I1) {
                            i15--;
                        }
                        d3f G = o4fVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !ddaVar.k2;
                                ddaVar.k2 = z8;
                                if (ibcVar instanceof cec) {
                                    ((cec) ibcVar).name_hidden = z8;
                                }
                                xa7Var2.p6();
                                ob2Var2.e0(xa7Var2, true);
                                ddaVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -ddaVar.p2;
                                    ddaVar.p2 = i17;
                                    nm.F3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = ddaVar.l2;
                                ddaVar.l2 = !z9;
                                if (ibcVar instanceof cec) {
                                    cec cecVar3 = (cec) ibcVar;
                                    cecVar3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    cecVar3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    cecVar3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                xa7Var2.p6();
                                ob2Var2.e0(xa7Var2, true);
                                ddaVar.o2.O(true);
                                ddaVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = ddaVar.m2;
                                ddaVar.m2 = !z10;
                                boolean z11 = ibcVar instanceof ncc;
                                o35 o35Var2 = o35Var;
                                if (z11) {
                                    ncc nccVar3 = (ncc) ibcVar;
                                    if (z10) {
                                        nccVar3.currency = o35Var2.a();
                                        long e3 = o35Var2.e();
                                        nccVar3.amount = e3;
                                        if (o35Var2.g != null) {
                                            nccVar3.amount = (long) (Math.pow(10.0d, ck0.h().g(nccVar3.currency) - 6) * e3);
                                        }
                                    } else {
                                        nccVar3.currency = "XTR";
                                        nccVar3.amount = o35Var2.g();
                                    }
                                } else if (ibcVar instanceof mcc) {
                                    mcc mccVar2 = (mcc) ibcVar;
                                    if (z10) {
                                        mccVar2.currency = o35Var2.a();
                                        long e4 = o35Var2.e();
                                        mccVar2.amount = e4;
                                        if (o35Var2.g != null) {
                                            mccVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mccVar2.currency) - 6) * e4);
                                        }
                                    } else {
                                        mccVar2.currency = "XTR";
                                        mccVar2.amount = o35Var2.g();
                                    }
                                }
                                xa7Var2.p6();
                                ob2Var2.e0(xa7Var2, true);
                                ddaVar.o2.O(true);
                                ddaVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(F0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, nqh.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.j2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(nm.o());
                int i122 = aje.A6;
                cke.X(textView4, i122, this.K0);
                if (starGift != null) {
                }
                TextView m2 = vs8.m(frameLayout, textView4, nqh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m2.setTextSize(1, 13.0f);
                m2.setGravity(21);
                m2.setTypeface(nm.o());
                cke.X(m2, i122, this.K0);
                if (starGift != null) {
                }
                frameLayout.addView(m2, nqh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View adaVar2 = new ada(context, starGift, i10);
                int M32 = nm.M(6.0f);
                int i132 = aje.xi;
                Drawable Z22 = aje.Z(M32, aje.u0(i132, this.K0));
                yje M42 = cke.M(i132);
                wie wieVar32 = this.K0;
                adaVar2.setBackground(Z22);
                cke.j(adaVar2, Z22, M42, null, wieVar32);
                frameLayout.addView(adaVar2, nqh.e(-1, -1, yv7.D1));
                bda bdaVar2 = new bda(context, i10);
                bdaVar2.setWillNotDraw(false);
                frameLayout.addView(bdaVar2, nqh.e(-1, -1, yv7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(nm.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                bdaVar2.addView(textView22, nqh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(nm.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                bdaVar2.addView(textView32, nqh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                v61 v61Var2 = new v61(this.K0, context, true);
                this.i2 = v61Var2;
                v61Var2.f();
                X0(false);
                linearLayout2.addView(v61Var2, nqh.t(-1, 48, yv7.D1, 10, 10, 10, 10));
                v61Var2.setOnClickListener(new z00(this, j, context, runnable, starGift, (byte) 3));
                lt ltVar2 = this.l1;
                this.I1 = true;
                ltVar2.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), nm.M(200.0f));
                kf9 kf9Var2 = this.m1;
                int i142 = this.v0;
                kf9Var2.setPadding(i142, 0, i142, nm.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new cda(this));
                this.m1.setOnItemClickListener(new ye9() { // from class: vca
                    @Override // ye9
                    public final void f(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        dda ddaVar = dda.this;
                        TL_stars.StarGift starGift3 = ddaVar.W1;
                        boolean z7 = ddaVar.R1;
                        ob2 ob2Var2 = ddaVar.e2;
                        ibc ibcVar = ddaVar.f2;
                        xa7 xa7Var2 = ddaVar.g2;
                        o4f o4fVar = ddaVar.o2;
                        if (!ddaVar.I1) {
                            i15--;
                        }
                        d3f G = o4fVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !ddaVar.k2;
                                ddaVar.k2 = z8;
                                if (ibcVar instanceof cec) {
                                    ((cec) ibcVar).name_hidden = z8;
                                }
                                xa7Var2.p6();
                                ob2Var2.e0(xa7Var2, true);
                                ddaVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -ddaVar.p2;
                                    ddaVar.p2 = i17;
                                    nm.F3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = ddaVar.l2;
                                ddaVar.l2 = !z9;
                                if (ibcVar instanceof cec) {
                                    cec cecVar3 = (cec) ibcVar;
                                    cecVar3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    cecVar3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    cecVar3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                xa7Var2.p6();
                                ob2Var2.e0(xa7Var2, true);
                                ddaVar.o2.O(true);
                                ddaVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = ddaVar.m2;
                                ddaVar.m2 = !z10;
                                boolean z11 = ibcVar instanceof ncc;
                                o35 o35Var2 = o35Var;
                                if (z11) {
                                    ncc nccVar3 = (ncc) ibcVar;
                                    if (z10) {
                                        nccVar3.currency = o35Var2.a();
                                        long e3 = o35Var2.e();
                                        nccVar3.amount = e3;
                                        if (o35Var2.g != null) {
                                            nccVar3.amount = (long) (Math.pow(10.0d, ck0.h().g(nccVar3.currency) - 6) * e3);
                                        }
                                    } else {
                                        nccVar3.currency = "XTR";
                                        nccVar3.amount = o35Var2.g();
                                    }
                                } else if (ibcVar instanceof mcc) {
                                    mcc mccVar2 = (mcc) ibcVar;
                                    if (z10) {
                                        mccVar2.currency = o35Var2.a();
                                        long e4 = o35Var2.e();
                                        mccVar2.amount = e4;
                                        if (o35Var2.g != null) {
                                            mccVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mccVar2.currency) - 6) * e4);
                                        }
                                    } else {
                                        mccVar2.currency = "XTR";
                                        mccVar2.amount = o35Var2.g();
                                    }
                                }
                                xa7Var2.p6();
                                ob2Var2.e0(xa7Var2, true);
                                ddaVar.o2.O(true);
                                ddaVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(F0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, nqh.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.j2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(nm.o());
        int i1222 = aje.A6;
        cke.X(textView42, i1222, this.K0);
        if (starGift != null) {
        }
        TextView m22 = vs8.m(frameLayout, textView42, nqh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m22.setTextSize(1, 13.0f);
        m22.setGravity(21);
        m22.setTypeface(nm.o());
        cke.X(m22, i1222, this.K0);
        if (starGift != null) {
        }
        frameLayout.addView(m22, nqh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View adaVar22 = new ada(context, starGift, i10);
        int M322 = nm.M(6.0f);
        int i1322 = aje.xi;
        Drawable Z222 = aje.Z(M322, aje.u0(i1322, this.K0));
        yje M422 = cke.M(i1322);
        wie wieVar322 = this.K0;
        adaVar22.setBackground(Z222);
        cke.j(adaVar22, Z222, M422, null, wieVar322);
        frameLayout.addView(adaVar22, nqh.e(-1, -1, yv7.D1));
        bda bdaVar22 = new bda(context, i10);
        bdaVar22.setWillNotDraw(false);
        frameLayout.addView(bdaVar22, nqh.e(-1, -1, yv7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(nm.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        bdaVar22.addView(textView222, nqh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(nm.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        bdaVar22.addView(textView322, nqh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        v61 v61Var22 = new v61(this.K0, context, true);
        this.i2 = v61Var22;
        v61Var22.f();
        X0(false);
        linearLayout2.addView(v61Var22, nqh.t(-1, 48, yv7.D1, 10, 10, 10, 10));
        v61Var22.setOnClickListener(new z00(this, j, context, runnable, starGift, (byte) 3));
        lt ltVar22 = this.l1;
        this.I1 = true;
        ltVar22.j1(true);
        this.o2.O(false);
        this.l1.g1(this.o2.H.size(), nm.M(200.0f));
        kf9 kf9Var22 = this.m1;
        int i1422 = this.v0;
        kf9Var22.setPadding(i1422, 0, i1422, nm.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
        this.m1.i(new cda(this));
        this.m1.setOnItemClickListener(new ye9() { // from class: vca
            @Override // ye9
            public final void f(int i15, View view2) {
                TL_stars.StarGift starGift2;
                dda ddaVar = dda.this;
                TL_stars.StarGift starGift3 = ddaVar.W1;
                boolean z7 = ddaVar.R1;
                ob2 ob2Var2 = ddaVar.e2;
                ibc ibcVar = ddaVar.f2;
                xa7 xa7Var2 = ddaVar.g2;
                o4f o4fVar = ddaVar.o2;
                if (!ddaVar.I1) {
                    i15--;
                }
                d3f G = o4fVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !ddaVar.k2;
                        ddaVar.k2 = z8;
                        if (ibcVar instanceof cec) {
                            ((cec) ibcVar).name_hidden = z8;
                        }
                        xa7Var2.p6();
                        ob2Var2.e0(xa7Var2, true);
                        ddaVar.o2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -ddaVar.p2;
                            ddaVar.p2 = i17;
                            nm.F3(i17, view2, null);
                            return;
                        }
                        boolean z9 = ddaVar.l2;
                        ddaVar.l2 = !z9;
                        if (ibcVar instanceof cec) {
                            cec cecVar3 = (cec) ibcVar;
                            cecVar3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            cecVar3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            cecVar3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        xa7Var2.p6();
                        ob2Var2.e0(xa7Var2, true);
                        ddaVar.o2.O(true);
                        ddaVar.X0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = ddaVar.m2;
                        ddaVar.m2 = !z10;
                        boolean z11 = ibcVar instanceof ncc;
                        o35 o35Var2 = o35Var;
                        if (z11) {
                            ncc nccVar3 = (ncc) ibcVar;
                            if (z10) {
                                nccVar3.currency = o35Var2.a();
                                long e3 = o35Var2.e();
                                nccVar3.amount = e3;
                                if (o35Var2.g != null) {
                                    nccVar3.amount = (long) (Math.pow(10.0d, ck0.h().g(nccVar3.currency) - 6) * e3);
                                }
                            } else {
                                nccVar3.currency = "XTR";
                                nccVar3.amount = o35Var2.g();
                            }
                        } else if (ibcVar instanceof mcc) {
                            mcc mccVar2 = (mcc) ibcVar;
                            if (z10) {
                                mccVar2.currency = o35Var2.a();
                                long e4 = o35Var2.e();
                                mccVar2.amount = e4;
                                if (o35Var2.g != null) {
                                    mccVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(mccVar2.currency) - 6) * e4);
                                }
                            } else {
                                mccVar2.currency = "XTR";
                                mccVar2.amount = o35Var2.g();
                            }
                        }
                        xa7Var2.p6();
                        ob2Var2.e0(xa7Var2, true);
                        ddaVar.o2.O(true);
                        ddaVar.X0(true);
                    }
                }
            }
        });
        this.n1.setTitle(F0());
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.S1, 0, true, new sca(this, (byte) 0), this.K0);
        this.o2 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return ki6.M0(this.R1 ? 2131749804 : 2131749810, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (gj7.w1(this.S1).Q1(this.T1) > 0) {
            return null;
        }
        ibc ibcVar = this.f2;
        if (ibcVar instanceof cec) {
            return ((cec) ibcVar).message;
        }
        if (ibcVar instanceof mcc) {
            return ((mcc) ibcVar).message;
        }
        if (ibcVar instanceof ncc) {
            return ((ncc) ibcVar).message;
        }
        return null;
    }

    public u41 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return u41.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.S1;
        gj7 w1 = gj7.w1(i);
        long j = this.T1;
        rzc c2 = w1.c2(j);
        TLObject f2 = gj7.w1(i).f2(j);
        int i2 = 0;
        if (c2 != null && (f2 instanceof qzc)) {
            qzc qzcVar = (qzc) f2;
            qzcVar.premium = true;
            gj7.w1(i).p4(qzcVar, true, false);
            yv7.f(i).k(yv7.G0, Long.valueOf(qzcVar.id), c2);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            jr5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            yv1 yv1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof yv1) {
                    yv1Var = (yv1) eVar2;
                    if (yv1Var.a() != j) {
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
            if (yv1Var == null || yv1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new yv1(ss6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        c15 c15Var = this.X1;
        int i = this.S1;
        v61 v61Var = this.i2;
        if (c15Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            c15 c15Var2 = this.X1;
            if (g) {
                int i2 = c15Var2.d.auction_start_date - currentTime;
                v61Var.i(ki6.M0(2131750220, null), z, true);
                v61Var.g(ki6.a0(null, null, 2131750215, ki6.c0(i2)), z);
                return;
            }
            dqc dqcVar = c15Var2.f;
            if (dqcVar == null) {
                v61Var.i(ki6.M0(2131750225, null), z, true);
                v61Var.g(null, z);
                return;
            } else {
                int i3 = dqcVar.end_date - currentTime;
                v61Var.i(ki6.M0(2131750225, null), z, true);
                v61Var.g(ki6.a0(null, null, 2131750201, ki6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.W1;
        so2[] so2VarArr = this.q2;
        if (starGift != null) {
            long j = o5b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.l2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.n2.getText()) ? 0L : this.d2);
            v61Var.i(s7b.h1(false, ki6.H(',', this.R1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), so2VarArr), z, true);
            if (!o5b.v(i, false).e || j2 <= j) {
                v61Var.g(null, z);
                return;
            } else {
                v61Var.g(ki6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        o35 o35Var = this.Y1;
        if (o35Var != null) {
            if (this.m2) {
                v61Var.i(s7b.c1(ki6.a0(null, null, 2131749860, ki6.E(o35Var.g(), ',')), 1.0f, so2VarArr), z, true);
                so2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                v61Var.i(new SpannableStringBuilder(ki6.a0(null, null, 2131749861, o35Var.c())), z, true);
            }
            v61Var.g(charSequence, z);
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.E3) {
            X0(true);
            o4f o4fVar = this.o2;
            if (o4fVar == null || this.Y1 == null) {
                return;
            }
            o4fVar.O(true);
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        yca ycaVar = this.n2;
        int emojiPadding = ycaVar.b.getEmojiPadding();
        ax3 ax3Var = ycaVar.b;
        if (emojiPadding > 0) {
            ax3Var.m(true);
            return;
        }
        if (ax3Var.w) {
            ax3Var.l();
            return;
        }
        ax3Var.u();
        if (this.X1 != null) {
            g15.c(this.S1).n(this.X1.b, this);
        }
        this.r2 = true;
        super.dismiss();
    }

    @Override // dz0
    public final void j0() {
        this.m1.e0();
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            LinearLayout linearLayout = this.h2;
            if (linearLayout != null) {
                int u0 = aje.u0(aje.b5, this.K0);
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
            z65 z65Var = this.s2;
            if (z65Var != null) {
                z65Var.a(aje.u0(aje.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.S1).b(this, yv7.E3);
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        yca ycaVar = this.n2;
        int emojiPadding = ycaVar.b.getEmojiPadding();
        ax3 ax3Var = ycaVar.b;
        if (emojiPadding > 0) {
            ax3Var.m(true);
        } else if (ax3Var.w) {
            ax3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.S1).n(this, yv7.E3);
    }

    @Override // f15
    public final void q(c15 c15Var) {
        this.X1 = c15Var;
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        yca ycaVar = this.n2;
        if (ycaVar != null) {
            ycaVar.b.v();
        }
        super.show();
    }
}
