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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class nma extends j11 implements r28, j55 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final TL_stars.StarGift W1;
    public g55 X1;
    public final s75 Y1;
    public final String Z1;
    public final Runnable a2;
    public final hma b2;
    public final LinearLayout c2;
    public final long d2;
    public final yd2 e2;
    public final TLRPC.MessageAction f2;
    public final qh7 g2;
    public final LinearLayout h2;
    public final d81 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final ima n2;
    public jtc o2;
    public int p2;
    public final nr2[] q2;
    public boolean r2;
    public final fb5 s2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nma(Context context, int i, final TL_stars.StarGift starGift, final s75 s75Var, long j, Runnable runnable, final boolean z, final boolean z2) {
        super(context, null, true, false, 2, null);
        float f;
        long j2;
        Integer num;
        Integer num2;
        int u0;
        int i2;
        boolean z3;
        int i3;
        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium;
        int i4;
        this.l2 = false;
        this.m2 = false;
        this.p2 = -2;
        this.q2 = new nr2[1];
        this.r2 = false;
        boolean z4 = j == yuc.h(i).e();
        this.R1 = z4;
        this.O0 = (byte) 4;
        E();
        this.B1 = cn.M(4.0f);
        this.C1 = cn.M(-10.0f);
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
            this.X1 = k55.c(i).l(starGift.id, this);
        }
        this.Y1 = s75Var;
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
            this.Z1 = lvc.l(cq7.w1(i).b2(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
            this.Z1 = O0 == null ? "" : O0.title;
        }
        yd2 yd2Var = new yd2(this.K0, context, false);
        this.e2 = yd2Var;
        yd2Var.setDelegate(new gma());
        hma hmaVar = new hma(this, context);
        this.b2 = hmaVar;
        Drawable d = s29.d(null, i, j, d7c.I.o());
        hmaVar.O(d);
        fb5 fb5Var = new fb5();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof pu7) {
                pu7 pu7Var = (pu7) d;
                if (pu7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = pu7Var.a;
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
            u0 = d7c.u0(d7c.b5, this.K0);
        }
        fb5Var.a(u0);
        this.s2 = num2 == null ? fb5Var : null;
        ho0 ho0Var = new ho0(fb5Var, fb5Var, fb5Var);
        z6c z6cVar = this.K0;
        int i5 = d7c.b5;
        ho0Var.q(new ao0(i5, z6cVar));
        ho0Var.s(cn.M(20.0f));
        ho0Var.r(cn.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c2 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (s75Var != null) {
                if (s75Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = s75Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = s75Var.a();
                    long e = s75Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (s75Var.h != null) {
                        i3 = i5;
                        tL_messageActionGiftCode.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftCode.currency) - 6) * e);
                    } else {
                        i3 = i5;
                    }
                    tL_messageActionGiftCode.flags |= 16;
                    tL_messageActionGiftCode.message = new TLRPC.TL_textWithEntities();
                    this.f2 = tL_messageActionGiftCode;
                    tL_messageActionGiftPremium = tL_messageActionGiftCode;
                } else {
                    z3 = z5;
                    i3 = i5;
                    if (s75Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = s75Var.d();
                        tL_messageActionGiftPremium2.currency = s75Var.a();
                        long e2 = s75Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (s75Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.f2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            hr4.g("SendGiftSheet with no star gift and no premium tier");
            throw null;
        }
        i2 = 6;
        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = new TLRPC.TL_messageActionStarGift();
        tL_messageActionStarGift.gift = starGift;
        tL_messageActionStarGift.flags |= 2;
        tL_messageActionStarGift.message = new TLRPC.TL_textWithEntities();
        tL_messageActionStarGift.convert_stars = starGift.convert_stars;
        tL_messageActionStarGift.forceIn = true;
        this.f2 = tL_messageActionStarGift;
        z3 = z4;
        i3 = i5;
        tL_messageActionGiftPremium = tL_messageActionStarGift;
        if (tL_messageActionGiftPremium instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) tL_messageActionGiftPremium;
            boolean z6 = this.l2;
            tL_messageActionStarGift2.can_upgrade = z6 || (z3 && starGift != null && starGift.can_upgrade);
            tL_messageActionStarGift2.upgrade_stars = (z3 || !z6) ? j2 : starGift.upgrade_stars;
            tL_messageActionStarGift2.convert_stars = z6 ? j2 : starGift.convert_stars;
        }
        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
        tL_messageService.id = 1;
        tL_messageService.dialog_id = j;
        tL_messageService.from_id = cq7.w1(i).C1(yuc.h(i).e());
        tL_messageService.peer_id = cq7.w1(i).C1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long Q1 = starGift != null ? cq7.w1(i).Q1(j) : j2;
        this.d2 = Q1;
        qh7 qh7Var = new qh7(i, tL_messageService, false, false);
        this.g2 = qh7Var;
        byte b = 1;
        yd2Var.c0(qh7Var, true);
        linearLayout.addView(yd2Var, eff.t(-1, -1, v28.D1, 0, Q1 > j2 ? 0 : 8, 0, 8));
        hmaVar.addView(linearLayout, eff.e(-1, -1, v28.D1));
        ima imaVar = new ima(this, context, (j5b) this.b, uo6.M0(starGift != null ? 2131749998 : 2131749997, null), cq7.w1(i).r4.T1.f(), this.K0, ho0Var, i);
        this.n2 = imaVar;
        f04 f04Var = imaVar.b;
        f04Var.getEditText().addTextChangedListener(new bk());
        f04Var.a0 = true;
        imaVar.setShowLimitWhenNear(50);
        this.J1 = f04Var;
        imaVar.setShowLimitOnFocus(true);
        imaVar.setDivider(false);
        hg3 hg3Var = new hg3(imaVar, (byte) 24);
        f04Var.getEditText().setImeOptions(i2);
        f04Var.getEditText().setOnEditorActionListener(new w02(hg3Var, b));
        int i6 = this.v0;
        imaVar.setPadding(i6, 0, i6, 0);
        jma jmaVar = new jma();
        jmaVar.C = false;
        jmaVar.m = false;
        jmaVar.n(350L);
        jmaVar.o(k93.h);
        jmaVar.D = (byte) 40;
        this.m1.setItemAnimator(jmaVar);
        this.o2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(d7c.u0(i7, this.K0));
        int i8 = this.v0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.v0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, eff.e(-1, -2, 87));
        View view = new View(context);
        f8c.h(d7c.E5, this.K0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(eff.z(-1.0f), eff.z(1.0f / cn.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cn.M(6.0f);
        int i11 = d7c.U6;
        Drawable Z = d7c.Z(M, d7c.u0(i11, this.K0));
        b8c M2 = f8c.M(i11);
        z6c z6cVar2 = this.K0;
        frameLayout.setBackground(Z);
        f8c.j(frameLayout, Z, M2, null, z6cVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.j2 = frameLayout2;
                frameLayout2.addView(frameLayout, eff.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                f8c.h(i7, this.K0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(cn.o());
                int i12 = d7c.A6;
                f8c.X(textView, i12, this.K0);
                if (starGift != null) {
                    textView.setText(uo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView m = k09.m(frameLayout, textView, eff.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m.setTextSize(1, 13.0f);
                m.setGravity(21);
                m.setTypeface(cn.o());
                f8c.X(m, i12, this.K0);
                if (starGift != null) {
                    m.setText(uo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(m, eff.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View kmaVar = new kma(context, starGift, i10);
                int M3 = cn.M(6.0f);
                int i13 = d7c.xi;
                Drawable Z2 = d7c.Z(M3, d7c.u0(i13, this.K0));
                b8c M4 = f8c.M(i13);
                z6c z6cVar3 = this.K0;
                kmaVar.setBackground(Z2);
                f8c.j(kmaVar, Z2, M4, null, z6cVar3);
                frameLayout.addView(kmaVar, eff.e(-1, -1, v28.D1));
                lma lmaVar = new lma(context, i10);
                lmaVar.setWillNotDraw(false);
                frameLayout.addView(lmaVar, eff.e(-1, -1, v28.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(cn.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(uo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                lmaVar.addView(textView2, eff.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(cn.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(uo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                lmaVar.addView(textView3, eff.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                d81 d81Var = new d81(this.K0, context, true);
                this.i2 = d81Var;
                d81Var.f();
                X0(false);
                linearLayout2.addView(d81Var, eff.t(-1, 48, v28.D1, 10, 10, 10, 10));
                d81Var.setOnClickListener(new q10(this, j, context, runnable, starGift, (byte) 3));
                au auVar = this.l1;
                this.I1 = true;
                auVar.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), cn.M(200.0f));
                un9 un9Var = this.m1;
                int i14 = this.v0;
                un9Var.setPadding(i14, 0, i14, cn.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new mma(this));
                this.m1.setOnItemClickListener(new in9() { // from class: fma
                    @Override // in9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        nma nmaVar = nma.this;
                        TL_stars.StarGift starGift3 = nmaVar.W1;
                        boolean z7 = nmaVar.R1;
                        yd2 yd2Var2 = nmaVar.e2;
                        TLRPC.MessageAction messageAction = nmaVar.f2;
                        qh7 qh7Var2 = nmaVar.g2;
                        jtc jtcVar = nmaVar.o2;
                        if (!nmaVar.I1) {
                            i15--;
                        }
                        yrc G = jtcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !nmaVar.k2;
                                nmaVar.k2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                qh7Var2.o6();
                                yd2Var2.c0(qh7Var2, true);
                                nmaVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -nmaVar.p2;
                                    nmaVar.p2 = i17;
                                    cn.E3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = nmaVar.l2;
                                nmaVar.l2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                qh7Var2.o6();
                                yd2Var2.c0(qh7Var2, true);
                                nmaVar.o2.O(true);
                                nmaVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = nmaVar.m2;
                                nmaVar.m2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                s75 s75Var2 = s75Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = s75Var2.a();
                                        long e3 = s75Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (s75Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = s75Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = s75Var2.a();
                                        long e4 = s75Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (s75Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = s75Var2.g();
                                    }
                                }
                                qh7Var2.o6();
                                yd2Var2.c0(qh7Var2, true);
                                nmaVar.o2.O(true);
                                nmaVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(F0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, eff.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.j2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(cn.o());
                int i122 = d7c.A6;
                f8c.X(textView4, i122, this.K0);
                if (starGift != null) {
                }
                TextView m2 = k09.m(frameLayout, textView4, eff.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m2.setTextSize(1, 13.0f);
                m2.setGravity(21);
                m2.setTypeface(cn.o());
                f8c.X(m2, i122, this.K0);
                if (starGift != null) {
                }
                frameLayout.addView(m2, eff.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View kmaVar2 = new kma(context, starGift, i10);
                int M32 = cn.M(6.0f);
                int i132 = d7c.xi;
                Drawable Z22 = d7c.Z(M32, d7c.u0(i132, this.K0));
                b8c M42 = f8c.M(i132);
                z6c z6cVar32 = this.K0;
                kmaVar2.setBackground(Z22);
                f8c.j(kmaVar2, Z22, M42, null, z6cVar32);
                frameLayout.addView(kmaVar2, eff.e(-1, -1, v28.D1));
                lma lmaVar2 = new lma(context, i10);
                lmaVar2.setWillNotDraw(false);
                frameLayout.addView(lmaVar2, eff.e(-1, -1, v28.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(cn.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                lmaVar2.addView(textView22, eff.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(cn.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                lmaVar2.addView(textView32, eff.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                d81 d81Var2 = new d81(this.K0, context, true);
                this.i2 = d81Var2;
                d81Var2.f();
                X0(false);
                linearLayout2.addView(d81Var2, eff.t(-1, 48, v28.D1, 10, 10, 10, 10));
                d81Var2.setOnClickListener(new q10(this, j, context, runnable, starGift, (byte) 3));
                au auVar2 = this.l1;
                this.I1 = true;
                auVar2.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), cn.M(200.0f));
                un9 un9Var2 = this.m1;
                int i142 = this.v0;
                un9Var2.setPadding(i142, 0, i142, cn.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new mma(this));
                this.m1.setOnItemClickListener(new in9() { // from class: fma
                    @Override // in9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        nma nmaVar = nma.this;
                        TL_stars.StarGift starGift3 = nmaVar.W1;
                        boolean z7 = nmaVar.R1;
                        yd2 yd2Var2 = nmaVar.e2;
                        TLRPC.MessageAction messageAction = nmaVar.f2;
                        qh7 qh7Var2 = nmaVar.g2;
                        jtc jtcVar = nmaVar.o2;
                        if (!nmaVar.I1) {
                            i15--;
                        }
                        yrc G = jtcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !nmaVar.k2;
                                nmaVar.k2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                qh7Var2.o6();
                                yd2Var2.c0(qh7Var2, true);
                                nmaVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -nmaVar.p2;
                                    nmaVar.p2 = i17;
                                    cn.E3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = nmaVar.l2;
                                nmaVar.l2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                qh7Var2.o6();
                                yd2Var2.c0(qh7Var2, true);
                                nmaVar.o2.O(true);
                                nmaVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = nmaVar.m2;
                                nmaVar.m2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                s75 s75Var2 = s75Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = s75Var2.a();
                                        long e3 = s75Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (s75Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = s75Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = s75Var2.a();
                                        long e4 = s75Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (s75Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = s75Var2.g();
                                    }
                                }
                                qh7Var2.o6();
                                yd2Var2.c0(qh7Var2, true);
                                nmaVar.o2.O(true);
                                nmaVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(F0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, eff.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.j2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(cn.o());
        int i1222 = d7c.A6;
        f8c.X(textView42, i1222, this.K0);
        if (starGift != null) {
        }
        TextView m22 = k09.m(frameLayout, textView42, eff.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m22.setTextSize(1, 13.0f);
        m22.setGravity(21);
        m22.setTypeface(cn.o());
        f8c.X(m22, i1222, this.K0);
        if (starGift != null) {
        }
        frameLayout.addView(m22, eff.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View kmaVar22 = new kma(context, starGift, i10);
        int M322 = cn.M(6.0f);
        int i1322 = d7c.xi;
        Drawable Z222 = d7c.Z(M322, d7c.u0(i1322, this.K0));
        b8c M422 = f8c.M(i1322);
        z6c z6cVar322 = this.K0;
        kmaVar22.setBackground(Z222);
        f8c.j(kmaVar22, Z222, M422, null, z6cVar322);
        frameLayout.addView(kmaVar22, eff.e(-1, -1, v28.D1));
        lma lmaVar22 = new lma(context, i10);
        lmaVar22.setWillNotDraw(false);
        frameLayout.addView(lmaVar22, eff.e(-1, -1, v28.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(cn.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        lmaVar22.addView(textView222, eff.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(cn.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        lmaVar22.addView(textView322, eff.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        d81 d81Var22 = new d81(this.K0, context, true);
        this.i2 = d81Var22;
        d81Var22.f();
        X0(false);
        linearLayout2.addView(d81Var22, eff.t(-1, 48, v28.D1, 10, 10, 10, 10));
        d81Var22.setOnClickListener(new q10(this, j, context, runnable, starGift, (byte) 3));
        au auVar22 = this.l1;
        this.I1 = true;
        auVar22.j1(true);
        this.o2.O(false);
        this.l1.g1(this.o2.H.size(), cn.M(200.0f));
        un9 un9Var22 = this.m1;
        int i1422 = this.v0;
        un9Var22.setPadding(i1422, 0, i1422, cn.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
        this.m1.i(new mma(this));
        this.m1.setOnItemClickListener(new in9() { // from class: fma
            @Override // in9
            public final void d(int i15, View view2) {
                TL_stars.StarGift starGift2;
                nma nmaVar = nma.this;
                TL_stars.StarGift starGift3 = nmaVar.W1;
                boolean z7 = nmaVar.R1;
                yd2 yd2Var2 = nmaVar.e2;
                TLRPC.MessageAction messageAction = nmaVar.f2;
                qh7 qh7Var2 = nmaVar.g2;
                jtc jtcVar = nmaVar.o2;
                if (!nmaVar.I1) {
                    i15--;
                }
                yrc G = jtcVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !nmaVar.k2;
                        nmaVar.k2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        qh7Var2.o6();
                        yd2Var2.c0(qh7Var2, true);
                        nmaVar.o2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -nmaVar.p2;
                            nmaVar.p2 = i17;
                            cn.E3(i17, view2, null);
                            return;
                        }
                        boolean z9 = nmaVar.l2;
                        nmaVar.l2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        qh7Var2.o6();
                        yd2Var2.c0(qh7Var2, true);
                        nmaVar.o2.O(true);
                        nmaVar.X0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = nmaVar.m2;
                        nmaVar.m2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        s75 s75Var2 = s75Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = s75Var2.a();
                                long e3 = s75Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (s75Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = s75Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = s75Var2.a();
                                long e4 = s75Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (s75Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = s75Var2.g();
                            }
                        }
                        qh7Var2.o6();
                        yd2Var2.c0(qh7Var2, true);
                        nmaVar.o2.O(true);
                        nmaVar.X0(true);
                    }
                }
            }
        });
        this.n1.setTitle(F0());
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.S1, 0, true, new cma(this, (byte) 0), this.K0);
        this.o2 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override // j11
    public final CharSequence F0() {
        return uo6.M0(this.R1 ? 2131749804 : 2131749810, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (cq7.w1(this.S1).Q1(this.T1) > 0) {
            return null;
        }
        TLRPC.MessageAction messageAction = this.f2;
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

    public b61 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return b61.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.S1;
        cq7 w1 = cq7.w1(i);
        long j = this.T1;
        TLRPC.UserFull c2 = w1.c2(j);
        TLObject f2 = cq7.w1(i).f2(j);
        int i2 = 0;
        if (c2 != null && (f2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) f2;
            user.premium = true;
            cq7.w1(i).o4(user, true, false);
            v28.f(i).k(v28.G0, Long.valueOf(user.id), c2);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            dx5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            wx1 wx1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof wx1) {
                    wx1Var = (wx1) eVar2;
                    if (wx1Var.a() != j) {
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
            if (wx1Var == null || wx1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new wx1(jz6.j(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        g55 g55Var = this.X1;
        int i = this.S1;
        d81 d81Var = this.i2;
        if (g55Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            g55 g55Var2 = this.X1;
            if (g) {
                int i2 = g55Var2.d.auction_start_date - currentTime;
                d81Var.i(uo6.M0(2131750220, null), z, true);
                d81Var.g(uo6.a0(null, null, 2131750215, uo6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = g55Var2.f;
            if (tL_starGiftAuctionState == null) {
                d81Var.i(uo6.M0(2131750225, null), z, true);
                d81Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                d81Var.i(uo6.M0(2131750225, null), z, true);
                d81Var.g(uo6.a0(null, null, 2131750201, uo6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.W1;
        nr2[] nr2VarArr = this.q2;
        if (starGift != null) {
            long j = zfb.v(i, false).m().amount;
            long j2 = starGift.stars + (this.l2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.n2.getText()) ? 0L : this.d2);
            d81Var.i(eib.h1(false, uo6.H(',', this.R1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), nr2VarArr), z, true);
            if (!zfb.v(i, false).e || j2 <= j) {
                d81Var.g(null, z);
                return;
            } else {
                d81Var.g(uo6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        s75 s75Var = this.Y1;
        if (s75Var != null) {
            if (this.m2) {
                d81Var.i(eib.c1(uo6.a0(null, null, 2131749860, uo6.E(s75Var.g(), ',')), 1.0f, nr2VarArr), z, true);
                nr2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                d81Var.i(new SpannableStringBuilder(uo6.a0(null, null, 2131749861, s75Var.c())), z, true);
            }
            d81Var.g(charSequence, z);
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.E3) {
            X0(true);
            jtc jtcVar = this.o2;
            if (jtcVar == null || this.Y1 == null) {
                return;
            }
            jtcVar.O(true);
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        ima imaVar = this.n2;
        int emojiPadding = imaVar.b.getEmojiPadding();
        f04 f04Var = imaVar.b;
        if (emojiPadding > 0) {
            f04Var.m(true);
            return;
        }
        if (f04Var.w) {
            f04Var.l();
            return;
        }
        f04Var.u();
        if (this.X1 != null) {
            k55.c(this.S1).n(this.X1.b, this);
        }
        this.r2 = true;
        super.dismiss();
    }

    @Override // h01
    public final void i0() {
        this.m1.e0();
    }

    @Override // h01
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.h2;
            if (linearLayout != null) {
                int u0 = d7c.u0(d7c.b5, this.K0);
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
            fb5 fb5Var = this.s2;
            if (fb5Var != null) {
                fb5Var.a(d7c.u0(d7c.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.S1).b(this, v28.E3);
    }

    @Override // h01, android.app.Dialog
    public final void onBackPressed() {
        ima imaVar = this.n2;
        int emojiPadding = imaVar.b.getEmojiPadding();
        f04 f04Var = imaVar.b;
        if (emojiPadding > 0) {
            f04Var.m(true);
        } else if (f04Var.w) {
            f04Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.S1).n(this, v28.E3);
    }

    @Override // j55
    public final void q(g55 g55Var) {
        this.X1 = g55Var;
    }

    @Override // h01, android.app.Dialog
    public final void show() {
        ima imaVar = this.n2;
        if (imaVar != null) {
            imaVar.b.v();
        }
        super.show();
    }
}
