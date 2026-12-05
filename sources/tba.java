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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class tba extends mz0 implements nt7, fz4 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public cz4 U1;
    public final h05 V1;
    public final String W1;
    public final Runnable X1;
    public final nba Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final em1 b2;
    public final TLRPC.MessageAction c2;
    public final e97 d2;
    public final LinearLayout e2;
    public final b61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final oba k2;
    public ahc l2;
    public int m2;
    public final no2[] n2;
    public boolean o2;
    public final h35 p2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tba(Context context, int i, final TL_stars.StarGift starGift, final h05 h05Var, long j, Runnable runnable, final boolean z, final boolean z2) {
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
        this.n2 = new no2[1];
        this.o2 = false;
        boolean z4 = j == nic.h(i).e();
        this.O1 = z4;
        this.L0 = (byte) 4;
        F();
        this.y1 = pl.M(4.0f);
        this.z1 = pl.M(-10.0f);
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
            this.U1 = gz4.c(i).l(starGift.id, this);
        }
        this.V1 = h05Var;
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
            this.W1 = bjc.l(kh7.s1(i).X1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
            this.W1 = M0 == null ? "" : M0.title;
        }
        em1 em1Var = new em1(this.H0, context, false);
        this.b2 = em1Var;
        em1Var.setDelegate(new mba());
        nba nbaVar = new nba(this, context);
        this.Y1 = nbaVar;
        Drawable d = dt8.d(null, i, j, lvb.I.o());
        nbaVar.W(d);
        h35 h35Var = new h35();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof yl7) {
                yl7 yl7Var = (yl7) d;
                if (yl7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = yl7Var.a;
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
            v0 = lvb.v0(lvb.h5, this.H0);
        }
        h35Var.a(v0);
        this.p2 = num2 == null ? h35Var : null;
        hm0 hm0Var = new hm0(h35Var, h35Var, h35Var);
        hvb hvbVar = this.H0;
        int i5 = lvb.h5;
        hm0Var.q(new am0(i5, hvbVar));
        hm0Var.s(pl.M(20.0f));
        hm0Var.r(pl.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z1 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (h05Var != null) {
                if (h05Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = h05Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = h05Var.a();
                    long e = h05Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (h05Var.h != null) {
                        i3 = i5;
                        tL_messageActionGiftCode.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_messageActionGiftCode.currency) - 6) * e);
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
                    if (h05Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = h05Var.d();
                        tL_messageActionGiftPremium2.currency = h05Var.a();
                        long e2 = h05Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (h05Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.c2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            ol4.i("SendGiftSheet with no star gift and no premium tier");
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
        tL_messageService.from_id = kh7.s1(i).y1(nic.h(i).e());
        tL_messageService.peer_id = kh7.s1(i).y1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long M1 = starGift != null ? kh7.s1(i).M1(j) : j2;
        this.a2 = M1;
        e97 e97Var = new e97(i, tL_messageService, false, false);
        this.d2 = e97Var;
        byte b = 1;
        em1Var.i0(e97Var, true);
        linearLayout.addView(em1Var, j0f.t(-1, -1, rt7.D1, 0, M1 > j2 ? 0 : 8, 0, 8));
        nbaVar.addView(linearLayout, j0f.e(-1, -1, rt7.D1));
        oba obaVar = new oba(this, context, (bua) this.b, ag6.M0(starGift != null ? 2131750071 : 2131750070, null), kh7.s1(i).n4.P1.f(), this.H0, hm0Var, i);
        this.k2 = obaVar;
        pv3 pv3Var = obaVar.b;
        pv3Var.getEditText().addTextChangedListener(new oi());
        pv3Var.U = true;
        obaVar.setShowLimitWhenNear(50);
        this.G1 = pv3Var;
        obaVar.setShowLimitOnFocus(true);
        obaVar.setDivider(false);
        bf3 bf3Var = new bf3(obaVar, (byte) 20);
        pv3Var.getEditText().setImeOptions(i2);
        pv3Var.getEditText().setOnEditorActionListener(new xy1(bf3Var, b));
        int i6 = this.s0;
        obaVar.setPadding(i6, 0, i6, 0);
        pba pbaVar = new pba();
        pbaVar.C = false;
        pbaVar.m = false;
        pbaVar.n(350L);
        pbaVar.o(j63.h);
        pbaVar.D = (byte) 40;
        this.j1.setItemAnimator(pbaVar);
        this.l2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(lvb.v0(i7, this.H0));
        int i8 = this.s0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.s0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, j0f.e(-1, -2, 87));
        View view = new View(context);
        jwb.h(lvb.K5, this.H0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(j0f.z(-1.0f), j0f.z(1.0f / pl.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pl.M(6.0f);
        int i11 = lvb.a7;
        Drawable b0 = lvb.b0(M, lvb.v0(i11, this.H0));
        fwb M2 = jwb.M(i11);
        hvb hvbVar2 = this.H0;
        frameLayout.setBackground(b0);
        jwb.j(frameLayout, b0, M2, null, hvbVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.g2 = frameLayout2;
                frameLayout2.addView(frameLayout, j0f.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                jwb.h(i7, this.H0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(pl.o());
                int i12 = lvb.G6;
                jwb.X(textView, i12, this.H0);
                if (starGift != null) {
                    textView.setText(ag6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView l = xq8.l(frameLayout, textView, j0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l.setTextSize(1, 13.0f);
                l.setGravity(21);
                l.setTypeface(pl.o());
                jwb.X(l, i12, this.H0);
                if (starGift != null) {
                    l.setText(ag6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(l, j0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View qbaVar = new qba(context, starGift, i10);
                int M3 = pl.M(6.0f);
                int i13 = lvb.Fi;
                Drawable b02 = lvb.b0(M3, lvb.v0(i13, this.H0));
                fwb M4 = jwb.M(i13);
                hvb hvbVar3 = this.H0;
                qbaVar.setBackground(b02);
                jwb.j(qbaVar, b02, M4, null, hvbVar3);
                frameLayout.addView(qbaVar, j0f.e(-1, -1, rt7.D1));
                rba rbaVar = new rba(context, i10);
                rbaVar.setWillNotDraw(false);
                frameLayout.addView(rbaVar, j0f.e(-1, -1, rt7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(pl.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(ag6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                rbaVar.addView(textView2, j0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(pl.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(ag6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                rbaVar.addView(textView3, j0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                b61 b61Var = new b61(this.H0, context, true);
                this.f2 = b61Var;
                b61Var.f();
                W0(false);
                linearLayout2.addView(b61Var, j0f.t(-1, 48, rt7.D1, 10, 10, 10, 10));
                b61Var.setOnClickListener(new zz(this, j, context, runnable, starGift, (byte) 3));
                ms msVar = this.i1;
                this.F1 = true;
                msVar.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), pl.M(200.0f));
                td9 td9Var = this.j1;
                int i14 = this.s0;
                td9Var.setPadding(i14, 0, i14, pl.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new sba(this));
                this.j1.setOnItemClickListener(new hd9() { // from class: lba
                    @Override // hd9
                    public final void c(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        tba tbaVar = tba.this;
                        TL_stars.StarGift starGift3 = tbaVar.T1;
                        boolean z7 = tbaVar.O1;
                        em1 em1Var2 = tbaVar.b2;
                        TLRPC.MessageAction messageAction = tbaVar.c2;
                        e97 e97Var2 = tbaVar.d2;
                        ahc ahcVar = tbaVar.l2;
                        if (!tbaVar.F1) {
                            i15--;
                        }
                        rfc G = ahcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !tbaVar.h2;
                                tbaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                e97Var2.b6();
                                em1Var2.i0(e97Var2, true);
                                tbaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -tbaVar.m2;
                                    tbaVar.m2 = i17;
                                    pl.C3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = tbaVar.i2;
                                tbaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                e97Var2.b6();
                                em1Var2.i0(e97Var2, true);
                                tbaVar.l2.O(true);
                                tbaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = tbaVar.j2;
                                tbaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                h05 h05Var2 = h05Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = h05Var2.a();
                                        long e3 = h05Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (h05Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = h05Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = h05Var2.a();
                                        long e4 = h05Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (h05Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = h05Var2.g();
                                    }
                                }
                                e97Var2.b6();
                                em1Var2.i0(e97Var2, true);
                                tbaVar.l2.O(true);
                                tbaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, j0f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.g2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(pl.o());
                int i122 = lvb.G6;
                jwb.X(textView4, i122, this.H0);
                if (starGift != null) {
                }
                TextView l2 = xq8.l(frameLayout, textView4, j0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l2.setTextSize(1, 13.0f);
                l2.setGravity(21);
                l2.setTypeface(pl.o());
                jwb.X(l2, i122, this.H0);
                if (starGift != null) {
                }
                frameLayout.addView(l2, j0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View qbaVar2 = new qba(context, starGift, i10);
                int M32 = pl.M(6.0f);
                int i132 = lvb.Fi;
                Drawable b022 = lvb.b0(M32, lvb.v0(i132, this.H0));
                fwb M42 = jwb.M(i132);
                hvb hvbVar32 = this.H0;
                qbaVar2.setBackground(b022);
                jwb.j(qbaVar2, b022, M42, null, hvbVar32);
                frameLayout.addView(qbaVar2, j0f.e(-1, -1, rt7.D1));
                rba rbaVar2 = new rba(context, i10);
                rbaVar2.setWillNotDraw(false);
                frameLayout.addView(rbaVar2, j0f.e(-1, -1, rt7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(pl.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                rbaVar2.addView(textView22, j0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(pl.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                rbaVar2.addView(textView32, j0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                b61 b61Var2 = new b61(this.H0, context, true);
                this.f2 = b61Var2;
                b61Var2.f();
                W0(false);
                linearLayout2.addView(b61Var2, j0f.t(-1, 48, rt7.D1, 10, 10, 10, 10));
                b61Var2.setOnClickListener(new zz(this, j, context, runnable, starGift, (byte) 3));
                ms msVar2 = this.i1;
                this.F1 = true;
                msVar2.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), pl.M(200.0f));
                td9 td9Var2 = this.j1;
                int i142 = this.s0;
                td9Var2.setPadding(i142, 0, i142, pl.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new sba(this));
                this.j1.setOnItemClickListener(new hd9() { // from class: lba
                    @Override // hd9
                    public final void c(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        tba tbaVar = tba.this;
                        TL_stars.StarGift starGift3 = tbaVar.T1;
                        boolean z7 = tbaVar.O1;
                        em1 em1Var2 = tbaVar.b2;
                        TLRPC.MessageAction messageAction = tbaVar.c2;
                        e97 e97Var2 = tbaVar.d2;
                        ahc ahcVar = tbaVar.l2;
                        if (!tbaVar.F1) {
                            i15--;
                        }
                        rfc G = ahcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !tbaVar.h2;
                                tbaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                e97Var2.b6();
                                em1Var2.i0(e97Var2, true);
                                tbaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -tbaVar.m2;
                                    tbaVar.m2 = i17;
                                    pl.C3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = tbaVar.i2;
                                tbaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                e97Var2.b6();
                                em1Var2.i0(e97Var2, true);
                                tbaVar.l2.O(true);
                                tbaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = tbaVar.j2;
                                tbaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                h05 h05Var2 = h05Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = h05Var2.a();
                                        long e3 = h05Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (h05Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = h05Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = h05Var2.a();
                                        long e4 = h05Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (h05Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = h05Var2.g();
                                    }
                                }
                                e97Var2.b6();
                                em1Var2.i0(e97Var2, true);
                                tbaVar.l2.O(true);
                                tbaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, j0f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.g2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(pl.o());
        int i1222 = lvb.G6;
        jwb.X(textView42, i1222, this.H0);
        if (starGift != null) {
        }
        TextView l22 = xq8.l(frameLayout, textView42, j0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l22.setTextSize(1, 13.0f);
        l22.setGravity(21);
        l22.setTypeface(pl.o());
        jwb.X(l22, i1222, this.H0);
        if (starGift != null) {
        }
        frameLayout.addView(l22, j0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View qbaVar22 = new qba(context, starGift, i10);
        int M322 = pl.M(6.0f);
        int i1322 = lvb.Fi;
        Drawable b0222 = lvb.b0(M322, lvb.v0(i1322, this.H0));
        fwb M422 = jwb.M(i1322);
        hvb hvbVar322 = this.H0;
        qbaVar22.setBackground(b0222);
        jwb.j(qbaVar22, b0222, M422, null, hvbVar322);
        frameLayout.addView(qbaVar22, j0f.e(-1, -1, rt7.D1));
        rba rbaVar22 = new rba(context, i10);
        rbaVar22.setWillNotDraw(false);
        frameLayout.addView(rbaVar22, j0f.e(-1, -1, rt7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(pl.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        rbaVar22.addView(textView222, j0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(pl.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        rbaVar22.addView(textView322, j0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        b61 b61Var22 = new b61(this.H0, context, true);
        this.f2 = b61Var22;
        b61Var22.f();
        W0(false);
        linearLayout2.addView(b61Var22, j0f.t(-1, 48, rt7.D1, 10, 10, 10, 10));
        b61Var22.setOnClickListener(new zz(this, j, context, runnable, starGift, (byte) 3));
        ms msVar22 = this.i1;
        this.F1 = true;
        msVar22.j1(true);
        this.l2.O(false);
        this.i1.g1(this.l2.E.size(), pl.M(200.0f));
        td9 td9Var22 = this.j1;
        int i1422 = this.s0;
        td9Var22.setPadding(i1422, 0, i1422, pl.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
        this.j1.i(new sba(this));
        this.j1.setOnItemClickListener(new hd9() { // from class: lba
            @Override // hd9
            public final void c(int i15, View view2) {
                TL_stars.StarGift starGift2;
                tba tbaVar = tba.this;
                TL_stars.StarGift starGift3 = tbaVar.T1;
                boolean z7 = tbaVar.O1;
                em1 em1Var2 = tbaVar.b2;
                TLRPC.MessageAction messageAction = tbaVar.c2;
                e97 e97Var2 = tbaVar.d2;
                ahc ahcVar = tbaVar.l2;
                if (!tbaVar.F1) {
                    i15--;
                }
                rfc G = ahcVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !tbaVar.h2;
                        tbaVar.h2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        e97Var2.b6();
                        em1Var2.i0(e97Var2, true);
                        tbaVar.l2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -tbaVar.m2;
                            tbaVar.m2 = i17;
                            pl.C3(i17, view2, null);
                            return;
                        }
                        boolean z9 = tbaVar.i2;
                        tbaVar.i2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        e97Var2.b6();
                        em1Var2.i0(e97Var2, true);
                        tbaVar.l2.O(true);
                        tbaVar.W0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = tbaVar.j2;
                        tbaVar.j2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        h05 h05Var2 = h05Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = h05Var2.a();
                                long e3 = h05Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (h05Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = h05Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = h05Var2.a();
                                long e4 = h05Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (h05Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = h05Var2.g();
                            }
                        }
                        e97Var2.b6();
                        em1Var2.i0(e97Var2, true);
                        tbaVar.l2.O(true);
                        tbaVar.W0(true);
                    }
                }
            }
        });
        this.k1.setTitle(E0());
    }

    @Override // mz0
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.P1, 0, true, new iba(this, (byte) 0), this.H0);
        this.l2 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override // mz0
    public final CharSequence E0() {
        return ag6.M0(this.O1 ? 2131749876 : 2131749882, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (kh7.s1(this.P1).M1(this.Q1) > 0) {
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

    public c41 U0() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return c41.b0(S);
    }

    public final void V0(boolean z) {
        int i = this.P1;
        kh7 s1 = kh7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = kh7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            kh7.s1(i).j4(user, true, false);
            rt7.f(i).k(rt7.G0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            zo5 parentLayout = eVar.getParentLayout();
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
                ((ActionBarLayout) parentLayout).T(new bw1(wx6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        cz4 cz4Var = this.U1;
        int i = this.P1;
        b61 b61Var = this.f2;
        if (cz4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            cz4 cz4Var2 = this.U1;
            if (g) {
                int i2 = cz4Var2.d.auction_start_date - currentTime;
                b61Var.i(ag6.M0(2131750293, null), z, true);
                b61Var.g(ag6.a0(null, null, 2131750288, ag6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cz4Var2.f;
            if (tL_starGiftAuctionState == null) {
                b61Var.i(ag6.M0(2131750298, null), z, true);
                b61Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                b61Var.i(ag6.M0(2131750298, null), z, true);
                b61Var.g(ag6.a0(null, null, 2131750274, ag6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.T1;
        no2[] no2VarArr = this.n2;
        if (starGift != null) {
            long j = o4b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.i2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.k2.getText()) ? 0L : this.a2);
            b61Var.i(t6b.Z0(false, ag6.H(',', this.O1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), no2VarArr), z, true);
            if (!o4b.v(i, false).e || j2 <= j) {
                b61Var.g(null, z);
                return;
            } else {
                b61Var.g(ag6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        h05 h05Var = this.V1;
        if (h05Var != null) {
            if (this.j2) {
                b61Var.i(t6b.U0(ag6.a0(null, null, 2131749932, ag6.E(h05Var.g(), ',')), 1.0f, no2VarArr), z, true);
                no2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                b61Var.i(new SpannableStringBuilder(ag6.a0(null, null, 2131749933, h05Var.c())), z, true);
            }
            b61Var.g(charSequence, z);
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.B3) {
            W0(true);
            ahc ahcVar = this.l2;
            if (ahcVar == null || this.V1 == null) {
                return;
            }
            ahcVar.O(true);
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        oba obaVar = this.k2;
        int emojiPadding = obaVar.b.getEmojiPadding();
        pv3 pv3Var = obaVar.b;
        if (emojiPadding > 0) {
            pv3Var.m(true);
            return;
        }
        if (pv3Var.w) {
            pv3Var.l();
            return;
        }
        pv3Var.u();
        if (this.U1 != null) {
            gz4.c(this.P1).n(this.U1.b, this);
        }
        this.o2 = true;
        super.dismiss();
    }

    @Override // ly0
    public final void i0() {
        this.j1.c0();
    }

    @Override // ly0
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.e2;
            if (linearLayout != null) {
                int v0 = lvb.v0(lvb.h5, this.H0);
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
            h35 h35Var = this.p2;
            if (h35Var != null) {
                h35Var.a(lvb.v0(lvb.h5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.f(this.P1).b(this, rt7.B3);
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        oba obaVar = this.k2;
        int emojiPadding = obaVar.b.getEmojiPadding();
        pv3 pv3Var = obaVar.b;
        if (emojiPadding > 0) {
            pv3Var.m(true);
        } else if (pv3Var.w) {
            pv3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.P1).n(this, rt7.B3);
    }

    @Override // fz4
    public final void q(cz4 cz4Var) {
        this.U1 = cz4Var;
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        oba obaVar = this.k2;
        if (obaVar != null) {
            obaVar.b.v();
        }
        super.show();
    }
}
