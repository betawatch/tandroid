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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class fna extends e11 implements a38, g55 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final TL_stars.StarGift W1;
    public d55 X1;
    public final p75 Y1;
    public final String Z1;
    public final Runnable a2;
    public final zma b2;
    public final LinearLayout c2;
    public final long d2;
    public final rd2 e2;
    public final TLRPC.MessageAction f2;
    public final vh7 g2;
    public final LinearLayout h2;
    public final z71 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final ana n2;
    public wde o2;
    public int p2;
    public final hr2[] q2;
    public boolean r2;
    public final bb5 s2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fna(Context context, int i, final TL_stars.StarGift starGift, final p75 p75Var, long j, Runnable runnable, final boolean z, final boolean z2) {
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
        this.q2 = new hr2[1];
        this.r2 = false;
        boolean z4 = j == mfe.h(i).e();
        this.R1 = z4;
        this.O0 = (byte) 4;
        D();
        this.B1 = an.M(4.0f);
        this.C1 = an.M(-10.0f);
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
            this.X1 = h55.c(i).l(starGift.id, this);
        }
        this.Y1 = p75Var;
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
            this.Z1 = zfe.l(kq7.w1(i).b2(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
            this.Z1 = O0 == null ? "" : O0.title;
        }
        rd2 rd2Var = new rd2(this.K0, context, false);
        this.e2 = rd2Var;
        rd2Var.setDelegate(new yma());
        zma zmaVar = new zma(this, context);
        this.b2 = zmaVar;
        Drawable d = n39.d(null, i, j, ord.I.o());
        zmaVar.O(d);
        bb5 bb5Var = new bb5();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof zu7) {
                zu7 zu7Var = (zu7) d;
                if (zu7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = zu7Var.a;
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
            u0 = ord.u0(ord.b5, this.K0);
        }
        bb5Var.a(u0);
        this.s2 = num2 == null ? bb5Var : null;
        eo0 eo0Var = new eo0(bb5Var, bb5Var, bb5Var);
        krd krdVar = this.K0;
        int i5 = ord.b5;
        eo0Var.q(new xn0(i5, krdVar));
        eo0Var.s(an.M(20.0f));
        eo0Var.r(an.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c2 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (p75Var != null) {
                if (p75Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = p75Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = p75Var.a();
                    long e = p75Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (p75Var.h != null) {
                        i3 = i5;
                        tL_messageActionGiftCode.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_messageActionGiftCode.currency) - 6) * e);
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
                    if (p75Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = p75Var.d();
                        tL_messageActionGiftPremium2.currency = p75Var.a();
                        long e2 = p75Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (p75Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.f2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            ar4.i("SendGiftSheet with no star gift and no premium tier");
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
        tL_messageService.from_id = kq7.w1(i).C1(mfe.h(i).e());
        tL_messageService.peer_id = kq7.w1(i).C1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long Q1 = starGift != null ? kq7.w1(i).Q1(j) : j2;
        this.d2 = Q1;
        vh7 vh7Var = new vh7(i, tL_messageService, false, false);
        this.g2 = vh7Var;
        byte b = 1;
        rd2Var.c0(vh7Var, true);
        linearLayout.addView(rd2Var, tzg.t(-1, -1, e38.D1, 0, Q1 > j2 ? 0 : 8, 0, 8));
        zmaVar.addView(linearLayout, tzg.e(-1, -1, e38.D1));
        ana anaVar = new ana(this, context, (b6b) this.b, qo6.M0(starGift != null ? 2131749998 : 2131749997, null), kq7.w1(i).r4.V1.f(), this.K0, eo0Var, i);
        this.n2 = anaVar;
        b04 b04Var = anaVar.b;
        b04Var.getEditText().addTextChangedListener(new ak());
        b04Var.a0 = true;
        anaVar.setShowLimitWhenNear(50);
        this.J1 = b04Var;
        anaVar.setShowLimitOnFocus(true);
        anaVar.setDivider(false);
        bg3 bg3Var = new bg3(anaVar, (byte) 22);
        b04Var.getEditText().setImeOptions(i2);
        b04Var.getEditText().setOnEditorActionListener(new r02(bg3Var, b));
        int i6 = this.v0;
        anaVar.setPadding(i6, 0, i6, 0);
        bna bnaVar = new bna();
        bnaVar.C = false;
        bnaVar.m = false;
        bnaVar.n(350L);
        bnaVar.o(d93.h);
        bnaVar.D = (byte) 40;
        this.m1.setItemAnimator(bnaVar);
        this.o2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(ord.u0(i7, this.K0));
        int i8 = this.v0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.v0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, tzg.e(-1, -2, 87));
        View view = new View(context);
        qsd.h(ord.E5, this.K0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(tzg.z(-1.0f), tzg.z(1.0f / an.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = an.M(6.0f);
        int i11 = ord.U6;
        Drawable Z = ord.Z(M, ord.u0(i11, this.K0));
        msd M2 = qsd.M(i11);
        krd krdVar2 = this.K0;
        frameLayout.setBackground(Z);
        qsd.j(frameLayout, Z, M2, null, krdVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.j2 = frameLayout2;
                frameLayout2.addView(frameLayout, tzg.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                qsd.h(i7, this.K0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(an.o());
                int i12 = ord.A6;
                qsd.X(textView, i12, this.K0);
                if (starGift != null) {
                    textView.setText(qo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView m = g19.m(frameLayout, textView, tzg.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m.setTextSize(1, 13.0f);
                m.setGravity(21);
                m.setTypeface(an.o());
                qsd.X(m, i12, this.K0);
                if (starGift != null) {
                    m.setText(qo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(m, tzg.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View cnaVar = new cna(context, starGift, i10);
                int M3 = an.M(6.0f);
                int i13 = ord.xi;
                Drawable Z2 = ord.Z(M3, ord.u0(i13, this.K0));
                msd M4 = qsd.M(i13);
                krd krdVar3 = this.K0;
                cnaVar.setBackground(Z2);
                qsd.j(cnaVar, Z2, M4, null, krdVar3);
                frameLayout.addView(cnaVar, tzg.e(-1, -1, e38.D1));
                dna dnaVar = new dna(context, i10);
                dnaVar.setWillNotDraw(false);
                frameLayout.addView(dnaVar, tzg.e(-1, -1, e38.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(an.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(qo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                dnaVar.addView(textView2, tzg.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(an.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(qo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                dnaVar.addView(textView3, tzg.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                z71 z71Var = new z71(this.K0, context, true);
                this.i2 = z71Var;
                z71Var.f();
                X0(false);
                linearLayout2.addView(z71Var, tzg.t(-1, 48, e38.D1, 10, 10, 10, 10));
                z71Var.setOnClickListener(new o10(this, j, context, runnable, starGift, (byte) 3));
                yt ytVar = this.l1;
                this.I1 = true;
                ytVar.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), an.M(200.0f));
                oo9 oo9Var = this.m1;
                int i14 = this.v0;
                oo9Var.setPadding(i14, 0, i14, an.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new ena(this));
                this.m1.setOnItemClickListener(new co9() { // from class: xma
                    @Override // co9
                    public final void e(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        fna fnaVar = fna.this;
                        TL_stars.StarGift starGift3 = fnaVar.W1;
                        boolean z7 = fnaVar.R1;
                        rd2 rd2Var2 = fnaVar.e2;
                        TLRPC.MessageAction messageAction = fnaVar.f2;
                        vh7 vh7Var2 = fnaVar.g2;
                        wde wdeVar = fnaVar.o2;
                        if (!fnaVar.I1) {
                            i15--;
                        }
                        lce G = wdeVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !fnaVar.k2;
                                fnaVar.k2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                vh7Var2.o6();
                                rd2Var2.c0(vh7Var2, true);
                                fnaVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -fnaVar.p2;
                                    fnaVar.p2 = i17;
                                    an.F3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = fnaVar.l2;
                                fnaVar.l2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                vh7Var2.o6();
                                rd2Var2.c0(vh7Var2, true);
                                fnaVar.o2.O(true);
                                fnaVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = fnaVar.m2;
                                fnaVar.m2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                p75 p75Var2 = p75Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = p75Var2.a();
                                        long e3 = p75Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (p75Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = p75Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = p75Var2.a();
                                        long e4 = p75Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (p75Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = p75Var2.g();
                                    }
                                }
                                vh7Var2.o6();
                                rd2Var2.c0(vh7Var2, true);
                                fnaVar.o2.O(true);
                                fnaVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(F0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, tzg.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.j2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(an.o());
                int i122 = ord.A6;
                qsd.X(textView4, i122, this.K0);
                if (starGift != null) {
                }
                TextView m2 = g19.m(frameLayout, textView4, tzg.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m2.setTextSize(1, 13.0f);
                m2.setGravity(21);
                m2.setTypeface(an.o());
                qsd.X(m2, i122, this.K0);
                if (starGift != null) {
                }
                frameLayout.addView(m2, tzg.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View cnaVar2 = new cna(context, starGift, i10);
                int M32 = an.M(6.0f);
                int i132 = ord.xi;
                Drawable Z22 = ord.Z(M32, ord.u0(i132, this.K0));
                msd M42 = qsd.M(i132);
                krd krdVar32 = this.K0;
                cnaVar2.setBackground(Z22);
                qsd.j(cnaVar2, Z22, M42, null, krdVar32);
                frameLayout.addView(cnaVar2, tzg.e(-1, -1, e38.D1));
                dna dnaVar2 = new dna(context, i10);
                dnaVar2.setWillNotDraw(false);
                frameLayout.addView(dnaVar2, tzg.e(-1, -1, e38.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(an.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                dnaVar2.addView(textView22, tzg.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(an.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                dnaVar2.addView(textView32, tzg.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                z71 z71Var2 = new z71(this.K0, context, true);
                this.i2 = z71Var2;
                z71Var2.f();
                X0(false);
                linearLayout2.addView(z71Var2, tzg.t(-1, 48, e38.D1, 10, 10, 10, 10));
                z71Var2.setOnClickListener(new o10(this, j, context, runnable, starGift, (byte) 3));
                yt ytVar2 = this.l1;
                this.I1 = true;
                ytVar2.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), an.M(200.0f));
                oo9 oo9Var2 = this.m1;
                int i142 = this.v0;
                oo9Var2.setPadding(i142, 0, i142, an.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new ena(this));
                this.m1.setOnItemClickListener(new co9() { // from class: xma
                    @Override // co9
                    public final void e(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        fna fnaVar = fna.this;
                        TL_stars.StarGift starGift3 = fnaVar.W1;
                        boolean z7 = fnaVar.R1;
                        rd2 rd2Var2 = fnaVar.e2;
                        TLRPC.MessageAction messageAction = fnaVar.f2;
                        vh7 vh7Var2 = fnaVar.g2;
                        wde wdeVar = fnaVar.o2;
                        if (!fnaVar.I1) {
                            i15--;
                        }
                        lce G = wdeVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !fnaVar.k2;
                                fnaVar.k2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                vh7Var2.o6();
                                rd2Var2.c0(vh7Var2, true);
                                fnaVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -fnaVar.p2;
                                    fnaVar.p2 = i17;
                                    an.F3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = fnaVar.l2;
                                fnaVar.l2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                vh7Var2.o6();
                                rd2Var2.c0(vh7Var2, true);
                                fnaVar.o2.O(true);
                                fnaVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = fnaVar.m2;
                                fnaVar.m2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                p75 p75Var2 = p75Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = p75Var2.a();
                                        long e3 = p75Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (p75Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = p75Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = p75Var2.a();
                                        long e4 = p75Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (p75Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = p75Var2.g();
                                    }
                                }
                                vh7Var2.o6();
                                rd2Var2.c0(vh7Var2, true);
                                fnaVar.o2.O(true);
                                fnaVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(F0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, tzg.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.j2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(an.o());
        int i1222 = ord.A6;
        qsd.X(textView42, i1222, this.K0);
        if (starGift != null) {
        }
        TextView m22 = g19.m(frameLayout, textView42, tzg.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m22.setTextSize(1, 13.0f);
        m22.setGravity(21);
        m22.setTypeface(an.o());
        qsd.X(m22, i1222, this.K0);
        if (starGift != null) {
        }
        frameLayout.addView(m22, tzg.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View cnaVar22 = new cna(context, starGift, i10);
        int M322 = an.M(6.0f);
        int i1322 = ord.xi;
        Drawable Z222 = ord.Z(M322, ord.u0(i1322, this.K0));
        msd M422 = qsd.M(i1322);
        krd krdVar322 = this.K0;
        cnaVar22.setBackground(Z222);
        qsd.j(cnaVar22, Z222, M422, null, krdVar322);
        frameLayout.addView(cnaVar22, tzg.e(-1, -1, e38.D1));
        dna dnaVar22 = new dna(context, i10);
        dnaVar22.setWillNotDraw(false);
        frameLayout.addView(dnaVar22, tzg.e(-1, -1, e38.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(an.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        dnaVar22.addView(textView222, tzg.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(an.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        dnaVar22.addView(textView322, tzg.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        z71 z71Var22 = new z71(this.K0, context, true);
        this.i2 = z71Var22;
        z71Var22.f();
        X0(false);
        linearLayout2.addView(z71Var22, tzg.t(-1, 48, e38.D1, 10, 10, 10, 10));
        z71Var22.setOnClickListener(new o10(this, j, context, runnable, starGift, (byte) 3));
        yt ytVar22 = this.l1;
        this.I1 = true;
        ytVar22.j1(true);
        this.o2.O(false);
        this.l1.g1(this.o2.H.size(), an.M(200.0f));
        oo9 oo9Var22 = this.m1;
        int i1422 = this.v0;
        oo9Var22.setPadding(i1422, 0, i1422, an.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
        this.m1.i(new ena(this));
        this.m1.setOnItemClickListener(new co9() { // from class: xma
            @Override // co9
            public final void e(int i15, View view2) {
                TL_stars.StarGift starGift2;
                fna fnaVar = fna.this;
                TL_stars.StarGift starGift3 = fnaVar.W1;
                boolean z7 = fnaVar.R1;
                rd2 rd2Var2 = fnaVar.e2;
                TLRPC.MessageAction messageAction = fnaVar.f2;
                vh7 vh7Var2 = fnaVar.g2;
                wde wdeVar = fnaVar.o2;
                if (!fnaVar.I1) {
                    i15--;
                }
                lce G = wdeVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !fnaVar.k2;
                        fnaVar.k2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        vh7Var2.o6();
                        rd2Var2.c0(vh7Var2, true);
                        fnaVar.o2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -fnaVar.p2;
                            fnaVar.p2 = i17;
                            an.F3(i17, view2, null);
                            return;
                        }
                        boolean z9 = fnaVar.l2;
                        fnaVar.l2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        vh7Var2.o6();
                        rd2Var2.c0(vh7Var2, true);
                        fnaVar.o2.O(true);
                        fnaVar.X0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = fnaVar.m2;
                        fnaVar.m2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        p75 p75Var2 = p75Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = p75Var2.a();
                                long e3 = p75Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (p75Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = p75Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = p75Var2.a();
                                long e4 = p75Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (p75Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = p75Var2.g();
                            }
                        }
                        vh7Var2.o6();
                        rd2Var2.c0(vh7Var2, true);
                        fnaVar.o2.O(true);
                        fnaVar.X0(true);
                    }
                }
            }
        });
        this.n1.setTitle(F0());
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.S1, 0, true, new uma(this, (byte) 0), this.K0);
        this.o2 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return qo6.M0(this.R1 ? 2131749804 : 2131749810, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (kq7.w1(this.S1).Q1(this.T1) > 0) {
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

    public x51 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return x51.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.S1;
        kq7 w1 = kq7.w1(i);
        long j = this.T1;
        TLRPC.UserFull c2 = w1.c2(j);
        TLObject f2 = kq7.w1(i).f2(j);
        int i2 = 0;
        if (c2 != null && (f2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) f2;
            user.premium = true;
            kq7.w1(i).p4(user, true, false);
            e38.f(i).k(e38.G0, Long.valueOf(user.id), c2);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            yw5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            rx1 rx1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof rx1) {
                    rx1Var = (rx1) eVar2;
                    if (rx1Var.a() != j) {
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
            if (rx1Var == null || rx1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new rx1(qz6.j(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        d55 d55Var = this.X1;
        int i = this.S1;
        z71 z71Var = this.i2;
        if (d55Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            d55 d55Var2 = this.X1;
            if (g) {
                int i2 = d55Var2.d.auction_start_date - currentTime;
                z71Var.i(qo6.M0(2131750220, null), z, true);
                z71Var.g(qo6.a0(null, null, 2131750215, qo6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = d55Var2.f;
            if (tL_starGiftAuctionState == null) {
                z71Var.i(qo6.M0(2131750225, null), z, true);
                z71Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                z71Var.i(qo6.M0(2131750225, null), z, true);
                z71Var.g(qo6.a0(null, null, 2131750201, qo6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.W1;
        hr2[] hr2VarArr = this.q2;
        if (starGift != null) {
            long j = sgb.v(i, false).m().amount;
            long j2 = starGift.stars + (this.l2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.n2.getText()) ? 0L : this.d2);
            z71Var.i(wib.h1(false, qo6.H(',', this.R1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), hr2VarArr), z, true);
            if (!sgb.v(i, false).e || j2 <= j) {
                z71Var.g(null, z);
                return;
            } else {
                z71Var.g(qo6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        p75 p75Var = this.Y1;
        if (p75Var != null) {
            if (this.m2) {
                z71Var.i(wib.c1(qo6.a0(null, null, 2131749860, qo6.E(p75Var.g(), ',')), 1.0f, hr2VarArr), z, true);
                hr2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                z71Var.i(new SpannableStringBuilder(qo6.a0(null, null, 2131749861, p75Var.c())), z, true);
            }
            z71Var.g(charSequence, z);
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.E3) {
            X0(true);
            wde wdeVar = this.o2;
            if (wdeVar == null || this.Y1 == null) {
                return;
            }
            wdeVar.O(true);
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        ana anaVar = this.n2;
        int emojiPadding = anaVar.b.getEmojiPadding();
        b04 b04Var = anaVar.b;
        if (emojiPadding > 0) {
            b04Var.m(true);
            return;
        }
        if (b04Var.w) {
            b04Var.l();
            return;
        }
        b04Var.u();
        if (this.X1 != null) {
            h55.c(this.S1).n(this.X1.b, this);
        }
        this.r2 = true;
        super.dismiss();
    }

    @Override // d01
    public final void j0() {
        this.m1.e0();
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            LinearLayout linearLayout = this.h2;
            if (linearLayout != null) {
                int u0 = ord.u0(ord.b5, this.K0);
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
            bb5 bb5Var = this.s2;
            if (bb5Var != null) {
                bb5Var.a(ord.u0(ord.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.S1).b(this, e38.E3);
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        ana anaVar = this.n2;
        int emojiPadding = anaVar.b.getEmojiPadding();
        b04 b04Var = anaVar.b;
        if (emojiPadding > 0) {
            b04Var.m(true);
        } else if (b04Var.w) {
            b04Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.S1).n(this, e38.E3);
    }

    @Override // g55
    public final void q(d55 d55Var) {
        this.X1 = d55Var;
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        ana anaVar = this.n2;
        if (anaVar != null) {
            anaVar.b.v();
        }
        super.show();
    }
}
