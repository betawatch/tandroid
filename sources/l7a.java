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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class l7a extends oy0 implements ap7, kw4 {
    public final boolean S1;
    public final int T1;
    public final long U1;
    public final boolean V1;
    public final boolean W1;
    public final TL_stars.StarGift X1;
    public hw4 Y1;
    public final mx4 Z1;
    public final String a2;
    public final Runnable b2;
    public final f7a c2;
    public final LinearLayout d2;
    public final long e2;
    public final fl1 f2;
    public final TLRPC.MessageAction g2;
    public final y57 h2;
    public final LinearLayout i2;
    public final d51 j2;
    public final FrameLayout k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public final g7a o2;
    public ccc p2;
    public int q2;
    public final fn2[] r2;
    public boolean s2;
    public final l05 t2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l7a(Context context, int i, final TL_stars.StarGift starGift, final mx4 mx4Var, long j, Runnable runnable, final boolean z, final boolean z2) {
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
        this.r2 = new fn2[1];
        this.s2 = false;
        boolean z4 = j == pdc.h(i).e();
        this.S1 = z4;
        this.N0 = (byte) 4;
        J();
        this.C1 = gl.M(4.0f);
        this.D1 = gl.M(-10.0f);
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
            this.Y1 = lw4.c(i).l(starGift.id, this);
        }
        this.Z1 = mx4Var;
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
            this.a2 = cec.l(ce7.s1(i).X1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
            this.a2 = M0 == null ? "" : M0.title;
        }
        fl1 fl1Var = new fl1(this.J0, context, false);
        this.f2 = fl1Var;
        fl1Var.setDelegate(new e7a());
        f7a f7aVar = new f7a(this, context);
        this.c2 = f7aVar;
        Drawable d = ro8.d(null, i, j, pqb.I.o());
        f7aVar.U(d);
        l05 l05Var = new l05();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof pi7) {
                pi7 pi7Var = (pi7) d;
                if (pi7Var.q < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = pi7Var.a;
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
            v0 = pqb.v0(pqb.h5, this.J0);
        }
        l05Var.a(v0);
        this.t2 = num2 == null ? l05Var : null;
        jl0 jl0Var = new jl0(l05Var, l05Var, l05Var);
        kqb kqbVar = this.J0;
        int i5 = pqb.h5;
        jl0Var.q(new cl0(i5, kqbVar));
        jl0Var.s(gl.M(20.0f));
        jl0Var.r(gl.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d2 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (mx4Var != null) {
                if (mx4Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = mx4Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = mx4Var.a();
                    long e = mx4Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (mx4Var.h != null) {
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
                    if (mx4Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = mx4Var.d();
                        tL_messageActionGiftPremium2.currency = mx4Var.a();
                        long e2 = mx4Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (mx4Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.g2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            uj4.l("SendGiftSheet with no star gift and no premium tier");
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
        tL_messageService.from_id = ce7.s1(i).y1(pdc.h(i).e());
        tL_messageService.peer_id = ce7.s1(i).y1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long M1 = starGift != null ? ce7.s1(i).M1(j) : j2;
        this.e2 = M1;
        y57 y57Var = new y57(i, tL_messageService, false, false);
        this.h2 = y57Var;
        byte b = 1;
        fl1Var.i0(y57Var, true);
        linearLayout.addView(fl1Var, que.t(-1, -1, ep7.D1, 0, M1 > j2 ? 0 : 8, 0, 8));
        f7aVar.addView(linearLayout, que.e(-1, -1, ep7.D1));
        g7a g7aVar = new g7a(this, context, (jpa) this.b, sc6.M0(starGift != null ? 2131750071 : 2131750070, null), ce7.s1(i).l4.M1.f(), this.J0, jl0Var, i);
        this.o2 = g7aVar;
        vt3 vt3Var = g7aVar.b;
        vt3Var.getEditText().addTextChangedListener(new fi());
        vt3Var.R = true;
        g7aVar.setShowLimitWhenNear(50);
        this.K1 = vt3Var;
        g7aVar.setShowLimitOnFocus(true);
        g7aVar.setDivider(false);
        ih3 ih3Var = new ih3(g7aVar, (byte) 19);
        vt3Var.getEditText().setImeOptions(i2);
        vt3Var.getEditText().setOnEditorActionListener(new yx1(ih3Var, b));
        int i6 = this.u0;
        g7aVar.setPadding(i6, 0, i6, 0);
        h7a h7aVar = new h7a();
        h7aVar.C = false;
        h7aVar.m = false;
        h7aVar.n(350L);
        h7aVar.o(t43.h);
        h7aVar.D = (byte) 40;
        this.n1.setItemAnimator(h7aVar);
        this.p2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.i2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(pqb.v0(i7, this.J0));
        int i8 = this.u0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.u0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, que.e(-1, -2, 87));
        View view = new View(context);
        nrb.h(pqb.K5, this.J0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(que.z(-1.0f), que.z(1.0f / gl.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(6.0f);
        int i11 = pqb.a7;
        Drawable b0 = pqb.b0(M, pqb.v0(i11, this.J0));
        jrb M2 = nrb.M(i11);
        kqb kqbVar2 = this.J0;
        frameLayout.setBackground(b0);
        nrb.j(frameLayout, b0, M2, null, kqbVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.k2 = frameLayout2;
                frameLayout2.addView(frameLayout, que.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                nrb.h(i7, this.J0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(gl.o());
                int i12 = pqb.G6;
                nrb.X(textView, i12, this.J0);
                if (starGift != null) {
                    textView.setText(sc6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView l = km8.l(frameLayout, textView, que.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l.setTextSize(1, 13.0f);
                l.setGravity(21);
                l.setTypeface(gl.o());
                nrb.X(l, i12, this.J0);
                if (starGift != null) {
                    l.setText(sc6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(l, que.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View i7aVar = new i7a(context, starGift, i10);
                int M3 = gl.M(6.0f);
                int i13 = pqb.Fi;
                Drawable b02 = pqb.b0(M3, pqb.v0(i13, this.J0));
                jrb M4 = nrb.M(i13);
                kqb kqbVar3 = this.J0;
                i7aVar.setBackground(b02);
                nrb.j(i7aVar, b02, M4, null, kqbVar3);
                frameLayout.addView(i7aVar, que.e(-1, -1, ep7.D1));
                j7a j7aVar = new j7a(context, i10);
                j7aVar.setWillNotDraw(false);
                frameLayout.addView(j7aVar, que.e(-1, -1, ep7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(gl.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(sc6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                j7aVar.addView(textView2, que.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(gl.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(sc6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                j7aVar.addView(textView3, que.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                d51 d51Var = new d51(this.J0, context, true);
                this.j2 = d51Var;
                d51Var.f();
                c1(false);
                linearLayout2.addView(d51Var, que.t(-1, 48, ep7.D1, 10, 10, 10, 10));
                d51Var.setOnClickListener(new zy(this, j, context, runnable, starGift, (byte) 3));
                zr zrVar = this.m1;
                this.J1 = true;
                zrVar.j1(true);
                this.p2.O(false);
                this.m1.g1(this.p2.E.size(), gl.M(200.0f));
                l99 l99Var = this.n1;
                int i14 = this.u0;
                l99Var.setPadding(i14, 0, i14, gl.M(68 + ((starGift == null && starGift.limited && this.k2 == null) ? 40 : 0)));
                this.n1.i(new k7a(this));
                this.n1.setOnItemClickListener(new z89() { // from class: d7a
                    @Override // z89
                    public final void e(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        l7a l7aVar = l7a.this;
                        TL_stars.StarGift starGift3 = l7aVar.X1;
                        boolean z7 = l7aVar.S1;
                        fl1 fl1Var2 = l7aVar.f2;
                        TLRPC.MessageAction messageAction = l7aVar.g2;
                        y57 y57Var2 = l7aVar.h2;
                        ccc cccVar = l7aVar.p2;
                        if (!l7aVar.J1) {
                            i15--;
                        }
                        tac G = cccVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !l7aVar.l2;
                                l7aVar.l2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                y57Var2.Z5();
                                fl1Var2.i0(y57Var2, true);
                                l7aVar.p2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -l7aVar.q2;
                                    l7aVar.q2 = i17;
                                    gl.B3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = l7aVar.m2;
                                l7aVar.m2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                y57Var2.Z5();
                                fl1Var2.i0(y57Var2, true);
                                l7aVar.p2.O(true);
                                l7aVar.c1(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = l7aVar.n2;
                                l7aVar.n2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                mx4 mx4Var2 = mx4Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = mx4Var2.a();
                                        long e3 = mx4Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (mx4Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = mx4Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = mx4Var2.a();
                                        long e4 = mx4Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (mx4Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = mx4Var2.g();
                                    }
                                }
                                y57Var2.Z5();
                                fl1Var2.i0(y57Var2, true);
                                l7aVar.p2.O(true);
                                l7aVar.c1(true);
                            }
                        }
                    }
                });
                this.o1.setTitle(K0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, que.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.k2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(gl.o());
                int i122 = pqb.G6;
                nrb.X(textView4, i122, this.J0);
                if (starGift != null) {
                }
                TextView l2 = km8.l(frameLayout, textView4, que.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l2.setTextSize(1, 13.0f);
                l2.setGravity(21);
                l2.setTypeface(gl.o());
                nrb.X(l2, i122, this.J0);
                if (starGift != null) {
                }
                frameLayout.addView(l2, que.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View i7aVar2 = new i7a(context, starGift, i10);
                int M32 = gl.M(6.0f);
                int i132 = pqb.Fi;
                Drawable b022 = pqb.b0(M32, pqb.v0(i132, this.J0));
                jrb M42 = nrb.M(i132);
                kqb kqbVar32 = this.J0;
                i7aVar2.setBackground(b022);
                nrb.j(i7aVar2, b022, M42, null, kqbVar32);
                frameLayout.addView(i7aVar2, que.e(-1, -1, ep7.D1));
                j7a j7aVar2 = new j7a(context, i10);
                j7aVar2.setWillNotDraw(false);
                frameLayout.addView(j7aVar2, que.e(-1, -1, ep7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(gl.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                j7aVar2.addView(textView22, que.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(gl.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                j7aVar2.addView(textView32, que.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                d51 d51Var2 = new d51(this.J0, context, true);
                this.j2 = d51Var2;
                d51Var2.f();
                c1(false);
                linearLayout2.addView(d51Var2, que.t(-1, 48, ep7.D1, 10, 10, 10, 10));
                d51Var2.setOnClickListener(new zy(this, j, context, runnable, starGift, (byte) 3));
                zr zrVar2 = this.m1;
                this.J1 = true;
                zrVar2.j1(true);
                this.p2.O(false);
                this.m1.g1(this.p2.E.size(), gl.M(200.0f));
                l99 l99Var2 = this.n1;
                int i142 = this.u0;
                l99Var2.setPadding(i142, 0, i142, gl.M(68 + ((starGift == null && starGift.limited && this.k2 == null) ? 40 : 0)));
                this.n1.i(new k7a(this));
                this.n1.setOnItemClickListener(new z89() { // from class: d7a
                    @Override // z89
                    public final void e(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        l7a l7aVar = l7a.this;
                        TL_stars.StarGift starGift3 = l7aVar.X1;
                        boolean z7 = l7aVar.S1;
                        fl1 fl1Var2 = l7aVar.f2;
                        TLRPC.MessageAction messageAction = l7aVar.g2;
                        y57 y57Var2 = l7aVar.h2;
                        ccc cccVar = l7aVar.p2;
                        if (!l7aVar.J1) {
                            i15--;
                        }
                        tac G = cccVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !l7aVar.l2;
                                l7aVar.l2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                y57Var2.Z5();
                                fl1Var2.i0(y57Var2, true);
                                l7aVar.p2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -l7aVar.q2;
                                    l7aVar.q2 = i17;
                                    gl.B3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = l7aVar.m2;
                                l7aVar.m2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                y57Var2.Z5();
                                fl1Var2.i0(y57Var2, true);
                                l7aVar.p2.O(true);
                                l7aVar.c1(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = l7aVar.n2;
                                l7aVar.n2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                mx4 mx4Var2 = mx4Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = mx4Var2.a();
                                        long e3 = mx4Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (mx4Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = mx4Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = mx4Var2.a();
                                        long e4 = mx4Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (mx4Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = mx4Var2.g();
                                    }
                                }
                                y57Var2.Z5();
                                fl1Var2.i0(y57Var2, true);
                                l7aVar.p2.O(true);
                                l7aVar.c1(true);
                            }
                        }
                    }
                });
                this.o1.setTitle(K0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, que.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.k2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(gl.o());
        int i1222 = pqb.G6;
        nrb.X(textView42, i1222, this.J0);
        if (starGift != null) {
        }
        TextView l22 = km8.l(frameLayout, textView42, que.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l22.setTextSize(1, 13.0f);
        l22.setGravity(21);
        l22.setTypeface(gl.o());
        nrb.X(l22, i1222, this.J0);
        if (starGift != null) {
        }
        frameLayout.addView(l22, que.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View i7aVar22 = new i7a(context, starGift, i10);
        int M322 = gl.M(6.0f);
        int i1322 = pqb.Fi;
        Drawable b0222 = pqb.b0(M322, pqb.v0(i1322, this.J0));
        jrb M422 = nrb.M(i1322);
        kqb kqbVar322 = this.J0;
        i7aVar22.setBackground(b0222);
        nrb.j(i7aVar22, b0222, M422, null, kqbVar322);
        frameLayout.addView(i7aVar22, que.e(-1, -1, ep7.D1));
        j7a j7aVar22 = new j7a(context, i10);
        j7aVar22.setWillNotDraw(false);
        frameLayout.addView(j7aVar22, que.e(-1, -1, ep7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(gl.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        j7aVar22.addView(textView222, que.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(gl.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        j7aVar22.addView(textView322, que.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        d51 d51Var22 = new d51(this.J0, context, true);
        this.j2 = d51Var22;
        d51Var22.f();
        c1(false);
        linearLayout2.addView(d51Var22, que.t(-1, 48, ep7.D1, 10, 10, 10, 10));
        d51Var22.setOnClickListener(new zy(this, j, context, runnable, starGift, (byte) 3));
        zr zrVar22 = this.m1;
        this.J1 = true;
        zrVar22.j1(true);
        this.p2.O(false);
        this.m1.g1(this.p2.E.size(), gl.M(200.0f));
        l99 l99Var22 = this.n1;
        int i1422 = this.u0;
        l99Var22.setPadding(i1422, 0, i1422, gl.M(68 + ((starGift == null && starGift.limited && this.k2 == null) ? 40 : 0)));
        this.n1.i(new k7a(this));
        this.n1.setOnItemClickListener(new z89() { // from class: d7a
            @Override // z89
            public final void e(int i15, View view2) {
                TL_stars.StarGift starGift2;
                l7a l7aVar = l7a.this;
                TL_stars.StarGift starGift3 = l7aVar.X1;
                boolean z7 = l7aVar.S1;
                fl1 fl1Var2 = l7aVar.f2;
                TLRPC.MessageAction messageAction = l7aVar.g2;
                y57 y57Var2 = l7aVar.h2;
                ccc cccVar = l7aVar.p2;
                if (!l7aVar.J1) {
                    i15--;
                }
                tac G = cccVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !l7aVar.l2;
                        l7aVar.l2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        y57Var2.Z5();
                        fl1Var2.i0(y57Var2, true);
                        l7aVar.p2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -l7aVar.q2;
                            l7aVar.q2 = i17;
                            gl.B3(i17, view2, null);
                            return;
                        }
                        boolean z9 = l7aVar.m2;
                        l7aVar.m2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        y57Var2.Z5();
                        fl1Var2.i0(y57Var2, true);
                        l7aVar.p2.O(true);
                        l7aVar.c1(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = l7aVar.n2;
                        l7aVar.n2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        mx4 mx4Var2 = mx4Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = mx4Var2.a();
                                long e3 = mx4Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (mx4Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = mx4Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = mx4Var2.a();
                                long e4 = mx4Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (mx4Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, di0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = mx4Var2.g();
                            }
                        }
                        y57Var2.Z5();
                        fl1Var2.i0(y57Var2, true);
                        l7aVar.p2.O(true);
                        l7aVar.c1(true);
                    }
                }
            }
        });
        this.o1.setTitle(K0());
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(this.n1, getContext(), this.T1, 0, true, new a7a(this, (byte) 0), this.J0);
        this.p2 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return sc6.M0(this.S1 ? 2131749876 : 2131749882, null);
    }

    public final TLRPC.TL_textWithEntities Z0() {
        if (ce7.s1(this.T1).M1(this.U1) > 0) {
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
        ce7 s1 = ce7.s1(i);
        long j = this.U1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = ce7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            ce7.s1(i).i4(user, true, false);
            ep7.f(i).k(ep7.E0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.r1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            vl5 parentLayout = eVar.getParentLayout();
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
        hw4 hw4Var = this.Y1;
        int i = this.T1;
        d51 d51Var = this.j2;
        if (hw4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.Y1.g(currentTime);
            hw4 hw4Var2 = this.Y1;
            if (g) {
                int i2 = hw4Var2.d.auction_start_date - currentTime;
                d51Var.i(sc6.M0(2131750293, null), z, true);
                d51Var.g(sc6.a0(null, null, 2131750288, sc6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = hw4Var2.f;
            if (tL_starGiftAuctionState == null) {
                d51Var.i(sc6.M0(2131750298, null), z, true);
                d51Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                d51Var.i(sc6.M0(2131750298, null), z, true);
                d51Var.g(sc6.a0(null, null, 2131750274, sc6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.X1;
        fn2[] fn2VarArr = this.r2;
        if (starGift != null) {
            long j = wza.v(i, false).m().amount;
            long j2 = starGift.stars + (this.m2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.o2.getText()) ? 0L : this.e2);
            d51Var.i(b2b.Y0(false, sc6.H(',', this.S1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), fn2VarArr), z, true);
            if (!wza.v(i, false).e || j2 <= j) {
                d51Var.g(null, z);
                return;
            } else {
                d51Var.g(sc6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        mx4 mx4Var = this.Z1;
        if (mx4Var != null) {
            if (this.n2) {
                d51Var.i(b2b.T0(sc6.a0(null, null, 2131749932, sc6.E(mx4Var.g(), ',')), 1.0f, fn2VarArr), z, true);
                fn2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                d51Var.i(new SpannableStringBuilder(sc6.a0(null, null, 2131749933, mx4Var.c())), z, true);
            }
            d51Var.g(charSequence, z);
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.A3) {
            c1(true);
            ccc cccVar = this.p2;
            if (cccVar == null || this.Z1 == null) {
                return;
            }
            cccVar.O(true);
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        g7a g7aVar = this.o2;
        int emojiPadding = g7aVar.b.getEmojiPadding();
        vt3 vt3Var = g7aVar.b;
        if (emojiPadding > 0) {
            vt3Var.k(true);
            return;
        }
        if (vt3Var.w) {
            vt3Var.d();
            return;
        }
        vt3Var.r();
        if (this.Y1 != null) {
            lw4.c(this.T1).n(this.Y1.b, this);
        }
        this.s2 = true;
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.T1).b(this, ep7.A3);
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        g7a g7aVar = this.o2;
        int emojiPadding = g7aVar.b.getEmojiPadding();
        vt3 vt3Var = g7aVar.b;
        if (emojiPadding > 0) {
            vt3Var.k(true);
        } else if (vt3Var.w) {
            vt3Var.d();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.T1).n(this, ep7.A3);
    }

    @Override // nx0
    public final void p0() {
        try {
            super.p0();
            LinearLayout linearLayout = this.i2;
            if (linearLayout != null) {
                int v0 = pqb.v0(pqb.h5, this.J0);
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
            l05 l05Var = this.t2;
            if (l05Var != null) {
                l05Var.a(pqb.v0(pqb.h5, this.J0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // kw4
    public final void q(hw4 hw4Var) {
        this.Y1 = hw4Var;
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        g7a g7aVar = this.o2;
        if (g7aVar != null) {
            g7aVar.b.s();
        }
        super.show();
    }

    @Override // nx0
    public final void x() {
        this.n1.c0();
    }
}
