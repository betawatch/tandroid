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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class eca extends rz0 implements ut7, lz4 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public iz4 U1;
    public final n05 V1;
    public final String W1;
    public final Runnable X1;
    public final yba Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final km1 b2;
    public final TLRPC.MessageAction c2;
    public final k97 d2;
    public final LinearLayout e2;
    public final g61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final zba k2;
    public hhc l2;
    public int m2;
    public final ro2[] n2;
    public boolean o2;
    public final n35 p2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public eca(Context context, int i, final TL_stars.StarGift starGift, final n05 n05Var, long j, Runnable runnable, final boolean z, final boolean z2) {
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
        this.n2 = new ro2[1];
        this.o2 = false;
        boolean z4 = j == uic.h(i).e();
        this.O1 = z4;
        this.L0 = (byte) 4;
        F();
        this.y1 = ul.M(4.0f);
        this.z1 = ul.M(-10.0f);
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
            this.U1 = mz4.c(i).l(starGift.id, this);
        }
        this.V1 = n05Var;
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
            this.W1 = ijc.l(qh7.s1(i).X1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
            this.W1 = M0 == null ? "" : M0.title;
        }
        km1 km1Var = new km1(this.H0, context, false);
        this.b2 = km1Var;
        km1Var.setDelegate(new xba());
        yba ybaVar = new yba(this, context);
        this.Y1 = ybaVar;
        Drawable d = jt8.d(null, i, j, svb.I.o());
        ybaVar.P(d);
        n35 n35Var = new n35();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof em7) {
                em7 em7Var = (em7) d;
                if (em7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = em7Var.a;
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
            w0 = svb.w0(svb.h5, this.H0);
        }
        n35Var.a(w0);
        this.p2 = num2 == null ? n35Var : null;
        lm0 lm0Var = new lm0(n35Var, n35Var, n35Var);
        nvb nvbVar = this.H0;
        int i5 = svb.h5;
        lm0Var.q(new em0(i5, nvbVar));
        lm0Var.s(ul.M(20.0f));
        lm0Var.r(ul.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z1 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (n05Var != null) {
                if (n05Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = n05Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = n05Var.a();
                    long e = n05Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (n05Var.h != null) {
                        i3 = i5;
                        tL_messageActionGiftCode.amount = (long) (Math.pow(10.0d, gj0.h().g(tL_messageActionGiftCode.currency) - 6) * e);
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
                    if (n05Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = n05Var.d();
                        tL_messageActionGiftPremium2.currency = n05Var.a();
                        long e2 = n05Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (n05Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, gj0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.c2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            ql4.i("SendGiftSheet with no star gift and no premium tier");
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
        tL_messageService.from_id = qh7.s1(i).y1(uic.h(i).e());
        tL_messageService.peer_id = qh7.s1(i).y1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long M1 = starGift != null ? qh7.s1(i).M1(j) : j2;
        this.a2 = M1;
        k97 k97Var = new k97(i, tL_messageService, false, false);
        this.d2 = k97Var;
        byte b = 1;
        km1Var.i0(k97Var, true);
        linearLayout.addView(km1Var, n0f.t(-1, -1, yt7.D1, 0, M1 > j2 ? 0 : 8, 0, 8));
        ybaVar.addView(linearLayout, n0f.e(-1, -1, yt7.D1));
        zba zbaVar = new zba(this, context, (kua) this.b, fg6.M0(starGift != null ? 2131750072 : 2131750071, null), qh7.s1(i).n4.P1.f(), this.H0, lm0Var, i);
        this.k2 = zbaVar;
        tv3 tv3Var = zbaVar.b;
        tv3Var.getEditText().addTextChangedListener(new ui());
        tv3Var.U = true;
        zbaVar.setShowLimitWhenNear(50);
        this.G1 = tv3Var;
        zbaVar.setShowLimitOnFocus(true);
        zbaVar.setDivider(false);
        hf3 hf3Var = new hf3(zbaVar, (byte) 20);
        tv3Var.getEditText().setImeOptions(i2);
        tv3Var.getEditText().setOnEditorActionListener(new cz1(hf3Var, b));
        int i6 = this.s0;
        zbaVar.setPadding(i6, 0, i6, 0);
        aca acaVar = new aca();
        acaVar.C = false;
        acaVar.m = false;
        acaVar.n(350L);
        acaVar.o(n63.h);
        acaVar.D = (byte) 40;
        this.j1.setItemAnimator(acaVar);
        this.l2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(svb.w0(i7, this.H0));
        int i8 = this.s0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.s0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, n0f.e(-1, -2, 87));
        View view = new View(context);
        qwb.h(svb.K5, this.H0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(n0f.z(-1.0f), n0f.z(1.0f / ul.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = ul.M(6.0f);
        int i11 = svb.a7;
        Drawable b0 = svb.b0(M, svb.w0(i11, this.H0));
        mwb M2 = qwb.M(i11);
        nvb nvbVar2 = this.H0;
        frameLayout.setBackground(b0);
        qwb.j(frameLayout, b0, M2, null, nvbVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.g2 = frameLayout2;
                frameLayout2.addView(frameLayout, n0f.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                qwb.h(i7, this.H0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(ul.o());
                int i12 = svb.G6;
                qwb.X(textView, i12, this.H0);
                if (starGift != null) {
                    textView.setText(fg6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView l = er8.l(frameLayout, textView, n0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l.setTextSize(1, 13.0f);
                l.setGravity(21);
                l.setTypeface(ul.o());
                qwb.X(l, i12, this.H0);
                if (starGift != null) {
                    l.setText(fg6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(l, n0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View bcaVar = new bca(context, starGift, i10);
                int M3 = ul.M(6.0f);
                int i13 = svb.Di;
                Drawable b02 = svb.b0(M3, svb.w0(i13, this.H0));
                mwb M4 = qwb.M(i13);
                nvb nvbVar3 = this.H0;
                bcaVar.setBackground(b02);
                qwb.j(bcaVar, b02, M4, null, nvbVar3);
                frameLayout.addView(bcaVar, n0f.e(-1, -1, yt7.D1));
                cca ccaVar = new cca(context, i10);
                ccaVar.setWillNotDraw(false);
                frameLayout.addView(ccaVar, n0f.e(-1, -1, yt7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(ul.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(fg6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                ccaVar.addView(textView2, n0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(ul.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(fg6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                ccaVar.addView(textView3, n0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                g61 g61Var = new g61(this.H0, context, true);
                this.f2 = g61Var;
                g61Var.f();
                W0(false);
                linearLayout2.addView(g61Var, n0f.t(-1, 48, yt7.D1, 10, 10, 10, 10));
                g61Var.setOnClickListener(new e00(this, j, context, runnable, starGift, (byte) 3));
                rs rsVar = this.i1;
                this.F1 = true;
                rsVar.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), ul.M(200.0f));
                ce9 ce9Var = this.j1;
                int i14 = this.s0;
                ce9Var.setPadding(i14, 0, i14, ul.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new dca(this));
                this.j1.setOnItemClickListener(new qd9() { // from class: wba
                    @Override // qd9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        eca ecaVar = eca.this;
                        TL_stars.StarGift starGift3 = ecaVar.T1;
                        boolean z7 = ecaVar.O1;
                        km1 km1Var2 = ecaVar.b2;
                        TLRPC.MessageAction messageAction = ecaVar.c2;
                        k97 k97Var2 = ecaVar.d2;
                        hhc hhcVar = ecaVar.l2;
                        if (!ecaVar.F1) {
                            i15--;
                        }
                        yfc G = hhcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !ecaVar.h2;
                                ecaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                k97Var2.b6();
                                km1Var2.i0(k97Var2, true);
                                ecaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -ecaVar.m2;
                                    ecaVar.m2 = i17;
                                    ul.C3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = ecaVar.i2;
                                ecaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                k97Var2.b6();
                                km1Var2.i0(k97Var2, true);
                                ecaVar.l2.O(true);
                                ecaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = ecaVar.j2;
                                ecaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                n05 n05Var2 = n05Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = n05Var2.a();
                                        long e3 = n05Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (n05Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, gj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = n05Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = n05Var2.a();
                                        long e4 = n05Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (n05Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, gj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = n05Var2.g();
                                    }
                                }
                                k97Var2.b6();
                                km1Var2.i0(k97Var2, true);
                                ecaVar.l2.O(true);
                                ecaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, n0f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.g2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(ul.o());
                int i122 = svb.G6;
                qwb.X(textView4, i122, this.H0);
                if (starGift != null) {
                }
                TextView l2 = er8.l(frameLayout, textView4, n0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l2.setTextSize(1, 13.0f);
                l2.setGravity(21);
                l2.setTypeface(ul.o());
                qwb.X(l2, i122, this.H0);
                if (starGift != null) {
                }
                frameLayout.addView(l2, n0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View bcaVar2 = new bca(context, starGift, i10);
                int M32 = ul.M(6.0f);
                int i132 = svb.Di;
                Drawable b022 = svb.b0(M32, svb.w0(i132, this.H0));
                mwb M42 = qwb.M(i132);
                nvb nvbVar32 = this.H0;
                bcaVar2.setBackground(b022);
                qwb.j(bcaVar2, b022, M42, null, nvbVar32);
                frameLayout.addView(bcaVar2, n0f.e(-1, -1, yt7.D1));
                cca ccaVar2 = new cca(context, i10);
                ccaVar2.setWillNotDraw(false);
                frameLayout.addView(ccaVar2, n0f.e(-1, -1, yt7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(ul.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                ccaVar2.addView(textView22, n0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(ul.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                ccaVar2.addView(textView32, n0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                g61 g61Var2 = new g61(this.H0, context, true);
                this.f2 = g61Var2;
                g61Var2.f();
                W0(false);
                linearLayout2.addView(g61Var2, n0f.t(-1, 48, yt7.D1, 10, 10, 10, 10));
                g61Var2.setOnClickListener(new e00(this, j, context, runnable, starGift, (byte) 3));
                rs rsVar2 = this.i1;
                this.F1 = true;
                rsVar2.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), ul.M(200.0f));
                ce9 ce9Var2 = this.j1;
                int i142 = this.s0;
                ce9Var2.setPadding(i142, 0, i142, ul.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new dca(this));
                this.j1.setOnItemClickListener(new qd9() { // from class: wba
                    @Override // qd9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        eca ecaVar = eca.this;
                        TL_stars.StarGift starGift3 = ecaVar.T1;
                        boolean z7 = ecaVar.O1;
                        km1 km1Var2 = ecaVar.b2;
                        TLRPC.MessageAction messageAction = ecaVar.c2;
                        k97 k97Var2 = ecaVar.d2;
                        hhc hhcVar = ecaVar.l2;
                        if (!ecaVar.F1) {
                            i15--;
                        }
                        yfc G = hhcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !ecaVar.h2;
                                ecaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                k97Var2.b6();
                                km1Var2.i0(k97Var2, true);
                                ecaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -ecaVar.m2;
                                    ecaVar.m2 = i17;
                                    ul.C3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = ecaVar.i2;
                                ecaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                k97Var2.b6();
                                km1Var2.i0(k97Var2, true);
                                ecaVar.l2.O(true);
                                ecaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = ecaVar.j2;
                                ecaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                n05 n05Var2 = n05Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = n05Var2.a();
                                        long e3 = n05Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (n05Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, gj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = n05Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = n05Var2.a();
                                        long e4 = n05Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (n05Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, gj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = n05Var2.g();
                                    }
                                }
                                k97Var2.b6();
                                km1Var2.i0(k97Var2, true);
                                ecaVar.l2.O(true);
                                ecaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, n0f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.g2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(ul.o());
        int i1222 = svb.G6;
        qwb.X(textView42, i1222, this.H0);
        if (starGift != null) {
        }
        TextView l22 = er8.l(frameLayout, textView42, n0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l22.setTextSize(1, 13.0f);
        l22.setGravity(21);
        l22.setTypeface(ul.o());
        qwb.X(l22, i1222, this.H0);
        if (starGift != null) {
        }
        frameLayout.addView(l22, n0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View bcaVar22 = new bca(context, starGift, i10);
        int M322 = ul.M(6.0f);
        int i1322 = svb.Di;
        Drawable b0222 = svb.b0(M322, svb.w0(i1322, this.H0));
        mwb M422 = qwb.M(i1322);
        nvb nvbVar322 = this.H0;
        bcaVar22.setBackground(b0222);
        qwb.j(bcaVar22, b0222, M422, null, nvbVar322);
        frameLayout.addView(bcaVar22, n0f.e(-1, -1, yt7.D1));
        cca ccaVar22 = new cca(context, i10);
        ccaVar22.setWillNotDraw(false);
        frameLayout.addView(ccaVar22, n0f.e(-1, -1, yt7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(ul.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        ccaVar22.addView(textView222, n0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(ul.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        ccaVar22.addView(textView322, n0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        g61 g61Var22 = new g61(this.H0, context, true);
        this.f2 = g61Var22;
        g61Var22.f();
        W0(false);
        linearLayout2.addView(g61Var22, n0f.t(-1, 48, yt7.D1, 10, 10, 10, 10));
        g61Var22.setOnClickListener(new e00(this, j, context, runnable, starGift, (byte) 3));
        rs rsVar22 = this.i1;
        this.F1 = true;
        rsVar22.j1(true);
        this.l2.O(false);
        this.i1.g1(this.l2.E.size(), ul.M(200.0f));
        ce9 ce9Var22 = this.j1;
        int i1422 = this.s0;
        ce9Var22.setPadding(i1422, 0, i1422, ul.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
        this.j1.i(new dca(this));
        this.j1.setOnItemClickListener(new qd9() { // from class: wba
            @Override // qd9
            public final void d(int i15, View view2) {
                TL_stars.StarGift starGift2;
                eca ecaVar = eca.this;
                TL_stars.StarGift starGift3 = ecaVar.T1;
                boolean z7 = ecaVar.O1;
                km1 km1Var2 = ecaVar.b2;
                TLRPC.MessageAction messageAction = ecaVar.c2;
                k97 k97Var2 = ecaVar.d2;
                hhc hhcVar = ecaVar.l2;
                if (!ecaVar.F1) {
                    i15--;
                }
                yfc G = hhcVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !ecaVar.h2;
                        ecaVar.h2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        k97Var2.b6();
                        km1Var2.i0(k97Var2, true);
                        ecaVar.l2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -ecaVar.m2;
                            ecaVar.m2 = i17;
                            ul.C3(i17, view2, null);
                            return;
                        }
                        boolean z9 = ecaVar.i2;
                        ecaVar.i2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        k97Var2.b6();
                        km1Var2.i0(k97Var2, true);
                        ecaVar.l2.O(true);
                        ecaVar.W0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = ecaVar.j2;
                        ecaVar.j2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        n05 n05Var2 = n05Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = n05Var2.a();
                                long e3 = n05Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (n05Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, gj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = n05Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = n05Var2.a();
                                long e4 = n05Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (n05Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, gj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = n05Var2.g();
                            }
                        }
                        k97Var2.b6();
                        km1Var2.i0(k97Var2, true);
                        ecaVar.l2.O(true);
                        ecaVar.W0(true);
                    }
                }
            }
        });
        this.k1.setTitle(E0());
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.P1, 0, true, new tba(this, (byte) 0), this.H0);
        this.l2 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override // rz0
    public final CharSequence E0() {
        return fg6.M0(this.O1 ? 2131749877 : 2131749883, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (qh7.s1(this.P1).M1(this.Q1) > 0) {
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

    public h41 U0() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return h41.b0(S);
    }

    public final void V0(boolean z) {
        int i = this.P1;
        qh7 s1 = qh7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = qh7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            qh7.s1(i).j4(user, true, false);
            yt7.f(i).k(yt7.G0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            fp5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            gw1 gw1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof gw1) {
                    gw1Var = (gw1) eVar2;
                    if (gw1Var.a() != j) {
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
            if (gw1Var == null || gw1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new gw1(ez6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        iz4 iz4Var = this.U1;
        int i = this.P1;
        g61 g61Var = this.f2;
        if (iz4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            iz4 iz4Var2 = this.U1;
            if (g) {
                int i2 = iz4Var2.d.auction_start_date - currentTime;
                g61Var.i(fg6.M0(2131750294, null), z, true);
                g61Var.g(fg6.a0(null, null, 2131750289, fg6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = iz4Var2.f;
            if (tL_starGiftAuctionState == null) {
                g61Var.i(fg6.M0(2131750299, null), z, true);
                g61Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                g61Var.i(fg6.M0(2131750299, null), z, true);
                g61Var.g(fg6.a0(null, null, 2131750275, fg6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.T1;
        ro2[] ro2VarArr = this.n2;
        if (starGift != null) {
            long j = x4b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.i2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.k2.getText()) ? 0L : this.a2);
            g61Var.i(c7b.Z0(false, fg6.H(',', this.O1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), ro2VarArr), z, true);
            if (!x4b.v(i, false).e || j2 <= j) {
                g61Var.g(null, z);
                return;
            } else {
                g61Var.g(fg6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        n05 n05Var = this.V1;
        if (n05Var != null) {
            if (this.j2) {
                g61Var.i(c7b.U0(fg6.a0(null, null, 2131749933, fg6.E(n05Var.g(), ',')), 1.0f, ro2VarArr), z, true);
                ro2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                g61Var.i(new SpannableStringBuilder(fg6.a0(null, null, 2131749934, n05Var.c())), z, true);
            }
            g61Var.g(charSequence, z);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.B3) {
            W0(true);
            hhc hhcVar = this.l2;
            if (hhcVar == null || this.V1 == null) {
                return;
            }
            hhcVar.O(true);
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        zba zbaVar = this.k2;
        int emojiPadding = zbaVar.b.getEmojiPadding();
        tv3 tv3Var = zbaVar.b;
        if (emojiPadding > 0) {
            tv3Var.m(true);
            return;
        }
        if (tv3Var.w) {
            tv3Var.l();
            return;
        }
        tv3Var.u();
        if (this.U1 != null) {
            mz4.c(this.P1).n(this.U1.b, this);
        }
        this.o2 = true;
        super.dismiss();
    }

    @Override // qy0
    public final void i0() {
        this.j1.c0();
    }

    @Override // qy0
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.e2;
            if (linearLayout != null) {
                int w0 = svb.w0(svb.h5, this.H0);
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
            n35 n35Var = this.p2;
            if (n35Var != null) {
                n35Var.a(svb.w0(svb.h5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.P1).b(this, yt7.B3);
    }

    @Override // qy0, android.app.Dialog
    public final void onBackPressed() {
        zba zbaVar = this.k2;
        int emojiPadding = zbaVar.b.getEmojiPadding();
        tv3 tv3Var = zbaVar.b;
        if (emojiPadding > 0) {
            tv3Var.m(true);
        } else if (tv3Var.w) {
            tv3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.P1).n(this, yt7.B3);
    }

    @Override // lz4
    public final void r(iz4 iz4Var) {
        this.U1 = iz4Var;
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        zba zbaVar = this.k2;
        if (zbaVar != null) {
            zbaVar.b.v();
        }
        super.show();
    }
}
