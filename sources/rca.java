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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class rca extends wz0 implements nu7, nz4 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public kz4 U1;
    public final r15 V1;
    public final String W1;
    public final Runnable X1;
    public final lca Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final mm1 b2;
    public final TLRPC.MessageAction c2;
    public final ca7 d2;
    public final LinearLayout e2;
    public final l61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final mca k2;
    public rhc l2;
    public int m2;
    public final wo2[] n2;
    public boolean o2;
    public final s45 p2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rca(Context context, int i, final TL_stars.StarGift starGift, final r15 r15Var, long j, Runnable runnable, final boolean z, final boolean z2) {
        super(context, null, true, false, 2, null);
        float f;
        long j2;
        Integer num;
        Integer num2;
        int w0;
        int i2;
        boolean z3;
        int i3;
        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium;
        int i4;
        this.i2 = false;
        this.j2 = false;
        this.m2 = -2;
        this.n2 = new wo2[1];
        this.o2 = false;
        boolean z4 = j == djc.h(i).e();
        this.O1 = z4;
        this.L0 = (byte) 4;
        F();
        this.y1 = am.M(4.0f);
        this.z1 = am.M(-10.0f);
        if (z4) {
            this.h2 = true;
        }
        this.P1 = i;
        this.Q1 = j;
        this.T1 = starGift;
        if (starGift == null || !starGift.auction) {
            f = 4.0f;
        } else {
            f = 4.0f;
            this.U1 = oz4.c(i).l(starGift.id, this);
        }
        this.V1 = r15Var;
        this.X1 = runnable;
        this.R1 = z;
        this.S1 = z2;
        if (z) {
            this.i2 = true;
        } else if (z2) {
            this.i2 = false;
        }
        this.q1 = 0.2f;
        if (j >= 0) {
            j2 = 0;
            this.W1 = rjc.l(li7.s1(i).X1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
            this.W1 = M0 == null ? "" : M0.title;
        }
        mm1 mm1Var = new mm1(this.H0, context, false);
        this.b2 = mm1Var;
        mm1Var.setDelegate(new kca());
        lca lcaVar = new lca(this, context);
        this.Y1 = lcaVar;
        Drawable d = gu8.d(null, i, j, jwb.I.o());
        lcaVar.P(d);
        s45 s45Var = new s45();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof xm7) {
                xm7 xm7Var = (xm7) d;
                if (xm7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = xm7Var.a;
                    if (iArr != null && iArr.length > 0) {
                        num = Integer.valueOf(iArr[0]);
                    }
                }
            }
            num = null;
        }
        if (num != null) {
            w0 = num.intValue();
            num2 = num;
        } else {
            num2 = num;
            w0 = jwb.w0(jwb.h5, this.H0);
        }
        s45Var.a(w0);
        this.p2 = num2 == null ? s45Var : null;
        rm0 rm0Var = new rm0(s45Var, s45Var, s45Var);
        ewb ewbVar = this.H0;
        int i5 = jwb.h5;
        rm0Var.q(new km0(i5, ewbVar));
        rm0Var.s(am.M(20.0f));
        rm0Var.r(am.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z1 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (r15Var != null) {
                if (r15Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = r15Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = r15Var.a();
                    long e = r15Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (r15Var.h != null) {
                        i3 = i5;
                        tL_messageActionGiftCode.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode.currency) - 6) * e);
                    } else {
                        i3 = i5;
                    }
                    tL_messageActionGiftCode.flags |= 16;
                    tL_messageActionGiftCode.message = new TLRPC.TL_textWithEntities();
                    this.c2 = tL_messageActionGiftCode;
                    tL_messageActionGiftPremium = tL_messageActionGiftCode;
                } else {
                    z3 = z5;
                    i3 = i5;
                    if (r15Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = r15Var.d();
                        tL_messageActionGiftPremium2.currency = r15Var.a();
                        long e2 = r15Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (r15Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.c2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            ul4.i("SendGiftSheet with no star gift and no premium tier");
            throw null;
        }
        i2 = 6;
        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = new TLRPC.TL_messageActionStarGift();
        tL_messageActionStarGift.gift = starGift;
        tL_messageActionStarGift.flags |= 2;
        tL_messageActionStarGift.message = new TLRPC.TL_textWithEntities();
        tL_messageActionStarGift.convert_stars = starGift.convert_stars;
        tL_messageActionStarGift.forceIn = true;
        this.c2 = tL_messageActionStarGift;
        z3 = z4;
        i3 = i5;
        tL_messageActionGiftPremium = tL_messageActionStarGift;
        if (tL_messageActionGiftPremium instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) tL_messageActionGiftPremium;
            boolean z6 = this.i2;
            tL_messageActionStarGift2.can_upgrade = z6 || (z3 && starGift != null && starGift.can_upgrade);
            tL_messageActionStarGift2.upgrade_stars = (z3 || !z6) ? j2 : starGift.upgrade_stars;
            tL_messageActionStarGift2.convert_stars = z6 ? j2 : starGift.convert_stars;
        }
        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
        tL_messageService.id = 1;
        tL_messageService.dialog_id = j;
        tL_messageService.from_id = li7.s1(i).y1(djc.h(i).e());
        tL_messageService.peer_id = li7.s1(i).y1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long M1 = starGift != null ? li7.s1(i).M1(j) : j2;
        this.a2 = M1;
        ca7 ca7Var = new ca7(i, tL_messageService, false, false);
        this.d2 = ca7Var;
        byte b = 1;
        mm1Var.h0(ca7Var, true);
        linearLayout.addView(mm1Var, b1f.t(-1, -1, ru7.D1, 0, M1 > j2 ? 0 : 8, 0, 8));
        lcaVar.addView(linearLayout, b1f.e(-1, -1, ru7.D1));
        mca mcaVar = new mca(this, context, (bva) this.b, jh6.M0(starGift != null ? 2131750073 : 2131750072, null), li7.s1(i).n4.O1.f(), this.H0, rm0Var, i);
        this.k2 = mcaVar;
        vv3 vv3Var = mcaVar.b;
        vv3Var.getEditText().addTextChangedListener(new zi());
        vv3Var.U = true;
        mcaVar.setShowLimitWhenNear(50);
        this.G1 = vv3Var;
        mcaVar.setShowLimitOnFocus(true);
        mcaVar.setDivider(false);
        kf3 kf3Var = new kf3(mcaVar, (byte) 20);
        vv3Var.getEditText().setImeOptions(i2);
        vv3Var.getEditText().setOnEditorActionListener(new cz1(kf3Var, b));
        int i6 = this.s0;
        mcaVar.setPadding(i6, 0, i6, 0);
        nca ncaVar = new nca();
        ncaVar.C = false;
        ncaVar.m = false;
        ncaVar.n(350L);
        ncaVar.o(r63.h);
        ncaVar.D = (byte) 40;
        this.j1.setItemAnimator(ncaVar);
        this.l2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(jwb.w0(i7, this.H0));
        int i8 = this.s0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.s0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, b1f.e(-1, -2, 87));
        View view = new View(context);
        hxb.h(jwb.K5, this.H0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(b1f.z(-1.0f), b1f.z(1.0f / am.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = am.M(6.0f);
        int i11 = jwb.a7;
        Drawable b0 = jwb.b0(M, jwb.w0(i11, this.H0));
        dxb M2 = hxb.M(i11);
        ewb ewbVar2 = this.H0;
        frameLayout.setBackground(b0);
        hxb.j(frameLayout, b0, M2, null, ewbVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.g2 = frameLayout2;
                frameLayout2.addView(frameLayout, b1f.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                hxb.h(i7, this.H0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(am.o());
                int i12 = jwb.G6;
                hxb.X(textView, i12, this.H0);
                if (starGift != null) {
                    textView.setText(jh6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView l = zr8.l(frameLayout, textView, b1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l.setTextSize(1, 13.0f);
                l.setGravity(21);
                l.setTypeface(am.o());
                hxb.X(l, i12, this.H0);
                if (starGift != null) {
                    l.setText(jh6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(l, b1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View ocaVar = new oca(context, starGift, i10);
                int M3 = am.M(6.0f);
                int i13 = jwb.Di;
                Drawable b02 = jwb.b0(M3, jwb.w0(i13, this.H0));
                dxb M4 = hxb.M(i13);
                ewb ewbVar3 = this.H0;
                ocaVar.setBackground(b02);
                hxb.j(ocaVar, b02, M4, null, ewbVar3);
                frameLayout.addView(ocaVar, b1f.e(-1, -1, ru7.D1));
                pca pcaVar = new pca(context, i10);
                pcaVar.setWillNotDraw(false);
                frameLayout.addView(pcaVar, b1f.e(-1, -1, ru7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(am.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(jh6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                pcaVar.addView(textView2, b1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(am.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(jh6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                pcaVar.addView(textView3, b1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                l61 l61Var = new l61(this.H0, context, true);
                this.f2 = l61Var;
                l61Var.f();
                W0(false);
                linearLayout2.addView(l61Var, b1f.t(-1, 48, ru7.D1, 10, 10, 10, 10));
                l61Var.setOnClickListener(new j00(this, j, context, runnable, starGift, (byte) 3));
                xs xsVar = this.i1;
                this.F1 = true;
                xsVar.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), am.M(200.0f));
                ye9 ye9Var = this.j1;
                int i14 = this.s0;
                ye9Var.setPadding(i14, 0, i14, am.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new qca(this));
                this.j1.setOnItemClickListener(new me9() { // from class: jca
                    @Override // me9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        rca rcaVar = rca.this;
                        TL_stars.StarGift starGift3 = rcaVar.T1;
                        boolean z7 = rcaVar.O1;
                        mm1 mm1Var2 = rcaVar.b2;
                        TLRPC.MessageAction messageAction = rcaVar.c2;
                        ca7 ca7Var2 = rcaVar.d2;
                        rhc rhcVar = rcaVar.l2;
                        if (!rcaVar.F1) {
                            i15--;
                        }
                        ggc G = rhcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !rcaVar.h2;
                                rcaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                ca7Var2.c6();
                                mm1Var2.h0(ca7Var2, true);
                                rcaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -rcaVar.m2;
                                    rcaVar.m2 = i17;
                                    am.D3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = rcaVar.i2;
                                rcaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                ca7Var2.c6();
                                mm1Var2.h0(ca7Var2, true);
                                rcaVar.l2.O(true);
                                rcaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = rcaVar.j2;
                                rcaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                r15 r15Var2 = r15Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = r15Var2.a();
                                        long e3 = r15Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (r15Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = r15Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = r15Var2.a();
                                        long e4 = r15Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (r15Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = r15Var2.g();
                                    }
                                }
                                ca7Var2.c6();
                                mm1Var2.h0(ca7Var2, true);
                                rcaVar.l2.O(true);
                                rcaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, b1f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.g2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(am.o());
                int i122 = jwb.G6;
                hxb.X(textView4, i122, this.H0);
                if (starGift != null) {
                }
                TextView l2 = zr8.l(frameLayout, textView4, b1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l2.setTextSize(1, 13.0f);
                l2.setGravity(21);
                l2.setTypeface(am.o());
                hxb.X(l2, i122, this.H0);
                if (starGift != null) {
                }
                frameLayout.addView(l2, b1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View ocaVar2 = new oca(context, starGift, i10);
                int M32 = am.M(6.0f);
                int i132 = jwb.Di;
                Drawable b022 = jwb.b0(M32, jwb.w0(i132, this.H0));
                dxb M42 = hxb.M(i132);
                ewb ewbVar32 = this.H0;
                ocaVar2.setBackground(b022);
                hxb.j(ocaVar2, b022, M42, null, ewbVar32);
                frameLayout.addView(ocaVar2, b1f.e(-1, -1, ru7.D1));
                pca pcaVar2 = new pca(context, i10);
                pcaVar2.setWillNotDraw(false);
                frameLayout.addView(pcaVar2, b1f.e(-1, -1, ru7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(am.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                pcaVar2.addView(textView22, b1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(am.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                pcaVar2.addView(textView32, b1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                l61 l61Var2 = new l61(this.H0, context, true);
                this.f2 = l61Var2;
                l61Var2.f();
                W0(false);
                linearLayout2.addView(l61Var2, b1f.t(-1, 48, ru7.D1, 10, 10, 10, 10));
                l61Var2.setOnClickListener(new j00(this, j, context, runnable, starGift, (byte) 3));
                xs xsVar2 = this.i1;
                this.F1 = true;
                xsVar2.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), am.M(200.0f));
                ye9 ye9Var2 = this.j1;
                int i142 = this.s0;
                ye9Var2.setPadding(i142, 0, i142, am.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new qca(this));
                this.j1.setOnItemClickListener(new me9() { // from class: jca
                    @Override // me9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        rca rcaVar = rca.this;
                        TL_stars.StarGift starGift3 = rcaVar.T1;
                        boolean z7 = rcaVar.O1;
                        mm1 mm1Var2 = rcaVar.b2;
                        TLRPC.MessageAction messageAction = rcaVar.c2;
                        ca7 ca7Var2 = rcaVar.d2;
                        rhc rhcVar = rcaVar.l2;
                        if (!rcaVar.F1) {
                            i15--;
                        }
                        ggc G = rhcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !rcaVar.h2;
                                rcaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                ca7Var2.c6();
                                mm1Var2.h0(ca7Var2, true);
                                rcaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -rcaVar.m2;
                                    rcaVar.m2 = i17;
                                    am.D3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = rcaVar.i2;
                                rcaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                ca7Var2.c6();
                                mm1Var2.h0(ca7Var2, true);
                                rcaVar.l2.O(true);
                                rcaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = rcaVar.j2;
                                rcaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                r15 r15Var2 = r15Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = r15Var2.a();
                                        long e3 = r15Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (r15Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = r15Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = r15Var2.a();
                                        long e4 = r15Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (r15Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = r15Var2.g();
                                    }
                                }
                                ca7Var2.c6();
                                mm1Var2.h0(ca7Var2, true);
                                rcaVar.l2.O(true);
                                rcaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, b1f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.g2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(am.o());
        int i1222 = jwb.G6;
        hxb.X(textView42, i1222, this.H0);
        if (starGift != null) {
        }
        TextView l22 = zr8.l(frameLayout, textView42, b1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l22.setTextSize(1, 13.0f);
        l22.setGravity(21);
        l22.setTypeface(am.o());
        hxb.X(l22, i1222, this.H0);
        if (starGift != null) {
        }
        frameLayout.addView(l22, b1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View ocaVar22 = new oca(context, starGift, i10);
        int M322 = am.M(6.0f);
        int i1322 = jwb.Di;
        Drawable b0222 = jwb.b0(M322, jwb.w0(i1322, this.H0));
        dxb M422 = hxb.M(i1322);
        ewb ewbVar322 = this.H0;
        ocaVar22.setBackground(b0222);
        hxb.j(ocaVar22, b0222, M422, null, ewbVar322);
        frameLayout.addView(ocaVar22, b1f.e(-1, -1, ru7.D1));
        pca pcaVar22 = new pca(context, i10);
        pcaVar22.setWillNotDraw(false);
        frameLayout.addView(pcaVar22, b1f.e(-1, -1, ru7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(am.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        pcaVar22.addView(textView222, b1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(am.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        pcaVar22.addView(textView322, b1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        l61 l61Var22 = new l61(this.H0, context, true);
        this.f2 = l61Var22;
        l61Var22.f();
        W0(false);
        linearLayout2.addView(l61Var22, b1f.t(-1, 48, ru7.D1, 10, 10, 10, 10));
        l61Var22.setOnClickListener(new j00(this, j, context, runnable, starGift, (byte) 3));
        xs xsVar22 = this.i1;
        this.F1 = true;
        xsVar22.j1(true);
        this.l2.O(false);
        this.i1.g1(this.l2.E.size(), am.M(200.0f));
        ye9 ye9Var22 = this.j1;
        int i1422 = this.s0;
        ye9Var22.setPadding(i1422, 0, i1422, am.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
        this.j1.i(new qca(this));
        this.j1.setOnItemClickListener(new me9() { // from class: jca
            @Override // me9
            public final void d(int i15, View view2) {
                TL_stars.StarGift starGift2;
                rca rcaVar = rca.this;
                TL_stars.StarGift starGift3 = rcaVar.T1;
                boolean z7 = rcaVar.O1;
                mm1 mm1Var2 = rcaVar.b2;
                TLRPC.MessageAction messageAction = rcaVar.c2;
                ca7 ca7Var2 = rcaVar.d2;
                rhc rhcVar = rcaVar.l2;
                if (!rcaVar.F1) {
                    i15--;
                }
                ggc G = rhcVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !rcaVar.h2;
                        rcaVar.h2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        ca7Var2.c6();
                        mm1Var2.h0(ca7Var2, true);
                        rcaVar.l2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -rcaVar.m2;
                            rcaVar.m2 = i17;
                            am.D3(i17, view2, null);
                            return;
                        }
                        boolean z9 = rcaVar.i2;
                        rcaVar.i2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        ca7Var2.c6();
                        mm1Var2.h0(ca7Var2, true);
                        rcaVar.l2.O(true);
                        rcaVar.W0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = rcaVar.j2;
                        rcaVar.j2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        r15 r15Var2 = r15Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = r15Var2.a();
                                long e3 = r15Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (r15Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = r15Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = r15Var2.a();
                                long e4 = r15Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (r15Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = r15Var2.g();
                            }
                        }
                        ca7Var2.c6();
                        mm1Var2.h0(ca7Var2, true);
                        rcaVar.l2.O(true);
                        rcaVar.W0(true);
                    }
                }
            }
        });
        this.k1.setTitle(E0());
    }

    @Override // wz0
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.P1, 0, true, new gca(this, (byte) 0), this.H0);
        this.l2 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return jh6.M0(this.O1 ? 2131749879 : 2131749885, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (li7.s1(this.P1).M1(this.Q1) > 0) {
            return null;
        }
        TLRPC.MessageAction messageAction = this.c2;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            return ((TLRPC.TL_messageActionStarGift) messageAction).message;
        }
        if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
            return ((TLRPC.TL_messageActionGiftCode) messageAction).message;
        }
        if (messageAction instanceof TLRPC.TL_messageActionGiftPremium) {
            return ((TLRPC.TL_messageActionGiftPremium) messageAction).message;
        }
        return null;
    }

    public m41 U0() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return m41.b0(S);
    }

    public final void V0(boolean z) {
        int i = this.P1;
        li7 s1 = li7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = li7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            li7.s1(i).j4(user, true, false);
            ru7.f(i).k(ru7.G0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            iq5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            hw1 hw1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof hw1) {
                    hw1Var = (hw1) eVar2;
                    if (hw1Var.a() != j) {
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
            if (hw1Var == null || hw1Var.a() != j) {
                ((ActionBarLayout) parentLayout).S(new hw1(xz6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        kz4 kz4Var = this.U1;
        int i = this.P1;
        l61 l61Var = this.f2;
        if (kz4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            kz4 kz4Var2 = this.U1;
            if (g) {
                int i2 = kz4Var2.d.auction_start_date - currentTime;
                l61Var.i(jh6.M0(2131750295, null), z, true);
                l61Var.g(jh6.a0(null, null, 2131750290, jh6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = kz4Var2.f;
            if (tL_starGiftAuctionState == null) {
                l61Var.i(jh6.M0(2131750300, null), z, true);
                l61Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                l61Var.i(jh6.M0(2131750300, null), z, true);
                l61Var.g(jh6.a0(null, null, 2131750276, jh6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.T1;
        wo2[] wo2VarArr = this.n2;
        if (starGift != null) {
            long j = o5b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.i2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.k2.getText()) ? 0L : this.a2);
            l61Var.i(t7b.a1(false, jh6.H(',', this.O1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), wo2VarArr), z, true);
            if (!o5b.v(i, false).e || j2 <= j) {
                l61Var.g(null, z);
                return;
            } else {
                l61Var.g(jh6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        r15 r15Var = this.V1;
        if (r15Var != null) {
            if (this.j2) {
                l61Var.i(t7b.V0(jh6.a0(null, null, 2131749935, jh6.E(r15Var.g(), ',')), 1.0f, wo2VarArr), z, true);
                wo2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                l61Var.i(new SpannableStringBuilder(jh6.a0(null, null, 2131749936, r15Var.c())), z, true);
            }
            l61Var.g(charSequence, z);
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.B3) {
            W0(true);
            rhc rhcVar = this.l2;
            if (rhcVar == null || this.V1 == null) {
                return;
            }
            rhcVar.O(true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        mca mcaVar = this.k2;
        int emojiPadding = mcaVar.b.getEmojiPadding();
        vv3 vv3Var = mcaVar.b;
        if (emojiPadding > 0) {
            vv3Var.m(true);
            return;
        }
        if (vv3Var.w) {
            vv3Var.l();
            return;
        }
        vv3Var.u();
        if (this.U1 != null) {
            oz4.c(this.P1).n(this.U1.b, this);
        }
        this.o2 = true;
        super.dismiss();
    }

    @Override // vy0
    public final void i0() {
        this.j1.c0();
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.e2;
            if (linearLayout != null) {
                int w0 = jwb.w0(jwb.h5, this.H0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != w0) {
                        colorDrawable.setColor(w0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(w0);
                    int i = this.s0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            s45 s45Var = this.p2;
            if (s45Var != null) {
                s45Var.a(jwb.w0(jwb.h5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.P1).b(this, ru7.B3);
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        mca mcaVar = this.k2;
        int emojiPadding = mcaVar.b.getEmojiPadding();
        vv3 vv3Var = mcaVar.b;
        if (emojiPadding > 0) {
            vv3Var.m(true);
        } else if (vv3Var.w) {
            vv3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.P1).n(this, ru7.B3);
    }

    @Override // nz4
    public final void r(kz4 kz4Var) {
        this.U1 = kz4Var;
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        mca mcaVar = this.k2;
        if (mcaVar != null) {
            mcaVar.b.v();
        }
        super.show();
    }
}
