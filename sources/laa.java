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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class laa extends lz0 implements as7, wy4 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public ty4 U1;
    public final yz4 V1;
    public final String W1;
    public final Runnable X1;
    public final faa Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final em1 b2;
    public final TLRPC.MessageAction c2;
    public final t87 d2;
    public final LinearLayout e2;
    public final a61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final gaa k2;
    public lfc l2;
    public int m2;
    public final mo2[] n2;
    public boolean o2;
    public final y25 p2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public laa(Context context, int i, final TL_stars.StarGift starGift, final yz4 yz4Var, long j, Runnable runnable, final boolean z, final boolean z2) {
        super(context, null, true, false, 2, null);
        float f;
        long j2;
        Integer num;
        Integer num2;
        int v0;
        int i2;
        boolean z3;
        int i3;
        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium;
        int i4;
        this.i2 = false;
        this.j2 = false;
        this.m2 = -2;
        this.n2 = new mo2[1];
        this.o2 = false;
        boolean z4 = j == ygc.h(i).e();
        this.O1 = z4;
        this.L0 = (byte) 4;
        F();
        this.y1 = ol.M(4.0f);
        this.z1 = ol.M(-10.0f);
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
            this.U1 = xy4.c(i).l(starGift.id, this);
        }
        this.V1 = yz4Var;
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
            this.W1 = mhc.l(zg7.s1(i).X1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
            this.W1 = M0 == null ? "" : M0.title;
        }
        em1 em1Var = new em1(this.H0, context, false);
        this.b2 = em1Var;
        em1Var.setDelegate(new eaa());
        faa faaVar = new faa(this, context);
        this.Y1 = faaVar;
        Drawable d = tr8.d(null, i, j, xtb.I.o());
        faaVar.W(d);
        y25 y25Var = new y25();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof nl7) {
                nl7 nl7Var = (nl7) d;
                if (nl7Var.o < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = nl7Var.a;
                    if (iArr != null && iArr.length > 0) {
                        num = Integer.valueOf(iArr[0]);
                    }
                }
            }
            num = null;
        }
        if (num != null) {
            v0 = num.intValue();
            num2 = num;
        } else {
            num2 = num;
            v0 = xtb.v0(xtb.h5, this.H0);
        }
        y25Var.a(v0);
        this.p2 = num2 == null ? y25Var : null;
        gm0 gm0Var = new gm0(y25Var, y25Var, y25Var);
        stb stbVar = this.H0;
        int i5 = xtb.h5;
        gm0Var.q(new zl0(i5, stbVar));
        gm0Var.s(ol.M(20.0f));
        gm0Var.r(ol.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z1 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (yz4Var != null) {
                if (yz4Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = yz4Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = yz4Var.a();
                    long e = yz4Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (yz4Var.h != null) {
                        i3 = i5;
                        tL_messageActionGiftCode.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_messageActionGiftCode.currency) - 6) * e);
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
                    if (yz4Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = yz4Var.d();
                        tL_messageActionGiftPremium2.currency = yz4Var.a();
                        long e2 = yz4Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (yz4Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.c2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            el4.i("SendGiftSheet with no star gift and no premium tier");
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
        tL_messageService.from_id = zg7.s1(i).y1(ygc.h(i).e());
        tL_messageService.peer_id = zg7.s1(i).y1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long M1 = starGift != null ? zg7.s1(i).M1(j) : j2;
        this.a2 = M1;
        t87 t87Var = new t87(i, tL_messageService, false, false);
        this.d2 = t87Var;
        byte b = 1;
        em1Var.j0(t87Var, true);
        linearLayout.addView(em1Var, tye.t(-1, -1, es7.D1, 0, M1 > j2 ? 0 : 8, 0, 8));
        faaVar.addView(linearLayout, tye.e(-1, -1, es7.D1));
        gaa gaaVar = new gaa(this, context, (psa) this.b, pf6.M0(starGift != null ? 2131750071 : 2131750070, null), zg7.s1(i).l4.N1.f(), this.H0, gm0Var, i);
        this.k2 = gaaVar;
        nv3 nv3Var = gaaVar.b;
        nv3Var.getEditText().addTextChangedListener(new ni());
        nv3Var.U = true;
        gaaVar.setShowLimitWhenNear(50);
        this.G1 = nv3Var;
        gaaVar.setShowLimitOnFocus(true);
        gaaVar.setDivider(false);
        bf3 bf3Var = new bf3(gaaVar, (byte) 20);
        nv3Var.getEditText().setImeOptions(i2);
        nv3Var.getEditText().setOnEditorActionListener(new xy1(bf3Var, b));
        int i6 = this.s0;
        gaaVar.setPadding(i6, 0, i6, 0);
        haa haaVar = new haa();
        haaVar.C = false;
        haaVar.m = false;
        haaVar.n(350L);
        haaVar.o(j63.h);
        haaVar.D = (byte) 40;
        this.j1.setItemAnimator(haaVar);
        this.l2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(xtb.v0(i7, this.H0));
        int i8 = this.s0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.s0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, tye.e(-1, -2, 87));
        View view = new View(context);
        vub.h(xtb.K5, this.H0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(tye.z(-1.0f), tye.z(1.0f / ol.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = ol.M(6.0f);
        int i11 = xtb.a7;
        Drawable b0 = xtb.b0(M, xtb.v0(i11, this.H0));
        rub M2 = vub.M(i11);
        stb stbVar2 = this.H0;
        frameLayout.setBackground(b0);
        vub.j(frameLayout, b0, M2, null, stbVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.g2 = frameLayout2;
                frameLayout2.addView(frameLayout, tye.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                vub.h(i7, this.H0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(ol.o());
                int i12 = xtb.G6;
                vub.X(textView, i12, this.H0);
                if (starGift != null) {
                    textView.setText(pf6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView l = op8.l(frameLayout, textView, tye.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l.setTextSize(1, 13.0f);
                l.setGravity(21);
                l.setTypeface(ol.o());
                vub.X(l, i12, this.H0);
                if (starGift != null) {
                    l.setText(pf6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(l, tye.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View iaaVar = new iaa(context, starGift, i10);
                int M3 = ol.M(6.0f);
                int i13 = xtb.Fi;
                Drawable b02 = xtb.b0(M3, xtb.v0(i13, this.H0));
                rub M4 = vub.M(i13);
                stb stbVar3 = this.H0;
                iaaVar.setBackground(b02);
                vub.j(iaaVar, b02, M4, null, stbVar3);
                frameLayout.addView(iaaVar, tye.e(-1, -1, es7.D1));
                jaa jaaVar = new jaa(context, i10);
                jaaVar.setWillNotDraw(false);
                frameLayout.addView(jaaVar, tye.e(-1, -1, es7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(ol.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(pf6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                jaaVar.addView(textView2, tye.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(ol.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(pf6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                jaaVar.addView(textView3, tye.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                a61 a61Var = new a61(this.H0, context, true);
                this.f2 = a61Var;
                a61Var.f();
                W0(false);
                linearLayout2.addView(a61Var, tye.t(-1, 48, es7.D1, 10, 10, 10, 10));
                a61Var.setOnClickListener(new yz(this, j, context, runnable, starGift, (byte) 3));
                ls lsVar = this.i1;
                this.F1 = true;
                lsVar.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), ol.M(200.0f));
                mc9 mc9Var = this.j1;
                int i14 = this.s0;
                mc9Var.setPadding(i14, 0, i14, ol.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new kaa(this));
                this.j1.setOnItemClickListener(new ac9() { // from class: daa
                    @Override // ac9
                    public final void c(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        laa laaVar = laa.this;
                        TL_stars.StarGift starGift3 = laaVar.T1;
                        boolean z7 = laaVar.O1;
                        em1 em1Var2 = laaVar.b2;
                        TLRPC.MessageAction messageAction = laaVar.c2;
                        t87 t87Var2 = laaVar.d2;
                        lfc lfcVar = laaVar.l2;
                        if (!laaVar.F1) {
                            i15--;
                        }
                        cec G = lfcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !laaVar.h2;
                                laaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                t87Var2.a6();
                                em1Var2.j0(t87Var2, true);
                                laaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -laaVar.m2;
                                    laaVar.m2 = i17;
                                    ol.B3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = laaVar.i2;
                                laaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                t87Var2.a6();
                                em1Var2.j0(t87Var2, true);
                                laaVar.l2.O(true);
                                laaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = laaVar.j2;
                                laaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                yz4 yz4Var2 = yz4Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = yz4Var2.a();
                                        long e3 = yz4Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (yz4Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = yz4Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = yz4Var2.a();
                                        long e4 = yz4Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (yz4Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = yz4Var2.g();
                                    }
                                }
                                t87Var2.a6();
                                em1Var2.j0(t87Var2, true);
                                laaVar.l2.O(true);
                                laaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, tye.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.g2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(ol.o());
                int i122 = xtb.G6;
                vub.X(textView4, i122, this.H0);
                if (starGift != null) {
                }
                TextView l2 = op8.l(frameLayout, textView4, tye.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l2.setTextSize(1, 13.0f);
                l2.setGravity(21);
                l2.setTypeface(ol.o());
                vub.X(l2, i122, this.H0);
                if (starGift != null) {
                }
                frameLayout.addView(l2, tye.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View iaaVar2 = new iaa(context, starGift, i10);
                int M32 = ol.M(6.0f);
                int i132 = xtb.Fi;
                Drawable b022 = xtb.b0(M32, xtb.v0(i132, this.H0));
                rub M42 = vub.M(i132);
                stb stbVar32 = this.H0;
                iaaVar2.setBackground(b022);
                vub.j(iaaVar2, b022, M42, null, stbVar32);
                frameLayout.addView(iaaVar2, tye.e(-1, -1, es7.D1));
                jaa jaaVar2 = new jaa(context, i10);
                jaaVar2.setWillNotDraw(false);
                frameLayout.addView(jaaVar2, tye.e(-1, -1, es7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(ol.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                jaaVar2.addView(textView22, tye.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(ol.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                jaaVar2.addView(textView32, tye.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                a61 a61Var2 = new a61(this.H0, context, true);
                this.f2 = a61Var2;
                a61Var2.f();
                W0(false);
                linearLayout2.addView(a61Var2, tye.t(-1, 48, es7.D1, 10, 10, 10, 10));
                a61Var2.setOnClickListener(new yz(this, j, context, runnable, starGift, (byte) 3));
                ls lsVar2 = this.i1;
                this.F1 = true;
                lsVar2.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), ol.M(200.0f));
                mc9 mc9Var2 = this.j1;
                int i142 = this.s0;
                mc9Var2.setPadding(i142, 0, i142, ol.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new kaa(this));
                this.j1.setOnItemClickListener(new ac9() { // from class: daa
                    @Override // ac9
                    public final void c(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        laa laaVar = laa.this;
                        TL_stars.StarGift starGift3 = laaVar.T1;
                        boolean z7 = laaVar.O1;
                        em1 em1Var2 = laaVar.b2;
                        TLRPC.MessageAction messageAction = laaVar.c2;
                        t87 t87Var2 = laaVar.d2;
                        lfc lfcVar = laaVar.l2;
                        if (!laaVar.F1) {
                            i15--;
                        }
                        cec G = lfcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !laaVar.h2;
                                laaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                t87Var2.a6();
                                em1Var2.j0(t87Var2, true);
                                laaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -laaVar.m2;
                                    laaVar.m2 = i17;
                                    ol.B3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = laaVar.i2;
                                laaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                t87Var2.a6();
                                em1Var2.j0(t87Var2, true);
                                laaVar.l2.O(true);
                                laaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = laaVar.j2;
                                laaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                yz4 yz4Var2 = yz4Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = yz4Var2.a();
                                        long e3 = yz4Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (yz4Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = yz4Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = yz4Var2.a();
                                        long e4 = yz4Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (yz4Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = yz4Var2.g();
                                    }
                                }
                                t87Var2.a6();
                                em1Var2.j0(t87Var2, true);
                                laaVar.l2.O(true);
                                laaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, tye.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.g2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(ol.o());
        int i1222 = xtb.G6;
        vub.X(textView42, i1222, this.H0);
        if (starGift != null) {
        }
        TextView l22 = op8.l(frameLayout, textView42, tye.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l22.setTextSize(1, 13.0f);
        l22.setGravity(21);
        l22.setTypeface(ol.o());
        vub.X(l22, i1222, this.H0);
        if (starGift != null) {
        }
        frameLayout.addView(l22, tye.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View iaaVar22 = new iaa(context, starGift, i10);
        int M322 = ol.M(6.0f);
        int i1322 = xtb.Fi;
        Drawable b0222 = xtb.b0(M322, xtb.v0(i1322, this.H0));
        rub M422 = vub.M(i1322);
        stb stbVar322 = this.H0;
        iaaVar22.setBackground(b0222);
        vub.j(iaaVar22, b0222, M422, null, stbVar322);
        frameLayout.addView(iaaVar22, tye.e(-1, -1, es7.D1));
        jaa jaaVar22 = new jaa(context, i10);
        jaaVar22.setWillNotDraw(false);
        frameLayout.addView(jaaVar22, tye.e(-1, -1, es7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(ol.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        jaaVar22.addView(textView222, tye.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(ol.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        jaaVar22.addView(textView322, tye.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        a61 a61Var22 = new a61(this.H0, context, true);
        this.f2 = a61Var22;
        a61Var22.f();
        W0(false);
        linearLayout2.addView(a61Var22, tye.t(-1, 48, es7.D1, 10, 10, 10, 10));
        a61Var22.setOnClickListener(new yz(this, j, context, runnable, starGift, (byte) 3));
        ls lsVar22 = this.i1;
        this.F1 = true;
        lsVar22.j1(true);
        this.l2.O(false);
        this.i1.g1(this.l2.E.size(), ol.M(200.0f));
        mc9 mc9Var22 = this.j1;
        int i1422 = this.s0;
        mc9Var22.setPadding(i1422, 0, i1422, ol.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
        this.j1.i(new kaa(this));
        this.j1.setOnItemClickListener(new ac9() { // from class: daa
            @Override // ac9
            public final void c(int i15, View view2) {
                TL_stars.StarGift starGift2;
                laa laaVar = laa.this;
                TL_stars.StarGift starGift3 = laaVar.T1;
                boolean z7 = laaVar.O1;
                em1 em1Var2 = laaVar.b2;
                TLRPC.MessageAction messageAction = laaVar.c2;
                t87 t87Var2 = laaVar.d2;
                lfc lfcVar = laaVar.l2;
                if (!laaVar.F1) {
                    i15--;
                }
                cec G = lfcVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !laaVar.h2;
                        laaVar.h2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        t87Var2.a6();
                        em1Var2.j0(t87Var2, true);
                        laaVar.l2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -laaVar.m2;
                            laaVar.m2 = i17;
                            ol.B3(i17, view2, null);
                            return;
                        }
                        boolean z9 = laaVar.i2;
                        laaVar.i2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        t87Var2.a6();
                        em1Var2.j0(t87Var2, true);
                        laaVar.l2.O(true);
                        laaVar.W0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = laaVar.j2;
                        laaVar.j2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        yz4 yz4Var2 = yz4Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = yz4Var2.a();
                                long e3 = yz4Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (yz4Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = yz4Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = yz4Var2.a();
                                long e4 = yz4Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (yz4Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = yz4Var2.g();
                            }
                        }
                        t87Var2.a6();
                        em1Var2.j0(t87Var2, true);
                        laaVar.l2.O(true);
                        laaVar.W0(true);
                    }
                }
            }
        });
        this.k1.setTitle(E0());
    }

    @Override // lz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.P1, 0, true, new aaa(this, (byte) 0), this.H0);
        this.l2 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override // lz0
    public final CharSequence E0() {
        return pf6.M0(this.O1 ? 2131749876 : 2131749882, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (zg7.s1(this.P1).M1(this.Q1) > 0) {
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

    public b41 U0() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return b41.b0(S);
    }

    public final void V0(boolean z) {
        int i = this.P1;
        zg7 s1 = zg7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = zg7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            zg7.s1(i).h4(user, true, false);
            es7.f(i).k(es7.E0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            ro5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            bw1 bw1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof bw1) {
                    bw1Var = (bw1) eVar2;
                    if (bw1Var.a() != j) {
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
            if (bw1Var == null || bw1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new bw1(ny6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        ty4 ty4Var = this.U1;
        int i = this.P1;
        a61 a61Var = this.f2;
        if (ty4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            ty4 ty4Var2 = this.U1;
            if (g) {
                int i2 = ty4Var2.d.auction_start_date - currentTime;
                a61Var.i(pf6.M0(2131750293, null), z, true);
                a61Var.g(pf6.a0(null, null, 2131750288, pf6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = ty4Var2.f;
            if (tL_starGiftAuctionState == null) {
                a61Var.i(pf6.M0(2131750298, null), z, true);
                a61Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                a61Var.i(pf6.M0(2131750298, null), z, true);
                a61Var.g(pf6.a0(null, null, 2131750274, pf6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.T1;
        mo2[] mo2VarArr = this.n2;
        if (starGift != null) {
            long j = c3b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.i2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.k2.getText()) ? 0L : this.a2);
            a61Var.i(f5b.Z0(false, pf6.H(',', this.O1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), mo2VarArr), z, true);
            if (!c3b.v(i, false).e || j2 <= j) {
                a61Var.g(null, z);
                return;
            } else {
                a61Var.g(pf6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        yz4 yz4Var = this.V1;
        if (yz4Var != null) {
            if (this.j2) {
                a61Var.i(f5b.U0(pf6.a0(null, null, 2131749932, pf6.E(yz4Var.g(), ',')), 1.0f, mo2VarArr), z, true);
                mo2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                a61Var.i(new SpannableStringBuilder(pf6.a0(null, null, 2131749933, yz4Var.c())), z, true);
            }
            a61Var.g(charSequence, z);
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.z3) {
            W0(true);
            lfc lfcVar = this.l2;
            if (lfcVar == null || this.V1 == null) {
                return;
            }
            lfcVar.O(true);
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        gaa gaaVar = this.k2;
        int emojiPadding = gaaVar.b.getEmojiPadding();
        nv3 nv3Var = gaaVar.b;
        if (emojiPadding > 0) {
            nv3Var.m(true);
            return;
        }
        if (nv3Var.w) {
            nv3Var.l();
            return;
        }
        nv3Var.u();
        if (this.U1 != null) {
            xy4.c(this.P1).n(this.U1.b, this);
        }
        this.o2 = true;
        super.dismiss();
    }

    @Override // ky0
    public final void i0() {
        this.j1.c0();
    }

    @Override // ky0
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.e2;
            if (linearLayout != null) {
                int v0 = xtb.v0(xtb.h5, this.H0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != v0) {
                        colorDrawable.setColor(v0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(v0);
                    int i = this.s0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            y25 y25Var = this.p2;
            if (y25Var != null) {
                y25Var.a(xtb.v0(xtb.h5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.P1).b(this, es7.z3);
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        gaa gaaVar = this.k2;
        int emojiPadding = gaaVar.b.getEmojiPadding();
        nv3 nv3Var = gaaVar.b;
        if (emojiPadding > 0) {
            nv3Var.m(true);
        } else if (nv3Var.w) {
            nv3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.P1).n(this, es7.z3);
    }

    @Override // wy4
    public final void q(ty4 ty4Var) {
        this.U1 = ty4Var;
    }

    @Override // ky0, android.app.Dialog
    public final void show() {
        gaa gaaVar = this.k2;
        if (gaaVar != null) {
            gaaVar.b.v();
        }
        super.show();
    }
}
