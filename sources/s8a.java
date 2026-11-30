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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class s8a extends oy0 implements hq7, fx4 {
    public final boolean S1;
    public final int T1;
    public final long U1;
    public final boolean V1;
    public final boolean W1;
    public final TL_stars.StarGift X1;
    public cx4 Y1;
    public final hy4 Z1;
    public final String a2;
    public final Runnable b2;
    public final m8a c2;
    public final LinearLayout d2;
    public final long e2;
    public final fl1 f2;
    public final TLRPC.MessageAction g2;
    public final a77 h2;
    public final LinearLayout i2;
    public final d51 j2;
    public final FrameLayout k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public final n8a o2;
    public jdc p2;
    public int q2;
    public final gn2[] r2;
    public boolean s2;
    public final g15 t2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s8a(Context context, int i, final TL_stars.StarGift starGift, final hy4 hy4Var, long j, Runnable runnable, final boolean z, final boolean z2) {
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
        this.r2 = new gn2[1];
        this.s2 = false;
        boolean z4 = j == wec.h(i).e();
        this.S1 = z4;
        this.N0 = (byte) 4;
        J();
        this.C1 = hl.M(4.0f);
        this.D1 = hl.M(-10.0f);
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
        this.Z1 = hy4Var;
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
            this.a2 = jfc.l(ef7.s1(i).X1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
            this.a2 = M0 == null ? "" : M0.title;
        }
        fl1 fl1Var = new fl1(this.J0, context, false);
        this.f2 = fl1Var;
        fl1Var.setDelegate(new l8a());
        m8a m8aVar = new m8a(this, context);
        this.c2 = m8aVar;
        Drawable d = zp8.d(null, i, j, xrb.I.o());
        m8aVar.U(d);
        g15 g15Var = new g15();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof sj7) {
                sj7 sj7Var = (sj7) d;
                if (sj7Var.q < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = sj7Var.a;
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
            v0 = xrb.v0(xrb.h5, this.J0);
        }
        g15Var.a(v0);
        this.t2 = num2 == null ? g15Var : null;
        jl0 jl0Var = new jl0(g15Var, g15Var, g15Var);
        trb trbVar = this.J0;
        int i5 = xrb.h5;
        jl0Var.q(new cl0(i5, trbVar));
        jl0Var.s(hl.M(20.0f));
        jl0Var.r(hl.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d2 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (hy4Var != null) {
                if (hy4Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = hy4Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = hy4Var.a();
                    long e = hy4Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (hy4Var.h != null) {
                        i3 = i5;
                        tL_messageActionGiftCode.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftCode.currency) - 6) * e);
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
                    if (hy4Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = hy4Var.d();
                        tL_messageActionGiftPremium2.currency = hy4Var.a();
                        long e2 = hy4Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (hy4Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.g2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            oj4.i("SendGiftSheet with no star gift and no premium tier");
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
        tL_messageService.from_id = ef7.s1(i).y1(wec.h(i).e());
        tL_messageService.peer_id = ef7.s1(i).y1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long M1 = starGift != null ? ef7.s1(i).M1(j) : j2;
        this.e2 = M1;
        a77 a77Var = new a77(i, tL_messageService, false, false);
        this.h2 = a77Var;
        byte b = 1;
        fl1Var.j0(a77Var, true);
        linearLayout.addView(fl1Var, rwe.t(-1, -1, lq7.D1, 0, M1 > j2 ? 0 : 8, 0, 8));
        m8aVar.addView(linearLayout, rwe.e(-1, -1, lq7.D1));
        n8a n8aVar = new n8a(this, context, (rqa) this.b, xd6.M0(starGift != null ? 2131750071 : 2131750070, null), ef7.s1(i).l4.N1.f(), this.J0, jl0Var, i);
        this.o2 = n8aVar;
        zt3 zt3Var = n8aVar.b;
        zt3Var.getEditText().addTextChangedListener(new gi());
        zt3Var.R = true;
        n8aVar.setShowLimitWhenNear(50);
        this.K1 = zt3Var;
        n8aVar.setShowLimitOnFocus(true);
        n8aVar.setDivider(false);
        lh3 lh3Var = new lh3(n8aVar, (byte) 19);
        zt3Var.getEditText().setImeOptions(i2);
        zt3Var.getEditText().setOnEditorActionListener(new yx1(lh3Var, b));
        int i6 = this.u0;
        n8aVar.setPadding(i6, 0, i6, 0);
        o8a o8aVar = new o8a();
        o8aVar.C = false;
        o8aVar.m = false;
        o8aVar.n(350L);
        o8aVar.o(v43.h);
        o8aVar.D = (byte) 40;
        this.n1.setItemAnimator(o8aVar);
        this.p2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.i2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(xrb.v0(i7, this.J0));
        int i8 = this.u0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.u0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, rwe.e(-1, -2, 87));
        View view = new View(context);
        vsb.h(xrb.K5, this.J0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(rwe.z(-1.0f), rwe.z(1.0f / hl.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = hl.M(6.0f);
        int i11 = xrb.a7;
        Drawable b0 = xrb.b0(M, xrb.v0(i11, this.J0));
        rsb M2 = vsb.M(i11);
        trb trbVar2 = this.J0;
        frameLayout.setBackground(b0);
        vsb.j(frameLayout, b0, M2, null, trbVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.k2 = frameLayout2;
                frameLayout2.addView(frameLayout, rwe.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                vsb.h(i7, this.J0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(hl.o());
                int i12 = xrb.G6;
                vsb.X(textView, i12, this.J0);
                if (starGift != null) {
                    textView.setText(xd6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView l = tn8.l(frameLayout, textView, rwe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l.setTextSize(1, 13.0f);
                l.setGravity(21);
                l.setTypeface(hl.o());
                vsb.X(l, i12, this.J0);
                if (starGift != null) {
                    l.setText(xd6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(l, rwe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View p8aVar = new p8a(context, starGift, i10);
                int M3 = hl.M(6.0f);
                int i13 = xrb.Fi;
                Drawable b02 = xrb.b0(M3, xrb.v0(i13, this.J0));
                rsb M4 = vsb.M(i13);
                trb trbVar3 = this.J0;
                p8aVar.setBackground(b02);
                vsb.j(p8aVar, b02, M4, null, trbVar3);
                frameLayout.addView(p8aVar, rwe.e(-1, -1, lq7.D1));
                q8a q8aVar = new q8a(context, i10);
                q8aVar.setWillNotDraw(false);
                frameLayout.addView(q8aVar, rwe.e(-1, -1, lq7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(hl.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(xd6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                q8aVar.addView(textView2, rwe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(hl.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(xd6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                q8aVar.addView(textView3, rwe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                d51 d51Var = new d51(this.J0, context, true);
                this.j2 = d51Var;
                d51Var.f();
                c1(false);
                linearLayout2.addView(d51Var, rwe.t(-1, 48, lq7.D1, 10, 10, 10, 10));
                d51Var.setOnClickListener(new zy(this, j, context, runnable, starGift, (byte) 3));
                zr zrVar = this.m1;
                this.J1 = true;
                zrVar.j1(true);
                this.p2.O(false);
                this.m1.g1(this.p2.E.size(), hl.M(200.0f));
                ra9 ra9Var = this.n1;
                int i14 = this.u0;
                ra9Var.setPadding(i14, 0, i14, hl.M(68 + ((starGift == null && starGift.limited && this.k2 == null) ? 40 : 0)));
                this.n1.i(new r8a(this));
                this.n1.setOnItemClickListener(new fa9() { // from class: k8a
                    @Override // fa9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        s8a s8aVar = s8a.this;
                        TL_stars.StarGift starGift3 = s8aVar.X1;
                        boolean z7 = s8aVar.S1;
                        fl1 fl1Var2 = s8aVar.f2;
                        TLRPC.MessageAction messageAction = s8aVar.g2;
                        a77 a77Var2 = s8aVar.h2;
                        jdc jdcVar = s8aVar.p2;
                        if (!s8aVar.J1) {
                            i15--;
                        }
                        acc G = jdcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !s8aVar.l2;
                                s8aVar.l2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                a77Var2.Z5();
                                fl1Var2.j0(a77Var2, true);
                                s8aVar.p2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -s8aVar.q2;
                                    s8aVar.q2 = i17;
                                    hl.B3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = s8aVar.m2;
                                s8aVar.m2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                a77Var2.Z5();
                                fl1Var2.j0(a77Var2, true);
                                s8aVar.p2.O(true);
                                s8aVar.c1(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = s8aVar.n2;
                                s8aVar.n2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                hy4 hy4Var2 = hy4Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = hy4Var2.a();
                                        long e3 = hy4Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (hy4Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = hy4Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = hy4Var2.a();
                                        long e4 = hy4Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (hy4Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = hy4Var2.g();
                                    }
                                }
                                a77Var2.Z5();
                                fl1Var2.j0(a77Var2, true);
                                s8aVar.p2.O(true);
                                s8aVar.c1(true);
                            }
                        }
                    }
                });
                this.o1.setTitle(K0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, rwe.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.k2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(hl.o());
                int i122 = xrb.G6;
                vsb.X(textView4, i122, this.J0);
                if (starGift != null) {
                }
                TextView l2 = tn8.l(frameLayout, textView4, rwe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l2.setTextSize(1, 13.0f);
                l2.setGravity(21);
                l2.setTypeface(hl.o());
                vsb.X(l2, i122, this.J0);
                if (starGift != null) {
                }
                frameLayout.addView(l2, rwe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View p8aVar2 = new p8a(context, starGift, i10);
                int M32 = hl.M(6.0f);
                int i132 = xrb.Fi;
                Drawable b022 = xrb.b0(M32, xrb.v0(i132, this.J0));
                rsb M42 = vsb.M(i132);
                trb trbVar32 = this.J0;
                p8aVar2.setBackground(b022);
                vsb.j(p8aVar2, b022, M42, null, trbVar32);
                frameLayout.addView(p8aVar2, rwe.e(-1, -1, lq7.D1));
                q8a q8aVar2 = new q8a(context, i10);
                q8aVar2.setWillNotDraw(false);
                frameLayout.addView(q8aVar2, rwe.e(-1, -1, lq7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(hl.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                q8aVar2.addView(textView22, rwe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(hl.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                q8aVar2.addView(textView32, rwe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                d51 d51Var2 = new d51(this.J0, context, true);
                this.j2 = d51Var2;
                d51Var2.f();
                c1(false);
                linearLayout2.addView(d51Var2, rwe.t(-1, 48, lq7.D1, 10, 10, 10, 10));
                d51Var2.setOnClickListener(new zy(this, j, context, runnable, starGift, (byte) 3));
                zr zrVar2 = this.m1;
                this.J1 = true;
                zrVar2.j1(true);
                this.p2.O(false);
                this.m1.g1(this.p2.E.size(), hl.M(200.0f));
                ra9 ra9Var2 = this.n1;
                int i142 = this.u0;
                ra9Var2.setPadding(i142, 0, i142, hl.M(68 + ((starGift == null && starGift.limited && this.k2 == null) ? 40 : 0)));
                this.n1.i(new r8a(this));
                this.n1.setOnItemClickListener(new fa9() { // from class: k8a
                    @Override // fa9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        s8a s8aVar = s8a.this;
                        TL_stars.StarGift starGift3 = s8aVar.X1;
                        boolean z7 = s8aVar.S1;
                        fl1 fl1Var2 = s8aVar.f2;
                        TLRPC.MessageAction messageAction = s8aVar.g2;
                        a77 a77Var2 = s8aVar.h2;
                        jdc jdcVar = s8aVar.p2;
                        if (!s8aVar.J1) {
                            i15--;
                        }
                        acc G = jdcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !s8aVar.l2;
                                s8aVar.l2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                a77Var2.Z5();
                                fl1Var2.j0(a77Var2, true);
                                s8aVar.p2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -s8aVar.q2;
                                    s8aVar.q2 = i17;
                                    hl.B3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = s8aVar.m2;
                                s8aVar.m2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                a77Var2.Z5();
                                fl1Var2.j0(a77Var2, true);
                                s8aVar.p2.O(true);
                                s8aVar.c1(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = s8aVar.n2;
                                s8aVar.n2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                hy4 hy4Var2 = hy4Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = hy4Var2.a();
                                        long e3 = hy4Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (hy4Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = hy4Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = hy4Var2.a();
                                        long e4 = hy4Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (hy4Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = hy4Var2.g();
                                    }
                                }
                                a77Var2.Z5();
                                fl1Var2.j0(a77Var2, true);
                                s8aVar.p2.O(true);
                                s8aVar.c1(true);
                            }
                        }
                    }
                });
                this.o1.setTitle(K0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, rwe.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.k2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(hl.o());
        int i1222 = xrb.G6;
        vsb.X(textView42, i1222, this.J0);
        if (starGift != null) {
        }
        TextView l22 = tn8.l(frameLayout, textView42, rwe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l22.setTextSize(1, 13.0f);
        l22.setGravity(21);
        l22.setTypeface(hl.o());
        vsb.X(l22, i1222, this.J0);
        if (starGift != null) {
        }
        frameLayout.addView(l22, rwe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View p8aVar22 = new p8a(context, starGift, i10);
        int M322 = hl.M(6.0f);
        int i1322 = xrb.Fi;
        Drawable b0222 = xrb.b0(M322, xrb.v0(i1322, this.J0));
        rsb M422 = vsb.M(i1322);
        trb trbVar322 = this.J0;
        p8aVar22.setBackground(b0222);
        vsb.j(p8aVar22, b0222, M422, null, trbVar322);
        frameLayout.addView(p8aVar22, rwe.e(-1, -1, lq7.D1));
        q8a q8aVar22 = new q8a(context, i10);
        q8aVar22.setWillNotDraw(false);
        frameLayout.addView(q8aVar22, rwe.e(-1, -1, lq7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(hl.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        q8aVar22.addView(textView222, rwe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(hl.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        q8aVar22.addView(textView322, rwe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        d51 d51Var22 = new d51(this.J0, context, true);
        this.j2 = d51Var22;
        d51Var22.f();
        c1(false);
        linearLayout2.addView(d51Var22, rwe.t(-1, 48, lq7.D1, 10, 10, 10, 10));
        d51Var22.setOnClickListener(new zy(this, j, context, runnable, starGift, (byte) 3));
        zr zrVar22 = this.m1;
        this.J1 = true;
        zrVar22.j1(true);
        this.p2.O(false);
        this.m1.g1(this.p2.E.size(), hl.M(200.0f));
        ra9 ra9Var22 = this.n1;
        int i1422 = this.u0;
        ra9Var22.setPadding(i1422, 0, i1422, hl.M(68 + ((starGift == null && starGift.limited && this.k2 == null) ? 40 : 0)));
        this.n1.i(new r8a(this));
        this.n1.setOnItemClickListener(new fa9() { // from class: k8a
            @Override // fa9
            public final void d(int i15, View view2) {
                TL_stars.StarGift starGift2;
                s8a s8aVar = s8a.this;
                TL_stars.StarGift starGift3 = s8aVar.X1;
                boolean z7 = s8aVar.S1;
                fl1 fl1Var2 = s8aVar.f2;
                TLRPC.MessageAction messageAction = s8aVar.g2;
                a77 a77Var2 = s8aVar.h2;
                jdc jdcVar = s8aVar.p2;
                if (!s8aVar.J1) {
                    i15--;
                }
                acc G = jdcVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !s8aVar.l2;
                        s8aVar.l2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        a77Var2.Z5();
                        fl1Var2.j0(a77Var2, true);
                        s8aVar.p2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -s8aVar.q2;
                            s8aVar.q2 = i17;
                            hl.B3(i17, view2, null);
                            return;
                        }
                        boolean z9 = s8aVar.m2;
                        s8aVar.m2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        a77Var2.Z5();
                        fl1Var2.j0(a77Var2, true);
                        s8aVar.p2.O(true);
                        s8aVar.c1(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = s8aVar.n2;
                        s8aVar.n2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        hy4 hy4Var2 = hy4Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = hy4Var2.a();
                                long e3 = hy4Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (hy4Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = hy4Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = hy4Var2.a();
                                long e4 = hy4Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (hy4Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = hy4Var2.g();
                            }
                        }
                        a77Var2.Z5();
                        fl1Var2.j0(a77Var2, true);
                        s8aVar.p2.O(true);
                        s8aVar.c1(true);
                    }
                }
            }
        });
        this.o1.setTitle(K0());
    }

    @Override // oy0
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.T1, 0, true, new h8a(this, (byte) 0), this.J0);
        this.p2 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return xd6.M0(this.S1 ? 2131749876 : 2131749882, null);
    }

    public final TLRPC.TL_textWithEntities Z0() {
        if (ef7.s1(this.T1).M1(this.U1) > 0) {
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

    public e31 a1() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return e31.b0(S);
    }

    public final void b1(boolean z) {
        int i = this.T1;
        ef7 s1 = ef7.s1(i);
        long j = this.U1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = ef7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            ef7.s1(i).i4(user, true, false);
            lq7.f(i).k(lq7.E0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.r1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            zm5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            cv1 cv1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof cv1) {
                    cv1Var = (cv1) eVar2;
                    if (cv1Var.a() != j) {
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
            if (cv1Var == null || cv1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new cv1(uv6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void c1(boolean z) {
        CharSequence charSequence;
        cx4 cx4Var = this.Y1;
        int i = this.T1;
        d51 d51Var = this.j2;
        if (cx4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.Y1.g(currentTime);
            cx4 cx4Var2 = this.Y1;
            if (g) {
                int i2 = cx4Var2.d.auction_start_date - currentTime;
                d51Var.i(xd6.M0(2131750293, null), z, true);
                d51Var.g(xd6.a0(null, null, 2131750288, xd6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cx4Var2.f;
            if (tL_starGiftAuctionState == null) {
                d51Var.i(xd6.M0(2131750298, null), z, true);
                d51Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                d51Var.i(xd6.M0(2131750298, null), z, true);
                d51Var.g(xd6.a0(null, null, 2131750274, xd6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.X1;
        gn2[] gn2VarArr = this.r2;
        if (starGift != null) {
            long j = e1b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.m2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.o2.getText()) ? 0L : this.e2);
            d51Var.i(h3b.Y0(false, xd6.H(',', this.S1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), gn2VarArr), z, true);
            if (!e1b.v(i, false).e || j2 <= j) {
                d51Var.g(null, z);
                return;
            } else {
                d51Var.g(xd6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        hy4 hy4Var = this.Z1;
        if (hy4Var != null) {
            if (this.n2) {
                d51Var.i(h3b.T0(xd6.a0(null, null, 2131749932, xd6.E(hy4Var.g(), ',')), 1.0f, gn2VarArr), z, true);
                gn2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                d51Var.i(new SpannableStringBuilder(xd6.a0(null, null, 2131749933, hy4Var.c())), z, true);
            }
            d51Var.g(charSequence, z);
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.z3) {
            c1(true);
            jdc jdcVar = this.p2;
            if (jdcVar == null || this.Z1 == null) {
                return;
            }
            jdcVar.O(true);
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        n8a n8aVar = this.o2;
        int emojiPadding = n8aVar.b.getEmojiPadding();
        zt3 zt3Var = n8aVar.b;
        if (emojiPadding > 0) {
            zt3Var.k(true);
            return;
        }
        if (zt3Var.w) {
            zt3Var.d();
            return;
        }
        zt3Var.r();
        if (this.Y1 != null) {
            gx4.c(this.T1).n(this.Y1.b, this);
        }
        this.s2 = true;
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.T1).b(this, lq7.z3);
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        n8a n8aVar = this.o2;
        int emojiPadding = n8aVar.b.getEmojiPadding();
        zt3 zt3Var = n8aVar.b;
        if (emojiPadding > 0) {
            zt3Var.k(true);
        } else if (zt3Var.w) {
            zt3Var.d();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.T1).n(this, lq7.z3);
    }

    @Override // fx4
    public final void q(cx4 cx4Var) {
        this.Y1 = cx4Var;
    }

    @Override // nx0
    public final void q0() {
        try {
            super.q0();
            LinearLayout linearLayout = this.i2;
            if (linearLayout != null) {
                int v0 = xrb.v0(xrb.h5, this.J0);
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
            g15 g15Var = this.t2;
            if (g15Var != null) {
                g15Var.a(xrb.v0(xrb.h5, this.J0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        n8a n8aVar = this.o2;
        if (n8aVar != null) {
            n8aVar.b.s();
        }
        super.show();
    }

    @Override // nx0
    public final void w() {
        this.n1.c0();
    }
}
