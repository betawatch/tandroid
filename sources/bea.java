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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class bea extends wz0 implements qv7, g05 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public d05 U1;
    public final k25 V1;
    public final String W1;
    public final Runnable X1;
    public final vda Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final vb2 b2;
    public final TLRPC.MessageAction c2;
    public final db7 d2;
    public final LinearLayout e2;
    public final o61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final wda k2;
    public vjc l2;
    public int m2;
    public final ip2[] n2;
    public boolean o2;
    public final l55 p2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bea(Context context, int i, final TL_stars.StarGift starGift, final k25 k25Var, long j, Runnable runnable, final boolean z, final boolean z2) {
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
        this.i2 = false;
        this.j2 = false;
        this.m2 = -2;
        this.n2 = new ip2[1];
        this.o2 = false;
        boolean z4 = j == ilc.h(i).e();
        this.O1 = z4;
        this.L0 = (byte) 4;
        G();
        this.y1 = bm.M(4.0f);
        this.z1 = bm.M(-10.0f);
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
            this.U1 = h05.c(i).l(starGift.id, this);
        }
        this.V1 = k25Var;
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
            this.W1 = wlc.l(oj7.s1(i).X1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-j));
            this.W1 = M0 == null ? "" : M0.title;
        }
        vb2 vb2Var = new vb2(this.H0, context, false);
        this.b2 = vb2Var;
        vb2Var.setDelegate(new uda());
        vda vdaVar = new vda(this, context);
        this.Y1 = vdaVar;
        Drawable d = mv8.d(null, i, j, gyb.I.o());
        vdaVar.P(d);
        l55 l55Var = new l55();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof ao7) {
                ao7 ao7Var = (ao7) d;
                if (ao7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = ao7Var.a;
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
            u0 = gyb.u0(gyb.b5, this.H0);
        }
        l55Var.a(u0);
        this.p2 = num2 == null ? l55Var : null;
        rm0 rm0Var = new rm0(l55Var, l55Var, l55Var);
        cyb cybVar = this.H0;
        int i5 = gyb.b5;
        rm0Var.q(new km0(i5, cybVar));
        rm0Var.s(bm.M(20.0f));
        rm0Var.r(bm.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z1 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (k25Var != null) {
                if (k25Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = k25Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = k25Var.a();
                    long e = k25Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (k25Var.h != null) {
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
                    if (k25Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = k25Var.d();
                        tL_messageActionGiftPremium2.currency = k25Var.a();
                        long e2 = k25Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (k25Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.c2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            lm4.j("SendGiftSheet with no star gift and no premium tier");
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
        tL_messageService.from_id = oj7.s1(i).y1(ilc.h(i).e());
        tL_messageService.peer_id = oj7.s1(i).y1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long M1 = starGift != null ? oj7.s1(i).M1(j) : j2;
        this.a2 = M1;
        db7 db7Var = new db7(i, tL_messageService, false, false);
        this.d2 = db7Var;
        byte b = 1;
        vb2Var.e0(db7Var, true);
        linearLayout.addView(vb2Var, l3f.t(-1, -1, uv7.D1, 0, M1 > j2 ? 0 : 8, 0, 8));
        vdaVar.addView(linearLayout, l3f.e(-1, -1, uv7.D1));
        wda wdaVar = new wda(this, context, (pwa) this.b, ki6.M0(starGift != null ? 2131750069 : 2131750068, null), oj7.s1(i).n4.N1.f(), this.H0, rm0Var, i);
        this.k2 = wdaVar;
        mw3 mw3Var = wdaVar.b;
        mw3Var.getEditText().addTextChangedListener(new aj());
        mw3Var.U = true;
        wdaVar.setShowLimitWhenNear(50);
        this.G1 = mw3Var;
        wdaVar.setShowLimitOnFocus(true);
        wdaVar.setDivider(false);
        xf3 xf3Var = new xf3(wdaVar, (byte) 20);
        mw3Var.getEditText().setImeOptions(i2);
        mw3Var.getEditText().setOnEditorActionListener(new cz1(xf3Var, b));
        int i6 = this.s0;
        wdaVar.setPadding(i6, 0, i6, 0);
        xda xdaVar = new xda();
        xdaVar.C = false;
        xdaVar.m = false;
        xdaVar.n(350L);
        xdaVar.o(f73.h);
        xdaVar.D = (byte) 40;
        this.j1.setItemAnimator(xdaVar);
        this.l2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(gyb.u0(i7, this.H0));
        int i8 = this.s0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.s0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, l3f.e(-1, -2, 87));
        View view = new View(context);
        izb.h(gyb.E5, this.H0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(l3f.z(-1.0f), l3f.z(1.0f / bm.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(6.0f);
        int i11 = gyb.U6;
        Drawable Y = gyb.Y(M, gyb.u0(i11, this.H0));
        ezb M2 = izb.M(i11);
        cyb cybVar2 = this.H0;
        frameLayout.setBackground(Y);
        izb.j(frameLayout, Y, M2, null, cybVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.g2 = frameLayout2;
                frameLayout2.addView(frameLayout, l3f.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                izb.h(i7, this.H0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(bm.o());
                int i12 = gyb.A6;
                izb.X(textView, i12, this.H0);
                if (starGift != null) {
                    textView.setText(ki6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView l = ft8.l(frameLayout, textView, l3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l.setTextSize(1, 13.0f);
                l.setGravity(21);
                l.setTypeface(bm.o());
                izb.X(l, i12, this.H0);
                if (starGift != null) {
                    l.setText(ki6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(l, l3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View ydaVar = new yda(context, starGift, i10);
                int M3 = bm.M(6.0f);
                int i13 = gyb.xi;
                Drawable Y2 = gyb.Y(M3, gyb.u0(i13, this.H0));
                ezb M4 = izb.M(i13);
                cyb cybVar3 = this.H0;
                ydaVar.setBackground(Y2);
                izb.j(ydaVar, Y2, M4, null, cybVar3);
                frameLayout.addView(ydaVar, l3f.e(-1, -1, uv7.D1));
                zda zdaVar = new zda(context, i10);
                zdaVar.setWillNotDraw(false);
                frameLayout.addView(zdaVar, l3f.e(-1, -1, uv7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(bm.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(ki6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                zdaVar.addView(textView2, l3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(bm.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(ki6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                zdaVar.addView(textView3, l3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                o61 o61Var = new o61(this.H0, context, true);
                this.f2 = o61Var;
                o61Var.f();
                W0(false);
                linearLayout2.addView(o61Var, l3f.t(-1, 48, uv7.D1, 10, 10, 10, 10));
                o61Var.setOnClickListener(new k00(this, j, context, runnable, starGift, (byte) 3));
                ys ysVar = this.i1;
                this.F1 = true;
                ysVar.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), bm.M(200.0f));
                gg9 gg9Var = this.j1;
                int i14 = this.s0;
                gg9Var.setPadding(i14, 0, i14, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new aea(this));
                this.j1.setOnItemClickListener(new uf9() { // from class: tda
                    @Override // uf9
                    public final void c(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        bea beaVar = bea.this;
                        TL_stars.StarGift starGift3 = beaVar.T1;
                        boolean z7 = beaVar.O1;
                        vb2 vb2Var2 = beaVar.b2;
                        TLRPC.MessageAction messageAction = beaVar.c2;
                        db7 db7Var2 = beaVar.d2;
                        vjc vjcVar = beaVar.l2;
                        if (!beaVar.F1) {
                            i15--;
                        }
                        kic G = vjcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !beaVar.h2;
                                beaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                db7Var2.e6();
                                vb2Var2.e0(db7Var2, true);
                                beaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -beaVar.m2;
                                    beaVar.m2 = i17;
                                    bm.D3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = beaVar.i2;
                                beaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                db7Var2.e6();
                                vb2Var2.e0(db7Var2, true);
                                beaVar.l2.O(true);
                                beaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = beaVar.j2;
                                beaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                k25 k25Var2 = k25Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = k25Var2.a();
                                        long e3 = k25Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (k25Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = k25Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = k25Var2.a();
                                        long e4 = k25Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (k25Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = k25Var2.g();
                                    }
                                }
                                db7Var2.e6();
                                vb2Var2.e0(db7Var2, true);
                                beaVar.l2.O(true);
                                beaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, l3f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.g2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(bm.o());
                int i122 = gyb.A6;
                izb.X(textView4, i122, this.H0);
                if (starGift != null) {
                }
                TextView l2 = ft8.l(frameLayout, textView4, l3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l2.setTextSize(1, 13.0f);
                l2.setGravity(21);
                l2.setTypeface(bm.o());
                izb.X(l2, i122, this.H0);
                if (starGift != null) {
                }
                frameLayout.addView(l2, l3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View ydaVar2 = new yda(context, starGift, i10);
                int M32 = bm.M(6.0f);
                int i132 = gyb.xi;
                Drawable Y22 = gyb.Y(M32, gyb.u0(i132, this.H0));
                ezb M42 = izb.M(i132);
                cyb cybVar32 = this.H0;
                ydaVar2.setBackground(Y22);
                izb.j(ydaVar2, Y22, M42, null, cybVar32);
                frameLayout.addView(ydaVar2, l3f.e(-1, -1, uv7.D1));
                zda zdaVar2 = new zda(context, i10);
                zdaVar2.setWillNotDraw(false);
                frameLayout.addView(zdaVar2, l3f.e(-1, -1, uv7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(bm.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                zdaVar2.addView(textView22, l3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(bm.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                zdaVar2.addView(textView32, l3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                o61 o61Var2 = new o61(this.H0, context, true);
                this.f2 = o61Var2;
                o61Var2.f();
                W0(false);
                linearLayout2.addView(o61Var2, l3f.t(-1, 48, uv7.D1, 10, 10, 10, 10));
                o61Var2.setOnClickListener(new k00(this, j, context, runnable, starGift, (byte) 3));
                ys ysVar2 = this.i1;
                this.F1 = true;
                ysVar2.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), bm.M(200.0f));
                gg9 gg9Var2 = this.j1;
                int i142 = this.s0;
                gg9Var2.setPadding(i142, 0, i142, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new aea(this));
                this.j1.setOnItemClickListener(new uf9() { // from class: tda
                    @Override // uf9
                    public final void c(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        bea beaVar = bea.this;
                        TL_stars.StarGift starGift3 = beaVar.T1;
                        boolean z7 = beaVar.O1;
                        vb2 vb2Var2 = beaVar.b2;
                        TLRPC.MessageAction messageAction = beaVar.c2;
                        db7 db7Var2 = beaVar.d2;
                        vjc vjcVar = beaVar.l2;
                        if (!beaVar.F1) {
                            i15--;
                        }
                        kic G = vjcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !beaVar.h2;
                                beaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                db7Var2.e6();
                                vb2Var2.e0(db7Var2, true);
                                beaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -beaVar.m2;
                                    beaVar.m2 = i17;
                                    bm.D3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = beaVar.i2;
                                beaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                db7Var2.e6();
                                vb2Var2.e0(db7Var2, true);
                                beaVar.l2.O(true);
                                beaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = beaVar.j2;
                                beaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                k25 k25Var2 = k25Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = k25Var2.a();
                                        long e3 = k25Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (k25Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = k25Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = k25Var2.a();
                                        long e4 = k25Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (k25Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = k25Var2.g();
                                    }
                                }
                                db7Var2.e6();
                                vb2Var2.e0(db7Var2, true);
                                beaVar.l2.O(true);
                                beaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, l3f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.g2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(bm.o());
        int i1222 = gyb.A6;
        izb.X(textView42, i1222, this.H0);
        if (starGift != null) {
        }
        TextView l22 = ft8.l(frameLayout, textView42, l3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l22.setTextSize(1, 13.0f);
        l22.setGravity(21);
        l22.setTypeface(bm.o());
        izb.X(l22, i1222, this.H0);
        if (starGift != null) {
        }
        frameLayout.addView(l22, l3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View ydaVar22 = new yda(context, starGift, i10);
        int M322 = bm.M(6.0f);
        int i1322 = gyb.xi;
        Drawable Y222 = gyb.Y(M322, gyb.u0(i1322, this.H0));
        ezb M422 = izb.M(i1322);
        cyb cybVar322 = this.H0;
        ydaVar22.setBackground(Y222);
        izb.j(ydaVar22, Y222, M422, null, cybVar322);
        frameLayout.addView(ydaVar22, l3f.e(-1, -1, uv7.D1));
        zda zdaVar22 = new zda(context, i10);
        zdaVar22.setWillNotDraw(false);
        frameLayout.addView(zdaVar22, l3f.e(-1, -1, uv7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(bm.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        zdaVar22.addView(textView222, l3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(bm.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        zdaVar22.addView(textView322, l3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        o61 o61Var22 = new o61(this.H0, context, true);
        this.f2 = o61Var22;
        o61Var22.f();
        W0(false);
        linearLayout2.addView(o61Var22, l3f.t(-1, 48, uv7.D1, 10, 10, 10, 10));
        o61Var22.setOnClickListener(new k00(this, j, context, runnable, starGift, (byte) 3));
        ys ysVar22 = this.i1;
        this.F1 = true;
        ysVar22.j1(true);
        this.l2.O(false);
        this.i1.g1(this.l2.E.size(), bm.M(200.0f));
        gg9 gg9Var22 = this.j1;
        int i1422 = this.s0;
        gg9Var22.setPadding(i1422, 0, i1422, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
        this.j1.i(new aea(this));
        this.j1.setOnItemClickListener(new uf9() { // from class: tda
            @Override // uf9
            public final void c(int i15, View view2) {
                TL_stars.StarGift starGift2;
                bea beaVar = bea.this;
                TL_stars.StarGift starGift3 = beaVar.T1;
                boolean z7 = beaVar.O1;
                vb2 vb2Var2 = beaVar.b2;
                TLRPC.MessageAction messageAction = beaVar.c2;
                db7 db7Var2 = beaVar.d2;
                vjc vjcVar = beaVar.l2;
                if (!beaVar.F1) {
                    i15--;
                }
                kic G = vjcVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !beaVar.h2;
                        beaVar.h2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        db7Var2.e6();
                        vb2Var2.e0(db7Var2, true);
                        beaVar.l2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -beaVar.m2;
                            beaVar.m2 = i17;
                            bm.D3(i17, view2, null);
                            return;
                        }
                        boolean z9 = beaVar.i2;
                        beaVar.i2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        db7Var2.e6();
                        vb2Var2.e0(db7Var2, true);
                        beaVar.l2.O(true);
                        beaVar.W0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = beaVar.j2;
                        beaVar.j2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        k25 k25Var2 = k25Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = k25Var2.a();
                                long e3 = k25Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (k25Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = k25Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = k25Var2.a();
                                long e4 = k25Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (k25Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = k25Var2.g();
                            }
                        }
                        db7Var2.e6();
                        vb2Var2.e0(db7Var2, true);
                        beaVar.l2.O(true);
                        beaVar.W0(true);
                    }
                }
            }
        });
        this.k1.setTitle(E0());
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(this.j1, getContext(), this.P1, 0, true, new qda(this, (byte) 0), this.H0);
        this.l2 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return ki6.M0(this.O1 ? 2131749875 : 2131749881, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (oj7.s1(this.P1).M1(this.Q1) > 0) {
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
        oj7 s1 = oj7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = oj7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            oj7.s1(i).j4(user, true, false);
            uv7.f(i).k(uv7.G0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            ir5 parentLayout = eVar.getParentLayout();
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
                ((ActionBarLayout) parentLayout).S(new gw1(g37.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        d05 d05Var = this.U1;
        int i = this.P1;
        o61 o61Var = this.f2;
        if (d05Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            d05 d05Var2 = this.U1;
            if (g) {
                int i2 = d05Var2.d.auction_start_date - currentTime;
                o61Var.i(ki6.M0(2131750291, null), z, true);
                o61Var.g(ki6.a0(null, null, 2131750286, ki6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = d05Var2.f;
            if (tL_starGiftAuctionState == null) {
                o61Var.i(ki6.M0(2131750296, null), z, true);
                o61Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                o61Var.i(ki6.M0(2131750296, null), z, true);
                o61Var.g(ki6.a0(null, null, 2131750272, ki6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.T1;
        ip2[] ip2VarArr = this.n2;
        if (starGift != null) {
            long j = g7b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.i2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.k2.getText()) ? 0L : this.a2);
            o61Var.i(m9b.a1(false, ki6.H(',', this.O1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), ip2VarArr), z, true);
            if (!g7b.v(i, false).e || j2 <= j) {
                o61Var.g(null, z);
                return;
            } else {
                o61Var.g(ki6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        k25 k25Var = this.V1;
        if (k25Var != null) {
            if (this.j2) {
                o61Var.i(m9b.V0(ki6.a0(null, null, 2131749931, ki6.E(k25Var.g(), ',')), 1.0f, ip2VarArr), z, true);
                ip2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                o61Var.i(new SpannableStringBuilder(ki6.a0(null, null, 2131749932, k25Var.c())), z, true);
            }
            o61Var.g(charSequence, z);
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.B3) {
            W0(true);
            vjc vjcVar = this.l2;
            if (vjcVar == null || this.V1 == null) {
                return;
            }
            vjcVar.O(true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        wda wdaVar = this.k2;
        int emojiPadding = wdaVar.b.getEmojiPadding();
        mw3 mw3Var = wdaVar.b;
        if (emojiPadding > 0) {
            mw3Var.m(true);
            return;
        }
        if (mw3Var.w) {
            mw3Var.l();
            return;
        }
        mw3Var.u();
        if (this.U1 != null) {
            h05.c(this.P1).n(this.U1.b, this);
        }
        this.o2 = true;
        super.dismiss();
    }

    @Override // vy0
    public final void i0() {
        this.j1.d0();
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.e2;
            if (linearLayout != null) {
                int u0 = gyb.u0(gyb.b5, this.H0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != u0) {
                        colorDrawable.setColor(u0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(u0);
                    int i = this.s0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            l55 l55Var = this.p2;
            if (l55Var != null) {
                l55Var.a(gyb.u0(gyb.b5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(this.P1).b(this, uv7.B3);
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        wda wdaVar = this.k2;
        int emojiPadding = wdaVar.b.getEmojiPadding();
        mw3 mw3Var = wdaVar.b;
        if (emojiPadding > 0) {
            mw3Var.m(true);
        } else if (mw3Var.w) {
            mw3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.P1).n(this, uv7.B3);
    }

    @Override // g05
    public final void q(d05 d05Var) {
        this.U1 = d05Var;
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        wda wdaVar = this.k2;
        if (wdaVar != null) {
            wdaVar.b.v();
        }
        super.show();
    }
}
