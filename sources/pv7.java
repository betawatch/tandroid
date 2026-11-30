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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pv7 extends qx0 {
    public static final /* synthetic */ int y2 = 0;
    public final c V1;
    public final TextView W1;
    public final v86 X1;
    public final fnb Y1;
    public final v86 Z1;
    public final TextView a2;
    public final d51 b2;
    public final d51 c2;
    public s45 d2;
    public Runnable e2;
    public long f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public final lv7 l2;
    public int m2;
    public zi6 n2;
    public final lv7 o2;
    public int p2;
    public Runnable q2;
    public ngc r2;
    public m85 s2;
    public ngc t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public fw7 w2;
    public boolean x2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.String, trb] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public pv7(Context context, int i, TL_stars.StarGift starGift, trb trbVar) {
        super(context, trbVar);
        int i2;
        final ?? r12;
        ?? r13;
        Object obj;
        boolean z;
        final byte b = 0;
        this.l2 = new lv7(this, (byte) 0);
        this.o2 = new lv7(this, (byte) 2);
        this.p2 = 2131749568;
        this.a = i;
        this.V1 = c.D(i);
        J();
        this.S1.setLayoutParams(new gb9(-1, -2));
        this.u1 = 0.1f;
        float f = this.u0 / hl.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1.addView(frameLayout, rwe.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        vsb.s(imageView, xrb.m6, trbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(xrb.f0(xrb.v0(xrb.i6, trbVar), 1, -1));
        imageView.setContentDescription(xd6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: nv7
            public final /* synthetic */ pv7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                pv7 pv7Var = this.b;
                switch (b2) {
                    case 0:
                        pv7Var.dismiss();
                        break;
                    case 1:
                        if (!pv7Var.g2) {
                            pv7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!pv7Var.g2 && !pv7Var.k2 && pv7Var.d2 != null) {
                            if (pv7Var.e2 == null) {
                                pv7Var.b1();
                                break;
                            } else {
                                pv7Var.k2 = true;
                                pv7Var.c2.setLoading(true);
                                hl.e3(pv7Var.l2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, rwe.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            ov7 ov7Var = new ov7(i, trbVar, context);
            if (e1b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            ov7Var.h(starGift, false, false, false, z, false);
            ov7Var.setImageSize(hl.M(90.0f));
            ov7Var.K.setVisibility(8);
            frameLayout.addView(ov7Var, rwe.d(lq7.E1, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i3 = xrb.G6;
        TextView b2 = r4f.b(context, 20.0f, i3, r12, r13);
        this.W1 = b2;
        b2.setGravity(17);
        this.S1.addView(b2, rwe.t(-1, -2, 17, 32, starGift == null ? 20 : 0, 32, 0));
        v86 v86Var = new v86(context, trbVar);
        this.X1 = v86Var;
        v86Var.setTextSize(r12, 15.0f);
        v86Var.setGravity(17);
        vsb.X(v86Var, i3, trbVar);
        vsb.G(v86Var, xrb.J6, trbVar);
        this.S1.addView(v86Var, rwe.t(-1, -2, 17, 32, 8, 32, 0));
        fnb fnbVar = new fnb(context, trbVar);
        this.Y1 = fnbVar;
        float f2 = f + 14.0f;
        this.S1.addView(fnbVar, rwe.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        v86 v86Var2 = new v86(context, trbVar);
        this.Z1 = v86Var2;
        v86Var2.setTextSize(r12, 15.0f);
        v86Var2.setGravity(17);
        vsb.X(v86Var2, i3, trbVar);
        v86Var2.setVisibility(i2);
        this.S1.addView(v86Var2, rwe.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b3 = r4f.b(context, 14.0f, xrb.y6, false, r13);
        this.a2 = b3;
        b3.setGravity(17);
        this.S1.addView(b3, rwe.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        vsb.h(xrb.h5, trbVar, frameLayout2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        d51 d51Var = new d51(trbVar, context, false);
        this.b2 = d51Var;
        d51Var.f();
        d51Var.setBackground(xrb.b0(hl.M(24.0f), xrb.p1(0.07f, xrb.v0(i3, trbVar))));
        d51Var.setTextColorKey(i3);
        d51Var.i(xd6.M0(2131752562, r13), false, r12);
        d51Var.setOnClickListener(new View.OnClickListener(this) { // from class: nv7
            public final /* synthetic */ pv7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = r12;
                pv7 pv7Var = this.b;
                switch (b22) {
                    case 0:
                        pv7Var.dismiss();
                        break;
                    case 1:
                        if (!pv7Var.g2) {
                            pv7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!pv7Var.g2 && !pv7Var.k2 && pv7Var.d2 != null) {
                            if (pv7Var.e2 == null) {
                                pv7Var.b1();
                                break;
                            } else {
                                pv7Var.k2 = true;
                                pv7Var.c2.setLoading(true);
                                hl.e3(pv7Var.l2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(d51Var, rwe.m(1.0f, 0, 48, 0, 6, 0));
        d51 d51Var2 = new d51(trbVar, context, r12);
        this.c2 = d51Var2;
        d51Var2.f();
        d51Var2.i(xd6.M0(2131751774, r13), false, r12);
        final byte b4 = 2;
        d51Var2.setOnClickListener(new View.OnClickListener(this) { // from class: nv7
            public final /* synthetic */ pv7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                pv7 pv7Var = this.b;
                switch (b22) {
                    case 0:
                        pv7Var.dismiss();
                        break;
                    case 1:
                        if (!pv7Var.g2) {
                            pv7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!pv7Var.g2 && !pv7Var.k2 && pv7Var.d2 != null) {
                            if (pv7Var.e2 == null) {
                                pv7Var.b1();
                                break;
                            } else {
                                pv7Var.k2 = true;
                                pv7Var.c2.setLoading(true);
                                hl.e3(pv7Var.l2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(d51Var2, rwe.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout, rwe.d(-1, 48.0f, lq7.D1, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, rwe.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(hl.M(6.0f) + this.u0, 0, hl.M(6.0f) + this.u0, 0);
        this.b.addView(frameLayout3, rwe.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        ra9 ra9Var = this.n1;
        ra9Var.setPadding(ra9Var.getPaddingLeft(), this.n1.getPaddingTop(), this.n1.getPaddingRight(), hl.M(72.0f) + this.n1.getPaddingBottom());
    }

    public static boolean Z0(Context context, int i, trb trbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = xd6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = lw7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        String M0 = xd6.M0(2131742708, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = a0;
        alertDialog$Builder.g(xd6.M0(2131742706, null), null);
        alertDialog$Builder.j(xd6.M0(2131742554, null), new bf(context, i, trbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void a1() {
        if (this.g2 || this.i2) {
            return;
        }
        if (this.m2 <= 0 || ConnectionsManager.getInstance(this.a).getCurrentTime() < this.m2) {
            c1();
            return;
        }
        dismiss();
        zi6 zi6Var = this.n2;
        if (zi6Var != null) {
            zi6Var.run();
        }
    }

    public final void b1() {
        if (this.g2 || this.d2 == null) {
            return;
        }
        if (this.m2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.m2) {
            a1();
            return;
        }
        fw7 fw7Var = this.w2;
        d51 d51Var = this.c2;
        final byte b = 1;
        if (fw7Var != null && !this.x2) {
            this.g2 = true;
            d51Var.setLoading(true);
            final byte b2 = 2;
            this.w2.a(new ngc(this) { // from class: mv7
                public final /* synthetic */ pv7 b;

                {
                    this.b = this;
                }

                @Override // ngc
                public final void a(Object obj) {
                    byte b3 = b2;
                    pv7 pv7Var = this.b;
                    switch (b3) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                pv7Var.h2 = true;
                                break;
                            } else {
                                pv7Var.g2 = false;
                                pv7Var.c2.setLoading(false);
                                if (pv7Var.t2 != null && !c.N(str)) {
                                    pv7Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (pv7Var.h2) {
                                if (!bool.booleanValue()) {
                                    pv7Var.h2 = false;
                                    pv7Var.g2 = false;
                                    pv7Var.c2.setLoading(false);
                                    if (!pv7Var.d2.m) {
                                        ngc ngcVar = pv7Var.t2;
                                        if (ngcVar != null) {
                                            ngcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        pv7Var.i2 = true;
                                        pv7Var.dismiss();
                                        ngc ngcVar2 = pv7Var.t2;
                                        if (ngcVar2 != null) {
                                            ngcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!pv7Var.i2) {
                                        pv7Var.i2 = true;
                                        pv7Var.h2 = false;
                                        pv7Var.g2 = false;
                                        pv7Var.dismiss();
                                        Runnable runnable = pv7Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!pv7Var.j2) {
                                        pv7Var.j2 = true;
                                        m85 m85Var = pv7Var.s2;
                                        if (m85Var != null) {
                                            m85Var.run();
                                        }
                                    }
                                }
                            }
                            ngc ngcVar3 = pv7Var.r2;
                            if (ngcVar3 != null) {
                                ngcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            s45 s45Var = (s45) obj;
                            pv7Var.g2 = false;
                            pv7Var.c2.setLoading(false);
                            if (s45Var != null && !pv7Var.i2 && !pv7Var.J) {
                                pv7Var.d2 = s45Var;
                                pv7Var.x2 = true;
                                pv7Var.b1();
                                pv7Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        s45 s45Var = this.d2.f;
        c cVar = this.V1;
        long j = (s45Var == null || !cVar.O()) ? this.d2.b + this.f2 : this.d2.f.b;
        final byte b3 = 0;
        if (cVar.A() >= j) {
            this.g2 = true;
            d51Var.setLoading(true);
            cVar.s0(this.d2, new ngc(this) { // from class: mv7
                public final /* synthetic */ pv7 b;

                {
                    this.b = this;
                }

                @Override // ngc
                public final void a(Object obj) {
                    byte b32 = b3;
                    pv7 pv7Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                pv7Var.h2 = true;
                                break;
                            } else {
                                pv7Var.g2 = false;
                                pv7Var.c2.setLoading(false);
                                if (pv7Var.t2 != null && !c.N(str)) {
                                    pv7Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (pv7Var.h2) {
                                if (!bool.booleanValue()) {
                                    pv7Var.h2 = false;
                                    pv7Var.g2 = false;
                                    pv7Var.c2.setLoading(false);
                                    if (!pv7Var.d2.m) {
                                        ngc ngcVar = pv7Var.t2;
                                        if (ngcVar != null) {
                                            ngcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        pv7Var.i2 = true;
                                        pv7Var.dismiss();
                                        ngc ngcVar2 = pv7Var.t2;
                                        if (ngcVar2 != null) {
                                            ngcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!pv7Var.i2) {
                                        pv7Var.i2 = true;
                                        pv7Var.h2 = false;
                                        pv7Var.g2 = false;
                                        pv7Var.dismiss();
                                        Runnable runnable = pv7Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!pv7Var.j2) {
                                        pv7Var.j2 = true;
                                        m85 m85Var = pv7Var.s2;
                                        if (m85Var != null) {
                                            m85Var.run();
                                        }
                                    }
                                }
                            }
                            ngc ngcVar3 = pv7Var.r2;
                            if (ngcVar3 != null) {
                                ngcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            s45 s45Var2 = (s45) obj;
                            pv7Var.g2 = false;
                            pv7Var.c2.setLoading(false);
                            if (s45Var2 != null && !pv7Var.i2 && !pv7Var.J) {
                                pv7Var.d2 = s45Var2;
                                pv7Var.x2 = true;
                                pv7Var.b1();
                                pv7Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new ngc(this) { // from class: mv7
                public final /* synthetic */ pv7 b;

                {
                    this.b = this;
                }

                @Override // ngc
                public final void a(Object obj) {
                    byte b32 = b;
                    pv7 pv7Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                pv7Var.h2 = true;
                                break;
                            } else {
                                pv7Var.g2 = false;
                                pv7Var.c2.setLoading(false);
                                if (pv7Var.t2 != null && !c.N(str)) {
                                    pv7Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (pv7Var.h2) {
                                if (!bool.booleanValue()) {
                                    pv7Var.h2 = false;
                                    pv7Var.g2 = false;
                                    pv7Var.c2.setLoading(false);
                                    if (!pv7Var.d2.m) {
                                        ngc ngcVar = pv7Var.t2;
                                        if (ngcVar != null) {
                                            ngcVar.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        pv7Var.i2 = true;
                                        pv7Var.dismiss();
                                        ngc ngcVar2 = pv7Var.t2;
                                        if (ngcVar2 != null) {
                                            ngcVar2.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!pv7Var.i2) {
                                        pv7Var.i2 = true;
                                        pv7Var.h2 = false;
                                        pv7Var.g2 = false;
                                        pv7Var.dismiss();
                                        Runnable runnable = pv7Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!pv7Var.j2) {
                                        pv7Var.j2 = true;
                                        m85 m85Var = pv7Var.s2;
                                        if (m85Var != null) {
                                            m85Var.run();
                                        }
                                    }
                                }
                            }
                            ngc ngcVar3 = pv7Var.r2;
                            if (ngcVar3 != null) {
                                ngcVar3.a(bool);
                                break;
                            }
                            break;
                        default:
                            s45 s45Var2 = (s45) obj;
                            pv7Var.g2 = false;
                            pv7Var.c2.setLoading(false);
                            if (s45Var2 != null && !pv7Var.i2 && !pv7Var.J) {
                                pv7Var.d2 = s45Var2;
                                pv7Var.x2 = true;
                                pv7Var.b1();
                                pv7Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new lv7(this, (byte) 1));
            return;
        }
        Context context = getContext();
        int i = this.a;
        trb trbVar = this.J0;
        String a0 = xd6.a0(null, null, this.p2, c.r(j, false));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        String M0 = xd6.M0(2131742708, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = a0;
        alertDialog$Builder.g(xd6.M0(2131742706, null), null);
        alertDialog$Builder.j(xd6.M0(2131742554, null), new bf(context, i, trbVar, (byte) 11));
        alertDialog$Builder.o();
    }

    public final void c1() {
        lv7 lv7Var = this.o2;
        hl.r(lv7Var);
        int i = this.m2;
        if (i <= 0) {
            return;
        }
        hl.e3(lv7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void d1(Runnable runnable, ngc ngcVar, ngc ngcVar2) {
        this.q2 = runnable;
        this.r2 = ngcVar;
        this.t2 = ngcVar2;
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        if (this.h2 && !this.i2) {
            this.i2 = true;
            this.h2 = false;
            Runnable runnable = this.q2;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.k2 = false;
        hl.r(this.l2);
        hl.r(this.o2);
        Runnable runnable2 = this.e2;
        if (runnable2 != null) {
            runnable2.run();
            this.e2 = null;
        }
        super.dismiss();
    }

    public final void e1(String str) {
        this.c2.i(str, false, true);
    }

    public final void f1(s45 s45Var) {
        this.d2 = s45Var;
        Runnable runnable = this.e2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = hl.M(140.0f);
        TextView textView = this.a2;
        spannableStringBuilder.setSpan(new gd6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.f2 = 0L;
        this.e2 = this.V1.k(s45Var, new iv4((Object) this, (byte) 23));
    }

    public final void g1(CharSequence charSequence) {
        v86 v86Var = this.Z1;
        v86Var.setText(charSequence);
        v86Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void h1(CharSequence charSequence, String str) {
        this.W1.setText(str);
        setTitle(str);
        v86 v86Var = this.X1;
        v86Var.setText(charSequence);
        v86Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // nx0, ag0
    public final e31 j() {
        return new e31(this.v2, this.J0);
    }
}
