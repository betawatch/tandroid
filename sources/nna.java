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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class nna extends k11 implements f38, l55 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final TL_stars.StarGift W1;
    public i55 X1;
    public final v75 Y1;
    public final String Z1;
    public final Runnable a2;
    public final hna b2;
    public final LinearLayout c2;
    public final long d2;
    public final zd2 e2;
    public final TLRPC.MessageAction f2;
    public final fi7 g2;
    public final LinearLayout h2;
    public final f81 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final ina n2;
    public suc o2;
    public int p2;
    public final pr2[] q2;
    public boolean r2;
    public final hb5 s2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nna(Context context, int i, final TL_stars.StarGift starGift, final v75 v75Var, long j, Runnable runnable, final boolean z, final boolean z2) {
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
        this.q2 = new pr2[1];
        this.r2 = false;
        boolean z4 = j == hwc.h(i).e();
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
            this.X1 = m55.c(i).l(starGift.id, this);
        }
        this.Y1 = v75Var;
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
            this.Z1 = uwc.l(pq7.v1(i).a2(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
            this.Z1 = N0 == null ? "" : N0.title;
        }
        zd2 zd2Var = new zd2(this.K0, context, false);
        this.e2 = zd2Var;
        zd2Var.setDelegate(new gna());
        hna hnaVar = new hna(this, context);
        this.b2 = hnaVar;
        Drawable d = s39.d(null, i, j, l8c.I.o());
        hnaVar.O(d);
        hb5 hb5Var = new hb5();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof dv7) {
                dv7 dv7Var = (dv7) d;
                if (dv7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = dv7Var.a;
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
            u0 = l8c.u0(l8c.b5, this.K0);
        }
        hb5Var.a(u0);
        this.s2 = num2 == null ? hb5Var : null;
        io0 io0Var = new io0(hb5Var, hb5Var, hb5Var);
        h8c h8cVar = this.K0;
        int i5 = l8c.b5;
        io0Var.q(new bo0(i5, h8cVar));
        io0Var.s(cn.M(20.0f));
        io0Var.r(cn.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c2 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (v75Var != null) {
                if (v75Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = v75Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = v75Var.a();
                    long e = v75Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (v75Var.h != null) {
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
                    if (v75Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = v75Var.d();
                        tL_messageActionGiftPremium2.currency = v75Var.a();
                        long e2 = v75Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (v75Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.f2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            jr4.h("SendGiftSheet with no star gift and no premium tier");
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
        tL_messageService.from_id = pq7.v1(i).B1(hwc.h(i).e());
        tL_messageService.peer_id = pq7.v1(i).B1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long P1 = starGift != null ? pq7.v1(i).P1(j) : j2;
        this.d2 = P1;
        fi7 fi7Var = new fi7(i, tL_messageService, false, false);
        this.g2 = fi7Var;
        byte b = 1;
        zd2Var.c0(fi7Var, true);
        linearLayout.addView(zd2Var, mgf.t(-1, -1, j38.D1, 0, P1 > j2 ? 0 : 8, 0, 8));
        hnaVar.addView(linearLayout, mgf.e(-1, -1, j38.D1));
        ina inaVar = new ina(this, context, (i6b) this.b, xo6.M0(starGift != null ? 2131749999 : 2131749998, null), pq7.v1(i).r4.T1.f(), this.K0, io0Var, i);
        this.n2 = inaVar;
        h04 h04Var = inaVar.b;
        h04Var.getEditText().addTextChangedListener(new bk());
        h04Var.a0 = true;
        inaVar.setShowLimitWhenNear(50);
        this.J1 = h04Var;
        inaVar.setShowLimitOnFocus(true);
        inaVar.setDivider(false);
        kg3 kg3Var = new kg3(inaVar, (byte) 23);
        h04Var.getEditText().setImeOptions(i2);
        h04Var.getEditText().setOnEditorActionListener(new y02(kg3Var, b));
        int i6 = this.v0;
        inaVar.setPadding(i6, 0, i6, 0);
        jna jnaVar = new jna();
        jnaVar.C = false;
        jnaVar.m = false;
        jnaVar.n(350L);
        jnaVar.o(m93.h);
        jnaVar.D = (byte) 40;
        this.m1.setItemAnimator(jnaVar);
        this.o2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(l8c.u0(i7, this.K0));
        int i8 = this.v0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.v0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, mgf.e(-1, -2, 87));
        View view = new View(context);
        n9c.h(l8c.E5, this.K0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(mgf.z(-1.0f), mgf.z(1.0f / cn.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cn.M(6.0f);
        int i11 = l8c.U6;
        Drawable Z = l8c.Z(M, l8c.u0(i11, this.K0));
        j9c M2 = n9c.M(i11);
        h8c h8cVar2 = this.K0;
        frameLayout.setBackground(Z);
        n9c.j(frameLayout, Z, M2, null, h8cVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.j2 = frameLayout2;
                frameLayout2.addView(frameLayout, mgf.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                n9c.h(i7, this.K0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(cn.o());
                int i12 = l8c.A6;
                n9c.X(textView, i12, this.K0);
                if (starGift != null) {
                    textView.setText(xo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView m = j19.m(frameLayout, textView, mgf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m.setTextSize(1, 13.0f);
                m.setGravity(21);
                m.setTypeface(cn.o());
                n9c.X(m, i12, this.K0);
                if (starGift != null) {
                    m.setText(xo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(m, mgf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View knaVar = new kna(context, starGift, i10);
                int M3 = cn.M(6.0f);
                int i13 = l8c.xi;
                Drawable Z2 = l8c.Z(M3, l8c.u0(i13, this.K0));
                j9c M4 = n9c.M(i13);
                h8c h8cVar3 = this.K0;
                knaVar.setBackground(Z2);
                n9c.j(knaVar, Z2, M4, null, h8cVar3);
                frameLayout.addView(knaVar, mgf.e(-1, -1, j38.D1));
                lna lnaVar = new lna(context, i10);
                lnaVar.setWillNotDraw(false);
                frameLayout.addView(lnaVar, mgf.e(-1, -1, j38.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(cn.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(xo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                lnaVar.addView(textView2, mgf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(cn.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(xo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                lnaVar.addView(textView3, mgf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                f81 f81Var = new f81(this.K0, context, true);
                this.i2 = f81Var;
                f81Var.f();
                X0(false);
                linearLayout2.addView(f81Var, mgf.t(-1, 48, j38.D1, 10, 10, 10, 10));
                f81Var.setOnClickListener(new q10(this, j, context, runnable, starGift, (byte) 3));
                au auVar = this.l1;
                this.I1 = true;
                auVar.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), cn.M(200.0f));
                uo9 uo9Var = this.m1;
                int i14 = this.v0;
                uo9Var.setPadding(i14, 0, i14, cn.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new mna(this));
                this.m1.setOnItemClickListener(new io9() { // from class: fna
                    @Override // io9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        nna nnaVar = nna.this;
                        TL_stars.StarGift starGift3 = nnaVar.W1;
                        boolean z7 = nnaVar.R1;
                        zd2 zd2Var2 = nnaVar.e2;
                        TLRPC.MessageAction messageAction = nnaVar.f2;
                        fi7 fi7Var2 = nnaVar.g2;
                        suc sucVar = nnaVar.o2;
                        if (!nnaVar.I1) {
                            i15--;
                        }
                        htc G = sucVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !nnaVar.k2;
                                nnaVar.k2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                fi7Var2.o6();
                                zd2Var2.c0(fi7Var2, true);
                                nnaVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -nnaVar.p2;
                                    nnaVar.p2 = i17;
                                    cn.E3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = nnaVar.l2;
                                nnaVar.l2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                fi7Var2.o6();
                                zd2Var2.c0(fi7Var2, true);
                                nnaVar.o2.O(true);
                                nnaVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = nnaVar.m2;
                                nnaVar.m2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                v75 v75Var2 = v75Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = v75Var2.a();
                                        long e3 = v75Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (v75Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = v75Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = v75Var2.a();
                                        long e4 = v75Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (v75Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = v75Var2.g();
                                    }
                                }
                                fi7Var2.o6();
                                zd2Var2.c0(fi7Var2, true);
                                nnaVar.o2.O(true);
                                nnaVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(F0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, mgf.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.j2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(cn.o());
                int i122 = l8c.A6;
                n9c.X(textView4, i122, this.K0);
                if (starGift != null) {
                }
                TextView m2 = j19.m(frameLayout, textView4, mgf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m2.setTextSize(1, 13.0f);
                m2.setGravity(21);
                m2.setTypeface(cn.o());
                n9c.X(m2, i122, this.K0);
                if (starGift != null) {
                }
                frameLayout.addView(m2, mgf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View knaVar2 = new kna(context, starGift, i10);
                int M32 = cn.M(6.0f);
                int i132 = l8c.xi;
                Drawable Z22 = l8c.Z(M32, l8c.u0(i132, this.K0));
                j9c M42 = n9c.M(i132);
                h8c h8cVar32 = this.K0;
                knaVar2.setBackground(Z22);
                n9c.j(knaVar2, Z22, M42, null, h8cVar32);
                frameLayout.addView(knaVar2, mgf.e(-1, -1, j38.D1));
                lna lnaVar2 = new lna(context, i10);
                lnaVar2.setWillNotDraw(false);
                frameLayout.addView(lnaVar2, mgf.e(-1, -1, j38.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(cn.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                lnaVar2.addView(textView22, mgf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(cn.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                lnaVar2.addView(textView32, mgf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                f81 f81Var2 = new f81(this.K0, context, true);
                this.i2 = f81Var2;
                f81Var2.f();
                X0(false);
                linearLayout2.addView(f81Var2, mgf.t(-1, 48, j38.D1, 10, 10, 10, 10));
                f81Var2.setOnClickListener(new q10(this, j, context, runnable, starGift, (byte) 3));
                au auVar2 = this.l1;
                this.I1 = true;
                auVar2.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), cn.M(200.0f));
                uo9 uo9Var2 = this.m1;
                int i142 = this.v0;
                uo9Var2.setPadding(i142, 0, i142, cn.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new mna(this));
                this.m1.setOnItemClickListener(new io9() { // from class: fna
                    @Override // io9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        nna nnaVar = nna.this;
                        TL_stars.StarGift starGift3 = nnaVar.W1;
                        boolean z7 = nnaVar.R1;
                        zd2 zd2Var2 = nnaVar.e2;
                        TLRPC.MessageAction messageAction = nnaVar.f2;
                        fi7 fi7Var2 = nnaVar.g2;
                        suc sucVar = nnaVar.o2;
                        if (!nnaVar.I1) {
                            i15--;
                        }
                        htc G = sucVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !nnaVar.k2;
                                nnaVar.k2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                fi7Var2.o6();
                                zd2Var2.c0(fi7Var2, true);
                                nnaVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -nnaVar.p2;
                                    nnaVar.p2 = i17;
                                    cn.E3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = nnaVar.l2;
                                nnaVar.l2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                fi7Var2.o6();
                                zd2Var2.c0(fi7Var2, true);
                                nnaVar.o2.O(true);
                                nnaVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = nnaVar.m2;
                                nnaVar.m2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                v75 v75Var2 = v75Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = v75Var2.a();
                                        long e3 = v75Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (v75Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = v75Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = v75Var2.a();
                                        long e4 = v75Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (v75Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = v75Var2.g();
                                    }
                                }
                                fi7Var2.o6();
                                zd2Var2.c0(fi7Var2, true);
                                nnaVar.o2.O(true);
                                nnaVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(F0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, mgf.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.j2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(cn.o());
        int i1222 = l8c.A6;
        n9c.X(textView42, i1222, this.K0);
        if (starGift != null) {
        }
        TextView m22 = j19.m(frameLayout, textView42, mgf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m22.setTextSize(1, 13.0f);
        m22.setGravity(21);
        m22.setTypeface(cn.o());
        n9c.X(m22, i1222, this.K0);
        if (starGift != null) {
        }
        frameLayout.addView(m22, mgf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View knaVar22 = new kna(context, starGift, i10);
        int M322 = cn.M(6.0f);
        int i1322 = l8c.xi;
        Drawable Z222 = l8c.Z(M322, l8c.u0(i1322, this.K0));
        j9c M422 = n9c.M(i1322);
        h8c h8cVar322 = this.K0;
        knaVar22.setBackground(Z222);
        n9c.j(knaVar22, Z222, M422, null, h8cVar322);
        frameLayout.addView(knaVar22, mgf.e(-1, -1, j38.D1));
        lna lnaVar22 = new lna(context, i10);
        lnaVar22.setWillNotDraw(false);
        frameLayout.addView(lnaVar22, mgf.e(-1, -1, j38.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(cn.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        lnaVar22.addView(textView222, mgf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(cn.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        lnaVar22.addView(textView322, mgf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        f81 f81Var22 = new f81(this.K0, context, true);
        this.i2 = f81Var22;
        f81Var22.f();
        X0(false);
        linearLayout2.addView(f81Var22, mgf.t(-1, 48, j38.D1, 10, 10, 10, 10));
        f81Var22.setOnClickListener(new q10(this, j, context, runnable, starGift, (byte) 3));
        au auVar22 = this.l1;
        this.I1 = true;
        auVar22.j1(true);
        this.o2.O(false);
        this.l1.g1(this.o2.H.size(), cn.M(200.0f));
        uo9 uo9Var22 = this.m1;
        int i1422 = this.v0;
        uo9Var22.setPadding(i1422, 0, i1422, cn.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
        this.m1.i(new mna(this));
        this.m1.setOnItemClickListener(new io9() { // from class: fna
            @Override // io9
            public final void d(int i15, View view2) {
                TL_stars.StarGift starGift2;
                nna nnaVar = nna.this;
                TL_stars.StarGift starGift3 = nnaVar.W1;
                boolean z7 = nnaVar.R1;
                zd2 zd2Var2 = nnaVar.e2;
                TLRPC.MessageAction messageAction = nnaVar.f2;
                fi7 fi7Var2 = nnaVar.g2;
                suc sucVar = nnaVar.o2;
                if (!nnaVar.I1) {
                    i15--;
                }
                htc G = sucVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !nnaVar.k2;
                        nnaVar.k2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        fi7Var2.o6();
                        zd2Var2.c0(fi7Var2, true);
                        nnaVar.o2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -nnaVar.p2;
                            nnaVar.p2 = i17;
                            cn.E3(i17, view2, null);
                            return;
                        }
                        boolean z9 = nnaVar.l2;
                        nnaVar.l2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        fi7Var2.o6();
                        zd2Var2.c0(fi7Var2, true);
                        nnaVar.o2.O(true);
                        nnaVar.X0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = nnaVar.m2;
                        nnaVar.m2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        v75 v75Var2 = v75Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = v75Var2.a();
                                long e3 = v75Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (v75Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = v75Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = v75Var2.a();
                                long e4 = v75Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (v75Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = v75Var2.g();
                            }
                        }
                        fi7Var2.o6();
                        zd2Var2.c0(fi7Var2, true);
                        nnaVar.o2.O(true);
                        nnaVar.X0(true);
                    }
                }
            }
        });
        this.n1.setTitle(F0());
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.S1, 0, true, new cna(this, (byte) 0), this.K0);
        this.o2 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override // k11
    public final CharSequence F0() {
        return xo6.M0(this.R1 ? 2131749805 : 2131749811, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (pq7.v1(this.S1).P1(this.T1) > 0) {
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

    public d61 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return d61.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.S1;
        pq7 v1 = pq7.v1(i);
        long j = this.T1;
        TLRPC.UserFull b2 = v1.b2(j);
        TLObject e2 = pq7.v1(i).e2(j);
        int i2 = 0;
        if (b2 != null && (e2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) e2;
            user.premium = true;
            pq7.v1(i).n4(user, true, false);
            j38.f(i).k(j38.G0, Long.valueOf(user.id), b2);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            hx5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            yx1 yx1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof yx1) {
                    yx1Var = (yx1) eVar2;
                    if (yx1Var.a() != j) {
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
            if (yx1Var == null || yx1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new yx1(yz6.i(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        i55 i55Var = this.X1;
        int i = this.S1;
        f81 f81Var = this.i2;
        if (i55Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            i55 i55Var2 = this.X1;
            if (g) {
                int i2 = i55Var2.d.auction_start_date - currentTime;
                f81Var.i(xo6.M0(2131750221, null), z, true);
                f81Var.g(xo6.a0(null, null, 2131750216, xo6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = i55Var2.f;
            if (tL_starGiftAuctionState == null) {
                f81Var.i(xo6.M0(2131750226, null), z, true);
                f81Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                f81Var.i(xo6.M0(2131750226, null), z, true);
                f81Var.g(xo6.a0(null, null, 2131750202, xo6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.W1;
        pr2[] pr2VarArr = this.q2;
        if (starGift != null) {
            long j = ygb.v(i, false).m().amount;
            long j2 = starGift.stars + (this.l2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.n2.getText()) ? 0L : this.d2);
            f81Var.i(djb.h1(false, xo6.H(',', this.R1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), pr2VarArr), z, true);
            if (!ygb.v(i, false).e || j2 <= j) {
                f81Var.g(null, z);
                return;
            } else {
                f81Var.g(xo6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        v75 v75Var = this.Y1;
        if (v75Var != null) {
            if (this.m2) {
                f81Var.i(djb.c1(xo6.a0(null, null, 2131749861, xo6.E(v75Var.g(), ',')), 1.0f, pr2VarArr), z, true);
                pr2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                f81Var.i(new SpannableStringBuilder(xo6.a0(null, null, 2131749862, v75Var.c())), z, true);
            }
            f81Var.g(charSequence, z);
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.E3) {
            X0(true);
            suc sucVar = this.o2;
            if (sucVar == null || this.Y1 == null) {
                return;
            }
            sucVar.O(true);
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        ina inaVar = this.n2;
        int emojiPadding = inaVar.b.getEmojiPadding();
        h04 h04Var = inaVar.b;
        if (emojiPadding > 0) {
            h04Var.m(true);
            return;
        }
        if (h04Var.w) {
            h04Var.l();
            return;
        }
        h04Var.u();
        if (this.X1 != null) {
            m55.c(this.S1).n(this.X1.b, this);
        }
        this.r2 = true;
        super.dismiss();
    }

    @Override // i01
    public final void i0() {
        this.m1.e0();
    }

    @Override // i01
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.h2;
            if (linearLayout != null) {
                int u0 = l8c.u0(l8c.b5, this.K0);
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
            hb5 hb5Var = this.s2;
            if (hb5Var != null) {
                hb5Var.a(l8c.u0(l8c.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.S1).b(this, j38.E3);
    }

    @Override // i01, android.app.Dialog
    public final void onBackPressed() {
        ina inaVar = this.n2;
        int emojiPadding = inaVar.b.getEmojiPadding();
        h04 h04Var = inaVar.b;
        if (emojiPadding > 0) {
            h04Var.m(true);
        } else if (h04Var.w) {
            h04Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.S1).n(this, j38.E3);
    }

    @Override // l55
    public final void q(i55 i55Var) {
        this.X1 = i55Var;
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        ina inaVar = this.n2;
        if (inaVar != null) {
            inaVar.b.v();
        }
        super.show();
    }
}
