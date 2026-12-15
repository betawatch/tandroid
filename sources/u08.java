// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u08 extends yy0 {
    public static final /* synthetic */ int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final fd6 T1;
    public final jtb U1;
    public final fd6 V1;
    public final TextView W1;
    public final o61 X1;
    public final o61 Y1;
    public w85 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final q08 h2;
    public int i2;
    public kn6 j2;
    public final q08 k2;
    public int l2;
    public Runnable m2;
    public xmc n2;
    public vc5 o2;
    public xmc p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public p18 s2;
    public boolean t2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.String, yxb] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public u08(Context context, int i, TL_stars.StarGift starGift, yxb yxbVar) {
        super(context, yxbVar);
        int i2;
        final ?? r12;
        ?? r13;
        Object obj;
        boolean z;
        final byte b = 0;
        this.h2 = new q08(this, (byte) 0);
        this.k2 = new q08(this, (byte) 2);
        this.l2 = 2131749543;
        this.a = i;
        this.R1 = c.D(i);
        G();
        this.O1.setLayoutParams(new qg9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / bm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, h3f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        ezb.s(imageView, cyb.g6, yxbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(cyb.c0(cyb.u0(cyb.c6, yxbVar), 1, -1));
        imageView.setContentDescription(hi6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: s08
            public final /* synthetic */ u08 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                u08 u08Var = this.b;
                switch (b2) {
                    case 0:
                        u08Var.dismiss();
                        break;
                    case 1:
                        if (!u08Var.c2) {
                            u08Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!u08Var.c2 && !u08Var.g2 && u08Var.Z1 != null) {
                            if (u08Var.a2 == null) {
                                u08Var.V0();
                                break;
                            } else {
                                u08Var.g2 = true;
                                u08Var.Y1.setLoading(true);
                                bm.g3(u08Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, h3f.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            t08 t08Var = new t08(i, yxbVar, context);
            if (d7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            t08Var.h(starGift, false, false, false, z, false);
            t08Var.setImageSize(bm.M(90.0f));
            t08Var.K.setVisibility(8);
            frameLayout.addView(t08Var, h3f.d(rv7.E1, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i3 = cyb.A6;
        TextView b2 = kbf.b(context, 20.0f, i3, r12, r13);
        this.S1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, h3f.t(-1, -2, 17, 32, starGift == null ? 20 : 0, 32, 0));
        fd6 fd6Var = new fd6(context, yxbVar);
        this.T1 = fd6Var;
        fd6Var.setTextSize(r12, 15.0f);
        fd6Var.setGravity(17);
        ezb.X(fd6Var, i3, yxbVar);
        ezb.G(fd6Var, cyb.D6, yxbVar);
        this.O1.addView(fd6Var, h3f.t(-1, -2, 17, 32, 8, 32, 0));
        jtb jtbVar = new jtb(context, yxbVar);
        this.U1 = jtbVar;
        float f2 = f + 14.0f;
        this.O1.addView(jtbVar, h3f.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        fd6 fd6Var2 = new fd6(context, yxbVar);
        this.V1 = fd6Var2;
        fd6Var2.setTextSize(r12, 15.0f);
        fd6Var2.setGravity(17);
        ezb.X(fd6Var2, i3, yxbVar);
        fd6Var2.setVisibility(i2);
        this.O1.addView(fd6Var2, h3f.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b3 = kbf.b(context, 14.0f, cyb.s6, false, r13);
        this.W1 = b3;
        b3.setGravity(17);
        this.O1.addView(b3, h3f.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ezb.h(cyb.b5, yxbVar, frameLayout2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        o61 o61Var = new o61(yxbVar, context, false);
        this.X1 = o61Var;
        o61Var.f();
        o61Var.setBackground(cyb.Y(bm.M(24.0f), cyb.p1(0.07f, cyb.u0(i3, yxbVar))));
        o61Var.setTextColorKey(i3);
        o61Var.i(hi6.M0(2131752564, r13), false, r12);
        o61Var.setOnClickListener(new View.OnClickListener(this) { // from class: s08
            public final /* synthetic */ u08 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = r12;
                u08 u08Var = this.b;
                switch (b22) {
                    case 0:
                        u08Var.dismiss();
                        break;
                    case 1:
                        if (!u08Var.c2) {
                            u08Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!u08Var.c2 && !u08Var.g2 && u08Var.Z1 != null) {
                            if (u08Var.a2 == null) {
                                u08Var.V0();
                                break;
                            } else {
                                u08Var.g2 = true;
                                u08Var.Y1.setLoading(true);
                                bm.g3(u08Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(o61Var, h3f.m(1.0f, 0, 48, 0, 6, 0));
        o61 o61Var2 = new o61(yxbVar, context, r12);
        this.Y1 = o61Var2;
        o61Var2.f();
        o61Var2.i(hi6.M0(2131751776, r13), false, r12);
        final byte b4 = 2;
        o61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: s08
            public final /* synthetic */ u08 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                u08 u08Var = this.b;
                switch (b22) {
                    case 0:
                        u08Var.dismiss();
                        break;
                    case 1:
                        if (!u08Var.c2) {
                            u08Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!u08Var.c2 && !u08Var.g2 && u08Var.Z1 != null) {
                            if (u08Var.a2 == null) {
                                u08Var.V0();
                                break;
                            } else {
                                u08Var.g2 = true;
                                u08Var.Y1.setLoading(true);
                                bm.g3(u08Var.h2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(o61Var2, h3f.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout, h3f.d(-1, 48.0f, rv7.D1, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, h3f.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, h3f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        dg9 dg9Var = this.j1;
        dg9Var.setPadding(dg9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), bm.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, yxb yxbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = hi6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = v18.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
        String M0 = hi6.M0(2131742618, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = a0;
        alertDialog$Builder.g(hi6.M0(2131742616, null), null);
        alertDialog$Builder.j(hi6.M0(2131742461, null), new wf(context, i, yxbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void U0() {
        if (this.c2 || this.e2) {
            return;
        }
        if (this.i2 <= 0 || ConnectionsManager.getInstance(this.a).getCurrentTime() < this.i2) {
            W0();
            return;
        }
        dismiss();
        kn6 kn6Var = this.j2;
        if (kn6Var != null) {
            kn6Var.run();
        }
    }

    public final void V0() {
        if (this.c2 || this.Z1 == null) {
            return;
        }
        if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
            U0();
            return;
        }
        p18 p18Var = this.s2;
        o61 o61Var = this.Y1;
        final byte b = 1;
        if (p18Var != null && !this.t2) {
            this.c2 = true;
            o61Var.setLoading(true);
            final byte b2 = 2;
            this.s2.a(new xmc(this) { // from class: r08
                public final /* synthetic */ u08 b;

                {
                    this.b = this;
                }

                @Override // xmc
                public final void a(Object obj) {
                    byte b3 = b2;
                    u08 u08Var = this.b;
                    switch (b3) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                u08Var.d2 = true;
                                break;
                            } else {
                                u08Var.c2 = false;
                                u08Var.Y1.setLoading(false);
                                if (u08Var.p2 != null && !c.N(str)) {
                                    u08Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (u08Var.d2) {
                                if (!bool.booleanValue()) {
                                    u08Var.d2 = false;
                                    u08Var.c2 = false;
                                    u08Var.Y1.setLoading(false);
                                    if (!u08Var.Z1.m) {
                                        xmc xmcVar = u08Var.p2;
                                        if (xmcVar != null) {
                                            xmcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        u08Var.e2 = true;
                                        u08Var.dismiss();
                                        xmc xmcVar2 = u08Var.p2;
                                        if (xmcVar2 != null) {
                                            xmcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!u08Var.e2) {
                                        u08Var.e2 = true;
                                        u08Var.d2 = false;
                                        u08Var.c2 = false;
                                        u08Var.dismiss();
                                        Runnable runnable = u08Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!u08Var.f2) {
                                        u08Var.f2 = true;
                                        vc5 vc5Var = u08Var.o2;
                                        if (vc5Var != null) {
                                            vc5Var.run();
                                        }
                                    }
                                }
                            }
                            xmc xmcVar3 = u08Var.n2;
                            if (xmcVar3 != null) {
                                xmcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            w85 w85Var = (w85) obj;
                            u08Var.c2 = false;
                            u08Var.Y1.setLoading(false);
                            if (w85Var != null && !u08Var.e2 && !u08Var.I) {
                                u08Var.Z1 = w85Var;
                                u08Var.t2 = true;
                                u08Var.V0();
                                u08Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        w85 w85Var = this.Z1.f;
        c cVar = this.R1;
        long j = (w85Var == null || !cVar.O()) ? this.Z1.b + this.b2 : this.Z1.f.b;
        final byte b3 = 0;
        if (cVar.A() >= j) {
            this.c2 = true;
            o61Var.setLoading(true);
            cVar.t0(this.Z1, new xmc(this) { // from class: r08
                public final /* synthetic */ u08 b;

                {
                    this.b = this;
                }

                @Override // xmc
                public final void a(Object obj) {
                    byte b32 = b3;
                    u08 u08Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                u08Var.d2 = true;
                                break;
                            } else {
                                u08Var.c2 = false;
                                u08Var.Y1.setLoading(false);
                                if (u08Var.p2 != null && !c.N(str)) {
                                    u08Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (u08Var.d2) {
                                if (!bool.booleanValue()) {
                                    u08Var.d2 = false;
                                    u08Var.c2 = false;
                                    u08Var.Y1.setLoading(false);
                                    if (!u08Var.Z1.m) {
                                        xmc xmcVar = u08Var.p2;
                                        if (xmcVar != null) {
                                            xmcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        u08Var.e2 = true;
                                        u08Var.dismiss();
                                        xmc xmcVar2 = u08Var.p2;
                                        if (xmcVar2 != null) {
                                            xmcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!u08Var.e2) {
                                        u08Var.e2 = true;
                                        u08Var.d2 = false;
                                        u08Var.c2 = false;
                                        u08Var.dismiss();
                                        Runnable runnable = u08Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!u08Var.f2) {
                                        u08Var.f2 = true;
                                        vc5 vc5Var = u08Var.o2;
                                        if (vc5Var != null) {
                                            vc5Var.run();
                                        }
                                    }
                                }
                            }
                            xmc xmcVar3 = u08Var.n2;
                            if (xmcVar3 != null) {
                                xmcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            w85 w85Var2 = (w85) obj;
                            u08Var.c2 = false;
                            u08Var.Y1.setLoading(false);
                            if (w85Var2 != null && !u08Var.e2 && !u08Var.I) {
                                u08Var.Z1 = w85Var2;
                                u08Var.t2 = true;
                                u08Var.V0();
                                u08Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new xmc(this) { // from class: r08
                public final /* synthetic */ u08 b;

                {
                    this.b = this;
                }

                @Override // xmc
                public final void a(Object obj) {
                    byte b32 = b;
                    u08 u08Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                u08Var.d2 = true;
                                break;
                            } else {
                                u08Var.c2 = false;
                                u08Var.Y1.setLoading(false);
                                if (u08Var.p2 != null && !c.N(str)) {
                                    u08Var.p2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (u08Var.d2) {
                                if (!bool.booleanValue()) {
                                    u08Var.d2 = false;
                                    u08Var.c2 = false;
                                    u08Var.Y1.setLoading(false);
                                    if (!u08Var.Z1.m) {
                                        xmc xmcVar = u08Var.p2;
                                        if (xmcVar != null) {
                                            xmcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        u08Var.e2 = true;
                                        u08Var.dismiss();
                                        xmc xmcVar2 = u08Var.p2;
                                        if (xmcVar2 != null) {
                                            xmcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!u08Var.e2) {
                                        u08Var.e2 = true;
                                        u08Var.d2 = false;
                                        u08Var.c2 = false;
                                        u08Var.dismiss();
                                        Runnable runnable = u08Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!u08Var.f2) {
                                        u08Var.f2 = true;
                                        vc5 vc5Var = u08Var.o2;
                                        if (vc5Var != null) {
                                            vc5Var.run();
                                        }
                                    }
                                }
                            }
                            xmc xmcVar3 = u08Var.n2;
                            if (xmcVar3 != null) {
                                xmcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            w85 w85Var2 = (w85) obj;
                            u08Var.c2 = false;
                            u08Var.Y1.setLoading(false);
                            if (w85Var2 != null && !u08Var.e2 && !u08Var.I) {
                                u08Var.Z1 = w85Var2;
                                u08Var.t2 = true;
                                u08Var.V0();
                                u08Var.t2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new q08(this, (byte) 1));
            return;
        }
        Context context = getContext();
        int i = this.a;
        yxb yxbVar = this.H0;
        String a0 = hi6.a0(null, null, this.l2, c.r(j, false));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
        String M0 = hi6.M0(2131742618, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = a0;
        alertDialog$Builder.g(hi6.M0(2131742616, null), null);
        alertDialog$Builder.j(hi6.M0(2131742461, null), new wf(context, i, yxbVar, (byte) 11));
        alertDialog$Builder.o();
    }

    public final void W0() {
        q08 q08Var = this.k2;
        bm.r(q08Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        bm.g3(q08Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, xmc xmcVar, xmc xmcVar2) {
        this.m2 = runnable;
        this.n2 = xmcVar;
        this.p2 = xmcVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(w85 w85Var) {
        this.Z1 = w85Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = bm.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new qh6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(w85Var, new gy4((Object) this, (byte) 24));
    }

    public final void a1(CharSequence charSequence) {
        fd6 fd6Var = this.V1;
        fd6Var.setText(charSequence);
        fd6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void b1(CharSequence charSequence, String str) {
        this.S1.setText(str);
        setTitle(str);
        fd6 fd6Var = this.T1;
        fd6Var.setText(charSequence);
        fd6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        if (this.d2 && !this.e2) {
            this.e2 = true;
            this.d2 = false;
            Runnable runnable = this.m2;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.g2 = false;
        bm.r(this.h2);
        bm.r(this.k2);
        Runnable runnable2 = this.a2;
        if (runnable2 != null) {
            runnable2.run();
            this.a2 = null;
        }
        super.dismiss();
    }

    @Override // vy0, jh0
    public final m41 j() {
        return new m41(this.r2, this.H0);
    }
}
