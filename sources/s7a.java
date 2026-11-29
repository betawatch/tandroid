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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class s7a extends nz0 implements kp7, fx4 {
    public final boolean S1;
    public final int T1;
    public final long U1;
    public final boolean V1;
    public final boolean W1;
    public final TL_stars.StarGift X1;
    public cx4 Y1;
    public final iy4 Z1;
    public final String a2;
    public final Runnable b2;
    public final m7a c2;
    public final LinearLayout d2;
    public final long e2;
    public final dm1 f2;
    public final TLRPC.MessageAction g2;
    public final s67 h2;
    public final LinearLayout i2;
    public final c61 j2;
    public final FrameLayout k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public final n7a o2;
    public ncc p2;
    public int q2;
    public final do2[] r2;
    public boolean s2;
    public final h15 t2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s7a(Context context, int i, final TL_stars.StarGift starGift, final iy4 iy4Var, long j, Runnable runnable, final boolean z, final boolean z2) {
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
        this.m2 = false;
        this.n2 = false;
        this.q2 = -2;
        this.r2 = new do2[1];
        this.s2 = false;
        boolean z4 = j == aec.h(i).e();
        this.S1 = z4;
        this.N0 = (byte) 4;
        J();
        this.C1 = hm.L(4.0f);
        this.D1 = hm.L(-10.0f);
        if (z4) {
            this.l2 = true;
        }
        this.T1 = i;
        this.U1 = j;
        this.X1 = starGift;
        if (starGift == null || !starGift.auction) {
            f = 4.0f;
        } else {
            f = 4.0f;
            this.Y1 = gx4.c(i).l(starGift.id, this);
        }
        this.Z1 = iy4Var;
        this.b2 = runnable;
        this.V1 = z;
        this.W1 = z2;
        if (z) {
            this.m2 = true;
        } else if (z2) {
            this.m2 = false;
        }
        this.u1 = 0.2f;
        if (j >= 0) {
            j2 = 0;
            this.a2 = nec.l(ye7.t1(i).Y1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
            this.a2 = N0 == null ? "" : N0.title;
        }
        dm1 dm1Var = new dm1(this.J0, context, false);
        this.f2 = dm1Var;
        dm1Var.setDelegate(new l7a());
        m7a m7aVar = new m7a(this, context);
        this.c2 = m7aVar;
        Drawable d = ap8.d(null, i, j, brb.I.o());
        m7aVar.U(d);
        h15 h15Var = new h15();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof lj7) {
                lj7 lj7Var = (lj7) d;
                if (lj7Var.q < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = lj7Var.a;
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
            v0 = brb.v0(brb.h5, this.J0);
        }
        h15Var.a(v0);
        this.t2 = num2 == null ? h15Var : null;
        jm0 jm0Var = new jm0(h15Var, h15Var, h15Var);
        wqb wqbVar = this.J0;
        int i5 = brb.h5;
        jm0Var.q(new cm0(i5, wqbVar));
        jm0Var.s(hm.L(20.0f));
        jm0Var.r(hm.L(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d2 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (iy4Var != null) {
                if (iy4Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = iy4Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = iy4Var.a();
                    long e = iy4Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (iy4Var.h != null) {
                        i3 = i5;
                        tL_messageActionGiftCode.amount = (long) (Math.pow(10.0d, dj0.h().g(tL_messageActionGiftCode.currency) - 6) * e);
                    } else {
                        i3 = i5;
                    }
                    tL_messageActionGiftCode.flags |= 16;
                    tL_messageActionGiftCode.message = new TLRPC.TL_textWithEntities();
                    this.g2 = tL_messageActionGiftCode;
                    tL_messageActionGiftPremium = tL_messageActionGiftCode;
                } else {
                    z3 = z5;
                    i3 = i5;
                    if (iy4Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = iy4Var.d();
                        tL_messageActionGiftPremium2.currency = iy4Var.a();
                        long e2 = iy4Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (iy4Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, dj0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.g2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            qj4.k("SendGiftSheet with no star gift and no premium tier");
            throw null;
        }
        i2 = 6;
        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = new TLRPC.TL_messageActionStarGift();
        tL_messageActionStarGift.gift = starGift;
        tL_messageActionStarGift.flags |= 2;
        tL_messageActionStarGift.message = new TLRPC.TL_textWithEntities();
        tL_messageActionStarGift.convert_stars = starGift.convert_stars;
        tL_messageActionStarGift.forceIn = true;
        this.g2 = tL_messageActionStarGift;
        z3 = z4;
        i3 = i5;
        tL_messageActionGiftPremium = tL_messageActionStarGift;
        if (tL_messageActionGiftPremium instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) tL_messageActionGiftPremium;
            boolean z6 = this.m2;
            tL_messageActionStarGift2.can_upgrade = z6 || (z3 && starGift != null && starGift.can_upgrade);
            tL_messageActionStarGift2.upgrade_stars = (z3 || !z6) ? j2 : starGift.upgrade_stars;
            tL_messageActionStarGift2.convert_stars = z6 ? j2 : starGift.convert_stars;
        }
        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
        tL_messageService.id = 1;
        tL_messageService.dialog_id = j;
        tL_messageService.from_id = ye7.t1(i).z1(aec.h(i).e());
        tL_messageService.peer_id = ye7.t1(i).z1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long N1 = starGift != null ? ye7.t1(i).N1(j) : j2;
        this.e2 = N1;
        s67 s67Var = new s67(i, tL_messageService, false, false);
        this.h2 = s67Var;
        byte b = 1;
        dm1Var.j0(s67Var, true);
        linearLayout.addView(dm1Var, dve.t(-1, -1, op7.D1, 0, N1 > j2 ? 0 : 8, 0, 8));
        m7aVar.addView(linearLayout, dve.e(-1, -1, op7.D1));
        n7a n7aVar = new n7a(this, context, (rpa) this.b, nd6.M0(starGift != null ? 2131750047 : 2131750046, null), ye7.t1(i).m4.M1.f(), this.J0, jm0Var, i);
        this.o2 = n7aVar;
        uu3 uu3Var = n7aVar.b;
        uu3Var.getEditText().addTextChangedListener(new gj());
        uu3Var.R = true;
        n7aVar.setShowLimitWhenNear(50);
        this.K1 = uu3Var;
        n7aVar.setShowLimitOnFocus(true);
        n7aVar.setDivider(false);
        ke3 ke3Var = new ke3(n7aVar, (byte) 21);
        uu3Var.getEditText().setImeOptions(i2);
        uu3Var.getEditText().setOnEditorActionListener(new vy1(ke3Var, b));
        int i6 = this.u0;
        n7aVar.setPadding(i6, 0, i6, 0);
        o7a o7aVar = new o7a();
        o7aVar.C = false;
        o7aVar.m = false;
        o7aVar.n(350L);
        o7aVar.o(r53.h);
        o7aVar.D = (byte) 40;
        this.n1.setItemAnimator(o7aVar);
        this.p2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.i2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(brb.v0(i7, this.J0));
        int i8 = this.u0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.u0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, dve.e(-1, -2, 87));
        View view = new View(context);
        asb.h(brb.K5, this.J0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dve.z(-1.0f), dve.z(1.0f / hm.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int L = hm.L(6.0f);
        int i11 = brb.a7;
        Drawable b0 = brb.b0(L, brb.v0(i11, this.J0));
        wrb M = asb.M(i11);
        wqb wqbVar2 = this.J0;
        frameLayout.setBackground(b0);
        asb.j(frameLayout, b0, M, null, wqbVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.k2 = frameLayout2;
                frameLayout2.addView(frameLayout, dve.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                asb.h(i7, this.J0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(hm.o());
                int i12 = brb.G6;
                asb.X(textView, i12, this.J0);
                if (starGift != null) {
                    textView.setText(nd6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView l = um8.l(frameLayout, textView, dve.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l.setTextSize(1, 13.0f);
                l.setGravity(21);
                l.setTypeface(hm.o());
                asb.X(l, i12, this.J0);
                if (starGift != null) {
                    l.setText(nd6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(l, dve.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View p7aVar = new p7a(context, starGift, i10);
                int L2 = hm.L(6.0f);
                int i13 = brb.Fi;
                Drawable b02 = brb.b0(L2, brb.v0(i13, this.J0));
                wrb M2 = asb.M(i13);
                wqb wqbVar3 = this.J0;
                p7aVar.setBackground(b02);
                asb.j(p7aVar, b02, M2, null, wqbVar3);
                frameLayout.addView(p7aVar, dve.e(-1, -1, op7.D1));
                q7a q7aVar = new q7a(context, i10);
                q7aVar.setWillNotDraw(false);
                frameLayout.addView(q7aVar, dve.e(-1, -1, op7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(hm.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(nd6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                q7aVar.addView(textView2, dve.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(hm.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(nd6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                q7aVar.addView(textView3, dve.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                c61 c61Var = new c61(this.J0, context, true);
                this.j2 = c61Var;
                c61Var.f();
                c1(false);
                linearLayout2.addView(c61Var, dve.t(-1, 48, op7.D1, 10, 10, 10, 10));
                c61Var.setOnClickListener(new zz(this, j, context, runnable, starGift, (byte) 3));
                zs zsVar = this.m1;
                this.J1 = true;
                zsVar.j1(true);
                this.p2.O(false);
                this.m1.g1(this.p2.E.size(), hm.L(200.0f));
                u99 u99Var = this.n1;
                int i14 = this.u0;
                u99Var.setPadding(i14, 0, i14, hm.L(68 + ((starGift == null && starGift.limited && this.k2 == null) ? 40 : 0)));
                this.n1.i(new r7a(this));
                this.n1.setOnItemClickListener(new i99() { // from class: k7a
                    @Override // i99
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        s7a s7aVar = s7a.this;
                        TL_stars.StarGift starGift3 = s7aVar.X1;
                        boolean z7 = s7aVar.S1;
                        dm1 dm1Var2 = s7aVar.f2;
                        TLRPC.MessageAction messageAction = s7aVar.g2;
                        s67 s67Var2 = s7aVar.h2;
                        ncc nccVar = s7aVar.p2;
                        if (!s7aVar.J1) {
                            i15--;
                        }
                        ebc G = nccVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !s7aVar.l2;
                                s7aVar.l2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                s67Var2.Z5();
                                dm1Var2.j0(s67Var2, true);
                                s7aVar.p2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -s7aVar.q2;
                                    s7aVar.q2 = i17;
                                    hm.A3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = s7aVar.m2;
                                s7aVar.m2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                s67Var2.Z5();
                                dm1Var2.j0(s67Var2, true);
                                s7aVar.p2.O(true);
                                s7aVar.c1(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = s7aVar.n2;
                                s7aVar.n2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                iy4 iy4Var2 = iy4Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = iy4Var2.a();
                                        long e3 = iy4Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (iy4Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, dj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = iy4Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = iy4Var2.a();
                                        long e4 = iy4Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (iy4Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, dj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = iy4Var2.g();
                                    }
                                }
                                s67Var2.Z5();
                                dm1Var2.j0(s67Var2, true);
                                s7aVar.p2.O(true);
                                s7aVar.c1(true);
                            }
                        }
                    }
                });
                this.o1.setTitle(K0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, dve.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.k2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(hm.o());
                int i122 = brb.G6;
                asb.X(textView4, i122, this.J0);
                if (starGift != null) {
                }
                TextView l2 = um8.l(frameLayout, textView4, dve.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l2.setTextSize(1, 13.0f);
                l2.setGravity(21);
                l2.setTypeface(hm.o());
                asb.X(l2, i122, this.J0);
                if (starGift != null) {
                }
                frameLayout.addView(l2, dve.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View p7aVar2 = new p7a(context, starGift, i10);
                int L22 = hm.L(6.0f);
                int i132 = brb.Fi;
                Drawable b022 = brb.b0(L22, brb.v0(i132, this.J0));
                wrb M22 = asb.M(i132);
                wqb wqbVar32 = this.J0;
                p7aVar2.setBackground(b022);
                asb.j(p7aVar2, b022, M22, null, wqbVar32);
                frameLayout.addView(p7aVar2, dve.e(-1, -1, op7.D1));
                q7a q7aVar2 = new q7a(context, i10);
                q7aVar2.setWillNotDraw(false);
                frameLayout.addView(q7aVar2, dve.e(-1, -1, op7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(hm.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                q7aVar2.addView(textView22, dve.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(hm.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                q7aVar2.addView(textView32, dve.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                c61 c61Var2 = new c61(this.J0, context, true);
                this.j2 = c61Var2;
                c61Var2.f();
                c1(false);
                linearLayout2.addView(c61Var2, dve.t(-1, 48, op7.D1, 10, 10, 10, 10));
                c61Var2.setOnClickListener(new zz(this, j, context, runnable, starGift, (byte) 3));
                zs zsVar2 = this.m1;
                this.J1 = true;
                zsVar2.j1(true);
                this.p2.O(false);
                this.m1.g1(this.p2.E.size(), hm.L(200.0f));
                u99 u99Var2 = this.n1;
                int i142 = this.u0;
                u99Var2.setPadding(i142, 0, i142, hm.L(68 + ((starGift == null && starGift.limited && this.k2 == null) ? 40 : 0)));
                this.n1.i(new r7a(this));
                this.n1.setOnItemClickListener(new i99() { // from class: k7a
                    @Override // i99
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        s7a s7aVar = s7a.this;
                        TL_stars.StarGift starGift3 = s7aVar.X1;
                        boolean z7 = s7aVar.S1;
                        dm1 dm1Var2 = s7aVar.f2;
                        TLRPC.MessageAction messageAction = s7aVar.g2;
                        s67 s67Var2 = s7aVar.h2;
                        ncc nccVar = s7aVar.p2;
                        if (!s7aVar.J1) {
                            i15--;
                        }
                        ebc G = nccVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !s7aVar.l2;
                                s7aVar.l2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                s67Var2.Z5();
                                dm1Var2.j0(s67Var2, true);
                                s7aVar.p2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -s7aVar.q2;
                                    s7aVar.q2 = i17;
                                    hm.A3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = s7aVar.m2;
                                s7aVar.m2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                s67Var2.Z5();
                                dm1Var2.j0(s67Var2, true);
                                s7aVar.p2.O(true);
                                s7aVar.c1(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = s7aVar.n2;
                                s7aVar.n2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                iy4 iy4Var2 = iy4Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = iy4Var2.a();
                                        long e3 = iy4Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (iy4Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, dj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = iy4Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = iy4Var2.a();
                                        long e4 = iy4Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (iy4Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, dj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = iy4Var2.g();
                                    }
                                }
                                s67Var2.Z5();
                                dm1Var2.j0(s67Var2, true);
                                s7aVar.p2.O(true);
                                s7aVar.c1(true);
                            }
                        }
                    }
                });
                this.o1.setTitle(K0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, dve.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.k2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(hm.o());
        int i1222 = brb.G6;
        asb.X(textView42, i1222, this.J0);
        if (starGift != null) {
        }
        TextView l22 = um8.l(frameLayout, textView42, dve.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l22.setTextSize(1, 13.0f);
        l22.setGravity(21);
        l22.setTypeface(hm.o());
        asb.X(l22, i1222, this.J0);
        if (starGift != null) {
        }
        frameLayout.addView(l22, dve.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View p7aVar22 = new p7a(context, starGift, i10);
        int L222 = hm.L(6.0f);
        int i1322 = brb.Fi;
        Drawable b0222 = brb.b0(L222, brb.v0(i1322, this.J0));
        wrb M222 = asb.M(i1322);
        wqb wqbVar322 = this.J0;
        p7aVar22.setBackground(b0222);
        asb.j(p7aVar22, b0222, M222, null, wqbVar322);
        frameLayout.addView(p7aVar22, dve.e(-1, -1, op7.D1));
        q7a q7aVar22 = new q7a(context, i10);
        q7aVar22.setWillNotDraw(false);
        frameLayout.addView(q7aVar22, dve.e(-1, -1, op7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(hm.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        q7aVar22.addView(textView222, dve.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(hm.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        q7aVar22.addView(textView322, dve.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        c61 c61Var22 = new c61(this.J0, context, true);
        this.j2 = c61Var22;
        c61Var22.f();
        c1(false);
        linearLayout2.addView(c61Var22, dve.t(-1, 48, op7.D1, 10, 10, 10, 10));
        c61Var22.setOnClickListener(new zz(this, j, context, runnable, starGift, (byte) 3));
        zs zsVar22 = this.m1;
        this.J1 = true;
        zsVar22.j1(true);
        this.p2.O(false);
        this.m1.g1(this.p2.E.size(), hm.L(200.0f));
        u99 u99Var22 = this.n1;
        int i1422 = this.u0;
        u99Var22.setPadding(i1422, 0, i1422, hm.L(68 + ((starGift == null && starGift.limited && this.k2 == null) ? 40 : 0)));
        this.n1.i(new r7a(this));
        this.n1.setOnItemClickListener(new i99() { // from class: k7a
            @Override // i99
            public final void d(int i15, View view2) {
                TL_stars.StarGift starGift2;
                s7a s7aVar = s7a.this;
                TL_stars.StarGift starGift3 = s7aVar.X1;
                boolean z7 = s7aVar.S1;
                dm1 dm1Var2 = s7aVar.f2;
                TLRPC.MessageAction messageAction = s7aVar.g2;
                s67 s67Var2 = s7aVar.h2;
                ncc nccVar = s7aVar.p2;
                if (!s7aVar.J1) {
                    i15--;
                }
                ebc G = nccVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !s7aVar.l2;
                        s7aVar.l2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        s67Var2.Z5();
                        dm1Var2.j0(s67Var2, true);
                        s7aVar.p2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -s7aVar.q2;
                            s7aVar.q2 = i17;
                            hm.A3(i17, view2, null);
                            return;
                        }
                        boolean z9 = s7aVar.m2;
                        s7aVar.m2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        s67Var2.Z5();
                        dm1Var2.j0(s67Var2, true);
                        s7aVar.p2.O(true);
                        s7aVar.c1(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = s7aVar.n2;
                        s7aVar.n2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        iy4 iy4Var2 = iy4Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = iy4Var2.a();
                                long e3 = iy4Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (iy4Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, dj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = iy4Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = iy4Var2.a();
                                long e4 = iy4Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (iy4Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, dj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = iy4Var2.g();
                            }
                        }
                        s67Var2.Z5();
                        dm1Var2.j0(s67Var2, true);
                        s7aVar.p2.O(true);
                        s7aVar.c1(true);
                    }
                }
            }
        });
        this.o1.setTitle(K0());
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.T1, 0, true, new h7a(this, (byte) 0), this.J0);
        this.p2 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override // nz0
    public final CharSequence K0() {
        return nd6.M0(this.S1 ? 2131749852 : 2131749858, null);
    }

    public final TLRPC.TL_textWithEntities Z0() {
        if (ye7.t1(this.T1).N1(this.U1) > 0) {
            return null;
        }
        TLRPC.MessageAction messageAction = this.g2;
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

    public d41 a1() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return d41.b0(S);
    }

    public final void b1(boolean z) {
        int i = this.T1;
        ye7 t1 = ye7.t1(i);
        long j = this.U1;
        TLRPC.UserFull Z1 = t1.Z1(j);
        TLObject c2 = ye7.t1(i).c2(j);
        int i2 = 0;
        if (Z1 != null && (c2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) c2;
            user.premium = true;
            ye7.t1(i).j4(user, true, false);
            op7.f(i).k(op7.E0, Long.valueOf(user.id), Z1);
        }
        e eVar = this.r1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            qm5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            zv1 zv1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof zv1) {
                    zv1Var = (zv1) eVar2;
                    if (zv1Var.a() != j) {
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
            if (zv1Var == null || zv1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new zv1(ow6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void c1(boolean z) {
        CharSequence charSequence;
        cx4 cx4Var = this.Y1;
        int i = this.T1;
        c61 c61Var = this.j2;
        if (cx4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.Y1.g(currentTime);
            cx4 cx4Var2 = this.Y1;
            if (g) {
                int i2 = cx4Var2.d.auction_start_date - currentTime;
                c61Var.i(nd6.M0(2131750269, null), z, true);
                c61Var.g(nd6.a0(null, null, 2131750264, nd6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cx4Var2.f;
            if (tL_starGiftAuctionState == null) {
                c61Var.i(nd6.M0(2131750274, null), z, true);
                c61Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                c61Var.i(nd6.M0(2131750274, null), z, true);
                c61Var.g(nd6.a0(null, null, 2131750250, nd6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.X1;
        do2[] do2VarArr = this.r2;
        if (starGift != null) {
            long j = e0b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.m2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.o2.getText()) ? 0L : this.e2);
            c61Var.i(h2b.Z0(false, nd6.H(',', this.S1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), do2VarArr), z, true);
            if (!e0b.v(i, false).e || j2 <= j) {
                c61Var.g(null, z);
                return;
            } else {
                c61Var.g(nd6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        iy4 iy4Var = this.Z1;
        if (iy4Var != null) {
            if (this.n2) {
                c61Var.i(h2b.U0(nd6.a0(null, null, 2131749908, nd6.E(iy4Var.g(), ',')), 1.0f, do2VarArr), z, true);
                do2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                c61Var.i(new SpannableStringBuilder(nd6.a0(null, null, 2131749909, iy4Var.c())), z, true);
            }
            c61Var.g(charSequence, z);
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.z3) {
            c1(true);
            ncc nccVar = this.p2;
            if (nccVar == null || this.Z1 == null) {
                return;
            }
            nccVar.O(true);
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        n7a n7aVar = this.o2;
        int emojiPadding = n7aVar.b.getEmojiPadding();
        uu3 uu3Var = n7aVar.b;
        if (emojiPadding > 0) {
            uu3Var.k(true);
            return;
        }
        if (uu3Var.w) {
            uu3Var.d();
            return;
        }
        uu3Var.r();
        if (this.Y1 != null) {
            gx4.c(this.T1).n(this.Y1.b, this);
        }
        this.s2 = true;
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.T1).b(this, op7.z3);
    }

    @Override // my0, android.app.Dialog
    public final void onBackPressed() {
        n7a n7aVar = this.o2;
        int emojiPadding = n7aVar.b.getEmojiPadding();
        uu3 uu3Var = n7aVar.b;
        if (emojiPadding > 0) {
            uu3Var.k(true);
        } else if (uu3Var.w) {
            uu3Var.d();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.T1).n(this, op7.z3);
    }

    @Override // fx4
    public final void q(cx4 cx4Var) {
        this.Y1 = cx4Var;
    }

    @Override // my0
    public final void q0() {
        try {
            super.q0();
            LinearLayout linearLayout = this.i2;
            if (linearLayout != null) {
                int v0 = brb.v0(brb.h5, this.J0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != v0) {
                        colorDrawable.setColor(v0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(v0);
                    int i = this.u0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            h15 h15Var = this.t2;
            if (h15Var != null) {
                h15Var.a(brb.v0(brb.h5, this.J0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // my0, android.app.Dialog
    public final void show() {
        n7a n7aVar = this.o2;
        if (n7aVar != null) {
            n7aVar.b.s();
        }
        super.show();
    }

    @Override // my0
    public final void w() {
        this.n1.c0();
    }
}
